package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.wcx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.mxq;
import com.bytedance.sdk.openadsdk.component.reward.vvw;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.jhe;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.ebt;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.wol;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String fax;
    private static com.bytedance.sdk.openadsdk.kq.csi.kq ibd;
    private static String jhe;
    private static String mq;
    private static String nb;
    private static String uml;
    private String ebt;
    private boolean fgm;
    protected com.bytedance.sdk.openadsdk.kq.csi.kq gm;
    private String ou;
    protected int sns;
    protected int wcx;
    private final AtomicBoolean rs = new AtomicBoolean(false);
    private int ha = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void bss() {
        toString();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.gm;
        if (kqVar != null) {
            kqVar.onAdClicked();
        }
    }

    private JSONObject wee() {
        JSONObject jSONObject = new JSONObject();
        int iEbt = (int) this.oq.mq.ebt();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("reward_name", this.oq.oq.hn());
            jSONObject.put("reward_amount", this.oq.oq.aq());
            jSONObject.put("network", wcx.bob(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iOz = this.oq.oq.oz();
            String strFou = "unKnow";
            if (iOz == 2) {
                strFou = wol.oq();
            } else if (iOz == 1) {
                strFou = wol.fou();
            }
            jSONObject.put("user_agent", strFou);
            JSONObject jSONObjectZj = this.oq.oq.zj();
            jSONObjectZj.put("gaid", com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().oq());
            jSONObject.put("extra", jSONObjectZj);
            jSONObject.put("media_extra", this.ou);
            jSONObject.put("video_duration", this.oq.oq.job().rhi());
            jSONObject.put("play_start_ts", this.sns);
            jSONObject.put("play_end_ts", this.wcx);
            jSONObject.put("duration", iEbt);
            jSONObject.put("user_id", this.ebt);
            jSONObject.put("trans_id", ebt.kq().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            fax.kq("TTAD.RVA", "", th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a1  */
    public void wol() {
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        nze.kq kqVar = new nze.kq();
        kqVar.oq(this.oq.mq.vvw());
        kqVar.fou(this.oq.mq.ou());
        kqVar.bob(this.oq.mq.mxq());
        kqVar.bob(3);
        kqVar.fou(this.oq.mq.nb());
        kqVar.kq(this.oq.mq.oq());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.oq.mq.syt(), kqVar, this.oq.mq.csi());
        ibd.bob(this.oq.rhi);
        this.oq.mq.kq("skip", false);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
        if (kqVar2.bob) {
            if (com.bytedance.sdk.openadsdk.core.model.fax.bob(kqVar2.oq) && (bobVarKq = this.oq.nb.kq()) != null && bobVarKq.fou == 0) {
                finish();
            } else {
                kq(true, 4);
            }
            if (com.bytedance.sdk.openadsdk.core.model.fax.kq(this.oq.oq) && !this.oq.wki.get()) {
                finish();
            }
        } else {
            finish();
        }
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.oq.oq.ovs();
        if (fouVarOvs != null && (fouVarKq = fouVarOvs.kq()) != null) {
            long jVvw = this.oq.mq.vvw();
            fouVarKq.rhi(jVvw);
            fouVarKq.csi(jVvw);
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.oq.oq, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public mxq dgq() {
        return new mxq(this.oq) { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void bob() {
                TTRewardVideoActivity.this.finish();
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public boolean kq() {
                return TTRewardVideoActivity.this.fgm;
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public boolean oq() {
                return TTRewardVideoActivity.this.rs.get();
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void kq(boolean z2) {
                TTRewardVideoActivity.this.fgm = z2;
            }

            @Override // com.bytedance.sdk.openadsdk.common.mxq
            public void kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar) {
                com.bytedance.sdk.openadsdk.common.kq.kq(kqVar, new com.bytedance.sdk.openadsdk.common.kq.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.2.1
                    @Override // com.bytedance.sdk.openadsdk.common.kq.oq
                    public void kq(boolean z2, int i) {
                        TTRewardVideoActivity.this.kq(z2, i);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.kq.oq
                    public void kq() {
                        TTRewardVideoActivity.this.finish();
                    }
                });
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fax() {
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        super.fax();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (bobVarKq = kqVar.nb.kq()) == null) {
            return;
        }
        bobVarKq.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.csi
            public void kq() {
                TTRewardVideoActivity.this.bss();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public FrameLayout fgm() {
        return this.oq.xn.rhi();
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.wki) {
            return;
        }
        ibd = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.oq != null) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoForceBreak", this.oq.oq);
        }
        rjo();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void ha() {
        this.wcx = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean nb() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nz() {
        bob(2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        uml umlVar;
        super.onCreate(bundle);
        try {
            if (fax == null) {
                fax = com.bytedance.sdk.component.utils.uml.kq(this, "tt_reward_msg");
                mq = com.bytedance.sdk.component.utils.uml.kq(this, "tt_msgPlayable");
                jhe = com.bytedance.sdk.component.utils.uml.kq(this, "tt_negtiveBtnBtnText");
                uml = com.bytedance.sdk.component.utils.uml.kq(this, "tt_postiveBtnText");
                nb = com.bytedance.sdk.component.utils.uml.kq(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            fax.bob("TTAD.RVA", th.getMessage());
        }
        if (bundle == null || (kqVar = this.oq) == null || (umlVar = kqVar.oq) == null || !umlVar.tvh()) {
            return;
        }
        this.rs.set(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rjo();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("recycleRes");
        }
        kq(isFinishing(), isChangingConfigurations());
        if (this.wki) {
            return;
        }
        this.gm = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        vvw vvwVar;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (vvwVar = kqVar.fm) == null) {
            return;
        }
        vvwVar.kq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        vvw vvwVar;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (vvwVar = kqVar.fm) == null) {
            return;
        }
        vvwVar.oq();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!this.wki) {
            ibd = this.gm;
        }
        if (this.rs.get() && (kqVar = this.oq) != null) {
            kqVar.oq.wee();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ou() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void qip() {
        bss();
        this.oq.oq.fc();
        this.oq.oq.bob(true);
        if (uml.csi(this.oq.oq)) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
            uml umlVar = kqVar.oq;
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, kqVar.csi, umlVar.lkh());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void rhi() {
        vvw vvwVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (vvwVar = kqVar.fm) == null) {
            return;
        }
        vvwVar.fou();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void rs() {
        yyl();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
        yyl();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void uml() {
        final View viewNn = this.oq.xn.nn();
        if (viewNn != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTRewardVideoActivity.this.oq.fgm.fax() && TTRewardVideoActivity.this.oq.dgq.get()) {
                        boolean zWki = TTRewardVideoActivity.this.oq.zfx.wki();
                        TTRewardVideoActivity.this.oq.fgm.rhi(zWki);
                        TTRewardVideoActivity.this.oq.xn.rhi(8);
                        View view2 = viewNn;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
                            ((com.bytedance.sdk.openadsdk.core.rhi.fou) view2).setImageResource(com.bytedance.sdk.component.utils.uml.fou(TTRewardVideoActivity.this.oq.bss, "tt_close_btn"));
                        }
                        TTRewardVideoActivity.this.oq.wee.sendEmptyMessageDelayed(600, 5000L);
                        if (!uml.bob(TTRewardVideoActivity.this.oq.oq)) {
                            return;
                        }
                        if (uml.bob(TTRewardVideoActivity.this.oq.oq) && zWki) {
                            return;
                        }
                    }
                    TTRewardVideoActivity.this.oq.fgm.mq();
                    TTRewardVideoActivity.this.oq.zfx.ubx();
                    TTRewardVideoActivity.this.oq.ebt.rhi();
                    if (ha.fou(TTRewardVideoActivity.this.oq.oq)) {
                        TTRewardVideoActivity.this.bob(true, true);
                    } else {
                        TTRewardVideoActivity.this.finish();
                    }
                }
            };
            viewNn.setOnClickListener(onClickListener);
            viewNn.setTag(viewNn.getId(), onClickListener);
        }
        this.oq.ktb.kq(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.bob(ha.bob(tTRewardVideoActivity.oq.oq), false);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.oq.rs.kq(tTRewardVideoActivity.bob);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = TTRewardVideoActivity.this.oq;
                kqVar.syw = !kqVar.syw;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(TTRewardVideoActivity.this.oq.syw);
                sb.append(" mLastVolume=");
                sb.append(TTRewardVideoActivity.this.oq.ha.kq());
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = TTRewardVideoActivity.this.oq;
                kqVar2.mq.kq(kqVar2.syw, str);
                if (!ha.mxq(TTRewardVideoActivity.this.oq.oq) || TTRewardVideoActivity.this.oq.dgq.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = TTRewardVideoActivity.this.oq;
                    kqVar3.fgm.csi(kqVar3.syw);
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = TTRewardVideoActivity.this.oq;
                    kqVar4.uml.oq(kqVar4.syw);
                    uml umlVar = TTRewardVideoActivity.this.oq.oq;
                    if (umlVar == null || (fouVarOvs = umlVar.ovs()) == null || (fouVarKq = fouVarOvs.kq()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar5 = TTRewardVideoActivity.this.oq;
                    if (kqVar5.syw) {
                        fouVarKq.syt(kqVar5.mq.vvw());
                    } else {
                        fouVarKq.dgq(kqVar5.mq.vvw());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void wcx() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.gm;
            if (kqVar != null) {
                kqVar.kq();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
                nn.kq(kqVar2 != null ? kqVar2.oq : null, "show", 0);
            }
        }
        if (ebt()) {
            this.oq.nb.wki();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void wki() {
        this.oq.ktb.kq(null, TTAdDislikeToast.getSkipText());
        this.oq.ktb.csi(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void xn() {
        bss();
    }

    public void yyl() {
        bob(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void bob() {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar;
        super.bob();
        if (this.rs.get() || (kqVar = this.oq) == null) {
            return;
        }
        kqVar.fm = new vvw(new vvw.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.vvw.kq
            public void kq() {
                if (TTRewardVideoActivity.this.rs.get() || TTRewardVideoActivity.this.fgm) {
                    return;
                }
                TTRewardVideoActivity.this.bob(1);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fou() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = this.gm;
        if (kqVar != null) {
            kqVar.oq();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
            nn.kq(kqVar2 != null ? kqVar2.oq : null, "close", 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void oq(boolean z2, boolean z3) {
        this.sns = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(int i) {
        if (i == 10000) {
            yyl();
        }
    }

    public void oq(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.ha == -1) {
            this.ha = Math.min(100, this.oq.oq.rhg());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.ha) {
            yyl();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(final boolean z2, boolean z3) {
        if (!z3 && this.fgm && this.oq.dgq.get() && ha.syt(this.oq.oq)) {
            this.oq.uml.dgq();
            return;
        }
        if (!sns.fou().syt(String.valueOf(this.oq.rhi))) {
            if (!z3 && this.oq.dgq.get() && ha.syt(this.oq.oq)) {
                this.oq.uml.dgq();
                return;
            } else if (z2) {
                finish();
                return;
            } else {
                wol();
                return;
            }
        }
        if (this.rs.get()) {
            if (this.oq.dgq.get() && ha.syt(this.oq.oq)) {
                this.oq.uml.dgq();
                return;
            } else if (z2) {
                finish();
                return;
            } else {
                wol();
                return;
            }
        }
        if (ha.syt(this.oq.oq) && this.oq.fgm.syt().getVisibility() == 0) {
            this.oq.uml.dgq();
            return;
        }
        this.oq.sns.set(true);
        this.oq.mq.mq();
        if (z2) {
            this.oq.uml.rhi();
        }
        final com.bytedance.sdk.openadsdk.core.widget.oq oqVar = new com.bytedance.sdk.openadsdk.core.widget.oq(this);
        this.bob.vvw = oqVar;
        if (z2) {
            oqVar.kq(mq).oq(nb).bob(jhe);
        } else {
            oqVar.kq(fax).oq(uml).bob(jhe);
        }
        this.bob.vvw.kq(new com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void kq() {
                TTRewardVideoActivity.this.oq.mq.fax();
                if (z2) {
                    TTRewardVideoActivity.this.oq.uml.kq(1000);
                }
                oqVar.dismiss();
                TTRewardVideoActivity.this.oq.sns.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.oq.InterfaceC0082oq
            public void oq() {
                oqVar.dismiss();
                TTRewardVideoActivity.this.fgm = true;
                TTRewardVideoActivity.this.oq.sns.set(false);
                TTRewardVideoActivity.this.oq.uml.oq(Integer.MAX_VALUE);
                if (!z2 || !ha.rhi(TTRewardVideoActivity.this.oq.oq)) {
                    TTRewardVideoActivity.this.wol();
                } else if (ha.syt(TTRewardVideoActivity.this.oq.oq)) {
                    TTRewardVideoActivity.this.oq.uml.dgq();
                } else {
                    TTRewardVideoActivity.this.oq.ebt.rhi();
                    TTRewardVideoActivity.this.finish();
                }
            }
        }).show();
    }

    public void kq(String str) {
        kq(str, false, 0, "", 0, "");
    }

    private void kq(final String str, final boolean z2, final int i, final String str2, final int i2, final String str3) {
        nz.bob(new com.bytedance.sdk.component.syt.syt("Reward_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTRewardVideoActivity.this.kq(0).executeRewardVideoCallback(TTRewardVideoActivity.this.oq.wbn, str, z2, i, str2, i2, str3);
                } catch (Throwable th) {
                    fax.bob("TTAD.RVA", "rewarded_video", "executeRewardVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(Bundle bundle) {
        if (this.wki) {
            super.kq(bundle);
            this.gm = (com.bytedance.sdk.openadsdk.kq.csi.kq) rs.kq().kq(this.nn, com.bytedance.sdk.openadsdk.kq.csi.kq.class);
        } else {
            if (!com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                this.gm = rs.kq().oq();
            }
            if (this.gm == null && bundle != null) {
                this.gm = ibd;
                ibd = null;
            }
        }
        Log.e("TTAD.RVA", "initListener: listenerKey = " + this.nn + ",mRewardAdInteractionListener = " + this.gm + ",savedInstanceState = " + bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(boolean z2) {
        if (z2) {
            yyl();
            return;
        }
        if ((1.0d - (((double) this.rhi) / this.oq.mq.nz())) * 100.0d >= sns.fou().ebt(String.valueOf(this.oq.rhi)).rhi) {
            yyl();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(@NonNull Intent intent) {
        super.kq(intent);
        this.ou = intent.getStringExtra("media_extra");
        this.ebt = intent.getStringExtra("user_id");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(long j, long j2) {
        int i = (int) (j / 1000);
        int iHxh = this.oq.oq.hxh();
        boolean z2 = iHxh >= 0;
        bob(j, j2);
        if (this.rhi > 0) {
            this.oq.ktb.fou(true);
            if (z2 && i >= iHxh) {
                this.oq.kq(true);
                this.oq.ktb.kq(String.valueOf(this.rhi), TTAdDislikeToast.getSkipText());
                this.oq.ktb.csi(true);
                return;
            }
            this.oq.ktb.kq(String.valueOf(this.rhi), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(final boolean z2, final int i, final String str, final int i2, final String str2, final int i3) {
        toString();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onRewardVerify", z2, i, str, i2, str2);
            vvw.kq(this.oq.oq, z2, i3);
        } else {
            nz.kq(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.8
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.sdk.openadsdk.kq.csi.kq kqVar = TTRewardVideoActivity.this.gm;
                    if (kqVar != null) {
                        kqVar.kq(z2, i, str, i2, str2);
                        vvw.kq(TTRewardVideoActivity.this.oq.oq, z2, i3);
                    }
                }
            });
        }
    }

    public void bob(final int i) {
        if (this.rs.get() || this.fgm) {
            return;
        }
        this.rs.set(true);
        vvw vvwVar = this.oq.fm;
        if (vvwVar != null) {
            vvwVar.bob();
        }
        if (sns.fou().mxq(String.valueOf(this.oq.rhi))) {
            kq(true, this.oq.oq.aq(), this.oq.oq.hn(), 0, "", i);
        } else {
            sns.bob().kq(wee(), new jhe.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity.9
                @Override // com.bytedance.sdk.openadsdk.core.jhe.oq
                public void kq(int i2, String str) {
                    TTRewardVideoActivity.this.kq(false, 0, "", i2, str, i);
                }

                @Override // com.bytedance.sdk.openadsdk.core.jhe.oq
                public void kq(com.bytedance.sdk.openadsdk.core.uml.oq oqVar) {
                    boolean z2 = oqVar.oq;
                    TTRewardVideoActivity.this.kq(oqVar.oq, oqVar.bob.kq(), oqVar.bob.oq(), 0, "", i);
                }
            });
        }
    }

    public void bob(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        boolean z2 = false;
        if (kqVar != null) {
            if (kqVar.oq.rhg() >= 0 && this.oq.oq.of() >= 0) {
                z2 = true;
            }
            if (z2) {
                j2 = this.oq.oq.of();
            }
        }
        long j3 = j + (((long) this.oq.rz) * 1000);
        if (z2) {
            oq(j3, j2);
            return;
        }
        if (this.ha == -1) {
            this.ha = sns.fou().ebt(String.valueOf(this.oq.rhi)).rhi;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            yyl();
        } else if ((j3 * 100) / j2 >= this.ha) {
            yyl();
        }
    }
}
