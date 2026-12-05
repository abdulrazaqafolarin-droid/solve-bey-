package com.bytedance.sdk.component.adexpress.rhi;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.b;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@SuppressLint({"AppCompatCustomView"})
public class wki extends ImageView {
    private int bob;
    private boolean csi;
    private float dgq;
    private AnimatedImageDrawable fou;
    private Movie kq;
    private int nn;
    private long oq;
    private boolean rhi;
    private float rjo;
    private boolean suf;
    private float syt;
    private int ubx;
    private volatile boolean vvw;
    private boolean wki;

    public wki(Context context) {
        super(context);
        this.csi = Build.VERSION.SDK_INT >= 28;
        this.rhi = false;
        this.wki = true;
        this.suf = true;
        kq();
    }

    private void bob() {
        if (this.kq == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.oq == 0) {
            this.oq = jUptimeMillis;
        }
        int iDuration = this.kq.duration();
        if (iDuration == 0) {
            iDuration = 1000;
        }
        if (this.suf || Math.abs(iDuration - this.bob) >= 60) {
            this.bob = (int) ((jUptimeMillis - this.oq) % ((long) iDuration));
        } else {
            this.bob = iDuration;
            this.vvw = true;
        }
    }

    private void oq() {
        if (this.kq == null || this.csi || !this.wki) {
            return;
        }
        postInvalidateOnAnimation();
    }

    private void setDrawable(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        setImageDrawable(drawable);
        if (Build.VERSION.SDK_INT >= 28 && com.bumptech.glide.load.resource.drawable.a.a(drawable)) {
            AnimatedImageDrawable animatedImageDrawableA = b.a(drawable);
            this.fou = animatedImageDrawableA;
            if (!this.vvw) {
                animatedImageDrawableA.start();
            }
            if (!this.suf) {
                animatedImageDrawableA.setRepeatCount(0);
            }
        }
        oq();
    }

    public void kq() {
        if (this.csi) {
            return;
        }
        setLayerType(1, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.kq == null || this.csi) {
            super.onDraw(canvas);
            return;
        }
        try {
            if (this.vvw) {
                kq(canvas);
                return;
            }
            bob();
            kq(canvas);
            oq();
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        super.onLayout(z2, i, i2, i3, i4);
        if (this.kq != null && !this.csi) {
            this.rjo = (getWidth() - this.nn) / 2.0f;
            this.syt = (getHeight() - this.ubx) / 2.0f;
        }
        this.wki = getVisibility() == 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        Movie movie;
        int size;
        int size2;
        super.onMeasure(i, i2);
        if (this.csi || (movie = this.kq) == null) {
            return;
        }
        int iWidth = movie.width();
        int iHeight = this.kq.height();
        float fMax = 1.0f / Math.max((View.MeasureSpec.getMode(i) == 0 || iWidth <= (size2 = View.MeasureSpec.getSize(i))) ? 1.0f : iWidth / size2, (View.MeasureSpec.getMode(i2) == 0 || iHeight <= (size = View.MeasureSpec.getSize(i2))) ? 1.0f : iHeight / size);
        this.dgq = fMax;
        int i3 = (int) (iWidth * fMax);
        this.nn = i3;
        int i4 = (int) (iHeight * fMax);
        this.ubx = i4;
        setMeasuredDimension(i3, i4);
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (this.kq != null) {
            this.wki = i == 1;
            oq();
        }
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (this.kq != null) {
            this.wki = i == 0;
            oq();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.kq != null) {
            this.wki = i == 0;
            oq();
        }
    }

    public void setRepeatConfig(boolean z2) {
        AnimatedImageDrawable animatedImageDrawable;
        this.suf = z2;
        if (z2) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT < 28 || (animatedImageDrawable = this.fou) == null) {
                return;
            }
            animatedImageDrawable.setRepeatCount(0);
        } catch (Exception unused) {
        }
    }

    private void kq(Canvas canvas) {
        Movie movie = this.kq;
        if (movie == null) {
            return;
        }
        movie.setTime(this.bob);
        float f = this.dgq;
        if (f == 0.0f) {
            canvas.scale(1.0f, 1.0f);
            this.kq.draw(canvas, 0.0f, 0.0f);
        } else {
            canvas.scale(f, f);
            Movie movie2 = this.kq;
            float f2 = this.rjo;
            float f3 = this.dgq;
            movie2.draw(canvas, f2 / f3, this.syt / f3);
        }
        canvas.restore();
    }
}
