package com.mathsolvenow.panda.ui.detail.v9.media;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VisualAnnotationModels.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;", "", "", "id", "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;", "boundingBox", "referenceText", "", "imageIndex", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;", "component3", "component4", "()I", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;Ljava/lang/String;I)Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationBoundingBox;", "getBoundingBox", "c", "getReferenceText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getImageIndex", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VisualAnnotationItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final VisualAnnotationBoundingBox boundingBox;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String referenceText;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int imageIndex;

    public VisualAnnotationItem(@NotNull String str, @NotNull VisualAnnotationBoundingBox visualAnnotationBoundingBox, @NotNull String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(visualAnnotationBoundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(str2, "referenceText");
        this.id = str;
        this.boundingBox = visualAnnotationBoundingBox;
        this.referenceText = str2;
        this.imageIndex = i;
    }

    public static /* synthetic */ VisualAnnotationItem copy$default(VisualAnnotationItem visualAnnotationItem, String str, VisualAnnotationBoundingBox visualAnnotationBoundingBox, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = visualAnnotationItem.id;
        }
        if ((i2 & 2) != 0) {
            visualAnnotationBoundingBox = visualAnnotationItem.boundingBox;
        }
        if ((i2 & 4) != 0) {
            str2 = visualAnnotationItem.referenceText;
        }
        if ((i2 & 8) != 0) {
            i = visualAnnotationItem.imageIndex;
        }
        return visualAnnotationItem.copy(str, visualAnnotationBoundingBox, str2, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final VisualAnnotationBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReferenceText() {
        return this.referenceText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getImageIndex() {
        return this.imageIndex;
    }

    @NotNull
    public final VisualAnnotationItem copy(@NotNull String id, @NotNull VisualAnnotationBoundingBox boundingBox, @NotNull String referenceText, int imageIndex) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(boundingBox, "boundingBox");
        Intrinsics.checkNotNullParameter(referenceText, "referenceText");
        return new VisualAnnotationItem(id, boundingBox, referenceText, imageIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualAnnotationItem)) {
            return false;
        }
        VisualAnnotationItem visualAnnotationItem = (VisualAnnotationItem) other;
        return Intrinsics.areEqual(this.id, visualAnnotationItem.id) && Intrinsics.areEqual(this.boundingBox, visualAnnotationItem.boundingBox) && Intrinsics.areEqual(this.referenceText, visualAnnotationItem.referenceText) && this.imageIndex == visualAnnotationItem.imageIndex;
    }

    @NotNull
    public final VisualAnnotationBoundingBox getBoundingBox() {
        return this.boundingBox;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getImageIndex() {
        return this.imageIndex;
    }

    @NotNull
    public final String getReferenceText() {
        return this.referenceText;
    }

    public int hashCode() {
        return (((((this.id.hashCode() * 31) + this.boundingBox.hashCode()) * 31) + this.referenceText.hashCode()) * 31) + Integer.hashCode(this.imageIndex);
    }

    @NotNull
    public String toString() {
        return "VisualAnnotationItem(id=" + this.id + ", boundingBox=" + this.boundingBox + ", referenceText=" + this.referenceText + ", imageIndex=" + this.imageIndex + ")";
    }
}
