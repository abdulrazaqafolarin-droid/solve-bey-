package com.mathsolvenow.panda.analytics;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustAttribution;
import com.facebook.FacebookSdk;
import com.facebook.appevents.AppEventsLogger;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.preference.Preferences;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.qonversion.android.sdk.Qonversion;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaAppDataCollector.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataCollector;", "", "<init>", "()V", "", "reason", "Lcom/adjust/sdk/AdjustAttribution;", "attribution", "", ToolBar.REFRESH, "(Ljava/lang/String;Lcom/adjust/sdk/AdjustAttribution;)V", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "f", "(Lcom/adjust/sdk/AdjustAttribution;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "Landroid/content/Context;", "context", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "e", "(Landroid/content/Context;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "g", "(Landroid/content/Context;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "Lkotlin/Function1;", "Landroid/os/StatFs;", "", "read", "j", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/analytics/MetaAppDataRefresher;", "a", "Lcom/mathsolvenow/panda/analytics/MetaAppDataRefresher;", "refresher", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetaAppDataCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAppDataCollector.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,95:1\n89#1,5:96\n89#1,5:101\n89#1,5:106\n89#1,5:111\n89#1,5:116\n89#1,5:121\n89#1,5:126\n89#1,5:135\n89#1,5:140\n89#1,5:145\n1#2:131\n774#3:132\n865#3,2:133\n*S KotlinDebug\n*F\n+ 1 MetaAppDataCollector.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataCollector\n*L\n45#1:96,5\n48#1:101,5\n49#1:106,5\n50#1:111,5\n51#1:116,5\n57#1:121,5\n66#1:126,5\n71#1:135,5\n72#1:140,5\n83#1:145,5\n70#1:132\n70#1:133,2\n*E\n"})
public final class MetaAppDataCollector {

    @NotNull
    public static final MetaAppDataCollector INSTANCE;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final MetaAppDataRefresher refresher;

    static {
        MetaAppDataCollector metaAppDataCollector = new MetaAppDataCollector();
        INSTANCE = metaAppDataCollector;
        refresher = new MetaAppDataRefresher(CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())), Dispatchers.getMain(), new MetaAppDataCollector$refresher$1(metaAppDataCollector), new Function2() { // from class: com.mathsolvenow.panda.analytics.f
            public final Object invoke(Object obj, Object obj2) {
                return MetaAppDataCollector.k((String) obj, (String) obj2);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.analytics.g
            public final Object invoke(Object obj) {
                return MetaAppDataCollector.l((String) obj);
            }
        });
    }

    public static final long h(StatFs statFs) {
        Intrinsics.checkNotNullParameter(statFs, "it");
        return statFs.getTotalBytes();
    }

    public static final long i(StatFs statFs) {
        Intrinsics.checkNotNullParameter(statFs, "it");
        return statFs.getAvailableBytes();
    }

    public static final Unit k(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        Qonversion.Companion.getSharedInstance().setCustomUserProperty(str, str2);
        return Unit.INSTANCE;
    }

    public static final Unit l(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogUtils.INSTANCE.debugInfo("MetaAppData", str);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void refresh$default(MetaAppDataCollector metaAppDataCollector, String str, AdjustAttribution adjustAttribution, int i, Object obj) {
        if ((i & 2) != 0) {
            adjustAttribution = null;
        }
        metaAppDataCollector.refresh(str, adjustAttribution);
    }

    public final MetaAppDataContract.AdvertisingIdState e(Context context) {
        AdvertisingIdClient.Info advertisingIdInfo;
        try {
            advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
        } catch (Exception unused) {
            advertisingIdInfo = null;
        }
        return advertisingIdInfo == null ? new MetaAppDataContract.AdvertisingIdState(null, false, true) : new MetaAppDataContract.AdvertisingIdState(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled(), false);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0050 A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #4 {Exception -> 0x0052, blocks: (B:26:0x004a, B:28:0x0050), top: B:40:0x004a }] */
    public final MetaAppDataContract.Signals f(AdjustAttribution attribution) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean bool;
        Boolean boolValueOf3;
        Boolean bool2;
        String anonymousAppDeviceGUID;
        String str;
        Application appContext = KtxKt.getAppContext();
        String str2 = null;
        try {
            boolValueOf = Boolean.valueOf(FacebookSdk.isInitialized());
        } catch (Exception unused) {
            boolValueOf = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        MetaAppDataContract.DeviceInfo deviceInfoG = g(appContext);
        MetaAppDataContract.AdvertisingIdState advertisingIdStateE = e(appContext);
        if (zAreEqual) {
            try {
                boolValueOf2 = Boolean.valueOf(FacebookSdk.getAdvertiserIDCollectionEnabled());
            } catch (Exception unused2) {
                boolValueOf2 = null;
            }
            bool = boolValueOf2;
        } else {
            bool = null;
        }
        if (zAreEqual) {
            try {
                boolValueOf3 = Boolean.valueOf(FacebookSdk.getLimitEventAndDataUsage(appContext));
            } catch (Exception unused3) {
                boolValueOf3 = null;
            }
            bool2 = boolValueOf3;
        } else {
            bool2 = null;
        }
        if (zAreEqual) {
            try {
                anonymousAppDeviceGUID = AppEventsLogger.Companion.getAnonymousAppDeviceGUID(appContext);
            } catch (Exception unused4) {
                anonymousAppDeviceGUID = null;
            }
            str = anonymousAppDeviceGUID;
        } else {
            str = null;
        }
        if (attribution == null) {
            try {
                attribution = Adjust.getAttribution();
                if (attribution != null) {
                    str2 = attribution.clickLabel;
                }
            } catch (Exception unused5) {
            }
        } else if (attribution != null) {
            str2 = attribution.clickLabel;
        }
        return new MetaAppDataContract.Signals(deviceInfoG, advertisingIdStateE, bool, bool2, str, str2);
    }

    public final MetaAppDataContract.DeviceInfo g(Context context) {
        Locale locale;
        String strJoinToString$default;
        String displayName;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TimeZone timeZone = TimeZone.getDefault();
        String networkOperatorName = null;
        try {
            locale = context.getResources().getConfiguration().getLocales().get(0);
        } catch (Exception unused) {
            locale = null;
        }
        String packageName = context.getPackageName();
        String str = Build.VERSION.RELEASE;
        String str2 = Build.MODEL;
        if (locale != null) {
            List listListOf = CollectionsKt.listOf(new String[]{locale.getLanguage(), locale.getCountry()});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        } else {
            strJoinToString$default = null;
        }
        try {
            displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date()), 0);
        } catch (Exception unused2) {
            displayName = null;
        }
        try {
            Object systemService = context.getSystemService(Preferences.GLOBAL_MMKV_ID);
            TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (telephonyManager != null) {
                networkOperatorName = telephonyManager.getNetworkOperatorName();
            }
        } catch (Exception unused3) {
        }
        return new MetaAppDataContract.DeviceInfo(packageName, "126", BuildConfig.VERSION_NAME, str, str2, strJoinToString$default, displayName, networkOperatorName, String.valueOf(displayMetrics.widthPixels), String.valueOf(displayMetrics.heightPixels), MetaAppDataContract.INSTANCE.formatDensity(displayMetrics.density), String.valueOf(Runtime.getRuntime().availableProcessors()), j(new Function1() { // from class: com.mathsolvenow.panda.analytics.d
            public final Object invoke(Object obj2) {
                return Long.valueOf(MetaAppDataCollector.h((StatFs) obj2));
            }
        }), j(new Function1() { // from class: com.mathsolvenow.panda.analytics.e
            public final Object invoke(Object obj2) {
                return Long.valueOf(MetaAppDataCollector.i((StatFs) obj2));
            }
        }), timeZone.getID());
    }

    public final String j(Function1<? super StatFs, Long> read) {
        try {
            if (Intrinsics.areEqual(Environment.getExternalStorageState(), "mounted")) {
                return MetaAppDataContract.INSTANCE.bytesToGb(((Number) read.invoke(new StatFs(Environment.getExternalStorageDirectory().getPath()))).longValue());
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void refresh(@NotNull String reason, @Nullable AdjustAttribution attribution) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        refresher.refresh(reason, attribution);
    }
}
