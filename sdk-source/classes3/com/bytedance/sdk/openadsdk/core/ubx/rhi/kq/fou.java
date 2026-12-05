package com.bytedance.sdk.openadsdk.core.ubx.rhi.kq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.dgq.nb;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends rjo {
    private static Boolean ebt;
    private final oq ou;

    public fou(Context context, uml umlVar, boolean z2, com.bytedance.sdk.openadsdk.core.ubx.rhi.kq kqVar, ViewGroup viewGroup, float f, float f2, boolean z3, String str) {
        super(context, umlVar, z2, kqVar, viewGroup);
        this.ou = oq.kq.kq(umlVar, kqVar);
        this.jhe = str;
        kq(f, f2, z3, umlVar, str);
    }

    private void kq(float f, float f2, boolean z2, uml umlVar, String str) {
        JSONObject jSONObjectKq = com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(f, f2, z2, umlVar, str);
        this.nb = jSONObjectKq;
        if (jSONObjectKq == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObjectKq.optJSONObject("xSize");
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.put("imageModeRatio", vvw());
            }
            JSONObject jSONObjectOptJSONObject2 = this.nb.optJSONObject("xAdInfo");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.put("isVideoImageMode", uml.csi(this.csi));
                jSONObjectOptJSONObject2.put("feed_draw_purePlayable", wki());
                jSONObjectOptJSONObject2.put("isFeedDraw", suf());
            }
            oq oqVar = this.ou;
            if (oqVar != null) {
                oqVar.kq(this.nb);
            }
        } catch (Exception unused) {
        }
    }

    private boolean suf() {
        uml umlVar = this.csi;
        if (umlVar == null) {
            return false;
        }
        int iUc = umlVar.uc();
        boolean z2 = iUc == 7 || iUc == 8;
        int iUi = this.csi.ui();
        return z2 && (iUi == 43 || iUi == 44);
    }

    private boolean wki() {
        return this.csi != null && suf() && ha.bob(this.csi);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou, com.bytedance.sdk.component.adexpress.oq.fou
    public int bob() {
        return 1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo, com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public com.bytedance.adsdk.ugeno.oq.bob syt() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return null;
        }
        return bobVar.rjo("VideoV3");
    }

    public float vvw() {
        uml umlVar = this.csi;
        if (umlVar == null) {
            return 1.0f;
        }
        int iPcj = umlVar.pcj();
        if (iPcj == 3) {
            return 1.91f;
        }
        if (iPcj == 5) {
            return 1.78f;
        }
        if (iPcj == 15 || iPcj == 173) {
            return 0.5625f;
        }
        if (iPcj == 33 || iPcj == 50) {
            return 1.0f;
        }
        if (iPcj == 1010) {
            return 1.2f;
        }
        if (iPcj == 1011) {
            return 6.4f;
        }
        return iPcj == 1012 ? 3.2f : 1.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo, com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public JSONObject kq() {
        oq oqVar = this.ou;
        if (oqVar != null) {
            try {
                return new JSONObject(oqVar.kq());
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo
    public JSONObject kq(ktb ktbVar) {
        oq oqVar = this.ou;
        if (oqVar != null) {
            return oqVar.oq();
        }
        return null;
    }

    public static boolean kq(String str) {
        if (ebt == null) {
            ebt = Boolean.valueOf(com.bytedance.sdk.openadsdk.jhe.kq.kq("express_backup_type", 0) == 1);
        }
        return ebt.booleanValue() && (TextUtils.equals(str, "fullscreen_interstitial_ad") || TextUtils.equals(str, "rewarded_video") || nb.oq(str));
    }
}
