package com.mathsolvenow.panda.ui.detail.v9.media;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\n¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;", "", "", "xMin", "yMin", "xMax", "yMax", "<init>", "(FFFF)V", "component1", "()F", "component2", "component3", "component4", "copy", "(FFFF)Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getXMin", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getYMin", "c", "getXMax", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getYMax", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisualAnnotationBoundingBox {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final float xMin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final float yMin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final float xMax;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final float yMax;

    public VisualAnnotationBoundingBox(float f, float f2, float f3, float f4) {
        this.xMin = f;
        this.yMin = f2;
        this.xMax = f3;
        this.yMax = f4;
    }

    public static /* synthetic */ VisualAnnotationBoundingBox copy$default(VisualAnnotationBoundingBox visualAnnotationBoundingBox, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = visualAnnotationBoundingBox.xMin;
        }
        if ((i & 2) != 0) {
            f2 = visualAnnotationBoundingBox.yMin;
        }
        if ((i & 4) != 0) {
            f3 = visualAnnotationBoundingBox.xMax;
        }
        if ((i & 8) != 0) {
            f4 = visualAnnotationBoundingBox.yMax;
        }
        return visualAnnotationBoundingBox.copy(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final float getXMin() {
        return this.xMin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getYMin() {
        return this.yMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getXMax() {
        return this.xMax;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getYMax() {
        return this.yMax;
    }

    @NotNull
    public final VisualAnnotationBoundingBox copy(float xMin, float yMin, float xMax, float yMax) {
        return new VisualAnnotationBoundingBox(xMin, yMin, xMax, yMax);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualAnnotationBoundingBox)) {
            return false;
        }
        VisualAnnotationBoundingBox visualAnnotationBoundingBox = (VisualAnnotationBoundingBox) other;
        return Float.compare(this.xMin, visualAnnotationBoundingBox.xMin) == 0 && Float.compare(this.yMin, visualAnnotationBoundingBox.yMin) == 0 && Float.compare(this.xMax, visualAnnotationBoundingBox.xMax) == 0 && Float.compare(this.yMax, visualAnnotationBoundingBox.yMax) == 0;
    }

    public final float getXMax() {
        return this.xMax;
    }

    public final float getXMin() {
        return this.xMin;
    }

    public final float getYMax() {
        return this.yMax;
    }

    public final float getYMin() {
        return this.yMin;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.xMin) * 31) + Float.hashCode(this.yMin)) * 31) + Float.hashCode(this.xMax)) * 31) + Float.hashCode(this.yMax);
    }

    @NotNull
    public String toString() {
        return "VisualAnnotationBoundingBox(xMin=" + this.xMin + ", yMin=" + this.yMin + ", xMax=" + this.xMax + ", yMax=" + this.yMax + ")";
    }
}
