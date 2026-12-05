package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class oq extends GradientDrawable {
    protected Path kq;
    private final Paint oq;

    public oq() {
        this.kq = new Path();
        Paint paint = new Paint(1);
        this.oq = paint;
        paint.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Path path = this.kq;
        if (path == null || path.isEmpty()) {
            kq(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.oq, 31);
        kq(canvas);
        this.oq.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.kq, this.oq);
        this.oq.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public void kq(Canvas canvas) {
        super.draw(canvas);
    }

    public void kq(int i, int i2, int i3, int i4) {
        this.kq.addRect(i, i2, i3, i4, Path.Direction.CW);
        invalidateSelf();
    }

    public oq(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        super(orientation, iArr);
        this.kq = new Path();
        Paint paint = new Paint(1);
        this.oq = paint;
        paint.setColor(-1);
    }
}
