package com.mathsolvenow.panda.ui.detail;

import androidx.fragment.app.FragmentActivity;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.dialog.SubmitListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ReAnswerEntryView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0016R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0018R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\r\u0010\u001a¨\u00063"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;", "", "Landroidx/fragment/app/FragmentActivity;", "host", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "submitListener", "Lkotlin/Function0;", "", "getAttemptsCount", "", "isLegacyData", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;Lkotlin/jvm/functions/Function0;Z)V", "component1", "()Landroidx/fragment/app/FragmentActivity;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "component5", "()Lkotlin/jvm/functions/Function0;", "component6", "()Z", "copy", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;Lkotlin/jvm/functions/Function0;Z)Lcom/mathsolvenow/panda/ui/detail/ReAnswerConfig;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/fragment/app/FragmentActivity;", "getHost", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getQuestionId", "c", "getAnswerId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/ui/dialog/SubmitListener;", "getSubmitListener", "e", "Lkotlin/jvm/functions/Function0;", "getGetAttemptsCount", "f", "Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ReAnswerConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final FragmentActivity host;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String questionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String answerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final SubmitListener submitListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Integer> getAttemptsCount;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isLegacyData;

    public ReAnswerConfig(@NotNull FragmentActivity fragmentActivity, @NotNull String str, @NotNull String str2, @NotNull SubmitListener submitListener, @NotNull Function0<Integer> function0, boolean z) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "host");
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        Intrinsics.checkNotNullParameter(function0, "getAttemptsCount");
        this.host = fragmentActivity;
        this.questionId = str;
        this.answerId = str2;
        this.submitListener = submitListener;
        this.getAttemptsCount = function0;
        this.isLegacyData = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReAnswerConfig copy$default(ReAnswerConfig reAnswerConfig, FragmentActivity fragmentActivity, String str, String str2, SubmitListener submitListener, Function0 function0, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            fragmentActivity = reAnswerConfig.host;
        }
        if ((i & 2) != 0) {
            str = reAnswerConfig.questionId;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = reAnswerConfig.answerId;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            submitListener = reAnswerConfig.submitListener;
        }
        SubmitListener submitListener2 = submitListener;
        if ((i & 16) != 0) {
            function0 = reAnswerConfig.getAttemptsCount;
        }
        Function0 function1 = function0;
        if ((i & 32) != 0) {
            z = reAnswerConfig.isLegacyData;
        }
        return reAnswerConfig.copy(fragmentActivity, str3, str4, submitListener2, function1, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FragmentActivity getHost() {
        return this.host;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SubmitListener getSubmitListener() {
        return this.submitListener;
    }

    @NotNull
    public final Function0<Integer> component5() {
        return this.getAttemptsCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsLegacyData() {
        return this.isLegacyData;
    }

    @NotNull
    public final ReAnswerConfig copy(@NotNull FragmentActivity host, @NotNull String questionId, @NotNull String answerId, @NotNull SubmitListener submitListener, @NotNull Function0<Integer> getAttemptsCount, boolean isLegacyData) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(submitListener, "submitListener");
        Intrinsics.checkNotNullParameter(getAttemptsCount, "getAttemptsCount");
        return new ReAnswerConfig(host, questionId, answerId, submitListener, getAttemptsCount, isLegacyData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReAnswerConfig)) {
            return false;
        }
        ReAnswerConfig reAnswerConfig = (ReAnswerConfig) other;
        return Intrinsics.areEqual(this.host, reAnswerConfig.host) && Intrinsics.areEqual(this.questionId, reAnswerConfig.questionId) && Intrinsics.areEqual(this.answerId, reAnswerConfig.answerId) && Intrinsics.areEqual(this.submitListener, reAnswerConfig.submitListener) && Intrinsics.areEqual(this.getAttemptsCount, reAnswerConfig.getAttemptsCount) && this.isLegacyData == reAnswerConfig.isLegacyData;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final Function0<Integer> getGetAttemptsCount() {
        return this.getAttemptsCount;
    }

    @NotNull
    public final FragmentActivity getHost() {
        return this.host;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final SubmitListener getSubmitListener() {
        return this.submitListener;
    }

    public int hashCode() {
        return (((((((((this.host.hashCode() * 31) + this.questionId.hashCode()) * 31) + this.answerId.hashCode()) * 31) + this.submitListener.hashCode()) * 31) + this.getAttemptsCount.hashCode()) * 31) + Boolean.hashCode(this.isLegacyData);
    }

    public final boolean isLegacyData() {
        return this.isLegacyData;
    }

    @NotNull
    public String toString() {
        return "ReAnswerConfig(host=" + this.host + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", submitListener=" + this.submitListener + ", getAttemptsCount=" + this.getAttemptsCount + ", isLegacyData=" + this.isLegacyData + ")";
    }

    public /* synthetic */ ReAnswerConfig(FragmentActivity fragmentActivity, String str, String str2, SubmitListener submitListener, Function0 function0, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, str, str2, submitListener, function0, (i & 32) != 0 ? false : z);
    }
}
