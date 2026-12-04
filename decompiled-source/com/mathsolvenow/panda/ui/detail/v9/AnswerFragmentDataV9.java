package com.mathsolvenow.panda.ui.detail.v9;

import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AnswersPagerAdapterV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u0006J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006*"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/AnswerFragmentDataV9;", "Landroid/os/Parcelable;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "answerId", "attemptNo", "", "answerDisplayModel", "status", "renderProtocol", "fromAnswerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getQuestionId", "()Ljava/lang/String;", "getAnswerId", "getAttemptNo", "()I", "getAnswerDisplayModel", "getStatus", "getRenderProtocol", "getFromAnswerId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AnswerFragmentDataV9 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AnswerFragmentDataV9> CREATOR = new Creator();

    @NotNull
    private final String answerDisplayModel;

    @NotNull
    private final String answerId;
    private final int attemptNo;

    @Nullable
    private final String fromAnswerId;

    @NotNull
    private final String questionId;

    @NotNull
    private final String renderProtocol;
    private final int status;

    /* JADX INFO: compiled from: AnswersPagerAdapterV9.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AnswerFragmentDataV9> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnswerFragmentDataV9 createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AnswerFragmentDataV9(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AnswerFragmentDataV9[] newArray(int i) {
            return new AnswerFragmentDataV9[i];
        }
    }

    public AnswerFragmentDataV9(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, int i2, @NotNull String str4, @Nullable String str5) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str2, "answerId");
        Intrinsics.checkNotNullParameter(str3, "answerDisplayModel");
        Intrinsics.checkNotNullParameter(str4, "renderProtocol");
        this.questionId = str;
        this.answerId = str2;
        this.attemptNo = i;
        this.answerDisplayModel = str3;
        this.status = i2;
        this.renderProtocol = str4;
        this.fromAnswerId = str5;
    }

    public static /* synthetic */ AnswerFragmentDataV9 copy$default(AnswerFragmentDataV9 answerFragmentDataV9, String str, String str2, int i, String str3, int i2, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = answerFragmentDataV9.questionId;
        }
        if ((i3 & 2) != 0) {
            str2 = answerFragmentDataV9.answerId;
        }
        String str6 = str2;
        if ((i3 & 4) != 0) {
            i = answerFragmentDataV9.attemptNo;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            str3 = answerFragmentDataV9.answerDisplayModel;
        }
        String str7 = str3;
        if ((i3 & 16) != 0) {
            i2 = answerFragmentDataV9.status;
        }
        int i5 = i2;
        if ((i3 & 32) != 0) {
            str4 = answerFragmentDataV9.renderProtocol;
        }
        String str8 = str4;
        if ((i3 & 64) != 0) {
            str5 = answerFragmentDataV9.fromAnswerId;
        }
        return answerFragmentDataV9.copy(str, str6, i4, str7, i5, str8, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAnswerId() {
        return this.answerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAttemptNo() {
        return this.attemptNo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerDisplayModel() {
        return this.answerDisplayModel;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    @NotNull
    public final AnswerFragmentDataV9 copy(@NotNull String questionId, @NotNull String answerId, int attemptNo, @NotNull String answerDisplayModel, int status, @NotNull String renderProtocol, @Nullable String fromAnswerId) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(answerId, "answerId");
        Intrinsics.checkNotNullParameter(answerDisplayModel, "answerDisplayModel");
        Intrinsics.checkNotNullParameter(renderProtocol, "renderProtocol");
        return new AnswerFragmentDataV9(questionId, answerId, attemptNo, answerDisplayModel, status, renderProtocol, fromAnswerId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnswerFragmentDataV9)) {
            return false;
        }
        AnswerFragmentDataV9 answerFragmentDataV9 = (AnswerFragmentDataV9) other;
        return Intrinsics.areEqual(this.questionId, answerFragmentDataV9.questionId) && Intrinsics.areEqual(this.answerId, answerFragmentDataV9.answerId) && this.attemptNo == answerFragmentDataV9.attemptNo && Intrinsics.areEqual(this.answerDisplayModel, answerFragmentDataV9.answerDisplayModel) && this.status == answerFragmentDataV9.status && Intrinsics.areEqual(this.renderProtocol, answerFragmentDataV9.renderProtocol) && Intrinsics.areEqual(this.fromAnswerId, answerFragmentDataV9.fromAnswerId);
    }

    @NotNull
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

    @Nullable
    public final String getFromAnswerId() {
        return this.fromAnswerId;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getRenderProtocol() {
        return this.renderProtocol;
    }

    public final int getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.questionId.hashCode() * 31) + this.answerId.hashCode()) * 31) + Integer.hashCode(this.attemptNo)) * 31) + this.answerDisplayModel.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + this.renderProtocol.hashCode()) * 31;
        String str = this.fromAnswerId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "AnswerFragmentDataV9(questionId=" + this.questionId + ", answerId=" + this.answerId + ", attemptNo=" + this.attemptNo + ", answerDisplayModel=" + this.answerDisplayModel + ", status=" + this.status + ", renderProtocol=" + this.renderProtocol + ", fromAnswerId=" + this.fromAnswerId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.questionId);
        dest.writeString(this.answerId);
        dest.writeInt(this.attemptNo);
        dest.writeString(this.answerDisplayModel);
        dest.writeInt(this.status);
        dest.writeString(this.renderProtocol);
        dest.writeString(this.fromAnswerId);
    }

    public /* synthetic */ AnswerFragmentDataV9(String str, String str2, int i, String str3, int i2, String str4, String str5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? 1 : i2, (i3 & 32) != 0 ? RenderProtocol.LEGACY_V4 : str4, (i3 & 64) != 0 ? null : str5);
    }
}
