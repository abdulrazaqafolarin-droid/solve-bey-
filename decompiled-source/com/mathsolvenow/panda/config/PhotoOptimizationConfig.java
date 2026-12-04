package com.mathsolvenow.panda.config;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PhotoConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/config/PhotoOptimizationConfig;", "Ljava/io/Serializable;", "enable", "", "photoSize", "", "blackConfig", "Lcom/mathsolvenow/panda/config/BlackConfig;", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/mathsolvenow/panda/config/BlackConfig;)V", "getEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPhotoSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBlackConfig", "()Lcom/mathsolvenow/panda/config/BlackConfig;", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Lcom/mathsolvenow/panda/config/BlackConfig;)Lcom/mathsolvenow/panda/config/PhotoOptimizationConfig;", "equals", "other", "", "hashCode", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoOptimizationConfig implements Serializable {

    @Nullable
    private final BlackConfig blackConfig;

    @Nullable
    private final Boolean enable;

    @Nullable
    private final Integer photoSize;

    public PhotoOptimizationConfig(@Nullable Boolean bool, @Nullable Integer num, @Nullable BlackConfig blackConfig) {
        this.enable = bool;
        this.photoSize = num;
        this.blackConfig = blackConfig;
    }

    public static /* synthetic */ PhotoOptimizationConfig copy$default(PhotoOptimizationConfig photoOptimizationConfig, Boolean bool, Integer num, BlackConfig blackConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = photoOptimizationConfig.enable;
        }
        if ((i & 2) != 0) {
            num = photoOptimizationConfig.photoSize;
        }
        if ((i & 4) != 0) {
            blackConfig = photoOptimizationConfig.blackConfig;
        }
        return photoOptimizationConfig.copy(bool, num, blackConfig);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPhotoSize() {
        return this.photoSize;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BlackConfig getBlackConfig() {
        return this.blackConfig;
    }

    @NotNull
    public final PhotoOptimizationConfig copy(@Nullable Boolean enable, @Nullable Integer photoSize, @Nullable BlackConfig blackConfig) {
        return new PhotoOptimizationConfig(enable, photoSize, blackConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoOptimizationConfig)) {
            return false;
        }
        PhotoOptimizationConfig photoOptimizationConfig = (PhotoOptimizationConfig) other;
        return Intrinsics.areEqual(this.enable, photoOptimizationConfig.enable) && Intrinsics.areEqual(this.photoSize, photoOptimizationConfig.photoSize) && Intrinsics.areEqual(this.blackConfig, photoOptimizationConfig.blackConfig);
    }

    @Nullable
    public final BlackConfig getBlackConfig() {
        return this.blackConfig;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Integer getPhotoSize() {
        return this.photoSize;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.photoSize;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        BlackConfig blackConfig = this.blackConfig;
        return iHashCode2 + (blackConfig != null ? blackConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PhotoOptimizationConfig(enable=" + this.enable + ", photoSize=" + this.photoSize + ", blackConfig=" + this.blackConfig + ")";
    }

    public /* synthetic */ PhotoOptimizationConfig(Boolean bool, Integer num, BlackConfig blackConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.TRUE : bool, num, blackConfig);
    }
}
