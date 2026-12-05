package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.common.mxq;
import com.bytedance.sdk.openadsdk.component.reward.kq.nn;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends syt implements rs.kq {
    private static String csi;
    private static String fou;
    private static String jhe;
    private static String mq;
    private static String uml;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.oq.oq bob;
    private oq.csi ebt;
    private JSONObject fgm;
    private long ha;
    private boolean ibd;
    public boolean kq;
    private boolean ktb;
    private Bundle nb;
    protected final rs oq;
    private int ou;
    private boolean rs;
    private int zfx;

    public csi(oq oqVar, uml umlVar, int i, int i2, boolean z2, boolean z3, boolean z4) {
        super(oqVar, umlVar, i, i2, z3);
        this.oq = new rs(Looper.getMainLooper(), this);
        this.ou = 0;
        this.ktb = true;
        this.mxq = z2;
        this.wki = oqVar.csi();
        this.kq = z4;
        kq(umlVar, this.nb);
    }

    private void fgm() {
        if (this.ibd) {
            return;
        }
        this.ibd = true;
        if (this.wki) {
            this.rjo.kq(kq(), wol());
        } else {
            this.rjo.kq(kq());
        }
        this.bob.nb();
    }

    private void ha() {
        if (this.rs) {
            return;
        }
        this.rs = true;
        if (!this.kq) {
            this.dgq.hn = this.rjo.uml();
        }
        this.dgq.nz.kq(this.bob);
        this.bob.kq(this, this.oq);
        this.bob.nn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hlh() {
        oq.csi csiVar = new oq.csi(7, this.dgq);
        csiVar.fou = this.dgq.syw;
        this.rjo.oq(this, csiVar);
    }

    private void qdf() {
        try {
            ha();
        } catch (Throwable unused) {
            syw();
        }
        fgm();
        if (!fax.rhi(this.rhi) || this.kq) {
            return;
        }
        xk();
    }

    private boolean uaj() {
        if (this.rhi.rhi()) {
            return this.dgq.dgq.get();
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void a_() {
        oq oqVar = this.rjo;
        if (oqVar != null && oqVar.bob()) {
            super.a_();
            return;
        }
        final View viewNn = this.dgq.xn.nn();
        if (viewNn != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.csi.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (csi.this.dgq.fgm.fax()) {
                        boolean zWki = csi.this.dgq.zfx.wki();
                        csi.this.dgq.fgm.rhi(zWki);
                        csi.this.dgq.xn.rhi(8);
                        View view2 = viewNn;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
                            ((com.bytedance.sdk.openadsdk.core.rhi.fou) view2).setImageResource(com.bytedance.sdk.component.utils.uml.fou(csi.this.dgq.bss, "tt_close_btn"));
                        }
                        csi.this.dgq.wee.sendEmptyMessageDelayed(600, 5000L);
                        if (!uml.bob(csi.this.dgq.oq)) {
                            return;
                        }
                        if (uml.bob(csi.this.dgq.oq) && zWki) {
                            return;
                        }
                    }
                    csi.this.dgq.fgm.mq();
                    csi.this.dgq.zfx.ubx();
                    csi.this.dgq.ebt.rhi();
                    if (ha.fou(csi.this.dgq.oq) && csi.this.kq(true, true, (Runnable) null)) {
                        return;
                    }
                    csi.this.syw();
                }
            };
            viewNn.setOnClickListener(onClickListener);
            viewNn.setTag(viewNn.getId(), onClickListener);
        }
        this.dgq.ktb.kq(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.csi.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
                csi csiVar = csi.this;
                csiVar.oq(csiVar.dgq);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                csi csiVar = csi.this;
                if (csiVar.kq(ha.bob(csiVar.dgq.oq), false, (Runnable) null) || csi.this.syt()) {
                    return;
                }
                if (!ha.csi(csi.this.dgq.oq)) {
                    if (!fax.kq(csi.this.dgq.oq) || csi.this.dgq.wki.get()) {
                        csi.this.syw();
                        return;
                    } else {
                        csi.this.syw();
                        return;
                    }
                }
                if (ha.syt(csi.this.dgq.oq)) {
                    csi.this.dgq.uml.dgq();
                    return;
                }
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                } else {
                    csi.this.syw();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                csi.this.e_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                csi.this.kq(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean b_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean c_() {
        return this.dgq.fou;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void csi() {
        com.bytedance.sdk.component.utils.fax.kq("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.nn + ",scene = " + this);
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public String d_() {
        return this.dgq.csi;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void e_() {
        this.dgq.rs.kq(this.bob);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean f_() {
        return this.dgq.syw;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void fax() {
        super.fax();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar != null) {
            oqVar.fax();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void fou(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void gm() {
        super.gm();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.gm();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public boolean jhe() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        return kqVar != null && kqVar.mq.zfx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public boolean kq(long j, boolean z2) {
        return false;
    }

    public void mq() {
        if (wol()) {
            return;
        }
        oq.csi csiVar = new oq.csi(8, this.dgq);
        csiVar.fou = this.dgq.syw;
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this, csiVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final View mxq() {
        return null;
    }

    public boolean nb() {
        return this.dgq.fgm.rs();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public com.bytedance.sdk.openadsdk.component.reward.kq.kq ou() {
        return this.dgq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
        oxe();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final void suf() {
        super.suf();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.sns();
    }

    public boolean syt() {
        oq oqVar;
        if (this.kq || (oqVar = this.rjo) == null || !oqVar.gm()) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), this.rhi, this.dgq.csi, "skip", new com.bytedance.sdk.openadsdk.mxq.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.csi.3
                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject kq() {
                    if (csi.this.fgm != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("scene_type", csi.this.dgq.kq);
                            return jSONObject;
                        } catch (Throwable unused) {
                        }
                    }
                    return null;
                }

                @Override // com.bytedance.sdk.openadsdk.mxq.bob.kq, com.bytedance.sdk.openadsdk.mxq.bob.oq
                public JSONObject oq() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", csi.this.ha);
                        jSONObject.put("percent", csi.this.zfx);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable unused) {
        }
        this.rjo.kq(this, true, false, false, 4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void ubx() {
        if (this.rjo == null) {
            return;
        }
        this.dgq.wf.kq(this.ebt.kq.getBoolean("isSkip", false), this.ebt.kq.getBoolean("force", false), this.ebt.kq.getBoolean("isFromLandingPage", false), this.bob, this.ebt.oq);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public String uml() {
        return this.dgq.wbn;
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

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final void bob() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
        super.bob();
        if (this.dgq == null || (oqVar = this.bob) == null) {
            return;
        }
        oqVar.nze();
        this.dgq.ls = true;
        if (uaj()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
            kqVar.ktb.kq(kqVar.oq.bnx());
        }
        this.dgq.xn.nze();
        this.dgq.fgm.sns();
        this.dgq.uml.csi();
        if (this.bob.oq()) {
            this.dgq.mq.kq(this.bob);
            this.dgq.mq.kq(false, this, this.ou != 0);
        }
        this.ou++;
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.dgq.nb;
        if (dgqVar != null) {
            dgqVar.rjo();
        }
        this.dgq.ou.kq(this.oq);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(boolean z2) {
        if (!z2 || this.dgq.hlh) {
            return;
        }
        oxe();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void fou() {
        super.fou();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.wcx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final void kq(Activity activity, Bundle bundle) {
        this.nb = bundle;
        super.kq(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public final com.bytedance.sdk.openadsdk.component.reward.view.syt kq() {
        return this.dgq.nz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [int] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.bytedance.sdk.openadsdk.core.model.uml] */
    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(Activity activity, oq.csi csiVar) {
        oq oqVar;
        oq oqVar2;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        this.ebt = csiVar;
        Intent intent = activity.getIntent();
        this.nze = intent.getStringExtra("media_extra");
        this.suf = intent.getStringExtra("user_id");
        try {
            if (jhe == null) {
                jhe = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_reward_msg");
                fou = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_msgPlayable");
                mq = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_negtiveBtnBtnText");
                uml = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_postiveBtnText");
                csi = com.bytedance.sdk.component.utils.uml.kq(this.dgq.bss, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.fax.bob("TTAD.EndCardScene", th.getMessage());
        }
        if (csiVar != null && (kqVar = csiVar.bob) != null) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
            kqVar2.qip = kqVar.qip;
            kqVar2.syw = kqVar.syw;
            if ((this.wki || this.mxq) && !wol()) {
                this.dgq.ubx.set(kqVar.ubx.get());
            }
            this.dgq.mq.kq(kqVar.mq.csi());
            kq(this.dgq, kqVar);
        }
        if (this.wki || this.mxq) {
            try {
                ha();
            } catch (Throwable unused) {
                syw();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.dgq;
        if (kqVar3 != null && (oqVar2 = this.rjo) != null) {
            kqVar3.fm = oqVar2.kq;
        }
        fgm();
        a_();
        ubx();
        if (!this.kq || (oqVar = this.rjo) == null || oqVar.kq() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.dgq;
        this.rjo.kq().csi(kqVar4 != null ? kqVar4.dgq.get() : -1);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void bob(boolean z2) {
        nn nnVar;
        long j = this.ktb ? this.dgq.qip : 0L;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        if (kqVar != null && (nnVar = kqVar.ebt) != null) {
            nnVar.oq(z2);
            this.dgq.ebt.bob(z2);
            if (z2 && j > 0) {
                this.dgq.qip = j;
            }
        }
        if (z2) {
            this.ktb = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void nze() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void vvw() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void zfx() {
    }

    private void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2) {
        if (!this.wki || wol() || kqVar == null || kqVar2 == null) {
            return;
        }
        try {
            this.ha = kqVar2.mq.wki();
            if (this.rhi.jq()) {
                this.ha = kqVar2.rhi();
            }
            this.zfx = kqVar2.mq.uml();
            this.fgm = wol.kq(this.rhi, kqVar2.mq.mxq(), kqVar2.mq.sns());
        } catch (Throwable unused) {
        }
    }

    private void kq(uml umlVar, Bundle bundle) {
        Activity activityWbn = wbn();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = new com.bytedance.sdk.openadsdk.component.reward.kq.kq(activityWbn, this.oq, umlVar, this, 2, this.rjo.oq());
        this.dgq = kqVar;
        kqVar.rhg = this.mxq;
        boolean z2 = this.kq;
        kqVar.rao = z2;
        kqVar.wxb = kqVar.hlh && !z2;
        kqVar.hlh = this.rjo.rhi();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
        kqVar2.qdf = this.wki;
        kqVar2.wj = this.rjo.fou();
        if (!this.kq) {
            this.dgq.hn = this.rjo.uml();
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.dgq;
        kqVar3.aq = this;
        kqVar3.ha = this.rjo.mq();
        com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(this.dgq, activityWbn.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVarKq = com.bytedance.sdk.openadsdk.component.reward.oq.rhi.kq(this.dgq);
        this.bob = oqVarKq;
        this.dgq.xk = oqVarKq;
        Objects.toString(this.bob);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(String str) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.dgq;
        kqVar.syw = !kqVar.syw;
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.dgq.syw);
        sb.append(" mLastVolume=");
        sb.append(this.dgq.ha.kq());
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.dgq;
        kqVar2.mq.kq(kqVar2.syw, str);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = this.dgq;
        kqVar3.fgm.csi(kqVar3.syw);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = this.dgq;
        kqVar4.uml.oq(kqVar4.syw);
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

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public final void kq(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.kq(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.rjo == null || wol()) {
            return;
        }
        oq oqVar = this.rjo;
        if (oqVar != null && oqVar.nb() == null) {
            if (this.rjo.bob()) {
                mxq mxqVar = this.fax;
                if (mxqVar != null && mxqVar.kq(ha.bob(this.dgq.oq), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.csi.4
                    @Override // java.lang.Runnable
                    public void run() {
                        csi.this.hlh();
                    }
                })) {
                    return;
                }
            } else if (kq(ha.bob(this.dgq.oq), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.csi.5
                @Override // java.lang.Runnable
                public void run() {
                    csi.this.hlh();
                }
            })) {
                return;
            }
        }
        hlh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(boolean z2) {
        oq oqVar = this.rjo;
        if (oqVar != null) {
            oqVar.kq(this, z2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.syt
    public void kq(syt sytVar, syt sytVar2, oq.csi csiVar) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        super.kq(sytVar, sytVar2, csiVar);
        com.bytedance.sdk.component.utils.fax.kq("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.nn + ",scene = " + this + ",newScene = " + sytVar2 + ",oldScene = " + sytVar + ",isPlayable = " + this.mxq);
        boolean z2 = this.nn == sytVar2.nn + 1;
        if (sytVar != null && (kqVar = this.dgq) != null) {
            kqVar.syw = csiVar.fou;
        }
        if (z2) {
            com.bytedance.sdk.component.utils.fax.kq("TTAD.EndCardScene", "preload index =" + this.nn + ",new index =" + sytVar2.nn + ",isPlayableProxy = " + this.mxq);
            qdf();
        }
        if (sytVar == null && this.kq) {
            com.bytedance.sdk.component.utils.fax.kq("TTAD.EndCardScene", "preload agg-endcard =" + this.nn + ",new index =" + sytVar2.nn + ",isPlayableProxy = " + this.mxq);
            qdf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean kq(final boolean z2, boolean z3, final Runnable runnable) {
        if (!this.dgq.fou || this.rjo.vvw().getBoolean("reward_verify", false) || this.rjo.mxq()) {
            return false;
        }
        if (!z3 && this.rjo.vvw().getBoolean("user_has_give_up_reward", false)) {
            return false;
        }
        if (!sns.fou().syt(String.valueOf(this.dgq.rhi))) {
            if (!z3) {
                return false;
            }
            if (runnable == null && z2) {
                syw();
                return true;
            }
        }
        this.dgq.sns.set(true);
        if (z2) {
            this.dgq.uml.rhi();
        }
        final com.bytedance.sdk.openadsdk.core.widget.oq oqVar = new com.bytedance.sdk.openadsdk.core.widget.oq(this.dgq.yyl);
        this.bob.vvw = oqVar;
        if (z2) {
            oqVar.kq(fou).oq(csi).bob(mq);
        } else {
            oqVar.kq(jhe).oq(uml).bob(mq);
        }
        this.bob.vvw.kq(new com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq() { // from class: com.bytedance.sdk.openadsdk.activity.csi.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void kq() {
                if (z2) {
                    csi.this.dgq.uml.kq(1000);
                }
                oqVar.dismiss();
                csi.this.dgq.sns.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void oq() {
                oqVar.dismiss();
                csi.this.rjo.vvw().putBoolean("user_has_give_up_reward", true);
                csi.this.dgq.sns.set(false);
                csi.this.dgq.uml.oq(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                } else if (!z2) {
                    csi.this.syt();
                } else {
                    csi.this.dgq.ebt.rhi();
                    csi.this.syw();
                }
            }
        }).show();
        return true;
    }
}
