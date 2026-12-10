package com.mathsolvenow.panda.data.model.entity;

import androidx.room.Entity;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AiTutor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Entity(primaryKeys = {"askTime", "messageType"})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\tHÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003Jm\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0003HÖ\u0001J\t\u0010/\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00060"}, d2 = {"Lcom/mathsolvenow/panda/data/model/entity/AiTutor;", "", "messageType", "", "askTime", "", "requestStatus", "nativeStatus", CampaignEx.JSON_KEY_TITLE, "", "dialogueText", "answer", "emoji", "responseTime", "requestTime", "<init>", "(IJIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getMessageType", "()I", "getAskTime", "()J", "getRequestStatus", "getNativeStatus", "setNativeStatus", "(I)V", "getTitle", "()Ljava/lang/String;", "getDialogueText", "getAnswer", "getEmoji", "getResponseTime", "getRequestTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiTutor {

    @NotNull
    private final String answer;
    private final long askTime;

    @NotNull
    private final String dialogueText;

    @NotNull
    private final String emoji;
    private final int messageType;
    private int nativeStatus;
    private final int requestStatus;
    private final long requestTime;
    private final long responseTime;

    @NotNull
    private final String title;

    public AiTutor(int i, long j, int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, long j2, long j3) {
        Intrinsics.checkNotNullParameter(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "dialogueText");
        Intrinsics.checkNotNullParameter(str3, "answer");
        Intrinsics.checkNotNullParameter(str4, "emoji");
        this.messageType = i;
        this.askTime = j;
        this.requestStatus = i2;
        this.nativeStatus = i3;
        this.title = str;
        this.dialogueText = str2;
        this.answer = str3;
        this.emoji = str4;
        this.responseTime = j2;
        this.requestTime = j3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMessageType() {
        return this.messageType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getRequestTime() {
        return this.requestTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAskTime() {
        return this.askTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getNativeStatus() {
        return this.nativeStatus;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDialogueText() {
        return this.dialogueText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAnswer() {
        return this.answer;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmoji() {
        return this.emoji;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    public final AiTutor copy(int messageType, long askTime, int requestStatus, int nativeStatus, @NotNull String title, @NotNull String dialogueText, @NotNull String answer, @NotNull String emoji, long responseTime, long requestTime) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(dialogueText, "dialogueText");
        Intrinsics.checkNotNullParameter(answer, "answer");
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        return new AiTutor(messageType, askTime, requestStatus, nativeStatus, title, dialogueText, answer, emoji, responseTime, requestTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiTutor)) {
            return false;
        }
        AiTutor aiTutor = (AiTutor) other;
        return this.messageType == aiTutor.messageType && this.askTime == aiTutor.askTime && this.requestStatus == aiTutor.requestStatus && this.nativeStatus == aiTutor.nativeStatus && Intrinsics.areEqual(this.title, aiTutor.title) && Intrinsics.areEqual(this.dialogueText, aiTutor.dialogueText) && Intrinsics.areEqual(this.answer, aiTutor.answer) && Intrinsics.areEqual(this.emoji, aiTutor.emoji) && this.responseTime == aiTutor.responseTime && this.requestTime == aiTutor.requestTime;
    }

    @NotNull
    public final String getAnswer() {
        return this.answer;
    }

    public final long getAskTime() {
        return this.askTime;
    }

    @NotNull
    public final String getDialogueText() {
        return this.dialogueText;
    }

    @NotNull
    public final String getEmoji() {
        return this.emoji;
    }

    public final int getMessageType() {
        return this.messageType;
    }

    public final int getNativeStatus() {
        return this.nativeStatus;
    }

    public final int getRequestStatus() {
        return this.requestStatus;
    }

    public final long getRequestTime() {
        return this.requestTime;
    }

    public final long getResponseTime() {
        return this.responseTime;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.messageType) * 31) + Long.hashCode(this.askTime)) * 31) + Integer.hashCode(this.requestStatus)) * 31) + Integer.hashCode(this.nativeStatus)) * 31) + this.title.hashCode()) * 31) + this.dialogueText.hashCode()) * 31) + this.answer.hashCode()) * 31) + this.emoji.hashCode()) * 31) + Long.hashCode(this.responseTime)) * 31) + Long.hashCode(this.requestTime);
    }

    public final void setNativeStatus(int i) {
        this.nativeStatus = i;
    }

    @NotNull
    public String toString() {
        return "AiTutor(messageType=" + this.messageType + ", askTime=" + this.askTime + ", requestStatus=" + this.requestStatus + ", nativeStatus=" + this.nativeStatus + ", title=" + this.title + ", dialogueText=" + this.dialogueText + ", answer=" + this.answer + ", emoji=" + this.emoji + ", responseTime=" + this.responseTime + ", requestTime=" + this.requestTime + ")";
    }

    public /* synthetic */ AiTutor(int i, long j, int i2, int i3, String str, String str2, String str3, String str4, long j2, long j3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, j, (i4 & 4) != 0 ? 100 : i2, i3, (i4 & 16) != 0 ? "" : str, (i4 & 32) != 0 ? "" : str2, (i4 & 64) != 0 ? "" : str3, (i4 & 128) != 0 ? "" : str4, j2, j3);
    }
}
