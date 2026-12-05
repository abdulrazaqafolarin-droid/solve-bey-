package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.rs;
import com.bytedance.sdk.openadsdk.core.yyl;
import com.bytedance.sdk.openadsdk.fou.nn;
import com.bytedance.sdk.openadsdk.utils.nze;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TTAdActivity extends TTBaseActivity {
    private int bob = -1;
    private final AtomicBoolean fou = new AtomicBoolean(false);
    private oq kq;
    private boolean oq;

    private void bob() {
        if (this.fou.compareAndSet(false, true)) {
            oq oqVar = this.kq;
            if (oqVar != null) {
                oqVar.csi(this);
            }
            fou();
        }
    }

    private void csi() {
        oq oqVar = this.kq;
        if (oqVar == null) {
            super.onBackPressed();
        } else {
            oqVar.dgq();
        }
    }

    private void fou() {
        if (!this.oq) {
            rs.kq().kq((com.bytedance.sdk.openadsdk.kq.csi.kq) null);
            rs.kq().kq((com.bytedance.sdk.openadsdk.kq.bob.oq) null);
        } else if (!TextUtils.isEmpty(this.nn)) {
            rs.kq().kq(this.nn, isFinishing(), isChangingConfigurations());
        }
        nze.kq();
        yyl.kq().kq(String.valueOf(hashCode()));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public boolean kq() {
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.kq((Activity) this);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        csi();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0076 A[Catch: all -> 0x006d, TryCatch #0 {all -> 0x006d, blocks: (B:12:0x0053, B:14:0x0061, B:16:0x0067, B:19:0x006f, B:21:0x0076, B:22:0x007d), top: B:26:0x0053 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        long longExtra;
        com.bytedance.sdk.openadsdk.kq.csi.kq kqVarKq;
        com.bytedance.sdk.openadsdk.kq.bob.oq oqVarOq;
        uml umlVarKq;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (bundle == null) {
            if (intent != null) {
                this.nn = intent.getStringExtra("single_process_listener_key");
                this.oq = intent.getBooleanExtra("enable_new_arch", false);
                longExtra = intent.getLongExtra("start_show_time", SystemClock.elapsedRealtime());
            }
            kqVarKq = kq(this.nn);
            oqVarOq = oq(this.nn);
            umlVarKq = com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.wki.fou.oq) null);
            if (umlVarKq == null) {
                finish();
                return;
            }
            try {
                umlVarKq.kq(longExtra);
                this.kq = new oq(this, umlVarKq, this.oq);
                if (bundle != null && umlVarKq.tvh()) {
                    this.kq.sns();
                }
                this.kq.kq(this, bundle, kqVarKq, oqVarOq);
                if (bundle != null) {
                    nn.kq(umlVarKq, "activity_recreate", umlVarKq.csi(), "activity_recreate", null);
                }
                com.bytedance.sdk.openadsdk.utils.oq.kq(umlVarKq);
            } catch (Throwable th) {
                fax.kq("BVA", "onCreate: ", th);
                nn.kq(umlVarKq, "show_ad_fail", umlVarKq.csi(), "init_view_crash");
                finish();
                return;
            }
        }
        this.nn = bundle.getString("single_process_listener_key");
        this.oq = bundle.getBoolean("enable_new_arch", false);
        longExtra = 0;
        kqVarKq = kq(this.nn);
        oqVarOq = oq(this.nn);
        umlVarKq = com.bytedance.sdk.openadsdk.component.reward.kq.oq.kq(getIntent(), bundle, (com.bytedance.sdk.openadsdk.core.wki.fou.oq) null);
        if (umlVarKq == null) {
            finish();
            return;
        }
        umlVarKq.kq(longExtra);
        this.kq = new oq(this, umlVarKq, this.oq);
        if (bundle != null) {
            this.kq.sns();
        }
        this.kq.kq(this, bundle, kqVarKq, oqVarOq);
        if (bundle != null) {
            nn.kq(umlVarKq, "activity_recreate", umlVarKq.csi(), "activity_recreate", null);
        }
        com.bytedance.sdk.openadsdk.utils.oq.kq(umlVarKq);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        bob();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.bob(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.oq(this);
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (!TextUtils.isEmpty(this.nn)) {
            bundle.putString("single_process_listener_key", this.nn);
        }
        bundle.putBoolean("enable_new_arch", this.oq);
        oq oqVar = this.kq;
        if (oqVar != null) {
            uml umlVarKq = oqVar.kq();
            if (this.kq.mxq() && umlVarKq != null) {
                umlVarKq.wee();
            }
            int iKq = rs.kq().kq(umlVarKq);
            this.bob = iKq;
            this.kq.kq(this, bundle, iKq);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.bob >= 0) {
            rs.kq().bob(this.bob);
            this.bob = -1;
        }
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.kq(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.fou(this);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        oq oqVar = this.kq;
        if (oqVar != null) {
            oqVar.kq(z2);
        }
    }

    public com.bytedance.sdk.openadsdk.kq.bob.oq oq(String str) {
        if (!this.oq) {
            return rs.kq().bob();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.kq.bob.oq) rs.kq().kq(str, com.bytedance.sdk.openadsdk.kq.bob.oq.class);
    }

    public com.bytedance.sdk.openadsdk.kq.csi.kq kq(String str) {
        if (!this.oq) {
            return rs.kq().oq();
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (com.bytedance.sdk.openadsdk.kq.csi.kq) rs.kq().kq(str, com.bytedance.sdk.openadsdk.kq.csi.kq.class);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity
    public void oq() {
        csi();
    }
}
