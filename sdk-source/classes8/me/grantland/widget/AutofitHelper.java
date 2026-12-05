package me.grantland.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class AutofitHelper {
    public TextView a;
    public TextPaint b;
    public float c;
    public int d;
    public float e;
    public float f;
    public float g;
    public boolean h;
    public boolean i;
    public ArrayList<OnTextSizeChangeListener> j;
    public TextWatcher k;
    public View.OnLayoutChangeListener l;

    public class AutofitOnLayoutChangeListener implements View.OnLayoutChangeListener {
        public AutofitOnLayoutChangeListener() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            AutofitHelper.this.b();
        }
    }

    public interface OnTextSizeChangeListener {
        void onTextSizeChange(float f, float f3);
    }

    public AutofitHelper(TextView textView) {
        this.k = new AutofitTextWatcher();
        this.l = new AutofitOnLayoutChangeListener();
        float f = textView.getContext().getResources().getDisplayMetrics().scaledDensity;
        this.a = textView;
        this.b = new TextPaint();
        j(textView.getTextSize());
        this.d = f(textView);
        this.e = f * 8.0f;
        this.f = this.c;
        this.g = 0.5f;
    }

    public static void c(TextView textView, TextPaint textPaint, float f, float f3, int i, float f4) {
        int width;
        if (i <= 0 || i == Integer.MAX_VALUE || (width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) <= 0) {
            return;
        }
        CharSequence text = textView.getText();
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod != null) {
            text = transformationMethod.getTransformation(text, textView);
        }
        Context context = textView.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        DisplayMetrics displayMetrics = system.getDisplayMetrics();
        textPaint.set(textView.getPaint());
        textPaint.setTextSize(f3);
        float fD = ((i != 1 || textPaint.measureText(text, 0, text.length()) <= ((float) width)) && e(text, textPaint, f3, (float) width, displayMetrics) <= i) ? f3 : d(text, textPaint, width, i, 0.0f, f3, f4, displayMetrics);
        if (fD < f) {
            fD = f;
        }
        textView.setTextSize(0, fD);
    }

    public static AutofitHelper create(TextView textView) {
        return create(textView, null, 0);
    }

    public static float d(CharSequence charSequence, TextPaint textPaint, float f, int i, float f3, float f4, float f5, DisplayMetrics displayMetrics) {
        StaticLayout staticLayout;
        int lineCount;
        float fMeasureText;
        float f6 = (f3 + f4) / 2.0f;
        textPaint.setTextSize(TypedValue.applyDimension(0, f6, displayMetrics));
        if (i != 1) {
            staticLayout = new StaticLayout(charSequence, textPaint, (int) f, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            lineCount = staticLayout.getLineCount();
        } else {
            staticLayout = null;
            lineCount = 1;
        }
        if (lineCount > i) {
            return f4 - f3 < f5 ? f3 : d(charSequence, textPaint, f, i, f3, f6, f5, displayMetrics);
        }
        if (lineCount < i) {
            return d(charSequence, textPaint, f, i, f6, f4, f5, displayMetrics);
        }
        if (i == 1) {
            fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            float lineWidth = 0.0f;
            for (int i2 = 0; i2 < lineCount; i2++) {
                if (staticLayout.getLineWidth(i2) > lineWidth) {
                    lineWidth = staticLayout.getLineWidth(i2);
                }
            }
            fMeasureText = lineWidth;
        }
        if (f4 - f3 < f5) {
            return f3;
        }
        if (fMeasureText > f) {
            return d(charSequence, textPaint, f, i, f3, f6, f5, displayMetrics);
        }
        return fMeasureText < f ? d(charSequence, textPaint, f, i, f6, f4, f5, displayMetrics) : f6;
    }

    public static int e(CharSequence charSequence, TextPaint textPaint, float f, float f3, DisplayMetrics displayMetrics) {
        textPaint.setTextSize(TypedValue.applyDimension(0, f, displayMetrics));
        return new StaticLayout(charSequence, textPaint, (int) f3, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
    }

    public static int f(TextView textView) {
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod == null || !(transformationMethod instanceof SingleLineTransformationMethod)) {
            return textView.getMaxLines();
        }
        return 1;
    }

    public AutofitHelper addOnTextSizeChangeListener(OnTextSizeChangeListener onTextSizeChangeListener) {
        if (this.j == null) {
            this.j = new ArrayList<>();
        }
        this.j.add(onTextSizeChangeListener);
        return this;
    }

    public final void b() {
        float textSize = this.a.getTextSize();
        this.i = true;
        c(this.a, this.b, this.e, this.f, this.d, this.g);
        this.i = false;
        float textSize2 = this.a.getTextSize();
        if (textSize2 != textSize) {
            g(textSize2, textSize);
        }
    }

    public final void g(float f, float f3) {
        ArrayList<OnTextSizeChangeListener> arrayList = this.j;
        if (arrayList == null) {
            return;
        }
        Iterator<OnTextSizeChangeListener> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().onTextSizeChange(f, f3);
        }
    }

    public int getMaxLines() {
        return this.d;
    }

    public float getMaxTextSize() {
        return this.f;
    }

    public float getMinTextSize() {
        return this.e;
    }

    public float getPrecision() {
        return this.g;
    }

    public float getTextSize() {
        return this.c;
    }

    public final void h(float f) {
        if (f != this.f) {
            this.f = f;
            b();
        }
    }

    public final void i(float f) {
        if (f != this.e) {
            this.e = f;
            b();
        }
    }

    public boolean isEnabled() {
        return this.h;
    }

    public final void j(float f) {
        if (this.c != f) {
            this.c = f;
        }
    }

    public AutofitHelper removeOnTextSizeChangeListener(OnTextSizeChangeListener onTextSizeChangeListener) {
        ArrayList<OnTextSizeChangeListener> arrayList = this.j;
        if (arrayList != null) {
            arrayList.remove(onTextSizeChangeListener);
        }
        return this;
    }

    public AutofitHelper setEnabled(boolean z) {
        if (this.h != z) {
            this.h = z;
            if (z) {
                this.a.addTextChangedListener(this.k);
                this.a.addOnLayoutChangeListener(this.l);
                b();
            } else {
                this.a.removeTextChangedListener(this.k);
                this.a.removeOnLayoutChangeListener(this.l);
                this.a.setTextSize(0, this.c);
            }
        }
        return this;
    }

    public AutofitHelper setMaxLines(int i) {
        if (this.d != i) {
            this.d = i;
            b();
        }
        return this;
    }

    public AutofitHelper setMaxTextSize(float f) {
        return setMaxTextSize(2, f);
    }

    public AutofitHelper setMinTextSize(float f) {
        return setMinTextSize(2, f);
    }

    public AutofitHelper setPrecision(float f) {
        if (this.g != f) {
            this.g = f;
            b();
        }
        return this;
    }

    public void setTextSize(float f) {
        setTextSize(2, f);
    }

    public static AutofitHelper create(TextView textView, AttributeSet attributeSet) {
        return create(textView, attributeSet, 0);
    }

    public AutofitHelper setMaxTextSize(int i, float f) {
        Context context = this.a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        h(TypedValue.applyDimension(i, f, system.getDisplayMetrics()));
        return this;
    }

    public AutofitHelper setMinTextSize(int i, float f) {
        Context context = this.a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        i(TypedValue.applyDimension(i, f, system.getDisplayMetrics()));
        return this;
    }

    public void setTextSize(int i, float f) {
        if (this.i) {
            return;
        }
        Context context = this.a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        j(TypedValue.applyDimension(i, f, system.getDisplayMetrics()));
    }

    public static AutofitHelper create(TextView textView, AttributeSet attributeSet, int i) {
        AutofitHelper autofitHelper = new AutofitHelper(textView);
        boolean z = true;
        if (attributeSet != null) {
            Context context = textView.getContext();
            int minTextSize = (int) autofitHelper.getMinTextSize();
            float precision = autofitHelper.getPrecision();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AutofitTextView, i, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AutofitTextView_sizeToFit, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AutofitTextView_minTextSize, minTextSize);
            float f = typedArrayObtainStyledAttributes.getFloat(R.styleable.AutofitTextView_precision, precision);
            typedArrayObtainStyledAttributes.recycle();
            autofitHelper.setMinTextSize(0, dimensionPixelSize).setPrecision(f);
        }
        autofitHelper.setEnabled(z);
        return autofitHelper;
    }

    public class AutofitTextWatcher implements TextWatcher {
        public AutofitTextWatcher() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            AutofitHelper.this.b();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
