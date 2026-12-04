package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000e¨\u0006%"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "", "", RewardPlus.NAME, "", "purposes", "entrance", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationResource;", "resources", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getPurposes", "c", "getEntrance", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getResources", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StudySetCreationInput {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName(RewardPlus.NAME)
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("purposes")
    @NotNull
    private final List<String> purposes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @SerializedName("entrance")
    @NotNull
    private final String entrance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @SerializedName("resources")
    @NotNull
    private final List<StudySetCreationResource> resources;

    public StudySetCreationInput(@NotNull String str, @NotNull List<String> list, @NotNull String str2, @NotNull List<StudySetCreationResource> list2) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(list, "purposes");
        Intrinsics.checkNotNullParameter(str2, "entrance");
        Intrinsics.checkNotNullParameter(list2, "resources");
        this.name = str;
        this.purposes = list;
        this.entrance = str2;
        this.resources = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StudySetCreationInput copy$default(StudySetCreationInput studySetCreationInput, String str, List list, String str2, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = studySetCreationInput.name;
        }
        if ((i & 2) != 0) {
            list = studySetCreationInput.purposes;
        }
        if ((i & 4) != 0) {
            str2 = studySetCreationInput.entrance;
        }
        if ((i & 8) != 0) {
            list2 = studySetCreationInput.resources;
        }
        return studySetCreationInput.copy(str, list, str2, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<String> component2() {
        return this.purposes;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntrance() {
        return this.entrance;
    }

    @NotNull
    public final List<StudySetCreationResource> component4() {
        return this.resources;
    }

    @NotNull
    public final StudySetCreationInput copy(@NotNull String name, @NotNull List<String> purposes, @NotNull String entrance, @NotNull List<StudySetCreationResource> resources) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(purposes, "purposes");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(resources, "resources");
        return new StudySetCreationInput(name, purposes, entrance, resources);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudySetCreationInput)) {
            return false;
        }
        StudySetCreationInput studySetCreationInput = (StudySetCreationInput) other;
        return Intrinsics.areEqual(this.name, studySetCreationInput.name) && Intrinsics.areEqual(this.purposes, studySetCreationInput.purposes) && Intrinsics.areEqual(this.entrance, studySetCreationInput.entrance) && Intrinsics.areEqual(this.resources, studySetCreationInput.resources);
    }

    @NotNull
    public final String getEntrance() {
        return this.entrance;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<String> getPurposes() {
        return this.purposes;
    }

    @NotNull
    public final List<StudySetCreationResource> getResources() {
        return this.resources;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.purposes.hashCode()) * 31) + this.entrance.hashCode()) * 31) + this.resources.hashCode();
    }

    @NotNull
    public String toString() {
        return "StudySetCreationInput(name=" + this.name + ", purposes=" + this.purposes + ", entrance=" + this.entrance + ", resources=" + this.resources + ")";
    }
}
