package io.cloudx.sdk.internal.config;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXErrorCode;
import io.cloudx.sdk.CloudXErrorKt;
import io.cloudx.sdk.internal.AdType;
import io.cloudx.sdk.internal.util.CXResult;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdUnitValidator.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\f\u0010\n\u001a)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0012\u0010\n\u001a/\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00002\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/config/Config$AdUnit;", "Lio/cloudx/sdk/internal/AdType;", "toAdType", "(Lio/cloudx/sdk/internal/config/Config$AdUnit;)Lio/cloudx/sdk/internal/AdType;", "Lio/cloudx/sdk/internal/config/Config;", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Interstitial;", "validateInterstitialAdUnit", "(Lio/cloudx/sdk/internal/config/Config;Ljava/lang/String;)Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Rewarded;", "validateRewardedAdUnit", "expectedAdType", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Banner;", "validateBannerAdUnit", "(Lio/cloudx/sdk/internal/config/Config;Ljava/lang/String;Lio/cloudx/sdk/internal/AdType;)Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config$AdUnit$Native;", "validateNativeAdUnit", "foundAdUnit", "Lio/cloudx/sdk/CloudXError;", "a", "(Lio/cloudx/sdk/internal/config/Config;Ljava/lang/String;Lio/cloudx/sdk/internal/config/Config$AdUnit;Lio/cloudx/sdk/internal/AdType;)Lio/cloudx/sdk/CloudXError;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdUnitValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdUnitValidator.kt\nio/cloudx/sdk/internal/config/AdUnitValidatorKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,122:1\n506#2,7:123\n*S KotlinDebug\n*F\n+ 1 AdUnitValidator.kt\nio/cloudx/sdk/internal/config/AdUnitValidatorKt\n*L\n102#1:123,7\n*E\n"})
public final class AdUnitValidatorKt {
    public static final CloudXError a(Config config, String str, Config.AdUnit adUnit, AdType adType) {
        if (adUnit != null) {
            if (Intrinsics.areEqual(toAdType(adUnit), adType)) {
                return null;
            }
            AdType adType2 = toAdType(adUnit);
            CloudXErrorCode invalid_ad_unit = CloudXErrorCode.INSTANCE.getINVALID_AD_UNIT();
            StringBuilder sb = new StringBuilder();
            sb.append("Ad unit '");
            sb.append(str);
            sb.append("' exists but has wrong ad type. Requested: ");
            sb.append(adType.getClass().getSimpleName());
            sb.append(", Actual: ");
            sb.append(adType2 != null ? adType2.getClass().getSimpleName() : "Unknown");
            sb.append('.');
            return CloudXErrorKt.toCloudXError$default(invalid_ad_unit, sb.toString(), null, 2, null);
        }
        Map<String, Config.AdUnit> adUnits = config.getAdUnits();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Config.AdUnit> entry : adUnits.entrySet()) {
            if (Intrinsics.areEqual(toAdType(entry.getValue()), adType)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap.keySet(), ", ", null, null, 0, null, null, 62, null);
        return CloudXErrorKt.toCloudXError$default(CloudXErrorCode.INSTANCE.getINVALID_AD_UNIT(), "Ad unit '" + str + "' not found in SDK configuration. Available " + adType.getCom.unity3d.ads.metadata.MediationMetaData.KEY_NAME java.lang.String() + " ad units: [" + strJoinToString$default + "].", null, 2, null);
    }

    @Nullable
    public static final AdType toAdType(@NotNull Config.AdUnit adUnit) {
        Intrinsics.checkNotNullParameter(adUnit, "<this>");
        if (adUnit instanceof Config.AdUnit.Banner.MREC) {
            return AdType.Banner.MREC.INSTANCE;
        }
        if (adUnit instanceof Config.AdUnit.Banner.Standard) {
            return AdType.Banner.Standard.INSTANCE;
        }
        if (adUnit instanceof Config.AdUnit.Interstitial) {
            return AdType.Interstitial.INSTANCE;
        }
        if (adUnit instanceof Config.AdUnit.Rewarded) {
            return AdType.Rewarded.INSTANCE;
        }
        if (adUnit instanceof Config.AdUnit.Native) {
            return AdType.Native.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final CXResult<Config.AdUnit.Banner> validateBannerAdUnit(@NotNull Config config, @NotNull String adUnitId, @NotNull AdType expectedAdType) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(expectedAdType, "expectedAdType");
        Config.AdUnit adUnit = config.getAdUnits().get(adUnitId);
        CloudXError cloudXErrorA = a(config, adUnitId, adUnit, expectedAdType);
        if (cloudXErrorA != null) {
            return new CXResult.Failure(cloudXErrorA);
        }
        Intrinsics.checkNotNull(adUnit, "null cannot be cast to non-null type io.cloudx.sdk.internal.config.Config.AdUnit.Banner");
        return new CXResult.Success((Config.AdUnit.Banner) adUnit);
    }

    @NotNull
    public static final CXResult<Config.AdUnit.Interstitial> validateInterstitialAdUnit(@NotNull Config config, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Config.AdUnit adUnit = config.getAdUnits().get(adUnitId);
        CloudXError cloudXErrorA = a(config, adUnitId, adUnit, AdType.Interstitial.INSTANCE);
        if (cloudXErrorA != null) {
            return new CXResult.Failure(cloudXErrorA);
        }
        Intrinsics.checkNotNull(adUnit, "null cannot be cast to non-null type io.cloudx.sdk.internal.config.Config.AdUnit.Interstitial");
        return new CXResult.Success((Config.AdUnit.Interstitial) adUnit);
    }

    @NotNull
    public static final CXResult<Config.AdUnit.Native> validateNativeAdUnit(@NotNull Config config, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Config.AdUnit adUnit = config.getAdUnits().get(adUnitId);
        CloudXError cloudXErrorA = a(config, adUnitId, adUnit, AdType.Native.INSTANCE);
        if (cloudXErrorA != null) {
            return new CXResult.Failure(cloudXErrorA);
        }
        Intrinsics.checkNotNull(adUnit, "null cannot be cast to non-null type io.cloudx.sdk.internal.config.Config.AdUnit.Native");
        return new CXResult.Success((Config.AdUnit.Native) adUnit);
    }

    @NotNull
    public static final CXResult<Config.AdUnit.Rewarded> validateRewardedAdUnit(@NotNull Config config, @NotNull String adUnitId) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Config.AdUnit adUnit = config.getAdUnits().get(adUnitId);
        CloudXError cloudXErrorA = a(config, adUnitId, adUnit, AdType.Rewarded.INSTANCE);
        if (cloudXErrorA != null) {
            return new CXResult.Failure(cloudXErrorA);
        }
        Intrinsics.checkNotNull(adUnit, "null cannot be cast to non-null type io.cloudx.sdk.internal.config.Config.AdUnit.Rewarded");
        return new CXResult.Success((Config.AdUnit.Rewarded) adUnit);
    }
}
