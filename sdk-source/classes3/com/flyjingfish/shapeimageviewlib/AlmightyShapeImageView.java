package com.flyjingfish.shapeimageviewlib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AlmightyShapeImageView extends AppCompatImageView {
    public Drawable a;
    public final Paint b;
    public ShapeScaleType c;
    public boolean d;
    public final RectF e;
    public final PorterDuffXfermode f;

    public enum ShapeScaleType {
        FOLLOW_IMAGEVIEW_KEEP_RESOURCE_SCALE(0),
        FOLLOW_IMAGEVIEW_FULL_IMAGE(1),
        ALWAYS_FIX_XY(2);

        final int type;

        ShapeScaleType(int i) {
            this.type = i;
        }

        public int getType() {
            return this.type;
        }

        public static ShapeScaleType getType(int i) {
            if (i == 2) {
                return ALWAYS_FIX_XY;
            }
            return i == 1 ? FOLLOW_IMAGEVIEW_FULL_IMAGE : FOLLOW_IMAGEVIEW_KEEP_RESOURCE_SCALE;
        }
    }

    public AlmightyShapeImageView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cf A[PHI: r0 r1 r2 r3
  0x00cf: PHI (r0v20 float) = (r0v19 float), (r0v28 float) binds: [B:34:0x00df, B:31:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r1v25 float) = (r1v24 float), (r1v33 float) binds: [B:34:0x00df, B:31:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r2v17 float) = (r2v16 float), (r2v25 float) binds: [B:34:0x00df, B:31:0x00cd] A[DONT_GENERATE, DONT_INLINE]
  0x00cf: PHI (r3v5 float) = (r3v4 float), (r3v11 float) binds: [B:34:0x00df, B:31:0x00cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Canvas canvas) {
        AlmightyShapeImageView almightyShapeImageView;
        int i;
        int i2;
        Canvas canvas2;
        float f;
        float f2;
        float fMin;
        float fMin2;
        float f3;
        AlmightyShapeImageView almightyShapeImageView2;
        float f4;
        float f5;
        float f6;
        int height = getHeight();
        int width = getWidth();
        int iB = ViewUtils.b(this);
        int iC = ViewUtils.c(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        Matrix imageMatrix = getImageMatrix();
        if (imageMatrix == null || this.c == ShapeScaleType.ALWAYS_FIX_XY) {
            almightyShapeImageView = this;
            i = width - iC;
            i2 = height - paddingBottom;
        } else {
            float[] fArr = new float[9];
            imageMatrix.getValues(fArr);
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            float f7 = intrinsicHeight;
            float f8 = intrinsicWidth;
            float f9 = (f7 * 1.0f) / f8;
            float intrinsicHeight2 = (this.a.getIntrinsicHeight() * 1.0f) / this.a.getIntrinsicWidth();
            float f10 = height;
            float f11 = width;
            float f12 = (f10 * 1.0f) / f11;
            ImageView.ScaleType scaleType = getScaleType();
            if (scaleType == ImageView.ScaleType.FIT_XY || scaleType == ImageView.ScaleType.CENTER_CROP) {
                f = iB;
                f2 = paddingTop;
                fMin = (width - iB) - iC;
                fMin2 = (height - paddingTop) - paddingBottom;
                if (f12 > intrinsicHeight2) {
                    f3 = fMin * intrinsicHeight2;
                    almightyShapeImageView2 = this;
                    f4 = fMin;
                } else {
                    almightyShapeImageView2 = this;
                    f4 = fMin2 / intrinsicHeight2;
                    f3 = fMin2;
                }
            } else {
                if (scaleType == ImageView.ScaleType.CENTER) {
                    if (intrinsicWidth < width || intrinsicHeight < height) {
                        fMin = Math.min(intrinsicWidth, width);
                        fMin2 = Math.min(intrinsicHeight, height);
                        if (fMin2 / fMin > intrinsicHeight2) {
                            f6 = intrinsicHeight2 * fMin;
                            f5 = fMin;
                        } else {
                            f5 = fMin2 / intrinsicHeight2;
                            f6 = fMin2;
                        }
                        f4 = f5;
                        f = (f11 - fMin) / 2.0f;
                        f2 = (f10 - fMin2) / 2.0f;
                    } else {
                        f = iB;
                        f2 = paddingTop;
                        fMin = (width - iB) - iC;
                        fMin2 = (height - paddingTop) - paddingBottom;
                        if (f12 > intrinsicHeight2) {
                            f6 = intrinsicHeight2 * fMin;
                            f4 = fMin;
                        }
                    }
                    f3 = f6;
                    this = this;
                } else {
                    f = ((int) fArr[2]) + iB;
                    f2 = ((int) fArr[5]) + paddingTop;
                    fMin = fArr[0] * f8;
                    fMin2 = fArr[4] * f7;
                    if (f9 > intrinsicHeight2) {
                        f3 = fMin * intrinsicHeight2;
                        almightyShapeImageView2 = this;
                        f4 = fMin;
                    }
                }
                almightyShapeImageView2 = this;
                f4 = fMin2 / intrinsicHeight2;
                f3 = fMin2;
            }
            if (almightyShapeImageView2.c == ShapeScaleType.FOLLOW_IMAGEVIEW_FULL_IMAGE) {
                f3 = fMin2;
                f4 = fMin;
            }
            float f13 = (fMin - f4) / 2.0f;
            int i3 = (int) (f + f13);
            float f14 = (fMin2 - f3) / 2.0f;
            int i4 = (int) (f2 + f14);
            i = (int) (f4 + f + f13);
            i2 = (int) (f3 + f2 + f14);
            iB = i3;
            paddingTop = i4;
            almightyShapeImageView = almightyShapeImageView2;
        }
        if (almightyShapeImageView.d) {
            canvas2 = canvas;
        } else {
            almightyShapeImageView.b.setXfermode(null);
            canvas2 = canvas;
            canvas2.saveLayer(almightyShapeImageView.e, almightyShapeImageView.b, 31);
            almightyShapeImageView.a.setBounds(iB, paddingTop, i, i2);
            Drawable drawable2 = almightyShapeImageView.a;
            if (drawable2 instanceof PictureDrawable) {
                float fWidth = (drawable2.getBounds().width() * 1.0f) / almightyShapeImageView.a.getIntrinsicWidth();
                float fHeight = (almightyShapeImageView.a.getBounds().height() * 1.0f) / almightyShapeImageView.a.getIntrinsicHeight();
                canvas2.translate(almightyShapeImageView.a.getBounds().left, almightyShapeImageView.a.getBounds().top);
                canvas2.scale(fWidth, fHeight);
                canvas2.drawPicture(((PictureDrawable) almightyShapeImageView.a).getPicture());
                canvas2.scale(1.0f / fWidth, 1.0f / fHeight);
                canvas2.translate(-almightyShapeImageView.a.getBounds().left, -almightyShapeImageView.a.getBounds().top);
            } else {
                drawable2.draw(canvas2);
            }
        }
        almightyShapeImageView.b.setXfermode(almightyShapeImageView.f);
        canvas2.saveLayer(almightyShapeImageView.e, almightyShapeImageView.b, 31);
        almightyShapeImageView.d = false;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Canvas canvas) {
        float f;
        float f2;
        float fMin;
        float fMin2;
        if (this.c != ShapeScaleType.ALWAYS_FIX_XY) {
            return;
        }
        int height = getHeight();
        int width = getWidth();
        int iB = ViewUtils.b(this);
        int iC = ViewUtils.c(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        Drawable drawable = getDrawable();
        Matrix imageMatrix = getImageMatrix();
        if (drawable == null || imageMatrix == null) {
            return;
        }
        float[] fArr = new float[9];
        imageMatrix.getValues(fArr);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        ImageView.ScaleType scaleType = getScaleType();
        if (scaleType == ImageView.ScaleType.FIT_XY || scaleType == ImageView.ScaleType.CENTER_CROP) {
            f = iB;
            f2 = paddingTop;
            fMin = (width - iB) - iC;
            fMin2 = (height - paddingTop) - paddingBottom;
        } else if (scaleType != ImageView.ScaleType.CENTER) {
            float f3 = ((int) fArr[2]) + iB;
            float f4 = ((int) fArr[5]) + paddingTop;
            float f5 = intrinsicWidth * fArr[0];
            float f6 = intrinsicHeight * fArr[4];
            fMin = f5;
            f2 = f4;
            fMin2 = f6;
            f = f3;
        } else if (intrinsicWidth < width || intrinsicHeight < height) {
            fMin = Math.min(intrinsicWidth, width);
            fMin2 = Math.min(intrinsicHeight, height);
            f = (width - fMin) / 2.0f;
            f2 = (height - fMin2) / 2.0f;
        } else {
            f = iB;
            f2 = paddingTop;
            fMin = (width - iB) - iC;
            fMin2 = (height - paddingTop) - paddingBottom;
        }
        this.b.setXfermode(null);
        canvas.saveLayer(this.e, this.b, 31);
        canvas.drawRect((int) f, (int) f2, (int) (fMin + f), (int) (fMin2 + f2), this.b);
        this.b.setXfermode(this.f);
        canvas.saveLayer(this.e, this.b, 31);
        this.a.setBounds(iB, paddingTop, width - iC, height - paddingBottom);
        Drawable drawable2 = this.a;
        if (drawable2 instanceof PictureDrawable) {
            float fWidth = (drawable2.getBounds().width() * 1.0f) / this.a.getIntrinsicWidth();
            float fHeight = (this.a.getBounds().height() * 1.0f) / this.a.getIntrinsicHeight();
            canvas.translate(this.a.getBounds().left, this.a.getBounds().top);
            canvas.scale(fWidth, fHeight);
            canvas.drawPicture(((PictureDrawable) this.a).getPicture());
            canvas.scale(1.0f / fWidth, 1.0f / fHeight);
            canvas.translate(-this.a.getBounds().left, -this.a.getBounds().top);
        } else {
            drawable2.draw(canvas);
        }
        this.d = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.a != null) {
            if (this.a.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public Drawable getShapeDrawable() {
        return this.a;
    }

    public ShapeScaleType getShapeScaleType() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        if (this.a == null) {
            super/*android.view.View*/.onDraw(canvas);
            return;
        }
        this.e.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        b(canvas);
        a(canvas);
        super/*android.view.View*/.onDraw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShapeResource(Drawable drawable) {
        this.a = drawable;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShapeScaleType(ShapeScaleType shapeScaleType) {
        this.c = shapeScaleType;
        invalidate();
    }

    public AlmightyShapeImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlmightyShapeImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.e = new RectF();
        this.f = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AlmightyShapeImageView);
        this.a = typedArrayObtainStyledAttributes.getDrawable(R.styleable.AlmightyShapeImageView_FlyJFish_almighty_shape_resource);
        this.c = ShapeScaleType.getType(typedArrayObtainStyledAttributes.getInt(R.styleable.AlmightyShapeImageView_FlyJFish_almighty_shape_scaleType, 0));
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.b = paint;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShapeResource(@DrawableRes int i) {
        setShapeResource(ContextCompat.getDrawable(getContext(), i));
    }
}
