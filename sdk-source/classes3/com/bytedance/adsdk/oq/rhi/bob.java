package com.bytedance.adsdk.oq.rhi;

import android.view.Choreographer;
import com.bytedance.adsdk.oq.rjo;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends kq implements Choreographer.FrameCallback {
    private rjo nn;
    private float oq = 1.0f;
    private boolean bob = false;
    private long fou = 0;
    private float csi = 0.0f;
    private float rhi = 0.0f;
    private int rjo = 0;
    private float syt = -2.1474836E9f;
    private float dgq = 2.1474836E9f;
    protected boolean kq = false;
    private boolean ubx = false;

    private boolean fax() {
        return nn() < 0.0f;
    }

    private float gm() {
        rjo rjoVar = this.nn;
        if (rjoVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / rjoVar.vvw()) / Math.abs(this.oq);
    }

    private void mq() {
        if (this.nn == null) {
            return;
        }
        float f = this.rhi;
        if (f < this.syt || f > this.dgq) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.syt), Float.valueOf(this.dgq), Float.valueOf(this.rhi)));
        }
    }

    public void bob(boolean z2) {
        this.ubx = z2;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        oq();
        wcx();
    }

    public void dgq() {
        bob(-nn());
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        sns();
        if (this.nn == null || !isRunning()) {
            return;
        }
        com.bytedance.adsdk.oq.csi.kq("LottieValueAnimator#doFrame");
        long j2 = this.fou;
        float fGm = (j2 != 0 ? j - j2 : 0L) / gm();
        float f = this.csi;
        if (fax()) {
            fGm = -fGm;
        }
        float f2 = f + fGm;
        boolean zBob = csi.bob(f2, nze(), mxq());
        float f3 = this.csi;
        float fOq = csi.oq(f2, nze(), mxq());
        this.csi = fOq;
        if (this.ubx) {
            fOq = (float) Math.floor(fOq);
        }
        this.rhi = fOq;
        this.fou = j;
        if (!this.ubx || this.csi != f3) {
            bob();
        }
        if (!zBob) {
            if (getRepeatCount() == -1 || this.rjo < getRepeatCount()) {
                kq();
                this.rjo++;
                if (getRepeatMode() == 2) {
                    this.bob = !this.bob;
                    dgq();
                } else {
                    float fMxq = fax() ? mxq() : nze();
                    this.csi = fMxq;
                    this.rhi = fMxq;
                }
                this.fou = j;
            } else {
                float fNze = this.oq < 0.0f ? nze() : mxq();
                this.csi = fNze;
                this.rhi = fNze;
                wcx();
                oq(fax());
            }
        }
        mq();
        com.bytedance.adsdk.oq.csi.oq("LottieValueAnimator#doFrame");
    }

    public void fou(boolean z2) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z2) {
            this.kq = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fNze;
        float fMxq;
        float fNze2;
        if (this.nn == null) {
            return 0.0f;
        }
        if (fax()) {
            fNze = mxq() - this.rhi;
            fMxq = mxq();
            fNze2 = nze();
        } else {
            fNze = this.rhi - nze();
            fMxq = mxq();
            fNze2 = nze();
        }
        return fNze / (fMxq - fNze2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(rhi());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        rjo rjoVar = this.nn;
        if (rjoVar == null) {
            return 0L;
        }
        return (long) rjoVar.csi();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.kq;
    }

    public void kq(rjo rjoVar) {
        boolean z2 = this.nn == null;
        this.nn = rjoVar;
        if (z2) {
            kq(Math.max(this.syt, rjoVar.rhi()), Math.min(this.dgq, rjoVar.rjo()));
        } else {
            kq((int) rjoVar.rhi(), (int) rjoVar.rjo());
        }
        float f = this.rhi;
        this.rhi = 0.0f;
        this.csi = 0.0f;
        kq((int) f);
        bob();
    }

    public float mxq() {
        rjo rjoVar = this.nn;
        if (rjoVar == null) {
            return 0.0f;
        }
        float f = this.dgq;
        return f == 2.1474836E9f ? rjoVar.rjo() : f;
    }

    public float nn() {
        return this.oq;
    }

    public float nze() {
        rjo rjoVar = this.nn;
        if (rjoVar == null) {
            return 0.0f;
        }
        float f = this.syt;
        return f == -2.1474836E9f ? rjoVar.rhi() : f;
    }

    public void oq(float f) {
        kq(this.syt, f);
    }

    public float rhi() {
        rjo rjoVar = this.nn;
        if (rjoVar == null) {
            return 0.0f;
        }
        return (this.rhi - rjoVar.rhi()) / (this.nn.rjo() - this.nn.rhi());
    }

    public float rjo() {
        return this.rhi;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.bob) {
            return;
        }
        this.bob = false;
        dgq();
    }

    public void sns() {
        if (isRunning()) {
            fou(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    public void suf() {
        this.kq = true;
        sns();
        this.fou = 0L;
        if (fax() && rjo() == nze()) {
            kq(mxq());
        } else if (!fax() && rjo() == mxq()) {
            kq(nze());
        }
        csi();
    }

    public void syt() {
        this.nn = null;
        this.syt = -2.1474836E9f;
        this.dgq = 2.1474836E9f;
    }

    public void ubx() {
        this.kq = true;
        kq(fax());
        kq((int) (fax() ? mxq() : nze()));
        this.fou = 0L;
        this.rjo = 0;
        sns();
    }

    public void vvw() {
        wcx();
        oq(fax());
    }

    public void wcx() {
        fou(true);
    }

    public void wki() {
        wcx();
        fou();
    }

    public void bob(float f) {
        this.oq = f;
    }

    @Override // com.bytedance.adsdk.oq.rhi.kq
    public void oq() {
        super.oq();
        oq(fax());
    }

    public void kq(float f) {
        if (this.csi == f) {
            return;
        }
        float fOq = csi.oq(f, nze(), mxq());
        this.csi = fOq;
        if (this.ubx) {
            fOq = (float) Math.floor(fOq);
        }
        this.rhi = fOq;
        this.fou = 0L;
        bob();
    }

    public void kq(int i) {
        kq(i, (int) this.dgq);
    }

    public void kq(float f, float f2) {
        if (f <= f2) {
            rjo rjoVar = this.nn;
            float fRhi = rjoVar == null ? -3.4028235E38f : rjoVar.rhi();
            rjo rjoVar2 = this.nn;
            float fRjo = rjoVar2 == null ? Float.MAX_VALUE : rjoVar2.rjo();
            float fOq = csi.oq(f, fRhi, fRjo);
            float fOq2 = csi.oq(f2, fRhi, fRjo);
            if (fOq == this.syt && fOq2 == this.dgq) {
                return;
            }
            this.syt = fOq;
            this.dgq = fOq2;
            kq((int) csi.oq(this.rhi, fOq, fOq2));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
    }
}
