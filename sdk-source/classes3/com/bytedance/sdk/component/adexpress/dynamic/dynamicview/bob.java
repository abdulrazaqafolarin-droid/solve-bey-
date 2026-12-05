package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends rhi {
    private int fax;
    private Runnable jhe;
    ObjectAnimator kq;
    private boolean mq;
    ObjectAnimator oq;

    public bob(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context, dynamicRootView, sytVar);
        this.fax = 0;
        this.mq = false;
        this.jhe = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bob.1
            @Override // java.lang.Runnable
            public void run() {
                bob.this.kq();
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
        if (childAt2 == null) {
            return;
        }
        int i = this.fax;
        if (i == 0) {
            this.mq = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.fax + 1)).getChildCount() <= 0) {
            this.mq = true;
            childAt = getChildAt(this.fax - 1);
            this.kq = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.rjo + getChildAt(this.fax).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.fax + 1);
            this.kq = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.rjo + getChildAt(this.fax).getWidth())) / 2);
        }
        if (childAt == null) {
            return;
        }
        this.kq.setInterpolator(new LinearInterpolator());
        this.kq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bob.2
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
            this.oq = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.rjo + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.oq = ObjectAnimator.ofFloat(childAt, "translationX", (this.rjo + childAt.getWidth()) / 2, 0.0f);
        }
        this.oq.setInterpolator(new LinearInterpolator());
        this.oq.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bob.3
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
            this.fax++;
        }
        postDelayed(this.jhe, 2000L);
    }
}
