package com.flyjingfish.openimagelib.photoview;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.flyjingfish.openimagelib.OpenImageConfig;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class CustomGestureDetector {
    public int a = -1;
    public int b = 0;
    public final ScaleGestureDetector c;
    public VelocityTracker d;
    public boolean e;
    public float f;
    public float g;
    public final float h;
    public final float i;
    public OnGestureListener j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f424l;

    public CustomGestureDetector(Context context, OnGestureListener onGestureListener) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.i = viewConfiguration.getScaledMinimumFlingVelocity();
        int scaledTouchSlop = OpenImageConfig.getInstance().getScaledTouchSlop();
        this.h = scaledTouchSlop < 0 ? viewConfiguration.getScaledTouchSlop() : scaledTouchSlop;
        this.j = onGestureListener;
        this.c = new ScaleGestureDetector(context, new ScaleGestureDetector.OnScaleGestureListener() { // from class: com.flyjingfish.openimagelib.photoview.CustomGestureDetector.1
            @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                if (scaleFactor >= 0.0f) {
                    CustomGestureDetector.this.j.onScale(true, scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
                }
                return true;
            }

            @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
            public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // com.flyjingfish.openimagelib.photoview.ScaleGestureDetector.OnScaleGestureListener
            public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        });
    }

    public final float b(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.b);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    public final float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.b);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    public final boolean d(MotionEvent motionEvent) {
        int i;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.a = -1;
                if (this.e && this.d != null) {
                    this.f = b(motionEvent);
                    this.g = c(motionEvent);
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000);
                    float xVelocity = this.d.getXVelocity();
                    float yVelocity = this.d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.i) {
                        this.j.onFling(this.f, this.g, -xVelocity, -yVelocity);
                    }
                }
                VelocityTracker velocityTracker = this.d;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.d = null;
                }
            } else if (actionMasked == 2) {
                float fB = b(motionEvent);
                float fC = c(motionEvent);
                float f = this.f;
                float f2 = fB - f;
                float f3 = this.g;
                float f4 = fC - f3;
                if (!this.e && fB > 0.0f && fC > 0.0f && f > 0.0f && f3 > 0.0f) {
                    this.e = Math.sqrt((double) ((f2 * f2) + (f4 * f4))) >= ((double) this.h);
                }
                if (this.e && fB > 0.0f && fC > 0.0f && this.f > 0.0f && this.g > 0.0f) {
                    this.j.onDrag(f2, f4, fB - this.k, fC - this.f424l);
                    this.f = fB;
                    this.g = fC;
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                }
            } else if (actionMasked == 3) {
                this.a = -1;
                VelocityTracker velocityTracker3 = this.d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.d = null;
                }
            } else if (actionMasked == 6) {
                int iB = Util.b(motionEvent.getAction());
                if (motionEvent.getPointerId(iB) == this.a) {
                    int i2 = iB == 0 ? 1 : 0;
                    this.a = motionEvent.getPointerId(i2);
                    this.f = motionEvent.getX(i2);
                    this.g = motionEvent.getY(i2);
                }
            }
            i = 0;
        } else {
            this.a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            this.f = b(motionEvent);
            float fC2 = c(motionEvent);
            this.g = fC2;
            this.k = this.f;
            this.f424l = fC2;
            i = 0;
            this.e = false;
        }
        int i3 = this.a;
        this.b = motionEvent.findPointerIndex(i3 != -1 ? i3 : i);
        return true;
    }

    public boolean isDragging() {
        return this.e;
    }

    public boolean isScaling() {
        return this.c.isInProgress();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            this.c.onTouchEvent(motionEvent);
            return d(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }
}
