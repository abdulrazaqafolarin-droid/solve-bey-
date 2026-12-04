package com.mathsolvenow.panda.analytics;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.AdValue;
import com.mathsolvenow.libbase.util.LogUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FacebookLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J?\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/analytics/FacebookLogger;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialize", "(Landroid/content/Context;)V", "", "eventName", "logEvent", "(Ljava/lang/String;)V", "Lcom/google/android/gms/ads/AdValue;", "value", "format", "unitId", "adType", "adPosition", "logAdmobRevenue", "(Lcom/google/android/gms/ads/AdValue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "revenueUsd", "currency", "logCloudXRevenue", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/facebook/appevents/AppEventsLogger;", "a", "Lcom/facebook/appevents/AppEventsLogger;", "logger", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacebookLogger {

    @NotNull
    public static final FacebookLogger INSTANCE = new FacebookLogger();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static AppEventsLogger logger;

    public final void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        logger = AppEventsLogger.Companion.newLogger(context);
    }

    public final void logAdmobRevenue(@NotNull AdValue value, @Nullable String format, @NotNull String unitId, @NotNull String adType, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        try {
            Bundle bundle = new Bundle();
            double valueMicros = value.getValueMicros() / 1000000.0d;
            bundle.putString("fb_currency", value.getCurrencyCode());
            bundle.putString("AD_TYPE", adType);
            bundle.putString("AD_UNIT_NAME", unitId);
            bundle.putString("PARAMS_AD_POSITION", adPosition);
            bundle.putString("platform", "Admob");
            LogUtils.INSTANCE.debugInfo("faceBook", "eventName:ad_impression_revenue，adPosition:" + adPosition + ",value.currencyCode:" + value.getCurrencyCode());
            AppEventsLogger appEventsLogger = logger;
            if (appEventsLogger == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logger");
                appEventsLogger = null;
            }
            appEventsLogger.logEvent("AdImpression", valueMicros, bundle);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "eventName:ad_impression_revenue", e);
        }
    }

    public final void logCloudXRevenue(double revenueUsd, @NotNull String currency, @Nullable String format, @NotNull String unitId, @NotNull String adType, @NotNull String adPosition) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fb_currency", currency);
            bundle.putString("AD_TYPE", adType);
            bundle.putString("AD_UNIT_NAME", unitId);
            bundle.putString("PARAMS_AD_POSITION", adPosition);
            bundle.putString("platform", "CloudX");
            LogUtils.INSTANCE.debugInfo("faceBook", "eventName:ad_impression_revenue(CloudX)，adPosition:" + adPosition + ",currency:" + currency + ",value:" + revenueUsd);
            AppEventsLogger appEventsLogger = logger;
            if (appEventsLogger == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logger");
                appEventsLogger = null;
            }
            appEventsLogger.logEvent("AdImpression", revenueUsd, bundle);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "eventName:ad_impression_revenue(CloudX)", e);
        }
    }

    public final void logEvent(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            AppEventsLogger appEventsLogger = logger;
            if (appEventsLogger == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logger");
                appEventsLogger = null;
            }
            appEventsLogger.logEvent(eventName);
            LogUtils.INSTANCE.debugInfo("Facebook Logger", "eventName:" + eventName);
        } catch (Exception e) {
            Log.w("FacebookLogger", "eventName:" + eventName, e);
        }
    }
}
