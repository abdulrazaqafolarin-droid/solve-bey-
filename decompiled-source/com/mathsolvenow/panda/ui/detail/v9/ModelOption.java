package com.mathsolvenow.panda.ui.detail.v9;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u0007J\u0013\u0010\u001a\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0012¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ModelOption;", "Landroid/os/Parcelable;", "id", "", CampaignEx.JSON_KEY_TITLE, "aiLabel", "iconResId", "", "isProFeature", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getId", "()Ljava/lang/String;", "getTitle", "getAiLabel", "getIconResId", "()I", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ModelOption implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ModelOption> CREATOR = new Creator();

    @NotNull
    private final String aiLabel;
    private final int iconResId;

    @NotNull
    private final String id;
    private final boolean isProFeature;

    @NotNull
    private final String title;

    /* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModelOption> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelOption createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ModelOption(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModelOption[] newArray(int i) {
            return new ModelOption[i];
        }
    }

    public ModelOption(@NotNull String str, @NotNull String str2, @NotNull String str3, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(str3, "aiLabel");
        this.id = str;
        this.title = str2;
        this.aiLabel = str3;
        this.iconResId = i;
        this.isProFeature = z;
    }

    public static /* synthetic */ ModelOption copy$default(ModelOption modelOption, String str, String str2, String str3, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = modelOption.id;
        }
        if ((i2 & 2) != 0) {
            str2 = modelOption.title;
        }
        String str4 = str2;
        if ((i2 & 4) != 0) {
            str3 = modelOption.aiLabel;
        }
        String str5 = str3;
        if ((i2 & 8) != 0) {
            i = modelOption.iconResId;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            z = modelOption.isProFeature;
        }
        return modelOption.copy(str, str4, str5, i3, z);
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
    public final String getAiLabel() {
        return this.aiLabel;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getIconResId() {
        return this.iconResId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsProFeature() {
        return this.isProFeature;
    }

    @NotNull
    public final ModelOption copy(@NotNull String id, @NotNull String title, @NotNull String aiLabel, int iconResId, boolean isProFeature) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(aiLabel, "aiLabel");
        return new ModelOption(id, title, aiLabel, iconResId, isProFeature);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModelOption)) {
            return false;
        }
        ModelOption modelOption = (ModelOption) other;
        return Intrinsics.areEqual(this.id, modelOption.id) && Intrinsics.areEqual(this.title, modelOption.title) && Intrinsics.areEqual(this.aiLabel, modelOption.aiLabel) && this.iconResId == modelOption.iconResId && this.isProFeature == modelOption.isProFeature;
    }

    @NotNull
    public final String getAiLabel() {
        return this.aiLabel;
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
        return (((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.aiLabel.hashCode()) * 31) + Integer.hashCode(this.iconResId)) * 31) + Boolean.hashCode(this.isProFeature);
    }

    public final boolean isProFeature() {
        return this.isProFeature;
    }

    @NotNull
    public String toString() {
        return "ModelOption(id=" + this.id + ", title=" + this.title + ", aiLabel=" + this.aiLabel + ", iconResId=" + this.iconResId + ", isProFeature=" + this.isProFeature + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.title);
        dest.writeString(this.aiLabel);
        dest.writeInt(this.iconResId);
        dest.writeInt(this.isProFeature ? 1 : 0);
    }
}
