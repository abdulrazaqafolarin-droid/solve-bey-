package com.flyjingfish.shapeimageviewlib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Size;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.text.TextUtilsCompat;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ShapeImageView extends AppCompatImageView {
    public static final PorterDuffXfermode L = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    public float A;
    public float B;
    public float C;
    public float D;
    public float E;
    public ColorStateList F;
    public int G;
    public RectF H;
    public final Path I;
    public final Path J;
    public RectF K;
    public ShapeImageViewAttacher a;
    public ShapeScaleType b;
    public final List<ColorStateList> c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public final Paint i;
    public ShapeType j;
    public final Paint k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ShapeType f504m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int[] f505n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f506o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f507p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f508q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f509r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f510s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f511t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f512u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float[] f513v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f514w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f515x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f516y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f517z;

    public enum ShapeType {
        NONE(0),
        RECTANGLE(1),
        OVAL(2);

        final int type;

        ShapeType(int i) {
            this.type = i;
        }

        public int getType() {
            return this.type;
        }

        public static ShapeType getType(int i) {
            if (i == 1) {
                return RECTANGLE;
            }
            return i == 2 ? OVAL : NONE;
        }
    }

    public ShapeImageView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void init() {
        ShapeImageViewAttacher shapeImageViewAttacher = new ShapeImageViewAttacher(this);
        this.a = shapeImageViewAttacher;
        shapeImageViewAttacher.i(this.d);
        if (this.b == null) {
            setShapeScaleType(ShapeScaleType.getType(getScaleType()));
            return;
        }
        super/*android.widget.ImageView*/.setScaleType(ImageView.ScaleType.MATRIX);
        setShapeScaleType(this.b);
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Canvas canvas) {
        ShapeScaleType shapeScaleTypeG = this.a.g();
        boolean z2 = shapeScaleTypeG == ShapeScaleType.START_CROP || shapeScaleTypeG == ShapeScaleType.END_CROP || shapeScaleTypeG == ShapeScaleType.AUTO_START_CENTER_CROP || shapeScaleTypeG == ShapeScaleType.AUTO_END_CENTER_CROP || getScaleType() == ImageView.ScaleType.CENTER || getScaleType() == ImageView.ScaleType.CENTER_CROP;
        int iB = ViewUtils.b(this);
        int iC = ViewUtils.c(this);
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        if (z2) {
            if (iB > 0 || iC > 0 || paddingTop > 0 || paddingBottom > 0) {
                canvas.clipRect(this.H);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(Canvas canvas) {
        float fSignum;
        float fSignum2;
        float f;
        ShapeType shapeType = this.f504m;
        if (shapeType == null || shapeType == ShapeType.NONE) {
            return;
        }
        int height = getHeight();
        int width = getWidth();
        RectF rectF = this.K;
        if (rectF == null) {
            float f2 = this.f503l;
            this.K = new RectF(f2 / 2.0f, f2 / 2.0f, width - (f2 / 2.0f), height - (f2 / 2.0f));
        } else {
            float f3 = this.f503l;
            rectF.set(f3 / 2.0f, f3 / 2.0f, width - (f3 / 2.0f), height - (f3 / 2.0f));
        }
        if (this.f508q && this.f505n != null) {
            float f4 = this.f506o;
            if (this.f507p && this.f514w) {
                f4 = -f4;
            }
            float f5 = f4 % 360.0f;
            float f6 = 0.0f;
            if (f5 < 0.0f) {
                f5 += 360.0f;
            }
            if ((f5 < 0.0f || f5 >= 90.0f) && (f5 < 180.0f || f5 >= 270.0f)) {
                float f7 = height;
                float f8 = 180.0f - f5;
                float f9 = width;
                float fSignum3 = (float) (((double) (f7 / 2.0f)) + (((double) ((Math.signum(f8) * f9) / 2.0f)) * Math.tan(Math.toRadians(f5 - (f5 < 180.0f ? 90 : 270)))));
                if (fSignum3 >= f7 || fSignum3 <= 0.0f) {
                    f6 = f5 < 180.0f ? f7 : 0.0f;
                    fSignum = (float) (((double) (width / 2)) + (((double) ((Math.signum(f8) * f7) / 2.0f)) * Math.tan(Math.toRadians((f5 < 180.0f ? 180 : 360) - f5))));
                    f = fSignum;
                    fSignum2 = f6;
                } else {
                    f6 = f5 < 180.0f ? f9 : 0.0f;
                    fSignum2 = fSignum3;
                    f = f6;
                }
            } else {
                float f10 = 90.0f - f5;
                float f11 = height;
                fSignum = (float) (((double) (width / 2)) + (((double) ((Math.signum(f10) * f11) / 2.0f)) * Math.tan(Math.toRadians(f5 - (f5 >= 180.0f ? 180 : 0)))));
                float f12 = width;
                if (fSignum >= f12 || fSignum <= 0.0f) {
                    f6 = f5 < 90.0f ? f12 : 0.0f;
                    fSignum2 = (float) (((double) (height / 2)) - (((double) ((Math.signum(f10) * f12) / 2.0f)) * Math.tan(Math.toRadians((f5 >= 180.0f ? 270 : 90) - f5))));
                    f = f6;
                } else {
                    if (f5 >= 90.0f) {
                        f6 = f11;
                    }
                    f = fSignum;
                    fSignum2 = f6;
                }
            }
            this.k.setShader(new LinearGradient(f, fSignum2, width - f, height - fSignum2, this.f505n, this.f513v, Shader.TileMode.CLAMP));
        }
        this.J.reset();
        if (this.f504m == ShapeType.OVAL) {
            this.J.addOval(this.K, Path.Direction.CCW);
        } else {
            float fA = ViewUtils.a(this.f514w ? this.D : this.B, this.f509r);
            float fA2 = ViewUtils.a(this.f514w ? this.B : this.D, this.f511t);
            float fA3 = ViewUtils.a(this.f514w ? this.C : this.E, this.f512u);
            float fA4 = ViewUtils.a(this.f514w ? this.E : this.C, this.f510s);
            this.J.addRoundRect(this.K, new float[]{fA, fA, fA2, fA2, fA3, fA3, fA4, fA4}, Path.Direction.CCW);
        }
        canvas.drawPath(this.J, this.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean c() {
        boolean z2;
        int[] drawableState = getDrawableState();
        int i = 0;
        int colorForState = this.F.getColorForState(drawableState, 0);
        boolean z3 = true;
        if (colorForState != this.G) {
            this.G = colorForState;
            Paint paint = this.k;
            if (paint != null) {
                paint.setColor(colorForState);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        List<ColorStateList> list = this.c;
        if (list == null || list.size() <= 0) {
            z3 = z2;
            break;
        }
        int size = this.c.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            iArr[i2] = this.c.get(i2).getColorForState(drawableState, 0);
        }
        int[] iArr2 = this.f505n;
        if (iArr2 != null && iArr2.length == size) {
            while (true) {
                int[] iArr3 = this.f505n;
                if (i >= iArr3.length) {
                    z3 = z2;
                    break;
                }
                if (iArr3[i] != iArr[i]) {
                    this.f505n = iArr;
                    break;
                }
                i++;
            }
        } else {
            this.f505n = iArr;
        }
        if (z3) {
            invalidate();
        }
        return z3;
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        c();
    }

    public float getAutoCropHeightWidthRatio() {
        return this.d;
    }

    public float getBgEndBottomRadius() {
        return this.E;
    }

    public float getBgEndTopRadius() {
        return this.D;
    }

    public float getBgLeftBottomRadius() {
        return this.f510s;
    }

    public float getBgLeftTopRadius() {
        return this.f509r;
    }

    public float getBgPaintWidth() {
        return this.f503l;
    }

    public float getBgRightBottomRadius() {
        return this.f512u;
    }

    public float getBgRightTopRadius() {
        return this.f511t;
    }

    public int getBgShapeColor() {
        return this.G;
    }

    public ShapeType getBgShapeType() {
        return this.f504m;
    }

    public float getBgStartBottomRadius() {
        return this.C;
    }

    public float getBgStartTopRadius() {
        return this.B;
    }

    public float getEndBottomRadius() {
        return this.A;
    }

    public float getEndTopRadius() {
        return this.f517z;
    }

    public float getGradientAngle() {
        return this.f506o;
    }

    public List<ColorStateList> getGradientColorStates() {
        return this.c;
    }

    public int[] getGradientColors() {
        return this.f505n;
    }

    public float[] getGradientPositions() {
        return this.f513v;
    }

    public Matrix getImageMatrix() {
        return this.a.d();
    }

    public float getLeftBottomRadius() {
        return this.f;
    }

    public float getLeftTopRadius() {
        return this.e;
    }

    public float getRightBottomRadius() {
        return this.h;
    }

    public float getRightTopRadius() {
        return this.g;
    }

    public ShapeScaleType getShapeScaleType() {
        return this.a.g();
    }

    public ShapeType getShapeType() {
        return this.j;
    }

    public float getStartBottomRadius() {
        return this.f516y;
    }

    public float getStartTopRadius() {
        return this.f515x;
    }

    public boolean isGradient() {
        return this.f508q;
    }

    public boolean isGradientRtlAngle() {
        return this.f507p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        b(canvas);
        a(canvas);
        this.I.reset();
        this.a.n();
        RectF rectFB = this.a.b();
        ShapeType shapeType = this.j;
        ShapeType shapeType2 = ShapeType.OVAL;
        if (shapeType == shapeType2) {
            this.I.addOval(rectFB, Path.Direction.CCW);
        } else if (shapeType == ShapeType.RECTANGLE) {
            float fA = ViewUtils.a(this.f514w ? this.f517z : this.f515x, this.e);
            float fA2 = ViewUtils.a(this.f514w ? this.f515x : this.f517z, this.g);
            float fA3 = ViewUtils.a(this.f514w ? this.f516y : this.A, this.h);
            float fA4 = ViewUtils.a(this.f514w ? this.A : this.f516y, this.f);
            this.I.addRoundRect(rectFB, new float[]{fA, fA, fA2, fA2, fA3, fA3, fA4, fA4}, Path.Direction.CCW);
        }
        ShapeType shapeType3 = this.j;
        if (shapeType3 != shapeType2 && shapeType3 != ShapeType.RECTANGLE) {
            super/*android.view.View*/.onDraw(canvas);
            return;
        }
        canvas.saveLayer(this.H, this.i, 31);
        canvas.drawPath(this.I, this.i);
        this.i.setXfermode(L);
        canvas.saveLayer(this.H, this.i, 31);
        super/*android.view.View*/.onDraw(canvas);
        canvas.restore();
        this.i.setXfermode(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super/*android.view.View*/.onSizeChanged(i, i2, i3, i4);
        this.H = new RectF(ViewUtils.b(this), getPaddingTop(), i - ViewUtils.c(this), i2 - getPaddingBottom());
    }

    public void setAutoCropHeightWidthRatio(float f) {
        this.d = f;
        ShapeImageViewAttacher shapeImageViewAttacher = this.a;
        if (shapeImageViewAttacher != null) {
            shapeImageViewAttacher.i(f);
            this.a.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgEndBottomRadius(float f) {
        this.E = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgEndTopRadius(float f) {
        this.D = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgLeftBottomRadius(float f) {
        this.f510s = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgLeftTopRadius(float f) {
        this.f509r = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgRadius(float f) {
        this.f509r = f;
        this.f510s = f;
        this.f511t = f;
        this.f512u = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgRelativeRadius(float f, float f2, float f3, float f4) {
        this.B = f;
        this.D = f2;
        this.E = f3;
        this.C = f4;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgRightBottomRadius(float f) {
        this.f512u = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgRightTopRadius(float f) {
        this.f511t = f;
        invalidate();
    }

    public void setBgShapeColor(@ColorInt int i) {
        setBgShapeColors(ColorStateList.valueOf(i));
    }

    public void setBgShapeColors(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        this.F = colorStateList;
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgShapeType(ShapeType shapeType) {
        this.f504m = shapeType;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgStartBottomRadius(float f) {
        this.C = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgStartTopRadius(float f) {
        this.B = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEndBottomRadius(float f) {
        this.A = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEndTopRadius(float f) {
        this.f517z = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super/*android.widget.ImageView*/.setFrame(i, i2, i3, i4);
        if (frame) {
            this.a.l();
        }
        return frame;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradient(boolean z2) {
        this.f508q = z2;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientAngle(float f) {
        this.f506o = f;
        invalidate();
    }

    public void setGradientColors(@NonNull @Size(min = 2) @ColorInt int[] iArr) {
        ColorStateList[] colorStateListArr = new ColorStateList[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            colorStateListArr[i] = ColorStateList.valueOf(iArr[i]);
        }
        setGradientColors(colorStateListArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientPositions(@Nullable float[] fArr) {
        this.f513v = fArr;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientRtlAngle(boolean z2) {
        this.f507p = z2;
        invalidate();
    }

    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        ShapeImageViewAttacher shapeImageViewAttacher = this.a;
        if (shapeImageViewAttacher != null) {
            shapeImageViewAttacher.l();
        }
    }

    public void setImageResource(int i) {
        super.setImageResource(i);
        ShapeImageViewAttacher shapeImageViewAttacher = this.a;
        if (shapeImageViewAttacher != null) {
            shapeImageViewAttacher.l();
        }
    }

    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        ShapeImageViewAttacher shapeImageViewAttacher = this.a;
        if (shapeImageViewAttacher != null) {
            shapeImageViewAttacher.l();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLeftBottomRadius(float f) {
        this.f = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setLeftTopRadius(float f) {
        this.e = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRadius(int i) {
        float f = i;
        this.e = f;
        this.g = f;
        this.f = f;
        this.h = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRelativeRadius(int i, int i2, int i3, int i4) {
        this.f515x = i;
        this.f517z = i2;
        this.A = i3;
        this.f516y = i4;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRightBottomRadius(float f) {
        this.h = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRightTopRadius(float f) {
        this.g = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setScaleType(ImageView.ScaleType scaleType) {
        super/*android.widget.ImageView*/.setScaleType(scaleType);
    }

    public void setShapeScaleType(ShapeScaleType shapeScaleType) {
        ShapeImageViewAttacher shapeImageViewAttacher = this.a;
        if (shapeImageViewAttacher == null) {
            this.b = shapeScaleType;
        } else {
            shapeImageViewAttacher.k(shapeScaleType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setShapeType(ShapeType shapeType) {
        this.j = shapeType;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStartBottomRadius(float f) {
        this.f516y = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStartTopRadius(float f) {
        this.f515x = f;
        invalidate();
    }

    public ShapeImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.f514w = false;
        this.I = new Path();
        this.J = new Path();
        this.f514w = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShapeImageView);
        this.b = ShapeScaleType.getType(typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeImageView_FlyJFish_shapeScaleType, 0));
        this.d = typedArrayObtainStyledAttributes.getFloat(R.styleable.ShapeImageView_FlyJFish_autoCrop_height_width_ratio, 2.0f);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_radius, 0.0f);
        this.e = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_left_top_radius, dimension);
        this.f = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_left_bottom_radius, dimension);
        this.g = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_right_top_radius, dimension);
        this.h = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_right_bottom_radius, dimension);
        this.f515x = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_start_top_radius, dimension);
        this.f516y = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_start_bottom_radius, dimension);
        this.f517z = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_end_top_radius, dimension);
        this.A = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_end_bottom_radius, dimension);
        this.j = ShapeType.getType(typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeImageView_FlyJFish_shape, 1));
        this.f504m = ShapeType.getType(typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeImageView_FlyJFish_shape_border, 0));
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.ShapeImageView_FlyJFish_shape_border_startColor);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.ShapeImageView_FlyJFish_shape_border_centerColor);
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.ShapeImageView_FlyJFish_shape_border_endColor);
        this.F = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.ShapeImageView_FlyJFish_shape_border_color);
        this.f506o = typedArrayObtainStyledAttributes.getFloat(R.styleable.ShapeImageView_FlyJFish_shape_border_angle, 0.0f);
        this.f507p = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ShapeImageView_FlyJFish_shape_border_rtl_angle, false);
        this.f508q = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ShapeImageView_FlyJFish_shape_border_gradient, false);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_width, 1.0f);
        this.f503l = dimension2;
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_radius, 0.0f);
        this.f509r = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_left_top_radius, dimension3);
        this.f510s = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_left_bottom_radius, dimension3);
        this.f511t = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_right_top_radius, dimension3);
        this.f512u = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_right_bottom_radius, dimension3);
        this.B = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_start_top_radius, dimension3);
        this.C = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_start_bottom_radius, dimension3);
        this.D = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_end_top_radius, dimension3);
        this.E = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShapeImageView_FlyJFish_shape_border_end_bottom_radius, dimension3);
        typedArrayObtainStyledAttributes.recycle();
        if (colorStateList != null) {
            arrayList.add(colorStateList);
        }
        if (colorStateList2 != null) {
            arrayList.add(colorStateList2);
        }
        if (colorStateList3 != null) {
            arrayList.add(colorStateList3);
        }
        if (arrayList.size() == 1) {
            arrayList.add(ColorStateList.valueOf(0));
        }
        if (this.F == null) {
            this.F = ColorStateList.valueOf(-16777216);
        }
        c();
        Paint paint = new Paint(1);
        this.k = paint;
        paint.setColor(this.G);
        paint.setStrokeWidth(dimension2);
        paint.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint(1);
        this.i = paint2;
        paint2.setXfermode(null);
        init();
    }

    public void setGradientColors(@NonNull ColorStateList[] colorStateListArr) {
        this.c.clear();
        this.c.addAll(Arrays.asList(colorStateListArr));
        if (this.c.size() == 1) {
            this.c.add(ColorStateList.valueOf(0));
        }
        if (this.f513v != null && this.c.size() != this.f513v.length) {
            this.f513v = null;
        }
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setBgRadius(float f, float f2, float f3, float f4) {
        this.f509r = f;
        this.f511t = f2;
        this.f512u = f3;
        this.f510s = f4;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRadius(int i, int i2, int i3, int i4) {
        this.e = i;
        this.g = i2;
        this.h = i3;
        this.f = i4;
        invalidate();
    }

    public enum ShapeScaleType implements Serializable {
        FIT_XY(1),
        FIT_START(2),
        FIT_CENTER(3),
        FIT_END(4),
        CENTER(5),
        CENTER_CROP(6),
        CENTER_INSIDE(7),
        START_CROP(8),
        END_CROP(9),
        AUTO_START_CENTER_CROP(10),
        AUTO_END_CENTER_CROP(11);

        final int type;

        ShapeScaleType(int i) {
            this.type = i;
        }

        public static ImageView.ScaleType getScaleType(ShapeScaleType shapeScaleType) {
            if (shapeScaleType == FIT_XY) {
                return ImageView.ScaleType.FIT_XY;
            }
            if (shapeScaleType == FIT_START) {
                return ImageView.ScaleType.FIT_START;
            }
            if (shapeScaleType == FIT_CENTER) {
                return ImageView.ScaleType.FIT_CENTER;
            }
            if (shapeScaleType == FIT_END) {
                return ImageView.ScaleType.FIT_END;
            }
            if (shapeScaleType == CENTER) {
                return ImageView.ScaleType.CENTER;
            }
            if (shapeScaleType == CENTER_CROP) {
                return ImageView.ScaleType.CENTER_CROP;
            }
            if (shapeScaleType == CENTER_INSIDE) {
                return ImageView.ScaleType.CENTER_INSIDE;
            }
            return null;
        }

        public static ShapeScaleType getType(int i) {
            if (i == 1) {
                return FIT_XY;
            }
            if (i == 2) {
                return FIT_START;
            }
            if (i == 3) {
                return FIT_CENTER;
            }
            if (i == 4) {
                return FIT_END;
            }
            if (i == 5) {
                return CENTER;
            }
            if (i == 6) {
                return CENTER_CROP;
            }
            if (i == 7) {
                return CENTER_INSIDE;
            }
            if (i == 8) {
                return START_CROP;
            }
            if (i == 9) {
                return END_CROP;
            }
            if (i == 10) {
                return AUTO_START_CENTER_CROP;
            }
            if (i == 11) {
                return AUTO_END_CENTER_CROP;
            }
            return null;
        }

        public static ShapeScaleType getType(ImageView.ScaleType scaleType) {
            if (scaleType == ImageView.ScaleType.FIT_XY) {
                return FIT_XY;
            }
            if (scaleType == ImageView.ScaleType.FIT_START) {
                return FIT_START;
            }
            if (scaleType == ImageView.ScaleType.FIT_CENTER) {
                return FIT_CENTER;
            }
            if (scaleType == ImageView.ScaleType.FIT_END) {
                return FIT_END;
            }
            if (scaleType == ImageView.ScaleType.CENTER) {
                return CENTER;
            }
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                return CENTER_CROP;
            }
            if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
                return CENTER_INSIDE;
            }
            return null;
        }

        public int getType() {
            return this.type;
        }
    }
}
