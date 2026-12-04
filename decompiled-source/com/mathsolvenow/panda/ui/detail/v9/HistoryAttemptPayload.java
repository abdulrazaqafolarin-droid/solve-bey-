package com.mathsolvenow.panda.ui.detail.v9;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: HistoryAttemptPayloadAssembler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0012J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0012J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJh\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u0014J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b1\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010\u0019R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u001d¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;", "", "", "streamContent", "", V9EventType.ContentSection.QUESTION_TYPE, V9EventType.ContentSection.THINKING, "feedbackState", "displayModulesJson", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "solvingData", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "questionSingleData", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "questionMultipleData", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "component7", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "component8", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;)Lcom/mathsolvenow/panda/ui/detail/v9/HistoryAttemptPayload;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getStreamContent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "getQuestionType", "c", "getThinking", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getFeedbackState", "e", "getDisplayModulesJson", "f", "Lcom/mathsolvenow/panda/ui/detail/v9/V9SolvingData;", "getSolvingData", "g", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "getQuestionSingleData", "h", "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionMultipleData;", "getQuestionMultipleData", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HistoryAttemptPayload {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String streamContent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int questionType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final String thinking;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String feedbackState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String displayModulesJson;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final V9SolvingData solvingData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final V9QuestionSingleData questionSingleData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final V9QuestionMultipleData questionMultipleData;

    public HistoryAttemptPayload(@NotNull String str, int i, @Nullable String str2, @NotNull String str3, @NotNull String str4, @Nullable V9SolvingData v9SolvingData, @Nullable V9QuestionSingleData v9QuestionSingleData, @Nullable V9QuestionMultipleData v9QuestionMultipleData) {
        Intrinsics.checkNotNullParameter(str, "streamContent");
        Intrinsics.checkNotNullParameter(str3, "feedbackState");
        Intrinsics.checkNotNullParameter(str4, "displayModulesJson");
        this.streamContent = str;
        this.questionType = i;
        this.thinking = str2;
        this.feedbackState = str3;
        this.displayModulesJson = str4;
        this.solvingData = v9SolvingData;
        this.questionSingleData = v9QuestionSingleData;
        this.questionMultipleData = v9QuestionMultipleData;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStreamContent() {
        return this.streamContent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getQuestionType() {
        return this.questionType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFeedbackState() {
        return this.feedbackState;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayModulesJson() {
        return this.displayModulesJson;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final V9SolvingData getSolvingData() {
        return this.solvingData;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final V9QuestionSingleData getQuestionSingleData() {
        return this.questionSingleData;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final V9QuestionMultipleData getQuestionMultipleData() {
        return this.questionMultipleData;
    }

    @NotNull
    public final HistoryAttemptPayload copy(@NotNull String streamContent, int questionType, @Nullable String thinking, @NotNull String feedbackState, @NotNull String displayModulesJson, @Nullable V9SolvingData solvingData, @Nullable V9QuestionSingleData questionSingleData, @Nullable V9QuestionMultipleData questionMultipleData) {
        Intrinsics.checkNotNullParameter(streamContent, "streamContent");
        Intrinsics.checkNotNullParameter(feedbackState, "feedbackState");
        Intrinsics.checkNotNullParameter(displayModulesJson, "displayModulesJson");
        return new HistoryAttemptPayload(streamContent, questionType, thinking, feedbackState, displayModulesJson, solvingData, questionSingleData, questionMultipleData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HistoryAttemptPayload)) {
            return false;
        }
        HistoryAttemptPayload historyAttemptPayload = (HistoryAttemptPayload) other;
        return Intrinsics.areEqual(this.streamContent, historyAttemptPayload.streamContent) && this.questionType == historyAttemptPayload.questionType && Intrinsics.areEqual(this.thinking, historyAttemptPayload.thinking) && Intrinsics.areEqual(this.feedbackState, historyAttemptPayload.feedbackState) && Intrinsics.areEqual(this.displayModulesJson, historyAttemptPayload.displayModulesJson) && Intrinsics.areEqual(this.solvingData, historyAttemptPayload.solvingData) && Intrinsics.areEqual(this.questionSingleData, historyAttemptPayload.questionSingleData) && Intrinsics.areEqual(this.questionMultipleData, historyAttemptPayload.questionMultipleData);
    }

    @NotNull
    public final String getDisplayModulesJson() {
        return this.displayModulesJson;
    }

    @NotNull
    public final String getFeedbackState() {
        return this.feedbackState;
    }

    @Nullable
    public final V9QuestionMultipleData getQuestionMultipleData() {
        return this.questionMultipleData;
    }

    @Nullable
    public final V9QuestionSingleData getQuestionSingleData() {
        return this.questionSingleData;
    }

    public final int getQuestionType() {
        return this.questionType;
    }

    @Nullable
    public final V9SolvingData getSolvingData() {
        return this.solvingData;
    }

    @NotNull
    public final String getStreamContent() {
        return this.streamContent;
    }

    @Nullable
    public final String getThinking() {
        return this.thinking;
    }

    public int hashCode() {
        int iHashCode = ((this.streamContent.hashCode() * 31) + Integer.hashCode(this.questionType)) * 31;
        String str = this.thinking;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.feedbackState.hashCode()) * 31) + this.displayModulesJson.hashCode()) * 31;
        V9SolvingData v9SolvingData = this.solvingData;
        int iHashCode3 = (iHashCode2 + (v9SolvingData == null ? 0 : v9SolvingData.hashCode())) * 31;
        V9QuestionSingleData v9QuestionSingleData = this.questionSingleData;
        int iHashCode4 = (iHashCode3 + (v9QuestionSingleData == null ? 0 : v9QuestionSingleData.hashCode())) * 31;
        V9QuestionMultipleData v9QuestionMultipleData = this.questionMultipleData;
        return iHashCode4 + (v9QuestionMultipleData != null ? v9QuestionMultipleData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HistoryAttemptPayload(streamContent=" + this.streamContent + ", questionType=" + this.questionType + ", thinking=" + this.thinking + ", feedbackState=" + this.feedbackState + ", displayModulesJson=" + this.displayModulesJson + ", solvingData=" + this.solvingData + ", questionSingleData=" + this.questionSingleData + ", questionMultipleData=" + this.questionMultipleData + ")";
    }
}
