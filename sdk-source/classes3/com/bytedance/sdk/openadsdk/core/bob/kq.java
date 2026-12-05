package com.bytedance.sdk.openadsdk.core.bob;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.dgq.syt;
import com.bytedance.sdk.openadsdk.core.model.dgq;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.model.vvw;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.mxq;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends oq {
    private boolean bob;
    private boolean kq;
    private int nz;
    private boolean oq;
    private WeakReference<InterfaceC0055kq> wf;
    private boolean xn;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.bob.kq$kq, reason: collision with other inner class name */
    public interface InterfaceC0055kq {
        long getVideoProgress();
    }

    public kq(@NonNull Context context, @NonNull uml umlVar, @NonNull String str, int i) {
        super(context, umlVar, str, i);
        this.kq = true;
        this.oq = false;
        this.bob = false;
        this.xn = false;
    }

    private boolean dgq() {
        uml umlVar = ((oq) this).rhi;
        if (umlVar == null || syt()) {
            return false;
        }
        if (umlVar.pcj() != 5 && umlVar.pcj() != 15) {
            return false;
        }
        if (this.nz == 0) {
            this.nz = umlVar.ain();
        }
        oq();
        kq();
        bob();
        if (this.nz == 5 && rjo() && kq() && !oq() && !bob()) {
            return false;
        }
        int i = this.nz;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean rjo() {
        uml umlVar = ((oq) this).rhi;
        return uml.csi(umlVar) && umlVar.rrl() == 1;
    }

    private boolean syt() {
        return this instanceof syt;
    }

    public boolean bob() {
        return false;
    }

    public void fou(boolean z2) {
        this.xn = z2;
    }

    public void kq(boolean z2) {
        this.kq = z2;
    }

    public boolean oq() {
        return false;
    }

    private boolean bob(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof com.bytedance.sdk.openadsdk.core.wki.oq.rhi) || view.getId() == mxq.vt || view.getId() == mxq.tvh || view.getId() == mxq.wbn || view.getId() == mxq.syw || view.getId() == mxq.ls || view.getId() == 520093726 || view.getId() == mxq.fsp) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (bob(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x021e  */
    /* JADX WARN: Code duplicated, block: B:167:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:180:0x032e  */
    /* JADX WARN: Code duplicated, block: B:182:0x0332  */
    /* JADX WARN: Code duplicated, block: B:184:0x0336  */
    /* JADX WARN: Code duplicated, block: B:186:0x033e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0341  */
    /* JADX WARN: Code duplicated, block: B:190:0x034b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0353  */
    /* JADX WARN: Code duplicated, block: B:194:0x0357 A[Catch: Exception -> 0x036f, TryCatch #0 {Exception -> 0x036f, blocks: (B:191:0x034e, B:194:0x0357, B:196:0x0360, B:200:0x036c, B:198:0x0364), top: B:224:0x034e }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0364 A[Catch: Exception -> 0x036f, TryCatch #0 {Exception -> 0x036f, blocks: (B:191:0x034e, B:194:0x0357, B:196:0x0360, B:200:0x036c, B:198:0x0364), top: B:224:0x034e }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0371  */
    /* JADX WARN: Code duplicated, block: B:204:0x0377  */
    /* JADX WARN: Code duplicated, block: B:205:0x037a  */
    /* JADX WARN: Code duplicated, block: B:208:0x0382  */
    /* JADX WARN: Code duplicated, block: B:211:0x0388  */
    /* JADX WARN: Code duplicated, block: B:214:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:216:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:217:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    @Override // com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
    public void kq(View view, float f, float f2, float f3, float f4, SparseArray<bob.kq> sparseArray, boolean z2) {
        String str;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        JSONObject jSONObject;
        boolean z3;
        int i;
        JSONObject jSONObject2;
        View view2;
        int i2;
        Object tag;
        Activity activityKq;
        Context context;
        boolean z4;
        int i3;
        String strZe;
        if (kq(view, 2, f, f2, f3, f4, sparseArray, z2)) {
            return;
        }
        uml umlVar = ((oq) this).rhi;
        umlVar.wki(true);
        umlVar.fc();
        if (!umlVar.fax()) {
            umlVar.bob(true);
        }
        if (uml.csi(umlVar)) {
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, ((oq) this).rjo, umlVar.lkh());
        }
        if (this.wki != null) {
            if (this.mxq == null) {
                this.mxq = new HashMap();
            }
            this.mxq.put("duration", Long.valueOf(this.wki.rhi()));
        }
        int iVni = umlVar.vni();
        umlVar.pfu(0);
        com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar = this.nze;
        if (bobVar != null) {
            bobVar.kq(iVni > 0 ? iVni : 0);
        }
        Map<String, Object> map = this.mxq;
        if (map != null) {
            map.remove("dsp_click_type");
            this.mxq.remove("click_probability_jump");
            this.mxq.remove("auto_click");
        }
        boolean zBns = umlVar.bns();
        if (iVni > 0) {
            if (this.mxq == null) {
                this.mxq = new HashMap();
            }
            if (zBns && iVni < 11) {
                this.mxq.put("dsp_click_type", Integer.valueOf(iVni));
            }
            if (iVni >= 11 && umlVar.ty() == 0) {
                this.mxq.put("click_probability_jump", Integer.valueOf(dgq.kq(iVni)));
            }
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = umlVar.ovs();
        if (zBns || fouVarOvs != null) {
            WeakReference<InterfaceC0055kq> weakReference = this.wf;
            long videoProgress = (weakReference == null || weakReference.get() == null) ? 0L : this.wf.get().getVideoProgress();
            if (!zBns && fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.rjo(videoProgress);
            }
            if (zBns) {
                if (view != null) {
                    Object tag2 = view.getTag(570425345);
                    if (tag2 instanceof String) {
                        str = (String) tag2;
                    } else {
                        str = "VAST_ACTION_BUTTON";
                    }
                } else {
                    str = "VAST_ACTION_BUTTON";
                }
                com.bytedance.sdk.openadsdk.core.vvw.kq kqVarHw = umlVar.hw();
                if (kqVarHw != null) {
                    kqVarHw.csi(str);
                    if (!TextUtils.isEmpty(str)) {
                        kq(str);
                    }
                    if ("VAST_ICON".equals(str)) {
                        com.bytedance.sdk.openadsdk.core.vvw.oq oqVarOq = kqVarHw.oq();
                        if (oqVarOq != null) {
                            oqVarOq.kq(videoProgress);
                        }
                    } else if ("VAST_END_CARD".equals(str)) {
                        com.bytedance.sdk.openadsdk.core.vvw.bob bobVarBob = kqVarHw.bob();
                        if (bobVarBob != null) {
                            bobVarBob.kq(videoProgress);
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq2 = kqVarHw.kq();
                        if (fouVarKq2 != null) {
                            fouVarKq2.rjo(videoProgress);
                        }
                    }
                }
            }
        }
        if (dgq() && bob(view) && !this.bob) {
            super.kq(view, f, f2, f3, f4, sparseArray, z2);
            return;
        }
        if (this.fou == null) {
            this.fou = sns.kq();
        }
        if (this.fou != null && kq(view, z2)) {
            JSONObject jSONObjectKq = fax.kq(view);
            com.bytedance.sdk.openadsdk.core.model.mxq mxqVar = this.csi;
            if (mxqVar != null) {
                int i4 = mxqVar.syt;
                JSONObject jSONObject3 = mxqVar.dgq;
                JSONObject jSONObject4 = mxqVar.wki;
                i = i4;
                z3 = mxqVar.suf;
                jSONObject = jSONObject3;
                jSONObject2 = jSONObject4;
            } else {
                jSONObject = jSONObjectKq;
                z3 = false;
                i = -1;
                jSONObject2 = null;
            }
            long j = this.nb;
            long j2 = this.ou;
            WeakReference<View> weakReference2 = this.dgq;
            vvw vvwVarKq = kq(f, f2, f3, f4, sparseArray, j, j2, weakReference2 == null ? fou() : weakReference2.get(), csi(), bss.syt(this.fou), bss.nn(this.fou), bss.dgq(this.fou), i, jSONObject, jSONObject2);
            this.nn = vvwVarKq;
            if (z3) {
                com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVarKq, ((oq) this).rjo, true, this.mxq, z2 ? 1 : 2);
                return;
            }
            int iWqw = umlVar.wqw();
            if (iWqw == 2 || iWqw == 3) {
                view2 = view;
                if (iWqw == 3) {
                    strZe = umlVar.ze();
                    if (!TextUtils.isEmpty(strZe) || !strZe.contains("play.google.com/store")) {
                        if (this.vvw == null || this.oq) {
                            vvw vvwVar = this.nn;
                            String str2 = ((oq) this).rjo;
                            Map<String, Object> map2 = this.mxq;
                            if (z2) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar, str2, true, map2, i2);
                        }
                        if (view2 != null) {
                            try {
                                tag = view2.getTag(520093762);
                            } catch (Exception unused) {
                            }
                        } else {
                            tag = null;
                        }
                        if ((view2 == null && (view.getId() == 520093726 || (view2 instanceof com.bytedance.sdk.openadsdk.core.wki.oq.rhi))) || Boolean.TRUE.equals(tag)) {
                            nz.kq(true);
                        }
                        activityKq = view2 != null ? com.bytedance.sdk.component.utils.oq.kq(view) : null;
                        if (activityKq == null) {
                            context = this.fou;
                        } else {
                            context = activityKq;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar) || !this.xn) {
                            boolean zKq = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                            umlVar.rhi(SystemClock.elapsedRealtime());
                            nz.kq(false);
                            z4 = zKq;
                        } else {
                            z4 = false;
                        }
                        if (this.kq) {
                            vvw vvwVar2 = this.nn;
                            String str3 = ((oq) this).rjo;
                            Map<String, Object> map3 = this.mxq;
                            if (z2) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar2, str3, z4, map3, i3);
                        }
                    } else if (!com.bytedance.sdk.openadsdk.fax.kq.kq.oq.kq(this.fou, strZe, strZe.substring(strZe.indexOf("?id=") + 4), ((oq) this).rjo, umlVar)) {
                        if (this.vvw == null) {
                            vvw vvwVar3 = this.nn;
                            String str4 = ((oq) this).rjo;
                            Map<String, Object> map4 = this.mxq;
                            if (z2) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar3, str4, true, map4, i2);
                        } else {
                            vvw vvwVar4 = this.nn;
                            String str5 = ((oq) this).rjo;
                            Map<String, Object> map5 = this.mxq;
                            if (z2) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar4, str5, true, map5, i2);
                        }
                        if (view2 != null) {
                            tag = view2.getTag(520093762);
                        } else {
                            tag = null;
                        }
                        if (view2 == null) {
                            nz.kq(true);
                        } else {
                            nz.kq(true);
                        }
                        if (view2 != null) {
                        }
                        if (activityKq == null) {
                            context = this.fou;
                        } else {
                            context = activityKq;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
                            boolean zKq2 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                            umlVar.rhi(SystemClock.elapsedRealtime());
                            nz.kq(false);
                            z4 = zKq2;
                        } else {
                            boolean zKq3 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                            umlVar.rhi(SystemClock.elapsedRealtime());
                            nz.kq(false);
                            z4 = zKq3;
                        }
                        if (this.kq) {
                            vvw vvwVar5 = this.nn;
                            String str6 = ((oq) this).rjo;
                            Map<String, Object> map6 = this.mxq;
                            if (z2) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar5, str6, z4, map6, i3);
                        }
                    } else if (this.kq) {
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, ((oq) this).rjo, true, this.mxq, z2 ? 1 : 2);
                    }
                } else {
                    if (this.vvw == null) {
                        vvw vvwVar6 = this.nn;
                        String str7 = ((oq) this).rjo;
                        Map<String, Object> map7 = this.mxq;
                        if (z2) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar6, str7, true, map7, i2);
                    } else {
                        vvw vvwVar7 = this.nn;
                        String str8 = ((oq) this).rjo;
                        Map<String, Object> map8 = this.mxq;
                        if (z2) {
                            i2 = 1;
                        } else {
                            i2 = 2;
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar7, str8, true, map8, i2);
                    }
                    if (view2 != null) {
                        tag = view2.getTag(520093762);
                    } else {
                        tag = null;
                    }
                    if (view2 == null) {
                        nz.kq(true);
                    } else {
                        nz.kq(true);
                    }
                    if (view2 != null) {
                    }
                    if (activityKq == null) {
                        context = this.fou;
                    } else {
                        context = activityKq;
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
                        boolean zKq4 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                        umlVar.rhi(SystemClock.elapsedRealtime());
                        nz.kq(false);
                        z4 = zKq4;
                    } else {
                        boolean zKq5 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                        umlVar.rhi(SystemClock.elapsedRealtime());
                        nz.kq(false);
                        z4 = zKq5;
                    }
                    if (this.kq) {
                        vvw vvwVar8 = this.nn;
                        String str9 = ((oq) this).rjo;
                        Map<String, Object> map9 = this.mxq;
                        if (z2) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar8, str9, z4, map9, i3);
                    }
                }
            } else if (iWqw != 4) {
                if (iWqw == 5) {
                    String strOq = oq(((oq) this).rjo);
                    if (!TextUtils.isEmpty(strOq)) {
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click_call", umlVar, this.nn, strOq, true, this.mxq, z2 ? 1 : 2);
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, ((oq) this).rjo, wol.oq(view.getContext(), umlVar.ax()), this.mxq, z2 ? 1 : 2);
                    view2 = view;
                } else if (iWqw != 8) {
                    view2 = view;
                    iWqw = -1;
                } else {
                    view2 = view;
                    if (iWqw == 3) {
                        strZe = umlVar.ze();
                        if (!TextUtils.isEmpty(strZe)) {
                            if (this.vvw == null) {
                                vvw vvwVar9 = this.nn;
                                String str10 = ((oq) this).rjo;
                                Map<String, Object> map10 = this.mxq;
                                if (z2) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar9, str10, true, map10, i2);
                            } else {
                                vvw vvwVar10 = this.nn;
                                String str11 = ((oq) this).rjo;
                                Map<String, Object> map11 = this.mxq;
                                if (z2) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar10, str11, true, map11, i2);
                            }
                            if (view2 != null) {
                                tag = view2.getTag(520093762);
                            } else {
                                tag = null;
                            }
                            if (view2 == null) {
                                nz.kq(true);
                            } else {
                                nz.kq(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityKq == null) {
                                context = this.fou;
                            } else {
                                context = activityKq;
                            }
                            if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
                                boolean zKq6 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                                umlVar.rhi(SystemClock.elapsedRealtime());
                                nz.kq(false);
                                z4 = zKq6;
                            } else {
                                boolean zKq7 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                                umlVar.rhi(SystemClock.elapsedRealtime());
                                nz.kq(false);
                                z4 = zKq7;
                            }
                            if (this.kq) {
                                vvw vvwVar11 = this.nn;
                                String str12 = ((oq) this).rjo;
                                Map<String, Object> map12 = this.mxq;
                                if (z2) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar11, str12, z4, map12, i3);
                            }
                        } else {
                            if (this.vvw == null) {
                                vvw vvwVar12 = this.nn;
                                String str13 = ((oq) this).rjo;
                                Map<String, Object> map13 = this.mxq;
                                if (z2) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar12, str13, true, map13, i2);
                            } else {
                                vvw vvwVar13 = this.nn;
                                String str14 = ((oq) this).rjo;
                                Map<String, Object> map14 = this.mxq;
                                if (z2) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar13, str14, true, map14, i2);
                            }
                            if (view2 != null) {
                                tag = view2.getTag(520093762);
                            } else {
                                tag = null;
                            }
                            if (view2 == null) {
                                nz.kq(true);
                            } else {
                                nz.kq(true);
                            }
                            if (view2 != null) {
                            }
                            if (activityKq == null) {
                                context = this.fou;
                            } else {
                                context = activityKq;
                            }
                            if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
                                boolean zKq8 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                                umlVar.rhi(SystemClock.elapsedRealtime());
                                nz.kq(false);
                                z4 = zKq8;
                            } else {
                                boolean zKq9 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                                umlVar.rhi(SystemClock.elapsedRealtime());
                                nz.kq(false);
                                z4 = zKq9;
                            }
                            if (this.kq) {
                                vvw vvwVar14 = this.nn;
                                String str15 = ((oq) this).rjo;
                                Map<String, Object> map15 = this.mxq;
                                if (z2) {
                                    i3 = 1;
                                } else {
                                    i3 = 2;
                                }
                                com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar14, str15, z4, map15, i3);
                            }
                        }
                    } else {
                        if (this.vvw == null) {
                            vvw vvwVar15 = this.nn;
                            String str16 = ((oq) this).rjo;
                            Map<String, Object> map16 = this.mxq;
                            if (z2) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar15, str16, true, map16, i2);
                        } else {
                            vvw vvwVar16 = this.nn;
                            String str17 = ((oq) this).rjo;
                            Map<String, Object> map17 = this.mxq;
                            if (z2) {
                                i2 = 1;
                            } else {
                                i2 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click_button", umlVar, vvwVar16, str17, true, map17, i2);
                        }
                        if (view2 != null) {
                            tag = view2.getTag(520093762);
                        } else {
                            tag = null;
                        }
                        if (view2 == null) {
                            nz.kq(true);
                        } else {
                            nz.kq(true);
                        }
                        if (view2 != null) {
                        }
                        if (activityKq == null) {
                            context = this.fou;
                        } else {
                            context = activityKq;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(umlVar)) {
                            boolean zKq10 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                            umlVar.rhi(SystemClock.elapsedRealtime());
                            nz.kq(false);
                            z4 = zKq10;
                        } else {
                            boolean zKq11 = nz.kq(context, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                            umlVar.rhi(SystemClock.elapsedRealtime());
                            nz.kq(false);
                            z4 = zKq11;
                        }
                        if (this.kq) {
                            vvw vvwVar17 = this.nn;
                            String str18 = ((oq) this).rjo;
                            Map<String, Object> map18 = this.mxq;
                            if (z2) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, vvwVar17, str18, z4, map18, i3);
                        }
                    }
                }
            } else if (!ha.oq(umlVar) || (this.vvw == null && this.sns == null)) {
                view2 = view;
                com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar2 = this.nze;
                if (bobVar2 != null) {
                    bobVar2.kq(umlVar);
                    Map<String, Object> map19 = this.mxq;
                    if (umlVar.fax() && !umlVar.gm()) {
                        map19.put("auto_click", Boolean.TRUE);
                        umlVar.fou(false);
                    }
                    if (this.kq) {
                        com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, ((oq) this).rjo, true, map19, z2 ? 1 : 2);
                    }
                }
            } else {
                view2 = view;
                activityKq = view2 != null ? com.bytedance.sdk.component.utils.oq.kq(view) : null;
                boolean zKq12 = nz.kq(activityKq == null ? this.fou : activityKq, umlVar, this.syt, this.vvw, this.sns, ((oq) this).rjo, this.nze, true, iVni);
                if (this.kq) {
                    com.bytedance.sdk.openadsdk.fou.bob.kq("click", umlVar, this.nn, ((oq) this).rjo, zKq12, this.mxq, z2 ? 1 : 2);
                }
            }
            oq.kq kqVar = this.ubx;
            if (kqVar != null) {
                kqVar.kq(view2, iWqw);
            }
        }
    }

    public void oq(boolean z2) {
        this.oq = z2;
    }

    private String oq(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return "banner_call";
            case "open_ad":
                return "open_ad";
            case "embeded_ad":
                return "feed_call";
            case "interaction":
                return "interaction_call";
            case "slide_banner_ad":
                return "banner_call";
            default:
                return "";
        }
    }

    public void bob(boolean z2) {
        this.bob = z2;
    }

    public boolean kq() {
        uml umlVar = ((oq) this).rhi;
        if (umlVar == null) {
            return true;
        }
        int iOq = sns.fou().oq(umlVar.tt());
        int iBob = wcx.bob(sns.kq());
        if (iOq == 1) {
            return wol.fou(iBob);
        }
        if (iOq == 2) {
            return wol.csi(iBob) || wol.fou(iBob) || wol.rhi(iBob);
        }
        if (iOq != 3) {
            return iOq != 5 || wol.fou(iBob) || wol.rhi(iBob);
        }
        return false;
    }

    public void kq(InterfaceC0055kq interfaceC0055kq) {
        this.wf = new WeakReference<>(interfaceC0055kq);
    }
}
