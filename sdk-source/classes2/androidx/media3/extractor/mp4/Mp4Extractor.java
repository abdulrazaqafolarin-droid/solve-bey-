package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UnstableApi
public final class Mp4Extractor implements Extractor, SeekMap {

    @Deprecated
    public static final ExtractorsFactory FACTORY = new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.f
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] createExtractors() {
            return Mp4Extractor.lambda$static$1();
        }
    };
    private static final int FILE_TYPE_HEIC = 2;
    private static final int FILE_TYPE_MP4 = 0;
    private static final int FILE_TYPE_QUICKTIME = 1;
    public static final int FLAG_EMIT_RAW_SUBTITLE_DATA = 16;
    public static final int FLAG_MARK_FIRST_VIDEO_TRACK_WITH_MAIN_ROLE = 8;
    public static final int FLAG_READ_MOTION_PHOTO_METADATA = 2;
    public static final int FLAG_READ_SEF_DATA = 4;
    public static final int FLAG_WORKAROUND_IGNORE_EDIT_LISTS = 1;
    private static final long MAXIMUM_READ_AHEAD_BYTES_STREAM = 10485760;
    private static final long RELOAD_MINIMUM_SEEK_DISTANCE = 262144;
    private static final int STATE_READING_ATOM_HEADER = 0;
    private static final int STATE_READING_ATOM_PAYLOAD = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private static final int STATE_READING_SEF = 3;
    private long[][] accumulatedSampleSizes;

    @Nullable
    private ParsableByteArray atomData;
    private final ParsableByteArray atomHeader;
    private int atomHeaderBytesRead;
    private long atomSize;
    private int atomType;
    private final ArrayDeque<Atom.ContainerAtom> containerAtoms;
    private long durationUs;
    private ExtractorOutput extractorOutput;
    private int fileType;
    private int firstVideoTrackIndex;
    private final int flags;
    private ImmutableList<SniffFailure> lastSniffFailures;

    @Nullable
    private MotionPhotoMetadata motionPhotoMetadata;
    private final ParsableByteArray nalLength;
    private final ParsableByteArray nalStartCode;
    private int parserState;
    private int sampleBytesRead;
    private int sampleBytesWritten;
    private int sampleCurrentNalBytesRemaining;
    private int sampleTrackIndex;
    private final ParsableByteArray scratch;
    private boolean seenFtypAtom;
    private final SefReader sefReader;
    private final List<Metadata.Entry> slowMotionMetadataEntries;
    private final SubtitleParser.Factory subtitleParserFactory;
    private Mp4Track[] tracks;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class Mp4Track {
        public int sampleIndex;
        public final TrackSampleTable sampleTable;
        public final Track track;
        public final TrackOutput trackOutput;

        @Nullable
        public final TrueHdSampleRechunker trueHdSampleRechunker;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.track = track;
            this.sampleTable = trackSampleTable;
            this.trackOutput = trackOutput;
            this.trueHdSampleRechunker = "audio/true-hd".equals(track.format.sampleMimeType) ? new TrueHdSampleRechunker() : null;
        }
    }

    @Deprecated
    public Mp4Extractor() {
        this(SubtitleParser.Factory.UNSUPPORTED, 16);
    }

    private static int brandToFileType(int i2) {
        if (i2 != 1751476579) {
            return i2 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] calculateAccumulatedSampleSizes(Mp4Track[] mp4TrackArr) {
        long[][] jArr = new long[mp4TrackArr.length][];
        int[] iArr = new int[mp4TrackArr.length];
        long[] jArr2 = new long[mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4TrackArr.length];
        for (int i2 = 0; i2 < mp4TrackArr.length; i2++) {
            jArr[i2] = new long[mp4TrackArr[i2].sampleTable.sampleCount];
            jArr2[i2] = mp4TrackArr[i2].sampleTable.timestampsUs[0];
        }
        long j2 = 0;
        int i3 = 0;
        while (i3 < mp4TrackArr.length) {
            long j3 = Long.MAX_VALUE;
            int i4 = -1;
            for (int i5 = 0; i5 < mp4TrackArr.length; i5++) {
                if (!zArr[i5]) {
                    long j4 = jArr2[i5];
                    if (j4 <= j3) {
                        i4 = i5;
                        j3 = j4;
                    }
                }
            }
            int i6 = iArr[i4];
            long[] jArr3 = jArr[i4];
            jArr3[i6] = j2;
            TrackSampleTable trackSampleTable = mp4TrackArr[i4].sampleTable;
            j2 += (long) trackSampleTable.sizes[i6];
            int i7 = i6 + 1;
            iArr[i4] = i7;
            if (i7 < jArr3.length) {
                jArr2[i4] = trackSampleTable.timestampsUs[i7];
            } else {
                zArr[i4] = true;
                i3++;
            }
        }
        return jArr;
    }

    private void enterReadingAtomHeaderState() {
        this.parserState = 0;
        this.atomHeaderBytesRead = 0;
    }

    private static int getSynchronizationSampleIndex(TrackSampleTable trackSampleTable, long j2) {
        int indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(j2);
        return indexOfEarlierOrEqualSynchronizationSample == -1 ? trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j2) : indexOfEarlierOrEqualSynchronizationSample;
    }

    private int getTrackIndexOfNextReadSample(long j2) {
        int i2 = -1;
        int i3 = -1;
        int i4 = 0;
        long j3 = Long.MAX_VALUE;
        boolean z = true;
        long j4 = Long.MAX_VALUE;
        boolean z2 = true;
        long j5 = Long.MAX_VALUE;
        while (true) {
            Mp4Track[] mp4TrackArr = this.tracks;
            if (i4 >= mp4TrackArr.length) {
                break;
            }
            Mp4Track mp4Track = mp4TrackArr[i4];
            int i5 = mp4Track.sampleIndex;
            TrackSampleTable trackSampleTable = mp4Track.sampleTable;
            if (i5 != trackSampleTable.sampleCount) {
                long j6 = trackSampleTable.offsets[i5];
                long j7 = ((long[][]) Util.castNonNull(this.accumulatedSampleSizes))[i4][i5];
                long j8 = j6 - j2;
                boolean z3 = j8 < 0 || j8 >= RELOAD_MINIMUM_SEEK_DISTANCE;
                if ((!z3 && z2) || (z3 == z2 && j8 < j5)) {
                    z2 = z3;
                    j5 = j8;
                    i3 = i4;
                    j4 = j7;
                }
                if (j7 < j3) {
                    z = z3;
                    i2 = i4;
                    j3 = j7;
                }
            }
            i4++;
        }
        return (j3 == Long.MAX_VALUE || !z || j4 < j3 + MAXIMUM_READ_AHEAD_BYTES_STREAM) ? i3 : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$newFactory$0(SubtitleParser.Factory factory) {
        return new Extractor[]{new Mp4Extractor(factory)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$1() {
        return new Extractor[]{new Mp4Extractor(SubtitleParser.Factory.UNSUPPORTED, 16)};
    }

    private static long maybeAdjustSeekOffset(TrackSampleTable trackSampleTable, long j2, long j3) {
        int synchronizationSampleIndex = getSynchronizationSampleIndex(trackSampleTable, j2);
        return synchronizationSampleIndex == -1 ? j3 : Math.min(trackSampleTable.offsets[synchronizationSampleIndex], j3);
    }

    private void maybeSkipRemainingMetaAtomHeaderBytes(ExtractorInput extractorInput) throws IOException {
        this.scratch.reset(8);
        extractorInput.peekFully(this.scratch.getData(), 0, 8);
        AtomParsers.maybeSkipRemainingMetaAtomHeaderBytes(this.scratch);
        extractorInput.skipFully(this.scratch.getPosition());
        extractorInput.resetPeekPosition();
    }

    public static ExtractorsFactory newFactory(final SubtitleParser.Factory factory) {
        return new ExtractorsFactory() { // from class: androidx.media3.extractor.mp4.e
            @Override // androidx.media3.extractor.ExtractorsFactory
            public final Extractor[] createExtractors() {
                return Mp4Extractor.lambda$newFactory$0(factory);
            }
        };
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
    private void processAtomEnded(long j2) throws ParserException {
        while (!this.containerAtoms.isEmpty() && this.containerAtoms.peek().endPosition == j2) {
            Atom.ContainerAtom containerAtomPop = this.containerAtoms.pop();
            if (containerAtomPop.type == 1836019574) {
                processMoovAtom(containerAtomPop);
                this.containerAtoms.clear();
                this.parserState = 2;
            } else if (!this.containerAtoms.isEmpty()) {
                this.containerAtoms.peek().add(containerAtomPop);
            }
        }
        if (this.parserState != 2) {
            enterReadingAtomHeaderState();
        }
    }

    private void processEndOfStreamReadingAtomHeader() {
        if (this.fileType != 2 || (this.flags & 2) == 0) {
            return;
        }
        this.extractorOutput.track(0, 4).format(new Format.Builder().setMetadata(this.motionPhotoMetadata == null ? null : new Metadata(new Metadata.Entry[]{this.motionPhotoMetadata})).build());
        this.extractorOutput.endTracks();
        this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
    }

    private static int processFtypAtom(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int iBrandToFileType = brandToFileType(parsableByteArray.readInt());
        if (iBrandToFileType != 0) {
            return iBrandToFileType;
        }
        parsableByteArray.skipBytes(4);
        while (parsableByteArray.bytesLeft() > 0) {
            int iBrandToFileType2 = brandToFileType(parsableByteArray.readInt());
            if (iBrandToFileType2 != 0) {
                return iBrandToFileType2;
            }
        }
        return 0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
    private void processMoovAtom(Atom.ContainerAtom containerAtom) throws ParserException {
        Metadata metadata;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        int i4 = 0;
        boolean z = this.fileType == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_udta);
        if (leafAtomOfType != null) {
            Metadata udta = AtomParsers.parseUdta(leafAtomOfType);
            gaplessInfoHolder.setFromMetadata(udta);
            metadata = udta;
        } else {
            metadata = null;
        }
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_meta);
        Metadata mdtaFromMeta = containerAtomOfType != null ? AtomParsers.parseMdtaFromMeta(containerAtomOfType) : null;
        long j2 = -9223372036854775807L;
        Metadata metadata2 = new Metadata(new Metadata.Entry[]{AtomParsers.parseMvhd(((Atom.LeafAtom) Assertions.checkNotNull(containerAtom.getLeafAtomOfType(Atom.TYPE_mvhd))).data)});
        List<TrackSampleTable> traks = AtomParsers.parseTraks(containerAtom, gaplessInfoHolder, -9223372036854775807L, null, (this.flags & 1) != 0, z, new Function() { // from class: androidx.media3.extractor.mp4.d
            public final Object apply(Object obj) {
                return Mp4Extractor.lambda$processMoovAtom$2((Track) obj);
            }
        });
        long jMax = -9223372036854775807L;
        int i5 = 0;
        int size = -1;
        while (i5 < traks.size()) {
            TrackSampleTable trackSampleTable = traks.get(i5);
            if (trackSampleTable.sampleCount == 0) {
                i2 = i4;
            } else {
                Track track = trackSampleTable.track;
                long j3 = track.durationUs;
                if (j3 == j2) {
                    j3 = trackSampleTable.durationUs;
                }
                jMax = Math.max(jMax, j3);
                i2 = i4 + 1;
                Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, this.extractorOutput.track(i4, track.type));
                int i6 = "audio/true-hd".equals(track.format.sampleMimeType) ? trackSampleTable.maximumSize * 16 : trackSampleTable.maximumSize + 30;
                Format.Builder builderBuildUpon = track.format.buildUpon();
                builderBuildUpon.setMaxInputSize(i6);
                if (track.type == 2) {
                    if ((this.flags & 8) != 0) {
                        builderBuildUpon.setRoleFlags(track.format.roleFlags | (size == -1 ? 1 : 2));
                    }
                    if (j3 > 0 && (i3 = trackSampleTable.sampleCount) > 0) {
                        builderBuildUpon.setFrameRate(i3 / (j3 / 1000000.0f));
                    }
                }
                MetadataUtil.setFormatGaplessInfo(track.type, gaplessInfoHolder, builderBuildUpon);
                MetadataUtil.setFormatMetadata(track.type, mdtaFromMeta, builderBuildUpon, this.slowMotionMetadataEntries.isEmpty() ? null : new Metadata(this.slowMotionMetadataEntries), 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0125: INVOKE 
                      (wrap int:0x0106: IGET (r11v2 'track' androidx.media3.extractor.mp4.Track) A[WRAPPED] (LINE:263) androidx.media3.extractor.mp4.Track.type int)
                      (r15v1 'mdtaFromMeta' androidx.media3.common.Metadata)
                      (r4v3 'builderBuildUpon' androidx.media3.common.Format$Builder)
                      (wrap androidx.media3.common.Metadata[]:0x0121: FILLED_NEW_ARRAY 
                      (wrap androidx.media3.common.Metadata:?: TERNARY null = ((wrap boolean:0x010a: INVOKE 
                      (wrap java.util.List<androidx.media3.common.Metadata$Entry>:0x0108: IGET (r25v0 'this' androidx.media3.extractor.mp4.Mp4Extractor A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:265) androidx.media3.extractor.mp4.Mp4Extractor.slowMotionMetadataEntries java.util.List)
                     INTERFACE call: java.util.List.isEmpty():boolean A[MD:():boolean (c), WRAPPED] (LINE:267)) != false) ? (null androidx.media3.common.Metadata) : (wrap ??:0x011a: CONSTRUCTOR 
                      (wrap java.util.List<androidx.media3.common.Metadata$Entry>:0x0118: IGET (r25v0 'this' androidx.media3.extractor.mp4.Mp4Extractor A[IMMUTABLE_TYPE, THIS]) A[WRAPPED] (LINE:281) androidx.media3.extractor.mp4.Mp4Extractor.slowMotionMetadataEntries java.util.List)
                     A[WRAPPED] (LINE:283) call: androidx.media3.common.Metadata.<init>(java.util.List):void type: CONSTRUCTOR))
                      (r18v0 ?? I:??[OBJECT, ARRAY])
                      (r19v0 ?? I:??[OBJECT, ARRAY])
                     A[WRAPPED] (LINE:290) elemType: androidx.media3.common.Metadata)
                     STATIC call: androidx.media3.extractor.mp4.MetadataUtil.setFormatMetadata(int, androidx.media3.common.Metadata, androidx.media3.common.Format$Builder, androidx.media3.common.Metadata[]):void A[MD:(int, androidx.media3.common.Metadata, androidx.media3.common.Format$Builder, androidx.media3.common.Metadata[]):void VARARG (m), VARARG_CALL] (LINE:294) in method: androidx.media3.extractor.mp4.Mp4Extractor.processMoovAtom(androidx.media3.extractor.mp4.Atom$ContainerAtom):void, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:226)
                    	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 371
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.mp4.Mp4Extractor.processMoovAtom(androidx.media3.extractor.mp4.Atom$ContainerAtom):void");
            }

            private void processUnparsedAtom(long j2) {
                if (this.atomType == 1836086884) {
                    int i2 = this.atomHeaderBytesRead;
                    this.motionPhotoMetadata = new MotionPhotoMetadata(0L, j2, -9223372036854775807L, j2 + ((long) i2), this.atomSize - ((long) i2));
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
            private boolean readAtomHeader(ExtractorInput extractorInput) throws ParserException, IOException {
                Atom.ContainerAtom containerAtomPeek;
                if (this.atomHeaderBytesRead == 0) {
                    if (!extractorInput.readFully(this.atomHeader.getData(), 0, 8, true)) {
                        processEndOfStreamReadingAtomHeader();
                        return false;
                    }
                    this.atomHeaderBytesRead = 8;
                    this.atomHeader.setPosition(0);
                    this.atomSize = this.atomHeader.readUnsignedInt();
                    this.atomType = this.atomHeader.readInt();
                }
                long j2 = this.atomSize;
                if (j2 == 1) {
                    extractorInput.readFully(this.atomHeader.getData(), 8, 8);
                    this.atomHeaderBytesRead += 8;
                    this.atomSize = this.atomHeader.readUnsignedLongToLong();
                } else if (j2 == 0) {
                    long length = extractorInput.getLength();
                    if (length == -1 && (containerAtomPeek = this.containerAtoms.peek()) != null) {
                        length = containerAtomPeek.endPosition;
                    }
                    if (length != -1) {
                        this.atomSize = (length - extractorInput.getPosition()) + ((long) this.atomHeaderBytesRead);
                    }
                }
                if (this.atomSize < this.atomHeaderBytesRead) {
                    throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
                }
                if (shouldParseContainerAtom(this.atomType)) {
                    long position = extractorInput.getPosition();
                    long j3 = this.atomSize;
                    int i2 = this.atomHeaderBytesRead;
                    long j4 = (position + j3) - ((long) i2);
                    if (j3 != i2 && this.atomType == 1835365473) {
                        maybeSkipRemainingMetaAtomHeaderBytes(extractorInput);
                    }
                    this.containerAtoms.push(new Atom.ContainerAtom(this.atomType, j4));
                    if (this.atomSize == this.atomHeaderBytesRead) {
                        processAtomEnded(j4);
                    } else {
                        enterReadingAtomHeaderState();
                    }
                } else if (shouldParseLeafAtom(this.atomType)) {
                    Assertions.checkState(this.atomHeaderBytesRead == 8);
                    Assertions.checkState(this.atomSize <= 2147483647L);
                    ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.atomSize);
                    System.arraycopy(this.atomHeader.getData(), 0, parsableByteArray.getData(), 0, 8);
                    this.atomData = parsableByteArray;
                    this.parserState = 1;
                } else {
                    processUnparsedAtom(extractorInput.getPosition() - ((long) this.atomHeaderBytesRead));
                    this.atomData = null;
                    this.parserState = 1;
                }
                return true;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
            private boolean readAtomPayload(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException, IOException {
                boolean z;
                long j2 = this.atomSize - ((long) this.atomHeaderBytesRead);
                long position = extractorInput.getPosition() + j2;
                ParsableByteArray parsableByteArray = this.atomData;
                if (parsableByteArray == null) {
                    if (!this.seenFtypAtom && this.atomType == 1835295092) {
                        this.fileType = 1;
                    }
                    if (j2 < RELOAD_MINIMUM_SEEK_DISTANCE) {
                        extractorInput.skipFully((int) j2);
                    } else {
                        positionHolder.position = extractorInput.getPosition() + j2;
                        z = true;
                    }
                    processAtomEnded(position);
                    return (z || this.parserState == 2) ? false : true;
                }
                extractorInput.readFully(parsableByteArray.getData(), this.atomHeaderBytesRead, (int) j2);
                if (this.atomType == 1718909296) {
                    this.seenFtypAtom = true;
                    this.fileType = processFtypAtom(parsableByteArray);
                } else if (!this.containerAtoms.isEmpty()) {
                    this.containerAtoms.peek().add(new Atom.LeafAtom(this.atomType, parsableByteArray));
                }
                z = false;
                processAtomEnded(position);
                if (z) {
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
            private int readSample(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException, IOException {
                long position = extractorInput.getPosition();
                if (this.sampleTrackIndex == -1) {
                    int trackIndexOfNextReadSample = getTrackIndexOfNextReadSample(position);
                    this.sampleTrackIndex = trackIndexOfNextReadSample;
                    if (trackIndexOfNextReadSample == -1) {
                        return -1;
                    }
                }
                Mp4Track mp4Track = this.tracks[this.sampleTrackIndex];
                TrackOutput trackOutput = mp4Track.trackOutput;
                int i2 = mp4Track.sampleIndex;
                TrackSampleTable trackSampleTable = mp4Track.sampleTable;
                long j2 = trackSampleTable.offsets[i2];
                int i3 = trackSampleTable.sizes[i2];
                TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.trueHdSampleRechunker;
                long j3 = (j2 - position) + ((long) this.sampleBytesRead);
                if (j3 < 0 || j3 >= RELOAD_MINIMUM_SEEK_DISTANCE) {
                    positionHolder.position = j2;
                    return 1;
                }
                if (mp4Track.track.sampleTransformation == 1) {
                    j3 += 8;
                    i3 -= 8;
                }
                extractorInput.skipFully((int) j3);
                Track track = mp4Track.track;
                if (track.nalUnitLengthFieldLength == 0) {
                    if ("audio/ac4".equals(track.format.sampleMimeType)) {
                        if (this.sampleBytesWritten == 0) {
                            Ac4Util.getAc4SampleHeader(i3, this.scratch);
                            trackOutput.sampleData(this.scratch, 7);
                            this.sampleBytesWritten += 7;
                        }
                        i3 += 7;
                    } else if (trueHdSampleRechunker != null) {
                        trueHdSampleRechunker.startSample(extractorInput);
                    }
                    while (true) {
                        int i4 = this.sampleBytesWritten;
                        if (i4 >= i3) {
                            break;
                        }
                        int iSampleData = trackOutput.sampleData((DataReader) extractorInput, i3 - i4, false);
                        this.sampleBytesRead += iSampleData;
                        this.sampleBytesWritten += iSampleData;
                        this.sampleCurrentNalBytesRemaining -= iSampleData;
                    }
                } else {
                    byte[] data = this.nalLength.getData();
                    data[0] = 0;
                    data[1] = 0;
                    data[2] = 0;
                    int i5 = mp4Track.track.nalUnitLengthFieldLength;
                    int i6 = 4 - i5;
                    while (this.sampleBytesWritten < i3) {
                        int i7 = this.sampleCurrentNalBytesRemaining;
                        if (i7 == 0) {
                            extractorInput.readFully(data, i6, i5);
                            this.sampleBytesRead += i5;
                            this.nalLength.setPosition(0);
                            int i8 = this.nalLength.readInt();
                            if (i8 < 0) {
                                throw ParserException.createForMalformedContainer("Invalid NAL length", (Throwable) null);
                            }
                            this.sampleCurrentNalBytesRemaining = i8;
                            this.nalStartCode.setPosition(0);
                            trackOutput.sampleData(this.nalStartCode, 4);
                            this.sampleBytesWritten += 4;
                            i3 += i6;
                        } else {
                            int iSampleData2 = trackOutput.sampleData((DataReader) extractorInput, i7, false);
                            this.sampleBytesRead += iSampleData2;
                            this.sampleBytesWritten += iSampleData2;
                            this.sampleCurrentNalBytesRemaining -= iSampleData2;
                        }
                    }
                }
                int i9 = i3;
                TrackSampleTable trackSampleTable2 = mp4Track.sampleTable;
                long j4 = trackSampleTable2.timestampsUs[i2];
                int i10 = trackSampleTable2.flags[i2];
                if (trueHdSampleRechunker != null) {
                    trueHdSampleRechunker.sampleMetadata(trackOutput, j4, i10, i9, 0, null);
                    if (i2 + 1 == mp4Track.sampleTable.sampleCount) {
                        trueHdSampleRechunker.outputPendingSampleMetadata(trackOutput, null);
                    }
                } else {
                    trackOutput.sampleMetadata(j4, i10, i9, 0, null);
                }
                mp4Track.sampleIndex++;
                this.sampleTrackIndex = -1;
                this.sampleBytesRead = 0;
                this.sampleBytesWritten = 0;
                this.sampleCurrentNalBytesRemaining = 0;
                return 0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.media3.common.ParserException */
            private int readSefData(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException, IOException {
                int i2 = this.sefReader.read(extractorInput, positionHolder, this.slowMotionMetadataEntries);
                if (i2 == 1 && positionHolder.position == 0) {
                    enterReadingAtomHeaderState();
                }
                return i2;
            }

            private static boolean shouldParseContainerAtom(int i2) {
                return i2 == 1836019574 || i2 == 1953653099 || i2 == 1835297121 || i2 == 1835626086 || i2 == 1937007212 || i2 == 1701082227 || i2 == 1835365473;
            }

            private static boolean shouldParseLeafAtom(int i2) {
                return i2 == 1835296868 || i2 == 1836476516 || i2 == 1751411826 || i2 == 1937011556 || i2 == 1937011827 || i2 == 1937011571 || i2 == 1668576371 || i2 == 1701606260 || i2 == 1937011555 || i2 == 1937011578 || i2 == 1937013298 || i2 == 1937007471 || i2 == 1668232756 || i2 == 1953196132 || i2 == 1718909296 || i2 == 1969517665 || i2 == 1801812339 || i2 == 1768715124;
            }

            private void updateSampleIndex(Mp4Track mp4Track, long j2) {
                TrackSampleTable trackSampleTable = mp4Track.sampleTable;
                int indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfEarlierOrEqualSynchronizationSample(j2);
                if (indexOfEarlierOrEqualSynchronizationSample == -1) {
                    indexOfEarlierOrEqualSynchronizationSample = trackSampleTable.getIndexOfLaterOrEqualSynchronizationSample(j2);
                }
                mp4Track.sampleIndex = indexOfEarlierOrEqualSynchronizationSample;
            }

            @Override // androidx.media3.extractor.SeekMap
            public long getDurationUs() {
                return this.durationUs;
            }

            @Override // androidx.media3.extractor.SeekMap
            public SeekMap.SeekPoints getSeekPoints(long j2) {
                return getSeekPoints(j2, -1);
            }

            @Override // androidx.media3.extractor.Extractor
            public void init(ExtractorOutput extractorOutput) {
                if ((this.flags & 16) == 0) {
                    extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.subtitleParserFactory);
                }
                this.extractorOutput = extractorOutput;
            }

            @Override // androidx.media3.extractor.SeekMap
            public boolean isSeekable() {
                return true;
            }

            @Override // androidx.media3.extractor.Extractor
            public int read(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
                while (true) {
                    int i2 = this.parserState;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2) {
                                return readSample(extractorInput, positionHolder);
                            }
                            if (i2 == 3) {
                                return readSefData(extractorInput, positionHolder);
                            }
                            throw new IllegalStateException();
                        }
                        if (readAtomPayload(extractorInput, positionHolder)) {
                            return 1;
                        }
                    } else if (!readAtomHeader(extractorInput)) {
                        return -1;
                    }
                }
            }

            @Override // androidx.media3.extractor.Extractor
            public void seek(long j2, long j3) {
                this.containerAtoms.clear();
                this.atomHeaderBytesRead = 0;
                this.sampleTrackIndex = -1;
                this.sampleBytesRead = 0;
                this.sampleBytesWritten = 0;
                this.sampleCurrentNalBytesRemaining = 0;
                if (j2 == 0) {
                    if (this.parserState != 3) {
                        enterReadingAtomHeaderState();
                        return;
                    } else {
                        this.sefReader.reset();
                        this.slowMotionMetadataEntries.clear();
                        return;
                    }
                }
                for (Mp4Track mp4Track : this.tracks) {
                    updateSampleIndex(mp4Track, j3);
                    TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.trueHdSampleRechunker;
                    if (trueHdSampleRechunker != null) {
                        trueHdSampleRechunker.reset();
                    }
                }
            }

            @Override // androidx.media3.extractor.Extractor
            public boolean sniff(ExtractorInput extractorInput) throws IOException {
                SniffFailure sniffFailureSniffUnfragmented = Sniffer.sniffUnfragmented(extractorInput, (this.flags & 2) != 0);
                this.lastSniffFailures = sniffFailureSniffUnfragmented != null ? ImmutableList.of(sniffFailureSniffUnfragmented) : ImmutableList.of();
                return sniffFailureSniffUnfragmented == null;
            }

            public Mp4Extractor(SubtitleParser.Factory factory) {
                this(factory, 0);
            }

            /* JADX WARN: Code duplicated, block: B:27:0x0062  */
            /* JADX WARN: Code duplicated, block: B:30:0x0068  */
            /* JADX WARN: Code duplicated, block: B:32:0x006c  */
            /* JADX WARN: Code duplicated, block: B:34:0x0078  */
            /* JADX WARN: Code duplicated, block: B:39:0x0089  */
            /* JADX WARN: Code duplicated, block: B:41:0x008f  */
            /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
            public SeekMap.SeekPoints getSeekPoints(long j2, int i2) {
                long j3;
                long j4;
                long jMaybeAdjustSeekOffset;
                long j5;
                int i3;
                Mp4Track[] mp4TrackArr;
                TrackSampleTable trackSampleTable;
                int indexOfLaterOrEqualSynchronizationSample;
                Mp4Track[] mp4TrackArr2 = this.tracks;
                if (mp4TrackArr2.length == 0) {
                    return new SeekMap.SeekPoints(SeekPoint.START);
                }
                int i4 = i2 != -1 ? i2 : this.firstVideoTrackIndex;
                if (i4 != -1) {
                    TrackSampleTable trackSampleTable2 = mp4TrackArr2[i4].sampleTable;
                    int synchronizationSampleIndex = getSynchronizationSampleIndex(trackSampleTable2, j2);
                    if (synchronizationSampleIndex == -1) {
                        return new SeekMap.SeekPoints(SeekPoint.START);
                    }
                    j4 = trackSampleTable2.timestampsUs[synchronizationSampleIndex];
                    j3 = trackSampleTable2.offsets[synchronizationSampleIndex];
                    if (j4 < j2 && synchronizationSampleIndex < trackSampleTable2.sampleCount - 1 && (indexOfLaterOrEqualSynchronizationSample = trackSampleTable2.getIndexOfLaterOrEqualSynchronizationSample(j2)) != -1 && indexOfLaterOrEqualSynchronizationSample != synchronizationSampleIndex) {
                        j5 = trackSampleTable2.timestampsUs[indexOfLaterOrEqualSynchronizationSample];
                        jMaybeAdjustSeekOffset = trackSampleTable2.offsets[indexOfLaterOrEqualSynchronizationSample];
                    }
                    if (i2 == -1) {
                        i3 = 0;
                        while (true) {
                            mp4TrackArr = this.tracks;
                            if (i3 < mp4TrackArr.length) {
                                break;
                            }
                            if (i3 != this.firstVideoTrackIndex) {
                                trackSampleTable = mp4TrackArr[i3].sampleTable;
                                long jMaybeAdjustSeekOffset2 = maybeAdjustSeekOffset(trackSampleTable, j4, j3);
                                if (j5 != -9223372036854775807L) {
                                    jMaybeAdjustSeekOffset = maybeAdjustSeekOffset(trackSampleTable, j5, jMaybeAdjustSeekOffset);
                                }
                                j3 = jMaybeAdjustSeekOffset2;
                            }
                            i3++;
                        }
                    }
                    SeekPoint seekPoint = new SeekPoint(j4, j3);
                    return j5 == -9223372036854775807L ? new SeekMap.SeekPoints(seekPoint) : new SeekMap.SeekPoints(seekPoint, new SeekPoint(j5, jMaybeAdjustSeekOffset));
                }
                j3 = Long.MAX_VALUE;
                j4 = j2;
                jMaybeAdjustSeekOffset = -1;
                j5 = -9223372036854775807L;
                if (i2 == -1) {
                    i3 = 0;
                    while (true) {
                        mp4TrackArr = this.tracks;
                        if (i3 < mp4TrackArr.length) {
                            break;
                            break;
                        }
                        if (i3 != this.firstVideoTrackIndex) {
                            trackSampleTable = mp4TrackArr[i3].sampleTable;
                            long jMaybeAdjustSeekOffset3 = maybeAdjustSeekOffset(trackSampleTable, j4, j3);
                            if (j5 != -9223372036854775807L) {
                                jMaybeAdjustSeekOffset = maybeAdjustSeekOffset(trackSampleTable, j5, jMaybeAdjustSeekOffset);
                            }
                            j3 = jMaybeAdjustSeekOffset3;
                        }
                        i3++;
                    }
                }
                SeekPoint seekPoint2 = new SeekPoint(j4, j3);
                if (j5 == -9223372036854775807L) {
                }
            }

            @Override // androidx.media3.extractor.Extractor
            /* JADX INFO: renamed from: getSniffFailureDetails, reason: merged with bridge method [inline-methods] */
            public ImmutableList<SniffFailure> mo86getSniffFailureDetails() {
                return this.lastSniffFailures;
            }

            @Deprecated
            public Mp4Extractor(int i2) {
                this(SubtitleParser.Factory.UNSUPPORTED, i2);
            }

            public Mp4Extractor(SubtitleParser.Factory factory, int i2) {
                this.subtitleParserFactory = factory;
                this.flags = i2;
                this.lastSniffFailures = ImmutableList.of();
                this.parserState = (i2 & 4) != 0 ? 3 : 0;
                this.sefReader = new SefReader();
                this.slowMotionMetadataEntries = new ArrayList();
                this.atomHeader = new ParsableByteArray(16);
                this.containerAtoms = new ArrayDeque<>();
                this.nalStartCode = new ParsableByteArray(NalUnitUtil.NAL_START_CODE);
                this.nalLength = new ParsableByteArray(4);
                this.scratch = new ParsableByteArray();
                this.sampleTrackIndex = -1;
                this.extractorOutput = ExtractorOutput.PLACEHOLDER;
                this.tracks = new Mp4Track[0];
            }

            @Override // androidx.media3.extractor.Extractor
            public void release() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ Track lambda$processMoovAtom$2(Track track) {
                return track;
            }
        }
