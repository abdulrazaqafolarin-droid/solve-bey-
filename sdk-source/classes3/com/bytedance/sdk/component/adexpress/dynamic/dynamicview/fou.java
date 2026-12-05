package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends rhi {
    private int fax;
    ObjectAnimator kq;
    private Runnable mq;
    ObjectAnimator oq;

    public fou(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.fax = 0;
        this.mq = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fou.1
            @Override // java.lang.Runnable
            public void run() {
                fou.this.kq();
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
        postDelayed(this.mq, 2500L);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xn
    public void oq() {
        removeCallbacks(this.mq);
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
        final View childAt = getChildAt(this.fax);
        final View childAt2 = getChildAt((this.fax + 1) % getChildCount());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.syt + getChildAt(this.fax).getHeight())) / 2);
        this.kq = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.kq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fou.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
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
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.syt + childAt2.getHeight()) / 2, 0.0f);
        this.oq = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        this.oq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fou.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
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
        int i = this.fax + 1;
        this.fax = i;
        this.fax = i % getChildCount();
        postDelayed(this.mq, 2000L);
    }
}
