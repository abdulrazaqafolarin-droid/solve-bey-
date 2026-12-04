package com.mathsolvenow.panda.data.model.bean;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/QuestionUploadUrlResultBean;", "Landroid/os/Parcelable;", "fileName", "", "url", "cdnUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFileName", "()Ljava/lang/String;", "getUrl", "getCdnUrl", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"ParcelCreator"})
public final /* data */ class QuestionUploadUrlResultBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<QuestionUploadUrlResultBean> CREATOR = new Creator();

    @NotNull
    private final String cdnUrl;

    @NotNull
    private final String fileName;

    @NotNull
    private final String url;

    /* JADX INFO: compiled from: QuestionBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuestionUploadUrlResultBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionUploadUrlResultBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new QuestionUploadUrlResultBean(parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuestionUploadUrlResultBean[] newArray(int i) {
            return new QuestionUploadUrlResultBean[i];
        }
    }

    public QuestionUploadUrlResultBean(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "fileName");
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(str3, "cdnUrl");
        this.fileName = str;
        this.url = str2;
        this.cdnUrl = str3;
    }

    public static /* synthetic */ QuestionUploadUrlResultBean copy$default(QuestionUploadUrlResultBean questionUploadUrlResultBean, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = questionUploadUrlResultBean.fileName;
        }
        if ((i & 2) != 0) {
            str2 = questionUploadUrlResultBean.url;
        }
        if ((i & 4) != 0) {
            str3 = questionUploadUrlResultBean.cdnUrl;
        }
        return questionUploadUrlResultBean.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCdnUrl() {
        return this.cdnUrl;
    }

    @NotNull
    public final QuestionUploadUrlResultBean copy(@NotNull String fileName, @NotNull String url, @NotNull String cdnUrl) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(cdnUrl, "cdnUrl");
        return new QuestionUploadUrlResultBean(fileName, url, cdnUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionUploadUrlResultBean)) {
            return false;
        }
        QuestionUploadUrlResultBean questionUploadUrlResultBean = (QuestionUploadUrlResultBean) other;
        return Intrinsics.areEqual(this.fileName, questionUploadUrlResultBean.fileName) && Intrinsics.areEqual(this.url, questionUploadUrlResultBean.url) && Intrinsics.areEqual(this.cdnUrl, questionUploadUrlResultBean.cdnUrl);
    }

    @NotNull
    public final String getCdnUrl() {
        return this.cdnUrl;
    }

    @NotNull
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return (((this.fileName.hashCode() * 31) + this.url.hashCode()) * 31) + this.cdnUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "QuestionUploadUrlResultBean(fileName=" + this.fileName + ", url=" + this.url + ", cdnUrl=" + this.cdnUrl + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fileName);
        dest.writeString(this.url);
        dest.writeString(this.cdnUrl);
    }
}
