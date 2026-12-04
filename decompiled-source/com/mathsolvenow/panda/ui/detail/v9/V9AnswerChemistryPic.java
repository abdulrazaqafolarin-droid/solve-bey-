package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPic;", "", "componentId", "", "componentType", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPicData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPicData;)V", "getComponentId", "()Ljava/lang/String;", "getComponentType", "getData", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9AnswerChemistryPicData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9AnswerChemistryPic {

    @Nullable
    private final String componentId;

    @NotNull
    private final String componentType;

    @Nullable
    private final V9AnswerChemistryPicData data;

    public V9AnswerChemistryPic(@Nullable String str, @NotNull String str2, @Nullable V9AnswerChemistryPicData v9AnswerChemistryPicData) {
        Intrinsics.checkNotNullParameter(str2, "componentType");
        this.componentId = str;
        this.componentType = str2;
        this.data = v9AnswerChemistryPicData;
    }

    public static /* synthetic */ V9AnswerChemistryPic copy$default(V9AnswerChemistryPic v9AnswerChemistryPic, String str, String str2, V9AnswerChemistryPicData v9AnswerChemistryPicData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9AnswerChemistryPic.componentId;
        }
        if ((i & 2) != 0) {
            str2 = v9AnswerChemistryPic.componentType;
        }
        if ((i & 4) != 0) {
            v9AnswerChemistryPicData = v9AnswerChemistryPic.data;
        }
        return v9AnswerChemistryPic.copy(str, str2, v9AnswerChemistryPicData);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final V9AnswerChemistryPicData getData() {
        return this.data;
    }

    @NotNull
    public final V9AnswerChemistryPic copy(@Nullable String componentId, @NotNull String componentType, @Nullable V9AnswerChemistryPicData data) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return new V9AnswerChemistryPic(componentId, componentType, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9AnswerChemistryPic)) {
            return false;
        }
        V9AnswerChemistryPic v9AnswerChemistryPic = (V9AnswerChemistryPic) other;
        return Intrinsics.areEqual(this.componentId, v9AnswerChemistryPic.componentId) && Intrinsics.areEqual(this.componentType, v9AnswerChemistryPic.componentType) && Intrinsics.areEqual(this.data, v9AnswerChemistryPic.data);
    }

    @Nullable
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final String getComponentType() {
        return this.componentType;
    }

    @Nullable
    public final V9AnswerChemistryPicData getData() {
        return this.data;
    }

    public int hashCode() {
        String str = this.componentId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.componentType.hashCode()) * 31;
        V9AnswerChemistryPicData v9AnswerChemistryPicData = this.data;
        return iHashCode + (v9AnswerChemistryPicData != null ? v9AnswerChemistryPicData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9AnswerChemistryPic(componentId=" + this.componentId + ", componentType=" + this.componentType + ", data=" + this.data + ")";
    }

    public /* synthetic */ V9AnswerChemistryPic(String str, String str2, V9AnswerChemistryPicData v9AnswerChemistryPicData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "answer_chemistry_pic" : str2, v9AnswerChemistryPicData);
    }
}
