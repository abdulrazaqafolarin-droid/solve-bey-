package com.mathsolvenow.panda.ui.detail;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003Jy\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0006\u0010,\u001a\u00020\u0005J\u0013\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0005HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010 ¨\u00067"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/GraphData;", "Landroid/os/Parcelable;", "id", "", "axisType", "", "coordSystem", "Lcom/mathsolvenow/panda/ui/detail/CoordSystem;", "commands", "", "latex_expressions", "width", "height", TtmlNode.TAG_STYLE, "language", "isFullScreen", "", "<init>", "(Ljava/lang/String;ILcom/mathsolvenow/panda/ui/detail/CoordSystem;Ljava/util/List;Ljava/util/List;IILjava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getAxisType", "()I", "getCoordSystem", "()Lcom/mathsolvenow/panda/ui/detail/CoordSystem;", "getCommands", "()Ljava/util/List;", "getLatex_expressions", "getWidth", "getHeight", "getStyle", "getLanguage", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GraphData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<GraphData> CREATOR = new Creator();
    private final int axisType;

    @NotNull
    private final List<String> commands;

    @NotNull
    private final CoordSystem coordSystem;
    private final int height;

    @NotNull
    private final String id;
    private final boolean isFullScreen;

    @NotNull
    private final String language;

    @NotNull
    private final List<String> latex_expressions;

    @NotNull
    private final String style;
    private final int width;

    /* JADX INFO: compiled from: SolveDetailEvent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<GraphData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new GraphData(parcel.readString(), parcel.readInt(), CoordSystem.CREATOR.createFromParcel(parcel), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GraphData[] newArray(int i) {
            return new GraphData[i];
        }
    }

    public GraphData(@NotNull String str, int i, @NotNull CoordSystem coordSystem, @NotNull List<String> list, @NotNull List<String> list2, int i2, int i3, @NotNull String str2, @NotNull String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(coordSystem, "coordSystem");
        Intrinsics.checkNotNullParameter(list, "commands");
        Intrinsics.checkNotNullParameter(list2, "latex_expressions");
        Intrinsics.checkNotNullParameter(str2, TtmlNode.TAG_STYLE);
        Intrinsics.checkNotNullParameter(str3, "language");
        this.id = str;
        this.axisType = i;
        this.coordSystem = coordSystem;
        this.commands = list;
        this.latex_expressions = list2;
        this.width = i2;
        this.height = i3;
        this.style = str2;
        this.language = str3;
        this.isFullScreen = z;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsFullScreen() {
        return this.isFullScreen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAxisType() {
        return this.axisType;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CoordSystem getCoordSystem() {
        return this.coordSystem;
    }

    @NotNull
    public final List<String> component4() {
        return this.commands;
    }

    @NotNull
    public final List<String> component5() {
        return this.latex_expressions;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final GraphData copy(@NotNull String id, int axisType, @NotNull CoordSystem coordSystem, @NotNull List<String> commands, @NotNull List<String> latex_expressions, int width, int height, @NotNull String style, @NotNull String language, boolean isFullScreen) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(coordSystem, "coordSystem");
        Intrinsics.checkNotNullParameter(commands, "commands");
        Intrinsics.checkNotNullParameter(latex_expressions, "latex_expressions");
        Intrinsics.checkNotNullParameter(style, TtmlNode.TAG_STYLE);
        Intrinsics.checkNotNullParameter(language, "language");
        return new GraphData(id, axisType, coordSystem, commands, latex_expressions, width, height, style, language, isFullScreen);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GraphData)) {
            return false;
        }
        GraphData graphData = (GraphData) other;
        return Intrinsics.areEqual(this.id, graphData.id) && this.axisType == graphData.axisType && Intrinsics.areEqual(this.coordSystem, graphData.coordSystem) && Intrinsics.areEqual(this.commands, graphData.commands) && Intrinsics.areEqual(this.latex_expressions, graphData.latex_expressions) && this.width == graphData.width && this.height == graphData.height && Intrinsics.areEqual(this.style, graphData.style) && Intrinsics.areEqual(this.language, graphData.language) && this.isFullScreen == graphData.isFullScreen;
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

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final List<String> getLatex_expressions() {
        return this.latex_expressions;
    }

    @NotNull
    public final String getStyle() {
        return this.style;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.axisType)) * 31) + this.coordSystem.hashCode()) * 31) + this.commands.hashCode()) * 31) + this.latex_expressions.hashCode()) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + this.style.hashCode()) * 31) + this.language.hashCode()) * 31) + Boolean.hashCode(this.isFullScreen);
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    @NotNull
    public String toString() {
        return "GraphData(id=" + this.id + ", axisType=" + this.axisType + ", coordSystem=" + this.coordSystem + ", commands=" + this.commands + ", latex_expressions=" + this.latex_expressions + ", width=" + this.width + ", height=" + this.height + ", style=" + this.style + ", language=" + this.language + ", isFullScreen=" + this.isFullScreen + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeInt(this.axisType);
        this.coordSystem.writeToParcel(dest, flags);
        dest.writeStringList(this.commands);
        dest.writeStringList(this.latex_expressions);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.style);
        dest.writeString(this.language);
        dest.writeInt(this.isFullScreen ? 1 : 0);
    }
}
