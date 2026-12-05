package io.cloudx.sdk.internal;

import io.cloudx.sdk.CloudXReward;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CXReward.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001c"}, d2 = {"Lio/cloudx/sdk/internal/CXReward;", "Lio/cloudx/sdk/CloudXReward;", "", "amount", "", "label", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lio/cloudx/sdk/internal/CXReward;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getAmount", "b", "Ljava/lang/String;", "getLabel", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CXReward implements CloudXReward {
    public static final int DEFAULT_AMOUNT = 0;

    @NotNull
    public static final String DEFAULT_LABEL = "";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int amount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    public CXReward(int i, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.amount = i;
        this.label = label;
    }

    public static /* synthetic */ CXReward copy$default(CXReward cXReward, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cXReward.amount;
        }
        if ((i2 & 2) != 0) {
            str = cXReward.label;
        }
        return cXReward.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final CXReward copy(int amount, @NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new CXReward(amount, label);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CXReward)) {
            return false;
        }
        CXReward cXReward = (CXReward) other;
        return this.amount == cXReward.amount && Intrinsics.areEqual(this.label, cXReward.label);
    }

    @Override // io.cloudx.sdk.CloudXReward
    public int getAmount() {
        return this.amount;
    }

    @Override // io.cloudx.sdk.CloudXReward
    @NotNull
    public String getLabel() {
        return this.label;
    }

    public int hashCode() {
        return (Integer.hashCode(this.amount) * 31) + this.label.hashCode();
    }

    @NotNull
    public String toString() {
        return "CXReward(amount=" + this.amount + ", label=" + this.label + ')';
    }
}
