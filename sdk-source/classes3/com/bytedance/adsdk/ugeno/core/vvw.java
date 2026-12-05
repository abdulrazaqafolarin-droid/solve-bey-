package com.bytedance.adsdk.ugeno.core;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class vvw {
    private com.bytedance.adsdk.ugeno.oq.bob<View> bob;
    private nze csi;
    private rjo dgq;
    private dgq fax;
    private syt fou;
    private float gm;
    private Context kq;
    private List<String> mxq;
    private String nn;
    private boolean nze;
    private JSONObject oq;
    private wcx rhi;
    private mxq rjo;
    private csi sns;
    private com.bytedance.adsdk.ugeno.fou.kq.kq suf;
    private com.bytedance.adsdk.ugeno.fou.wki syt;
    private ubx ubx;
    private float wcx;
    private boolean vvw = true;
    private boolean wki = false;

    public vvw(Context context) {
        this.kq = context;
    }

    public void kq(String str, ubx ubxVar) {
        this.ubx = ubxVar;
        this.nn = str;
        if (ubxVar != null) {
            this.oq = ubxVar.kq();
        }
    }

    public com.bytedance.adsdk.ugeno.oq.bob<View> oq(rjo.kq kqVar, com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
        List<rjo.kq> listBob;
        com.bytedance.adsdk.ugeno.oq.kq.C0020kq c0020kqNn = null;
        if (!rjo.fou(kqVar)) {
            return null;
        }
        String strBob = kqVar.bob();
        oq oqVarKq = fou.kq(strBob);
        if (oqVarKq == null) {
            Log.d("UGTemplateEngine", "not found component ".concat(String.valueOf(strBob)));
            this.nze = true;
            if (this.mxq == null) {
                this.mxq = new ArrayList();
            }
            this.mxq.add(strBob);
            return null;
        }
        com.bytedance.adsdk.ugeno.oq.bob bobVarKq = oqVarKq.kq(this.kq);
        if (bobVarKq == null) {
            return null;
        }
        bobVarKq.dgq(com.bytedance.adsdk.ugeno.bob.oq.kq(kqVar.kq(), this.oq));
        bobVarKq.nn(strBob);
        bobVarKq.bob(kqVar.fou());
        bobVarKq.kq(kqVar);
        bobVarKq.kq(this.ubx);
        if (bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) {
            com.bytedance.adsdk.ugeno.oq.kq kqVar2 = (com.bytedance.adsdk.ugeno.oq.kq) bobVar;
            bobVarKq.kq(kqVar2);
            c0020kqNn = kqVar2.nn();
        }
        Iterator<String> itKeys = kqVar.fou().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strKq = com.bytedance.adsdk.ugeno.bob.oq.kq(kqVar.fou().optString(next), this.oq);
            bobVarKq.kq(next, strKq);
            if (c0020kqNn != null) {
                c0020kqNn.kq(this.kq, next, strKq);
            }
        }
        if (bobVarKq instanceof com.bytedance.adsdk.ugeno.oq.kq) {
            List<rjo.kq> listCsi = kqVar.csi();
            if (listCsi == null || listCsi.size() <= 0) {
                if (TextUtils.equals(bobVarKq.xn(), "RecyclerLayout") && (listBob = this.dgq.bob()) != null && listBob.size() > 0) {
                    Iterator<rjo.kq> it = listBob.iterator();
                    while (it.hasNext()) {
                        com.bytedance.adsdk.ugeno.oq.bob<View> bobVarOq = oq(it.next(), (com.bytedance.adsdk.ugeno.oq.bob<View>) bobVarKq);
                        if (bobVarOq != null && bobVarOq.wol()) {
                            ((com.bytedance.adsdk.ugeno.oq.kq) bobVarKq).kq(bobVarOq);
                        }
                    }
                }
                return bobVarKq;
            }
            if (TextUtils.equals(bobVarKq.xn(), "Swiper") && listCsi.size() != 1) {
                Log.e("UGTemplateEngine", "Swiper must be only one widget");
            }
            Iterator<rjo.kq> it2 = listCsi.iterator();
            while (it2.hasNext()) {
                com.bytedance.adsdk.ugeno.oq.bob<View> bobVarOq2 = oq(it2.next(), (com.bytedance.adsdk.ugeno.oq.bob<View>) bobVarKq);
                if (bobVarOq2 != null && bobVarOq2.wol()) {
                    ((com.bytedance.adsdk.ugeno.oq.kq) bobVarKq).kq(bobVarOq2);
                }
            }
        }
        if (c0020kqNn != null) {
            bobVarKq.kq(c0020kqNn.kq());
        }
        this.bob = bobVarKq;
        return bobVarKq;
    }

    public com.bytedance.adsdk.ugeno.oq.bob<View> kq(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.oq = jSONObject2;
        wcx wcxVar = this.rhi;
        if (wcxVar != null) {
            wcxVar.kq();
        }
        rjo rjoVar = new rjo(jSONObject, jSONObject2, jSONObject3);
        this.dgq = rjoVar;
        rjoVar.kq(this.wcx, this.gm);
        this.suf = new com.bytedance.adsdk.ugeno.fou.kq.kq();
        if (!(this.csi instanceof com.bytedance.adsdk.ugeno.core.kq.oq)) {
            this.bob = kq(this.dgq.kq(), (com.bytedance.adsdk.ugeno.oq.bob<View>) null);
            if (this.fax == null) {
                wcx wcxVar2 = this.rhi;
                if (wcxVar2 != null) {
                    wcxVar2.oq();
                    this.bob.kq(this.rhi);
                    this.rhi.bob();
                }
                kq(this.bob);
                if (this.rhi != null) {
                    sns snsVar = new sns();
                    snsVar.kq(0);
                    snsVar.kq(this.bob);
                    this.rhi.kq(snsVar);
                }
                return this.bob;
            }
            throw null;
        }
        this.dgq.oq();
        throw null;
    }

    public com.bytedance.adsdk.ugeno.oq.bob<View> kq(rjo.kq kqVar, JSONObject jSONObject, JSONObject jSONObject2) {
        this.oq = jSONObject;
        wcx wcxVar = this.rhi;
        if (wcxVar != null) {
            wcxVar.kq();
        }
        this.suf = new com.bytedance.adsdk.ugeno.fou.kq.kq();
        if (!(this.csi instanceof com.bytedance.adsdk.ugeno.core.kq.oq)) {
            this.bob = kq(kqVar, (com.bytedance.adsdk.ugeno.oq.bob<View>) null);
            wcx wcxVar2 = this.rhi;
            if (wcxVar2 != null) {
                wcxVar2.oq();
                this.bob.kq(this.rhi);
            }
            kq(this.bob);
            return this.bob;
        }
        throw null;
    }

    public com.bytedance.adsdk.ugeno.oq.bob<View> kq(rjo.kq kqVar, com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
        oq oqVar;
        com.bytedance.adsdk.ugeno.oq.kq.C0020kq c0020kqNn;
        List<rjo.kq> listBob;
        if (!rjo.fou(kqVar)) {
            return null;
        }
        String strBob = kqVar.bob();
        oq oqVarKq = fou.kq(strBob);
        if (oqVarKq == null) {
            this.nze = true;
            if (this.mxq == null) {
                oqVar = oqVarKq;
                this.mxq = new ArrayList();
            }
            oqVar = oqVarKq;
            this.mxq.add(strBob);
            strBob = "View";
            kqVar.kq("View");
            oq oqVarKq2 = fou.kq("View");
            Log.d("UGTemplateEngine", "unknown component; use view widget");
            oqVar = oqVarKq2;
            if (oqVarKq2 == null) {
                Log.d("UGTemplateEngine", "not found component ".concat("View"));
                return null;
            }
        }
        oqVar = oqVarKq;
        com.bytedance.adsdk.ugeno.oq.bob bobVarKq = oqVar.kq(this.kq);
        if (bobVarKq == null) {
            return null;
        }
        JSONObject jSONObjectFou = kqVar.fou();
        bobVarKq.dgq(com.bytedance.adsdk.ugeno.bob.oq.kq(kqVar.kq(), this.oq));
        bobVarKq.nn(strBob);
        bobVarKq.bob(jSONObjectFou);
        bobVarKq.kq(kqVar);
        bobVarKq.oq(this.oq);
        rjo rjoVar = this.dgq;
        if (rjoVar == null) {
            bobVarKq.kq(true);
        } else {
            bobVarKq.kq(rjoVar.fou());
        }
        bobVarKq.kq(this.ubx);
        bobVarKq.kq(this.suf);
        Iterator<String> itKeys = jSONObjectFou.keys();
        if (bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) {
            com.bytedance.adsdk.ugeno.oq.kq kqVar2 = (com.bytedance.adsdk.ugeno.oq.kq) bobVar;
            c0020kqNn = kqVar2.nn();
            bobVarKq.kq(kqVar2);
        } else {
            c0020kqNn = null;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strKq = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectFou.optString(next), this.oq);
            bobVarKq.kq(next, strKq);
            if (this.fax != null) {
                throw null;
            }
            if (c0020kqNn != null) {
                c0020kqNn.kq(this.kq, next, strKq);
            }
        }
        if (c0020kqNn != null) {
            bobVarKq.kq(c0020kqNn.kq());
        }
        if (bobVarKq instanceof com.bytedance.adsdk.ugeno.oq.kq) {
            List<rjo.kq> listCsi = kqVar.csi();
            if (listCsi != null && listCsi.size() > 0) {
                if (TextUtils.equals(bobVarKq.xn(), "Swiper") && listCsi.size() != 1) {
                    Log.e("UGTemplateEngine", "Swiper must be only one widget");
                }
                try {
                    Collections.sort(listCsi, new Comparator<rjo.kq>() { // from class: com.bytedance.adsdk.ugeno.core.vvw.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
                        public int compare(rjo.kq kqVar3, rjo.kq kqVar4) {
                            return kqVar3.fou().optInt("order", 0) - kqVar4.fou().optInt("order", 0);
                        }
                    });
                } catch (Throwable unused) {
                }
                Iterator<rjo.kq> it = listCsi.iterator();
                while (it.hasNext()) {
                    com.bytedance.adsdk.ugeno.oq.bob<View> bobVarKq2 = kq(it.next(), (com.bytedance.adsdk.ugeno.oq.bob<View>) bobVarKq);
                    if (bobVarKq2 != null && !bobVarKq2.ye()) {
                        ((com.bytedance.adsdk.ugeno.oq.kq) bobVarKq).kq(bobVarKq2, bobVarKq2.ha());
                    }
                }
            } else {
                if (TextUtils.equals(bobVarKq.xn(), "RecyclerLayout") && (listBob = this.dgq.bob()) != null && listBob.size() > 0) {
                    Iterator<rjo.kq> it2 = listBob.iterator();
                    while (it2.hasNext()) {
                        com.bytedance.adsdk.ugeno.oq.bob<View> bobVarKq3 = kq(it2.next(), (com.bytedance.adsdk.ugeno.oq.bob<View>) bobVarKq);
                        if (bobVarKq3 != null && bobVarKq3.wol()) {
                            ((com.bytedance.adsdk.ugeno.oq.kq) bobVarKq).kq(bobVarKq3);
                        }
                    }
                }
                return bobVarKq;
            }
        }
        this.bob = bobVarKq;
        return bobVarKq;
    }

    public void oq(JSONObject jSONObject) {
        wcx wcxVar = this.rhi;
        if (wcxVar != null) {
            wcxVar.bob();
        }
        this.oq = jSONObject;
        kq(this.bob, jSONObject);
        kq(this.bob);
        if (this.rhi != null) {
            sns snsVar = new sns();
            snsVar.kq(0);
            snsVar.kq(this.bob);
            this.rhi.kq(snsVar);
        }
    }

    private void oq(com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        try {
            if (!bobVar.zfx() || bobVar.fgm() == null || bobVar.fgm().rhi() == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i18n", bobVar.fgm().rhi());
            this.oq.put("xNode", jSONObject);
        } catch (Exception unused) {
        }
    }

    public void oq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.oq.bob<View>> listDgq;
        if (bobVar == null) {
            return;
        }
        bobVar.oq(str, objArr);
        if (!(bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) || (listDgq = ((com.bytedance.adsdk.ugeno.oq.kq) bobVar).dgq()) == null || listDgq.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.oq.bob<View>> it = listDgq.iterator();
        while (it.hasNext()) {
            oq(it.next(), str, objArr);
        }
    }

    public List<String> oq() {
        return this.mxq;
    }

    private void oq(JSONObject jSONObject, com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        List<com.bytedance.adsdk.ugeno.oq.bob<View>> listDgq;
        if (bobVar == null) {
            return;
        }
        this.oq = jSONObject;
        bobVar.oq(jSONObject);
        bobVar.kq(this.ubx);
        com.bytedance.adsdk.ugeno.oq.kq.C0020kq c0020kqNn = bobVar.ktb() != null ? bobVar.ktb().nn() : null;
        Iterator<String> itKeys = bobVar.ebt().keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strKq = com.bytedance.adsdk.ugeno.bob.oq.kq(bobVar.ebt().optString(next), jSONObject);
            bobVar.kq(next, strKq);
            if (c0020kqNn != null) {
                c0020kqNn.kq(this.kq, next, strKq);
            }
        }
        if ((bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) && (listDgq = ((com.bytedance.adsdk.ugeno.oq.kq) bobVar).dgq()) != null && !listDgq.isEmpty()) {
            Iterator<com.bytedance.adsdk.ugeno.oq.bob<View>> it = listDgq.iterator();
            while (it.hasNext()) {
                oq(jSONObject, it.next());
            }
        }
        if (c0020kqNn != null) {
            bobVar.kq(c0020kqNn.kq());
        }
    }

    public com.bytedance.adsdk.ugeno.oq.bob<View> kq(JSONObject jSONObject) {
        wcx wcxVar = this.rhi;
        if (wcxVar != null) {
            wcxVar.kq();
        }
        rjo rjoVar = new rjo(jSONObject, this.oq);
        this.dgq = rjoVar;
        if (!(this.csi instanceof com.bytedance.adsdk.ugeno.core.kq.oq)) {
            this.bob = oq(rjoVar.kq(), (com.bytedance.adsdk.ugeno.oq.bob<View>) null);
            wcx wcxVar2 = this.rhi;
            if (wcxVar2 != null) {
                wcxVar2.oq();
                this.bob.kq(this.rhi);
            }
            return this.bob;
        }
        rjoVar.oq();
        throw null;
    }

    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, JSONObject jSONObject) {
        if (bobVar == null) {
            return;
        }
        if (bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) {
            bobVar.kq(jSONObject);
            List<com.bytedance.adsdk.ugeno.oq.bob<View>> listDgq = ((com.bytedance.adsdk.ugeno.oq.kq) bobVar).dgq();
            if (listDgq == null || listDgq.size() <= 0) {
                return;
            }
            Iterator<com.bytedance.adsdk.ugeno.oq.bob<View>> it = listDgq.iterator();
            while (it.hasNext()) {
                kq(it.next(), jSONObject);
            }
            return;
        }
        bobVar.kq(jSONObject);
    }

    private void kq(com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
        List<com.bytedance.adsdk.ugeno.oq.bob<View>> listDgq;
        if (bobVar == null) {
            return;
        }
        JSONObject jSONObjectEbt = bobVar.ebt();
        Iterator<String> itKeys = jSONObjectEbt.keys();
        com.bytedance.adsdk.ugeno.oq.kq kqVarKtb = bobVar.ktb();
        com.bytedance.adsdk.ugeno.oq.kq.C0020kq c0020kqNn = kqVarKtb != null ? kqVarKtb.nn() : null;
        oq(bobVar);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strKq = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectEbt.optString(next), this.oq);
            bobVar.kq(next, strKq);
            if (c0020kqNn != null) {
                c0020kqNn.kq(this.kq, next, strKq);
            }
        }
        bobVar.kq(this.fou);
        bobVar.kq(this.csi);
        bobVar.kq(this.rjo);
        dgq dgqVar = this.fax;
        if (dgqVar != null) {
            bobVar.kq(dgqVar);
        }
        csi csiVar = this.sns;
        if (csiVar != null) {
            bobVar.kq(csiVar);
        }
        com.bytedance.adsdk.ugeno.fou.wki wkiVar = this.syt;
        if (wkiVar != null) {
            bobVar.kq(wkiVar);
        }
        if ((bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) && (listDgq = ((com.bytedance.adsdk.ugeno.oq.kq) bobVar).dgq()) != null && listDgq.size() > 0) {
            Iterator<com.bytedance.adsdk.ugeno.oq.bob<View>> it = listDgq.iterator();
            while (it.hasNext()) {
                kq(it.next());
            }
        }
        if (c0020kqNn != null) {
            bobVar.kq(c0020kqNn.kq());
        }
        bobVar.oq();
    }

    public void kq(nze nzeVar) {
        com.bytedance.adsdk.ugeno.core.kq.kq kqVarCsi = com.bytedance.adsdk.ugeno.csi.kq().csi();
        if (kqVarCsi == null) {
            this.csi = nzeVar;
        } else {
            if (kqVarCsi.kq(nzeVar) == null) {
                this.csi = nzeVar;
                return;
            }
            throw null;
        }
    }

    public void kq(mxq mxqVar) {
        this.rjo = mxqVar;
    }

    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.oq.bob<View>> listDgq;
        if (bobVar == null) {
            return;
        }
        bobVar.kq(str, objArr);
        if (!(bobVar instanceof com.bytedance.adsdk.ugeno.oq.kq) || (listDgq = ((com.bytedance.adsdk.ugeno.oq.kq) bobVar).dgq()) == null || listDgq.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.oq.bob<View>> it = listDgq.iterator();
        while (it.hasNext()) {
            kq(it.next(), str, objArr);
        }
    }

    public boolean kq() {
        return this.nze;
    }

    public void kq(csi csiVar) {
        this.sns = csiVar;
    }

    public void kq(JSONObject jSONObject, com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        oq(jSONObject, bobVar);
        kq((com.bytedance.adsdk.ugeno.oq.bob<View>) bobVar);
    }

    public void kq(com.bytedance.adsdk.ugeno.fou.wki wkiVar) {
        this.syt = wkiVar;
    }
}
