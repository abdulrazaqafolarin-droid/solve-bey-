package com.bytedance.sdk.component.adexpress.rhi;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class syt extends jhe {
    private ImageView bob;
    private int csi;
    private ImageView fou;
    private TextView kq;
    private ImageView oq;
    private AnimatorSet rhi;

    public syt(Context context) {
        super(context);
        this.rhi = new AnimatorSet();
        oq(context);
    }

    private void fou() {
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "alphaColor", 0, 60);
        objectAnimatorOfInt.setInterpolator(new LinearInterpolator());
        objectAnimatorOfInt.setDuration(2000L);
        objectAnimatorOfInt.setRepeatCount(-1);
        objectAnimatorOfInt.start();
    }

    private void oq(Context context) {
        addView(com.bytedance.sdk.component.adexpress.bob.kq.oq(context));
        this.oq = (ImageView) findViewById(2097610751);
        this.bob = (ImageView) findViewById(2097610750);
        this.fou = (ImageView) findViewById(2097610749);
        this.kq = (TextView) findViewById(2097610748);
    }

    public float getAlphaColor() {
        return this.csi;
    }

    @Override // com.bytedance.sdk.component.adexpress.rhi.jhe
    public void kq(Context context) {
    }

    public void setAlphaColor(int i) {
        if (i < 0 || i > 60) {
            return;
        }
        int i2 = i + 195;
        ImageView imageView = this.fou;
        int iRgb = Color.rgb(i2, i2, i2);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageView.setColorFilter(iRgb, mode);
        int i3 = ((i + 20) % 60) + 195;
        this.bob.setColorFilter(Color.rgb(i3, i3, i3), mode);
        int i4 = ((i + 40) % 60) + 195;
        this.oq.setColorFilter(Color.rgb(i4, i4, i4), mode);
    }

    public void setButtonText(String str) {
        if (this.kq == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.kq.setText(str);
    }

    @Override // com.bytedance.sdk.component.adexpress.rhi.jhe
    public void kq() {
        fou();
    }

    @Override // com.bytedance.sdk.component.adexpress.rhi.jhe
    public void oq() {
        this.rhi.cancel();
    }
}
