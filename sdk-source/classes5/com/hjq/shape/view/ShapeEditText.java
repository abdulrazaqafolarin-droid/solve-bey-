package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.hjq.shape.R;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.builder.TextColorBuilder;
import com.hjq.shape.config.IGetShapeDrawableBuilder;
import com.hjq.shape.config.IGetTextColorBuilder;
import com.hjq.shape.styleable.ShapeEditTextStyleable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class ShapeEditText extends AppCompatEditText implements IGetShapeDrawableBuilder, IGetTextColorBuilder {
    public static final ShapeEditTextStyleable c = new ShapeEditTextStyleable();
    public final ShapeDrawableBuilder a;
    public final TextColorBuilder b;

    public ShapeEditText(Context context) {
        this(context, null);
    }

    @Override // com.hjq.shape.config.IGetShapeDrawableBuilder
    public ShapeDrawableBuilder getShapeDrawableBuilder() {
        return this.a;
    }

    @Override // com.hjq.shape.config.IGetTextColorBuilder
    public TextColorBuilder getTextColorBuilder() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        TextColorBuilder textColorBuilder = this.b;
        if (textColorBuilder == null || !(textColorBuilder.isTextGradientColorsEnable() || this.b.isTextStrokeColorEnable())) {
            super/*android.widget.TextView*/.setText(charSequence, bufferType);
        } else {
            super/*android.widget.TextView*/.setText(this.b.buildTextSpannable(charSequence), bufferType);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextColor(int i) {
        super/*android.widget.TextView*/.setTextColor(i);
        TextColorBuilder textColorBuilder = this.b;
        if (textColorBuilder == null) {
            return;
        }
        textColorBuilder.setTextColor(i);
    }

    public ShapeEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShapeEditText);
        ShapeEditTextStyleable shapeEditTextStyleable = c;
        ShapeDrawableBuilder shapeDrawableBuilder = new ShapeDrawableBuilder(this, typedArrayObtainStyledAttributes, shapeEditTextStyleable);
        this.a = shapeDrawableBuilder;
        TextColorBuilder textColorBuilder = new TextColorBuilder(this, typedArrayObtainStyledAttributes, shapeEditTextStyleable);
        this.b = textColorBuilder;
        typedArrayObtainStyledAttributes.recycle();
        shapeDrawableBuilder.intoBackground();
        if (!textColorBuilder.isTextGradientColorsEnable() && !textColorBuilder.isTextStrokeColorEnable()) {
            textColorBuilder.intoTextColor();
        } else {
            setText(getText());
        }
    }
}
