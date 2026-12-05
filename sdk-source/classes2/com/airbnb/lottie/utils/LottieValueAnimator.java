package com.airbnb.lottie.utils;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieComposition;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {

    @Nullable
    public LottieComposition l;
    public float d = 1.0f;
    public boolean e = false;
    public long f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f612g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f613h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f614i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f615j = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f616k = 2.1474836E9f;

    @VisibleForTesting
    protected boolean running = false;
    public boolean m = false;

    @Override // com.airbnb.lottie.utils.BaseLottieAnimator
    public void a() {
        super.a();
        b(k());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        a();
        removeFrameCallback();
    }

    public void clearComposition() {
        this.l = null;
        this.f615j = -2.1474836E9f;
        this.f616k = 2.1474836E9f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j2) {
        postFrameCallback();
        if (this.l == null || !isRunning()) {
            return;
        }
        L.beginSection("LottieValueAnimator#doFrame");
        long j3 = this.f;
        float fJ = (j3 != 0 ? j2 - j3 : 0L) / j();
        float f = this.f612g;
        if (k()) {
            fJ = -fJ;
        }
        float f2 = f + fJ;
        boolean zContains = MiscUtils.contains(f2, getMinFrame(), getMaxFrame());
        float f3 = this.f612g;
        float fClamp = MiscUtils.clamp(f2, getMinFrame(), getMaxFrame());
        this.f612g = fClamp;
        if (this.m) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.f613h = fClamp;
        this.f = j2;
        if (!this.m || this.f612g != f3) {
            i();
        }
        if (!zContains) {
            if (getRepeatCount() == -1 || this.f614i < getRepeatCount()) {
                e();
                this.f614i++;
                if (getRepeatMode() == 2) {
                    this.e = !this.e;
                    reverseAnimationSpeed();
                } else {
                    float maxFrame = k() ? getMaxFrame() : getMinFrame();
                    this.f612g = maxFrame;
                    this.f613h = maxFrame;
                }
                this.f = j2;
            } else {
                float minFrame = this.d < 0.0f ? getMinFrame() : getMaxFrame();
                this.f612g = minFrame;
                this.f613h = minFrame;
                removeFrameCallback();
                b(k());
            }
        }
        l();
        L.endSection("LottieValueAnimator#doFrame");
    }

    @MainThread
    public void endAnimation() {
        removeFrameCallback();
        b(k());
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float minFrame;
        float maxFrame;
        float minFrame2;
        if (this.l == null) {
            return 0.0f;
        }
        if (k()) {
            minFrame = getMaxFrame() - this.f613h;
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        } else {
            minFrame = this.f613h - getMinFrame();
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        }
        return minFrame / (maxFrame - minFrame2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(getAnimatedValueAbsolute());
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float getAnimatedValueAbsolute() {
        LottieComposition lottieComposition = this.l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.f613h - lottieComposition.getStartFrame()) / (this.l.getEndFrame() - this.l.getStartFrame());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        LottieComposition lottieComposition = this.l;
        if (lottieComposition == null) {
            return 0L;
        }
        return (long) lottieComposition.getDuration();
    }

    public float getFrame() {
        return this.f613h;
    }

    public float getMaxFrame() {
        LottieComposition lottieComposition = this.l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.f616k;
        return f == 2.1474836E9f ? lottieComposition.getEndFrame() : f;
    }

    public float getMinFrame() {
        LottieComposition lottieComposition = this.l;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.f615j;
        return f == -2.1474836E9f ? lottieComposition.getStartFrame() : f;
    }

    public float getSpeed() {
        return this.d;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.running;
    }

    public final float j() {
        LottieComposition lottieComposition = this.l;
        if (lottieComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / lottieComposition.getFrameRate()) / Math.abs(this.d);
    }

    public final boolean k() {
        return getSpeed() < 0.0f;
    }

    public final void l() {
        if (this.l == null) {
            return;
        }
        float f = this.f613h;
        if (f < this.f615j || f > this.f616k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f615j), Float.valueOf(this.f616k), Float.valueOf(this.f613h)));
        }
    }

    @MainThread
    public void pauseAnimation() {
        removeFrameCallback();
        c();
    }

    @MainThread
    public void playAnimation() {
        this.running = true;
        g(k());
        setFrame((int) (k() ? getMaxFrame() : getMinFrame()));
        this.f = 0L;
        this.f614i = 0;
        postFrameCallback();
    }

    public void postFrameCallback() {
        if (isRunning()) {
            removeFrameCallback(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void removeFrameCallback() {
        removeFrameCallback(true);
    }

    @MainThread
    public void resumeAnimation() {
        this.running = true;
        postFrameCallback();
        this.f = 0L;
        if (k() && getFrame() == getMinFrame()) {
            setFrame(getMaxFrame());
        } else if (!k() && getFrame() == getMaxFrame()) {
            setFrame(getMinFrame());
        }
        f();
    }

    public void reverseAnimationSpeed() {
        setSpeed(-getSpeed());
    }

    public void setComposition(LottieComposition lottieComposition) {
        boolean z = this.l == null;
        this.l = lottieComposition;
        if (z) {
            setMinAndMaxFrames(Math.max(this.f615j, lottieComposition.getStartFrame()), Math.min(this.f616k, lottieComposition.getEndFrame()));
        } else {
            setMinAndMaxFrames((int) lottieComposition.getStartFrame(), (int) lottieComposition.getEndFrame());
        }
        float f = this.f613h;
        this.f613h = 0.0f;
        this.f612g = 0.0f;
        setFrame((int) f);
        i();
    }

    public void setFrame(float f) {
        if (this.f612g == f) {
            return;
        }
        float fClamp = MiscUtils.clamp(f, getMinFrame(), getMaxFrame());
        this.f612g = fClamp;
        if (this.m) {
            fClamp = (float) Math.floor(fClamp);
        }
        this.f613h = fClamp;
        this.f = 0L;
        i();
    }

    public void setMaxFrame(float f) {
        setMinAndMaxFrames(this.f615j, f);
    }

    public void setMinAndMaxFrames(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        LottieComposition lottieComposition = this.l;
        float startFrame = lottieComposition == null ? -3.4028235E38f : lottieComposition.getStartFrame();
        LottieComposition lottieComposition2 = this.l;
        float endFrame = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.getEndFrame();
        float fClamp = MiscUtils.clamp(f, startFrame, endFrame);
        float fClamp2 = MiscUtils.clamp(f2, startFrame, endFrame);
        if (fClamp == this.f615j && fClamp2 == this.f616k) {
            return;
        }
        this.f615j = fClamp;
        this.f616k = fClamp2;
        setFrame((int) MiscUtils.clamp(this.f613h, fClamp, fClamp2));
    }

    public void setMinFrame(int i2) {
        setMinAndMaxFrames(i2, (int) this.f616k);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i2) {
        super.setRepeatMode(i2);
        if (i2 == 2 || !this.e) {
            return;
        }
        this.e = false;
        reverseAnimationSpeed();
    }

    public void setSpeed(float f) {
        this.d = f;
    }

    public void setUseCompositionFrameRate(boolean z) {
        this.m = z;
    }

    @MainThread
    public void removeFrameCallback(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.running = false;
        }
    }
}
