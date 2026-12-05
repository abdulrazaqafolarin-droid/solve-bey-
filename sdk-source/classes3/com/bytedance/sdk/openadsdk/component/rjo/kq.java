package com.bytedance.sdk.openadsdk.component.rjo;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.blankj.utilcode.constant.TimeConstants;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rjo;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.common.wcx;
import com.bytedance.sdk.openadsdk.component.rhi;
import com.bytedance.sdk.openadsdk.core.dgq;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.multipro.oq;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static AtomicInteger kq = new AtomicInteger(0);

    public static int bob() {
        return kq.incrementAndGet();
    }

    public static boolean csi() {
        return com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_cache_opt_enable", 0) == 1;
    }

    public static int dgq() {
        int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_cache_refresh_time", 72000000);
        if (iKq < 60000) {
            return 72000000;
        }
        return iKq;
    }

    public static int fou() {
        return suf.oq.get() ? 1 : 2;
    }

    public static File kq(String str) {
        return new File(CacheDirFactory.getICacheDir(0).oq() + File.separator + str);
    }

    public static int nn() {
        int iKq = com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_cache_poll_interval", TimeConstants.HOUR);
        return iKq < 60000 ? TimeConstants.HOUR : iKq;
    }

    public static File oq(String str) {
        return kq(sns.kq(), rhi.kq(sns.kq()).oq(), str);
    }

    public static boolean rhi() {
        return sns.fou().vvw() == 1;
    }

    public static int rjo() {
        return kq.get() == 0 ? com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_cold_load_timeout", 3500) : com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_hot_load_timeout", 3500);
    }

    public static int syt() {
        if (csi()) {
            return com.bytedance.sdk.openadsdk.jhe.kq.kq("aoa_cache_count", 3);
        }
        return 1;
    }

    public static File kq(Context context, String str, String str2) {
        return rjo.kq(context, oq.bob(), str, str2);
    }

    public static void kq(File file) {
        if (file == null) {
            return;
        }
        try {
            rjo.oq(file);
        } catch (Throwable unused) {
        }
    }

    public static void kq(Context context) {
        try {
            rhi.kq(context).kq();
            if (csi()) {
                wcx.kq().oq();
            }
        } catch (Throwable unused) {
        }
    }

    public static long oq() {
        return SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime();
    }

    public static String kq() {
        return rjo.kq(sns.kq(), oq.bob(), rhi.kq(sns.kq()).oq()).getAbsolutePath();
    }

    public static void kq(JSONObject jSONObject, int i, boolean z2) {
        try {
            String strSyt = dgq.oq().syt();
            int iDgq = dgq.oq().dgq();
            JSONObject jSONObject2 = jSONObject.getJSONObject("creative");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, strSyt);
            if (!z2) {
                jSONObject3.put("app_icon_id", "@".concat(String.valueOf(iDgq)));
            } else if (dgq.oq().dgq() != 0) {
                jSONObject3.put("app_icon_id", "local://pag_open_icon_id");
            }
            jSONObject2.put("open_app_info", jSONObject3);
            if (jSONObject2.optJSONObject(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_VIDEO) == null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("video_duration", sns.fou().uml(String.valueOf(i)));
                jSONObject2.put(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_VIDEO, jSONObject4);
            }
        } catch (Exception e) {
            fax.bob("TTAppOpenUtils", e.getMessage());
        }
    }

    public static int kq(uml umlVar, int i) {
        return i - umlVar.qbl();
    }

    public static void kq(int i) {
        AdSlot adSlotBob;
        if (csi() && (adSlotBob = wcx.kq().bob()) != null && TextUtils.isEmpty(adSlotBob.getBidAdm())) {
            adSlotBob.setCacheScene(i);
            rhi.kq(sns.kq()).kq(adSlotBob);
        }
    }

    public static boolean kq(AdSlot adSlot) {
        Map<String, Object> requestExtraMap;
        return (adSlot == null || (requestExtraMap = adSlot.getRequestExtraMap()) == null || requestExtraMap.get("is_from_m") != Boolean.TRUE) ? false : true;
    }
}
