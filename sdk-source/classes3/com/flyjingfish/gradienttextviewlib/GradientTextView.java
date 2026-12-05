package com.flyjingfish.gradienttextviewlib;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.core.text.TextUtilsCompat;
import com.flyjingfish.perfecttextviewlib.PerfectTextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class GradientTextView extends PerfectTextView {
    public Shader.TileMode A0;
    public OnDrawGradientListener B0;
    public int i0;
    public final List<ColorStateList> j0;
    public final List<ColorStateList> k0;
    public int[] l0;
    public float[] m0;
    public int[] n0;
    public float[] o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public boolean s0;
    public float t0;
    public boolean u0;
    public boolean v0;
    public ColorStateList w0;
    public int x0;
    public Paint.Join y0;
    public Float z0;

    public interface OnDrawGradientListener {
        void onGradient(@Nullable LinearGradient linearGradient);

        void onStrokeGradient(LinearGradient linearGradient);
    }

    public GradientTextView(Context context) {
        this(context, null);
    }

    public static CharSequence L(CharSequence charSequence, int i, int i2) {
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new LeadingMarginSpan.Standard(i, i2), 0, charSequence.length(), 0);
        return spannableString;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean M() {
        boolean z2;
        int[] drawableState = getDrawableState();
        int i = 0;
        int colorForState = this.w0.getColorForState(drawableState, 0);
        boolean z3 = true;
        if (colorForState != this.x0) {
            this.x0 = colorForState;
            z2 = true;
        } else {
            z2 = false;
        }
        List<ColorStateList> list = this.j0;
        if (list != null && list.size() > 0) {
            int size = this.j0.size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < this.j0.size(); i2++) {
                iArr[i2] = this.j0.get(i2).getColorForState(drawableState, 0);
            }
            int[] iArr2 = this.l0;
            if (iArr2 != null && iArr2.length == size) {
                int i3 = 0;
                while (true) {
                    int[] iArr3 = this.l0;
                    if (i3 >= iArr3.length) {
                        break;
                    }
                    if (iArr3[i3] != iArr[i3]) {
                        this.l0 = iArr;
                    } else {
                        i3++;
                    }
                }
            } else {
                this.l0 = iArr;
            }
            z2 = true;
            break;
        }
        List<ColorStateList> list2 = this.k0;
        if (list2 == null || list2.size() <= 0) {
            z3 = z2;
            break;
        }
        int size2 = this.k0.size();
        int[] iArr4 = new int[size2];
        for (int i4 = 0; i4 < this.k0.size(); i4++) {
            iArr4[i4] = this.k0.get(i4).getColorForState(drawableState, 0);
        }
        int[] iArr5 = this.n0;
        if (iArr5 != null && iArr5.length == size2) {
            while (true) {
                int[] iArr6 = this.n0;
                if (i >= iArr6.length) {
                    z3 = z2;
                    break;
                }
                if (iArr6[i] != iArr4[i]) {
                    this.n0 = iArr4;
                    break;
                }
                i++;
            }
        } else {
            this.n0 = iArr4;
        }
        if (z3) {
            invalidate();
        }
        return z3;
    }

    @Override // com.flyjingfish.perfecttextviewlib.PerfectTextView
    public void drawableStateChanged() {
        super.drawableStateChanged();
        M();
    }

    public float getAngle() {
        return this.t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public float[] getAngleXY(float f) {
        float fSignum;
        float fSignum2;
        Layout layout = getLayout();
        int height = layout.getHeight();
        int width = layout.getWidth();
        float f2 = f % 360.0f;
        float fSignum3 = 0.0f;
        if (f2 < 0.0f) {
            f2 += 360.0f;
        }
        if ((f2 < 0.0f || f2 >= 90.0f) && (f2 < 180.0f || f2 >= 270.0f)) {
            float f3 = height;
            float f4 = 180.0f - f2;
            float f5 = width;
            fSignum = (float) (((double) (f3 / 2.0f)) + (((double) ((Math.signum(f4) * f5) / 2.0f)) * Math.tan(Math.toRadians(f2 - (f2 < 180.0f ? 90 : 270)))));
            if (fSignum >= f3 || fSignum <= 0.0f) {
                fSignum3 = f2 < 180.0f ? f3 : 0.0f;
                fSignum2 = (float) (((double) (width / 2)) + (((double) ((Math.signum(f4) * f3) / 2.0f)) * Math.tan(Math.toRadians((f2 < 180.0f ? 180 : 360) - f2))));
            } else {
                fSignum2 = f2 < 180.0f ? f5 : 0.0f;
                fSignum3 = fSignum;
            }
        } else {
            float f6 = 90.0f - f2;
            fSignum = height;
            fSignum2 = (float) (((double) (width / 2)) + (((double) ((Math.signum(f6) * fSignum) / 2.0f)) * Math.tan(Math.toRadians(f2 - (f2 >= 180.0f ? 180 : 0)))));
            float f7 = width;
            if (fSignum2 >= f7 || fSignum2 <= 0.0f) {
                float f8 = f2 < 90.0f ? f7 : 0.0f;
                fSignum3 = (float) (((double) (height / 2)) - (((double) ((Math.signum(f6) * f7) / 2.0f)) * Math.tan(Math.toRadians((f2 >= 180.0f ? 270 : 90) - f2))));
                fSignum2 = f8;
            } else if (f2 >= 90.0f) {
                fSignum3 = fSignum;
            }
        }
        return new float[]{fSignum2, fSignum3, width - fSignum2, height - fSignum3};
    }

    public List<ColorStateList> getGradientColorStates() {
        return this.k0;
    }

    public int[] getGradientColors() {
        return this.n0;
    }

    public float[] getGradientPositions() {
        return this.o0;
    }

    public List<ColorStateList> getGradientStrokeColorStates() {
        return this.j0;
    }

    public int[] getGradientStrokeColors() {
        return this.l0;
    }

    public float[] getGradientStrokePositions() {
        return this.m0;
    }

    public float getStrokeAngle() {
        return this.r0;
    }

    public int getStrokeTextColor() {
        return this.x0;
    }

    public ColorStateList getStrokeTextColors() {
        return this.w0;
    }

    public int getStrokeWidth() {
        return this.i0;
    }

    public boolean isRtlAngle() {
        return this.u0;
    }

    public boolean isStrokeRtlAngle() {
        return this.s0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.flyjingfish.perfecttextviewlib.PerfectTextView
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        LinearGradient linearGradient;
        LinearGradient linearGradient2;
        int[] iArr;
        int[] iArr2;
        TextPaint paint = getPaint();
        Paint.Style style = paint.getStyle();
        paint.setStrokeWidth(this.i0);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeJoin(this.y0);
        if (this.z0 == null) {
            this.z0 = Float.valueOf(paint.getStrokeMiter());
        }
        if (this.y0 == Paint.Join.MITER) {
            paint.setStrokeMiter(2.6f);
        } else {
            paint.setStrokeMiter(this.z0.floatValue());
        }
        if (!this.q0 || (iArr2 = this.l0) == null || iArr2.length <= 1) {
            float width = getWidth();
            float height = getHeight();
            int i = this.x0;
            linearGradient = new LinearGradient(0.0f, 0.0f, width, height, new int[]{i, i}, (float[]) null, this.A0);
        } else {
            float f = this.r0;
            if (this.s0 && this.v0) {
                f = -f;
            }
            float[] angleXY = getAngleXY(f);
            linearGradient = new LinearGradient(angleXY[0], angleXY[1], angleXY[2], angleXY[3], this.l0, this.m0, this.A0);
        }
        LinearGradient linearGradient3 = linearGradient;
        OnDrawGradientListener onDrawGradientListener = this.B0;
        if (onDrawGradientListener != null) {
            onDrawGradientListener.onStrokeGradient(linearGradient3);
        }
        paint.setShader(linearGradient3);
        super.onDraw(canvas);
        paint.setStrokeWidth(0.0f);
        paint.setStyle(style);
        if (!this.p0 || (iArr = this.n0) == null || iArr.length <= 1) {
            linearGradient2 = null;
        } else {
            float f2 = this.t0;
            if (this.u0 && this.v0) {
                f2 = -f2;
            }
            float[] angleXY2 = getAngleXY(f2);
            linearGradient2 = new LinearGradient(angleXY2[0], angleXY2[1], angleXY2[2], angleXY2[3], this.n0, this.o0, this.A0);
        }
        OnDrawGradientListener onDrawGradientListener2 = this.B0;
        if (onDrawGradientListener2 != null) {
            onDrawGradientListener2.onGradient(linearGradient2);
        }
        paint.setShader(linearGradient2);
        super.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int size;
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != Integer.MIN_VALUE || this.i0 <= 0 || (measuredWidth = getMeasuredWidth()) >= (size = View.MeasureSpec.getSize(i))) {
            return;
        }
        setMeasuredDimension(measuredWidth + Math.min(this.i0 / 2, size - measuredWidth), getMeasuredHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAngle(float f) {
        this.t0 = f;
        invalidate();
    }

    public void setGradientColors(@Nullable @ColorInt int[] iArr) {
        ColorStateList[] colorStateListArr;
        if (iArr != null) {
            colorStateListArr = new ColorStateList[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                colorStateListArr[i] = ColorStateList.valueOf(iArr[i]);
            }
        } else {
            colorStateListArr = null;
        }
        setGradientColors(colorStateListArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientPositions(float[] fArr) {
        this.o0 = fArr;
        invalidate();
    }

    public void setGradientStrokeColors(@Nullable @ColorInt int[] iArr) {
        ColorStateList[] colorStateListArr;
        if (iArr != null) {
            colorStateListArr = new ColorStateList[iArr.length];
            for (int i = 0; i < iArr.length; i++) {
                colorStateListArr[i] = ColorStateList.valueOf(iArr[i]);
            }
        } else {
            colorStateListArr = null;
        }
        setGradientStrokeColors(colorStateListArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientStrokePositions(float[] fArr) {
        this.m0 = fArr;
        invalidate();
    }

    public void setOnDrawGradientListener(OnDrawGradientListener onDrawGradientListener) {
        this.B0 = onDrawGradientListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setRtlAngle(boolean z2) {
        this.u0 = z2;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeAngle(float f) {
        this.r0 = f;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeJoin(Paint.Join join) {
        this.y0 = join;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeRtlAngle(boolean z2) {
        this.s0 = z2;
        invalidate();
    }

    public void setStrokeTextColor(@ColorInt int i) {
        setStrokeTextColors(ColorStateList.valueOf(i));
    }

    public void setStrokeTextColors(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return;
        }
        this.w0 = colorStateList;
        this.q0 = false;
        M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setStrokeWidth(int i) {
        this.i0 = i;
        invalidate();
    }

    @Override // com.flyjingfish.perfecttextviewlib.PerfectTextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int i = this.i0;
        if (i > 0) {
            charSequence = L(charSequence, i / 2, i / 2);
        }
        super.setText(charSequence, bufferType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int i) {
        this.p0 = false;
        super/*android.widget.TextView*/.setTextColor(i);
    }

    public void setTileMode(Shader.TileMode tileMode) {
        this.A0 = tileMode;
    }

    public GradientTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GradientTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ArrayList arrayList = new ArrayList();
        this.j0 = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.k0 = arrayList2;
        this.A0 = Shader.TileMode.CLAMP;
        this.v0 = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.GradientTextView);
        this.i0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.GradientTextView_gradient_stroke_strokeWidth, 0);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_stroke_startColor);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_stroke_centerColor);
        ColorStateList colorStateList3 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_stroke_endColor);
        this.w0 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_stroke_textColor);
        this.r0 = typedArrayObtainStyledAttributes.getFloat(R.styleable.GradientTextView_gradient_stroke_angle, 0.0f);
        this.s0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.GradientTextView_gradient_stroke_rtl_angle, false);
        ColorStateList colorStateList4 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_startColor);
        ColorStateList colorStateList5 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_centerColor);
        ColorStateList colorStateList6 = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.GradientTextView_gradient_endColor);
        this.t0 = typedArrayObtainStyledAttributes.getFloat(R.styleable.GradientTextView_gradient_angle, 0.0f);
        this.u0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.GradientTextView_gradient_rtl_angle, false);
        int i2 = R.styleable.GradientTextView_gradient_stroke_join;
        Paint.Join join = Paint.Join.ROUND;
        int i3 = typedArrayObtainStyledAttributes.getInt(i2, join.ordinal());
        typedArrayObtainStyledAttributes.recycle();
        if (this.w0 == null) {
            this.w0 = getTextColors();
        }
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
        if (colorStateList4 != null) {
            arrayList2.add(colorStateList4);
        }
        if (colorStateList5 != null) {
            arrayList2.add(colorStateList5);
        }
        if (colorStateList6 != null) {
            arrayList2.add(colorStateList6);
        }
        if (arrayList2.size() == 1) {
            arrayList2.add(ColorStateList.valueOf(0));
        }
        this.q0 = arrayList.size() > 0;
        this.p0 = arrayList2.size() > 0;
        M();
        if (i3 >= 0 && i3 <= 2) {
            this.y0 = Paint.Join.values()[i3];
        } else {
            this.y0 = join;
        }
        setText(getText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(ColorStateList colorStateList) {
        this.p0 = false;
        super/*android.widget.TextView*/.setTextColor(colorStateList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientColors(@Nullable ColorStateList[] colorStateListArr) {
        this.k0.clear();
        if (colorStateListArr != null) {
            this.k0.addAll(Arrays.asList(colorStateListArr));
            if (this.k0.size() == 1) {
                this.k0.add(ColorStateList.valueOf(0));
            }
            this.p0 = this.k0.size() > 0;
            if (this.o0 != null && this.k0.size() != this.o0.length) {
                this.o0 = null;
            }
            M();
            return;
        }
        this.p0 = false;
        if (M()) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setGradientStrokeColors(@Nullable ColorStateList[] colorStateListArr) {
        this.j0.clear();
        if (colorStateListArr != null) {
            this.j0.addAll(Arrays.asList(colorStateListArr));
            if (this.j0.size() == 1) {
                this.j0.add(ColorStateList.valueOf(0));
            }
            this.q0 = this.j0.size() > 0;
            if (this.m0 != null && this.j0.size() != this.m0.length) {
                this.m0 = null;
            }
            M();
            return;
        }
        this.q0 = false;
        if (M()) {
            return;
        }
        invalidate();
    }
}
