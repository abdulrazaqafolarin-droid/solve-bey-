package me.grantland.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public class AutofitTextView extends TextView implements AutofitHelper.OnTextSizeChangeListener {
    public AutofitHelper a;

    public AutofitTextView(Context context) {
        super(context);
        a(context, null, 0);
    }

    public final void a(Context context, AttributeSet attributeSet, int i) {
        this.a = AutofitHelper.create(this, attributeSet, i).addOnTextSizeChangeListener(this);
    }

    public AutofitHelper getAutofitHelper() {
        return this.a;
    }

    public float getMaxTextSize() {
        return this.a.getMaxTextSize();
    }

    public float getMinTextSize() {
        return this.a.getMinTextSize();
    }

    public float getPrecision() {
        return this.a.getPrecision();
    }

    public boolean isSizeToFit() {
        return this.a.isEnabled();
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        super.setLines(i);
        AutofitHelper autofitHelper = this.a;
        if (autofitHelper != null) {
            autofitHelper.setMaxLines(i);
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        AutofitHelper autofitHelper = this.a;
        if (autofitHelper != null) {
            autofitHelper.setMaxLines(i);
        }
    }

    public void setMaxTextSize(float f) {
        this.a.setMaxTextSize(f);
    }

    public void setMinTextSize(int i) {
        this.a.setMinTextSize(2, i);
    }

    public void setPrecision(float f) {
        this.a.setPrecision(f);
    }

    public void setSizeToFit() {
        setSizeToFit(true);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        AutofitHelper autofitHelper = this.a;
        if (autofitHelper != null) {
            autofitHelper.setTextSize(i, f);
        }
    }

    public void setMaxTextSize(int i, float f) {
        this.a.setMaxTextSize(i, f);
    }

    public void setMinTextSize(int i, float f) {
        this.a.setMinTextSize(i, f);
    }

    public void setSizeToFit(boolean z) {
        this.a.setEnabled(z);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context, attributeSet, 0);
    }

    public AutofitTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context, attributeSet, i);
    }

    @Override // me.grantland.widget.AutofitHelper.OnTextSizeChangeListener
    public void onTextSizeChange(float f, float f3) {
    }
}
