package com.bytedance.sdk.openadsdk.core.ubx.rhi;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.mxq;
import com.bytedance.adsdk.ugeno.core.nze;
import com.bytedance.adsdk.ugeno.core.vvw;
import com.bytedance.adsdk.ugeno.core.wki;
import com.bytedance.sdk.component.adexpress.oq.suf;
import com.bytedance.sdk.openadsdk.core.dgq.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.facebook.internal.AnalyticsEvents;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements mxq, nze, com.bytedance.sdk.component.adexpress.dynamic.fou, com.bytedance.sdk.component.adexpress.oq.fou<View> {
    private static float fgm = 0.0f;
    private static float ha = 0.0f;
    private static long ibd = 0;
    protected static int mq = 24;
    private static float rs;
    private static float zfx;
    protected com.bytedance.adsdk.ugeno.oq.bob<View> bob;
    protected uml csi;
    protected com.bytedance.sdk.openadsdk.core.dgq.nze dgq;
    private boolean ebt;
    protected JSONObject fou;
    protected long gm;
    protected String jhe;
    protected vvw kq;
    private csi ktb;
    protected float mxq;
    protected JSONObject nb;
    protected suf nn;
    protected float nze;
    protected Context oq;
    private com.bytedance.sdk.component.adexpress.oq.rjo ou;
    protected kq rhi;
    protected FrameLayout rjo;
    protected float sns;
    protected float suf;
    protected com.bytedance.sdk.component.adexpress.oq.syt syt;
    protected com.bytedance.adsdk.ugeno.oq.bob vvw;
    protected long wcx;
    private fax wf;
    protected com.bytedance.adsdk.ugeno.oq.bob wki;
    protected boolean fax = true;
    public SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> uml = new SparseArray<>();
    private String xn = "";
    private final com.bytedance.sdk.component.syt.syt nz = new com.bytedance.sdk.component.syt.syt("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.ubx.rhi.fou.1
        @Override // java.lang.Runnable
        public void run() {
            fou fouVar = fou.this;
            fouVar.fou = fouVar.kq();
            if (fou.this.wf != null) {
                fou fouVar2 = fou.this;
                fouVar2.xn = fouVar2.wf.getUgenTemplateErrorReason();
            } else {
                fou.this.xn = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.suf.bob().post(fou.this.yyl);
        }
    };
    private final Runnable yyl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ubx.rhi.fou.2
        @Override // java.lang.Runnable
        public void run() {
            if (fou.this.ou != null) {
                fou fouVar = fou.this;
                fouVar.oq(fouVar.ou);
            }
        }
    };
    private boolean wol = false;
    protected AtomicBoolean ubx = new AtomicBoolean(false);

    static {
        if (sns.kq() != null) {
            mq = sns.oq();
        }
    }

    public fou(Context context, uml umlVar, boolean z2, kq kqVar, ViewGroup viewGroup) {
        this.oq = context;
        this.ebt = z2;
        this.kq = new vvw(context);
        this.csi = umlVar;
        this.rhi = kqVar;
        this.rjo = new FrameLayout(context);
        if (viewGroup instanceof fax) {
            this.wf = (fax) viewGroup;
        }
        this.jhe = kqVar.fou();
        JSONObject jSONObjectOq = oq();
        this.nb = jSONObjectOq;
        this.ktb = new csi(this.oq, this.csi, this.jhe, jSONObjectOq);
    }

    private void dgq() {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi;
        if (this.bob == null) {
            return;
        }
        if (this.csi.ns() && (bobVarCsi = this.bob.csi("tvskip")) != 0) {
            bobVarCsi.bob(8);
        }
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi2 = this.bob.csi("skip");
        if (bobVarCsi2 != 0 && (bobVarCsi2 instanceof com.bytedance.adsdk.ugeno.dgq.fou.bob)) {
            if (!ubx.bob().suf(String.valueOf(this.csi.tt())) || this.csi.ui() == 5 || this.csi.ui() == 6 || this.csi.uc() == 3) {
                ((com.bytedance.adsdk.ugeno.dgq.fou.bob) bobVarCsi2).nze("local://tt_close_btn");
                bobVarCsi2.oq();
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.fou
    public View csi() {
        return this.rjo;
    }

    public int fou() {
        this.kq.kq((nze) this);
        this.kq.kq((mxq) this);
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVarKq = this.kq.kq(this.fou);
        this.bob = bobVarKq;
        csi csiVar = this.ktb;
        if (csiVar != null && bobVarKq != null) {
            csiVar.kq(bobVarKq);
        }
        if (!(this instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou)) {
            this.rhi.ktb().oq();
            this.rhi.ktb().bob();
        }
        this.kq.oq(this.nb);
        return 0;
    }

    public void kq(long j, long j2) {
    }

    public com.bytedance.adsdk.ugeno.oq.bob rhi() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return null;
        }
        return bobVar.rhi("PlayableComponent");
    }

    public com.bytedance.adsdk.ugeno.oq.bob rjo() {
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setSoundMute(boolean z2) {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi;
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null || (bobVarCsi = bobVar.csi("mute")) == 0) {
            return;
        }
        if (z2) {
            ((com.bytedance.adsdk.ugeno.dgq.fou.bob) bobVarCsi).nze("local://tt_reward_full_mute");
        } else {
            ((com.bytedance.adsdk.ugeno.dgq.fou.bob) bobVarCsi).nze("local://tt_reward_full_unmute");
        }
        bobVarCsi.oq();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTime(CharSequence charSequence, int i, int i2, boolean z2) {
        if (this.bob == null) {
            return;
        }
        boolean z3 = i == 1;
        kq(charSequence, z3, i2, z2);
        oq(charSequence, z3, i2, z2);
    }

    public com.bytedance.adsdk.ugeno.oq.bob syt() {
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null) {
            return null;
        }
        return bobVar.csi(AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_VIDEO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(com.bytedance.sdk.component.adexpress.oq.rjo rjoVar) {
        if (this instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) {
            this.rhi.csi().rhi();
        } else {
            this.rhi.ktb().kq();
        }
        if (this.fou == null) {
            rjoVar.kq(133, "ugen template is null real reason is " + this.xn);
            return;
        }
        if (this.nb == null) {
            rjoVar.kq(133, "ugen data is null");
            return;
        }
        int iFou = fou();
        if (this.kq.kq()) {
            List<String> listOq = this.kq.oq();
            if (listOq == null) {
                rjoVar.kq(138, "unknow widget");
                return;
            }
            rjoVar.kq(138, "unknow widget;" + listOq.toString());
            return;
        }
        if (iFou != 0) {
            rjoVar.kq(iFou, "ugen render fail");
            return;
        }
        if (this.bob == null) {
            rjoVar.kq(138, "ugen render error");
            return;
        }
        oq oqVar = new oq();
        this.nn = oqVar;
        oqVar.kq(true);
        this.nn.kq(bob());
        setSoundMute(this.ebt);
        dgq();
        com.bytedance.adsdk.ugeno.oq.bob bobVarSyt = syt();
        this.vvw = bobVarSyt;
        if (bobVarSyt != null && (bobVarSyt instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.rhi.oq)) {
            ((oq) this.nn).kq((FrameLayout) ((com.bytedance.sdk.openadsdk.core.ubx.oq.rhi.oq) bobVarSyt).fou());
        }
        csi csiVar = this.ktb;
        if (csiVar != null) {
            csiVar.kq();
        }
        com.bytedance.adsdk.ugeno.oq.bob bobVarRhi = rhi();
        this.wki = bobVarRhi;
        if (bobVarRhi != null && (bobVarRhi instanceof com.bytedance.adsdk.ugeno.dgq.oq.oq)) {
            ((oq) this.nn).oq((FrameLayout) bobVarRhi.ubx());
        }
        if (ha.bob(this.csi)) {
            com.bytedance.adsdk.ugeno.oq.bob bobVarRjo = rjo();
            if (bobVarRjo instanceof com.bytedance.sdk.openadsdk.core.ubx.oq.bob.oq) {
                ((oq) this.nn).bob(((com.bytedance.sdk.openadsdk.core.ubx.oq.bob.oq) bobVarRjo).fou());
            }
        }
        int iNz = this.bob.nz();
        int iYyl = this.bob.yyl();
        this.rjo.removeAllViews();
        this.rjo.addView(this.bob.ubx(), new FrameLayout.LayoutParams(iNz, iYyl));
        float fHa = this.rhi.ha();
        float fFgm = this.rhi.fgm();
        float fOq = bss.oq(this.oq, fHa);
        float fOq2 = bss.oq(this.oq, fFgm);
        if (bob() != 7) {
            this.rjo.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        } else if (fFgm <= 0.0f) {
            this.rjo.setLayoutParams(new FrameLayout.LayoutParams((int) fOq, -2));
        } else {
            this.rjo.setLayoutParams(new FrameLayout.LayoutParams((int) fOq, (int) fOq2));
        }
        if (fFgm <= 0.0f || fHa <= 0.0f) {
            this.rjo.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iBob = bss.bob(this.oq, this.rjo.getMeasuredWidth());
            int iBob2 = bss.bob(this.oq, this.rjo.getMeasuredHeight());
            this.nn.kq(iBob);
            this.nn.oq(iBob2);
        } else {
            this.nn.kq(fHa);
            this.nn.oq(fFgm);
        }
        if (this.ubx.get()) {
            rjoVar.kq(137, "ugen render timeout");
        } else {
            this.kq.kq(this.bob, "renderDidFinish", new Object[0]);
            rjoVar.kq(this.rjo, this.nn);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.fou
    public int bob() {
        return this.csi.mz();
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, String str, com.bytedance.adsdk.ugeno.fou.rhi.kq kqVar) {
    }

    public void kq(uml umlVar, boolean z2, kq kqVar, ViewGroup viewGroup) {
        this.csi = umlVar;
        this.rhi = kqVar;
        this.jhe = kqVar.fou();
        this.nb = oq();
        if (viewGroup instanceof fax) {
            this.wf = (fax) viewGroup;
        }
        this.ebt = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.fou
    public void kq(com.bytedance.sdk.component.adexpress.oq.rjo rjoVar) {
        this.ou = rjoVar;
        nz.oq(this.nz);
    }

    public JSONObject kq() {
        return this.rhi.bob();
    }

    public void kq(boolean z2) {
        this.ubx.set(z2);
    }

    public void kq(com.bytedance.sdk.component.adexpress.oq.syt sytVar) {
        this.syt = sytVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.dgq.nze nzeVar) {
        this.dgq = nzeVar;
    }

    public void kq(com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        csi csiVar2 = this.ktb;
        if (csiVar2 != null) {
            csiVar2.kq(csiVar);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void onvideoComplate() {
    }

    @Override // com.bytedance.adsdk.ugeno.core.nze
    public void kq(wki wkiVar, nze.oq oqVar, nze.kq kqVar) {
        if (wkiVar == null) {
            return;
        }
        if (wkiVar.oq() == 1 || wkiVar.oq() == 4) {
            kq(wkiVar);
        }
        if (wkiVar.oq() == 10) {
            kq(wkiVar.bob());
        }
        if (oqVar == null || wkiVar.fou() == null) {
            return;
        }
        oqVar.kq(wkiVar.fou());
    }

    private void kq(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi;
        if (this.bob == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (bobVarCsi = this.bob.csi(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            bobVarCsi.bob(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            bobVarCsi.bob(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTimeUpdate(int i) {
    }

    private void kq(wki wkiVar) {
        JSONObject jSONObjectFou;
        boolean zKq;
        int i;
        String str;
        csi csiVar;
        csi csiVar2;
        csi csiVar3;
        int i2 = 5;
        boolean z2 = true;
        if (this.syt == null) {
            return;
        }
        String strOptString = wkiVar.bob().optString("type");
        if ("swiperLeft".equals(strOptString) && (csiVar3 = this.ktb) != null) {
            csiVar3.oq();
            return;
        }
        if ("swiperRight".equals(strOptString) && (csiVar2 = this.ktb) != null) {
            csiVar2.bob();
            return;
        }
        if (!"swiperClick".equals(strOptString) || (csiVar = this.ktb) == null) {
            jSONObjectFou = null;
            zKq = false;
            i = 0;
        } else {
            zKq = csiVar.kq(wkiVar);
            jSONObjectFou = this.ktb.fou();
            i = 2;
        }
        strOptString.hashCode();
        switch (strOptString) {
            case "privacy":
                i2 = 7;
                break;
            case "feedback":
                i2 = 3;
                break;
            case "mute":
                break;
            case "skip":
                i2 = 6;
                break;
            case "video":
                i2 = 4;
                break;
            case "creative":
                i2 = 2;
                break;
            default:
                i2 = i;
                break;
        }
        com.bytedance.adsdk.ugeno.oq.bob bobVarKq = wkiVar.kq();
        com.bytedance.sdk.openadsdk.core.model.mxq.kq kqVarKq = new com.bytedance.sdk.openadsdk.core.model.mxq.kq().fou(this.suf).bob(this.nze).oq(this.mxq).kq(this.sns).oq(this.wcx).kq(this.gm).kq(this.uml);
        if (wkiVar.oq() == 1 && !this.fax) {
            z2 = false;
        }
        com.bytedance.sdk.openadsdk.core.model.mxq.kq kqVarKq2 = kqVarKq.kq(z2);
        if (bobVarKq == null) {
            str = "";
        } else {
            str = bobVarKq.xn() + "_" + bobVarKq.wf();
        }
        this.syt.kq(wkiVar.kq().ubx(), i2, kqVarKq2.kq(str).oq(zKq).oq(jSONObjectFou).kq());
    }

    public JSONObject oq() {
        return this.rhi.zfx();
    }

    private void oq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi;
        View viewUbx;
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null || (bobVarCsi = bobVar.csi("skip")) == 0 || (viewUbx = bobVarCsi.ubx()) == null) {
            return;
        }
        int i2 = 0;
        if (!z2 && !z3) {
            i2 = 8;
        }
        viewUbx.setVisibility(i2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    @Override // com.bytedance.adsdk.ugeno.core.mxq
    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar, MotionEvent motionEvent) {
        int i;
        int action = motionEvent.getAction();
        int i2 = 1;
        if (action != 0) {
            int i3 = -1;
            if (action == 1) {
                this.mxq = motionEvent.getRawX();
                this.sns = motionEvent.getRawY();
                if (Math.abs(this.mxq - this.suf) < mq || Math.abs(this.sns - this.nze) >= mq) {
                    this.fax = false;
                }
                this.gm = System.currentTimeMillis();
            } else if (action == 2) {
                fgm += Math.abs(motionEvent.getX() - rs);
                zfx += Math.abs(motionEvent.getY() - ha);
                rs = motionEvent.getX();
                ha = motionEvent.getY();
                if (System.currentTimeMillis() - ibd > 200) {
                    float f = fgm;
                    int i4 = mq;
                    if (f <= i4 && zfx <= i4) {
                        i2 = 2;
                    }
                } else {
                    i2 = 2;
                }
                if (Math.abs(motionEvent.getRawX() - this.suf) >= mq || Math.abs(motionEvent.getRawY() - this.nze) >= mq) {
                    this.fax = false;
                }
                i3 = i2;
                this.mxq = motionEvent.getRawX();
                this.sns = motionEvent.getRawY();
                if (Math.abs(this.mxq - this.suf) < mq) {
                    this.fax = false;
                } else {
                    this.fax = false;
                }
                this.gm = System.currentTimeMillis();
            }
            i = i3;
        } else {
            this.wcx = System.currentTimeMillis();
            this.suf = motionEvent.getRawX();
            this.nze = motionEvent.getRawY();
            this.fax = true;
            ibd = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.nn.bob.kq(motionEvent);
            i = 0;
        }
        this.uml.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.bob.bob.kq(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }

    private void kq(CharSequence charSequence, boolean z2, int i, boolean z3) {
        com.bytedance.adsdk.ugeno.oq.bob<T> bobVarCsi;
        int i2;
        com.bytedance.adsdk.ugeno.oq.bob<View> bobVar = this.bob;
        if (bobVar == null || (bobVarCsi = bobVar.csi("countdown")) == 0) {
            return;
        }
        View viewUbx = bobVarCsi.ubx();
        if (viewUbx instanceof TextView) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.fax.bob("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z3 && i2 > 0 && !this.wol) {
                viewUbx.setVisibility(0);
                if (!z2 && this.rhi.kq() && com.bytedance.sdk.component.adexpress.fou.rhi.oq(this.rhi.fou())) {
                    ((TextView) viewUbx).setText(String.format(com.bytedance.sdk.component.utils.uml.kq(com.bytedance.sdk.component.adexpress.fou.kq(), "tt_reward_full_skip"), Integer.valueOf(i)));
                    return;
                }
                if (!"open_ad".equals(this.rhi.fou()) && this.rhi.kq()) {
                    this.wol = true;
                    viewUbx.setVisibility(8);
                    return;
                } else {
                    ((TextView) viewUbx).setText(((Object) charSequence) + "s");
                    return;
                }
            }
            viewUbx.setVisibility(8);
        }
    }
}
