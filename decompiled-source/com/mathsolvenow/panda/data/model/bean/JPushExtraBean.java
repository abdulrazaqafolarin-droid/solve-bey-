package com.mathsolvenow.panda.data.model.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushMessageBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/JPushExtraBean;", "Landroid/os/Parcelable;", "msgType", "", "msgInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMsgType", "()Ljava/lang/String;", "getMsgInfo", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JPushExtraBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<JPushExtraBean> CREATOR = new Creator();

    @Nullable
    private final String msgInfo;

    @NotNull
    private final String msgType;

    /* JADX INFO: compiled from: JPushMessageBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JPushExtraBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JPushExtraBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JPushExtraBean(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JPushExtraBean[] newArray(int i) {
            return new JPushExtraBean[i];
        }
    }

    public JPushExtraBean(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "msgType");
        this.msgType = str;
        this.msgInfo = str2;
    }

    public static /* synthetic */ JPushExtraBean copy$default(JPushExtraBean jPushExtraBean, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jPushExtraBean.msgType;
        }
        if ((i & 2) != 0) {
            str2 = jPushExtraBean.msgInfo;
        }
        return jPushExtraBean.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMsgType() {
        return this.msgType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMsgInfo() {
        return this.msgInfo;
    }

    @NotNull
    public final JPushExtraBean copy(@NotNull String msgType, @Nullable String msgInfo) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        return new JPushExtraBean(msgType, msgInfo);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JPushExtraBean)) {
            return false;
        }
        JPushExtraBean jPushExtraBean = (JPushExtraBean) other;
        return Intrinsics.areEqual(this.msgType, jPushExtraBean.msgType) && Intrinsics.areEqual(this.msgInfo, jPushExtraBean.msgInfo);
    }

    @Nullable
    public final String getMsgInfo() {
        return this.msgInfo;
    }

    @NotNull
    public final String getMsgType() {
        return this.msgType;
    }

    public int hashCode() {
        int iHashCode = this.msgType.hashCode() * 31;
        String str = this.msgInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "JPushExtraBean(msgType=" + this.msgType + ", msgInfo=" + this.msgInfo + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.msgType);
        dest.writeString(this.msgInfo);
    }
}
