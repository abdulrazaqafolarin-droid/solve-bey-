package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.mxq;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.fou.csi.oq.nze;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.kq.bob.oq wcx;
    private boolean gm;
    private com.bytedance.sdk.openadsdk.kq.bob.oq sns;

    private void fou(int i) {
        this.oq.ktb.kq(null, String.format(uml.kq(sns.kq(), "tt_skip_ad_time_text"), Integer.valueOf(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yyl() {
        toString();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdVideoBarClick");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.sns;
        if (oqVar != null) {
            oqVar.onAdClicked();
        }
    }

    public void bob(int i) {
        int iFxn = this.oq.oq.fxn();
        if (!sns.fou().rhi(String.valueOf(this.oq.rhi)) || (!com.bytedance.sdk.openadsdk.core.model.uml.csi(this.oq.oq) && !this.oq.bob)) {
            if (i >= iFxn) {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
                if (!kqVar.ea) {
                    kqVar.kq(true);
                }
                wki();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
        if (!kqVar2.ea) {
            kqVar2.kq(true);
        }
        if (i > iFxn) {
            wki();
        } else {
            fou(iFxn - i);
            this.oq.ktb.csi(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public mxq dgq() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fax() {
        com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
        super.fax();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (bobVarKq = kqVar.nb.kq()) == null) {
            return;
        }
        bobVarKq.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.csi() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.csi
            public void kq() {
                TTFullScreenVideoActivity.this.yyl();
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
        wcx = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        if (this.oq != null) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoForceBreak", this.oq.oq);
        }
        try {
            rjo();
        } catch (Exception unused) {
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean nb() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || com.bytedance.sdk.openadsdk.core.model.uml.csi(kqVar.oq)) {
            return;
        }
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = this.oq.oq.job();
        if (oqVarJob == null) {
            com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVar = new com.bykv.vk.openvk.kq.kq.kq.bob.oq();
            oqVar.kq(10.0d);
            this.oq.oq.kq(oqVar);
        } else if (oqVarJob.rhi() <= 0.0d) {
            oqVarJob.kq(10.0d);
        }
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
        this.sns = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!this.wki) {
            wcx = this.sns;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || !oq(kqVar.oq) || kq(this.oq.oq)) {
            return;
        }
        if (this.gm) {
            this.gm = false;
            finish();
        } else if (this.oq.fgm.ibd()) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean ou() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void qip() {
        yyl();
        this.oq.oq.fc();
        this.oq.oq.bob(true);
        if (com.bytedance.sdk.openadsdk.core.model.uml.csi(this.oq.oq)) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
            com.bytedance.sdk.openadsdk.core.model.uml umlVar = kqVar.oq;
            com.bytedance.sdk.openadsdk.fou.bob.oq(umlVar, kqVar.csi, umlVar.lkh());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void uml() {
        final View viewNn = this.oq.xn.nn();
        if (viewNn != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTFullScreenVideoActivity.this.oq.fgm.fax() && TTFullScreenVideoActivity.this.oq.dgq.get()) {
                        boolean zWki = TTFullScreenVideoActivity.this.oq.zfx.wki();
                        TTFullScreenVideoActivity.this.oq.fgm.rhi(zWki);
                        TTFullScreenVideoActivity.this.oq.xn.rhi(8);
                        View view2 = viewNn;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
                            ((com.bytedance.sdk.openadsdk.core.rhi.fou) view2).setImageResource(uml.fou(TTFullScreenVideoActivity.this.oq.bss, "tt_close_btn"));
                        }
                        TTFullScreenVideoActivity.this.oq.wee.sendEmptyMessageDelayed(600, 5000L);
                        if (!com.bytedance.sdk.openadsdk.core.model.uml.bob(TTFullScreenVideoActivity.this.oq.oq)) {
                            return;
                        }
                        if (com.bytedance.sdk.openadsdk.core.model.uml.bob(TTFullScreenVideoActivity.this.oq.oq) && zWki) {
                            return;
                        }
                    }
                    TTFullScreenVideoActivity.this.oq.fgm.mq();
                    TTFullScreenVideoActivity.this.oq.zfx.ubx();
                    TTFullScreenVideoActivity.this.oq.ebt.rhi();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewNn.setOnClickListener(onClickListener);
            viewNn.setTag(viewNn.getId(), onClickListener);
        }
        this.oq.ktb.kq(new com.bytedance.sdk.openadsdk.component.reward.top.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.4
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void bob(View view) {
                View view2 = viewNn;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view) {
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                com.bytedance.sdk.openadsdk.component.reward.view.bob bobVarKq;
                if (ha.rhi(TTFullScreenVideoActivity.this.oq.oq) || (ha.csi(TTFullScreenVideoActivity.this.oq.oq) && TTFullScreenVideoActivity.this.oq.uml.fou(com.bytedance.sdk.openadsdk.component.reward.kq.syt.oq))) {
                    if (ha.syt(TTFullScreenVideoActivity.this.oq.oq)) {
                        TTFullScreenVideoActivity.this.oq.uml.dgq();
                        return;
                    }
                    View view2 = viewNn;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (fax.kq(TTFullScreenVideoActivity.this.oq.oq) && !TTFullScreenVideoActivity.this.oq.wki.get()) {
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                nze.kq kqVar = new nze.kq();
                kqVar.oq(TTFullScreenVideoActivity.this.oq.mq.vvw());
                kqVar.fou(TTFullScreenVideoActivity.this.oq.mq.ou());
                kqVar.bob(TTFullScreenVideoActivity.this.oq.mq.mxq());
                kqVar.bob(3);
                kqVar.fou(TTFullScreenVideoActivity.this.oq.mq.nb());
                kqVar.kq(TTFullScreenVideoActivity.this.oq.mq.oq());
                com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(TTFullScreenVideoActivity.this.oq.mq.syt(), kqVar, TTFullScreenVideoActivity.this.oq.mq.csi());
                ibd.bob(TTFullScreenVideoActivity.this.oq.rhi);
                TTFullScreenVideoActivity.this.oq.mq.kq("skip", false);
                TTFullScreenVideoActivity.this.oq.ktb.fou(false);
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = TTFullScreenVideoActivity.this.oq;
                if (!kqVar2.bob || (fax.bob(kqVar2.oq) && (bobVarKq = TTFullScreenVideoActivity.this.oq.nb.kq()) != null && bobVarKq.fou == 0)) {
                    TTFullScreenVideoActivity.this.finish();
                } else {
                    TTFullScreenVideoActivity.this.kq(true, 4);
                }
                com.bytedance.sdk.openadsdk.core.model.uml umlVar = TTFullScreenVideoActivity.this.oq.oq;
                if (umlVar != null && (fouVarOvs = umlVar.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
                    fouVarKq.rhi(TTFullScreenVideoActivity.this.oq.mq.vvw());
                    fouVarKq.csi(TTFullScreenVideoActivity.this.oq.mq.vvw());
                }
                com.bytedance.sdk.openadsdk.ou.oq.csi.kq(TTFullScreenVideoActivity.this.oq.oq, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void oq(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                tTFullScreenVideoActivity.oq.rs.kq(tTFullScreenVideoActivity.bob);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void fou(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.oq
            public void kq(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
                com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = TTFullScreenVideoActivity.this.oq;
                boolean z2 = !kqVar.syw;
                kqVar.syw = z2;
                kqVar.mq.kq(z2, str);
                if (!ha.mxq(TTFullScreenVideoActivity.this.oq.oq) || TTFullScreenVideoActivity.this.oq.dgq.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = TTFullScreenVideoActivity.this.oq;
                    kqVar2.fgm.csi(kqVar2.syw);
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = TTFullScreenVideoActivity.this.oq;
                    kqVar3.uml.oq(kqVar3.syw);
                    com.bytedance.sdk.openadsdk.core.model.uml umlVar = TTFullScreenVideoActivity.this.oq.oq;
                    if (umlVar == null || (fouVarOvs = umlVar.ovs()) == null || (fouVarKq = fouVarOvs.kq()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar4 = TTFullScreenVideoActivity.this.oq;
                    if (kqVar4.syw) {
                        fouVarKq.syt(kqVar4.mq.vvw());
                    } else {
                        fouVarKq.dgq(kqVar4.mq.vvw());
                    }
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void wcx() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdShow");
        } else {
            com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.sns;
            if (oqVar != null) {
                oqVar.kq();
            } else {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
                nn.kq(kqVar != null ? kqVar.oq : null, "show", 0);
            }
        }
        if (ebt()) {
            this.oq.nb.wki();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void wki() {
        if (com.bytedance.sdk.openadsdk.core.model.uml.csi(this.oq.oq)) {
            this.oq.ktb.kq(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
            if (kqVar.bob) {
                this.oq.ktb.kq(null, TTAdDislikeToast.getSkipText());
            } else {
                kqVar.ktb.kq(null, "X");
            }
        }
        this.oq.ktb.csi(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void xn() {
        if (this.oq.oq.tqu() != 100.0f) {
            this.gm = true;
        }
        yyl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(boolean z2) {
    }

    private void kq(final String str) {
        nz.bob(new com.bytedance.sdk.component.syt.syt("FullScreen_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTFullScreenVideoActivity.this.kq(1).executeFullVideoCallback(TTFullScreenVideoActivity.this.oq.wbn, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.fax.bob("TTAD.FSVA", "fullscreen_interstitial_ad", "executeFullVideoCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    private boolean oq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        if (umlVar == null) {
            return false;
        }
        return sns.fou().fax(String.valueOf(this.oq.rhi));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void fou() {
        toString();
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdClose");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVar = this.sns;
        if (oqVar != null) {
            oqVar.oq();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
            nn.kq(kqVar != null ? kqVar.oq : null, "close", 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(@NonNull Intent intent) {
        super.kq(intent);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(Bundle bundle) {
        if (this.wki) {
            super.kq(bundle);
            this.sns = (com.bytedance.sdk.openadsdk.kq.bob.oq) rs.kq().kq(this.nn, com.bytedance.sdk.openadsdk.kq.bob.oq.class);
            return;
        }
        if (!com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            this.sns = rs.kq().bob();
        }
        if (this.sns != null || bundle == null) {
            return;
        }
        this.sns = wcx;
        wcx = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void kq(long j, long j2) {
        bob((int) (j / 1000));
        int i = this.rhi;
        if (i >= 0) {
            this.oq.ktb.kq(String.valueOf(i), null);
        }
    }

    private boolean kq(com.bytedance.sdk.openadsdk.core.model.uml umlVar) {
        return umlVar == null || umlVar.tqu() == 100.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nz() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public void rhi() {
    }
}
