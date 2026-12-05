package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rhi {

    @NonNull
    private kq kq;
    private boolean oq;

    public rhi(kq kqVar) {
        this.kq = kqVar;
    }

    private void oq() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        kq kqVar = this.kq;
        Activity activity = kqVar.yyl;
        uml umlVar = kqVar.oq;
        String str = kqVar.csi;
        com.bytedance.sdk.openadsdk.core.dgq.dgq dgqVar = new com.bytedance.sdk.openadsdk.core.dgq.dgq(activity, umlVar, str, wol.kq(str)) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.3
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                super.kq(view, f, f2, f3, f4, sparseArray, z2);
            }
        };
        dgqVar.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.4
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                rhi.this.kq.wol.xn();
            }
        });
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        kq kqVar2 = this.kq;
        if (kqVar2.hlh && (sytVar = kqVar2.aq) != null) {
            int i = sytVar.ubx + 1;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
        }
        dgqVar.kq(map);
        kq kqVar3 = this.kq;
        Activity activity2 = kqVar3.yyl;
        uml umlVar2 = kqVar3.oq;
        String str2 = kqVar3.csi;
        com.bytedance.sdk.openadsdk.core.dgq.syt sytVar2 = new com.bytedance.sdk.openadsdk.core.dgq.syt(activity2, umlVar2, str2, wol.kq(str2)) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.5
            @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                HashMap map2 = new HashMap();
                map2.put("duration", Long.valueOf(rhi.this.kq.mq.vvw()));
                if (rhi.this.kq.aq != null) {
                    rhi.this.kq.aq.kq(map2, f, f2);
                }
                kq(map2);
                super.kq(view, f, f2, f3, f4, sparseArray, z2);
            }
        };
        sytVar2.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.6
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i2) {
                rhi.this.kq.wol.xn();
            }
        });
        HashMap map2 = new HashMap();
        map2.put("click_scence", 1);
        sytVar2.kq(map2);
        this.kq.nb.kq(dgqVar, sytVar2);
    }

    public void kq(float[] fArr) {
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar;
        this.oq = true;
        Arrays.toString(fArr);
        AdSlot adSlotBuild = new AdSlot.Builder().setCodeId(String.valueOf(this.kq.oq.tt())).setExpressViewAcceptedSize(fArr[0], fArr[1]).build();
        kq kqVar = this.kq;
        kqVar.nb.kq(adSlotBuild, kqVar.xn.nze);
        kq kqVar2 = this.kq;
        vvw vvwVar = kqVar2.ktb;
        if (vvwVar != null && (dgqVar = kqVar2.nb) != null) {
            vvwVar.kq(dgqVar.kq());
        }
        this.kq.nb.kq(new com.bytedance.sdk.openadsdk.core.dgq.nze() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.1
            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public long bob() {
                return rhi.this.kq.mq.wki();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public int csi() {
                if (rhi.this.kq.nb.bob()) {
                    return 4;
                }
                if (rhi.this.kq.nb.fou()) {
                    return 5;
                }
                if (rhi.this.kq.mq.nn()) {
                    return 1;
                }
                if (rhi.this.kq.mq.rhi()) {
                    return 2;
                }
                rhi.this.kq.mq.dgq();
                return 3;
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public long fou() {
                return rhi.this.kq.mq.kq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq(boolean z2, String str) {
                if (rhi.this.kq.syw != z2) {
                    rhi.this.kq.ktb.kq(str);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public boolean oq(JSONObject jSONObject) {
                return com.bytedance.sdk.openadsdk.component.reward.oq.kq(rhi.this.kq);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void rhi() {
                rhi.this.kq.rs.kq(rhi.this.kq.xk);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void oq() {
                if (rhi.this.kq.xn == null || rhi.this.kq.xn.nn() == null) {
                    return;
                }
                rhi.this.kq.xn.nn().performClick();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq() {
                rhi.this.kq.ktb.fou();
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq(String str, JSONObject jSONObject) {
                if (rhi.this.kq == null || rhi.this.kq.wol == null) {
                    return;
                }
                rhi.this.kq.wol.kq(str, jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void oq(int i) {
                rhi.this.kq.rz = i;
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public boolean kq(JSONObject jSONObject) {
                if (rhi.this.kq == null || rhi.this.kq.mq == null) {
                    return false;
                }
                return rhi.this.kq.mq.kq(jSONObject);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq(int i) {
                if (i != 1) {
                    if (i == 2) {
                        rhi.this.kq.mq.wf();
                        return;
                    }
                    if (i == 3) {
                        rhi.this.kq.mq.kq(rhi.this.kq.wol);
                        return;
                    } else if (i == 4) {
                        rhi.this.kq.mq.wcx();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                if (rhi.this.kq.mq.rhi() || rhi.this.kq.mq.dgq()) {
                    return;
                }
                rhi.this.kq.wol.kq(0L, false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq(int i, String str) {
                rhi.this.kq.mq.kq(i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.dgq.nze
            public void kq(int i, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
                rhi.this.kq.xn.kq(i, sufVar);
            }
        });
        this.kq.nb.kq(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.2
            @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
            public void onAdClicked() {
                if (rhi.this.kq == null || rhi.this.kq.oq == null || !rhi.this.kq.oq.rn()) {
                    return;
                }
                rhi.this.kq.wol.xn();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderFail(View view, String str, int i) {
                boolean z2 = -1024 == i;
                rhi.this.kq.kq(i, str, z2 ? 1002 : 1001);
                rhi.this.kq.ebt.kq();
                if (z2) {
                    return;
                }
                if (!rhi.this.kq.oq.wk()) {
                    rhi.this.kq.fgm.kq(true);
                    rhi.this.kq.fgm.csi();
                }
                rhi.this.kq.nb.csi().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rhi.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        rhi.this.kq.xk.kq(false, false, false, 90);
                    }
                });
                rhi.this.kq.xn.wki();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onRenderSuccess(View view, float f, float f2) {
                fax faxVar;
                if (!rhi.this.kq.oq.wk()) {
                    if (rhi.this.kq.nb.dgq()) {
                        rhi.this.kq.xk.kq(true);
                        rhi.this.kq.mq.fou(false);
                    } else {
                        rhi.this.kq.mq.fou(true);
                    }
                    rhi.this.kq.xn.kq(8);
                    rhi.this.kq.fgm.kq(true);
                    rhi.this.kq.fgm.csi();
                    if (rhi.this.kq.nb.dgq()) {
                        rhi.this.kq.nb.oq().setBackgroundColor(-16777216);
                        rhi.this.kq.xk.kq(rhi.this.kq.xn.rhi());
                    } else if (rhi.this.kq.oq.job() != null && rhi.this.kq.xk.kq()) {
                        rhi.this.kq.pfu = true;
                    }
                }
                rhi.this.kq.xk.uml();
                if (fax.bob(rhi.this.kq.oq) && (faxVar = rhi.this.kq.xn.nze) != null) {
                    faxVar.bob();
                }
                rhi.this.kq.xn.wki();
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdDismissed() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
            public void onAdShow(View view, int i) {
            }
        });
        oq();
        FrameLayout.LayoutParams layoutParams = (this.kq.oq.wk() || com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.kq.oq.mz()) || fax.bob(this.kq.oq)) ? new FrameLayout.LayoutParams(-1, -1) : new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.kq.xn.rhi().addView(this.kq.nb.kq(), layoutParams);
        if (!this.kq.nb.dgq()) {
            this.kq.xk.kq(false);
        }
        this.kq.nb.suf();
    }

    public void kq(uml umlVar) {
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.kq.nb;
        if (dgqVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq = dgqVar.kq();
            ViewParent parent = bobVarKq.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(bobVarKq);
            }
            this.kq.xn.rhi().addView(bobVarKq);
            if (!this.kq.nb.dgq()) {
                this.kq.xk.kq(false);
            }
            this.kq.nb.kq(umlVar);
            oq();
        }
    }

    public boolean kq() {
        return this.oq;
    }

    public void kq(@NonNull kq kqVar) {
        this.kq = kqVar;
    }
}
