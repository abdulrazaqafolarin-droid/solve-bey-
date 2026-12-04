package com.mathsolvenow.panda.config;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BlackConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0003Ju\u0010\u001e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006'"}, d2 = {"Lcom/mathsolvenow/panda/config/BlackConfig;", "Ljava/io/Serializable;", "version", "", "Lcom/mathsolvenow/panda/config/Version;", "versionBrand", "Lcom/mathsolvenow/panda/config/VersionBrand;", "versionBrandModel", "Lcom/mathsolvenow/panda/config/VersionBrandModel;", "userIDs", "Lcom/mathsolvenow/panda/config/UserConfig;", "brands", "Lcom/mathsolvenow/panda/config/BrandConfig;", "models", "Lcom/mathsolvenow/panda/config/ModelConfig;", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getVersion", "()Ljava/util/List;", "getVersionBrand", "getVersionBrandModel", "getUserIDs", "getBrands", "getModels", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlackConfig implements Serializable {

    @Nullable
    private final List<BrandConfig> brands;

    @Nullable
    private final List<ModelConfig> models;

    @Nullable
    private final List<UserConfig> userIDs;

    @Nullable
    private final List<Version> version;

    @Nullable
    private final List<VersionBrand> versionBrand;

    @Nullable
    private final List<VersionBrandModel> versionBrandModel;

    public BlackConfig(@Nullable List<Version> list, @Nullable List<VersionBrand> list2, @Nullable List<VersionBrandModel> list3, @Nullable List<UserConfig> list4, @Nullable List<BrandConfig> list5, @Nullable List<ModelConfig> list6) {
        this.version = list;
        this.versionBrand = list2;
        this.versionBrandModel = list3;
        this.userIDs = list4;
        this.brands = list5;
        this.models = list6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlackConfig copy$default(BlackConfig blackConfig, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
        if ((i & 1) != 0) {
            list = blackConfig.version;
        }
        if ((i & 2) != 0) {
            list2 = blackConfig.versionBrand;
        }
        List list7 = list2;
        if ((i & 4) != 0) {
            list3 = blackConfig.versionBrandModel;
        }
        List list8 = list3;
        if ((i & 8) != 0) {
            list4 = blackConfig.userIDs;
        }
        List list9 = list4;
        if ((i & 16) != 0) {
            list5 = blackConfig.brands;
        }
        List list10 = list5;
        if ((i & 32) != 0) {
            list6 = blackConfig.models;
        }
        return blackConfig.copy(list, list7, list8, list9, list10, list6);
    }

    @Nullable
    public final List<Version> component1() {
        return this.version;
    }

    @Nullable
    public final List<VersionBrand> component2() {
        return this.versionBrand;
    }

    @Nullable
    public final List<VersionBrandModel> component3() {
        return this.versionBrandModel;
    }

    @Nullable
    public final List<UserConfig> component4() {
        return this.userIDs;
    }

    @Nullable
    public final List<BrandConfig> component5() {
        return this.brands;
    }

    @Nullable
    public final List<ModelConfig> component6() {
        return this.models;
    }

    @NotNull
    public final BlackConfig copy(@Nullable List<Version> version, @Nullable List<VersionBrand> versionBrand, @Nullable List<VersionBrandModel> versionBrandModel, @Nullable List<UserConfig> userIDs, @Nullable List<BrandConfig> brands, @Nullable List<ModelConfig> models) {
        return new BlackConfig(version, versionBrand, versionBrandModel, userIDs, brands, models);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlackConfig)) {
            return false;
        }
        BlackConfig blackConfig = (BlackConfig) other;
        return Intrinsics.areEqual(this.version, blackConfig.version) && Intrinsics.areEqual(this.versionBrand, blackConfig.versionBrand) && Intrinsics.areEqual(this.versionBrandModel, blackConfig.versionBrandModel) && Intrinsics.areEqual(this.userIDs, blackConfig.userIDs) && Intrinsics.areEqual(this.brands, blackConfig.brands) && Intrinsics.areEqual(this.models, blackConfig.models);
    }

    @Nullable
    public final List<BrandConfig> getBrands() {
        return this.brands;
    }

    @Nullable
    public final List<ModelConfig> getModels() {
        return this.models;
    }

    @Nullable
    public final List<UserConfig> getUserIDs() {
        return this.userIDs;
    }

    @Nullable
    public final List<Version> getVersion() {
        return this.version;
    }

    @Nullable
    public final List<VersionBrand> getVersionBrand() {
        return this.versionBrand;
    }

    @Nullable
    public final List<VersionBrandModel> getVersionBrandModel() {
        return this.versionBrandModel;
    }

    public int hashCode() {
        List<Version> list = this.version;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<VersionBrand> list2 = this.versionBrand;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<VersionBrandModel> list3 = this.versionBrandModel;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<UserConfig> list4 = this.userIDs;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<BrandConfig> list5 = this.brands;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ModelConfig> list6 = this.models;
        return iHashCode5 + (list6 != null ? list6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BlackConfig(version=" + this.version + ", versionBrand=" + this.versionBrand + ", versionBrandModel=" + this.versionBrandModel + ", userIDs=" + this.userIDs + ", brands=" + this.brands + ", models=" + this.models + ")";
    }
}
