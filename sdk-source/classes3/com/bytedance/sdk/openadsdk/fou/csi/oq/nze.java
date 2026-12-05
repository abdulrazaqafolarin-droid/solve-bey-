package com.bytedance.sdk.openadsdk.fou.csi.oq;

import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nze {
    private int bob;
    private uml csi;
    private com.bykv.vk.openvk.kq.kq.kq.bob.bob fou;
    private long kq;
    private String oq;

    public static class kq {
        private boolean csi;
        private int dgq;
        private boolean fou;
        private int nn;
        private com.bykv.vk.openvk.kq.kq.kq.bob.kq suf;
        private int syt;
        private int ubx;
        private int vvw;
        private long kq = 0;
        private long oq = 0;
        private long bob = 0;
        private long rhi = 0;
        private boolean rjo = false;
        private boolean wki = false;

        private void mxq() {
            long j = this.bob;
            if (j > 0) {
                long j2 = this.kq;
                if (j2 > j) {
                    long j3 = j2 % j;
                    this.kq = j3;
                    if (j3 == 0) {
                        this.kq = j;
                    }
                }
            }
        }

        public long bob() {
            return this.oq;
        }

        public int csi() {
            return this.syt;
        }

        public int dgq() {
            return this.ubx;
        }

        public long fou() {
            return this.bob;
        }

        public long kq() {
            return this.rhi;
        }

        public int nn() {
            return this.vvw;
        }

        public boolean nze() {
            return this.csi;
        }

        public long oq() {
            return this.kq;
        }

        public int rhi() {
            return this.dgq;
        }

        public int rjo() {
            long j = this.bob;
            if (j <= 0) {
                return 0;
            }
            return Math.min((int) ((this.kq * 100) / j), 100);
        }

        public boolean suf() {
            return this.fou;
        }

        public int syt() {
            return this.nn;
        }

        public boolean ubx() {
            return this.wki;
        }

        public boolean vvw() {
            return this.rjo;
        }

        public com.bykv.vk.openvk.kq.kq.kq.bob.kq wki() {
            return this.suf;
        }

        public void bob(long j) {
            this.oq = j;
        }

        public void fou(long j) {
            this.bob = j;
            mxq();
        }

        public void kq(long j) {
            this.rhi = j;
        }

        public void oq(long j) {
            this.kq = j;
            mxq();
        }

        public void bob(int i) {
            this.nn = i;
        }

        public void kq(int i) {
            this.syt = i;
        }

        public void bob(boolean z2) {
            this.csi = z2;
        }

        public void fou(int i) {
            this.vvw = i;
        }

        public void kq(boolean z2) {
            this.rjo = z2;
        }

        public void oq(int i) {
            this.dgq = i;
        }

        public void kq(com.bykv.vk.openvk.kq.kq.kq.bob.kq kqVar) {
            this.suf = kqVar;
        }

        public void oq(boolean z2) {
            this.fou = z2;
        }
    }

    public nze(long j, String str, int i, com.bykv.vk.openvk.kq.kq.kq.bob.bob bobVar, uml umlVar) {
        this.kq = j;
        this.oq = str;
        this.bob = i;
        this.fou = bobVar;
        this.csi = umlVar;
    }

    public int bob() {
        return this.bob;
    }

    public uml csi() {
        return this.csi;
    }

    public com.bykv.vk.openvk.kq.kq.kq.bob.bob fou() {
        return this.fou;
    }

    public long kq() {
        return this.kq;
    }

    public String oq() {
        return this.oq;
    }
}
