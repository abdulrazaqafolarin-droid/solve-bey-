package com.bytedance.sdk.openadsdk.mxq;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.mxq.kq.fou;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.GraphResponse;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AnalyticsEvents;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    private static volatile bob kq;

    private bob() {
    }

    private boolean bob(fou fouVar) {
        return fouVar == null;
    }

    public static void fou() {
        kq("disk_log", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.7
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                File file = new File(CacheDirFactory.getRootDir());
                long j = 0;
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        long jKq = bob.kq(file2);
                        j += jKq;
                        jSONObject.put(file2.getName(), jKq);
                    }
                }
                if (j < 524288000) {
                    return null;
                }
                return fou.oq().kq("disk_log").oq(jSONObject.toString());
            }
        });
    }

    public static bob kq() {
        if (kq == null) {
            synchronized (bob.class) {
                try {
                    if (kq == null) {
                        kq = new bob();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return kq;
    }

    public static void oq(final uml umlVar) {
        if (wol.kq(umlVar) == null || TextUtils.isEmpty(umlVar.ugp())) {
            return;
        }
        kq("download_gecko_start", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.14
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", umlVar.ze());
                jSONObject.put("channel_name", umlVar.ugp());
                return fou.oq().kq("download_gecko_start").kq(umlVar.uc()).oq(jSONObject.toString());
            }
        });
    }

    public void bob() {
        kq("blind_mode_status", true, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.5
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                return fou.oq().kq("blind_mode_status");
            }
        });
    }

    public void oq(final fou fouVar) {
        if (bob(fouVar)) {
            return;
        }
        fouVar.kq("show_backup_endcard");
        sns.csi().kq(new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.17
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                return fouVar;
            }
        });
    }

    public static void kq(final uml umlVar) {
        if (umlVar == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        kq("bidding_receive", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.1
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("reveice_ts", jCurrentTimeMillis);
                if (umlVar.uc() == 3) {
                    jSONObject.put("is_icon_only", umlVar.fgm() ? 1 : 0);
                }
                return fou.oq().kq("bidding_receive").oq(jSONObject.toString());
            }
        });
    }

    public static void oq() {
        nz.bob(new syt("showFailLog") { // from class: com.bytedance.sdk.openadsdk.mxq.bob.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    bob.kq().kq("show_fail_log", new JSONObject());
                } catch (Throwable th) {
                    fax.bob("StatsLogManager", th.getMessage());
                }
            }
        });
    }

    public static void kq(uml umlVar, final long j) {
        if (umlVar == null) {
            return;
        }
        kq("bidding_load", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.8
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j);
                return fou.oq().kq("bidding_load").oq(jSONObject.toString());
            }
        });
    }

    public static void kq(final String str, final com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar) {
        if (kqVar == null) {
            return;
        }
        kq(str, false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.13
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObjectBob = kqVar.bob();
                if (jSONObjectBob == null) {
                    jSONObjectBob = new JSONObject();
                }
                uml umlVarKq = kqVar.kq();
                jSONObjectBob.put("req_id", umlVarKq.jp());
                com.bytedance.sdk.openadsdk.fou.csi.oq.bob bobVarCsi = kqVar.csi();
                if (bobVarCsi != null) {
                    bobVarCsi.kq(jSONObjectBob);
                }
                return fou.oq().kq(str).kq(umlVarKq.uc()).oq(jSONObjectBob.toString());
            }
        });
    }

    public static void kq(final uml umlVar, final JSONObject jSONObject) {
        if (wol.kq(umlVar) == null || TextUtils.isEmpty(umlVar.ugp())) {
            return;
        }
        kq("download_gecko_end", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.15
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", umlVar.ze());
                jSONObject2.put("channel_name", umlVar.ugp());
                jSONObject2.put("data", jSONObject);
                return fou.oq().kq("download_gecko_end").kq(umlVar.uc()).oq(jSONObject2.toString());
            }
        });
    }

    public void kq(final fou fouVar) {
        if (bob(fouVar)) {
            return;
        }
        fouVar.kq("express_ad_render");
        sns.csi().kq(new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.16
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                return fouVar;
            }
        });
    }

    public void kq(final long j, final long j2) {
        final long j3 = j2 - j;
        kq("general_label", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.2
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                int i = !suf.oq.get() ? 1 : 0;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("starttime", j);
                    jSONObject.put("endtime", j2);
                    jSONObject.put("start_type", i);
                } catch (Throwable unused) {
                }
                return fou.oq().kq("general_label").syt(String.valueOf(j3)).oq(jSONObject.toString());
            }
        });
    }

    public void kq(final String str, final JSONObject jSONObject) {
        if (str == null || jSONObject == null) {
            return;
        }
        kq(str, false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.4
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                return fou.oq().kq(str).oq(jSONObject.toString());
            }
        });
    }

    public void kq(final JSONObject jSONObject) {
        if (jSONObject == null) {
            fax.kq("adRevenuePangle", "You must pass adRevenue json to pangle");
            return;
        }
        Object objOpt = jSONObject.opt("device_ad_mediation_platform");
        if (!(objOpt instanceof String) || TextUtils.isEmpty((String) objOpt)) {
            fax.kq("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
        } else {
            fax.kq("adRevenuePangle", "pangle", "You successfully passed the parameters to pangle. The parameters are:", jSONObject);
            kq("ad_revenue", true, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.6
                @Override // com.bytedance.sdk.openadsdk.mxq.oq
                public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                    try {
                        jSONObject.put("event", 272);
                        jSONObject.put("uuid", vvw.bob(sns.kq()));
                        String strKq = "";
                        try {
                            if (vvw.kq(sns.kq()) != null) {
                                strKq = vvw.kq(sns.kq());
                            }
                        } catch (Throwable th) {
                            th.getMessage();
                        }
                        jSONObject.put("device_id", strKq);
                        jSONObject.put("platform", "android");
                        jSONObject.put("partner", "PangleSDK");
                    } catch (Throwable th2) {
                        th2.getMessage();
                    }
                    return fou.oq().kq("ad_revenue").oq(jSONObject.toString());
                }
            });
        }
    }

    public static long kq(File file) {
        if (file.isFile()) {
            return file.length();
        }
        long jKq = 0;
        for (File file2 : file.listFiles()) {
            jKq += kq(file2);
        }
        return jKq;
    }

    public static void kq(String str, boolean z2, oq oqVar) {
        kq(str, z2, 100, oqVar);
    }

    public static void kq(String str, boolean z2, int i, oq oqVar) {
        try {
            int iKq = ubx.bob().kq(str, i);
            if (!TextUtils.isEmpty(str) && iKq != 0 && oqVar != null) {
                boolean z3 = iKq == 100;
                if (!z3) {
                    z3 = ((int) ((Math.random() * 100.0d) + 1.0d)) <= iKq;
                }
                if (z3) {
                    sns.csi().kq(oqVar, z2);
                }
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static void kq(long j, long j2, final String str, final int i) {
        if (j == 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j3 = jElapsedRealtime - j;
        final long j4 = jElapsedRealtime - j2;
        final long j5 = j2 - j;
        kq("ad_show_cost_time", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.9
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", j3);
                jSONObject.put("renderDuration", j4);
                jSONObject.put("showToRenderDuration", j5);
                jSONObject.put("tag", str);
                jSONObject.put("renderType", i);
                return fou.oq().kq("ad_show_cost_time").oq(jSONObject.toString());
            }
        });
    }

    public static void kq(int i, String str) {
        kq(i, str, 0, (String) null);
    }

    public static void kq(final int i, final String str, final int i2, final String str2) {
        kq("ipv6_req", false, new oq<com.bytedance.sdk.openadsdk.mxq.kq.bob>() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.10
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                String str3;
                JSONObject jSONObject = new JSONObject();
                int i3 = i;
                if (i3 == 1) {
                    str3 = GraphResponse.SUCCESS_KEY;
                } else if (i3 == -1) {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_msg", str2);
                    str3 = "fail";
                } else {
                    str3 = "start";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("url", str);
                }
                jSONObject.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS, str3);
                return fou.oq().kq("ipv6_req").oq(jSONObject.toString());
            }
        });
    }

    public static void kq(final String str, final boolean z2) {
        kq("img_error_param", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.11
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("is_new", z2 ? 1 : 0);
                    jSONObject.put(SDKConstants.PARAM_DEBUG_MESSAGE, str);
                } catch (Throwable unused) {
                }
                return fou.oq().kq("img_error_param").oq(jSONObject.toString());
            }
        });
    }

    public static void kq(final boolean z2) {
        kq("web_container_reuse", false, new oq() { // from class: com.bytedance.sdk.openadsdk.mxq.bob.12
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            @Nullable
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_hit", z2 ? 1 : 0);
                return fou.oq().kq("web_container_reuse").oq(jSONObject.toString());
            }
        });
    }
}
