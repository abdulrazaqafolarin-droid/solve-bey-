package com.mathsolvenow.panda.data.model.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushMessageBean.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "Landroid/os/Parcelable;", CampaignEx.JSON_KEY_TITLE, "", "content", "extras", "Lcom/mathsolvenow/panda/data/model/bean/Extras;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/Extras;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getExtras", "()Lcom/mathsolvenow/panda/data/model/bean/Extras;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class JPushMessageBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<JPushMessageBean> CREATOR = new Creator();

    @SerializedName("content")
    @NotNull
    private final String content;

    @SerializedName("extras")
    @NotNull
    private final Extras extras;

    @SerializedName(CampaignEx.JSON_KEY_TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: compiled from: JPushMessageBean.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<JPushMessageBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JPushMessageBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new JPushMessageBean(parcel.readString(), parcel.readString(), Extras.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final JPushMessageBean[] newArray(int i) {
            return new JPushMessageBean[i];
        }
    }

    public JPushMessageBean(@NotNull String str, @NotNull String str2, @NotNull Extras extras) {
        Intrinsics.checkNotNullParameter(str, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str2, "content");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.title = str;
        this.content = str2;
        this.extras = extras;
    }

    public static /* synthetic */ JPushMessageBean copy$default(JPushMessageBean jPushMessageBean, String str, String str2, Extras extras, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jPushMessageBean.title;
        }
        if ((i & 2) != 0) {
            str2 = jPushMessageBean.content;
        }
        if ((i & 4) != 0) {
            extras = jPushMessageBean.extras;
        }
        return jPushMessageBean.copy(str, str2, extras);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    @NotNull
    public final JPushMessageBean copy(@NotNull String title, @NotNull String content, @NotNull Extras extras) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return new JPushMessageBean(title, content, extras);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JPushMessageBean)) {
            return false;
        }
        JPushMessageBean jPushMessageBean = (JPushMessageBean) other;
        return Intrinsics.areEqual(this.title, jPushMessageBean.title) && Intrinsics.areEqual(this.content, jPushMessageBean.content) && Intrinsics.areEqual(this.extras, jPushMessageBean.extras);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final Extras getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((this.title.hashCode() * 31) + this.content.hashCode()) * 31) + this.extras.hashCode();
    }

    @NotNull
    public String toString() {
        return "JPushMessageBean(title=" + this.title + ", content=" + this.content + ", extras=" + this.extras + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.title);
        dest.writeString(this.content);
        this.extras.writeToParcel(dest, flags);
    }
}
