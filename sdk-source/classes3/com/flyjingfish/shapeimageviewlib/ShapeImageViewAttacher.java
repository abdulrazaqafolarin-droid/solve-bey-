package com.flyjingfish.shapeimageviewlib;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class ShapeImageViewAttacher implements View.OnLayoutChangeListener {
    public final ShapeImageView a;
    public ShapeImageView.ShapeScaleType e;
    public float f;
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public final RectF g = new RectF();

    /* JADX INFO: renamed from: com.flyjingfish.shapeimageviewlib.ShapeImageViewAttacher$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ShapeImageView.ShapeScaleType.values().length];
            a = iArr;
            try {
                iArr[ShapeImageView.ShapeScaleType.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ShapeImageView.ShapeScaleType.FIT_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ShapeImageView.ShapeScaleType.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ShapeImageView.ShapeScaleType.FIT_XY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeImageViewAttacher(ShapeImageView shapeImageView) {
        this.a = shapeImageView;
        shapeImageView.addOnLayoutChangeListener(this);
    }

    public final void a(Matrix matrix) {
        Drawable drawable = this.a.getDrawable();
        if (drawable == null) {
            return;
        }
        this.g.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrix.mapRect(this.g);
        float f = f(this.a);
        float fE = e(this.a);
        float fB = ViewUtils.b(this.a);
        float paddingTop = this.a.getPaddingTop();
        this.g.set((int) (Math.max(this.g.left, 0.0f) + fB), (int) (Math.max(this.g.top, 0.0f) + paddingTop), (int) (Math.min(this.g.right, f) + fB), (int) (Math.min(this.g.bottom, fE) + paddingTop));
    }

    public RectF b() {
        return this.g;
    }

    public final Matrix c() {
        this.d.set(this.b);
        return this.d;
    }

    public Matrix d() {
        return this.d;
    }

    public final int e(ImageView imageView) {
        return (imageView.getHeight() - imageView.getPaddingTop()) - imageView.getPaddingBottom();
    }

    public final int f(ImageView imageView) {
        return (imageView.getWidth() - ViewUtils.b(imageView)) - ViewUtils.c(imageView);
    }

    public ShapeImageView.ShapeScaleType g() {
        return this.e;
    }

    public final void h() {
        j(c());
    }

    public void i(float f) {
        this.f = f;
    }

    public final void j(Matrix matrix) {
        this.a.setImageMatrix(matrix);
    }

    public void k(ShapeImageView.ShapeScaleType shapeScaleType) {
        if (shapeScaleType != this.e) {
            this.e = shapeScaleType;
            l();
        }
    }

    public void l() {
        m(this.a.getDrawable());
    }

    public final void m(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        float f = f(this.a);
        float fE = e(this.a);
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float f2 = f / intrinsicWidth;
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float f3 = fE / intrinsicHeight;
        ShapeImageView.ShapeScaleType shapeScaleType = this.e;
        if (shapeScaleType == ShapeImageView.ShapeScaleType.START_CROP) {
            this.b.reset();
            float fMax = Math.max(f2, f3);
            this.b.postScale(fMax, fMax);
            this.b.postTranslate(0.0f, 0.0f);
            h();
            return;
        }
        if (shapeScaleType == ShapeImageView.ShapeScaleType.END_CROP) {
            this.b.reset();
            float fMax2 = Math.max(f2, f3);
            this.b.postScale(fMax2, fMax2);
            this.b.postTranslate(f - (intrinsicWidth * fMax2), fE - (intrinsicHeight * fMax2));
            h();
            return;
        }
        if (shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP) {
            float f4 = ((1.0f * intrinsicHeight) / intrinsicWidth) / (fE / f);
            this.b.reset();
            float fMax3 = Math.max(f2, f3);
            this.b.postScale(fMax3, fMax3);
            if (f4 >= this.f) {
                this.b.postTranslate(0.0f, 0.0f);
            } else {
                this.b.postTranslate((f - (intrinsicWidth * fMax3)) / 2.0f, (fE - (intrinsicHeight * fMax3)) / 2.0f);
            }
            h();
            return;
        }
        if (shapeScaleType != ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
            ImageView.ScaleType scaleType = ShapeImageView.ShapeScaleType.getScaleType(shapeScaleType);
            if (scaleType != null) {
                this.a.setScaleType(scaleType);
                return;
            }
            return;
        }
        float f5 = ((1.0f * intrinsicHeight) / intrinsicWidth) / (fE / f);
        this.b.reset();
        float fMax4 = Math.max(f2, f3);
        this.b.postScale(fMax4, fMax4);
        if (f5 >= this.f) {
            this.b.postTranslate(f - (intrinsicWidth * fMax4), fE - (intrinsicHeight * fMax4));
        } else {
            this.b.postTranslate((f - (intrinsicWidth * fMax4)) / 2.0f, (fE - (intrinsicHeight * fMax4)) / 2.0f);
        }
        h();
    }

    public void n() {
        Drawable drawable = this.a.getDrawable();
        if (drawable == null) {
            return;
        }
        float f = f(this.a);
        float fE = e(this.a);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        this.c.reset();
        float f2 = intrinsicWidth;
        float f3 = f / f2;
        float f4 = intrinsicHeight;
        float f5 = fE / f4;
        ShapeImageView.ShapeScaleType shapeScaleType = this.e;
        if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER) {
            this.c.postTranslate((f - f2) / 2.0f, (fE - f4) / 2.0f);
        } else if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER_CROP) {
            float fMax = Math.max(f3, f5);
            this.c.postScale(fMax, fMax);
            this.c.postTranslate((f - (f2 * fMax)) / 2.0f, (fE - (f4 * fMax)) / 2.0f);
        } else if (shapeScaleType == ShapeImageView.ShapeScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f3, f5));
            this.c.postScale(fMin, fMin);
            this.c.postTranslate((f - (f2 * fMin)) / 2.0f, (fE - (f4 * fMin)) / 2.0f);
        } else if (shapeScaleType == ShapeImageView.ShapeScaleType.START_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.END_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_START_CENTER_CROP || shapeScaleType == ShapeImageView.ShapeScaleType.AUTO_END_CENTER_CROP) {
            float fMax2 = Math.max(f3, f5);
            this.c.postScale(fMax2, fMax2);
            this.c.postTranslate((f - (f2 * fMax2)) / 2.0f, (fE - (f4 * fMax2)) / 2.0f);
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f2, f4);
            RectF rectF2 = new RectF(0.0f, 0.0f, f, fE);
            int i = AnonymousClass1.a[this.e.ordinal()];
            if (i == 1) {
                this.c.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                this.c.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                this.c.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                this.c.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        a(this.c);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        l();
    }
}
