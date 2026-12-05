package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.unity3d.services.UnityAdsConstants;
import com.yanzhenjie.recyclerview.x.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SwipeMenuLayout extends FrameLayout implements Controller {
    public static final int DEFAULT_SCROLLER_DURATION = 200;
    public int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public View k;
    public LeftHorizontal l;
    public RightHorizontal m;
    public Horizontal n;
    public boolean o;
    public boolean p;
    public boolean q;
    public OverScroller r;
    public VelocityTracker s;
    public int t;
    public int u;

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    public float a(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    public final int b(MotionEvent motionEvent, int i) {
        int x = (int) (motionEvent.getX() - getScrollX());
        int iG = this.n.g();
        int i2 = iG / 2;
        float f = iG;
        float f2 = i2;
        return Math.min(i > 0 ? Math.round(Math.abs((f2 + (a(Math.min(1.0f, (Math.abs(x) * 1.0f) / f)) * f2)) / i) * 1000.0f) * 4 : (int) (((Math.abs(x) / f) + 1.0f) * 100.0f), this.e);
    }

    public final void c(int i, int i2) {
        if (this.n != null) {
            if (Math.abs(getScrollX()) < this.n.f().getWidth() * this.d) {
                smoothCloseMenu();
                return;
            }
            if (Math.abs(i) > this.f || Math.abs(i2) > this.f) {
                if (isMenuOpenNotEqual()) {
                    smoothCloseMenu();
                    return;
                } else {
                    smoothOpenMenu();
                    return;
                }
            }
            if (isMenuOpen()) {
                smoothCloseMenu();
            } else {
                smoothOpenMenu();
            }
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        Horizontal horizontal;
        if (!this.r.computeScrollOffset() || (horizontal = this.n) == null) {
            return;
        }
        if (horizontal instanceof RightHorizontal) {
            scrollTo(Math.abs(this.r.getCurrX()), 0);
            invalidate();
        } else {
            scrollTo(-Math.abs(this.r.getCurrX()), 0);
            invalidate();
        }
    }

    public final void d(int i) {
        Horizontal horizontal = this.n;
        if (horizontal != null) {
            horizontal.b(this.r, getScrollX(), i);
            invalidate();
        }
    }

    public float getOpenPercent() {
        return this.d;
    }

    public boolean hasLeftMenu() {
        LeftHorizontal leftHorizontal = this.l;
        return leftHorizontal != null && leftHorizontal.c();
    }

    public boolean hasRightMenu() {
        RightHorizontal rightHorizontal = this.m;
        return rightHorizontal != null && rightHorizontal.c();
    }

    public boolean isCompleteOpen() {
        return isLeftCompleteOpen() || isRightMenuOpen();
    }

    public boolean isLeftCompleteOpen() {
        LeftHorizontal leftHorizontal = this.l;
        return (leftHorizontal == null || leftHorizontal.i(getScrollX())) ? false : true;
    }

    public boolean isLeftMenuOpen() {
        LeftHorizontal leftHorizontal = this.l;
        return leftHorizontal != null && leftHorizontal.j(getScrollX());
    }

    public boolean isLeftMenuOpenNotEqual() {
        LeftHorizontal leftHorizontal = this.l;
        return leftHorizontal != null && leftHorizontal.k(getScrollX());
    }

    public boolean isMenuOpen() {
        return isLeftMenuOpen() || isRightMenuOpen();
    }

    public boolean isMenuOpenNotEqual() {
        return isLeftMenuOpenNotEqual() || isRightMenuOpenNotEqual();
    }

    public boolean isRightCompleteOpen() {
        RightHorizontal rightHorizontal = this.m;
        return (rightHorizontal == null || rightHorizontal.i(getScrollX())) ? false : true;
    }

    public boolean isRightMenuOpen() {
        RightHorizontal rightHorizontal = this.m;
        return rightHorizontal != null && rightHorizontal.j(getScrollX());
    }

    public boolean isRightMenuOpenNotEqual() {
        RightHorizontal rightHorizontal = this.m;
        return rightHorizontal != null && rightHorizontal.k(getScrollX());
    }

    public boolean isSwipeEnable() {
        return this.q;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.a;
        if (i != 0 && this.l == null) {
            this.l = new LeftHorizontal(findViewById(i));
        }
        int i2 = this.c;
        if (i2 != 0 && this.m == null) {
            this.m = new RightHorizontal(findViewById(i2));
        }
        int i3 = this.b;
        if (i3 != 0 && this.k == null) {
            this.k = findViewById(i3);
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setClickable(true);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setText("You may not have set the ContentView.");
        this.k = textView;
        addView(textView);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (!isSwipeEnable()) {
            return zOnInterceptTouchEvent;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            this.g = x;
            this.i = x;
            this.j = (int) motionEvent.getY();
            return false;
        }
        if (action == 1) {
            Horizontal horizontal = this.n;
            boolean z = horizontal != null && horizontal.h(getWidth(), motionEvent.getX());
            if (!isMenuOpen() || !z) {
                return false;
            }
            smoothCloseMenu();
            return true;
        }
        if (action == 2) {
            int x2 = (int) (motionEvent.getX() - this.i);
            return Math.abs(x2) > this.f && Math.abs(x2) > Math.abs((int) (motionEvent.getY() - ((float) this.j)));
        }
        if (action != 3) {
            return zOnInterceptTouchEvent;
        }
        if (!this.r.isFinished()) {
            this.r.abortAnimation();
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.k;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.k.getMeasuredHeightAndState();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.k.getLayoutParams();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + layoutParams.topMargin;
            this.k.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        LeftHorizontal leftHorizontal = this.l;
        if (leftHorizontal != null) {
            View viewF = leftHorizontal.f();
            int measuredWidthAndState2 = viewF.getMeasuredWidthAndState();
            int measuredHeightAndState2 = viewF.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) viewF.getLayoutParams()).topMargin;
            viewF.layout(-measuredWidthAndState2, paddingTop2, 0, measuredHeightAndState2 + paddingTop2);
        }
        RightHorizontal rightHorizontal = this.m;
        if (rightHorizontal != null) {
            View viewF2 = rightHorizontal.f();
            int measuredWidthAndState3 = viewF2.getMeasuredWidthAndState();
            int measuredHeightAndState3 = viewF2.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) viewF2.getLayoutParams()).topMargin;
            int measuredWidthAndState4 = getMeasuredWidthAndState();
            viewF2.layout(measuredWidthAndState4, paddingTop3, measuredWidthAndState3 + measuredWidthAndState4, measuredHeightAndState3 + paddingTop3);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isSwipeEnable()) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.s == null) {
            this.s = VelocityTracker.obtain();
        }
        this.s.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.g = (int) motionEvent.getX();
            this.h = (int) motionEvent.getY();
        } else if (action == 1) {
            int x = (int) (this.i - motionEvent.getX());
            int y = (int) (this.j - motionEvent.getY());
            this.p = false;
            this.s.computeCurrentVelocity(UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, this.u);
            int xVelocity = (int) this.s.getXVelocity();
            int iAbs = Math.abs(xVelocity);
            if (iAbs <= this.t) {
                c(x, y);
            } else if (this.n != null) {
                int iB = b(motionEvent, iAbs);
                if (this.n instanceof RightHorizontal) {
                    if (xVelocity < 0) {
                        d(iB);
                    } else {
                        smoothCloseMenu(iB);
                    }
                } else if (xVelocity > 0) {
                    d(iB);
                } else {
                    smoothCloseMenu(iB);
                }
                ViewCompat.postInvalidateOnAnimation(this);
            }
            this.s.clear();
            this.s.recycle();
            this.s = null;
            if (Math.abs(this.i - motionEvent.getX()) > this.f || Math.abs(this.j - motionEvent.getY()) > this.f || isLeftMenuOpen() || isRightMenuOpen()) {
                motionEvent.setAction(3);
                super.onTouchEvent(motionEvent);
                return true;
            }
        } else if (action == 2) {
            int x2 = (int) (this.g - motionEvent.getX());
            int y2 = (int) (this.h - motionEvent.getY());
            if (!this.p && Math.abs(x2) > this.f && Math.abs(x2) > Math.abs(y2)) {
                this.p = true;
            }
            if (this.p) {
                if (this.n == null || this.o) {
                    if (x2 < 0) {
                        LeftHorizontal leftHorizontal = this.l;
                        if (leftHorizontal != null) {
                            this.n = leftHorizontal;
                        } else {
                            this.n = this.m;
                        }
                    } else {
                        RightHorizontal rightHorizontal = this.m;
                        if (rightHorizontal != null) {
                            this.n = rightHorizontal;
                        } else {
                            this.n = this.l;
                        }
                    }
                }
                scrollBy(x2, 0);
                this.g = (int) motionEvent.getX();
                this.h = (int) motionEvent.getY();
                this.o = false;
            }
        } else if (action == 3) {
            this.p = false;
            if (this.r.isFinished()) {
                c((int) (this.i - motionEvent.getX()), (int) (this.j - motionEvent.getY()));
            } else {
                this.r.abortAnimation();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Horizontal horizontal = this.n;
        if (horizontal == null) {
            super.scrollTo(i, i2);
            return;
        }
        Horizontal.Checker checkerD = horizontal.d(i, i2);
        this.o = checkerD.shouldResetSwipe;
        if (checkerD.x != getScrollX()) {
            super.scrollTo(checkerD.x, checkerD.y);
        }
    }

    public void setOpenPercent(float f) {
        this.d = f;
    }

    public void setScrollerDuration(int i) {
        this.e = i;
    }

    public void setSwipeEnable(boolean z) {
        this.q = z;
    }

    public void smoothCloseLeftMenu() {
        LeftHorizontal leftHorizontal = this.l;
        if (leftHorizontal != null) {
            this.n = leftHorizontal;
            smoothCloseMenu();
        }
    }

    @Override // com.yanzhenjie.recyclerview.Controller
    public void smoothCloseMenu() {
        smoothCloseMenu(this.e);
    }

    public void smoothCloseRightMenu() {
        RightHorizontal rightHorizontal = this.m;
        if (rightHorizontal != null) {
            this.n = rightHorizontal;
            smoothCloseMenu();
        }
    }

    public void smoothOpenLeftMenu() {
        smoothOpenLeftMenu(this.e);
    }

    public void smoothOpenMenu() {
        d(this.e);
    }

    public void smoothOpenRightMenu() {
        smoothOpenRightMenu(this.e);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void smoothCloseMenu(int i) {
        Horizontal horizontal = this.n;
        if (horizontal != null) {
            horizontal.a(this.r, getScrollX(), i);
            invalidate();
        }
    }

    public void smoothOpenLeftMenu(int i) {
        LeftHorizontal leftHorizontal = this.l;
        if (leftHorizontal != null) {
            this.n = leftHorizontal;
            d(i);
        }
    }

    public void smoothOpenRightMenu(int i) {
        RightHorizontal rightHorizontal = this.m;
        if (rightHorizontal != null) {
            this.n = rightHorizontal;
            d(i);
        }
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0.5f;
        this.e = 200;
        this.q = true;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SwipeMenuLayout);
        this.a = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_leftViewId, this.a);
        this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_contentViewId, this.b);
        this.c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_rightViewId, this.c);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f = viewConfiguration.getScaledTouchSlop();
        this.t = viewConfiguration.getScaledMinimumFlingVelocity();
        this.u = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = new OverScroller(getContext());
    }
}
