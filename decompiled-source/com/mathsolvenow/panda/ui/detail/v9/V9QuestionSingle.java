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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingle;", "", "componentType", "", "componentId", "sortId", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;)V", "getComponentType", "()Ljava/lang/String;", "getComponentId", "getSortId", "getData", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9QuestionSingleData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9QuestionSingle {

    @Nullable
    private final String componentId;

    @NotNull
    private final String componentType;

    @Nullable
    private final V9QuestionSingleData data;

    @Nullable
    private final String sortId;

    public V9QuestionSingle(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable V9QuestionSingleData v9QuestionSingleData) {
        Intrinsics.checkNotNullParameter(str, "componentType");
        this.componentType = str;
        this.componentId = str2;
        this.sortId = str3;
        this.data = v9QuestionSingleData;
    }

    public static /* synthetic */ V9QuestionSingle copy$default(V9QuestionSingle v9QuestionSingle, String str, String str2, String str3, V9QuestionSingleData v9QuestionSingleData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9QuestionSingle.componentType;
        }
        if ((i & 2) != 0) {
            str2 = v9QuestionSingle.componentId;
        }
        if ((i & 4) != 0) {
            str3 = v9QuestionSingle.sortId;
        }
        if ((i & 8) != 0) {
            v9QuestionSingleData = v9QuestionSingle.data;
        }
        return v9QuestionSingle.copy(str, str2, str3, v9QuestionSingleData);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getComponentType() {
        return this.componentType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getComponentId() {
        return this.componentId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSortId() {
        return this.sortId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final V9QuestionSingleData getData() {
        return this.data;
    }

    @NotNull
    public final V9QuestionSingle copy(@NotNull String componentType, @Nullable String componentId, @Nullable String sortId, @Nullable V9QuestionSingleData data) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return new V9QuestionSingle(componentType, componentId, sortId, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9QuestionSingle)) {
            return false;
        }
        V9QuestionSingle v9QuestionSingle = (V9QuestionSingle) other;
        return Intrinsics.areEqual(this.componentType, v9QuestionSingle.componentType) && Intrinsics.areEqual(this.componentId, v9QuestionSingle.componentId) && Intrinsics.areEqual(this.sortId, v9QuestionSingle.sortId) && Intrinsics.areEqual(this.data, v9QuestionSingle.data);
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
    public final V9QuestionSingleData getData() {
        return this.data;
    }

    @Nullable
    public final String getSortId() {
        return this.sortId;
    }

    public int hashCode() {
        int iHashCode = this.componentType.hashCode() * 31;
        String str = this.componentId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sortId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        V9QuestionSingleData v9QuestionSingleData = this.data;
        return iHashCode3 + (v9QuestionSingleData != null ? v9QuestionSingleData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9QuestionSingle(componentType=" + this.componentType + ", componentId=" + this.componentId + ", sortId=" + this.sortId + ", data=" + this.data + ")";
    }

    public /* synthetic */ V9QuestionSingle(String str, String str2, String str3, V9QuestionSingleData v9QuestionSingleData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "question_single" : str, str2, str3, v9QuestionSingleData);
    }
}
