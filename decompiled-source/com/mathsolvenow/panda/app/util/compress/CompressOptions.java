package com.mathsolvenow.panda.app.util.compress;

import android.graphics.Bitmap;
import com.mathsolvenow.libbase.KtxKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageCompressor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJf\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÖ\u0001¢\u0006\u0004\b \u0010\u001dJ\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0012J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010'\u001a\u0004\b4\u0010\u0012R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001bR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001d¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "", "", "targetMaxWidth", "targetMaxHeight", "", "targetMaxBytes", "", "qualitySteps", "ignoreBelowBytes", "maxParallelism", "Landroid/graphics/Bitmap$CompressFormat;", "format", "", "targetDir", "<init>", "(IIJLjava/util/List;JILandroid/graphics/Bitmap$CompressFormat;Ljava/lang/String;)V", "component1", "()I", "component2", "component3", "()J", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "()Landroid/graphics/Bitmap$CompressFormat;", "component8", "()Ljava/lang/String;", "copy", "(IIJLjava/util/List;JILandroid/graphics/Bitmap$CompressFormat;Ljava/lang/String;)Lcom/mathsolvenow/panda/app/util/compress/CompressOptions;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getTargetMaxWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getTargetMaxHeight", "c", "J", "getTargetMaxBytes", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "getQualitySteps", "e", "getIgnoreBelowBytes", "f", "getMaxParallelism", "g", "Landroid/graphics/Bitmap$CompressFormat;", "getFormat", "h", "Ljava/lang/String;", "getTargetDir", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CompressOptions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int targetMaxWidth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int targetMaxHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long targetMaxBytes;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> qualitySteps;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long ignoreBelowBytes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int maxParallelism;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Bitmap.CompressFormat format;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String targetDir;

    public CompressOptions() {
        this(0, 0, 0L, null, 0L, 0, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTargetMaxWidth() {
        return this.targetMaxWidth;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTargetMaxHeight() {
        return this.targetMaxHeight;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTargetMaxBytes() {
        return this.targetMaxBytes;
    }

    @NotNull
    public final List<Integer> component4() {
        return this.qualitySteps;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getIgnoreBelowBytes() {
        return this.ignoreBelowBytes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxParallelism() {
        return this.maxParallelism;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Bitmap.CompressFormat getFormat() {
        return this.format;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTargetDir() {
        return this.targetDir;
    }

    @NotNull
    public final CompressOptions copy(int targetMaxWidth, int targetMaxHeight, long targetMaxBytes, @NotNull List<Integer> qualitySteps, long ignoreBelowBytes, int maxParallelism, @NotNull Bitmap.CompressFormat format, @NotNull String targetDir) {
        Intrinsics.checkNotNullParameter(qualitySteps, "qualitySteps");
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        return new CompressOptions(targetMaxWidth, targetMaxHeight, targetMaxBytes, qualitySteps, ignoreBelowBytes, maxParallelism, format, targetDir);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompressOptions)) {
            return false;
        }
        CompressOptions compressOptions = (CompressOptions) other;
        return this.targetMaxWidth == compressOptions.targetMaxWidth && this.targetMaxHeight == compressOptions.targetMaxHeight && this.targetMaxBytes == compressOptions.targetMaxBytes && Intrinsics.areEqual(this.qualitySteps, compressOptions.qualitySteps) && this.ignoreBelowBytes == compressOptions.ignoreBelowBytes && this.maxParallelism == compressOptions.maxParallelism && this.format == compressOptions.format && Intrinsics.areEqual(this.targetDir, compressOptions.targetDir);
    }

    @NotNull
    public final Bitmap.CompressFormat getFormat() {
        return this.format;
    }

    public final long getIgnoreBelowBytes() {
        return this.ignoreBelowBytes;
    }

    public final int getMaxParallelism() {
        return this.maxParallelism;
    }

    @NotNull
    public final List<Integer> getQualitySteps() {
        return this.qualitySteps;
    }

    @NotNull
    public final String getTargetDir() {
        return this.targetDir;
    }

    public final long getTargetMaxBytes() {
        return this.targetMaxBytes;
    }

    public final int getTargetMaxHeight() {
        return this.targetMaxHeight;
    }

    public final int getTargetMaxWidth() {
        return this.targetMaxWidth;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.targetMaxWidth) * 31) + Integer.hashCode(this.targetMaxHeight)) * 31) + Long.hashCode(this.targetMaxBytes)) * 31) + this.qualitySteps.hashCode()) * 31) + Long.hashCode(this.ignoreBelowBytes)) * 31) + Integer.hashCode(this.maxParallelism)) * 31) + this.format.hashCode()) * 31) + this.targetDir.hashCode();
    }

    @NotNull
    public String toString() {
        return "CompressOptions(targetMaxWidth=" + this.targetMaxWidth + ", targetMaxHeight=" + this.targetMaxHeight + ", targetMaxBytes=" + this.targetMaxBytes + ", qualitySteps=" + this.qualitySteps + ", ignoreBelowBytes=" + this.ignoreBelowBytes + ", maxParallelism=" + this.maxParallelism + ", format=" + this.format + ", targetDir=" + this.targetDir + ")";
    }

    public CompressOptions(int i, int i2, long j, @NotNull List<Integer> list, long j2, int i3, @NotNull Bitmap.CompressFormat compressFormat, @NotNull String str) {
        Intrinsics.checkNotNullParameter(list, "qualitySteps");
        Intrinsics.checkNotNullParameter(compressFormat, "format");
        Intrinsics.checkNotNullParameter(str, "targetDir");
        this.targetMaxWidth = i;
        this.targetMaxHeight = i2;
        this.targetMaxBytes = j;
        this.qualitySteps = list;
        this.ignoreBelowBytes = j2;
        this.maxParallelism = i3;
        this.format = compressFormat;
        this.targetDir = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CompressOptions(int i, int i2, long j, List list, long j2, int i3, Bitmap.CompressFormat compressFormat, String str, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        int i5 = (i4 & 1) != 0 ? 1600 : i;
        int i6 = (i4 & 2) == 0 ? i2 : 1600;
        long j3 = (i4 & 4) != 0 ? 819200L : j;
        List listListOf = (i4 & 8) != 0 ? CollectionsKt.listOf(new Integer[]{85, 80, 75, 70}) : list;
        long j4 = (i4 & 16) != 0 ? 102400L : j2;
        int i7 = (i4 & 32) != 0 ? 3 : i3;
        Bitmap.CompressFormat compressFormat2 = (i4 & 64) != 0 ? Bitmap.CompressFormat.JPEG : compressFormat;
        if ((i4 & 128) != 0) {
            str2 = KtxKt.getAppContext().getCacheDir().getAbsolutePath() + File.separator + ImageCompressManager.COMPRESS_PATH;
        } else {
            str2 = str;
        }
        this(i5, i6, j3, listListOf, j4, i7, compressFormat2, str2);
    }
}
