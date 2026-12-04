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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswer;", "", "componentId", "", "componentType", "sortId", DataSchemeDataSource.SCHEME_DATA, "Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswerData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswerData;)V", "getComponentId", "()Ljava/lang/String;", "getComponentType", "getSortId", "getData", "()Lcom/mathsolvenow/panda/ui/detail/v9/V9FinalAnswerData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9FinalAnswer {

    @Nullable
    private final String componentId;

    @NotNull
    private final String componentType;

    @Nullable
    private final V9FinalAnswerData data;

    @Nullable
    private final String sortId;

    public V9FinalAnswer(@Nullable String str, @NotNull String str2, @Nullable String str3, @Nullable V9FinalAnswerData v9FinalAnswerData) {
        Intrinsics.checkNotNullParameter(str2, "componentType");
        this.componentId = str;
        this.componentType = str2;
        this.sortId = str3;
        this.data = v9FinalAnswerData;
    }

    public static /* synthetic */ V9FinalAnswer copy$default(V9FinalAnswer v9FinalAnswer, String str, String str2, String str3, V9FinalAnswerData v9FinalAnswerData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9FinalAnswer.componentId;
        }
        if ((i & 2) != 0) {
            str2 = v9FinalAnswer.componentType;
        }
        if ((i & 4) != 0) {
            str3 = v9FinalAnswer.sortId;
        }
        if ((i & 8) != 0) {
            v9FinalAnswerData = v9FinalAnswer.data;
        }
        return v9FinalAnswer.copy(str, str2, str3, v9FinalAnswerData);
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
    public final String getSortId() {
        return this.sortId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final V9FinalAnswerData getData() {
        return this.data;
    }

    @NotNull
    public final V9FinalAnswer copy(@Nullable String componentId, @NotNull String componentType, @Nullable String sortId, @Nullable V9FinalAnswerData data) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return new V9FinalAnswer(componentId, componentType, sortId, data);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9FinalAnswer)) {
            return false;
        }
        V9FinalAnswer v9FinalAnswer = (V9FinalAnswer) other;
        return Intrinsics.areEqual(this.componentId, v9FinalAnswer.componentId) && Intrinsics.areEqual(this.componentType, v9FinalAnswer.componentType) && Intrinsics.areEqual(this.sortId, v9FinalAnswer.sortId) && Intrinsics.areEqual(this.data, v9FinalAnswer.data);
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
    public final V9FinalAnswerData getData() {
        return this.data;
    }

    @Nullable
    public final String getSortId() {
        return this.sortId;
    }

    public int hashCode() {
        String str = this.componentId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.componentType.hashCode()) * 31;
        String str2 = this.sortId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        V9FinalAnswerData v9FinalAnswerData = this.data;
        return iHashCode2 + (v9FinalAnswerData != null ? v9FinalAnswerData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9FinalAnswer(componentId=" + this.componentId + ", componentType=" + this.componentType + ", sortId=" + this.sortId + ", data=" + this.data + ")";
    }

    public /* synthetic */ V9FinalAnswer(String str, String str2, String str3, V9FinalAnswerData v9FinalAnswerData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? "final_answer" : str2, str3, v9FinalAnswerData);
    }
}
