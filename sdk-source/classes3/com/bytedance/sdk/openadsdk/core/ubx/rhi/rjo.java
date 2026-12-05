package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.core.mxq;
import com.bytedance.adsdk.ugeno.core.nze;
import com.bytedance.adsdk.ugeno.core.ubx;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.ktb;
import com.bytedance.sdk.openadsdk.core.model.uml;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends fou {
    private com.bytedance.adsdk.ugeno.oq.bob ebt;
    private boolean fgm;
    private float ha;
    private com.bytedance.adsdk.ugeno.oq.bob ibd;
    private boolean ktb;
    private com.bytedance.adsdk.ugeno.oq.bob ou;
    private com.bytedance.sdk.openadsdk.core.widget.csi rs;
    private float wf;
    private float zfx;

    public rjo(Context context, uml umlVar, boolean z2, kq kqVar, ViewGroup viewGroup) {
        super(context, umlVar, z2, kqVar, viewGroup);
        this.fgm = false;
        this.ktb = true;
        if (TextUtils.equals(this.jhe, "fullscreen_interstitial_ad")) {
            this.ha = this.csi.fxn();
        } else if (TextUtils.equals(this.jhe, "rewarded_video")) {
            this.ha = this.csi.hxh();
        }
    }

    private void bob(CharSequence charSequence, boolean z2, int i, boolean z3) {
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.ebt;
        if (bobVar != null && (bobVar instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.rhi)) {
            int i2 = 0;
            if (!z2 && !z3) {
                i2 = 8;
            }
            bobVar.bob(i2);
        }
    }

    private boolean mxq() {
        uml umlVar = this.csi;
        return umlVar != null && umlVar.kfr() == 1;
    }

    private void nze() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return;
        }
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarRhi = bobVar.rhi("RVCountdown");
        this.ou = bobVarRhi;
        if (bobVarRhi == 0) {
            this.ou = this.bob.rhi("FVCountdown");
        }
        if (this.ou == null) {
            this.ou = this.bob.rhi("AOCountdown");
        }
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarRhi2 = this.bob.rhi("RVSkipView");
        this.ebt = bobVarRhi2;
        if (bobVarRhi2 == 0) {
            this.ebt = this.bob.rhi("FVSkipView");
        }
        if (this.ebt == null) {
            this.ebt = this.bob.rhi("AOSkipView");
        }
    }

    private int suf() {
        wki();
        try {
            this.kq.kq(this.nb, this.bob);
            if (this.bob != null) {
                nze();
                vvw();
            }
            if (this instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) {
                return 0;
            }
            this.rhi.ktb().oq();
            this.rhi.ktb().bob();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return 139;
        } catch (Throwable unused3) {
            return 141;
        }
    }

    private void vvw() {
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.ou;
        if (bobVar != null) {
            bobVar.bob(8);
        }
        com.bytedance.adsdk.ugeno.oq.bob bobVar2 = this.ebt;
        if (bobVar2 != null) {
            bobVar2.bob(8);
        }
    }

    private void wki() {
        ubx ubxVar = new ubx();
        HashMap map = new HashMap();
        map.put("image_info", this.rhi.ubx());
        map.put("cache_dir", this.rhi.suf());
        ubxVar.kq(map);
        ubxVar.kq(this.oq);
        ubxVar.kq(this.fou);
        ubxVar.oq(this.nb);
        this.kq.kq("ad", ubxVar);
    }

    public int dgq() {
        wki();
        this.kq.kq((nze) this);
        this.kq.kq((mxq) this);
        if (mxq()) {
            this.kq.kq(new bob());
        }
        ktb ktbVarYo = this.csi.yo();
        if (ktbVarYo == null) {
            try {
                if (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou.kq(this.jhe)) {
                    this.bob = this.kq.kq(this.fou, this.nb, kq(ktbVarYo));
                } else {
                    this.bob = this.kq.kq(this.fou, this.nb, (JSONObject) null);
                }
            } catch (NoClassDefFoundError unused) {
                return 140;
            } catch (UnsatisfiedLinkError unused2) {
                return 139;
            } catch (Throwable unused3) {
                return 141;
            }
        } else {
            this.bob = this.kq.kq(this.fou, this.nb, kq(ktbVarYo));
        }
        if (this.bob != null) {
            nze();
            this.ibd = this.bob.rhi("ProgressBar");
            vvw();
        }
        if (this instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) {
            return 0;
        }
        this.rhi.ktb().oq();
        this.rhi.ktb().bob();
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public int fou() {
        if (!this.rhi.wf()) {
            return dgq();
        }
        fax.kq("UGenRender", "renderWidget: only update data");
        return suf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public JSONObject kq() {
        JSONObject jSONObjectBob = this.rhi.bob();
        if (jSONObjectBob != null) {
            return jSONObjectBob.optJSONObject("xTemplate");
        }
        return null;
    }

    public void nn() {
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.kq(this.bob, "videoFail", new Object[0]);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public JSONObject oq() {
        return this.rhi.bob();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public com.bytedance.adsdk.ugeno.oq.bob rjo() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return null;
        }
        return bobVar.rhi("Playable");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou, com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTime(CharSequence charSequence, int i, int i2, boolean z2) {
        vvw vvwVar;
        if (this.bob == null) {
            return;
        }
        boolean z3 = i == 1;
        if (TextUtils.equals(this.jhe, "open_ad") && (vvwVar = this.kq) != null) {
            vvwVar.kq(this.bob, "countdown", charSequence);
        }
        oq(charSequence, z3, i2, z2);
        kq(charSequence, z3, i2, z2);
        bob(charSequence, z3, i2, z2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public com.bytedance.adsdk.ugeno.oq.bob syt() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return null;
        }
        return bobVar.rhi("VideoV3");
    }

    public void ubx() {
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.kq(this.bob, "show", new Object[0]);
        }
    }

    private void oq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        int i2;
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.ibd;
        if (bobVar != null && (bobVar instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.fou.bob)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                fax.bob("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (z3 || i2 <= 0 || z2) {
                ((com.bytedance.sdk.openadsdk.core.ubx.oq.fou.bob) this.ibd).bob(8);
                return;
            }
            if (this.ktb) {
                this.zfx = i;
                this.ktb = false;
            }
            float f = (float) (((double) this.wf) + ((0.5d / ((double) this.zfx)) * 100.0d));
            this.wf = f;
            this.kq.oq(this.bob, "ProgressBar://progress", Float.valueOf(f), Float.valueOf(this.ha));
            ((com.bytedance.sdk.openadsdk.core.ubx.oq.fou.bob) this.ibd).rjo(500);
            ((com.bytedance.sdk.openadsdk.core.ubx.oq.fou.bob) this.ibd).kq((int) this.wf);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public void kq(com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        this.rs = csiVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou, com.bytedance.adsdk.ugeno.core.nze
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, com.bytedance.adsdk.ugeno.fou.rhi.kq kqVar) {
        int i = 7;
        int i2 = 5;
        int i3 = -1;
        if (this.syt == null || kqVar == null) {
            return;
        }
        String strOq = kqVar.oq();
        strOq.hashCode();
        switch (strOq) {
            case "sendLogExtra":
                new syt().kq("sendLogExtra", this.csi, this.jhe, kqVar.bob());
                break;
            case "sendAdExtra":
                new syt().kq("sendAdExtra", this.csi, this.jhe, kqVar.bob());
                break;
            case "openPrivacy":
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "pauseVideo":
            case "videoControl":
                i = 4;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "skip":
                i = 6;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "openPlayable":
                com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar = this.dgq;
                if (nzeVar != null) {
                    nzeVar.oq((JSONObject) null);
                    break;
                }
                break;
            case "convert":
                i = 2;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "muteVideo":
                i = i2;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "openLinks":
                new rhi().kq(kq(bobVar.ubx()), this.oq instanceof Activity, this.csi, this.jhe, kqVar.bob(), this.rs);
                break;
            case "speedVideoOrTimer":
                fax.oq("UGenRender", "onUGenEvent: " + kqVar.bob());
                i2 = 13;
                if (kqVar.bob() != null && !kqVar.bob().isEmpty()) {
                    try {
                        i3 = Integer.parseInt(kqVar.bob().get("switch"));
                    } catch (Throwable th) {
                        fax.bob("UGenRender", th);
                    }
                    break;
                }
                i = i2;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            case "dislike":
                i = 3;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
            default:
                i = 0;
                this.syt.kq(bobVar.ubx(), i, new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).bob(i3).kq(this.uml).kq(true).kq(bobVar.xn()).oq(false).kq());
                break;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou, com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setSoundMute(boolean z2) {
    }

    private void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        int i2;
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.ou;
        if (bobVar != null && (bobVar instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.oq)) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                fax.bob("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z3 && i2 > 0 && !this.fgm) {
                this.ou.bob(0);
                if (!z2 && this.rhi.kq() && com.bytedance.sdk.component.adexpress.fou.rhi.oq(this.rhi.fou())) {
                    ((com.bytedance.sdk.openadsdk.core.ubx.oq.oq) this.ou).suf(String.valueOf(i));
                    return;
                } else if (!"open_ad".equals(this.rhi.fou()) && this.rhi.kq()) {
                    this.fgm = true;
                    this.ou.bob(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.ubx.oq.oq) this.ou).suf(String.valueOf(charSequence));
                    return;
                }
            }
            this.ou.bob(8);
        }
    }

    private Context kq(View view) {
        Activity activityKq = view != null ? com.bytedance.sdk.component.utils.oq.kq(view) : null;
        return activityKq == null ? this.oq : activityKq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ubx.rhi.fou
    public void kq(long j, long j2) {
        super.kq(j, j2);
        vvw vvwVar = this.kq;
        if (vvwVar != null) {
            vvwVar.kq(this.bob, "videoProgress", Long.valueOf(j), Long.valueOf(j2));
        }
    }

    public JSONObject kq(ktb ktbVar) {
        if (ktbVar != null) {
            return ktbVar.csi();
        }
        return null;
    }
}
