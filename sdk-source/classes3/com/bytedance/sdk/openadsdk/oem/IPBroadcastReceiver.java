package com.bytedance.sdk.openadsdk.oem;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.rs;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.fou.bob;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.internal.AnalyticsEvents;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class IPBroadcastReceiver extends BroadcastReceiver {
    private static volatile IPBroadcastReceiver kq;
    private kq bob;
    private int fou = 0;
    private final LruCache<String, uml> oq;

    private IPBroadcastReceiver() {
        int i = 10;
        int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("ip_data_config", "ip_ad_cache_count", 10);
        if (iKq > 0 && iKq <= 200) {
            i = iKq;
        }
        this.oq = new LruCache<>(i);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        intent.getAction();
        if ("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT".equals(intent.getAction())) {
            kq(intent);
        } else if ("com.oplus.market.intent.action.ADD_APP_STATUS_CHANGED".equals(intent.getAction())) {
            oq(intent);
        }
    }

    private void oq(final Intent intent) {
        if (intent == null) {
            return;
        }
        nz.bob(new syt("ip-oppo") { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    int intExtra = intent.getIntExtra("event_type", 0);
                    final String stringExtra = intent.getStringExtra("event_track");
                    if (intExtra != 7 && intExtra != 9 && stringExtra != null) {
                        final String stringExtra2 = intent.getStringExtra("event_id");
                        final String stringExtra3 = intent.getStringExtra("app_package_name");
                        final String stringExtra4 = intent.getStringExtra("market_version");
                        final String stringExtra5 = intent.getStringExtra("caller");
                        final int iKq = oq.kq(intExtra);
                        final int iOq = oq.oq(intExtra);
                        String.format("eventId: %s, eventType: %s, eventTrack: %s, appPackage: %s, marketVersion: %s, caller: %s, errorCode: %s, status: %s", stringExtra2, Integer.valueOf(intExtra), stringExtra, stringExtra3, stringExtra4, stringExtra5, Integer.valueOf(iKq), Integer.valueOf(iOq));
                        kq kqVar = IPBroadcastReceiver.this.bob;
                        if (iKq > 0 && kqVar != null) {
                            kqVar.kq(stringExtra3, iKq);
                        }
                        final uml umlVarKq = IPBroadcastReceiver.this.kq(stringExtra3);
                        if (umlVarKq != null) {
                            bob.kq(System.currentTimeMillis(), umlVarKq, wol.kq(umlVarKq), "ip_listener_log", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.2.1
                                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                                public JSONObject kq() {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("ip_error_code", iKq);
                                        jSONObject.put("ip_market_version", stringExtra4);
                                        jSONObject.put("ip_app_pkg", stringExtra3);
                                        jSONObject.put("ip_caller_pkg", stringExtra5);
                                        jSONObject.put("ip_event_id", stringExtra2);
                                        jSONObject.put("ip_event_track", stringExtra);
                                        jSONObject.put("ip_status", iOq);
                                        jSONObject.put("ip_exec_type", IPBroadcastReceiver.this.fou);
                                        uml umlVar = umlVarKq;
                                        if (umlVar != null) {
                                            jSONObject.put("ip_is_w2a", umlVar.wcx());
                                            if (umlVarKq.we() != null) {
                                                jSONObject.put("ip_oem_type", umlVarKq.we().rhi());
                                            }
                                        }
                                        return jSONObject;
                                    } catch (Throwable th) {
                                        fax.kq("IPMiBroadcastReceiver", "handleOppoInstallResult error = ", th);
                                        return null;
                                    }
                                }
                            });
                        }
                    }
                } catch (Throwable th) {
                    fax.kq("IPMiBroadcastReceiver", "handleOppoInstallResult error = ", th);
                    IPBroadcastReceiver.this.fou = 2;
                }
            }
        });
    }

    public static void oq(final Context context, final uml umlVar) {
        rs rsVarWe;
        if (kq != null || umlVar == null || (rsVarWe = umlVar.we()) == null) {
            return;
        }
        if (rsVarWe.rjo() || rsVarWe.syt()) {
            suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        IPBroadcastReceiver.kq(sns.kq(context), umlVar);
                    } catch (Throwable th) {
                        fax.kq("IPMiBroadcastReceiver", "registerBroadcastReceiverAsy error ", th);
                    }
                }
            });
        }
    }

    public void kq(String str, uml umlVar) {
        if (TextUtils.isEmpty(str) || umlVar == null || this.oq.get(str) != null) {
            return;
        }
        this.oq.put(str, umlVar);
    }

    public uml kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.oq.get(str);
    }

    public void kq(kq kqVar) {
        this.bob = kqVar;
    }

    public void kq() {
        this.bob = null;
    }

    private void kq(final Intent intent) {
        if (intent == null) {
            return;
        }
        nz.bob(new syt("ip-mi") { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                final int i;
                final int i2;
                final int i3;
                try {
                    int intExtra = 0;
                    final int intExtra2 = intent.getIntExtra("errorCode", 0);
                    if (intExtra2 < 0) {
                        int intExtra3 = intent.getIntExtra("reason", 0);
                        if (intExtra2 == -4 && intExtra3 == -1) {
                            return;
                        } else {
                            i = intExtra3;
                        }
                    } else {
                        i = 0;
                    }
                    if (intExtra2 == 5) {
                        int intExtra4 = intent.getIntExtra(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS, 0);
                        if (intExtra4 == -2) {
                            try {
                                intExtra = intent.getIntExtra("progress", 0);
                            } catch (Throwable unused) {
                                IPBroadcastReceiver.this.fou = 1;
                            }
                            if (intExtra < 100) {
                                return;
                            }
                        }
                        i2 = intExtra4;
                        i3 = intExtra;
                    } else {
                        i2 = 0;
                        i3 = 0;
                    }
                    String stringExtra = intent.getStringExtra("packageName");
                    kq kqVar = IPBroadcastReceiver.this.bob;
                    if (intExtra2 > 0 && kqVar != null) {
                        kqVar.kq(stringExtra, intExtra2);
                    }
                    final uml umlVarKq = IPBroadcastReceiver.this.kq(stringExtra);
                    if (umlVarKq != null) {
                        bob.kq(System.currentTimeMillis(), umlVarKq, wol.kq(umlVarKq), "ip_listener_log", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver.1.1
                            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                            public JSONObject kq() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("ip_error_code", intExtra2);
                                    uml umlVar = umlVarKq;
                                    if (umlVar != null) {
                                        jSONObject.put("ip_is_w2a", umlVar.wcx());
                                    }
                                    int i4 = intExtra2;
                                    if (i4 > 0) {
                                        if (i4 == 5) {
                                            jSONObject.put("ip_status", i2);
                                            jSONObject.put("ip_exec_type", IPBroadcastReceiver.this.fou);
                                        }
                                        if (i2 == -2) {
                                            jSONObject.put("ip_progress", i3);
                                        }
                                    }
                                    if (intExtra2 < 0) {
                                        jSONObject.put("ip_reason", i);
                                    }
                                    return jSONObject;
                                } catch (Throwable th) {
                                    fax.kq("IPMiBroadcastReceiver", "handleXiaomiInstallResult error ", th);
                                    return null;
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    fax.kq("IPMiBroadcastReceiver", "handleXiaomiInstallResult error ", th);
                }
            }
        });
    }

    public static IPBroadcastReceiver kq(Context context, uml umlVar) {
        rs rsVarWe;
        if (com.bytedance.sdk.openadsdk.jhe.kq.kq("ip_data_config", "ip_link_listener", 0) == 0 || umlVar == null || (rsVarWe = umlVar.we()) == null) {
            return null;
        }
        if (kq == null) {
            synchronized (IPBroadcastReceiver.class) {
                try {
                    if (kq == null) {
                        kq = new IPBroadcastReceiver();
                        IntentFilter intentFilter = new IntentFilter();
                        if (rsVarWe.rjo()) {
                            intentFilter.addAction("com.xiaomi.market.DOWNLOAD_INSTALL_RESULT");
                        } else if (rsVarWe.syt()) {
                            intentFilter.addAction("com.oplus.market.intent.action.ADD_APP_STATUS_CHANGED");
                        }
                        if (Build.VERSION.SDK_INT >= 34 && wol.rhi(context) >= 34) {
                            context.registerReceiver(kq, intentFilter, 2);
                        } else {
                            context.registerReceiver(kq, intentFilter);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }
}
