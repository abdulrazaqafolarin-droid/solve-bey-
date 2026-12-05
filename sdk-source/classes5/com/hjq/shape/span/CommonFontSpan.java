package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.perf.util.Constants;
import com.hjq.shape.config.ITextViewAttribute;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public abstract class CommonFontSpan extends AlignmentReplacementSpan {
    public float b;

    public CommonFontSpan(ITextViewAttribute iTextViewAttribute) {
        super(iTextViewAttribute);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @NonNull Paint paint) {
        float f2;
        float fMax;
        int alpha = paint.getAlpha();
        if (alpha != 255) {
            paint.setAlpha(Constants.MAX_HOST_LENGTH);
        }
        float fMeasureText = paint.measureText(charSequence, i, i2);
        ITextViewAttribute textAttribute = getTextAttribute();
        float width = (canvas.getWidth() - textAttribute.getPaddingLeft()) - textAttribute.getPaddingRight();
        int textGravity = textAttribute.getTextGravity();
        boolean z = textAttribute.getLayoutDirection() == 1;
        if (hasFlag(textGravity, 3)) {
            f2 = f;
        } else {
            if (hasFlag(textGravity, 5)) {
                fMax = width - fMeasureText;
            } else {
                if ((!z || !hasFlag(textGravity, 8388613)) && (z || !hasFlag(textGravity, 8388611))) {
                    if ((z && hasFlag(textGravity, 8388611)) || (!z && hasFlag(textGravity, 8388613))) {
                        fMax = Math.max(width - fMeasureText, 0.0f);
                    } else if (hasFlag(textGravity, 17) || hasFlag(textGravity, 1)) {
                        fMax = Math.max((width - fMeasureText) / 2.0f, 0.0f);
                    }
                }
                f2 = f;
            }
            f2 = fMax;
        }
        onDraw(canvas, paint, charSequence, fMeasureText, i, i2, f2, i3, i4, i5);
        paint.setAlpha(alpha);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, CharSequence charSequence, int i, int i2, @Nullable Paint.FontMetricsInt fontMetricsInt) {
        this.b = onMeasure(paint, fontMetricsInt, charSequence, i, i2);
        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
        if (fontMetricsInt != null) {
            fontMetricsInt.top = fontMetricsInt2.top;
            fontMetricsInt.ascent = fontMetricsInt2.ascent;
            fontMetricsInt.descent = fontMetricsInt2.descent;
            fontMetricsInt.bottom = fontMetricsInt2.bottom;
        }
        return (int) this.b;
    }

    public abstract void onDraw(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, float f, @IntRange(from = 0) int i, @IntRange(from = 0) int i2, float f2, int i3, int i4, int i5);

    public float onMeasure(@NonNull Paint paint, @Nullable Paint.FontMetricsInt fontMetricsInt, CharSequence charSequence, @IntRange(from = 0) int i, @IntRange(from = 0) int i2) {
        return paint.measureText(charSequence, i, i2);
    }
}
