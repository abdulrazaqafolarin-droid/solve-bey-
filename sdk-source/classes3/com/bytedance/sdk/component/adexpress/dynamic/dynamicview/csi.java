package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public abstract class csi extends FrameLayout implements IAnimation, wf, xn {
    private static final View.OnTouchListener jhe = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener uml = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    protected float bob;
    protected float csi;
    protected int dgq;
    private float fax;
    protected float fou;
    private float gm;
    private float kq;
    private com.bytedance.sdk.component.utils.ou mq;
    protected boolean mxq;
    protected int nn;
    protected View nze;
    private float oq;
    protected float rhi;
    protected int rjo;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.kq.oq sns;
    protected DynamicRootView suf;
    protected int syt;
    protected Context ubx;
    protected com.bytedance.sdk.component.adexpress.dynamic.fou.rjo vvw;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.bob wcx;
    protected com.bytedance.sdk.component.adexpress.dynamic.fou.syt wki;

    public csi(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar) {
        super(context);
        this.ubx = context;
        this.suf = dynamicRootView;
        this.wki = sytVar;
        this.bob = sytVar.rhi();
        this.fou = sytVar.rjo();
        this.csi = sytVar.syt();
        this.rhi = sytVar.dgq();
        this.dgq = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.bob);
        this.nn = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.fou);
        this.rjo = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.csi);
        this.syt = (int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.rhi);
        com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar = new com.bytedance.sdk.component.adexpress.dynamic.fou.rjo(sytVar.nn());
        this.vvw = rjoVar;
        if (rjoVar.wcx() > 0) {
            this.rjo += this.vvw.wcx() * 2;
            this.syt += this.vvw.wcx() * 2;
            this.dgq -= this.vvw.wcx();
            this.nn -= this.vvw.wcx();
            List<com.bytedance.sdk.component.adexpress.dynamic.fou.syt> listUbx = sytVar.ubx();
            if (listUbx != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar2 : listUbx) {
                    sytVar2.bob(sytVar2.rhi() + com.bytedance.sdk.component.adexpress.fou.rjo.oq(this.ubx, this.vvw.wcx()));
                    sytVar2.fou(sytVar2.rjo() + com.bytedance.sdk.component.adexpress.fou.rjo.oq(this.ubx, this.vvw.wcx()));
                    sytVar2.kq(com.bytedance.sdk.component.adexpress.fou.rjo.oq(this.ubx, this.vvw.wcx()));
                    sytVar2.oq(com.bytedance.sdk.component.adexpress.fou.rjo.oq(this.ubx, this.vvw.wcx()));
                }
            }
        }
        this.mxq = this.vvw.suf() > 0.0d;
        this.wcx = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.bob();
    }

    public boolean bob() {
        dgq();
        rhi();
        fou();
        return true;
    }

    public boolean csi() {
        com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar = this.vvw;
        return (rjoVar == null || rjoVar.ibd() == 0) ? false : true;
    }

    public boolean fou() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.nze;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        if (csi()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = jhe;
            onClickListener = uml;
        }
        if (onTouchListener != null && onClickListener != null) {
            view2.setOnTouchListener(onTouchListener);
            view2.setOnClickListener(onClickListener);
            int iKq = com.bytedance.sdk.component.adexpress.dynamic.oq.kq.kq(this.vvw);
            if (iKq == 2 || iKq == 3) {
                view2.setOnClickListener(uml);
            } else {
                view2.setOnClickListener(onClickListener);
            }
        }
        kq(view2);
        oq(view2);
        return true;
    }

    public Drawable getBackgroundDrawable() {
        return kq(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.mxq;
    }

    public int getClickArea() {
        return this.vvw.ibd();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.rhi.kq getDynamicClickListener() {
        return this.suf.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.syt;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.fou.rhi getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.fou.csi csiVarNn;
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = this.wki;
        if (sytVar == null || (csiVarNn = sytVar.nn()) == null) {
            return null;
        }
        return csiVarNn.csi();
    }

    public int getDynamicWidth() {
        return this.rjo;
    }

    public String getImageObjectFit() {
        return this.vvw.pms();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.gm;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(kq(oq(this.vvw.nz().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.kq;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.fax;
    }

    public void kq(int i) {
        com.bytedance.sdk.component.adexpress.dynamic.fou.rjo rjoVar = this.vvw;
        if (rjoVar != null && rjoVar.kq(i)) {
            dgq();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof csi)) {
                    ((csi) childAt).kq(i);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        rjo();
        kq();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        oq();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.wcx.kq(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.bob bobVar = this.wcx;
        View view = this.nze;
        if (view == null) {
            view = this;
        }
        bobVar.kq(view, i, i2);
    }

    public void oq(@NonNull View view) {
        com.bytedance.sdk.component.adexpress.dynamic.fou.rhi rhiVarCsi;
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = this.wki;
        if (sytVar == null || (rhiVarCsi = sytVar.nn().csi()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(rhiVarCsi.oyl()));
    }

    public void rhi() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.rjo, this.syt);
        layoutParams.topMargin = this.nn;
        int i = this.dgq;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public void rjo() {
        if (syt()) {
            return;
        }
        View view = this.nze;
        if (view == null) {
            view = this;
        }
        this.sns = new com.bytedance.sdk.component.adexpress.dynamic.animation.kq.oq(view, this.wki.nn().csi().iaf());
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.adexpress.dynamic.animation.kq.oq oqVar = csi.this.sns;
                if (oqVar != null) {
                    oqVar.kq();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f) {
        this.gm = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f) {
        this.kq = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f) {
        this.oq = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z2) {
        this.mxq = z2;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f) {
        this.fax = f;
        this.wcx.kq(this, f);
    }

    public boolean syt() {
        com.bytedance.sdk.component.adexpress.dynamic.fou.syt sytVar = this.wki;
        return sytVar == null || sytVar.nn() == null || this.wki.nn().csi() == null || this.wki.nn().csi().iaf() == null;
    }

    private List<String> oq(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z2 = true;
            } else if (str.charAt(i3) == ')' && (i = i - 1) == 0 && z2) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z2 = false;
            }
        }
        return arrayList;
    }

    public void kq(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ViewHierarchyConstants.DIMENSION_WIDTH_KEY, this.wki.syt());
            jSONObject.put(ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, this.wki.dgq());
            if (com.bytedance.sdk.component.adexpress.fou.oq()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.fax, this.vvw.yyl());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.mq, this.wki.nn().oq());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.jhe, this.wki.bob());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.kq.uml, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.vvw.yyl());
            view.setTag(2097610715, this.wki.nn().oq());
            view.setTag(2097610714, this.wki.bob());
            view.setTag(2097610713, jSONObject.toString());
            int iKq = com.bytedance.sdk.component.adexpress.dynamic.oq.kq.kq(this.vvw);
            if (iKq == 1) {
                view.setTag(2097610707, new Pair(this.vvw.ou(), Long.valueOf(this.vvw.ebt())));
                view.setTag(2097610708, Integer.valueOf(iKq));
            }
        } catch (JSONException unused) {
        }
    }

    public void oq() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.kq.oq oqVar = this.sns;
        if (oqVar != null) {
            oqVar.oq();
        }
    }

    public Drawable kq(boolean z2, String str) {
        String[] strArrSplit;
        int[] iArr;
        int iRs;
        if (!TextUtils.isEmpty(this.vvw.nz())) {
            try {
                String strNz = this.vvw.nz();
                String strSubstring = strNz.substring(strNz.indexOf("(") + 1, strNz.length() - 1);
                if (strSubstring.contains("rgba") && strSubstring.contains("%")) {
                    strArrSplit = new String[]{strSubstring.substring(0, strSubstring.indexOf(",")).trim(), strSubstring.substring(strSubstring.indexOf(",") + 1, strSubstring.indexOf("%") + 1).trim(), strSubstring.substring(strSubstring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.fou.rjo.kq(strArrSplit[1]), com.bytedance.sdk.component.adexpress.dynamic.fou.rjo.kq(strArrSplit[2])};
                } else {
                    strArrSplit = strSubstring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.fou.rjo.kq(strArrSplit[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.fou.rjo.kq(strArrSplit[2].substring(0, 7))};
                }
                try {
                    double d = Double.parseDouble(strSubstring.substring(strSubstring.indexOf("linear-gradient(") + 1, strSubstring.indexOf("deg")));
                    if (d > 225.0d && d < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable gradientDrawableKq = kq(kq(strArrSplit[0]), iArr);
                gradientDrawableKq.setShape(0);
                gradientDrawableKq.setCornerRadius(com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.nze()));
                return gradientDrawableKq;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float fKq = com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.nze());
        drawable.setCornerRadius(fKq);
        if (fKq < 1.0f) {
            float fKq2 = com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.fgm());
            float fKq3 = com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.zfx());
            float fKq4 = com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.ktb());
            float fKq5 = com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.wf());
            float[] fArr = new float[8];
            if (fKq2 > 0.0f) {
                fArr[0] = fKq2;
                fArr[1] = fKq2;
            }
            if (fKq3 > 0.0f) {
                fArr[2] = fKq3;
                fArr[3] = fKq3;
            }
            if (fKq4 > 0.0f) {
                fArr[4] = fKq4;
                fArr[5] = fKq4;
            }
            if (fKq5 > 0.0f) {
                fArr[6] = fKq5;
                fArr[7] = fKq5;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z2) {
            iRs = Color.parseColor(str);
        } else {
            iRs = this.vvw.rs();
        }
        drawable.setColor(iRs);
        if (this.vvw.sns() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.sns()), this.vvw.mxq());
        } else if (this.vvw.wcx() > 0) {
            drawable.setStroke(this.vvw.wcx(), this.vvw.mxq());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.wki.nn().oq(), "video-vd")) {
                setLayerType(1, null);
                return new gm((int) fKq, this.vvw.wcx());
            }
        }
        return drawable;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
    }

    public oq kq(Bitmap bitmap) {
        return new kq(bitmap, null);
    }

    private Drawable[] kq(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = strArrSplit.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.fou.rjo.kq(strArrSplit[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable gradientDrawableKq = kq(kq(strArrSplit[0]), iArr);
                gradientDrawableKq.setShape(0);
                gradientDrawableKq.setCornerRadius(com.bytedance.sdk.component.adexpress.fou.rjo.kq(this.ubx, this.vvw.nze()));
                drawableArr[(list.size() - 1) - i] = gradientDrawableKq;
            }
        }
        return drawableArr;
    }

    public GradientDrawable kq(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    public GradientDrawable.Orientation kq(String str) {
        try {
            int i = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (i <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (i <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (i <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void kq() {
        if (isShown()) {
            int iKq = com.bytedance.sdk.component.adexpress.dynamic.oq.kq.kq(this.vvw);
            if (iKq == 2) {
                if (this.mq == null) {
                    this.mq = new com.bytedance.sdk.component.utils.ou(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi.4
                };
                com.bytedance.sdk.component.adexpress.oq.wki renderRequest = this.suf.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.nze();
                    renderRequest.mq();
                    renderRequest.gm();
                    return;
                }
                return;
            }
            if (iKq == 3) {
                if (this.mq == null) {
                    this.mq = new com.bytedance.sdk.component.utils.ou(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.csi.5
                };
                com.bytedance.sdk.component.adexpress.oq.wki renderRequest2 = this.suf.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.sns();
                    renderRequest2.jhe();
                    renderRequest2.wcx();
                    renderRequest2.fax();
                }
            }
        }
    }
}
