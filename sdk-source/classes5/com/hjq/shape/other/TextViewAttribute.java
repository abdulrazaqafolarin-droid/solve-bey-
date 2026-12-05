package com.hjq.shape.other;

import android.widget.TextView;
import com.hjq.shape.config.ITextViewAttribute;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class TextViewAttribute implements ITextViewAttribute {
    public final TextView a;

    public TextViewAttribute(TextView textView) {
        this.a = textView;
    }

    @Override // com.hjq.shape.config.ITextViewAttribute
    public int getLayoutDirection() {
        return this.a.getLayoutDirection();
    }

    @Override // com.hjq.shape.config.ITextViewAttribute
    public int getPaddingLeft() {
        return this.a.getPaddingLeft();
    }

    @Override // com.hjq.shape.config.ITextViewAttribute
    public int getPaddingRight() {
        return this.a.getPaddingRight();
    }

    @Override // com.hjq.shape.config.ITextViewAttribute
    public int getTextGravity() {
        return this.a.getGravity();
    }
}
