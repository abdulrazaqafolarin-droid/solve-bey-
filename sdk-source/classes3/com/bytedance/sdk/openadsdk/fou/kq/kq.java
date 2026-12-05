package com.bytedance.sdk.openadsdk.fou.kq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.blankj.utilcode.constant.TimeConstants;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ha;
import com.bytedance.sdk.openadsdk.utils.ibd;
import com.bytedance.sdk.openadsdk.utils.ou;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.internal.NativeProtocol;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static volatile kq rhi;
    private Context bob;
    private final String csi;
    private final boolean fou = bob();
    private long kq;
    private int oq;

    private kq() {
        Context contextKq = sns.kq();
        if (contextKq != null) {
            this.bob = contextKq.getApplicationContext();
        }
        this.csi = csi();
    }

    private boolean bob() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    private String csi() {
        if (DeviceUtils.bob(this.bob)) {
            return "tv";
        }
        return DeviceUtils.oq(this.bob) ? "android_pad" : "android";
    }

    private int fou() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / TimeConstants.HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static kq kq() {
        if (rhi == null) {
            synchronized (kq.class) {
                try {
                    if (rhi == null) {
                        rhi = new kq();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return rhi;
    }

    private String rhi() {
        StringBuilder sb = new StringBuilder();
        try {
            if (ibd.csi()) {
                sb.append("MIUI-");
            } else if (ibd.oq()) {
                sb.append("FLYME-");
            } else {
                String strSuf = ibd.suf();
                if (ibd.kq(strSuf)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strSuf)) {
                    sb.append(strSuf);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    @SuppressLint({"HardwareIds"})
    public JSONObject oq() {
        Context contextKq;
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.bob == null && (contextKq = sns.kq()) != null) {
                this.bob = contextKq.getApplicationContext();
            }
            jSONObject.put("ua", wol.fou());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", wol.syt());
            jSONObject.put("sim_op", kq(this.bob));
            jSONObject.put("root", this.fou ? 1 : 0);
            jSONObject.put("timezone", fou());
            jSONObject.put("access", ou.kq(this.bob));
            jSONObject.put("os", "Android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.csi);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", bss.csi(this.bob) + "x" + bss.bob(this.bob));
            jSONObject.put("display_density", kq(bss.nn(this.bob)));
            jSONObject.put("density_dpi", bss.nn(this.bob));
            jSONObject.put("aid", "1371");
            jSONObject.put("device_id", vvw.kq(this.bob));
            jSONObject.put("rom", rhi());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.oq);
            jSONObject.put("uid", this.kq);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
            jSONObject.put("locale_language", DeviceUtils.fou());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.csi() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.oq() ? 1 : 0);
            com.bytedance.sdk.openadsdk.core.settings.ubx ubxVarFou = sns.fou();
            Context context = this.bob;
            if (context != null) {
                jSONObject.put("force_language", uml.kq(context, "tt_choose_language"));
            }
            if (ubxVarFou.ibd("mnc")) {
                jSONObject.put("mnc", ha.bob());
            }
            if (ubxVarFou.ibd("mcc")) {
                jSONObject.put("mcc", ha.oq());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String kq(List<com.bytedance.sdk.openadsdk.fou.kq> list) {
        String strOptString;
        if (list.size() > 0 && list.get(0) != null && list.get(0).bob() != null) {
            strOptString = list.get(0).bob().optString("app_log_url");
        } else {
            strOptString = "";
        }
        return wol.csi(strOptString);
    }

    private void kq(com.bytedance.sdk.openadsdk.fou.kq kqVar, boolean z2) {
        if (kqVar == null) {
            return;
        }
        try {
            String strOptString = z2 ? kqVar.bob().optJSONObject(NativeProtocol.WEB_DIALOG_PARAMS).optString("log_extra", "") : kqVar.bob().optString("log_extra", "");
            long jKq = com.bytedance.sdk.openadsdk.core.model.uml.kq(strOptString);
            int iFou = com.bytedance.sdk.openadsdk.core.model.uml.fou(strOptString);
            if (jKq == 0) {
                jKq = this.kq;
            }
            this.kq = jKq;
            if (iFou == 0) {
                iFou = this.oq;
            }
            this.oq = iFou;
        } catch (Exception e) {
            fax.bob("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
        }
    }

    public JSONObject kq(List<com.bytedance.sdk.openadsdk.fou.kq> list, long j, JSONObject jSONObject, boolean z2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            kq(list.get(0), z2);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.fou.kq> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().kq(z2));
            }
            if (z2) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put("event", jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.fou.kq> kq(List<com.bytedance.sdk.openadsdk.fou.kq> list, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.fou.kq kqVar : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectBob = kqVar.bob();
                jSONObject.putOpt("event", jSONObjectBob.optString("label"));
                long jOptLong = jSONObjectBob.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.fou.rhi.bob.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectBob.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectBob.opt(next));
                    }
                }
                if (z2) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt(NativeProtocol.WEB_DIALOG_PARAMS, jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.fou.rhi(kqVar.kq, jSONObject));
            } catch (Exception e) {
                fax.bob("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private String kq(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String kq(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
