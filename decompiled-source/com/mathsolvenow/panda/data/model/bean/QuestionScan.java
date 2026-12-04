package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionScan.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b6\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u0011\u00108\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010.J¤\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010?J\u0006\u0010@\u001a\u00020AJ\u0013\u0010B\u001a\u00020\u00072\b\u0010C\u001a\u0004\u0018\u00010DHÖ\u0003J\t\u0010E\u001a\u00020AHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001J\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020AR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0014\"\u0004\b'\u0010\u0016R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u0016R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u0016R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u00101\u001a\u0004\b\u0010\u0010.\"\u0004\b/\u00100¨\u0006L"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "Landroid/os/Parcelable;", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "", "solvelyTime", "questionText", "isBradPitcture", "", "pictureKey", "subType", "", "type", "questionCategory", "subject", "realSubject", "language", "isImageSolve", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getQuestionId", "()Ljava/lang/String;", "setQuestionId", "(Ljava/lang/String;)V", "getSolvelyTime", "setSolvelyTime", "getQuestionText", "setQuestionText", "()Z", "setBradPitcture", "(Z)V", "getPictureKey", "setPictureKey", "getSubType", "()Ljava/util/List;", "setSubType", "(Ljava/util/List;)V", "getType", "setType", "getQuestionCategory", "setQuestionCategory", "getSubject", "setSubject", "getRealSubject", "setRealSubject", "getLanguage", "setLanguage", "()Ljava/lang/Boolean;", "setImageSolve", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/mathsolvenow/panda/data/model/bean/QuestionScan;", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class QuestionScan implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuestionScan> CREATOR = new Creator();
    private boolean isBradPitcture;

    @Nullable
    private Boolean isImageSolve;

    @Nullable
    private String language;

    @Nullable
    private String pictureKey;

    @Nullable
    private String questionCategory;

    @NotNull
    private String questionId;

    @NotNull
    private String questionText;

    @Nullable
    private String realSubject;

    @Nullable
    private String solvelyTime;

    @Nullable
    private List<String> subType;

    @Nullable
    private String subject;

    @Nullable
    private List<String> type;

    /* JADX INFO: compiled from: QuestionScan.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuestionScan> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionScan createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String string4 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new QuestionScan(string, string2, string3, z, string4, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string5, string6, string7, string8, boolValueOf);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionScan[] newArray(int i) {
            return new QuestionScan[i];
        }
    }

    public QuestionScan(@NotNull String str, @Nullable String str2, @NotNull String str3, boolean z, @Nullable String str4, @Nullable List<String> list, @Nullable List<String> list2, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Boolean bool) {
        Intrinsics.checkNotNullParameter(str, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(str3, "questionText");
        this.questionId = str;
        this.solvelyTime = str2;
        this.questionText = str3;
        this.isBradPitcture = z;
        this.pictureKey = str4;
        this.subType = list;
        this.type = list2;
        this.questionCategory = str5;
        this.subject = str6;
        this.realSubject = str7;
        this.language = str8;
        this.isImageSolve = bool;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQuestionId() {
        return this.questionId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getIsImageSolve() {
        return this.isImageSolve;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getQuestionText() {
        return this.questionText;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsBradPitcture() {
        return this.isBradPitcture;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    public final List<String> component6() {
        return this.subType;
    }

    @Nullable
    public final List<String> component7() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getQuestionCategory() {
        return this.questionCategory;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    @NotNull
    public final QuestionScan copy(@NotNull String questionId, @Nullable String solvelyTime, @NotNull String questionText, boolean isBradPitcture, @Nullable String pictureKey, @Nullable List<String> subType, @Nullable List<String> type, @Nullable String questionCategory, @Nullable String subject, @Nullable String realSubject, @Nullable String language, @Nullable Boolean isImageSolve) {
        Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        Intrinsics.checkNotNullParameter(questionText, "questionText");
        return new QuestionScan(questionId, solvelyTime, questionText, isBradPitcture, pictureKey, subType, type, questionCategory, subject, realSubject, language, isImageSolve);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionScan)) {
            return false;
        }
        QuestionScan questionScan = (QuestionScan) other;
        return Intrinsics.areEqual(this.questionId, questionScan.questionId) && Intrinsics.areEqual(this.solvelyTime, questionScan.solvelyTime) && Intrinsics.areEqual(this.questionText, questionScan.questionText) && this.isBradPitcture == questionScan.isBradPitcture && Intrinsics.areEqual(this.pictureKey, questionScan.pictureKey) && Intrinsics.areEqual(this.subType, questionScan.subType) && Intrinsics.areEqual(this.type, questionScan.type) && Intrinsics.areEqual(this.questionCategory, questionScan.questionCategory) && Intrinsics.areEqual(this.subject, questionScan.subject) && Intrinsics.areEqual(this.realSubject, questionScan.realSubject) && Intrinsics.areEqual(this.language, questionScan.language) && Intrinsics.areEqual(this.isImageSolve, questionScan.isImageSolve);
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @Nullable
    public final String getPictureKey() {
        return this.pictureKey;
    }

    @Nullable
    public final String getQuestionCategory() {
        return this.questionCategory;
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
    public final String getRealSubject() {
        return this.realSubject;
    }

    @Nullable
    public final String getSolvelyTime() {
        return this.solvelyTime;
    }

    @Nullable
    public final List<String> getSubType() {
        return this.subType;
    }

    @Nullable
    public final String getSubject() {
        return this.subject;
    }

    @Nullable
    public final List<String> getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.questionId.hashCode() * 31;
        String str = this.solvelyTime;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.questionText.hashCode()) * 31) + Boolean.hashCode(this.isBradPitcture)) * 31;
        String str2 = this.pictureKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.subType;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.type;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.questionCategory;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subject;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.realSubject;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.language;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.isImageSolve;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final boolean isBradPitcture() {
        return this.isBradPitcture;
    }

    @Nullable
    public final Boolean isImageSolve() {
        return this.isImageSolve;
    }

    public final void setBradPitcture(boolean z) {
        this.isBradPitcture = z;
    }

    public final void setImageSolve(@Nullable Boolean bool) {
        this.isImageSolve = bool;
    }

    public final void setLanguage(@Nullable String str) {
        this.language = str;
    }

    public final void setPictureKey(@Nullable String str) {
        this.pictureKey = str;
    }

    public final void setQuestionCategory(@Nullable String str) {
        this.questionCategory = str;
    }

    public final void setQuestionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionId = str;
    }

    public final void setQuestionText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.questionText = str;
    }

    public final void setRealSubject(@Nullable String str) {
        this.realSubject = str;
    }

    public final void setSolvelyTime(@Nullable String str) {
        this.solvelyTime = str;
    }

    public final void setSubType(@Nullable List<String> list) {
        this.subType = list;
    }

    public final void setSubject(@Nullable String str) {
        this.subject = str;
    }

    public final void setType(@Nullable List<String> list) {
        this.type = list;
    }

    @NotNull
    public String toString() {
        return "QuestionScan(questionId=" + this.questionId + ", solvelyTime=" + this.solvelyTime + ", questionText=" + this.questionText + ", isBradPitcture=" + this.isBradPitcture + ", pictureKey=" + this.pictureKey + ", subType=" + this.subType + ", type=" + this.type + ", questionCategory=" + this.questionCategory + ", subject=" + this.subject + ", realSubject=" + this.realSubject + ", language=" + this.language + ", isImageSolve=" + this.isImageSolve + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.os.Parcel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [int] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        ?? BooleanValue;
        Intrinsics.checkNotNullParameter((Object) dest, "dest");
        dest.writeString(this.questionId);
        dest.writeString(this.solvelyTime);
        dest.writeString(this.questionText);
        dest.writeInt(this.isBradPitcture ? 1 : 0);
        dest.writeString(this.pictureKey);
        dest.writeStringList(this.subType);
        dest.writeStringList(this.type);
        dest.writeString(this.questionCategory);
        dest.writeString(this.subject);
        dest.writeString(this.realSubject);
        dest.writeString(this.language);
        Boolean bool = this.isImageSolve;
        if (bool == null) {
            BooleanValue = 0;
        } else {
            dest.writeInt(1);
            BooleanValue = bool.booleanValue();
        }
        dest.writeInt(BooleanValue);
    }

    public /* synthetic */ QuestionScan(String str, String str2, String str3, boolean z, String str4, List list, List list2, String str5, String str6, String str7, String str8, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "" : str2, str3, (i & 8) != 0 ? false : z, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & MetaAppDataContract.PROPERTY_MAX_LENGTH) != 0 ? null : bool);
    }
}
