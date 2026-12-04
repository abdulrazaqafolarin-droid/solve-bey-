package com.mathsolvenow.panda.analytics;

import ai.solvely.bugtags.Bugtags;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.ktx.FirebaseCrashlyticsKt;
import com.google.firebase.ktx.Firebase;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.ad.cloudx.bid.BidSession;
import com.mathsolvenow.panda.app.ad.cloudx.bid.CXbidFloorBridge;
import com.mathsolvenow.panda.app.ad.helper.AdRevenueHelper;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FirebaseLogger.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0004\b\u000b\u0010\u000fJ[\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001a\u0010\u001bJe\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00162\b\b\u0002\u0010\u001d\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\t¢\u0006\u0004\b\"\u0010\fJ3\u0010&\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010%\u001a\u00020\u0016H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003R\u0014\u0010)\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/analytics/FirebaseLogger;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialize", "(Landroid/content/Context;)V", "", "eventName", "logEvent", "(Ljava/lang/String;)V", "", "params", "(Ljava/lang/String;Ljava/util/Map;)V", "Lcom/google/android/gms/ads/AdValue;", "value", "format", "unitId", "adType", "adPosition", "", "loadAdValue", "loadAdValueCurrency", "loadAdValuePrecision", "logAdmobRevenue", "(Lcom/google/android/gms/ads/AdValue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "revenueUsd", "currency", "networkName", "logCloudXRevenue", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "userId", "saveUserId", "Landroid/os/Bundle;", "bundle", "actualValue", "f", "(Landroid/os/Bundle;Ljava/lang/Double;Ljava/lang/String;D)V", "c", "KEY_FIREBASE_PSEUDO_ID", "Ljava/lang/String;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "a", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "firebaseAnalytics", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseLogger.kt\ncom/mathsolvenow/panda/analytics/FirebaseLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,258:1\n190#1,26:260\n190#1,26:286\n1#2:259\n*S KotlinDebug\n*F\n+ 1 FirebaseLogger.kt\ncom/mathsolvenow/panda/analytics/FirebaseLogger\n*L\n85#1:260,26\n124#1:286,26\n*E\n"})
public final class FirebaseLogger {

    @NotNull
    public static final FirebaseLogger INSTANCE = new FirebaseLogger();

    @NotNull
    public static final String KEY_FIREBASE_PSEUDO_ID = "firebase_pseudo_id";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static FirebaseAnalytics firebaseAnalytics;

    public static final void d(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            Preferences preferences = Preferences.INSTANCE;
            if (!Intrinsics.areEqual(preferences.getGlobal().getString(KEY_FIREBASE_PSEUDO_ID, ""), str)) {
                preferences.getGlobal().putString(KEY_FIREBASE_PSEUDO_ID, str);
                UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
                if (userInfoData != null) {
                    FlutterMethodViewModel.postUserInfo$default(AppKt.getFlutterMethodViewModel(), userInfoData, null, new Function1() { // from class: com.mathsolvenow.panda.analytics.c
                        public final Object invoke(Object obj) {
                            return FirebaseLogger.e((ApiResponse) obj);
                        }
                    }, 2, null);
                }
            }
            if (str != null) {
                AppKt.getQsViewModel().setFirebasePseudoId(str);
            }
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "获取到pseudoId:" + str);
        }
    }

    public static final Unit e(ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "result");
        LogUtils.INSTANCE.debugInfo("获取fireBase PseudoId，更新服务器id完成 result : " + apiResponse);
        return Unit.INSTANCE;
    }

    public final void c() {
        FirebaseAnalytics.getInstance(KtxKt.getAppContext()).getAppInstanceId().addOnCompleteListener(new OnCompleteListener() { // from class: com.mathsolvenow.panda.analytics.b
            public final void onComplete(Task task) {
                FirebaseLogger.d(task);
            }
        });
    }

    public final void f(Bundle bundle, Double loadAdValue, String loadAdValueCurrency, double actualValue) {
        String str;
        if (loadAdValue == null) {
            bundle.putString(FirebaseEvent.PARAMS_Load_Vs_Actual, "load_unavailable");
            return;
        }
        bundle.putDouble(FirebaseEvent.PARAMS_Load_Ad_Value, loadAdValue.doubleValue());
        if (loadAdValueCurrency == null) {
            loadAdValueCurrency = "";
        }
        bundle.putString(FirebaseEvent.PARAMS_Load_Ad_Value_Currency, loadAdValueCurrency);
        double dDoubleValue = loadAdValue.doubleValue() > 0.0d ? actualValue / loadAdValue.doubleValue() : -1.0d;
        if (dDoubleValue < 0.0d) {
            str = "load_value_zero";
        } else if (dDoubleValue > 1.2d) {
            str = "actual_much_higher";
        } else if (dDoubleValue > 1.05d) {
            str = "actual_higher";
        } else if (dDoubleValue < 0.8d) {
            str = "actual_much_lower";
        } else {
            str = dDoubleValue < 0.95d ? "actual_lower" : "similar";
        }
        bundle.putString(FirebaseEvent.PARAMS_Load_Vs_Actual, str);
        LogUtils.INSTANCE.debugInfo("FirebaseLogger", "loadAdValue:" + loadAdValue + ",actualValue:" + actualValue + ",comparison:" + str);
    }

    public final void initialize(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        c();
    }

    public final void logAdmobRevenue(@NotNull AdValue value, @Nullable String format, @NotNull String unitId, @NotNull String adType, @NotNull String adPosition, @Nullable Double loadAdValue, @Nullable String loadAdValueCurrency, @Nullable String loadAdValuePrecision) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        double valueMicros = value.getValueMicros() / 1000000.0d;
        String currencyCode = value.getCurrencyCode();
        try {
            Bundle bundle = new Bundle();
            bundle.putString("ad_platform", "Admob");
            bundle.putString("ad_source", "Admob");
            bundle.putString("platform", "Admob");
            bundle.putString(FirebaseEvent.PARAMS_AD_POSITION, adPosition);
            if (!TextUtils.isEmpty(format)) {
                bundle.putString("ad_format", format);
            }
            bundle.putString("ad_unit_name", unitId);
            bundle.putDouble("value", valueMicros);
            bundle.putString("currency", currencyCode);
            bundle.putString("ad_type", adType);
            if (loadAdValue != null) {
                bundle.putString(FirebaseEvent.PARAMS_Load_Ad_Value_Precision, loadAdValuePrecision == null ? "" : loadAdValuePrecision);
            }
            INSTANCE.f(bundle, loadAdValue, loadAdValueCurrency, valueMicros);
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            FirebaseAnalytics firebaseAnalytics3 = null;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            firebaseAnalytics2.logEvent("ad_impression_revenue", bundle);
            FirebaseAnalytics firebaseAnalytics4 = firebaseAnalytics;
            if (firebaseAnalytics4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
            } else {
                firebaseAnalytics3 = firebaseAnalytics4;
            }
            firebaseAnalytics3.logEvent("ad_impression_revenue_copy", bundle);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "eventName:ad_impression_revenue,platform:Admob,adPosition:" + adPosition + ",adType:" + adType + ",value:" + valueMicros + ",currency:" + currencyCode + ",adid:" + unitId);
            AdRevenueHelper.INSTANCE.recordAdRevenue(value);
            try {
                FacebookLogger.INSTANCE.logAdmobRevenue(value, format, unitId, adType, adPosition);
            } catch (Exception e) {
                e = e;
                Log.w("FirebaseLogger", "eventName:ad_impression_revenue(Admob)", e);
            }
        } catch (Exception e2) {
            e = e2;
        }
        CXbidFloorBridge.INSTANCE.notifyPaidEvent(adPosition, valueMicros, "Admob_onPaid");
    }

    public final void logCloudXRevenue(double revenueUsd, @NotNull String currency, @Nullable String format, @NotNull String unitId, @NotNull String adType, @NotNull String adPosition, @Nullable String networkName, @Nullable Double loadAdValue, @Nullable String loadAdValueCurrency) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(unitId, "unitId");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(adPosition, "adPosition");
        String str = networkName == null ? "CloudX" : networkName;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("ad_platform", "CloudX");
            bundle.putString("ad_source", str);
            bundle.putString("platform", "CloudX");
            bundle.putString(FirebaseEvent.PARAMS_AD_POSITION, adPosition);
            if (!TextUtils.isEmpty(format)) {
                bundle.putString("ad_format", format);
            }
            bundle.putString("ad_unit_name", unitId);
            bundle.putDouble("value", revenueUsd);
            bundle.putString("currency", currency);
            bundle.putString("ad_type", adType);
            bundle.putString(FirebaseEvent.PARAMS_Adapter_Name, networkName == null ? "" : networkName);
            INSTANCE.f(bundle, loadAdValue, loadAdValueCurrency, revenueUsd);
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            FirebaseAnalytics firebaseAnalytics3 = null;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            firebaseAnalytics2.logEvent("ad_impression_revenue", bundle);
            FirebaseAnalytics firebaseAnalytics4 = firebaseAnalytics;
            if (firebaseAnalytics4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
            } else {
                firebaseAnalytics3 = firebaseAnalytics4;
            }
            firebaseAnalytics3.logEvent("ad_impression_revenue_copy", bundle);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "eventName:ad_impression_revenue,platform:CloudX,adPosition:" + adPosition + ",adType:" + adType + ",value:" + revenueUsd + ",currency:" + currency + ",adid:" + unitId);
            AdRevenueHelper.INSTANCE.recordCloudXRevenue(revenueUsd, currency);
            FacebookLogger.INSTANCE.logCloudXRevenue(revenueUsd, currency, format, unitId, adType, adPosition);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "eventName:ad_impression_revenue(CloudX)", e);
        }
        CXbidFloorBridge.INSTANCE.notifyPaidEvent(adPosition, revenueUsd, "CloudX_onPaid");
    }

    public final void logEvent(@NotNull String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            firebaseAnalytics2.logEvent(eventName, new Bundle());
            Bugtags.track$default(eventName, (Map) null, (String) null, 6, (Object) null);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "eventName:" + eventName);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "eventName:" + eventName, e);
        }
    }

    public final void saveUserId(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        try {
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            firebaseAnalytics2.setUserId(userId);
            FirebaseCrashlyticsKt.getCrashlytics(Firebase.INSTANCE).setUserId(userId);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "saveUserId:" + userId);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "saveUserId:" + userId, e);
        }
    }

    public final void logEvent(@NotNull String eventName, @NotNull Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Map<String, Object> mutableMap = MapsKt.toMutableMap(params);
            BidSession.INSTANCE.decorateIfOcrAdEvent(mutableMap);
            Bundle bundle = new Bundle();
            for (Map.Entry<String, Object> entry : mutableMap.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    bundle.putString(key, (String) value);
                } else if (value instanceof Integer) {
                    bundle.putInt(key, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    bundle.putLong(key, ((Number) value).longValue());
                } else if (value instanceof Double) {
                    bundle.putDouble(key, ((Number) value).doubleValue());
                } else if (value instanceof Boolean) {
                    bundle.putBoolean(key, ((Boolean) value).booleanValue());
                } else {
                    Log.w("FirebaseLogger", "Type of parameter \"" + key + "\" not supported.");
                }
            }
            FirebaseAnalytics firebaseAnalytics2 = firebaseAnalytics;
            if (firebaseAnalytics2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firebaseAnalytics");
                firebaseAnalytics2 = null;
            }
            firebaseAnalytics2.logEvent(eventName, bundle);
            Bugtags.track$default(eventName, mutableMap, (String) null, 4, (Object) null);
            LogUtils.INSTANCE.debugInfo("FirebaseLogger", "eventName:" + eventName + ",params:" + mutableMap);
        } catch (Exception e) {
            Log.w("FirebaseLogger", "eventName:" + eventName + ",params:" + params, e);
        }
    }
}
