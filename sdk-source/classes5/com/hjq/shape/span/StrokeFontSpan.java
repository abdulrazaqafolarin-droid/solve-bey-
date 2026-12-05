package com.hjq.shape.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.hjq.shape.config.ITextViewAttribute;
import com.hjq.shape.other.TextViewAttribute;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class StrokeFontSpan extends CommonFontSpan {
    public final Paint c;
    public int d;
    public int e;
    public int f;

    public StrokeFontSpan(ITextViewAttribute iTextViewAttribute) {
        super(iTextViewAttribute);
        this.c = new Paint();
    }

    public static SpannableStringBuilder buildStrokeFontSpannable(TextView textView, CharSequence charSequence, int i, int i2) {
        return buildStrokeFontSpannable(new TextViewAttribute(textView), charSequence, i, i2);
    }

    @Override // com.hjq.shape.span.CommonFontSpan
    public void onDraw(@NonNull Canvas canvas, @NonNull Paint paint, CharSequence charSequence, float f, int i, int i2, float f2, int i3, int i4, int i5) {
        this.c.set(paint);
        this.c.setAntiAlias(true);
        this.c.setDither(true);
        this.c.setTextSize(paint.getTextSize());
        this.c.setStrokeWidth(this.e);
        this.c.setStyle(Paint.Style.STROKE);
        this.c.setColor(this.d);
        float f3 = i4;
        canvas.drawText(charSequence, i, i2, f2, f3, this.c);
        int i6 = this.f;
        if (i6 != 0) {
            paint.setColor(i6);
            canvas.drawText(charSequence, i, i2, f2, f3, paint);
        }
    }

    public StrokeFontSpan setTextSolidColor(@ColorInt int i) {
        this.f = i;
        return this;
    }

    public StrokeFontSpan setTextStrokeColor(@ColorInt int i) {
        this.d = i;
        return this;
    }

    public StrokeFontSpan setTextStrokeSize(int i) {
        this.e = i;
        return this;
    }

    public static SpannableStringBuilder buildStrokeFontSpannable(ITextViewAttribute iTextViewAttribute, CharSequence charSequence, int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new StrokeFontSpan(iTextViewAttribute).setTextStrokeColor(i).setTextStrokeSize(i2), 0, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }
}
