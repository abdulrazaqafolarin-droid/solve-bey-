package com.bytedance.adsdk.ugeno.dgq.csi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bytedance.adsdk.ugeno.fou;
import com.bytedance.adsdk.ugeno.rjo.syt;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends FrameLayout {
    private double bob;
    private LinearLayout csi;
    private float fou;
    private float kq;
    private float oq;
    private LinearLayout rhi;
    private Context rjo;
    private fou syt;

    public kq(Context context) {
        super(context);
        this.rjo = context;
        this.csi = new LinearLayout(context);
        this.rhi = new LinearLayout(context);
        this.csi.setOrientation(0);
        this.csi.setGravity(8388611);
        this.rhi.setOrientation(0);
        this.rhi.setGravity(8388611);
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.kq, (int) this.oq);
        float f = this.fou;
        layoutParams.leftMargin = (int) f;
        layoutParams.topMargin = 0;
        layoutParams.rightMargin = (int) f;
        layoutParams.bottomMargin = 1;
        imageView.setLayoutParams(layoutParams);
        return imageView;
    }

    public void kq(double d, int i, int i2, float f, int i3) {
        removeAllViews();
        this.csi.removeAllViews();
        this.rhi.removeAllViews();
        this.kq = (int) syt.kq(this.rjo, f);
        this.oq = (int) syt.kq(this.rjo, f);
        this.bob = d;
        this.fou = i3;
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setImageResource(com.bytedance.adsdk.ugeno.rjo.fou.oq(this.rjo, "tt_ugen_rating_star"));
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            this.rhi.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageResource(com.bytedance.adsdk.ugeno.rjo.fou.oq(this.rjo, "tt_ugen_rating_star"));
            starImageView2.setColorFilter(i2);
            this.csi.addView(starImageView2);
        }
        addView(this.csi);
        addView(this.rhi);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        fou fouVar = this.syt;
        if (fouVar != null) {
            fouVar.rjo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        fou fouVar = this.syt;
        if (fouVar != null) {
            fouVar.syt();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        fou fouVar = this.syt;
        if (fouVar != null) {
            fouVar.kq(i, i2, i3, i4);
        }
        super.onLayout(z2, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        fou fouVar = this.syt;
        if (fouVar != null) {
            fouVar.kq(i, i2);
        }
        super.onMeasure(i, i2);
        this.csi.measure(i, i2);
        double dFloor = Math.floor(this.bob);
        float f = this.fou;
        float f2 = this.kq;
        this.rhi.measure(View.MeasureSpec.makeMeasureSpec((int) ((((double) (f + f + f2)) * dFloor) + ((double) f) + ((this.bob - dFloor) * ((double) f2))), MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec(this.csi.getMeasuredHeight(), MemoryConstants.GB));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        fou fouVar = this.syt;
        if (fouVar != null) {
            fouVar.oq(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    public void kq(fou fouVar) {
        this.syt = fouVar;
    }
}
