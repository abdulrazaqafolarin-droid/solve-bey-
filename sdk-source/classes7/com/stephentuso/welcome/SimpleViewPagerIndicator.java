package com.stephentuso.welcome;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class SimpleViewPagerIndicator extends View implements ViewPager.OnPageChangeListener {
    public Paint a;
    public int b;
    public int c;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public float i;
    public int j;
    public int k;
    public int l;
    public Animation m;
    public boolean n;

    public enum Animation {
        NONE,
        SLIDE,
        FADE
    }

    public SimpleViewPagerIndicator(Context context) {
        this(context, null);
    }

    private Point getCenter() {
        return new Point((getRight() - getLeft()) / 2, (getBottom() - getTop()) / 2);
    }

    public final Animation a(int i, Animation animation) {
        for (Animation animation2 : Animation.values()) {
            if (animation2.ordinal() == i) {
                return animation2;
            }
        }
        return animation;
    }

    public final boolean b() {
        if (this.n) {
            if (this.g >= 0) {
                return false;
            }
        } else if (this.g != this.f - 1) {
            return false;
        }
        return true;
    }

    public final float c(float f) {
        int i = this.f;
        if (i % 2 == 0) {
            i--;
        }
        float fFloor = (float) Math.floor(i / 2);
        if (this.f % 2 == 0) {
            fFloor = (float) (((double) fFloor) + 0.5d);
        }
        return f - (this.k * fFloor);
    }

    public final void d(Context context) {
        Paint paint = new Paint();
        this.a = paint;
        paint.setAntiAlias(true);
        float f = context.getResources().getDisplayMetrics().density;
        this.k = (int) (this.k * f);
        this.l = (int) (this.l * f);
        this.d = Color.alpha(this.b);
        this.e = Color.alpha(this.c);
    }

    public int getDisplayedPosition() {
        return this.h;
    }

    public Animation getIndicatorAnimation() {
        return this.m;
    }

    public int getPageIndexOffset() {
        return this.j;
    }

    public int getPosition() {
        return this.g;
    }

    public int getTotalPages() {
        return this.f;
    }

    public boolean isRtl() {
        return this.n;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Point center = getCenter();
        float fC = c(center.x);
        this.a.setColor(this.c);
        for (int i = 0; i < this.f; i++) {
            canvas.drawCircle((this.k * i) + fC, center.y, this.l, this.a);
        }
        this.a.setColor(this.b);
        Animation animation = this.m;
        if (animation == Animation.NONE || animation == Animation.SLIDE) {
            canvas.drawCircle(fC + (this.k * (this.h + this.i)), center.y, this.l, this.a);
        } else if (animation == Animation.FADE) {
            this.a.setAlpha((int) (this.d * (1.0f - this.i)));
            canvas.drawCircle((this.k * this.h) + fC, center.y, this.l, this.a);
            this.a.setAlpha((int) (this.d * this.i));
            canvas.drawCircle(fC + (this.k * (this.h + 1)), center.y, this.l, this.a);
        }
    }

    public void onPageScrolled(int i, float f, int i2) {
        if (this.m != Animation.NONE) {
            setPosition(i);
            if (b()) {
                f = 0.0f;
            }
            this.i = f;
            invalidate();
        }
    }

    public void onPageSelected(int i) {
        if (this.m == Animation.NONE) {
            setPosition(i);
            this.i = 0.0f;
            invalidate();
        }
    }

    public void setIndicatorAnimation(Animation animation) {
        this.m = animation;
    }

    public void setPageIndexOffset(int i) {
        this.j = i;
    }

    public void setPosition(int i) {
        int i2 = i + this.j;
        this.g = i2;
        this.h = this.n ? Math.max(i2, 0) : Math.min(i2, this.f - 1);
        invalidate();
    }

    public void setRtl(boolean z) {
        this.n = z;
    }

    public void setTotalPages(int i) {
        this.f = i;
        invalidate();
    }

    public SimpleViewPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.welcomeIndicatorStyle);
    }

    public SimpleViewPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = -1711276033;
        this.c = 570425344;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0.0f;
        this.j = 0;
        this.k = 16;
        this.l = 4;
        this.m = Animation.FADE;
        this.n = false;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SimpleViewPagerIndicator, i, 0);
            this.b = typedArrayObtainStyledAttributes.getColor(R.styleable.SimpleViewPagerIndicator_currentPageColor, this.b);
            this.c = typedArrayObtainStyledAttributes.getColor(R.styleable.SimpleViewPagerIndicator_indicatorColor, this.c);
            this.m = a(typedArrayObtainStyledAttributes.getInt(R.styleable.SimpleViewPagerIndicator_animation, this.m.ordinal()), this.m);
            typedArrayObtainStyledAttributes.recycle();
        }
        d(context);
    }

    public void onPageScrollStateChanged(int i) {
    }
}
