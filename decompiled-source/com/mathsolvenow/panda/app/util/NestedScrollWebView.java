package com.mathsolvenow.panda.app.util;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class NestedScrollWebView extends WebView implements NestedScrollingChild3 {
    public final int[] a;
    public final int[] b;
    public int c;
    public NestedScrollingChildHelper d;
    public boolean e;
    public VelocityTracker f;
    public int g;
    public int h;
    public int i;
    public OverScroller j;
    public int k;
    public int l;
    public int m;
    public volatile boolean n;
    public OnScrollToBottomListener o;
    public boolean p;

    public interface OnScrollToBottomListener {
        void onScrollToBottom();
    }

    public NestedScrollWebView(Context context) {
        this(context, null);
    }

    private void d(int i) {
        this.j.fling(getScrollX(), getScrollY(), 0, i, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, getHeight() / 2);
        k(true);
    }

    private boolean i(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        boolean z2;
        boolean z3;
        int overScrollMode = getOverScrollMode();
        boolean z4 = computeHorizontalScrollRange() > computeHorizontalScrollExtent();
        boolean z5 = computeVerticalScrollRange() > computeVerticalScrollExtent();
        boolean z6 = overScrollMode == 0 || (overScrollMode == 1 && z4);
        boolean z7 = overScrollMode == 0 || (overScrollMode == 1 && z5);
        int i9 = i3 + i;
        int i10 = !z6 ? 0 : i7;
        int i11 = i4 + i2;
        int i12 = !z7 ? 0 : i8;
        int i13 = -i10;
        int i14 = i10 + i5;
        int i15 = -i12;
        int i16 = i12 + i6;
        if (i9 > i14) {
            i9 = i14;
            z2 = true;
        } else if (i9 < i13) {
            z2 = true;
            i9 = i13;
        } else {
            z2 = false;
        }
        if (i11 > i16) {
            i11 = i16;
            z3 = true;
        } else if (i11 < i15) {
            z3 = true;
            i11 = i15;
        } else {
            z3 = false;
        }
        if (z3 && !hasNestedScrollingParent(1)) {
            this.j.springBack(i9, i11, 0, 0, 0, getScrollRange());
        }
        onOverScrolled(i9, i11, z2, z3);
        return z2 || z3;
    }

    public final void a() {
        this.j.abortAnimation();
        stopNestedScroll(1);
    }

    public final void b() {
        int iComputeVerticalScrollRange;
        if (this.o == null || this.p || getScrollY() + getHeight() + 10 < (iComputeVerticalScrollRange = computeVerticalScrollRange()) || iComputeVerticalScrollRange <= 0) {
            return;
        }
        this.p = true;
        this.o.onScrollToBottom();
    }

    public final void c() {
        this.e = false;
        j();
        stopNestedScroll();
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        if (this.j.isFinished()) {
            return;
        }
        this.j.computeScrollOffset();
        int currY = this.j.getCurrY();
        int i = currY - this.m;
        this.m = currY;
        int[] iArr = this.b;
        iArr[1] = 0;
        dispatchNestedPreScroll(0, i, iArr, null, 1);
        int i2 = i - this.b[1];
        if (i2 != 0) {
            int scrollY = getScrollY();
            i(0, i2, getScrollX(), scrollY, 0, getScrollRange(), 0, 0, false);
            int scrollY2 = i2 - (getScrollY() - scrollY);
            int[] iArr2 = this.b;
            iArr2[1] = 0;
            dispatchNestedScroll(0, 0, 0, scrollY2, this.a, 1, iArr2);
            i2 = scrollY2 - this.b[1];
        }
        if (i2 != 0) {
            a();
        }
        if (this.j.isFinished()) {
            return;
        }
        ViewCompat.postInvalidateOnAnimation(this);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.d.dispatchNestedFling(f, f2, false);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.d.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    public final void e() {
        VelocityTracker velocityTracker = this.f;
        if (velocityTracker == null) {
            this.f = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    public final void f() {
        this.j = new OverScroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.g = viewConfiguration.getScaledTouchSlop();
        this.k = viewConfiguration.getScaledMinimumFlingVelocity();
        this.l = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public final void g() {
        if (this.f == null) {
            this.f = VelocityTracker.obtain();
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return 2;
    }

    public int getScrollRange() {
        return computeVerticalScrollRange();
    }

    public final void h(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.h) {
            int i = action == 0 ? 1 : 0;
            this.c = (int) motionEvent.getY(i);
            this.h = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean hasNestedScrollingParent(int i) {
        return this.d.hasNestedScrollingParent(i);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.d.isNestedScrollingEnabled();
    }

    public final void j() {
        VelocityTracker velocityTracker = this.f;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f = null;
        }
    }

    public final void k(boolean z) {
        if (z) {
            startNestedScroll(2, 1);
        } else {
            stopNestedScroll(1);
        }
        this.m = getScrollY();
        ViewCompat.postInvalidateOnAnimation(this);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 2 && this.e) {
            return true;
        }
        int i = action & 255;
        if (i == 0) {
            this.c = (int) motionEvent.getY();
            this.h = motionEvent.getPointerId(0);
            e();
            this.f.addMovement(motionEvent);
            this.j.computeScrollOffset();
            this.e = !this.j.isFinished();
            startNestedScroll(2);
        } else if (i == 1) {
            this.e = false;
            this.h = -1;
            j();
            if (this.j.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            stopNestedScroll();
        } else if (i == 2) {
            int i2 = this.h;
            if (i2 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i2);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedWebView", "Invalid pointerId=" + i2 + " in onInterceptTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y - this.c) > this.g && (2 & getNestedScrollAxes()) == 0) {
                        this.e = true;
                        this.c = y;
                        g();
                        this.f.addMovement(motionEvent);
                        this.i = 0;
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                }
            }
        } else if (i == 3) {
            this.e = false;
            this.h = -1;
            j();
            if (this.j.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            stopNestedScroll();
        } else if (i == 6) {
            h(motionEvent);
        }
        return this.e;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        b();
    }

    @Override // android.webkit.WebView, android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        g();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.i = 0;
        }
        motionEventObtain.offsetLocation(0.0f, this.i);
        if (actionMasked == 0) {
            boolean zIsFinished = this.j.isFinished();
            this.e = !zIsFinished;
            if (!zIsFinished && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.j.isFinished()) {
                a();
            }
            this.c = (int) motionEvent.getY();
            this.h = motionEvent.getPointerId(0);
            startNestedScroll(2, 0);
        } else if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked == 3) {
                    if (this.e && this.j.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                        ViewCompat.postInvalidateOnAnimation(this);
                    }
                    this.h = -1;
                    c();
                } else if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    this.c = (int) motionEvent.getY(actionIndex);
                    this.h = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    h(motionEvent);
                    this.c = (int) motionEvent.getY(motionEvent.findPointerIndex(this.h));
                }
            } else if (!this.n) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.h);
                if (iFindPointerIndex == -1) {
                    Log.e("NestedWebView", "Invalid pointerId=" + this.h + " in onTouchEvent");
                } else {
                    int y = (int) motionEvent.getY(iFindPointerIndex);
                    int i = this.c - y;
                    if (dispatchNestedPreScroll(0, i, this.b, this.a, 0)) {
                        i -= this.b[1];
                        this.i += this.a[1];
                    }
                    if (!this.e && Math.abs(i) > this.g) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.e = true;
                        i = i > 0 ? i - this.g : i + this.g;
                    }
                    int i2 = i;
                    if (this.e) {
                        this.c = y - this.a[1];
                        int scrollY = getScrollY();
                        if (i(0, i2, 0, scrollY, 0, getScrollRange(), 0, 0, true) && !hasNestedScrollingParent(0)) {
                            this.f.clear();
                        }
                        int scrollY2 = getScrollY() - scrollY;
                        int[] iArr = this.b;
                        iArr[1] = 0;
                        dispatchNestedScroll(0, scrollY2, 0, i2 - scrollY2, this.a, 0, iArr);
                        int i3 = this.c;
                        int i4 = this.a[1];
                        this.c = i3 - i4;
                        this.i += i4;
                    }
                }
            }
        } else if (this.n) {
            this.h = -1;
            c();
        } else {
            VelocityTracker velocityTracker = this.f;
            velocityTracker.computeCurrentVelocity(1000, this.l);
            int yVelocity = (int) velocityTracker.getYVelocity(this.h);
            if (Math.abs(yVelocity) > this.k) {
                int i5 = -yVelocity;
                float f = i5;
                if (!dispatchNestedPreFling(0.0f, f)) {
                    dispatchNestedFling(0.0f, f, true);
                    d(i5);
                }
            } else if (this.j.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                ViewCompat.postInvalidateOnAnimation(this);
            }
            this.h = -1;
            c();
        }
        VelocityTracker velocityTracker2 = this.f;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEventObtain);
        }
        motionEventObtain.recycle();
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (this.e) {
            return true;
        }
        i(i, i2, i3, i4, i5, i6, i7, i8, z);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (z) {
            j();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public void resetBottomState() {
        this.p = false;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.d.setNestedScrollingEnabled(z);
    }

    public void setOnScrollToBottomListener(OnScrollToBottomListener onScrollToBottomListener) {
        this.o = onScrollToBottomListener;
    }

    public void setTableScrolling(boolean z) {
        this.n = z;
    }

    public boolean startNestedScroll(int i, int i2) {
        return this.d.startNestedScroll(i, i2);
    }

    public void stopNestedScroll(int i) {
        this.d.stopNestedScroll(i);
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.webViewStyle);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.d.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.d.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    public NestedScrollWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new int[2];
        this.b = new int[2];
        this.e = false;
        this.h = -1;
        this.n = false;
        this.p = false;
        setOverScrollMode(2);
        f();
        this.d = new NestedScrollingChildHelper(this);
        setNestedScrollingEnabled(true);
    }

    public void dispatchNestedScroll(int i, int i2, int i3, int i4, @Nullable int[] iArr, int i5, @NonNull int[] iArr2) {
        this.d.dispatchNestedScroll(i, i2, i3, i4, iArr, i5, iArr2);
    }
}
