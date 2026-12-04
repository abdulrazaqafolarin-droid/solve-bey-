package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionVisualsGeneratorResultBean;", "Landroid/os/Parcelable;", "htmlImageStatus", "", "<init>", "(Ljava/lang/String;)V", "getHtmlImageStatus", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class QuestionVisualsGeneratorResultBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuestionVisualsGeneratorResultBean> CREATOR = new Creator();

    @Nullable
    private final String htmlImageStatus;

    /* JADX INFO: compiled from: QuestionBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuestionVisualsGeneratorResultBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionVisualsGeneratorResultBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QuestionVisualsGeneratorResultBean(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionVisualsGeneratorResultBean[] newArray(int i) {
            return new QuestionVisualsGeneratorResultBean[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public QuestionVisualsGeneratorResultBean() {
        String str = null;
        this(str, 1, str);
    }

    public static /* synthetic */ QuestionVisualsGeneratorResultBean copy$default(QuestionVisualsGeneratorResultBean questionVisualsGeneratorResultBean, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questionVisualsGeneratorResultBean.htmlImageStatus;
        }
        return questionVisualsGeneratorResultBean.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    @NotNull
    public final QuestionVisualsGeneratorResultBean copy(@Nullable String htmlImageStatus) {
        return new QuestionVisualsGeneratorResultBean(htmlImageStatus);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QuestionVisualsGeneratorResultBean) && Intrinsics.areEqual(this.htmlImageStatus, ((QuestionVisualsGeneratorResultBean) other).htmlImageStatus);
    }

    @Nullable
    public final String getHtmlImageStatus() {
        return this.htmlImageStatus;
    }

    public int hashCode() {
        String str = this.htmlImageStatus;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuestionVisualsGeneratorResultBean(htmlImageStatus=" + this.htmlImageStatus + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.htmlImageStatus);
    }

    public QuestionVisualsGeneratorResultBean(@Nullable String str) {
        this.htmlImageStatus = str;
    }

    public /* synthetic */ QuestionVisualsGeneratorResultBean(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
