package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.hjq.shape.config.ITextViewAttribute;
import com.hjq.shape.other.TextViewAttribute;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class LinearGradientFontSpan extends CommonFontSpan {
    public static final int GRADIENT_ORIENTATION_HORIZONTAL = 0;
    public static final int GRADIENT_ORIENTATION_VERTICAL = 1;
    public int c;
    public int[] d;
    public float[] e;

    public LinearGradientFontSpan(ITextViewAttribute iTextViewAttribute) {
        super(iTextViewAttribute);
    }

    public static SpannableStringBuilder buildLinearGradientFontSpannable(TextView textView, CharSequence charSequence, int[] iArr, float[] fArr, int i) {
        return buildLinearGradientFontSpannable(new TextViewAttribute(textView), charSequence, iArr, fArr, i);
    }

    @Override // com.hjq.shape.span.CommonFontSpan
    public void onDraw(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, float f, int i, int i2, float f2, int i3, int i4, int i5) {
        LinearGradient linearGradient;
        if (this.c == 1) {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, fontMetricsInt.bottom - fontMetricsInt.top, this.d, this.e, Shader.TileMode.MIRROR);
        } else {
            linearGradient = new LinearGradient(f2, 0.0f, f2 + f, 0.0f, this.d, this.e, Shader.TileMode.REPEAT);
        }
        paint.setShader(linearGradient);
        canvas.drawText(charSequence, i, i2, f2, i4, paint);
    }

    public LinearGradientFontSpan setTextGradientColor(int[] iArr) {
        this.d = iArr;
        return this;
    }

    public LinearGradientFontSpan setTextGradientOrientation(int i) {
        this.c = i;
        return this;
    }

    public LinearGradientFontSpan setTextGradientPositions(float[] fArr) {
        this.e = fArr;
        return this;
    }

    public static SpannableStringBuilder buildLinearGradientFontSpannable(ITextViewAttribute iTextViewAttribute, CharSequence charSequence, int[] iArr, float[] fArr, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new LinearGradientFontSpan(iTextViewAttribute).setTextGradientColor(iArr).setTextGradientOrientation(i).setTextGradientPositions(fArr), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }
}
