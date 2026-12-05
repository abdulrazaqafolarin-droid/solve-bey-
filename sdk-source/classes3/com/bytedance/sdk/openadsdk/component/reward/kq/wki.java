package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.facebook.GraphResponse;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class wki {
    private FrameLayout bob;
    private String dgq;
    final uml kq;
    private final kq oq;
    private volatile long rhi;
    private volatile long rjo;
    private boolean sns;
    private com.bytedance.adsdk.ugeno.oq.bob suf;
    private volatile long syt;
    private com.bytedance.adsdk.ugeno.oq.bob wki;
    private final AtomicBoolean fou = new AtomicBoolean(false);
    private final AtomicBoolean csi = new AtomicBoolean(false);
    private final AtomicBoolean nn = new AtomicBoolean(false);
    private long ubx = 0;
    private long vvw = 0;
    private String nze = null;
    private boolean mxq = false;

    public wki(kq kqVar) {
        this.oq = kqVar;
        this.kq = kqVar.oq;
        this.dgq = kqVar.csi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void suf() {
        com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVarYyl;
        uml umlVar = this.kq;
        if (umlVar == null || (kqVarYyl = umlVar.yyl()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ubx.fou.oq oqVar = new com.bytedance.sdk.openadsdk.core.ubx.fou.oq(this.oq.yyl, this.kq, kqVarYyl, this.dgq, new com.bytedance.sdk.openadsdk.core.ubx.rjo.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.wki.3
            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void oq(String str) {
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, true, wkiVar.dgq, GraphResponse.SUCCESS_KEY, SystemClock.elapsedRealtime() - wki.this.vvw, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void kq(String str) {
                wki.this.vvw = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void kq(int i, String str, String str2) {
                wki.this.csi.set(false);
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, true, wkiVar.dgq, "fail", SystemClock.elapsedRealtime() - wki.this.vvw, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq(int i, String str) {
                wki.this.csi.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq(com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
                wki.this.suf = bobVar;
                wki.this.csi.set(true);
            }
        });
        oqVar.kq(new com.bytedance.sdk.openadsdk.core.ubx.rjo.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.wki.4
            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.kq
            public String kq() {
                return "overlay";
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.kq
            public void oq() {
                wki.this.mxq = true;
                wki.this.oq.xn.nn().performClick();
            }
        });
        oqVar.kq();
        oqVar.kq(this.oq.xn.nn());
    }

    public void nn() {
        com.bytedance.sdk.openadsdk.fou.bob.bob(this.kq, this.dgq);
    }

    public void ubx() {
        com.bytedance.sdk.openadsdk.fou.bob.kq(SystemClock.elapsedRealtime() - this.syt, this.kq, this.dgq);
    }

    public boolean vvw() {
        return this.fou.get();
    }

    public boolean wki() {
        return this.csi.get();
    }

    public void csi() {
        this.rhi = SystemClock.elapsedRealtime();
        com.bytedance.sdk.openadsdk.fou.bob.kq(this.kq, this.dgq);
    }

    public void dgq() {
        if (this.syt <= 0 || this.rjo <= 0 || this.nn.getAndSet(true)) {
            return;
        }
        com.bytedance.sdk.openadsdk.fou.bob.oq(this.rjo - this.syt, this.kq, this.dgq, this.nze);
    }

    public boolean fou() {
        return this.mxq;
    }

    public void rhi() {
        this.syt = SystemClock.elapsedRealtime();
    }

    public void rjo() {
        nn();
        dgq();
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.wki;
        if (bobVar != null) {
            this.bob.addView(bobVar.ubx(), new FrameLayout.LayoutParams(this.wki.nz(), this.wki.yyl()));
        }
    }

    public void syt() {
        com.bytedance.adsdk.ugeno.oq.bob bobVar = this.suf;
        if (bobVar != null) {
            this.bob.addView(bobVar.ubx(), new FrameLayout.LayoutParams(this.suf.nz(), this.suf.yyl()));
        }
    }

    public void bob() {
        com.bytedance.sdk.openadsdk.core.ubx.syt.kq kqVarNz;
        uml umlVar = this.kq;
        if (umlVar == null || (kqVarNz = umlVar.nz()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.ubx.fou.oq oqVar = new com.bytedance.sdk.openadsdk.core.ubx.fou.oq(this.oq.yyl, this.kq, kqVarNz, this.dgq, new com.bytedance.sdk.openadsdk.core.ubx.rjo.oq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.wki.1
            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void kq(String str) {
                wki.this.ubx = SystemClock.elapsedRealtime();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void oq(String str) {
                wki.this.nze = str;
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, false, wkiVar.dgq, GraphResponse.SUCCESS_KEY, SystemClock.elapsedRealtime() - wki.this.ubx, str, "endcard", 0, null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.bob
            public void kq(int i, String str, String str2) {
                wki.this.nze = str2;
                wki.this.fou.set(false);
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, false, wkiVar.dgq, "fail", SystemClock.elapsedRealtime() - wki.this.ubx, str2, "endcard", i, str);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq() {
                wki.this.csi();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq(int i, String str) {
                wki.this.fou.set(false);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, wkiVar.dgq, jElapsedRealtime - wki.this.rhi, i, str, (String) null);
            }

            @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.oq
            public void kq(com.bytedance.adsdk.ugeno.oq.bob<View> bobVar) {
                wki.this.wki = bobVar;
                wki.this.fou.set(true);
                wki.this.rjo = SystemClock.elapsedRealtime();
                if (wki.this.oq.fgm.fax()) {
                    View viewNn = wki.this.oq.xn.nn();
                    if (viewNn instanceof com.bytedance.sdk.openadsdk.core.rhi.fou) {
                        ((com.bytedance.sdk.openadsdk.core.rhi.fou) viewNn).setImageResource(com.bytedance.sdk.component.utils.uml.fou(wki.this.oq.bss, "tt_skip_btn"));
                    }
                }
                wki.this.suf();
                wki.this.dgq();
                wki wkiVar = wki.this;
                com.bytedance.sdk.openadsdk.fou.bob.kq(wkiVar.kq, wkiVar.dgq, wki.this.rjo - wki.this.rhi);
            }
        });
        if (this.kq.yyl() != null) {
            oqVar.kq(new com.bytedance.sdk.openadsdk.core.ubx.rjo.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.wki.2
                @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.kq
                public String kq() {
                    return "normal";
                }

                @Override // com.bytedance.sdk.openadsdk.core.ubx.rjo.kq
                public void oq() {
                }
            });
        }
        oqVar.kq();
        oqVar.kq(this.oq.xn.nn());
    }

    public void oq() {
        this.bob = (FrameLayout) this.oq.nz.findViewById(com.bytedance.sdk.openadsdk.utils.mxq.sns);
    }

    public void kq() {
        if (this.sns) {
            return;
        }
        this.sns = true;
        oq();
    }

    public void kq(int i) {
        bss.kq((View) this.bob, i);
    }
}
