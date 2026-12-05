package com.bytedance.adsdk.ugeno.kq;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt implements rjo {
    private float bob;
    private float csi;
    private float fou;
    private View kq;
    private float oq;
    private float rhi;

    public syt(View view) {
        this.kq = view;
    }

    public void bob(float f) {
        View view = this.kq;
        if (view == null) {
            return;
        }
        this.fou = f;
        view.postInvalidate();
    }

    public void csi(float f) {
        this.rhi = f;
        this.kq.postInvalidate();
    }

    public void fou(float f) {
        this.csi = f;
        this.kq.postInvalidate();
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getRipple() {
        return this.bob;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getRubIn() {
        return this.rhi;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getShine() {
        return this.fou;
    }

    @Override // com.bytedance.adsdk.ugeno.kq.rjo
    public float getStretch() {
        return this.csi;
    }

    public void kq(float f) {
        View view = this.kq;
        if (view == null) {
            return;
        }
        this.oq = f;
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    public void oq(float f) {
        View view = this.kq;
        if (view == null) {
            return;
        }
        this.bob = f;
        view.postInvalidate();
    }

    public float kq() {
        return this.oq;
    }

    public void kq(int i) {
        View view = this.kq;
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        } else if (background instanceof ColorDrawable) {
            ((ColorDrawable) background.mutate()).setColor(i);
        }
    }
}
