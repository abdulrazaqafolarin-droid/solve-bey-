package com.mathsolvenow.panda.ui.studyset;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetCreationPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "input", "", "startedAt", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;J)V", "component1", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "component2", "()J", "copy", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;J)Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationAttempt;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetCreationInput;", "getInput", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "getStartedAt", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StudySetCreationAttempt {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @SerializedName("input")
    @NotNull
    private final StudySetCreationInput input;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @SerializedName("startedAt")
    private final long startedAt;

    public StudySetCreationAttempt(@NotNull StudySetCreationInput studySetCreationInput, long j) {
        Intrinsics.checkNotNullParameter(studySetCreationInput, "input");
        this.input = studySetCreationInput;
        this.startedAt = j;
    }

    public static /* synthetic */ StudySetCreationAttempt copy$default(StudySetCreationAttempt studySetCreationAttempt, StudySetCreationInput studySetCreationInput, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            studySetCreationInput = studySetCreationAttempt.input;
        }
        if ((i & 2) != 0) {
            j = studySetCreationAttempt.startedAt;
        }
        return studySetCreationAttempt.copy(studySetCreationInput, j);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StudySetCreationInput getInput() {
        return this.input;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getStartedAt() {
        return this.startedAt;
    }

    @NotNull
    public final StudySetCreationAttempt copy(@NotNull StudySetCreationInput input, long startedAt) {
        Intrinsics.checkNotNullParameter(input, "input");
        return new StudySetCreationAttempt(input, startedAt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StudySetCreationAttempt)) {
            return false;
        }
        StudySetCreationAttempt studySetCreationAttempt = (StudySetCreationAttempt) other;
        return Intrinsics.areEqual(this.input, studySetCreationAttempt.input) && this.startedAt == studySetCreationAttempt.startedAt;
    }

    @NotNull
    public final StudySetCreationInput getInput() {
        return this.input;
    }

    public final long getStartedAt() {
        return this.startedAt;
    }

    public int hashCode() {
        return (this.input.hashCode() * 31) + Long.hashCode(this.startedAt);
    }

    @NotNull
    public String toString() {
        return "StudySetCreationAttempt(input=" + this.input + ", startedAt=" + this.startedAt + ")";
    }
}
