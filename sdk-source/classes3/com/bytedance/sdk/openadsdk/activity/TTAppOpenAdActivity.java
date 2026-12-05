package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.core.view.r1;
import androidx.window.layout.e;
import androidx.window.layout.f;
import androidx.window.layout.g;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.rs;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.sns;
import com.bytedance.sdk.openadsdk.core.dgq.vvw;
import com.bytedance.sdk.openadsdk.core.ibd;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.settings.ubx;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.nz;
import com.bytedance.sdk.openadsdk.utils.yyl;
import com.facebook.appevents.AppEventsConstants;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTAppOpenAdActivity extends TTBaseActivity implements rs.kq, com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq {
    private static com.bytedance.sdk.openadsdk.kq.fou.oq ubx;
    private com.bytedance.sdk.openadsdk.kq.fou.oq ebt;
    private float fax;
    private FrameLayout fgm;
    private float gm;
    private int ha;
    private int jhe;
    private com.bytedance.sdk.openadsdk.component.bob ktb;
    private boolean mq;
    private uml nb;
    private long nz;
    private TTAdDislikeToast nze;
    private IListenerManager ou;
    private int rs;
    private sns suf;
    protected boolean syt;
    private String uml;
    private com.bytedance.sdk.openadsdk.fou.rjo wcx;
    private AdSlot wf;
    private com.bytedance.sdk.openadsdk.component.rhi.oq wki;
    private boolean yyl;
    private boolean zfx;
    protected final AtomicBoolean kq = new AtomicBoolean(false);
    protected final rs oq = new rs(Looper.getMainLooper(), this);
    final AtomicBoolean bob = new AtomicBoolean(false);
    final AtomicBoolean fou = new AtomicBoolean(false);
    private final com.bytedance.sdk.openadsdk.component.syt.kq vvw = new com.bytedance.sdk.openadsdk.component.syt.kq();
    protected boolean csi = false;
    private final AtomicBoolean mxq = new AtomicBoolean(false);
    private yyl sns = yyl.bob();
    private final AtomicBoolean ibd = new AtomicBoolean(false);
    long rhi = 0;
    private volatile boolean xn = false;
    int rjo = -1;
    private final com.bytedance.sdk.openadsdk.component.kq wol = new com.bytedance.sdk.openadsdk.component.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.1
        @Override // com.bytedance.sdk.openadsdk.component.kq
        public void bob() {
            TTAppOpenAdActivity.this.syt();
            TTAppOpenAdActivity.this.sns.csi();
            TTAppOpenAdActivity.this.fax();
            if (TTAppOpenAdActivity.this.mq) {
                TTAppOpenAdActivity.this.suf();
            }
            if (TTAppOpenAdActivity.this.ktb.rjo() == null || TTAppOpenAdActivity.this.ktb.rjo().oq() == null) {
                return;
            }
            TTAppOpenAdActivity.this.ktb.rjo().oq().kq(TTAppOpenAdActivity.this);
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq
        public void csi() {
            TTAppOpenAdActivity.this.uml();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq
        public void fou() {
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
        public void kq() {
            TTAppOpenAdActivity.this.ebt();
            TTAppOpenAdActivity.this.nb();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
        public void oq(long j, int i) {
            com.bytedance.sdk.openadsdk.component.syt.bob bobVarRjo;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append("]");
            if (TTAppOpenAdActivity.this.ktb != null && (bobVarRjo = TTAppOpenAdActivity.this.ktb.rjo()) != null) {
                TTAppOpenAdActivity.this.ebt();
                bobVarRjo.kq(true);
            }
            TTAppOpenAdActivity.this.nb();
            TTAppOpenAdActivity.this.finish();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq
        public void kq(long j, long j2) {
            TTAppOpenAdActivity.this.vvw.bob(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.csi && tTAppOpenAdActivity.ktb != null && TTAppOpenAdActivity.this.ktb.rjo() != null && TTAppOpenAdActivity.this.ktb.rjo().csi()) {
                TTAppOpenAdActivity.this.ktb.rjo().syt();
            }
            TTAppOpenAdActivity.this.nze();
            if (TTAppOpenAdActivity.this.ktb instanceof com.bytedance.sdk.openadsdk.component.oq) {
                ((com.bytedance.sdk.openadsdk.component.oq) TTAppOpenAdActivity.this.ktb).kq(j, j2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bytedance.sdk.openadsdk.component.rhi.kq
        public void oq(View view) {
            TTAppOpenAdActivity.this.bob();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bytedance.sdk.openadsdk.component.rhi.kq
        public void oq() {
            TTAppOpenAdActivity.this.xn = true;
            if (com.bytedance.sdk.openadsdk.jhe.kq.kq("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.dgq();
                TTAppOpenAdActivity.this.finish();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bytedance.sdk.openadsdk.component.rhi.kq
        public void kq(View view) {
            TTAppOpenAdActivity.this.ou();
        }

        @Override // com.bytedance.sdk.openadsdk.component.kq, com.bytedance.sdk.openadsdk.component.rhi.kq
        public void kq(int i, boolean z2) {
            if (TTAppOpenAdActivity.this.ktb != null) {
                TTAppOpenAdActivity.this.ktb.kq(i, z2);
            }
        }
    };
    private final Runnable bss = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.5
        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
            com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
            if (TTAppOpenAdActivity.this.mxq.get()) {
                return;
            }
            if (TTAppOpenAdActivity.this.nb != null && (fouVarOvs = TTAppOpenAdActivity.this.nb.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.kq(0L);
            }
            TTAppOpenAdActivity.this.wcx = new com.bytedance.sdk.openadsdk.fou.rjo();
            TTAppOpenAdActivity.this.wcx.kq(System.currentTimeMillis(), 1.0f);
            TTAppOpenAdActivity.this.sns.csi();
            if (TTAppOpenAdActivity.this.wki != null) {
                TTAppOpenAdActivity.this.wki.oq();
            }
            if (TTAppOpenAdActivity.this.ktb != null) {
                TTAppOpenAdActivity.this.ktb.csi();
            }
            TTAppOpenAdActivity.this.jhe();
            View viewFindViewById = TTAppOpenAdActivity.this.findViewById(R.id.content);
            JSONObject jSONObject = new JSONObject();
            if (viewFindViewById != null) {
                try {
                    jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, viewFindViewById.getWidth());
                    jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, viewFindViewById.getHeight());
                    jSONObject.put("alpha", viewFindViewById.getAlpha());
                } catch (JSONException e) {
                    Log.e("TTAppOpenAdActivity", "run: ", e);
                    TTAppOpenAdActivity.this.finish();
                    return;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("root_view", jSONObject.toString());
            jSONObject2.put("ad_root", TTAppOpenAdActivity.this.rs);
            jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.mq ? "video_normal_ad" : "image_normal_ad");
            if (com.bytedance.sdk.openadsdk.component.dgq.syt.bob() == null) {
                jSONObject2.put("appicon_acquirefail", AppEventsConstants.EVENT_PARAM_VALUE_YES);
            }
            if (TTAppOpenAdActivity.this.zfx || TTAppOpenAdActivity.this.nb.rn()) {
                if (TTAppOpenAdActivity.this.mq()) {
                    jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.gm());
                } else {
                    jSONObject2.put("dynamic_show_type", 1);
                }
                TTAppOpenAdActivity.this.kq(jSONObject2);
            }
            jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.nb.fgm() ? 1 : 0);
            JSONObject jSONObject3 = new JSONObject();
            if (TTAppOpenAdActivity.this.rs == 1) {
                jSONObject3.putOpt("cache_duration", Long.valueOf(System.currentTimeMillis() - TTAppOpenAdActivity.this.nz));
            }
            if (TTAppOpenAdActivity.this.nb != null) {
                int iNn = TTAppOpenAdActivity.this.nb.nn();
                jSONObject3.putOpt("start_type", Integer.valueOf(iNn == 1 ? 1 : 2));
                jSONObject3.putOpt("load_index", Integer.valueOf(iNn));
            }
            jSONObject3.putOpt("start_type_backup", Integer.valueOf(com.bytedance.sdk.openadsdk.component.rjo.kq.fou()));
            jSONObject3.putOpt("app_running_time", Long.valueOf(com.bytedance.sdk.openadsdk.component.rjo.kq.oq()));
            com.bytedance.sdk.openadsdk.fou.bob.kq(TTAppOpenAdActivity.this.nb, "open_ad", jSONObject2, jSONObject3);
            com.bytedance.sdk.openadsdk.ou.oq.csi.kq(TTAppOpenAdActivity.this.findViewById(R.id.content), TTAppOpenAdActivity.this.nb, new com.bytedance.sdk.openadsdk.ou.oq.csi.kq(TTAppOpenAdActivity.this.gm()));
            com.bytedance.sdk.openadsdk.ou.kq.bob.kq(TTAppOpenAdActivity.this.nb);
            TTAppOpenAdActivity.this.mxq.set(true);
        }
    };

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        bss.kq((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (TTAppOpenAdActivity.this.isFinishing()) {
                            return;
                        }
                        TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.7.1
                            @Override // java.lang.Runnable
                            public void run() {
                                bss.kq((Activity) TTAppOpenAdActivity.this);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        fax.bob("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        wcx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.core.sns.oq(getApplicationContext());
        boolean z2 = false;
        if (bundle != null) {
            z2 = bundle.getBoolean("enable_new_arch", false);
        } else if (getIntent() != null && getIntent().getBooleanExtra("enable_new_arch", false)) {
            z2 = true;
        }
        this.yyl = z2;
        fax.kq("BVA", "onCreate: isEnableNewArch = " + this.yyl);
        if (!oq(bundle)) {
            finish();
            return;
        }
        if (!suf.csi()) {
            finish();
            return;
        }
        if (bundle != null) {
            com.bytedance.sdk.openadsdk.fou.bob.oq(this.nb, "open_ad", (JSONObject) null, (JSONObject) null);
        }
        this.mq = uml.csi(this.nb);
        new StringBuilder("onCreate: isVideo is ").append(this.mq);
        if (this.mq) {
            this.vvw.kq((float) this.nb.job().rhi());
        } else {
            this.vvw.kq(com.bytedance.sdk.openadsdk.core.sns.fou().uml(String.valueOf(this.jhe)));
        }
        com.bytedance.sdk.openadsdk.component.rhi.oq oqVar = new com.bytedance.sdk.openadsdk.component.rhi.oq(this.vvw);
        this.wki = oqVar;
        oqVar.kq(this.wol);
        nn();
        FrameLayout frameLayout = new FrameLayout(this);
        this.fgm = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        try {
            setContentView(this.fgm);
            this.fgm.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.2
                /* JADX WARN: Code duplicated, block: B:11:0x0026  */
                @Override // java.lang.Runnable
                public void run() {
                    boolean z3;
                    try {
                        int iMz = TTAppOpenAdActivity.this.nb.mz();
                        TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
                        if (tTAppOpenAdActivity.nb == null || TTAppOpenAdActivity.this.nb.fm() != 2) {
                            z3 = false;
                        } else {
                            z3 = true;
                            if (iMz == 1) {
                                z3 = false;
                            }
                        }
                        tTAppOpenAdActivity.zfx = z3;
                        if (TTAppOpenAdActivity.this.zfx && TTAppOpenAdActivity.this.mq()) {
                            TTAppOpenAdActivity tTAppOpenAdActivity2 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity2.ktb = new com.bytedance.sdk.openadsdk.component.oq(tTAppOpenAdActivity2, tTAppOpenAdActivity2.nb, TTAppOpenAdActivity.this.fgm, TTAppOpenAdActivity.this.wol, TTAppOpenAdActivity.this.ha, TTAppOpenAdActivity.this.mq, TTAppOpenAdActivity.this.vvw, TTAppOpenAdActivity.this.wki);
                        } else {
                            TTAppOpenAdActivity tTAppOpenAdActivity3 = TTAppOpenAdActivity.this;
                            tTAppOpenAdActivity3.ktb = new com.bytedance.sdk.openadsdk.component.bob(tTAppOpenAdActivity3, tTAppOpenAdActivity3.nb, TTAppOpenAdActivity.this.fgm, TTAppOpenAdActivity.this.wol, TTAppOpenAdActivity.this.ha, TTAppOpenAdActivity.this.mq, TTAppOpenAdActivity.this.vvw);
                            TTAppOpenAdActivity.this.ktb.kq(TTAppOpenAdActivity.this.fax, TTAppOpenAdActivity.this.gm);
                        }
                        TTAppOpenAdActivity.this.ktb.kq((ViewGroup) TTAppOpenAdActivity.this.fgm);
                        TTAppOpenAdActivity.this.ktb.kq();
                        TTAppOpenAdActivity.this.ktb.oq();
                    } catch (Throwable th) {
                        TTAppOpenAdActivity.this.finish();
                        fax.bob("TTAppOpenAdActivity", th.getMessage());
                    }
                }
            });
            try {
                final View decorView = getWindow().getDecorView();
                if (Build.VERSION.SDK_INT >= 35) {
                    this.syt = true;
                    decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.3
                        @Override // android.view.View.OnApplyWindowInsetsListener
                        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                            List boundingRects;
                            try {
                                DisplayCutout displayCutoutA = r1.a(windowInsets);
                                if (displayCutoutA != null && (boundingRects = displayCutoutA.getBoundingRects()) != null && !boundingRects.isEmpty()) {
                                    decorView.setPadding(f.a(displayCutoutA), g.a(displayCutoutA), androidx.window.layout.d.a(displayCutoutA), e.a(displayCutoutA));
                                }
                            } catch (Throwable unused) {
                            }
                            return windowInsets;
                        }
                    });
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            com.bytedance.sdk.openadsdk.mxq.bob.oq();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        AdSlot adSlot;
        super.onDestroy();
        if (this.nb != null) {
            com.bytedance.sdk.openadsdk.rhi.oq.kq().kq("videoForceBreak", this.nb);
        }
        this.oq.removeCallbacksAndMessages(null);
        com.bytedance.sdk.openadsdk.component.rhi.oq oqVar = this.wki;
        if (oqVar != null) {
            oqVar.csi();
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.nb);
        com.bytedance.sdk.openadsdk.ou.kq.bob.oq(this.nb);
        if (this.mq) {
            com.bytedance.sdk.openadsdk.component.fou.kq.kq(this.nb, this.vvw.fou(), this.vvw.oq(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.fou.kq.kq(this.nb, -1L, this.vvw.oq(), false);
        }
        if (this.sns.rhi() && this.mxq.get()) {
            com.bytedance.sdk.openadsdk.fou.bob.kq(String.valueOf(this.sns.fou()), this.nb, "open_ad", this.wcx);
            this.sns = yyl.bob();
        }
        com.bytedance.sdk.openadsdk.component.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.bob();
        }
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("recycleRes");
        }
        dgq();
        ubx = null;
        if (this.yyl && !TextUtils.isEmpty(this.nn)) {
            com.bytedance.sdk.openadsdk.core.rs.kq().kq(this.nn, isFinishing(), isChangingConfigurations());
        }
        this.ebt = null;
        sns snsVar = this.suf;
        if (snsVar != null) {
            snsVar.setCallback(null);
        }
        uml umlVar = this.nb;
        if (umlVar == null || uml.rjo(umlVar) || this.nb.fhf() || (adSlot = this.wf) == null) {
            return;
        }
        adSlot.setCacheScene(1);
        com.bytedance.sdk.openadsdk.component.rhi.kq(com.bytedance.sdk.openadsdk.core.sns.kq()).kq(this.wf);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.csi = false;
        csi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        com.bytedance.sdk.openadsdk.component.bob bobVar;
        super.onResume();
        this.csi = true;
        if (this.kq.getAndSet(true)) {
            if (!this.ibd.get()) {
                fou();
                return;
            }
            nb();
            if (this.mq && (bobVar = this.ktb) != null && bobVar.rjo() != null) {
                ebt();
                this.ktb.rjo().kq(3);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            this.rjo = this.nb != null ? com.bytedance.sdk.openadsdk.core.rs.kq().kq(this.nb) : -1;
            if (!TextUtils.isEmpty(this.nn)) {
                bundle.putString("single_process_listener_key", this.nn);
            }
            bundle.putBoolean("enable_new_arch", this.yyl);
            bundle.putInt("meta_index", this.rjo);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.uml);
            bundle.putInt("ad_source", this.rs);
            bundle.putLong("start_show_time", this.rhi);
            bundle.putLong("cache_time", this.nz);
        } catch (Throwable th) {
            fax.bob("TTAppOpenAdActivity", th.getMessage());
        }
        if (!this.yyl) {
            ubx = this.ebt;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.rjo >= 0) {
            com.bytedance.sdk.openadsdk.core.rs.kq().bob(this.rjo);
            this.rjo = -1;
        }
        com.bytedance.sdk.openadsdk.utils.fou.kq(this, this.nb);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        if (z2) {
            if (!this.zfx) {
                this.sns.csi();
            }
            uml umlVar = this.nb;
            if (umlVar != null && umlVar.bz() && !this.nb.ibd()) {
                this.nb.rhi(true);
                uml umlVar2 = this.nb;
                com.bytedance.sdk.openadsdk.fou.bob.kq(umlVar2, "open_ad", umlVar2.blz());
            }
        } else if (this.mxq.get()) {
            if (this.sns.rhi()) {
                com.bytedance.sdk.openadsdk.fou.bob.kq(String.valueOf(this.sns.fou()), this.nb, "open_ad", this.wcx);
            }
            this.sns = yyl.bob();
        }
        com.bytedance.sdk.openadsdk.ou.oq.csi.kq(this.nb, z2 ? 4 : 8);
        com.bytedance.sdk.openadsdk.ou.kq.bob.kq(this.nb, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dgq() {
        fax.kq("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdTimeOver");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.fou.oq oqVar = this.ebt;
        if (oqVar != null) {
            oqVar.bob();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ebt() {
        uml umlVar;
        try {
            if (this.wki == null || (umlVar = this.nb) == null || umlVar.ygi() == null) {
                return;
            }
            int iOq = this.nb.ygi().oq();
            if (iOq == 1 || iOq == 2) {
                this.wki.kq(iOq, this.nb.ygi().kq(), false);
                com.bytedance.sdk.openadsdk.component.bob bobVar = this.ktb;
                if (bobVar == null || bobVar.rjo() == null) {
                    return;
                }
                this.ktb.rjo().oq().kq(this.vvw.kq());
                this.ktb.rjo().oq().kq(1.0f);
            }
        } catch (Throwable th) {
            fax.bob("TTAppOpenAdActivity", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fax() {
        if (this.mxq.get()) {
            return;
        }
        try {
            getWindow().getDecorView().post(this.bss);
        } catch (Throwable unused) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int gm() {
        if (this.nb.rn()) {
            return 5;
        }
        if (this.zfx) {
            return this.ktb.fou();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jhe() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdShow");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.fou.oq oqVar = this.ebt;
        if (oqVar != null) {
            oqVar.kq();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean mq() {
        if (!this.nb.ktb()) {
            return false;
        }
        int iMz = this.nb.mz();
        return ((iMz == 0 || iMz == 9) && (com.bytedance.sdk.component.adexpress.kq.oq.bob.kq(vvw.oq(), "3.1.78") || com.bytedance.sdk.component.adexpress.kq.oq.bob.kq(vvw.bob(), "3.1.78"))) ? false : true;
    }

    private void mxq() {
        this.nze.show(TTAdDislikeToast.getDislikeTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nb() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdSkip");
            return;
        }
        com.bytedance.sdk.openadsdk.kq.fou.oq oqVar = this.ebt;
        if (oqVar != null) {
            oqVar.oq();
        }
    }

    private void nn() {
        if (26 != Build.VERSION.SDK_INT) {
            this.ha = this.nb.nvp();
        } else if (getResources().getConfiguration().orientation == 1) {
            this.ha = 1;
        } else {
            this.ha = 2;
        }
        ubx();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nze() {
        if (!this.mq || this.nb.fgm()) {
            return;
        }
        this.oq.removeMessages(100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ou() {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.openadsdk.component.bob bobVar;
        ibd.bob(this.jhe);
        nb();
        if (this.mq && (bobVar = this.ktb) != null && bobVar.rjo() != null) {
            ebt();
            this.ktb.rjo().kq(4);
        }
        com.bytedance.sdk.openadsdk.component.fou.kq.kq(this.nb, (int) this.vvw.bob(), this.wki.kq(), this.vvw.oq());
        uml umlVar = this.nb;
        if (umlVar != null && (fouVarOvs = umlVar.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
            com.bytedance.sdk.openadsdk.component.bob bobVar2 = this.ktb;
            long jWki = (bobVar2 == null || bobVar2.rjo() == null) ? 0L : this.ktb.rjo().wki();
            fouVarKq.rhi(jWki);
            fouVarKq.csi(jWki);
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sns() {
        this.nze.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void suf() {
        if (!this.mq || this.nb.fgm() || this.xn) {
            return;
        }
        this.oq.sendEmptyMessageDelayed(100, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syt() {
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        uml umlVar = this.nb;
        int iJhe = (umlVar == null || umlVar.oq() < 0) ? com.bytedance.sdk.openadsdk.core.sns.fou().jhe(String.valueOf(this.jhe)) : this.nb.oq();
        this.wki.kq(this.vvw.oq());
        this.wki.oq(iJhe);
    }

    private void ubx() {
        int iMin;
        int iMax;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.ha);
        int i = Build.VERSION.SDK_INT;
        if (i != 26) {
            if (i == 27) {
                try {
                    vvw();
                } catch (Throwable th) {
                    fax.bob("TTAppOpenAdActivity", th.getMessage());
                    return;
                }
            } else {
                vvw();
            }
        }
        Pair<Integer, Integer> pairUbx = bss.ubx(getApplicationContext());
        if (this.ha == 2) {
            iMin = Math.max(((Integer) pairUbx.first).intValue(), ((Integer) pairUbx.second).intValue());
            iMax = Math.min(((Integer) pairUbx.first).intValue(), ((Integer) pairUbx.second).intValue());
        } else {
            iMin = Math.min(((Integer) pairUbx.first).intValue(), ((Integer) pairUbx.second).intValue());
            iMax = Math.max(((Integer) pairUbx.first).intValue(), ((Integer) pairUbx.second).intValue());
        }
        this.gm = iMax;
        this.fax = iMin;
        float fKq = bss.kq();
        if (bss.bob((Activity) this)) {
            int i2 = this.ha;
            if (i2 == 1) {
                this.gm -= fKq;
            } else if (i2 == 2) {
                this.fax -= fKq;
            }
        }
        com.bytedance.sdk.openadsdk.component.bob bobVar = this.ktb;
        if (bobVar != null) {
            bobVar.kq(this.fax, this.gm);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uml() {
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            kq("onAdClicked");
        } else {
            com.bytedance.sdk.openadsdk.kq.fou.oq oqVar = this.ebt;
            if (oqVar != null) {
                oqVar.onAdClicked();
            }
        }
        if (ubx.bob().nb(String.valueOf(this.jhe))) {
            this.ibd.set(true);
        }
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private void vvw() {
        if (this.ha != 2) {
            setRequestedOrientation(1);
        } else if (rjo()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.ha == 2 || !bss.bob((Activity) this)) {
            getWindow().addFlags(MemoryConstants.KB);
        }
    }

    private void wcx() {
        if (com.bytedance.sdk.openadsdk.core.sns.fou().mq(String.valueOf(this.jhe)) == 1) {
            if (this.vvw.bob() >= ((long) com.bytedance.sdk.openadsdk.core.sns.fou().jhe(String.valueOf(this.jhe))) * 1000) {
                ou();
            }
        }
    }

    private void wki() {
        if (this.suf == null) {
            sns snsVar = new sns(this, this.nb);
            this.suf = snsVar;
            snsVar.setDislikeSource("video_player");
            this.suf.setCallback(new sns.kq() { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.4
                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void kq(View view) {
                    TTAppOpenAdActivity.this.bob.set(true);
                    TTAppOpenAdActivity.this.csi();
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(TTAppOpenAdActivity.this.nb, 8);
                }

                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void oq(View view) {
                    TTAppOpenAdActivity.this.bob.set(false);
                    TTAppOpenAdActivity.this.fou();
                    com.bytedance.sdk.openadsdk.ou.kq.bob.kq(TTAppOpenAdActivity.this.nb, 4);
                }

                @Override // com.bytedance.sdk.openadsdk.common.sns.kq
                public void kq(FilterWord filterWord) {
                    if (TTAppOpenAdActivity.this.fou.get() || filterWord == null || filterWord.hasSecondOptions()) {
                        return;
                    }
                    TTAppOpenAdActivity.this.fou.set(true);
                    TTAppOpenAdActivity.this.sns();
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        frameLayout.addView(this.suf);
        if (this.nze == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.nze = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    public void bob() {
        if (isFinishing()) {
            return;
        }
        if (this.fou.get()) {
            mxq();
            return;
        }
        if (this.suf == null) {
            try {
                wki();
            } catch (Throwable th) {
                ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
            }
        }
        sns snsVar = this.suf;
        if (snsVar != null) {
            snsVar.kq();
        }
    }

    public void csi() {
        if (this.mq) {
            com.bytedance.sdk.openadsdk.component.bob bobVar = this.ktb;
            if (bobVar != null && bobVar.rjo() != null && this.ktb.rjo().csi()) {
                this.ktb.rjo().syt();
            }
            nze();
        }
        com.bytedance.sdk.openadsdk.component.rhi.oq oqVar = this.wki;
        if (oqVar != null) {
            oqVar.fou();
        }
    }

    public void fou() {
        if (this.bob.get()) {
            return;
        }
        if (this.mq) {
            com.bytedance.sdk.openadsdk.component.bob bobVar = this.ktb;
            if (bobVar != null && bobVar.rjo() != null && this.ktb.rjo().rhi()) {
                this.ktb.rjo().ubx();
            }
            suf();
        }
        com.bytedance.sdk.openadsdk.component.rhi.oq oqVar = this.wki;
        if (oqVar != null) {
            oqVar.bob();
        }
    }

    public IListenerManager rhi() {
        if (this.ou == null) {
            this.ou = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.kq.kq().kq(7));
        }
        return this.ou;
    }

    public boolean rjo() {
        try {
            return getIntent().getIntExtra("orientation_angle", 0) == 3;
        } catch (Exception e) {
            fax.bob("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        wcx();
    }

    private boolean oq(Bundle bundle) {
        String stringExtra;
        if (com.bytedance.sdk.openadsdk.multipro.oq.bob()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra2 != null) {
                    try {
                        this.nb = com.bytedance.sdk.openadsdk.core.oq.kq(new JSONObject(stringExtra2));
                    } catch (Exception e) {
                        fax.bob("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
                    }
                }
                this.uml = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.nb = com.bytedance.sdk.openadsdk.core.rs.kq().kq(com.bytedance.sdk.openadsdk.core.rs.kq(getIntent()));
            if (this.yyl) {
                if (bundle != null) {
                    stringExtra = bundle.getString("single_process_listener_key");
                } else {
                    stringExtra = getIntent() != null ? getIntent().getStringExtra("single_process_listener_key") : null;
                }
                this.nn = stringExtra;
                this.ebt = (com.bytedance.sdk.openadsdk.kq.fou.oq) com.bytedance.sdk.openadsdk.core.rs.kq().kq(this.nn, com.bytedance.sdk.openadsdk.kq.fou.oq.class);
            } else {
                this.ebt = com.bytedance.sdk.openadsdk.core.rs.kq().fou();
            }
            com.bytedance.sdk.openadsdk.core.rs.kq().csi();
        }
        kq(getIntent());
        kq(bundle);
        uml umlVar = this.nb;
        if (umlVar == null) {
            finish();
            return false;
        }
        this.wf = umlVar.clh();
        this.nb.kq(this.rhi);
        this.jhe = this.nb.tt();
        com.bytedance.sdk.openadsdk.utils.oq.kq(this.nb);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject kq(JSONObject jSONObject) {
        if (gm() == 0) {
            return this.ktb.kq(jSONObject);
        }
        return null;
    }

    private void kq(final String str) {
        nz.bob(new com.bytedance.sdk.component.syt.syt("AppOpenAd_executeMultiProcessCallback") { // from class: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TTAppOpenAdActivity.this.rhi().executeAppOpenAdCallback(TTAppOpenAdActivity.this.uml, str);
                } catch (Throwable th) {
                    fax.bob("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void kq(Intent intent) {
        if (intent != null) {
            this.rs = intent.getIntExtra("ad_source", 0);
            this.nz = intent.getLongExtra("cache_time", 0L);
            this.rhi = intent.getLongExtra("start_show_time", 0L);
        }
    }

    public void kq(Bundle bundle) {
        if (bundle != null) {
            if (!this.yyl && this.ebt == null) {
                this.ebt = ubx;
                ubx = null;
            }
            try {
                int i = bundle.getInt("meta_index", -1);
                this.uml = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.rs = bundle.getInt("ad_source", 0);
                this.rhi = bundle.getLong("start_show_time", 0L);
                this.nz = bundle.getLong("cache_time", 0L);
                this.nb = com.bytedance.sdk.openadsdk.core.rs.kq().kq(i);
            } catch (Throwable th) {
                fax.bob("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.rs.kq
    public void kq(Message message) {
        com.bytedance.sdk.openadsdk.core.model.fou fouVarOvs;
        com.bytedance.sdk.openadsdk.core.vvw.fou fouVarKq;
        com.bytedance.sdk.openadsdk.component.bob bobVar;
        if (message.what == 100) {
            if (this.mq && (bobVar = this.ktb) != null && bobVar.rjo() != null) {
                ebt();
                this.ktb.rjo().kq(1);
            }
            uml umlVar = this.nb;
            if (umlVar != null && (fouVarOvs = umlVar.ovs()) != null && (fouVarKq = fouVarOvs.kq()) != null) {
                fouVarKq.kq(com.bytedance.sdk.openadsdk.core.vvw.kq.kq.GENERAL_LINEAR_AD_ERROR);
            }
            nb();
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq
    public void kq(int i) {
        if (i == 2 || i == 3 || i == 4) {
            ebt();
        }
    }
}
