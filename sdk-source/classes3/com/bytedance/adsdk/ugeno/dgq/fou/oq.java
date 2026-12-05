package com.bytedance.adsdk.ugeno.dgq.fou;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;
import android.widget.ImageView;
import java.util.HashSet;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends Drawable {
    private final RectF bob;
    private final Paint csi;
    private final Paint dgq;
    private ImageView.ScaleType fax;
    private final Bitmap fou;
    private ColorStateList gm;
    private final boolean[] mxq;
    private final Matrix nn;
    private float nze;
    private final int rhi;
    private final int rjo;
    private boolean sns;
    private boolean suf;
    private final RectF syt;
    private final RectF ubx;
    private Shader.TileMode vvw;
    private float wcx;
    private Shader.TileMode wki;
    private final RectF kq = new RectF();
    private final RectF oq = new RectF();

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.dgq.fou.oq$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            kq = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kq[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                kq[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                kq[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                kq[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                kq[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public oq(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.bob = rectF;
        this.syt = new RectF();
        this.nn = new Matrix();
        this.ubx = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.vvw = tileMode;
        this.wki = tileMode;
        this.suf = true;
        this.nze = 0.0f;
        this.mxq = new boolean[]{true, true, true, true};
        this.sns = false;
        this.wcx = 0.0f;
        this.gm = ColorStateList.valueOf(-16777216);
        this.fax = ImageView.ScaleType.FIT_CENTER;
        this.fou = bitmap;
        int width = bitmap.getWidth();
        this.rhi = width;
        int height = bitmap.getHeight();
        this.rjo = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.csi = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.dgq = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.gm.getColorForState(getState(), -16777216));
        paint2.setStrokeWidth(this.wcx);
    }

    public static oq kq(Bitmap bitmap) {
        if (bitmap != null) {
            return new oq(bitmap);
        }
        return null;
    }

    public static Bitmap oq(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Throwable unused) {
            Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.suf) {
            BitmapShader bitmapShader = new BitmapShader(this.fou, this.vvw, this.wki);
            Shader.TileMode tileMode = this.vvw;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.wki == tileMode2) {
                bitmapShader.setLocalMatrix(this.nn);
            }
            this.csi.setShader(bitmapShader);
            this.suf = false;
        }
        if (this.sns) {
            if (this.wcx <= 0.0f) {
                canvas.drawOval(this.oq, this.csi);
                return;
            } else {
                canvas.drawOval(this.oq, this.csi);
                canvas.drawOval(this.syt, this.dgq);
                return;
            }
        }
        if (!kq(this.mxq)) {
            canvas.drawRect(this.oq, this.csi);
            if (this.wcx > 0.0f) {
                canvas.drawRect(this.syt, this.dgq);
                return;
            }
            return;
        }
        float f = this.nze;
        if (this.wcx <= 0.0f) {
            canvas.drawRoundRect(this.oq, f, f, this.csi);
            kq(canvas);
        } else {
            canvas.drawRoundRect(this.oq, f, f, this.csi);
            canvas.drawRoundRect(this.syt, f, f, this.dgq);
            kq(canvas);
            oq(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.csi.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.csi.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.rjo;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.rhi;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.gm.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.kq.set(rect);
        kq();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState = this.gm.getColorForState(iArr, 0);
        if (this.dgq.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        this.dgq.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.csi.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.csi.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z2) {
        this.csi.setDither(z2);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z2) {
        this.csi.setFilterBitmap(z2);
        invalidateSelf();
    }

    public static Drawable kq(Drawable drawable) {
        if (drawable != null) {
            if (drawable instanceof oq) {
                return drawable;
            }
            if (Build.VERSION.SDK_INT >= 28 && com.bumptech.glide.load.resource.drawable.a.a(drawable)) {
                return drawable;
            }
            if (drawable instanceof LayerDrawable) {
                Drawable.ConstantState constantState = drawable.mutate().getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    layerDrawable.setDrawableByLayerId(layerDrawable.getId(i), kq(layerDrawable.getDrawable(i)));
                }
                return layerDrawable;
            }
        }
        Bitmap bitmapOq = oq(drawable);
        return bitmapOq != null ? new oq(bitmapOq) : drawable;
    }

    private void oq(Canvas canvas) {
        float f;
        if (oq(this.mxq) || this.nze == 0.0f) {
            return;
        }
        RectF rectF = this.oq;
        float f2 = rectF.left;
        float f3 = rectF.top;
        float fWidth = rectF.width() + f2;
        float fHeight = f3 + this.oq.height();
        float f4 = this.nze;
        float f5 = this.wcx / 2.0f;
        if (!this.mxq[0]) {
            canvas.drawLine(f2 - f5, f3, f2 + f4, f3, this.dgq);
            canvas.drawLine(f2, f3 - f5, f2, f3 + f4, this.dgq);
        }
        if (!this.mxq[1]) {
            canvas.drawLine((fWidth - f4) - f5, f3, fWidth, f3, this.dgq);
            canvas.drawLine(fWidth, f3 - f5, fWidth, f3 + f4, this.dgq);
        }
        if (this.mxq[2]) {
            f = f4;
        } else {
            f = f4;
            canvas.drawLine((fWidth - f4) - f5, fHeight, fWidth + f5, fHeight, this.dgq);
            canvas.drawLine(fWidth, fHeight - f, fWidth, fHeight, this.dgq);
        }
        if (this.mxq[3]) {
            return;
        }
        canvas.drawLine(f2 - f5, fHeight, f2 + f, fHeight, this.dgq);
        canvas.drawLine(f2, fHeight - f, f2, fHeight, this.dgq);
    }

    private void kq() {
        float fWidth;
        float fHeight;
        int i = AnonymousClass1.kq[this.fax.ordinal()];
        if (i == 1) {
            this.syt.set(this.kq);
            RectF rectF = this.syt;
            float f = this.wcx;
            rectF.inset(f / 2.0f, f / 2.0f);
            this.nn.reset();
            this.nn.setTranslate((int) (((this.syt.width() - this.rhi) * 0.5f) + 0.5f), (int) (((this.syt.height() - this.rjo) * 0.5f) + 0.5f));
        } else if (i == 2) {
            this.syt.set(this.kq);
            RectF rectF2 = this.syt;
            float f2 = this.wcx;
            rectF2.inset(f2 / 2.0f, f2 / 2.0f);
            this.nn.reset();
            float fWidth2 = 0.0f;
            if (this.rhi * this.syt.height() > this.syt.width() * this.rjo) {
                fWidth = this.syt.height() / this.rjo;
                fHeight = 0.0f;
                fWidth2 = (this.syt.width() - (this.rhi * fWidth)) * 0.5f;
            } else {
                fWidth = this.syt.width() / this.rhi;
                fHeight = (this.syt.height() - (this.rjo * fWidth)) * 0.5f;
            }
            this.nn.setScale(fWidth, fWidth);
            Matrix matrix = this.nn;
            float f3 = this.wcx;
            matrix.postTranslate(((int) (fWidth2 + 0.5f)) + (f3 / 2.0f), ((int) (fHeight + 0.5f)) + (f3 / 2.0f));
        } else if (i == 3) {
            this.nn.reset();
            float fMin = (((float) this.rhi) > this.kq.width() || ((float) this.rjo) > this.kq.height()) ? Math.min(this.kq.width() / this.rhi, this.kq.height() / this.rjo) : 1.0f;
            float fWidth3 = (int) (((this.kq.width() - (this.rhi * fMin)) * 0.5f) + 0.5f);
            float fHeight2 = (int) (((this.kq.height() - (this.rjo * fMin)) * 0.5f) + 0.5f);
            this.nn.setScale(fMin, fMin);
            this.nn.postTranslate(fWidth3, fHeight2);
            this.syt.set(this.bob);
            this.nn.mapRect(this.syt);
            RectF rectF3 = this.syt;
            float f4 = this.wcx;
            rectF3.inset(f4 / 2.0f, f4 / 2.0f);
            this.nn.setRectToRect(this.bob, this.syt, Matrix.ScaleToFit.FILL);
        } else if (i == 5) {
            this.syt.set(this.bob);
            this.nn.setRectToRect(this.bob, this.kq, Matrix.ScaleToFit.END);
            this.nn.mapRect(this.syt);
            RectF rectF4 = this.syt;
            float f5 = this.wcx;
            rectF4.inset(f5 / 2.0f, f5 / 2.0f);
            this.nn.setRectToRect(this.bob, this.syt, Matrix.ScaleToFit.FILL);
        } else if (i == 6) {
            this.syt.set(this.bob);
            this.nn.setRectToRect(this.bob, this.kq, Matrix.ScaleToFit.START);
            this.nn.mapRect(this.syt);
            RectF rectF5 = this.syt;
            float f6 = this.wcx;
            rectF5.inset(f6 / 2.0f, f6 / 2.0f);
            this.nn.setRectToRect(this.bob, this.syt, Matrix.ScaleToFit.FILL);
        } else if (i != 7) {
            this.syt.set(this.bob);
            this.nn.setRectToRect(this.bob, this.kq, Matrix.ScaleToFit.CENTER);
            this.nn.mapRect(this.syt);
            RectF rectF6 = this.syt;
            float f7 = this.wcx;
            rectF6.inset(f7 / 2.0f, f7 / 2.0f);
            this.nn.setRectToRect(this.bob, this.syt, Matrix.ScaleToFit.FILL);
        } else {
            this.syt.set(this.kq);
            RectF rectF7 = this.syt;
            float f8 = this.wcx;
            rectF7.inset(f8 / 2.0f, f8 / 2.0f);
            this.nn.reset();
            this.nn.setRectToRect(this.bob, this.syt, Matrix.ScaleToFit.FILL);
        }
        this.oq.set(this.syt);
        this.suf = true;
    }

    public oq oq(Shader.TileMode tileMode) {
        if (this.wki != tileMode) {
            this.wki = tileMode;
            this.suf = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean oq(boolean[] zArr) {
        for (boolean z2 : zArr) {
            if (z2) {
                return false;
            }
        }
        return true;
    }

    private void kq(Canvas canvas) {
        if (oq(this.mxq) || this.nze == 0.0f) {
            return;
        }
        RectF rectF = this.oq;
        float f = rectF.left;
        float f2 = rectF.top;
        float fWidth = rectF.width() + f;
        float fHeight = this.oq.height() + f2;
        float f3 = this.nze;
        if (!this.mxq[0]) {
            this.ubx.set(f, f2, f + f3, f2 + f3);
            canvas.drawRect(this.ubx, this.csi);
        }
        if (!this.mxq[1]) {
            this.ubx.set(fWidth - f3, f2, fWidth, f3);
            canvas.drawRect(this.ubx, this.csi);
        }
        if (!this.mxq[2]) {
            this.ubx.set(fWidth - f3, fHeight - f3, fWidth, fHeight);
            canvas.drawRect(this.ubx, this.csi);
        }
        if (this.mxq[3]) {
            return;
        }
        this.ubx.set(f, fHeight - f3, f3 + f, fHeight);
        canvas.drawRect(this.ubx, this.csi);
    }

    public oq kq(float f, float f2, float f3, float f4) {
        HashSet hashSet = new HashSet(4);
        hashSet.add(Float.valueOf(f));
        hashSet.add(Float.valueOf(f2));
        hashSet.add(Float.valueOf(f3));
        hashSet.add(Float.valueOf(f4));
        hashSet.remove(Float.valueOf(0.0f));
        if (hashSet.size() <= 1) {
            if (!hashSet.isEmpty()) {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (!Float.isInfinite(fFloatValue) && !Float.isNaN(fFloatValue) && fFloatValue >= 0.0f) {
                    this.nze = fFloatValue;
                } else {
                    throw new IllegalArgumentException("Invalid radius value: ".concat(String.valueOf(fFloatValue)));
                }
            } else {
                this.nze = 0.0f;
            }
            boolean[] zArr = this.mxq;
            zArr[0] = f > 0.0f;
            zArr[1] = f2 > 0.0f;
            zArr[2] = f3 > 0.0f;
            zArr[3] = f4 > 0.0f;
            return this;
        }
        throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
    }

    public oq kq(float f) {
        this.wcx = f;
        this.dgq.setStrokeWidth(f);
        return this;
    }

    public oq kq(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.gm = colorStateList;
        this.dgq.setColor(colorStateList.getColorForState(getState(), -16777216));
        return this;
    }

    public oq kq(boolean z2) {
        this.sns = z2;
        return this;
    }

    public oq kq(ImageView.ScaleType scaleType) {
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (this.fax != scaleType) {
            this.fax = scaleType;
            kq();
        }
        return this;
    }

    public oq kq(Shader.TileMode tileMode) {
        if (this.vvw != tileMode) {
            this.vvw = tileMode;
            this.suf = true;
            invalidateSelf();
        }
        return this;
    }

    private static boolean kq(boolean[] zArr) {
        for (boolean z2 : zArr) {
            if (z2) {
                return true;
            }
        }
        return false;
    }
}
