package com.mathsolvenow.panda.ui.detail.v9;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9Event.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/V9OthersData;", "", "others", "", V9EventType.ContentSection.THINKING, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getOthers", "()Ljava/lang/String;", "getThinking", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class V9OthersData {

    @Nullable
    private final String others;

    @Nullable
    private final String thinking;

    public V9OthersData(@Nullable String str, @Nullable String str2) {
        this.others = str;
        this.thinking = str2;
    }

    public static /* synthetic */ V9OthersData copy$default(V9OthersData v9OthersData, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = v9OthersData.others;
        }
        if ((i & 2) != 0) {
            str2 = v9OthersData.thinking;
        }
        return v9OthersData.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOthers() {
        return this.others;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getThinking() {
        return this.thinking;
    }

    @NotNull
    public final V9OthersData copy(@Nullable String others, @Nullable String thinking) {
        return new V9OthersData(others, thinking);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V9OthersData)) {
            return false;
        }
        V9OthersData v9OthersData = (V9OthersData) other;
        return Intrinsics.areEqual(this.others, v9OthersData.others) && Intrinsics.areEqual(this.thinking, v9OthersData.thinking);
    }

    @Nullable
    public final String getOthers() {
        return this.others;
    }

    @Nullable
    public final String getThinking() {
        return this.thinking;
    }

    public int hashCode() {
        String str = this.others;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.thinking;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "V9OthersData(others=" + this.others + ", thinking=" + this.thinking + ")";
    }
}
