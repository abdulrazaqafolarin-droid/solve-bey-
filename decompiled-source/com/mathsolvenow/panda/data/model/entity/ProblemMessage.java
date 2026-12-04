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
@Entity(foreignKeys = {@ForeignKey(childColumns = {"pm_conversationId"}, entity = ProblemConversation.class, onDelete = 5, parentColumns = {"id"}), @ForeignKey(childColumns = {"pm_question_id"}, entity = SolvedProblem.class, onDelete = 5, parentColumns = {"question_id"})}, indices = {@Index({"pm_conversationId"}), @Index({"pm_question_id"}), @Index({"pm_answer_id"})}, tableName = "problem_message")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0006HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\nHÆ\u0003J\t\u00106\u001a\u00020\u0006HÆ\u0003J\t\u00107\u001a\u00020\nHÆ\u0003J\t\u00108\u001a\u00020\nHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010'J\u0098\u0001\u0010=\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\nHÖ\u0001J\t\u0010C\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u001e\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001e\"\u0004\b%\u0010 R\"\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0015R\"\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b,\u0010'\"\u0004\b-\u0010)R\"\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)¨\u0006D"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "", "id", "", "conversationId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "answerId", "content", "msgType", "", "role", "status", "localStatus", "command", "timestamp", "feedback", "viewLength", "<init>", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/Integer;JLjava/lang/Integer;Ljava/lang/Integer;)V", "getId", "()J", "getConversationId", "getQuestionId", "()Ljava/lang/String;", "getAnswerId", "getContent", "setContent", "(Ljava/lang/String;)V", "getMsgType", "()I", "setMsgType", "(I)V", "getRole", "getStatus", "setStatus", "getLocalStatus", "setLocalStatus", "getCommand", "()Ljava/lang/Integer;", "setCommand", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTimestamp", "getFeedback", "setFeedback", "getViewLength", "setViewLength", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IILjava/lang/Integer;JLjava/lang/Integer;Ljava/lang/Integer;)Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "equals", "", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProblemMessage {

    @ColumnInfo(name = "pm_answer_id")
    @Nullable
    private final String answerId;

    @ColumnInfo(name = "pm_command")
    @Nullable
    private Integer command;

    @ColumnInfo(name = "pm_content")
    @NotNull
    private String content;

    @ColumnInfo(name = "pm_conversationId")
    private final long conversationId;

    @ColumnInfo(name = "pm_feedback")
    @Nullable
    private Integer feedback;

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "pm_id")
    private final long id;

    @ColumnInfo(name = "pm_localStatus")
    private int localStatus;

    @ColumnInfo(name = "pm_msgType")
    private int msgType;

    @ColumnInfo(name = "pm_question_id")
    @NotNull
    private final String questionId;

    @ColumnInfo(name = "pm_role")
    @NotNull
    private final String role;

    @ColumnInfo(name = "pm_status")
    private int status;

    @ColumnInfo(name = "pm_timestamp")
    private final long timestamp;

    @ColumnInfo(name = "pm_view_length")
    @Nullable
    private Integer viewLength;

    public ProblemMessage(long j, long j2, @NotNull String str, @Nullable String str2, @NotNull String str3, int i, @NotNull String str4, int i2, int i3, @Nullable Integer num, long j3, @Nullable Integer num2, @Nullable Integer num3) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "content");
        Intrinsics.checkNotNullParameter(str4, "role");
        this.id = j;
        this.conversationId = j2;
        this.questionId = str;
        this.answerId = str2;
        this.content = str3;
        this.msgType = i;
        this.role = str4;
        this.status = i2;
        this.localStatus = i3;
        this.command = num;
        this.timestamp = j3;
        this.feedback = num2;
        this.viewLength = num3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Integer getFeedback() {
        return this.feedback;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getViewLength() {
        return this.viewLength;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMsgType() {
        return this.msgType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getLocalStatus() {
        return this.localStatus;
    }

    @NotNull
    public final ProblemMessage copy(long id, long conversationId, @NotNull String questionId, @Nullable String answerId, @NotNull String content, int msgType, @NotNull String role, int status, int localStatus, @Nullable Integer command, long timestamp, @Nullable Integer feedback, @Nullable Integer viewLength) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(role, "role");
        return new ProblemMessage(id, conversationId, questionId, answerId, content, msgType, role, status, localStatus, command, timestamp, feedback, viewLength);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProblemMessage)) {
            return false;
        }
        ProblemMessage problemMessage = (ProblemMessage) other;
        return this.id == problemMessage.id && this.conversationId == problemMessage.conversationId && Intrinsics.areEqual(this.questionId, problemMessage.questionId) && Intrinsics.areEqual(this.answerId, problemMessage.answerId) && Intrinsics.areEqual(this.content, problemMessage.content) && this.msgType == problemMessage.msgType && Intrinsics.areEqual(this.role, problemMessage.role) && this.status == problemMessage.status && this.localStatus == problemMessage.localStatus && Intrinsics.areEqual(this.command, problemMessage.command) && this.timestamp == problemMessage.timestamp && Intrinsics.areEqual(this.feedback, problemMessage.feedback) && Intrinsics.areEqual(this.viewLength, problemMessage.viewLength);
    }

    @Nullable
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    public final Integer getCommand() {
        return this.command;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final long getConversationId() {
        return this.conversationId;
    }

    @Nullable
    public final Integer getFeedback() {
        return this.feedback;
    }

    public final long getId() {
        return this.id;
    }

    public final int getLocalStatus() {
        return this.localStatus;
    }

    public final int getMsgType() {
        return this.msgType;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getRole() {
        return this.role;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final Integer getViewLength() {
        return this.viewLength;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.id) * 31) + Long.hashCode(this.conversationId)) * 31) + this.questionId.hashCode()) * 31;
        String str = this.answerId;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.content.hashCode()) * 31) + Integer.hashCode(this.msgType)) * 31) + this.role.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.localStatus)) * 31;
        Integer num = this.command;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31;
        Integer num2 = this.feedback;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.viewLength;
        return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public final void setCommand(@Nullable Integer num) {
        this.command = num;
    }

    public final void setContent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setFeedback(@Nullable Integer num) {
        this.feedback = num;
    }

    public final void setLocalStatus(int i) {
        this.localStatus = i;
    }

    public final void setMsgType(int i) {
        this.msgType = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setViewLength(@Nullable Integer num) {
        this.viewLength = num;
    }

    @NotNull
    public String toString() {
        return "ProblemMessage(id=" + this.id + ", conversationId=" + this.conversationId + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", content=" + this.content + ", msgType=" + this.msgType + ", role=" + this.role + ", status=" + this.status + ", localStatus=" + this.localStatus + ", command=" + this.command + ", timestamp=" + this.timestamp + ", feedback=" + this.feedback + ", viewLength=" + this.viewLength + ")";
    }

    public /* synthetic */ ProblemMessage(long j, long j2, String str, String str2, String str3, int i, String str4, int i2, int i3, Integer num, long j3, Integer num2, Integer num3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, j2, str, (i4 & 8) != 0 ? null : str2, str3, i, str4, i2, i3, num, j3, num2, (i4 & 4096) != 0 ? -1 : num3);
    }
}
