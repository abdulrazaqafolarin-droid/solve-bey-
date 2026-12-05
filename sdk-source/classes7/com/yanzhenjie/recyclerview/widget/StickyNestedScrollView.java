package com.yanzhenjie.recyclerview.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class StickyNestedScrollView extends NestedScrollView {
    public static final String FLAG_HASTRANSPARENCY = "-hastransparency";
    public static final String FLAG_NONCONSTANT = "-nonconstant";
    public static final String STICKY_TAG = "sticky";
    public ArrayList<View> a;
    public View b;
    public float c;
    public final Runnable d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public Drawable j;
    public boolean k;
    public List<OnViewStickyListener> l;

    public interface OnViewStickyListener {
        void onSticky(View view);

        void onUnSticky(View view);
    }

    public StickyNestedScrollView(Context context) {
        this(context, null);
    }

    public void addOnViewStickyListener(OnViewStickyListener onViewStickyListener) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        this.l.add(onViewStickyListener);
    }

    public void addView(View view) {
        super.addView(view);
        h(view);
    }

    public void clearOnViewStickyListener() {
        List<OnViewStickyListener> list = this.l;
        if (list != null) {
            list.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void dispatchDraw(Canvas canvas) {
        super/*android.view.View*/.dispatchDraw(canvas);
        if (this.b != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.e, getScrollY() + this.c + (this.g ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.g ? -this.c : 0.0f, getWidth() - this.e, this.b.getHeight() + this.i + 1);
            if (this.j != null) {
                this.j.setBounds(0, this.b.getHeight(), this.b.getWidth(), this.b.getHeight() + this.i);
                this.j.draw(canvas);
            }
            canvas.clipRect(0.0f, this.g ? -this.c : 0.0f, getWidth(), this.b.getHeight());
            if (l(this.b).contains(FLAG_HASTRANSPARENCY)) {
                p(this.b);
                this.b.draw(canvas);
                n(this.b);
            } else {
                this.b.draw(canvas);
            }
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f = true;
        }
        if (this.f) {
            boolean z = this.b != null;
            this.f = z;
            if (z) {
                this.f = motionEvent.getY() <= ((float) this.b.getHeight()) + this.c && motionEvent.getX() >= ((float) j(this.b)) && motionEvent.getX() <= ((float) k(this.b));
            }
        } else if (this.b == null) {
            this.f = false;
        }
        if (this.f) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.c) - m(this.b)) * (-1.0f));
        }
        return super/*android.view.View*/.dispatchTouchEvent(motionEvent);
    }

    public final boolean f(View view) {
        if (!l(view).contains(STICKY_TAG)) {
            return false;
        }
        this.a.add(view);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g() {
        float fMin;
        Iterator<View> it = this.a.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            int iM = (m(next) - getScrollY()) + (this.g ? 0 : getPaddingTop());
            if (iM <= 0) {
                if (view != null) {
                    if (iM > (m(view) - getScrollY()) + (this.g ? 0 : getPaddingTop())) {
                    }
                }
                view = next;
            } else {
                if (view2 != null) {
                    if (iM < (m(view2) - getScrollY()) + (this.g ? 0 : getPaddingTop())) {
                    }
                }
                view2 = next;
            }
        }
        if (view == null) {
            if (this.b != null) {
                List<OnViewStickyListener> list = this.l;
                if (list != null) {
                    Iterator<OnViewStickyListener> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next().onUnSticky(this.b);
                    }
                }
                r();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((m(view2) - getScrollY()) + (this.g ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.c = fMin;
        View view3 = this.b;
        if (view != view3) {
            if (view3 != null) {
                List<OnViewStickyListener> list2 = this.l;
                if (list2 != null) {
                    Iterator<OnViewStickyListener> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        it3.next().onUnSticky(this.b);
                    }
                }
                r();
            }
            this.e = j(view);
            q(view);
            List<OnViewStickyListener> list3 = this.l;
            if (list3 != null) {
                Iterator<OnViewStickyListener> it4 = list3.iterator();
                while (it4.hasNext()) {
                    it4.next().onSticky(this.b);
                }
            }
        }
    }

    public final void h(View view) {
        if (f(view) || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            h(viewGroup.getChildAt(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int i(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int j(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int k(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    public final String l(View view) {
        return String.valueOf(view.getTag());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int m(View view) {
        int top = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    public final void n(View view) {
        view.setAlpha(0.0f);
    }

    public void notifyStickyAttributeChanged() {
        o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o() {
        if (this.b != null) {
            r();
        }
        this.a.clear();
        h(getChildAt(0));
        g();
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        removeCallbacks(this.d);
        super/*android.view.View*/.onDetachedFromWindow();
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.h) {
            this.g = true;
        }
        o();
    }

    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.c) - m(this.b));
        }
        if (motionEvent.getAction() == 0) {
            this.k = false;
        }
        if (this.k) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.k = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.k = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(View view) {
        view.setAlpha(1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q(View view) {
        this.b = view;
        if (view != null) {
            if (l(view).contains(FLAG_HASTRANSPARENCY)) {
                n(this.b);
            }
            if (l(this.b).contains(FLAG_NONCONSTANT)) {
                post(this.d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r() {
        if (l(this.b).contains(FLAG_HASTRANSPARENCY)) {
            p(this.b);
        }
        this.b = null;
        removeCallbacks(this.d);
    }

    public void removeOnViewStickyListener(OnViewStickyListener onViewStickyListener) {
        List<OnViewStickyListener> list = this.l;
        if (list != null) {
            list.remove(onViewStickyListener);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClipToPadding(boolean z) {
        super/*android.view.ViewGroup*/.setClipToPadding(z);
        this.g = z;
        this.h = true;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.j = drawable;
    }

    public void setShadowHeight(int i) {
        this.i = i;
    }

    public void setup() {
        this.a = new ArrayList<>();
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new Runnable() { // from class: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView.1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                if (StickyNestedScrollView.this.b != null) {
                    StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
                    int iJ = stickyNestedScrollView.j(stickyNestedScrollView.b);
                    StickyNestedScrollView stickyNestedScrollView2 = StickyNestedScrollView.this;
                    int i2 = stickyNestedScrollView2.i(stickyNestedScrollView2.b);
                    StickyNestedScrollView stickyNestedScrollView3 = StickyNestedScrollView.this;
                    StickyNestedScrollView.this.invalidate(iJ, i2, stickyNestedScrollView3.k(stickyNestedScrollView3.b), (int) (StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.b.getHeight() + StickyNestedScrollView.this.c));
                }
                StickyNestedScrollView.this.postDelayed(this, 16L);
            }
        };
        this.i = 10;
        this.k = true;
        setup();
    }

    public void addView(View view, int i) {
        super.addView(view, i);
        h(view);
    }

    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        h(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void addView(View view, int i, int i2) {
        super/*android.view.ViewGroup*/.addView(view, i, i2);
        h(view);
    }

    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        h(view);
    }
}
