package com.mathsolvenow.panda.config;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StreamConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/config/FireBaseStreamConfig;", "Ljava/io/Serializable;", "enable", "", "blackConfig", "Lcom/mathsolvenow/panda/config/BlackConfig;", "<init>", "(Ljava/lang/Boolean;Lcom/mathsolvenow/panda/config/BlackConfig;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBlackConfig", "()Lcom/mathsolvenow/panda/config/BlackConfig;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/mathsolvenow/panda/config/BlackConfig;)Lcom/mathsolvenow/panda/config/FireBaseStreamConfig;", "equals", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FireBaseStreamConfig implements Serializable {

    @Nullable
    private final BlackConfig blackConfig;

    @Nullable
    private final Boolean enable;

    public FireBaseStreamConfig(@Nullable Boolean bool, @Nullable BlackConfig blackConfig) {
        this.enable = bool;
        this.blackConfig = blackConfig;
    }

    public static /* synthetic */ FireBaseStreamConfig copy$default(FireBaseStreamConfig fireBaseStreamConfig, Boolean bool, BlackConfig blackConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = fireBaseStreamConfig.enable;
        }
        if ((i & 2) != 0) {
            blackConfig = fireBaseStreamConfig.blackConfig;
        }
        return fireBaseStreamConfig.copy(bool, blackConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final BlackConfig getBlackConfig() {
        return this.blackConfig;
    }

    @NotNull
    public final FireBaseStreamConfig copy(@Nullable Boolean enable, @Nullable BlackConfig blackConfig) {
        return new FireBaseStreamConfig(enable, blackConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FireBaseStreamConfig)) {
            return false;
        }
        FireBaseStreamConfig fireBaseStreamConfig = (FireBaseStreamConfig) other;
        return Intrinsics.areEqual(this.enable, fireBaseStreamConfig.enable) && Intrinsics.areEqual(this.blackConfig, fireBaseStreamConfig.blackConfig);
    }

    @Nullable
    public final BlackConfig getBlackConfig() {
        return this.blackConfig;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        BlackConfig blackConfig = this.blackConfig;
        return iHashCode + (blackConfig != null ? blackConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FireBaseStreamConfig(enable=" + this.enable + ", blackConfig=" + this.blackConfig + ")";
    }

    public /* synthetic */ FireBaseStreamConfig(Boolean bool, BlackConfig blackConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool, blackConfig);
    }
}
