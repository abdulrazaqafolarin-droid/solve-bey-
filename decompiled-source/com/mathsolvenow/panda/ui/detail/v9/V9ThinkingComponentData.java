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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9ThinkingComponentData;", "", V9EventType.ContentSection.THINKING, "", "content", "status", "thinkingTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getThinking", "()Ljava/lang/String;", "getContent", "getStatus", "getThinkingTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9ThinkingComponentData {

    @Nullable
    private final String content;

    @Nullable
    private final String status;

    @Nullable
    private final String thinking;

    @Nullable
    private final String thinkingTime;

    public V9ThinkingComponentData() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ V9ThinkingComponentData copy$default(V9ThinkingComponentData v9ThinkingComponentData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9ThinkingComponentData.thinking;
        }
        if ((i & 2) != 0) {
            str2 = v9ThinkingComponentData.content;
        }
        if ((i & 4) != 0) {
            str3 = v9ThinkingComponentData.status;
        }
        if ((i & 8) != 0) {
            str4 = v9ThinkingComponentData.thinkingTime;
        }
        return v9ThinkingComponentData.copy(str, str2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getThinkingTime() {
        return this.thinkingTime;
    }

    @NotNull
    public final V9ThinkingComponentData copy(@Nullable String thinking, @Nullable String content, @Nullable String status, @Nullable String thinkingTime) {
        return new V9ThinkingComponentData(thinking, content, status, thinkingTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9ThinkingComponentData)) {
            return false;
        }
        V9ThinkingComponentData v9ThinkingComponentData = (V9ThinkingComponentData) other;
        return Intrinsics.areEqual(this.thinking, v9ThinkingComponentData.thinking) && Intrinsics.areEqual(this.content, v9ThinkingComponentData.content) && Intrinsics.areEqual(this.status, v9ThinkingComponentData.status) && Intrinsics.areEqual(this.thinkingTime, v9ThinkingComponentData.thinkingTime);
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    @Nullable
    public final String getStatus() {
        return this.status;
    }

    @Nullable
    public final String getThinking() {
        return this.thinking;
    }

    @Nullable
    public final String getThinkingTime() {
        return this.thinkingTime;
    }

    public int hashCode() {
        String str = this.thinking;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.status;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.thinkingTime;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9ThinkingComponentData(thinking=" + this.thinking + ", content=" + this.content + ", status=" + this.status + ", thinkingTime=" + this.thinkingTime + ")";
    }

    public V9ThinkingComponentData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.thinking = str;
        this.content = str2;
        this.status = str3;
        this.thinkingTime = str4;
    }

    public /* synthetic */ V9ThinkingComponentData(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }
}
