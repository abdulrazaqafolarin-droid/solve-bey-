package com.hjq.shape.builder;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.widget.CompoundButton;
import androidx.core.widget.CompoundButtonCompat;
import com.hjq.shape.R;
import com.hjq.shape.config.ICompoundButtonStyleable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ButtonDrawableBuilder {
    public final CompoundButton a;
    public Drawable b;
    public Drawable c;
    public Drawable d;
    public Drawable e;
    public Drawable f;
    public Drawable g;

    public ButtonDrawableBuilder(CompoundButton compoundButton, TypedArray typedArray, ICompoundButtonStyleable iCompoundButtonStyleable) {
        this.a = compoundButton;
        if (!typedArray.hasValue(iCompoundButtonStyleable.getButtonDrawableStyleable())) {
            this.b = null;
            compoundButton.setButtonDrawable((Drawable) null);
        } else if (typedArray.getResourceId(iCompoundButtonStyleable.getButtonDrawableStyleable(), 0) != R.drawable.shape_view_placeholder) {
            this.b = typedArray.getDrawable(iCompoundButtonStyleable.getButtonDrawableStyleable());
        } else {
            this.b = CompoundButtonCompat.getButtonDrawable(compoundButton);
        }
        if (typedArray.hasValue(iCompoundButtonStyleable.getButtonPressedDrawableStyleable())) {
            this.c = typedArray.getDrawable(iCompoundButtonStyleable.getButtonPressedDrawableStyleable());
        }
        if (typedArray.hasValue(iCompoundButtonStyleable.getButtonCheckedDrawableStyleable())) {
            this.d = typedArray.getDrawable(iCompoundButtonStyleable.getButtonCheckedDrawableStyleable());
        }
        if (typedArray.hasValue(iCompoundButtonStyleable.getButtonDisabledDrawableStyleable())) {
            this.e = typedArray.getDrawable(iCompoundButtonStyleable.getButtonDisabledDrawableStyleable());
        }
        if (typedArray.hasValue(iCompoundButtonStyleable.getButtonFocusedDrawableStyleable())) {
            this.f = typedArray.getDrawable(iCompoundButtonStyleable.getButtonFocusedDrawableStyleable());
        }
        if (typedArray.hasValue(iCompoundButtonStyleable.getButtonSelectedDrawableStyleable())) {
            this.g = typedArray.getDrawable(iCompoundButtonStyleable.getButtonSelectedDrawableStyleable());
        }
    }

    public Drawable getButtonCheckedDrawable() {
        return this.d;
    }

    public Drawable getButtonDisabledDrawable() {
        return this.e;
    }

    public Drawable getButtonDrawable() {
        return this.b;
    }

    public Drawable getButtonFocusedDrawable() {
        return this.f;
    }

    public Drawable getButtonPressedDrawable() {
        return this.c;
    }

    public Drawable getButtonSelectedDrawable() {
        return this.g;
    }

    public void intoButtonDrawable() {
        Drawable drawable = this.b;
        if (drawable == null) {
            return;
        }
        if (this.c == null && this.d == null && this.e == null && this.f == null && this.g == null) {
            this.a.setButtonDrawable(drawable);
            return;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, drawable2);
        }
        Drawable drawable3 = this.d;
        if (drawable3 != null) {
            stateListDrawable.addState(new int[]{android.R.attr.state_checked}, drawable3);
        }
        Drawable drawable4 = this.e;
        if (drawable4 != null) {
            stateListDrawable.addState(new int[]{-16842910}, drawable4);
        }
        Drawable drawable5 = this.f;
        if (drawable5 != null) {
            stateListDrawable.addState(new int[]{android.R.attr.state_focused}, drawable5);
        }
        Drawable drawable6 = this.g;
        if (drawable6 != null) {
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, drawable6);
        }
        stateListDrawable.addState(new int[0], this.b);
        this.a.setButtonDrawable(stateListDrawable);
    }

    public ButtonDrawableBuilder setButtonCheckedDrawable(Drawable drawable) {
        this.d = drawable;
        return this;
    }

    public ButtonDrawableBuilder setButtonDisabledDrawable(Drawable drawable) {
        this.e = drawable;
        return this;
    }

    public ButtonDrawableBuilder setButtonDrawable(Drawable drawable) {
        Drawable drawable2 = this.c;
        Drawable drawable3 = this.b;
        if (drawable2 == drawable3) {
            this.c = drawable;
        }
        if (this.d == drawable3) {
            this.d = drawable;
        }
        if (this.e == drawable3) {
            this.e = drawable;
        }
        if (this.f == drawable3) {
            this.f = drawable;
        }
        if (this.g == drawable3) {
            this.g = drawable;
        }
        this.b = drawable;
        return this;
    }

    public ButtonDrawableBuilder setButtonFocusedDrawable(Drawable drawable) {
        this.f = drawable;
        return this;
    }

    public ButtonDrawableBuilder setButtonPressedDrawable(Drawable drawable) {
        this.c = drawable;
        return this;
    }

    public ButtonDrawableBuilder setButtonSelectedDrawable(Drawable drawable) {
        this.g = drawable;
        return this;
    }
}
