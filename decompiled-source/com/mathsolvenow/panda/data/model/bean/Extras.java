package com.mathsolvenow.panda.data.model.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushMessageBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0005HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u000eHÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J»\u0001\u0010?\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010@\u001a\u00020\u0003J\u0013\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020\u0003HÖ\u0001J\t\u0010F\u001a\u00020\u0005HÖ\u0001J\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0003R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0016\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001c¨\u0006L"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/Extras;", "Landroid/os/Parcelable;", "messageType", "", "solvelyTime", "", "requestStatus", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "emoji", "responseTime", "", "questionText", "answer", "Lcom/mathsolvenow/panda/data/model/bean/Answer;", "requestTime", "taskType", "content", "askTime", "refreshReason", "pushProvider", "sessionId", "subscriptionId", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/Answer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageType", "()I", "getSolvelyTime", "()Ljava/lang/String;", "getRequestStatus", "getQuestionId", "getAnswerId", "getEmoji", "getResponseTime", "()J", "getQuestionText", "getAnswer", "()Lcom/mathsolvenow/panda/data/model/bean/Answer;", "getRequestTime", "getTaskType", "getContent", "getAskTime", "getRefreshReason", "getPushProvider", "getSessionId", "getSubscriptionId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Extras implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Extras> CREATOR = new Creator();

    @SerializedName("answer")
    @NotNull
    private final Answer answer;

    @SerializedName("answerId")
    @NotNull
    private final String answerId;

    @SerializedName("askTime")
    @NotNull
    private final String askTime;

    @SerializedName("content")
    @NotNull
    private final String content;

    @SerializedName("emoji")
    @NotNull
    private final String emoji;

    @SerializedName("messageType")
    private final int messageType;

    @SerializedName("pushProvider")
    @Nullable
    private final String pushProvider;

    @SerializedName(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID)
    @NotNull
    private final String questionId;

    @SerializedName("questionText")
    @NotNull
    private final String questionText;

    @SerializedName("refreshReason")
    @Nullable
    private final String refreshReason;

    @SerializedName("requestStatus")
    private final int requestStatus;

    @SerializedName("requestTime")
    @NotNull
    private final String requestTime;

    @SerializedName("responseTime")
    private final long responseTime;

    @SerializedName("sessionId")
    @Nullable
    private final String sessionId;

    @SerializedName("solvelyTime")
    @NotNull
    private final String solvelyTime;

    @SerializedName("subscriptionId")
    @Nullable
    private final String subscriptionId;

    @SerializedName("taskType")
    @NotNull
    private final String taskType;

    /* JADX INFO: compiled from: JPushMessageBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Extras> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Extras createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Extras(parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readString(), Answer.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Extras[] newArray(int i) {
            return new Extras[i];
        }
    }

    public Extras(int i, @NotNull String str, int i2, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j, @NotNull String str5, @NotNull Answer answer, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13) {
        Intrinsics.checkNotNullParameter(str, "solvelyTime");
        Intrinsics.checkNotNullParameter(str2, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "answerId");
        Intrinsics.checkNotNullParameter(str4, "emoji");
        Intrinsics.checkNotNullParameter(str5, "questionText");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(str6, "requestTime");
        Intrinsics.checkNotNullParameter(str7, "taskType");
        Intrinsics.checkNotNullParameter(str8, "content");
        Intrinsics.checkNotNullParameter(str9, "askTime");
        this.messageType = i;
        this.solvelyTime = str;
        this.requestStatus = i2;
        this.questionId = str2;
        this.answerId = str3;
        this.emoji = str4;
        this.responseTime = j;
        this.questionText = str5;
        this.answer = answer;
        this.requestTime = str6;
        this.taskType = str7;
        this.content = str8;
        this.askTime = str9;
        this.refreshReason = str10;
        this.pushProvider = str11;
        this.sessionId = str12;
        this.subscriptionId = str13;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRequestTime() {
        return this.requestTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTaskType() {
        return this.taskType;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getAskTime() {
        return this.askTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getRefreshReason() {
        return this.refreshReason;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getPushProvider() {
        return this.pushProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestStatus() {
        return this.requestStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Answer getAnswer() {
        return this.answer;
    }

    @NotNull
    public final Extras copy(int messageType, @NotNull String solvelyTime, int requestStatus, @NotNull String questionId, @NotNull String answerId, @NotNull String emoji, long responseTime, @NotNull String questionText, @NotNull Answer answer, @NotNull String requestTime, @NotNull String taskType, @NotNull String content, @NotNull String askTime, @Nullable String refreshReason, @Nullable String pushProvider, @Nullable String sessionId, @Nullable String subscriptionId) {
        Intrinsics.checkNotNullParameter(solvelyTime, "solvelyTime");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(requestTime, "requestTime");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(askTime, "askTime");
        return new Extras(messageType, solvelyTime, requestStatus, questionId, answerId, emoji, responseTime, questionText, answer, requestTime, taskType, content, askTime, refreshReason, pushProvider, sessionId, subscriptionId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Extras)) {
            return false;
        }
        Extras extras = (Extras) other;
        return this.messageType == extras.messageType && Intrinsics.areEqual(this.solvelyTime, extras.solvelyTime) && this.requestStatus == extras.requestStatus && Intrinsics.areEqual(this.questionId, extras.questionId) && Intrinsics.areEqual(this.answerId, extras.answerId) && Intrinsics.areEqual(this.emoji, extras.emoji) && this.responseTime == extras.responseTime && Intrinsics.areEqual(this.questionText, extras.questionText) && Intrinsics.areEqual(this.answer, extras.answer) && Intrinsics.areEqual(this.requestTime, extras.requestTime) && Intrinsics.areEqual(this.taskType, extras.taskType) && Intrinsics.areEqual(this.content, extras.content) && Intrinsics.areEqual(this.askTime, extras.askTime) && Intrinsics.areEqual(this.refreshReason, extras.refreshReason) && Intrinsics.areEqual(this.pushProvider, extras.pushProvider) && Intrinsics.areEqual(this.sessionId, extras.sessionId) && Intrinsics.areEqual(this.subscriptionId, extras.subscriptionId);
    }

    @NotNull
    public final Answer getAnswer() {
        return this.answer;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    @NotNull
    public final String getAskTime() {
        return this.askTime;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getEmoji() {
        return this.emoji;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    @Nullable
    public final String getPushProvider() {
        return this.pushProvider;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionText() {
        return this.questionText;
    }

    @Nullable
    public final String getRefreshReason() {
        return this.refreshReason;
    }

    public final int getRequestStatus() {
        return this.requestStatus;
    }

    @NotNull
    public final String getRequestTime() {
        return this.requestTime;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    @Nullable
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @Nullable
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    @NotNull
    public final String getTaskType() {
        return this.taskType;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((Integer.hashCode(this.messageType) * 31) + this.solvelyTime.hashCode()) * 31) + Integer.hashCode(this.requestStatus)) * 31) + this.questionId.hashCode()) * 31) + this.answerId.hashCode()) * 31) + this.emoji.hashCode()) * 31) + Long.hashCode(this.responseTime)) * 31) + this.questionText.hashCode()) * 31) + this.answer.hashCode()) * 31) + this.requestTime.hashCode()) * 31) + this.taskType.hashCode()) * 31) + this.content.hashCode()) * 31) + this.askTime.hashCode()) * 31;
        String str = this.refreshReason;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.pushProvider;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sessionId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subscriptionId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Extras(messageType=" + this.messageType + ", solvelyTime=" + this.solvelyTime + ", requestStatus=" + this.requestStatus + ", questionId=" + this.questionId + ", answerId=" + this.answerId + ", emoji=" + this.emoji + ", responseTime=" + this.responseTime + ", questionText=" + this.questionText + ", answer=" + this.answer + ", requestTime=" + this.requestTime + ", taskType=" + this.taskType + ", content=" + this.content + ", askTime=" + this.askTime + ", refreshReason=" + this.refreshReason + ", pushProvider=" + this.pushProvider + ", sessionId=" + this.sessionId + ", subscriptionId=" + this.subscriptionId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.messageType);
        dest.writeString(this.solvelyTime);
        dest.writeInt(this.requestStatus);
        dest.writeString(this.questionId);
        dest.writeString(this.answerId);
        dest.writeString(this.emoji);
        dest.writeLong(this.responseTime);
        dest.writeString(this.questionText);
        this.answer.writeToParcel(dest, flags);
        dest.writeString(this.requestTime);
        dest.writeString(this.taskType);
        dest.writeString(this.content);
        dest.writeString(this.askTime);
        dest.writeString(this.refreshReason);
        dest.writeString(this.pushProvider);
        dest.writeString(this.sessionId);
        dest.writeString(this.subscriptionId);
    }

    public /* synthetic */ Extras(int i, String str, int i2, String str2, String str3, String str4, long j, String str5, Answer answer, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, i2, str2, str3, str4, j, str5, answer, str6, str7, str8, str9, (i3 & 8192) != 0 ? null : str10, (i3 & 16384) != 0 ? null : str11, (32768 & i3) != 0 ? null : str12, (i3 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str13);
    }
}
