package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.facebook.GraphResponse;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.ServerProtocol;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class uml implements jhe<com.bytedance.sdk.openadsdk.fou.kq> {
    private final Context kq;

    public static class kq {
        final long bob;
        final String csi;
        final String dgq;
        final int fou;
        final int kq;
        final ArrayList<Integer> nn;
        final long oq;
        final int rhi;
        final String rjo;

        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.kq syt;

        private kq(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.kq kqVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.kq = i;
            this.fou = i2;
            this.csi = str2;
            this.rjo = str3;
            this.syt = kqVar;
            this.dgq = str;
            this.rhi = i3;
            this.oq = j;
            this.bob = j2;
            this.nn = arrayList;
        }

        public static kq kq(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString(SDKAnalyticsEvents.PARAMETER_REQUEST_ID);
            int iOptInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.kq, ArrayList<Integer>> pairKq = com.bytedance.sdk.openadsdk.core.oq.kq(jSONObject, adSlot, ibdVar);
            return pairKq == null ? new kq(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, null, jOptLong, jOptLong2, null) : new kq(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, (com.bytedance.sdk.openadsdk.core.model.kq) pairKq.first, jOptLong, jOptLong2, (ArrayList) pairKq.second);
        }
    }

    public static class oq {
        public final com.bytedance.sdk.openadsdk.core.model.wf bob;
        public final int kq;
        public final boolean oq;

        private oq(int i, boolean z2, com.bytedance.sdk.openadsdk.core.model.wf wfVar) {
            this.kq = i;
            this.oq = z2;
            this.bob = wfVar;
        }

        public static oq kq(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.wf wfVar = new com.bytedance.sdk.openadsdk.core.model.wf();
            if (jSONObjectOptJSONObject != null) {
                try {
                    wfVar.kq(jSONObjectOptJSONObject.optInt("reason"));
                    wfVar.oq(jSONObjectOptJSONObject.optInt("corp_type"));
                    wfVar.bob(jSONObjectOptJSONObject.optInt("reward_amount"));
                    wfVar.kq(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", th.getMessage());
                }
            }
            return new oq(iOptInt, zOptBoolean, wfVar);
        }
    }

    public uml(Context context) {
        this.kq = context;
    }

    private boolean bob(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private boolean csi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase(GraphResponse.SUCCESS_KEY);
        } catch (Throwable unused) {
            return false;
        }
    }

    private boolean fou(String str) {
        if (com.bytedance.sdk.openadsdk.core.syt.oq.kq()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.syt.oq.kq(str)) {
            return false;
        }
        String strOq = com.bytedance.sdk.openadsdk.core.syt.oq.oq();
        if (!TextUtils.isEmpty(strOq)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(strOq, System.currentTimeMillis());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.bytedance.sdk.openadsdk.fax.kq.oq.kq] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.bytedance.sdk.openadsdk.core.uml] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.bytedance.sdk.openadsdk.core.uml] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Map] */
    public void oq(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, final int i, final jhe.kq kqVar) {
        Object obj;
        boolean z2;
        Object oqVar;
        com.bytedance.sdk.openadsdk.core.model.kq kqVar2;
        ?? r12 = this;
        if (!sns.fou().ysx()) {
            kqVar.kq(40060, syt.kq(40060));
            return;
        }
        boolean zBob = com.bytedance.sdk.openadsdk.jhe.kq.bob();
        if (!zBob) {
            suf.rhi();
        }
        final com.bytedance.sdk.openadsdk.core.model.bob bobVar = new com.bytedance.sdk.openadsdk.core.model.bob();
        bobVar.kq(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
            if (kqVar != null) {
                kqVar.kq(1000, "Ad request is temporarily paused, Please contact your AM");
                bobVar.kq(1000);
                com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                return;
            }
            return;
        }
        if (!sns.fou().jq()) {
            if (kqVar != null) {
                kqVar.kq(-16, syt.kq(-16));
                bobVar.kq(1001);
                com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                return;
            }
            return;
        }
        if (kqVar == null) {
            return;
        }
        if (r12.fou(adSlot.getCodeId())) {
            kqVar.kq(-8, syt.kq(-8));
            return;
        }
        r12 = 0;
        if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !ibdVar.rhi) {
            bobVar.oq(2);
            bobVar.kq(adSlot.getBidAdm());
            if (com.bytedance.sdk.component.utils.nze.fou()) {
                com.bykv.vk.openvk.kq.kq.kq.rjo.oq.kq(adSlot.getBidAdm());
            }
            if (sns.fou().qip() && zfx.kq().fou() == 1) {
                com.bytedance.sdk.openadsdk.utils.wol.kq("Pangle_Debug_Mode", adSlot.getBidAdm(), r12.kq);
            }
            try {
                JSONObject jSONObjectKq = r12.kq(new JSONObject(adSlot.getBidAdm()));
                if (jSONObjectKq == null) {
                    bobVar.bob(12);
                    r12.kq(kqVar, bobVar);
                    return;
                }
                kq kqVarKq = kq.kq(jSONObjectKq, adSlot, ibdVar);
                bobVar.kq(kqVarKq.nn);
                vvw.kq(kqVarKq.dgq);
                int i2 = kqVarKq.fou;
                if (i2 != 20000) {
                    kqVar.kq(i2, kqVarKq.csi);
                    bobVar.kq(kqVarKq.fou);
                    bobVar.bob(9);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.kq kqVar3 = kqVarKq.syt;
                if (kqVar3 == null) {
                    bobVar.bob(13);
                    r12.kq(kqVar, bobVar);
                    return;
                }
                if (kqVar3.fou() != null && !kqVarKq.syt.fou().isEmpty()) {
                    com.bytedance.sdk.openadsdk.mxq.bob.kq(kqVarKq.syt.fou().get(0));
                }
                r12.kq(kqVarKq.syt);
                if (r12.kq(kqVarKq.syt, kqVar)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVarKq.syt);
                kqVar.kq(kqVarKq.syt, bobVar);
                Map<String, com.bytedance.sdk.openadsdk.core.model.uml> mapKq = com.bytedance.sdk.openadsdk.core.model.kq.kq(kqVarKq.syt);
                if (mapKq != null) {
                    com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(mapKq);
                }
                r12.oq(kqVarKq.syt);
                com.bytedance.sdk.openadsdk.core.csi.kq.kq().kq(kqVarKq.syt);
                return;
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.kq("NetApiImpl", "get ad error: ", th);
                bobVar.bob(14);
                bobVar.oq(th.getMessage());
                r12.kq(kqVar, bobVar);
                return;
            }
        }
        if (ibdVar != null && !TextUtils.isEmpty(ibdVar.vvw)) {
            try {
                JSONObject jSONObjectKq2 = r12.kq(new JSONObject(ibdVar.vvw));
                if (jSONObjectKq2 != null) {
                    kq kqVarKq2 = kq.kq(jSONObjectKq2, adSlot, ibdVar);
                    fax faxVar = ibdVar.wki;
                    if (faxVar != null && (kqVar2 = kqVarKq2.syt) != null && faxVar.kq(kqVar2)) {
                        com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVar2);
                        kqVar.kq(kqVar2, bobVar);
                        return;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectKq3 = kq(adSlot, ibdVar, i);
        if (jSONObjectKq3 == null) {
            kqVar.kq(-9, syt.kq(-9));
            bobVar.kq(-9);
            com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
            return;
        }
        if (sns.fou().qip() && zfx.kq().fou() == 1) {
            com.bytedance.sdk.openadsdk.utils.wol.kq("Pangle_Debug_Mode", jSONObjectKq3.toString(), r12.kq);
        }
        String strKq = com.bytedance.sdk.openadsdk.utils.wol.kq("/api/ad/union/sdk/get_ads/", true, false);
        final com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
        try {
            fouVarOq.oq(com.bytedance.sdk.openadsdk.dgq.fou.kq(fouVarOq, strKq));
        } catch (Exception unused2) {
        }
        fouVarOq.kq(jSONObjectKq3.toString(), sns.fou().wcx());
        Map<String, String> mapKq2 = com.bytedance.sdk.openadsdk.core.nn.bob.kq(strKq, jSONObjectKq3.toString());
        if (mapKq2 != null && mapKq2.size() > 0) {
            for (String str : mapKq2.keySet()) {
                try {
                    fouVarOq.oq(str, mapKq2.get(str));
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e.getMessage());
                }
            }
        }
        try {
            fouVarOq.oq("User-Agent", com.bytedance.sdk.openadsdk.utils.wol.fou());
            r12.kq(fouVarOq, jSONObjectKq3);
        } catch (Exception unused3) {
        }
        final com.bytedance.sdk.openadsdk.utils.yyl yylVarOq = com.bytedance.sdk.openadsdk.utils.yyl.oq();
        final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
        boolean z3 = dgq.oq().sns() && requestExtraMap != null;
        if (z3) {
            requestExtraMap.put("pgad_start", yylVarOq);
        }
        fouVarOq.kq(10);
        fouVarOq.kq("get_ad");
        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.8
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar4 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                kqVar4.oq("get_ad");
                kqVar4.bob(adSlot.getCodeId());
                kqVar4.fou(com.bytedance.sdk.openadsdk.utils.wol.bob(adSlot.getDurationSlotType()));
                return kqVar4;
            }
        });
        if (com.bytedance.sdk.component.utils.nze.fou()) {
            Thread.currentThread().getName();
        }
        if (zBob) {
            try {
                com.bytedance.sdk.component.rjo.oq oqVarKq = fouVarOq.kq();
                if (oqVarKq == null) {
                    oqVar = new com.bytedance.sdk.component.rjo.oq(false, 5001, "response is null, content type is not support!!", null, "REQUEST_BODY_NULL", 1L, 1L);
                }
                com.bytedance.sdk.component.rjo.oq oqVar2 = oqVarKq;
                try {
                    if (oqVar2.rhi()) {
                        oqVar = requestExtraMap;
                        kq(fouVarOq, oqVar2, z3, requestExtraMap, yylVarOq, adSlot, bobVar, kqVar, ibdVar, i);
                    } else {
                        Map<String, Object> map = requestExtraMap;
                        kq(fouVarOq, new IOException(oqVar2.oq()), oqVar2, adSlot, z3, map, kqVar, bobVar);
                        com.bytedance.sdk.openadsdk.utils.jhe.kq(fouVarOq.fou());
                        oqVar = map;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z2 = r12;
                    obj = oqVar;
                    kq(fouVarOq, new IOException(th.getMessage()), new com.bytedance.sdk.component.rjo.oq(false, 5002, "execute method throw exception", null, "REQUEST_BODY_EXCEPTION", 1L, 1L), adSlot, z3, obj, kqVar, bobVar);
                }
            } catch (Throwable th3) {
                th = th3;
                obj = requestExtraMap;
                z2 = 0;
            }
        } else {
            final boolean z4 = z3;
            fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.oq() { // from class: com.bytedance.sdk.openadsdk.core.uml.9
                @Override // com.bytedance.sdk.component.rjo.kq.kq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar2, com.bytedance.sdk.component.rjo.oq oqVar3) {
                    uml.this.kq(bobVar2, oqVar3, z4, (Map<String, Object>) requestExtraMap, yylVarOq, adSlot, bobVar, kqVar, ibdVar, i);
                }

                @Override // com.bytedance.sdk.component.rjo.kq.oq
                public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar2, IOException iOException, com.bytedance.sdk.component.rjo.oq oqVar3) {
                    uml.this.kq(fouVarOq, iOException, oqVar3, adSlot, z4, (Map<String, Object>) requestExtraMap, kqVar, bobVar);
                    if (bobVar2 != null) {
                        com.bytedance.sdk.openadsdk.utils.jhe.kq(bobVar2.fou());
                    }
                }
            });
            z2 = 0;
        }
        com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(z2);
    }

    @DungeonFlag
    private void rhi(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", com.bytedance.sdk.openadsdk.utils.wol.rhi());
            jSONObject.put("version_code", com.bytedance.sdk.openadsdk.utils.wol.rjo());
            jSONObject.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, com.bytedance.sdk.openadsdk.utils.wol.syt());
        } catch (Exception unused) {
        }
    }

    public static JSONArray bob(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.ubx.kq.kq> setKq = com.bytedance.sdk.openadsdk.core.ubx.kq.oq.kq().kq(str);
            if (setKq != null && setKq.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.ubx.kq.kq kqVar : setKq) {
                    if (kqVar != null && !TextUtils.isEmpty(kqVar.csi())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] strArrSplit = kqVar.kq().split("_");
                        if (strArrSplit.length == 2) {
                            jSONObject.put("id", strArrSplit[1]);
                            jSONObject.put("md5", kqVar.oq());
                            jSONArray.put(jSONObject);
                        } else {
                            continue;
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.kq("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    private byte[] csi(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                        try {
                            gZIPOutputStream2.write(str.getBytes("utf-8"));
                            try {
                                gZIPOutputStream2.close();
                            } catch (IOException e) {
                                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e.toString());
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            gZIPOutputStream = gZIPOutputStream2;
                            com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e.toString());
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e3) {
                                    com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e3.toString());
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                            }
                            return byteArray;
                        } catch (Throwable th) {
                            th = th;
                            gZIPOutputStream = gZIPOutputStream2;
                            if (gZIPOutputStream != null) {
                                try {
                                    gZIPOutputStream.close();
                                } catch (IOException e4) {
                                    com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e4.toString());
                                }
                            }
                            if (byteArrayOutputStream == null) {
                                throw th;
                            }
                            byteArrayOutputStream.toByteArray();
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e5) {
                                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e5.toString());
                                throw th;
                            }
                        }
                    } catch (IOException e6) {
                        e = e6;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e7) {
                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e7.toString());
            }
        } catch (IOException e8) {
            e = e8;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return byteArray;
    }

    @DungeonFlag
    private JSONObject kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, int i) {
        int i2;
        int i3;
        int i4;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strCsi = (ibdVar == null || TextUtils.isEmpty(ibdVar.kq)) ? com.bytedance.sdk.openadsdk.utils.wol.csi() : ibdVar.kq;
            if (i == 7) {
                if (ibdVar != null && (i4 = ibdVar.oq) > 0) {
                    jSONObject2.put("req_type", i4);
                }
            } else if (i == 8) {
                if (ibdVar != null && (i3 = ibdVar.bob) > 0) {
                    jSONObject2.put("req_type", i3);
                }
            } else if (i == 3 && ibdVar != null && (i2 = ibdVar.fou) > 0) {
                jSONObject2.put("req_type", i2);
            }
            try {
                String strUbx = sns.fou().ubx();
                String strHa = sns.fou().ha();
                if (strUbx != null && strHa != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION, strUbx);
                    jSONObject3.put("param", strHa);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put(SDKAnalyticsEvents.PARAMETER_REQUEST_ID, strCsi);
            com.bytedance.sdk.openadsdk.utils.wol.kq(jSONObject2);
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("js_render_ver", com.bytedance.sdk.openadsdk.core.dgq.vvw.oq());
            jSONObject2.put("js_render_v3_ver", com.bytedance.sdk.openadsdk.core.dgq.vvw.bob());
            jSONObject2.put("source_type", "app");
            jSONObject2.put("app", oq());
            jSONObject2.put(DeviceRequestsHelper.DEVICE_INFO_DEVICE, DeviceUtils.kq(this.kq, true));
            jSONObject2.put("user", kq(adSlot));
            jSONObject2.put("ua", com.bytedance.sdk.openadsdk.utils.wol.fou());
            jSONObject2.put("channel", "main");
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(kq(adSlot, i, ibdVar));
            jSONObject2.put("adslots", jSONArray);
            kq(jSONObject2, ibdVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strCsi != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strCsi);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.component.utils.csi.kq(strConcat));
            if (com.bytedance.sdk.openadsdk.core.nn.bob.csi() != 0) {
                jSONObject2.put("pglx", String.valueOf(com.bytedance.sdk.openadsdk.core.nn.bob.csi()));
            }
            jSONObject2.put("adx_id", dgq.oq().nb());
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq(jSONObject2);
            jSONObject = kq(PangleEncryptConstant.CryptDataScene.GET_ADS, jSONObject2);
            if (jSONObject != null) {
                jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                jSONObject.put("oversea_version_type", 1);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("body data exception", th);
        }
        return jSONObject;
    }

    @NonNull
    private Map<String, String> fou(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (bob(jSONObject)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    private void kq(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar) {
        JSONArray jSONArray;
        if (ibdVar == null || (jSONArray = ibdVar.csi) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jhe
    public void kq(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, int i, fax faxVar) {
        if (!ibdVar.rhi && TextUtils.isEmpty(adSlot.getBidAdm())) {
            if (!kq(ibdVar) && faxVar != null) {
                String strKq = faxVar.kq();
                if (!TextUtils.isEmpty(strKq)) {
                    ibdVar.vvw = strKq;
                    ibdVar.wki = faxVar;
                }
            }
            kq(adSlot, ibdVar, i, (jhe.kq) faxVar);
            return;
        }
        kq(adSlot, ibdVar, i, (jhe.kq) faxVar);
    }

    private boolean kq(com.bytedance.sdk.openadsdk.core.model.ibd ibdVar) {
        if (ibdVar != null) {
            return ibdVar.oq == 2 || ibdVar.bob == 2 || ibdVar.fou == 2;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jhe
    public void kq(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, final int i, jhe.kq kqVar) {
        if (ibdVar != null && (ibdVar.oq == 2 || ibdVar.bob == 2 || ibdVar.fou == 2)) {
            adSlot.setPreload(true);
        }
        final com.bytedance.sdk.openadsdk.core.oq.kq kqVar2 = new com.bytedance.sdk.openadsdk.core.oq.kq(kqVar, adSlot, (adSlot.isPreload() || ibdVar == null || ibdVar.rhi) ? false : true);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            suf.oq().post(new com.bytedance.sdk.component.syt.syt("getAd") { // from class: com.bytedance.sdk.openadsdk.core.uml.1
                @Override // java.lang.Runnable
                public void run() {
                    uml.this.oq(adSlot, ibdVar, i, kqVar2);
                }
            });
        } else {
            oq(adSlot, ibdVar, i, kqVar2);
        }
        if (com.bytedance.sdk.openadsdk.jhe.kq.bob()) {
            suf.rjo();
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVarRhi;
        if (kqVar == null || (umlVarRhi = kqVar.rhi()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.settings.ubx.ha(umlVarRhi.wt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.component.rjo.oq.fou fouVar, IOException iOException, com.bytedance.sdk.component.rjo.oq oqVar, final AdSlot adSlot, boolean z2, Map<String, Object> map, jhe.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
        String message;
        int iKq;
        com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.10
            @Override // com.bytedance.sdk.openadsdk.wcx.fou
            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar2 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                kqVar2.oq("get_ad");
                kqVar2.bob(adSlot.getCodeId());
                kqVar2.fou(com.bytedance.sdk.openadsdk.utils.wol.bob(adSlot.getDurationSlotType()));
                kqVar2.kq(BuildConfig.VERSION_NAME);
                return kqVar2;
            }
        });
        if (oqVar != null) {
            message = oqVar.oq();
        } else if (iOException != null) {
            message = iOException.getMessage();
        } else {
            message = "";
        }
        com.bytedance.sdk.openadsdk.utils.yyl yylVarOq = com.bytedance.sdk.openadsdk.utils.yyl.oq();
        if (z2) {
            map.put("pgad_end", Long.valueOf(yylVarOq.kq));
        }
        if (sns.fou().qip() && zfx.kq().fou() == 1) {
            com.bytedance.sdk.openadsdk.utils.wol.kq("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, this.kq);
        }
        if (oqVar != null) {
            iKq = oqVar.kq();
        } else {
            iKq = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : 602;
        }
        if (kqVar != null) {
            kqVar.kq(iKq, message);
        }
        bobVar.kq(iKq);
        bobVar.bob(10);
        bobVar.oq(message);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
        com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("get_ad", fouVar.fou(), iKq, message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar, boolean z2, Map<String, Object> map, com.bytedance.sdk.openadsdk.utils.yyl yylVar, final AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.bob bobVar2, jhe.kq kqVar, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, int i) {
        com.bytedance.sdk.openadsdk.core.model.zfx zfxVar;
        if (z2) {
            map.put("pgad_end", yylVar);
        }
        if (oqVar == null) {
            return;
        }
        if (oqVar.rhi()) {
            com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.11
                @Override // com.bytedance.sdk.openadsdk.wcx.fou
                public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                    com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar2 = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                    kqVar2.oq("get_ad");
                    kqVar2.bob(adSlot.getCodeId());
                    kqVar2.fou(com.bytedance.sdk.openadsdk.utils.wol.bob(adSlot.getDurationSlotType()));
                    kqVar2.kq(BuildConfig.VERSION_NAME);
                    return kqVar2;
                }
            });
            try {
                com.bytedance.sdk.openadsdk.utils.yyl yylVarOq = com.bytedance.sdk.openadsdk.utils.yyl.oq();
                String strFou = oqVar.fou();
                bobVar2.kq(strFou);
                JSONObject jSONObject = new JSONObject(strFou);
                if (sns.fou().qip() && zfx.kq().fou() == 1) {
                    com.bytedance.sdk.openadsdk.utils.wol.kq("Pangle_Debug_Mode", jSONObject.toString(), this.kq);
                }
                JSONObject jSONObjectKq = kq(jSONObject);
                if (jSONObjectKq == null) {
                    bobVar2.bob(12);
                    kq(kqVar, bobVar2);
                    return;
                }
                kq kqVarKq = kq.kq(jSONObjectKq, adSlot, ibdVar);
                bobVar2.kq(kqVarKq.nn);
                vvw.kq(kqVarKq.dgq);
                int i2 = kqVarKq.fou;
                if (i2 != 20000) {
                    bobVar2.kq(i2);
                    if (!sns.fou().wol() && kqVarKq.fou == 40029) {
                        kqVar.kq(-100, syt.kq(-100));
                    } else {
                        kqVar.kq(kqVarKq.fou, kqVarKq.csi);
                    }
                    bobVar2.bob(9);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar2);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.model.kq kqVar2 = kqVarKq.syt;
                if (kqVar2 == null) {
                    bobVar2.bob(13);
                    kq(kqVar, bobVar2);
                    return;
                }
                if (kq(kqVar2, kqVar)) {
                    return;
                }
                kqVarKq.syt.bob(strFou);
                com.bytedance.sdk.openadsdk.utils.yyl yylVarOq2 = com.bytedance.sdk.openadsdk.utils.yyl.oq();
                if (ibdVar != null && (zfxVar = ibdVar.ubx) != null) {
                    zfxVar.kq(yylVar, yylVarOq, kqVarKq.kq, yylVarOq2);
                }
                Object[] objArr = com.bytedance.sdk.openadsdk.jhe.kq.fou() && i == 1;
                if (objArr != false && kqVarKq.syt.fou() != null && !kqVarKq.syt.fou().isEmpty()) {
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar = kqVarKq.syt.fou().get(0);
                    String strBob = com.bytedance.sdk.openadsdk.utils.wol.bob(i);
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    long jKq = 0;
                    if (ibdVar != null) {
                        try {
                            com.bytedance.sdk.openadsdk.utils.yyl yylVar2 = ibdVar.nn;
                            if (yylVar2.kq > 0) {
                                jKq = yylVarOq2.kq(yylVar2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    long j = jKq;
                    if (umlVar != null) {
                        boolean zYmy = umlVar.ymy();
                        jSONObject3.put("is_new_engine", zYmy ? 1 : 0);
                        jSONObject3.put("webview_cache_size", zYmy ? com.bytedance.sdk.component.adexpress.csi.csi.kq().fou() : com.bytedance.sdk.component.adexpress.csi.csi.kq().bob());
                    }
                    kq(oqVar.rjo(), ibdVar, yylVar, yylVarOq, kqVarKq.kq, yylVarOq2, umlVar, strBob, jSONObject3, true);
                    jSONObject2.put("duration", j);
                    jSONObject2.put("extra_data", jSONObject3);
                    jSONObject2.put("tag", strBob);
                    jSONObject2.put("callback_start", yylVarOq2.kq());
                    kqVarKq.syt.kq(jSONObject2);
                }
                com.bytedance.sdk.openadsdk.core.vvw.bob.fou.kq(kqVarKq.syt);
                kqVar.kq(kqVarKq.syt, bobVar2);
                oq(kqVarKq.syt);
                com.bytedance.sdk.openadsdk.core.csi.kq.kq().kq(kqVarKq.syt);
                Map<String, com.bytedance.sdk.openadsdk.core.model.uml> mapKq = com.bytedance.sdk.openadsdk.core.model.kq.kq(kqVarKq.syt);
                if (mapKq != null) {
                    com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(mapKq);
                }
                if (kqVarKq.syt.fou() == null || kqVarKq.syt.fou().isEmpty() || objArr == true) {
                    return;
                }
                try {
                    kq(oqVar.rjo(), ibdVar, yylVar, yylVarOq, kqVarKq.kq, yylVarOq2, kqVarKq.syt.fou().get(0), com.bytedance.sdk.openadsdk.utils.wol.bob(i));
                } catch (Throwable th) {
                    th = th;
                    com.bytedance.sdk.component.utils.fax.kq("NetApiImpl", "get ad error: ", th);
                    
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0200: INVOKE 
                          (r9v0 ?? I:??[OBJECT, ARRAY])
                          (wrap java.lang.String:0x01fc: INVOKE (r0v4 'th' java.lang.Throwable) VIRTUAL call: java.lang.Throwable.getMessage():java.lang.String A[MD:():java.lang.String (c), WRAPPED] (LINE:152))
                         VIRTUAL call: com.bytedance.sdk.openadsdk.core.model.bob.oq(java.lang.String):void A[MD:(java.lang.String):void (m)] (LINE:152) in method: com.bytedance.sdk.openadsdk.core.uml.kq(com.bytedance.sdk.component.rjo.oq.bob, com.bytedance.sdk.component.rjo.oq, boolean, java.util.Map<java.lang.String, java.lang.Object>, com.bytedance.sdk.openadsdk.utils.yyl, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.bob, com.bytedance.sdk.openadsdk.core.jhe$kq, com.bytedance.sdk.openadsdk.core.model.ibd, int):void, file: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:383)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                        	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r9v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 588
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.uml.kq(com.bytedance.sdk.component.rjo.oq.bob, com.bytedance.sdk.component.rjo.oq, boolean, java.util.Map, com.bytedance.sdk.openadsdk.utils.yyl, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.bob, com.bytedance.sdk.openadsdk.core.jhe$kq, com.bytedance.sdk.openadsdk.core.model.ibd, int):void");
                }

                private void oq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                    List<com.bytedance.sdk.openadsdk.core.model.uml> listFou = kqVar.fou();
                    if (listFou == null || listFou.size() == 0) {
                        return;
                    }
                    for (int i = 0; i < listFou.size(); i++) {
                        com.bytedance.sdk.openadsdk.core.model.uml umlVar = listFou.get(i);
                        if (umlVar != null && umlVar.xp() == null) {
                            kq("", 0, 0, umlVar.qvq(), umlVar);
                            kq("", 0, 0, umlVar.vdk(), umlVar);
                            List<com.bytedance.sdk.openadsdk.core.model.wcx> listKiq = umlVar.kiq();
                            if (listKiq != null && listKiq.size() > 0) {
                                for (int i2 = 0; i2 < listKiq.size(); i2++) {
                                    kq(umlVar, listKiq.get(i2));
                                }
                            }
                            if (umlVar.job() != null) {
                                kq(umlVar.job().nn(), umlVar.job().bob(), umlVar.job().oq(), (com.bytedance.sdk.openadsdk.core.model.wcx) null, umlVar);
                            }
                        }
                    }
                }

                @DungeonFlag
                private JSONObject oq(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP, System.currentTimeMillis());
                        jSONObject3.put("ad_sdk_version", BuildConfig.VERSION_NAME);
                        JSONObject jSONObject4 = new JSONObject(str);
                        jSONObject4.put("gaid", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
                        jSONObject3.put("extra", jSONObject4.toString());
                        jSONObject3.put("filter_words", kq(list));
                        jSONObject3.put("dislike_source", str3);
                        if (jSONObject != null && !TextUtils.isEmpty(str2)) {
                            jSONObject3.put("creative_info", com.bytedance.sdk.component.utils.kq.kq(jSONObject).toString());
                            jSONObject3.put("feedback_type", 1);
                            jSONObject3.put("user_description", str2);
                        }
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject3);
                        jSONObject2.put("actions", jSONArray);
                    } catch (Exception unused) {
                    }
                    return jSONObject2;
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0081 A[Catch: JSONException -> 0x00b1, TryCatch #0 {JSONException -> 0x00b1, blocks: (B:3:0x0005, B:9:0x0047, B:11:0x0081, B:23:0x00a3, B:8:0x0030, B:5:0x002a), top: B:26:0x0005, inners: #1 }] */
                /* JADX WARN: Code duplicated, block: B:13:0x0093  */
                /* JADX WARN: Code duplicated, block: B:15:0x0096  */
                /* JADX WARN: Code duplicated, block: B:17:0x0099 A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:18:0x009b  */
                /* JADX WARN: Code duplicated, block: B:19:0x009c  */
                /* JADX WARN: Code duplicated, block: B:20:0x009e  */
                /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
                /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
                @DungeonFlag
                private JSONObject oq() {
                    int i;
                    int rotation;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("appid", dgq.oq().fou());
                        jSONObject.put("name", dgq.oq().syt());
                        rhi(jSONObject);
                        Context contextKq = sns.kq();
                        String packageResourcePath = "";
                        if (contextKq != null) {
                            try {
                                packageResourcePath = contextKq.getPackageResourcePath();
                            } catch (Throwable th) {
                                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", "failed to get the application installation package path. error: " + th.getMessage());
                            }
                            jSONObject.put("package_install_path", packageResourcePath);
                            i = 0;
                            jSONObject.put("is_paid_app", false);
                            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.bob.rjo());
                            jSONObject.put("app_running_time", (System.currentTimeMillis() - suf.kq()) / 1000);
                            jSONObject.put("fmwname", DeviceUtils.nn());
                            jSONObject.put("is_init", suf.csi() ? 1 : 0);
                            if (contextKq != null) {
                                rotation = ((WindowManager) contextKq.getSystemService("window")).getDefaultDisplay().getRotation();
                                if (rotation != 0) {
                                    i = 1;
                                } else if (rotation != 1) {
                                    i = 3;
                                } else if (rotation != 2) {
                                    i = 2;
                                } else if (rotation != 3) {
                                    i = 4;
                                }
                                jSONObject.put("orientation_support", new JSONArray().put(i));
                            }
                        } else {
                            jSONObject.put("package_install_path", packageResourcePath);
                            i = 0;
                            jSONObject.put("is_paid_app", false);
                            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.bob.rjo());
                            jSONObject.put("app_running_time", (System.currentTimeMillis() - suf.kq()) / 1000);
                            jSONObject.put("fmwname", DeviceUtils.nn());
                            jSONObject.put("is_init", suf.csi() ? 1 : 0);
                            if (contextKq != null) {
                                rotation = ((WindowManager) contextKq.getSystemService("window")).getDefaultDisplay().getRotation();
                                if (rotation != 0) {
                                    i = 1;
                                } else if (rotation != 1) {
                                    i = 3;
                                } else if (rotation != 2) {
                                    i = 2;
                                } else if (rotation != 3) {
                                    i = 4;
                                }
                                jSONObject.put("orientation_support", new JSONArray().put(i));
                            }
                        }
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }

                private static String oq(AdSlot adSlot) {
                    String strWki = dgq.oq().wki();
                    if (adSlot == null) {
                        return TextUtils.isEmpty(strWki) ? "" : strWki;
                    }
                    String userData = adSlot.getUserData();
                    if (TextUtils.isEmpty(strWki)) {
                        return userData;
                    }
                    if (TextUtils.isEmpty(userData)) {
                        return strWki;
                    }
                    HashSet hashSet = new HashSet();
                    try {
                        JSONArray jSONArray = new JSONArray(userData);
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            if (jSONObject != null) {
                                hashSet.add(jSONObject.optString("name", null));
                            }
                        }
                        try {
                            JSONArray jSONArray2 = new JSONArray(strWki);
                            int length2 = jSONArray2.length();
                            for (int i2 = 0; i2 < length2; i2++) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                                if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                                    jSONArray.put(jSONObject2);
                                }
                            }
                            return jSONArray.toString();
                        } catch (Throwable unused) {
                            return userData;
                        }
                    } catch (Throwable unused2) {
                        return strWki;
                    }
                }

                private boolean kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, jhe.kq kqVar2) {
                    if (kqVar == null) {
                        kqVar2.kq(40053, syt.kq(40053));
                        return true;
                    }
                    List<com.bytedance.sdk.openadsdk.core.model.uml> listFou = kqVar.fou();
                    if (listFou.isEmpty()) {
                        return false;
                    }
                    for (final com.bytedance.sdk.openadsdk.core.model.uml umlVar : listFou) {
                        if (TextUtils.isEmpty(umlVar.bvt().oq()) || TextUtils.isEmpty(umlVar.bvt().bob())) {
                            kqVar2.kq(40053, syt.kq(40053));
                            com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), umlVar, com.bytedance.sdk.openadsdk.utils.wol.kq(umlVar), "material_error", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.13
                                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                                public JSONObject kq() {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("ad_label", umlVar.bvt().rhi());
                                        return jSONObject;
                                    } catch (Throwable unused) {
                                        return null;
                                    }
                                }
                            });
                            return true;
                        }
                    }
                    return false;
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public com.bytedance.sdk.openadsdk.fou.csi oq(JSONObject jSONObject) {
                    int i;
                    boolean z2;
                    boolean z3;
                    String strOq = "error unknown";
                    System.currentTimeMillis();
                    if (!com.bytedance.sdk.openadsdk.core.settings.rjo.kq() || !sns.fou().ysx() || jSONObject == null || jSONObject.length() <= 0) {
                        return null;
                    }
                    com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                    boolean z4 = false;
                    int iKq = 0;
                    try {
                        JSONObject jSONObjectKq = kq(PangleEncryptConstant.CryptDataScene.STATS_LOG, jSONObject);
                        fouVarOq.kq(jSONObjectKq.toString(), sns.fou().wcx());
                        fouVarOq.oq(com.bytedance.sdk.openadsdk.utils.wol.fou("/api/ad/union/sdk/stats/batch/"));
                        kq(fouVarOq, jSONObjectKq);
                        fouVarOq.oq("User-Agent", com.bytedance.sdk.openadsdk.utils.wol.fou());
                        if (com.bytedance.sdk.openadsdk.core.settings.ubx.bob().pw()) {
                            fouVarOq.oq("_disable_retry", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                        }
                        com.bytedance.sdk.component.rjo.oq oqVarKq = fouVarOq.kq();
                        try {
                            if (oqVarKq == null) {
                                return new com.bytedance.sdk.openadsdk.fou.csi(false, 0, "error unknown", false);
                            }
                            if (!oqVarKq.rhi() || TextUtils.isEmpty(oqVarKq.fou())) {
                                z3 = false;
                                z2 = false;
                            } else {
                                JSONObject jSONObject2 = new JSONObject(oqVarKq.fou());
                                int iOptInt = jSONObject2.optInt("code", -1);
                                strOq = jSONObject2.optString("data", "");
                                z2 = true;
                                z3 = iOptInt == 20000;
                                if (iOptInt != 60005) {
                                    z2 = false;
                                }
                            }
                            try {
                                iKq = oqVarKq.kq();
                                if (!oqVarKq.rhi()) {
                                    strOq = oqVarKq.oq();
                                    com.bytedance.sdk.openadsdk.utils.jhe.kq(fouVarOq.fou());
                                }
                            } catch (Throwable unused) {
                                i = iKq;
                                z4 = z3;
                                z3 = z4;
                                iKq = i;
                            }
                            return new com.bytedance.sdk.openadsdk.fou.csi(z3, iKq, strOq, z2);
                        } catch (Throwable unused2) {
                            i = 0;
                            z2 = false;
                        }
                    } catch (Throwable unused3) {
                        return new com.bytedance.sdk.openadsdk.fou.csi(false, 0, "error unknown", false);
                    }
                }

                private void kq(String str, int i, int i2, com.bytedance.sdk.openadsdk.core.model.wcx wcxVar, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
                    if (!TextUtils.isEmpty(str)) {
                        com.bytedance.sdk.openadsdk.nn.fou.kq(str).kq(i).oq(i2).csi(bss.csi(sns.kq())).fou(bss.bob(sns.kq())).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, str, null), 4);
                    } else {
                        if (wcxVar == null) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVar).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, wcxVar.kq(), null), 4);
                    }
                }

                private void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, com.bytedance.sdk.openadsdk.core.model.wcx wcxVar) {
                    if (wcxVar == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.nn.fou.kq(wcxVar).bob(1).kq(new com.bytedance.sdk.openadsdk.nn.oq(umlVar, wcxVar.kq(), new com.bytedance.sdk.component.csi.mxq() { // from class: com.bytedance.sdk.openadsdk.core.uml.14
                        @Override // com.bytedance.sdk.component.csi.mxq
                        public void kq(int i, String str, @Nullable Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.csi.mxq
                        public void kq(com.bytedance.sdk.component.csi.ubx ubxVar) {
                        }
                    }), 4);
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0025  */
                private void kq(com.bytedance.sdk.component.oq.kq.nn nnVar, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, com.bytedance.sdk.openadsdk.utils.yyl yylVar, com.bytedance.sdk.openadsdk.utils.yyl yylVar2, int i, com.bytedance.sdk.openadsdk.utils.yyl yylVar3, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str) {
                    if (sns.fou().ui()) {
                        JSONObject jSONObject = new JSONObject();
                        long jKq = 0;
                        if (ibdVar != null) {
                            try {
                                com.bytedance.sdk.openadsdk.utils.yyl yylVar4 = ibdVar.nn;
                                if (yylVar4.kq > 0) {
                                    jKq = yylVar3.kq(yylVar4);
                                }
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        long j = jKq;
                        kq(nnVar, ibdVar, yylVar, yylVar2, i, yylVar3, umlVar, str, jSONObject, false);
                        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str, "load_ad_time", j, jSONObject);
                    }
                }

                private static void kq(com.bytedance.sdk.component.oq.kq.nn nnVar, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar, com.bytedance.sdk.openadsdk.utils.yyl yylVar, com.bytedance.sdk.openadsdk.utils.yyl yylVar2, int i, com.bytedance.sdk.openadsdk.utils.yyl yylVar3, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, JSONObject jSONObject, boolean z2) throws JSONException {
                    if (ibdVar != null) {
                        com.bytedance.sdk.openadsdk.utils.yyl yylVar4 = ibdVar.nn;
                        if (yylVar4.kq > 0) {
                            jSONObject.put("client_start_time", yylVar.kq(yylVar4));
                        }
                    }
                    jSONObject.put("network_time", yylVar2.kq(yylVar));
                    jSONObject.put("sever_time", i);
                    jSONObject.put("client_end_time", yylVar3.kq(yylVar2));
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", umlVar.fgm() ? 1 : 0);
                    }
                    if (umlVar != null) {
                        jSONObject.put("render_control_type", umlVar.fm());
                    }
                    jSONObject.put("webview_cache_size", com.bytedance.sdk.component.adexpress.csi.csi.kq().bob());
                    jSONObject.put("sync_barrier_open", z2 ? 1 : 0);
                    long j = nnVar.oq;
                    if (j > 0) {
                        jSONObject.put("enqueue_2_run_ts", nnVar.bob - j);
                        jSONObject.put("run_2_connect_end_ts", nnVar.csi - nnVar.oq);
                        jSONObject.put("connect_end_2_response_end_ts", nnVar.rhi - nnVar.csi);
                        jSONObject.put("response_end_2_callback_end_ts", SystemClock.elapsedRealtime() - nnVar.rhi);
                    }
                }

                public static JSONArray oq(String str) {
                    try {
                        Set<String> setOq = com.bytedance.sdk.component.adexpress.kq.oq.oq.oq(str);
                        if (setOq != null && setOq.size() != 0) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> it = setOq.iterator();
                            while (it.hasNext()) {
                                com.bytedance.sdk.component.adexpress.kq.bob.oq oqVarKq = com.bytedance.sdk.component.adexpress.kq.oq.oq.kq(it.next());
                                if (oqVarKq != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("id", oqVarKq.oq());
                                    jSONObject.put("md5", oqVarKq.bob());
                                    jSONArray.put(jSONObject);
                                }
                            }
                            return jSONArray;
                        }
                        return null;
                    } catch (Exception e) {
                        com.bytedance.sdk.component.utils.fax.kq("NetApiImpl", "getParentTplIds: ", e);
                        return null;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                @WorkerThread
                @DungeonFlag
                public com.bytedance.sdk.openadsdk.fou.csi kq(JSONObject jSONObject, String str, boolean z2) {
                    Object obj;
                    try {
                        System.currentTimeMillis();
                        byte[] bArr = null;
                        if (!com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
                            return null;
                        }
                        com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                        fouVarOq.oq(str);
                        if (com.bytedance.sdk.openadsdk.core.settings.ubx.bob().vho()) {
                            fouVarOq.oq("_disable_retry", AppEventsConstants.EVENT_PARAM_VALUE_YES);
                        }
                        boolean z3 = true;
                        if (z2) {
                            Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(csi(jSONObject.toString()));
                            if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                                bArr = (byte[]) obj;
                                ou.oq(true);
                            } else {
                                int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                                ou.oq(false);
                                ou.kq(1, PangleEncryptConstant.CryptDataScene.APP_LOG, iIntValue);
                            }
                            if (bArr != null) {
                                fouVarOq.oq("Content-Encoding", "union_sdk_encode");
                                fouVarOq.oq("x-pgli18n", "4");
                                fouVarOq.kq("application/octet-stream;tt-data=a", bArr);
                            }
                        }
                        if (bArr == null) {
                            try {
                                JSONObject jSONObjectKq = com.bytedance.sdk.component.utils.kq.kq(jSONObject);
                                if (!bob(jSONObjectKq)) {
                                    jSONObjectKq = jSONObject;
                                }
                                kq(fou(jSONObjectKq), fouVarOq);
                                fouVarOq.kq(jSONObjectKq.toString(), sns.fou().wcx());
                            } catch (OutOfMemoryError e) {
                                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e.toString());
                                return new com.bytedance.sdk.openadsdk.fou.csi(false, -2, "encrypt_error", false);
                            }
                        }
                        com.bytedance.sdk.component.rjo.oq oqVarKq = fouVarOq.kq();
                        boolean zCsi = (oqVarKq == null || !oqVarKq.rhi() || TextUtils.isEmpty(oqVarKq.fou())) ? false : csi(new JSONObject(oqVarKq.fou()));
                        String strOq = "error unknown";
                        int iKq = oqVarKq != null ? oqVarKq.kq() : 0;
                        if (!zCsi && iKq == 200) {
                            strOq = "server say not success";
                        } else {
                            if (oqVarKq != null && oqVarKq.oq() != null) {
                                strOq = oqVarKq.oq();
                            }
                            z3 = false;
                        }
                        if (oqVarKq == null) {
                            com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("applog", str, -1, "response is null");
                        } else if (!oqVarKq.rhi()) {
                            com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("applog", str, iKq, oqVarKq.oq());
                        }
                        kq(jSONObject, z2);
                        return new com.bytedance.sdk.openadsdk.fou.csi(zCsi, iKq, strOq, z3);
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.kq("NetApiImpl", "uploadEvent error", th);
                        return new com.bytedance.sdk.openadsdk.fou.csi(false, 509, "service_busy", false);
                    }
                }

                private void kq(Map<String, String> map, com.bytedance.sdk.component.rjo.oq.fou fouVar) {
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            try {
                                fouVar.oq(entry.getKey(), entry.getValue());
                            } catch (Exception e) {
                                com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", "ADD header exceptopn", e.getMessage());
                            }
                        }
                    }
                    try {
                        fouVar.oq("User-Agent", com.bytedance.sdk.openadsdk.utils.wol.fou());
                    } catch (Exception e2) {
                        com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", "ADD header exceptopn", e2.getMessage());
                    }
                }

                private void kq(JSONObject jSONObject, boolean z2) {
                    Object obj;
                    if (dgq.oq().wcx()) {
                        try {
                            jSONObject.getJSONObject("header").put("aid", "4562");
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", "reportETEvent error", e.getMessage());
                        }
                        com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                        fouVarOq.oq(com.bytedance.sdk.openadsdk.utils.wol.mq());
                        byte[] bArr = null;
                        if (z2) {
                            Pair<Integer, byte[]> pairEncryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(csi(jSONObject.toString()));
                            if (pairEncryptType4WithoutBase64 != null && (obj = pairEncryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                                bArr = (byte[]) obj;
                                ou.oq(true);
                            } else {
                                int iIntValue = pairEncryptType4WithoutBase64 != null ? ((Integer) pairEncryptType4WithoutBase64.first).intValue() : 0;
                                ou.oq(false);
                                ou.kq(1, PangleEncryptConstant.CryptDataScene.APP_LOG, iIntValue);
                            }
                            if (bArr != null) {
                                fouVarOq.oq("Content-Encoding", "union_sdk_encode");
                                fouVarOq.oq("x-pgli18n", "4");
                                fouVarOq.kq("application/octet-stream;tt-data=a", bArr);
                            }
                        }
                        if (bArr == null) {
                            JSONObject jSONObjectKq = com.bytedance.sdk.component.utils.kq.kq(jSONObject);
                            if (bob(jSONObjectKq)) {
                                jSONObject = jSONObjectKq;
                            }
                            kq(fou(jSONObject), fouVarOq);
                            fouVarOq.kq(jSONObject.toString(), sns.fou().wcx());
                        }
                        fouVarOq.kq(7);
                        fouVarOq.kq("et_applog");
                        fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.15
                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                                if (oqVar == null || !oqVar.rhi()) {
                                    return;
                                }
                                oqVar.fou();
                            }

                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                                iOException.getMessage();
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public void kq(@NonNull String str, List<FilterWord> list, JSONObject jSONObject, String str2, String str3) {
                    JSONObject jSONObjectOq;
                    if (com.bytedance.sdk.openadsdk.core.settings.rjo.kq() && (jSONObjectOq = oq(str, list, jSONObject, str2, str3)) != null) {
                        com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                        final String strFou = com.bytedance.sdk.openadsdk.utils.wol.fou("/api/ad/union/dislike_event/");
                        JSONObject jSONObjectKq = kq(PangleEncryptConstant.CryptDataScene.DISLIKE, jSONObjectOq);
                        String string = jSONObjectKq != null ? jSONObjectKq.toString() : null;
                        kq(fouVarOq, jSONObjectKq);
                        fouVarOq.oq(strFou);
                        fouVarOq.fou(string);
                        fouVarOq.kq(7);
                        fouVarOq.kq("dislike");
                        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.2
                            @Override // com.bytedance.sdk.openadsdk.wcx.fou
                            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                kqVar.oq("dislike");
                                return kqVar;
                            }
                        });
                        fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.3
                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                                if (oqVar == null) {
                                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("dislike", strFou, -1, "response is null");
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.3.3
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar.oq("dislike");
                                            return kqVar;
                                        }
                                    });
                                } else if (oqVar.rhi()) {
                                    com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.3.1
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar.oq("dislike");
                                            return kqVar;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.3.2
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar.oq("dislike");
                                            return kqVar;
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("dislike", strFou, oqVar.kq(), oqVar.oq());
                                }
                            }

                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                                com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("dislike", strFou, -1, iOException != null ? iOException.getMessage() : "null");
                                if (bobVar != null) {
                                    com.bytedance.sdk.openadsdk.utils.jhe.kq(bobVar.fou());
                                }
                                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.3.4
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar.oq("dislike");
                                        return kqVar;
                                    }
                                });
                            }
                        });
                        try {
                            String strOptString = new JSONObject(str).optString("cid", "");
                            if (TextUtils.isEmpty(strOptString)) {
                                return;
                            }
                            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("dislike", strOptString, (String) null, (String) null);
                        } catch (JSONException e) {
                            com.bytedance.sdk.component.utils.fax.bob(e.getMessage(), new Object[0]);
                        }
                    }
                }

                public static JSONObject kq(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
                    JSONObject jSONObjectEncryptType4 = PangleEncryptManager.encryptType4(jSONObject, new nb(cryptDataScene));
                    ou.kq(jSONObjectEncryptType4);
                    return jSONObjectEncryptType4;
                }

                private JSONArray kq(List<FilterWord> list) {
                    if (list == null || list.isEmpty()) {
                        return null;
                    }
                    JSONArray jSONArray = new JSONArray();
                    Iterator<FilterWord> it = list.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next().getId());
                    }
                    return jSONArray;
                }

                private void kq(jhe.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                    kqVar.kq(-1, syt.kq(-1));
                    bobVar.kq(-1);
                    com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public void kq(jhe.oq oqVar) {
                    oqVar.kq(-1, syt.kq(-1));
                }

                public static JSONObject kq(AdSlot adSlot) {
                    ibd ibdVar;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("personalized_ad", sns.fou().pms());
                        jSONObject.put("lmt", DeviceUtils.bob());
                        jSONObject.put("gdpr", dgq.oq().nn());
                        jSONObject.put("pa_consent", dgq.oq().ubx());
                        jSONObject.put("is_gdpr_user", sns.fou().oxe());
                        if (adSlot != null && ibd.kq.containsKey(Integer.valueOf(adSlot.getCodeId())) && (ibdVar = ibd.kq.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                            jSONObject.put("lastadomain", ibdVar.oq());
                            jSONObject.put("lastbundle", ibdVar.bob());
                            jSONObject.put("lastclick", ibdVar.fou());
                            jSONObject.put("lastskip", ibdVar.csi());
                        }
                        kq(jSONObject, "data", oq(adSlot));
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }

                private static void kq(JSONObject jSONObject, String str, String str2) throws JSONException {
                    if (TextUtils.isEmpty(str2)) {
                        return;
                    }
                    jSONObject.put(str, str2);
                }

                private JSONObject kq(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.model.ibd ibdVar) {
                    Object obj;
                    Object obj2;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("id", adSlot.getCodeId());
                        jSONObject.put("adtype", i);
                        if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                            JSONObject jSONObject2 = new JSONObject();
                            if (!TextUtils.isEmpty(adSlot.getAdId())) {
                                jSONObject2.put("ad_id", adSlot.getAdId());
                            }
                            if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                                jSONObject2.put("creative_id", adSlot.getCreativeId());
                            }
                            if (adSlot.getExt() != null) {
                                jSONObject2.put("ext", adSlot.getExt());
                            }
                            jSONObject.put("preview_ads", jSONObject2);
                        }
                        if (ibdVar != null) {
                            jSONObject.put("render_method", ibdVar.dgq);
                            int i2 = ibdVar.dgq;
                            if (i2 == 1) {
                                kq(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                            } else if (i2 == 2) {
                                kq(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                            }
                        } else {
                            jSONObject.put("render_method", 1);
                            kq(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                        }
                        jSONObject.put("ptpl_ids", oq(adSlot.getCodeId()));
                        jSONObject.put("ugen_ptpl_ids", bob(adSlot.getCodeId()));
                        jSONObject.put("ptpl_ids_v3", bob(adSlot.getCodeId() + "_v3"));
                        jSONObject.put("pos", AdSlot.getPosition(i));
                        jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
                        if (i == 1 || i == 5) {
                            jSONObject.put("is_origin_ad", true);
                        }
                        if (ibdVar != null && (obj2 = ibdVar.rjo) != null) {
                            jSONObject.put("session_params", obj2);
                        }
                        if (ibdVar != null && (obj = ibdVar.syt) != null) {
                            jSONObject.put("common_params", obj);
                        }
                        int adCount = adSlot.getAdCount();
                        if (adCount <= 0) {
                            adCount = 1;
                        }
                        if (adCount > 3) {
                            adCount = 3;
                        }
                        if (i == 7 || i == 8) {
                            adCount = 1;
                        }
                        if (ibdVar != null && ibdVar.csi != null) {
                            adCount = adSlot.getAdCount();
                        }
                        jSONObject.put("ad_count", adCount);
                        if (i == 1) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                            jSONObject3.put("rotate_time", adSlot.getRotateTime());
                            jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                            jSONObject3.put("type", adSlot.getBannerType());
                            jSONObject.put("banner", jSONObject3);
                        }
                    } catch (Exception unused) {
                    }
                    return jSONObject;
                }

                private void kq(JSONObject jSONObject, String str, int i, int i2) {
                    if (i <= 0 || i2 <= 0) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    try {
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, i);
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, i2);
                        jSONArray.put(jSONObject2);
                        jSONObject.put(str, jSONArray);
                    } catch (Exception unused) {
                    }
                }

                private void kq(JSONObject jSONObject, String str, float f, float f2) {
                    if (f < 0.0f || f2 < 0.0f) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONArray jSONArray = new JSONArray();
                    try {
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, (int) f);
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, (int) f2);
                        jSONArray.put(jSONObject2);
                        jSONObject.put(str, jSONArray);
                    } catch (Exception unused) {
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public void kq(JSONObject jSONObject, final jhe.oq oqVar) {
                    if (!com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
                        if (oqVar != null) {
                            oqVar.kq(1000, "Ad request is temporarily paused, Please contact your AM");
                        }
                    } else {
                        if (jSONObject == null || oqVar == null) {
                            return;
                        }
                        JSONObject jSONObjectKq = kq(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
                        com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                        try {
                            fouVarOq.oq(com.bytedance.sdk.openadsdk.dgq.fou.kq(fouVarOq, com.bytedance.sdk.openadsdk.utils.wol.fou("/api/ad/union/sdk/reward_video/reward/")));
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e.getMessage());
                        }
                        kq(fouVarOq, jSONObjectKq);
                        fouVarOq.fou(jSONObjectKq != null ? jSONObjectKq.toString() : "");
                        fouVarOq.kq(10);
                        fouVarOq.kq("reward");
                        com.bytedance.sdk.openadsdk.wcx.bob.kq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.4
                            @Override // com.bytedance.sdk.openadsdk.wcx.fou
                            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                kqVar.oq("reward");
                                return kqVar;
                            }
                        });
                        fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.5
                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar2) {
                                if (oqVar2 == null) {
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.5.3
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar.oq("reward");
                                            return kqVar;
                                        }
                                    });
                                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("reward", bobVar.fou(), -1, "response is null");
                                    uml.this.kq(oqVar);
                                    return;
                                }
                                if (!oqVar2.rhi() || TextUtils.isEmpty(oqVar2.fou())) {
                                    String strKq = syt.kq(-2);
                                    int iKq = oqVar2.kq();
                                    if (!oqVar2.rhi() && !TextUtils.isEmpty(oqVar2.oq())) {
                                        strKq = oqVar2.oq();
                                    }
                                    oqVar.kq(iKq, strKq);
                                    com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.5.2
                                        @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                        public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                            com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                            kqVar.oq("reward");
                                            return kqVar;
                                        }
                                    });
                                    if (oqVar2.rhi()) {
                                        return;
                                    }
                                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("reward", bobVar.fou(), iKq, strKq);
                                    return;
                                }
                                try {
                                    JSONObject jSONObject2 = new JSONObject(oqVar2.fou());
                                    String strKq2 = uml.kq(jSONObject2.optInt("cypher", -1), jSONObject2.optString("message"));
                                    if (!TextUtils.isEmpty(strKq2)) {
                                        try {
                                            jSONObject2 = new JSONObject(strKq2);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    oq oqVarKq = oq.kq(jSONObject2);
                                    int i = oqVarKq.kq;
                                    if (i != 20000) {
                                        oqVar.kq(i, syt.kq(i));
                                    } else if (oqVarKq.bob == null) {
                                        uml.this.kq(oqVar);
                                    } else {
                                        oqVar.kq(oqVarKq);
                                        com.bytedance.sdk.openadsdk.wcx.bob.oq(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.5.1
                                            @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                            public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                                kqVar.oq("reward");
                                                return kqVar;
                                            }
                                        });
                                    }
                                } catch (JSONException e2) {
                                    com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", e2.getMessage());
                                    uml.this.kq(oqVar);
                                }
                            }

                            @Override // com.bytedance.sdk.component.rjo.kq.kq
                            public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                                String message;
                                if (iOException != null) {
                                    message = iOException.getMessage();
                                } else {
                                    message = "";
                                }
                                oqVar.kq(-2, message);
                                if (bobVar != null) {
                                    String strFou = bobVar.fou();
                                    com.bytedance.sdk.openadsdk.utils.jhe.kq(strFou);
                                    com.bytedance.sdk.openadsdk.mxq.kq.csi.kq("reward", strFou, -1, message);
                                }
                                com.bytedance.sdk.openadsdk.wcx.bob.bob(new com.bytedance.sdk.openadsdk.wcx.fou() { // from class: com.bytedance.sdk.openadsdk.core.uml.5.4
                                    @Override // com.bytedance.sdk.openadsdk.wcx.fou
                                    public com.bytedance.sdk.openadsdk.wcx.oq.kq kq() {
                                        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                        kqVar.oq("reward");
                                        return kqVar;
                                    }
                                });
                            }
                        });
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public JSONObject kq(JSONObject jSONObject) {
                    if (jSONObject == null) {
                        return jSONObject;
                    }
                    try {
                        int iOptInt = jSONObject.optInt("cypher", -1);
                        String strOptString = jSONObject.optString("message");
                        String strOptString2 = jSONObject.optString("auction_price", "");
                        String strKq = kq(iOptInt, strOptString);
                        if (TextUtils.isEmpty(strKq)) {
                            return jSONObject;
                        }
                        JSONObject jSONObject2 = new JSONObject(strKq);
                        try {
                            jSONObject2.put("auction_price", strOptString2);
                        } catch (Throwable unused) {
                        }
                        return jSONObject2;
                    } catch (Throwable unused2) {
                        return jSONObject;
                    }
                }

                @Nullable
                public static String kq(int i, String str) {
                    Object obj;
                    if (i == 3) {
                        return com.bytedance.sdk.component.utils.kq.bob(str);
                    }
                    if (i == 4) {
                        Pair<Integer, String> pairDecryptType4 = PangleEncryptManager.decryptType4(str);
                        if (pairDecryptType4 != null && (obj = pairDecryptType4.second) != null) {
                            String str2 = (String) obj;
                            ou.kq(true);
                            return str2;
                        }
                        ou.kq(false);
                        ou.kq(2, PangleEncryptConstant.CryptDataScene.GET_ADS, pairDecryptType4 != null ? ((Integer) pairDecryptType4.first).intValue() : 0);
                    }
                    return null;
                }

                private void kq(com.bytedance.sdk.component.rjo.oq.fou fouVar, JSONObject jSONObject) {
                    try {
                        if (bob(jSONObject) && jSONObject.optInt("cypher") == 4) {
                            fouVar.oq("x-pgli18n", "4");
                            fouVar.oq("Content-Type", "application/json; charset=utf-8");
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public com.bytedance.sdk.component.adexpress.kq.bob.kq kq() {
                    com.bytedance.sdk.component.adexpress.kq.bob.kq kqVarKq = null;
                    if (!com.bytedance.sdk.openadsdk.core.settings.rjo.kq()) {
                        return null;
                    }
                    long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tpl_fetch_model", "date", 0L);
                    String strLs = sns.fou().ls();
                    String strOq = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tpl_fetch_model", "last_url", "");
                    if (jCurrentTimeMillis <= sns.fou().nz() && jCurrentTimeMillis >= 0 && TextUtils.equals(strLs, strOq)) {
                        String strOq2 = com.bytedance.sdk.openadsdk.multipro.fou.fou.oq("tpl_fetch_model", DeviceRequestsHelper.DEVICE_INFO_MODEL, "");
                        try {
                            if (!TextUtils.isEmpty(strOq2)) {
                                return com.bytedance.sdk.component.adexpress.kq.bob.kq.csi(strOq2);
                            }
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
                        String strKq = com.bytedance.sdk.openadsdk.dgq.fou.kq(oqVarBob, strLs);
                        oqVarBob.oq(strKq);
                        com.bytedance.sdk.component.rjo.oq oqVarKq = oqVarBob.kq();
                        if (oqVarKq == null || !oqVarKq.rhi()) {
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject(oqVarKq.fou());
                        jSONObject.put("template_fetch_url", strKq);
                        kqVarKq = com.bytedance.sdk.component.adexpress.kq.bob.kq.kq(jSONObject);
                        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tpl_fetch_model", "date", Long.valueOf(System.currentTimeMillis() / 1000));
                        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tpl_fetch_model", DeviceRequestsHelper.DEVICE_INFO_MODEL, jSONObject.toString());
                        com.bytedance.sdk.openadsdk.multipro.fou.fou.kq("tpl_fetch_model", "last_url", strLs);
                        return kqVarKq;
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.fax.bob("NetApiImpl", th.getMessage());
                        return kqVarKq;
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public void kq(String str) {
                    com.bytedance.sdk.component.rjo.oq.oq oqVarBob = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().bob();
                    oqVarBob.oq(str);
                    oqVarBob.kq("upload_bidding");
                    oqVarBob.kq(7);
                    oqVarBob.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.6
                        @Override // com.bytedance.sdk.component.rjo.kq.kq
                        public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                        }

                        @Override // com.bytedance.sdk.component.rjo.kq.kq
                        public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                            oqVar.fou();
                        }
                    });
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe
                public void kq(JSONObject jSONObject, String str) {
                    com.bytedance.sdk.component.rjo.oq.fou fouVarOq = com.bytedance.sdk.openadsdk.gm.oq.oq().bob().oq();
                    fouVarOq.oq(str);
                    Pair<String, String> pairGenerateRequestHeader = ApmHelper.generateRequestHeader();
                    fouVarOq.oq("cypher", (String) pairGenerateRequestHeader.first);
                    fouVarOq.oq("transfer-param", (String) pairGenerateRequestHeader.second);
                    fouVarOq.oq("x-pangle-target-idc", sns.fou().oz());
                    fouVarOq.kq(jSONObject);
                    fouVarOq.kq(5);
                    fouVarOq.kq("apm_pv");
                    fouVarOq.kq(new com.bytedance.sdk.component.rjo.kq.kq() { // from class: com.bytedance.sdk.openadsdk.core.uml.7
                        @Override // com.bytedance.sdk.component.rjo.kq.kq
                        public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, IOException iOException) {
                        }

                        @Override // com.bytedance.sdk.component.rjo.kq.kq
                        public void kq(com.bytedance.sdk.component.rjo.oq.bob bobVar, com.bytedance.sdk.component.rjo.oq oqVar) {
                            oqVar.fou();
                        }
                    });
                }
            }
