package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.wki;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private com.bytedance.adsdk.ugeno.oq.bob bob;
    private com.bytedance.adsdk.ugeno.oq.bob csi;
    private final String dgq;
    private com.bytedance.adsdk.ugeno.oq.bob fou;
    private JSONArray mxq;
    private com.bytedance.sdk.openadsdk.core.widget.csi nn;
    private boolean nze;
    private final Context rjo;
    private boolean suf;
    private final uml syt;
    private JSONObject ubx;
    private final JSONObject vvw;
    private boolean wki;
    private int kq = -1;
    private int oq = -1;
    private final String rhi = "UGenSwiperEvent";

    public csi(Context context, uml umlVar, String str, JSONObject jSONObject) {
        this.rjo = context;
        this.syt = umlVar;
        this.dgq = str;
        this.vvw = jSONObject;
    }

    public JSONObject fou() {
        return this.ubx;
    }

    public void bob() {
        int i;
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.csi;
        if (!(bobVar instanceof com.bytedance.adsdk.ugeno.bob) || (i = this.kq) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.bob) bobVar).kq(i + 1);
    }

    public void oq() {
        int i;
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.csi;
        if (!(bobVar instanceof com.bytedance.adsdk.ugeno.bob) || (i = this.kq) == -1) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.bob) bobVar).kq(i - 1);
    }

    public void kq(com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi = bobVar.csi("swiperLayout");
        this.csi = bobVarCsi;
        if (bobVarCsi instanceof com.bytedance.adsdk.ugeno.bob) {
            this.mxq = this.vvw.optJSONArray("dpa_data");
            this.bob = bobVar.csi("swiperLeftArrow");
            this.fou = bobVar.csi("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.bob) this.csi).kq(new com.bytedance.adsdk.ugeno.rhi.bob() { // from class: com.bytedance.sdk.openadsdk.core.ubx.rhi.csi.1
                @Override // com.bytedance.adsdk.ugeno.rhi.bob
                public void kq(boolean z2, int i) {
                }

                @Override // com.bytedance.adsdk.ugeno.rhi.bob
                public void kq(boolean z2, int i, float f, int i2) {
                }

                @Override // com.bytedance.adsdk.ugeno.rhi.bob
                public void kq(boolean z2, int i, int i2, boolean z3, boolean z4) {
                    csi.this.oq = i;
                    csi.this.kq = i2;
                    csi.this.wki = z2;
                    csi.this.suf = z3;
                    csi.this.nze = z4;
                    csi.this.kq(z2, z3, z4);
                    csi.this.kq(i);
                }
            });
        }
    }

    public void kq() {
        kq(this.wki, this.suf, this.nze);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2, boolean z3, boolean z4) {
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.bob;
        if (bobVar == null || this.fou == null) {
            return;
        }
        View viewUbx = bobVar.ubx();
        View viewUbx2 = this.fou.ubx();
        JSONArray jSONArray = this.mxq;
        if (jSONArray != null && jSONArray.length() == 1) {
            viewUbx.setVisibility(8);
            viewUbx2.setVisibility(8);
            return;
        }
        if (z2) {
            return;
        }
        if (z3) {
            if (viewUbx instanceof TextView) {
                kq((TextView) viewUbx, 90);
            }
            if (viewUbx2 instanceof TextView) {
                kq((TextView) viewUbx2, 255);
                return;
            }
            return;
        }
        if (z4) {
            if (viewUbx instanceof TextView) {
                kq((TextView) viewUbx, 255);
            }
            if (viewUbx2 instanceof TextView) {
                kq((TextView) viewUbx2, 90);
                return;
            }
            return;
        }
        if (viewUbx instanceof TextView) {
            kq((TextView) viewUbx, 255);
        }
        if (viewUbx2 instanceof TextView) {
            kq((TextView) viewUbx2, 255);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("index", i);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.fou.bob.oq(this.syt, this.dgq, "carousel_show", jSONObject);
    }

    private void kq(TextView textView, int i) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void kq(com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        this.nn = csiVar;
    }

    public boolean kq(wki wkiVar) {
        JSONObject jSONObjectOptJSONObject;
        this.ubx = null;
        int i = this.oq;
        if (i != -1 && i != 0) {
            try {
                JSONObject jSONObjectBob = wkiVar.bob();
                if (jSONObjectBob != null && (jSONObjectOptJSONObject = jSONObjectBob.optJSONObject("related_dpa_click")) != null) {
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("enableOpenExternalUrl");
                    int iOptInt = jSONObjectOptJSONObject.optInt("landingStyle");
                    if (zOptBoolean && iOptInt != -1) {
                        if (this.mxq != null) {
                            String strKq = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectOptJSONObject.optString("url"), this.mxq.optJSONObject(this.oq));
                            String strKq2 = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectOptJSONObject.optString("fallback_url"), this.mxq.optJSONObject(this.oq));
                            jSONObjectOptJSONObject.put("url", strKq);
                            jSONObjectOptJSONObject.put("fallback_url", strKq2);
                            kq(jSONObjectOptJSONObject, this.mxq.optJSONObject(this.oq));
                        }
                        kq(jSONObjectOptJSONObject, wkiVar.kq().ubx());
                        return true;
                    }
                    return false;
                }
            } catch (Throwable th) {
                fax.bob("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    private void kq(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null || jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("clickInfo");
        this.ubx = jSONObjectOptJSONObject;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    this.ubx.putOpt(next, com.bytedance.adsdk.ugeno.bob.oq.kq((String) this.ubx.opt(next), jSONObject2));
                } catch (Throwable unused) {
                }
            }
            try {
                jSONObject.putOpt("clickInfo", this.ubx);
            } catch (Throwable unused2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x001f  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    private boolean kq(int i, String str, String str2) {
        if (i == 1) {
            if (!wcx.kq(str)) {
                return false;
            }
        } else if (i != 2) {
            if (i == 3) {
                if (!wcx.kq(str)) {
                    return false;
                }
            }
        } else if ((TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) || !wcx.kq(str2)) {
            return false;
        }
        return true;
    }

    private void kq(JSONObject jSONObject, View view) {
        if (kq(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            com.bytedance.sdk.openadsdk.core.wcx.kq(kq(view), this.rjo instanceof Activity, jSONObject, this.syt, this.dgq, wol.kq(this.dgq), null, this.nn);
        }
    }

    private Context kq(View view) {
        Activity activityKq = view != null ? com.bytedance.sdk.component.utils.oq.kq(view) : null;
        return activityKq == null ? this.rjo : activityKq;
    }
}
