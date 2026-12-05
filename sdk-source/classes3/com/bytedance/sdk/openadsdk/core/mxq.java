package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.wee;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class mxq {
    private final Context bob;
    private final PAGNativeAd fou;
    private final com.bytedance.sdk.openadsdk.core.model.uml kq;
    private final com.bytedance.sdk.openadsdk.kq.oq.kq nn;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob oq;
    private final String rhi;
    private com.bytedance.sdk.openadsdk.kq.oq.rhi rjo;
    private com.bytedance.sdk.openadsdk.core.bob.kq suf;
    private long syt;
    private com.bykv.vk.openvk.kq.kq.kq.fou.bob ubx;
    private com.bytedance.sdk.openadsdk.core.bob.oq wki;
    private List<View> csi = new ArrayList();
    private final com.bytedance.sdk.openadsdk.fou.rjo dgq = new com.bytedance.sdk.openadsdk.fou.rjo();
    private final AtomicBoolean vvw = new AtomicBoolean(false);

    public static class kq implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.fou.rjo kq;
        private final ViewGroup oq;

        public kq(com.bytedance.sdk.openadsdk.fou.rjo rjoVar, ViewGroup viewGroup) {
            this.kq = rjoVar;
            this.oq = viewGroup;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.kq.kq(System.currentTimeMillis(), xn.kq(this.oq));
        }
    }

    public mxq(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.uml umlVar, String str, com.bytedance.sdk.openadsdk.kq.oq.kq kqVar) {
        this.fou = pAGNativeAd;
        this.kq = umlVar;
        this.bob = context;
        this.rhi = str;
        this.nn = kqVar;
        if (umlVar.wqw() == 4) {
            this.oq = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(context, str);
        }
    }

    private rjo csi(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof rjo) {
                return (rjo) childAt;
            }
        }
        return null;
    }

    private rjo bob(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.kq.oq.rhi rhiVar) {
        this.rjo = rhiVar;
        viewGroup.addOnLayoutChangeListener(new kq(this.dgq, viewGroup));
        this.csi = list;
        rjo rjoVarCsi = csi(viewGroup);
        if (rjoVarCsi == null) {
            rjoVarCsi = new rjo(this.bob, viewGroup, false);
            viewGroup.addView(rjoVarCsi);
        }
        rjoVarCsi.kq();
        rjoVarCsi.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.csi) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        rjoVarCsi.setRefCreativeViews(list3);
        return rjoVarCsi;
    }

    private void fou(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.csi != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.csi) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, view.getWidth());
                            jSONObject2.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, viewGroup.getWidth());
                    jSONObject3.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            PAGMediaView pAGMediaViewSyt = this.nn.syt();
            if (pAGMediaViewSyt != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, bss.bob(this.bob, pAGMediaViewSyt.getWidth()) * 1.0f);
                    jSONObject4.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, bss.bob(this.bob, pAGMediaViewSyt.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.dgq.fax faxVarOq = this.nn.oq();
            if (faxVarOq != null && (umlVar = this.kq) != null) {
                jSONObject.put("dynamic_show_type", umlVar.mz());
                faxVarOq.kq(jSONObject, this.kq);
            }
            com.bytedance.sdk.openadsdk.fou.bob.kq(this.kq, this.rhi, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.ou.kq.bob.kq(this.kq);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.fax.kq("InteractionManager", "onShowFun json error", e);
        }
    }

    private void oq(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.kq.oq.rhi rhiVar) {
        this.rjo = rhiVar;
        viewGroup.addOnLayoutChangeListener(new kq(this.dgq, viewGroup));
        this.csi = list;
        kq(list2, (com.bytedance.sdk.openadsdk.core.bob.bob) null);
        if (list != null) {
            for (View view : this.csi) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        kq(list3, (com.bytedance.sdk.openadsdk.core.bob.bob) null);
    }

    public com.bytedance.sdk.openadsdk.fou.rjo kq() {
        return this.dgq;
    }

    public void kq(View view, int i) {
        com.bytedance.sdk.openadsdk.kq.oq.rhi rhiVar = this.rjo;
        if (rhiVar != null) {
            rhiVar.onAdClicked();
        }
    }

    public void kq(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.kq.oq.rhi rhiVar) {
        oq(viewGroup, list, list2, list3, rhiVar);
        kq(viewGroup);
        kq(viewGroup, list2, list3);
    }

    private void oq(com.bytedance.sdk.openadsdk.core.bob.oq oqVar, com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar2 = this.nn;
        if (kqVar2 != null && kqVar2.oq() != null) {
            com.bytedance.sdk.openadsdk.core.dgq.fax faxVarOq = this.nn.oq();
            if ((oqVar instanceof com.bytedance.sdk.openadsdk.core.dgq.dgq) && (kqVar instanceof com.bytedance.sdk.openadsdk.core.dgq.syt)) {
                faxVarOq.setClickListener((com.bytedance.sdk.openadsdk.core.dgq.dgq) oqVar);
                faxVarOq.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.dgq.syt) kqVar);
            }
            faxVarOq.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.core.mxq.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.csi
                public void kq() {
                    if (mxq.this.rjo != null) {
                        mxq.this.rjo.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar3 = this.nn;
        if (kqVar3 != null && kqVar3.kq() != null) {
            this.nn.kq().setOnClickListener(kqVar);
            this.nn.kq().setOnTouchListener(kqVar);
        }
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar4 = this.nn;
        if (kqVar4 != null) {
            kqVar4.kq(kqVar);
            this.nn.kq(oqVar);
        }
    }

    private void kq(List<View> list, com.bytedance.sdk.openadsdk.core.bob.bob bobVar) {
        if (com.bytedance.sdk.component.utils.wki.oq(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(bobVar);
                    view.setOnTouchListener(bobVar);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(ViewGroup viewGroup) {
        this.dgq.kq(System.currentTimeMillis(), xn.kq(viewGroup));
    }

    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob bobVar) {
        this.ubx = bobVar;
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar = this.wki;
        if (oqVar != null) {
            oqVar.kq(bobVar);
        }
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = this.suf;
        if (kqVar != null) {
            kqVar.kq(bobVar);
        }
    }

    private void kq(@NonNull ViewGroup viewGroup) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextKq = viewGroup != null ? com.bytedance.sdk.component.utils.oq.kq(viewGroup) : null;
        if (contextKq == null) {
            contextKq = this.bob;
        }
        if (this.kq.fm() == 2) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.kq;
            String str = this.rhi;
            this.wki = new com.bytedance.sdk.openadsdk.core.dgq.dgq(contextKq, umlVar, str, com.bytedance.sdk.openadsdk.utils.wol.kq(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.kq;
            String str2 = this.rhi;
            this.wki = new com.bytedance.sdk.openadsdk.core.bob.oq(contextKq, umlVar2, str2, com.bytedance.sdk.openadsdk.utils.wol.kq(str2));
        }
        this.wki.kq(viewGroup);
        this.wki.kq(this.ubx);
        this.wki.kq(this.oq);
        this.wki.kq(this.fou);
        this.wki.kq(map);
        this.wki.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.mxq.1
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                if (mxq.this.rjo != null) {
                    mxq.this.rjo.onAdClicked();
                }
            }
        });
        if (this.kq.fm() == 2) {
            Context context = this.bob;
            com.bytedance.sdk.openadsdk.core.model.uml umlVar3 = this.kq;
            String str3 = this.rhi;
            this.suf = new com.bytedance.sdk.openadsdk.core.dgq.syt(context, umlVar3, str3, com.bytedance.sdk.openadsdk.utils.wol.kq(str3));
        } else {
            Context context2 = this.bob;
            com.bytedance.sdk.openadsdk.core.model.uml umlVar4 = this.kq;
            String str4 = this.rhi;
            this.suf = new com.bytedance.sdk.openadsdk.core.bob.kq(context2, umlVar4, str4, com.bytedance.sdk.openadsdk.utils.wol.kq(str4));
        }
        this.suf.kq(viewGroup);
        this.suf.kq(this.ubx);
        this.suf.kq(this.oq);
        this.suf.kq(this.fou);
        this.suf.kq(map);
        this.suf.kq(new com.bytedance.sdk.openadsdk.core.bob.oq.kq() { // from class: com.bytedance.sdk.openadsdk.core.mxq.2
            @Override // com.bytedance.sdk.openadsdk.core.bob.oq.kq
            public void kq(View view, int i) {
                if (mxq.this.rjo != null) {
                    mxq.this.rjo.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(mxq.this.kq, 9);
                mxq.this.nn.wki();
            }
        });
    }

    private void oq(final ViewGroup viewGroup) {
        wee.kq(viewGroup, true, 5, false, new wee.oq() { // from class: com.bytedance.sdk.openadsdk.core.mxq.6
            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq(boolean z2) {
                mxq.this.kq(z2, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void oq() {
                mxq.this.oq();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq() {
                mxq.this.bob(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.wee.oq
            public void kq(View view, boolean z2) {
                if (!z2) {
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(mxq.this.kq, 8);
                } else {
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(mxq.this.kq, 4);
                    mxq.this.kq(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        if (this.syt > 0) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(String.valueOf(SystemClock.elapsedRealtime() - this.syt), this.kq, this.rhi, this.dgq);
            this.syt = 0L;
        }
    }

    private void kq(@NonNull ViewGroup viewGroup, rjo rjoVar, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar = this.wki;
        if (oqVar == null || this.suf == null) {
            return;
        }
        rjoVar.kq(list, oqVar);
        rjoVar.kq(list2, this.suf);
        kq(this.wki, this.suf);
        kq(rjoVar, viewGroup);
    }

    private void kq(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.bob.oq oqVar = this.wki;
        if (oqVar == null || this.suf == null) {
            return;
        }
        kq(list, oqVar);
        kq(list2, this.suf);
        kq(this.wki, this.suf);
        oq(viewGroup);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void kq(com.bytedance.sdk.openadsdk.core.bob.oq oqVar, com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        if (this.kq.fm() == 2) {
            oq(oqVar, kqVar);
        } else {
            kq(kqVar);
        }
    }

    private void kq(com.bytedance.sdk.openadsdk.core.bob.kq kqVar) {
        if (com.bytedance.sdk.openadsdk.core.settings.ubx.bob().fou(String.valueOf(this.kq.tt()))) {
            com.bytedance.sdk.openadsdk.kq.oq.kq kqVar2 = this.nn;
            if (kqVar2 != null && kqVar2.kq() != null) {
                this.nn.kq().setOnClickListener(kqVar);
                this.nn.kq().setOnTouchListener(kqVar);
            }
            com.bytedance.sdk.openadsdk.kq.oq.kq kqVar3 = this.nn;
            if (kqVar3 != null) {
                kqVar3.kq(kqVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar4 = this.nn;
        if (kqVar4 != null && kqVar4.kq() != null) {
            PAGMediaView pAGMediaViewKq = this.nn.kq();
            com.bytedance.sdk.openadsdk.core.bob.bob bobVar = new com.bytedance.sdk.openadsdk.core.bob.bob() { // from class: com.bytedance.sdk.openadsdk.core.mxq.4
                @Override // com.bytedance.sdk.openadsdk.core.bob.bob
                public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewKq.setOnClickListener(bobVar);
            pAGMediaViewKq.setOnTouchListener(bobVar);
        }
        com.bytedance.sdk.openadsdk.kq.oq.kq kqVar5 = this.nn;
        if (kqVar5 != null) {
            kqVar5.kq((com.bytedance.sdk.openadsdk.core.bob.kq) null);
        }
    }

    private void kq(rjo rjoVar, final ViewGroup viewGroup) {
        rjoVar.setCallback(new rjo.kq() { // from class: com.bytedance.sdk.openadsdk.core.mxq.5
            @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
            public void kq(boolean z2) {
                mxq.this.kq(z2, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
            public void oq() {
                mxq.this.oq();
            }

            @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
            public void kq() {
                mxq.this.bob(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.rjo.kq
            public void kq(View view) {
                mxq.this.kq(viewGroup, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2, ViewGroup viewGroup) {
        if (z2 && this.kq.bz() && !this.kq.ibd()) {
            this.kq.rhi(true);
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.kq;
            com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar, this.rhi, umlVar.blz());
        }
        if (!z2 && this.syt > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.syt);
            this.dgq.kq(System.currentTimeMillis(), xn.kq(viewGroup));
            com.bytedance.sdk.openadsdk.fou.bob.kq(strValueOf, this.kq, this.rhi, this.dgq);
            this.syt = 0L;
            return;
        }
        this.dgq.kq(System.currentTimeMillis(), xn.kq(viewGroup));
        this.syt = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(ViewGroup viewGroup, View view) {
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        if (this.vvw.get()) {
            return;
        }
        this.vvw.set(true);
        if (this.fou instanceof com.bytedance.sdk.openadsdk.kq.oq.kq.bob) {
            com.bytedance.sdk.openadsdk.core.dgq.fax faxVarOq = this.nn.oq();
            if (faxVarOq != null) {
                faxVarOq.wcx();
            }
            ((com.bytedance.sdk.openadsdk.kq.oq.kq.bob) this.fou).kq(true);
        }
        this.dgq.kq(System.currentTimeMillis(), xn.kq(viewGroup));
        this.syt = SystemClock.elapsedRealtime();
        fou(viewGroup);
        com.bytedance.sdk.openadsdk.kq.oq.rhi rhiVar = this.rjo;
        if (rhiVar != null) {
            rhiVar.kq(this.fou);
        }
        if (this.kq.ngf()) {
            com.bytedance.sdk.openadsdk.utils.wol.kq(this.kq, view);
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.kq.ovs();
        if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.kq(0L);
    }
}
