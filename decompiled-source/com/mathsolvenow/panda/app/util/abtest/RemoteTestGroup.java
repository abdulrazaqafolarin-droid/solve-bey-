package com.mathsolvenow.panda.app.util.abtest;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0003J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestGroup;", "Landroid/os/Parcelable;", "id", "", RewardPlus.NAME, "", "description", "proportion", "firebaseEvent", "<init>", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getDescription", "getProportion", "getFirebaseEvent", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTestGroup implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RemoteTestGroup> CREATOR = new Creator();

    @NotNull
    private final String description;

    @NotNull
    private final String firebaseEvent;
    private final int id;

    @NotNull
    private final String name;
    private final int proportion;

    /* JADX INFO: compiled from: RemoteABTestConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RemoteTestGroup> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestGroup createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RemoteTestGroup(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestGroup[] newArray(int i) {
            return new RemoteTestGroup[i];
        }
    }

    public RemoteTestGroup(int i, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "firebaseEvent");
        this.id = i;
        this.name = str;
        this.description = str2;
        this.proportion = i2;
        this.firebaseEvent = str3;
    }

    public static /* synthetic */ RemoteTestGroup copy$default(RemoteTestGroup remoteTestGroup, int i, String str, String str2, int i2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = remoteTestGroup.id;
        }
        if ((i3 & 2) != 0) {
            str = remoteTestGroup.name;
        }
        String str4 = str;
        if ((i3 & 4) != 0) {
            str2 = remoteTestGroup.description;
        }
        String str5 = str2;
        if ((i3 & 8) != 0) {
            i2 = remoteTestGroup.proportion;
        }
        int i4 = i2;
        if ((i3 & 16) != 0) {
            str3 = remoteTestGroup.firebaseEvent;
        }
        return remoteTestGroup.copy(i, str4, str5, i4, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getProportion() {
        return this.proportion;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFirebaseEvent() {
        return this.firebaseEvent;
    }

    @NotNull
    public final RemoteTestGroup copy(int id, @NotNull String name, @NotNull String description, int proportion, @NotNull String firebaseEvent) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(firebaseEvent, "firebaseEvent");
        return new RemoteTestGroup(id, name, description, proportion, firebaseEvent);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteTestGroup)) {
            return false;
        }
        RemoteTestGroup remoteTestGroup = (RemoteTestGroup) other;
        return this.id == remoteTestGroup.id && Intrinsics.areEqual(this.name, remoteTestGroup.name) && Intrinsics.areEqual(this.description, remoteTestGroup.description) && this.proportion == remoteTestGroup.proportion && Intrinsics.areEqual(this.firebaseEvent, remoteTestGroup.firebaseEvent);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFirebaseEvent() {
        return this.firebaseEvent;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getProportion() {
        return this.proportion;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + Integer.hashCode(this.proportion)) * 31) + this.firebaseEvent.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemoteTestGroup(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", proportion=" + this.proportion + ", firebaseEvent=" + this.firebaseEvent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.id);
        dest.writeString(this.name);
        dest.writeString(this.description);
        dest.writeInt(this.proportion);
        dest.writeString(this.firebaseEvent);
    }
}
