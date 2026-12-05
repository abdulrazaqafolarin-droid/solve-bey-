package com.bytedance.adsdk.ugeno.syt;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.blankj.utilcode.constant.MemoryConstants;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob extends ViewGroup {
    com.bytedance.adsdk.ugeno.syt.oq bob;
    private VelocityTracker bss;
    private final Rect dgq;
    private fou ea;
    private boolean ebt;
    private float fax;
    private int fgm;
    int fou;
    private int gm;
    private boolean ha;
    private ArrayList<View> hlh;
    private int hn;
    private int ibd;
    private int jhe;
    private boolean jq;
    private int kq;
    private int ktb;
    private boolean ls;
    private float mq;
    private int mxq;
    private boolean nb;
    private int nn;
    private float nz;
    private rhi nze;
    private boolean ou;
    private boolean oxe;
    private EdgeEffect pfu;
    private int pms;
    private fou qip;
    private final ArrayList<oq> rjo;
    private boolean rs;
    private EdgeEffect rz;
    private Drawable sns;
    private boolean suf;
    private final oq syt;
    private int syw;
    private int tvh;
    private int uaj;
    private Parcelable ubx;
    private int ui;
    private int uml;
    private ClassLoader vvw;
    private int wbn;
    private int wcx;
    private int wee;
    private float wf;
    private final Runnable wj;
    private Scroller wki;
    private int wol;
    private csi xk;
    private float xn;
    private List<fou> xp;
    private boolean ye;
    private List<Object> ysx;
    private float yyl;
    private int zfx;
    static final int[] oq = {R.attr.layout_gravity};
    private static final Comparator<oq> csi = new Comparator<oq>() { // from class: com.bytedance.adsdk.ugeno.syt.bob.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public int compare(oq oqVar, oq oqVar2) {
            return oqVar.oq - oqVar2.oq;
        }
    };
    private static final Interpolator rhi = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.syt.bob.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final syt qdf = new syt();

    public interface csi {
        void kq(View view, float f);
    }

    public interface fou {
        void kq(int i, float f, int i2);

        void ubx(int i);

        void vvw(int i);
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface kq {
    }

    public static class oq {
        boolean bob;
        float csi;
        float fou;
        Object kq;
        int oq;
    }

    public class rhi extends DataSetObserver {
        public rhi() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            bob.this.oq();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            bob.this.oq();
        }
    }

    public static class rjo extends com.bytedance.adsdk.ugeno.syt.kq {
        public static final Parcelable.Creator<rjo> CREATOR = new Parcelable.ClassLoaderCreator<rjo>() { // from class: com.bytedance.adsdk.ugeno.syt.bob.rjo.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public rjo createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new rjo(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public rjo createFromParcel(Parcel parcel) {
                return new rjo(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public rjo[] newArray(int i) {
                return new rjo[i];
            }
        };
        Parcelable bob;
        ClassLoader fou;
        int oq;

        public rjo(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.oq + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.syt.kq, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.oq);
            parcel.writeParcelable(this.bob, i);
        }

        public rjo(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.oq = parcel.readInt();
            this.bob = parcel.readParcelable(classLoader);
            this.fou = classLoader;
        }
    }

    public static class syt implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C0023bob c0023bob = (C0023bob) view.getLayoutParams();
            C0023bob c0023bob2 = (C0023bob) view2.getLayoutParams();
            boolean z2 = c0023bob.kq;
            if (z2 != c0023bob2.kq) {
                return z2 ? 1 : -1;
            }
            return c0023bob.csi - c0023bob2.csi;
        }
    }

    public bob(Context context) {
        super(context);
        this.rjo = new ArrayList<>();
        this.syt = new oq();
        this.dgq = new Rect();
        this.nn = -1;
        this.ubx = null;
        this.vvw = null;
        this.fax = -3.4028235E38f;
        this.mq = Float.MAX_VALUE;
        this.ibd = 1;
        this.wol = -1;
        this.oxe = true;
        this.ye = false;
        this.wj = new Runnable() { // from class: com.bytedance.adsdk.ugeno.syt.bob.3
            @Override // java.lang.Runnable
            public void run() {
                bob.this.setScrollState(0);
                bob.this.bob();
            }
        };
        this.hn = 0;
        kq();
    }

    private void csi(int i) {
        fou fouVar = this.ea;
        if (fouVar != null) {
            fouVar.ubx(i);
        }
        List<fou> list = this.xp;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                fou fouVar2 = this.xp.get(i2);
                if (fouVar2 != null) {
                    fouVar2.ubx(i);
                }
            }
        }
        fou fouVar3 = this.qip;
        if (fouVar3 != null) {
            fouVar3.ubx(i);
        }
    }

    private oq dgq() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.mxq / clientWidth : 0.0f;
        int i2 = 0;
        boolean z2 = true;
        oq oqVar = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.rjo.size()) {
            oq oqVar2 = this.rjo.get(i2);
            if (!z2 && oqVar2.oq != (i = i3 + 1)) {
                oqVar2 = this.syt;
                oqVar2.csi = f + f3 + f2;
                oqVar2.oq = i;
                oqVar2.fou = this.bob.kq(i);
                i2--;
            }
            oq oqVar3 = oqVar2;
            f = oqVar3.csi;
            float f4 = oqVar3.fou + f + f2;
            if (!z2 && scrollX < f) {
                return oqVar;
            }
            if (scrollX < f4 || i2 == this.rjo.size() - 1) {
                return oqVar3;
            }
            int i4 = oqVar3.oq;
            float f5 = oqVar3.fou;
            i2++;
            z2 = false;
            i3 = i4;
            f3 = f5;
            oqVar = oqVar3;
        }
        return oqVar;
    }

    private boolean fou(int i) {
        if (this.rjo.size() == 0) {
            if (this.oxe) {
                return false;
            }
            this.jq = false;
            kq(0, 0.0f, 0);
            if (this.jq) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        oq oqVarDgq = dgq();
        int clientWidth = getClientWidth();
        int i2 = this.mxq;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = oqVarDgq.oq;
        float f2 = ((i / f) - oqVarDgq.csi) / (oqVarDgq.fou + (i2 / f));
        this.jq = false;
        kq(i4, f2, (int) (i3 * f2));
        if (this.jq) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void nn() {
        this.rs = false;
        this.ha = false;
        VelocityTracker velocityTracker = this.bss;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.bss = null;
        }
    }

    private void rhi() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0023bob) getChildAt(i).getLayoutParams()).kq) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private void rjo() {
        if (this.uaj != 0) {
            ArrayList<View> arrayList = this.hlh;
            if (arrayList == null) {
                this.hlh = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.hlh.add(getChildAt(i));
            }
            Collections.sort(this.hlh, qdf);
        }
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.ou != z2) {
            this.ou = z2;
        }
    }

    private boolean syt() {
        this.wol = -1;
        nn();
        this.rz.onRelease();
        this.pfu.onRelease();
        return this.rz.isFinished() || this.pfu.isFinished();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        oq oqVarKq;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (oqVarKq = kq(childAt)) != null && oqVarKq.oq == this.fou) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        oq oqVarKq;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (oqVarKq = kq(childAt)) != null && oqVarKq.oq == this.fou) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0023bob c0023bob = (C0023bob) layoutParams;
        boolean zBob = c0023bob.kq | bob(view);
        c0023bob.kq = zBob;
        if (!this.nb) {
            super.addView(view, i, layoutParams);
        } else {
            if (zBob) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            c0023bob.fou = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    public void bob() {
        kq(this.fou);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.bob == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.fax));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.mq));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0023bob) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.suf = true;
        if (this.wki.isFinished() || !this.wki.computeScrollOffset()) {
            kq(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.wki.getCurrX();
        int currY = this.wki.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!fou(currX)) {
                this.wki.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || kq(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        oq oqVarKq;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (oqVarKq = kq(childAt)) != null && oqVarKq.oq == this.fou && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.syt.oq oqVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (oqVar = this.bob) != null && oqVar.kq() > 1)) {
            if (!this.rz.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.fax * width);
                this.rz.setSize(height, width);
                zDraw = this.rz.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.pfu.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mq + 1.0f)) * width2);
                this.pfu.setSize(height2, width2);
                zDraw |= this.pfu.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.rz.finish();
            this.pfu.finish();
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.sns;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0023bob();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.syt.oq getAdapter() {
        return this.bob;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.uaj == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0023bob) this.hlh.get(i2).getLayoutParams()).rhi;
    }

    public int getCurrentItem() {
        return this.fou;
    }

    public int getOffscreenPageLimit() {
        return this.ibd;
    }

    public int getPageMargin() {
        return this.mxq;
    }

    public void kq() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.wki = new Scroller(context, rhi);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.ktb = viewConfiguration.getScaledPagingTouchSlop();
        this.wee = (int) (400.0f * f);
        this.tvh = viewConfiguration.getScaledMaximumFlingVelocity();
        this.rz = new EdgeEffect(context);
        this.pfu = new EdgeEffect(context);
        this.wbn = (int) (25.0f * f);
        this.syw = (int) (2.0f * f);
        this.fgm = (int) (f * 16.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.oxe = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.wj);
        Scroller scroller = this.wki;
        if (scroller != null && !scroller.isFinished()) {
            this.wki.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.mxq <= 0 || this.sns == null || this.rjo.size() <= 0 || this.bob == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = width;
        float f3 = this.mxq / f2;
        int i2 = 0;
        oq oqVar = this.rjo.get(0);
        float f4 = oqVar.csi;
        int size = this.rjo.size();
        int i3 = oqVar.oq;
        int i4 = this.rjo.get(size - 1).oq;
        while (i3 < i4) {
            while (true) {
                i = oqVar.oq;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                oqVar = this.rjo.get(i2);
            }
            if (i3 == i) {
                float f5 = oqVar.csi;
                float f6 = oqVar.fou;
                f = (f5 + f6) * f2;
                f4 = f5 + f6 + f3;
            } else {
                float fKq = this.bob.kq(i3);
                f = (f4 + fKq) * f2;
                f4 += fKq + f3;
            }
            if (this.mxq + f > scrollX) {
                this.sns.setBounds(Math.round(f), this.wcx, Math.round(this.mxq + f), this.gm);
                this.sns.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            f3 = f3;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int iFindPointerIndex;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            syt();
            return false;
        }
        if (action != 0) {
            if (this.rs) {
                return true;
            }
            if (this.ha) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.nz = x2;
            this.wf = x2;
            float y2 = motionEvent.getY();
            this.yyl = y2;
            this.xn = y2;
            this.wol = motionEvent.getPointerId(0);
            this.ha = false;
            this.suf = true;
            this.wki.computeScrollOffset();
            if (this.hn != 2 || Math.abs(this.wki.getFinalX() - this.wki.getCurrX()) <= this.syw) {
                kq(false);
                this.rs = false;
            } else {
                this.wki.abortAnimation();
                this.ebt = false;
                bob();
                this.rs = true;
                bob(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.wol;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                float x3 = motionEvent.getX(iFindPointerIndex);
                float f = x3 - this.wf;
                float fAbs = Math.abs(f);
                float y3 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y3 - this.yyl);
                if (f != 0.0f && !kq(this.wf, f) && kq(this, false, (int) f, (int) x3, (int) y3)) {
                    this.wf = x3;
                    this.xn = y3;
                    this.ha = true;
                    return false;
                }
                int i2 = this.ktb;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.rs = true;
                    bob(true);
                    setScrollState(1);
                    this.wf = f > 0.0f ? this.nz + this.ktb : this.nz - this.ktb;
                    this.xn = y3;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.ha = true;
                }
                if (this.rs && oq(x3)) {
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            kq(motionEvent);
        }
        if (this.bss == null) {
            this.bss = VelocityTracker.obtain();
        }
        this.bss.addMovement(motionEvent);
        return this.rs;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        boolean z3;
        oq oqVarKq;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C0023bob c0023bob = (C0023bob) childAt.getLayoutParams();
                if (c0023bob.kq) {
                    int i9 = c0023bob.oq;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, paddingTop + childAt.getMeasuredHeight());
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i14 = paddingLeft + scrollX;
                        childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i15;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i17 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i17;
                    int i18 = paddingLeft + scrollX;
                    childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i19 = (i5 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                C0023bob c0023bob2 = (C0023bob) childAt2.getLayoutParams();
                if (!c0023bob2.kq && (oqVarKq = kq(childAt2)) != null) {
                    float f = i19;
                    int i21 = ((int) (oqVarKq.csi * f)) + paddingLeft;
                    if (c0023bob2.fou) {
                        c0023bob2.fou = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * c0023bob2.bob), MemoryConstants.GB), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, MemoryConstants.GB));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.wcx = paddingTop;
        this.gm = i6 - paddingBottom;
        this.pms = i7;
        if (this.oxe) {
            z3 = false;
            kq(this.fou, false, 0, false);
        } else {
            z3 = false;
        }
        this.oxe = z3;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        C0023bob c0023bob;
        C0023bob c0023bob2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.zfx = Math.min(measuredWidth / 10, this.fgm);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z2 = true;
            int i5 = MemoryConstants.GB;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (c0023bob2 = (C0023bob) childAt.getLayoutParams()) != null && c0023bob2.kq) {
                int i6 = c0023bob2.oq;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z3 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z2 = false;
                }
                int i9 = com.bumptech.glide.request.target.Target.SIZE_ORIGINAL;
                if (z3) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z2 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) c0023bob2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) c0023bob2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.jhe = View.MeasureSpec.makeMeasureSpec(paddingLeft, MemoryConstants.GB);
        this.uml = View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.GB);
        this.nb = true;
        bob();
        this.nb = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((c0023bob = (C0023bob) childAt2.getLayoutParams()) == null || !c0023bob.kq)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c0023bob.bob), MemoryConstants.GB), this.uml);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        oq oqVarKq;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (oqVarKq = kq(childAt)) != null && oqVarKq.oq == this.fou && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof rjo)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        rjo rjoVar = (rjo) parcelable;
        super.onRestoreInstanceState(rjoVar.kq());
        if (this.bob != null) {
            kq(rjoVar.oq, false, true);
            return;
        }
        this.nn = rjoVar.oq;
        this.ubx = rjoVar.bob;
        this.vvw = rjoVar.fou;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        rjo rjoVar = new rjo(super.onSaveInstanceState());
        rjoVar.oq = this.fou;
        com.bytedance.adsdk.ugeno.syt.oq oqVar = this.bob;
        if (oqVar != null) {
            rjoVar.bob = oqVar.oq();
        }
        return rjoVar;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.mxq;
            kq(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.syt.oq oqVar;
        int iFindPointerIndex;
        if (this.ls) {
            return true;
        }
        boolean zSyt = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (oqVar = this.bob) == null || oqVar.kq() == 0) {
            return false;
        }
        if (this.bss == null) {
            this.bss = VelocityTracker.obtain();
        }
        this.bss.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.wki.abortAnimation();
            this.ebt = false;
            bob();
            float x2 = motionEvent.getX();
            this.nz = x2;
            this.wf = x2;
            float y2 = motionEvent.getY();
            this.yyl = y2;
            this.xn = y2;
            this.wol = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex != -1) {
                            this.wf = motionEvent.getX(actionIndex);
                            this.wol = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (action == 6) {
                        kq(motionEvent);
                        int iFindPointerIndex2 = motionEvent.findPointerIndex(this.wol);
                        if (iFindPointerIndex2 != -1) {
                            this.wf = motionEvent.getX(iFindPointerIndex2);
                        }
                    }
                } else if (this.rs) {
                    kq(this.fou, true, 0, false);
                    zSyt = syt();
                }
            } else if (!this.rs) {
                int iFindPointerIndex3 = motionEvent.findPointerIndex(this.wol);
                if (iFindPointerIndex3 == -1) {
                    zSyt = syt();
                } else {
                    float x3 = motionEvent.getX(iFindPointerIndex3);
                    float fAbs = Math.abs(x3 - this.wf);
                    float y3 = motionEvent.getY(iFindPointerIndex3);
                    float fAbs2 = Math.abs(y3 - this.xn);
                    if (fAbs > this.ktb && fAbs > fAbs2) {
                        this.rs = true;
                        bob(true);
                        float f = this.nz;
                        this.wf = x3 - f > 0.0f ? f + this.ktb : f - this.ktb;
                        this.xn = y3;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.rs) {
                        zSyt = oq(motionEvent.getX(iFindPointerIndex));
                    }
                }
            } else if (this.rs && (iFindPointerIndex = motionEvent.findPointerIndex(this.wol)) != -1) {
                zSyt = oq(motionEvent.getX(iFindPointerIndex));
            }
        } else if (this.rs) {
            VelocityTracker velocityTracker = this.bss;
            velocityTracker.computeCurrentVelocity(1000, this.tvh);
            int xVelocity = (int) velocityTracker.getXVelocity(this.wol);
            this.ebt = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            oq oqVarDgq = dgq();
            float f2 = clientWidth;
            float f3 = this.mxq / f2;
            int i = oqVarDgq.oq;
            float f4 = ((scrollX / f2) - oqVarDgq.csi) / (oqVarDgq.fou + f3);
            int iFindPointerIndex4 = motionEvent.findPointerIndex(this.wol);
            if (iFindPointerIndex4 != -1) {
                kq(kq(i, f4, xVelocity, (int) (motionEvent.getX(iFindPointerIndex4) - this.nz)), true, true, xVelocity);
                zSyt = syt();
            }
        }
        if (zSyt) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    public void oq(fou fouVar) {
        List<fou> list = this.xp;
        if (list != null) {
            list.remove(fouVar);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.nb) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.syt.oq oqVar) {
        com.bytedance.adsdk.ugeno.syt.oq oqVar2 = this.bob;
        if (oqVar2 != null) {
            oqVar2.kq((DataSetObserver) null);
            for (int i = 0; i < this.rjo.size(); i++) {
                oq oqVar3 = this.rjo.get(i);
                this.bob.kq((ViewGroup) this, oqVar3.oq, oqVar3.kq);
            }
            this.rjo.clear();
            rhi();
            this.fou = 0;
            scrollTo(0, 0);
        }
        this.bob = oqVar;
        this.kq = 0;
        if (oqVar != null) {
            if (this.nze == null) {
                this.nze = new rhi();
            }
            this.bob.kq((DataSetObserver) this.nze);
            this.ebt = false;
            boolean z2 = this.oxe;
            this.oxe = true;
            this.kq = this.bob.kq();
            int i2 = this.nn;
            if (i2 >= 0) {
                kq(i2, false, true);
                this.nn = -1;
                this.ubx = null;
                this.vvw = null;
            } else if (z2) {
                requestLayout();
            } else {
                bob();
            }
        }
        List<Object> list = this.ysx;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.ysx.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.ysx.get(i3);
        }
    }

    public void setCurrentItem(int i) {
        this.ebt = false;
        kq(i, !this.oxe, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.ibd) {
            this.ibd = i;
            bob();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(fou fouVar) {
        this.ea = fouVar;
    }

    public void setPageMargin(int i) {
        int i2 = this.mxq;
        this.mxq = i;
        int width = getWidth();
        kq(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.sns = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.hn == i) {
            return;
        }
        this.hn = i;
        if (this.xk != null) {
            oq(i != 0);
        }
        rhi(i);
    }

    public void setScroller(Scroller scroller) {
        this.wki = scroller;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.sns;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.syt.bob$bob, reason: collision with other inner class name */
    public static class C0023bob extends ViewGroup.LayoutParams {
        float bob;
        int csi;
        boolean fou;
        public boolean kq;
        public int oq;
        int rhi;

        public C0023bob() {
            super(-1, -1);
            this.bob = 0.0f;
        }

        public C0023bob(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.bob = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bob.oq);
            this.oq = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static boolean bob(View view) {
        return view.getClass().getAnnotation(kq.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0023bob(getContext(), attributeSet);
    }

    public void oq() {
        int iKq = this.bob.kq();
        this.kq = iKq;
        boolean z2 = this.rjo.size() < (this.ibd * 2) + 1 && this.rjo.size() < iKq;
        int iMax = this.fou;
        int i = 0;
        while (i < this.rjo.size()) {
            oq oqVar = this.rjo.get(i);
            int iKq2 = this.bob.kq(oqVar.kq);
            if (iKq2 != -1) {
                if (iKq2 == -2) {
                    this.rjo.remove(i);
                    i--;
                    this.bob.kq((ViewGroup) this, oqVar.oq, oqVar.kq);
                    int i2 = this.fou;
                    if (i2 == oqVar.oq) {
                        iMax = Math.max(0, Math.min(i2, iKq - 1));
                    }
                } else {
                    int i3 = oqVar.oq;
                    if (i3 != iKq2) {
                        if (i3 == this.fou) {
                            iMax = iKq2;
                        }
                        oqVar.oq = iKq2;
                    }
                }
                z2 = true;
            }
            i++;
        }
        Collections.sort(this.rjo, csi);
        if (z2) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                C0023bob c0023bob = (C0023bob) getChildAt(i4).getLayoutParams();
                if (!c0023bob.kq) {
                    c0023bob.bob = 0.0f;
                }
            }
            kq(iMax, false, true);
            requestLayout();
        }
    }

    private void bob(boolean z2) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z2);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void rhi(int i) {
        fou fouVar = this.ea;
        if (fouVar != null) {
            fouVar.vvw(i);
        }
        List<fou> list = this.xp;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                fou fouVar2 = this.xp.get(i2);
                if (fouVar2 != null) {
                    fouVar2.vvw(i);
                }
            }
        }
        fou fouVar3 = this.qip;
        if (fouVar3 != null) {
            fouVar3.vvw(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9  */
    public boolean bob(int i) {
        boolean zFou;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zFou = fou();
            } else if (i == 66 || i == 2) {
                zFou = csi();
            } else {
                zFou = false;
            }
        } else if (i == 17) {
            int i2 = kq(this.dgq, viewFindNextFocus).left;
            int i3 = kq(this.dgq, viewFindFocus).left;
            if (viewFindFocus != null && i2 >= i3) {
                zFou = fou();
            } else {
                zFou = viewFindNextFocus.requestFocus();
            }
        } else if (i == 66) {
            int i4 = kq(this.dgq, viewFindNextFocus).left;
            int i5 = kq(this.dgq, viewFindFocus).left;
            if (viewFindFocus == null || i4 > i5) {
                zFou = viewFindNextFocus.requestFocus();
            } else {
                zFou = csi();
            }
        } else {
            zFou = false;
        }
        if (zFou) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zFou;
    }

    public boolean csi() {
        com.bytedance.adsdk.ugeno.syt.oq oqVar = this.bob;
        if (oqVar == null || this.fou >= oqVar.kq() - 1) {
            return false;
        }
        kq(this.fou + 1, true);
        return true;
    }

    public boolean fou() {
        int i = this.fou;
        if (i <= 0) {
            return false;
        }
        kq(i - 1, true);
        return true;
    }

    public void kq(int i, boolean z2) {
        this.ebt = false;
        kq(i, z2, false);
    }

    public void kq(int i, boolean z2, boolean z3) {
        kq(i, z2, z3, 0);
    }

    public void kq(int i, boolean z2, boolean z3, int i2) {
        com.bytedance.adsdk.ugeno.syt.oq oqVar = this.bob;
        if (oqVar != null && oqVar.kq() > 0) {
            if (!z3 && this.fou == i && this.rjo.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.bob.kq()) {
                i = this.bob.kq() - 1;
            }
            int i3 = this.ibd;
            int i4 = this.fou;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.rjo.size(); i5++) {
                    this.rjo.get(i5).bob = true;
                }
            }
            boolean z4 = this.fou != i;
            if (this.oxe) {
                this.fou = i;
                if (z4) {
                    csi(i);
                }
                requestLayout();
                return;
            }
            kq(i);
            kq(i, z2, i2, z4);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public oq oq(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return kq(view);
            }
        }
    }

    public oq oq(int i) {
        for (int i2 = 0; i2 < this.rjo.size(); i2++) {
            oq oqVar = this.rjo.get(i2);
            if (oqVar.oq == i) {
                return oqVar;
            }
        }
        return null;
    }

    private void oq(int i, float f, int i2) {
        fou fouVar = this.ea;
        if (fouVar != null) {
            fouVar.kq(i, f, i2);
        }
        List<fou> list = this.xp;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                fou fouVar2 = this.xp.get(i3);
                if (fouVar2 != null) {
                    fouVar2.kq(i, f, i2);
                }
            }
        }
        fou fouVar3 = this.qip;
        if (fouVar3 != null) {
            fouVar3.kq(i, f, i2);
        }
    }

    private void kq(int i, boolean z2, int i2, boolean z3) {
        oq oqVarOq = oq(i);
        int clientWidth = oqVarOq != null ? (int) (getClientWidth() * Math.max(this.fax, Math.min(oqVarOq.csi, this.mq))) : 0;
        if (z2) {
            kq(clientWidth, 0, i2);
            if (z3) {
                csi(i);
                return;
            }
            return;
        }
        if (z3) {
            csi(i);
        }
        kq(false);
        scrollTo(clientWidth, 0);
        fou(clientWidth);
    }

    private void oq(boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z2 ? this.ui : 0, null);
        }
    }

    private boolean oq(float f) {
        boolean z2;
        boolean z3;
        float f2 = this.wf - f;
        this.wf = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.fax * clientWidth;
        float f4 = this.mq * clientWidth;
        boolean z4 = false;
        oq oqVar = this.rjo.get(0);
        ArrayList<oq> arrayList = this.rjo;
        oq oqVar2 = arrayList.get(arrayList.size() - 1);
        if (oqVar.oq != 0) {
            f3 = oqVar.csi * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (oqVar2.oq != this.bob.kq() - 1) {
            f4 = oqVar2.csi * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f3) {
            if (z2) {
                this.rz.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z3) {
                this.pfu.onPull(Math.abs(scrollX - f4) / clientWidth);
                z4 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.wf += scrollX - i;
        scrollTo(i, getScrollY());
        fou(i);
        return z4;
    }

    public void kq(fou fouVar) {
        if (this.xp == null) {
            this.xp = new ArrayList();
        }
        this.xp.add(fouVar);
    }

    public void kq(boolean z2, csi csiVar) {
        kq(z2, csiVar, 2);
    }

    public void kq(boolean z2, csi csiVar, int i) {
        boolean z3 = csiVar != null;
        boolean z4 = z3 != (this.xk != null);
        this.xk = csiVar;
        setChildrenDrawingOrderEnabled(z3);
        if (z3) {
            this.uaj = z2 ? 2 : 1;
            this.ui = i;
        } else {
            this.uaj = 0;
        }
        if (z4) {
            bob();
        }
    }

    public float kq(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void kq(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.wki;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.suf ? this.wki.getCurrX() : this.wki.getStartX();
            this.wki.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            kq(false);
            bob();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fKq = f2 + (kq(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fKq / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.bob.kq(this.fou)) + this.mxq)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.suf = false;
        this.wki.startScroll(i4, scrollY, i5, i6, iMin);
        postInvalidateOnAnimation();
    }

    public oq kq(int i, int i2) {
        oq oqVar = new oq();
        oqVar.oq = i;
        oqVar.kq = this.bob.kq((ViewGroup) this, i);
        oqVar.fou = this.bob.kq(i);
        if (i2 >= 0 && i2 < this.rjo.size()) {
            this.rjo.add(i2, oqVar);
        } else {
            this.rjo.add(oqVar);
        }
        return oqVar;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[PHI: r7 r10 r15
  0x00c5: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:63:0x00e9, B:60:0x00d3, B:52:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    public void kq(int i) {
        oq oqVarOq;
        String hexString;
        oq oqVarKq;
        oq oqVarKq2;
        oq oqVar;
        int i2 = this.fou;
        if (i2 != i) {
            oqVarOq = oq(i2);
            this.fou = i;
        } else {
            oqVarOq = null;
        }
        if (this.bob == null) {
            rjo();
            return;
        }
        if (this.ebt) {
            rjo();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        int i3 = this.ibd;
        int iMax = Math.max(0, this.fou - i3);
        int iKq = this.bob.kq();
        int iMin = Math.min(iKq - 1, this.fou + i3);
        if (iKq == this.kq) {
            int i4 = 0;
            while (true) {
                if (i4 < this.rjo.size()) {
                    oqVarKq = this.rjo.get(i4);
                    int i5 = oqVarKq.oq;
                    int i6 = this.fou;
                    if (i5 >= i6) {
                        if (i5 != i6) {
                            break;
                        } else {
                            break;
                        }
                    }
                    i4++;
                }
                oqVarKq = null;
                break;
            }
            if (oqVarKq == null && iKq > 0) {
                oqVarKq = kq(this.fou, i4);
            }
            if (oqVarKq != null) {
                int i7 = i4 - 1;
                oq oqVar2 = i7 >= 0 ? this.rjo.get(i7) : null;
                int clientWidth = getClientWidth();
                float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - oqVarKq.fou) + (getPaddingLeft() / clientWidth);
                float f = 0.0f;
                for (int i8 = this.fou - 1; i8 >= 0; i8--) {
                    if (f >= paddingLeft && i8 < iMax) {
                        if (oqVar2 == null) {
                            break;
                        }
                        if (i8 == oqVar2.oq && !oqVar2.bob) {
                            this.rjo.remove(i7);
                            this.bob.kq((ViewGroup) this, i8, oqVar2.kq);
                            i7--;
                            i4--;
                            if (i7 >= 0) {
                                oqVar = this.rjo.get(i7);
                            } else {
                                oqVar = null;
                            }
                            oqVar2 = oqVar;
                        }
                    } else {
                        if (oqVar2 != null && i8 == oqVar2.oq) {
                            f += oqVar2.fou;
                            i7--;
                            if (i7 >= 0) {
                                oqVar = this.rjo.get(i7);
                            } else {
                                oqVar = null;
                            }
                        } else {
                            f += kq(i8, i7 + 1).fou;
                            i4++;
                            if (i7 >= 0) {
                                oqVar = this.rjo.get(i7);
                            } else {
                                oqVar = null;
                            }
                        }
                        oqVar2 = oqVar;
                    }
                }
                float f2 = oqVarKq.fou;
                int i9 = i4 + 1;
                if (f2 < 2.0f) {
                    oq oqVar3 = i9 < this.rjo.size() ? this.rjo.get(i9) : null;
                    float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                    int i10 = this.fou;
                    while (true) {
                        i10++;
                        if (i10 >= iKq) {
                            break;
                        }
                        if (f2 >= paddingRight && i10 > iMin) {
                            if (oqVar3 == null) {
                                break;
                            }
                            if (i10 == oqVar3.oq && !oqVar3.bob) {
                                this.rjo.remove(i9);
                                this.bob.kq((ViewGroup) this, i10, oqVar3.kq);
                                if (i9 < this.rjo.size()) {
                                    oqVar3 = this.rjo.get(i9);
                                }
                            }
                        } else if (oqVar3 != null && i10 == oqVar3.oq) {
                            f2 += oqVar3.fou;
                            i9++;
                            if (i9 < this.rjo.size()) {
                                oqVar3 = this.rjo.get(i9);
                            }
                        } else {
                            oq oqVarKq3 = kq(i10, i9);
                            i9++;
                            f2 += oqVarKq3.fou;
                            oqVar3 = i9 < this.rjo.size() ? this.rjo.get(i9) : null;
                        }
                    }
                }
                kq(oqVarKq, i4, oqVarOq);
            }
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0023bob c0023bob = (C0023bob) childAt.getLayoutParams();
                c0023bob.rhi = i11;
                if (!c0023bob.kq && c0023bob.bob == 0.0f && (oqVarKq2 = kq(childAt)) != null) {
                    c0023bob.bob = oqVarKq2.fou;
                    c0023bob.csi = oqVarKq2.oq;
                }
            }
            rjo();
            if (hasFocus()) {
                View viewFindFocus = findFocus();
                oq oqVarOq2 = viewFindFocus != null ? oq(viewFindFocus) : null;
                if (oqVarOq2 == null || oqVarOq2.oq != this.fou) {
                    for (int i12 = 0; i12 < getChildCount(); i12++) {
                        View childAt2 = getChildAt(i12);
                        oq oqVarKq4 = kq(childAt2);
                        if (oqVarKq4 != null && oqVarKq4.oq == this.fou && childAt2.requestFocus(2)) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        try {
            hexString = getResources().getResourceName(getId());
        } catch (Resources.NotFoundException unused) {
            hexString = Integer.toHexString(getId());
        }
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.kq + ", found: " + iKq + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.bob.getClass());
    }

    private void kq(oq oqVar, int i, oq oqVar2) {
        int i2;
        int i3;
        oq oqVar3;
        oq oqVar4;
        int iKq = this.bob.kq();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.mxq / clientWidth : 0.0f;
        if (oqVar2 != null) {
            int i4 = oqVar2.oq;
            int i5 = oqVar.oq;
            if (i4 < i5) {
                float fKq = oqVar2.csi + oqVar2.fou + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= oqVar.oq && i7 < this.rjo.size()) {
                    oq oqVar5 = this.rjo.get(i7);
                    while (true) {
                        oqVar4 = oqVar5;
                        if (i6 <= oqVar4.oq || i7 >= this.rjo.size() - 1) {
                            break;
                        }
                        i7++;
                        oqVar5 = this.rjo.get(i7);
                    }
                    while (i6 < oqVar4.oq) {
                        fKq += this.bob.kq(i6) + f;
                        i6++;
                    }
                    oqVar4.csi = fKq;
                    fKq += oqVar4.fou + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.rjo.size() - 1;
                float fKq2 = oqVar2.csi;
                while (true) {
                    i4--;
                    if (i4 < oqVar.oq || size < 0) {
                        break;
                    }
                    oq oqVar6 = this.rjo.get(size);
                    while (true) {
                        oqVar3 = oqVar6;
                        if (i4 >= oqVar3.oq || size <= 0) {
                            break;
                        }
                        size--;
                        oqVar6 = this.rjo.get(size);
                    }
                    while (i4 > oqVar3.oq) {
                        fKq2 -= this.bob.kq(i4) + f;
                        i4--;
                    }
                    fKq2 -= oqVar3.fou + f;
                    oqVar3.csi = fKq2;
                }
            }
        }
        int size2 = this.rjo.size();
        float fKq3 = oqVar.csi;
        int i8 = oqVar.oq;
        int i9 = i8 - 1;
        this.fax = i8 == 0 ? fKq3 : -3.4028235E38f;
        int i10 = iKq - 1;
        this.mq = i8 == i10 ? (oqVar.fou + fKq3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            oq oqVar7 = this.rjo.get(i11);
            while (true) {
                i3 = oqVar7.oq;
                if (i9 <= i3) {
                    break;
                }
                fKq3 -= this.bob.kq(i9) + f;
                i9--;
            }
            fKq3 -= oqVar7.fou + f;
            oqVar7.csi = fKq3;
            if (i3 == 0) {
                this.fax = fKq3;
            }
            i11--;
            i9--;
        }
        float fKq4 = oqVar.csi + oqVar.fou + f;
        int i12 = oqVar.oq + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            oq oqVar8 = this.rjo.get(i13);
            while (true) {
                i2 = oqVar8.oq;
                if (i12 >= i2) {
                    break;
                }
                fKq4 += this.bob.kq(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.mq = (oqVar8.fou + fKq4) - 1.0f;
            }
            oqVar8.csi = fKq4;
            fKq4 += oqVar8.fou + f;
            i13++;
            i12++;
        }
        this.ye = false;
    }

    public oq kq(View view) {
        for (int i = 0; i < this.rjo.size(); i++) {
            oq oqVar = this.rjo.get(i);
            if (this.bob.kq(view, oqVar.kq)) {
                return oqVar;
            }
        }
        return null;
    }

    private void kq(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.rjo.isEmpty()) {
            if (!this.wki.isFinished()) {
                this.wki.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        oq oqVarOq = oq(this.fou);
        int iMin = (int) ((oqVarOq != null ? Math.min(oqVarOq.csi, this.mq) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            kq(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064  */
    public void kq(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.pms > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                C0023bob c0023bob = (C0023bob) childAt.getLayoutParams();
                if (c0023bob.kq) {
                    int i4 = c0023bob.oq & 7;
                    if (i4 == 1) {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    } else {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        oq(i, f, i2);
        if (this.xk != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((C0023bob) childAt2.getLayoutParams()).kq) {
                    this.xk.kq(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.jq = true;
    }

    private void kq(boolean z2) {
        boolean z3 = this.hn == 2;
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!this.wki.isFinished()) {
                this.wki.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.wki.getCurrX();
                int currY = this.wki.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        fou(currX);
                    }
                }
            }
        }
        this.ebt = false;
        for (int i = 0; i < this.rjo.size(); i++) {
            oq oqVar = this.rjo.get(i);
            if (oqVar.bob) {
                oqVar.bob = false;
                z3 = true;
            }
        }
        if (z3) {
            if (z2) {
                postOnAnimation(this.wj);
            } else {
                this.wj.run();
            }
        }
    }

    private boolean kq(float f, float f2) {
        if (f >= this.zfx || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.zfx)) && f2 < 0.0f;
        }
        return true;
    }

    private int kq(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.wbn || Math.abs(i2) <= this.wee) {
            i += (int) (f + (i >= this.fou ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.rjo.size() <= 0) {
            return i;
        }
        oq oqVar = this.rjo.get(0);
        ArrayList<oq> arrayList = this.rjo;
        return Math.max(oqVar.oq, Math.min(i, arrayList.get(arrayList.size() - 1).oq));
    }

    private void kq(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.wol) {
            int i = actionIndex == 0 ? 1 : 0;
            this.wf = motionEvent.getX(i);
            this.wol = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.bss;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean kq(View view, boolean z2, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && kq(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z2 && view.canScrollHorizontally(-i);
    }

    public boolean kq(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return fou();
                }
                return bob(17);
            }
            if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return csi();
                }
                return bob(66);
            }
            if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return bob(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return bob(1);
                }
            }
        }
        return false;
    }

    private Rect kq(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
