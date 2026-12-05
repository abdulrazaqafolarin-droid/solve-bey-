package com.bytedance.sdk.openadsdk.fou.csi.kq;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bykv.vk.openvk.kq.kq.kq.bob.bob;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.model.fgm;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.fou.csi.oq.csi;
import com.bytedance.sdk.openadsdk.fou.csi.oq.fou;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.csi.oq.oq;
import com.bytedance.sdk.openadsdk.fou.csi.oq.rhi;
import com.bytedance.sdk.openadsdk.fou.csi.oq.suf;
import com.bytedance.sdk.openadsdk.fou.csi.oq.syt;
import com.bytedance.sdk.openadsdk.fou.csi.oq.wki;
import com.bytedance.sdk.openadsdk.fou.rjo;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.gamingservices.cloudgaming.internal.SDKAnalyticsEvents;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static final Map<com.bykv.vk.openvk.kq.kq.kq.oq.kq, nze> kq = Collections.synchronizedMap(new WeakHashMap());

    public static void bob(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2) {
        nze nzeVar;
        if (kqVar == null || kqVar2 == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        suf sufVar = new suf(kqVar2.wki());
        sufVar.kq(kqVar2.bob());
        sufVar.oq(jFou);
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(sufVar);
        kqVarKq.kq(kqVar2.ubx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "play_error", jSONObject);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
    }

    public static void csi(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2) {
        nze nzeVar;
        if (kqVar == null || kqVar2 == null || kqVar2.nn() <= 0 || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jFou = kqVar2.fou();
        wki wkiVar = new wki();
        wkiVar.kq(kqVar2.bob());
        wkiVar.oq(jFou);
        wkiVar.kq(kqVar2.nn());
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(wkiVar);
        kqVarKq.kq(kqVar2.ubx());
        kq(kqVarKq, "play_buffer");
    }

    public static void fou(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2) {
        nze nzeVar;
        if (kqVar == null || kqVar2 == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        oq oqVar = new oq();
        oqVar.kq(kqVar2.bob());
        oqVar.oq(jFou);
        oqVar.kq(kqVar2.csi());
        oqVar.oq(kqVar2.rhi());
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(oqVar);
        kqVarKq.kq(kqVar2.ubx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "endcard_skip", jSONObject);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
        kq.remove(kqVar);
    }

    public static com.bytedance.sdk.openadsdk.fou.csi.oq.kq kq(uml umlVar, String str, int i, bob bobVar) {
        return kq(umlVar, str, i, bobVar, null);
    }

    public static void oq(com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("load_video_cancel", kqVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c A[Catch: JSONException -> 0x0012, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x0008, B:8:0x0016, B:10:0x001c, B:11:0x004d, B:13:0x005a, B:15:0x006a, B:16:0x0070, B:18:0x0076, B:19:0x007b), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x005a A[Catch: JSONException -> 0x0012, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x0008, B:8:0x0016, B:10:0x001c, B:11:0x004d, B:13:0x005a, B:15:0x006a, B:16:0x0070, B:18:0x0076, B:19:0x007b), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x006a A[Catch: JSONException -> 0x0012, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x0008, B:8:0x0016, B:10:0x001c, B:11:0x004d, B:13:0x005a, B:15:0x006a, B:16:0x0070, B:18:0x0076, B:19:0x007b), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0076 A[Catch: JSONException -> 0x0012, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x0008, B:8:0x0016, B:10:0x001c, B:11:0x004d, B:13:0x005a, B:15:0x006a, B:16:0x0070, B:18:0x0076, B:19:0x007b), top: B:24:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0016 A[Catch: JSONException -> 0x0012, TryCatch #0 {JSONException -> 0x0012, blocks: (B:4:0x0008, B:8:0x0016, B:10:0x001c, B:11:0x004d, B:13:0x005a, B:15:0x006a, B:16:0x0070, B:18:0x0076, B:19:0x007b), top: B:24:0x0008 }] */
    public static com.bytedance.sdk.openadsdk.fou.csi.oq.kq kq(uml umlVar, String str, int i, bob bobVar, nze.kq kqVar) {
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = null;
        if (i > 0) {
            try {
                jSONObject.put("play_type", String.valueOf(i));
                if (umlVar != null) {
                    oqVarJob = umlVar.job();
                    if (oqVarJob != null) {
                        jSONObject.put("video_resolution", oqVarJob.dgq());
                        jSONObject.put("video_size", Long.valueOf(oqVarJob.csi()));
                        jSONObject.put("video_url", oqVarJob.ubx());
                        jSONObject.put("player_type", bobVar.wcx());
                        jSONObject.put("video_encode_type", bobVar.suf() ? 1 : 0);
                    }
                    jSONObject.put("play_time", bobVar.csi);
                    jSONObject2 = bobVar.kq() ? new JSONObject(bobVar.bob().toString()) : null;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject2.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, str);
                    }
                    jSONObject.put("dp_creative_type", umlVar.ty());
                }
            } catch (JSONException e) {
                fax.kq("TTAD.VideoEventManager", "", e);
            }
        } else if (umlVar != null) {
            oqVarJob = umlVar.job();
            if (oqVarJob != null) {
                jSONObject.put("video_resolution", oqVarJob.dgq());
                jSONObject.put("video_size", Long.valueOf(oqVarJob.csi()));
                jSONObject.put("video_url", oqVarJob.ubx());
                jSONObject.put("player_type", bobVar.wcx());
                jSONObject.put("video_encode_type", bobVar.suf() ? 1 : 0);
            }
            jSONObject.put("play_time", bobVar.csi);
            if (bobVar.kq()) {
            }
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put(SDKAnalyticsEvents.PARAMETER_SESSION_ID, str);
            }
            jSONObject.put("dp_creative_type", umlVar.ty());
        }
        return new com.bytedance.sdk.openadsdk.fou.csi.oq.kq(umlVar, wol.kq(umlVar), jSONObject, jSONObject2);
    }

    public static void oq(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2) {
        nze nzeVar;
        if (kqVar == null || kqVar2 == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        if (jFou <= 0 || jOq <= 0) {
            return;
        }
        csi csiVar = new csi();
        csiVar.kq(kqVar2.bob());
        csiVar.oq(jFou);
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(csiVar);
        kqVarKq.kq(kqVar2.ubx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "feed_continue", jSONObject);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long bob(bob bobVar) {
        if (bobVar == null) {
            return 0L;
        }
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarNb = bobVar.suf() ? bobVar.nb() : bobVar.uml();
        if (oqVarNb != null) {
            return Double.valueOf(oqVarNb.rhi() * 1000.0d).longValue();
        }
        return 0L;
    }

    public static void kq(com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq("load_video_error", kqVar);
    }

    public static void oq(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2, rjo rjoVar) {
        if (kqVar == null || kqVar2 == null) {
            return;
        }
        csi(kqVar, kqVar2);
        nze nzeVar = kq.get(kqVar);
        if (nzeVar == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        rhi rhiVar = new rhi(bobVarFou);
        rhiVar.oq(kqVar2.bob());
        rhiVar.kq(jFou);
        rhiVar.kq(kqVar2.dgq());
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(rhiVar);
        JSONObject jSONObjectFou = kqVarKq.fou();
        kq(kqVar2, umlVarCsi, jSONObjectFou);
        kqVarKq.kq(kqVar2.ubx());
        try {
            jSONObjectFou.put("surface_texture_updated", kqVar2.nze() ? 1 : 0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "feed_over", jSONObject, rjoVar);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
        kq.remove(kqVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String fou(bob bobVar) {
        return new File(bobVar.csi(), bobVar.sns()).getAbsolutePath();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    public static void kq(uml umlVar, com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, bob bobVar) {
        int i;
        int i2;
        if (umlVar == null || kqVar == null || bobVar == null) {
            return;
        }
        String strKq = ebt.kq();
        try {
            if (!bobVar.ou()) {
                if (CacheDirFactory.getICacheDir(umlVar.mku()).kq(bobVar)) {
                    i2 = 1;
                } else {
                    i = 2;
                }
                kq.put(kqVar, new nze(SystemClock.elapsedRealtime(), strKq, i2, bobVar, umlVar));
                com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVar, strKq, i2, bobVar, null);
                kqVarKq.bob().put("is_mute", bobVar.ubx() ? 1 : 0);
                kqVarKq.kq(bobVar.wcx() == -1);
                kq(kqVarKq, "play_start");
            }
            i = 3;
            kqVarKq.bob().put("is_mute", bobVar.ubx() ? 1 : 0);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
        i2 = i;
        kq.put(kqVar, new nze(SystemClock.elapsedRealtime(), strKq, i2, bobVar, umlVar));
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq2 = kq(umlVar, strKq, i2, bobVar, null);
        kqVarKq2.kq(bobVar.wcx() == -1);
        kq(kqVarKq2, "play_start");
    }

    public static void kq(Context context, com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2, rjo rjoVar) {
        nze nzeVar;
        if (context == null || kqVar == null || kqVar2 == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        if (!kqVar2.ubx()) {
            kq(umlVarCsi, bobVarFou, kqVar2);
        }
        syt sytVar = new syt(bobVarFou);
        sytVar.kq(kqVar2.vvw() ? 1 : 0);
        sytVar.oq(CacheDirFactory.getICacheDir(umlVarCsi.mku()).oq(bobVarFou));
        sytVar.kq(SystemClock.elapsedRealtime() - nzeVar.kq());
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(sytVar);
        JSONObject jSONObjectFou = kqVarKq.fou();
        try {
            jSONObjectFou.put("is_received_video_not_playing_info", kqVar2.suf() ? 1 : 0);
            jSONObjectFou.put("new_media_source", com.bykv.vk.openvk.kq.kq.oq.kq.rhi());
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
        kqVarKq.kq(kqVar2.ubx());
        kq(kqVarKq, "feed_play", rjoVar);
    }

    public static void kq(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2) {
        nze nzeVar;
        if (kqVar == null || kqVar2 == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        if (jFou <= 0 || jOq <= 0) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.csi.oq.rjo rjoVar = new com.bytedance.sdk.openadsdk.fou.csi.oq.rjo();
        rjoVar.kq(kqVar2.bob());
        rjoVar.oq(jFou);
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(rjoVar);
        kq(kqVar2, umlVarCsi, kqVarKq.fou());
        kqVarKq.kq(kqVar2.ubx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "feed_pause", jSONObject);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
    }

    private static void kq(nze.kq kqVar, uml umlVar, JSONObject jSONObject) {
        if (umlVar != null) {
            try {
                fgm fgmVarYgi = umlVar.ygi();
                if (fgmVarYgi != null) {
                    jSONObject.put("speed_type", fgmVarYgi.oq());
                    jSONObject.put("speed", fgmVarYgi.kq());
                    jSONObject.put("speed_duration", kqVar.kq());
                }
            } catch (Throwable th) {
                fax.kq("TTAD.VideoEventManager", "", th);
            }
        }
    }

    public static void kq(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, nze.kq kqVar2, rjo rjoVar) {
        if (kqVar == null || kqVar2 == null) {
            return;
        }
        csi(kqVar, kqVar2);
        nze nzeVar = kq.get(kqVar);
        if (nzeVar == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        long jOq = kqVar2.oq();
        long jFou = kqVar2.fou();
        fou fouVar = new fou();
        fouVar.oq(kqVar2.bob());
        fouVar.kq(jFou);
        fouVar.kq(kqVar2.syt());
        fouVar.oq(kqVar2.dgq());
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, kqVar2);
        kqVarKq.kq(fouVar);
        kq(kqVar2, umlVarCsi, kqVarKq.fou());
        kqVarKq.kq(kqVar2.ubx());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jOq);
            jSONObject.put("percent", kqVar2.rjo());
            kq(kqVarKq, "feed_break", jSONObject, rjoVar);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
    }

    public static void kq(com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, boolean z2, String str) {
        nze nzeVar;
        if (kqVar == null || (nzeVar = kq.get(kqVar)) == null) {
            return;
        }
        bob bobVarFou = nzeVar.fou();
        uml umlVarCsi = nzeVar.csi();
        if (bobVarFou == null || umlVarCsi == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVarKq = kq(umlVarCsi, nzeVar.oq(), nzeVar.bob(), bobVarFou, null);
        try {
            kqVarKq.bob().put("is_mute", z2 ? 1 : 0);
            kqVarKq.fou().put("from", str);
        } catch (JSONException e) {
            fax.kq("TTAD.VideoEventManager", "", e);
        }
        kq(kqVarKq, "mute_state_change");
    }

    private static void kq(com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar, String str) {
        kq(kqVar, str, (JSONObject) null, (rjo) null);
    }

    private static void kq(com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar, String str, JSONObject jSONObject) {
        kq(kqVar, str, jSONObject, (rjo) null);
    }

    private static void kq(com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar, String str, rjo rjoVar) {
        kq(kqVar, str, (JSONObject) null, rjoVar);
    }

    private static void kq(final com.bytedance.sdk.openadsdk.fou.csi.oq.kq kqVar, String str, final JSONObject jSONObject, final rjo rjoVar) {
        if (kqVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (kqVar.rhi() && !TextUtils.isEmpty(kqVar.oq())) {
            String strOq = kqVar.oq();
            strOq.hashCode();
            if (strOq.equals("stream") || strOq.equals("embeded_ad")) {
                str = "customer_".concat(String.valueOf(str));
            }
        }
        final String str2 = str;
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), kqVar.kq(), kqVar.oq(), str2, new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.fou.csi.kq.kq.1
            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject bob() {
                rjo rjoVar2;
                try {
                    JSONObject jSONObjectBob = kqVar.bob();
                    if (kqVar.csi() != null) {
                        kqVar.csi().kq(jSONObjectBob);
                    }
                    if (("feed_play".equals(str2) || "feed_over".equals(str2) || "feed_break".equals(str2)) && (rjoVar2 = rjoVar) != null) {
                        rjoVar2.kq(jSONObjectBob);
                    }
                    return jSONObjectBob;
                } catch (Throwable unused) {
                    return null;
                }
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject kq() {
                kqVar.rjo();
                return kqVar.fou();
            }

            @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
            public JSONObject oq() {
                return jSONObject;
            }
        });
    }

    private static void kq(final uml umlVar, final bob bobVar, final nze.kq kqVar) {
        com.bytedance.sdk.openadsdk.mxq.bob.kq();
        com.bytedance.sdk.openadsdk.mxq.bob.kq("pangle_video_play_state", false, new com.bytedance.sdk.openadsdk.mxq.oq() { // from class: com.bytedance.sdk.openadsdk.fou.csi.kq.kq.2
            @Override // com.bytedance.sdk.openadsdk.mxq.oq
            public com.bytedance.sdk.openadsdk.mxq.kq.bob kq() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", kq.bob(bobVar));
                jSONObject.put("player_duration", kqVar.fou());
                jSONObject.put("cache_path_type", CacheDirFactory.getCacheType());
                jSONObject.put("url", bobVar.mxq());
                jSONObject.put("path", kq.fou(bobVar));
                jSONObject.put("player_type", bobVar.wcx());
                com.bytedance.sdk.openadsdk.mxq.kq.fou fouVarKq = com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq("pangle_video_play_state");
                uml umlVar2 = umlVar;
                return fouVarKq.kq(umlVar2 != null ? umlVar2.ain() : 0).oq(jSONObject.toString());
            }
        });
    }
}
