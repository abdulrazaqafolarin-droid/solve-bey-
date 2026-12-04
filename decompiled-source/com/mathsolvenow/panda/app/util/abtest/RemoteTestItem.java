package com.mathsolvenow.panda.app.util.abtest;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u0010\u0010'\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Jr\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001¢\u0006\u0002\u0010*J\u0006\u0010+\u001a\u00020\tJ\u0013\u0010,\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\tHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J\u0016\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "Landroid/os/Parcelable;", "testKey", "", "testName", "isNewUser", "", "requireRestart", "version", "", "enableForceGroup", "forceGroupId", "minAppVersion", "groups", "", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestGroup;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZIZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getTestKey", "()Ljava/lang/String;", "getTestName", "()Z", "getRequireRestart", "getVersion", "()I", "getEnableForceGroup", "getForceGroupId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMinAppVersion", "getGroups", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;ZZIZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTestItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RemoteTestItem> CREATOR = new Creator();
    private final boolean enableForceGroup;

    @Nullable
    private final Integer forceGroupId;

    @NotNull
    private final List<RemoteTestGroup> groups;
    private final boolean isNewUser;

    @Nullable
    private final Integer minAppVersion;
    private final boolean requireRestart;

    @NotNull
    private final String testKey;

    @NotNull
    private final String testName;
    private final int version;

    /* JADX INFO: compiled from: RemoteABTestConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RemoteTestItem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestItem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            boolean z2 = parcel.readInt() != 0;
            int i = parcel.readInt();
            boolean z3 = parcel.readInt() != 0;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(RemoteTestGroup.CREATOR.createFromParcel(parcel));
            }
            return new RemoteTestItem(string, string2, z, z2, i, z3, numValueOf, numValueOf2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestItem[] newArray(int i) {
            return new RemoteTestItem[i];
        }
    }

    public RemoteTestItem(@NotNull String str, @NotNull String str2, boolean z, boolean z2, int i, boolean z3, @Nullable Integer num, @Nullable Integer num2, @NotNull List<RemoteTestGroup> list) {
        Intrinsics.checkNotNullParameter(str, "testKey");
        Intrinsics.checkNotNullParameter(str2, "testName");
        Intrinsics.checkNotNullParameter(list, "groups");
        this.testKey = str;
        this.testName = str2;
        this.isNewUser = z;
        this.requireRestart = z2;
        this.version = i;
        this.enableForceGroup = z3;
        this.forceGroupId = num;
        this.minAppVersion = num2;
        this.groups = list;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTestKey() {
        return this.testKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTestName() {
        return this.testName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsNewUser() {
        return this.isNewUser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getRequireRestart() {
        return this.requireRestart;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableForceGroup() {
        return this.enableForceGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getForceGroupId() {
        return this.forceGroupId;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getMinAppVersion() {
        return this.minAppVersion;
    }

    @NotNull
    public final List<RemoteTestGroup> component9() {
        return this.groups;
    }

    @NotNull
    public final RemoteTestItem copy(@NotNull String testKey, @NotNull String testName, boolean isNewUser, boolean requireRestart, int version, boolean enableForceGroup, @Nullable Integer forceGroupId, @Nullable Integer minAppVersion, @NotNull List<RemoteTestGroup> groups) {
        Intrinsics.checkNotNullParameter(testKey, "testKey");
        Intrinsics.checkNotNullParameter(testName, "testName");
        Intrinsics.checkNotNullParameter(groups, "groups");
        return new RemoteTestItem(testKey, testName, isNewUser, requireRestart, version, enableForceGroup, forceGroupId, minAppVersion, groups);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteTestItem)) {
            return false;
        }
        RemoteTestItem remoteTestItem = (RemoteTestItem) other;
        return Intrinsics.areEqual(this.testKey, remoteTestItem.testKey) && Intrinsics.areEqual(this.testName, remoteTestItem.testName) && this.isNewUser == remoteTestItem.isNewUser && this.requireRestart == remoteTestItem.requireRestart && this.version == remoteTestItem.version && this.enableForceGroup == remoteTestItem.enableForceGroup && Intrinsics.areEqual(this.forceGroupId, remoteTestItem.forceGroupId) && Intrinsics.areEqual(this.minAppVersion, remoteTestItem.minAppVersion) && Intrinsics.areEqual(this.groups, remoteTestItem.groups);
    }

    public final boolean getEnableForceGroup() {
        return this.enableForceGroup;
    }

    @Nullable
    public final Integer getForceGroupId() {
        return this.forceGroupId;
    }

    @NotNull
    public final List<RemoteTestGroup> getGroups() {
        return this.groups;
    }

    @Nullable
    public final Integer getMinAppVersion() {
        return this.minAppVersion;
    }

    public final boolean getRequireRestart() {
        return this.requireRestart;
    }

    @NotNull
    public final String getTestKey() {
        return this.testKey;
    }

    @NotNull
    public final String getTestName() {
        return this.testName;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.testKey.hashCode() * 31) + this.testName.hashCode()) * 31) + Boolean.hashCode(this.isNewUser)) * 31) + Boolean.hashCode(this.requireRestart)) * 31) + Integer.hashCode(this.version)) * 31) + Boolean.hashCode(this.enableForceGroup)) * 31;
        Integer num = this.forceGroupId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.minAppVersion;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.groups.hashCode();
    }

    public final boolean isNewUser() {
        return this.isNewUser;
    }

    @NotNull
    public String toString() {
        return "RemoteTestItem(testKey=" + this.testKey + ", testName=" + this.testName + ", isNewUser=" + this.isNewUser + ", requireRestart=" + this.requireRestart + ", version=" + this.version + ", enableForceGroup=" + this.enableForceGroup + ", forceGroupId=" + this.forceGroupId + ", minAppVersion=" + this.minAppVersion + ", groups=" + this.groups + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.testKey);
        dest.writeString(this.testName);
        dest.writeInt(this.isNewUser ? 1 : 0);
        dest.writeInt(this.requireRestart ? 1 : 0);
        dest.writeInt(this.version);
        dest.writeInt(this.enableForceGroup ? 1 : 0);
        Integer num = this.forceGroupId;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.minAppVersion;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        List<RemoteTestGroup> list = this.groups;
        dest.writeInt(list.size());
        Iterator<RemoteTestGroup> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ RemoteTestItem(String str, String str2, boolean z, boolean z2, int i, boolean z3, Integer num, Integer num2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, i, z3, num, (i2 & 128) != 0 ? null : num2, list);
    }
}
