package com.bytedance.adsdk.oq.rhi;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class kq extends ValueAnimator {
    private final Set<ValueAnimator.AnimatorUpdateListener> kq = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorListener> oq = new CopyOnWriteArraySet();
    private final Set<Animator.AnimatorPauseListener> bob = new CopyOnWriteArraySet();

    @Override // android.animation.Animator
    public void addListener(Animator.AnimatorListener animatorListener) {
        this.oq.add(animatorListener);
    }

    @Override // android.animation.Animator
    public void addPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.bob.add(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void addUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.kq.add(animatorUpdateListener);
    }

    public void bob() {
        Iterator<ValueAnimator.AnimatorUpdateListener> it = this.kq.iterator();
        while (it.hasNext()) {
            it.next().onAnimationUpdate(this);
        }
    }

    public void csi() {
        Iterator<Animator.AnimatorPauseListener> it = this.bob.iterator();
        while (it.hasNext()) {
            it.next().onAnimationResume(this);
        }
    }

    public void fou() {
        Iterator<Animator.AnimatorPauseListener> it = this.bob.iterator();
        while (it.hasNext()) {
            it.next().onAnimationPause(this);
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getStartDelay() {
        throw new UnsupportedOperationException("LottieAnimator does not support getStartDelay.");
    }

    public void kq(boolean z2) {
        Iterator<Animator.AnimatorListener> it = this.oq.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this, z2);
        }
    }

    public void oq(boolean z2) {
        Iterator<Animator.AnimatorListener> it = this.oq.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this, z2);
        }
    }

    @Override // android.animation.Animator
    public void removeAllListeners() {
        this.oq.clear();
    }

    @Override // android.animation.ValueAnimator
    public void removeAllUpdateListeners() {
        this.kq.clear();
    }

    @Override // android.animation.Animator
    public void removeListener(Animator.AnimatorListener animatorListener) {
        this.oq.remove(animatorListener);
    }

    @Override // android.animation.Animator
    public void removePauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.bob.remove(animatorPauseListener);
    }

    @Override // android.animation.ValueAnimator
    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.kq.remove(animatorUpdateListener);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator timeInterpolator) {
        throw new UnsupportedOperationException("LottieAnimator does not support setInterpolator.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void setStartDelay(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setStartDelay.");
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public ValueAnimator setDuration(long j) {
        throw new UnsupportedOperationException("LottieAnimator does not support setDuration.");
    }

    public void kq() {
        Iterator<Animator.AnimatorListener> it = this.oq.iterator();
        while (it.hasNext()) {
            it.next().onAnimationRepeat(this);
        }
    }

    public void oq() {
        Iterator<Animator.AnimatorListener> it = this.oq.iterator();
        while (it.hasNext()) {
            it.next().onAnimationCancel(this);
        }
    }
}
