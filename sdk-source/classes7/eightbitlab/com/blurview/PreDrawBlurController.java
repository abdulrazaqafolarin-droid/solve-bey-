package eightbitlab.com.blurview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PreDrawBlurController implements BlurController {

    @ColorInt
    public static final int TRANSPARENT = 0;
    public final BlurAlgorithm b;
    public BlurViewCanvas c;
    public Bitmap d;
    public final View e;
    public int f;
    public final ViewGroup g;
    public boolean l;

    @Nullable
    public Drawable m;
    public float a = 16.0f;
    public final int[] h = new int[2];
    public final int[] i = new int[2];
    public final ViewTreeObserver.OnPreDrawListener j = new ViewTreeObserver.OnPreDrawListener() { // from class: eightbitlab.com.blurview.PreDrawBlurController.1
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            PreDrawBlurController.this.d();
            return true;
        }
    };
    public boolean k = true;

    public PreDrawBlurController(@NonNull View view, @NonNull ViewGroup viewGroup, @ColorInt int i, BlurAlgorithm blurAlgorithm) {
        this.g = viewGroup;
        this.e = view;
        this.f = i;
        this.b = blurAlgorithm;
        if (blurAlgorithm instanceof RenderEffectBlur) {
            ((RenderEffectBlur) blurAlgorithm).a(view.getContext());
        }
        b(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public final void a() {
        this.d = this.b.blur(this.d, this.a);
        if (this.b.canModifyBitmap()) {
            return;
        }
        this.c.setBitmap(this.d);
    }

    public void b(int i, int i2) {
        setBlurAutoUpdate(true);
        SizeScaler sizeScaler = new SizeScaler(this.b.scaleFactor());
        if (sizeScaler.b(i, i2)) {
            this.e.setWillNotDraw(true);
            return;
        }
        this.e.setWillNotDraw(false);
        SizeScaler.Size sizeD = sizeScaler.d(i, i2);
        this.d = Bitmap.createBitmap(sizeD.a, sizeD.b, this.b.getSupportedBitmapConfig());
        this.c = new BlurViewCanvas(this.d);
        this.l = true;
        d();
    }

    public final void c() {
        this.g.getLocationOnScreen(this.h);
        this.e.getLocationOnScreen(this.i);
        int[] iArr = this.i;
        int i = iArr[0];
        int[] iArr2 = this.h;
        int i2 = i - iArr2[0];
        int i3 = iArr[1] - iArr2[1];
        float height = this.e.getHeight() / this.d.getHeight();
        float width = this.e.getWidth() / this.d.getWidth();
        this.c.translate((-i2) / width, (-i3) / height);
        this.c.scale(1.0f / width, 1.0f / height);
    }

    public void d() {
        if (this.k && this.l) {
            Drawable drawable = this.m;
            if (drawable == null) {
                this.d.eraseColor(0);
            } else {
                drawable.draw(this.c);
            }
            this.c.save();
            c();
            this.g.draw(this.c);
            this.c.restore();
            a();
        }
    }

    @Override // eightbitlab.com.blurview.BlurController
    public void destroy() {
        setBlurAutoUpdate(false);
        this.b.destroy();
        this.l = false;
    }

    @Override // eightbitlab.com.blurview.BlurController
    public boolean draw(Canvas canvas) {
        if (this.k && this.l) {
            if (canvas instanceof BlurViewCanvas) {
                return false;
            }
            float height = this.e.getHeight() / this.d.getHeight();
            float width = this.e.getWidth() / this.d.getWidth();
            canvas.save();
            canvas.scale(width, height);
            this.b.render(canvas, this.d);
            canvas.restore();
            int i = this.f;
            if (i != 0) {
                canvas.drawColor(i);
            }
        }
        return true;
    }

    @Override // eightbitlab.com.blurview.BlurViewFacade
    public BlurViewFacade setBlurAutoUpdate(boolean z) {
        this.g.getViewTreeObserver().removeOnPreDrawListener(this.j);
        this.e.getViewTreeObserver().removeOnPreDrawListener(this.j);
        if (z) {
            this.g.getViewTreeObserver().addOnPreDrawListener(this.j);
            if (this.g.getWindowId() != this.e.getWindowId()) {
                this.e.getViewTreeObserver().addOnPreDrawListener(this.j);
            }
        }
        return this;
    }

    @Override // eightbitlab.com.blurview.BlurViewFacade
    public BlurViewFacade setBlurEnabled(boolean z) {
        this.k = z;
        setBlurAutoUpdate(z);
        this.e.invalidate();
        return this;
    }

    @Override // eightbitlab.com.blurview.BlurViewFacade
    public BlurViewFacade setBlurRadius(float f) {
        this.a = f;
        return this;
    }

    @Override // eightbitlab.com.blurview.BlurViewFacade
    public BlurViewFacade setFrameClearDrawable(@Nullable Drawable drawable) {
        this.m = drawable;
        return this;
    }

    @Override // eightbitlab.com.blurview.BlurViewFacade
    public BlurViewFacade setOverlayColor(int i) {
        if (this.f != i) {
            this.f = i;
            this.e.invalidate();
        }
        return this;
    }

    @Override // eightbitlab.com.blurview.BlurController
    public void updateBlurViewSize() {
        b(this.e.getMeasuredWidth(), this.e.getMeasuredHeight());
    }
}
