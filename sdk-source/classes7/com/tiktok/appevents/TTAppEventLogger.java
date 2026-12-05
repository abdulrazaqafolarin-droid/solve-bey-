package com.tiktok.appevents;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.unity.TTUnityBridge;
import com.tiktok.util.SystemInfoUtil;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTHandlerUtil;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTAppEventLogger {
    public static final String NETWORK_IS_TURNED_OFF = "SDK can't send tracking events to server, it will be cached locally, and will be sent in batches only after startTracking";
    public static boolean autoTrackPaymentEnable = true;
    public static boolean autoTrackRetentionEnable = true;
    public static final String m = "com.tiktok.appevents.TTAppEventLogger";
    public static int n;
    public static int o;
    public static ScheduledExecutorService p = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    public static ScheduledExecutorService q = Executors.newSingleThreadScheduledExecutor(new TTThreadFactory());
    public static boolean r = true;
    public static final TTLifecycleListener s = new TTLifecycleListener();
    public int a;
    public final boolean b;
    public final List<TTConst.AutoEvents> c;
    public Lifecycle e;
    public final TTAutoEventsManager j;
    public int f = 0;
    public ScheduledFuture<?> g = null;
    public ScheduledFuture<?> h = null;
    public final Runnable i = new Runnable() { // from class: com.tiktok.appevents.o
        @Override // java.lang.Runnable
        public final void run() {
            this.a.B();
        }
    };
    public Handler k = new Handler(Looper.getMainLooper());
    public Runnable l = new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.1
        @Override // java.lang.Runnable
        public void run() {
            try {
                TTAppEventLogger.this.y();
                if (!TTActivityLifecycleCallbacksListener.a() && TikTokBusinessSdk.isGlobalConfigFetched().booleanValue() && TikTokBusinessSdk.isSystemActivated()) {
                    TikTokBusinessSdk.getAppEventLogger().monitorMetric("session_activity", TTUtil.getMetaWithTS(Long.valueOf(System.currentTimeMillis())), null);
                }
            } catch (Throwable unused) {
            }
        }
    };
    public TTLogger d = new TTLogger(m, TikTokBusinessSdk.getLogLevel());

    public enum FlushReason {
        THRESHOLD,
        TIMER,
        START_UP,
        FORCE_FLUSH,
        IDENTIFY,
        LOGOUT
    }

    public TTAppEventLogger(boolean z, List<TTConst.AutoEvents> list, int i, boolean z2) {
        this.b = z;
        this.c = list;
        n = i;
        this.a = i;
        this.e = ProcessLifecycleOwner.get().getLifecycle();
        if (z2) {
            r = false;
        }
        final TTActivityLifecycleCallbacksListener tTActivityLifecycleCallbacksListener = new TTActivityLifecycleCallbacksListener(this);
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                this.e.addObserver(tTActivityLifecycleCallbacksListener);
            } else {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TTAppEventLogger.this.e.addObserver(tTActivityLifecycleCallbacksListener);
                    }
                });
            }
            TikTokBusinessSdk.getApplicationContext().registerActivityLifecycleCallbacks(s);
        } catch (Throwable unused) {
        }
        this.j = new TTAutoEventsManager(this);
    }

    public static /* synthetic */ void A(@NonNull String str, @Nullable JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3 = TTRequestBuilder.l();
        } catch (Exception unused) {
        }
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("type", "metric");
            jSONObject4.put(MediationMetaData.KEY_NAME, str);
            if (jSONObject != null) {
                jSONObject4.put("meta", jSONObject);
            }
            if (jSONObject2 != null) {
                jSONObject4.put("extra", jSONObject2);
            }
            jSONObject3.put("monitor", jSONObject4);
        } catch (Exception unused2) {
        }
        TTCrashHandler.retryLater(jSONObject3);
    }

    public static List<TTAppEvent> getSuccessfulEvents() {
        return TTRequest.d();
    }

    public static /* synthetic */ void v(TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        try {
            JSONObject jSONObject = new JSONObject(TTRequest.b());
            int iOptInt = jSONObject.optInt(TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE);
            String strOptString = jSONObject.optJSONObject(JsonStorageKeyNames.DATA_KEY).optString("ddl");
            if (iOptInt != 0 || TextUtils.isEmpty(strOptString)) {
                fetchDeferredDeeplinkCompletion.completion("", new ErrorData(iOptInt, jSONObject.optString("message", "")));
            } else {
                fetchDeferredDeeplinkCompletion.completion(strOptString, null);
            }
        } catch (Throwable unused) {
            fetchDeferredDeeplinkCompletion.completion("", new ErrorData(-2, ErrorData.TT_DDL_MSG_HTTP_ERROR));
        }
    }

    public static /* synthetic */ void z(TikTokBusinessSdk.TTInitCallback tTInitCallback, AtomicBoolean atomicBoolean) {
        try {
            if (!TextUtils.isEmpty(TikTokBusinessSdk.getTTAppId()) && !TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
                atomicBoolean.set(true);
                if (tTInitCallback != null) {
                    tTInitCallback.success();
                }
            } else if (tTInitCallback != null) {
                tTInitCallback.fail(-2, TTConst.ERROR_MESSAGE_INVALID_ID);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final /* synthetic */ void B() {
        x(FlushReason.TIMER);
    }

    public final /* synthetic */ void D(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TTPurchaseInfo tTPurchaseInfo = (TTPurchaseInfo) it.next();
            JSONObject jSONObjectB = TTInAppPurchaseManager.b(tTPurchaseInfo);
            if (jSONObjectB != null) {
                track(TTContentsEventConstants.ContentsEventName.EVENT_NAME_PURCHASE, jSONObjectB, tTPurchaseInfo.getEventId());
            }
        }
    }

    public final void E(Runnable runnable, Throwable th) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            runnable.run();
        } else {
            this.d.error(th, "Runnable execute error", new Object[0]);
        }
    }

    public void F() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.t
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventStorage.d(null);
            }
        });
    }

    public void G() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.s
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.persistToFile();
            }
        });
    }

    public void H() {
        int i = n;
        if (i != 0) {
            r(i, true);
        }
    }

    public void I() {
        int i = n;
        if (i != 0) {
            r(i, false);
        }
    }

    public void J() {
        try {
            ScheduledFuture<?> scheduledFuture = this.g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.g = null;
            }
            ScheduledFuture<?> scheduledFuture2 = this.h;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                this.h = null;
            }
        } catch (Throwable th) {
            this.d.error(th, "stop scheduler exception", new Object[0]);
        }
    }

    public final void K(final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable JSONObject jSONObject, final String str2, final boolean z) {
        if (!TikTokBusinessSdk.isSystemActivated() || TextUtils.isEmpty(TikTokBusinessSdk.getAppId())) {
            return;
        }
        try {
            if ("enhanced_data_postback".equals(jSONObject.optString("monitor_type", ""))) {
                TTEDPEventTrack.trackUnityEvent(str, jSONObject);
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        final JSONObject jSONObject2 = jSONObject;
        if (TikTokBusinessSdk.isEnableDebugMode().booleanValue()) {
            this.k.post(new Runnable() { // from class: com.tiktok.appevents.TTAppEventLogger.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (z) {
                            jSONObject2.put("track_source", "edp");
                        }
                        TTAppEvent tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject2.toString(), str2, TikTokBusinessSdk.getTTAppIds());
                        tTAppEvent.setScreenShot();
                        TTAppEventLogger.this.p(tTAppEvent, null, null, null, null, z);
                    } catch (Throwable unused) {
                    }
                }
            });
        } else {
            p(null, tTAppEventType, str, jSONObject2, str2, z);
        }
    }

    public void addToQ(Runnable runnable) {
        try {
            p.execute(runnable);
        } catch (Throwable th) {
            E(runnable, th);
        }
    }

    public void clearAll() {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.m
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        });
    }

    public void closeHeart() {
        TTHandlerUtil.getInstance().removeCallbacks(this.l);
    }

    public void destroy() {
        TTAppEventsQueue.b();
        TTEdpAppEventsQueue.b();
        J();
    }

    public void fetchDeferredDeeplinkWithCompletion(final TikTokBusinessSdk.FetchDeferredDeeplinkCompletion fetchDeferredDeeplinkCompletion) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.j
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.v(fetchDeferredDeeplinkCompletion);
            }
        });
    }

    public void fetchGlobalConfig(int i) {
        o(new Runnable() { // from class: com.tiktok.appevents.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.w();
            }
        }, i);
    }

    public void flushWithReason(final FlushReason flushReason) {
        this.d.debug(flushReason.name() + " triggered flush", new Object[0]);
        addToQ(new Runnable() { // from class: com.tiktok.appevents.r
            @Override // java.lang.Runnable
            public final void run() {
                this.a.x(flushReason);
            }
        });
    }

    public void forceFlush() {
        flushWithReason(FlushReason.FORCE_FLUSH);
    }

    public boolean identify(String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        TTUserInfo tTUserInfo = TTUserInfo.sharedInstance;
        if (tTUserInfo.isIdentified()) {
            this.d.warn("SDK is already identified, if you want to switch to anotheruser account, plz call TiktokBusinessSDK.logout() first and then identify", new Object[0]);
            return false;
        }
        tTUserInfo.setIdentified();
        if (!TextUtils.isEmpty(str)) {
            tTUserInfo.setExternalId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            tTUserInfo.setExternalUserName(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            tTUserInfo.setPhoneNumber(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            tTUserInfo.setEmail(str4);
        }
        K(TTAppEvent.TTAppEventType.identify, null, null, null, false);
        flushWithReason(FlushReason.IDENTIFY);
        return true;
    }

    public void initConfig(long j, final TikTokBusinessSdk.TTInitCallback tTInitCallback, final AtomicBoolean atomicBoolean) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.y();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.c
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initAppSessionId();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.d
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initInstallReferrer();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.e
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.updateSensigInfo();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.f
            @Override // java.lang.Runnable
            public final void run() {
                SystemInfoUtil.initUserAgent();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.g
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventsQueue.b();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.h
            @Override // java.lang.Runnable
            public final void run() {
                TTEdpAppEventsQueue.b();
            }
        });
        addToQ(new Runnable() { // from class: com.tiktok.appevents.i
            @Override // java.lang.Runnable
            public final void run() {
                TTAppEventLogger.z(tTInitCallback, atomicBoolean);
            }
        });
        fetchGlobalConfig(0);
        monitorMetric("init_start", TTUtil.getMetaWithTS(Long.valueOf(j)), null);
    }

    public void logout() {
        TTUserInfo.reset(TikTokBusinessSdk.getApplicationContext(), true);
        flushWithReason(FlushReason.LOGOUT);
    }

    public void monitorMetric(@NonNull final String str, @Nullable final JSONObject jSONObject, @Nullable final JSONObject jSONObject2) {
        if (r) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.p
                @Override // java.lang.Runnable
                public final void run() {
                    TTAppEventLogger.A(str, jSONObject, jSONObject2);
                }
            });
        }
    }

    public final void n() {
        this.j.f();
        I();
        x(FlushReason.START_UP);
        TTEDPEventTrack.trackFirstAppLaunch();
    }

    public final void o(Runnable runnable, int i) {
        try {
            p.schedule(runnable, i, TimeUnit.SECONDS);
        } catch (Throwable th) {
            E(runnable, th);
        }
    }

    public final void p(final TTAppEvent tTAppEvent, final TTAppEvent.TTAppEventType tTAppEventType, final String str, @Nullable final JSONObject jSONObject, final String str2, final boolean z) {
        addToQ(new Runnable() { // from class: com.tiktok.appevents.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(tTAppEvent, z, jSONObject, tTAppEventType, str, str2);
            }
        });
    }

    public final void q() {
        TTAppEventsQueue.b();
        TTEdpAppEventsQueue.b();
        TTAppEventStorage.a();
    }

    public final void r(final int i, boolean z) {
        try {
            if (this.g == null) {
                this.g = p.scheduleAtFixedRate(this.i, z ? 0L : i, i, TimeUnit.SECONDS);
            }
            if (this.h != null || TikTokBusinessSdk.nextTimeFlushListener == null) {
                return;
            }
            this.a = i;
            this.h = q.scheduleAtFixedRate(new Runnable() { // from class: com.tiktok.appevents.n
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.u(i);
                }
            }, 0L, 1L, TimeUnit.SECONDS);
        } catch (Throwable unused) {
            TikTokBusinessSdk.setSdkGlobalSwitch(Boolean.FALSE);
        }
    }

    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void x(FlushReason flushReason) {
        int size;
        Throwable th;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(m);
        int i = 0;
        if (!TikTokBusinessSdk.isGlobalConfigFetched().booleanValue()) {
            this.d.info("Skip flushing because global config is not fetched", new Object[0]);
            return;
        }
        if (!TikTokBusinessSdk.isSystemActivated()) {
            this.d.info("Skip flushing because global switch is turned off", new Object[0]);
            return;
        }
        try {
            if (TikTokBusinessSdk.getNetworkSwitch()) {
                this.d.debug("Start flush, version %d reason is %s", Integer.valueOf(this.f), flushReason.name());
                TTAppEventPersist tTAppEventPersistE = TTAppEventStorage.e();
                tTAppEventPersistE.a(TTAppEventsQueue.c());
                size = tTAppEventPersistE.d().size() + TTEdpAppEventsQueue.e();
                try {
                    List<TTAppEvent> listF = TTRequest.f(TTRequestBuilder.h(), tTAppEventPersistE.d(), false);
                    TTRequest.f(TTRequestBuilder.h(), TTEdpAppEventsQueue.c(), true);
                    if (!listF.isEmpty()) {
                        this.d.debug("Failed to send %d events, will save to disk", Integer.valueOf(listF.size()));
                        TTAppEventStorage.d(listF);
                    }
                    this.d.debug("END flush, version %d reason is %s", Integer.valueOf(this.f), flushReason.name());
                    this.f++;
                } catch (Throwable th2) {
                    th = th2;
                    TTEdpAppEventsQueue.b();
                    TTCrashHandler.handleCrash(m, th, 2);
                }
                i = size;
            } else {
                this.d.info(NETWORK_IS_TURNED_OFF, new Object[0]);
                TTAppEventStorage.d(null);
            }
        } catch (Throwable th3) {
            size = 0;
            th = th3;
        }
        if (i != 0) {
            try {
                monitorMetric("flush", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("type", flushReason.name()).put("interval", n).put("size", i), null);
            } catch (Exception unused) {
            }
        }
        addToQ(new Runnable() { // from class: com.tiktok.appevents.k
            @Override // java.lang.Runnable
            public final void run() {
                TTCrashHandler.initCrashReporter();
            }
        });
    }

    /* JADX INFO: renamed from: startHeart, reason: merged with bridge method [inline-methods] */
    public void y() {
        TTHandlerUtil.getInstance().removeCallbacks(this.l);
        TTHandlerUtil.getInstance().postDelayed(this.l, 60000L);
    }

    public final /* synthetic */ void t(TTAppEvent tTAppEvent, boolean z, @Nullable JSONObject jSONObject, TTAppEvent.TTAppEventType tTAppEventType, String str, String str2) {
        if (tTAppEvent == null) {
            if (z) {
                try {
                    jSONObject.put("track_source", "edp");
                } catch (Throwable unused) {
                    return;
                }
            }
            tTAppEvent = new TTAppEvent(tTAppEventType, str, jSONObject.toString(), str2, TikTokBusinessSdk.getTTAppIds());
        }
        if (z) {
            TTEdpAppEventsQueue.a(tTAppEvent);
        } else {
            TTAppEventsQueue.a(tTAppEvent);
        }
        if (TTAppEventsQueue.e() + TTEdpAppEventsQueue.e() > 100) {
            x(FlushReason.THRESHOLD);
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject) {
        K(TTAppEvent.TTAppEventType.track, str, jSONObject, null, false);
    }

    public void trackEdp(String str, @Nullable JSONObject jSONObject, String str2) {
        K(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, true);
    }

    public void trackPurchase(final List<TTPurchaseInfo> list) {
        if (TikTokBusinessSdk.isSystemActivated()) {
            addToQ(new Runnable() { // from class: com.tiktok.appevents.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.D(list);
                }
            });
        } else {
            this.d.info("Global switch is off, ignore track purchase", new Object[0]);
        }
    }

    public final /* synthetic */ void u(int i) {
        TikTokBusinessSdk.nextTimeFlushListener.timeLeft(this.a);
        if (this.a == 0) {
            this.a = i;
        }
        this.a--;
    }

    public final /* synthetic */ void w() {
        boolean zIsSystemActivated;
        boolean z;
        try {
            this.d.info("Fetching global config....", new Object[0]);
            JSONObject jSONObjectC = TTRequest.c();
            if (jSONObjectC == null) {
                this.d.info("Opt out of initGlobalConfig because global config is null, api returns error", new Object[0]);
                if (zIsSystemActivated) {
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            JSONObject jSONObject = (JSONObject) jSONObjectC.get("business_sdk_config");
            boolean z2 = jSONObject.getBoolean(EDPConfig.ConfigConst.ENABLE_SDK);
            Boolean boolValueOf = Boolean.valueOf(z2);
            String string = jSONObject.getString("available_version");
            String string2 = jSONObject.getString("domain");
            boolean zOptBoolean = jSONObject.optBoolean("enable_debug_mode", false);
            TikTokBusinessSdk.setSdkGlobalSwitch(boolValueOf);
            this.d.debug("enable_sdk=" + boolValueOf, new Object[0]);
            if (!z2) {
                this.d.info("Clear all events and stop timers because global switch is not turned on", new Object[0]);
                q();
            }
            if (zOptBoolean) {
                TikTokBusinessSdk.enableDebugMode();
            } else {
                TikTokBusinessSdk.disableDebugMode();
            }
            TikTokBusinessSdk.setApiAvailableVersion(string);
            TikTokBusinessSdk.setApiTrackDomain(string2);
            this.d.debug("available_version=" + string, new Object[0]);
            TikTokBusinessSdk.setGlobalConfigFetched();
            autoTrackRetentionEnable = jSONObject.optBoolean("auto_track_Retention_enable");
            autoTrackPaymentEnable = jSONObject.optBoolean("auto_track_Payment_enable");
            TTUnityBridge.setConfigCallback(jSONObjectC);
            EDPConfig.optConfig(jSONObject.optJSONObject(EDPConfig.ConfigConst.EDP_NATIVE_SDK_CONFIG));
        } catch (JSONException e) {
            e.printStackTrace();
            this.d.warn("Errors happened during initGlobalConfig because the structure of api result is not correct", new Object[0]);
        } catch (Exception e2) {
            this.d.warn("Errors occurred during initGlobalConfig because of " + e2.getMessage(), new Object[0]);
            e2.printStackTrace();
        } finally {
            if (TikTokBusinessSdk.isSystemActivated() && !TikTokBusinessSdk.isActivatedLogicRun) {
                TikTokBusinessSdk.isActivatedLogicRun = true;
                n();
            }
        }
    }

    public void track(String str, @Nullable JSONObject jSONObject, String str2) {
        K(TTAppEvent.TTAppEventType.track, str, jSONObject, str2, false);
    }
}
