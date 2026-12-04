package com.mathsolvenow.panda.ui.ask;

import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AskData.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b.\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\t\u00105\u001a\u00020\fHÆ\u0003J¦\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u00107J\u0006\u00108\u001a\u00020\u0003J\u0013\u00109\u001a\u00020\f2\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\t\u0010=\u001a\u00020\u0005HÖ\u0001J\u0016\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0018R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b%\u0010\"R\u001a\u0010\u0012\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001e\"\u0004\b&\u0010'¨\u0006C"}, d2 = {"Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "Landroid/os/Parcelable;", "fromType", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "questionText", "solveTime", "answerPosition", "answerId", "askMsg", "isStep", "", "stepTitle", "stepContent", "stepLength", "language", "command", "isFollowupLocked", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Z)V", "getFromType", "()I", "getQuestionId", "()Ljava/lang/String;", "getQuestionText", "getSolveTime", "getAnswerPosition", "getAnswerId", "getAskMsg", "()Z", "getStepTitle", "getStepContent", "getStepLength", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLanguage", "getCommand", "setFollowupLocked", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Z)Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AskIntentData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AskIntentData> CREATOR = new Creator();

    @NotNull
    private final String answerId;
    private final int answerPosition;

    @Nullable
    private final String askMsg;

    @Nullable
    private final Integer command;
    private final int fromType;
    private boolean isFollowupLocked;
    private final boolean isStep;

    @Nullable
    private final String language;

    @NotNull
    private final String questionId;

    @NotNull
    private final String questionText;

    @NotNull
    private final String solveTime;

    @Nullable
    private final String stepContent;

    @Nullable
    private final Integer stepLength;

    @Nullable
    private final String stepTitle;

    /* JADX INFO: compiled from: AskData.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AskIntentData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AskIntentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AskIntentData(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AskIntentData[] newArray(int i) {
            return new AskIntentData[i];
        }
    }

    public AskIntentData(int i, @NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @Nullable String str5, boolean z, @Nullable String str6, @Nullable String str7, @Nullable Integer num, @Nullable String str8, @Nullable Integer num2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "questionText");
        Intrinsics.checkNotNullParameter(str3, "solveTime");
        Intrinsics.checkNotNullParameter(str4, "answerId");
        this.fromType = i;
        this.questionId = str;
        this.questionText = str2;
        this.solveTime = str3;
        this.answerPosition = i2;
        this.answerId = str4;
        this.askMsg = str5;
        this.isStep = z;
        this.stepTitle = str6;
        this.stepContent = str7;
        this.stepLength = num;
        this.language = str8;
        this.command = num2;
        this.isFollowupLocked = z2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStepContent() {
        return this.stepContent;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Integer getStepLength() {
        return this.stepLength;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getCommand() {
        return this.command;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsFollowupLocked() {
        return this.isFollowupLocked;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSolveTime() {
        return this.solveTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAnswerPosition() {
        return this.answerPosition;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAskMsg() {
        return this.askMsg;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsStep() {
        return this.isStep;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStepTitle() {
        return this.stepTitle;
    }

    @NotNull
    public final AskIntentData copy(int fromType, @NotNull String questionId, @NotNull String questionText, @NotNull String solveTime, int answerPosition, @NotNull String answerId, @Nullable String askMsg, boolean isStep, @Nullable String stepTitle, @Nullable String stepContent, @Nullable Integer stepLength, @Nullable String language, @Nullable Integer command, boolean isFollowupLocked) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(solveTime, "solveTime");
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        return new AskIntentData(fromType, questionId, questionText, solveTime, answerPosition, answerId, askMsg, isStep, stepTitle, stepContent, stepLength, language, command, isFollowupLocked);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AskIntentData)) {
            return false;
        }
        AskIntentData askIntentData = (AskIntentData) other;
        return this.fromType == askIntentData.fromType && Intrinsics.areEqual(this.questionId, askIntentData.questionId) && Intrinsics.areEqual(this.questionText, askIntentData.questionText) && Intrinsics.areEqual(this.solveTime, askIntentData.solveTime) && this.answerPosition == askIntentData.answerPosition && Intrinsics.areEqual(this.answerId, askIntentData.answerId) && Intrinsics.areEqual(this.askMsg, askIntentData.askMsg) && this.isStep == askIntentData.isStep && Intrinsics.areEqual(this.stepTitle, askIntentData.stepTitle) && Intrinsics.areEqual(this.stepContent, askIntentData.stepContent) && Intrinsics.areEqual(this.stepLength, askIntentData.stepLength) && Intrinsics.areEqual(this.language, askIntentData.language) && Intrinsics.areEqual(this.command, askIntentData.command) && this.isFollowupLocked == askIntentData.isFollowupLocked;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    public final int getAnswerPosition() {
        return this.answerPosition;
    }

    @Nullable
    public final String getAskMsg() {
        return this.askMsg;
    }

    @Nullable
    public final Integer getCommand() {
        return this.command;
    }

    public final int getFromType() {
        return this.fromType;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    public final String getSolveTime() {
        return this.solveTime;
    }

    @Nullable
    public final String getStepContent() {
        return this.stepContent;
    }

    @Nullable
    public final Integer getStepLength() {
        return this.stepLength;
    }

    @Nullable
    public final String getStepTitle() {
        return this.stepTitle;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.fromType) * 31) + this.questionId.hashCode()) * 31) + this.questionText.hashCode()) * 31) + this.solveTime.hashCode()) * 31) + Integer.hashCode(this.answerPosition)) * 31) + this.answerId.hashCode()) * 31;
        String str = this.askMsg;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isStep)) * 31;
        String str2 = this.stepTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stepContent;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.stepLength;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.language;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.command;
        return ((iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isFollowupLocked);
    }

    public final boolean isFollowupLocked() {
        return this.isFollowupLocked;
    }

    public final boolean isStep() {
        return this.isStep;
    }

    public final void setFollowupLocked(boolean z) {
        this.isFollowupLocked = z;
    }

    @NotNull
    public String toString() {
        return "AskIntentData(fromType=" + this.fromType + ", questionId=" + this.questionId + ", questionText=" + this.questionText + ", solveTime=" + this.solveTime + ", answerPosition=" + this.answerPosition + ", answerId=" + this.answerId + ", askMsg=" + this.askMsg + ", isStep=" + this.isStep + ", stepTitle=" + this.stepTitle + ", stepContent=" + this.stepContent + ", stepLength=" + this.stepLength + ", language=" + this.language + ", command=" + this.command + ", isFollowupLocked=" + this.isFollowupLocked + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.fromType);
        dest.writeString(this.questionId);
        dest.writeString(this.questionText);
        dest.writeString(this.solveTime);
        dest.writeInt(this.answerPosition);
        dest.writeString(this.answerId);
        dest.writeString(this.askMsg);
        dest.writeInt(this.isStep ? 1 : 0);
        dest.writeString(this.stepTitle);
        dest.writeString(this.stepContent);
        Integer num = this.stepLength;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.language);
        Integer num2 = this.command;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.isFollowupLocked ? 1 : 0);
    }

    public /* synthetic */ AskIntentData(int i, String str, String str2, String str3, int i2, String str4, String str5, boolean z, String str6, String str7, Integer num, String str8, Integer num2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? -1 : i2, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5, (i3 & 128) != 0 ? false : z, (i3 & 256) != 0 ? "" : str6, (i3 & 512) != 0 ? "" : str7, (i3 & 1024) != 0 ? -1 : num, (i3 & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? "" : str8, (i3 & 4096) != 0 ? null : num2, (i3 & 8192) != 0 ? false : z2);
    }
}
