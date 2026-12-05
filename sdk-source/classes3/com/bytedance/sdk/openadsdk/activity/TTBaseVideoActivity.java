package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.common.suf;
import com.bytedance.sdk.openadsdk.component.reward.kq.nze;
import com.bytedance.sdk.openadsdk.component.reward.kq.ubx;
import com.bytedance.sdk.openadsdk.component.reward.mxq;
import com.bytedance.sdk.openadsdk.component.reward.sns;
import com.bytedance.sdk.openadsdk.core.model.fgm;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.yyl;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ibd;
import com.bytedance.sdk.openadsdk.utils.zfx;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements rs.kq, com.bytedance.sdk.openadsdk.core.wki.fou.oq {

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.oq.oq bob;
    protected IListenerManager csi;
    private final ubx.oq fax;
    final rs fou;
    private int gm;
    public final String kq;
    private int mq;
    protected boolean mxq;
    protected long nze;
    com.bytedance.sdk.openadsdk.component.reward.kq.kq oq;
    int rhi;
    boolean rjo;
    private final AtomicBoolean sns;
    protected boolean suf;
    protected zfx syt;
    int ubx;
    protected boolean vvw;
    private boolean wcx;
    protected boolean wki;

    public static class kq implements Runnable {
        boolean kq;
        AdSlot oq;

        public kq(boolean z2, AdSlot adSlot) {
            this.kq = z2;
            this.oq = adSlot;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.kq) {
                if (com.bytedance.sdk.openadsdk.utils.oq.oq()) {
                    sns.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.oq);
                    return;
                } else {
                    mxq.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.oq);
                    return;
                }
            }
            if (com.bytedance.sdk.openadsdk.utils.oq.oq()) {
                com.bytedance.sdk.openadsdk.component.reward.rjo.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.oq);
            } else {
                com.bytedance.sdk.openadsdk.component.reward.rhi.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.oq);
            }
        }
    }

    public TTBaseVideoActivity() {
        this.kq = nb() ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.sns = new AtomicBoolean(false);
        this.fou = new rs(Looper.getMainLooper(), this);
        this.wcx = false;
        this.gm = 0;
        this.ubx = 1;
        this.fax = new ubx.oq();
        this.vvw = false;
        this.mq = -1;
    }

    private boolean bss() {
        if ((this instanceof TTFullScreenExpressVideoActivity) || (this instanceof TTRewardExpressVideoActivity)) {
            return this.oq.dgq.get();
        }
        return true;
    }

    private void wol() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
        if (this.oq == null || (oqVar = this.bob) == null) {
            super.onBackPressed();
        } else {
            oqVar.fax();
        }
    }

    private void yyl() {
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        this.bob.nb();
        this.rhi = (int) this.oq.mq.nz();
        if (this.mxq) {
            com.bytedance.sdk.openadsdk.common.kq.oq(new suf.kq(this.oq, "TTAD.BVA", new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.1
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity.this.finish();
                }
            }, new com.bytedance.sdk.openadsdk.common.kq.oq() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.2
                @Override // com.bytedance.sdk.openadsdk.common.kq.oq
                public void kq(boolean z2, int i) {
                    TTBaseVideoActivity.this.kq(z2, i);
                }

                @Override // com.bytedance.sdk.openadsdk.common.kq.oq
                public void kq() {
                    TTBaseVideoActivity.this.finish();
                }
            }).kq(syt()).kq(dgq()).kq());
        } else {
            uml();
        }
        suf();
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs = this.oq.oq.ovs();
        if (fouVarOvs == null || (fouVarKq = fouVarOvs.kq()) == null) {
            return;
        }
        fouVarKq.kq(0L);
    }

    public void bob() {
        setContentView(this.oq.nz);
        this.oq.nz.kq(this.bob);
        this.bob.kq(this, this.fou);
        this.bob.nn();
    }

    public abstract com.bytedance.sdk.openadsdk.common.mxq dgq();

    public boolean ebt() {
        return false;
    }

    public abstract FrameLayout fgm();

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.oq == null) {
            return;
        }
        if (ibd.csi()) {
            bss.oq((Activity) this);
        }
        if (!ha.csi(this.oq.oq) || this.oq.uml.fou(com.bytedance.sdk.openadsdk.component.reward.kq.syt.oq)) {
            return;
        }
        ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
    }

    public abstract void fou();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void fou(boolean z2) {
    }

    public void gm() {
        if (ebt() && !this.wcx) {
            this.wcx = true;
            getWindow().getDecorView().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.3
                @Override // java.lang.Runnable
                public void run() {
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = tTBaseVideoActivity.oq;
                    kqVar.ibd.kq(kqVar.ou.kq(tTBaseVideoActivity.ubx));
                    TTBaseVideoActivity.this.fax();
                }
            });
        }
    }

    public void ibd() {
        uml umlVar;
        fgm fgmVarYgi;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (umlVar = kqVar.oq) == null || (fgmVarYgi = umlVar.ygi()) == null) {
            return;
        }
        if (fgmVarYgi.oq() == 1 || fgmVarYgi.oq() == 2) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
            zfx zfxVar = new zfx(kqVar2, kqVar2.oq);
            this.syt = zfxVar;
            nze nzeVar = this.oq.mq;
            if (nzeVar != null) {
                nzeVar.kq(zfxVar);
            }
        }
    }

    public void jhe() {
        this.fou.removeMessages(400);
    }

    public abstract void kq(long j, long j2);

    public void kq(@NonNull Intent intent) {
    }

    public void ktb() {
        if (!this.oq.oq.jq()) {
            if (!uml.csi(this.oq.oq)) {
                this.oq.mq.kq("skip", true);
            }
            finish();
        } else if (!this.oq.oq.rhi()) {
            this.oq.ktb.bob();
        } else if (this.oq.nb.ubx() == 1) {
            this.oq.ktb.bob();
        }
    }

    public void mq() {
        Message message = new Message();
        message.what = 400;
        if (nb()) {
            oq(10000);
        }
        this.fou.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public View mxq() {
        return this.oq.mq.wol();
    }

    public abstract boolean nb();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public final void nn() {
        uml umlVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (umlVar = kqVar.oq) == null || umlVar.bss()) {
            return;
        }
        toString();
        this.oq.oq.rjo(true);
        wcx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nze() {
        this.oq.mq.yyl();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null) {
            return;
        }
        kqVar.ou.kq();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        wol();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        boolean z2;
        super.onCreate(bundle);
        if (bundle != null) {
            z2 = bundle.getBoolean("enable_new_arch", false);
        } else {
            z2 = getIntent() != null && getIntent().getBooleanExtra("enable_new_arch", false);
        }
        this.wki = z2;
        this.nze = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.core.sns.oq(getApplicationContext());
        if (!com.bytedance.sdk.openadsdk.core.suf.csi()) {
            finish();
            return;
        }
        uml umlVarKq = com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(getIntent(), bundle, this);
        if (umlVarKq == null) {
            finish();
            return;
        }
        this.mxq = com.bytedance.sdk.openadsdk.jhe.kq.nn();
        com.bytedance.sdk.openadsdk.utils.oq.kq(umlVarKq);
        this.suf = com.bytedance.sdk.openadsdk.jhe.kq.kq("adapt_decor_size", 0) == 1;
        umlVarKq.nz(String.valueOf(hashCode()));
        this.ubx = umlVarKq.nvp();
        kq(umlVarKq, bundle);
        if (bundle != null) {
            nn.kq(umlVarKq, "activity_recreate", umlVarKq.csi(), "activity_recreate", null);
        }
        try {
            bob();
            yyl();
        } catch (Throwable th) {
            fax.kq("TTAD.BVA", "onCreate: ", th);
            nn.kq(umlVarKq, "show_ad_fail", this.kq, "init_view_crash");
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        uml umlVar;
        super.onDestroy();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || this.bob == null) {
            return;
        }
        if (kqVar.qip > 0 && (umlVar = kqVar.oq) != null && umlVar.syw()) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.oq.qip);
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
            com.bytedance.sdk.openadsdk.fou.bob.kq(strValueOf, kqVar2.oq, this.kq, kqVar2.mq.csi());
            this.oq.qip = 0L;
        }
        this.oq.rs.oq();
        this.fou.removeCallbacksAndMessages(null);
        this.bob.gm();
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.oq.oq);
        com.bytedance.sdk.openadsdk.ou.kq.bob.oq(this.oq.oq);
        AdSlot adSlotClh = this.oq.oq.clh();
        if (!this.oq.mq.zfx() && adSlotClh != null && TextUtils.isEmpty(adSlotClh.getBidAdm()) && !this.oq.oq.fhf()) {
            com.bytedance.sdk.openadsdk.core.suf.oq().post(new kq(nb(), adSlotClh));
        }
        com.bytedance.sdk.openadsdk.utils.nze.kq();
        zfx zfxVar = this.syt;
        if (zfxVar != null) {
            zfxVar.csi();
            this.syt = null;
        }
        this.fax.kq(this);
        yyl.kq().kq(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.sns();
    }

    @Override // android.app.Activity
    public void onRestart() {
        uml umlVar;
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (umlVar = kqVar.oq) == null) {
            return;
        }
        if (this.dgq && !umlVar.qa() && !TextUtils.isEmpty(uml.kq(this, umlVar))) {
            finish();
        }
        if (umlVar.qa()) {
            umlVar.wki(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar;
        super.onResume();
        toString();
        if (this.oq == null || (oqVar = this.bob) == null) {
            return;
        }
        oqVar.nze();
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        kqVar.ls = true;
        this.fax.kq(this, kqVar.oxe, kqVar.ye, this.suf);
        if (bss()) {
            com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
            kqVar2.ktb.kq(kqVar2.oq.bnx());
        }
        this.oq.xn.nze();
        this.oq.fgm.sns();
        this.oq.uml.csi();
        if (this.bob.oq()) {
            this.oq.mq.kq(this.bob);
            this.oq.mq.kq(false, this, this.gm != 0);
        }
        this.gm++;
        gm();
        com.bytedance.sdk.openadsdk.component.reward.view.dgq dgqVar = this.oq.nb;
        if (dgqVar != null) {
            dgqVar.rjo();
        }
        this.oq.ou.kq(this.fou);
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.oq == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        if (!TextUtils.isEmpty(this.nn)) {
            bundle.putString("single_process_listener_key", this.nn);
        }
        bundle.putBoolean("enable_new_arch", this.wki);
        uml umlVar = this.oq.oq;
        int iKq = umlVar != null ? com.bytedance.sdk.openadsdk.core.rs.kq().kq(umlVar) : -1;
        this.mq = iKq;
        com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(this.oq, bundle, iKq);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        toString();
        if (this.mq >= 0) {
            com.bytedance.sdk.openadsdk.core.rs.kq().bob(this.mq);
            this.mq = -1;
        }
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null) {
            return;
        }
        kqVar.fgm.ebt();
        com.bytedance.sdk.openadsdk.utils.fou.kq(this, this.oq.oq);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        toString();
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.wcx();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.kq.nn nnVar;
        super.onWindowFocusChanged(z2);
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        if (kqVar == null || (nnVar = kqVar.ebt) == null) {
            return;
        }
        nnVar.oq(z2);
        this.oq.ebt.bob(z2);
    }

    public void oq(boolean z2, boolean z3) {
    }

    public abstract boolean ou();

    public abstract void rhi();

    public void rjo() {
        if (com.bytedance.sdk.openadsdk.jhe.kq.syt() && isChangingConfigurations()) {
            fax.kq("BVA", "callback close is invoke by config change.");
            return;
        }
        if (this.rjo) {
            fax.kq("BVA", "invoke callback onAdClose has already been called ");
            return;
        }
        this.rjo = true;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = this.oq;
        uml umlVar = kqVar != null ? kqVar.oq : null;
        if (umlVar != null && !umlVar.syw()) {
            long jDgq = umlVar.dgq();
            if (jDgq > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jDgq;
                if (jElapsedRealtime > 0) {
                    umlVar.oq(jElapsedRealtime);
                }
            }
            this.oq.kq(BackupConstant.CLOSE_NOT_SHOW_CODE, BackupConstant.CLOSE_NOT_SHOW_CODE_MSG, BackupConstant.SCENE_CLOSED_WITHOUT_SHOW);
            this.oq.ebt.kq();
        }
        rhi();
        fou();
    }

    public void suf() {
        if (ha.bob(this.oq.oq)) {
            kq(false, com.bytedance.sdk.openadsdk.fou.oq.C0093oq.bob);
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar != null) {
            oqVar.kq(this.oq.xn.rhi());
            this.bob.uml();
        }
    }

    public boolean syt() {
        return !nb();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ubx() {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.ubx();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ui() {
        this.oq.ebt.kq();
    }

    public abstract void uml();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void vvw() {
        ubx();
    }

    public abstract void wcx();

    public Map<String, Object> wf() {
        return null;
    }

    public abstract void wki();

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public List<uml> xp() {
        return this.oq.oq.pcz();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void zfx() {
        this.vvw = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        wol();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    private void kq(uml umlVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar = new com.bytedance.sdk.openadsdk.component.reward.kq.kq(this, this.fou, umlVar, this, 0, this.suf);
        this.oq = kqVar;
        com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(kqVar, getIntent(), bundle);
        Intent intent = getIntent();
        if (intent != null) {
            kq(intent);
            umlVar.kq(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.oq.ea) {
            wki();
        }
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVarKq = com.bytedance.sdk.openadsdk.component.reward.oq.rhi.kq(this.oq);
        this.bob = oqVarKq;
        com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = this.oq;
        kqVar2.xk = oqVarKq;
        com.bytedance.sdk.openadsdk.utils.nze.kq(kqVar2);
        Objects.toString(this.bob);
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(Bundle bundle) {
        if (!this.wki || com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            return;
        }
        if (bundle != null) {
            this.nn = bundle.getString("single_process_listener_key");
        } else if (getIntent() != null) {
            this.nn = getIntent().getStringExtra("single_process_listener_key");
        } else {
            this.nn = "";
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void csi() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ea() {
    }

    public void fax() {
    }

    public void ha() {
    }

    public void rs() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
    }

    public void kq(boolean z2, int i) {
        kq(z2, false, i);
    }

    public void kq(boolean z2, boolean z3, int i) {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.kq(z2, z3, false, i);
    }

    public void kq(boolean z2, boolean z3) {
        if (!this.wki || TextUtils.isEmpty(this.nn)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.rs.kq().kq(this.nn, z2, z3);
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar = this.bob;
        if (oqVar == null) {
            return;
        }
        oqVar.kq(message);
    }

    public IListenerManager kq(int i) {
        if (this.csi == null) {
            this.csi = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq().kq(i));
        }
        return this.csi;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public boolean kq(long j, boolean z2) {
        com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar;
        com.bytedance.sdk.openadsdk.core.model.fax faxVar;
        if (this.oq == null) {
            return false;
        }
        this.sns.set(false);
        com.bytedance.sdk.openadsdk.fou.rjo rjoVarSyt = this.oq.syt();
        FrameLayout frameLayoutFgm = fgm();
        if (frameLayoutFgm == null) {
            return false;
        }
        this.oq.mq.kq(frameLayoutFgm, rjoVarSyt);
        Map<String, Object> mapWf = wf();
        com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = new com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity.4
            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq(long j2, int i) {
                com.bytedance.sdk.openadsdk.utils.suf sufVar;
                com.bytedance.sdk.openadsdk.utils.suf sufVar2;
                TTBaseVideoActivity.this.sns.get();
                if (TTBaseVideoActivity.this.sns.getAndSet(true)) {
                    return;
                }
                TTBaseVideoActivity.this.sns.set(true);
                TTBaseVideoActivity.this.fou.removeMessages(300);
                TTBaseVideoActivity.this.jhe();
                TTBaseVideoActivity.this.rs();
                TTBaseVideoActivity.this.oq.mq.kq(j2, j2);
                if (TTBaseVideoActivity.this.ebt()) {
                    TTBaseVideoActivity.this.oq.nb.oq(true);
                } else {
                    TTBaseVideoActivity.this.oq.mxq.set(true);
                }
                TTBaseVideoActivity.this.ha();
                if (TTBaseVideoActivity.this.oq.oq.ui() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = TTBaseVideoActivity.this.oq;
                    if (kqVar2.bob) {
                        kqVar2.jhe.bob().kq(TTBaseVideoActivity.this.oq.oq);
                        com.bytedance.sdk.openadsdk.utils.nze.oq();
                    }
                }
                if (!TTBaseVideoActivity.this.ebt() && TTBaseVideoActivity.this.oq.oq.esp()) {
                    TTBaseVideoActivity.this.oq.oq.pfu(1);
                    TTBaseVideoActivity.this.oq.xn.sns();
                }
                if (TTBaseVideoActivity.this.oq.oq.ui() == 21 && !TTBaseVideoActivity.this.oq.oq.gm()) {
                    TTBaseVideoActivity.this.oq.oq.fou(true);
                    TTBaseVideoActivity.this.oq.xn.sns();
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.vvw && tTBaseVideoActivity.oq.nb.vvw()) {
                    return;
                }
                if (!TTBaseVideoActivity.this.ebt()) {
                    if (com.bytedance.sdk.openadsdk.core.model.fax.fou(TTBaseVideoActivity.this.oq.oq) || com.bytedance.sdk.openadsdk.core.model.fax.oq(TTBaseVideoActivity.this.oq.oq) || com.bytedance.sdk.openadsdk.core.model.fax.rjo(TTBaseVideoActivity.this.oq.oq)) {
                        TTBaseVideoActivity.this.kq(false, 5);
                        if (!com.bytedance.sdk.openadsdk.core.model.fax.oq(TTBaseVideoActivity.this.oq.oq) || (sufVar2 = TTBaseVideoActivity.this.oq.uaj) == null) {
                            return;
                        }
                        sufVar2.kq(0L);
                        return;
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.fax.kq(TTBaseVideoActivity.this.oq.oq) && !TTBaseVideoActivity.this.oq.wki.get()) {
                        TTBaseVideoActivity.this.oq.kq(true);
                        TTBaseVideoActivity.this.oq.ktb.csi(true);
                        return;
                    }
                }
                TTBaseVideoActivity tTBaseVideoActivity2 = TTBaseVideoActivity.this;
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar3 = tTBaseVideoActivity2.oq;
                if (!kqVar3.bob) {
                    tTBaseVideoActivity2.ktb();
                    return;
                }
                if (kqVar3.oq.jq()) {
                    if (!TTBaseVideoActivity.this.ebt()) {
                        TTBaseVideoActivity.this.oq.ktb.bob();
                        return;
                    } else {
                        if (TTBaseVideoActivity.this.oq.nb.ubx() == 1) {
                            TTBaseVideoActivity.this.oq.ktb.bob();
                            return;
                        }
                        return;
                    }
                }
                TTBaseVideoActivity.this.kq(false, 5);
                if (!TTBaseVideoActivity.this.ebt() && com.bytedance.sdk.openadsdk.core.model.fax.oq(TTBaseVideoActivity.this.oq.oq) && (sufVar = TTBaseVideoActivity.this.oq.uaj) != null) {
                    sufVar.kq(0L);
                }
                if (uml.csi(TTBaseVideoActivity.this.oq.oq)) {
                    return;
                }
                TTBaseVideoActivity.this.oq.mq.kq("skip", true);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void oq(long j2, int i) {
                com.bytedance.sdk.openadsdk.core.model.fax faxVar2;
                TTBaseVideoActivity.this.fou.removeMessages(300);
                com.bytedance.sdk.openadsdk.component.reward.view.ubx ubxVar2 = TTBaseVideoActivity.this.oq.xn;
                if (ubxVar2 != null && (faxVar2 = ubxVar2.nze) != null) {
                    faxVar2.nn();
                }
                if (TTBaseVideoActivity.this.oq.mq.rhi()) {
                    TTBaseVideoActivity.this.mq();
                    return;
                }
                TTBaseVideoActivity.this.oq.mq.gm();
                TTBaseVideoActivity.this.rs();
                if (TTBaseVideoActivity.this.oq.oq.rhi()) {
                    TTBaseVideoActivity.this.oq.nb.kq(true);
                }
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (!tTBaseVideoActivity.oq.bob) {
                    tTBaseVideoActivity.finish();
                    return;
                }
                tTBaseVideoActivity.kq(false, true, 3);
                nze nzeVar = TTBaseVideoActivity.this.oq.mq;
                nzeVar.kq(1 ^ (nzeVar.xn() ? 1 : 0), 2);
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq() {
                TTBaseVideoActivity.this.fou.removeMessages(300);
                TTBaseVideoActivity.this.jhe();
                TTBaseVideoActivity.this.rs();
                TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                if (tTBaseVideoActivity.oq.bob) {
                    tTBaseVideoActivity.kq(false, true, 6);
                } else {
                    tTBaseVideoActivity.finish();
                }
                nze nzeVar = TTBaseVideoActivity.this.oq.mq;
                nzeVar.kq(!nzeVar.xn() ? 1 : 0, 1 ^ (TTBaseVideoActivity.this.oq.mq.xn() ? 1 : 0));
                TTBaseVideoActivity.this.oq.mq.gm();
            }

            @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
            public void kq(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar2 = TTBaseVideoActivity.this.oq;
                if (!kqVar2.ls && kqVar2.mq.rhi()) {
                    TTBaseVideoActivity.this.oq.mq.mq();
                }
                if (TTBaseVideoActivity.this.oq.dgq.get()) {
                    return;
                }
                TTBaseVideoActivity.this.fou.removeMessages(300);
                if (j2 != TTBaseVideoActivity.this.oq.mq.wki()) {
                    TTBaseVideoActivity.this.jhe();
                }
                if (!TTBaseVideoActivity.this.ebt() || TTBaseVideoActivity.this.oq.mq.rhi()) {
                    TTBaseVideoActivity.this.oq.mq.kq(j2, j3);
                    TTBaseVideoActivity tTBaseVideoActivity = TTBaseVideoActivity.this;
                    long j4 = j2 / 1000;
                    tTBaseVideoActivity.rhi = (int) (tTBaseVideoActivity.oq.mq.nz() - j4);
                    int i = (int) j4;
                    if ((TTBaseVideoActivity.this.oq.sns.get() || TTBaseVideoActivity.this.oq.nn.get()) && TTBaseVideoActivity.this.oq.mq.rhi()) {
                        TTBaseVideoActivity.this.oq.mq.mq();
                    }
                    if (TTBaseVideoActivity.this.nb()) {
                        TTBaseVideoActivity.this.oq.xn.csi(i);
                    }
                    if (TTBaseVideoActivity.this.ou()) {
                        if (TTBaseVideoActivity.this.oq.mq.fou()) {
                            zfx zfxVar = TTBaseVideoActivity.this.syt;
                            if (zfxVar != null) {
                                zfxVar.kq(j2);
                                return;
                            }
                            return;
                        }
                        zfx zfxVar2 = TTBaseVideoActivity.this.syt;
                        if (zfxVar2 == null || !zfxVar2.kq()) {
                            TTBaseVideoActivity.this.kq(j2, j3);
                            return;
                        }
                        return;
                    }
                    TTBaseVideoActivity.this.kq(j2, j3);
                }
            }
        };
        this.oq.mq.kq(kqVar);
        if (!this.oq.oq.rhi() && (ubxVar = this.oq.xn) != null && (faxVar = ubxVar.nze) != null) {
            faxVar.kq(kqVar);
        }
        boolean zKq = this.oq.mq.kq(j, z2, mapWf, this.bob);
        oq(zKq, z2);
        return zKq;
    }
}
