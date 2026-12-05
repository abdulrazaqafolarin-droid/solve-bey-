package com.hjq.shape.drawable;

import android.annotation.SuppressLint;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.google.firebase.perf.util.Constants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class ShapeDrawable extends Drawable {
    public ShapeState a;
    public final Paint b;
    public Rect c;
    public final Paint d;
    public Paint e;
    public ColorFilter f;
    public int g;
    public boolean h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Path l;
    public Paint m;
    public boolean n;
    public boolean o;
    public Path p;
    public boolean q;
    public int r;

    public ShapeDrawable() {
        this(new ShapeState());
    }

    public final Path a(ShapeState shapeState) {
        Path path = this.p;
        if (path != null && (!shapeState.useLevelForShape || !this.q)) {
            return path;
        }
        this.q = false;
        float level = shapeState.useLevelForShape ? (getLevel() * 360.0f) / 10000.0f : 360.0f;
        RectF rectF = new RectF(this.j);
        float fWidth = rectF.width() / 2.0f;
        float fHeight = rectF.height() / 2.0f;
        int i = shapeState.ringThicknessSize;
        float fWidth2 = i != -1 ? i : rectF.width() / shapeState.ringThicknessRatio;
        int i2 = shapeState.ringInnerRadiusSize;
        float fWidth3 = i2 != -1 ? i2 : rectF.width() / shapeState.ringInnerRadiusRatio;
        RectF rectF2 = new RectF(rectF);
        rectF2.inset(fWidth - fWidth3, fHeight - fWidth3);
        RectF rectF3 = new RectF(rectF2);
        float f = -fWidth2;
        rectF3.inset(f, f);
        Path path2 = this.p;
        if (path2 == null) {
            this.p = new Path();
        } else {
            path2.reset();
        }
        Path path3 = this.p;
        if (level >= 360.0f || level <= -360.0f) {
            path3.addOval(rectF3, Path.Direction.CW);
            path3.addOval(rectF2, Path.Direction.CCW);
        } else {
            path3.setFillType(Path.FillType.EVEN_ODD);
            float f2 = fWidth + fWidth3;
            path3.moveTo(f2, fHeight);
            path3.lineTo(f2 + fWidth2, fHeight);
            path3.arcTo(rectF3, 0.0f, level, false);
            path3.arcTo(rectF2, level, -level, false);
            path3.close();
        }
        return path3;
    }

    public final boolean b() {
        if (!this.n) {
            return !this.j.isEmpty();
        }
        this.n = false;
        Rect bounds = getBounds();
        float strokeWidth = this.d.getStrokeWidth() * 0.5f;
        ShapeState shapeState = this.a;
        float f = bounds.left + strokeWidth;
        int i = shapeState.shadowSize;
        float f2 = f + i;
        float f3 = bounds.top + strokeWidth + i;
        float f4 = (bounds.right - strokeWidth) - i;
        float f5 = (bounds.bottom - strokeWidth) - i;
        this.j.set(f2, f3, f4, f5);
        ShapeState shapeState2 = this.a;
        int i2 = shapeState2.shadowOffsetX;
        if (i2 > 0) {
            f2 += i2;
        } else {
            f4 += i2;
        }
        int i3 = shapeState2.shadowOffsetY;
        if (i3 > 0) {
            f3 += i3;
        } else {
            f5 += i3;
        }
        this.k.set(f2, f3, f4, f5);
        float[] fArr = null;
        if (shapeState.solidColors == null) {
            this.b.setShader(null);
        }
        if (shapeState.strokeColors == null) {
            this.d.setShader(null);
        }
        int[] iArr = shapeState.solidColors;
        if (iArr != null) {
            RectF rectF = this.j;
            int i4 = shapeState.solidGradientType;
            if (i4 == 0) {
                float[] fArrA = ShapeDrawableUtils.a(this.r, this.j, shapeState.useLevel ? getLevel() / 10000.0f : 1.0f, shapeState.solidGradientOrientation);
                this.b.setShader(new LinearGradient(fArrA[0], fArrA[1], fArrA[2], fArrA[3], shapeState.solidColors, shapeState.positions, Shader.TileMode.CLAMP));
            } else if (i4 == 1) {
                float f6 = rectF.left;
                float f7 = f6 + ((rectF.right - f6) * shapeState.solidCenterX);
                float f8 = rectF.top;
                this.b.setShader(new RadialGradient(f7, f8 + ((rectF.bottom - f8) * shapeState.solidCenterY), (shapeState.useLevel ? getLevel() / 10000.0f : 1.0f) * shapeState.gradientRadius, shapeState.solidColors, (float[]) null, Shader.TileMode.CLAMP));
            } else if (i4 == 2) {
                float f9 = rectF.left;
                float f10 = f9 + ((rectF.right - f9) * shapeState.solidCenterX);
                float f11 = rectF.top;
                float f12 = f11 + ((rectF.bottom - f11) * shapeState.solidCenterY);
                if (shapeState.useLevel) {
                    int[] iArr2 = shapeState.tempSolidColors;
                    int length = iArr.length;
                    if (iArr2 == null || iArr2.length != length + 1) {
                        iArr2 = new int[length + 1];
                        shapeState.tempSolidColors = iArr2;
                    }
                    System.arraycopy(iArr, 0, iArr2, 0, length);
                    int i5 = length - 1;
                    iArr2[length] = shapeState.solidColors[i5];
                    float[] fArr2 = shapeState.tempSolidPositions;
                    float f13 = 1.0f / i5;
                    if (fArr2 == null || fArr2.length != length + 1) {
                        fArr2 = new float[length + 1];
                        shapeState.tempSolidPositions = fArr2;
                    }
                    float level = getLevel() / 10000.0f;
                    for (int i6 = 0; i6 < length; i6++) {
                        fArr2[i6] = i6 * f13 * level;
                    }
                    fArr2[length] = 1.0f;
                    int[] iArr3 = iArr2;
                    fArr = fArr2;
                    iArr = iArr3;
                }
                this.b.setShader(new SweepGradient(f10, f12, iArr, fArr));
            }
            if (!shapeState.hasSolidColor) {
                this.b.setColor(-16777216);
            }
        }
        if (shapeState.strokeColors != null) {
            float[] fArrA2 = ShapeDrawableUtils.a(this.r, this.j, shapeState.useLevel ? getLevel() / 10000.0f : 1.0f, shapeState.strokeGradientOrientation);
            this.d.setShader(new LinearGradient(fArrA2[0], fArrA2[1], fArrA2[2], fArrA2[3], shapeState.strokeColors, shapeState.positions, Shader.TileMode.CLAMP));
            if (!shapeState.hasStrokeColor) {
                this.d.setColor(-16777216);
            }
        }
        return !this.j.isEmpty();
    }

    public final void c(ShapeState shapeState) {
        if (shapeState.hasSolidColor) {
            this.b.setColor(shapeState.solidColor);
        } else if (shapeState.solidColors == null) {
            this.b.setColor(0);
        } else {
            this.b.setColor(-16777216);
        }
        this.c = shapeState.padding;
        if (shapeState.strokeSize >= 0) {
            if (shapeState.hasStrokeColor) {
                setStrokeColor(shapeState.strokeColor);
            } else {
                setStrokeColor(shapeState.strokeColors);
            }
            setStrokeSize(shapeState.strokeSize);
            setStrokeDashSize(shapeState.strokeDashSize);
            setStrokeDashGap(shapeState.strokeDashGap);
        }
    }

    public final int d(int i) {
        int i2 = this.g;
        return (i * (i2 + (i2 >> 7))) >> 8;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x01eb  */
    @Override // android.graphics.drawable.Drawable
    @SuppressLint({"WrongConstant"})
    public void draw(@NonNull Canvas canvas) {
        int i;
        int absoluteGravity;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        if (b()) {
            int alpha = this.b.getAlpha();
            int alpha2 = this.d.getAlpha();
            int iD = d(alpha);
            int iD2 = d(alpha2);
            boolean z = this.a.shadowSize > 0;
            boolean z2 = iD2 > 0 && this.d.getStrokeWidth() > 0.0f;
            boolean z3 = iD > 0;
            ShapeState shapeState = this.a;
            boolean z4 = z2 && z3 && shapeState.shapeType != 2 && iD2 < 255 && (this.g < 255 || this.f != null);
            if (z4) {
                if (this.m == null) {
                    this.m = new Paint();
                }
                this.m.setDither(this.h);
                this.m.setAlpha(this.g);
                this.m.setColorFilter(this.f);
                float strokeWidth = this.d.getStrokeWidth();
                RectF rectF = this.j;
                float f7 = rectF.left - strokeWidth;
                float f8 = rectF.top - strokeWidth;
                float f9 = rectF.right + strokeWidth;
                float f10 = rectF.bottom + strokeWidth;
                Paint paint = this.m;
                i = Constants.MAX_HOST_LENGTH;
                ShapeDrawableUtils.b(canvas, f7, f8, f9, f10, paint);
                this.b.setColorFilter(null);
                this.d.setColorFilter(null);
            } else {
                i = 255;
                this.b.setAlpha(iD);
                this.b.setDither(this.h);
                this.b.setColorFilter(this.f);
                if (this.f != null && !this.a.hasSolidColor) {
                    this.b.setColor(this.g << 24);
                }
                if (z2) {
                    this.d.setAlpha(iD2);
                    this.d.setDither(this.h);
                    this.d.setColorFilter(this.f);
                }
            }
            if (z) {
                if (this.e == null) {
                    Paint paint2 = new Paint();
                    this.e = paint2;
                    paint2.setColor(0);
                    this.e.setStyle(Paint.Style.STROKE);
                }
                if (z2) {
                    this.e.setStrokeWidth(this.d.getStrokeWidth());
                } else {
                    this.e.setStrokeWidth(this.a.shadowSize / 4.0f);
                }
                int iC = this.a.shadowColor;
                int iC2 = ShapeDrawableUtils.c(iC, i);
                int i2 = this.a.shadowColor;
                if (iC2 == i2) {
                    iC = ShapeDrawableUtils.c(i2, 254);
                }
                this.e.setColor(iC);
                if (Build.VERSION.SDK_INT >= 28) {
                    f5 = this.a.shadowSize;
                    f6 = 2.0f;
                } else {
                    f5 = this.a.shadowSize;
                    f6 = 3.0f;
                }
                this.e.setMaskFilter(new BlurMaskFilter(f5 / f6, BlurMaskFilter.Blur.NORMAL));
            } else {
                Paint paint3 = this.e;
                if (paint3 != null) {
                    paint3.clearShadowLayer();
                }
            }
            int i3 = shapeState.shapeType;
            if (i3 != 0) {
                if (i3 == 1) {
                    if (z) {
                        canvas.drawOval(this.k, this.e);
                    }
                    canvas.drawOval(this.j, this.b);
                    if (z2) {
                        canvas.drawOval(this.j, this.d);
                    }
                } else if (i3 == 2) {
                    RectF rectF2 = this.j;
                    Drawable.Callback callback = getCallback();
                    if (callback instanceof View) {
                        absoluteGravity = Gravity.getAbsoluteGravity(shapeState.lineGravity, ((View) callback).getContext().getResources().getConfiguration().getLayoutDirection());
                    } else {
                        absoluteGravity = shapeState.lineGravity;
                    }
                    if (absoluteGravity != 3) {
                        if (absoluteGravity == 5) {
                            float f11 = rectF2.right;
                            f = rectF2.bottom;
                            f3 = f11;
                            f4 = f3;
                            f2 = 0.0f;
                        } else if (absoluteGravity == 48) {
                            f3 = rectF2.right;
                            f2 = 0.0f;
                            f = 0.0f;
                        } else if (absoluteGravity != 80) {
                            float fCenterY = rectF2.centerY();
                            float f12 = rectF2.left;
                            f3 = rectF2.right;
                            f2 = fCenterY;
                            f = f2;
                            f4 = f12;
                        } else {
                            float f13 = rectF2.bottom;
                            f3 = rectF2.right;
                            f2 = f13;
                            f = f2;
                        }
                        if (z) {
                            canvas.drawLine(f4, f2, f3, f, this.e);
                        }
                        canvas.drawLine(f4, f2, f3, f, this.d);
                    } else {
                        f = rectF2.bottom;
                        f2 = 0.0f;
                        f3 = 0.0f;
                    }
                    f4 = 0.0f;
                    if (z) {
                        canvas.drawLine(f4, f2, f3, f, this.e);
                    }
                    canvas.drawLine(f4, f2, f3, f, this.d);
                } else if (i3 == 3) {
                    Path pathA = a(shapeState);
                    if (z) {
                        canvas.drawPath(pathA, this.e);
                    }
                    canvas.drawPath(pathA, this.b);
                    if (z2) {
                        canvas.drawPath(pathA, this.d);
                    }
                }
            } else if (shapeState.radiusArray != null) {
                if (this.q || this.n) {
                    this.i.reset();
                    this.i.addRoundRect(this.j, shapeState.radiusArray, Path.Direction.CW);
                    this.n = false;
                    this.q = false;
                }
                if (z) {
                    this.l.reset();
                    this.l.addRoundRect(this.k, shapeState.radiusArray, Path.Direction.CW);
                    canvas.drawPath(this.l, this.e);
                }
                canvas.drawPath(this.i, this.b);
                if (z2) {
                    canvas.drawPath(this.i, this.d);
                }
            } else {
                float f14 = shapeState.radius;
                if (f14 > 0.0f) {
                    float fMin = Math.min(this.j.width(), this.j.height()) * 0.5f;
                    if (f14 > fMin) {
                        f14 = fMin;
                    }
                    if (z) {
                        canvas.drawRoundRect(this.k, f14, f14, this.e);
                    }
                    canvas.drawRoundRect(this.j, f14, f14, this.b);
                    if (z2) {
                        canvas.drawRoundRect(this.j, f14, f14, this.d);
                    }
                } else {
                    if (z) {
                        canvas.drawRect(this.k, this.e);
                    }
                    if (this.b.getColor() != 0 || this.f != null || this.b.getShader() != null) {
                        canvas.drawRect(this.j, this.b);
                    }
                    if (z2) {
                        canvas.drawRect(this.j, this.d);
                    }
                }
            }
            if (z4) {
                canvas.restore();
                return;
            }
            this.b.setAlpha(alpha);
            if (z2) {
                this.d.setAlpha(alpha2);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.a.changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        this.a.changingConfigurations = getChangingConfigurations();
        return this.a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.height;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.width;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.a.opaque ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.c;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public ShapeState getShapeState() {
        return this.a;
    }

    public void intoBackground(View view) {
        ShapeState shapeState = this.a;
        if (shapeState.strokeDashGap > 0.0f || shapeState.shadowSize > 0) {
            view.setLayerType(1, null);
        }
        view.setBackground(this);
        setLayoutDirection(view.getLayoutDirection());
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        if (!this.o && super.mutate() == this) {
            ShapeState shapeState = new ShapeState(this.a);
            this.a = shapeState;
            c(shapeState);
            this.o = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.p = null;
        this.q = true;
        this.n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i) {
        this.r = i;
        return this.a.shapeType == 2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i) {
        super.onLevelChange(i);
        this.n = true;
        this.q = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (i != this.g) {
            this.g = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.f) {
            this.f = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z) {
        if (z != this.h) {
            this.h = z;
            invalidateSelf();
        }
    }

    public ShapeDrawable setHeight(int i) {
        this.a.height = i;
        this.q = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setLineGravity(int i) {
        this.a.lineGravity = i;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setPadding(int i, int i2, int i3, int i4) {
        return setPadding(new Rect(i, i2, i3, i4));
    }

    public ShapeDrawable setRadius(float f) {
        this.a.setCornerRadius(f);
        this.q = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingInnerRadiusRatio(float f) {
        ShapeState shapeState = this.a;
        shapeState.ringInnerRadiusRatio = f;
        shapeState.ringInnerRadiusSize = -1;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingInnerRadiusSize(int i) {
        ShapeState shapeState = this.a;
        shapeState.ringInnerRadiusSize = i;
        shapeState.ringInnerRadiusRatio = 0.0f;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingThicknessRatio(float f) {
        ShapeState shapeState = this.a;
        shapeState.ringThicknessRatio = f;
        shapeState.ringThicknessSize = -1;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRingThicknessSize(int i) {
        ShapeState shapeState = this.a;
        shapeState.ringThicknessSize = i;
        shapeState.ringThicknessRatio = 0.0f;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowColor(@ColorInt int i) {
        this.a.shadowColor = i;
        this.q = true;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetX(int i) {
        this.a.shadowOffsetX = i;
        this.q = true;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowOffsetY(int i) {
        this.a.shadowOffsetY = i;
        this.q = true;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setShadowSize(int i) {
        this.a.shadowSize = i;
        this.q = true;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidColor(@ColorInt int i, @ColorInt int i2) {
        return setSolidColor(i, i2);
    }

    public ShapeDrawable setSolidGradientCenterX(float f) {
        this.a.solidCenterX = f;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientCenterY(float f) {
        this.a.solidCenterY = f;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientOrientation(ShapeGradientOrientation shapeGradientOrientation) {
        this.a.solidGradientOrientation = shapeGradientOrientation;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientRadius(float f) {
        this.a.gradientRadius = f;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidGradientType(int i) {
        this.a.setSolidGradientType(i);
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeColor(@ColorInt int i, @ColorInt int i2) {
        return setStrokeColor(i, i2);
    }

    public ShapeDrawable setStrokeDashGap(float f) {
        ShapeState shapeState = this.a;
        shapeState.strokeDashGap = f;
        this.d.setPathEffect(shapeState.strokeDashSize > 0.0f ? new DashPathEffect(new float[]{this.a.strokeDashSize, f}, 0.0f) : null);
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeDashSize(float f) {
        this.a.strokeDashSize = f;
        this.d.setPathEffect(f > 0.0f ? new DashPathEffect(new float[]{f, this.a.strokeDashGap}, 0.0f) : null);
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeGradientOrientation(ShapeGradientOrientation shapeGradientOrientation) {
        this.a.strokeGradientOrientation = shapeGradientOrientation;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeSize(int i) {
        this.a.setStrokeSize(i);
        this.d.setStrokeWidth(i);
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setType(int i) {
        this.p = null;
        this.a.setType(i);
        this.q = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setUseLevel(boolean z) {
        this.a.useLevel = z;
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setWidth(int i) {
        this.a.width = i;
        this.q = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable(ShapeState shapeState) {
        this.b = new Paint(1);
        Paint paint = new Paint(1);
        this.d = paint;
        this.g = Constants.MAX_HOST_LENGTH;
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Path();
        this.q = true;
        this.a = shapeState;
        c(shapeState);
        this.n = true;
        this.o = false;
        paint.setStyle(Paint.Style.STROKE);
    }

    public ShapeDrawable setPadding(Rect rect) {
        this.c = rect;
        this.q = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setSolidColor(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        return setSolidColor(i, i2, i3);
    }

    public ShapeDrawable setStrokeColor(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        return setStrokeColor(i, i2, i3);
    }

    public ShapeDrawable setSolidColor(@ColorInt int... iArr) {
        this.a.setSolidColor(iArr);
        if (iArr == null) {
            this.b.setColor(0);
        } else if (iArr.length == 1) {
            this.b.setColor(iArr[0]);
            this.b.clearShadowLayer();
        }
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setStrokeColor(@ColorInt int... iArr) {
        this.a.setStrokeColor(iArr);
        if (iArr == null) {
            this.d.setColor(0);
        } else if (iArr.length == 1) {
            this.d.setColor(iArr[0]);
            this.d.clearShadowLayer();
        }
        this.n = true;
        invalidateSelf();
        return this;
    }

    public ShapeDrawable setRadius(float f, float f2, float f3, float f4) {
        if (f == f2 && f == f3 && f == f4) {
            return setRadius(f);
        }
        this.a.setCornerRadii(new float[]{f, f, f2, f2, f4, f4, f3, f3});
        this.q = true;
        invalidateSelf();
        return this;
    }
}
