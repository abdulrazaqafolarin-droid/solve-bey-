package com.tiktok;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tiktok.appevents.ErrorData;
import com.tiktok.appevents.TTAppEventLogger;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.TTPurchaseInfo;
import com.tiktok.appevents.TTUserInfo;
import com.tiktok.appevents.base.EventName;
import com.tiktok.appevents.base.TTBaseEvent;
import com.tiktok.appevents.edp.TTActivityLifecycleCallbacks;
import com.tiktok.iap.TTInAppPurchaseWrapper;
import com.tiktok.util.RegexUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TikTokBusinessSdk {
    public static final int INVALID_ID = -2;
    public static final String a = "com.tiktok.TikTokBusinessSdk";
    public static volatile TikTokBusinessSdk b = null;
    public static TTAppEventLogger c = null;
    public static DiskStatusListener diskListener = null;
    public static volatile boolean isActivatedLogicRun = false;
    public static AtomicBoolean j;
    public static MemoryListener memoryListener;
    public static NetworkListener networkListener;
    public static NextTimeFlushListener nextTimeFlushListener;
    public static TTConfig o;
    public static TTLogger p;
    public static CrashListener r;
    public static TTActivityLifecycleCallbacks s;
    public static final AtomicBoolean d = new AtomicBoolean(false);
    public static final AtomicBoolean e = new AtomicBoolean(false);
    public static Boolean f = Boolean.TRUE;
    public static String g = "v1.2";
    public static String h = "analytics.us.tiktok.com";
    public static LogLevel i = LogLevel.INFO;
    public static AtomicBoolean k = new AtomicBoolean(false);
    public static AtomicBoolean l = new AtomicBoolean(false);
    public static AtomicBoolean m = new AtomicBoolean(false);
    public static String n = "";
    public static final String q = UUID.randomUUID().toString();

    public interface CrashListener {
        void onCrash(Thread thread, Throwable th);
    }

    public interface DiskStatusListener {
        void onDiskChange(int i, boolean z);

        void onDumped(int i);
    }

    public interface FetchDeferredDeeplinkCompletion {
        void completion(String str, ErrorData errorData);
    }

    public enum LogLevel {
        NONE,
        INFO,
        WARN,
        DEBUG;

        public boolean log() {
            return this != NONE;
        }
    }

    public interface MemoryListener {
        void onMemoryChange(int i);
    }

    public interface NetworkListener {
        void onNetworkChange(int i, int i2, int i3, int i4, int i5);
    }

    public interface NextTimeFlushListener {
        void thresholdLeft(int i, int i2);

        void timeLeft(int i);
    }

    public interface TTInitCallback {
        void fail(int i, String str);

        void success();
    }

    public TikTokBusinessSdk(@NonNull TTConfig tTConfig) {
        LogLevel logLevel = tTConfig.g;
        i = logLevel;
        p = new TTLogger(a, logLevel);
        if (TextUtils.isEmpty(tTConfig.b) || !RegexUtil.validateAppId(tTConfig.b)) {
            tTConfig.b = "";
            p.warn("Invalid App Id!", new Object[0]);
        }
        if (tTConfig.c == null || !RegexUtil.validateTTAppId(tTConfig.c)) {
            tTConfig.c = "";
            tTConfig.d = new String[]{""};
            tTConfig.e = new BigInteger("0");
            p.warn("Invalid TikTok App Id!", new Object[0]);
        }
        if (tTConfig.q != null) {
            tTConfig.q = tTConfig.q.trim();
        }
        p.info("appId: %s, TTAppId: %s, autoIapTrack: %s", tTConfig.b, tTConfig.c, Boolean.valueOf(tTConfig.o));
        o = tTConfig;
        TTActivityLifecycleCallbacks tTActivityLifecycleCallbacks = s;
        if (tTActivityLifecycleCallbacks != null) {
            tTActivityLifecycleCallbacks.registerFirstActivity();
        }
        registerEDPLifecycleCallback(o.a);
        j = new AtomicBoolean(tTConfig.j);
        k.set(tTConfig.m);
        if (k.get()) {
            n = a(tTConfig);
        }
        l.set(tTConfig.n);
    }

    public static boolean bothIdsProvided() {
        return !onlyAppIdProvided();
    }

    public static void clearAll() {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.clearAll();
    }

    public static void crashSDK() {
        throw new RuntimeException("force crash from sdk");
    }

    public static void destroy() {
        b = null;
        memoryListener = null;
        diskListener = null;
        networkListener = null;
        nextTimeFlushListener = null;
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger != null) {
            tTAppEventLogger.destroy();
        }
    }

    public static void disableDebugMode() {
        e.set(false);
    }

    public static boolean enableAutoIapTrack() {
        TTConfig tTConfig = o;
        return tTConfig != null && tTConfig.isAutoIapTrack();
    }

    public static void enableDebugMode() {
        e.set(true);
    }

    public static void fetchDeferredDeeplinkWithCompletion(FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        if (fetchDeferredDeeplinkCompletion == null) {
            return;
        }
        try {
            if (c == null || !isSystemActivated()) {
                fetchDeferredDeeplinkCompletion.completion(null, new ErrorData(-1, ErrorData.TT_DDL_MSG_NOT_INIT));
            }
            c.fetchDeferredDeeplinkWithCompletion(fetchDeferredDeeplinkCompletion);
        } catch (Throwable unused) {
        }
    }

    public static void flush() {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.forceFlush();
    }

    public static String getAccessToken() {
        return o.q;
    }

    public static String getApiAvailableVersion() {
        return g;
    }

    public static String getApiTrackDomain() {
        return h;
    }

    public static TTAppEventLogger getAppEventLogger() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (TTCrashHandler.isTTSDKRelatedException((StackTraceElement[]) Arrays.copyOfRange(stackTrace, 3, stackTrace.length))) {
            return c;
        }
        return null;
    }

    public static String getAppId() {
        TTConfig tTConfig = o;
        return tTConfig == null ? "" : tTConfig.b;
    }

    public static Application getApplicationContext() {
        if (b == null) {
            return null;
        }
        return o.a;
    }

    public static CrashListener getCrashListener() {
        return r;
    }

    public static BigInteger getFirstTTAppIds() {
        TTConfig tTConfig = o;
        return tTConfig == null ? new BigInteger("0") : tTConfig.e;
    }

    public static LogLevel getLogLevel() {
        return i;
    }

    public static boolean getNetworkSwitch() {
        return j.get();
    }

    public static Boolean getSdkGlobalSwitch() {
        return f;
    }

    public static String getSessionID() {
        return q;
    }

    public static String getTTAppId() {
        TTConfig tTConfig = o;
        return tTConfig == null ? "" : tTConfig.c;
    }

    public static String[] getTTAppIds() {
        TTConfig tTConfig = o;
        return tTConfig == null ? new String[0] : tTConfig.d;
    }

    public static String getTestEventCode() {
        return n;
    }

    public static void identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c.identify(str, str2, str3, str4)) {
                c.monitorMetric("identify", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("extid", str != null).put("username", str2 != null).put("phone", str3 != null).put("email", str4 != null), null);
            }
        } catch (Exception unused) {
        }
    }

    public static void initializeSdk(TTConfig tTConfig) {
        initializeSdk(tTConfig, null);
    }

    public static boolean isEdpEnable() {
        TTConfig tTConfig = o;
        return tTConfig != null && tTConfig.p;
    }

    public static Boolean isEnableDebugMode() {
        return Boolean.valueOf(e.get());
    }

    public static boolean isGaidCollectionEnabled() {
        TTConfig tTConfig = o;
        if (tTConfig == null) {
            return false;
        }
        return tTConfig.i;
    }

    public static Boolean isGlobalConfigFetched() {
        return Boolean.valueOf(d.get());
    }

    public static Boolean isInSdkDebugMode() {
        return Boolean.valueOf(k.get());
    }

    public static Boolean isInSdkLDUMode() {
        return Boolean.valueOf(l.get());
    }

    public static boolean isInitialized() {
        return b != null && m.get();
    }

    public static boolean isSystemActivated() {
        if (p == null) {
            return false;
        }
        Boolean sdkGlobalSwitch = getSdkGlobalSwitch();
        if (!sdkGlobalSwitch.booleanValue()) {
            p.info("Global switch is off, ignore all operations", new Object[0]);
        }
        return sdkGlobalSwitch.booleanValue();
    }

    public static void logout() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c.logout();
            c.monitorMetric("logout", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Exception unused) {
        }
    }

    public static boolean onlyAppIdProvided() {
        TTConfig tTConfig = o;
        return tTConfig == null || tTConfig.c == null;
    }

    public static void registerEDPLifecycleCallback(Application application) {
        if (application == null || s != null) {
            return;
        }
        TTActivityLifecycleCallbacks tTActivityLifecycleCallbacks = new TTActivityLifecycleCallbacks();
        s = tTActivityLifecycleCallbacks;
        application.registerActivityLifecycleCallbacks(tTActivityLifecycleCallbacks);
    }

    public static void setApiAvailableVersion(String str) {
        g = str;
    }

    public static void setApiTrackDomain(String str) {
        h = str;
    }

    public static void setGlobalConfigFetched() {
        d.set(true);
    }

    public static void setOnCrashListener(CrashListener crashListener) {
        r = crashListener;
    }

    public static void setSdkGlobalSwitch(Boolean bool) {
        f = bool;
    }

    public static void setUpSdkListeners(MemoryListener memoryListener2, DiskStatusListener diskStatusListener, NetworkListener networkListener2, NextTimeFlushListener nextTimeFlushListener2) {
        if (memoryListener2 != null) {
            memoryListener = memoryListener2;
        }
        if (diskStatusListener != null) {
            diskListener = diskStatusListener;
        }
        if (networkListener2 != null) {
            networkListener = networkListener2;
        }
        if (nextTimeFlushListener2 != null) {
            nextTimeFlushListener = nextTimeFlushListener2;
        }
        flush();
    }

    public static void startTrack() {
        if (c == null || j.get()) {
            return;
        }
        j.set(true);
        c.forceFlush();
    }

    @Deprecated
    public static void trackEvent(String str) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, null);
    }

    public static void trackGooglePlayPurchase(List<TTPurchaseInfo> list) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.trackPurchase(list);
    }

    public static void trackTTEvent(TTBaseEvent tTBaseEvent) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(tTBaseEvent.eventName, tTBaseEvent.properties, tTBaseEvent.eventId);
    }

    public static void updateAccessToken(String str) {
        if (isInitialized() && !TextUtils.isEmpty(str)) {
            o.q = str.trim();
        }
    }

    public final String a(@NonNull TTConfig tTConfig) {
        return (tTConfig == null || tTConfig.c == null) ? "" : tTConfig.c.toString();
    }

    public static void initializeSdk(TTConfig tTConfig, TTInitCallback tTInitCallback) {
        if (b != null || tTConfig == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.tiktok.TikTokBusinessSdk.1
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(@NonNull Thread thread, @NonNull Throwable th) {
                    if (TTCrashHandler.isTTSDKRelatedException(th)) {
                        TTCrashHandler.handleCrash(TikTokBusinessSdk.a, th, 3);
                    }
                    if (TikTokBusinessSdk.getCrashListener() != null) {
                        TikTokBusinessSdk.getCrashListener().onCrash(thread, th);
                    }
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        } catch (Exception unused) {
        }
        b = new TikTokBusinessSdk(tTConfig);
        TTUserInfo.reset(getApplicationContext(), false);
        TTAppEventLogger tTAppEventLogger = new TTAppEventLogger(tTConfig.h, tTConfig.k, tTConfig.f, tTConfig.l);
        c = tTAppEventLogger;
        tTAppEventLogger.initConfig(jCurrentTimeMillis, tTInitCallback, m);
        try {
            TTInAppPurchaseWrapper.registerIapTrack(o.o);
        } catch (Throwable unused2) {
        }
        try {
            c.monitorMetric("init_end", TTUtil.getMetaWithTS(null).put("latency", System.currentTimeMillis() - jCurrentTimeMillis), null);
        } catch (Exception unused3) {
        }
    }

    @Deprecated
    public static void trackEvent(String str, String str2) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, null, str2);
    }

    public static void trackGooglePlayPurchase(TTPurchaseInfo tTPurchaseInfo) {
        trackGooglePlayPurchase((List<TTPurchaseInfo>) Collections.singletonList(tTPurchaseInfo));
    }

    public static void trackTTEvent(EventName eventName) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(eventName.toString(), null);
    }

    @Deprecated
    public static void trackEvent(String str, @Nullable JSONObject jSONObject) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, jSONObject, "");
    }

    public static void trackTTEvent(EventName eventName, String str) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(eventName.toString(), null, str);
    }

    @Deprecated
    public static void trackEvent(String str, @Nullable JSONObject jSONObject, String str2) {
        TTAppEventLogger tTAppEventLogger = c;
        if (tTAppEventLogger == null) {
            return;
        }
        tTAppEventLogger.track(str, jSONObject, str2);
    }

    public static class TTConfig {
        public final Application a;
        public String b;
        public String c;
        public String[] d;
        public BigInteger e;
        public int f;
        public LogLevel g;
        public boolean h;
        public boolean i;
        public boolean j;
        public final List<TTConst.AutoEvents> k;
        public boolean l;
        public boolean m;
        public boolean n;
        public boolean o;
        public boolean p;
        public String q;

        @Deprecated
        public TTConfig(Context context) {
            this.b = "";
            this.c = "";
            this.d = new String[]{""};
            this.e = new BigInteger("0");
            this.f = 15;
            this.g = LogLevel.NONE;
            this.h = true;
            this.i = true;
            this.j = true;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = true;
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            }
            this.a = (Application) context.getApplicationContext();
            this.k = new ArrayList();
        }

        public TTConfig disableAdvertiserIDCollection() {
            this.i = false;
            return this;
        }

        public TTConfig disableAutoEnhancedDataPostbackEvent() {
            this.p = false;
            return this;
        }

        public TTConfig disableAutoEvents() {
            this.h = false;
            return this;
        }

        public TTConfig disableAutoStart() {
            this.j = false;
            return this;
        }

        public TTConfig disableInstallLogging() {
            this.k.add(TTConst.AutoEvents.InstallApp);
            return this;
        }

        public TTConfig disableLaunchLogging() {
            this.k.add(TTConst.AutoEvents.LaunchAPP);
            return this;
        }

        public TTConfig disableMonitor() {
            this.l = true;
            return this;
        }

        public TTConfig disableRetentionLogging() {
            this.k.add(TTConst.AutoEvents.SecondDayRetention);
            return this;
        }

        public TTConfig enableAutoIapTrack() {
            this.o = true;
            return this;
        }

        public TTConfig enableLimitedDataUse() {
            this.n = true;
            return this;
        }

        public boolean isAutoIapTrack() {
            return this.o;
        }

        public TTConfig openDebugMode() {
            this.m = true;
            return this;
        }

        public TTConfig setAppId(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.b = str;
            }
            return this;
        }

        public TTConfig setFlushTimeInterval(int i) {
            if (i < 0) {
                throw new RuntimeException("Invalid Flush interval");
            }
            this.f = i;
            return this;
        }

        public TTConfig setIsLowPerformanceDevice(boolean z) {
            this.p = this.p && !z;
            return this;
        }

        public TTConfig setLogLevel(LogLevel logLevel) {
            this.g = logLevel;
            return this;
        }

        public TTConfig setTTAppId(String str) {
            this.c = str;
            try {
                this.d = str.replace(" ", "").split(",");
                this.e = new BigInteger(this.d[0]);
            } catch (Throwable unused) {
            }
            return this;
        }

        public TTConfig(Context context, String str) {
            this(context);
            this.q = str;
        }
    }
}
