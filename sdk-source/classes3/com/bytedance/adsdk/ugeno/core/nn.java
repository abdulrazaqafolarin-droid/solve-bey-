package com.bytedance.adsdk.ugeno.core;

import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    private AnimatorSet bob = new AnimatorSet();
    private int csi;
    private View fou;
    Paint kq;
    private kq oq;
    private int rhi;
    private String rjo;

    public nn(View view, kq kqVar) {
        this.fou = view;
        this.oq = kqVar;
        Paint paint = new Paint();
        this.kq = paint;
        paint.setAntiAlias(true);
    }

    public void oq() {
        AnimatorSet animatorSet = this.bob;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public void kq() {
        ArrayList arrayList = new ArrayList();
        List<kq.C0014kq> listBob = this.oq.bob();
        if (listBob == null || listBob.size() <= 0) {
            return;
        }
        for (kq.C0014kq c0014kq : listBob) {
            if (c0014kq != null) {
                ObjectAnimator objectAnimator = new ObjectAnimator();
                objectAnimator.setDuration(c0014kq.kq());
                if (TextUtils.equals(c0014kq.csi(), "translateX")) {
                    objectAnimator.setPropertyName("translationX");
                } else if (TextUtils.equals(c0014kq.csi(), "translateY")) {
                    objectAnimator.setPropertyName("translationY");
                } else {
                    objectAnimator.setPropertyName(c0014kq.csi());
                }
                objectAnimator.setStartDelay(c0014kq.fou());
                objectAnimator.setTarget(this.fou);
                if (TextUtils.equals(c0014kq.csi(), "backgroundColor")) {
                    objectAnimator.setIntValues((int) c0014kq.rhi(), (int) c0014kq.rjo());
                    Log.d("UGenAnimation", "playAnimation: from = " + c0014kq.rhi() + "; to=" + c0014kq.rjo());
                } else {
                    objectAnimator.setFloatValues(c0014kq.rhi(), c0014kq.rjo());
                }
                int iOq = (int) this.oq.oq();
                if (iOq != 0) {
                    objectAnimator.setRepeatCount(iOq);
                } else {
                    objectAnimator.setRepeatCount((int) c0014kq.oq());
                }
                if (TextUtils.equals(c0014kq.csi(), "backgroundColor")) {
                    objectAnimator.setEvaluator(new ArgbEvaluator());
                }
                String strRhi = this.oq.rhi();
                if (TextUtils.isEmpty(strRhi)) {
                    strRhi = c0014kq.bob();
                }
                if (TextUtils.equals(strRhi, "reverse")) {
                    objectAnimator.setRepeatMode(2);
                } else {
                    objectAnimator.setRepeatMode(1);
                }
                if (c0014kq.syt() != null && c0014kq.syt().length > 0) {
                    objectAnimator.setFloatValues(c0014kq.syt());
                }
                if (TextUtils.equals(c0014kq.csi(), "rotationX")) {
                    this.fou.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.core.nn.1
                        @Override // java.lang.Runnable
                        public void run() {
                            nn.this.fou.setPivotX(nn.this.fou.getWidth() / 2.0f);
                            nn.this.fou.setPivotY(nn.this.fou.getHeight());
                        }
                    });
                }
                if (TextUtils.equals(c0014kq.csi(), "ripple")) {
                    this.rjo = c0014kq.nn();
                }
                String strDgq = c0014kq.dgq();
                strDgq.hashCode();
                switch (strDgq) {
                    case "accelerate":
                        objectAnimator.setInterpolator(new AccelerateInterpolator());
                        break;
                    case "decelerate":
                        objectAnimator.setInterpolator(new DecelerateInterpolator());
                        break;
                    case "linear":
                    case "standard":
                        objectAnimator.setInterpolator(new LinearInterpolator());
                        break;
                    case "accelerateDecelerate":
                        objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                        break;
                }
                arrayList.add(objectAnimator);
            }
        }
        if (this.oq.fou() != 0) {
            this.bob.setDuration(this.oq.fou());
        }
        this.bob.setStartDelay(this.oq.csi());
        if (TextUtils.equals(this.oq.kq(), "sequentially")) {
            this.bob.playSequentially(arrayList);
        } else {
            this.bob.playTogether(arrayList);
        }
        this.bob.start();
    }

    public void kq(Canvas canvas, IAnimation iAnimation) {
        try {
            if (iAnimation.getRipple() == 0.0f || TextUtils.isEmpty(this.rjo)) {
                return;
            }
            this.kq.setColor(com.bytedance.adsdk.ugeno.rjo.kq.kq(this.rjo));
            this.kq.setAlpha(90);
            ((ViewGroup) this.fou.getParent()).setClipChildren(true);
            int i = this.csi;
            int i2 = this.rhi;
            canvas.drawCircle(i, i2, Math.min(i, i2) * 2 * iAnimation.getRipple(), this.kq);
        } catch (Throwable th) {
            Log.d("UGenAnimation", "ripple animation error " + th.getMessage());
        }
    }

    public void kq(int i, int i2) {
        this.csi = i / 2;
        this.rhi = i2 / 2;
    }
}
