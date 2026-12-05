package com.bytedance.sdk.component.adexpress.dynamic.csi;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.oq.wki;
import com.facebook.appevents.AppEventsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi {
    private com.bytedance.sdk.component.adexpress.dynamic.fou.syt bob;
    private kq fou;
    public com.bytedance.sdk.component.adexpress.dynamic.fou.oq kq;
    protected oq oq;

    public static class kq {
        float bob;
        float kq;
        float oq;
    }

    public csi(double d, int i, double d2, String str, wki wkiVar) {
        this.oq = new oq(d, i, d2, str, wkiVar);
    }

    public void kq(kq kqVar) {
        this.fou = kqVar;
    }

    public void kq() {
        this.oq.kq();
    }

    public void kq(com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar, float f, float f2) {
        if (sytVar != null) {
            this.bob = sytVar;
        }
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar2 = this.bob;
        float fSyt = sytVar2.syt();
        float fDgq = sytVar2.dgq();
        float f3 = TextUtils.equals(sytVar2.nn().csi().ibd(), "fixed") ? fDgq : 65536.0f;
        this.oq.kq();
        this.oq.bob(sytVar2, fSyt, f3);
        oq.bob bobVarKq = this.oq.kq(sytVar2);
        com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar = new com.bytedance.sdk.component.adexpress.dynamic.fou.oq();
        oqVar.kq = f;
        oqVar.oq = f2;
        if (bobVarKq != null) {
            fSyt = bobVarKq.kq;
        }
        oqVar.bob = fSyt;
        if (bobVarKq != null) {
            fDgq = bobVarKq.oq;
        }
        oqVar.fou = fDgq;
        oqVar.csi = "root";
        oqVar.dgq = 1280.0f;
        oqVar.rhi = sytVar2;
        sytVar2.bob(f);
        oqVar.rhi.fou(oqVar.oq);
        oqVar.rhi.csi(oqVar.bob);
        oqVar.rhi.rhi(oqVar.fou);
        com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVarKq = kq(oqVar, 0.0f);
        this.kq = oqVarKq;
        kq(oqVarKq);
    }

    public void kq(com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar) {
        if (oqVar == null) {
            return;
        }
        oqVar.rhi.nn().oq();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.oq>> list = oqVar.rjo;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (List<com.bytedance.sdk.component.adexpress.dynamic.fou.oq> list2 : list) {
            if (list2 != null && list2.size() > 0) {
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.oq> it = list2.iterator();
                while (it.hasNext()) {
                    kq(it.next());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01fa  */
    public com.bytedance.sdk.component.adexpress.dynamic.fou.oq kq(com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar, float f) {
        float fKq;
        float fKq2;
        float f2;
        float f3;
        float fKq3;
        float fKq4;
        com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar2;
        com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVarKq;
        float f4;
        com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVar;
        oq.bob bobVarKq;
        oq.bob bobVarKq2;
        com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar3 = oqVar;
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = oqVar3.rhi;
        if (sytVar == null) {
            return oqVar3;
        }
        sytVar.mq();
        List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> listSns = sytVar.sns();
        if (listSns == null || listSns.size() <= 0) {
            return oqVar3;
        }
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi = sytVar.nn().csi();
        float fSns = rhiVarCsi.sns();
        float fMxq = rhiVarCsi.mxq();
        float fSuf = rhiVarCsi.suf();
        float fNze = rhiVarCsi.nze();
        float fVvw = rhiVarCsi.vvw();
        String strWee = rhiVarCsi.wee();
        String strTvh = rhiVarCsi.tvh();
        float f5 = oqVar3.kq + fNze;
        float f6 = oqVar3.oq + fSns;
        float f7 = fVvw * 2.0f;
        float f8 = ((oqVar3.bob - fNze) - fMxq) - f7;
        float f9 = ((oqVar3.fou - fSns) - fSuf) - f7;
        com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVar2 = new com.bytedance.sdk.component.adexpress.dynamic.fou.dgq(f5, f6);
        if (oqVar3.rjo == null) {
            oqVar3.rjo = new ArrayList();
        }
        Iterator<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> it = listSns.iterator();
        float f10 = 0.0f;
        while (it.hasNext()) {
            oq.bob bobVarKq3 = this.oq.kq(it.next());
            if (bobVarKq3 != null) {
                f10 += bobVarKq3.oq;
            }
        }
        String str = "space-between";
        String str2 = "space-around";
        if (f10 >= f9) {
            fKq = 0.0f;
            fKq2 = 0.0f;
        } else {
            if (TextUtils.equals(strTvh, "center")) {
                fKq2 = (f9 - f10) / 2.0f;
            } else if (TextUtils.equals(strTvh, "flex-end")) {
                fKq2 = f9 - f10;
            } else if (TextUtils.equals(strTvh, "space-around")) {
                fKq2 = nn.kq((f9 - f10) / (listSns.size() + 1));
                fKq = fKq2;
            } else {
                if (!TextUtils.equals(strTvh, "space-between") || listSns.size() <= 1) {
                    fKq = 0.0f;
                } else {
                    fKq = nn.kq((f9 - f10) / (listSns.size() - 1));
                }
                fKq2 = 0.0f;
            }
            fKq = 0.0f;
        }
        dgqVar2.oq += fKq2;
        float f11 = f;
        int i = 0;
        while (i < listSns.size()) {
            List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> list = listSns.get(i);
            i++;
            List<List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt>> list2 = listSns;
            if (i >= oqVar3.rjo.size()) {
                int size = (i - oqVar3.rjo.size()) + 1;
                int i2 = 0;
                while (i2 < size) {
                    oqVar3.rjo.add(new ArrayList());
                    i2++;
                    size = size;
                    fKq = fKq;
                }
                f2 = fKq;
            } else {
                f2 = fKq;
            }
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it2 = list.iterator();
            float f12 = 0.0f;
            while (true) {
                f3 = f5;
                if (!it2.hasNext()) {
                    break;
                }
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt next = it2.next();
                com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi2 = next.nn().csi();
                String strRs = rhiVarCsi2.rs();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it3 = it2;
                int iQip = rhiVarCsi2.qip();
                if (!TextUtils.equals(strRs, "flex") && iQip != 1 && iQip != 2 && (bobVarKq2 = this.oq.kq(next)) != null) {
                    f12 += bobVarKq2.kq;
                }
                f5 = f3;
                it2 = it3;
            }
            float fMax = Math.max(f8 - f12, 0.0f);
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it4 = list.iterator();
            float f13 = 0.0f;
            while (it4.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt next2 = it4.next();
                com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi3 = next2.nn().csi();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it5 = it4;
                if (rhiVarCsi3.qip() != 1 && rhiVarCsi3.qip() != 2 && (bobVarKq = this.oq.kq(next2)) != null) {
                    f13 += bobVarKq.kq;
                }
                it4 = it5;
            }
            if (f13 >= f8) {
                fKq3 = 0.0f;
                fKq4 = 0.0f;
            } else {
                if (TextUtils.equals(strWee, "center")) {
                    fKq3 = (f8 - f13) / 2.0f;
                } else if (TextUtils.equals(strWee, "flex-end")) {
                    fKq3 = f8 - f13;
                } else if (TextUtils.equals(strWee, str2)) {
                    fKq3 = nn.kq((f8 - f13) / (list.size() + 1));
                    fKq4 = fKq3;
                } else if (!TextUtils.equals(strWee, str) || list.size() <= 1) {
                    fKq3 = 0.0f;
                } else {
                    fKq4 = nn.kq((f8 - f13) / (list.size() - 1.0f));
                    fKq3 = 0.0f;
                }
                fKq4 = 0.0f;
            }
            dgqVar2.kq += fKq3;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it6 = list.iterator();
            float fMax2 = 0.0f;
            while (it6.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt next3 = it6.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it7 = it6;
                float f14 = this.oq.kq(next3) != null ? this.oq.kq(next3).oq : 0.0f;
                com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi4 = next3.nn().csi();
                float f15 = f8;
                fMax2 = Math.max(fMax2, (rhiVarCsi4.qip() == 1 || rhiVarCsi4.qip() == 2) ? 0.0f : f14);
                it6 = it7;
                f8 = f15;
            }
            float f16 = f8;
            Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it8 = list.iterator();
            float f17 = f11;
            while (it8.hasNext()) {
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt next4 = it8.next();
                Iterator<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> it9 = it8;
                oq.bob bobVarKq4 = this.oq.kq(next4);
                float f18 = f17;
                com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi5 = next4.nn().csi();
                String str3 = str;
                float fLs = rhiVarCsi5.ls();
                String str4 = str2;
                float fOxe = rhiVarCsi5.oxe();
                String str5 = strWee;
                float fRz = rhiVarCsi5.rz();
                float f19 = fKq4;
                float fPfu = rhiVarCsi5.pfu();
                com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVar3 = dgqVar2;
                float f20 = bobVarKq4 == null ? 0.0f : bobVarKq4.kq;
                float f21 = bobVarKq4 == null ? 0.0f : bobVarKq4.oq;
                com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar2 = sytVar;
                float f22 = TextUtils.equals(sytVar.bob(), "root") ? i : f18;
                int i3 = i;
                if (rhiVarCsi5.qip() == 1) {
                    oqVar2 = oqVar;
                    dgqVarKq = kq(oqVar2, rhiVarCsi5, (f20 - fOxe) - fPfu, (f21 - fLs) - fRz);
                } else {
                    oqVar2 = oqVar;
                    dgqVarKq = dgqVar3;
                }
                com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVarKq2 = rhiVarCsi5.qip() == 2 ? kq(rhiVarCsi5, this.oq.kq(this.bob), new oq.bob((f20 - fOxe) - fPfu, (f21 - fLs) - fRz)) : dgqVarKq;
                String strMz = rhiVarCsi.mz();
                if (fMax2 > f21 && !TextUtils.equals(strMz, "flex-start")) {
                    strMz.hashCode();
                    if (strMz.equals("center")) {
                        f4 = (fMax2 - f21) / 2.0f;
                    } else {
                        f4 = !strMz.equals("flex-end") ? 0.0f : fMax2 - f21;
                    }
                }
                com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar4 = new com.bytedance.sdk.component.adexpress.dynamic.fou.oq();
                oqVar4.kq = dgqVarKq2.kq + fPfu;
                oqVar4.oq = dgqVarKq2.oq + fLs + f4;
                oqVar4.bob = (f20 - fOxe) - fPfu;
                oqVar4.fou = (f21 - fLs) - fRz;
                oqVar4.csi = oqVar2.csi + "." + next4.bob();
                oqVar4.syt = oqVar2;
                oqVar4.rhi = next4;
                float f23 = fMax;
                oqVar4.dgq = f23;
                list = list;
                oqVar4.nn = list;
                next4.bob(oqVar4.kq);
                oqVar4.rhi.fou(oqVar4.oq);
                oqVar4.rhi.csi(oqVar4.bob);
                oqVar4.rhi.rhi(oqVar4.fou);
                float f24 = f22;
                i = i3;
                oqVar2.rjo.get(i).add(kq(oqVar4, f24));
                if (rhiVarCsi5.qip() == 1) {
                    dgqVar = dgqVar3;
                } else if (rhiVarCsi5.qip() != 2) {
                    dgqVar = dgqVar3;
                    dgqVar.kq += f20 + f19;
                } else {
                    dgqVar = dgqVar3;
                }
                f17 = f24;
                fMax = f23;
                dgqVar2 = dgqVar;
                str = str3;
                str2 = str4;
                strWee = str5;
                fKq4 = f19;
                sytVar = sytVar2;
                it8 = it9;
            }
            com.bytedance.sdk.component.adexpress.dynamic.fou.dgq dgqVar4 = dgqVar2;
            f5 = f3;
            dgqVar4.kq = f5;
            dgqVar4.oq += fMax2 + f2;
            oqVar3 = oqVar;
            str = str;
            listSns = list2;
            fKq = f2;
            f11 = f17;
            f8 = f16;
            sytVar = sytVar;
        }
        return oqVar3;
    }

    private com.bytedance.sdk.component.adexpress.dynamic.fou.dgq kq(com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVar, oq.bob bobVar, oq.bob bobVar2) {
        float fNoa = rhiVar.noa();
        float fWxb = rhiVar.wxb();
        float fRao = rhiVar.rao();
        float fRrl = rhiVar.rrl();
        boolean zXk = rhiVar.xk();
        boolean zUi = rhiVar.ui();
        boolean zUaj = rhiVar.uaj();
        boolean zHlh = rhiVar.hlh();
        if (!zXk) {
            if (zUi) {
                float f = this.fou.kq;
                fNoa = ((f != 0.0f ? Math.min(f, bobVar.kq) : bobVar.kq) - fRao) - bobVar2.kq;
            } else {
                fNoa = 0.0f;
            }
        }
        if (!zUaj) {
            if (zHlh) {
                float f2 = this.fou.oq;
                if (f2 == 0.0f) {
                    f2 = bobVar.oq;
                }
                fWxb = (f2 - fRrl) - bobVar2.oq;
            } else {
                fWxb = 0.0f;
            }
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.fou.dgq(fNoa, fWxb);
    }

    private com.bytedance.sdk.component.adexpress.dynamic.fou.dgq kq(com.bytedance.sdk.component.adexpress.dynamic.fou.oq oqVar, com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVar, float f, float f2) {
        float f3;
        float f4;
        float f5 = oqVar.kq;
        float f6 = oqVar.oq;
        float fNoa = rhiVar.noa();
        float fWxb = rhiVar.wxb();
        float fRao = rhiVar.rao();
        float fRrl = rhiVar.rrl();
        boolean zXk = rhiVar.xk();
        boolean zUi = rhiVar.ui();
        boolean zUaj = rhiVar.uaj();
        boolean zHlh = rhiVar.hlh();
        String strYsx = rhiVar.ysx();
        float f7 = oqVar.bob;
        float f8 = oqVar.fou;
        if (TextUtils.equals(strYsx, AppEventsConstants.EVENT_PARAM_VALUE_NO)) {
            if (zXk) {
                f5 = oqVar.kq + fNoa;
            } else if (zUi) {
                f5 = ((oqVar.kq + f7) - fRao) - f;
            }
            if (zUaj) {
                f4 = oqVar.oq;
                f6 = f4 + fWxb;
            } else if (zHlh) {
                f3 = oqVar.oq;
                f6 = ((f3 + f8) - fRrl) - f2;
            }
        } else if (TextUtils.equals(strYsx, AppEventsConstants.EVENT_PARAM_VALUE_YES)) {
            f5 = oqVar.kq + ((f7 - f) / 2.0f);
            if (zUaj) {
                f4 = oqVar.oq;
                f6 = f4 + fWxb;
            } else if (zHlh) {
                f3 = oqVar.oq;
                f6 = ((f3 + f8) - fRrl) - f2;
            }
        } else if (TextUtils.equals(strYsx, "2")) {
            f6 = oqVar.oq + ((f8 - f2) / 2.0f);
            if (zXk) {
                f5 = oqVar.kq + fNoa;
            } else if (zUi) {
                f5 = ((oqVar.kq + f7) - fRao) - f;
            }
        } else if (TextUtils.equals(strYsx, "3")) {
            f5 = oqVar.kq + ((f7 - f) / 2.0f);
            f6 = oqVar.oq + ((f8 - f2) / 2.0f);
        }
        return new com.bytedance.sdk.component.adexpress.dynamic.fou.dgq(f5, f6);
    }
}
