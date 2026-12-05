package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.R;
import android.annotation.SuppressLint;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    private final com.bytedance.sdk.openadsdk.core.bob.csi bob;
    private final kq kq;
    private final com.bytedance.sdk.openadsdk.core.bob.oq oq;

    public nn(kq kqVar) {
        this.kq = kqVar;
        this.bob = kq(kqVar, kqVar.oq);
        this.oq = new com.bytedance.sdk.openadsdk.core.bob.oq(kqVar.yyl, kqVar.oq, kqVar.csi, kqVar.fou ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nn.1
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                try {
                    nn.this.kq(view, f, f2, f3, f4, sparseArray, this.rs, this.ebt, this.ibd);
                } catch (Exception e) {
                    fax.bob("TTAD.RFReportManager", "onClickReport error :" + e.getMessage());
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(nn.this.kq.oq, 9);
                nn.this.kq.mq.wee();
            }
        };
    }

    private boolean dgq() {
        uml umlVar = this.kq.oq;
        return umlVar != null && umlVar.ju() == 1;
    }

    private JSONObject nn() {
        try {
            long jJhe = this.kq.mq.jhe();
            int iUml = this.kq.mq.uml();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jJhe);
                jSONObject.put("percent", iUml);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    private boolean rjo() {
        kq kqVar = this.kq;
        if (kqVar == null) {
            return true;
        }
        com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
        boolean z2 = sytVar != null && sytVar.tvh().ou();
        kq kqVar2 = this.kq;
        boolean z3 = kqVar2.ls;
        com.bytedance.sdk.openadsdk.activity.syt sytVar2 = kqVar2.aq;
        return z2 && !z3 && (sytVar2 != null && !sytVar2.pms());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject syt() {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        kq kqVar = this.kq;
        if (!kqVar.hlh || (sytVar = kqVar.aq) == null) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.fou.bob.kq(sytVar.ubx + 1);
        } catch (Throwable unused) {
            return null;
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public com.bytedance.sdk.openadsdk.core.bob.csi bob() {
        com.bytedance.sdk.openadsdk.component.reward.top.bob bobVar;
        this.bob.kq(this.kq.yyl.findViewById(R.id.content));
        if (this.kq.jhe.bob() != null) {
            this.bob.kq(this.kq.jhe.bob());
        }
        this.kq.uml.kq(this.bob);
        this.bob.kq(new com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nn.3
            @Override // com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq
            public long getVideoProgress() {
                return nn.this.kq.mq.vvw();
            }
        });
        com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar = this.kq.xn;
        com.bytedance.sdk.openadsdk.core.bob.csi csiVar = this.bob;
        ubxVar.kq(csiVar, csiVar, this.oq);
        this.kq.wf.kq(this.bob);
        if (com.bytedance.sdk.openadsdk.core.model.fax.vvw(this.kq.oq) && (bobVar = this.kq.ktb.kq) != null && bobVar.getITopLayout() != null) {
            bss.kq(this.kq.ktb.kq.getITopLayout(), (View.OnClickListener) this.oq, "LandPage#TopLayoutEmptyClick");
        }
        return this.bob;
    }

    public com.bytedance.sdk.openadsdk.core.bob.csi csi() {
        return this.bob;
    }

    public com.bytedance.sdk.openadsdk.core.bob.oq fou() {
        return this.oq;
    }

    public void rhi() {
        JSONObject jSONObject = new JSONObject();
        int i = 1;
        try {
            if (this.kq.dgq.get()) {
                if (!this.kq.fgm.bob()) {
                    if (this.kq.zfx.fou()) {
                        i = 3;
                    } else {
                        i = this.kq.fgm.fou() ? 2 : 0;
                    }
                }
                jSONObject.put("endcard_content", i);
            } else {
                jSONObject.put("endCardNotShow", 1);
            }
        } catch (JSONException unused) {
        }
        kq kqVar = this.kq;
        com.bytedance.sdk.openadsdk.fou.bob.oq(kqVar.oq, kqVar.csi, "click_close", jSONObject);
    }

    public void oq() {
        if (rjo()) {
            return;
        }
        uml umlVar = this.kq.oq;
        if (umlVar == null || !umlVar.syw()) {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = false;
            int iUbx = -1;
            try {
                if (this.kq.oq.rhi()) {
                    kq kqVar = this.kq;
                    if (kqVar.nb != null && kqVar.oq.fm() == 2) {
                        jSONObject.put("dynamic_show_type", this.kq.nb.ubx());
                        this.kq.nb.kq(jSONObject);
                        iUbx = this.kq.nb.ubx();
                        z2 = true;
                    }
                }
                View viewFindViewById = this.kq.yyl.findViewById(R.id.content);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, viewFindViewById.getWidth());
                jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, viewFindViewById.getHeight());
                jSONObject2.put("alpha", viewFindViewById.getAlpha());
                jSONObject.put("root_view", jSONObject2.toString());
            } catch (Throwable th) {
                fax.kq("TTAD.RFReportManager", "reportShowWhenBindVideoAd error", th);
            }
            kq(jSONObject, syt(), z2, iUbx, false);
        }
    }

    public void kq() {
        uml umlVar;
        if (rjo() || (umlVar = this.kq.oq) == null || umlVar.syw()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectSyt = syt();
        boolean z2 = false;
        int iUbx = -1;
        try {
            if (this.kq.bob()) {
                if (jSONObjectSyt == null) {
                    jSONObjectSyt = new JSONObject();
                }
                int iKq = this.kq.kq();
                if (1001 == iKq) {
                    jSONObject.put("dynamic_show_type", iKq + this.kq.oq());
                } else {
                    jSONObject.put("dynamic_show_type", iKq);
                }
            } else if (this.kq.oq.rhi()) {
                kq kqVar = this.kq;
                if (kqVar.nb != null && kqVar.oq.fm() == 2) {
                    jSONObject.put("dynamic_show_type", this.kq.nb.ubx());
                    this.kq.nb.kq(jSONObject);
                    iUbx = this.kq.nb.ubx();
                    z2 = true;
                }
            }
        } catch (JSONException e) {
            Log.e("TTAD.RFReportManager", "Inject render fail info to pagJsonData failed", e);
        }
        kq(jSONObject, jSONObjectSyt, z2, iUbx, true);
    }

    public void bob(boolean z2) {
        kq kqVar = this.kq;
        if (kqVar != null && z2 && kqVar.oq.bz() && !this.kq.oq.ibd()) {
            this.kq.oq.rhi(true);
            kq kqVar2 = this.kq;
            uml umlVar = kqVar2.oq;
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, kqVar2.csi, umlVar.blz());
        }
    }

    public void oq(boolean z2) {
        uml umlVar;
        kq kqVar = this.kq;
        if (kqVar == null) {
            return;
        }
        if (!z2 && kqVar.qip > 0 && (umlVar = kqVar.oq) != null && umlVar.syw()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.kq.qip);
            kq kqVar2 = this.kq;
            com.bytedance.sdk.openadsdk.fou.bob.kq(strValueOf, kqVar2.oq, kqVar2.csi, kqVar2.mq.csi());
            this.kq.qip = 0L;
        } else {
            this.kq.qip = SystemClock.elapsedRealtime();
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.kq.oq, z2 ? 4 : 8);
        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(this.kq.oq, z2 ? 4 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(JSONObject jSONObject, JSONObject jSONObject2, boolean z2, int i, boolean z3) {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        kq kqVar = this.kq;
        uml umlVar = kqVar.oq;
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, kqVar.csi, jSONObject, jSONObject2);
        this.kq.wol.nn();
        if (!z2) {
            i = -1;
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq kqVar2 = new com.bytedance.sdk.openadsdk.ou.oq.csi.kq(i);
        kq(kqVar2);
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.kq.yyl.findViewById(R.id.content), umlVar, kqVar2);
        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(umlVar);
        if (!z3 || (fouVarOvs = umlVar.ovs()) == null) {
            return;
        }
        fouVarOvs.kq().kq(0L);
    }

    private void oq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, int i, int i2, int i3) {
        uml umlVar;
        if (!dgq() || (umlVar = this.kq.oq) == null || view == null) {
            return;
        }
        boolean z2 = com.bytedance.sdk.openadsdk.core.model.fax.vvw(umlVar) && (view instanceof TopLayoutDislike2) && this.kq.ktb.kq.getITopLayout() == view;
        int id = view.getId();
        if (z2 || id == com.bytedance.sdk.openadsdk.utils.mxq.rjo || id == com.bytedance.sdk.openadsdk.utils.mxq.rhi || id == com.bytedance.sdk.openadsdk.utils.mxq.csi || id == com.bytedance.sdk.openadsdk.utils.mxq.fou || id == com.bytedance.sdk.openadsdk.utils.mxq.suf || id == com.bytedance.sdk.openadsdk.utils.mxq.vd || id == com.bytedance.sdk.openadsdk.utils.mxq.wcx || id == 520093705 || id == com.bytedance.sdk.openadsdk.utils.mxq.wki || id == 520093707 || id == com.bytedance.sdk.openadsdk.utils.mxq.dgq) {
            int iNn = bss.nn(com.bytedance.sdk.openadsdk.core.sns.kq());
            com.bytedance.sdk.openadsdk.core.model.vvw vvwVarKq = new com.bytedance.sdk.openadsdk.core.model.vvw.kq().rhi(f).csi(f2).fou(f3).bob(f4).oq(System.currentTimeMillis()).kq(0L).kq(bss.kq(this.kq.xn.ubx())).oq(bss.bob(this.kq.xn.ubx())).fou(i2).csi(i3).rhi(i).kq(sparseArray).oq(com.bytedance.sdk.openadsdk.core.dgq.oq().kq() ? 1 : 2).bob(iNn).kq(bss.syt(com.bytedance.sdk.openadsdk.core.sns.kq())).oq(bss.dgq(com.bytedance.sdk.openadsdk.core.sns.kq())).kq();
            HashMap map = new HashMap();
            map.put("duration", Long.valueOf(this.kq.mq.vvw()));
            kq kqVar = this.kq;
            String str = kqVar.csi;
            if (z2) {
                str = "landingpage_endcard";
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq("click_other", kqVar.oq, vvwVarKq, str, true, (Map<String, Object>) map, -1);
        }
    }

    public void kq(final Map<String, Object> map) {
        if (rjo()) {
            return;
        }
        uml umlVar = this.kq.oq;
        if (umlVar == null || !umlVar.syw()) {
            final View viewFindViewById = this.kq.yyl.findViewById(R.id.content);
            if (viewFindViewById == null) {
                viewFindViewById = this.kq.yyl.getWindow().getDecorView();
            }
            int width = viewFindViewById.getWidth();
            int height = viewFindViewById.getHeight();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nn.2
                @Override // java.lang.Runnable
                public void run() {
                    boolean z2;
                    int iUbx;
                    Map map2;
                    kq unused = nn.this.kq;
                    JSONObject jSONObject = null;
                    try {
                        jSONObject = map != null ? new JSONObject(map) : new JSONObject();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, viewFindViewById.getWidth());
                        jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, viewFindViewById.getHeight());
                        jSONObject2.put("alpha", viewFindViewById.getAlpha());
                        jSONObject.put("root_view", jSONObject2.toString());
                    } catch (Throwable th) {
                        fax.kq("TTAD.RFReportManager", "run: ", th);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (nn.this.kq.nb == null || (map2 = map) == null || !map2.containsKey("dynamic_show_type")) {
                        z2 = false;
                        iUbx = -1;
                    } else {
                        iUbx = nn.this.kq.nb.ubx();
                        z2 = true;
                    }
                    nn nnVar = nn.this;
                    nnVar.kq(jSONObject3, nnVar.syt(), z2, iUbx, false);
                }
            };
            Thread.currentThread().getName();
            if (width > 0 && height > 0) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    runnable.run();
                    return;
                } else {
                    viewFindViewById.post(runnable);
                    return;
                }
            }
            viewFindViewById.post(runnable);
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.ou.oq.csi.kq kqVar) {
        com.bytedance.sdk.openadsdk.activity.syt sytVar;
        kq kqVar2 = this.kq;
        if (!kqVar2.hlh || (sytVar = kqVar2.aq) == null) {
            return;
        }
        kqVar.oq = sytVar.ubx;
    }

    public void kq(boolean z2) {
        uml umlVar = this.kq.oq;
        if (umlVar == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.mxq.kq.fou fouVarCsi = com.bytedance.sdk.openadsdk.mxq.kq.fou.oq().kq(z2 ? 7 : 8).bob(String.valueOf(umlVar.tt())).csi(this.kq.oq.jp());
        fouVarCsi.oq(this.kq.fgm.wcx()).rhi(this.kq.fgm.gm());
        fouVarCsi.rjo(this.kq.oq.jnr()).fou(this.kq.oq.dra());
        com.bytedance.sdk.openadsdk.mxq.bob.kq().oq(fouVarCsi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, int i, int i2, int i3) {
        if (view == null) {
            return;
        }
        if (view.getId() == com.bytedance.sdk.openadsdk.utils.mxq.rjo) {
            kq("click_play_star_level", (JSONObject) null);
        } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.mxq.rhi && view.getId() != com.bytedance.sdk.openadsdk.utils.mxq.dgq) {
            if (view.getId() == com.bytedance.sdk.openadsdk.utils.mxq.csi) {
                kq("click_play_source", (JSONObject) null);
            } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.mxq.fou) {
                kq("click_play_logo", (JSONObject) null);
            } else if (view.getId() != com.bytedance.sdk.openadsdk.utils.mxq.suf && view.getId() != com.bytedance.sdk.openadsdk.utils.mxq.vd && view.getId() != com.bytedance.sdk.openadsdk.utils.mxq.wcx) {
                if (view.getId() == 520093705) {
                    kq("click_start_play", nn());
                } else if (view.getId() == com.bytedance.sdk.openadsdk.utils.mxq.wki) {
                    kq("click_video", nn());
                } else if (view.getId() == 520093707 || view.getId() == com.bytedance.sdk.openadsdk.utils.mxq.nn) {
                    kq("fallback_endcard_click", nn());
                }
            } else {
                kq("click_start_play_bar", nn());
            }
        } else {
            kq("click_play_star_nums", (JSONObject) null);
        }
        oq(view, f, f2, f3, f4, sparseArray, i, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(String str, JSONObject jSONObject) {
        kq kqVar = this.kq;
        uml umlVar = kqVar.oq;
        String str2 = kqVar.csi;
        if (!kqVar.fou) {
            jSONObject = null;
        }
        com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, str2, str, jSONObject);
    }

    public com.bytedance.sdk.openadsdk.core.bob.csi kq(final kq kqVar, final uml umlVar) {
        return new com.bytedance.sdk.openadsdk.core.bob.csi(kqVar.yyl, umlVar, kqVar.csi, kqVar.fou ? 7 : 5) { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nn.4
            @Override // com.bytedance.sdk.openadsdk.core.bob.csi
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, int i, int i2, int i3, boolean z2) {
                if (umlVar.bns() && view != null) {
                    Object tag = view.getTag(570425345);
                    if (tag instanceof String) {
                        kq((String) tag);
                    }
                }
                HashMap map = new HashMap();
                map.put("duration", Long.valueOf(kqVar.mq.vvw()));
                if (kqVar.dgq.get()) {
                    map.put("click_scence", 2);
                } else {
                    map.put("click_scence", 1);
                }
                com.bytedance.sdk.openadsdk.activity.syt sytVar = kqVar.aq;
                if (sytVar != null) {
                    sytVar.kq(map, f, f2);
                }
                kq(map);
                kqVar.wol.xn();
                kqVar.jhe.kq(view, f, f2, f3, f4, sparseArray, i, i2, i3, new fou.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.nn.4.1
                    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.fou.kq
                    public void kq(String str, JSONObject jSONObject) {
                        nn.this.kq(str, jSONObject);
                    }

                    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.fou.kq
                    public void kq(View view2, float f5, float f6, float f7, float f8, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray2, int i4, int i5, int i6) {
                        nn.this.kq(view2, f5, f6, f7, f8, sparseArray2, i4, i5, i6);
                    }
                });
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(umlVar, 9);
                kqVar.mq.wee();
            }
        };
    }
}
