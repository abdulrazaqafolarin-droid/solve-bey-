package com.mathsolvenow.panda.ui.multiphoto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MultiPhotoItem.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J:\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0007\u0010\u0010¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "", "", "id", "originalPath", "croppedPath", "", "isFirstPhoto", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDisplayPath", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/mathsolvenow/panda/ui/multiphoto/MultiPhotoItem;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOriginalPath", "c", "getCroppedPath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MultiPhotoItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String originalPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String croppedPath;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isFirstPhoto;

    public MultiPhotoItem(@NotNull String str, @NotNull String str2, @Nullable String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "originalPath");
        this.id = str;
        this.originalPath = str2;
        this.croppedPath = str3;
        this.isFirstPhoto = z;
    }

    public static /* synthetic */ MultiPhotoItem copy$default(MultiPhotoItem multiPhotoItem, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = multiPhotoItem.id;
        }
        if ((i & 2) != 0) {
            str2 = multiPhotoItem.originalPath;
        }
        if ((i & 4) != 0) {
            str3 = multiPhotoItem.croppedPath;
        }
        if ((i & 8) != 0) {
            z = multiPhotoItem.isFirstPhoto;
        }
        return multiPhotoItem.copy(str, str2, str3, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOriginalPath() {
        return this.originalPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCroppedPath() {
        return this.croppedPath;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsFirstPhoto() {
        return this.isFirstPhoto;
    }

    @NotNull
    public final MultiPhotoItem copy(@NotNull String id, @NotNull String originalPath, @Nullable String croppedPath, boolean isFirstPhoto) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        return new MultiPhotoItem(id, originalPath, croppedPath, isFirstPhoto);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPhotoItem)) {
            return false;
        }
        MultiPhotoItem multiPhotoItem = (MultiPhotoItem) other;
        return Intrinsics.areEqual(this.id, multiPhotoItem.id) && Intrinsics.areEqual(this.originalPath, multiPhotoItem.originalPath) && Intrinsics.areEqual(this.croppedPath, multiPhotoItem.croppedPath) && this.isFirstPhoto == multiPhotoItem.isFirstPhoto;
    }

    @Nullable
    public final String getCroppedPath() {
        return this.croppedPath;
    }

    @NotNull
    public final String getDisplayPath() {
        String str = this.croppedPath;
        return str == null ? this.originalPath : str;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getOriginalPath() {
        return this.originalPath;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.originalPath.hashCode()) * 31;
        String str = this.croppedPath;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isFirstPhoto);
    }

    public final boolean isFirstPhoto() {
        return this.isFirstPhoto;
    }

    @NotNull
    public String toString() {
        return "MultiPhotoItem(id=" + this.id + ", originalPath=" + this.originalPath + ", croppedPath=" + this.croppedPath + ", isFirstPhoto=" + this.isFirstPhoto + ")";
    }

    public /* synthetic */ MultiPhotoItem(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? false : z);
    }
}
