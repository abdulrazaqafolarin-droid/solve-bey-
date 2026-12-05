package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.utils.ibd;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.uml;
import com.bytedance.sdk.openadsdk.core.vvw;
import com.bytedance.sdk.openadsdk.core.zfx;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ha;
import com.bytedance.sdk.openadsdk.utils.jhe;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends com.bytedance.sdk.component.syt.syt {
    private final Set<csi> bob;
    private final kq kq;
    private final syt oq;

    public interface kq {
        void kq(boolean z2);
    }

    public dgq(kq kqVar, syt sytVar, csi... csiVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.bob = hashSet;
        this.kq = kqVar;
        this.oq = sytVar;
        hashSet.addAll(Arrays.asList(csiVarArr));
    }

    private JSONObject oq(JSONObject jSONObject) {
        return uml.kq(PangleEncryptConstant.CryptDataScene.SETTINGS, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int iKq = ibd.kq(sns.kq(), 0L);
        if (iKq == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.kq.kq(false);
            return;
        }
        JSONObject jSONObjectKq = kq(iKq);
        com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
        try {
            fouVarOq.oq(com.bytedance.sdk.openadsdk.dgq.fou.kq(fouVarOq, wol.kq("/api/ad/union/sdk/settings/", false, true)));
            fouVarOq.oq("User-Agent", wol.fou());
        } catch (Exception unused) {
        }
        String string = oq(jSONObjectKq).toString();
        if (sns.fou().qip() && zfx.kq().fou() == 1) {
            wol.kq("Pangle_Debug_Mode", string, sns.kq());
        }
        fouVarOq.kq(string, sns.fou().wcx());
        fouVarOq.kq(6);
        fouVarOq.kq("setting");
        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgq.1
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                kqVar.oq("settings_fetch");
                return kqVar;
            }
        });
        fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgq.2
            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                JSONObject jSONObject;
                int iKq2 = oqVar.kq();
                String strFou = oqVar.fou();
                if (sns.fou().qip() && zfx.kq().fou() == 1) {
                    wol.kq("Pangle_Debug_Mode", strFou, sns.kq());
                }
                if (!oqVar.rhi() || TextUtils.isEmpty(strFou)) {
                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgq.2.2
                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                            kqVar.oq("settings_fetch");
                            return kqVar;
                        }
                    });
                    if (bobVar != null) {
                        jhe.kq(bobVar.fou());
                    }
                } else {
                    try {
                        jSONObject = new JSONObject(strFou);
                    } catch (JSONException unused2) {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        String strKq = uml.kq(jSONObject.optInt("cypher", -1), jSONObject.optString("message"));
                        if (!TextUtils.isEmpty(strKq)) {
                            try {
                                jSONObject = new JSONObject(strKq);
                            } catch (JSONException unused3) {
                            }
                        }
                        try {
                            dgq.this.kq(strKq, oqVar.bob());
                        } catch (Throwable unused4) {
                        }
                        try {
                            dgq.this.kq(jSONObject);
                            sns.fou().kq(System.currentTimeMillis());
                            com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgq.2.1
                                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                    kqVar.oq("settings_fetch");
                                    return kqVar;
                                }
                            });
                            jhe.oq();
                        } catch (Throwable unused5) {
                        }
                        dgq.this.kq.kq(true);
                        return;
                    }
                }
                if (!oqVar.rhi()) {
                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("settings_fetch", bobVar.fou(), iKq2, oqVar.oq());
                }
                dgq.this.kq.kq(false);
            }

            @Override // com.bytedance.sdk.component.rjo.kq.kq
            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                dgq.this.kq.kq(false);
                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.settings.dgq.2.3
                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                        kqVar.oq("settings_fetch");
                        return kqVar;
                    }
                });
                if (bobVar != null) {
                    jhe.kq(bobVar.fou());
                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("settings_fetch", bobVar.fou(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.ubx.oq(vvw.kq(sns.kq()));
        DeviceUtils.vvw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap map2 = new HashMap();
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null) {
                        map2.put(key.toLowerCase(Locale.US), entry.getValue());
                    }
                }
                String str2 = (String) map2.get("active-control");
                if (str2 != null) {
                    int i2 = Integer.parseInt(str2);
                    String str3 = (String) map2.get("ts");
                    if (str3 != null) {
                        long j = Long.parseLong(str3);
                        String str4 = (String) map2.get("pst");
                        String strKq = com.bykv.vk.openvk.kq.kq.kq.rjo.oq.kq(str + i2 + j);
                        if (strKq != null && strKq.equalsIgnoreCase(str4)) {
                            i = i2;
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
        rjo.kq(i);
    }

    public static JSONObject kq(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            ubx ubxVarFou = sns.fou();
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_MODEL, Build.MODEL);
            jSONObject.put("device_city", wol.uml());
            com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(jSONObject);
            jSONObject.put("gdpr", com.bytedance.sdk.openadsdk.core.dgq.oq().nn());
            jSONObject.put("pa_consent", com.bytedance.sdk.openadsdk.core.dgq.oq().ubx());
            if (ubxVarFou.ibd("mcc")) {
                jSONObject.put("mcc", ha.oq());
            }
            Context contextKq = sns.kq();
            jSONObject.put("conn_type", wol.rjo(i));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", vvw.oq());
            jSONObject.put("time_zone", wol.ebt());
            jSONObject.put("package_name", wol.rhi());
            jSONObject.put("position", wol.kq() ? 1 : 2);
            jSONObject.put("app_version", wol.syt());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", vvw.bob(contextKq));
            String strFou = com.bytedance.sdk.openadsdk.core.dgq.oq().fou();
            if (strFou != null) {
                jSONObject.put("app_id", strFou);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (strFou != null) {
                strConcat = strFou.concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.csi.kq(strConcat));
            jSONObject.put("tcstring", ubx.oq(contextKq));
            jSONObject.put("tcf_gdpr", ubx.kq(contextKq));
            jSONObject.put("lmt", DeviceUtils.bob());
            jSONObject.put("locale_language", DeviceUtils.fou());
            jSONObject.put("channel", "main");
            JSONObject jSONObjectRjo = ubxVarFou.rjo();
            if (jSONObjectRjo != null) {
                jSONObject.put("digest", jSONObjectRjo);
            }
            jSONObject.put("data_time", ubxVarFou.syt());
            jSONObject.put("app_set_id_scope", fou.oq());
            jSONObject.put("app_set_id", fou.bob());
            jSONObject.put("installed_source", fou.fou());
            if (ubxVarFou.ibd("gaid")) {
                jSONObject.put("did", vvw.kq(sns.kq()));
            }
            jSONObject.put("gaid", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
            String strRjo = com.bytedance.sdk.openadsdk.core.dgq.oq().rjo();
            if (!TextUtils.isEmpty(strRjo)) {
                jSONObject.put("mediation", strRjo);
            }
            jSONObject.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.kq(contextKq, true));
            jSONObject.put("adx_id", com.bytedance.sdk.openadsdk.core.dgq.oq().nb());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean kq(@NonNull JSONObject jSONObject) {
        this.oq.kq(jSONObject);
        for (csi csiVar : this.bob) {
            if (csiVar != null) {
                csiVar.kq(jSONObject);
            }
        }
        return this.oq.bob;
    }

    public static boolean kq() {
        return BinderPoolService.kq;
    }
}
