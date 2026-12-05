package com.stephentuso.welcome;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import kotlin.KotlinVersion;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class ColorChangingBackgroundView extends View {
    public BackgroundColor[] a;
    public int b;
    public float c;
    public Paint d;
    public Rect e;

    public ColorChangingBackgroundView(Context context) {
        super(context);
        this.a = new BackgroundColor[0];
        this.b = 0;
        this.c = 0.0f;
        this.d = null;
        this.e = new Rect();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.d == null) {
            this.d = new Paint();
        }
        BackgroundColor[] backgroundColorArr = this.a;
        if (backgroundColorArr == null || backgroundColorArr.length == 0) {
            return;
        }
        getDrawingRect(this.e);
        this.d.setColor(this.a[this.b].value());
        this.d.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        canvas.drawRect(this.e, this.d);
        int i = this.b;
        BackgroundColor[] backgroundColorArr2 = this.a;
        if (i != backgroundColorArr2.length - 1) {
            this.d.setColor(backgroundColorArr2[i + 1].value());
            this.d.setAlpha((int) (this.c * 255.0f));
            canvas.drawRect(this.e, this.d);
        }
    }

    public void setColors(BackgroundColor[] backgroundColorArr) {
        this.a = backgroundColorArr;
    }

    public void setPosition(int i, float f) {
        this.b = i;
        this.c = f;
        invalidate();
    }

    public ColorChangingBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new BackgroundColor[0];
        this.b = 0;
        this.c = 0.0f;
        this.d = null;
        this.e = new Rect();
    }

    public ColorChangingBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new BackgroundColor[0];
        this.b = 0;
        this.c = 0.0f;
        this.d = null;
        this.e = new Rect();
    }
}
