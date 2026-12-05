package com.hjq.shape.other;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public class ExtendStateListDrawable extends StateListDrawable {
    public static final int[] b = new int[0];
    public static final int[] c = {R.attr.state_pressed};
    public static final int[] d = {R.attr.state_checked};
    public static final int[] e = {-16842910};
    public static final int[] f = {R.attr.state_focused};
    public static final int[] g = {R.attr.state_selected};
    public final HashMap<int[], Drawable> a = new HashMap<>();

    @Override // android.graphics.drawable.StateListDrawable
    public void addState(int[] iArr, Drawable drawable) {
        super.addState(iArr, drawable);
        if (drawable == null) {
            return;
        }
        this.a.put(iArr, drawable);
    }

    public Drawable getCheckDrawable() {
        return this.a.get(d);
    }

    public Drawable getDefaultDrawable() {
        return this.a.get(b);
    }

    public Drawable getDisabledDrawable() {
        return this.a.get(e);
    }

    public Drawable getFocusedDrawable() {
        return this.a.get(f);
    }

    public Drawable getPressedDrawable() {
        return this.a.get(c);
    }

    public Drawable getSelectDrawable() {
        return this.a.get(g);
    }

    public void setCheckDrawable(Drawable drawable) {
        addState(d, drawable);
    }

    public void setDefaultDrawable(Drawable drawable) {
        addState(b, drawable);
    }

    public void setDisabledDrawable(Drawable drawable) {
        addState(e, drawable);
    }

    public void setFocusedDrawable(Drawable drawable) {
        addState(f, drawable);
    }

    public void setPressedDrawable(Drawable drawable) {
        addState(c, drawable);
    }

    public void setSelectDrawable(Drawable drawable) {
        addState(g, drawable);
    }
}
