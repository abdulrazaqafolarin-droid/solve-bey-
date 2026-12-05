package com.bytedance.sdk.component.adexpress.rhi;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.blankj.utilcode.constant.MemoryConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nb extends FrameLayout {
    private static final int dgq = (com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq("", 0.0f, true)[1] / 2) + 1;
    private static final int nn = (com.bytedance.sdk.component.adexpress.dynamic.csi.ubx.oq("", 0.0f, true)[1] / 2) + 3;
    private float bob;
    private Drawable csi;
    private float fou;
    LinearLayout kq;
    LinearLayout oq;
    private Drawable rhi;
    private double rjo;
    private float syt;

    public nb(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.kq = new LinearLayout(getContext());
        this.oq = new LinearLayout(getContext());
        this.kq.setOrientation(0);
        this.kq.setGravity(8388611);
        this.oq.setOrientation(0);
        this.oq.setGravity(8388611);
        this.csi = com.bytedance.sdk.component.utils.uml.bob(context, "tt_star_thick");
        this.rhi = com.bytedance.sdk.component.utils.uml.bob(context, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) this.bob, (int) this.fou));
        imageView.setPadding(1, dgq, 1, nn);
        return imageView;
    }

    public Drawable getStarEmptyDrawable() {
        return this.csi;
    }

    public Drawable getStarFillDrawable() {
        return this.rhi;
    }

    public void kq(double d, int i, int i2, int i3) {
        float f = i2;
        this.bob = (int) com.bytedance.sdk.component.adexpress.fou.rjo.bob(getContext(), f);
        this.fou = (int) com.bytedance.sdk.component.adexpress.fou.rjo.bob(getContext(), f);
        this.rjo = d;
        this.syt = i3;
        removeAllViews();
        for (int i4 = 0; i4 < 5; i4++) {
            ImageView starImageView = getStarImageView();
            starImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            starImageView.setImageDrawable(getStarFillDrawable());
            this.oq.addView(starImageView);
        }
        for (int i5 = 0; i5 < 5; i5++) {
            ImageView starImageView2 = getStarImageView();
            starImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            starImageView2.setImageDrawable(getStarEmptyDrawable());
            this.kq.addView(starImageView2);
        }
        addView(this.kq);
        addView(this.oq);
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.kq.measure(i, i2);
        double d = this.rjo;
        float f = this.bob;
        this.oq.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) d) * f) + 1.0f)) + (((double) (f - 2.0f)) * (d - ((double) ((int) d))))), MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec(this.kq.getMeasuredHeight(), MemoryConstants.GB));
        if (this.syt > 0.0f) {
            LinearLayout linearLayout = this.kq;
            linearLayout.setPadding(0, ((int) (linearLayout.getMeasuredHeight() - this.syt)) / 2, 0, 0);
            this.oq.setPadding(0, ((int) (this.kq.getMeasuredHeight() - this.syt)) / 2, 0, 0);
        }
    }
}
