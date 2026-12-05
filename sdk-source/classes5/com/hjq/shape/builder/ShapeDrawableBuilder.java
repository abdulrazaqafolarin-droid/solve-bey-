package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hjq.shape.config.IShapeDrawableStyleable;
import com.hjq.shape.drawable.ShapeDrawable;
import com.hjq.shape.drawable.ShapeGradientOrientation;
import com.hjq.shape.other.ExtendStateListDrawable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ShapeDrawableBuilder {
    public int[] A;
    public ShapeGradientOrientation B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public float K;
    public int L;
    public float M;
    public int N;
    public final View a;
    public int b;
    public int c;
    public int d;
    public int e;
    public Integer f;
    public Integer g;
    public Integer h;
    public Integer i;
    public Integer j;
    public float k;
    public float l;
    public float m;
    public float n;
    public int[] o;
    public ShapeGradientOrientation p;
    public int q;
    public float r;
    public float s;
    public int t;
    public int u;
    public Integer v;
    public Integer w;
    public Integer x;
    public Integer y;
    public Integer z;

    public ShapeDrawableBuilder(View view, TypedArray typedArray, IShapeDrawableStyleable iShapeDrawableStyleable) {
        this.a = view;
        this.b = typedArray.getInt(iShapeDrawableStyleable.getShapeTypeStyleable(), 0);
        this.c = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeWidthStyleable(), -1);
        this.d = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShapeHeightStyleable(), -1);
        this.e = typedArray.getColor(iShapeDrawableStyleable.getSolidColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidPressedColorStyleable())) {
            this.f = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidPressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getSolidCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getSolidCheckedColorStyleable())) {
            this.g = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidDisabledColorStyleable())) {
            this.h = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidFocusedColorStyleable())) {
            this.i = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidSelectedColorStyleable())) {
            this.j = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getSolidSelectedColorStyleable(), 0));
        }
        int layoutDirection = view.getLayoutDirection();
        int dimensionPixelSize = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusStyleable(), 0);
        float f = dimensionPixelSize;
        this.n = f;
        this.m = f;
        this.l = f;
        this.k = f;
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInTopStartStyleable())) {
            if (layoutDirection != 1) {
                this.k = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopStartStyleable(), dimensionPixelSize);
            } else {
                this.l = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopStartStyleable(), dimensionPixelSize);
            }
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInTopEndStyleable())) {
            if (layoutDirection != 1) {
                this.l = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopEndStyleable(), dimensionPixelSize);
            } else {
                this.k = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopEndStyleable(), dimensionPixelSize);
            }
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInBottomStartStyleable())) {
            if (layoutDirection != 1) {
                this.m = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomStartStyleable(), dimensionPixelSize);
            } else {
                this.n = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomStartStyleable(), dimensionPixelSize);
            }
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInBottomEndStyleable())) {
            if (layoutDirection != 1) {
                this.n = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomEndStyleable(), dimensionPixelSize);
            } else {
                this.m = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomEndStyleable(), dimensionPixelSize);
            }
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInTopLeftStyleable())) {
            this.k = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopLeftStyleable(), dimensionPixelSize);
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInTopRightStyleable())) {
            this.l = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInTopRightStyleable(), dimensionPixelSize);
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInBottomLeftStyleable())) {
            this.m = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomLeftStyleable(), dimensionPixelSize);
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getRadiusInBottomRightStyleable())) {
            this.n = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getRadiusInBottomRightStyleable(), dimensionPixelSize);
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getSolidGradientCenterColorStyleable())) {
                this.o = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientEndColorStyleable(), 0)};
            } else {
                this.o = new int[]{typedArray.getColor(iShapeDrawableStyleable.getSolidGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getSolidGradientEndColorStyleable(), 0)};
            }
        }
        this.p = a(typedArray.getInt(iShapeDrawableStyleable.getSolidGradientOrientationStyleable(), 0));
        this.q = typedArray.getInt(iShapeDrawableStyleable.getSolidGradientTypeStyleable(), 0);
        this.r = typedArray.getFloat(iShapeDrawableStyleable.getSolidGradientCenterXStyleable(), 0.5f);
        this.s = typedArray.getFloat(iShapeDrawableStyleable.getSolidGradientCenterYStyleable(), 0.5f);
        this.t = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getSolidGradientRadiusStyleable(), dimensionPixelSize);
        this.u = typedArray.getColor(iShapeDrawableStyleable.getStrokeColorStyleable(), 0);
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokePressedColorStyleable())) {
            this.v = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokePressedColorStyleable(), 0));
        }
        if (iShapeDrawableStyleable.getStrokeCheckedColorStyleable() > 0 && typedArray.hasValue(iShapeDrawableStyleable.getStrokeCheckedColorStyleable())) {
            this.w = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeCheckedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeDisabledColorStyleable())) {
            this.x = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeDisabledColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeFocusedColorStyleable())) {
            this.y = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeFocusedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeSelectedColorStyleable())) {
            this.z = Integer.valueOf(typedArray.getColor(iShapeDrawableStyleable.getStrokeSelectedColorStyleable(), 0));
        }
        if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable()) && typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable())) {
            if (typedArray.hasValue(iShapeDrawableStyleable.getStrokeGradientCenterColorStyleable())) {
                this.A = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientCenterColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable(), 0)};
            } else {
                this.A = new int[]{typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientStartColorStyleable(), 0), typedArray.getColor(iShapeDrawableStyleable.getStrokeGradientEndColorStyleable(), 0)};
            }
        }
        this.B = a(typedArray.getInt(iShapeDrawableStyleable.getStrokeGradientOrientationStyleable(), 0));
        this.C = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeSizeStyleable(), 0);
        this.D = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeDashSizeStyleable(), 0);
        this.E = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getStrokeDashGapStyleable(), 0);
        this.F = typedArray.getDimensionPixelSize(iShapeDrawableStyleable.getShadowSizeStyleable(), 0);
        this.G = typedArray.getColor(iShapeDrawableStyleable.getShadowColorStyleable(), 268435456);
        this.H = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetXStyleable(), 0);
        this.I = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getShadowOffsetYStyleable(), 0);
        this.J = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getRingInnerRadiusSizeStyleable(), -1);
        this.K = typedArray.getFloat(iShapeDrawableStyleable.getRingInnerRadiusRatioStyleable(), 3.0f);
        this.L = typedArray.getDimensionPixelOffset(iShapeDrawableStyleable.getRingThicknessSizeStyleable(), -1);
        this.M = typedArray.getFloat(iShapeDrawableStyleable.getRingThicknessRatioStyleable(), 9.0f);
        this.N = typedArray.getInt(iShapeDrawableStyleable.getLineGravityStyleable(), 17);
    }

    public final ShapeGradientOrientation a(int i) {
        switch (i) {
            case 10:
                return ShapeGradientOrientation.START_TO_END;
            case 45:
                return ShapeGradientOrientation.BOTTOM_LEFT_TO_TOP_RIGHT;
            case 90:
                return ShapeGradientOrientation.BOTTOM_TO_TOP;
            case 135:
                return ShapeGradientOrientation.BOTTOM_RIGHT_TO_TOP_LEFT;
            case 180:
                return ShapeGradientOrientation.RIGHT_TO_LEFT;
            case 225:
                return ShapeGradientOrientation.TOP_RIGHT_TO_BOTTOM_LEFT;
            case 270:
                return ShapeGradientOrientation.TOP_TO_BOTTOM;
            case 315:
                return ShapeGradientOrientation.TOP_LEFT_TO_BOTTOM_RIGHT;
            case 450:
                return ShapeGradientOrientation.BOTTOM_START_TO_TOP_END;
            case 1350:
                return ShapeGradientOrientation.BOTTOM_END_TO_TOP_START;
            case 1800:
                return ShapeGradientOrientation.END_TO_START;
            case 2250:
                return ShapeGradientOrientation.TOP_END_TO_BOTTOM_START;
            case 3150:
                return ShapeGradientOrientation.TOP_START_TO_BOTTOM_END;
            default:
                return ShapeGradientOrientation.LEFT_TO_RIGHT;
        }
    }

    public Drawable buildBackgroundDrawable() {
        Drawable background = this.a.getBackground();
        boolean z = true;
        boolean z2 = (this.f == null && this.g == null && this.h == null && this.i == null && this.j == null) ? false : true;
        if (this.v == null && this.w == null && this.x == null && this.y == null && this.z == null) {
            z = false;
        }
        if (!isSolidGradientColorsEnable() && !isStrokeGradientColorsEnable() && this.e == 0 && !z2 && this.u == 0 && !z) {
            return background;
        }
        ShapeDrawable shapeDrawableConvertShapeDrawable = background instanceof ExtendStateListDrawable ? convertShapeDrawable(((ExtendStateListDrawable) background).getDefaultDrawable()) : convertShapeDrawable(background);
        refreshShapeDrawable(shapeDrawableConvertShapeDrawable, null, null);
        if (!z2 && !z) {
            return shapeDrawableConvertShapeDrawable;
        }
        ExtendStateListDrawable extendStateListDrawable = new ExtendStateListDrawable();
        if (this.f != null || this.v != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable2 = convertShapeDrawable(extendStateListDrawable.getPressedDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable2, this.f, this.v);
            extendStateListDrawable.setPressedDrawable(shapeDrawableConvertShapeDrawable2);
        }
        if (this.g != null || this.w != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable3 = convertShapeDrawable(extendStateListDrawable.getCheckDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable3, this.g, this.w);
            extendStateListDrawable.setCheckDrawable(shapeDrawableConvertShapeDrawable3);
        }
        if (this.h != null || this.x != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable4 = convertShapeDrawable(extendStateListDrawable.getDisabledDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable4, this.h, this.x);
            extendStateListDrawable.setDisabledDrawable(shapeDrawableConvertShapeDrawable4);
        }
        if (this.i != null || this.y != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable5 = convertShapeDrawable(extendStateListDrawable.getFocusedDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable5, this.i, this.y);
            extendStateListDrawable.setFocusedDrawable(shapeDrawableConvertShapeDrawable5);
        }
        if (this.j != null || this.z != null) {
            ShapeDrawable shapeDrawableConvertShapeDrawable6 = convertShapeDrawable(extendStateListDrawable.getSelectDrawable());
            refreshShapeDrawable(shapeDrawableConvertShapeDrawable6, this.j, this.z);
            extendStateListDrawable.setSelectDrawable(shapeDrawableConvertShapeDrawable6);
        }
        extendStateListDrawable.setDefaultDrawable(shapeDrawableConvertShapeDrawable);
        return extendStateListDrawable;
    }

    public void clearSolidGradientColors() {
        this.o = null;
    }

    public void clearStrokeGradientColors() {
        this.A = null;
    }

    @NonNull
    public ShapeDrawable convertShapeDrawable(Drawable drawable) {
        return drawable instanceof ShapeDrawable ? (ShapeDrawable) drawable : new ShapeDrawable();
    }

    public float getBottomLeftRadius() {
        return this.m;
    }

    public float getBottomRightRadius() {
        return this.n;
    }

    public int getHeight() {
        return this.d;
    }

    public int getLineGravity() {
        return this.N;
    }

    public float getRingInnerRadiusRatio() {
        return this.K;
    }

    public int getRingInnerRadiusSize() {
        return this.J;
    }

    public float getRingThicknessRatio() {
        return this.M;
    }

    public int getRingThicknessSize() {
        return this.L;
    }

    public int getShadowColor() {
        return this.G;
    }

    public int getShadowOffsetX() {
        return this.H;
    }

    public int getShadowOffsetY() {
        return this.I;
    }

    public int getShadowSize() {
        return this.F;
    }

    @Nullable
    public Integer getSolidCheckedColor() {
        return this.g;
    }

    public int getSolidColor() {
        return this.e;
    }

    @Nullable
    public Integer getSolidDisabledColor() {
        return this.h;
    }

    @Nullable
    public Integer getSolidFocusedColor() {
        return this.i;
    }

    public float getSolidGradientCenterX() {
        return this.r;
    }

    public float getSolidGradientCenterY() {
        return this.s;
    }

    @Nullable
    public int[] getSolidGradientColors() {
        return this.o;
    }

    public ShapeGradientOrientation getSolidGradientOrientation() {
        return this.p;
    }

    public int getSolidGradientRadius() {
        return this.t;
    }

    public int getSolidGradientType() {
        return this.q;
    }

    @Nullable
    public Integer getSolidPressedColor() {
        return this.f;
    }

    @Nullable
    public Integer getSolidSelectedColor() {
        return this.j;
    }

    @Nullable
    public Integer getStrokeCheckedColor() {
        return this.w;
    }

    public int getStrokeColor() {
        return this.u;
    }

    public int getStrokeDashGap() {
        return this.E;
    }

    public int getStrokeDashSize() {
        return this.D;
    }

    @Nullable
    public Integer getStrokeDisabledColor() {
        return this.x;
    }

    @Nullable
    public Integer getStrokeFocusedColor() {
        return this.y;
    }

    @Nullable
    public int[] getStrokeGradientColors() {
        return this.A;
    }

    public ShapeGradientOrientation getStrokeGradientOrientation() {
        return this.B;
    }

    @Nullable
    public Integer getStrokePressedColor() {
        return this.v;
    }

    @Nullable
    public Integer getStrokeSelectedColor() {
        return this.z;
    }

    public int getStrokeSize() {
        return this.C;
    }

    public float getTopLeftRadius() {
        return this.k;
    }

    public float getTopRightRadius() {
        return this.l;
    }

    public int getType() {
        return this.b;
    }

    public int getWidth() {
        return this.c;
    }

    public void intoBackground() {
        Drawable drawableBuildBackgroundDrawable = buildBackgroundDrawable();
        if (isStrokeDashLineEnable() || isShadowEnable()) {
            this.a.setLayerType(1, null);
        }
        this.a.setBackground(drawableBuildBackgroundDrawable);
    }

    public boolean isShadowEnable() {
        return this.F > 0;
    }

    public boolean isSolidGradientColorsEnable() {
        int[] iArr = this.o;
        return iArr != null && iArr.length > 0;
    }

    public boolean isStrokeDashLineEnable() {
        return this.E > 0;
    }

    public boolean isStrokeGradientColorsEnable() {
        int[] iArr = this.A;
        return iArr != null && iArr.length > 0;
    }

    public void refreshShapeDrawable(ShapeDrawable shapeDrawable, @Nullable Integer num, @Nullable Integer num2) {
        shapeDrawable.setType(this.b).setWidth(this.c).setHeight(this.d).setRadius(this.k, this.l, this.m, this.n);
        shapeDrawable.setSolidGradientType(this.q).setSolidGradientOrientation(this.p).setSolidGradientRadius(this.t).setSolidGradientCenterX(this.r).setSolidGradientCenterY(this.s);
        shapeDrawable.setStrokeGradientOrientation(this.B).setStrokeSize(this.C).setStrokeDashSize(this.D).setStrokeDashGap(this.E);
        shapeDrawable.setShadowSize(this.F).setShadowColor(this.G).setShadowOffsetX(this.H).setShadowOffsetY(this.I);
        float f = this.K;
        if (f > 0.0f) {
            shapeDrawable.setRingInnerRadiusRatio(f);
        } else {
            int i = this.J;
            if (i > -1) {
                shapeDrawable.setRingInnerRadiusSize(i);
            }
        }
        float f2 = this.M;
        if (f2 > 0.0f) {
            shapeDrawable.setRingThicknessRatio(f2);
        } else {
            int i2 = this.L;
            if (i2 > -1) {
                shapeDrawable.setRingThicknessSize(i2);
            }
        }
        shapeDrawable.setLineGravity(this.N);
        if (num != null) {
            shapeDrawable.setSolidColor(num.intValue());
        } else if (isSolidGradientColorsEnable()) {
            shapeDrawable.setSolidColor(this.o);
        } else {
            shapeDrawable.setSolidColor(this.e);
        }
        if (num2 != null) {
            shapeDrawable.setStrokeColor(num2.intValue());
        } else if (isStrokeGradientColorsEnable()) {
            shapeDrawable.setStrokeColor(this.A);
        } else {
            shapeDrawable.setStrokeColor(this.u);
        }
    }

    public ShapeDrawableBuilder setBottomLeftRadius(float f) {
        this.m = f;
        return this;
    }

    public ShapeDrawableBuilder setBottomRightRadius(float f) {
        this.n = f;
        return this;
    }

    public ShapeDrawableBuilder setHeight(int i) {
        this.d = i;
        return this;
    }

    public ShapeDrawableBuilder setLineGravity(int i) {
        this.N = i;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f) {
        return setRadius(f, f, f, f);
    }

    public ShapeDrawableBuilder setRadiusRelative(float f, float f2, float f3, float f4) {
        if (this.a.getLayoutDirection() != 1) {
            this.k = f;
            this.l = f2;
            this.m = f3;
            this.n = f4;
        } else {
            this.k = f2;
            this.l = f;
            this.m = f4;
            this.n = f3;
        }
        return this;
    }

    public ShapeDrawableBuilder setRingInnerRadiusRatio(float f) {
        this.K = f;
        return this;
    }

    public ShapeDrawableBuilder setRingInnerRadiusSize(int i) {
        this.J = i;
        return this;
    }

    public ShapeDrawableBuilder setRingThicknessRatio(float f) {
        this.M = f;
        return this;
    }

    public ShapeDrawableBuilder setRingThicknessSize(int i) {
        this.L = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowColor(int i) {
        this.G = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetX(int i) {
        this.H = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowOffsetY(int i) {
        this.I = i;
        return this;
    }

    public ShapeDrawableBuilder setShadowSize(int i) {
        this.F = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidCheckedColor(Integer num) {
        this.g = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidColor(int i) {
        this.e = i;
        clearSolidGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setSolidDisabledColor(Integer num) {
        this.h = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidFocusedColor(Integer num) {
        this.i = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientCenterX(float f) {
        this.r = f;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientCenterY(float f) {
        this.s = f;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i, int i2) {
        return setSolidGradientColors(new int[]{i, i2});
    }

    public ShapeDrawableBuilder setSolidGradientOrientation(ShapeGradientOrientation shapeGradientOrientation) {
        this.p = shapeGradientOrientation;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientRadius(int i) {
        this.t = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientType(int i) {
        this.q = i;
        return this;
    }

    public ShapeDrawableBuilder setSolidPressedColor(Integer num) {
        this.f = num;
        return this;
    }

    public ShapeDrawableBuilder setSolidSelectedColor(Integer num) {
        this.j = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeCheckedColor(Integer num) {
        this.w = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeColor(int i) {
        this.u = i;
        clearStrokeGradientColors();
        return this;
    }

    public ShapeDrawableBuilder setStrokeDashGap(int i) {
        this.E = i;
        return this;
    }

    public ShapeDrawableBuilder setStrokeDashSize(int i) {
        this.D = i;
        return this;
    }

    public ShapeDrawableBuilder setStrokeDisabledColor(Integer num) {
        this.x = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeFocusedColor(Integer num) {
        this.y = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i, int i2) {
        return setStrokeGradientColors(new int[]{i, i2});
    }

    public ShapeDrawableBuilder setStrokeGradientOrientation(ShapeGradientOrientation shapeGradientOrientation) {
        this.B = shapeGradientOrientation;
        return this;
    }

    public ShapeDrawableBuilder setStrokePressedColor(Integer num) {
        this.v = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeSelectedColor(Integer num) {
        this.z = num;
        return this;
    }

    public ShapeDrawableBuilder setStrokeSize(int i) {
        this.C = i;
        return this;
    }

    public ShapeDrawableBuilder setTopLeftRadius(float f) {
        this.k = f;
        return this;
    }

    public ShapeDrawableBuilder setTopRightRadius(float f) {
        this.l = f;
        return this;
    }

    public ShapeDrawableBuilder setType(int i) {
        this.b = i;
        return this;
    }

    public ShapeDrawableBuilder setWidth(int i) {
        this.c = i;
        return this;
    }

    public ShapeDrawableBuilder setRadius(float f, float f2, float f3, float f4) {
        this.k = f;
        this.l = f2;
        this.m = f3;
        this.n = f4;
        return this;
    }

    public ShapeDrawableBuilder setSolidGradientColors(int i, int i2, int i3) {
        return setSolidGradientColors(new int[]{i, i2, i3});
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int i, int i2, int i3) {
        return setStrokeGradientColors(new int[]{i, i2, i3});
    }

    public ShapeDrawableBuilder setSolidGradientColors(int[] iArr) {
        this.o = iArr;
        return this;
    }

    public ShapeDrawableBuilder setStrokeGradientColors(int[] iArr) {
        this.A = iArr;
        return this;
    }
}
