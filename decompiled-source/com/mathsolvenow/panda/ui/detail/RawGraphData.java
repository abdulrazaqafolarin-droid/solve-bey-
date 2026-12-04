package com.mathsolvenow.panda.ui.detail;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailEvent.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Parcelize
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0003J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\bHÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/RawGraphData;", "Landroid/os/Parcelable;", "axisType", "", "coordSystem", "Lcom/mathsolvenow/panda/ui/detail/CoordSystem;", "commands", "", "", "latex_expressions", "<init>", "(ILcom/mathsolvenow/panda/ui/detail/CoordSystem;Ljava/util/List;Ljava/util/List;)V", "getAxisType", "()I", "getCoordSystem", "()Lcom/mathsolvenow/panda/ui/detail/CoordSystem;", "getCommands", "()Ljava/util/List;", "getLatex_expressions", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RawGraphData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RawGraphData> CREATOR = new Creator();
    private final int axisType;

    @NotNull
    private final List<String> commands;

    @NotNull
    private final CoordSystem coordSystem;

    @NotNull
    private final List<String> latex_expressions;

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<RawGraphData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RawGraphData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RawGraphData(parcel.readInt(), CoordSystem.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RawGraphData[] newArray(int i) {
            return new RawGraphData[i];
        }
    }

    public RawGraphData(int i, @NotNull CoordSystem coordSystem, @NotNull List<String> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(coordSystem, "coordSystem");
        Intrinsics.checkNotNullParameter(list, "commands");
        Intrinsics.checkNotNullParameter(list2, "latex_expressions");
        this.axisType = i;
        this.coordSystem = coordSystem;
        this.commands = list;
        this.latex_expressions = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RawGraphData copy$default(RawGraphData rawGraphData, int i, CoordSystem coordSystem, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rawGraphData.axisType;
        }
        if ((i2 & 2) != 0) {
            coordSystem = rawGraphData.coordSystem;
        }
        if ((i2 & 4) != 0) {
            list = rawGraphData.commands;
        }
        if ((i2 & 8) != 0) {
            list2 = rawGraphData.latex_expressions;
        }
        return rawGraphData.copy(i, coordSystem, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAxisType() {
        return this.axisType;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CoordSystem getCoordSystem() {
        return this.coordSystem;
    }

    @NotNull
    public final List<String> component3() {
        return this.commands;
    }

    @NotNull
    public final List<String> component4() {
        return this.latex_expressions;
    }

    @NotNull
    public final RawGraphData copy(int axisType, @NotNull CoordSystem coordSystem, @NotNull List<String> commands, @NotNull List<String> latex_expressions) {
        Intrinsics.checkNotNullParameter(coordSystem, "coordSystem");
        Intrinsics.checkNotNullParameter(commands, "commands");
        Intrinsics.checkNotNullParameter(latex_expressions, "latex_expressions");
        return new RawGraphData(axisType, coordSystem, commands, latex_expressions);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RawGraphData)) {
            return false;
        }
        RawGraphData rawGraphData = (RawGraphData) other;
        return this.axisType == rawGraphData.axisType && Intrinsics.areEqual(this.coordSystem, rawGraphData.coordSystem) && Intrinsics.areEqual(this.commands, rawGraphData.commands) && Intrinsics.areEqual(this.latex_expressions, rawGraphData.latex_expressions);
    }

    public final int getAxisType() {
        return this.axisType;
    }

    @NotNull
    public final List<String> getCommands() {
        return this.commands;
    }

    @NotNull
    public final CoordSystem getCoordSystem() {
        return this.coordSystem;
    }

    @NotNull
    public final List<String> getLatex_expressions() {
        return this.latex_expressions;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.axisType) * 31) + this.coordSystem.hashCode()) * 31) + this.commands.hashCode()) * 31) + this.latex_expressions.hashCode();
    }

    @NotNull
    public String toString() {
        return "RawGraphData(axisType=" + this.axisType + ", coordSystem=" + this.coordSystem + ", commands=" + this.commands + ", latex_expressions=" + this.latex_expressions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.axisType);
        this.coordSystem.writeToParcel(dest, flags);
        dest.writeStringList(this.commands);
        dest.writeStringList(this.latex_expressions);
    }
}
