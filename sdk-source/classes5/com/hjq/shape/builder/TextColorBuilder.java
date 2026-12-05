package com.hjq.shape.builder;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.hjq.shape.config.ITextColorStyleable;
import com.hjq.shape.config.ITextViewAttribute;
import com.hjq.shape.other.TextViewAttribute;
import com.hjq.shape.span.LinearGradientFontSpan;
import com.hjq.shape.span.MultiFontSpan;
import com.hjq.shape.span.StrokeFontSpan;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class TextColorBuilder {
    public final TextView a;
    public final ITextViewAttribute b;
    public int c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Integer g;
    public Integer h;
    public int[] i;
    public int j;
    public int k;
    public int l;

    public TextColorBuilder(TextView textView, TypedArray typedArray, ITextColorStyleable iTextColorStyleable) {
        this.a = textView;
        this.c = typedArray.getColor(iTextColorStyleable.getTextColorStyleable(), textView.getTextColors().getDefaultColor());
        if (typedArray.hasValue(iTextColorStyleable.getTextPressedColorStyleable())) {
            this.d = Integer.valueOf(typedArray.getColor(iTextColorStyleable.getTextPressedColorStyleable(), this.c));
        }
        if (iTextColorStyleable.getTextCheckedColorStyleable() > 0 && typedArray.hasValue(iTextColorStyleable.getTextCheckedColorStyleable())) {
            this.e = Integer.valueOf(typedArray.getColor(iTextColorStyleable.getTextCheckedColorStyleable(), this.c));
        }
        if (typedArray.hasValue(iTextColorStyleable.getTextDisabledColorStyleable())) {
            this.f = Integer.valueOf(typedArray.getColor(iTextColorStyleable.getTextDisabledColorStyleable(), this.c));
        }
        if (typedArray.hasValue(iTextColorStyleable.getTextFocusedColorStyleable())) {
            this.g = Integer.valueOf(typedArray.getColor(iTextColorStyleable.getTextFocusedColorStyleable(), this.c));
        }
        if (typedArray.hasValue(iTextColorStyleable.getTextSelectedColorStyleable())) {
            this.h = Integer.valueOf(typedArray.getColor(iTextColorStyleable.getTextSelectedColorStyleable(), this.c));
        }
        if (typedArray.hasValue(iTextColorStyleable.getTextStartColorStyleable()) && typedArray.hasValue(iTextColorStyleable.getTextEndColorStyleable())) {
            if (typedArray.hasValue(iTextColorStyleable.getTextCenterColorStyleable())) {
                this.i = new int[]{typedArray.getColor(iTextColorStyleable.getTextStartColorStyleable(), this.c), typedArray.getColor(iTextColorStyleable.getTextCenterColorStyleable(), this.c), typedArray.getColor(iTextColorStyleable.getTextEndColorStyleable(), this.c)};
            } else {
                this.i = new int[]{typedArray.getColor(iTextColorStyleable.getTextStartColorStyleable(), this.c), typedArray.getColor(iTextColorStyleable.getTextEndColorStyleable(), this.c)};
            }
        }
        this.j = typedArray.getColor(iTextColorStyleable.getTextGradientOrientationStyleable(), 0);
        if (typedArray.hasValue(iTextColorStyleable.getTextStrokeColorStyleable())) {
            this.k = typedArray.getColor(iTextColorStyleable.getTextStrokeColorStyleable(), 0);
        }
        if (typedArray.hasValue(iTextColorStyleable.getTextStrokeSizeStyleable())) {
            this.l = typedArray.getDimensionPixelSize(iTextColorStyleable.getTextStrokeSizeStyleable(), 0);
        }
        this.b = new TextViewAttribute(textView);
    }

    public ColorStateList buildColorState() {
        int i;
        Integer num = this.d;
        if (num == null && this.e == null && this.f == null && this.g == null && this.h == null) {
            return ColorStateList.valueOf(this.c);
        }
        int[][] iArr = new int[6][];
        int[] iArr2 = new int[6];
        if (num != null) {
            iArr[0] = new int[]{R.attr.state_pressed};
            iArr2[0] = num.intValue();
            i = 1;
        } else {
            i = 0;
        }
        Integer num2 = this.e;
        if (num2 != null) {
            iArr[i] = new int[]{R.attr.state_checked};
            iArr2[i] = num2.intValue();
            i++;
        }
        Integer num3 = this.f;
        if (num3 != null) {
            iArr[i] = new int[]{-16842910};
            iArr2[i] = num3.intValue();
            i++;
        }
        Integer num4 = this.g;
        if (num4 != null) {
            iArr[i] = new int[]{R.attr.state_focused};
            iArr2[i] = num4.intValue();
            i++;
        }
        Integer num5 = this.h;
        if (num5 != null) {
            iArr[i] = new int[]{R.attr.state_selected};
            iArr2[i] = num5.intValue();
            i++;
        }
        iArr[i] = new int[0];
        iArr2[i] = this.c;
        int i2 = i + 1;
        if (i2 != 6) {
            int[][] iArr3 = new int[i2][];
            int[] iArr4 = new int[i2];
            System.arraycopy(iArr, 0, iArr3, 0, i2);
            System.arraycopy(iArr2, 0, iArr4, 0, i2);
            iArr = iArr3;
            iArr2 = iArr4;
        }
        return new ColorStateList(iArr, iArr2);
    }

    public SpannableStringBuilder buildTextSpannable(CharSequence charSequence) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        LinearGradientFontSpan textGradientPositions = isTextGradientColorsEnable() ? new LinearGradientFontSpan(this.b).setTextGradientColor(this.i).setTextGradientOrientation(this.j).setTextGradientPositions(null) : null;
        StrokeFontSpan textStrokeSize = isTextStrokeColorEnable() ? new StrokeFontSpan(this.b).setTextStrokeColor(this.k).setTextStrokeSize(this.l) : null;
        if (textGradientPositions != null && textStrokeSize != null) {
            spannableStringBuilder.setSpan(new MultiFontSpan(this.b, textStrokeSize, textGradientPositions), 0, spannableStringBuilder.length(), 33);
        } else if (textGradientPositions != null) {
            spannableStringBuilder.setSpan(textGradientPositions, 0, spannableStringBuilder.length(), 33);
        } else if (textStrokeSize != null) {
            textStrokeSize.setTextSolidColor(this.c);
            spannableStringBuilder.setSpan(textStrokeSize, 0, spannableStringBuilder.length(), 33);
        }
        return spannableStringBuilder;
    }

    public void clearTextSpannable() {
        this.k = 0;
        this.l = 0;
        if (!isTextGradientColorsEnable()) {
            this.a.setTextColor(this.c);
        }
        TextView textView = this.a;
        textView.setText(textView.getText().toString());
    }

    @Nullable
    public Integer getTextCheckedColor() {
        return this.e;
    }

    public int getTextColor() {
        return this.c;
    }

    @Nullable
    public Integer getTextDisabledColor() {
        return this.f;
    }

    @Nullable
    public Integer getTextFocusedColor() {
        return this.g;
    }

    @Nullable
    public int[] getTextGradientColors() {
        return this.i;
    }

    public int getTextGradientOrientation() {
        return this.j;
    }

    @Nullable
    public Integer getTextPressedColor() {
        return this.d;
    }

    @Nullable
    public Integer getTextSelectedColor() {
        return this.h;
    }

    public int getTextStrokeColor() {
        return this.k;
    }

    public int getTextStrokeSize() {
        return this.l;
    }

    public void intoTextColor() {
        this.a.setTextColor(buildColorState());
        if (isTextGradientColorsEnable() || isTextStrokeColorEnable()) {
            TextView textView = this.a;
            textView.setText(buildTextSpannable(textView.getText()));
        }
    }

    public boolean isTextGradientColorsEnable() {
        int[] iArr = this.i;
        return iArr != null && iArr.length > 0;
    }

    public boolean isTextStrokeColorEnable() {
        return this.k != 0 && this.l > 0;
    }

    public TextColorBuilder setTextCheckedColor(Integer num) {
        this.e = num;
        return this;
    }

    public TextColorBuilder setTextColor(int i) {
        this.c = i;
        return this;
    }

    public TextColorBuilder setTextDisabledColor(Integer num) {
        this.f = num;
        return this;
    }

    public TextColorBuilder setTextFocusedColor(Integer num) {
        this.g = num;
        return this;
    }

    public TextColorBuilder setTextGradientColors(int i, int i2) {
        return setTextGradientColors(new int[]{i, i2});
    }

    public TextColorBuilder setTextGradientOrientation(int i) {
        this.j = i;
        return this;
    }

    public TextColorBuilder setTextPressedColor(Integer num) {
        this.d = num;
        return this;
    }

    public TextColorBuilder setTextSelectedColor(Integer num) {
        this.h = num;
        return this;
    }

    public TextColorBuilder setTextStrokeColor(int i) {
        this.k = i;
        return this;
    }

    public TextColorBuilder setTextStrokeSize(int i) {
        this.l = i;
        return this;
    }

    public TextColorBuilder setTextGradientColors(int i, int i2, int i3) {
        return setTextGradientColors(new int[]{i, i2, i3});
    }

    public TextColorBuilder setTextGradientColors(int[] iArr) {
        this.i = iArr;
        return this;
    }
}
