package com.flyjingfish.openimagelib.photoview;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.flyjingfish.openimagelib.OpenImageConfig;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class ScaleGestureDetector {
    public final Context a;
    public final OnScaleGestureListener b;
    public float c;
    public float d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f459m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f461o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f462p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f463q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f464r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Handler f465s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f466t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f467u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f468v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public GestureDetector f469w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f470x;

    public interface OnScaleGestureListener {
        boolean onScale(ScaleGestureDetector scaleGestureDetector);

        boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector);

        void onScaleEnd(ScaleGestureDetector scaleGestureDetector);
    }

    public ScaleGestureDetector(Context context, OnScaleGestureListener onScaleGestureListener) {
        this(context, onScaleGestureListener, null);
    }

    public final boolean d() {
        return this.f468v != 0;
    }

    public float getCurrentSpan() {
        return this.g;
    }

    public float getCurrentSpanX() {
        return this.j;
    }

    public float getCurrentSpanY() {
        return this.k;
    }

    public long getEventTime() {
        return this.f460n;
    }

    public float getFocusX() {
        return this.c;
    }

    public float getFocusY() {
        return this.d;
    }

    public float getPreviousSpan() {
        return this.h;
    }

    public float getPreviousSpanX() {
        return this.f458l;
    }

    public float getPreviousSpanY() {
        return this.f459m;
    }

    public float getScaleFactor() {
        if (!d()) {
            float f = this.h;
            if (f > 0.0f) {
                return this.g / f;
            }
            return 1.0f;
        }
        boolean z2 = this.f470x;
        boolean z3 = (z2 && this.g < this.h) || (!z2 && this.g > this.h);
        float fAbs = Math.abs(1.0f - (this.g / this.h)) * 0.5f;
        if (this.h <= this.f463q) {
            return 1.0f;
        }
        return z3 ? 1.0f + fAbs : 1.0f - fAbs;
    }

    public long getTimeDelta() {
        return this.f460n - this.f461o;
    }

    public boolean isInProgress() {
        return this.f462p;
    }

    public boolean isQuickScaleEnabled() {
        return this.e;
    }

    public boolean isStylusScaleEnabled() {
        return this.f;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        float f2;
        this.f460n = motionEvent.getEventTime();
        int actionMasked = motionEvent.getActionMasked();
        if (this.e) {
            this.f469w.onTouchEvent(motionEvent);
        }
        int pointerCount = motionEvent.getPointerCount();
        boolean z2 = (motionEvent.getButtonState() & 32) != 0;
        boolean z3 = this.f468v == 2 && !z2;
        boolean z4 = actionMasked == 1 || actionMasked == 3 || z3;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z4) {
            if (this.f462p) {
                this.b.onScaleEnd(this);
                this.f462p = false;
                this.i = 0.0f;
                this.f468v = 0;
            } else if (d() && z4) {
                this.f462p = false;
                this.i = 0.0f;
                this.f468v = 0;
            }
            if (z4) {
                return true;
            }
        }
        if (!this.f462p && this.f && !d() && !z4 && z2) {
            this.f466t = motionEvent.getX();
            this.f467u = motionEvent.getY();
            this.f468v = 2;
            this.i = 0.0f;
        }
        boolean z5 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z3;
        boolean z6 = actionMasked == 6;
        int actionIndex = z6 ? motionEvent.getActionIndex() : -1;
        int i = z6 ? pointerCount - 1 : pointerCount;
        if (d()) {
            f2 = this.f466t;
            f = this.f467u;
            if (motionEvent.getY() < f) {
                this.f470x = true;
            } else {
                this.f470x = false;
            }
        } else {
            float x2 = 0.0f;
            float y2 = 0.0f;
            for (int i2 = 0; i2 < pointerCount; i2++) {
                if (actionIndex != i2) {
                    x2 += motionEvent.getX(i2);
                    y2 += motionEvent.getY(i2);
                }
            }
            float f3 = i;
            float f4 = x2 / f3;
            f = y2 / f3;
            f2 = f4;
        }
        float fAbs2 = 0.0f;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            if (actionIndex != i3) {
                fAbs += Math.abs(motionEvent.getX(i3) - f2);
                fAbs2 += Math.abs(motionEvent.getY(i3) - f);
            }
        }
        float f5 = i;
        float f6 = (fAbs / f5) * 2.0f;
        float f7 = (fAbs2 / f5) * 2.0f;
        float fHypot = d() ? f7 : (float) Math.hypot(f6, f7);
        boolean z7 = this.f462p;
        this.c = f2;
        this.d = f;
        if (!d() && this.f462p && (fHypot < this.f464r || z5)) {
            this.b.onScaleEnd(this);
            this.f462p = false;
            this.i = fHypot;
        }
        if (z5) {
            this.j = f6;
            this.f458l = f6;
            this.k = f7;
            this.f459m = f7;
            this.g = fHypot;
            this.h = fHypot;
            this.i = fHypot;
        }
        int i4 = d() ? this.f463q : this.f464r;
        if (!this.f462p && fHypot >= i4 && (z7 || Math.abs(fHypot - this.i) > this.f463q)) {
            this.j = f6;
            this.f458l = f6;
            this.k = f7;
            this.f459m = f7;
            this.g = fHypot;
            this.h = fHypot;
            this.f461o = this.f460n;
            this.f462p = this.b.onScaleBegin(this);
        }
        if (actionMasked == 2) {
            this.j = f6;
            this.k = f7;
            this.g = fHypot;
            if (this.f462p ? this.b.onScale(this) : true) {
                this.f458l = this.j;
                this.f459m = this.k;
                this.h = this.g;
                this.f461o = this.f460n;
            }
        }
        return true;
    }

    public void setQuickScaleEnabled(boolean z2) {
        this.e = z2;
        if (z2 && this.f469w == null) {
            this.f469w = new GestureDetector(this.a, new GestureDetector.SimpleOnGestureListener() { // from class: com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.1
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                public boolean onDoubleTap(MotionEvent motionEvent) {
                    ScaleGestureDetector.this.f466t = motionEvent.getX();
                    ScaleGestureDetector.this.f467u = motionEvent.getY();
                    ScaleGestureDetector.this.f468v = 1;
                    return true;
                }
            }, this.f465s);
        }
    }

    public void setStylusScaleEnabled(boolean z2) {
        this.f = z2;
    }

    public ScaleGestureDetector(Context context, OnScaleGestureListener onScaleGestureListener, Handler handler) {
        this.f468v = 0;
        this.a = context;
        this.b = onScaleGestureListener;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int scaledTouchSlop = OpenImageConfig.getInstance().getScaledTouchSlop();
        this.f463q = scaledTouchSlop;
        if (scaledTouchSlop < 0) {
            this.f463q = viewConfiguration.getScaledTouchSlop();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f464r = viewConfiguration.getScaledMinimumScalingSpan();
        }
        this.f465s = handler;
        int i = context.getApplicationInfo().targetSdkVersion;
        if (i > 18) {
            setQuickScaleEnabled(true);
        }
        if (i > 22) {
            setStylusScaleEnabled(true);
        }
    }

    public static class SimpleOnScaleGestureListener implements OnScaleGestureListener {
        @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            return false;
        }

        @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }
}
