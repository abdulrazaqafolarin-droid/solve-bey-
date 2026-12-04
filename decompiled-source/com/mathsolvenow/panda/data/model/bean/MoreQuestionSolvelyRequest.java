package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MoreQuestionSolvelyRequest.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/MoreQuestionSolvelyRequest;", "Landroid/os/Parcelable;", "questionText", "", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "language", "questionClassList", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getQuestionText", "()Ljava/lang/String;", "setQuestionText", "(Ljava/lang/String;)V", "getQuestionId", "setQuestionId", "getLanguage", "setLanguage", "getQuestionClassList", "()Ljava/util/List;", "setQuestionClassList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class MoreQuestionSolvelyRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MoreQuestionSolvelyRequest> CREATOR = new Creator();

    @NotNull
    private String language;

    @NotNull
    private List<String> questionClassList;

    @NotNull
    private String questionId;

    @NotNull
    private String questionText;

    /* JADX INFO: compiled from: MoreQuestionSolvelyRequest.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MoreQuestionSolvelyRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MoreQuestionSolvelyRequest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MoreQuestionSolvelyRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MoreQuestionSolvelyRequest[] newArray(int i) {
            return new MoreQuestionSolvelyRequest[i];
        }
    }

    public MoreQuestionSolvelyRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "questionText");
        Intrinsics.checkNotNullParameter(str2, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "language");
        Intrinsics.checkNotNullParameter(list, "questionClassList");
        this.questionText = str;
        this.questionId = str2;
        this.language = str3;
        this.questionClassList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MoreQuestionSolvelyRequest copy$default(MoreQuestionSolvelyRequest moreQuestionSolvelyRequest, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = moreQuestionSolvelyRequest.questionText;
        }
        if ((i & 2) != 0) {
            str2 = moreQuestionSolvelyRequest.questionId;
        }
        if ((i & 4) != 0) {
            str3 = moreQuestionSolvelyRequest.language;
        }
        if ((i & 8) != 0) {
            list = moreQuestionSolvelyRequest.questionClassList;
        }
        return moreQuestionSolvelyRequest.copy(str, str2, str3, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final List<String> component4() {
        return this.questionClassList;
    }

    @NotNull
    public final MoreQuestionSolvelyRequest copy(@NotNull String questionText, @NotNull String questionId, @NotNull String language, @NotNull List<String> questionClassList) {
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(questionClassList, "questionClassList");
        return new MoreQuestionSolvelyRequest(questionText, questionId, language, questionClassList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreQuestionSolvelyRequest)) {
            return false;
        }
        MoreQuestionSolvelyRequest moreQuestionSolvelyRequest = (MoreQuestionSolvelyRequest) other;
        return Intrinsics.areEqual(this.questionText, moreQuestionSolvelyRequest.questionText) && Intrinsics.areEqual(this.questionId, moreQuestionSolvelyRequest.questionId) && Intrinsics.areEqual(this.language, moreQuestionSolvelyRequest.language) && Intrinsics.areEqual(this.questionClassList, moreQuestionSolvelyRequest.questionClassList);
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final List<String> getQuestionClassList() {
        return this.questionClassList;
    }

    @NotNull
    public final String getQuestionId() {
        return this.questionId;
    }

    @NotNull
    public final String getQuestionText() {
        return this.questionText;
    }

    public int hashCode() {
        return (((((this.questionText.hashCode() * 31) + this.questionId.hashCode()) * 31) + this.language.hashCode()) * 31) + this.questionClassList.hashCode();
    }

    public final void setLanguage(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.language = str;
    }

    public final void setQuestionClassList(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.questionClassList = list;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionText = str;
    }

    @NotNull
    public String toString() {
        return "MoreQuestionSolvelyRequest(questionText=" + this.questionText + ", questionId=" + this.questionId + ", language=" + this.language + ", questionClassList=" + this.questionClassList + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.questionText);
        dest.writeString(this.questionId);
        dest.writeString(this.language);
        dest.writeStringList(this.questionClassList);
    }

    public /* synthetic */ MoreQuestionSolvelyRequest(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? "en" : str3, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }
}
