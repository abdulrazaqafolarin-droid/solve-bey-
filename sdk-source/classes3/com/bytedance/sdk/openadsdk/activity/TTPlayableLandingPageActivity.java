package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.wf;
import com.bytedance.sdk.openadsdk.core.widget.nn;
import com.bytedance.sdk.openadsdk.core.wol;
import com.bytedance.sdk.openadsdk.fou.wki;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ubx;
import com.facebook.share.internal.ShareConstants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTPlayableLandingPageActivity extends TTBaseLandingPageActivity implements rs.kq, com.bytedance.sdk.openadsdk.core.bob.fou, com.bytedance.sdk.openadsdk.core.wki.fou.oq {
    private static final com.bytedance.sdk.openadsdk.mq.rjo.kq tvh = new com.bytedance.sdk.openadsdk.mq.rjo.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.1
    };
    private com.bytedance.sdk.openadsdk.fou.fou.csi bss;
    private wf fax;
    private wf gm;
    private com.bytedance.sdk.openadsdk.fax.kq.kq.bob ha;
    private boolean ibd;
    private String jhe;
    ha kq;
    private com.bytedance.sdk.openadsdk.mq.kq.kq ls;
    private int mq;
    private nn mxq;
    private com.bytedance.sdk.openadsdk.mq.syt nz;
    private Context nze;
    TTAdDislikeToast oq;
    private uml ou;
    private com.bytedance.sdk.component.dgq.rhi rhi;
    private boolean rs;
    private String sns;
    private com.bytedance.sdk.openadsdk.core.rhi.fou suf;
    private boolean syw;
    private String uml;
    private com.bytedance.sdk.openadsdk.core.rhi.fou vvw;
    private String wcx;
    private wki wee;
    private com.bytedance.sdk.openadsdk.core.rhi.fou wki;
    private ILoader yyl;
    private String zfx;
    private boolean rjo = true;
    private boolean syt = false;
    private boolean ubx = true;
    final AtomicBoolean bob = new AtomicBoolean(false);
    private final String nb = "embeded_ad";
    private final rs ebt = new rs(Looper.getMainLooper(), this);
    private final AtomicBoolean fgm = new AtomicBoolean(false);
    private final AtomicInteger ktb = new AtomicInteger(0);
    private final AtomicInteger wf = new AtomicInteger(0);
    private final AtomicInteger xn = new AtomicInteger(0);
    private boolean wol = false;
    int fou = -1;
    protected com.bytedance.sdk.openadsdk.wki.csi csi = new com.bytedance.sdk.openadsdk.wki.csi() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.8
        @Override // com.bytedance.sdk.openadsdk.wki.csi
        public void kq() {
            if (!TTPlayableLandingPageActivity.this.isFinishing() && com.bytedance.sdk.openadsdk.core.model.ha.wki(TTPlayableLandingPageActivity.this.ou) && com.bytedance.sdk.openadsdk.core.model.ha.suf(TTPlayableLandingPageActivity.this.ou)) {
                TTPlayableLandingPageActivity.this.ebt.removeMessages(2);
                TTPlayableLandingPageActivity.this.ebt.sendMessage(TTPlayableLandingPageActivity.this.kq(1, 0));
            }
        }
    };
    private int wbn = 1;

    private void dgq() {
        int i = sns.fou().ebt(String.valueOf(this.ou.tt())).sns;
        if (i >= 0) {
            this.ebt.sendEmptyMessageDelayed(1, ((long) i) * 1000);
        } else {
            bss.kq((View) this.vvw, 0);
        }
    }

    private void fax() {
        com.bytedance.sdk.openadsdk.core.bob.kq kqVar = new com.bytedance.sdk.openadsdk.core.bob.kq(this, this.ou, "embeded_ad", this.mq) { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.bob.kq, com.bytedance.sdk.openadsdk.core.bob.oq, com.bytedance.sdk.openadsdk.core.bob.bob
            public void kq(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.bob.bob.kq> sparseArray, boolean z2) {
                uml umlVar = ((com.bytedance.sdk.openadsdk.core.bob.oq) this).rhi;
                if (umlVar == null || umlVar.wj() != 1 || z2) {
                    super.kq(view, f, f2, f3, f4, sparseArray, z2);
                    TTPlayableLandingPageActivity.this.mq();
                    TTPlayableLandingPageActivity.this.ibd = true;
                    TTPlayableLandingPageActivity.this.rs = true;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("playable_url", TTPlayableLandingPageActivity.this.jhe);
                    } catch (JSONException e) {
                        fax.kq("TTPWPActivity", "onClick JSON ERROR", e);
                    }
                    com.bytedance.sdk.openadsdk.fou.bob.oq(TTPlayableLandingPageActivity.this.ou, ((com.bytedance.sdk.openadsdk.core.bob.oq) this).rjo, "click_playable_download_button_loading", jSONObject);
                }
            }
        };
        kqVar.kq(this.ha);
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar2 = this.ls;
        if (kqVar2 != null) {
            kqVar2.kq(kqVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gm() {
        TTAdDislikeToast tTAdDislikeToast = this.oq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mq() {
        com.bytedance.sdk.openadsdk.core.rs.kq().oq(this.ou);
    }

    private void suf() {
        super.onBackPressed();
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.bss;
        if (csiVar != null) {
            csiVar.syt();
        }
    }

    private void wcx() {
        TTAdDislikeToast tTAdDislikeToast = this.oq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private void wki() {
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = this.vvw;
        if (fouVar != null) {
            fouVar.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (TTPlayableLandingPageActivity.this.bss != null) {
                        TTPlayableLandingPageActivity.this.bss.syt();
                    }
                    TTPlayableLandingPageActivity.this.ebt.sendMessage(TTPlayableLandingPageActivity.this.kq(4, 0));
                    TTPlayableLandingPageActivity.this.kq("playable_close");
                    TTPlayableLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = this.wki;
        if (fouVar2 != null) {
            fouVar2.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity.this.bob();
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar3 = this.suf;
        if (fouVar3 != null) {
            fouVar3.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity.wol = !tTPlayableLandingPageActivity.wol;
                    TTPlayableLandingPageActivity tTPlayableLandingPageActivity2 = TTPlayableLandingPageActivity.this;
                    tTPlayableLandingPageActivity2.rhi(tTPlayableLandingPageActivity2.wol);
                    if (TTPlayableLandingPageActivity.this.nz != null) {
                        TTPlayableLandingPageActivity.this.nz.kq(TTPlayableLandingPageActivity.this.wol);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void csi() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void fou(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public View mxq() {
        return null;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        suf();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!suf.csi()) {
            finish();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            requestWindowFeature(1);
            getWindow().addFlags(MemoryConstants.KB);
            getWindow().addFlags(16777216);
            sns.oq(this);
            rhi();
        } catch (Throwable unused) {
        }
        oq(bundle);
        uml umlVar = this.ou;
        if (umlVar == null) {
            return;
        }
        this.syw = umlVar.bpo();
        int iNze = com.bytedance.sdk.openadsdk.core.model.ha.nze(this.ou);
        if (iNze == 0) {
            setRequestedOrientation(14);
        } else if (iNze == 1) {
            setRequestedOrientation(1);
        } else if (iNze == 2) {
            setRequestedOrientation(0);
            this.wbn = 2;
        }
        this.nze = this;
        try {
            setContentView(rjo());
            wki();
            syt();
            fax();
            this.ls.kq(this);
            this.ls.kq(false, (com.bytedance.sdk.openadsdk.wki.rhi) null);
            dgq();
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(SystemClock.elapsedRealtime() - jElapsedRealtime, this.ou, "embeded_ad", this.yyl, this.zfx);
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.ls;
            if (kqVar != null) {
                kqVar.kq();
            }
        } catch (Throwable unused2) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.bytedance.sdk.openadsdk.core.rs.kq().bob(this.ou);
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.ls;
        if (kqVar != null) {
            kqVar.fou();
        }
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.bss;
        if (csiVar != null) {
            csiVar.kq(true);
            this.bss.vvw();
        }
        this.ebt.removeCallbacksAndMessages(null);
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(this.zfx)) {
            com.bytedance.sdk.openadsdk.fou.bob.kq.kq(this.wf.get(), this.ktb.get(), this.ou);
        }
        com.bytedance.sdk.openadsdk.rjo.oq.kq().kq(this.yyl);
        com.bytedance.sdk.component.dgq.rhi rhiVar = this.rhi;
        if (rhiVar != null) {
            wol.kq(rhiVar.getWebView());
            this.rhi.mxq();
        }
        this.rhi = null;
        wf wfVar = this.gm;
        if (wfVar != null) {
            wfVar.vvw();
        }
        wf wfVar2 = this.fax;
        if (wfVar2 != null) {
            wfVar2.vvw();
        }
        com.bytedance.sdk.openadsdk.mq.syt sytVar = this.nz;
        if (sytVar != null) {
            sytVar.nz();
        }
        wki wkiVar = this.wee;
        if (wkiVar != null) {
            wkiVar.fou(true);
        }
        ha haVar = this.kq;
        if (haVar != null) {
            haVar.oq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        wf wfVar = this.gm;
        if (wfVar != null) {
            wfVar.kq(false);
        }
        com.bytedance.sdk.openadsdk.mq.syt sytVar = this.nz;
        if (sytVar != null) {
            sytVar.kq(true);
            this.nz.bob(false);
        }
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.ls;
        if (kqVar != null) {
            kqVar.bob();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseLandingPageActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        wf wfVar = this.gm;
        if (wfVar != null) {
            wfVar.ubx();
            com.bytedance.sdk.component.dgq.rhi rhiVar = this.rhi;
            if (rhiVar != null) {
                this.gm.kq(rhiVar.getVisibility() == 0);
            }
        }
        wf wfVar2 = this.fax;
        if (wfVar2 != null) {
            wfVar2.ubx();
        }
        com.bytedance.sdk.openadsdk.mq.syt sytVar = this.nz;
        if (sytVar != null) {
            sytVar.bob(true);
        }
        wki wkiVar = this.wee;
        if (wkiVar != null) {
            wkiVar.rjo();
        }
        if (DeviceUtils.rjo() == 0) {
            this.wol = true;
        }
        rhi(this.wol);
        com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.ls;
        if (kqVar != null) {
            kqVar.oq();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iKq = this.ou != null ? com.bytedance.sdk.openadsdk.core.rs.kq().kq(this.ou) : -1;
            this.fou = iKq;
            bundle.putInt("meta_index", iKq);
        } catch (Throwable unused) {
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.fou >= 0) {
            com.bytedance.sdk.openadsdk.core.rs.kq().bob(this.fou);
            this.fou = -1;
        }
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.bss;
        if (csiVar != null) {
            csiVar.nn();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.fou.fou.csi csiVar = this.bss;
        if (csiVar != null) {
            csiVar.dgq();
        }
        wki wkiVar = this.wee;
        if (wkiVar != null) {
            wkiVar.syt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(int i) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void qip() {
        mq();
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public List<uml> xp() {
        return null;
    }

    private View rjo() {
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar = new com.bytedance.sdk.openadsdk.core.rhi.bob(this);
        bobVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.ls = new com.bytedance.sdk.openadsdk.mq.kq.kq(this.nze, this.ou, this.wbn, this.wol, bobVar, true);
        int iOq = bss.oq(this, 5.0f);
        this.suf = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bss.oq(this, 28.0f), bss.oq(this, 28.0f));
        layoutParams.rightMargin = bss.oq(this, 56.0f);
        layoutParams.topMargin = bss.oq(this, 20.0f);
        layoutParams.gravity = 8388661;
        this.suf.setLayoutParams(layoutParams);
        this.suf.setPadding(iOq, iOq, iOq, iOq);
        this.suf.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = this.suf;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        fouVar.setScaleType(scaleType);
        this.suf.setImageDrawable(ubx.kq(this, "tt_unmute_wrapper"));
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
        this.wki = fouVar2;
        fouVar2.setPadding(iOq, iOq, iOq, iOq);
        this.wki.setScaleType(scaleType);
        this.wki.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
        this.wki.setImageResource(com.bytedance.sdk.component.utils.uml.fou(sns.kq(), "tt_reward_full_feedback"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(bss.oq(this, 28.0f), bss.oq(this, 28.0f));
        layoutParams2.gravity = 8388661;
        layoutParams2.rightMargin = bss.oq(this, 16.0f);
        layoutParams2.topMargin = bss.oq(this, 20.0f);
        this.wki.setLayoutParams(layoutParams2);
        this.vvw = new com.bytedance.sdk.openadsdk.core.rhi.fou(this);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(bss.oq(this, 28.0f), bss.oq(this, 28.0f));
        layoutParams3.gravity = 8388659;
        layoutParams3.topMargin = bss.oq(this, 20.0f);
        layoutParams3.leftMargin = bss.oq(this, 16.0f);
        this.vvw.setLayoutParams(layoutParams3);
        this.vvw.setPadding(iOq, iOq, iOq, iOq);
        this.vvw.setScaleType(ImageView.ScaleType.FIT_XY);
        this.vvw.setBackground(com.bytedance.sdk.openadsdk.core.widget.fou.kq());
        this.vvw.setImageDrawable(com.bytedance.sdk.component.utils.uml.bob(this, "tt_white_lefterbackicon_titlebar"));
        this.vvw.setVisibility(0);
        bobVar.addView(this.suf);
        bobVar.addView(this.wki);
        bobVar.addView(this.vvw);
        return bobVar;
    }

    private void syt() {
        if (this.ou.wqw() == 4) {
            this.ha = com.bytedance.sdk.openadsdk.fax.kq.kq.fou.kq(this.nze, "interaction");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void oq(boolean z2) {
    }

    public void rhi(boolean z2) {
        try {
            this.wol = z2;
            this.suf.setImageDrawable(z2 ? ubx.kq(this.nze, "tt_mute_wrapper") : ubx.kq(this.nze, "tt_unmute_wrapper"));
            com.bytedance.sdk.openadsdk.mq.syt sytVar = this.nz;
            if (sytVar != null) {
                sytVar.kq(z2);
            }
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.ls;
            if (kqVar != null) {
                kqVar.kq(z2);
            }
        } catch (Exception e) {
            fax.bob("TTPWPActivity", e.getMessage());
        }
    }

    public void bob() {
        if (this.ou == null || isFinishing()) {
            return;
        }
        if (this.bob.get()) {
            wcx();
            return;
        }
        if (this.kq == null) {
            fou();
        }
        this.kq.kq(new ha.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.ha.kq
            public void kq() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ha.kq
            public void kq(int i, String str) {
                if (TTPlayableLandingPageActivity.this.bob.get() || TextUtils.isEmpty(str)) {
                    return;
                }
                TTPlayableLandingPageActivity.this.bob.set(true);
                TTPlayableLandingPageActivity.this.gm();
            }
        });
        ha haVar = this.kq;
        if (haVar != null) {
            haVar.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.bob.fou
    public void csi(boolean z2) {
        com.bytedance.sdk.openadsdk.fax.kq.kq.bob bobVar;
        this.ibd = true;
        this.rs = z2;
        if (!z2) {
            try {
                Toast.makeText(this.nze, "Download later", 0).show();
            } catch (Throwable unused) {
            }
        }
        if (!this.rs || (bobVar = this.ha) == null) {
            return;
        }
        bobVar.kq(this.ou);
    }

    public void fou() {
        uml umlVar = this.ou;
        if (umlVar != null) {
            this.kq = new com.bytedance.sdk.openadsdk.bob.bob(this, umlVar.jnr(), this.ou.ok(), "", this.ou);
        }
        if (this.oq == null) {
            this.oq = new TTAdDislikeToast(this);
            ((FrameLayout) findViewById(R.id.content)).addView(this.oq);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void kq(boolean z2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    private void oq(Bundle bundle) {
        Intent intent = getIntent();
        if (intent != null) {
            if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
                this.jhe = intent.getStringExtra("url");
                this.mq = intent.getIntExtra(ShareConstants.FEED_SOURCE_PARAM, -1);
                this.ibd = intent.getBooleanExtra("ad_pending_download", false);
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.ou = com.bytedance.sdk.openadsdk.core.oq.kq(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        fax.kq("TTPWPActivity", "TTPlayableLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.sns = intent.getStringExtra("adid");
                this.wcx = intent.getStringExtra("log_extra");
                this.zfx = intent.getStringExtra("gecko_id");
                this.uml = intent.getStringExtra("web_title");
            } else {
                uml umlVarKq = com.bytedance.sdk.openadsdk.core.rs.kq().kq(com.bytedance.sdk.openadsdk.core.rs.kq(intent));
                this.ou = umlVarKq;
                if (umlVarKq != null) {
                    this.jhe = umlVarKq.ubx();
                    this.mq = this.ou.wki();
                    this.ibd = this.ou.nze();
                    this.sns = this.ou.dra();
                    this.wcx = this.ou.jnr();
                    this.zfx = this.ou.ugp();
                    this.uml = this.ou.gg();
                }
            }
        }
        if (bundle != null) {
            try {
                uml umlVarKq2 = com.bytedance.sdk.openadsdk.core.rs.kq().kq(bundle.getInt("meta_index", -1));
                this.ou = umlVarKq2;
                if (umlVarKq2 != null) {
                    this.sns = umlVarKq2.dra();
                    this.wcx = this.ou.jnr();
                    this.zfx = this.ou.ugp();
                    this.uml = this.ou.gg();
                    this.jhe = this.ou.ubx();
                    this.mq = this.ou.wki();
                    this.ibd = this.ou.nze();
                }
            } catch (Throwable unused) {
            }
        }
        if (this.ou == null) {
            finish();
            return;
        }
        try {
            this.wol = sns.fou().sns(this.ou.clh().getCodeId());
        } catch (Throwable th) {
            fax.bob("TTPWPActivity", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public boolean kq(long j, boolean z2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message kq(int i, int i2) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.arg1 = i;
        if (i == 3) {
            messageObtain.arg2 = i2;
        }
        return messageObtain;
    }

    public void rhi() {
        bss.kq((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTPlayableLandingPageActivity.this.isFinishing()) {
                            return;
                        }
                        TTPlayableLandingPageActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                bss.kq((Activity) TTPlayableLandingPageActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        fax.bob("TTPWPActivity", e.getMessage());
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(String str) {
        com.bytedance.sdk.openadsdk.fou.bob.kq(System.currentTimeMillis(), this.ou, "embeded_ad", str);
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        int i = message.what;
        if (i == 1) {
            bss.kq((View) this.vvw, 0);
            return;
        }
        if (i != 2) {
            return;
        }
        nn nnVar = this.mxq;
        if (nnVar == null || !nnVar.fou()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("remove_loading_page_type", message.arg1);
                int i2 = message.arg2;
                if (i2 != 0) {
                    jSONObject.put("remove_loading_page_reason", i2);
                }
                jSONObject.put("playable_url", this.jhe);
                nn nnVar2 = this.mxq;
                jSONObject.put("duration", nnVar2 != null ? nnVar2.getDisplayDuration() : 0L);
            } catch (JSONException e) {
                fax.kq("TTPWPActivity", "handleMsg json error", e);
            }
            com.bytedance.sdk.openadsdk.fou.bob.oq(this.ou, "embeded_ad", "remove_loading_page", jSONObject);
            this.ebt.removeMessages(2);
            nn nnVar3 = this.mxq;
            if (nnVar3 != null) {
                nnVar3.bob();
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ea() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nn() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nz() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void nze() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void sns() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ubx() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void ui() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void vvw() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void xn() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.oq
    public void zfx() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        suf();
    }
}
