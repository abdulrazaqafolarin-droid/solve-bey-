package com.mathsolvenow.panda.ui.detail;

import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswersPagerAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0005J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/AnswerFragmentData;", "Landroid/os/Parcelable;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "attemptNo", "", "answerId", "answerDisplayModel", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "getAttemptNo", "()I", "getAnswerId", "getAnswerDisplayModel", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnswerFragmentData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AnswerFragmentData> CREATOR = new Creator();

    @Nullable
    private final String answerDisplayModel;

    @NotNull
    private final String answerId;
    private final int attemptNo;

    @NotNull
    private final String questionId;

    /* JADX INFO: compiled from: AnswersPagerAdapter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AnswerFragmentData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnswerFragmentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AnswerFragmentData(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnswerFragmentData[] newArray(int i) {
            return new AnswerFragmentData[i];
        }
    }

    public AnswerFragmentData(@NotNull String str, int i, @NotNull String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        this.questionId = str;
        this.attemptNo = i;
        this.answerId = str2;
        this.answerDisplayModel = str3;
    }

    public static /* synthetic */ AnswerFragmentData copy$default(AnswerFragmentData answerFragmentData, String str, int i, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = answerFragmentData.questionId;
        }
        if ((i2 & 2) != 0) {
            i = answerFragmentData.attemptNo;
        }
        if ((i2 & 4) != 0) {
            str2 = answerFragmentData.answerId;
        }
        if ((i2 & 8) != 0) {
            str3 = answerFragmentData.answerDisplayModel;
        }
        return answerFragmentData.copy(str, i, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAttemptNo() {
        return this.attemptNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerDisplayModel() {
        return this.answerDisplayModel;
    }

    @NotNull
    public final AnswerFragmentData copy(@NotNull String questionId, int attemptNo, @NotNull String answerId, @Nullable String answerDisplayModel) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        return new AnswerFragmentData(questionId, attemptNo, answerId, answerDisplayModel);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerFragmentData)) {
            return false;
        }
        AnswerFragmentData answerFragmentData = (AnswerFragmentData) other;
        return Intrinsics.areEqual(this.questionId, answerFragmentData.questionId) && this.attemptNo == answerFragmentData.attemptNo && Intrinsics.areEqual(this.answerId, answerFragmentData.answerId) && Intrinsics.areEqual(this.answerDisplayModel, answerFragmentData.answerDisplayModel);
    }

    @Nullable
    public final String getAnswerDisplayModel() {
        return this.answerDisplayModel;
    }

    @NotNull
    public final String getAnswerId() {
        return this.answerId;
    }

    public final int getAttemptNo() {
        return this.attemptNo;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    public int hashCode() {
        int iHashCode = ((((this.questionId.hashCode() * 31) + Integer.hashCode(this.attemptNo)) * 31) + this.answerId.hashCode()) * 31;
        String str = this.answerDisplayModel;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AnswerFragmentData(questionId=" + this.questionId + ", attemptNo=" + this.attemptNo + ", answerId=" + this.answerId + ", answerDisplayModel=" + this.answerDisplayModel + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.questionId);
        dest.writeInt(this.attemptNo);
        dest.writeString(this.answerId);
        dest.writeString(this.answerDisplayModel);
    }
}
