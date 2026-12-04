package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9ThinkingData;", "", "componentType", "", "componentId", V9EventType.ContentSection.THINKING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getComponentType", "()Ljava/lang/String;", "getComponentId", "getThinking", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9ThinkingData {

    @Nullable
    private final String componentId;

    @NotNull
    private final String componentType;

    @NotNull
    private final String thinking;

    public V9ThinkingData(@NotNull String str, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "componentType");
        Intrinsics.checkNotNullParameter(str3, V9EventType.ContentSection.THINKING);
        this.componentType = str;
        this.componentId = str2;
        this.thinking = str3;
    }

    public static /* synthetic */ V9ThinkingData copy$default(V9ThinkingData v9ThinkingData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9ThinkingData.componentType;
        }
        if ((i & 2) != 0) {
            str2 = v9ThinkingData.componentId;
        }
        if ((i & 4) != 0) {
            str3 = v9ThinkingData.thinking;
        }
        return v9ThinkingData.copy(str, str2, str3);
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

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @NotNull
    public final V9ThinkingData copy(@NotNull String componentType, @Nullable String componentId, @NotNull String thinking) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        Intrinsics.checkNotNullParameter(thinking, V9EventType.ContentSection.THINKING);
        return new V9ThinkingData(componentType, componentId, thinking);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9ThinkingData)) {
            return false;
        }
        V9ThinkingData v9ThinkingData = (V9ThinkingData) other;
        return Intrinsics.areEqual(this.componentType, v9ThinkingData.componentType) && Intrinsics.areEqual(this.componentId, v9ThinkingData.componentId) && Intrinsics.areEqual(this.thinking, v9ThinkingData.thinking);
    }

    @Nullable
    public final String getComponentId() {
        return this.componentId;
    }

    @NotNull
    public final String getComponentType() {
        return this.componentType;
    }

    @NotNull
    public final String getThinking() {
        return this.thinking;
    }

    public int hashCode() {
        int iHashCode = this.componentType.hashCode() * 31;
        String str = this.componentId;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.thinking.hashCode();
    }

    @NotNull
    public String toString() {
        return "V9ThinkingData(componentType=" + this.componentType + ", componentId=" + this.componentId + ", thinking=" + this.thinking + ")";
    }

    public /* synthetic */ V9ThinkingData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? V9EventType.ComponentType.QUESTION_THINKING : str, str2, str3);
    }
}
