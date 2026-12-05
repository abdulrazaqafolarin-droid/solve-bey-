package com.robinhood.ticker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TickerView extends View {
    public static final Interpolator s = new AccelerateDecelerateInterpolator();
    public final TickerDrawMetrics a;
    public final TickerColumnManager b;
    public final ValueAnimator c;
    public AnimationHolder d;
    public AnimationHolder e;
    public final Rect f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public int m;
    public long n;
    public long o;
    public Interpolator p;
    public boolean q;
    public String r;
    public final Paint textPaint;

    public static final class AnimationHolder {
        public final String a;
        public final long b;
        public final long c;
        public final Interpolator d;

        public AnimationHolder(String str, long j, long j2, Interpolator interpolator) {
            this.a = str;
            this.b = j;
            this.c = j2;
            this.d = interpolator;
        }
    }

    public enum ScrollingDirection {
        ANY,
        UP,
        DOWN
    }

    public class StyledAttributes {
        public int b;
        public float c;
        public float d;
        public float e;
        public String f;
        public float h;
        public int i;
        public int g = -16777216;
        public int a = 8388611;

        public StyledAttributes(Resources resources) {
            this.h = TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics());
        }

        public void a(TypedArray typedArray) {
            this.a = typedArray.getInt(R.styleable.TickerView_android_gravity, this.a);
            this.b = typedArray.getColor(R.styleable.TickerView_android_shadowColor, this.b);
            this.c = typedArray.getFloat(R.styleable.TickerView_android_shadowDx, this.c);
            this.d = typedArray.getFloat(R.styleable.TickerView_android_shadowDy, this.d);
            this.e = typedArray.getFloat(R.styleable.TickerView_android_shadowRadius, this.e);
            this.f = typedArray.getString(R.styleable.TickerView_android_text);
            this.g = typedArray.getColor(R.styleable.TickerView_android_textColor, this.g);
            this.h = typedArray.getDimension(R.styleable.TickerView_android_textSize, this.h);
            this.i = typedArray.getInt(R.styleable.TickerView_android_textStyle, this.i);
        }
    }

    public TickerView(Context context) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.a = tickerDrawMetrics;
        this.b = new TickerColumnManager(tickerDrawMetrics);
        this.c = ValueAnimator.ofFloat(1.0f);
        this.f = new Rect();
        init(context, null, 0, 0);
    }

    public static void i(Canvas canvas, int i, Rect rect, float f, float f2) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f3 = (i & 16) == 16 ? rect.top + ((iHeight - f2) / 2.0f) : 0.0f;
        float f4 = (i & 1) == 1 ? rect.left + ((iWidth - f) / 2.0f) : 0.0f;
        if ((i & 48) == 48) {
            f3 = 0.0f;
        }
        if ((i & 80) == 80) {
            f3 = rect.top + (iHeight - f2);
        }
        if ((i & 8388611) == 8388611) {
            f4 = 0.0f;
        }
        if ((i & 8388613) == 8388613) {
            f4 = rect.left + (iWidth - f);
        }
        canvas.translate(f4, f3);
        canvas.clipRect(0.0f, 0.0f, f, f2);
    }

    private void setTextInternal(String str) {
        this.g = str;
        this.b.i(str == null ? new char[0] : str.toCharArray());
        setContentDescription(str);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.c.addListener(animatorListener);
    }

    public final void d() {
        boolean z = this.h != f();
        boolean z2 = this.i != e();
        if (z || z2) {
            requestLayout();
        }
    }

    public final int e() {
        return ((int) this.a.b()) + getPaddingTop() + getPaddingBottom();
    }

    public final int f() {
        return ((int) (this.q ? this.b.d() : this.b.e())) + getPaddingLeft() + getPaddingRight();
    }

    public final void g() {
        this.a.e();
        d();
        invalidate();
    }

    public boolean getAnimateMeasurementChange() {
        return this.q;
    }

    public long getAnimationDelay() {
        return this.n;
    }

    public long getAnimationDuration() {
        return this.o;
    }

    public Interpolator getAnimationInterpolator() {
        return this.p;
    }

    public int getGravity() {
        return this.j;
    }

    public String getText() {
        return this.g;
    }

    public int getTextColor() {
        return this.k;
    }

    public float getTextSize() {
        return this.l;
    }

    public Typeface getTypeface() {
        return this.textPaint.getTypeface();
    }

    public final void h(Canvas canvas) {
        i(canvas, this.j, this.f, this.b.d(), this.a.b());
    }

    public void init(Context context, AttributeSet attributeSet, int i, int i2) {
        StyledAttributes styledAttributes = new StyledAttributes(context.getResources());
        int[] iArr = R.styleable.TickerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.TickerView_android_textAppearance, -1);
        if (resourceId != -1) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, iArr);
            styledAttributes.a(typedArrayObtainStyledAttributes2);
            typedArrayObtainStyledAttributes2.recycle();
        }
        styledAttributes.a(typedArrayObtainStyledAttributes);
        this.p = s;
        this.o = typedArrayObtainStyledAttributes.getInt(R.styleable.TickerView_ticker_animationDuration, 350);
        this.q = typedArrayObtainStyledAttributes.getBoolean(R.styleable.TickerView_ticker_animateMeasurementChange, false);
        this.j = styledAttributes.a;
        int i3 = styledAttributes.b;
        if (i3 != 0) {
            this.textPaint.setShadowLayer(styledAttributes.e, styledAttributes.c, styledAttributes.d, i3);
        }
        int i4 = styledAttributes.i;
        if (i4 != 0) {
            this.m = i4;
            setTypeface(this.textPaint.getTypeface());
        }
        setTextColor(styledAttributes.g);
        setTextSize(styledAttributes.h);
        int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.TickerView_ticker_defaultCharacterList, 0);
        if (i5 == 1) {
            setCharacterLists(TickerUtils.provideNumberList());
        } else if (i5 == 2) {
            setCharacterLists(TickerUtils.provideAlphabeticalList());
        } else if (isInEditMode()) {
            setCharacterLists(TickerUtils.provideNumberList());
        }
        int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.TickerView_ticker_defaultPreferredScrollingDirection, 0);
        if (i6 == 0) {
            this.a.f(ScrollingDirection.ANY);
        } else if (i6 == 1) {
            this.a.f(ScrollingDirection.UP);
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException("Unsupported ticker_defaultPreferredScrollingDirection: " + i6);
            }
            this.a.f(ScrollingDirection.DOWN);
        }
        if (isCharacterListsSet()) {
            setText(styledAttributes.f, false);
        } else {
            this.r = styledAttributes.f;
        }
        typedArrayObtainStyledAttributes.recycle();
        this.c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.robinhood.ticker.TickerView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TickerView.this.b.g(valueAnimator.getAnimatedFraction());
                TickerView.this.d();
                TickerView.this.invalidate();
            }
        });
        final Runnable runnable = new Runnable() { // from class: com.robinhood.ticker.TickerView.2
            @Override // java.lang.Runnable
            public void run() {
                TickerView.this.j();
            }
        };
        this.c.addListener(new AnimatorListenerAdapter() { // from class: com.robinhood.ticker.TickerView.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TickerView.this.b.f();
                TickerView.this.d();
                TickerView.this.invalidate();
                runnable.run();
            }
        });
    }

    public boolean isCharacterListsSet() {
        return this.b.b() != null;
    }

    public final void j() {
        AnimationHolder animationHolder = this.e;
        this.d = animationHolder;
        this.e = null;
        if (animationHolder == null) {
            return;
        }
        setTextInternal(animationHolder.a);
        this.c.setStartDelay(animationHolder.b);
        this.c.setDuration(animationHolder.c);
        this.c.setInterpolator(animationHolder.d);
        this.c.start();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        h(canvas);
        canvas.translate(0.0f, this.a.a());
        this.b.a(canvas, this.textPaint);
        canvas.restore();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        this.h = f();
        this.i = e();
        setMeasuredDimension(View.resolveSize(this.h, i), View.resolveSize(this.i, i2));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f.set(getPaddingLeft(), getPaddingTop(), i - getPaddingRight(), i2 - getPaddingBottom());
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.c.removeListener(animatorListener);
    }

    public void setAnimateMeasurementChange(boolean z) {
        this.q = z;
    }

    public void setAnimationDelay(long j) {
        this.n = j;
    }

    public void setAnimationDuration(long j) {
        this.o = j;
    }

    public void setAnimationInterpolator(Interpolator interpolator) {
        this.p = interpolator;
    }

    public void setBlurMaskFilter(BlurMaskFilter.Blur blur, float f) {
        if (blur == null || f <= 0.0f) {
            setLayerType(1, null);
            this.textPaint.setMaskFilter(null);
        } else {
            this.textPaint.setMaskFilter(new BlurMaskFilter(f, blur));
        }
    }

    public void setCharacterLists(String... strArr) {
        this.b.h(strArr);
        String str = this.r;
        if (str != null) {
            setText(str, false);
            this.r = null;
        }
    }

    public void setGravity(int i) {
        if (this.j != i) {
            this.j = i;
            invalidate();
        }
    }

    public void setPaintFlags(int i) {
        this.textPaint.setFlags(i);
        g();
    }

    public void setPreferredScrollingDirection(ScrollingDirection scrollingDirection) {
        this.a.f(scrollingDirection);
    }

    public void setText(String str) {
        setText(str, !TextUtils.isEmpty(this.g));
    }

    public void setTextColor(int i) {
        if (this.k != i) {
            this.k = i;
            this.textPaint.setColor(i);
            invalidate();
        }
    }

    public void setTextSize(float f) {
        if (this.l != f) {
            this.l = f;
            this.textPaint.setTextSize(f);
            g();
        }
    }

    public void setTypeface(Typeface typeface) {
        int i = this.m;
        if (i == 3) {
            typeface = Typeface.create(typeface, 3);
        } else if (i == 1) {
            typeface = Typeface.create(typeface, 1);
        } else if (i == 2) {
            typeface = Typeface.create(typeface, 2);
        }
        this.textPaint.setTypeface(typeface);
        g();
    }

    public void setText(String str, boolean z) {
        if (TextUtils.equals(str, this.g)) {
            return;
        }
        if (!z && this.c.isRunning()) {
            this.c.cancel();
            this.e = null;
            this.d = null;
        }
        if (z) {
            this.e = new AnimationHolder(str, this.n, this.o, this.p);
            if (this.d == null) {
                j();
                return;
            }
            return;
        }
        setTextInternal(str);
        this.b.g(1.0f);
        this.b.f();
        d();
        invalidate();
    }

    public TickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.a = tickerDrawMetrics;
        this.b = new TickerColumnManager(tickerDrawMetrics);
        this.c = ValueAnimator.ofFloat(1.0f);
        this.f = new Rect();
        init(context, attributeSet, 0, 0);
    }

    public TickerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.a = tickerDrawMetrics;
        this.b = new TickerColumnManager(tickerDrawMetrics);
        this.c = ValueAnimator.ofFloat(1.0f);
        this.f = new Rect();
        init(context, attributeSet, i, 0);
    }

    @TargetApi(21)
    public TickerView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TextPaint textPaint = new TextPaint(1);
        this.textPaint = textPaint;
        TickerDrawMetrics tickerDrawMetrics = new TickerDrawMetrics(textPaint);
        this.a = tickerDrawMetrics;
        this.b = new TickerColumnManager(tickerDrawMetrics);
        this.c = ValueAnimator.ofFloat(1.0f);
        this.f = new Rect();
        init(context, attributeSet, i, i2);
    }
}
