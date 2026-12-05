package com.bytedance.sdk.openadsdk.component.dgq;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.model.uml;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.mxq;
import com.bytedance.sdk.openadsdk.core.widget.sns;
import com.bytedance.sdk.openadsdk.utils.bss;
import com.bytedance.sdk.openadsdk.utils.ubx;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou extends bob {
    private final com.bytedance.sdk.openadsdk.core.rhi.fou mxq;
    private final com.bytedance.sdk.openadsdk.core.rhi.syt nze;
    private final com.bytedance.sdk.openadsdk.core.rhi.csi sns;
    private final mxq suf;
    private final com.bytedance.sdk.openadsdk.core.rhi.bob wki;

    public fou(Context context, uml umlVar) {
        super(context);
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int iOq = bss.oq(context, 8.0f);
        int iOq2 = bss.oq(context, 9.0f);
        int iOq3 = bss.oq(context, 10.0f);
        int iOq4 = bss.oq(context, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.bob bobVar = new com.bytedance.sdk.openadsdk.core.widget.bob(context);
        this.vvw = bobVar;
        bobVar.setPadding(iOq2, 0, iOq2, 0);
        this.vvw.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(bss.oq(context, 32.0f), bss.oq(context, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, iOq3, iOq3);
        this.vvw.setLayoutParams(layoutParams);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar2 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        this.wki = bobVar2;
        bobVar2.setBackgroundColor(-1);
        bobVar2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, bss.oq(context, 107.0f));
        layoutParams2.addRule(12);
        bobVar2.setLayoutParams(layoutParams2);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar.setOrientation(0);
        csiVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        csiVar.setLayoutParams(layoutParams3);
        bobVar2.addView(csiVar);
        sns snsVar = new sns(context);
        this.rhi = snsVar;
        snsVar.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(iOq4, iOq4);
        layoutParams4.rightMargin = iOq;
        layoutParams4.setMarginEnd(iOq);
        this.rhi.setLayoutParams(layoutParams4);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.rjo = sytVar;
        sytVar.setId(520093761);
        this.rjo.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar2 = this.rjo;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        sytVar2.setEllipsize(truncateAt);
        this.rjo.setMaxLines(2);
        this.rjo.setTextColor(Color.parseColor("#161823"));
        this.rjo.setTextSize(30.0f);
        csiVar.addView(this.rhi);
        csiVar.addView(this.rjo);
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar3 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, bobVar2.getId());
        layoutParams5.addRule(10);
        bobVar3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        this.kq = fouVar;
        fouVar.setId(520093754);
        this.kq.setScaleType(ImageView.ScaleType.CENTER_CROP);
        bobVar3.addView(this.kq, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.bob bobVar4 = new com.bytedance.sdk.openadsdk.core.rhi.bob(context);
        this.oq = bobVar4;
        bobVar4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        bobVar3.addView(this.oq, layoutParams6);
        com.bytedance.sdk.openadsdk.core.rhi.fou fouVar2 = new com.bytedance.sdk.openadsdk.core.rhi.fou(context);
        this.bob = fouVar2;
        fouVar2.setId(520093756);
        bobVar3.addView(this.bob, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar3 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.csi = sytVar3;
        sytVar3.setId(520093717);
        this.csi.setBackground(ubx.kq(context, Color.parseColor("#b3000000"), 24));
        this.csi.setEllipsize(truncateAt);
        this.csi.setGravity(17);
        this.csi.setSingleLine(true);
        this.csi.setText(com.bytedance.sdk.component.utils.uml.kq(context, "tt_video_download_apk"));
        this.csi.setTextColor(-1);
        this.csi.setTextSize(1, 16.0f);
        this.csi.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(bss.oq(context, 236.0f), bss.oq(context, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = bss.oq(context, 32.0f);
        bobVar3.addView(this.csi, layoutParams7);
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar2 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        this.sns = csiVar2;
        csiVar2.setOrientation(0);
        csiVar2.setGravity(16);
        csiVar2.setBackground(new kq(context));
        csiVar2.setPadding(bss.oq(context, 16.0f), bss.oq(context, 8.0f), bss.oq(context, 16.0f), bss.oq(context, 8.0f));
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(10);
        layoutParams8.topMargin = bss.oq(context, 90.0f);
        csiVar2.setLayoutParams(layoutParams8);
        sns snsVar2 = new sns(context);
        this.mxq = snsVar2;
        csiVar2.addView(snsVar2, new LinearLayout.LayoutParams(bss.oq(context, 36.0f), bss.oq(context, 36.0f)));
        com.bytedance.sdk.openadsdk.core.rhi.csi csiVar3 = new com.bytedance.sdk.openadsdk.core.rhi.csi(context);
        csiVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams9.leftMargin = bss.oq(context, 8.0f);
        csiVar2.addView(csiVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.rhi.syt sytVar4 = new com.bytedance.sdk.openadsdk.core.rhi.syt(context);
        this.nze = sytVar4;
        sytVar4.setTextColor(-1);
        csiVar3.addView(sytVar4, new LinearLayout.LayoutParams(-2, -2));
        mxq mxqVar = new mxq(context, true);
        this.suf = mxqVar;
        csiVar3.addView(mxqVar, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, umlVar);
        this.fou = pAGLogoViewCreatePAGLogoViewByMaterial;
        pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, bss.oq(context, 14.0f));
        layoutParams10.gravity = 83;
        bobVar3.addView(this.fou, layoutParams10);
        addView(bobVar3);
        addView(this.vvw);
        addView(bobVar2);
        addView(this.syt);
        addView(csiVar2);
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public com.bytedance.sdk.openadsdk.core.rhi.fou getAdIconView() {
        return this.mxq;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public com.bytedance.sdk.openadsdk.core.rhi.syt getAdTitleTextView() {
        return this.nze;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public com.bytedance.sdk.openadsdk.core.rhi.csi getOverlayLayout() {
        return this.sns;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public mxq getScoreBar() {
        return this.suf;
    }

    @Override // com.bytedance.sdk.openadsdk.component.dgq.bob
    public View getUserInfo() {
        return this.wki;
    }

    public static final class kq extends Drawable {
        private static final int csi = Color.parseColor("#b0000000");
        private static final int rhi = Color.parseColor("#40000000");
        private final boolean fou;
        private final RectF kq = new RectF();
        private final Paint oq = new Paint();
        private final Path bob = new Path();

        public kq(Context context) {
            this.fou = com.bytedance.sdk.component.adexpress.fou.oq.kq(context);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.bob, this.oq);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            super.onBoundsChange(rect);
            this.kq.set(rect);
            this.bob.reset();
            int iHeight = rect.height() / 2;
            Path path = this.bob;
            RectF rectF = this.kq;
            if (this.fou) {
                float f = iHeight;
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else {
                float f2 = iHeight;
                fArr = new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f3 = rect.right;
            boolean z2 = this.fou;
            this.oq.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{z2 ? rhi : csi, z2 ? csi : rhi}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }
}
