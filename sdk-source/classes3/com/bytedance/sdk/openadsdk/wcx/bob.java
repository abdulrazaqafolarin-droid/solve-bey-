package com.bytedance.sdk.openadsdk.wcx;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.blankj.utilcode.constant.TimeConstants;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.syt;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static volatile HandlerThread bob = syt.kq("pag__bus_monitor", 0);
    private static volatile Handler fou;
    private static volatile kq kq;
    private static Boolean oq;

    /* JADX INFO: Access modifiers changed from: private */
    public static Handler csi() {
        if (bob == null || !bob.isAlive()) {
            synchronized (suf.class) {
                try {
                    if (bob == null || !bob.isAlive()) {
                        bob = syt.kq("csj_init_handle", -1);
                        fou = new Handler(bob.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (fou == null) {
            synchronized (suf.class) {
                try {
                    if (fou == null) {
                        fou = new Handler(bob.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return fou;
    }

    public static void oq(fou fouVar) {
        kq().kq(new csi(fouVar, 0, 1, 0));
    }

    public static void bob(fou fouVar) {
        kq().kq(new csi(fouVar, 0, 0, 1));
    }

    public static kq kq() {
        if (kq == null) {
            synchronized (bob.class) {
                try {
                    if (kq == null) {
                        kq = kq.kq(new oq() { // from class: com.bytedance.sdk.openadsdk.wcx.bob.1
                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public Context getContext() {
                                return sns.kq();
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public Handler getHandler() {
                                return bob.csi();
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public int getOnceLogCount() {
                                int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("bus_monitor_config", "once_count", 10);
                                if (iKq > 100 || iKq < 5) {
                                    return 10;
                                }
                                return iKq;
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public int getOnceLogInterval() {
                                int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("bus_monitor_config", "once_interval", 10000);
                                if (iKq < 10000) {
                                    return 10000;
                                }
                                return iKq;
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public HandlerThread getSafeHandlerThread(String str, int i) {
                                return syt.kq(str, i);
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public int getUploadIntervalTime() {
                                int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("bus_monitor_config", "interval", TimeConstants.DAY);
                                return iKq < 3600000 ? TimeConstants.DAY : iKq;
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public boolean isMonitorOpen() {
                                if (bob.oq != null) {
                                    return bob.oq.booleanValue();
                                }
                                Boolean unused = bob.oq = Boolean.valueOf(com.bytedance.sdk.openadsdk.jhe.kq.kq("bus_monitor_config", "enable", 1) == 1);
                                return bob.oq.booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.wcx.oq
                            public void onMonitorUpload(List<com.bytedance.sdk.openadsdk.wcx.oq.kq> list) {
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                for (final com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar : list) {
                                    com.bytedance.sdk.openadsdk.mxq.bob.kq();
                                    com.bytedance.sdk.openadsdk.mxq.bob.kq("bus_monitor", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.wcx.bob.1.1
                                        @Override // com.bytedance.sdk.openadsdk.mxq.oq
                                        public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                                            JSONObject jSONObject = new JSONObject();
                                            try {
                                                jSONObject.put("sdk_version", kqVar.oq());
                                                jSONObject.put("scene", kqVar.bob());
                                                jSONObject.put("start_count", kqVar.fou());
                                                jSONObject.put("success_count", kqVar.csi());
                                                jSONObject.put("fail_count", kqVar.rhi());
                                                jSONObject.put("rit", kqVar.rjo());
                                                jSONObject.put("tag", kqVar.syt());
                                                jSONObject.put("label", kqVar.dgq());
                                                jSONObject.put("mediation", kqVar.ubx());
                                                jSONObject.put("is_init", kqVar.vvw());
                                                jSONObject.put("extra", kqVar.wki());
                                                jSONObject.put("date_device", kqVar.nn());
                                                return com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("bus_monitor").oq(jSONObject.toString());
                                            } catch (Exception e) {
                                                fax.kq("BusMonitorUtils", "onMonitorUpload: ", e);
                                                return null;
                                            }
                                        }
                                    });
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public static void oq() {
        kq().kq(true);
    }

    public static void kq(fou fouVar) {
        kq().kq(new csi(fouVar, 1, 0, 0));
    }
}
