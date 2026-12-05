package com.bytedance.sdk.component.adexpress.dynamic.csi;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.oq.wki;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq {
    private double csi;
    private wki dgq;
    private int rhi;
    private double rjo;
    private String syt;
    public Map<String, bob> kq = new HashMap();
    public Map<String, bob> oq = new HashMap();
    public Map<String, bob> bob = new HashMap();
    private double fou = Math.random();

    public static class bob {
        float kq;
        float oq;

        public bob() {
        }

        public String toString() {
            return "UnitSize{width=" + this.kq + ", height=" + this.oq + '}';
        }

        public bob(float f, float f2) {
            this.kq = f;
            this.oq = f2;
        }
    }

    public static class kq implements Cloneable {
        float bob;
        float kq;
        boolean oq;

        public Object clone() {
            try {
                return (kq) super.clone();
            } catch (CloneNotSupportedException unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.dynamic.csi.oq$oq, reason: collision with other inner class name */
    public static class C0026oq {
        int bob;
        float csi;
        double fou;
        float kq;
        int oq;

        public static JSONObject kq(C0026oq c0026oq) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("fontSize", c0026oq.kq);
                jSONObject.put("letterSpacing", c0026oq.oq);
                jSONObject.put("lineHeight", c0026oq.fou);
                jSONObject.put("maxWidth", c0026oq.csi);
                jSONObject.put("fontWeight", c0026oq.bob);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public oq(double d, int i, double d2, String str, wki wkiVar) {
        this.csi = d;
        this.rhi = i;
        this.rjo = d2;
        this.syt = str;
        this.dgq = wkiVar;
    }

    private bob csi(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        String str = sytVar.bob() + "_" + f + "_" + f2;
        if (this.bob.containsKey(str)) {
            return this.bob.get(str);
        }
        bob bobVarRhi = rhi(sytVar, f, f2);
        this.bob.put(str, bobVarRhi);
        return bobVarRhi;
    }

    private bob rhi(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        new bob();
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
        sytVar.nn().bob();
        rhiVarCsi.pms();
        float fWcx = rhiVarCsi.wcx();
        int iJq = rhiVarCsi.jq();
        double dYe = rhiVarCsi.ye();
        int iXp = rhiVarCsi.xp();
        boolean zWbn = rhiVarCsi.wbn();
        boolean zEa = rhiVarCsi.ea();
        int iSyw = rhiVarCsi.syw();
        C0026oq c0026oq = new C0026oq();
        c0026oq.kq = fWcx;
        c0026oq.oq = iJq;
        c0026oq.bob = iXp;
        c0026oq.fou = dYe;
        c0026oq.csi = f;
        return kq(sytVar.nn().bob(), c0026oq, zWbn, zEa, iSyw, sytVar);
    }

    public bob bob(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        if (sytVar == null) {
            return null;
        }
        bob bobVarKq = kq(sytVar);
        if (bobVarKq != null && (bobVarKq.kq != 0.0f || bobVarKq.oq != 0.0f)) {
            return bobVarKq;
        }
        bob bobVarFou = fou(sytVar, f, f2);
        kq(sytVar, bobVarFou);
        return bobVarFou;
    }

    public bob fou(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        float fMin;
        bob bobVar = new bob();
        float f3 = 0.0f;
        if (f2 <= 0.0f || f <= 0.0f) {
            bobVar.kq = 0.0f;
            bobVar.oq = 0.0f;
            return bobVar;
        }
        if (sytVar.wcx()) {
            return kq(sytVar, f, f2);
        }
        float fSyt = sytVar.syt();
        float fDgq = sytVar.dgq();
        float fNze = sytVar.nze();
        float fMxq = sytVar.mxq();
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
        String strRs = rhiVarCsi.rs();
        String strIbd = rhiVarCsi.ibd();
        float fMin2 = ((TextUtils.equals(strRs, "flex") || TextUtils.equals(strRs, "auto")) ? f : Math.min(fSyt, f)) - fNze;
        if (TextUtils.equals(strIbd, "scale")) {
            fMin = Math.round(fMin2 / fDgq) + fMxq;
            if (fMin > f2) {
                fMin2 = Math.round((f2 - fMxq) * fDgq);
            }
        } else {
            fMin = (TextUtils.equals(strIbd, "auto") || TextUtils.equals(strIbd, "flex")) ? f2 : Math.min(fDgq, f2);
        }
        float f4 = fMin - fMxq;
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns = sytVar.sns();
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it = listSns.iterator();
        float fMax = 0.0f;
        float fMax2 = 0.0f;
        while (it.hasNext()) {
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it2 = it;
            List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> next = it.next();
            bob bobVar2 = bobVar;
            bob bobVarOq = oq(next, fMin2, f4);
            if (oq(next)) {
                f3 += 1.0f;
            } else {
                fMax = Math.max(fMax, bobVarOq.kq);
            }
            float f5 = f3;
            fMax2 = sytVar.nn().oq().equals("carousel") ? Math.max(sytVar.dgq(), bobVarOq.oq) : fMax2 + bobVarOq.oq;
            bobVar = bobVar2;
            it = it2;
            f3 = f5;
        }
        bob bobVar3 = bobVar;
        if (TextUtils.equals(strRs, "auto")) {
            if (f3 == listSns.size()) {
                fMin2 = f;
            } else {
                for (List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list : listSns) {
                    bob(list);
                    oq(list, fMax, f4);
                }
                fMin2 = fMax;
            }
        }
        if (TextUtils.equals(strIbd, "auto")) {
            if (fMax2 <= f2) {
                f4 = fMax2;
            } else {
                kq(listSns, fMin2, f4);
            }
        } else if ((TextUtils.equals(strIbd, "fixed") || TextUtils.equals(strIbd, "flex")) && f4 < fMax2) {
            kq(listSns, fMin2, f4);
        }
        bobVar3.kq = Math.min(fMin2 + fNze, f);
        bobVar3.oq = Math.min(f4 + fMxq, f2);
        return bobVar3;
    }

    public bob kq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        float f3;
        if (TextUtils.isEmpty(sytVar.nn().bob()) && sytVar.nn().csi().qdf() == null) {
            return new bob(0.0f, 0.0f);
        }
        if (TextUtils.equals(sytVar.nn().oq(), "creative-playable-bait")) {
            return new bob(0.0f, 0.0f);
        }
        float fSyt = sytVar.syt();
        float fDgq = sytVar.dgq();
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
        String strRs = rhiVarCsi.rs();
        String strIbd = rhiVarCsi.ibd();
        float fWki = sytVar.wki();
        float fSuf = sytVar.suf();
        float fNze = sytVar.nze();
        float fMxq = sytVar.mxq();
        if (TextUtils.equals(strRs, "fixed")) {
            f = Math.min(fSyt, f);
            if (TextUtils.equals(strIbd, "auto")) {
                f3 = oq(sytVar, f - fNze, f2 - fMxq).oq;
                fDgq = f3 + fMxq;
            }
        } else if (TextUtils.equals(strRs, "auto")) {
            bob bobVarOq = oq(sytVar, f - fNze, f2 - fMxq);
            f = bobVarOq.kq + fNze;
            if (TextUtils.equals(strIbd, "auto")) {
                f3 = bobVarOq.oq;
                fDgq = f3 + fMxq;
            }
        } else if (!TextUtils.equals(strRs, "flex")) {
            f = fSyt;
        } else if (TextUtils.equals(strIbd, "auto")) {
            f3 = oq(sytVar, f - fNze, f2 - fMxq).oq;
            fDgq = f3 + fMxq;
        }
        if (TextUtils.equals(strIbd, "scale")) {
            float fRound = Math.round((f - fWki) / fDgq) + fSuf;
            if (fRound > f2) {
                f = Math.round((f2 - fSuf) * fDgq) + fWki;
            } else {
                f2 = fRound;
            }
        } else if (TextUtils.equals(strIbd, "fixed")) {
            f2 = Math.min(fDgq + fSuf, f2);
        } else if (!TextUtils.equals(strIbd, "flex")) {
            f2 = fDgq;
        }
        bob bobVar = new bob();
        bobVar.kq = f;
        bobVar.oq = f2;
        return bobVar;
    }

    public bob oq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        bob bobVar = new bob();
        if (sytVar.nn().csi() == null) {
            return bobVar;
        }
        bob bobVarCsi = csi(sytVar, f, f2);
        float f3 = bobVarCsi.kq;
        float f4 = bobVarCsi.oq;
        bobVar.kq = Math.min(f3, f);
        bobVar.oq = Math.min(f4, f2);
        return bobVar;
    }

    private bob bob(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list, float f, float f2) {
        float fMax;
        fou(list);
        bob bobVar = new bob();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
            if (rhiVarCsi.qip() == 1 || rhiVarCsi.qip() == 2) {
                arrayList.add(sytVar);
            }
            if (rhiVarCsi.qip() != 1 && rhiVarCsi.qip() != 2) {
                arrayList2.add(sytVar);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bob((com.bytedance.sdk.component.adexpress.dynamic.fou.syt) it.next(), f, f2);
        }
        if (arrayList2.size() <= 0) {
            return bobVar;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Float.valueOf(bob(it2.next(), f, f2).kq));
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        while (true) {
            fMax = 0.0f;
            if (i >= arrayList2.size()) {
                break;
            }
            com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar2 = arrayList2.get(i);
            String strRs = sytVar2.nn().csi().rs();
            float fSyt = sytVar2.syt();
            boolean zEquals = TextUtils.equals(strRs, "flex");
            if (TextUtils.equals(strRs, "auto")) {
                List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns = sytVar2.sns();
                if (listSns == null || listSns.size() <= 0) {
                    zEquals = false;
                    break;
                }
                Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it3 = listSns.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        zEquals = false;
                        break;
                    }
                    if (oq(it3.next())) {
                        zEquals = true;
                        break;
                    }
                }
            }
            kq kqVar = new kq();
            if (!zEquals) {
                fSyt = ((Float) arrayList3.get(i)).floatValue();
            }
            kqVar.kq = fSyt;
            kqVar.oq = !zEquals;
            if (zEquals) {
                fMax = ((Float) arrayList3.get(i)).floatValue();
            }
            kqVar.bob = fMax;
            arrayList4.add(kqVar);
            i++;
        }
        kq(arrayList4, f, arrayList2);
        List<kq> listKq = nn.kq(f, arrayList4);
        float f3 = 0.0f;
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            f3 += listKq.get(i2).kq;
            if (((Float) arrayList3.get(i2)).floatValue() != listKq.get(i2).kq) {
                fou(arrayList2.get(i2));
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it4 = arrayList2.iterator();
        int i3 = 0;
        boolean z2 = false;
        while (it4.hasNext()) {
            i3++;
            if (!oq(it4.next())) {
                z2 = false;
                break;
            }
            if (i3 == arrayList2.size()) {
                z2 = true;
            }
        }
        fMax = z2 ? f2 : 0.0f;
        ArrayList arrayList5 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar3 = arrayList2.get(i4);
            bob bobVarBob = bob(sytVar3, listKq.get(i4).kq, f2);
            if (!oq(sytVar3)) {
                fMax = Math.max(fMax, bobVarBob.oq);
            }
            arrayList5.add(bobVarBob);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = arrayList5.iterator();
        while (it5.hasNext()) {
            arrayList6.add(Float.valueOf(((bob) it5.next()).oq));
        }
        if (!z2) {
            for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar4 = arrayList2.get(i5);
                if (oq(sytVar4) && ((Float) arrayList6.get(i5)).floatValue() != fMax) {
                    fou(sytVar4);
                    bob(sytVar4, listKq.get(i5).kq, fMax);
                }
            }
        }
        bobVar.kq = f3;
        bobVar.oq = fMax;
        return bobVar;
    }

    private boolean oq(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next().nn().csi().rs(), "flex")) {
                return true;
            }
        }
        while (true) {
            boolean z2 = false;
            for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar : list) {
                if (TextUtils.equals(sytVar.nn().csi().rs(), "auto") && (listSns = sytVar.sns()) != null) {
                    Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it2 = listSns.iterator();
                    int i = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> next = it2.next();
                            i++;
                            if (oq(next)) {
                                if (i == next.size()) {
                                    z2 = true;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return z2;
        }
    }

    private String csi(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        return sytVar.bob();
    }

    private bob oq(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list, float f, float f2) {
        bob bobVarKq = kq(list);
        if (bobVarKq != null && (bobVarKq.kq != 0.0f || bobVarKq.oq != 0.0f)) {
            return bobVarKq;
        }
        bob bobVarBob = bob(list, f, f2);
        kq(list, bobVarBob);
        return bobVarBob;
    }

    private boolean oq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        if (sytVar == null) {
            return false;
        }
        if (TextUtils.equals(sytVar.nn().csi().ibd(), "flex")) {
            return true;
        }
        return bob(sytVar);
    }

    private bob kq(String str, C0026oq c0026oq, boolean z2, boolean z3, int i, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        return ubx.kq(str, sytVar.nn().oq(), C0026oq.kq(c0026oq).toString(), z2, z3, i, sytVar, this.csi, this.rhi, this.rjo, this.syt, this.dgq);
    }

    private void kq(List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> list, float f, float f2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it = list.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (kq(it.next(), false)) {
                z2 = true;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list2 : list) {
            kq kqVar = new kq();
            boolean zKq = kq(list2, !z2);
            kqVar.kq = zKq ? 1.0f : oq(list2, f, f2).oq;
            kqVar.oq = !zKq;
            arrayList.add(kqVar);
        }
        List<kq> listKq = nn.kq(f2, arrayList);
        for (int i = 0; i < list.size(); i++) {
            if (((kq) arrayList.get(i)).kq != listKq.get(i).kq) {
                List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list3 = list.get(i);
                bob(list3);
                oq(list3, f, listKq.get(i).kq);
            }
        }
    }

    private void fou(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        this.kq.remove(csi(sytVar));
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns = sytVar.sns();
        if (listSns == null || listSns.size() <= 0) {
            return;
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it = listSns.iterator();
        while (it.hasNext()) {
            bob(it.next());
        }
    }

    private String fou(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String strBob = list.get(i).bob();
            if (i < list.size() - 1) {
                sb.append(strBob);
                sb.append("-");
            } else {
                sb.append(strBob);
            }
        }
        return sb.toString();
    }

    private boolean kq(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list, boolean z2) {
        for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar : list) {
            com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
            String strIbd = rhiVarCsi.ibd();
            if (TextUtils.equals(strIbd, "flex") || (z2 && ((TextUtils.equals(rhiVarCsi.rs(), "flex") && TextUtils.equals(rhiVarCsi.ibd(), "scale") && com.bytedance.sdk.component.adexpress.dynamic.fou.csi.kq.get(sytVar.nn().oq()).intValue() == 7) || TextUtils.equals(strIbd, "flex")))) {
                return true;
            }
        }
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it = list.iterator();
        while (it.hasNext()) {
            if (bob(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean bob(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns;
        if (!sytVar.wcx() && TextUtils.equals(sytVar.nn().csi().ibd(), "auto") && (listSns = sytVar.sns()) != null && listSns.size() > 0) {
            if (listSns.size() == 1) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it = listSns.get(0).iterator();
                while (it.hasNext()) {
                    if (!oq(it.next())) {
                        return false;
                    }
                }
                return true;
            }
            Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it2 = listSns.iterator();
            while (it2.hasNext()) {
                if (kq(it2.next(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void kq(List<kq> list, float f, List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list2) {
        float f2 = 0.0f;
        for (kq kqVar : list) {
            if (kqVar.oq) {
                f2 += kqVar.kq;
            }
        }
        if (f2 > f) {
            int i = 0;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (list.get(i2).oq && list2.get(i2).jhe()) {
                    i++;
                }
            }
            if (i > 0) {
                float fCeil = (float) (Math.ceil(((f2 - f) / i) * 1000.0f) / 1000.0d);
                for (int i3 = 0; i3 < list2.size(); i3++) {
                    kq kqVar2 = list.get(i3);
                    if (kqVar2.oq && list2.get(i3).jhe()) {
                        kqVar2.kq -= fCeil;
                    }
                }
            }
        }
    }

    private void bob(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.oq.remove(fou(list));
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it = list.iterator();
        while (it.hasNext()) {
            fou(it.next());
        }
    }

    public void kq() {
        this.bob.clear();
        this.kq.clear();
        this.oq.clear();
    }

    public bob kq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        return this.kq.get(csi(sytVar));
    }

    public bob kq(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list) {
        return this.oq.get(fou(list));
    }

    private void kq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, bob bobVar) {
        this.kq.put(csi(sytVar), bobVar);
    }

    private void kq(List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list, bob bobVar) {
        this.oq.put(fou(list), bobVar);
    }
}
