package com.bytedance.sdk.openadsdk.core.widget;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.openadsdk.core.ebt;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wcx implements com.bytedance.sdk.openadsdk.core.dgq.nze, ebt, com.bytedance.sdk.openadsdk.core.ubx.bob.fou.kq, com.bytedance.sdk.openadsdk.core.ubx.bob.kq {
    private final com.bytedance.sdk.openadsdk.core.ubx.bob.oq bob;
    private final com.bytedance.sdk.openadsdk.core.bob.kq csi;
    private final com.bytedance.sdk.openadsdk.core.rhi.bob fou;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
    private boolean nn;
    private final kq oq;
    private wf rhi;
    private int syt;
    private boolean ubx;
    private int rjo = 0;
    private int dgq = 1;

    public interface kq {
        void bob();

        void csi();

        int fou();

        void kq();

        void oq();

        void rhi();
    }

    public wcx(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, kq kqVar2) {
        this.kq = kqVar;
        this.oq = kqVar2;
        this.fou = new com.bytedance.sdk.openadsdk.core.rhi.bob(kqVar.yyl) { // from class: com.bytedance.sdk.openadsdk.core.widget.wcx.1
            @Override // android.view.View
            public void onWindowFocusChanged(boolean z2) {
                super.onWindowFocusChanged(z2);
                wcx.this.kq(z2);
            }
        };
        com.bytedance.sdk.openadsdk.core.ubx.bob.oq oqVar = new com.bytedance.sdk.openadsdk.core.ubx.bob.oq(kqVar.bss, kqVar.oq, true);
        this.bob = oqVar;
        oqVar.kq((com.bytedance.sdk.openadsdk.core.dgq.nze) this);
        oqVar.kq((com.bytedance.sdk.openadsdk.core.ubx.bob.kq) this);
        com.bytedance.sdk.openadsdk.core.ubx.bob.bob bobVarKq = oqVar.kq();
        if (bobVarKq instanceof com.bytedance.sdk.openadsdk.core.ubx.bob.fou) {
            com.bytedance.sdk.openadsdk.core.ubx.bob.fou fouVar = (com.bytedance.sdk.openadsdk.core.ubx.bob.fou) bobVarKq;
            fouVar.kq((com.bytedance.sdk.openadsdk.core.ubx.bob.fou.kq) this);
            wf wfVarCsi = fouVar.csi();
            this.rhi = wfVarCsi;
            if (wfVarCsi != null) {
                wfVarCsi.kq((ebt) this);
                this.rhi.oq(kqVar.oq.csi());
            }
        }
        Context context = kqVar.bss;
        uml umlVar = kqVar.oq;
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar3 = new com.bytedance.sdk.openadsdk.core.bob.kq(context, umlVar, umlVar.csi(), wol.oq(kqVar.oq));
        this.csi = kqVar3;
        kqVar3.kq(com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(com.bytedance.sdk.openadsdk.core.sns.kq(), kqVar.oq.csi()));
        HashMap map = new HashMap();
        if (ha.oq(kqVar.oq)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 2);
        }
        kqVar3.kq(map);
    }

    private void nn() {
        this.rjo++;
        kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.bob();
        }
        kq(true);
        wf wfVar = this.rhi;
        if (wfVar != null) {
            wfVar.kq("popupDidShow", (JSONObject) null);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            kq kqVar2 = this.oq;
            if (kqVar2 != null) {
                jSONObject2.put("click_countdown_remaining", Math.max(kqVar2.fou(), 0));
            }
            jSONObject2.put("popup_sequence", this.rjo);
            jSONObject.put("pag_json_data", jSONObject2.toString());
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.fax.bob("UserIdleAskDialog", e.getMessage());
        }
        uml umlVar = this.kq.oq;
        com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, umlVar.csi(), "show_popup", jSONObject);
    }

    private boolean ubx() {
        return this.fou.isAttachedToWindow() && this.fou.getVisibility() == 0;
    }

    private void vvw() {
        this.fou.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public long bob() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public int csi() {
        return 0;
    }

    public boolean dgq() {
        if (this.nn || !ubx()) {
            return false;
        }
        n_();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public long fou() {
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public void n_() {
        if (this.nn || !ubx()) {
            return;
        }
        vvw();
        kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.oq();
        }
        kq(false);
        wf wfVar = this.rhi;
        if (wfVar != null) {
            wfVar.kq("popupDidDismiss", (JSONObject) null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public int o_() {
        kq kqVar = this.oq;
        if (kqVar != null) {
            return kqVar.fou();
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public void p_() {
        kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.csi();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public void q_() {
        kq kqVar = this.oq;
        if (kqVar != null) {
            kqVar.rhi();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public void r_() {
        this.dgq = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.fou.kq
    public void rjo() {
        if (this.syt != 1) {
            return;
        }
        this.syt = 3;
        View viewBob = this.bob.bob();
        if (viewBob != null) {
            ViewGroup viewGroup = (ViewGroup) viewBob.getParent();
            if (viewGroup != null) {
                if (viewGroup == this.fou) {
                    return;
                } else {
                    viewGroup.removeView(viewBob);
                }
            }
            if (this.fou != null) {
                viewBob.setVisibility(0);
                this.fou.addView(viewBob, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public void syt() {
        this.nn = true;
        ViewParent parent = this.fou.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.fou);
        }
        com.bytedance.sdk.openadsdk.core.ubx.bob.oq oqVar = this.bob;
        if (oqVar != null) {
            oqVar.fou();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void oq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public boolean oq(JSONObject jSONObject) {
        return false;
    }

    private boolean oq(Activity activity) {
        if (!this.fou.isAttachedToWindow()) {
            Window window = activity.getWindow();
            if (window == null) {
                this.ubx = false;
                return false;
            }
            this.ubx = true;
            window.addContentView(this.fou, new WindowManager.LayoutParams(-1, -1));
        }
        this.fou.setVisibility(0);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(int i, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(boolean z2, String str) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public boolean kq(JSONObject jSONObject) {
        return false;
    }

    public void kq(ViewGroup viewGroup) {
        View viewBob = this.bob.bob();
        if (viewBob == null) {
            return;
        }
        viewBob.setVisibility(4);
        viewGroup.addView(viewBob, new ViewGroup.LayoutParams(-1, -1));
        this.bob.oq();
        this.syt = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2) {
        com.bytedance.sdk.openadsdk.core.ubx.bob.bob bobVarKq = this.bob.kq();
        if (bobVarKq instanceof com.bytedance.sdk.openadsdk.core.ubx.bob.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.bob.fou) bobVarKq).kq(z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void kq(String str, JSONObject jSONObject) {
        kq kqVar;
        if (!"skipToNextAd".equals(str) || (kqVar = this.oq) == null) {
            return;
        }
        kqVar.kq();
    }

    public boolean kq(Activity activity) {
        if (!this.nn && activity != null && !activity.isFinishing()) {
            if (this.syt == 3 && this.dgq == 2) {
                if (this.fou.isAttachedToWindow() && this.fou.getVisibility() == 0) {
                    return true;
                }
                if (oq(activity)) {
                    nn();
                    return true;
                }
            }
            try {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("webview_status", this.syt);
                jSONObject.put("js_finish", this.dgq);
                jSONObject.put("has_window", this.ubx ? 1 : 0);
                map.put("pag_json_data", jSONObject.toString());
                uml umlVar = this.kq.oq;
                com.bytedance.sdk.openadsdk.fou.bob.kq("show_popup_fail", umlVar, umlVar.csi(), map);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ebt
    public void m_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
    public void rhi() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.kq
    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        if (i == 2) {
            com.bytedance.sdk.openadsdk.core.model.mxq mxqVar = (com.bytedance.sdk.openadsdk.core.model.mxq) bobVar;
            String str = mxqVar.rjo;
            if (mxqVar.vvw > 0) {
                nz.kq(true);
            }
            this.csi.kq(str);
            this.csi.kq(view, mxqVar.kq, mxqVar.oq, mxqVar.bob, mxqVar.fou, mxqVar.nn, mxqVar.ubx);
            this.kq.wol.qip();
            nz.kq(false);
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.kq.oq, 9);
        }
    }
}
