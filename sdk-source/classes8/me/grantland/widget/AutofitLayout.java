package me.grantland.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class AutofitLayout extends FrameLayout {
    public boolean a;
    public float b;
    public float c;
    public WeakHashMap<View, AutofitHelper> d;

    public AutofitLayout(Context context) {
        super(context);
        this.d = new WeakHashMap<>();
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i) {
        boolean z = true;
        int dimensionPixelSize = -1;
        float f = -1.0f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AutofitTextView, i, 0);
            z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AutofitTextView_sizeToFit, true);
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AutofitTextView_minTextSize, -1);
            f = typedArrayObtainStyledAttributes.getFloat(R.styleable.AutofitTextView_precision, -1.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.a = z;
        this.b = dimensionPixelSize;
        this.c = f;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        TextView textView = (TextView) view;
        AutofitHelper enabled = AutofitHelper.create(textView).setEnabled(this.a);
        float f = this.c;
        if (f > 0.0f) {
            enabled.setPrecision(f);
        }
        float f3 = this.b;
        if (f3 > 0.0f) {
            enabled.setMinTextSize(0, f3);
        }
        this.d.put(textView, enabled);
    }

    public AutofitHelper getAutofitHelper(TextView textView) {
        return this.d.get(textView);
    }

    public AutofitHelper getAutofitHelper(int i) {
        return this.d.get(getChildAt(i));
    }

    public AutofitLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new WeakHashMap<>();
        a(context, attributeSet, 0);
    }

    public AutofitLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new WeakHashMap<>();
        a(context, attributeSet, i);
    }
}
