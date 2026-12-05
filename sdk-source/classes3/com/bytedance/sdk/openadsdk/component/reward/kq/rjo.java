package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo extends dgq implements Handler.Callback {
    int bob;
    int csi;
    private int ebt;
    private final Handler fax;
    int fou;
    private boolean ibd;
    private int jhe;
    boolean kq;
    private boolean mq;
    private boolean nb;
    long oq;
    private int ou;
    boolean rhi;
    protected int rjo;
    private int uml;

    public rjo(kq kqVar) {
        super(kqVar);
        this.fax = new Handler(this);
        this.kq = false;
        this.oq = 0L;
        this.bob = 0;
        this.fou = 0;
        this.csi = 0;
        this.rhi = false;
        this.mq = false;
        this.jhe = 0;
        this.nb = false;
        this.ou = 0;
        this.ebt = 0;
        this.ibd = false;
        this.rjo = ha.dgq(this.nn);
        this.fou = this.nn.vu();
        int iJc = this.nn.jc();
        this.csi = iJc;
        this.ou = Math.max(0, this.fou - iJc);
    }

    private boolean mxq() {
        if (this.vvw.hlh) {
            return false;
        }
        int i = this.rjo;
        return 1 == i || 2 == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sns() {
        int i = !this.nb ? this.csi - this.bob : this.csi + this.ebt;
        int i2 = com.bytedance.sdk.openadsdk.core.sns.fou().ebt(String.valueOf(this.vvw.rhi)).rhi;
        int i3 = this.fou;
        boolean z2 = false;
        boolean z3 = i3 <= 0 || (((float) i) / ((float) i3)) * 100.0f >= ((float) i2);
        int iKq = com.bytedance.sdk.openadsdk.core.sns.fou().kq(String.valueOf(this.vvw.rhi));
        if (iKq == 0) {
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
            boolean zRhi = kqVar != null ? kqVar.rhi() : false;
            if (this.nze) {
                zRhi = true;
            }
            if (z3 && zRhi) {
                z2 = true;
            }
        } else if (iKq == 1) {
            z2 = z3;
        }
        if (z2) {
            this.vvw.wol.oq(true);
        }
    }

    private boolean wcx() {
        return this.syt && ha.bob(this.vvw.oq) && !this.gm.get();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void bob() {
        if (this.suf) {
            this.syt = true;
            boolean zMxq = mxq();
            if (zMxq) {
                this.wcx.kq(new com.bytedance.sdk.openadsdk.mq.kq.kq.InterfaceC0098kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rjo.2
                    @Override // com.bytedance.sdk.openadsdk.mq.kq.kq.InterfaceC0098kq
                    public void kq(int i) {
                        if (rjo.this.ibd) {
                            return;
                        }
                        rjo.this.jhe = i;
                        rjo.this.wcx.kq((com.bytedance.sdk.openadsdk.mq.kq.kq.InterfaceC0098kq) null);
                        rjo.this.oq(i);
                    }
                });
            }
            this.wcx.kq();
            if (ha.syt(this.nn)) {
                this.vvw.fgm.rhi();
            }
            this.oq = System.currentTimeMillis();
            if (!zMxq) {
                oq(0);
            }
            this.vvw.wol.ui();
            com.bytedance.sdk.openadsdk.component.reward.vvw vvwVar = this.vvw.fm;
            if (vvwVar != null) {
                vvwVar.kq(this.fou);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void csi() {
        if (this.suf) {
            super.csi();
            dgq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void dgq() {
        if (this.suf) {
            this.mq = true;
            this.fax.removeMessages(900);
            this.fax.removeMessages(600);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void fou() {
        com.bytedance.sdk.openadsdk.core.widget.oq oqVar;
        if (this.suf) {
            super.fou();
            if (DeviceUtils.rjo() == 0) {
                this.vvw.syw = true;
            }
            kq kqVar = this.vvw;
            if (kqVar.syw) {
                kqVar.ktb.oq(true);
                bob(true);
            }
            com.bytedance.sdk.openadsdk.component.reward.oq.oq oqVar2 = this.vvw.xk;
            if ((oqVar2 == null || (oqVar = oqVar2.vvw) == null || !oqVar.isShowing()) && ubx() && rjo() > 0) {
                kq(0L);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 900 || !wcx()) {
            return true;
        }
        int i = message.arg1;
        boolean z2 = false;
        if (this.nb) {
            int i2 = this.csi;
            int i3 = this.ebt;
            int i4 = i2 + i3;
            int i5 = this.fou;
            if (i4 < i5) {
                this.ebt = i3 + 1;
                Message messageObtain = Message.obtain();
                messageObtain.what = 900;
                messageObtain.arg1 = 0;
                this.fax.sendMessageDelayed(messageObtain, 1000L);
            } else {
                this.ebt = i5 - i2;
            }
        } else if (i > 0) {
            if (this.jhe == 0 && 2 == this.rjo) {
                z2 = true;
            }
            this.vvw.ktb.fou(true);
            if (!z2) {
                this.vvw.ktb.kq(String.valueOf(i), null);
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 900;
            int i6 = i - 1;
            messageObtain2.arg1 = i6;
            this.fax.sendMessageDelayed(messageObtain2, 1000L);
            this.bob = i6;
            this.uml = i;
        } else {
            this.rhi = true;
            if (!ha.syt(this.nn) || (ha.fax(this.nn) && this.wcx.csi())) {
                this.vvw.ktb.fou(false);
                this.vvw.mxq.set(true);
                this.vvw.xk.wki();
            } else {
                this.vvw.ktb.bob();
                this.vvw.ktb.csi(true);
            }
            com.bytedance.sdk.openadsdk.mq.kq.kq kqVar = this.wcx;
            if (kqVar == null || kqVar.csi()) {
                this.nze = true;
            }
            if (this.ou > 0) {
                this.nb = true;
                this.ebt++;
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 900;
                messageObtain3.arg1 = 0;
                this.fax.sendMessageDelayed(messageObtain3, 1000L);
            }
            this.uml = 0;
        }
        sns();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public boolean nn() {
        return this.rhi;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void rhi() {
        if (this.suf && !this.mxq) {
            super.rhi();
            this.fax.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public int rjo() {
        return this.bob;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public int syt() {
        return this.uml;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void kq() {
        if (this.suf && !this.wki) {
            super.kq();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public com.bytedance.sdk.openadsdk.wki.rhi oq() {
        return new com.bytedance.sdk.openadsdk.wki.rhi() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.rjo.1
            @Override // com.bytedance.sdk.openadsdk.wki.rhi
            public void kq() {
                rjo.this.sns();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(int i) {
        kq(this.csi);
        if (this.mq) {
            return;
        }
        Handler handler = this.fax;
        handler.sendMessage(handler.obtainMessage(900, this.csi, i));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void kq(boolean z2) {
        if (this.sns != null) {
            try {
                com.bytedance.sdk.openadsdk.mq.kq.oq oqVarKq = com.bytedance.sdk.openadsdk.mq.kq.fou.kq().kq(this.nn, this.sns, oq());
                this.wcx = oqVarKq;
                oqVarKq.kq(this.vvw.wol);
            } catch (Throwable th) {
                fax.bob("RVIVPlayableNewManager", "PreRender injection exception" + th.getMessage());
            }
            if (this.wcx == null) {
                super.kq(z2);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void kq(int i) {
        this.bob = i;
        this.uml = i;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.kq.dgq
    public void kq(long j) {
        if (this.suf && this.syt && !this.vvw.nn.get() && this.mq) {
            this.mq = false;
            Message messageObtain = Message.obtain();
            messageObtain.what = 900;
            messageObtain.arg1 = rjo();
            messageObtain.arg2 = this.jhe;
            this.fax.sendMessageDelayed(messageObtain, j);
        }
    }
}
