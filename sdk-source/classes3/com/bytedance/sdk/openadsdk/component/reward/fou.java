package com.bytedance.sdk.openadsdk.component.reward;

import android.graphics.SurfaceTexture;
import android.os.CountDownTimer;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou implements com.bykv.vk.openvk.kq.kq.kq.fou.bob {
    private final com.bykv.vk.openvk.kq.kq.kq.oq.kq bob;
    private final kq kq;
    private final uml oq;
    private long rjo;
    private com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq syt;
    private boolean fou = true;
    private long csi = 0;
    private boolean rhi = false;

    public static class kq implements com.bykv.vk.openvk.kq.kq.kq.kq {
        private final com.bytedance.sdk.openadsdk.fou.rjo bob;
        private int csi = 0;
        private long dgq;
        private long fou;
        private final long kq;
        private final com.bykv.vk.openvk.kq.kq.kq.oq.kq oq;
        private CountDownTimer rhi;
        private com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq rjo;
        private long syt;

        public kq(long j, com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar, com.bytedance.sdk.openadsdk.fou.rjo rjoVar) {
            this.kq = j;
            this.oq = kqVar;
            this.bob = rjoVar;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean bob() {
            return false;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public int csi() {
            return 0;
        }

        public long dgq() {
            return this.dgq;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public int fou() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean kq() {
            return false;
        }

        public long mxq() {
            return this.kq;
        }

        public void nn() {
            this.syt = 0L;
            ubx();
        }

        public int nze() {
            return 0;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean rjo() {
            return this.csi == 2;
        }

        public long sns() {
            return this.syt;
        }

        public long suf() {
            return 0L;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean syt() {
            return this.csi == 0;
        }

        public void ubx() {
            if (this.csi == 1) {
                return;
            }
            this.csi = 1;
            final long jMxq = mxq();
            if (this.fou >= jMxq) {
                this.fou = 0L;
            }
            final long j = jMxq - this.fou;
            CountDownTimer countDownTimer = new CountDownTimer(j, 200L) { // from class: com.bytedance.sdk.openadsdk.component.reward.fou.kq.1
                @Override // android.os.CountDownTimer
                public void onFinish() {
                    if (kq.this.rjo != null) {
                        com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar = kq.this.rjo;
                        long j2 = jMxq;
                        kqVar.kq(j2, j2);
                    }
                    kq.this.csi = 4;
                    kq.this.syt = jMxq;
                    kq.this.fou = jMxq;
                    if (kq.this.rjo != null) {
                        kq.this.rjo.kq(kq.this.sns(), 100);
                    }
                    com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq kqVar2 = new com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq();
                    kqVar2.oq(jMxq);
                    kqVar2.fou(jMxq);
                    kqVar2.bob(kq.this.suf());
                    kqVar2.fou(kq.this.nze());
                    kqVar2.kq(kq.this.dgq());
                    com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(kq.this.oq, kqVar2, kq.this.bob);
                }

                @Override // android.os.CountDownTimer
                public void onTick(long j2) {
                    long j3 = (j - j2) + kq.this.fou;
                    kq.this.syt = j3;
                    if (kq.this.rjo != null) {
                        kq.this.rjo.kq(j3, jMxq);
                    }
                }
            };
            this.rhi = countDownTimer;
            countDownTimer.start();
        }

        public void vvw() {
            this.csi = 2;
            this.fou = this.syt;
            CountDownTimer countDownTimer = this.rhi;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.rhi = null;
            }
        }

        public void wki() {
            this.csi = 0;
            CountDownTimer countDownTimer = this.rhi;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.rhi = null;
            }
            if (this.rjo != null) {
                this.rjo = null;
            }
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean rhi() {
            return this.csi == 1;
        }

        @Override // com.bykv.vk.openvk.kq.kq.kq.kq
        public boolean oq() {
            return this.csi == 4;
        }

        public void oq(long j) {
            this.fou = j;
        }

        public void kq(long j) {
            this.dgq = j;
        }

        public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
            this.rjo = kqVar;
        }
    }

    public fou(uml umlVar, com.bytedance.sdk.openadsdk.fou.rjo rjoVar) {
        com.bykv.vk.openvk.kq.kq.kq.oq.kq kqVar = new com.bykv.vk.openvk.kq.kq.kq.oq.kq() { // from class: com.bytedance.sdk.openadsdk.component.reward.fou.1
        };
        this.bob = kqVar;
        this.oq = umlVar;
        com.bykv.vk.openvk.kq.kq.kq.bob.oq oqVarJob = umlVar.job();
        long j = 10;
        long jRhi = oqVarJob != null ? (long) oqVarJob.rhi() : 10L;
        if (jRhi <= 0) {
            oqVarJob.kq(10.0d);
        } else {
            j = jRhi;
        }
        this.kq = new kq(j * 1000, kqVar, rjoVar);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void bob() {
        this.kq.ubx();
        com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq kqVar = new com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq();
        kqVar.oq(rhi());
        kqVar.fou(dgq());
        kqVar.bob(rjo());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.oq(this.bob, kqVar);
        com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq = this.syt;
        if (interfaceC0086kq != null) {
            interfaceC0086kq.kq(1);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void csi() {
        fou();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public long dgq() {
        return this.kq.mxq();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void fou() {
        this.kq.wki();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(SurfaceTexture surfaceTexture) {
    }

    public long mxq() {
        return this.rjo;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public int nn() {
        return com.bykv.vk.openvk.kq.kq.oq.fou.kq.kq(this.kq.syt, this.kq.kq);
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean nze() {
        return false;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void oq() {
        this.kq.vvw();
        com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq kqVar = new com.bytedance.sdk.openadsdk.fou.csi.oq.nze.kq();
        kqVar.oq(rhi());
        kqVar.fou(dgq());
        kqVar.bob(rjo());
        kqVar.kq(mxq());
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.bob, kqVar);
        com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq = this.syt;
        if (interfaceC0086kq != null) {
            interfaceC0086kq.kq(2);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public long rhi() {
        return this.kq.sns();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public long rjo() {
        return 0L;
    }

    public com.bykv.vk.openvk.kq.kq.kq.oq.kq sns() {
        return this.bob;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean suf() {
        return false;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public int syt() {
        return 0;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public com.bykv.vk.openvk.kq.kq.kq.kq ubx() {
        return this.kq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public com.bykv.vk.openvk.kq.kq.kq.fou.oq vvw() {
        return null;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean wki() {
        return this.kq.oq();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(float f) {
        return false;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(long j) {
        this.rjo = j;
        kq kqVar = this.kq;
        if (kqVar != null) {
            kqVar.kq(j);
        }
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(boolean z2, int i) {
        fou();
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public boolean kq(com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar) {
        this.rhi = bobVar.ubx();
        if (bobVar.nn() > 0) {
            this.kq.oq(bobVar.nn());
        }
        bobVar.oq(com.bytedance.sdk.openadsdk.jhe.kq.kq("player_force_raw_url", 0) == 1);
        com.bytedance.sdk.openadsdk.fou.csi.kq.kq.kq(this.oq, this.bob, bobVar);
        this.kq.ubx();
        com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq = this.syt;
        if (interfaceC0086kq != null) {
            interfaceC0086kq.kq(1);
        }
        return true;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(boolean z2, String str) {
        this.rhi = z2;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq(com.bykv.vk.openvk.kq.kq.kq.fou.bob.kq kqVar) {
        this.kq.kq(kqVar);
    }

    public void kq(com.bytedance.sdk.openadsdk.core.wki.fou.kq.InterfaceC0086kq interfaceC0086kq) {
        this.syt = interfaceC0086kq;
    }

    @Override // com.bykv.vk.openvk.kq.kq.kq.fou.bob
    public void kq() {
        this.kq.nn();
    }
}
