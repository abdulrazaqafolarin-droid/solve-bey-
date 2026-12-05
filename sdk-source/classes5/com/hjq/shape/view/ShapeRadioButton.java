package com.hjq.shape.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.hjq.shape.R;
import com.hjq.shape.builder.ButtonDrawableBuilder;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.builder.TextColorBuilder;
import com.hjq.shape.config.IGetButtonDrawableBuilder;
import com.hjq.shape.config.IGetShapeDrawableBuilder;
import com.hjq.shape.config.IGetTextColorBuilder;
import com.hjq.shape.styleable.ShapeRadioButtonStyleable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class ShapeRadioButton extends AppCompatRadioButton implements IGetShapeDrawableBuilder, IGetTextColorBuilder, IGetButtonDrawableBuilder {
    public static final ShapeRadioButtonStyleable d = new ShapeRadioButtonStyleable();
    public final ShapeDrawableBuilder a;
    public final TextColorBuilder b;
    public final ButtonDrawableBuilder c;

    public ShapeRadioButton(Context context) {
        this(context, null);
    }

    @Override // com.hjq.shape.config.IGetButtonDrawableBuilder
    public ButtonDrawableBuilder getButtonDrawableBuilder() {
        return this.c;
    }

    @Override // com.hjq.shape.config.IGetShapeDrawableBuilder
    public ShapeDrawableBuilder getShapeDrawableBuilder() {
        return this.a;
    }

    @Override // com.hjq.shape.config.IGetTextColorBuilder
    public TextColorBuilder getTextColorBuilder() {
        return this.b;
    }

    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        ButtonDrawableBuilder buttonDrawableBuilder = this.c;
        if (buttonDrawableBuilder == null) {
            return;
        }
        buttonDrawableBuilder.setButtonDrawable(drawable);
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

    public ShapeRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.radioButtonStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShapeRadioButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShapeRadioButton, 0, R.style.ShapeRadioButtonStyle);
        ShapeRadioButtonStyleable shapeRadioButtonStyleable = d;
        ShapeDrawableBuilder shapeDrawableBuilder = new ShapeDrawableBuilder(this, typedArrayObtainStyledAttributes, shapeRadioButtonStyleable);
        this.a = shapeDrawableBuilder;
        TextColorBuilder textColorBuilder = new TextColorBuilder(this, typedArrayObtainStyledAttributes, shapeRadioButtonStyleable);
        this.b = textColorBuilder;
        ButtonDrawableBuilder buttonDrawableBuilder = new ButtonDrawableBuilder(this, typedArrayObtainStyledAttributes, shapeRadioButtonStyleable);
        this.c = buttonDrawableBuilder;
        typedArrayObtainStyledAttributes.recycle();
        shapeDrawableBuilder.intoBackground();
        if (!textColorBuilder.isTextGradientColorsEnable() && !textColorBuilder.isTextStrokeColorEnable()) {
            textColorBuilder.intoTextColor();
        } else {
            setText(getText());
        }
        buttonDrawableBuilder.intoButtonDrawable();
    }
}
