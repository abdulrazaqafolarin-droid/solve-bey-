package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.component.reward.kq.nn;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nze;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq extends syt implements rs.kq, com.bytedance.sdk.openadsdk.component.reward.kq.csi.kq {
    protected int bob;
    protected boolean csi;
    private long ebt;
    private boolean fgm;
    protected boolean fou;
    private CountDownTimer ha;
    private long ibd;
    private Bundle jhe;
    protected final rs kq;
    private int mq;
    private boolean nb;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.oq.oq oq;
    private boolean ou;
    private boolean rs;
    private int uml;

    public kq(oq oqVar, uml umlVar, int i, int i2, boolean z2) {
        super(oqVar, umlVar, i, i2, z2);
        this.kq = new rs(Looper.getMainLooper(), this);
        this.mq = 1;
        this.uml = 0;
        this.nb = false;
        this.fou = false;
        uaj();
    }

    private void aq() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
        if (this.rhi.rhi() || (oqVar = this.oq) == null) {
            return;
        }
        oqVar.kq(this.dgq.xn.rhi());
        this.oq.uml();
    }

    private void hlh() {
        this.dgq.nz.kq(this.oq);
        this.oq.kq(this, this.kq);
        this.oq.nn();
    }

    private void hn() {
        if (this.rhi.rhi() && !this.nb) {
            this.nb = true;
            kq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.kq.3
                @Override // java.lang.Runnable
                public void run() {
                    float[] fArrKq;
                    if (kq.this.rjo.ou()) {
                        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = kq.this.dgq;
                        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = kq.this.dgq;
                        fArrKq = new float[]{bss.bob(kqVar.yyl, kqVar.nz.getWidth()), bss.bob(kqVar2.yyl, kqVar2.nz.getHeight())};
                    } else {
                        kq kqVar3 = kq.this;
                        fArrKq = kqVar3.dgq.ou.kq(kqVar3.mq);
                    }
                    if (!kq.this.dgq.ibd.kq()) {
                        kq.this.dgq.ibd.kq(fArrKq);
                    } else {
                        kq kqVar4 = kq.this;
                        kqVar4.dgq.ibd.kq(kqVar4.rhi);
                    }
                }
            });
        }
    }

    private void qdf() {
        this.oq.nb();
        this.bob = (int) this.dgq.mq.nz();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar.hlh) {
            kq(kqVar.ebt.csi());
            kq(this.dgq.ebt.fou());
        }
        a_();
        aq();
    }

    private void uaj() {
        this.rs = ha.bob(this.rhi) && this.rhi.mv();
        if (this.rs) {
            this.ibd = ((long) this.rhi.vu()) * 1000;
        }
    }

    private boolean wj() {
        if (this.rhi.rhi()) {
            return this.dgq.dgq.get();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void bob() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
        super.bob();
        if (this.dgq == null || (oqVar = this.oq) == null) {
            return;
        }
        oqVar.nze();
        this.dgq.ls = true;
        if (wj()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
            kqVar.ktb.kq(kqVar.oq.bnx());
        }
        this.dgq.xn.nze();
        this.dgq.fgm.sns();
        this.dgq.uml.csi();
        if (this.oq.oq()) {
            this.dgq.mq.kq(this.oq);
            if (this.dgq.mq.syw()) {
                kq(this.dgq.mq.suf(), true);
            } else if (this.dgq.mq.rjo() && this.rjo.ou()) {
                yyl();
            } else {
                this.dgq.mq.kq(false, this, this.uml != 0);
            }
        }
        this.uml++;
        hn();
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.dgq.nb;
        if (dgqVar != null) {
            dgqVar.rjo();
        }
        this.dgq.ou.kq(this.kq);
        if (this.rjo.ou()) {
            this.dgq.nb.kq(0, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.rs) {
            long j = this.ebt;
            if (j != 0 && jCurrentTimeMillis - j > this.ibd) {
                tvh().kq(this, kq(8));
                return;
            }
            if (j != 0) {
                this.ibd -= jCurrentTimeMillis - j;
            }
            kq(this.ibd);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void csi() {
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this);
        }
    }

    public com.bytedance.sdk.openadsdk.fou.rjo dgq() {
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar;
        if (!this.rhi.rhi()) {
            com.bytedance.sdk.openadsdk.fou.rjo rjoVar = new com.bytedance.sdk.openadsdk.fou.rjo();
            rjoVar.kq(System.currentTimeMillis(), 1.0f);
            return rjoVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar != null && (dgqVar = kqVar.nb) != null && dgqVar.kq() != null) {
            return this.dgq.nb.kq().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.fou.rjo rjoVar2 = new com.bytedance.sdk.openadsdk.fou.rjo();
        rjoVar2.kq(System.currentTimeMillis(), 1.0f);
        return rjoVar2;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean ebt() {
        return this.dgq.nb.dgq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void fax() {
        super.fax();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar != null) {
            oqVar.fax();
        }
    }

    public void fgm() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar != null && kqVar.mq.dgq()) {
            this.dgq.mq.fax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void fou() {
        super.fou();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar == null) {
            return;
        }
        oqVar.wcx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void gm() {
        super.gm();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar == null) {
            return;
        }
        oqVar.oq(this.gm);
    }

    public void ha() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null) {
            return;
        }
        kqVar.mq.nze();
    }

    public void ibd() {
        hn();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean jhe() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        return kqVar != null && kqVar.mq.zfx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean ktb() {
        return this.rhi.mz() == 10 && !ebt();
    }

    public void mq() {
        if (this.ou) {
            return;
        }
        this.ou = true;
        jq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final View mxq() {
        return this.dgq.mq.wol();
    }

    public void nb() {
        this.rjo.kq(this, kq(com.bytedance.sdk.openadsdk.fou.oq.C0093oq.oq));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nn() {
        super.nn();
        if (this.rhi.rhi()) {
            this.dgq.nb.wki();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void nze() {
        this.dgq.mq.yyl();
    }

    public abstract void oq();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public com.bytedance.sdk.openadsdk.component.reward.kq.kq ou() {
        return this.dgq;
    }

    public final void rhi() {
        Message message = new Message();
        message.what = 400;
        if (this.rhi.aa()) {
            oq(10000);
        }
        this.kq.sendMessageDelayed(message, 2000L);
    }

    public abstract FrameLayout rjo();

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void rs() {
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        super.rs();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null || (bobVarKq = kqVar.nb.kq()) == null || !bobVarKq.uml()) {
            return;
        }
        ui();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void suf() {
        super.suf();
        if (this.rs) {
            this.ebt = System.currentTimeMillis();
            CountDownTimer countDownTimer = this.ha;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar == null) {
            return;
        }
        oqVar.sns();
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.dgq.nb;
        if (dgqVar != null) {
            dgqVar.syt();
        }
        if (this.rjo.ou()) {
            this.dgq.nb.kq(8, false);
        }
    }

    public Map<String, Object> syt() {
        uml umlVar;
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar != null && kqVar.nb != null && (umlVar = this.rhi) != null && umlVar.fm() == 2) {
            map.put("dynamic_show_type", Integer.valueOf(this.dgq.nb.ubx()));
            JSONObject jSONObjectKq = this.dgq.nb.kq((JSONObject) null);
            if (jSONObjectKq != null) {
                Iterator<String> itKeys = jSONObjectKq.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectKq.get(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return map;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void ubx() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar == null) {
            return;
        }
        oqVar.ubx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public String uml() {
        return this.dgq.wbn;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void vvw() {
        oq oqVar = this.rjo;
        if (oqVar == null) {
            return;
        }
        oqVar.oq(this, kq(10));
    }

    public final void wcx() {
        this.kq.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean wf() {
        return this.dgq.nb.nn() && !ebt();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final void wki() {
        super.wki();
        if (this.dgq == null || com.bytedance.sdk.component.utils.oq.kq(wbn())) {
            return;
        }
        this.dgq.fgm.ebt();
        com.bytedance.sdk.openadsdk.utils.fou.kq(wbn(), this.dgq.oq);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void zfx() {
        this.fou = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void fou(boolean z2) {
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this, z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final void kq(Activity activity, Bundle bundle) {
        this.jhe = bundle;
        super.kq(activity, bundle);
        kq(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final com.bytedance.sdk.openadsdk.component.reward.view.syt kq() {
        return this.dgq.nz;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(Activity activity, oq.csi csiVar) {
        try {
            this.mq = this.rhi.nvp();
            kq(activity, this.rhi, this.jhe);
            if (this.dgq.hlh && this.rhi.mv()) {
                this.dgq.syw = csiVar.fou;
            }
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
            if (kqVar.hlh && this.nn > 0) {
                kqVar.syw = csiVar.fou;
            }
            hlh();
            qdf();
            if (fax.csi(this.rhi)) {
                xk();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.kq("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.mxq.bob.oq();
            syw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
    }

    private void kq(Activity activity, uml umlVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = new com.bytedance.sdk.openadsdk.component.reward.kq.kq(activity, this.kq, umlVar, this, 1, this.rjo.oq(), this.dgq);
        this.dgq = kqVar;
        kqVar.hlh = this.rjo.rhi();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
        kqVar2.qdf = this.wki;
        kqVar2.wxb = kqVar2.hlh && fax.csi(umlVar);
        this.dgq.wj = this.rjo.fou();
        this.dgq.hn = this.rjo.uml();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.dgq;
        kqVar3.aq = this;
        kqVar3.ha = this.rjo.mq();
        Intent intent = activity.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(this.dgq, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(intent, this.dgq);
            umlVar.kq(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.dgq.ea) {
            oq();
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVarKq = com.bytedance.sdk.openadsdk.component.reward.oq.rhi.kq(this.dgq);
        this.oq = oqVarKq;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.dgq;
        kqVar4.xk = oqVarKq;
        kqVar4.wf.kq(this);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar5 = this.dgq;
        if (kqVar5.hlh) {
            kqVar5.mq.kq(new com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq() { // from class: com.bytedance.sdk.openadsdk.activity.kq.1
                @Override // com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq
                public void kq(int i) {
                    kq kqVar6 = kq.this;
                    oq oqVar = kqVar6.rjo;
                    if (oqVar == null) {
                        return;
                    }
                    oqVar.oq(kqVar6, i);
                }
            });
            if (!this.rjo.ou()) {
                this.rjo.uml().setShowSound(uml.csi(umlVar));
            }
        }
        nze.kq(this.dgq);
        Objects.toString(this.oq);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void bob(boolean z2) {
        nn nnVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null || (nnVar = kqVar.ebt) == null) {
            return;
        }
        nnVar.oq(z2);
        this.dgq.ebt.bob(z2);
    }

    private void kq(com.bytedance.sdk.openadsdk.core.bob.oq oqVar) {
        if (oqVar != null) {
            HashMap map = new HashMap();
            try {
                int i = this.ubx + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            oqVar.kq(map);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(Activity activity) {
        super.kq(activity);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null) {
            return;
        }
        kqVar.ou.kq();
    }

    private void kq(long j) {
        this.ha = new CountDownTimer(j, 1000L) { // from class: com.bytedance.sdk.openadsdk.activity.kq.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                oq oqVarTvh = kq.this.tvh();
                kq kqVar = kq.this;
                oqVarTvh.kq(kqVar, kqVar.kq(8));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                kq.this.ibd = j2;
            }
        }.start();
    }

    public final void kq(boolean z2, int i) {
        kq(z2, false, i);
    }

    public final void kq(boolean z2, boolean z3, int i) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        kqVar.wf.kq(z2, z3, false, kqVar.xk, i);
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.oq;
        if (oqVar == null) {
            return;
        }
        oqVar.kq(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(String str, JSONObject jSONObject) {
        oq oqVar;
        if (str == null || !"skipToNextAd".equals(str) || (oqVar = this.rjo) == null) {
            return;
        }
        oqVar.oq(this, kq(7));
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public boolean kq(long j, boolean z2) {
        fax faxVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar == null) {
            return false;
        }
        kqVar.nb.oq(false);
        this.csi = false;
        com.bytedance.sdk.openadsdk.fou.rjo rjoVarDgq = dgq();
        if (rjo() == null) {
            return false;
        }
        this.dgq.mq.kq(rjo(), rjoVarDgq);
        Map<String, Object> mapSyt = this.rhi.rhi() ? syt() : null;
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar2 = new com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.kq.4
            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq(long j2, int i) {
                kq kqVar3 = kq.this;
                if (kqVar3.csi) {
                    return;
                }
                kqVar3.csi = true;
                boolean zRhi = kqVar3.rhi.rhi();
                kq.this.kq.removeMessages(300);
                kq.this.wcx();
                kq.this.dgq.mq.kq(j2, j2);
                if (zRhi) {
                    kq.this.dgq.nb.oq(true);
                } else {
                    kq.this.dgq.mxq.set(true);
                }
                if (kq.this.dgq.oq.ui() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = kq.this.dgq;
                    if (kqVar4.bob) {
                        kqVar4.jhe.bob().kq(kq.this.dgq.oq);
                        nze.oq();
                    }
                }
                if (!zRhi && kq.this.dgq.oq.esp()) {
                    kq.this.dgq.oq.pfu(1);
                    kq.this.dgq.xn.sns();
                }
                if (kq.this.dgq.oq.ui() == 21 && !kq.this.dgq.oq.gm()) {
                    kq.this.dgq.oq.fou(true);
                    kq.this.dgq.xn.sns();
                }
                oq.csi csiVarKq = kq.this.kq(5);
                csiVarKq.csi = true;
                kq kqVar5 = kq.this;
                kqVar5.rjo.kq(kqVar5, csiVarKq);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void oq(long j2, int i) {
                kq.this.kq.removeMessages(300);
                fax faxVar2 = kq.this.dgq.xn.nze;
                if (faxVar2 != null) {
                    faxVar2.nn();
                }
                if (kq.this.dgq.mq.rhi()) {
                    kq.this.rhi();
                    return;
                }
                kq.this.dgq.mq.gm();
                if (kq.this.rhi.rhi()) {
                    kq.this.dgq.nb.kq(true);
                }
                kq kqVar3 = kq.this;
                kqVar3.rjo.kq(kqVar3, kqVar3.kq(3));
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq() {
                kq.this.kq.removeMessages(300);
                kq.this.wcx();
                kq kqVar3 = kq.this;
                kqVar3.rjo.kq(kqVar3, kqVar3.kq(6));
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = kq.this.dgq;
                if (!kqVar3.ls && kqVar3.mq.rhi()) {
                    kq.this.dgq.mq.oq(true);
                }
                if (kq.this.dgq.dgq.get()) {
                    return;
                }
                kq.this.kq.removeMessages(300);
                if (j2 != kq.this.dgq.mq.wki()) {
                    kq.this.wcx();
                }
                if (kq.this.dgq.mq.rhi()) {
                    kq.this.dgq.mq.kq(j2, j3);
                    int i = (int) (j2 / 1000);
                    if ((kq.this.dgq.sns.get() || kq.this.dgq.nn.get()) && kq.this.dgq.mq.rhi()) {
                        kq.this.dgq.mq.mq();
                    }
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = kq.this.dgq;
                    if (kqVar4.fou) {
                        kqVar4.xn.csi(i);
                    }
                    if (kq.this.rhi.rhi() && (dgqVar = kq.this.dgq.nb) != null && dgqVar.kq() != null) {
                        kq.this.dgq.nb.kq().setTime(String.valueOf(kq.this.bob), i, 0, false);
                        kq.this.dgq.nb.kq().kq(j2, j3);
                    }
                    kq.this.kq((j2 * 1.0f) / j3);
                    kq.this.dgq.kq(true);
                }
            }
        };
        this.dgq.mq.kq(kqVar2);
        if (!this.rhi.rhi() && (faxVar = this.dgq.xn.nze) != null) {
            faxVar.kq(kqVar2);
        }
        return this.dgq.mq.kq(j, z2, mapSyt, this.oq);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.csi.kq
    public void kq(boolean z2, boolean z3, boolean z4, com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar, int i) {
        kq(z2, z3, z4, i);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(syt sytVar, syt sytVar2, oq.csi csiVar) {
        super.kq(sytVar, sytVar2, csiVar);
        if (sytVar == this && (sytVar2 instanceof csi)) {
            int i = csiVar.oq;
            if (i == 3) {
                com.bytedance.sdk.openadsdk.component.reward.kq.nze nzeVar = this.dgq.mq;
                nzeVar.kq(!nzeVar.xn() ? 1 : 0, 2);
            } else if (i == 6) {
                com.bytedance.sdk.openadsdk.component.reward.kq.nze nzeVar2 = this.dgq.mq;
                nzeVar2.kq(!nzeVar2.xn() ? 1 : 0, !this.dgq.mq.xn() ? 1 : 0);
            } else if (i == 5 && !uml.csi(this.dgq.oq) && csiVar.csi) {
                this.dgq.mq.kq("skip", true);
            }
            this.dgq.ktb.kq(false);
            this.dgq.ktb.fou(false);
        }
    }

    public void kq(float f) {
        oq oqVar = this.rjo;
        if (oqVar == null) {
            return;
        }
        oqVar.kq(f);
        if (this.ou || this.rhi.ui() == 43 || f < this.rhi.rz() / 100.0f) {
            return;
        }
        syt sytVarNb = this.rjo.nb();
        if (sytVarNb instanceof kq) {
            ((kq) sytVarNb).mq();
        }
    }

    public oq.csi kq(int i) {
        oq.csi csiVar = new oq.csi(i, this.dgq);
        csiVar.fou = this.dgq.syw;
        return csiVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(Map<String, Object> map, float f, float f2) {
        super.kq(map, f, f2);
        this.rjo.kq(map, this, f, f2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(uml umlVar, int i, int i2) {
        super.kq(umlVar, i, i2);
        uaj();
        this.nb = false;
        this.fgm = true;
    }
}
