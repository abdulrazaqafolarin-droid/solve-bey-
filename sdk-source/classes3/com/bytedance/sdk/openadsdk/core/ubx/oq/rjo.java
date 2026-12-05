package com.bytedance.sdk.openadsdk.core.ubx.oq;

import android.content.Context;
import android.view.View;
import com.bytedance.adsdk.ugeno.core.sns;
import com.bytedance.sdk.component.adexpress.oq.nn;
import com.bytedance.sdk.component.adexpress.oq.suf;
import com.bytedance.sdk.component.adexpress.oq.syt;
import com.bytedance.sdk.component.adexpress.oq.wki;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.dgq.nze;
import com.bytedance.sdk.openadsdk.utils.nz;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo implements nn {
    private wki bob;
    private AtomicBoolean csi = new AtomicBoolean(false);
    private ScheduledFuture<?> fou;
    private Context kq;
    private com.bytedance.sdk.openadsdk.core.ubx.rhi.fou oq;
    private nze rhi;

    public class kq implements Runnable {
        private int bob;
        nn.kq kq;

        public kq(int i, nn.kq kqVar) {
            this.bob = i;
            this.kq = kqVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.bob == 1) {
                rjo.this.oq.kq(true);
                rjo.this.kq(this.kq, 137, "real time out" + rjo.this.bob.rhi());
            }
        }
    }

    public rjo(Context context, com.bytedance.sdk.openadsdk.core.ubx.rhi.fou fouVar, syt sytVar, wki wkiVar) {
        this.kq = context;
        this.oq = fouVar;
        this.bob = wkiVar;
        this.oq.kq(sytVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.nn
    public void kq() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq() {
        try {
            ScheduledFuture<?> scheduledFuture = this.fou;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.fou.cancel(false);
            this.fou = null;
        } catch (Throwable th) {
            fax.bob("RenderInterceptor", "remove ugen time out task fail", th.getMessage());
        }
    }

    public void kq(nze nzeVar) {
        this.rhi = nzeVar;
        this.oq.kq(nzeVar);
    }

    @Override // com.bytedance.sdk.component.adexpress.oq.nn
    public boolean kq(final nn.kq kqVar) {
        int iRhi = this.bob.rhi();
        if (iRhi < 0) {
            kq(kqVar, 137, "time is ".concat(String.valueOf(iRhi)));
        } else {
            if (!(this.oq instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou)) {
                this.fou = nz.kq().schedule(new kq(1, kqVar), iRhi, TimeUnit.MILLISECONDS);
            }
            this.oq.kq(new com.bytedance.sdk.component.adexpress.oq.rjo() { // from class: com.bytedance.sdk.openadsdk.core.ubx.oq.rjo.1
                @Override // com.bytedance.sdk.component.adexpress.oq.rjo
                public void kq(View view, suf sufVar) {
                    rjo.this.oq();
                    if (kqVar.bob()) {
                        return;
                    }
                    sns snsVar = new sns();
                    snsVar.kq(0);
                    if (rjo.this.oq instanceof com.bytedance.sdk.openadsdk.core.ubx.rhi.kq.fou) {
                        rjo.this.bob.csi().rjo();
                    } else {
                        ((com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) rjo.this.bob).ktb().kq(snsVar);
                    }
                    rjo.this.bob.csi().nn();
                    com.bytedance.sdk.component.adexpress.oq.nze nzeVarOq = kqVar.oq();
                    if (nzeVarOq == null) {
                        return;
                    }
                    nzeVarOq.kq(rjo.this.oq, sufVar);
                    kqVar.kq(true);
                }

                @Override // com.bytedance.sdk.component.adexpress.oq.rjo
                public void kq(int i, String str) {
                    rjo.this.kq(kqVar, i, str);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(nn.kq kqVar, int i, String str) {
        com.bytedance.sdk.component.adexpress.oq.nze nzeVarOq;
        if (kqVar.bob() || this.csi.get()) {
            return;
        }
        oq();
        sns snsVar = new sns();
        snsVar.kq(i);
        snsVar.kq(str);
        ((com.bytedance.sdk.openadsdk.core.ubx.rhi.kq) this.bob).ktb().kq(snsVar);
        if (kqVar.oq(this)) {
            kqVar.kq(this);
        } else {
            if (kqVar.bob() || (nzeVarOq = kqVar.oq()) == null) {
                return;
            }
            kqVar.kq(true);
            nzeVarOq.a_(i);
        }
        this.csi.getAndSet(true);
    }
}
