package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.media3.extractor.ogg.OggPageHeader;
import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UnstableApi
public final class Ac4Util {
    public static final int AC40_SYNCWORD = 44096;
    public static final int AC41_SYNCWORD = 44097;
    private static final int CHANNEL_COUNT_2 = 2;
    public static final int HEADER_SIZE_FOR_PARSER = 16;
    public static final int MAX_RATE_BYTES_PER_SECOND = 336000;
    private static final int[] SAMPLE_COUNT = {2002, DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, Constants.MINIMAL_ERROR_STATUS_CODE, Constants.MINIMAL_ERROR_STATUS_CODE, 2048};
    public static final int SAMPLE_HEADER_SIZE = 7;

    public static final class SyncFrameInfo {
        public final int bitstreamVersion;
        public final int channelCount;
        public final int frameSize;
        public final int sampleCount;
        public final int sampleRate;

        private SyncFrameInfo(int i2, int i3, int i4, int i5, int i6) {
            this.bitstreamVersion = i2;
            this.channelCount = i3;
            this.sampleRate = i4;
            this.frameSize = i5;
            this.sampleCount = i6;
        }
    }

    private Ac4Util() {
    }

    public static void getAc4SampleHeader(int i2, ParsableByteArray parsableByteArray) {
        parsableByteArray.reset(7);
        byte[] data = parsableByteArray.getData();
        data[0] = -84;
        data[1] = 64;
        data[2] = -1;
        data[3] = -1;
        data[4] = (byte) ((i2 >> 16) & OggPageHeader.MAX_SEGMENT_COUNT);
        data[5] = (byte) ((i2 >> 8) & OggPageHeader.MAX_SEGMENT_COUNT);
        data[6] = (byte) (i2 & OggPageHeader.MAX_SEGMENT_COUNT);
    }

    public static Format parseAc4AnnexEFormat(ParsableByteArray parsableByteArray, String str, String str2, @Nullable DrmInitData drmInitData) {
        parsableByteArray.skipBytes(1);
        return new Format.Builder().setId(str).setSampleMimeType("audio/ac4").setChannelCount(2).setSampleRate(((parsableByteArray.readUnsignedByte() & 32) >> 5) == 1 ? OpusUtil.SAMPLE_RATE : 44100).setDrmInitData(drmInitData).setLanguage(str2).build();
    }

    public static int parseAc4SyncframeAudioSampleCount(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int iPosition = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(iPosition);
        return parseAc4SyncframeInfo(new ParsableBitArray(bArr)).sampleCount;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static SyncFrameInfo parseAc4SyncframeInfo(ParsableBitArray parsableBitArray) {
        int i2;
        int i3;
        int bits = parsableBitArray.readBits(16);
        int bits2 = parsableBitArray.readBits(16);
        if (bits2 == 65535) {
            bits2 = parsableBitArray.readBits(24);
            i2 = 7;
        } else {
            i2 = 4;
        }
        int i4 = bits2 + i2;
        if (bits == 44097) {
            i4 += 2;
        }
        int i5 = i4;
        int bits3 = parsableBitArray.readBits(2);
        if (bits3 == 3) {
            bits3 += readVariableBits(parsableBitArray, 2);
        }
        int i6 = bits3;
        int bits4 = parsableBitArray.readBits(10);
        if (parsableBitArray.readBit() && parsableBitArray.readBits(3) > 0) {
            parsableBitArray.skipBits(2);
        }
        int i7 = parsableBitArray.readBit() ? 48000 : 44100;
        int bits5 = parsableBitArray.readBits(4);
        if (i7 == 44100 && bits5 == 13) {
            i3 = SAMPLE_COUNT[bits5];
        } else if (i7 == 48000) {
            int[] iArr = SAMPLE_COUNT;
            if (bits5 < iArr.length) {
                int i8 = iArr[bits5];
                int i9 = bits4 % 5;
                if (i9 == 1) {
                    if (bits5 != 3 || bits5 == 8) {
                        i8++;
                    }
                } else if (i9 != 2) {
                    if (i9 != 3) {
                        if (i9 == 4 && (bits5 == 3 || bits5 == 8 || bits5 == 11)) {
                            i8++;
                        }
                    } else if (bits5 != 3) {
                        i8++;
                    } else {
                        i8++;
                    }
                } else if (bits5 == 8 || bits5 == 11) {
                    i8++;
                }
                i3 = i8;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        return new SyncFrameInfo(i6, 2, i7, i5, i3);
    }

    public static int parseAc4SyncframeSize(byte[] bArr, int i2) {
        int i3 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i4 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i4 == 65535) {
            i4 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i3 = 4;
        }
        if (i2 == 44097) {
            i3 += 2;
        }
        return i4 + i3;
    }

    private static int readVariableBits(ParsableBitArray parsableBitArray, int i2) {
        int i3 = 0;
        while (true) {
            int bits = i3 + parsableBitArray.readBits(i2);
            if (!parsableBitArray.readBit()) {
                return bits;
            }
            i3 = (bits + 1) << i2;
        }
    }
}
