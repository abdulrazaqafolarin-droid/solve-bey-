package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.dgq.dgq;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.syt;
import com.bytedance.sdk.openadsdk.core.model.uml;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends bob {
    private boolean nze;
    private com.bytedance.sdk.openadsdk.component.dgq.oq suf;
    private final com.bytedance.sdk.openadsdk.component.rhi.oq wki;

    public oq(Activity activity, uml umlVar, FrameLayout frameLayout, kq kqVar, int i, boolean z2, com.bytedance.sdk.openadsdk.component.syt.kq kqVar2, com.bytedance.sdk.openadsdk.component.rhi.oq oqVar) {
        super(activity, umlVar, frameLayout, kqVar, i, z2, kqVar2);
        this.wki = oqVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void csi() {
        com.bytedance.sdk.openadsdk.component.dgq.oq oqVar = this.suf;
        if (oqVar != null) {
            oqVar.wcx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public int fou() {
        return this.suf.getDynamicShowType();
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void bob() {
        super.bob();
        com.bytedance.sdk.openadsdk.component.dgq.oq oqVar = this.suf;
        if (oqVar != null) {
            oqVar.vvw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void oq() {
        this.suf.gm();
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void kq(ViewGroup viewGroup) {
        Pair<Float, Float> pairKq = com.bytedance.sdk.openadsdk.core.dgq.kq.kq.kq(this.kq.getWindow(), this.rjo);
        com.bytedance.sdk.openadsdk.component.dgq.oq oqVar = new com.bytedance.sdk.openadsdk.component.dgq.oq(this.kq, this.oq, new AdSlot.Builder().setCodeId(String.valueOf(this.oq.tt())).setExpressViewAcceptedSize(((Float) pairKq.first).floatValue(), ((Float) pairKq.second).floatValue()).build(), "open_ad", this.csi, this.wki, this.vvw);
        this.suf = oqVar;
        oqVar.setTopListener(this.csi);
        this.suf.setExpressVideoListenerProxy(this.csi);
        this.suf.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.oq.1
            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                oq.this.csi.fou();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                if (oq.this.suf.mq()) {
                    oq.this.nze = true;
                    oq oqVar2 = oq.this;
                    oq.super.kq((ViewGroup) oqVar2.fou);
                    oq.super.kq();
                    oq.super.oq();
                    return;
                }
                if (oq.this.oq.fgm()) {
                    oq.this.csi.bob();
                    return;
                }
                oq oqVar3 = oq.this;
                if (!oqVar3.bob) {
                    oqVar3.csi.bob();
                } else if (!oqVar3.kq(oqVar3.suf.getVideoFrameLayout())) {
                    oq.this.csi.fou();
                } else {
                    oq.this.suf.setVideoManager(oq.this.rjo());
                    oq.this.csi.bob();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }
        });
        this.oq.gm(1);
        this.fou.addView(this.suf, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void kq() {
        dgq dgqVarKq = com.bytedance.sdk.openadsdk.component.kq.oq.kq(this.oq, this.kq, this.vvw, this.suf);
        dgqVarKq.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.oq.2
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                oq.this.csi.csi();
            }
        });
        this.suf.setClickListener(dgqVarKq);
        syt sytVarOq = com.bytedance.sdk.openadsdk.component.kq.oq.oq(this.oq, this.kq, this.vvw, this.suf);
        this.suf.setClickCreativeListener(sytVarOq);
        sytVarOq.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.oq.3
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                oq.this.csi.csi();
            }
        });
        this.suf.setBackupListener(new com.bytedance.sdk.component.adexpress.oq.bob() { // from class: com.bytedance.sdk.openadsdk.component.oq.4
            @Override // com.bytedance.sdk.component.adexpress.oq.bob
            public boolean kq(ViewGroup viewGroup, int i) {
                StringBuilder sb = new StringBuilder("isUseBackup() called with: view = [");
                sb.append(viewGroup);
                sb.append("], errCode = [");
                sb.append(i);
                sb.append("]");
                try {
                    ((fax) viewGroup).fax();
                    new com.bytedance.sdk.openadsdk.component.dgq.kq(oq.this.kq).kq((fax) oq.this.suf);
                    return true;
                } catch (Exception e) {
                    Log.e("AppOpenAdExpressManager", "", e);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public void kq(int i, boolean z2) {
        super.kq(i, z2);
        com.bytedance.sdk.openadsdk.component.dgq.oq oqVar = this.suf;
        if (oqVar != null) {
            oqVar.setTime(String.valueOf(i), (int) (this.vvw.bob() / 1000), i, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.bob
    public JSONObject kq(JSONObject jSONObject) {
        return this.suf.kq(jSONObject, this.oq);
    }

    public void kq(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.dgq.oq oqVar = this.suf;
        if (oqVar != null) {
            oqVar.kq(j, j2);
        }
    }
}
