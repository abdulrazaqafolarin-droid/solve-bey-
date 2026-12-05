package com.bytedance.sdk.openadsdk.syt;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.ShortcutManager;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.sdk.component.syt.csi;
import com.bytedance.sdk.component.syt.nn;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.ha;
import com.bytedance.sdk.component.utils.nb;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.rhi;
import com.bytedance.sdk.openadsdk.common.wcx;
import com.bytedance.sdk.openadsdk.core.bob;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.dgq.vvw;
import com.bytedance.sdk.openadsdk.core.nze;
import com.bytedance.sdk.openadsdk.core.settings.fou;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.wki;
import com.bytedance.sdk.openadsdk.core.zfx;
import com.bytedance.sdk.openadsdk.fou.kq.oq;
import com.bytedance.sdk.openadsdk.ou.oq.rjo;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.ktb;
import com.bytedance.sdk.openadsdk.utils.mq;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    public static final List<PAGSdk.PAGInitCallback> kq = new ArrayList();
    public static float oq = 1.0f;
    private static long bob = 0;

    public static void bob() {
        if (rhi.kq()) {
            return;
        }
        try {
            String strFou = dgq.oq().fou();
            if (TextUtils.isEmpty(strFou)) {
                return;
            }
            ApmHelper.initApm(sns.kq(), new PAGConfig.Builder().appId(strFou).build());
        } catch (Exception unused) {
        }
    }

    private static void csi() {
        bob.kq().kq("uuid", ebt.kq());
    }

    public static void oq(Context context) {
        try {
            float f = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            oq = f;
            if (f <= 0.0f) {
                oq = 1.0f;
            }
        } catch (Throwable unused) {
            oq = 1.0f;
        }
    }

    private static void rhi(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        nz.kq(new syt("init_sync") { // from class: com.bytedance.sdk.openadsdk.syt.kq.10
            @Override // java.lang.Runnable
            public void run() {
                suf.kq(initConfig.getData());
                com.bytedance.sdk.openadsdk.jhe.kq.kq(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.jhe.kq.kq();
                com.bytedance.sdk.openadsdk.wcx.bob.kq();
                com.bytedance.sdk.openadsdk.wcx.bob.oq();
                new mxq();
                com.bytedance.sdk.component.adexpress.kq.oq.rhi.kq(mq.kq() * 10);
                oq.kq(context, initConfig.isSupportMultiProcess());
                nze.kq().oq();
                com.bytedance.sdk.openadsdk.core.nn.bob.kq();
                com.bytedance.sdk.openadsdk.nb.kq.kq(new com.bytedance.sdk.openadsdk.nb.kq.InterfaceC0102kq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.10.1
                });
                ubx.fou = ubx.oq(context);
                rjo.oq();
                com.bykv.vk.openvk.kq.kq.oq.kq.kq(sns.fou().aq());
                com.bykv.vk.openvk.kq.kq.oq.kq.kq(CacheDirFactory.getICacheDir(0));
                ubx ubxVarFou = sns.fou();
                if (!ubxVarFou.xk()) {
                    synchronized (ubxVarFou) {
                        try {
                            if (!ubxVarFou.xk()) {
                                ubxVarFou.fou();
                                ubxVarFou.yyl();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                DeviceUtils.ubx();
                kq.kq(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.syt.rhi.kq(true);
                com.bytedance.sdk.component.syt.rhi.kq(new com.bytedance.sdk.openadsdk.mxq.oq.kq());
                DeviceUtils.kq(context);
                DeviceUtils.ubx(context);
                DeviceUtils.vvw(context);
                com.bytedance.sdk.openadsdk.mxq.kq.kq();
                fou.kq();
                com.bytedance.sdk.openadsdk.mxq.bob.fou();
                wol.dgq(context);
                com.bytedance.sdk.openadsdk.fou.bob.kq();
                kq.rhi();
                com.bytedance.sdk.openadsdk.core.nn.bob.oq();
                com.bytedance.sdk.openadsdk.core.csi.kq.kq().oq();
                com.bytedance.sdk.component.syt.bob.bob.kq(suf.oq());
                if (com.bytedance.sdk.openadsdk.component.rjo.kq.csi()) {
                    wcx.kq().fou();
                }
                com.bytedance.sdk.component.utils.oq.kq(new com.bytedance.sdk.component.utils.oq.kq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.10.2
                    @Override // com.bytedance.sdk.component.utils.oq.kq
                    public ExecutorService bob() {
                        return nz.dgq();
                    }

                    @Override // com.bytedance.sdk.component.utils.oq.kq
                    public boolean kq() {
                        return com.bytedance.sdk.openadsdk.jhe.kq.kq("start_activity_async", 0) == 1;
                    }

                    @Override // com.bytedance.sdk.component.utils.oq.kq
                    public boolean oq() {
                        return com.bytedance.sdk.openadsdk.jhe.kq.kq("start_act_asy", 0) == 1;
                    }
                });
                wol.bob();
                nb.kq(new nb.oq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.10.3
                    @Override // com.bytedance.sdk.component.utils.nb.oq
                    public void kq(final String str, boolean z2, final nb.kq kqVar) {
                        com.bytedance.sdk.openadsdk.mxq.bob.kq(str, z2, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.10.3.1
                            @Override // com.bytedance.sdk.openadsdk.mxq.oq
                            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                                return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq(str).oq(kqVar.oq());
                            }
                        });
                    }
                });
                ha.kq(com.bytedance.sdk.openadsdk.jhe.kq.kq("webview_reuse_config", (String) null));
                com.bykv.vk.openvk.kq.kq.oq.kq.kq(com.bytedance.sdk.openadsdk.jhe.kq.kq("video_play_config", (String) null));
            }
        });
    }

    private static void rjo() {
        suf.kq(1);
        try {
            List<PAGSdk.PAGInitCallback> list = kq;
            synchronized (list) {
                try {
                    Iterator<PAGSdk.PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGSdk.PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.success();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.syt.kq.2
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar.oq("init");
                    return kqVar;
                }
            });
        } catch (Throwable th2) {
            fax.bob(th2.getMessage(), new Object[0]);
        }
    }

    private static void fou(Context context, InitConfig initConfig) {
        if (TextUtils.isEmpty(initConfig.getPackageName())) {
            uml.kq((String) null);
            com.bytedance.adsdk.ugeno.rjo.fou.kq((String) null);
        } else {
            uml.kq(initConfig.getPackageName());
            com.bytedance.adsdk.ugeno.rjo.fou.kq(initConfig.getPackageName());
        }
        sns.oq(context);
        if (initConfig.isSupportMultiProcess()) {
            com.bytedance.sdk.openadsdk.multipro.oq.kq();
        } else {
            com.bytedance.sdk.openadsdk.multipro.oq.oq();
        }
        vvw.kq();
        com.bytedance.sdk.openadsdk.core.ubx.bob.kq(context);
    }

    private static void csi(Context context, InitConfig initConfig) {
        if (com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
            com.bytedance.sdk.component.syt.rhi.oq(-1);
            csi.kq(new nn() { // from class: com.bytedance.sdk.openadsdk.syt.kq.9
                @Override // com.bytedance.sdk.component.syt.nn
                public com.bytedance.sdk.component.syt.dgq kq(int i, String str) {
                    return new com.bytedance.sdk.component.syt.dgq(i, str) { // from class: com.bytedance.sdk.openadsdk.syt.kq.9.1
                        @Override // com.bytedance.sdk.component.syt.dgq, java.util.concurrent.ThreadFactory
                        public Thread newThread(Runnable runnable) {
                            if (com.bytedance.sdk.component.syt.dgq.fou) {
                                return null;
                            }
                            int iWxb = ubx.bob().wxb();
                            if (iWxb < -524288 || iWxb >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.kq, runnable, this.oq, iWxb);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i2 = this.bob;
                            if (i2 > 10 || i2 <= 0) {
                                this.bob = 5;
                            }
                            thread.setPriority(this.bob);
                            return thread;
                        }
                    };
                }
            });
            com.bytedance.sdk.openadsdk.multipro.bob.kq(context);
            com.bytedance.sdk.openadsdk.rjo.oq.bob();
            suf.oq.set(true);
            try {
                com.bytedance.sdk.component.adexpress.kq.kq.kq.kq().kq(new com.bytedance.sdk.openadsdk.nn.kq());
            } catch (Exception e) {
                fax.bob("PAGSdk", e.getMessage());
            }
            bob(initConfig);
            bob(context, initConfig);
            com.bykv.vk.openvk.kq.kq.kq.bob.kq(context, null);
            com.bykv.vk.openvk.kq.kq.kq.bob.kq(2);
            com.bykv.vk.openvk.kq.kq.kq.bob.kq(initConfig.isSupportMultiProcess());
            com.bykv.vk.openvk.kq.kq.kq.bob.kq(com.bytedance.sdk.openadsdk.gm.oq.oq().bob().rhi());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void rhi() {
        ShortcutManager shortcutManager;
        try {
            Context contextKq = sns.kq();
            if (contextKq == null || (shortcutManager = (ShortcutManager) contextKq.getSystemService(ShortcutManager.class)) == null) {
                return;
            }
            dgq.oq().kq(shortcutManager.isRequestPinShortcutSupported());
        } catch (Throwable unused) {
        }
    }

    public static final void kq() {
        try {
            com.bytedance.sdk.component.kq.kq(new com.bytedance.sdk.component.kq.InterfaceC0038kq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.1
                @Override // com.bytedance.sdk.component.kq.InterfaceC0038kq
                public ExecutorService kq() {
                    return nz.csi();
                }

                @Override // com.bytedance.sdk.component.kq.InterfaceC0038kq
                public HandlerThread kq(String str, int i) {
                    return com.bytedance.sdk.component.utils.syt.kq(str, i);
                }
            });
            nz.kq(new syt("tt_init_memory_data") { // from class: com.bytedance.sdk.openadsdk.syt.kq.4
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(false);
                    kq.bob();
                    kq.oq();
                }
            });
            suf.kq(System.currentTimeMillis());
            suf.oq();
            com.bytedance.sdk.component.dgq.rhi.setWebViewProvider(new com.bytedance.sdk.component.dgq.rhi.fou() { // from class: com.bytedance.sdk.openadsdk.syt.kq.5
                @Override // com.bytedance.sdk.component.dgq.rhi.fou
                public WebView kq(Context context, AttributeSet attributeSet, int i, com.bytedance.sdk.component.dgq.rhi.bob bobVar) {
                    if (ha.oq(bobVar)) {
                        return ha.oq(context, attributeSet, i, bobVar);
                    }
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    try {
                        return i == 0 ? new com.bytedance.sdk.component.dgq.csi(context, attributeSet) : new com.bytedance.sdk.component.dgq.csi(context, attributeSet, i);
                    } catch (Exception unused) {
                        return i == 0 ? new com.bytedance.sdk.component.dgq.csi(context, attributeSet) : new com.bytedance.sdk.component.dgq.csi(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("PAGSdk", th.getMessage());
        }
    }

    public static void oq() {
        sns.fou();
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("ttopenadsdk", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("sp_global_file", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("sp_global_privacy", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("sp_global_app_id", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("sp_global_icon_id", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tpl_fetch_model", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tt_sp", "a", 0);
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("pag_sp_bad_par", "did");
        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("pag_sp_bad_par", "gaid");
    }

    private static void bob(Context context, InitConfig initConfig) {
        suf.kq = true;
        zfx.kq().kq(initConfig.getAppId()).oq(initConfig.getGdpr()).csi(initConfig.getPA()).fou(com.bytedance.sdk.component.utils.ebt.kq(context)).kq(initConfig.getTitleBarTheme()).bob(initConfig.getAdxId());
        dgq.uml();
        if (initConfig instanceof PAGConfig) {
            zfx.kq().bob(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (oq(initConfig)) {
                zfx.kq().kq();
                com.bytedance.sdk.openadsdk.utils.wcx.kq();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.dgq.kq();
    }

    public static void kq(Context context) {
        com.bytedance.sdk.openadsdk.core.kq.kq.kq(context);
        ktb.kq();
        bss.kq(context);
        csi();
        sns.csi();
        String strKq = com.bytedance.sdk.openadsdk.core.vvw.kq(context);
        com.bytedance.sdk.openadsdk.core.nn.bob.oq(strKq);
        oq.kq(strKq, true);
        com.bytedance.sdk.component.adexpress.kq.oq.oq.kq();
        com.bytedance.sdk.openadsdk.core.wki.bob.kq.kq().oq();
        oq(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(Context context, InitConfig initConfig) {
        long j;
        try {
            if (PAGSdk.isInitSuccess()) {
                rjo();
                return;
            }
            csi(context, initConfig);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - bob;
            rjo();
            rhi(context, initConfig);
            j = jElapsedRealtime;
            kq(context, PAGSdk.isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - bob, j);
        } catch (Throwable th) {
            th.getMessage();
            fax.bob("PAGSdk", th.getMessage());
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - bob;
            oq(4000, th.getMessage());
            j = jElapsedRealtime2;
        }
    }

    private static void bob(InitConfig initConfig) {
        if (initConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(initConfig.getData())) {
            dgq.oq().bob(initConfig.getData());
        }
        dgq.oq().bob(oq(initConfig));
    }

    public static void kq(final Context context, final InitConfig initConfig, PAGSdk.PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        bob = jElapsedRealtime;
        suf.fou = jElapsedRealtime;
        sns.oq(context);
        if (pAGInitCallback != null) {
            List<PAGSdk.PAGInitCallback> list = kq;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (suf.fou() == 3) {
                        return;
                    }
                }
            }
        }
        if (rhi.kq()) {
            oq(-1, "DisableSDK is called, interrupt initialization");
            return;
        }
        if (PAGSdk.isInitSuccess()) {
            rjo();
            bob(initConfig);
            return;
        }
        if (initConfig == null) {
            oq(4000, "PAGConfig is null, please check.");
            return;
        }
        suf.kq(3);
        int pa = initConfig.getPA();
        if (pa < -1 || pa > 1) {
            oq(10004, com.bytedance.sdk.openadsdk.core.syt.kq(10004));
            return;
        }
        if (context == null) {
            oq(4000, "Context is null, please check. ");
            return;
        }
        if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
            context = applicationContext;
        }
        fou(context, initConfig);
        ApmHelper.initApm(context, initConfig);
        try {
            dgq.kq(new wki() { // from class: com.bytedance.sdk.openadsdk.syt.kq.6
                @Override // com.bytedance.sdk.openadsdk.core.wki
                public void kq(int i, String str) {
                    kq.oq(i, str);
                }
            });
            try {
                uml.kq(sns.kq(), "tt_ad_logo_txt");
                if (uml.fou(context, "tt_ad_logo") == 0) {
                    kq(initConfig, pAGInitCallback);
                    return;
                }
                if (PAGSdk.isInitSuccess()) {
                    if (pAGInitCallback != null) {
                        rjo();
                        return;
                    }
                    return;
                }
                final com.bytedance.sdk.openadsdk.csi.kq kqVar = new com.bytedance.sdk.openadsdk.csi.kq();
                SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() { // from class: com.bytedance.sdk.openadsdk.syt.kq.7
                    @Override // com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory
                    public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                        return kqVar;
                    }
                });
                if (!initConfig.isSupportMultiProcess()) {
                    oq(context, initConfig);
                } else {
                    com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq().kq(new com.bytedance.sdk.openadsdk.multipro.aidl.oq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.8
                        @Override // com.bytedance.sdk.openadsdk.multipro.aidl.oq
                        public void kq() {
                            suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.syt.kq.8.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                                    kq.oq(context, initConfig);
                                }
                            });
                        }
                    });
                    com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq().bob();
                }
            } catch (Throwable unused) {
                kq(initConfig, pAGInitCallback);
            }
        } catch (Throwable unused2) {
            oq(4000, "Internal Error, setting exception. ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean oq(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(int i, String str) {
        suf.kq(2);
        try {
            List<PAGSdk.PAGInitCallback> list = kq;
            synchronized (list) {
                try {
                    Iterator<PAGSdk.PAGInitCallback> it = list.iterator();
                    while (it.hasNext()) {
                        PAGSdk.PAGInitCallback next = it.next();
                        if (next != null) {
                            it.remove();
                            next.fail(i, str);
                        }
                    }
                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.syt.kq.3
                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                            kqVar.oq("init");
                            return kqVar;
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            fax.bob(th2.getMessage(), new Object[0]);
        }
    }

    private static void kq(InitConfig initConfig, PAGSdk.PAGInitCallback pAGInitCallback) {
        suf.kq(2);
        if (pAGInitCallback != null) {
            if (initConfig instanceof PAGConfig) {
                oq(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
            } else {
                oq(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
            }
        }
    }

    private static void kq(final Context context, final boolean z2, final InitConfig initConfig, final long j, final long j2) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq();
        com.bytedance.sdk.openadsdk.mxq.bob.kq("pangle_sdk_init", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.syt.kq.11
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean zBob = dgq.oq().bob();
                    jSONObject.put("duration", j);
                    jSONObject.put("sdk_init_time", j2);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig.isSupportMultiProcess());
                    jSONObject.put("is_debug", kq.oq(initConfig));
                    jSONObject.put("is_use_texture_view", initConfig.isUseTextureView());
                    jSONObject.put("is_activate_init", zBob);
                    jSONObject.put("minSdkVersion", wol.rjo(context));
                    jSONObject.put("targetSdkVersion", wol.rhi(context));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z2);
                    jSONObject.put("support_hevc_levels", com.bykv.vk.openvk.kq.kq.kq.rjo.fou.kq());
                    dgq.oq().oq(false);
                } catch (Exception e) {
                    fax.kq("PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("pangle_sdk_init").oq(jSONObject.toString());
            }
        });
    }

    public static String kq(PAGBiddingRequest pAGBiddingRequest) {
        if (rhi.kq()) {
            return null;
        }
        return (sns.kq() == null || zfx.kq() == null) ? "" : zfx.kq().kq(pAGBiddingRequest);
    }
}
