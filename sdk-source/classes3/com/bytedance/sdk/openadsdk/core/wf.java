package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.NativeProtocol;
import com.facebook.internal.ServerProtocol;
import com.facebook.share.internal.ShareConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wf implements com.bytedance.sdk.component.adexpress.csi.oq, com.bytedance.sdk.component.utils.rs.kq, com.bytedance.sdk.openadsdk.ubx.oq {
    private static final Map<String, Boolean> syt;
    private com.bytedance.sdk.openadsdk.core.widget.kq.kq bss;
    private com.bytedance.sdk.openadsdk.ubx.bob dgq;
    private com.bytedance.sdk.openadsdk.core.bob.fou ebt;
    private com.bytedance.sdk.openadsdk.core.dgq.nze fax;
    private HashMap<String, nn> fgm;
    private WeakReference<com.bytedance.sdk.component.dgq.rhi> fou;
    private com.bytedance.sdk.component.adexpress.oq.ubx gm;
    private com.bytedance.sdk.openadsdk.wki.bob ibd;
    private com.bytedance.sdk.openadsdk.ubx.fou jhe;
    protected Map<String, Object> kq;
    private com.bytedance.sdk.openadsdk.core.wki.fou.oq ls;
    private JSONObject mq;
    private com.bytedance.sdk.openadsdk.wki.csi nb;
    private String nn;
    private com.bytedance.sdk.openadsdk.wki.oq nz;
    private int nze;
    private JSONObject ou;
    private bob oxe;
    private kq pfu;
    private String rhi;
    private com.bytedance.sdk.openadsdk.core.widget.csi rjo;
    private com.bytedance.sdk.openadsdk.wki.nn rs;
    private ebt rz;
    private com.bytedance.sdk.openadsdk.core.model.uml sns;
    private String suf;
    private Context syw;
    private boolean tvh;
    private WeakReference<View> ubx;
    private com.bytedance.sdk.openadsdk.wki.kq uml;
    private String vvw;
    private boolean wbn;
    private JSONObject wcx;
    private com.bytedance.sdk.openadsdk.wki.rjo wee;
    private com.bytedance.sdk.openadsdk.fou.fou.csi wf;
    private int wki;
    private com.bytedance.sdk.component.kq.nze xn;
    private String yyl;
    private boolean mxq = true;
    private boolean ha = true;
    private boolean zfx = false;
    private boolean ktb = false;
    boolean oq = false;
    boolean bob = false;
    private boolean wol = false;
    private final com.bytedance.sdk.component.utils.rs csi = new com.bytedance.sdk.component.utils.rs(Looper.getMainLooper(), this);

    public static class bob implements Runnable {
        private final com.bytedance.sdk.openadsdk.core.dgq.nze kq;
        private final JSONObject oq;

        public bob(com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar, JSONObject jSONObject) {
            this.kq = nzeVar;
            this.oq = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            wf.oq(this.kq, this.oq);
        }
    }

    public interface kq {
        void kq();
    }

    public static class oq {
        public String bob;
        public int csi;
        public JSONObject fou;
        public String kq;
        public String oq;
    }

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        syt = concurrentHashMap;
        Boolean bool = Boolean.TRUE;
        concurrentHashMap.put("log_event", bool);
        concurrentHashMap.put("private", bool);
        concurrentHashMap.put("dispatch_message", bool);
        concurrentHashMap.put("custom_event", bool);
        concurrentHashMap.put("log_event_v3", bool);
    }

    public wf(Context context) {
        this.syw = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ebt() {
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            nzeVar.kq();
        }
    }

    private WebView fax() {
        com.bytedance.sdk.component.dgq.rhi rhiVar;
        WeakReference<com.bytedance.sdk.component.dgq.rhi> weakReference = this.fou;
        if (weakReference == null || (rhiVar = weakReference.get()) == null) {
            return null;
        }
        return rhiVar.getWebView();
    }

    private void fgm() {
        if (this.dgq == null) {
            this.dgq = com.bytedance.sdk.openadsdk.ubx.kq.kq(this, this.sns);
        }
    }

    private void gm(JSONObject jSONObject) {
        int i;
        double dOptDouble;
        double dOptDouble2;
        wf wfVar = this;
        if (wfVar.gm == null || jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = wfVar.wf;
        if (csiVar != null) {
            csiVar.mxq();
        }
        com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
        sufVar.kq(1);
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isRenderSuc");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("AdSize");
            if (jSONObjectOptJSONObject != null) {
                dOptDouble = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_WIDTH_KEY);
                dOptDouble2 = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY);
            } else {
                dOptDouble = 0.0d;
                dOptDouble2 = 0.0d;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("x");
                    double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("y");
                    double dOptDouble5 = jSONObjectOptJSONObject2.optDouble(ViewHierarchyConstants.DIMENSION_WIDTH_KEY);
                    double dOptDouble6 = jSONObjectOptJSONObject2.optDouble(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY);
                    if (wfVar.fax(jSONObjectOptJSONObject2)) {
                        sufVar.kq((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopLeft"));
                        sufVar.oq((float) jSONObjectOptJSONObject2.optDouble("borderRadiusTopRight"));
                        sufVar.bob((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomLeft"));
                        sufVar.fou((float) jSONObjectOptJSONObject2.optDouble("borderRadiusBottomRight"));
                    }
                    sufVar.bob(dOptDouble3);
                    sufVar.fou(dOptDouble4);
                    sufVar.csi(dOptDouble5);
                    sufVar.rhi(dOptDouble6);
                } catch (Exception unused) {
                    i = 101;
                    wfVar = this;
                    sufVar.oq(i);
                    sufVar.kq(syt.kq(i));
                    wfVar.gm.kq(sufVar);
                }
            } else {
                dOptDouble2 = dOptDouble2;
            }
            try {
                String strOptString = jSONObject.optString(SDKConstants.PARAM_DEBUG_MESSAGE, syt.kq(101));
                int iOptInt = jSONObject.optInt("code", 101);
                try {
                    sufVar.kq(zOptBoolean);
                    sufVar.kq(dOptDouble);
                    sufVar.oq(dOptDouble2);
                    sufVar.kq(strOptString);
                    sufVar.oq(iOptInt);
                    wfVar = this;
                    wfVar.gm.kq(sufVar);
                } catch (Exception unused2) {
                    wfVar = this;
                    i = 101;
                    sufVar.oq(i);
                    sufVar.kq(syt.kq(i));
                    wfVar.gm.kq(sufVar);
                }
            } catch (Exception unused3) {
                wfVar = this;
                i = 101;
                sufVar.oq(i);
                sufVar.kq(syt.kq(i));
                wfVar.gm.kq(sufVar);
            }
        } catch (Exception unused4) {
        }
    }

    private boolean ha() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.sns;
        if (umlVar == null || umlVar.ced() == null || com.bytedance.sdk.openadsdk.core.model.ha.oq(this.sns) || this.zfx || this.sns.ced().optInt("parent_type") != 2) {
            return false;
        }
        int iAin = this.sns.ain();
        if (iAin != 8 && iAin != 7) {
            return false;
        }
        this.zfx = true;
        return true;
    }

    private void ibd() {
        if (this.syw == null || TextUtils.isEmpty(sns.fou().wbn())) {
            return;
        }
        TTWebsiteActivity.kq(this.syw, this.sns, this.yyl);
    }

    private static List<String> jhe() {
        return Arrays.asList("appInfo", "adInfo", "getTemplateInfo", "getTeMaiAds");
    }

    private JSONObject mq() {
        try {
            View view = this.ubx.get();
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.fou.get();
            if (view != null && rhiVar != null) {
                int[] iArrOq = bss.oq(view);
                int[] iArrOq2 = bss.oq((View) rhiVar);
                if (iArrOq != null && iArrOq2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("x", bss.bob(sns.kq(), iArrOq[0] - iArrOq2[0]));
                    jSONObject.put("y", bss.bob(sns.kq(), iArrOq[1] - iArrOq2[1]));
                    jSONObject.put("w", bss.bob(sns.kq(), view.getWidth()));
                    jSONObject.put("h", bss.bob(sns.kq(), view.getHeight()));
                    jSONObject.put("isExist", true);
                    return jSONObject;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private void mxq(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.wki.bob bobVar = this.ibd;
        if (bobVar == null || jSONObject == null) {
            return;
        }
        bobVar.kq(jSONObject.optBoolean("isRenderSuc", false), jSONObject.optInt("code", -1), jSONObject.optString(SDKConstants.PARAM_DEBUG_MESSAGE, ""));
    }

    private void nb() {
        com.bytedance.sdk.openadsdk.wki.nn nnVar = this.rs;
        if (nnVar == null) {
            return;
        }
        nnVar.kq();
    }

    private void nze(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar;
        if (jSONObject == null || (csiVar = this.wf) == null) {
            return;
        }
        csiVar.oq(jSONObject);
    }

    private void ou() {
        com.bytedance.sdk.openadsdk.wki.nn nnVar = this.rs;
        if (nnVar == null) {
            return;
        }
        nnVar.oq();
    }

    private JSONObject rs() {
        return oq(this.sns);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sns(JSONObject jSONObject) {
        if (this.fax == null || jSONObject == null) {
            return;
        }
        try {
            this.fax.kq(jSONObject.optInt("stateType", -1));
        } catch (Exception unused) {
        }
    }

    private void suf(JSONObject jSONObject) throws Exception {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.model.ha.nn(this.sns))) {
            return;
        }
        jSONObject.put("playable_style", com.bytedance.sdk.openadsdk.core.model.ha.nn(this.sns));
    }

    private Context uml() {
        WeakReference<com.bytedance.sdk.component.dgq.rhi> weakReference = this.fou;
        Activity activityKq = (weakReference == null || weakReference.get() == null) ? null : com.bytedance.sdk.component.utils.oq.kq(this.fou.get());
        return activityKq == null ? this.syw : activityKq;
    }

    private boolean wcx(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null && jSONObject != null) {
            double dBob = nzeVar.bob();
            double dFou = this.fax.fou();
            int iCsi = this.fax.csi();
            com.bytedance.sdk.component.utils.fax.kq("TTAD.TopLayoutHelper", "current:", Double.valueOf(dBob), ServerProtocol.DIALOG_PARAM_STATE, Integer.valueOf(iCsi), "countdownTime", Double.valueOf(dFou));
            try {
                jSONObject.put("currentTime", dBob / 1000.0d);
                if (dFou > 0.0d) {
                    jSONObject.put("countDownTime", dFou / 1000.0d);
                }
                jSONObject.put(ServerProtocol.DIALOG_PARAM_STATE, iCsi);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private void wki(JSONObject jSONObject) throws Exception {
        kq(jSONObject, this.sns);
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public String adInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            wki(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public String appInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            oq(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void changeVideoState(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wf.4
                @Override // java.lang.Runnable
                public void run() {
                    wf.this.sns(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void clickEvent(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.openadsdk.utils.nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wf.5
                @Override // java.lang.Runnable
                public void run() {
                    wf.this.csi(jSONObject);
                }
            });
        } catch (Exception unused) {
        }
    }

    public boolean dgq() {
        return this.wol;
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void dynamicTrack(String str) {
        try {
            mq(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public String getCurrentVideoState() {
        JSONObject jSONObject = new JSONObject();
        wcx(jSONObject);
        return jSONObject.toString();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public String getData(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.mq.toString();
        }
        try {
            JSONObject jSONObjectKq = com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(this.mq, new JSONObject(str));
            return jSONObjectKq == null ? this.mq.toString() : jSONObjectKq.toString();
        } catch (Exception unused) {
            return this.mq.toString();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public String getTemplateInfo() {
        kq("getTemplateInfo", true);
        try {
            JSONObject jSONObject = this.mq;
            if (jSONObject != null) {
                jSONObject.put("setting", rs());
                com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.sns;
                if (umlVar != null && umlVar.ztj() != null) {
                    this.mq.put("dynamic_configs", this.sns.ztj());
                }
                com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.sns;
                if (umlVar2 != null) {
                    this.mq.put(ShareConstants.MEDIA_EXTENSION, umlVar2.lag());
                }
            }
            kq("getTemplateInfo", false);
            return this.mq.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void initRenderFinish() {
        com.bytedance.sdk.openadsdk.utils.nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wf.7
            @Override // java.lang.Runnable
            public void run() {
                if (wf.this.bss != null) {
                    wf.this.bss.kq();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void muteVideo(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            bob bobVar = this.oxe;
            if (bobVar != null) {
                com.bytedance.sdk.openadsdk.utils.nz.oq(bobVar);
            }
            bob bobVar2 = new bob(this.fax, jSONObject);
            this.oxe = bobVar2;
            com.bytedance.sdk.openadsdk.utils.nz.kq(bobVar2);
        } catch (Exception unused) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.AndroidObject", "");
        }
    }

    public boolean nn() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.sns;
        return umlVar != null && umlVar.ju() == 1;
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void renderDidFinish(String str) {
        try {
            gm(new JSONObject(str));
        } catch (Exception unused) {
        }
    }

    public boolean rhi() {
        return this.oq;
    }

    public void rjo() {
        com.bytedance.sdk.openadsdk.wki.bob bobVar;
        if (this.wbn && (bobVar = this.ibd) != null) {
            bobVar.kq();
            return;
        }
        Context context = this.syw;
        if ((context instanceof Activity) && com.bytedance.sdk.openadsdk.utils.uml.kq((Activity) context)) {
            ((Activity) this.syw).finish();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void skipVideo() {
        com.bytedance.sdk.openadsdk.utils.nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wf.6
            @Override // java.lang.Runnable
            public void run() {
                wf.this.ebt();
            }
        });
    }

    public void syt() {
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            nzeVar.oq();
        }
    }

    public void ubx() {
        ha();
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    @JavascriptInterface
    public void videoFrameChanged(String str) {
        if (this.wee == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
            if (jSONObjectOptJSONObject != null) {
                double dOptDouble = jSONObjectOptJSONObject.optDouble("x");
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("y");
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_WIDTH_KEY);
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY);
                if (fax(jSONObjectOptJSONObject)) {
                    sufVar.kq((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopLeft"));
                    sufVar.oq((float) jSONObjectOptJSONObject.optDouble("borderRadiusTopRight"));
                    sufVar.bob((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomLeft"));
                    sufVar.fou((float) jSONObjectOptJSONObject.optDouble("borderRadiusBottomRight"));
                }
                sufVar.bob(dOptDouble);
                sufVar.fou(dOptDouble2);
                sufVar.csi(dOptDouble3);
                sufVar.rhi(dOptDouble4);
            }
            com.bytedance.sdk.openadsdk.wki.rjo rjoVar = this.wee;
            if (rjoVar != null) {
                rjoVar.kq(sufVar);
            }
        } catch (Throwable unused) {
        }
    }

    public void vvw() {
        com.bytedance.sdk.openadsdk.ubx.bob bobVar = this.dgq;
        if (bobVar != null) {
            bobVar.kq();
        }
        bob bobVar2 = this.oxe;
        if (bobVar2 != null) {
            com.bytedance.sdk.openadsdk.utils.nz.oq(bobVar2);
            this.oxe = null;
        }
        this.syw = null;
        this.ls = null;
    }

    private void dgq(String str) {
        int iIndexOf;
        if (str != null && str.startsWith("bytedance://")) {
            try {
                if (str.equals("bytedance://dispatch_message/")) {
                    WebView webViewFax = fax();
                    if (webViewFax != null) {
                        com.bytedance.sdk.component.utils.suf.kq(webViewFax, "javascript:ToutiaoJSBridge._fetchQueue()");
                        return;
                    }
                    return;
                }
                if (!str.startsWith("bytedance://private/setresult/") || (iIndexOf = str.indexOf(38, 30)) <= 0) {
                    return;
                }
                String strSubstring = str.substring(30, iIndexOf);
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (!strSubstring.equals("SCENE_FETCHQUEUE") || strSubstring2.length() <= 0) {
                    return;
                }
                rjo(strSubstring2);
            } catch (Exception unused) {
            }
        }
    }

    private void jhe(JSONObject jSONObject) {
        if (jSONObject == null || this.jhe == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("temaiProductIds");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                this.jhe.kq(false, null);
            } else {
                this.jhe.kq(true, jSONArrayOptJSONArray);
            }
        } catch (Exception unused) {
            this.jhe.kq(false, null);
        }
    }

    public wf bob(String str) {
        this.nn = str;
        return this;
    }

    public boolean csi() {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.sns;
        return umlVar != null && umlVar.wxb();
    }

    public com.bytedance.sdk.openadsdk.core.model.uml fou() {
        return this.sns;
    }

    public void rhi(String str) {
        this.yyl = str;
    }

    public void ubx(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_STATUS);
        ebt ebtVar = this.rz;
        if (ebtVar != null) {
            if (iOptInt == 1) {
                ebtVar.p_();
            } else if (iOptInt == 2) {
                ebtVar.q_();
            }
        }
    }

    public void wki() {
        kq kqVar = this.pfu;
        if (kqVar != null) {
            kqVar.kq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject nb(JSONObject jSONObject) {
        if (this.kq != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                for (Map.Entry<String, Object> entry : this.kq.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.fax.bob(e.toString(), new Object[0]);
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean syt(String str) {
        if (!TextUtils.isEmpty(str) && "click_other".equals(str)) {
            return nn();
        }
        return true;
    }

    public void bob() {
        com.bytedance.sdk.component.kq.nze nzeVar = this.xn;
        if (nzeVar == null) {
            return;
        }
        nzeVar.kq();
        this.xn = null;
    }

    public wf csi(String str) {
        this.suf = str;
        return this;
    }

    public wf fou(String str) {
        this.vvw = str;
        return this;
    }

    public void mxq() {
        ebt ebtVar = this.rz;
        if (ebtVar != null) {
            ebtVar.n_();
        }
    }

    public void nn(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.kq kqVarFou;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("index");
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.sns;
        if (umlVar == null || (kqVarFou = umlVar.fou()) == null) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.model.uml> listFou = kqVarFou.fou();
        if (iOptInt < 0 || iOptInt >= listFou.size()) {
            return;
        }
        kq(listFou.get(iOptInt), this.yyl, false);
        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.ls;
        if (oqVar != null) {
            oqVar.qip();
        }
    }

    public void nze() {
        ebt ebtVar = this.rz;
        if (ebtVar != null) {
            ebtVar.m_();
        }
    }

    public void rhi(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVarKq = com.bytedance.sdk.openadsdk.core.oq.kq(jSONObject);
        if (umlVarKq != null) {
            boolean zRjo = com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.sns);
            kq(umlVarKq, zRjo ? com.bytedance.sdk.openadsdk.utils.wol.oq(this.wki) : this.yyl, !zRjo);
        }
    }

    public com.bytedance.sdk.openadsdk.core.wki.fou.oq suf() {
        return this.ls;
    }

    private boolean fax(@NonNull JSONObject jSONObject) {
        return jSONObject.has("borderRadiusTopLeft") && jSONObject.has("borderRadiusBottomLeft") && jSONObject.has("borderRadiusTopRight") && jSONObject.has("borderRadiusBottomRight");
    }

    private void uml(JSONObject jSONObject) {
        WebView webViewFax;
        if (jSONObject == null || (webViewFax = fax()) == null) {
            return;
        }
        com.bytedance.sdk.component.utils.suf.kq(webViewFax, "javascript:ToutiaoJSBridge._handleMessageFromToutiao(" + jSONObject + ")");
    }

    public void csi(JSONObject jSONObject) {
        double d;
        double d2;
        double dOptDouble;
        double d3;
        double d4;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.component.utils.fax.kq("TTAD.AndroidObject", "trigger Class1 method1");
        try {
            String strOptString = jSONObject.optString("adId");
            int iOptInt = jSONObject.optInt("areaType", 1);
            String strOptString2 = jSONObject.optString("clickAreaType");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("clickInfo");
            double d5 = 0.0d;
            if (jSONObjectOptJSONObject2 != null) {
                double dOptDouble2 = jSONObjectOptJSONObject2.optDouble("down_x", 0.0d);
                dOptDouble = jSONObjectOptJSONObject2.optDouble("down_y", 0.0d);
                double dOptDouble3 = jSONObjectOptJSONObject2.optDouble("up_x", 0.0d);
                double dOptDouble4 = jSONObjectOptJSONObject2.optDouble("up_y", 0.0d);
                double dOptDouble5 = jSONObjectOptJSONObject2.optDouble("down_time", 0.0d);
                double dOptDouble6 = jSONObjectOptJSONObject2.optDouble("up_time", 0.0d);
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("rectInfo");
                d4 = dOptDouble6;
                d5 = dOptDouble2;
                d2 = dOptDouble3;
                d3 = dOptDouble5;
                d = dOptDouble4;
            } else {
                d = 0.0d;
                d2 = 0.0d;
                dOptDouble = 0.0d;
                d3 = 0.0d;
                d4 = 0.0d;
                jSONObjectOptJSONObject = null;
            }
            com.bytedance.sdk.openadsdk.core.model.mxq mxqVarKq = new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou((float) d5).bob((float) dOptDouble).oq((float) d2).kq((float) d).oq((long) d3).kq((long) d4).kq(strOptString2).kq((SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq>) null).kq(true).oq(iOptInt).kq(jSONObjectOptJSONObject).kq(jSONObject.optInt("clickAreaCategory", -1)).oq(jSONObjectOptJSONObject2).kq();
            com.bytedance.sdk.component.adexpress.oq.ubx ubxVar = this.gm;
            if (ubxVar != null) {
                ubxVar.kq(null, iOptInt, mxqVarKq);
            }
            kq(strOptString, iOptInt, mxqVarKq);
        } catch (Exception unused) {
            com.bytedance.sdk.component.adexpress.oq.ubx ubxVar2 = this.gm;
            if (ubxVar2 != null) {
                ubxVar2.kq(null, -1, null);
            }
        }
    }

    public void fou(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("zoom_type", 1);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("videoInfo");
        com.bytedance.sdk.component.adexpress.oq.suf sufVar = new com.bytedance.sdk.component.adexpress.oq.suf();
        if (jSONObjectOptJSONObject != null) {
            double dOptDouble = jSONObjectOptJSONObject.optDouble("x");
            double dOptDouble2 = jSONObjectOptJSONObject.optDouble("y");
            double dOptDouble3 = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_WIDTH_KEY);
            double dOptDouble4 = jSONObjectOptJSONObject.optDouble(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY);
            sufVar.bob(dOptDouble);
            sufVar.fou(dOptDouble2);
            sufVar.csi(dOptDouble3);
            sufVar.rhi(dOptDouble4);
        }
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            nzeVar.kq(iOptInt, sufVar);
        }
    }

    public wf oq(String str) {
        this.rhi = str;
        return this;
    }

    public JSONObject sns() {
        JSONObject jSONObject = new JSONObject();
        try {
            ebt ebtVar = this.rz;
            if (ebtVar != null) {
                jSONObject.put("leftTime", ebtVar.o_());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private void rjo(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(str, 2)));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                oq oqVar = new oq();
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        oqVar.kq = jSONObjectOptJSONObject.optString("__msg_type", null);
                        oqVar.oq = jSONObjectOptJSONObject.optString("__callback_id", null);
                        oqVar.bob = jSONObjectOptJSONObject.optString("func");
                        oqVar.fou = jSONObjectOptJSONObject.optJSONObject(NativeProtocol.WEB_DIALOG_PARAMS);
                        oqVar.csi = jSONObjectOptJSONObject.optInt("JSSDK");
                    }
                } catch (Throwable unused) {
                }
                if (!TextUtils.isEmpty(oqVar.kq) && !TextUtils.isEmpty(oqVar.bob)) {
                    Message messageObtainMessage = this.csi.obtainMessage(11);
                    messageObtainMessage.obj = oqVar;
                    this.csi.sendMessage(messageObtainMessage);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public com.bytedance.sdk.component.kq.nze oq() {
        return this.xn;
    }

    public void bob(JSONObject jSONObject) {
        wcx.kq(uml(), this.syw instanceof Activity, jSONObject, this.sns, this.yyl, this.wki, fax(), this.rjo);
    }

    public wf oq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        this.fou = new WeakReference<>(rhiVar);
        return this;
    }

    public JSONObject syt(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            try {
                jSONObject2.put(ServerProtocol.DIALOG_PARAM_STATE, nzeVar.kq(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    public wf oq(int i) {
        this.wki = i;
        return this;
    }

    public static void oq(JSONObject jSONObject) throws Exception {
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = jhe().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("appName", com.bytedance.sdk.openadsdk.common.bob.kq());
        jSONObject.put("innerAppName", com.bytedance.sdk.openadsdk.common.bob.csi());
        jSONObject.put("aid", com.bytedance.sdk.openadsdk.common.bob.oq());
        jSONObject.put("sdkEdition", com.bytedance.sdk.openadsdk.common.bob.bob());
        jSONObject.put("appVersion", com.bytedance.sdk.openadsdk.common.bob.fou());
        jSONObject.put("netType", com.bytedance.sdk.openadsdk.common.bob.rhi());
        jSONObject.put("supportList", jSONArray);
        jSONObject.put("deviceId", com.bytedance.sdk.openadsdk.common.bob.kq(sns.kq()));
        if (DeviceUtils.oq(sns.kq())) {
            jSONObject.put("device_platform", "Android_Pad");
        } else {
            jSONObject.put("device_platform", "Android");
        }
        jSONObject.put("device_type", Build.VERSION.RELEASE);
    }

    public wf kq(com.bytedance.sdk.openadsdk.core.widget.kq.kq kqVar) {
        this.bss = kqVar;
        return this;
    }

    public void vvw(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(new com.bytedance.sdk.component.syt.syt("sendLogV3") { // from class: com.bytedance.sdk.openadsdk.core.wf.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("category") && jSONObjectOptJSONObject.has("tag") && jSONObjectOptJSONObject.has("label")) {
                    String strOptString = jSONObjectOptJSONObject.optString("category");
                    String strOptString2 = jSONObjectOptJSONObject.optString("tag");
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    long jOptLong = jSONObject.optLong(SDKConstants.PARAM_VALUE);
                    long jOptLong2 = jSONObject.optLong("extValue");
                    try {
                        jSONObjectOptJSONObject.put("ua_policy", wf.this.nze);
                    } catch (Exception unused) {
                    }
                    new com.bytedance.sdk.openadsdk.fou.kq.C0090kq(System.currentTimeMillis(), wf.this.sns).fou(strOptString).oq(strOptString2).bob(strOptString3).csi(String.valueOf(jOptLong)).rhi(String.valueOf(jOptLong2)).kq(jSONObjectOptJSONObject).kq((com.bytedance.sdk.openadsdk.fou.oq.kq) null);
                }
            }
        });
    }

    public wf kq(com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        this.rjo = csiVar;
        return this;
    }

    public void wcx() {
        ebt ebtVar = this.rz;
        if (ebtVar != null) {
            ebtVar.r_();
        }
    }

    public com.bytedance.sdk.openadsdk.wki.oq kq() {
        return this.nz;
    }

    private void bob(String str, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "event");
            jSONObject2.put("__event_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            uml(jSONObject2);
        } catch (Exception unused) {
        }
    }

    private void mq(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            Uri uri = Uri.parse(jSONObject.optString("trackData"));
            if ("bytedance".equals(uri.getScheme().toLowerCase())) {
                com.bytedance.sdk.openadsdk.utils.gm.kq(uri, this);
            }
        } catch (Exception unused) {
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.wki.oq oqVar) {
        this.nz = oqVar;
    }

    public wf kq(com.bytedance.sdk.component.dgq.rhi rhiVar) {
        WebView webView;
        if (rhiVar == null || (webView = rhiVar.getWebView()) == null) {
            return this;
        }
        try {
            this.xn = com.bytedance.sdk.component.kq.nze.kq(webView).kq(new com.bytedance.sdk.openadsdk.vvw.kq()).kq("ToutiaoJSBridge").kq(new com.bytedance.sdk.component.kq.nn() { // from class: com.bytedance.sdk.openadsdk.core.wf.1
                @Override // com.bytedance.sdk.component.kq.nn
                @NonNull
                public <T> T kq(@NonNull String str, @NonNull Type type) {
                    return null;
                }

                @Override // com.bytedance.sdk.component.kq.nn
                @NonNull
                public <T> String kq(@NonNull T t2) {
                    return null;
                }
            }).kq(dgq.oq().sns()).oq(true).kq();
            if (com.bytedance.sdk.openadsdk.jhe.kq.rjo()) {
                com.bytedance.sdk.openadsdk.vvw.kq.syt.kq(this.xn, this);
                com.bytedance.sdk.openadsdk.vvw.kq.nn.kq(this.xn, this);
                com.bytedance.sdk.openadsdk.vvw.kq.fax.kq(this.xn, rhiVar, this, this.sns);
            } else {
                com.bytedance.sdk.openadsdk.vvw.kq.rjo.kq(this.xn, this);
                com.bytedance.sdk.openadsdk.vvw.kq.dgq.kq(this.xn, this);
                com.bytedance.sdk.openadsdk.vvw.kq.gm.kq(this.xn, rhiVar, this, this.sns);
            }
            com.bytedance.sdk.openadsdk.vvw.kq.kq.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.oq.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.bob.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.rhi.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.ubx.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.nze.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.wki.kq(this.xn, rhiVar);
            com.bytedance.sdk.openadsdk.vvw.kq.csi.kq(this.xn, this.mq);
            com.bytedance.sdk.openadsdk.vvw.kq.fou.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.suf.kq(this.xn, this, this.sns);
            com.bytedance.sdk.openadsdk.vvw.kq.mxq.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.sns.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.vvw.kq(this.xn, this);
            com.bytedance.sdk.openadsdk.vvw.kq.wcx.kq(this.xn, this.sns);
        } catch (Exception unused) {
        }
        return this;
    }

    public JSONObject dgq(JSONObject jSONObject) {
        List<com.bytedance.sdk.openadsdk.core.model.uml> listXp;
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.ls;
            if (oqVar != null && (listXp = oqVar.xp()) != null) {
                for (int i = 0; i < listXp.size(); i++) {
                    jSONArray.put(bob(listXp.get(i)));
                }
            }
            jSONObject2.put("creatives", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public void bob(int i) {
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            nzeVar.oq(i);
        }
    }

    public void fou(boolean z2) {
        this.wbn = z2;
    }

    public void bob(boolean z2) {
        this.tvh = z2;
    }

    public JSONObject rjo(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            try {
                jSONObject2.put(ServerProtocol.DIALOG_PARAM_STATE, nzeVar.oq(jSONObject) ? 1 : 0);
            } catch (Throwable unused) {
            }
        }
        return jSONObject2;
    }

    private JSONObject bob(com.bytedance.sdk.openadsdk.core.model.uml umlVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_ad_event", AppEventsConstants.EVENT_PARAM_VALUE_YES);
        jSONObject2.put("cid", umlVar.pfu());
        jSONObject2.put("req_id", umlVar.jp());
        jSONObject2.put("ad_id", umlVar.dra());
        jSONObject2.put("log_extra", umlVar.jnr());
        jSONObject2.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.ubx.bob().rao());
        jSONObject.put("ad_info", jSONObject2);
        jSONObject.put("endcard_creative", umlVar.oxe());
        jSONObject.put("dynamic_creative", umlVar.vt());
        jSONObject.put("title", umlVar.gg());
        com.bytedance.sdk.openadsdk.core.model.uml.kq(umlVar, jSONObject);
        com.bytedance.sdk.openadsdk.core.model.uml.oq(umlVar, jSONObject);
        jSONObject.put(ShareConstants.FEED_SOURCE_PARAM, umlVar.fsp());
        jSONObject.put("button_text", umlVar.iy());
        com.bytedance.sdk.openadsdk.core.model.wki wkiVarNe = umlVar.ne();
        if (wkiVarNe != null) {
            jSONObject.put("deeplink_url", wkiVarNe.kq());
        }
        jSONObject.put(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING, umlVar.oyl());
        jSONObject.put("has_show", umlVar.syw() ? 1 : 0);
        jSONObject.put("has_click", umlVar.bz() ? 1 : 0);
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void oq(com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar, JSONObject jSONObject) {
        if (nzeVar == null || jSONObject == null) {
            return;
        }
        try {
            nzeVar.kq(jSONObject.optBoolean("mute", false), !jSONObject.has("mute") ? "jsb_def" : "jsb_web");
        } catch (Exception unused) {
        }
    }

    public static JSONObject oq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        int iTt;
        boolean zSns;
        JSONObject jSONObject = new JSONObject();
        if (sns.fou() == null) {
            return jSONObject;
        }
        if (umlVar != null) {
            try {
                iTt = umlVar.tt();
            } catch (Exception unused) {
            }
        } else {
            iTt = 0;
        }
        int iAin = umlVar != null ? umlVar.ain() : 0;
        int iHxh = umlVar != null ? umlVar.hxh() : 0;
        int iFxn = umlVar != null ? umlVar.fxn() : 0;
        boolean zRhi = sns.fou().rhi(String.valueOf(iTt));
        boolean z2 = sns.fou().wki(String.valueOf(iTt)) == 1;
        if (iAin != 7 && iAin != 8) {
            zSns = sns.fou().bob(String.valueOf(iTt));
        } else {
            zSns = sns.fou().sns(String.valueOf(iTt));
        }
        jSONObject.put("voice_control", zSns);
        jSONObject.put("rv_skip_time", iHxh);
        jSONObject.put("fv_skip_show", zRhi);
        jSONObject.put("iv_skip_time", iFxn);
        jSONObject.put("show_dislike", umlVar != null && umlVar.bnx());
        jSONObject.put("video_adaptation", umlVar != null ? umlVar.vho() : 0);
        jSONObject.put("splash_image_count_down_time", sns.fou().uml(String.valueOf(iTt)));
        if (umlVar != null && umlVar.ztj() != null) {
            jSONObject.put("dynamic_configs", umlVar.ztj());
        }
        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
            jSONObject.put("skip_change_to_close", true);
        } else {
            jSONObject.put("skip_change_to_close", z2);
        }
        jSONObject.put("bar_render_platform", umlVar.ls() ? 1 : 0);
        return jSONObject;
    }

    public void gm() {
        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.ls;
        if (oqVar != null) {
            oqVar.zfx();
        }
    }

    public wf kq(com.bytedance.sdk.openadsdk.fou.fou.csi csiVar) {
        this.wf = csiVar;
        return this;
    }

    public wf kq(boolean z2) {
        this.ktb = z2;
        return this;
    }

    public wf kq(View view) {
        this.ubx = new WeakReference<>(view);
        return this;
    }

    public wf kq(int i) {
        this.nze = i;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        this.sns = umlVar;
        if (umlVar != null) {
            this.wcx = umlVar.ced();
        }
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.wki.bob bobVar) {
        this.ibd = bobVar;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.wki.nn nnVar) {
        this.rs = nnVar;
        return this;
    }

    public wf kq(Map<String, Object> map) {
        this.kq = map;
        return this;
    }

    public wf kq(com.bytedance.sdk.component.adexpress.oq.ubx ubxVar) {
        this.gm = ubxVar;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar) {
        this.fax = nzeVar;
        return this;
    }

    public void oq(boolean z2) {
        this.oq = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("__msg_type", "callback");
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            uml(jSONObject2);
        } catch (Exception unused) {
        }
    }

    public wf kq(JSONObject jSONObject) {
        this.mq = jSONObject;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.wki.kq kqVar) {
        this.uml = kqVar;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.wki.csi csiVar) {
        this.nb = csiVar;
        return this;
    }

    public wf kq(com.bytedance.sdk.openadsdk.wki.rjo rjoVar) {
        this.wee = rjoVar;
        return this;
    }

    public static void kq(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.uml umlVar) throws Exception {
        String strDra = umlVar.dra();
        if (!TextUtils.isEmpty(strDra)) {
            jSONObject.put("cid", strDra);
        }
        String strJnr = umlVar.jnr();
        if (!TextUtils.isEmpty(strJnr)) {
            jSONObject.put("log_extra", strJnr);
        }
        String strCi = umlVar.ci();
        if (!TextUtils.isEmpty(strCi)) {
            jSONObject.put("download_url", strCi);
        }
        jSONObject.put("dc", TextUtils.isEmpty(sns.fou().rz()) ? sns.fou().rz() : "TX");
        jSONObject.put("language", vvw.oq());
        jSONObject.put("isRTL", com.bytedance.sdk.openadsdk.core.settings.ubx.bob().rao());
    }

    public void oq(@NonNull final Uri uri) {
        try {
            String host = uri.getHost();
            if (!"log_event".equals(host) && !"custom_event".equals(host) && !"log_event_v3".equals(host)) {
                if ("private".equals(host) || "dispatch_message".equals(host)) {
                    dgq(uri.toString());
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(new com.bytedance.sdk.component.syt.syt("log_event_handleUri") { // from class: com.bytedance.sdk.openadsdk.core.wf.2
                @Override // java.lang.Runnable
                public void run() {
                    long j;
                    String strKq;
                    JSONObject jSONObject;
                    String queryParameter = uri.getQueryParameter("category");
                    String queryParameter2 = uri.getQueryParameter("tag");
                    wf.this.yyl = queryParameter2;
                    String queryParameter3 = uri.getQueryParameter("label");
                    if (wf.this.syt(queryParameter3)) {
                        long j2 = 0;
                        try {
                            j = Long.parseLong(uri.getQueryParameter(SDKConstants.PARAM_VALUE));
                        } catch (Exception unused) {
                            j = 0;
                        }
                        try {
                            j2 = Long.parseLong(uri.getQueryParameter("ext_value"));
                        } catch (Exception unused2) {
                        }
                        long j3 = j2;
                        JSONObject jSONObjectNb = null;
                        try {
                            String queryParameter4 = uri.getQueryParameter("extra");
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                JSONObject jSONObject2 = new JSONObject(queryParameter4);
                                try {
                                    jSONObject2.putOpt("ua_policy", Integer.valueOf(wf.this.nze));
                                } catch (Throwable unused3) {
                                }
                                jSONObjectNb = jSONObject2;
                            }
                        } catch (Throwable unused4) {
                        }
                        if ("click".equals(queryParameter3)) {
                            jSONObjectNb = wf.this.nb(jSONObjectNb);
                        }
                        if ("landing_perf_error".equals(queryParameter3) || "landing_perf_stats".equals(queryParameter3)) {
                            try {
                                JSONObject jSONObject3 = new JSONObject();
                                for (String str : uri.getQueryParameterNames()) {
                                    try {
                                        if ("extra".equals(str)) {
                                            jSONObject3.put("ad_extra_data", new JSONObject(uri.getQueryParameter(str)).optString("ad_extra_data"));
                                        } else {
                                            jSONObject3.put(str, uri.getQueryParameter(str));
                                        }
                                    } catch (Exception unused5) {
                                    }
                                }
                                strKq = wf.this.rhi;
                                jSONObject = jSONObject3;
                            } catch (Exception unused6) {
                                return;
                            }
                        } else {
                            strKq = wf.this.kq(queryParameter2, queryParameter3);
                            jSONObject = jSONObjectNb;
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.kq(wf.this.sns, queryParameter, strKq, queryParameter3, j, j3, jSONObject, com.bytedance.sdk.openadsdk.core.model.fax.rjo(wf.this.sns));
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:222:0x03be A[PHI: r3
  0x03be: PHI (r3v22 org.json.JSONObject) = (r3v15 org.json.JSONObject), (r3v23 org.json.JSONObject) binds: [B:239:0x0409, B:221:0x03bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: switch over string: strings are not added: [[cancel_download_app_ad]] */
    public JSONObject kq(oq oqVar, int i) throws Exception {
        JSONObject jSONObjectMq;
        Context context;
        JSONObject jSONObject;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        if (!"call".equals(oqVar.kq)) {
            return null;
        }
        if (dgq.oq().sns()) {
            Log.d("TTAD.AndroidObject", "[JSB-REQ] version:" + i + " method:" + oqVar.bob);
        }
        JSONObject jSONObject2 = new JSONObject();
        String str = oqVar.bob;
        str.hashCode();
        switch (str) {
            case "subscribe_app_ad":
                fgm();
                com.bytedance.sdk.openadsdk.fou.bob.oq(this.sns, this.yyl, 0, (JSONObject) null);
                Context context2 = this.syw;
                if (context2 != null) {
                    this.dgq.kq(context2, oqVar.fou, this.vvw, this.wki, this.mxq);
                    break;
                } else {
                    com.bytedance.sdk.openadsdk.fou.bob.oq(this.sns, this.yyl, -1, (JSONObject) null);
                    break;
                }
                break;
            case "adInfo":
                wki(jSONObject2);
                break;
            case "pauseWebView":
                nb();
                break;
            case "changeVideoState":
                sns(oqVar.fou);
                break;
            case "openAdLandPageLinks":
                JSONObject jSONObject3 = oqVar.fou;
                if (kq(jSONObject3, jSONObject2)) {
                    bob(jSONObject3);
                    break;
                }
                break;
            case "webview_time_track":
                nze(oqVar.fou);
                break;
            case "clickEvent":
                csi(oqVar.fou);
                break;
            case "appInfo":
                oq(jSONObject2);
                break;
            case "getScreenSize":
                com.bytedance.sdk.openadsdk.wki.kq kqVar = this.uml;
                if (kqVar != null) {
                    int iOq = kqVar.oq();
                    int iKq = this.uml.kq();
                    jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, iOq);
                    jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, iKq);
                    break;
                }
                break;
            case "openPrivacy":
                ibd();
                break;
            case "send_temai_product_ids":
                jhe(oqVar.fou);
                break;
            case "getTeMaiAds":
                jSONObjectMq = this.ou;
                if (jSONObjectMq != null) {
                    jSONObject2 = jSONObjectMq;
                    break;
                }
                break;
            case "download_app_ad":
                this.wol = true;
                com.bytedance.sdk.openadsdk.fou.bob.oq(this.sns, this.yyl, 1, (JSONObject) null);
                com.bytedance.sdk.openadsdk.core.bob.fou fouVar = this.ebt;
                if (fouVar != null) {
                    fouVar.csi(this.ha);
                    break;
                } else {
                    com.bytedance.sdk.openadsdk.ubx.bob bobVar = this.dgq;
                    if (bobVar != null && (context = this.syw) != null) {
                        bobVar.kq(context, oqVar.fou, this.yyl);
                        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar2 = this.ls;
                        if (oqVar2 != null) {
                            oqVar2.qip();
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.fou.bob.oq(this.sns, this.yyl, -2, (JSONObject) null);
                    }
                    break;
                }
                break;
            case "close":
                rjo();
                break;
            case "unsubscribe_app_ad":
                com.bytedance.sdk.openadsdk.ubx.bob bobVar2 = this.dgq;
                if (bobVar2 != null) {
                    bobVar2.kq(oqVar.fou);
                    break;
                }
                break;
            case "getCloseButtonInfo":
                jSONObjectMq = mq();
                if (jSONObjectMq != null) {
                    jSONObject2 = jSONObjectMq;
                    break;
                }
                break;
            case "isViewable":
                jSONObject2.put("viewStatus", this.ktb ? 1 : 0);
                break;
            case "getNativeSiteCustomData":
                com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.sns;
                if (umlVar2 != null && !TextUtils.isEmpty(umlVar2.rxz())) {
                    jSONObject2.put("data", this.sns.rxz());
                    break;
                }
                break;
            case "sendReward":
                this.oq = true;
                com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar3 = this.ls;
                if (oqVar3 != null) {
                    oqVar3.nz();
                    break;
                }
                break;
            case "dynamicTrack":
                mq(oqVar.fou);
                break;
            case "getTemplateInfo":
                JSONObject jSONObject4 = this.mq;
                if (jSONObject4 != null) {
                    jSONObject4.put("setting", rs());
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar3 = this.sns;
                    if (umlVar3 != null && umlVar3.ztj() != null) {
                        this.mq.put("dynamic_configs", this.sns.ztj());
                    }
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar4 = this.sns;
                    if (umlVar4 != null) {
                        this.mq.put(ShareConstants.MEDIA_EXTENSION, umlVar4.lag());
                    }
                }
                jSONObject2 = this.mq;
                break;
            case "getCurrentVideoState":
                wcx(jSONObject2);
                break;
            case "getVolume":
                AudioManager audioManager = (AudioManager) sns.kq().getSystemService("audio");
                jSONObject2.put("endcard_mute", (audioManager != null ? audioManager.getStreamVolume(3) : -1) <= 0);
                break;
            case "pauseWebViewTimers":
                ou();
                break;
            case "muteVideo":
                oq(this.fax, oqVar.fou);
                break;
            case "renderDidFinish":
                gm(oqVar.fou);
                break;
            case "removeLoading":
                com.bytedance.sdk.openadsdk.wki.csi csiVar = this.nb;
                if (csiVar != null) {
                    csiVar.kq();
                    break;
                }
                break;
            case "endcard_load":
                mxq(oqVar.fou);
                break;
            case "getNetworkData":
                kq(oqVar, jSONObject2);
                break;
            case "playable_style":
                suf(jSONObject2);
                break;
            case "sendLog":
                JSONObject jSONObject5 = oqVar.fou;
                if (jSONObject5 != null && (jSONObject = jSONObject5.getJSONObject("extJson")) != null && jSONObject.has("category") && jSONObject.has("tag") && jSONObject.has("label")) {
                    String strOptString = jSONObject.optString("category");
                    String strOptString2 = jSONObject.optString("tag");
                    String strOptString3 = jSONObject.optString("label");
                    long jOptLong = jSONObject5.optLong(SDKConstants.PARAM_VALUE);
                    long jOptLong2 = jSONObject5.optLong("extValue");
                    try {
                        jSONObject.putOpt("ua_policy", Integer.valueOf(this.nze));
                        break;
                    } catch (Exception unused) {
                    }
                    if ("click".equals(strOptString3)) {
                        jSONObject = nb(jSONObject);
                    }
                    if ("insight_log".equals(strOptString3) && (umlVar = this.sns) != null && umlVar.igl()) {
                        jSONObject.putOpt("page_visible", Integer.valueOf(this.sns.guj()));
                        jSONObject.putOpt("time_to_leave", Long.valueOf(this.sns.jt() > 0 ? SystemClock.elapsedRealtime() - this.sns.jt() : -1L));
                        jSONObject.putOpt("time_to_click", Long.valueOf(this.sns.eh() > 0 ? SystemClock.elapsedRealtime() - this.sns.eh() : -1L));
                    }
                    String strKq = kq(strOptString2, strOptString3);
                    boolean zRjo = com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.sns);
                    kq(jSONObject, zRjo, strOptString3);
                    com.bytedance.sdk.openadsdk.fou.bob.kq(this.sns, strOptString, strKq, strOptString3, jOptLong, jOptLong2, jSONObject, zRjo);
                    break;
                }
                break;
            case "skipVideo":
                ebt();
                break;
            case "landscape_click":
                Context context3 = this.syw;
                if (context3 instanceof com.bytedance.sdk.openadsdk.core.wki.fou.oq) {
                    ((com.bytedance.sdk.openadsdk.core.wki.fou.oq) context3).qip();
                    break;
                }
                break;
        }
        if (i == 1 && !TextUtils.isEmpty(oqVar.oq)) {
            oq(oqVar.oq, jSONObject2);
            if (dgq.oq().sns()) {
                Log.d("TTAD.AndroidObject", "[JSB-RSP] version:" + i + " data=" + jSONObject2);
            }
        }
        return jSONObject2;
    }

    private void kq(JSONObject jSONObject, boolean z2, String str) {
        com.bytedance.sdk.openadsdk.core.widget.csi csiVar;
        if (z2) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString) || new JSONObject(strOptString).optInt("agg_request_type", -1) != 1 || !"click".equals(str) || (csiVar = this.rjo) == null) {
                    return;
                }
                csiVar.kq();
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.kq("TTAD.AndroidObject", "callAggClickListener faile", th);
            }
        }
    }

    private boolean kq(JSONObject jSONObject, JSONObject jSONObject2) {
        String strOptString;
        int iOptInt;
        String strOptString2;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("landingStyle");
            strOptString = jSONObject.optString("url");
            strOptString2 = jSONObject.optString("fallback_url");
        } else {
            strOptString = null;
            iOptInt = -1;
            strOptString2 = null;
        }
        boolean z2 = false;
        if (iOptInt == 1) {
            if (!com.bytedance.sdk.component.utils.wcx.kq(strOptString)) {
                try {
                    jSONObject2.put("invalid_url", 1);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.fax.kq("TTAD.AndroidObject", "handleUrl, EX1->: ", e);
                }
            }
            return z2;
        }
        if (iOptInt == 2) {
            try {
                if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                    jSONObject2.put("empty_url", 1);
                } else if (!com.bytedance.sdk.component.utils.wcx.kq(strOptString2)) {
                    jSONObject2.put("invalid_url", 1);
                }
            } catch (JSONException e2) {
                com.bytedance.sdk.component.utils.fax.kq("TTAD.AndroidObject", "handleUrl, EX2->: ", e2);
            }
        }
        return z2;
        z2 = true;
        return z2;
    }

    private void kq(String str, boolean z2) {
        if (this.wf == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (z2) {
            this.wf.kq(str);
        } else {
            this.wf.oq(str);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.csi.oq
    public void kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("time");
            String strOptString = jSONObject.optString("flag");
            com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
            if (nzeVar != null) {
                nzeVar.kq(iOptInt, strOptString);
            }
        } catch (JSONException unused) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.AndroidObject", "requestPauseVideo json exception");
        }
    }

    public void kq(final oq oqVar, final JSONObject jSONObject) {
        if (oqVar == null) {
            return;
        }
        try {
            kq(oqVar.fou, new com.bytedance.sdk.openadsdk.wki.fou() { // from class: com.bytedance.sdk.openadsdk.core.wf.8
                @Override // com.bytedance.sdk.openadsdk.wki.fou
                public void kq(boolean z2, com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                    if (!z2) {
                        wf.this.oq(oqVar.oq, jSONObject);
                        return;
                    }
                    try {
                        jSONObject.put("creatives", wf.kq(kqVar));
                        wf.this.oq(oqVar.oq, jSONObject);
                    } catch (Exception unused) {
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    private boolean kq(String str, int i, com.bytedance.sdk.openadsdk.core.model.mxq mxqVar) {
        HashMap<String, nn> map;
        if (TextUtils.isEmpty(str) || (map = this.fgm) == null || map.get(str) == null) {
            return false;
        }
        throw null;
    }

    public void kq(JSONObject jSONObject, final com.bytedance.sdk.openadsdk.wki.fou fouVar) {
        JSONObject jSONObjectOptJSONObject;
        if (fouVar == null) {
            return;
        }
        try {
            final com.bytedance.sdk.openadsdk.wki.fou fouVar2 = new com.bytedance.sdk.openadsdk.wki.fou() { // from class: com.bytedance.sdk.openadsdk.core.wf.9
                @Override // com.bytedance.sdk.openadsdk.wki.fou
                public void kq(final boolean z2, final com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
                    com.bytedance.sdk.openadsdk.utils.nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.wf.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            fouVar.kq(z2, kqVar);
                        }
                    });
                }
            };
            if (this.sns != null && !TextUtils.isEmpty(this.vvw)) {
                int iAin = this.sns.ain();
                AdSlot adSlotClh = this.sns.clh();
                com.bytedance.sdk.openadsdk.core.model.ibd ibdVar = new com.bytedance.sdk.openadsdk.core.model.ibd();
                ibdVar.rhi = true;
                if (this.sns.zp() != null || this.sns.yo() != null) {
                    ibdVar.dgq = 2;
                }
                JSONObject jSONObject2 = this.wcx;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                if (jSONObject != null && jSONObject.has("session_params") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("session_params")) != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObjectOptJSONObject.opt(next));
                    }
                }
                ibdVar.rjo = jSONObject2;
                if (jSONObject != null && jSONObject.has("common_params")) {
                    if (ibdVar.syt == null) {
                        ibdVar.syt = new JSONObject();
                    }
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("common_params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            ibdVar.syt.put(next2, jSONObjectOptJSONObject2.opt(next2));
                        }
                    }
                }
                if (com.bytedance.sdk.openadsdk.utils.oq.kq()) {
                    sns.bob().kq(adSlotClh, ibdVar, iAin, (fax) new mq() { // from class: com.bytedance.sdk.openadsdk.core.wf.10
                        @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                        public void kq(int i, String str) {
                            fouVar2.kq(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.mq, com.bytedance.sdk.openadsdk.core.jhe.kq
                        public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                            wf.this.kq(kqVar, bobVar, fouVar2);
                        }
                    });
                    return;
                } else {
                    sns.bob().kq(adSlotClh, ibdVar, iAin, new jhe.kq() { // from class: com.bytedance.sdk.openadsdk.core.wf.11
                        @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                        public void kq(int i, String str) {
                            fouVar2.kq(false, null);
                        }

                        @Override // com.bytedance.sdk.openadsdk.core.jhe.kq
                        public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar) {
                            wf.this.kq(kqVar, bobVar, fouVar2);
                        }
                    });
                    return;
                }
            }
            fouVar2.kq(false, null);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.kq("TTAD.AndroidObject", "get ads error", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar, com.bytedance.sdk.openadsdk.core.model.bob bobVar, com.bytedance.sdk.openadsdk.wki.fou fouVar) {
        if (kqVar.fou() != null && !kqVar.fou().isEmpty()) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = kqVar.fou().get(0);
            if (umlVar != null) {
                this.wcx = umlVar.ced();
            }
            fouVar.kq(true, kqVar);
            return;
        }
        fouVar.kq(false, null);
        bobVar.kq(-3);
        bobVar.bob(7);
        com.bytedance.sdk.openadsdk.core.model.bob.kq(bobVar);
    }

    public static JSONArray kq(com.bytedance.sdk.openadsdk.core.model.kq kqVar) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVarRhi;
        if (kqVar == null || !kqVar.csi() || (umlVarRhi = kqVar.rhi()) == null || TextUtils.isEmpty(umlVarRhi.sb())) {
            return null;
        }
        try {
            return new JSONObject(umlVarRhi.sb()).optJSONArray("creatives");
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean kq(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (!"bytedance".equals(uri.getScheme())) {
                return false;
            }
            if (syt.containsKey(uri.getHost())) {
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String kq(String str, String str2) {
        if (com.bytedance.sdk.openadsdk.core.model.fax.rjo(this.sns)) {
            if ("show".equals(str2)) {
                return com.bytedance.sdk.openadsdk.utils.wol.kq(this.wki);
            }
            return "aggregate_page";
        }
        if (com.bytedance.sdk.openadsdk.core.model.ha.csi(this.sns)) {
            return this.rhi;
        }
        if (this.ibd != null) {
            return com.bytedance.sdk.openadsdk.utils.wol.kq(this.wki);
        }
        return this.gm == null ? com.bytedance.sdk.openadsdk.utils.wol.oq(this.wki) : str;
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        if (message != null && message.what == 11) {
            Object obj = message.obj;
            if (obj instanceof oq) {
                try {
                    kq((oq) obj, 1);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ubx.oq
    public void kq(String str, JSONObject jSONObject) {
        bob(str, jSONObject);
    }

    private void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, boolean z2) {
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(sns.kq(), umlVar, str, this.wki);
        kqVar.kq(com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(sns.kq(), str));
        if (!z2) {
            kqVar.kq(false);
        }
        kqVar.onClick(null);
    }

    public void kq(JSONObject jSONObject, String str) {
        com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.fax;
        if (nzeVar != null) {
            nzeVar.kq(str, jSONObject);
            return;
        }
        com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar = this.ls;
        if (oqVar != null) {
            oqVar.kq(str, jSONObject);
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        this.ls = oqVar;
    }

    public void kq(ebt ebtVar) {
        this.rz = ebtVar;
    }

    public void kq(kq kqVar) {
        this.pfu = kqVar;
    }
}
