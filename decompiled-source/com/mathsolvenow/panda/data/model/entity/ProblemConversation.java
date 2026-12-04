package com.mathsolvenow.panda.data.model.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProblemMessage.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Entity(foreignKeys = {@ForeignKey(childColumns = {"question_id"}, entity = SolvedProblem.class, onDelete = 5, parentColumns = {"question_id"})}, indices = {@Index({"question_id"}), @Index({"answerId"})}, tableName = "problem_conversation")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000b\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jt\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "", "id", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "answerId", "conversationTime", "stepKey", "stepContent", "stepType", "stepSequence", "", "stepTitle", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()J", "getQuestionId", "()Ljava/lang/String;", "getAnswerId", "getConversationTime", "getStepKey", "getStepContent", "getStepType", "getStepSequence", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStepTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/mathsolvenow/panda/data/model/entity/ProblemConversation;", "equals", "", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProblemConversation {

    @Nullable
    private final String answerId;

    @NotNull
    private final String conversationTime;

    @PrimaryKey(autoGenerate = true)
    private final long id;

    @ColumnInfo(name = "question_id")
    @NotNull
    private final String questionId;

    @Nullable
    private final String stepContent;

    @Nullable
    private final String stepKey;

    @Nullable
    private final Integer stepSequence;

    @Nullable
    private final String stepTitle;

    @Nullable
    private final String stepType;

    public ProblemConversation(long j, @NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Integer num, @Nullable String str7) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "conversationTime");
        this.id = j;
        this.questionId = str;
        this.answerId = str2;
        this.conversationTime = str3;
        this.stepKey = str4;
        this.stepContent = str5;
        this.stepType = str6;
        this.stepSequence = num;
        this.stepTitle = str7;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getConversationTime() {
        return this.conversationTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStepKey() {
        return this.stepKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStepContent() {
        return this.stepContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStepType() {
        return this.stepType;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getStepSequence() {
        return this.stepSequence;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStepTitle() {
        return this.stepTitle;
    }

    @NotNull
    public final ProblemConversation copy(long id, @NotNull String questionId, @Nullable String answerId, @NotNull String conversationTime, @Nullable String stepKey, @Nullable String stepContent, @Nullable String stepType, @Nullable Integer stepSequence, @Nullable String stepTitle) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(conversationTime, "conversationTime");
        return new ProblemConversation(id, questionId, answerId, conversationTime, stepKey, stepContent, stepType, stepSequence, stepTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProblemConversation)) {
            return false;
        }
        ProblemConversation problemConversation = (ProblemConversation) other;
        return this.id == problemConversation.id && Intrinsics.areEqual(this.questionId, problemConversation.questionId) && Intrinsics.areEqual(this.answerId, problemConversation.answerId) && Intrinsics.areEqual(this.conversationTime, problemConversation.conversationTime) && Intrinsics.areEqual(this.stepKey, problemConversation.stepKey) && Intrinsics.areEqual(this.stepContent, problemConversation.stepContent) && Intrinsics.areEqual(this.stepType, problemConversation.stepType) && Intrinsics.areEqual(this.stepSequence, problemConversation.stepSequence) && Intrinsics.areEqual(this.stepTitle, problemConversation.stepTitle);
    }

    @Nullable
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getConversationTime() {
        return this.conversationTime;
    }

    public final long getId() {
        return this.id;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    public final String getStepContent() {
        return this.stepContent;
    }

    @Nullable
    public final String getStepKey() {
        return this.stepKey;
    }

    @Nullable
    public final Integer getStepSequence() {
        return this.stepSequence;
    }

    @Nullable
    public final String getStepTitle() {
        return this.stepTitle;
    }

    @Nullable
    public final String getStepType() {
        return this.stepType;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.id) * 31) + this.questionId.hashCode()) * 31;
        String str = this.answerId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.conversationTime.hashCode()) * 31;
        String str2 = this.stepKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stepContent;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.stepType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.stepSequence;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.stepTitle;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProblemConversation(id=" + this.id + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", conversationTime=" + this.conversationTime + ", stepKey=" + this.stepKey + ", stepContent=" + this.stepContent + ", stepType=" + this.stepType + ", stepSequence=" + this.stepSequence + ", stepTitle=" + this.stepTitle + ")";
    }

    public /* synthetic */ ProblemConversation(long j, String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, (i & 4) != 0 ? null : str2, str3, str4, str5, str6, num, str7);
    }
}
