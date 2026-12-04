package com.mathsolvenow.panda.ui.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MoreVipSelectDialog.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JE\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u0007J\u0013\u0010\u001f\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0007HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0013\"\u0004\b\u0016\u0010\u0015¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/dialog/AIModeItem;", "Landroid/os/Parcelable;", "id", "", CampaignEx.JSON_KEY_TITLE, "description", "iconResId", "", "isShowProFeature", "", "isSelect", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getDescription", "getIconResId", "()I", "()Z", "setShowProFeature", "(Z)V", "setSelect", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AIModeItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AIModeItem> CREATOR = new Creator();

    @NotNull
    private final String description;
    private final int iconResId;

    @NotNull
    private final String id;
    private boolean isSelect;
    private boolean isShowProFeature;

    @NotNull
    private final String title;

    /* JADX INFO: compiled from: MoreVipSelectDialog.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AIModeItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AIModeItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIModeItem(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AIModeItem[] newArray(int i) {
            return new AIModeItem[i];
        }
    }

    public AIModeItem(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "description");
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.iconResId = i;
        this.isShowProFeature = z;
        this.isSelect = z2;
    }

    public static /* synthetic */ AIModeItem copy$default(AIModeItem aIModeItem, String str, String str2, String str3, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = aIModeItem.id;
        }
        if ((i2 & 2) != 0) {
            str2 = aIModeItem.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = aIModeItem.description;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            i = aIModeItem.iconResId;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = aIModeItem.isShowProFeature;
        }
        boolean z3 = z;
        if ((i2 & 32) != 0) {
            z2 = aIModeItem.isSelect;
        }
        return aIModeItem.copy(str, str4, str5, i3, z3, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIconResId() {
        return this.iconResId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsShowProFeature() {
        return this.isShowProFeature;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsSelect() {
        return this.isSelect;
    }

    @NotNull
    public final AIModeItem copy(@NotNull String id, @NotNull String title, @NotNull String description, int iconResId, boolean isShowProFeature, boolean isSelect) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        return new AIModeItem(id, title, description, iconResId, isShowProFeature, isSelect);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AIModeItem)) {
            return false;
        }
        AIModeItem aIModeItem = (AIModeItem) other;
        return Intrinsics.areEqual(this.id, aIModeItem.id) && Intrinsics.areEqual(this.title, aIModeItem.title) && Intrinsics.areEqual(this.description, aIModeItem.description) && this.iconResId == aIModeItem.iconResId && this.isShowProFeature == aIModeItem.isShowProFeature && this.isSelect == aIModeItem.isSelect;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.iconResId)) * 31) + Boolean.hashCode(this.isShowProFeature)) * 31) + Boolean.hashCode(this.isSelect);
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final boolean isShowProFeature() {
        return this.isShowProFeature;
    }

    public final void setSelect(boolean z) {
        this.isSelect = z;
    }

    public final void setShowProFeature(boolean z) {
        this.isShowProFeature = z;
    }

    @NotNull
    public String toString() {
        return "AIModeItem(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", iconResId=" + this.iconResId + ", isShowProFeature=" + this.isShowProFeature + ", isSelect=" + this.isSelect + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeInt(this.iconResId);
        dest.writeInt(this.isShowProFeature ? 1 : 0);
        dest.writeInt(this.isSelect ? 1 : 0);
    }

    public /* synthetic */ AIModeItem(String str, String str2, String str3, int i, boolean z, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2);
    }
}
