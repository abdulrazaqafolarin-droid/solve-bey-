package com.mathsolvenow.panda.app.speech;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SpeechFallbackRecording.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechFallbackRecording;", "Ljava/io/Closeable;", "Ljava/io/File;", "file", "<init>", "(Ljava/io/File;)V", "", "buffer", "", "length", "", "write", "([BI)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Ljava/io/RandomAccessFile;", "a", "Ljava/io/RandomAccessFile;", "output", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "bytes", "", "c", "Z", "closed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechFallbackRecording.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechFallbackRecording.kt\ncom/mathsolvenow/panda/app/speech/SpeechFallbackRecording\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,54:1\n1#2:55\n*E\n"})
public final class SpeechFallbackRecording implements Closeable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RandomAccessFile output;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int bytes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean closed;

    public SpeechFallbackRecording(@NotNull File file) throws Exception {
        Intrinsics.checkNotNullParameter(file, "file");
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
        this.output = randomAccessFile;
        try {
            randomAccessFile.setLength(0L);
            randomAccessFile.write(new byte[44]);
        } catch (Exception e) {
            try {
                Result.Companion companion = Result.Companion;
                this.output.close();
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            throw e;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        RandomAccessFile randomAccessFile = this.output;
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.writeBytes("RIFF");
            randomAccessFile.writeInt(Integer.reverseBytes(this.bytes + 36));
            randomAccessFile.writeBytes("WAVEfmt ");
            randomAccessFile.writeInt(Integer.reverseBytes(16));
            randomAccessFile.writeShort(Short.reverseBytes((short) 1));
            randomAccessFile.writeShort(Short.reverseBytes((short) 1));
            randomAccessFile.writeInt(Integer.reverseBytes(16000));
            randomAccessFile.writeInt(Integer.reverseBytes(32000));
            randomAccessFile.writeShort(Short.reverseBytes((short) 2));
            randomAccessFile.writeShort(Short.reverseBytes((short) 16));
            randomAccessFile.writeBytes(DataSchemeDataSource.SCHEME_DATA);
            randomAccessFile.writeInt(Integer.reverseBytes(this.bytes));
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(randomAccessFile, (Throwable) null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public final void write(@NotNull byte[] buffer, int length) throws IOException {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (this.closed) {
            throw new IllegalStateException("Check failed.");
        }
        if (length < 0 || length > buffer.length) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.bytes + length > 3840000) {
            throw new IllegalStateException("Tutor recording too long");
        }
        this.output.write(buffer, 0, length);
        this.bytes += length;
    }
}
