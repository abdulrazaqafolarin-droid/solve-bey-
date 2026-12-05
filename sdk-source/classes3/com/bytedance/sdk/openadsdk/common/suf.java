package com.bytedance.sdk.openadsdk.common;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf {
    private final Runnable bob;
    private boolean csi;
    private final com.bytedance.sdk.openadsdk.common.kq.oq fou;
    private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
    private final String oq;
    private mxq rhi;
    private com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq rjo;

    public static class kq {
        private final Runnable bob;
        private final com.bytedance.sdk.openadsdk.common.kq.oq fou;
        private final com.bytedance.sdk.openadsdk.component.reward.kq.kq kq;
        private final String oq;
        private boolean csi = false;
        private mxq rhi = null;
        private com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq rjo = null;

        public kq(com.bytedance.sdk.openadsdk.component.reward.kq.kq kqVar, String str, Runnable runnable, com.bytedance.sdk.openadsdk.common.kq.oq oqVar) {
            this.kq = kqVar;
            this.oq = str;
            this.bob = runnable;
            this.fou = oqVar;
        }

        public kq kq(boolean z2) {
            this.csi = z2;
            return this;
        }

        public kq kq(mxq mxqVar) {
            this.rhi = mxqVar;
            return this;
        }

        public kq kq(com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq interfaceC0053kq) {
            this.rjo = interfaceC0053kq;
            return this;
        }

        public suf kq() {
            if (this.kq != null) {
                if (this.bob != null) {
                    if (this.fou != null) {
                        return new suf(this);
                    }
                    throw new IllegalArgumentException("SkipResultHandler cannot be null");
                }
                throw new IllegalArgumentException("Runnable finishAction cannot be null");
            }
            throw new IllegalArgumentException("RewardFullContext cannot be null");
        }
    }

    public Runnable bob() {
        return this.bob;
    }

    public boolean csi() {
        return this.csi;
    }

    public com.bytedance.sdk.openadsdk.common.kq.oq fou() {
        return this.fou;
    }

    public com.bytedance.sdk.openadsdk.component.reward.kq.kq kq() {
        return this.kq;
    }

    public String oq() {
        return this.oq;
    }

    public mxq rhi() {
        return this.rhi;
    }

    public com.bytedance.sdk.openadsdk.common.kq.InterfaceC0053kq rjo() {
        return this.rjo;
    }

    private suf(kq kqVar) {
        this.kq = kqVar.kq;
        this.oq = kqVar.oq;
        this.bob = kqVar.bob;
        this.fou = kqVar.fou;
        this.csi = kqVar.csi;
        this.rhi = kqVar.rhi;
        this.rjo = kqVar.rjo;
    }
}
