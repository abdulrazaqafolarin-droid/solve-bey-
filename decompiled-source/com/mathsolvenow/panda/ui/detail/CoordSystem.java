package com.mathsolvenow.panda.ui.detail;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/CoordSystem;", "Landroid/os/Parcelable;", "xmin", "", "xmax", "ymin", "ymax", "<init>", "(Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V", "getXmin", "()Ljava/lang/Number;", "getXmax", "getYmin", "getYmax", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CoordSystem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CoordSystem> CREATOR = new Creator();

    @NotNull
    private final Number xmax;

    @NotNull
    private final Number xmin;

    @NotNull
    private final Number ymax;

    @NotNull
    private final Number ymin;

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CoordSystem> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CoordSystem createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CoordSystem((Number) parcel.readSerializable(), (Number) parcel.readSerializable(), (Number) parcel.readSerializable(), (Number) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CoordSystem[] newArray(int i) {
            return new CoordSystem[i];
        }
    }

    public CoordSystem(@NotNull Number number, @NotNull Number number2, @NotNull Number number3, @NotNull Number number4) {
        Intrinsics.checkNotNullParameter(number, "xmin");
        Intrinsics.checkNotNullParameter(number2, "xmax");
        Intrinsics.checkNotNullParameter(number3, "ymin");
        Intrinsics.checkNotNullParameter(number4, "ymax");
        this.xmin = number;
        this.xmax = number2;
        this.ymin = number3;
        this.ymax = number4;
    }

    public static /* synthetic */ CoordSystem copy$default(CoordSystem coordSystem, Number number, Number number2, Number number3, Number number4, int i, Object obj) {
        if ((i & 1) != 0) {
            number = coordSystem.xmin;
        }
        if ((i & 2) != 0) {
            number2 = coordSystem.xmax;
        }
        if ((i & 4) != 0) {
            number3 = coordSystem.ymin;
        }
        if ((i & 8) != 0) {
            number4 = coordSystem.ymax;
        }
        return coordSystem.copy(number, number2, number3, number4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Number getXmin() {
        return this.xmin;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Number getXmax() {
        return this.xmax;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Number getYmin() {
        return this.ymin;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Number getYmax() {
        return this.ymax;
    }

    @NotNull
    public final CoordSystem copy(@NotNull Number xmin, @NotNull Number xmax, @NotNull Number ymin, @NotNull Number ymax) {
        Intrinsics.checkNotNullParameter(xmin, "xmin");
        Intrinsics.checkNotNullParameter(xmax, "xmax");
        Intrinsics.checkNotNullParameter(ymin, "ymin");
        Intrinsics.checkNotNullParameter(ymax, "ymax");
        return new CoordSystem(xmin, xmax, ymin, ymax);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoordSystem)) {
            return false;
        }
        CoordSystem coordSystem = (CoordSystem) other;
        return Intrinsics.areEqual(this.xmin, coordSystem.xmin) && Intrinsics.areEqual(this.xmax, coordSystem.xmax) && Intrinsics.areEqual(this.ymin, coordSystem.ymin) && Intrinsics.areEqual(this.ymax, coordSystem.ymax);
    }

    @NotNull
    public final Number getXmax() {
        return this.xmax;
    }

    @NotNull
    public final Number getXmin() {
        return this.xmin;
    }

    @NotNull
    public final Number getYmax() {
        return this.ymax;
    }

    @NotNull
    public final Number getYmin() {
        return this.ymin;
    }

    public int hashCode() {
        return (((((this.xmin.hashCode() * 31) + this.xmax.hashCode()) * 31) + this.ymin.hashCode()) * 31) + this.ymax.hashCode();
    }

    @NotNull
    public String toString() {
        return "CoordSystem(xmin=" + this.xmin + ", xmax=" + this.xmax + ", ymin=" + this.ymin + ", ymax=" + this.ymax + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.xmin);
        dest.writeSerializable(this.xmax);
        dest.writeSerializable(this.ymin);
        dest.writeSerializable(this.ymax);
    }
}
