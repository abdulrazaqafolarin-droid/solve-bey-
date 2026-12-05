package com.bytedance.sdk.openadsdk.component.reward.kq;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.ha;
import com.bytedance.sdk.openadsdk.core.model.uml;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class suf {
    private final Context bob;
    private final kq csi;
    private final int fou;
    com.bytedance.sdk.openadsdk.core.widget.syt kq;
    private final uml oq;
    private com.bytedance.sdk.openadsdk.core.widget.rjo rhi;
    private AnimatorSet rjo;

    public suf(kq kqVar) {
        this.bob = kqVar.bss;
        this.oq = kqVar.oq;
        this.fou = kqVar.oxe;
        this.csi = kqVar;
    }

    public void bob() {
        AnimatorSet animatorSet = this.rjo;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public View fou() {
        return this.rhi;
    }

    public void kq() {
        try {
            if (ha.bob(this.oq)) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.widget.rjo rjoVar = new com.bytedance.sdk.openadsdk.core.widget.rjo(this.bob);
            this.rhi = rjoVar;
            this.kq = rjoVar.getLoadingProgressBar();
            com.bytedance.sdk.openadsdk.core.rhi.syt downloadButton = this.rhi.getDownloadButton();
            if (downloadButton != null) {
                downloadButton.setOnClickListener(this.csi.ebt.csi());
            }
            this.rhi.kq(this.oq, this.fou);
        } catch (Throwable unused) {
        }
    }

    public void oq() {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, 80);
        valueAnimatorOfInt.setDuration(2000L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.suf.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.syt sytVar = suf.this.kq;
                if (sytVar != null) {
                    sytVar.setProgress(iIntValue);
                }
            }
        });
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(81, 99);
        valueAnimatorOfInt2.setDuration(3000L);
        valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.kq.suf.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                com.bytedance.sdk.openadsdk.core.widget.syt sytVar = suf.this.kq;
                if (sytVar != null) {
                    sytVar.setProgress(iIntValue);
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.rjo = animatorSet;
        animatorSet.play(valueAnimatorOfInt).before(valueAnimatorOfInt2);
        this.rjo.start();
    }
}
