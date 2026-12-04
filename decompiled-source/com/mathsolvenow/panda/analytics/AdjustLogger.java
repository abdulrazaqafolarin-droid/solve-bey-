package com.mathsolvenow.panda.analytics;

import android.content.Context;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAdRevenue;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustConfig;
import com.adjust.sdk.AdjustEvent;
import com.adjust.sdk.OnAttributionChangedListener;
import com.google.android.gms.ads.AdValue;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdjustLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/analytics/AdjustLogger;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialize", "(Landroid/content/Context;)V", "", "eventToken", "", "parameters", "logEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/android/gms/ads/AdValue;", "adValue", "logAdmobRevenue", "(Lcom/google/android/gms/ads/AdValue;)V", "", "revenueUsd", "currency", "networkName", "logCloudXRevenue", "(DLjava/lang/String;Ljava/lang/String;)V", "Lcom/adjust/sdk/AdjustAttribution;", "adjustAttribution", "c", "(Lcom/adjust/sdk/AdjustAttribution;)V", FirebaseEvent.Solve_Success_UV, "Ljava/lang/String;", FirebaseEvent.Solve_Success_PV, "adTop30", "soleve3Day3quesion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdjustLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustLogger.kt\ncom/mathsolvenow/panda/analytics/AdjustLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,145:1\n1#2:146\n465#3:147\n415#3:148\n1252#4,4:149\n*S KotlinDebug\n*F\n+ 1 AdjustLogger.kt\ncom/mathsolvenow/panda/analytics/AdjustLogger\n*L\n92#1:147\n92#1:148\n92#1:149,4\n*E\n"})
public final class AdjustLogger {

    @NotNull
    public static final AdjustLogger INSTANCE = new AdjustLogger();

    @NotNull
    public static final String Solve_Success_PV = "182k36";

    @NotNull
    public static final String Solve_Success_UV = "1tysc0";

    @NotNull
    public static final String adTop30 = "7oe4x3";

    @NotNull
    public static final String soleve3Day3quesion = "4svszh";

    public static final void b(AdjustAttribution adjustAttribution) {
        Intrinsics.checkNotNullParameter(adjustAttribution, "attribution");
        INSTANCE.c(adjustAttribution);
        MetaAppDataCollector.INSTANCE.refresh("adjust_attribution", adjustAttribution);
        LogUtils.INSTANCE.debugInfo("AdjustLogger", "归因变更 attribution:" + adjustAttribution);
    }

    public static /* synthetic */ void logCloudXRevenue$default(AdjustLogger adjustLogger, double d, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "USD";
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        adjustLogger.logCloudXRevenue(d, str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logEvent$default(AdjustLogger adjustLogger, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        adjustLogger.logEvent(str, map);
    }

    public final void c(AdjustAttribution adjustAttribution) {
        try {
            String str = adjustAttribution.network;
            String str2 = adjustAttribution.campaign;
            String str3 = adjustAttribution.adgroup;
            String str4 = adjustAttribution.creative;
            String str5 = adjustAttribution.costType;
            Double d = adjustAttribution.costAmount;
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("network", str), TuplesKt.to(MBInterstitialActivity.INTENT_CAMAPIGN, str2), TuplesKt.to("adgroup", str3), TuplesKt.to("creative", str4), TuplesKt.to("costType", str5), TuplesKt.to("costAmount", Double.valueOf(d != null ? d.doubleValue() : 0.0d)), TuplesKt.to("costCurrency", adjustAttribution.costCurrency), TuplesKt.to("trackerToken", adjustAttribution.trackerToken), TuplesKt.to("trackerName", adjustAttribution.trackerName)});
            String str6 = adjustAttribution.clickLabel;
            if (str6 != null) {
                if (str6.length() <= 0) {
                    str6 = null;
                }
                if (str6 != null) {
                    mapMutableMapOf.put("web_uuid", str6);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapMutableMapOf.size()));
            for (Object obj : mapMutableMapOf.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Map.Entry entry = (Map.Entry) obj;
                String str7 = (String) entry.getKey();
                Object value = entry.getValue();
                if ((value instanceof String) && ((String) value).length() > 99) {
                    value = str7 + "超出100字符";
                }
                linkedHashMap.put(key, value);
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Channel_Adjust, linkedHashMap);
            Preferences.INSTANCE.getGlobal().putBoolean("isUploadAttribution", true);
        } catch (Exception e) {
            e.printStackTrace();
            FirebaseLogger.INSTANCE.logEvent("Channel_Adjust_Error", MapsKt.mapOf(TuplesKt.to("error", String.valueOf(e.getMessage()))));
        }
    }

    public final void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AdjustConfig adjustConfig = new AdjustConfig(context, "8acli2frwbgg", "production");
        adjustConfig.setNeedsCost(true);
        adjustConfig.setSendInBackground(true);
        adjustConfig.setOnAttributionChangedListener(new OnAttributionChangedListener() { // from class: com.mathsolvenow.panda.analytics.a
            public final void onAttributionChanged(AdjustAttribution adjustAttribution) {
                AdjustLogger.b(adjustAttribution);
            }
        });
        Adjust.onCreate(adjustConfig);
        AdjustAttribution attribution = Adjust.getAttribution();
        if (attribution != null) {
            if (!Preferences.INSTANCE.getGlobal().getBoolean("isUploadAttribution", false)) {
                INSTANCE.c(attribution);
            }
            LogUtils.INSTANCE.debugInfo("AdjustLogger", "获取归因信息 adjustattribution:" + attribution.fbInstallReferrer);
        }
    }

    public final void logAdmobRevenue(@Nullable AdValue adValue) {
        if (adValue == null) {
            return;
        }
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue("admob_sdk");
        adjustAdRevenue.setRevenue(Double.valueOf(adValue.getValueMicros() / 1000000.0d), adValue.getCurrencyCode());
        Adjust.trackAdRevenue(adjustAdRevenue);
    }

    public final void logCloudXRevenue(double revenueUsd, @NotNull String currency, @Nullable String networkName) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        if (revenueUsd <= 0.0d) {
            return;
        }
        AdjustAdRevenue adjustAdRevenue = new AdjustAdRevenue("mopub");
        adjustAdRevenue.setRevenue(Double.valueOf(revenueUsd), currency);
        if (networkName != null && networkName.length() != 0) {
            adjustAdRevenue.setAdRevenueNetwork(networkName);
        }
        Adjust.trackAdRevenue(adjustAdRevenue);
    }

    public final void logEvent(@NotNull String eventToken, @Nullable Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(eventToken, "eventToken");
        AdjustEvent adjustEvent = new AdjustEvent(eventToken);
        if (parameters != null) {
            for (Map.Entry<String, String> entry : parameters.entrySet()) {
                adjustEvent.addCallbackParameter(entry.getKey(), entry.getValue());
            }
        }
        Adjust.trackEvent(adjustEvent);
        LogUtils.INSTANCE.debugInfo("AdjustLogger", "eventToken :" + eventToken + " , parameters:" + parameters);
    }
}
