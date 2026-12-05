package com.bytedance.sdk.openadsdk.core.dgq;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.nz;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.xn;
import com.bytedance.sdk.openadsdk.utils.wol;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fax extends com.bytedance.sdk.openadsdk.core.rhi.bob implements com.bytedance.sdk.component.adexpress.dynamic.fou, com.bytedance.sdk.component.adexpress.oq.nze, com.bytedance.sdk.component.adexpress.oq.syt, com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq, nze {
    private long aq;
    private com.bytedance.sdk.openadsdk.bob.bob bob;
    private jhe bss;
    private PAGExpressAdWrapperListener csi;
    protected final Context dgq;
    private com.bytedance.sdk.openadsdk.core.ubx.oq.rjo ea;
    long ebt;
    protected HashSet<String> fax;
    private float fgm;
    private com.bytedance.sdk.openadsdk.core.fou.dgq fm;
    private TTDislikeDialogAbstract fou;
    protected String gm;
    private float ha;
    private float hlh;
    private float hn;
    protected com.bytedance.sdk.component.adexpress.oq.oq ibd;
    public boolean jhe;
    private List<com.bytedance.sdk.component.adexpress.oq.nn> jq;
    private boolean kq;
    private String ktb;
    private final Runnable ls;
    protected ViewGroup mq;
    protected com.bytedance.sdk.component.adexpress.oq.bob mxq;
    boolean nb;
    protected String nn;
    private String nz;
    protected boolean nze;
    private int oq;
    public com.bytedance.sdk.openadsdk.fou.rjo ou;
    private nb oxe;
    private ThemeStatusBroadcastReceiver pfu;
    private com.bytedance.sdk.component.adexpress.oq.mxq pms;
    private float qdf;
    private com.bytedance.sdk.openadsdk.core.ubx.rhi.fou qip;
    private syt rhi;
    private dgq rjo;
    public com.bytedance.sdk.component.adexpress.oq.fou<? extends View> rs;
    private final Runnable rz;
    boolean sns;
    protected boolean suf;
    private String syt;
    private final Runnable syw;
    private bob tvh;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> uaj;
    protected AdSlot ubx;
    private int ui;
    int uml;
    protected com.bytedance.sdk.openadsdk.core.model.uml vvw;
    private final ViewTreeObserver.OnScrollChangedListener wbn;
    protected int wcx;
    private final AtomicBoolean wee;
    private com.bytedance.sdk.openadsdk.core.ubx.bob.oq wf;
    private float wj;
    public FrameLayout wki;
    private boolean wol;
    private com.bytedance.sdk.component.adexpress.oq.wki xk;
    private boolean xn;
    private com.bytedance.sdk.component.adexpress.oq.rhi xp;
    private com.bytedance.sdk.component.adexpress.oq.nn.kq ye;
    private com.bytedance.sdk.component.adexpress.oq.dgq ysx;
    private com.bytedance.sdk.openadsdk.core.fou.rjo.kq yyl;
    private com.bytedance.sdk.openadsdk.fou.fou.csi zfx;

    public fax(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, AdSlot adSlot, String str) {
        super(context);
        this.kq = true;
        this.oq = 0;
        this.nn = "embeded_ad";
        this.syt = null;
        this.nze = false;
        this.sns = true;
        this.wcx = -1;
        this.ktb = "";
        this.jhe = false;
        this.wol = true;
        this.uml = -1;
        this.ou = new com.bytedance.sdk.openadsdk.fou.rjo();
        this.ebt = 0L;
        this.wee = new AtomicBoolean(false);
        this.wbn = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                fax faxVar = fax.this;
                if (faxVar.sns && faxVar.dgq()) {
                    fax.this.ibd();
                    fax faxVar2 = fax.this;
                    faxVar2.removeCallbacks(faxVar2.syw);
                    fax faxVar3 = fax.this;
                    faxVar3.postDelayed(faxVar3.syw, 500L);
                }
            }
        };
        this.syw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.2
            @Override // java.lang.Runnable
            public void run() {
                if (!xn.kq(fax.this, 0, 5, false)) {
                    fax.this.rhi(8);
                } else {
                    fax faxVar = fax.this;
                    faxVar.rhi(faxVar.getVisibility());
                }
            }
        };
        this.ls = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.3
            @Override // java.lang.Runnable
            public void run() {
                fax.this.rhi(0);
            }
        };
        this.rz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.4
            @Override // java.lang.Runnable
            public void run() {
                fax.this.rhi(8);
            }
        };
        this.ui = 8;
        this.uaj = new SparseArray<>();
        this.hlh = -1.0f;
        this.qdf = -1.0f;
        this.wj = -1.0f;
        this.hn = -1.0f;
        this.aq = 0L;
        this.nn = str;
        this.dgq = context;
        this.vvw = umlVar;
        this.ubx = adSlot;
        this.jhe = false;
        rjo();
    }

    private void ebt() {
        com.bytedance.sdk.openadsdk.core.ubx.rhi.fou fouVar;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.vvw;
        if (umlVar2 == null || umlVar2.ain() != 1 || this.vvw.fm() == 2) {
            if (!com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou.kq(this.nn) || (umlVar = this.vvw) == null || umlVar.fm() == 2) {
                com.bytedance.sdk.openadsdk.core.rjo.kq.kq kqVar = new com.bytedance.sdk.openadsdk.core.rjo.kq.kq();
                int i = this.oq;
                if (i != 0) {
                    if (i == 3) {
                        com.bytedance.sdk.component.adexpress.dynamic.csi.rjo rjoVar = new com.bytedance.sdk.component.adexpress.dynamic.csi.rjo();
                        Context applicationContext = this.dgq.getApplicationContext();
                        com.bytedance.sdk.component.adexpress.oq.wki wkiVar = this.xk;
                        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.pfu;
                        boolean z2 = this.jhe;
                        com.bytedance.sdk.component.adexpress.oq.oq oqVar = new com.bytedance.sdk.component.adexpress.oq.oq(applicationContext, wkiVar, themeStatusBroadcastReceiver, z2, rjoVar, this, kqVar, new rhi(this.dgq, themeStatusBroadcastReceiver, z2, rjoVar, wkiVar, kqVar));
                        this.ibd = oqVar;
                        this.jq.add(oqVar);
                        return;
                    }
                    if (i == 7) {
                        com.bytedance.sdk.openadsdk.core.ubx.rhi.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.ubx.rhi.fou(this.dgq, this.vvw, this.jhe, (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) this.xk, this);
                        this.qip = fouVar2;
                        com.bytedance.sdk.openadsdk.core.ubx.oq.rjo rjoVar2 = new com.bytedance.sdk.openadsdk.core.ubx.oq.rjo(this.dgq, fouVar2, this, this.xk);
                        this.ea = rjoVar2;
                        rjoVar2.kq(this);
                        this.jq.add(this.ea);
                        return;
                    }
                    if (i != 9) {
                        if (i != 10) {
                            return;
                        }
                        if (!this.xn || (fouVar = this.qip) == null) {
                            this.qip = new com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo(this.dgq, this.vvw, this.jhe, (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) this.xk, this);
                        } else {
                            fouVar.kq(this.vvw, this.jhe, (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) this.xk, this);
                        }
                        com.bytedance.sdk.openadsdk.core.ubx.oq.rjo rjoVar3 = new com.bytedance.sdk.openadsdk.core.ubx.oq.rjo(this.dgq, this.qip, this, this.xk);
                        this.ea = rjoVar3;
                        rjoVar3.kq(this);
                        this.jq.add(this.ea);
                        return;
                    }
                }
                nb nbVar = new nb(this.dgq, this.xk, this.pfu, this.zfx, this.vvw);
                this.oxe = nbVar;
                com.bytedance.sdk.component.adexpress.oq.mxq mxqVar = new com.bytedance.sdk.component.adexpress.oq.mxq(this.dgq, this.xk, nbVar, this);
                this.pms = mxqVar;
                this.jq.add(mxqVar);
            }
        }
    }

    private void fgm() {
        List<com.bytedance.sdk.component.adexpress.oq.nn> list = this.jq;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.oq.nn> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void ha() {
        List<com.bytedance.sdk.component.adexpress.oq.nn> list = this.jq;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.oq.nn> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ibd() {
        if (this.wee.get()) {
            this.ou.kq(System.currentTimeMillis(), xn.kq(this));
        }
    }

    private void mxq() {
        this.oq = this.vvw.mz();
        try {
            ou();
            ebt();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.kq("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z2 = this.vvw.jhy() == 1;
        this.kq = z2;
        if (z2) {
            sns();
        }
        Objects.toString(this.jq);
        this.ye = new com.bytedance.sdk.component.adexpress.oq.vvw(this.jq, this.ysx);
    }

    private void nze() {
        if (this.vvw.ain() == 1 && this.vvw.bns()) {
            sns();
            this.ye = new com.bytedance.sdk.component.adexpress.oq.vvw(this.jq, this.ysx);
            return;
        }
        if (zfx()) {
            mxq();
            return;
        }
        try {
            ou();
            nb nbVar = new nb(this.dgq, this.xk, this.pfu, this.zfx, this.vvw);
            this.oxe = nbVar;
            com.bytedance.sdk.component.adexpress.oq.mxq mxqVar = new com.bytedance.sdk.component.adexpress.oq.mxq(this.dgq, this.xk, nbVar, this);
            this.pms = mxqVar;
            this.jq.add(mxqVar);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.kq("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        sns();
        this.ye = new com.bytedance.sdk.component.adexpress.oq.vvw(this.jq, this.ysx);
    }

    private void ou() {
        if (com.bytedance.sdk.openadsdk.core.suf.csi()) {
            return;
        }
        vvw.kq();
    }

    private boolean rs() {
        return com.bytedance.sdk.openadsdk.core.model.uml.csi(this.vvw);
    }

    private void sns() {
        if (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou.kq(this.nn)) {
            com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou fouVar = new com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou(this.dgq, this.vvw, this.jhe, (com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) this.xk, this, this.ha, this.fgm, this.nze, this.nn);
            com.bytedance.sdk.openadsdk.core.ubx.oq.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.ubx.oq.rjo(this.dgq, fouVar, this, this.xk);
            fouVar.kq((nze) this);
            this.jq.add(rjoVar);
            return;
        }
        com.bytedance.sdk.component.adexpress.oq.rhi rhiVar = new com.bytedance.sdk.component.adexpress.oq.rhi(this.dgq, this.xk, new mq(this, this.pfu, this.xk));
        this.xp = rhiVar;
        this.jq.add(rhiVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0042  */
    private void suf() {
        long jOptLong;
        boolean z2;
        com.bytedance.sdk.component.adexpress.oq.wki.kq kqVar;
        com.bytedance.sdk.openadsdk.fou.gm gmVar = new com.bytedance.sdk.openadsdk.fou.gm(1, this.nn, this.vvw);
        this.zfx = gmVar;
        this.ysx = new wki(gmVar, this.nn, this.vvw, this.syt, this.xn);
        final boolean zYmy = this.vvw.ymy();
        try {
            com.bytedance.sdk.openadsdk.core.model.uml.kq kqVarZp = this.vvw.zp();
            if (kqVarZp != null) {
                String strDgq = kqVarZp.dgq();
                if (TextUtils.isEmpty(strDgq)) {
                    jOptLong = 0;
                } else {
                    jOptLong = new JSONObject(strDgq).optLong("render_delay_time");
                }
            } else {
                jOptLong = 0;
            }
        } catch (Exception unused) {
        }
        try {
            z2 = !com.bytedance.sdk.openadsdk.core.model.uml.csi(this.vvw) && com.bytedance.sdk.openadsdk.core.sns.fou().wki(this.syt) == 1;
            try {
                if (!com.bytedance.sdk.openadsdk.core.settings.ubx.bob().suf(this.syt) || this.vvw.ui() == 5 || this.vvw.ui() == 6 || this.vvw.uc() == 3) {
                    z2 = true;
                }
            } catch (Exception unused2) {
            }
        } catch (Exception unused3) {
            z2 = false;
        }
        long jMin = Math.min(Math.max(jOptLong, 0L), 10000L);
        int renderTimeout = getRenderTimeout();
        double dRhi = this.vvw.job() != null ? this.vvw.job().rhi() * ((double) this.vvw.job().jhe()) : 0.0d;
        int i = this.uml;
        this.nb = i != -1 && i < ((int) dRhi);
        if (com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.vvw) || com.bytedance.sdk.openadsdk.core.ubx.csi.oq(this.vvw) || com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou.kq(this.nn)) {
            com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.C0077kq c0077kq = new com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.C0077kq();
            if (com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.vvw)) {
                c0077kq.kq(com.bytedance.sdk.openadsdk.core.ubx.csi.kq(this.vvw, this.nn));
            }
            c0077kq.kq((com.bytedance.adsdk.ugeno.core.wcx) this.ysx);
            c0077kq.kq(this.ha);
            c0077kq.oq(this.fgm);
            c0077kq.rhi(this.xn);
            kqVar = c0077kq;
        } else {
            kqVar = new com.bytedance.sdk.component.adexpress.oq.wki.kq();
        }
        kqVar.csi(zYmy);
        kqVar.kq(this.nn).oq(this.vvw.dra()).bob(this.vvw.ci()).fou(this.vvw.jnr()).kq(this.ysx).fou(this.vvw.nv()).kq(renderTimeout).oq(this.vvw.bnx()).bob(this.wol).oq(this.vvw.vho()).kq(jMin).bob(this.vvw.wqw()).kq(com.bytedance.sdk.openadsdk.core.dgq.kq.oq.oq(this.vvw)).fou(z2).csi(this.uml).kq(this.nb).kq(dRhi).rhi(com.bytedance.sdk.openadsdk.core.settings.ubx.bob().mq()).rhi(com.bytedance.sdk.openadsdk.jhe.kq.kq("inject_data_reuse_open", 0)).rjo(this.vvw.bvt().kq()).syt(this.vvw.bvt().oq()).kq(new com.bytedance.sdk.component.adexpress.oq.csi() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.5
            @Override // com.bytedance.sdk.component.adexpress.oq.csi
            public JSONObject kq() {
                try {
                    fax faxVar = fax.this;
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar = faxVar.vvw;
                    if (umlVar == null) {
                        faxVar.ktb = "material is null";
                        return null;
                    }
                    if (zYmy) {
                        faxVar.bss = new jhe();
                        float f = fax.this.ha;
                        float f2 = fax.this.fgm;
                        fax faxVar2 = fax.this;
                        JSONObject jSONObjectKq = com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(f, f2, faxVar2.nze, faxVar2.vvw, faxVar2.nn, faxVar2.bss);
                        fax.this.ktb = com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq();
                        return jSONObjectKq;
                    }
                    if (!com.bytedance.sdk.openadsdk.core.ubx.csi.kq(umlVar)) {
                        float f3 = fax.this.ha;
                        float f4 = fax.this.fgm;
                        fax faxVar3 = fax.this;
                        JSONObject jSONObjectKq2 = com.bytedance.sdk.openadsdk.core.dgq.kq.oq.kq(f3, f4, faxVar3.nze, faxVar3.vvw);
                        fax.this.bob(jSONObjectKq2);
                        return jSONObjectKq2;
                    }
                    fax.this.bss = new jhe();
                    fax faxVar4 = fax.this;
                    JSONObject jSONObjectKq3 = com.bytedance.sdk.openadsdk.core.ubx.csi.kq(faxVar4.vvw, faxVar4.bss);
                    fax.this.ktb = com.bytedance.sdk.openadsdk.core.ubx.csi.kq();
                    return jSONObjectKq3;
                } catch (Throwable unused4) {
                    return null;
                }
            }
        });
        kq(kqVar);
        this.xk = kqVar.kq();
    }

    private void wki() {
        com.bytedance.sdk.openadsdk.core.model.uml.kq kqVarZp = this.vvw.zp();
        if (!TextUtils.equals(this.nn, "embeded_ad") || kqVarZp == null) {
            return;
        }
        String strNn = kqVarZp.nn();
        if (TextUtils.isEmpty(strNn)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strNn);
            int iOptInt = jSONObject.optInt(ViewHierarchyConstants.DIMENSION_WIDTH_KEY);
            int iOptInt2 = jSONObject.optInt(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY);
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.fgm = iOptInt2;
            this.ha = iOptInt;
        } catch (Exception unused) {
        }
    }

    private boolean zfx() {
        return TextUtils.equals(this.nn, "fullscreen_interstitial_ad") || TextUtils.equals(this.nn, "rewarded_video") || TextUtils.equals("open_ad", this.nn) || nb.oq(this.nn) || TextUtils.equals(this.nn, "embeded_ad");
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.nze
    public void a_(int i) {
        com.bytedance.sdk.component.adexpress.oq.dgq dgqVar = this.ysx;
        if (dgqVar != null) {
            if (!this.kq) {
                dgqVar.syt();
            }
            this.ysx.dgq();
            ((wki) this.ysx).ubx();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.csi;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.syt.kq(i), i);
        }
        jhe jheVar = this.bss;
        if (jheVar != null) {
            jheVar.kq(this.vvw, this.nn);
        }
    }

    public long bob() {
        return 0L;
    }

    public int csi() {
        return 0;
    }

    public boolean dgq() {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        syt sytVar = this.rhi;
        if (sytVar != null) {
            sytVar.oq(motionEvent.getDeviceId());
            this.rhi.kq(motionEvent.getSource());
            this.rhi.bob(motionEvent.getToolType(0));
        }
        dgq dgqVar = this.rjo;
        if (dgqVar != null) {
            dgqVar.oq(motionEvent.getDeviceId());
            this.rjo.kq(motionEvent.getSource());
            this.rjo.bob(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            int i2 = 3;
            if (actionMasked == 1) {
                i = i2;
            } else if (actionMasked != 2) {
                i2 = actionMasked != 3 ? -1 : 4;
                i = i2;
            } else {
                this.wj += Math.abs(motionEvent.getX() - this.hlh);
                this.hn += Math.abs(motionEvent.getY() - this.qdf);
                this.hlh = motionEvent.getX();
                this.qdf = motionEvent.getY();
                i = (System.currentTimeMillis() - this.aq <= 200 || (this.wj <= 8.0f && this.hn <= 8.0f)) ? 2 : 1;
            }
        } else {
            this.hlh = motionEvent.getRawX();
            this.qdf = motionEvent.getRawY();
            this.aq = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.nn.bob.kq(motionEvent);
            i = 0;
        }
        SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray = this.uaj;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.bob.bob.kq(i, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception unused) {
            return false;
        }
    }

    public void fax() {
        try {
            FrameLayout frameLayout = this.wki;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.wki);
        } catch (Throwable unused) {
        }
    }

    public long fou() {
        return 0L;
    }

    public com.bytedance.sdk.openadsdk.fou.rjo getAdShowTime() {
        return this.ou;
    }

    public bob getBrandBannerController() {
        return this.tvh;
    }

    public syt getClickCreativeListener() {
        return this.rhi;
    }

    public dgq getClickListener() {
        return this.rjo;
    }

    public String getClosedListenerKey() {
        return this.nz;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar != null) {
            return fouVar.bob();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.fgm).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.ha).intValue();
    }

    public PAGExpressAdWrapperListener getExpressInteractionListener() {
        return this.csi;
    }

    public wf getJsObject() {
        nb nbVar = this.oxe;
        if (nbVar != null) {
            return nbVar.mxq();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        nn nnVarNze;
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (!(fouVar instanceof nb) || (nnVarNze = ((nb) fouVar).nze()) == null) {
            return 0;
        }
        return nnVarNze.kq();
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.sns.fou().xn();
    }

    public String getUgenTemplateErrorReason() {
        return this.ktb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.fou.dgq dgqVar = this.fm;
        if (dgqVar != null) {
            return dgqVar.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.dgq.rhi getWebView() {
        nb nbVar = this.oxe;
        if (nbVar == null) {
            return null;
        }
        return nbVar.kq();
    }

    public void gm() {
        if (this.vvw == null) {
            return;
        }
        this.ebt = SystemClock.elapsedRealtime();
        if (this.vvw.rn()) {
            bob bobVar = this.tvh;
            if (bobVar == null) {
                a_(106);
                return;
            } else {
                bobVar.kq((com.bytedance.sdk.component.adexpress.oq.nze) this);
                this.tvh.kq();
                return;
            }
        }
        this.zfx.kq();
        com.bytedance.sdk.component.adexpress.oq.nn.kq kqVar = this.ye;
        if (kqVar != null) {
            kqVar.kq(this);
        }
        try {
            this.ye.kq();
        } catch (Throwable unused) {
        }
    }

    public void jhe() {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
        if (umlVar == null || (fouVarOvs = umlVar.ovs()) == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.csi(getVideoProgress());
    }

    public void kq() {
    }

    public boolean mq() {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        return fouVar != null && (fouVar instanceof mq);
    }

    public void nb() {
        com.bytedance.sdk.openadsdk.core.ubx.bob.oq oqVar = new com.bytedance.sdk.openadsdk.core.ubx.bob.oq(this.dgq, this.vvw);
        this.wf = oqVar;
        oqVar.kq(this);
        this.wf.kq(new com.bytedance.sdk.openadsdk.core.ubx.bob.kq() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.7
            @Override // com.bytedance.sdk.openadsdk.core.ubx.bob.kq
            public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
                kq(view, i, bobVar);
            }
        });
    }

    public void nn() {
        nb nbVar = this.oxe;
        if (nbVar == null || nbVar.csi() == null) {
            return;
        }
        this.oxe.rhi();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ibd();
        ha();
        getViewTreeObserver().addOnScrollChangedListener(this.wbn);
        com.bytedance.sdk.openadsdk.core.dgq.oq().kq(this.nz, this.yyl);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.wbn);
        com.bytedance.sdk.openadsdk.core.dgq.oq().rhi(this.nz);
        fgm();
        kq(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        ibd();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (Build.VERSION.SDK_INT < 28) {
            onWindowVisibilityChanged(z2 ? getVisibility() : 8);
        }
        ibd();
        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(this.vvw, z2);
        if (z2) {
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.vvw, 4);
        } else {
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.vvw, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        kq(i, true, false);
    }

    public void oq() {
    }

    public void rhi() {
    }

    public void rjo() {
        this.fax = new HashSet<>();
        this.pfu = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.ubx;
        if (adSlot != null) {
            this.ha = adSlot.getExpressViewAcceptedWidth();
            this.fgm = this.ubx.getExpressViewAcceptedHeight();
            wki();
            this.syt = this.ubx.getCodeId();
            if (TextUtils.equals(this.nn, "fullscreen_interstitial_ad")) {
                this.uml = this.vvw.fxn();
            } else if (TextUtils.equals(this.nn, "rewarded_video")) {
                this.uml = this.vvw.hxh();
            } else if (TextUtils.equals(this.nn, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
                if (umlVar == null || umlVar.oq() < 0) {
                    this.uml = com.bytedance.sdk.openadsdk.core.sns.fou().jhe(this.syt);
                } else {
                    this.uml = this.vvw.oq();
                }
                if (this.uml < 0) {
                    this.uml = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.vvw.rn()) {
            this.tvh = new bob(this.dgq, this, this.vvw, this.nn);
            return;
        }
        suf();
        this.jq = new ArrayList();
        nze();
        com.bytedance.sdk.component.adexpress.oq.mxq mxqVar = this.pms;
        if (mxqVar != null) {
            this.oxe = (nb) mxqVar.oq();
        }
        wf jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.rhi(this.nn);
        }
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.oq.bob bobVar) {
        this.mxq = bobVar;
        com.bytedance.sdk.component.adexpress.oq.rhi rhiVar = this.xp;
        if (rhiVar != null) {
            rhiVar.kq(bobVar);
        }
    }

    public void setBannerClickClosedListener(com.bytedance.sdk.openadsdk.core.fou.rjo.kq kqVar) {
        this.yyl = kqVar;
    }

    public void setClickCreativeListener(syt sytVar) {
        this.rhi = sytVar;
        if (sytVar != null) {
            sytVar.kq((com.bytedance.sdk.openadsdk.core.bob.kq.InterfaceC0055kq) this);
        }
    }

    public void setClickListener(dgq dgqVar) {
        this.rjo = dgqVar;
    }

    public void setClosedListenerKey(String str) {
        this.nz = str;
        bob bobVar = this.tvh;
        if (bobVar != null) {
            bobVar.kq(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.bob.bob bobVar) {
        kq kqVar;
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar != null && (fouVar instanceof mq) && (kqVar = (kq) fouVar.csi()) != null) {
            kqVar.setDislikeInner(bobVar);
        }
        bob bobVar2 = this.tvh;
        if (bobVar2 != null) {
            bobVar2.kq(bobVar);
        }
        this.bob = bobVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.csi = pAGExpressAdWrapperListener;
        bob bobVar = this.tvh;
        if (bobVar != null) {
            bobVar.kq(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.csi csiVar) {
        if (this.oxe != null && getJsObject() != null) {
            getJsObject().kq(csiVar);
        }
        com.bytedance.sdk.openadsdk.core.ubx.rhi.fou fouVar = this.qip;
        if (fouVar != null) {
            fouVar.kq(csiVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        kq kqVar;
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar != null && (fouVar instanceof mq) && (kqVar = (kq) fouVar.csi()) != null) {
            kqVar.setDislikeOuter(tTDislikeDialogAbstract);
        }
        bob bobVar = this.tvh;
        if (bobVar != null) {
            bobVar.kq(tTDislikeDialogAbstract);
        }
        this.fou = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z2) {
        this.jhe = z2;
        com.bytedance.sdk.component.adexpress.oq.oq oqVar = this.ibd;
        if (oqVar != null && oqVar.oq() != null) {
            this.ibd.oq().setSoundMute(z2);
        }
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).setSoundMute(z2);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTime(CharSequence charSequence, int i, int i2, boolean z2) {
        try {
            int i3 = Integer.parseInt(String.valueOf(charSequence));
            oq(i3, i);
            com.bytedance.sdk.openadsdk.core.ubx.bob.oq oqVar = this.wf;
            if (oqVar != null) {
                oqVar.kq(i3);
            }
        } catch (NumberFormatException unused) {
        }
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.fou.dgq dgqVar) {
        this.fm = dgqVar;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.wki.fou.oq oqVar) {
        nb nbVar = this.oxe;
        if (nbVar != null) {
            nbVar.kq(oqVar);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.wki.rjo rjoVar) {
        if (this.oxe == null || getJsObject() == null) {
            return;
        }
        getJsObject().kq(rjoVar);
    }

    public boolean syt() {
        return true;
    }

    public boolean uml() {
        return this.wee.get();
    }

    public void vvw() {
        try {
            bob bobVar = this.tvh;
            if (bobVar != null) {
                bobVar.oq();
            }
            jhe();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.oq.nn> list = this.jq;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.oq.nn> it = list.iterator();
                while (it.hasNext()) {
                    it.next().kq();
                }
            }
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.vvw);
            com.bytedance.sdk.openadsdk.ou.kq.bob.oq(this.vvw);
            this.bob = null;
            this.fou = null;
            this.ubx = null;
            this.vvw = null;
            this.csi = null;
            this.rhi = null;
            this.mxq = null;
            this.rjo = null;
            com.bytedance.sdk.openadsdk.core.ubx.bob.oq oqVar = this.wf;
            if (oqVar != null) {
                oqVar.fou();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq("NativeExpressView", "detach error", th);
        }
    }

    public void wcx() {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof nb) {
            if (fouVar == null) {
                return;
            }
            ((nb) fouVar).syt();
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
            com.bytedance.sdk.component.utils.dgq.oq().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.6
                @Override // java.lang.Runnable
                public void run() {
                    fax.this.csi(1);
                }
            }, ((long) (umlVar != null ? umlVar.ebt().fou() : 5)) * 1000);
        } else if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) fouVar).ubx();
        }
        com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.vvw;
        if (umlVar2 != null && (fouVarOvs = umlVar2.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
            fouVarKq.kq(0L);
        }
        if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) && com.bytedance.sdk.openadsdk.core.model.sns.kq(this.vvw)) {
            kq(this.rs);
        }
    }

    public void bob(JSONObject jSONObject) {
    }

    public void kq(int i) {
    }

    public void oq(int i) {
    }

    public void rhi(int i) {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar == null || !(fouVar instanceof nb)) {
            return;
        }
        ((nb) fouVar).kq(i);
        this.ui = i;
    }

    public void csi(int i) {
        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(this.vvw)) {
            com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
            if (fouVar instanceof nb) {
                ((nb) fouVar).oq(i);
            }
        }
    }

    public void kq(int i, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
    }

    public boolean oq(com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        return true;
    }

    public com.bytedance.sdk.openadsdk.ou.oq.csi.kq bob(int i) {
        return new com.bytedance.sdk.openadsdk.ou.oq.csi.kq(i);
    }

    public void kq(int i, String str) {
    }

    public boolean oq(JSONObject jSONObject) {
        return false;
    }

    public void kq(com.bytedance.sdk.component.adexpress.oq.wki.kq kqVar) {
    }

    public void kq(String str, JSONObject jSONObject) {
    }

    public void oq(int i, int i2) {
        int iMin;
        if (TextUtils.equals(this.nn, "banner_ad")) {
            return;
        }
        String str = this.nn;
        int i3 = this.uml;
        int i4 = ((i2 < i3 || i3 < 0 || !(this.nb || TextUtils.equals(str, "open_ad"))) && !((i == 0 && TextUtils.equals(this.nn, "open_ad")) || csi() == 5)) ? 0 : 1;
        if (i2 <= this.uml) {
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
            if (umlVar != null && umlVar.job() != null) {
                iMin = (int) (Math.min(this.uml, this.vvw.job().rhi() * ((double) this.vvw.job().jhe())) - ((double) i2));
            } else {
                iMin = this.uml - i2;
            }
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.oq.oq oqVar = this.ibd;
        if (oqVar != null && oqVar.oq() != null) {
            this.ibd.oq().setTime(String.valueOf(i), i4, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.fou) fouVar).setTime(String.valueOf(i), i4, iMin, false);
        }
    }

    public void kq(boolean z2, String str) {
    }

    public boolean kq(JSONObject jSONObject) {
        return false;
    }

    public void kq(int i, boolean z2, boolean z3) {
        this.sns = z2;
        removeCallbacks(this.rz);
        removeCallbacks(this.ls);
        if (i == 0) {
            if (z3) {
                this.ls.run();
                return;
            } else {
                postDelayed(this.ls, 50L);
                return;
            }
        }
        if (z3) {
            this.rz.run();
        } else {
            postDelayed(this.rz, 50L);
        }
    }

    public void kq(View view, int i, com.bytedance.sdk.component.adexpress.bob bobVar) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.component.utils.fax.kq("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i));
        if (i == -1 || bobVar == null) {
            return;
        }
        HashMap map = new HashMap();
        if (ha.bob(this.vvw)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.mxq mxqVar = (com.bytedance.sdk.openadsdk.core.model.mxq) bobVar;
        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(this.vvw)) {
            try {
                JSONObject jSONObject2 = mxqVar.wki;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.fax.bob(th.toString(), new Object[0]);
            }
        }
        syt sytVar = this.rhi;
        if (sytVar != null) {
            sytVar.fou(getDynamicShowType());
            this.rhi.kq(map);
        }
        dgq dgqVar = this.rjo;
        if (dgqVar != null) {
            dgqVar.fou(getDynamicShowType());
            this.rjo.kq(map);
        }
        float f = mxqVar.kq;
        float f2 = mxqVar.oq;
        float f3 = mxqVar.bob;
        float f4 = mxqVar.fou;
        boolean z2 = mxqVar.ubx;
        SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray = mxqVar.nn;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.uaj;
        }
        SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray2 = sparseArray;
        String str = mxqVar.rjo;
        JSONObject jSONObjectKq = null;
        if (view == null) {
            view2 = this;
        } else {
            jSONObjectKq = view != this ? kq(view) : null;
            view2 = view;
        }
        mxqVar.syt = i;
        if (jSONObjectKq != null && mxqVar.dgq == null) {
            mxqVar.dgq = jSONObjectKq;
        }
        if (i != 13) {
            switch (i) {
                case 1:
                    FrameLayout frameLayout = this.wki;
                    if (frameLayout != null) {
                        frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar = this.vvw;
                    if (umlVar == null || umlVar.qdf() != 1 || z2) {
                        dgq dgqVar2 = this.rjo;
                        if (dgqVar2 != null) {
                            dgqVar2.kq(mxqVar);
                            this.rjo.kq(str);
                            this.rjo.kq(view2, f, f2, f3, f4, sparseArray2, z2);
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.csi;
                        if (pAGExpressAdWrapperListener != null && !mxqVar.suf) {
                            pAGExpressAdWrapperListener.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 2:
                    if (mxqVar.vvw > 0) {
                        nz.kq(true);
                    }
                    syt sytVar2 = this.rhi;
                    if (sytVar2 != null) {
                        sytVar2.kq(mxqVar);
                        this.rhi.kq(str);
                        if (com.bytedance.sdk.openadsdk.core.model.fax.bob(this.vvw) && (jSONObject = mxqVar.wki) != null) {
                            this.rhi.fou(jSONObject.optBoolean("is_ceiling_page", false));
                        }
                        this.rhi.kq(view2, f, f2, f3, f4, sparseArray2, z2);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.csi;
                    if (pAGExpressAdWrapperListener2 != null && !mxqVar.suf) {
                        pAGExpressAdWrapperListener2.onAdClicked();
                    }
                    nz.kq(false);
                    com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.vvw, 9);
                    break;
                case 3:
                    TTDislikeDialogAbstract tTDislikeDialogAbstract = this.fou;
                    if (tTDislikeDialogAbstract != null) {
                        tTDislikeDialogAbstract.show();
                    } else {
                        com.bytedance.sdk.openadsdk.bob.bob bobVar2 = this.bob;
                        if (bobVar2 != null) {
                            bobVar2.kq();
                        } else {
                            TTDelegateActivity.kq(this.vvw, this.nz);
                        }
                    }
                    break;
                case 4:
                    FrameLayout frameLayout2 = this.wki;
                    if (frameLayout2 != null) {
                        frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                    }
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.vvw;
                    if (umlVar2 == null || umlVar2.qdf() != 1 || z2) {
                        wol.bob(this.vvw);
                        if ("embeded_ad".equals(this.nn) && rs() && !this.suf && wol.bob(this.vvw)) {
                            syt sytVar3 = this.rhi;
                            if (sytVar3 != null) {
                                sytVar3.kq(mxqVar);
                                this.rhi.kq(str);
                                this.rhi.kq(view2, f, f2, f3, f4, sparseArray2, z2);
                            }
                        } else {
                            dgq dgqVar3 = this.rjo;
                            if (dgqVar3 != null) {
                                dgqVar3.kq(mxqVar);
                                this.rjo.kq(str);
                                this.rjo.kq(view2, f, f2, f3, f4, sparseArray2, z2);
                            }
                        }
                        PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.csi;
                        if (pAGExpressAdWrapperListener3 != null && !mxqVar.suf) {
                            pAGExpressAdWrapperListener3.onAdClicked();
                            break;
                        }
                    }
                    break;
                case 5:
                    kq(!this.jhe, "dynamicClick");
                    break;
                case 6:
                    kq();
                    break;
                case 7:
                    TTWebsiteActivity.kq(this.dgq, this.vvw, this.nn);
                    break;
            }
            return;
        }
        int i2 = mxqVar.nze;
        if (i2 >= 0) {
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("switch", i2);
                kq(jSONObject4);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void onvideoComplate() {
    }

    public void oq(int i, String str) {
        wf wfVarMxq;
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if (fouVar == null || !(fouVar instanceof nb) || (wfVarMxq = ((nb) fouVar).mxq()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i);
            jSONObject.put("flag", str);
            wfVarMxq.kq("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void ubx() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.fou
    public void setTimeUpdate(int i) {
    }

    public void rjo(int i) {
        com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar = this.rs;
        if ((fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) && i == 4) {
            ((com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) fouVar).nn();
        }
    }

    public fax(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.uml umlVar, AdSlot adSlot, String str, boolean z2, boolean z3) {
        super(context);
        this.kq = true;
        this.oq = 0;
        this.nn = "embeded_ad";
        this.syt = null;
        this.nze = false;
        this.sns = true;
        this.wcx = -1;
        this.ktb = "";
        this.jhe = false;
        this.wol = true;
        this.uml = -1;
        this.ou = new com.bytedance.sdk.openadsdk.fou.rjo();
        this.ebt = 0L;
        this.wee = new AtomicBoolean(false);
        this.wbn = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                fax faxVar = fax.this;
                if (faxVar.sns && faxVar.dgq()) {
                    fax.this.ibd();
                    fax faxVar2 = fax.this;
                    faxVar2.removeCallbacks(faxVar2.syw);
                    fax faxVar3 = fax.this;
                    faxVar3.postDelayed(faxVar3.syw, 500L);
                }
            }
        };
        this.syw = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.2
            @Override // java.lang.Runnable
            public void run() {
                if (!xn.kq(fax.this, 0, 5, false)) {
                    fax.this.rhi(8);
                } else {
                    fax faxVar = fax.this;
                    faxVar.rhi(faxVar.getVisibility());
                }
            }
        };
        this.ls = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.3
            @Override // java.lang.Runnable
            public void run() {
                fax.this.rhi(0);
            }
        };
        this.rz = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dgq.fax.4
            @Override // java.lang.Runnable
            public void run() {
                fax.this.rhi(8);
            }
        };
        this.ui = 8;
        this.uaj = new SparseArray<>();
        this.hlh = -1.0f;
        this.qdf = -1.0f;
        this.wj = -1.0f;
        this.hn = -1.0f;
        this.aq = 0L;
        this.nn = str;
        this.dgq = context;
        this.vvw = umlVar;
        this.ubx = adSlot;
        this.jhe = z2;
        this.wol = z3;
        rjo();
    }

    public static JSONObject kq(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, view.getWidth());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, view.getHeight());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_LEFT_KEY, iArr[0]);
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void kq(com.bytedance.sdk.component.adexpress.oq.fou<? extends View> fouVar, com.bytedance.sdk.component.adexpress.oq.suf sufVar) {
        com.bytedance.sdk.openadsdk.core.model.uml umlVar;
        this.wee.set(true);
        this.rs = fouVar;
        fouVar.bob();
        if (this.ui != getWindowVisibility() && syt()) {
            rhi(getWindowVisibility());
        }
        if (fouVar.bob() == 3 && (umlVar = this.vvw) != null && umlVar.ui() == 1) {
            this.vvw.vvw(0);
        }
        if (fouVar.bob() != 1 || (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.fou)) {
            View viewCsi = fouVar.csi();
            if (viewCsi.getParent() != null) {
                ((ViewGroup) viewCsi.getParent()).removeView(viewCsi);
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < getChildCount(); i++) {
                arrayList.add(getChildAt(i));
            }
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (arrayList.get(i2) instanceof com.bytedance.sdk.component.dgq.rhi) {
                    removeView((View) arrayList.get(i2));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.fax.bob(this.vvw)) {
                addView(fouVar.csi(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(fouVar.csi());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.uml umlVar2 = this.vvw;
        if (umlVar2 != null) {
            com.bytedance.sdk.openadsdk.mxq.bob.kq(umlVar2.dgq(), this.ebt, this.nn, fouVar.bob());
        }
        com.bytedance.sdk.component.adexpress.oq.dgq dgqVar = this.ysx;
        if (dgqVar != null) {
            ((wki) dgqVar).ubx();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.csi;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) sufVar.bob(), (float) sufVar.fou());
        }
        if ((this.rs instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) && com.bytedance.sdk.openadsdk.core.model.sns.kq(this.vvw)) {
            nb();
        }
        if (oq(sufVar)) {
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this, this.vvw, bob(getDynamicShowType()));
        }
        jhe jheVar = this.bss;
        if (jheVar != null) {
            jheVar.kq(this.vvw, this.nn);
        }
    }

    public JSONObject kq(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (!(this.rs instanceof nb)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (umlVar != null) {
                if (umlVar.zp() != null && umlVar.zp().vvw()) {
                    jSONObject.put("engine_version", umlVar.zp().ubx());
                } else if (umlVar.yo() != null) {
                    jSONObject.put("engine_version", "v3");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public void kq(com.bytedance.sdk.component.adexpress.oq.fou fouVar) {
        if (this.wf == null) {
            return;
        }
        try {
            if (fouVar instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.ubx.rhi.rjo) fouVar).rhi().ubx();
                this.mq = viewGroup;
                if (viewGroup != null) {
                    this.wf.oq();
                    View viewBob = this.wf.bob();
                    if (viewBob != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewBob.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewBob);
                        }
                        this.mq.addView(viewBob, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar, AdSlot adSlot, String str, boolean z2, boolean z3) {
        if (umlVar == null) {
            return;
        }
        this.nn = str;
        this.vvw = umlVar;
        this.ubx = adSlot;
        this.jhe = z2;
        this.wol = z3;
        int iMz = umlVar.mz();
        this.oq = iMz;
        if (iMz != 10) {
            return;
        }
        this.xn = true;
        rjo();
        gm();
        this.xn = false;
    }
}
