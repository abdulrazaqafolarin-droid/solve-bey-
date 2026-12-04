package com.mathsolvenow.panda.app.util.abtest;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemoteABTestConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestConfig;", "Landroid/os/Parcelable;", "global", "", "Lcom/mathsolvenow/panda/app/util/abtest/RemoteTestItem;", "<init>", "(Ljava/util/List;)V", "getGlobal", "()Ljava/util/List;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RemoteTestConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RemoteTestConfig> CREATOR = new Creator();

    @NotNull
    private final List<RemoteTestItem> global;

    /* JADX INFO: compiled from: RemoteABTestConfig.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RemoteTestConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(RemoteTestItem.CREATOR.createFromParcel(parcel));
            }
            return new RemoteTestConfig(arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteTestConfig[] newArray(int i) {
            return new RemoteTestConfig[i];
        }
    }

    public RemoteTestConfig(@NotNull List<RemoteTestItem> list) {
        Intrinsics.checkNotNullParameter(list, "global");
        this.global = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteTestConfig copy$default(RemoteTestConfig remoteTestConfig, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = remoteTestConfig.global;
        }
        return remoteTestConfig.copy(list);
    }

    @NotNull
    public final List<RemoteTestItem> component1() {
        return this.global;
    }

    @NotNull
    public final RemoteTestConfig copy(@NotNull List<RemoteTestItem> global) {
        Intrinsics.checkNotNullParameter(global, "global");
        return new RemoteTestConfig(global);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RemoteTestConfig) && Intrinsics.areEqual(this.global, ((RemoteTestConfig) other).global);
    }

    @NotNull
    public final List<RemoteTestItem> getGlobal() {
        return this.global;
    }

    public int hashCode() {
        return this.global.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemoteTestConfig(global=" + this.global + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<RemoteTestItem> list = this.global;
        dest.writeInt(list.size());
        Iterator<RemoteTestItem> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
