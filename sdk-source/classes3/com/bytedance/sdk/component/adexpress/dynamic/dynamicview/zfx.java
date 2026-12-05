package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class zfx extends rhi {
    private int fax;
    private Runnable jhe;
    ObjectAnimator kq;
    private boolean mq;
    ObjectAnimator oq;

    public zfx(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.fax = 0;
        this.mq = false;
        this.jhe = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zfx.1
            @Override // java.lang.Runnable
            public void run() {
                zfx.this.kq();
            }
        };
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rhi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.syt - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.jhe, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xn
    public void oq() {
        removeCallbacks(this.jhe);
        ObjectAnimator objectAnimator = this.kq;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.kq.cancel();
        }
        ObjectAnimator objectAnimator2 = this.oq;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.oq.cancel();
        }
        super.oq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq() {
        final View childAt;
        final View childAt2 = getChildAt(this.fax);
        int i = this.fax;
        if (i == 0) {
            this.mq = false;
        }
        boolean z2 = i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.fax + 1)).getChildCount() <= 0;
        if (this.wki.nn().csi().kq() || !z2) {
            View childAt3 = z2 ? getChildAt((this.fax + 2) % getChildCount()) : getChildAt((this.fax + 1) % getChildCount());
            this.kq = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (-(this.syt + getChildAt(this.fax).getHeight())) / 2);
            if (z2) {
                this.fax++;
            }
            childAt = childAt3;
        } else {
            this.mq = true;
            childAt = getChildAt(this.fax - 1);
            this.kq = ObjectAnimator.ofFloat(childAt2, "translationY", 0.0f, (this.syt + getChildAt(this.fax).getHeight()) / 2);
        }
        this.kq.setInterpolator(new LinearInterpolator());
        this.kq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zfx.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        if (this.mq) {
            this.oq = ObjectAnimator.ofFloat(childAt, "translationY", (-(this.syt + childAt.getHeight())) / 2, 0.0f);
        } else {
            this.oq = ObjectAnimator.ofFloat(childAt, "translationY", (this.syt + childAt.getHeight()) / 2, 0.0f);
        }
        this.oq.setInterpolator(new LinearInterpolator());
        this.oq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.zfx.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
        this.kq.setDuration(500L);
        this.oq.setDuration(500L);
        this.kq.start();
        this.oq.start();
        if (this.mq) {
            this.fax--;
        } else {
            int i2 = this.fax + 1;
            this.fax = i2;
            this.fax = i2 % getChildCount();
        }
        postDelayed(this.jhe, 3000L);
    }
}
