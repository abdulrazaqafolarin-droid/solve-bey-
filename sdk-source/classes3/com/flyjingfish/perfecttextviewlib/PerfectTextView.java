package com.flyjingfish.perfecttextviewlib;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.text.TextUtilsCompat;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PerfectTextView extends AppCompatTextView {
    public ClickScope A;
    public ClickScope B;
    public ClickScope C;
    public final GestureDetector D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public View.OnClickListener J;
    public View.OnLongClickListener K;
    public View.OnClickListener L;
    public View.OnClickListener M;
    public View.OnClickListener N;
    public View.OnClickListener O;
    public View.OnClickListener P;
    public View.OnClickListener Q;
    public View.OnClickListener R;
    public View.OnLongClickListener S;
    public View.OnLongClickListener T;
    public View.OnLongClickListener U;
    public View.OnLongClickListener V;
    public View.OnLongClickListener W;
    public int a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public View.OnLongClickListener f486a0;
    public int b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public View.OnClickListener f487b0;
    public int c;
    public View.OnClickListener c0;
    public int d;
    public View.OnClickListener d0;
    public int e;
    public View.OnClickListener e0;
    public int f;
    public View.OnClickListener f0;
    public int g;
    public View.OnClickListener g0;
    public int h;
    public View.OnTouchListener h0;
    public int i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f488l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f489m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f490n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f491o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f492p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f493q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f494r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f495s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f496t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f497u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f498v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f499w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f500x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f501y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextBackgroundScope f502z;

    public enum ClickScope {
        textScope,
        allScope
    }

    public enum ClickType {
        Click,
        DoubleClick,
        LongClick
    }

    public enum TextBackgroundScope {
        wrappedText,
        fitDrawablePadding
    }

    public PerfectTextView(@NonNull Context context) {
        this(context, null);
    }

    private int[] getDrawablePaddings() {
        int i = this.f493q;
        int i2 = this.f494r;
        int[] iArr = {i, this.f490n, i2, this.f492p};
        if (this.f496t) {
            int i3 = this.f491o;
            if (i3 != 0) {
                i = i3;
            }
            iArr[0] = i;
            int i4 = this.f489m;
            if (i4 != 0) {
                i2 = i4;
            }
            iArr[2] = i2;
        } else {
            int i5 = this.f489m;
            if (i5 != 0) {
                i = i5;
            }
            iArr[0] = i;
            int i6 = this.f491o;
            if (i6 != 0) {
                i2 = i6;
            }
            iArr[2] = i2;
        }
        return iArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Rect getTextBound() {
        Rect rect = new Rect();
        if (this.f502z == TextBackgroundScope.fitDrawablePadding || TextUtils.isEmpty(getText())) {
            rect.left = getCompoundPaddingLeft();
            rect.top = getCompoundPaddingTop();
            rect.right = getWidth() - getCompoundPaddingRight();
            rect.bottom = getHeight() - getCompoundPaddingBottom();
        } else {
            Layout layout = getLayout();
            Drawable[] compoundDrawables = getCompoundDrawables();
            int iHeight = 0;
            Drawable drawable = compoundDrawables[0];
            Drawable drawable2 = compoundDrawables[2];
            if (drawable == null || drawable2 == null) {
                if (drawable != null) {
                    if (drawable.getBounds().height() > layout.getHeight()) {
                        iHeight = (drawable.getBounds().height() - layout.getHeight()) / 2;
                    }
                } else if (drawable2 != null && drawable2.getBounds().height() > layout.getHeight()) {
                    iHeight = (drawable2.getBounds().height() - layout.getHeight()) / 2;
                }
            } else if (drawable.getBounds().height() > layout.getHeight() || drawable2.getBounds().height() > layout.getHeight()) {
                iHeight = (Math.max(drawable.getBounds().height(), drawable2.getBounds().height()) - layout.getHeight()) / 2;
            }
            D(rect);
            rect.top += iHeight;
            rect.bottom += iHeight;
        }
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int C(int i) {
        if (getCompoundDrawables()[i] != null) {
            return getDrawablePaddings()[i];
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D(Rect rect) {
        Layout layout = getLayout();
        int lineCount = layout.getLineCount();
        float width = getWidth();
        float height = getHeight();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            float lineLeft = layout.getLineLeft(i);
            if (lineLeft < width) {
                width = lineLeft;
            }
            float lineRight = layout.getLineRight(i);
            if (lineRight > f) {
                f = lineRight;
            }
            float lineTop = layout.getLineTop(i);
            if (lineTop < height) {
                height = lineTop;
            }
            float lineBottom = layout.getLineBottom(i);
            if (lineBottom > f2) {
                f2 = lineBottom;
            }
        }
        rect.left = ((int) width) + getCompoundPaddingLeft();
        rect.right = ((int) f) + getCompoundPaddingLeft();
        rect.top = ((int) height) + getCompoundPaddingTop();
        rect.bottom = ((int) f2) + getCompoundPaddingTop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E() {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[1];
        Drawable drawable3 = compoundDrawables[2];
        Drawable drawable4 = compoundDrawables[3];
        Drawable drawable5 = compoundDrawablesRelative[0];
        Drawable drawable6 = compoundDrawablesRelative[2];
        if (this.f496t) {
            if (drawable5 != null) {
                drawable3 = drawable5;
            }
            if (drawable6 != null) {
                drawable = drawable6;
            }
            setCompoundDrawablesRelative(drawable3, drawable2, drawable, drawable4);
            return;
        }
        if (drawable5 != null) {
            drawable = drawable5;
        }
        if (drawable6 != null) {
            drawable3 = drawable6;
        }
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean F(Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1 && action != 0) {
            return false;
        }
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        int totalPaddingLeft = x2 - getTotalPaddingLeft();
        int totalPaddingTop = y2 - getTotalPaddingTop();
        int scrollX = totalPaddingLeft + getScrollX();
        int scrollY = totalPaddingTop + getScrollY();
        Layout layout = getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        return ((ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class)).length != 0;
    }

    public final void G(Drawable drawable, int i, int i2) {
        if (drawable != null) {
            if (i == 0) {
                i = drawable.getIntrinsicWidth();
            }
            if (i2 == 0) {
                i2 = drawable.getIntrinsicHeight();
            }
            drawable.setBounds(0, 0, i, i2);
        }
    }

    public final void H(Drawable drawable, boolean z2) {
        int[] iArr;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        int[] state = drawable.getState();
        int i = 0;
        if (state != null) {
            HashSet hashSet = new HashSet();
            for (int i2 : state) {
                hashSet.add(Integer.valueOf(i2));
            }
            if (z2) {
                hashSet.add(Integer.valueOf(android.R.attr.state_pressed));
            } else {
                hashSet.remove(Integer.valueOf(android.R.attr.state_pressed));
            }
            iArr = new int[hashSet.size()];
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                iArr[i] = ((Integer) it.next()).intValue();
                i++;
            }
        } else {
            iArr = z2 ? new int[]{android.R.attr.state_pressed} : new int[0];
        }
        drawable.setState(iArr);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void I(boolean z2, MotionEvent motionEvent) {
        boolean z3;
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[1];
        Drawable drawable2 = compoundDrawables[3];
        Drawable drawable3 = compoundDrawables[0];
        Drawable drawable4 = compoundDrawables[2];
        if (drawable3 != null) {
            int paddingLeft = getPaddingLeft();
            int iWidth = drawable3.getBounds().width() + paddingLeft;
            int height = (((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) / 2) + getCompoundPaddingTop();
            int iHeight = height - (drawable3.getBounds().height() / 2);
            int iHeight2 = height + (drawable3.getBounds().height() / 2);
            if (motionEvent.getX() < paddingLeft || motionEvent.getX() > iWidth || motionEvent.getY() < iHeight || motionEvent.getY() > iHeight2) {
                z3 = false;
            } else {
                if (compoundDrawablesRelative[0] == drawable3) {
                    if (this.M != null || this.O != null) {
                        H(drawable3, z2);
                    }
                } else if (this.N != null || this.O != null) {
                    H(drawable3, z2);
                }
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (drawable != null) {
            int width = (((getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight()) / 2) + getCompoundPaddingLeft();
            int iWidth2 = width - (drawable.getBounds().width() / 2);
            int iWidth3 = width + (drawable.getBounds().width() / 2);
            int paddingTop = getPaddingTop();
            int iHeight3 = drawable.getBounds().height() + paddingTop;
            if (motionEvent.getX() >= iWidth2 && motionEvent.getX() <= iWidth3 && motionEvent.getY() >= paddingTop && motionEvent.getY() <= iHeight3) {
                if (this.P != null) {
                    H(drawable, z2);
                }
                z3 = true;
            }
        }
        if (drawable4 != null) {
            int width2 = getWidth() - getPaddingRight();
            int iWidth4 = width2 - drawable4.getBounds().width();
            int height2 = (((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) / 2) + getCompoundPaddingTop();
            int iHeight4 = height2 - (drawable4.getBounds().height() / 2);
            int iHeight5 = height2 + (drawable4.getBounds().height() / 2);
            if (motionEvent.getX() >= iWidth4 && motionEvent.getX() <= width2 && motionEvent.getY() >= iHeight4 && motionEvent.getY() <= iHeight5) {
                if (compoundDrawablesRelative[2] == drawable4) {
                    if (this.N != null || this.Q != null) {
                        H(drawable4, z2);
                    }
                } else if (this.M != null || this.Q != null) {
                    H(drawable4, z2);
                }
                z3 = true;
            }
        }
        if (drawable2 != null) {
            int height3 = getHeight() - getPaddingBottom();
            int iHeight6 = height3 - drawable2.getBounds().height();
            int width3 = (((getWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight()) / 2) + getCompoundPaddingLeft();
            int iWidth5 = width3 - (drawable2.getBounds().width() / 2);
            int iWidth6 = width3 + (drawable2.getBounds().width() / 2);
            if (motionEvent.getX() >= iWidth5 && motionEvent.getX() <= iWidth6 && motionEvent.getY() >= iHeight6 && motionEvent.getY() <= height3) {
                if (this.R != null) {
                    H(drawable2, z2);
                }
                z3 = true;
            }
        }
        if (!z2) {
            H(drawable3, false);
            H(drawable, false);
            H(drawable4, false);
            H(drawable2, false);
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int compoundPaddingTop = getCompoundPaddingTop();
        int width4 = getWidth() - getCompoundPaddingRight();
        int height4 = getHeight() - getCompoundPaddingBottom();
        if (z3 || this.J == null) {
            return;
        }
        ClickScope clickScope = this.A;
        if (clickScope == ClickScope.allScope || (clickScope == ClickScope.textScope && motionEvent.getX() >= compoundPaddingLeft && motionEvent.getX() <= width4 && motionEvent.getY() >= compoundPaddingTop && motionEvent.getY() <= height4)) {
            setPressed(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void J() {
        this.E = false;
        if (!isSelected()) {
            setText(this.f498v);
            setHint(this.f500x);
            return;
        }
        if (!TextUtils.isEmpty(this.f497u)) {
            setText(this.f497u);
        }
        if (TextUtils.isEmpty(this.f499w)) {
            return;
        }
        setHint(this.f499w);
    }

    public final void K(Drawable drawable, boolean z2) {
        int[] iArr;
        if (drawable != null) {
            int[] state = drawable.getState();
            int i = 0;
            if (state != null) {
                HashSet hashSet = new HashSet();
                for (int i2 : state) {
                    hashSet.add(Integer.valueOf(i2));
                }
                if (z2) {
                    hashSet.add(Integer.valueOf(android.R.attr.state_selected));
                } else {
                    hashSet.remove(Integer.valueOf(android.R.attr.state_selected));
                }
                iArr = new int[hashSet.size()];
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    iArr[i] = ((Integer) it.next()).intValue();
                    i++;
                }
            } else {
                iArr = z2 ? new int[]{android.R.attr.state_selected} : new int[0];
            }
            drawable.setState(iArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[1];
        Drawable drawable2 = compoundDrawables[3];
        Drawable drawable3 = compoundDrawables[0];
        Drawable drawable4 = compoundDrawables[2];
        H(drawable3, false);
        H(drawable, false);
        H(drawable4, false);
        H(drawable2, false);
        setDrawableLeftSelected(this.F);
        setDrawableTopSelected(this.G);
        setDrawableRightSelected(this.H);
        setDrawableBottomSelected(this.I);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCompoundPaddingBottom() {
        return super/*android.widget.TextView*/.getCompoundPaddingBottom() + C(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCompoundPaddingLeft() {
        return super/*android.widget.TextView*/.getCompoundPaddingLeft() + C(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCompoundPaddingRight() {
        return super/*android.widget.TextView*/.getCompoundPaddingRight() + C(2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getCompoundPaddingTop() {
        return super/*android.widget.TextView*/.getCompoundPaddingTop() + C(1);
    }

    public int getDrawableBottomHeight() {
        return this.h;
    }

    public int getDrawableBottomPadding() {
        return this.f492p;
    }

    public int getDrawableBottomWidth() {
        return this.g;
    }

    public int getDrawableEndHeight() {
        return this.f;
    }

    public int getDrawableEndPadding() {
        return this.f491o;
    }

    public int getDrawableEndWidth() {
        return this.e;
    }

    public int getDrawableLeftHeight() {
        return this.j;
    }

    public int getDrawableLeftPadding() {
        return this.f493q;
    }

    public int getDrawableLeftWidth() {
        return this.i;
    }

    public int getDrawableRightHeight() {
        return this.f488l;
    }

    public int getDrawableRightPadding() {
        return this.f494r;
    }

    public int getDrawableRightWidth() {
        return this.k;
    }

    public int getDrawableStartHeight() {
        return this.b;
    }

    public int getDrawableStartPadding() {
        return this.f489m;
    }

    public int getDrawableStartWidth() {
        return this.a;
    }

    public int getDrawableTopHeight() {
        return this.d;
    }

    public int getDrawableTopPadding() {
        return this.f490n;
    }

    public int getDrawableTopWidth() {
        return this.c;
    }

    public Drawable getTextBackground() {
        return this.f501y;
    }

    public TextBackgroundScope getTextBackgroundScope() {
        return this.f502z;
    }

    public boolean isDrawableBottomSelected() {
        return this.I;
    }

    public boolean isDrawableEndSelected() {
        return this.f496t ? this.F : this.H;
    }

    public boolean isDrawableLeftSelected() {
        return this.F;
    }

    public boolean isDrawableRightSelected() {
        return this.H;
    }

    public boolean isDrawableStartSelected() {
        return this.f496t ? this.H : this.F;
    }

    public boolean isDrawableTopSelected() {
        return this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDraw(Canvas canvas) {
        if (this.f501y != null) {
            this.f501y.setBounds(getTextBound());
            this.f501y.draw(canvas);
        }
        super/*android.view.View*/.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCompoundDrawablePadding(int i) {
        if (!this.f495s) {
            super/*android.widget.TextView*/.setCompoundDrawablePadding(i);
            return;
        }
        this.f489m = i;
        this.f490n = i;
        this.f491o = i;
        this.f492p = i;
        this.f493q = i;
        this.f494r = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    public void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        G(drawable2, this.c, this.d);
        G(drawable4, this.g, this.h);
        if (this.f496t) {
            int i = this.e;
            if (i == 0) {
                i = this.i;
            }
            int i2 = this.f;
            if (i2 == 0) {
                i2 = this.j;
            }
            G(drawable, i, i2);
            int i3 = this.a;
            if (i3 == 0) {
                i3 = this.k;
            }
            int i4 = this.b;
            if (i4 == 0) {
                i4 = this.k;
            }
            G(drawable3, i3, i4);
        } else {
            int i5 = this.a;
            if (i5 == 0) {
                i5 = this.i;
            }
            int i6 = this.b;
            if (i6 == 0) {
                i6 = this.j;
            }
            G(drawable, i5, i6);
            int i7 = this.e;
            if (i7 == 0) {
                i7 = this.k;
            }
            int i8 = this.f;
            if (i8 == 0) {
                i8 = this.f488l;
            }
            G(drawable3, i7, i8);
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    public void setCompoundDrawablesRelative(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        G(drawable2, this.c, this.d);
        G(drawable4, this.g, this.h);
        if (this.f496t) {
            int i = this.a;
            if (i == 0) {
                i = this.k;
            }
            int i2 = this.b;
            if (i2 == 0) {
                i2 = this.f488l;
            }
            G(drawable, i, i2);
            int i3 = this.e;
            if (i3 == 0) {
                i3 = this.i;
            }
            int i4 = this.f;
            if (i4 == 0) {
                i4 = this.j;
            }
            G(drawable3, i3, i4);
        } else {
            int i5 = this.a;
            if (i5 == 0) {
                i5 = this.i;
            }
            int i6 = this.b;
            if (i6 == 0) {
                i6 = this.j;
            }
            G(drawable, i5, i6);
            int i7 = this.e;
            if (i7 == 0) {
                i7 = this.k;
            }
            int i8 = this.f;
            if (i8 == 0) {
                i8 = this.f488l;
            }
            G(drawable3, i7, i8);
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public void setDefaultHint(CharSequence charSequence) {
        this.f500x = charSequence;
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableBottom(Drawable drawable) {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable2 = compoundDrawables[0];
        Drawable drawable3 = compoundDrawables[1];
        Drawable drawable4 = compoundDrawables[2];
        Drawable drawable5 = compoundDrawablesRelative[0];
        Drawable drawable6 = compoundDrawablesRelative[2];
        if (this.f496t) {
            if (drawable5 != null) {
                drawable4 = drawable5;
            }
            if (drawable6 != null) {
                drawable2 = drawable6;
            }
            setCompoundDrawablesRelative(drawable4, drawable3, drawable2, drawable);
            return;
        }
        if (drawable5 != null) {
            drawable2 = drawable5;
        }
        if (drawable6 != null) {
            drawable4 = drawable6;
        }
        setCompoundDrawablesRelative(drawable2, drawable3, drawable4, drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableBottomPadding(int i) {
        this.f492p = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableBottomSelected(boolean z2) {
        K(getCompoundDrawables()[3], z2);
        this.I = z2;
    }

    public void setDrawableBottomWidthHeight(int i, int i2) {
        this.g = i;
        this.h = i2;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableEnd(Drawable drawable) {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable2 = compoundDrawables[0];
        Drawable drawable3 = compoundDrawables[1];
        Drawable drawable4 = compoundDrawables[2];
        Drawable drawable5 = compoundDrawables[3];
        Drawable drawable6 = compoundDrawablesRelative[0];
        if (this.f496t) {
            if (drawable6 != null) {
                drawable4 = drawable6;
            }
            setCompoundDrawablesRelative(drawable4, drawable3, drawable, drawable5);
        } else {
            if (drawable6 != null) {
                drawable2 = drawable6;
            }
            setCompoundDrawablesRelative(drawable2, drawable3, drawable, drawable5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableEndPadding(int i) {
        this.f491o = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    public void setDrawableEndSelected(boolean z2) {
        if (this.f496t) {
            setDrawableLeftSelected(z2);
        } else {
            setDrawableRightSelected(z2);
        }
    }

    public void setDrawableEndWidthHeight(int i, int i2) {
        this.e = i;
        this.f = i2;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableLeft(Drawable drawable) {
        Drawable[] compoundDrawables = getCompoundDrawables();
        setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableLeftPadding(int i) {
        this.f493q = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableLeftSelected(boolean z2) {
        K(getCompoundDrawables()[0], z2);
        this.F = z2;
    }

    public void setDrawableLeftWidthHeight(int i, int i2) {
        this.i = i;
        this.j = i2;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableRight(Drawable drawable) {
        Drawable[] compoundDrawables = getCompoundDrawables();
        setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableRightPadding(int i) {
        this.f494r = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableRightSelected(boolean z2) {
        K(getCompoundDrawables()[2], z2);
        this.H = z2;
    }

    public void setDrawableRightWidthHeight(int i, int i2) {
        this.k = i;
        this.f488l = i2;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableStart(Drawable drawable) {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable2 = compoundDrawables[0];
        Drawable drawable3 = compoundDrawables[1];
        Drawable drawable4 = compoundDrawables[2];
        Drawable drawable5 = compoundDrawables[3];
        Drawable drawable6 = compoundDrawablesRelative[2];
        if (this.f496t) {
            if (drawable6 != null) {
                drawable2 = drawable6;
            }
            setCompoundDrawablesRelative(drawable, drawable3, drawable2, drawable5);
        } else {
            if (drawable6 != null) {
                drawable4 = drawable6;
            }
            setCompoundDrawablesRelative(drawable, drawable3, drawable4, drawable5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableStartPadding(int i) {
        this.f489m = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    public void setDrawableStartSelected(boolean z2) {
        if (this.f496t) {
            setDrawableRightSelected(z2);
        } else {
            setDrawableLeftSelected(z2);
        }
    }

    public void setDrawableStartWidthHeight(int i, int i2) {
        this.a = i;
        this.b = i2;
        E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableTop(Drawable drawable) {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable2 = compoundDrawables[0];
        Drawable drawable3 = compoundDrawables[2];
        Drawable drawable4 = compoundDrawables[3];
        Drawable drawable5 = compoundDrawablesRelative[0];
        Drawable drawable6 = compoundDrawablesRelative[2];
        if (this.f496t) {
            if (drawable5 != null) {
                drawable3 = drawable5;
            }
            if (drawable6 != null) {
                drawable2 = drawable6;
            }
            setCompoundDrawablesRelative(drawable3, drawable, drawable2, drawable4);
            return;
        }
        if (drawable5 != null) {
            drawable2 = drawable5;
        }
        if (drawable6 != null) {
            drawable3 = drawable6;
        }
        setCompoundDrawablesRelative(drawable2, drawable, drawable3, drawable4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableTopPadding(int i) {
        this.f490n = i;
        super/*android.widget.TextView*/.setCompoundDrawablePadding(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableTopSelected(boolean z2) {
        K(getCompoundDrawables()[1], z2);
        this.G = z2;
    }

    public void setDrawableTopWidthHeight(int i, int i2) {
        this.c = i;
        this.d = i2;
        E();
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        setOnClickListener(onClickListener, ClickScope.allScope);
    }

    public void setOnDoubleClickListener(@Nullable View.OnClickListener onClickListener) {
        setOnDoubleClickListener(onClickListener, ClickScope.allScope);
    }

    public void setOnDrawableBottomClickListener(View.OnClickListener onClickListener) {
        this.R = onClickListener;
    }

    public void setOnDrawableBottomDoubleClickListener(View.OnClickListener onClickListener) {
        this.g0 = onClickListener;
    }

    public void setOnDrawableBottomLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f486a0 = onLongClickListener;
    }

    public void setOnDrawableEndClickListener(View.OnClickListener onClickListener) {
        this.N = onClickListener;
    }

    public void setOnDrawableEndDoubleClickListener(View.OnClickListener onClickListener) {
        this.c0 = onClickListener;
    }

    public void setOnDrawableEndLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.T = onLongClickListener;
    }

    public void setOnDrawableLeftClickListener(View.OnClickListener onClickListener) {
        this.O = onClickListener;
    }

    public void setOnDrawableLeftDoubleClickListener(View.OnClickListener onClickListener) {
        this.d0 = onClickListener;
    }

    public void setOnDrawableLeftLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.U = onLongClickListener;
    }

    public void setOnDrawableRightClickListener(View.OnClickListener onClickListener) {
        this.Q = onClickListener;
    }

    public void setOnDrawableRightDoubleClickListener(View.OnClickListener onClickListener) {
        this.f0 = onClickListener;
    }

    public void setOnDrawableRightLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.W = onLongClickListener;
    }

    public void setOnDrawableStartClickListener(View.OnClickListener onClickListener) {
        this.M = onClickListener;
    }

    public void setOnDrawableStartDoubleClickListener(View.OnClickListener onClickListener) {
        this.f487b0 = onClickListener;
    }

    public void setOnDrawableStartLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.S = onLongClickListener;
    }

    public void setOnDrawableTopClickListener(View.OnClickListener onClickListener) {
        this.P = onClickListener;
    }

    public void setOnDrawableTopDoubleClickListener(View.OnClickListener onClickListener) {
        this.e0 = onClickListener;
    }

    public void setOnDrawableTopLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.V = onLongClickListener;
    }

    public void setOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        setOnLongClickListener(onLongClickListener, ClickScope.allScope);
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.h0 = onTouchListener;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPressed(boolean z2) {
        super/*android.view.View*/.setPressed(z2);
        setDrawableLeftSelected(this.F);
        setDrawableTopSelected(this.G);
        setDrawableRightSelected(this.H);
        setDrawableBottomSelected(this.I);
        H(this.f501y, z2);
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[1];
        Drawable drawable2 = compoundDrawables[3];
        Drawable drawable3 = compoundDrawables[0];
        Drawable drawable4 = compoundDrawables[2];
        if (this.f496t) {
            if (this.O == null && this.d0 == null && this.U == null && this.N == null && this.c0 == null && this.T == null) {
                H(drawable3, z2);
            }
            if (this.Q == null && this.f0 == null && this.W == null && this.M == null && this.f487b0 == null && this.S == null) {
                H(drawable4, z2);
            }
        } else {
            if (this.O == null && this.d0 == null && this.U == null && this.M == null && this.f487b0 == null && this.S == null) {
                H(drawable3, z2);
            }
            if (this.Q == null && this.f0 == null && this.W == null && this.N == null && this.c0 == null && this.T == null) {
                H(drawable4, z2);
            }
        }
        if (this.e0 == null && this.P == null && this.V == null) {
            H(drawable, z2);
        }
        if (this.g0 == null && this.R == null && this.f486a0 == null) {
            H(drawable2, z2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelected(boolean z2) {
        super/*android.view.View*/.setSelected(z2);
        setDrawableLeftSelected(z2);
        setDrawableTopSelected(z2);
        setDrawableRightSelected(z2);
        setDrawableBottomSelected(z2);
        J();
        K(this.f501y, z2);
    }

    public void setSelectedHint(CharSequence charSequence) {
        this.f499w = charSequence;
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedIgnoreDrawable(boolean z2) {
        super/*android.view.View*/.setSelected(z2);
        setDrawableLeftSelected(this.F);
        setDrawableTopSelected(this.G);
        setDrawableRightSelected(this.H);
        setDrawableBottomSelected(this.I);
        J();
        K(this.f501y, z2);
    }

    public void setSelectedText(CharSequence charSequence) {
        this.f497u = charSequence;
        J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        boolean z2 = this.E;
        if (z2) {
            this.f498v = charSequence;
        }
        if (!z2 || !isSelected()) {
            super/*android.widget.TextView*/.setText(charSequence, bufferType);
        }
        this.E = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextBackground(Drawable drawable) {
        this.f501y = drawable;
        Rect rect = new Rect();
        rect.left = getCompoundPaddingLeft();
        rect.top = getCompoundPaddingTop();
        rect.right = getWidth() - getCompoundPaddingRight();
        rect.bottom = getHeight() - getCompoundPaddingBottom();
        invalidate(rect);
    }

    public void setTextBackgroundColor(@ColorInt int i) {
        setTextBackground(new ColorDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextBackgroundResource(@DrawableRes int i) {
        setTextBackground(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTextBackgroundScope(TextBackgroundScope textBackgroundScope) {
        this.f502z = textBackgroundScope;
        Rect rect = new Rect();
        rect.left = getCompoundPaddingLeft();
        rect.top = getCompoundPaddingTop();
        rect.right = getWidth() - getCompoundPaddingRight();
        rect.bottom = getHeight() - getCompoundPaddingBottom();
        invalidate(rect);
    }

    public PerfectTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnClickListener(@Nullable View.OnClickListener onClickListener, ClickScope clickScope) {
        this.J = onClickListener;
        this.A = clickScope;
    }

    public void setOnDoubleClickListener(@Nullable View.OnClickListener onClickListener, ClickScope clickScope) {
        this.L = onClickListener;
        this.C = clickScope;
    }

    public void setOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener, ClickScope clickScope) {
        this.K = onLongClickListener;
        this.B = clickScope;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PerfectTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        ClickScope clickScope = ClickScope.allScope;
        this.A = clickScope;
        this.B = clickScope;
        this.C = clickScope;
        this.D = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.flyjingfish.perfecttextviewlib.PerfectTextView.2
            /* JADX WARN: Code duplicated, block: B:62:0x0166  */
            public final boolean a(MotionEvent motionEvent, ClickType clickType) {
                boolean z2;
                boolean z3;
                Drawable[] compoundDrawablesRelative = PerfectTextView.this.getCompoundDrawablesRelative();
                Drawable[] compoundDrawables = PerfectTextView.this.getCompoundDrawables();
                Drawable drawable = compoundDrawables[1];
                Drawable drawable2 = compoundDrawables[3];
                boolean z4 = false;
                Drawable drawable3 = compoundDrawables[0];
                Drawable drawable4 = compoundDrawables[2];
                if (drawable3 != null) {
                    int paddingLeft = PerfectTextView.this.getPaddingLeft();
                    int iWidth = drawable3.getBounds().width() + paddingLeft;
                    int height = (((PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingTop()) - PerfectTextView.this.getCompoundPaddingBottom()) / 2) + PerfectTextView.this.getCompoundPaddingTop();
                    int iHeight = height - (drawable3.getBounds().height() / 2);
                    int iHeight2 = height + (drawable3.getBounds().height() / 2);
                    if (motionEvent.getX() < paddingLeft || motionEvent.getX() > iWidth || motionEvent.getY() < iHeight || motionEvent.getY() > iHeight2) {
                        z2 = false;
                        z3 = false;
                    } else {
                        ClickType clickType2 = ClickType.Click;
                        if (clickType == clickType2) {
                            if (PerfectTextView.this.O != null) {
                                PerfectTextView.this.O.onClick(PerfectTextView.this);
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (compoundDrawablesRelative[0] == drawable3) {
                                if (PerfectTextView.this.M != null) {
                                    PerfectTextView.this.M.onClick(PerfectTextView.this);
                                    z3 = true;
                                }
                            } else if (PerfectTextView.this.N != null) {
                                PerfectTextView.this.N.onClick(PerfectTextView.this);
                                z3 = true;
                            }
                        } else {
                            if (clickType == ClickType.LongClick) {
                                if (PerfectTextView.this.U != null && !PerfectTextView.this.U.onLongClick(PerfectTextView.this)) {
                                    a(motionEvent, clickType2);
                                }
                                if (compoundDrawablesRelative[0] == drawable3) {
                                    if (PerfectTextView.this.S != null && !PerfectTextView.this.S.onLongClick(PerfectTextView.this)) {
                                        a(motionEvent, clickType2);
                                    }
                                } else if (PerfectTextView.this.T != null && !PerfectTextView.this.T.onLongClick(PerfectTextView.this)) {
                                    a(motionEvent, clickType2);
                                }
                            } else if (clickType == ClickType.DoubleClick) {
                                if (PerfectTextView.this.d0 != null) {
                                    PerfectTextView.this.d0.onClick(PerfectTextView.this);
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (compoundDrawablesRelative[0] == drawable3) {
                                    if (PerfectTextView.this.f487b0 != null) {
                                        PerfectTextView.this.f487b0.onClick(PerfectTextView.this);
                                        z3 = true;
                                    }
                                } else if (PerfectTextView.this.c0 != null) {
                                    PerfectTextView.this.c0.onClick(PerfectTextView.this);
                                    z3 = true;
                                }
                            }
                            z3 = false;
                        }
                        z2 = true;
                    }
                } else {
                    z2 = false;
                    z3 = false;
                }
                if (drawable != null) {
                    int width = (((PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingLeft()) - PerfectTextView.this.getCompoundPaddingRight()) / 2) + PerfectTextView.this.getCompoundPaddingLeft();
                    int iWidth2 = width - (drawable.getBounds().width() / 2);
                    int iWidth3 = width + (drawable.getBounds().width() / 2);
                    int paddingTop = PerfectTextView.this.getPaddingTop();
                    int iHeight3 = drawable.getBounds().height() + paddingTop;
                    if (motionEvent.getX() >= iWidth2 && motionEvent.getX() <= iWidth3 && motionEvent.getY() >= paddingTop && motionEvent.getY() <= iHeight3) {
                        ClickType clickType3 = ClickType.Click;
                        if (clickType != clickType3 || PerfectTextView.this.P == null) {
                            if (clickType != ClickType.LongClick || PerfectTextView.this.V == null) {
                                if (clickType == ClickType.DoubleClick && PerfectTextView.this.e0 != null) {
                                    PerfectTextView.this.e0.onClick(PerfectTextView.this);
                                }
                            } else if (!PerfectTextView.this.V.onLongClick(PerfectTextView.this)) {
                                a(motionEvent, clickType3);
                            }
                            z2 = true;
                        } else {
                            PerfectTextView.this.P.onClick(PerfectTextView.this);
                        }
                        z3 = true;
                        z2 = true;
                    }
                }
                if (drawable4 != null) {
                    int width2 = PerfectTextView.this.getWidth() - PerfectTextView.this.getPaddingRight();
                    int iWidth4 = width2 - drawable4.getBounds().width();
                    int height2 = (((PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingTop()) - PerfectTextView.this.getCompoundPaddingBottom()) / 2) + PerfectTextView.this.getCompoundPaddingTop();
                    int iHeight4 = height2 - (drawable4.getBounds().height() / 2);
                    int iHeight5 = height2 + (drawable4.getBounds().height() / 2);
                    if (motionEvent.getX() >= iWidth4 && motionEvent.getX() <= width2 && motionEvent.getY() >= iHeight4 && motionEvent.getY() <= iHeight5) {
                        ClickType clickType4 = ClickType.Click;
                        if (clickType == clickType4) {
                            if (PerfectTextView.this.Q != null) {
                                PerfectTextView.this.Q.onClick(PerfectTextView.this);
                                z3 = true;
                            }
                            if (compoundDrawablesRelative[2] == drawable4) {
                                if (PerfectTextView.this.N != null) {
                                    PerfectTextView.this.N.onClick(PerfectTextView.this);
                                    z3 = true;
                                }
                            } else if (PerfectTextView.this.M != null) {
                                PerfectTextView.this.M.onClick(PerfectTextView.this);
                                z3 = true;
                            }
                        } else if (clickType == ClickType.LongClick) {
                            if (PerfectTextView.this.W != null && !PerfectTextView.this.W.onLongClick(PerfectTextView.this)) {
                                a(motionEvent, clickType4);
                            }
                            if (compoundDrawablesRelative[2] == drawable4) {
                                if (PerfectTextView.this.T != null && !PerfectTextView.this.T.onLongClick(PerfectTextView.this)) {
                                    a(motionEvent, clickType4);
                                }
                            } else if (PerfectTextView.this.S != null && !PerfectTextView.this.S.onLongClick(PerfectTextView.this)) {
                                a(motionEvent, clickType4);
                            }
                        } else if (clickType == ClickType.DoubleClick) {
                            if (PerfectTextView.this.f0 != null) {
                                PerfectTextView.this.f0.onClick(PerfectTextView.this);
                                z3 = true;
                            }
                            if (compoundDrawablesRelative[2] == drawable4) {
                                if (PerfectTextView.this.c0 != null) {
                                    PerfectTextView.this.c0.onClick(PerfectTextView.this);
                                    z3 = true;
                                }
                            } else if (PerfectTextView.this.f487b0 != null) {
                                PerfectTextView.this.f487b0.onClick(PerfectTextView.this);
                                z3 = true;
                            }
                        }
                        z2 = true;
                    }
                }
                if (drawable2 != null) {
                    int height3 = PerfectTextView.this.getHeight() - PerfectTextView.this.getPaddingBottom();
                    int iHeight6 = height3 - drawable2.getBounds().height();
                    int width3 = (((PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingLeft()) - PerfectTextView.this.getCompoundPaddingRight()) / 2) + PerfectTextView.this.getCompoundPaddingLeft();
                    int iWidth5 = width3 - (drawable2.getBounds().width() / 2);
                    int iWidth6 = width3 + (drawable2.getBounds().width() / 2);
                    if (motionEvent.getX() >= iWidth5 && motionEvent.getX() <= iWidth6 && motionEvent.getY() >= iHeight6 && motionEvent.getY() <= height3) {
                        ClickType clickType5 = ClickType.Click;
                        if (clickType != clickType5 || PerfectTextView.this.R == null) {
                            if (clickType != ClickType.LongClick || PerfectTextView.this.f486a0 == null) {
                                if (clickType == ClickType.DoubleClick && PerfectTextView.this.g0 != null) {
                                    PerfectTextView.this.g0.onClick(PerfectTextView.this);
                                }
                            } else if (!PerfectTextView.this.f486a0.onLongClick(PerfectTextView.this)) {
                                a(motionEvent, clickType5);
                            }
                            z2 = true;
                        } else {
                            PerfectTextView.this.R.onClick(PerfectTextView.this);
                        }
                        z3 = true;
                        z2 = true;
                    }
                }
                if (!z2) {
                    int compoundPaddingLeft = PerfectTextView.this.getCompoundPaddingLeft();
                    int compoundPaddingTop = PerfectTextView.this.getCompoundPaddingTop();
                    int width4 = PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingRight();
                    int height4 = PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingBottom();
                    if (motionEvent.getX() >= compoundPaddingLeft && motionEvent.getX() <= width4 && motionEvent.getY() >= compoundPaddingTop && motionEvent.getY() <= height4) {
                        z4 = true;
                    }
                    ClickType clickType6 = ClickType.Click;
                    if (clickType == clickType6 && PerfectTextView.this.J != null && (PerfectTextView.this.A == ClickScope.allScope || (PerfectTextView.this.A == ClickScope.textScope && z4))) {
                        PerfectTextView.this.J.onClick(PerfectTextView.this);
                        z3 = true;
                    }
                    if (clickType == ClickType.LongClick && PerfectTextView.this.K != null && ((PerfectTextView.this.B == ClickScope.allScope || (PerfectTextView.this.B == ClickScope.textScope && z4)) && !PerfectTextView.this.K.onLongClick(PerfectTextView.this))) {
                        a(motionEvent, clickType6);
                    }
                    if (clickType == ClickType.DoubleClick && PerfectTextView.this.L != null && (PerfectTextView.this.C == ClickScope.allScope || (PerfectTextView.this.C == ClickScope.textScope && z4))) {
                        PerfectTextView.this.L.onClick(PerfectTextView.this);
                        return true;
                    }
                }
                return z3;
            }

            /* JADX WARN: Code duplicated, block: B:100:0x0209  */
            /* JADX WARN: Code duplicated, block: B:22:0x0099  */
            /* JADX WARN: Code duplicated, block: B:56:0x00f1  */
            public final boolean b(MotionEvent motionEvent, ClickType clickType) {
                boolean z2;
                boolean z3;
                Drawable[] compoundDrawablesRelative = PerfectTextView.this.getCompoundDrawablesRelative();
                Drawable[] compoundDrawables = PerfectTextView.this.getCompoundDrawables();
                Drawable drawable = compoundDrawables[1];
                Drawable drawable2 = compoundDrawables[3];
                boolean z4 = false;
                Drawable drawable3 = compoundDrawables[0];
                Drawable drawable4 = compoundDrawables[2];
                if (drawable3 != null) {
                    int paddingLeft = PerfectTextView.this.getPaddingLeft();
                    int iWidth = drawable3.getBounds().width() + paddingLeft;
                    int height = (((PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingTop()) - PerfectTextView.this.getCompoundPaddingBottom()) / 2) + PerfectTextView.this.getCompoundPaddingTop();
                    int iHeight = height - (drawable3.getBounds().height() / 2);
                    int iHeight2 = height + (drawable3.getBounds().height() / 2);
                    if (motionEvent.getX() < paddingLeft || motionEvent.getX() > iWidth || motionEvent.getY() < iHeight || motionEvent.getY() > iHeight2) {
                        z2 = false;
                        z3 = false;
                    } else {
                        if (clickType == ClickType.Click) {
                            z3 = PerfectTextView.this.O != null;
                            if (compoundDrawablesRelative[0] != drawable3 ? PerfectTextView.this.N != null : PerfectTextView.this.M != null) {
                                z3 = true;
                            }
                        } else if (clickType == ClickType.LongClick) {
                            z3 = PerfectTextView.this.U != null;
                            if (compoundDrawablesRelative[0] != drawable3 ? PerfectTextView.this.T != null : PerfectTextView.this.S != null) {
                                z3 = true;
                            }
                        } else if (clickType == ClickType.DoubleClick) {
                            z3 = PerfectTextView.this.d0 != null;
                            if (compoundDrawablesRelative[0] != drawable3 ? PerfectTextView.this.c0 != null : PerfectTextView.this.f487b0 != null) {
                                z3 = true;
                            }
                        } else {
                            z3 = false;
                        }
                        z2 = true;
                    }
                } else {
                    z2 = false;
                    z3 = false;
                }
                if (drawable != null) {
                    int width = (((PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingLeft()) - PerfectTextView.this.getCompoundPaddingRight()) / 2) + PerfectTextView.this.getCompoundPaddingLeft();
                    int iWidth2 = width - (drawable.getBounds().width() / 2);
                    int iWidth3 = width + (drawable.getBounds().width() / 2);
                    int paddingTop = PerfectTextView.this.getPaddingTop();
                    int iHeight3 = drawable.getBounds().height() + paddingTop;
                    if (motionEvent.getX() >= iWidth2 && motionEvent.getX() <= iWidth3 && motionEvent.getY() >= paddingTop && motionEvent.getY() <= iHeight3) {
                        if ((clickType == ClickType.Click && PerfectTextView.this.P != null) || ((clickType == ClickType.LongClick && PerfectTextView.this.V != null) || (clickType == ClickType.DoubleClick && PerfectTextView.this.e0 != null))) {
                            z3 = true;
                        }
                        z2 = true;
                    }
                }
                if (drawable4 != null) {
                    int width2 = PerfectTextView.this.getWidth() - PerfectTextView.this.getPaddingRight();
                    int iWidth4 = width2 - drawable4.getBounds().width();
                    int height2 = (((PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingTop()) - PerfectTextView.this.getCompoundPaddingBottom()) / 2) + PerfectTextView.this.getCompoundPaddingTop();
                    int iHeight4 = height2 - (drawable4.getBounds().height() / 2);
                    int iHeight5 = height2 + (drawable4.getBounds().height() / 2);
                    if (motionEvent.getX() >= iWidth4 && motionEvent.getX() <= width2 && motionEvent.getY() >= iHeight4 && motionEvent.getY() <= iHeight5) {
                        if (clickType == ClickType.Click) {
                            if (PerfectTextView.this.Q != null) {
                                z3 = true;
                            }
                            if (compoundDrawablesRelative[2] != drawable4 ? PerfectTextView.this.M != null : PerfectTextView.this.N != null) {
                                z3 = true;
                            }
                        } else if (clickType == ClickType.LongClick) {
                            if (PerfectTextView.this.W != null) {
                                z3 = true;
                            }
                            if (compoundDrawablesRelative[2] != drawable4 ? PerfectTextView.this.S != null : PerfectTextView.this.T != null) {
                                z3 = true;
                            }
                        } else if (clickType == ClickType.DoubleClick) {
                            if (PerfectTextView.this.f0 != null) {
                                z3 = true;
                            }
                            if (compoundDrawablesRelative[2] != drawable4 ? PerfectTextView.this.f487b0 != null : PerfectTextView.this.c0 != null) {
                                z3 = true;
                            }
                        }
                        z2 = true;
                    }
                }
                if (drawable2 != null) {
                    int height3 = PerfectTextView.this.getHeight() - PerfectTextView.this.getPaddingBottom();
                    int iHeight6 = height3 - drawable2.getBounds().height();
                    int width3 = (((PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingLeft()) - PerfectTextView.this.getCompoundPaddingRight()) / 2) + PerfectTextView.this.getCompoundPaddingLeft();
                    int iWidth5 = width3 - (drawable2.getBounds().width() / 2);
                    int iWidth6 = width3 + (drawable2.getBounds().width() / 2);
                    if (motionEvent.getX() >= iWidth5 && motionEvent.getX() <= iWidth6 && motionEvent.getY() >= iHeight6 && motionEvent.getY() <= height3) {
                        if ((clickType == ClickType.Click && PerfectTextView.this.R != null) || ((clickType == ClickType.LongClick && PerfectTextView.this.f486a0 != null) || (clickType == ClickType.DoubleClick && PerfectTextView.this.g0 != null))) {
                            z3 = true;
                        }
                        z2 = true;
                    }
                }
                if (!z2) {
                    int compoundPaddingLeft = PerfectTextView.this.getCompoundPaddingLeft();
                    int compoundPaddingTop = PerfectTextView.this.getCompoundPaddingTop();
                    int width4 = PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingRight();
                    int height4 = PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingBottom();
                    if (motionEvent.getX() >= compoundPaddingLeft && motionEvent.getX() <= width4 && motionEvent.getY() >= compoundPaddingTop && motionEvent.getY() <= height4) {
                        z4 = true;
                    }
                    if (clickType == ClickType.Click && PerfectTextView.this.J != null && (PerfectTextView.this.A == ClickScope.allScope || (PerfectTextView.this.A == ClickScope.textScope && z4))) {
                        z3 = true;
                    }
                    if (clickType == ClickType.LongClick && PerfectTextView.this.K != null && (PerfectTextView.this.B == ClickScope.allScope || (PerfectTextView.this.B == ClickScope.textScope && z4))) {
                        z3 = true;
                    }
                    if (clickType == ClickType.DoubleClick && PerfectTextView.this.L != null) {
                        if (PerfectTextView.this.C == ClickScope.allScope) {
                            return true;
                        }
                        if (PerfectTextView.this.C == ClickScope.textScope && z4) {
                            return true;
                        }
                    }
                }
                return z3;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                return a(motionEvent, ClickType.DoubleClick);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                PerfectTextView.this.I(true, motionEvent);
                return b(motionEvent, ClickType.Click);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                a(motionEvent, ClickType.LongClick);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
                super.onShowPress(motionEvent);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return a(motionEvent, ClickType.Click);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                return b(motionEvent, ClickType.Click);
            }
        });
        this.E = true;
        this.f496t = TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1;
        this.f495s = true;
        int compoundDrawablePadding = getCompoundDrawablePadding();
        setCompoundDrawablePadding(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PerfectTextView);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableStart_width, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableStart_height, 0);
        this.f489m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableStart_padding, compoundDrawablePadding);
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableTop_width, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableTop_height, 0);
        this.f490n = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableTop_padding, compoundDrawablePadding);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableEnd_width, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableEnd_height, 0);
        this.f491o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableEnd_padding, compoundDrawablePadding);
        this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableBottom_width, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableBottom_height, 0);
        this.f492p = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableBottom_padding, compoundDrawablePadding);
        this.i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableLeft_width, 0);
        this.j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableLeft_height, 0);
        this.f493q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableLeft_padding, compoundDrawablePadding);
        this.k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableRight_width, 0);
        this.f488l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableRight_height, 0);
        this.f494r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.PerfectTextView_perfect_drawableRight_padding, compoundDrawablePadding);
        this.f497u = typedArrayObtainStyledAttributes.getText(R.styleable.PerfectTextView_perfect_selected_text);
        this.f499w = typedArrayObtainStyledAttributes.getText(R.styleable.PerfectTextView_perfect_selected_hint);
        this.f501y = typedArrayObtainStyledAttributes.getDrawable(R.styleable.PerfectTextView_perfect_text_background);
        this.f502z = TextBackgroundScope.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.PerfectTextView_perfect_text_background_scope, 0)];
        this.f498v = getText();
        this.f500x = getHint();
        typedArrayObtainStyledAttributes.recycle();
        E();
        super/*android.view.View*/.setOnTouchListener(new View.OnTouchListener() { // from class: com.flyjingfish.perfecttextviewlib.PerfectTextView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 1) {
                    PerfectTextView.this.I(false, motionEvent);
                    PerfectTextView.this.setPressed(false);
                }
                if (PerfectTextView.this.h0 != null) {
                    PerfectTextView.this.h0.onTouch(view, motionEvent);
                }
                MovementMethod movementMethod = PerfectTextView.this.getMovementMethod();
                CharSequence text = PerfectTextView.this.getText();
                if ((movementMethod != null || PerfectTextView.this.onCheckIsTextEditor()) && PerfectTextView.this.isEnabled() && (text instanceof Spannable) && PerfectTextView.this.getLayout() != null) {
                    boolean zF = movementMethod != null ? PerfectTextView.this.F((Spannable) text, motionEvent) : false;
                    boolean z2 = motionEvent.getX() >= ((float) PerfectTextView.this.getCompoundPaddingLeft()) && motionEvent.getX() <= ((float) (PerfectTextView.this.getWidth() - PerfectTextView.this.getCompoundPaddingRight())) && motionEvent.getY() >= ((float) PerfectTextView.this.getCompoundPaddingTop()) && motionEvent.getY() <= ((float) (PerfectTextView.this.getHeight() - PerfectTextView.this.getCompoundPaddingBottom()));
                    if (zF && z2) {
                        return false;
                    }
                }
                return PerfectTextView.this.D.onTouchEvent(motionEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDefaultHint(@StringRes int i) {
        setDefaultHint(getContext().getResources().getText(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedHint(@StringRes int i) {
        setSelectedHint(getContext().getResources().getText(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setSelectedText(@StringRes int i) {
        setSelectedText(getContext().getResources().getText(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableLeft(@DrawableRes int i) {
        setDrawableLeft(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableRight(@DrawableRes int i) {
        setDrawableRight(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableBottom(@DrawableRes int i) {
        setDrawableBottom(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableEnd(@DrawableRes int i) {
        setDrawableEnd(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableStart(@DrawableRes int i) {
        setDrawableStart(getResources().getDrawable(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDrawableTop(@DrawableRes int i) {
        setDrawableTop(getResources().getDrawable(i));
    }
}
