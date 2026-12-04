package com.mathsolvenow.panda.ui.studyset;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b&\b\u0080\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJL\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010 \u001a\u0004\b.\u0010\u000f¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "", "", "handle", RewardPlus.NAME, "", "image", "", "size", "", "version", "mime", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()J", "component5", "()I", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationMaterial;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getHandle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getName", "c", "Z", "getImage", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "J", "getSize", "e", "I", "getVersion", "f", "getMime", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StudySetCreationMaterial {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String handle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean image;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int version;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mime;

    public StudySetCreationMaterial(@NotNull String str, @NotNull String str2, boolean z, long j, int i, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "handle");
        Intrinsics.checkNotNullParameter(str2, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(str3, "mime");
        this.handle = str;
        this.name = str2;
        this.image = z;
        this.size = j;
        this.version = i;
        this.mime = str3;
    }

    public static /* synthetic */ StudySetCreationMaterial copy$default(StudySetCreationMaterial studySetCreationMaterial, String str, String str2, boolean z, long j, int i, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = studySetCreationMaterial.handle;
        }
        if ((i2 & 2) != 0) {
            str2 = studySetCreationMaterial.name;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            z = studySetCreationMaterial.image;
        }
        boolean z2 = z;
        if ((i2 & 8) != 0) {
            j = studySetCreationMaterial.size;
        }
        long j2 = j;
        if ((i2 & 16) != 0) {
            i = studySetCreationMaterial.version;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str3 = studySetCreationMaterial.mime;
        }
        return studySetCreationMaterial.copy(str, str4, z2, j2, i3, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHandle() {
        return this.handle;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMime() {
        return this.mime;
    }

    @NotNull
    public final StudySetCreationMaterial copy(@NotNull String handle, @NotNull String name, boolean image, long size, int version, @NotNull String mime) {
        Intrinsics.checkNotNullParameter(handle, "handle");
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(mime, "mime");
        return new StudySetCreationMaterial(handle, name, image, size, version, mime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudySetCreationMaterial)) {
            return false;
        }
        StudySetCreationMaterial studySetCreationMaterial = (StudySetCreationMaterial) other;
        return Intrinsics.areEqual(this.handle, studySetCreationMaterial.handle) && Intrinsics.areEqual(this.name, studySetCreationMaterial.name) && this.image == studySetCreationMaterial.image && this.size == studySetCreationMaterial.size && this.version == studySetCreationMaterial.version && Intrinsics.areEqual(this.mime, studySetCreationMaterial.mime);
    }

    @NotNull
    public final String getHandle() {
        return this.handle;
    }

    public final boolean getImage() {
        return this.image;
    }

    @NotNull
    public final String getMime() {
        return this.mime;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getSize() {
        return this.size;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((this.handle.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.image)) * 31) + Long.hashCode(this.size)) * 31) + Integer.hashCode(this.version)) * 31) + this.mime.hashCode();
    }

    @NotNull
    public String toString() {
        return "StudySetCreationMaterial(handle=" + this.handle + ", name=" + this.name + ", image=" + this.image + ", size=" + this.size + ", version=" + this.version + ", mime=" + this.mime + ")";
    }

    public /* synthetic */ StudySetCreationMaterial(String str, String str2, boolean z, long j, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, j, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? "" : str3);
    }
}
