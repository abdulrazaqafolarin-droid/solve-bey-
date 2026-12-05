package com.flyjingfish.openimagelib.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import androidx.core.text.TextUtilsCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.flyjingfish.openimagelib.enums.OpenImageOrientation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class TouchCloseLayout extends FrameLayout {
    public final int A;
    public AnimatorSet a;
    public ObjectAnimator b;
    public ObjectAnimator c;
    public ObjectAnimator d;
    public ObjectAnimator e;
    public OnTouchCloseListener f;
    public final OnTouchCloseListener g;
    public final List<OnTouchCloseListener> h;
    public ObjectAnimator i;
    public float j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f471l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f472m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f473n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f474o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public View f475p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f476q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public OpenImageOrientation f477r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f478s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f479t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ViewPager2 f480u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final VelocityTracker f481v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ViewConfiguration f482w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f483x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f484y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f485z;

    public interface OnTouchCloseListener {
        void onEndTouch();

        void onStartTouch();

        void onTouchClose(float f);

        void onTouchScale(float f);
    }

    public TouchCloseLayout(Context context) {
        this(context, null);
    }

    public void addOnTouchCloseListener(OnTouchCloseListener onTouchCloseListener) {
        this.h.add(onTouchCloseListener);
    }

    public final boolean d() {
        ViewPager2 viewPager2 = this.f480u;
        if (viewPager2 == null) {
            return true;
        }
        OpenImageOrientation openImageOrientation = this.f477r;
        OpenImageOrientation openImageOrientation2 = OpenImageOrientation.VERTICAL;
        if (openImageOrientation == openImageOrientation2 && viewPager2.getOrientation() == 1) {
            return this.f480u.getCurrentItem() == 0;
        }
        OpenImageOrientation openImageOrientation3 = this.f477r;
        OpenImageOrientation openImageOrientation4 = OpenImageOrientation.HORIZONTAL;
        if (openImageOrientation3 == openImageOrientation4 && this.f480u.getOrientation() == 0) {
            return this.f480u.getCurrentItem() == 0;
        }
        if (this.f477r == openImageOrientation4 && this.f480u.getOrientation() == 1) {
            return true;
        }
        return this.f477r == openImageOrientation2 && this.f480u.getOrientation() == 0;
    }

    public final /* synthetic */ void e(View view, ValueAnimator valueAnimator) {
        this.g.onTouchScale(view.getScaleX());
    }

    public float getTouchCloseScale() {
        return this.f473n;
    }

    public boolean isDisEnableTouchClose() {
        return this.f476q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.a;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.a.cancel();
        }
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.d.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f476q || motionEvent.getPointerCount() > 1) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.f481v.clear();
        }
        this.f481v.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f478s = (int) motionEvent.getX();
            this.f479t = (int) motionEvent.getY();
        } else if (action == 2) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            int iAbs = Math.abs(x2 - this.f478s);
            int iAbs2 = Math.abs(y2 - this.f479t);
            if ((this.f477r != OpenImageOrientation.HORIZONTAL || iAbs <= iAbs2 || (!this.k ? x2 > this.f478s : x2 < this.f478s) || !d() || iAbs <= this.A) && (this.f477r != OpenImageOrientation.VERTICAL || iAbs2 <= iAbs || y2 <= this.f479t || !d() || iAbs2 <= this.A)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            this.g.onStartTouch();
            getParent().requestDisallowInterceptTouchEvent(true);
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float yVelocity;
        View view;
        if (this.f476q || motionEvent.getPointerCount() > 1) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.f481v.clear();
        }
        this.f481v.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f478s = (int) motionEvent.getX();
            this.f479t = (int) motionEvent.getY();
        } else if (action == 1) {
            this.f481v.computeCurrentVelocity(10, this.f484y);
            if (this.f477r == OpenImageOrientation.HORIZONTAL) {
                yVelocity = this.f481v.getXVelocity();
            } else {
                yVelocity = this.f481v.getYVelocity();
            }
            if (yVelocity <= this.f485z || this.j < this.f473n) {
                this.g.onTouchClose(this.j);
            } else if (this.f474o.getTranslationY() != 0.0f || this.f474o.getTranslationX() != 0.0f) {
                this.b.setFloatValues(this.f474o.getTranslationY(), 0.0f);
                this.c.setFloatValues(this.f474o.getTranslationX(), 0.0f);
                this.d.setFloatValues(this.f474o.getScaleX(), 1.0f);
                this.e.setFloatValues(this.f474o.getScaleY(), 1.0f);
                ObjectAnimator objectAnimator = this.i;
                if (objectAnimator != null && (view = this.f475p) != null) {
                    objectAnimator.setFloatValues(view.getAlpha(), 1.0f);
                }
                this.a.start();
            }
            this.f472m = 0.0f;
            this.f471l = 0.0f;
        } else if (action == 2) {
            if (this.f472m == 0.0f) {
                this.f472m = motionEvent.getRawY();
            }
            if (this.f471l == 0.0f) {
                this.f471l = motionEvent.getRawX();
            }
            float rawY = motionEvent.getRawY() - this.f472m;
            float rawX = motionEvent.getRawX() - this.f471l;
            this.f474o.setTranslationY(rawY);
            this.f474o.setTranslationX(rawX);
            if (this.f477r == OpenImageOrientation.HORIZONTAL) {
                this.j = (getWidth() - ((this.k ? -1 : 1) * rawX)) / getWidth();
            } else {
                this.j = (getHeight() - rawY) / getHeight();
            }
            if (this.j > 1.0f) {
                this.j = 1.0f;
            }
            this.f474o.setScaleX(this.j);
            this.f474o.setScaleY(this.j);
            View view2 = this.f475p;
            if (view2 != null) {
                view2.setAlpha(this.j);
            }
            this.g.onTouchScale(this.j);
        } else if (action == 3) {
            this.f481v.computeCurrentVelocity(10, this.f484y);
            if (this.f477r == OpenImageOrientation.HORIZONTAL) {
                yVelocity = this.f481v.getXVelocity();
            } else {
                yVelocity = this.f481v.getYVelocity();
            }
            if (yVelocity <= this.f485z) {
                this.g.onTouchClose(this.j);
            } else {
                this.g.onTouchClose(this.j);
            }
            this.f472m = 0.0f;
            this.f471l = 0.0f;
        }
        return true;
    }

    public void removeOnTouchCloseListener(OnTouchCloseListener onTouchCloseListener) {
        this.h.remove(onTouchCloseListener);
    }

    public void setDisEnableTouchClose(boolean z2) {
        this.f476q = z2;
    }

    public void setOnTouchCloseListener(OnTouchCloseListener onTouchCloseListener) {
        if (onTouchCloseListener != null) {
            this.f = onTouchCloseListener;
            addOnTouchCloseListener(onTouchCloseListener);
        } else {
            OnTouchCloseListener onTouchCloseListener2 = this.f;
            if (onTouchCloseListener2 != null) {
                removeOnTouchCloseListener(onTouchCloseListener2);
            }
        }
    }

    public void setOrientation(OpenImageOrientation openImageOrientation) {
        this.f477r = openImageOrientation;
    }

    public void setTouchCloseScale(@FloatRange(from = 1.0000000116860974E-7d, to = 1.0d) float f) {
        if (f <= 0.0f || f > 1.0f) {
            return;
        }
        this.f473n = f;
    }

    public void setTouchView(final View view, View view2) {
        this.f474o = view;
        this.f475p = view2;
        this.b = ObjectAnimator.ofFloat(view, "translationY", 0.0f, 0.0f);
        this.c = ObjectAnimator.ofFloat(view, "translationX", 0.0f, 0.0f);
        this.d = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.0f);
        this.e = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.0f);
        if (view2 != null) {
            this.i = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 1.0f);
        }
        this.a = new AnimatorSet();
        this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.flyjingfish.openimagelib.widget.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.e(view, valueAnimator);
            }
        });
        ObjectAnimator objectAnimator = this.i;
        if (objectAnimator != null) {
            this.a.playTogether(this.c, this.b, this.d, this.e, objectAnimator);
        } else {
            this.a.playTogether(this.c, this.b, this.d, this.e);
        }
        this.a.setDuration(200L);
        this.a.addListener(new Animator.AnimatorListener() { // from class: com.flyjingfish.openimagelib.widget.TouchCloseLayout.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                TouchCloseLayout.this.g.onEndTouch();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TouchCloseLayout.this.g.onTouchScale(1.0f);
                TouchCloseLayout.this.g.onEndTouch();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
    }

    public void setViewPager2(ViewPager2 viewPager2) {
        this.f480u = viewPager2;
    }

    public TouchCloseLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.g = new OnTouchCloseListener() { // from class: com.flyjingfish.openimagelib.widget.TouchCloseLayout.1
            @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
            public void onEndTouch() {
                Iterator it = TouchCloseLayout.this.h.iterator();
                while (it.hasNext()) {
                    ((OnTouchCloseListener) it.next()).onEndTouch();
                }
            }

            @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
            public void onStartTouch() {
                Iterator it = TouchCloseLayout.this.h.iterator();
                while (it.hasNext()) {
                    ((OnTouchCloseListener) it.next()).onStartTouch();
                }
            }

            @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
            public void onTouchClose(float f) {
                Iterator it = TouchCloseLayout.this.h.iterator();
                while (it.hasNext()) {
                    ((OnTouchCloseListener) it.next()).onTouchClose(f);
                }
            }

            @Override // com.flyjingfish.openimagelib.widget.TouchCloseLayout.OnTouchCloseListener
            public void onTouchScale(float f) {
                Iterator it = TouchCloseLayout.this.h.iterator();
                while (it.hasNext()) {
                    ((OnTouchCloseListener) it.next()).onTouchScale(f);
                }
            }
        };
        this.h = new ArrayList();
        this.j = 1.0f;
        this.f473n = 0.76f;
        this.f478s = 0;
        this.f479t = 0;
        this.f481v = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f482w = viewConfiguration;
        int scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f483x = scaledMinimumFlingVelocity;
        int scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f484y = scaledMaximumFlingVelocity;
        this.f485z = ((scaledMaximumFlingVelocity - scaledMinimumFlingVelocity) / 100.0f) * 0.08f;
        this.A = viewConfiguration.getScaledTouchSlop();
        this.k = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
    }

    public void setTouchView(View view) {
        setTouchView(view, null);
    }
}
