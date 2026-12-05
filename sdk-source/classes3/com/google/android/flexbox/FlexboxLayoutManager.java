package com.google.android.flexbox;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class FlexboxLayoutManager extends RecyclerView.LayoutManager implements FlexContainer, RecyclerView.SmoothScroller.ScrollVectorProvider {
    public static final Rect A = new Rect();
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public List<FlexLine> h;
    public final FlexboxHelper i;
    public RecyclerView.Recycler j;
    public RecyclerView.State k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayoutState f534l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AnchorInfo f535m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public OrientationHelper f536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public OrientationHelper f537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public SavedState f538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f540r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f543u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SparseArray<View> f544v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Context f545w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f546x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public FlexboxHelper.FlexLinesResult f548z;

    public class AnchorInfo {
        public int a;
        public int b;
        public int c;
        public int d;
        public boolean e;
        public boolean f;
        public boolean g;

        public AnchorInfo() {
            this.d = 0;
        }

        public static /* synthetic */ int l(AnchorInfo anchorInfo, int i) {
            int i2 = anchorInfo.d + i;
            anchorInfo.d = i2;
            return i2;
        }

        public final void r() {
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.f) {
                this.c = this.e ? FlexboxLayoutManager.this.f536n.getEndAfterPadding() : FlexboxLayoutManager.this.f536n.getStartAfterPadding();
            } else {
                this.c = this.e ? FlexboxLayoutManager.this.f536n.getEndAfterPadding() : FlexboxLayoutManager.this.getWidth() - FlexboxLayoutManager.this.f536n.getStartAfterPadding();
            }
        }

        public final void s(View view) {
            OrientationHelper orientationHelper = FlexboxLayoutManager.this.b == 0 ? FlexboxLayoutManager.this.f537o : FlexboxLayoutManager.this.f536n;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal() || !FlexboxLayoutManager.this.f) {
                if (this.e) {
                    this.c = orientationHelper.getDecoratedEnd(view) + orientationHelper.getTotalSpaceChange();
                } else {
                    this.c = orientationHelper.getDecoratedStart(view);
                }
            } else if (this.e) {
                this.c = orientationHelper.getDecoratedStart(view) + orientationHelper.getTotalSpaceChange();
            } else {
                this.c = orientationHelper.getDecoratedEnd(view);
            }
            this.a = FlexboxLayoutManager.this.getPosition(view);
            this.g = false;
            int[] iArr = FlexboxLayoutManager.this.i.c;
            int i = this.a;
            if (i == -1) {
                i = 0;
            }
            int i2 = iArr[i];
            this.b = i2 != -1 ? i2 : 0;
            if (FlexboxLayoutManager.this.h.size() > this.b) {
                this.a = ((FlexLine) FlexboxLayoutManager.this.h.get(this.b)).f524o;
            }
        }

        public final void t() {
            this.a = -1;
            this.b = -1;
            this.c = Target.SIZE_ORIGINAL;
            this.f = false;
            this.g = false;
            if (FlexboxLayoutManager.this.isMainAxisDirectionHorizontal()) {
                if (FlexboxLayoutManager.this.b == 0) {
                    this.e = FlexboxLayoutManager.this.a == 1;
                    return;
                } else {
                    this.e = FlexboxLayoutManager.this.b == 2;
                    return;
                }
            }
            if (FlexboxLayoutManager.this.b == 0) {
                this.e = FlexboxLayoutManager.this.a == 3;
            } else {
                this.e = FlexboxLayoutManager.this.b == 2;
            }
        }

        @NonNull
        public String toString() {
            return "AnchorInfo{mPosition=" + this.a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
        }
    }

    public static class LayoutState {
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;
        public boolean j;

        public LayoutState() {
            this.h = 1;
            this.i = 1;
        }

        public static /* synthetic */ int c(LayoutState layoutState, int i) {
            int i2 = layoutState.e + i;
            layoutState.e = i2;
            return i2;
        }

        public static /* synthetic */ int d(LayoutState layoutState, int i) {
            int i2 = layoutState.e - i;
            layoutState.e = i2;
            return i2;
        }

        public static /* synthetic */ int i(LayoutState layoutState, int i) {
            int i2 = layoutState.a - i;
            layoutState.a = i2;
            return i2;
        }

        public static /* synthetic */ int l(LayoutState layoutState) {
            int i = layoutState.c;
            layoutState.c = i + 1;
            return i;
        }

        public static /* synthetic */ int m(LayoutState layoutState) {
            int i = layoutState.c;
            layoutState.c = i - 1;
            return i;
        }

        public static /* synthetic */ int n(LayoutState layoutState, int i) {
            int i2 = layoutState.c + i;
            layoutState.c = i2;
            return i2;
        }

        public static /* synthetic */ int q(LayoutState layoutState, int i) {
            int i2 = layoutState.f + i;
            layoutState.f = i2;
            return i2;
        }

        public static /* synthetic */ int u(LayoutState layoutState, int i) {
            int i2 = layoutState.d + i;
            layoutState.d = i2;
            return i2;
        }

        public static /* synthetic */ int v(LayoutState layoutState, int i) {
            int i2 = layoutState.d - i;
            layoutState.d = i2;
            return i2;
        }

        public final boolean D(RecyclerView.State state, List<FlexLine> list) {
            int i;
            int i2 = this.d;
            return i2 >= 0 && i2 < state.getItemCount() && (i = this.c) >= 0 && i < list.size();
        }

        @NonNull
        public String toString() {
            return "LayoutState{mAvailable=" + this.a + ", mFlexLinePosition=" + this.c + ", mPosition=" + this.d + ", mOffset=" + this.e + ", mScrollingOffset=" + this.f + ", mLastScrollDelta=" + this.g + ", mItemDirection=" + this.h + ", mLayoutDirection=" + this.i + '}';
        }
    }

    public FlexboxLayoutManager(Context context) {
        this(context, 0, 1);
    }

    private void ensureLayoutState() {
        if (this.f534l == null) {
            this.f534l = new LayoutState();
        }
    }

    public static boolean isMeasurementUpToDate(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    private boolean shouldMeasureChild(View view, int i, int i2, RecyclerView.LayoutParams layoutParams) {
        return (!view.isLayoutRequested() && isMeasurementCacheEnabled() && isMeasurementUpToDate(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && isMeasurementUpToDate(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
    }

    public final boolean A(View view, boolean z2) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int height = getHeight() - getPaddingBottom();
        int iT = t(view);
        int iV = v(view);
        int iU = u(view);
        int iS = s(view);
        boolean z3 = paddingLeft <= iT && width >= iU;
        boolean z4 = iT >= width || iU >= paddingLeft;
        boolean z5 = paddingTop <= iV && height >= iS;
        boolean z6 = iV >= height || iS >= paddingTop;
        if (z2) {
            return z3 && z5;
        }
        return z4 && z6;
    }

    public final int B(FlexLine flexLine, LayoutState layoutState) {
        return isMainAxisDirectionHorizontal() ? C(flexLine, layoutState) : D(flexLine, layoutState);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x0132  */
    /* JADX WARN: Code duplicated, block: B:54:0x0152  */
    /* JADX WARN: Code duplicated, block: B:61:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.view.ViewGroup$MarginLayoutParams, androidx.recyclerview.widget.RecyclerView$LayoutParams, com.google.android.flexbox.FlexboxLayoutManager$LayoutParams] */
    public final int C(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        float measuredWidth;
        float measuredWidth2;
        float fMax;
        int itemCount;
        int i;
        int i2;
        View flexItemAt;
        int iY;
        int iX;
        ?? r7;
        float leftDecorationWidth;
        float rightDecorationWidth;
        int topDecorationHeight;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int width = getWidth();
        int i3 = layoutState.e;
        if (layoutState.i == -1) {
            i3 -= flexLine.g;
        }
        int i4 = i3;
        int i5 = layoutState.d;
        int i6 = this.c;
        int i7 = 1;
        if (i6 != 0) {
            if (i6 == 1) {
                int i8 = flexLine.e;
                float f4 = (width - i8) + paddingRight;
                f3 = 0.0f;
                f2 = i8 - paddingLeft;
                f = f4;
            } else if (i6 == 2) {
                int i9 = flexLine.e;
                f = paddingLeft + ((width - i9) / 2.0f);
                f2 = (width - paddingRight) - ((width - i9) / 2.0f);
            } else if (i6 == 3) {
                f = paddingLeft;
                int i10 = flexLine.h;
                f3 = (width - flexLine.e) / (i10 != 1 ? i10 - 1 : 1.0f);
                f2 = width - paddingRight;
            } else if (i6 == 4) {
                int i11 = flexLine.h;
                f3 = i11 != 0 ? (width - flexLine.e) / i11 : 0.0f;
                float f5 = f3 / 2.0f;
                f = paddingLeft + f5;
                f2 = (width - paddingRight) - f5;
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                }
                int i12 = flexLine.h;
                f3 = i12 != 0 ? (width - flexLine.e) / (i12 + 1) : 0.0f;
                f = paddingLeft + f3;
                f2 = (width - paddingRight) - f3;
            }
            measuredWidth = f - this.f535m.d;
            measuredWidth2 = f2 - this.f535m.d;
            fMax = Math.max(f3, 0.0f);
            itemCount = flexLine.getItemCount();
            i = 0;
            i2 = i5;
            while (i2 < i5 + itemCount) {
                flexItemAt = getFlexItemAt(i2);
                if (flexItemAt != null) {
                    if (layoutState.i == i7) {
                        calculateItemDecorationsForChild(flexItemAt, A);
                        addView(flexItemAt);
                    } else {
                        calculateItemDecorationsForChild(flexItemAt, A);
                        addView(flexItemAt, i);
                        i++;
                    }
                    int i13 = i;
                    FlexboxHelper flexboxHelper = this.i;
                    long j = flexboxHelper.d[i2];
                    iY = flexboxHelper.y(j);
                    iX = this.i.x(j);
                    r7 = (LayoutParams) flexItemAt.getLayoutParams();
                    if (shouldMeasureChild(flexItemAt, iY, iX, r7)) {
                        flexItemAt.measure(iY, iX);
                    }
                    leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) r7).leftMargin + getLeftDecorationWidth(flexItemAt);
                    rightDecorationWidth = measuredWidth2 - (((ViewGroup.MarginLayoutParams) r7).rightMargin + getRightDecorationWidth(flexItemAt));
                    topDecorationHeight = i4 + getTopDecorationHeight(flexItemAt);
                    if (this.f) {
                        this.i.Q(flexItemAt, flexLine, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                    } else {
                        this.i.Q(flexItemAt, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth(), topDecorationHeight + flexItemAt.getMeasuredHeight());
                    }
                    i = i13;
                    measuredWidth = leftDecorationWidth + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r7).rightMargin + getRightDecorationWidth(flexItemAt) + fMax;
                    measuredWidth2 = rightDecorationWidth - (((flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r7).leftMargin) + getLeftDecorationWidth(flexItemAt)) + fMax);
                }
                i2++;
                i7 = 1;
            }
            LayoutState.n(layoutState, this.f534l.i);
            return flexLine.getCrossSize();
        }
        f = paddingLeft;
        f2 = width - paddingRight;
        f3 = 0.0f;
        measuredWidth = f - this.f535m.d;
        measuredWidth2 = f2 - this.f535m.d;
        fMax = Math.max(f3, 0.0f);
        itemCount = flexLine.getItemCount();
        i = 0;
        i2 = i5;
        while (i2 < i5 + itemCount) {
            flexItemAt = getFlexItemAt(i2);
            if (flexItemAt != null) {
                if (layoutState.i == i7) {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt);
                } else {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt, i);
                    i++;
                }
                int i14 = i;
                FlexboxHelper flexboxHelper2 = this.i;
                long j2 = flexboxHelper2.d[i2];
                iY = flexboxHelper2.y(j2);
                iX = this.i.x(j2);
                r7 = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, iY, iX, r7)) {
                    flexItemAt.measure(iY, iX);
                }
                leftDecorationWidth = measuredWidth + ((ViewGroup.MarginLayoutParams) r7).leftMargin + getLeftDecorationWidth(flexItemAt);
                rightDecorationWidth = measuredWidth2 - (((ViewGroup.MarginLayoutParams) r7).rightMargin + getRightDecorationWidth(flexItemAt));
                topDecorationHeight = i4 + getTopDecorationHeight(flexItemAt);
                if (this.f) {
                    this.i.Q(flexItemAt, flexLine, Math.round(rightDecorationWidth) - flexItemAt.getMeasuredWidth(), topDecorationHeight, Math.round(rightDecorationWidth), topDecorationHeight + flexItemAt.getMeasuredHeight());
                } else {
                    this.i.Q(flexItemAt, flexLine, Math.round(leftDecorationWidth), topDecorationHeight, Math.round(leftDecorationWidth) + flexItemAt.getMeasuredWidth(), topDecorationHeight + flexItemAt.getMeasuredHeight());
                }
                i = i14;
                measuredWidth = leftDecorationWidth + flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r7).rightMargin + getRightDecorationWidth(flexItemAt) + fMax;
                measuredWidth2 = rightDecorationWidth - (((flexItemAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) r7).leftMargin) + getLeftDecorationWidth(flexItemAt)) + fMax);
            }
            i2++;
            i7 = 1;
        }
        LayoutState.n(layoutState, this.f534l.i);
        return flexLine.getCrossSize();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0121  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0147  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x019b  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c3  */
    public final int D(FlexLine flexLine, LayoutState layoutState) {
        float f;
        float f2;
        float f3;
        float measuredHeight;
        float measuredHeight2;
        float fMax;
        int itemCount;
        int i;
        int i2;
        View flexItemAt;
        float f4;
        int iY;
        int iX;
        RecyclerView.LayoutParams layoutParams;
        float topDecorationHeight;
        float bottomDecorationHeight;
        int leftDecorationWidth;
        int rightDecorationWidth;
        boolean z2;
        boolean z3;
        View view;
        int i3;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = layoutState.e;
        int i5 = layoutState.e;
        if (layoutState.i == -1) {
            int i6 = flexLine.g;
            i4 -= i6;
            i5 += i6;
        }
        int i7 = i4;
        int i8 = i5;
        int i9 = layoutState.d;
        int i10 = this.c;
        boolean z4 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = flexLine.e;
                float f5 = (height - i11) + paddingBottom;
                f3 = 0.0f;
                f2 = i11 - paddingTop;
                f = f5;
            } else if (i10 == 2) {
                int i12 = flexLine.e;
                f = paddingTop + ((height - i12) / 2.0f);
                f2 = (height - paddingBottom) - ((height - i12) / 2.0f);
            } else if (i10 == 3) {
                f = paddingTop;
                int i13 = flexLine.h;
                f3 = (height - flexLine.e) / (i13 != 1 ? i13 - 1 : 1.0f);
                f2 = height - paddingBottom;
            } else if (i10 == 4) {
                int i14 = flexLine.h;
                f3 = i14 != 0 ? (height - flexLine.e) / i14 : 0.0f;
                float f6 = f3 / 2.0f;
                f = paddingTop + f6;
                f2 = (height - paddingBottom) - f6;
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.c);
                }
                int i15 = flexLine.h;
                f3 = i15 != 0 ? (height - flexLine.e) / (i15 + 1) : 0.0f;
                f = paddingTop + f3;
                f2 = (height - paddingBottom) - f3;
            }
            measuredHeight = f - this.f535m.d;
            measuredHeight2 = f2 - this.f535m.d;
            fMax = Math.max(f3, 0.0f);
            itemCount = flexLine.getItemCount();
            i = 0;
            i2 = i9;
            while (i2 < i9 + itemCount) {
                flexItemAt = getFlexItemAt(i2);
                if (flexItemAt == null) {
                    i3 = i2;
                    z3 = z4;
                    f4 = fMax;
                } else {
                    FlexboxHelper flexboxHelper = this.i;
                    f4 = fMax;
                    long j = flexboxHelper.d[i2];
                    iY = flexboxHelper.y(j);
                    iX = this.i.x(j);
                    layoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                    if (shouldMeasureChild(flexItemAt, iY, iX, layoutParams)) {
                        flexItemAt.measure(iY, iX);
                    }
                    topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(flexItemAt);
                    bottomDecorationHeight = measuredHeight2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(flexItemAt));
                    if (layoutState.i == 1) {
                        calculateItemDecorationsForChild(flexItemAt, A);
                        addView(flexItemAt);
                    } else {
                        calculateItemDecorationsForChild(flexItemAt, A);
                        addView(flexItemAt, i);
                        i++;
                    }
                    int i16 = i;
                    leftDecorationWidth = i7 + getLeftDecorationWidth(flexItemAt);
                    rightDecorationWidth = i8 - getRightDecorationWidth(flexItemAt);
                    z2 = this.f;
                    if (z2) {
                        z3 = true;
                        view = flexItemAt;
                        i3 = i2;
                        if (this.g) {
                            this.i.R(view, flexLine, z2, leftDecorationWidth, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), leftDecorationWidth + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                        } else {
                            this.i.R(view, flexLine, z2, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + view.getMeasuredWidth(), Math.round(topDecorationHeight) + view.getMeasuredHeight());
                        }
                    } else if (this.g) {
                        z3 = true;
                        view = flexItemAt;
                        i3 = i2;
                        this.i.R(flexItemAt, flexLine, z2, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                    } else {
                        z3 = true;
                        view = flexItemAt;
                        i3 = i2;
                        this.i.R(view, flexLine, z2, rightDecorationWidth - view.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, Math.round(topDecorationHeight) + view.getMeasuredHeight());
                    }
                    View view2 = view;
                    measuredHeight = topDecorationHeight + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(view2) + f4;
                    i = i16;
                    measuredHeight2 = bottomDecorationHeight - (((view2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(view2)) + f4);
                }
                i2 = i3 + 1;
                fMax = f4;
                z4 = z3;
            }
            LayoutState.n(layoutState, this.f534l.i);
            return flexLine.getCrossSize();
        }
        f = paddingTop;
        f2 = height - paddingBottom;
        f3 = 0.0f;
        measuredHeight = f - this.f535m.d;
        measuredHeight2 = f2 - this.f535m.d;
        fMax = Math.max(f3, 0.0f);
        itemCount = flexLine.getItemCount();
        i = 0;
        i2 = i9;
        while (i2 < i9 + itemCount) {
            flexItemAt = getFlexItemAt(i2);
            if (flexItemAt == null) {
                i3 = i2;
                z3 = z4;
                f4 = fMax;
            } else {
                FlexboxHelper flexboxHelper2 = this.i;
                f4 = fMax;
                long j2 = flexboxHelper2.d[i2];
                iY = flexboxHelper2.y(j2);
                iX = this.i.x(j2);
                layoutParams = (LayoutParams) flexItemAt.getLayoutParams();
                if (shouldMeasureChild(flexItemAt, iY, iX, layoutParams)) {
                    flexItemAt.measure(iY, iX);
                }
                topDecorationHeight = measuredHeight + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getTopDecorationHeight(flexItemAt);
                bottomDecorationHeight = measuredHeight2 - (((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + getBottomDecorationHeight(flexItemAt));
                if (layoutState.i == 1) {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt);
                } else {
                    calculateItemDecorationsForChild(flexItemAt, A);
                    addView(flexItemAt, i);
                    i++;
                }
                int i17 = i;
                leftDecorationWidth = i7 + getLeftDecorationWidth(flexItemAt);
                rightDecorationWidth = i8 - getRightDecorationWidth(flexItemAt);
                z2 = this.f;
                if (z2) {
                    z3 = true;
                    view = flexItemAt;
                    i3 = i2;
                    if (this.g) {
                        this.i.R(view, flexLine, z2, leftDecorationWidth, Math.round(bottomDecorationHeight) - view.getMeasuredHeight(), leftDecorationWidth + view.getMeasuredWidth(), Math.round(bottomDecorationHeight));
                    } else {
                        this.i.R(view, flexLine, z2, leftDecorationWidth, Math.round(topDecorationHeight), leftDecorationWidth + view.getMeasuredWidth(), Math.round(topDecorationHeight) + view.getMeasuredHeight());
                    }
                } else if (this.g) {
                    z3 = true;
                    view = flexItemAt;
                    i3 = i2;
                    this.i.R(flexItemAt, flexLine, z2, rightDecorationWidth - flexItemAt.getMeasuredWidth(), Math.round(bottomDecorationHeight) - flexItemAt.getMeasuredHeight(), rightDecorationWidth, Math.round(bottomDecorationHeight));
                } else {
                    z3 = true;
                    view = flexItemAt;
                    i3 = i2;
                    this.i.R(view, flexLine, z2, rightDecorationWidth - view.getMeasuredWidth(), Math.round(topDecorationHeight), rightDecorationWidth, Math.round(topDecorationHeight) + view.getMeasuredHeight());
                }
                View view3 = view;
                measuredHeight = topDecorationHeight + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + getBottomDecorationHeight(view3) + f4;
                i = i17;
                measuredHeight2 = bottomDecorationHeight - (((view3.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) + getTopDecorationHeight(view3)) + f4);
            }
            i2 = i3 + 1;
            fMax = f4;
            z4 = z3;
        }
        LayoutState.n(layoutState, this.f534l.i);
        return flexLine.getCrossSize();
    }

    public final void E(RecyclerView.Recycler recycler, LayoutState layoutState) {
        if (layoutState.j) {
            if (layoutState.i == -1) {
                F(recycler, layoutState);
            } else {
                G(recycler, layoutState);
            }
        }
    }

    public final void F(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int childCount;
        int i;
        View childAt;
        int i2;
        if (layoutState.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt((i = childCount - 1))) == null || (i2 = this.i.c[getPosition(childAt)]) == -1) {
            return;
        }
        FlexLine flexLine = this.h.get(i2);
        for (int i3 = i; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!h(childAt2, layoutState.f)) {
                    break;
                }
                if (flexLine.f524o != getPosition(childAt2)) {
                    continue;
                } else if (i2 <= 0) {
                    childCount = i3;
                    break;
                } else {
                    i2 += layoutState.i;
                    flexLine = this.h.get(i2);
                    childCount = i3;
                }
            }
        }
        recycleChildren(recycler, childCount, i);
    }

    public final void G(RecyclerView.Recycler recycler, LayoutState layoutState) {
        int childCount;
        View childAt;
        if (layoutState.f < 0 || (childCount = getChildCount()) == 0 || (childAt = getChildAt(0)) == null) {
            return;
        }
        int i = this.i.c[getPosition(childAt)];
        int i2 = -1;
        if (i == -1) {
            return;
        }
        FlexLine flexLine = this.h.get(i);
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            if (childAt2 != null) {
                if (!i(childAt2, layoutState.f)) {
                    break;
                }
                if (flexLine.f525p != getPosition(childAt2)) {
                    continue;
                } else if (i >= this.h.size() - 1) {
                    i2 = i3;
                    break;
                } else {
                    i += layoutState.i;
                    flexLine = this.h.get(i);
                    i2 = i3;
                }
            }
        }
        recycleChildren(recycler, 0, i2);
    }

    public final void H() {
        int heightMode = isMainAxisDirectionHorizontal() ? getHeightMode() : getWidthMode();
        this.f534l.b = heightMode == 0 || heightMode == Integer.MIN_VALUE;
    }

    public final void I() {
        int layoutDirection = getLayoutDirection();
        int i = this.a;
        if (i == 0) {
            this.f = layoutDirection == 1;
            this.g = this.b == 2;
            return;
        }
        if (i == 1) {
            this.f = layoutDirection != 1;
            this.g = this.b == 2;
            return;
        }
        if (i == 2) {
            boolean z2 = layoutDirection == 1;
            this.f = z2;
            if (this.b == 2) {
                this.f = !z2;
            }
            this.g = false;
            return;
        }
        if (i != 3) {
            this.f = false;
            this.g = false;
            return;
        }
        boolean z3 = layoutDirection == 1;
        this.f = z3;
        if (this.b == 2) {
            this.f = !z3;
        }
        this.g = true;
    }

    public final boolean J(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (getChildCount() == 0) {
            return false;
        }
        View viewO = anchorInfo.e ? o(state.getItemCount()) : m(state.getItemCount());
        if (viewO == null) {
            return false;
        }
        anchorInfo.s(viewO);
        if (state.isPreLayout() || !supportsPredictiveItemAnimations()) {
            return true;
        }
        if (this.f536n.getDecoratedStart(viewO) < this.f536n.getEndAfterPadding() && this.f536n.getDecoratedEnd(viewO) >= this.f536n.getStartAfterPadding()) {
            return true;
        }
        anchorInfo.c = anchorInfo.e ? this.f536n.getEndAfterPadding() : this.f536n.getStartAfterPadding();
        return true;
    }

    public final boolean K(RecyclerView.State state, AnchorInfo anchorInfo, SavedState savedState) {
        int i;
        View childAt;
        if (!state.isPreLayout() && (i = this.f539q) != -1) {
            if (i >= 0 && i < state.getItemCount()) {
                anchorInfo.a = this.f539q;
                anchorInfo.b = this.i.c[anchorInfo.a];
                SavedState savedState2 = this.f538p;
                if (savedState2 != null && savedState2.h(state.getItemCount())) {
                    anchorInfo.c = this.f536n.getStartAfterPadding() + savedState.mAnchorOffset;
                    anchorInfo.g = true;
                    anchorInfo.b = -1;
                    return true;
                }
                if (this.f540r != Integer.MIN_VALUE) {
                    if (isMainAxisDirectionHorizontal() || !this.f) {
                        anchorInfo.c = this.f536n.getStartAfterPadding() + this.f540r;
                    } else {
                        anchorInfo.c = this.f540r - this.f536n.getEndPadding();
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.f539q);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
                        anchorInfo.e = this.f539q < getPosition(childAt);
                    }
                    anchorInfo.r();
                } else {
                    if (this.f536n.getDecoratedMeasurement(viewFindViewByPosition) > this.f536n.getTotalSpace()) {
                        anchorInfo.r();
                        return true;
                    }
                    if (this.f536n.getDecoratedStart(viewFindViewByPosition) - this.f536n.getStartAfterPadding() < 0) {
                        anchorInfo.c = this.f536n.getStartAfterPadding();
                        anchorInfo.e = false;
                        return true;
                    }
                    if (this.f536n.getEndAfterPadding() - this.f536n.getDecoratedEnd(viewFindViewByPosition) < 0) {
                        anchorInfo.c = this.f536n.getEndAfterPadding();
                        anchorInfo.e = true;
                        return true;
                    }
                    anchorInfo.c = anchorInfo.e ? this.f536n.getDecoratedEnd(viewFindViewByPosition) + this.f536n.getTotalSpaceChange() : this.f536n.getDecoratedStart(viewFindViewByPosition);
                }
                return true;
            }
            this.f539q = -1;
            this.f540r = Target.SIZE_ORIGINAL;
        }
        return false;
    }

    public final void L(RecyclerView.State state, AnchorInfo anchorInfo) {
        if (K(state, anchorInfo, this.f538p) || J(state, anchorInfo)) {
            return;
        }
        anchorInfo.r();
        anchorInfo.a = 0;
        anchorInfo.b = 0;
    }

    public final void M(int i) {
        if (i >= findLastVisibleItemPosition()) {
            return;
        }
        int childCount = getChildCount();
        this.i.t(childCount);
        this.i.u(childCount);
        this.i.s(childCount);
        if (i >= this.i.c.length) {
            return;
        }
        this.f547y = i;
        View childClosestToStart = getChildClosestToStart();
        if (childClosestToStart == null) {
            return;
        }
        this.f539q = getPosition(childClosestToStart);
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.f540r = this.f536n.getDecoratedStart(childClosestToStart) - this.f536n.getStartAfterPadding();
        } else {
            this.f540r = this.f536n.getDecoratedEnd(childClosestToStart) + this.f536n.getEndPadding();
        }
    }

    public final void N(int i) {
        int i2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        int width = getWidth();
        int height = getHeight();
        boolean z2 = false;
        if (isMainAxisDirectionHorizontal()) {
            int i3 = this.f541s;
            if (i3 != Integer.MIN_VALUE && i3 != width) {
                z2 = true;
            }
            i2 = this.f534l.b ? this.f545w.getResources().getDisplayMetrics().heightPixels : this.f534l.a;
        } else {
            int i4 = this.f542t;
            if (i4 != Integer.MIN_VALUE && i4 != height) {
                z2 = true;
            }
            i2 = this.f534l.b ? this.f545w.getResources().getDisplayMetrics().widthPixels : this.f534l.a;
        }
        int i5 = i2;
        this.f541s = width;
        this.f542t = height;
        int i6 = this.f547y;
        if (i6 == -1 && (this.f539q != -1 || z2)) {
            if (this.f535m.e) {
                return;
            }
            this.h.clear();
            this.f548z.a();
            if (isMainAxisDirectionHorizontal()) {
                this.i.e(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.f535m.a, this.h);
            } else {
                this.i.h(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i5, this.f535m.a, this.h);
            }
            this.h = this.f548z.a;
            this.i.p(iMakeMeasureSpec, iMakeMeasureSpec2);
            this.i.X();
            AnchorInfo anchorInfo = this.f535m;
            anchorInfo.b = this.i.c[anchorInfo.a];
            this.f534l.c = this.f535m.b;
            return;
        }
        int iMin = i6 != -1 ? Math.min(i6, this.f535m.a) : this.f535m.a;
        this.f548z.a();
        if (isMainAxisDirectionHorizontal()) {
            if (this.h.size() > 0) {
                this.i.j(this.h, iMin);
                this.i.b(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i5, iMin, this.f535m.a, this.h);
            } else {
                this.i.s(i);
                this.i.d(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i5, 0, this.h);
            }
        } else if (this.h.size() > 0) {
            this.i.j(this.h, iMin);
            this.i.b(this.f548z, iMakeMeasureSpec2, iMakeMeasureSpec, i5, iMin, this.f535m.a, this.h);
        } else {
            this.i.s(i);
            this.i.g(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i5, 0, this.h);
        }
        this.h = this.f548z.a;
        this.i.q(iMakeMeasureSpec, iMakeMeasureSpec2, iMin);
        this.i.Y(iMin);
    }

    public final void O(int i, int i2) {
        this.f534l.i = i;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getWidth(), getWidthMode());
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getHeight(), getHeightMode());
        boolean z2 = !zIsMainAxisDirectionHorizontal && this.f;
        if (i == 1) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt == null) {
                return;
            }
            this.f534l.e = this.f536n.getDecoratedEnd(childAt);
            int position = getPosition(childAt);
            View viewP = p(childAt, this.h.get(this.i.c[position]));
            this.f534l.h = 1;
            LayoutState layoutState = this.f534l;
            layoutState.d = position + layoutState.h;
            if (this.i.c.length <= this.f534l.d) {
                this.f534l.c = -1;
            } else {
                LayoutState layoutState2 = this.f534l;
                layoutState2.c = this.i.c[layoutState2.d];
            }
            if (z2) {
                this.f534l.e = this.f536n.getDecoratedStart(viewP);
                this.f534l.f = (-this.f536n.getDecoratedStart(viewP)) + this.f536n.getStartAfterPadding();
                LayoutState layoutState3 = this.f534l;
                layoutState3.f = Math.max(layoutState3.f, 0);
            } else {
                this.f534l.e = this.f536n.getDecoratedEnd(viewP);
                this.f534l.f = this.f536n.getDecoratedEnd(viewP) - this.f536n.getEndAfterPadding();
            }
            if ((this.f534l.c == -1 || this.f534l.c > this.h.size() - 1) && this.f534l.d <= getFlexItemCount()) {
                int i3 = i2 - this.f534l.f;
                this.f548z.a();
                if (i3 > 0) {
                    if (zIsMainAxisDirectionHorizontal) {
                        this.i.d(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f534l.d, this.h);
                    } else {
                        this.i.g(this.f548z, iMakeMeasureSpec, iMakeMeasureSpec2, i3, this.f534l.d, this.h);
                    }
                    this.i.q(iMakeMeasureSpec, iMakeMeasureSpec2, this.f534l.d);
                    this.i.Y(this.f534l.d);
                }
            }
        } else {
            View childAt2 = getChildAt(0);
            if (childAt2 == null) {
                return;
            }
            this.f534l.e = this.f536n.getDecoratedStart(childAt2);
            int position2 = getPosition(childAt2);
            View viewN = n(childAt2, this.h.get(this.i.c[position2]));
            this.f534l.h = 1;
            int i4 = this.i.c[position2];
            if (i4 == -1) {
                i4 = 0;
            }
            if (i4 > 0) {
                this.f534l.d = position2 - this.h.get(i4 - 1).getItemCount();
            } else {
                this.f534l.d = -1;
            }
            this.f534l.c = i4 > 0 ? i4 - 1 : 0;
            if (z2) {
                this.f534l.e = this.f536n.getDecoratedEnd(viewN);
                this.f534l.f = this.f536n.getDecoratedEnd(viewN) - this.f536n.getEndAfterPadding();
                LayoutState layoutState4 = this.f534l;
                layoutState4.f = Math.max(layoutState4.f, 0);
            } else {
                this.f534l.e = this.f536n.getDecoratedStart(viewN);
                this.f534l.f = (-this.f536n.getDecoratedStart(viewN)) + this.f536n.getStartAfterPadding();
            }
        }
        LayoutState layoutState5 = this.f534l;
        layoutState5.a = i2 - layoutState5.f;
    }

    public final void P(AnchorInfo anchorInfo, boolean z2, boolean z3) {
        if (z3) {
            H();
        } else {
            this.f534l.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.f534l.a = this.f536n.getEndAfterPadding() - anchorInfo.c;
        } else {
            this.f534l.a = anchorInfo.c - getPaddingRight();
        }
        this.f534l.d = anchorInfo.a;
        this.f534l.h = 1;
        this.f534l.i = 1;
        this.f534l.e = anchorInfo.c;
        this.f534l.f = Target.SIZE_ORIGINAL;
        this.f534l.c = anchorInfo.b;
        if (!z2 || this.h.size() <= 1 || anchorInfo.b < 0 || anchorInfo.b >= this.h.size() - 1) {
            return;
        }
        FlexLine flexLine = this.h.get(anchorInfo.b);
        LayoutState.l(this.f534l);
        LayoutState.u(this.f534l, flexLine.getItemCount());
    }

    public final void Q(AnchorInfo anchorInfo, boolean z2, boolean z3) {
        if (z3) {
            H();
        } else {
            this.f534l.b = false;
        }
        if (isMainAxisDirectionHorizontal() || !this.f) {
            this.f534l.a = anchorInfo.c - this.f536n.getStartAfterPadding();
        } else {
            this.f534l.a = (this.f546x.getWidth() - anchorInfo.c) - this.f536n.getStartAfterPadding();
        }
        this.f534l.d = anchorInfo.a;
        this.f534l.h = 1;
        this.f534l.i = -1;
        this.f534l.e = anchorInfo.c;
        this.f534l.f = Target.SIZE_ORIGINAL;
        this.f534l.c = anchorInfo.b;
        if (!z2 || anchorInfo.b <= 0 || this.h.size() <= anchorInfo.b) {
            return;
        }
        FlexLine flexLine = this.h.get(anchorInfo.b);
        LayoutState.m(this.f534l);
        LayoutState.v(this.f534l, flexLine.getItemCount());
    }

    public boolean canScrollHorizontally() {
        if (this.b == 0) {
            return isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            int width = getWidth();
            View view = this.f546x;
            if (width <= (view != null ? view.getWidth() : 0)) {
                return false;
            }
        }
        return true;
    }

    public boolean canScrollVertically() {
        if (this.b == 0) {
            return !isMainAxisDirectionHorizontal();
        }
        if (isMainAxisDirectionHorizontal()) {
            return true;
        }
        int height = getHeight();
        View view = this.f546x;
        return height > (view != null ? view.getHeight() : 0);
    }

    public boolean checkLayoutParams(RecyclerView.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public int computeHorizontalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    public int computeHorizontalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    public int computeHorizontalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public final int computeScrollExtent(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        k();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        return Math.min(this.f536n.getTotalSpace(), this.f536n.getDecoratedEnd(viewO) - this.f536n.getDecoratedStart(viewM));
    }

    public final int computeScrollOffset(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() != 0 && viewM != null && viewO != null) {
            int position = getPosition(viewM);
            int position2 = getPosition(viewO);
            int iAbs = Math.abs(this.f536n.getDecoratedEnd(viewO) - this.f536n.getDecoratedStart(viewM));
            int[] iArr = this.i.c;
            int i = iArr[position];
            if (i != 0 && i != -1) {
                return Math.round((i * (iAbs / ((iArr[position2] - i) + 1))) + (this.f536n.getStartAfterPadding() - this.f536n.getDecoratedStart(viewM)));
            }
        }
        return 0;
    }

    public final int computeScrollRange(RecyclerView.State state) {
        if (getChildCount() == 0) {
            return 0;
        }
        int itemCount = state.getItemCount();
        View viewM = m(itemCount);
        View viewO = o(itemCount);
        if (state.getItemCount() == 0 || viewM == null || viewO == null) {
            return 0;
        }
        return (int) ((Math.abs(this.f536n.getDecoratedEnd(viewO) - this.f536n.getDecoratedStart(viewM)) / ((findLastVisibleItemPosition() - findFirstVisibleItemPosition()) + 1)) * state.getItemCount());
    }

    public PointF computeScrollVectorForPosition(int i) {
        View childAt;
        if (getChildCount() == 0 || (childAt = getChildAt(0)) == null) {
            return null;
        }
        int i2 = i < getPosition(childAt) ? -1 : 1;
        return isMainAxisDirectionHorizontal() ? new PointF(0.0f, i2) : new PointF(i2, 0.0f);
    }

    public int computeVerticalScrollExtent(@NonNull RecyclerView.State state) {
        return computeScrollExtent(state);
    }

    public int computeVerticalScrollOffset(@NonNull RecyclerView.State state) {
        return computeScrollOffset(state);
    }

    public int computeVerticalScrollRange(@NonNull RecyclerView.State state) {
        return computeScrollRange(state);
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewQ = q(0, getChildCount(), true);
        if (viewQ == null) {
            return -1;
        }
        return getPosition(viewQ);
    }

    public int findFirstVisibleItemPosition() {
        View viewQ = q(0, getChildCount(), false);
        if (viewQ == null) {
            return -1;
        }
        return getPosition(viewQ);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewQ = q(getChildCount() - 1, -1, true);
        if (viewQ == null) {
            return -1;
        }
        return getPosition(viewQ);
    }

    public int findLastVisibleItemPosition() {
        View viewQ = q(getChildCount() - 1, -1, false);
        if (viewQ == null) {
            return -1;
        }
        return getPosition(viewQ);
    }

    public final int fixLayoutEndGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iX;
        int endAfterPadding;
        if (isMainAxisDirectionHorizontal() || !this.f) {
            int endAfterPadding2 = this.f536n.getEndAfterPadding() - i;
            if (endAfterPadding2 <= 0) {
                return 0;
            }
            iX = -x(-endAfterPadding2, recycler, state);
        } else {
            int startAfterPadding = i - this.f536n.getStartAfterPadding();
            if (startAfterPadding <= 0) {
                return 0;
            }
            iX = x(startAfterPadding, recycler, state);
        }
        int i2 = i + iX;
        if (!z2 || (endAfterPadding = this.f536n.getEndAfterPadding() - i2) <= 0) {
            return iX;
        }
        this.f536n.offsetChildren(endAfterPadding);
        return endAfterPadding + iX;
    }

    public final int fixLayoutStartGap(int i, RecyclerView.Recycler recycler, RecyclerView.State state, boolean z2) {
        int iX;
        int startAfterPadding;
        if (isMainAxisDirectionHorizontal() || !this.f) {
            int startAfterPadding2 = i - this.f536n.getStartAfterPadding();
            if (startAfterPadding2 <= 0) {
                return 0;
            }
            iX = -x(startAfterPadding2, recycler, state);
        } else {
            int endAfterPadding = this.f536n.getEndAfterPadding() - i;
            if (endAfterPadding <= 0) {
                return 0;
            }
            iX = x(-endAfterPadding, recycler, state);
        }
        int i2 = i + iX;
        if (!z2 || (startAfterPadding = i2 - this.f536n.getStartAfterPadding()) <= 0) {
            return iX;
        }
        this.f536n.offsetChildren(-startAfterPadding);
        return iX - startAfterPadding;
    }

    public RecyclerView.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public RecyclerView.LayoutParams generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new LayoutParams(context, attributeSet);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignContent() {
        return 5;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getAlignItems() {
        return this.d;
    }

    public final View getChildClosestToStart() {
        return getChildAt(0);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildHeightMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), i2, i3, canScrollVertically());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getChildWidthMeasureSpec(int i, int i2, int i3) {
        return RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), i2, i3, canScrollHorizontally());
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthCrossAxis(View view) {
        int leftDecorationWidth;
        int rightDecorationWidth;
        if (isMainAxisDirectionHorizontal()) {
            leftDecorationWidth = getTopDecorationHeight(view);
            rightDecorationWidth = getBottomDecorationHeight(view);
        } else {
            leftDecorationWidth = getLeftDecorationWidth(view);
            rightDecorationWidth = getRightDecorationWidth(view);
        }
        return leftDecorationWidth + rightDecorationWidth;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getDecorationLengthMainAxis(View view, int i, int i2) {
        int topDecorationHeight;
        int bottomDecorationHeight;
        if (isMainAxisDirectionHorizontal()) {
            topDecorationHeight = getLeftDecorationWidth(view);
            bottomDecorationHeight = getRightDecorationWidth(view);
        } else {
            topDecorationHeight = getTopDecorationHeight(view);
            bottomDecorationHeight = getBottomDecorationHeight(view);
        }
        return topDecorationHeight + bottomDecorationHeight;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexDirection() {
        return this.a;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getFlexItemAt(int i) {
        View view = this.f544v.get(i);
        return view != null ? view : this.j.getViewForPosition(i);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexItemCount() {
        return this.k.getItemCount();
    }

    @NonNull
    public List<FlexLine> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.h.size());
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            FlexLine flexLine = this.h.get(i);
            if (flexLine.getItemCount() != 0) {
                arrayList.add(flexLine);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public List<FlexLine> getFlexLinesInternal() {
        return this.h;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getFlexWrap() {
        return this.b;
    }

    public int getJustifyContent() {
        return this.c;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getLargestMainSize() {
        if (this.h.size() == 0) {
            return 0;
        }
        int size = this.h.size();
        int iMax = Target.SIZE_ORIGINAL;
        for (int i = 0; i < size; i++) {
            iMax = Math.max(iMax, this.h.get(i).e);
        }
        return iMax;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getMaxLine() {
        return this.e;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.f543u;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public View getReorderedFlexItemAt(int i) {
        return getFlexItemAt(i);
    }

    @Override // com.google.android.flexbox.FlexContainer
    public int getSumOfCrossSize() {
        int size = this.h.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += this.h.get(i2).g;
        }
        return i;
    }

    public final boolean h(View view, int i) {
        if (isMainAxisDirectionHorizontal() || !this.f) {
            return this.f536n.getDecoratedStart(view) >= this.f536n.getEnd() - i;
        }
        return this.f536n.getDecoratedEnd(view) <= i;
    }

    public final boolean i(View view, int i) {
        if (isMainAxisDirectionHorizontal() || !this.f) {
            return this.f536n.getDecoratedEnd(view) <= i;
        }
        return this.f536n.getEnd() - this.f536n.getDecoratedStart(view) <= i;
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public boolean isMainAxisDirectionHorizontal() {
        int i = this.a;
        return i == 0 || i == 1;
    }

    public final void j() {
        this.h.clear();
        this.f535m.t();
        this.f535m.d = 0;
    }

    public final void k() {
        if (this.f536n != null) {
            return;
        }
        if (isMainAxisDirectionHorizontal()) {
            if (this.b == 0) {
                this.f536n = OrientationHelper.createHorizontalHelper(this);
                this.f537o = OrientationHelper.createVerticalHelper(this);
                return;
            } else {
                this.f536n = OrientationHelper.createVerticalHelper(this);
                this.f537o = OrientationHelper.createHorizontalHelper(this);
                return;
            }
        }
        if (this.b == 0) {
            this.f536n = OrientationHelper.createVerticalHelper(this);
            this.f537o = OrientationHelper.createHorizontalHelper(this);
        } else {
            this.f536n = OrientationHelper.createHorizontalHelper(this);
            this.f537o = OrientationHelper.createVerticalHelper(this);
        }
    }

    public final int l(RecyclerView.Recycler recycler, RecyclerView.State state, LayoutState layoutState) {
        if (layoutState.f != Integer.MIN_VALUE) {
            if (layoutState.a < 0) {
                LayoutState.q(layoutState, layoutState.a);
            }
            E(recycler, layoutState);
        }
        int i = layoutState.a;
        int crossSize = layoutState.a;
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int iB = 0;
        while (true) {
            if ((crossSize <= 0 && !this.f534l.b) || !layoutState.D(state, this.h)) {
                break;
            }
            FlexLine flexLine = this.h.get(layoutState.c);
            layoutState.d = flexLine.f524o;
            iB += B(flexLine, layoutState);
            if (zIsMainAxisDirectionHorizontal || !this.f) {
                LayoutState.c(layoutState, flexLine.getCrossSize() * layoutState.i);
            } else {
                LayoutState.d(layoutState, flexLine.getCrossSize() * layoutState.i);
            }
            crossSize -= flexLine.getCrossSize();
        }
        LayoutState.i(layoutState, iB);
        if (layoutState.f != Integer.MIN_VALUE) {
            LayoutState.q(layoutState, iB);
            if (layoutState.a < 0) {
                LayoutState.q(layoutState, layoutState.a);
            }
            E(recycler, layoutState);
        }
        return i - layoutState.a;
    }

    public final View m(int i) {
        View viewR = r(0, getChildCount(), i);
        if (viewR == null) {
            return null;
        }
        int i2 = this.i.c[getPosition(viewR)];
        if (i2 == -1) {
            return null;
        }
        return n(viewR, this.h.get(i2));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public final View n(View view, FlexLine flexLine) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int i = flexLine.h;
        for (int i2 = 1; i2 < i; i2++) {
            View childAt = getChildAt(i2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f || zIsMainAxisDirectionHorizontal) {
                    if (this.f536n.getDecoratedStart(view) > this.f536n.getDecoratedStart(childAt)) {
                        view = childAt;
                    }
                } else if (this.f536n.getDecoratedEnd(view) < this.f536n.getDecoratedEnd(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View o(int i) {
        View viewR = r(getChildCount() - 1, -1, i);
        if (viewR == null) {
            return null;
        }
        return p(viewR, this.h.get(this.i.c[getPosition(viewR)]));
    }

    public void onAdapterChanged(RecyclerView.Adapter adapter, RecyclerView.Adapter adapter2) {
        removeAllViews();
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.f546x = (View) recyclerView.getParent();
    }

    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.Recycler recycler) {
        super.onDetachedFromWindow(recyclerView, recycler);
        if (this.f543u) {
            removeAndRecycleAllViews(recycler);
            recycler.clear();
        }
    }

    public void onItemsAdded(@NonNull RecyclerView recyclerView, int i, int i2) {
        super.onItemsAdded(recyclerView, i, i2);
        M(i);
    }

    public void onItemsMoved(@NonNull RecyclerView recyclerView, int i, int i2, int i3) {
        super.onItemsMoved(recyclerView, i, i2, i3);
        M(Math.min(i, i2));
    }

    public void onItemsRemoved(@NonNull RecyclerView recyclerView, int i, int i2) {
        super.onItemsRemoved(recyclerView, i, i2);
        M(i);
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i, int i2, Object obj) {
        super.onItemsUpdated(recyclerView, i, i2, obj);
        M(i);
    }

    public void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        int i;
        int i2;
        this.j = recycler;
        this.k = state;
        int itemCount = state.getItemCount();
        if (itemCount == 0 && state.isPreLayout()) {
            return;
        }
        I();
        k();
        ensureLayoutState();
        this.i.t(itemCount);
        this.i.u(itemCount);
        this.i.s(itemCount);
        this.f534l.j = false;
        SavedState savedState = this.f538p;
        if (savedState != null && savedState.h(itemCount)) {
            this.f539q = this.f538p.mAnchorPosition;
        }
        if (!this.f535m.f || this.f539q != -1 || this.f538p != null) {
            this.f535m.t();
            L(state, this.f535m);
            this.f535m.f = true;
        }
        detachAndScrapAttachedViews(recycler);
        if (this.f535m.e) {
            Q(this.f535m, false, true);
        } else {
            P(this.f535m, false, true);
        }
        N(itemCount);
        l(recycler, state, this.f534l);
        if (this.f535m.e) {
            i2 = this.f534l.e;
            P(this.f535m, true, false);
            l(recycler, state, this.f534l);
            i = this.f534l.e;
        } else {
            i = this.f534l.e;
            Q(this.f535m, true, false);
            l(recycler, state, this.f534l);
            i2 = this.f534l.e;
        }
        if (getChildCount() > 0) {
            if (this.f535m.e) {
                fixLayoutStartGap(i2 + fixLayoutEndGap(i, recycler, state, true), recycler, state, false);
            } else {
                fixLayoutEndGap(i + fixLayoutStartGap(i2, recycler, state, true), recycler, state, false);
            }
        }
    }

    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        this.f538p = null;
        this.f539q = -1;
        this.f540r = Target.SIZE_ORIGINAL;
        this.f547y = -1;
        this.f535m.t();
        this.f544v.clear();
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexItemAdded(View view, int i, int i2, FlexLine flexLine) {
        calculateItemDecorationsForChild(view, A);
        if (isMainAxisDirectionHorizontal()) {
            int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
            flexLine.e += leftDecorationWidth;
            flexLine.f += leftDecorationWidth;
        } else {
            int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
            flexLine.e += topDecorationHeight;
            flexLine.f += topDecorationHeight;
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f538p = (SavedState) parcelable;
            requestLayout();
        }
    }

    public Parcelable onSaveInstanceState() {
        if (this.f538p != null) {
            return new SavedState(this.f538p);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() > 0) {
            View childClosestToStart = getChildClosestToStart();
            savedState.mAnchorPosition = getPosition(childClosestToStart);
            savedState.mAnchorOffset = this.f536n.getDecoratedStart(childClosestToStart) - this.f536n.getStartAfterPadding();
        } else {
            savedState.i();
        }
        return savedState;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    public final View p(View view, FlexLine flexLine) {
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        int childCount = (getChildCount() - flexLine.h) - 1;
        for (int childCount2 = getChildCount() - 2; childCount2 > childCount; childCount2--) {
            View childAt = getChildAt(childCount2);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (!this.f || zIsMainAxisDirectionHorizontal) {
                    if (this.f536n.getDecoratedEnd(view) < this.f536n.getDecoratedEnd(childAt)) {
                        view = childAt;
                    }
                } else if (this.f536n.getDecoratedStart(view) > this.f536n.getDecoratedStart(childAt)) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View q(int i, int i2, boolean z2) {
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (A(childAt, z2)) {
                return childAt;
            }
            i += i3;
        }
        return null;
    }

    public final View r(int i, int i2, int i3) {
        int position;
        k();
        ensureLayoutState();
        int startAfterPadding = this.f536n.getStartAfterPadding();
        int endAfterPadding = this.f536n.getEndAfterPadding();
        int i4 = i2 > i ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i != i2) {
            View childAt = getChildAt(i);
            if (childAt != null && (position = getPosition(childAt)) >= 0 && position < i3) {
                if (childAt.getLayoutParams().isItemRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.f536n.getDecoratedStart(childAt) >= startAfterPadding && this.f536n.getDecoratedEnd(childAt) <= endAfterPadding) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i += i4;
        }
        return view != null ? view : view2;
    }

    public final void recycleChildren(RecyclerView.Recycler recycler, int i, int i2) {
        while (i2 >= i) {
            removeAndRecycleViewAt(i2, recycler);
            i2--;
        }
    }

    public final int s(View view) {
        return getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
    }

    public int scrollHorizontallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (!isMainAxisDirectionHorizontal() || this.b == 0) {
            int iX = x(i, recycler, state);
            this.f544v.clear();
            return iX;
        }
        int iY = y(i);
        AnchorInfo.l(this.f535m, iY);
        this.f537o.offsetChildren(-iY);
        return iY;
    }

    public void scrollToPosition(int i) {
        this.f539q = i;
        this.f540r = Target.SIZE_ORIGINAL;
        SavedState savedState = this.f538p;
        if (savedState != null) {
            savedState.i();
        }
        requestLayout();
    }

    public int scrollVerticallyBy(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (isMainAxisDirectionHorizontal() || (this.b == 0 && !isMainAxisDirectionHorizontal())) {
            int iX = x(i, recycler, state);
            this.f544v.clear();
            return iX;
        }
        int iY = y(i);
        AnchorInfo.l(this.f535m, iY);
        this.f537o.offsetChildren(-iY);
        return iY;
    }

    public void setAlignContent(int i) {
        throw new UnsupportedOperationException("Setting the alignContent in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to use this attribute.");
    }

    public void setAlignItems(int i) {
        int i2 = this.d;
        if (i2 != i) {
            if (i2 == 4 || i == 4) {
                removeAllViews();
                j();
            }
            this.d = i;
            requestLayout();
        }
    }

    public void setFlexDirection(int i) {
        if (this.a != i) {
            removeAllViews();
            this.a = i;
            this.f536n = null;
            this.f537o = null;
            j();
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void setFlexLines(List<FlexLine> list) {
        this.h = list;
    }

    public void setFlexWrap(int i) {
        if (i == 2) {
            throw new UnsupportedOperationException("wrap_reverse is not supported in FlexboxLayoutManager");
        }
        int i2 = this.b;
        if (i2 != i) {
            if (i2 == 0 || i == 0) {
                removeAllViews();
                j();
            }
            this.b = i;
            this.f536n = null;
            this.f537o = null;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.c != i) {
            this.c = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z2) {
        this.f543u = z2;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(recyclerView.getContext());
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
    }

    public final int t(View view) {
        return getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).leftMargin;
    }

    public final int u(View view) {
        return getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).rightMargin;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void updateViewCache(int i, View view) {
        this.f544v.put(i, view);
    }

    public final int v(View view) {
        return getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin;
    }

    public int w(int i) {
        return this.i.c[i];
    }

    public final int x(int i, RecyclerView.Recycler recycler, RecyclerView.State state) {
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        k();
        int i2 = 1;
        this.f534l.j = true;
        boolean z2 = !isMainAxisDirectionHorizontal() && this.f;
        if (!z2 ? i <= 0 : i >= 0) {
            i2 = -1;
        }
        int iAbs = Math.abs(i);
        O(i2, iAbs);
        int iL = this.f534l.f + l(recycler, state, this.f534l);
        if (iL < 0) {
            return 0;
        }
        if (z2) {
            if (iAbs > iL) {
                i = (-i2) * iL;
            }
        } else if (iAbs > iL) {
            i = i2 * iL;
        }
        this.f536n.offsetChildren(-i);
        this.f534l.g = i;
        return i;
    }

    public final int y(int i) {
        int iMin;
        if (getChildCount() == 0 || i == 0) {
            return 0;
        }
        k();
        boolean zIsMainAxisDirectionHorizontal = isMainAxisDirectionHorizontal();
        View view = this.f546x;
        int width = zIsMainAxisDirectionHorizontal ? view.getWidth() : view.getHeight();
        int width2 = zIsMainAxisDirectionHorizontal ? getWidth() : getHeight();
        if (getLayoutDirection() == 1) {
            int iAbs = Math.abs(i);
            if (i < 0) {
                iMin = Math.min((width2 + this.f535m.d) - width, iAbs);
            } else {
                if (this.f535m.d + i <= 0) {
                    return i;
                }
                iMin = this.f535m.d;
            }
        } else {
            if (i > 0) {
                return Math.min((width2 - this.f535m.d) - width, i);
            }
            if (this.f535m.d + i >= 0) {
                return i;
            }
            iMin = this.f535m.d;
        }
        return -iMin;
    }

    public boolean z() {
        return this.f;
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        private int mAnchorOffset;
        private int mAnchorPosition;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final boolean h(int i) {
            int i2 = this.mAnchorPosition;
            return i2 >= 0 && i2 < i;
        }

        public final void i() {
            this.mAnchorPosition = -1;
        }

        @NonNull
        public String toString() {
            return "SavedState{mAnchorPosition=" + this.mAnchorPosition + ", mAnchorOffset=" + this.mAnchorOffset + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
        }

        public SavedState() {
        }

        public SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
        }

        public SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
        }
    }

    public FlexboxLayoutManager(Context context, int i) {
        this(context, i, 1);
    }

    public FlexboxLayoutManager(Context context, int i, int i2) {
        this.e = -1;
        this.h = new ArrayList();
        this.i = new FlexboxHelper(this);
        this.f535m = new AnchorInfo();
        this.f539q = -1;
        this.f540r = Target.SIZE_ORIGINAL;
        this.f541s = Target.SIZE_ORIGINAL;
        this.f542t = Target.SIZE_ORIGINAL;
        this.f544v = new SparseArray<>();
        this.f547y = -1;
        this.f548z = new FlexboxHelper.FlexLinesResult();
        setFlexDirection(i);
        setFlexWrap(i2);
        setAlignItems(4);
        this.f545w = context;
    }

    public void onItemsUpdated(@NonNull RecyclerView recyclerView, int i, int i2) {
        super.onItemsUpdated(recyclerView, i, i2);
        M(i);
    }

    public static class LayoutParams extends RecyclerView.LayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() { // from class: com.google.android.flexbox.FlexboxLayoutManager.LayoutParams.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i) {
                return new LayoutParams[i];
            }
        };
        private int mAlignSelf;
        private float mFlexBasisPercent;
        private float mFlexGrow;
        private float mFlexShrink;
        private int mMaxHeight;
        private int mMaxWidth;
        private int mMinHeight;
        private int mMinWidth;
        private boolean mWrapBefore;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getAlignSelf() {
            return this.mAlignSelf;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexBasisPercent() {
            return this.mFlexBasisPercent;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexGrow() {
            return this.mFlexGrow;
        }

        @Override // com.google.android.flexbox.FlexItem
        public float getFlexShrink() {
            return this.mFlexShrink;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getHeight() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginBottom() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginLeft() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginRight() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getMarginTop() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxHeight() {
            return this.mMaxHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMaxWidth() {
            return this.mMaxWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinHeight() {
            return this.mMinHeight;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getMinWidth() {
            return this.mMinWidth;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.flexbox.FlexItem
        public int getWidth() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        public boolean isWrapBefore() {
            return this.mWrapBefore;
        }

        public void setAlignSelf(int i) {
            this.mAlignSelf = i;
        }

        public void setFlexBasisPercent(float f) {
            this.mFlexBasisPercent = f;
        }

        public void setFlexGrow(float f) {
            this.mFlexGrow = f;
        }

        public void setFlexShrink(float f) {
            this.mFlexShrink = f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void setHeight(int i) {
            ((ViewGroup.MarginLayoutParams) this).height = i;
        }

        public void setMaxHeight(int i) {
            this.mMaxHeight = i;
        }

        public void setMaxWidth(int i) {
            this.mMaxWidth = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinHeight(int i) {
            this.mMinHeight = i;
        }

        @Override // com.google.android.flexbox.FlexItem
        public void setMinWidth(int i) {
            this.mMinWidth = i;
        }

        public void setOrder(int i) {
            throw new UnsupportedOperationException("Setting the order in the FlexboxLayoutManager is not supported. Use FlexboxLayout if you need to reorder using the attribute.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void setWidth(int i) {
            ((ViewGroup.MarginLayoutParams) this).width = i;
        }

        public void setWrapBefore(boolean z2) {
            this.mWrapBefore = z2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.mFlexGrow);
            parcel.writeFloat(this.mFlexShrink);
            parcel.writeInt(this.mAlignSelf);
            parcel.writeFloat(this.mFlexBasisPercent);
            parcel.writeInt(this.mMinWidth);
            parcel.writeInt(this.mMinHeight);
            parcel.writeInt(this.mMaxWidth);
            parcel.writeInt(this.mMaxHeight);
            parcel.writeByte(this.mWrapBefore ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(RecyclerView.LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mFlexGrow = layoutParams.mFlexGrow;
            this.mFlexShrink = layoutParams.mFlexShrink;
            this.mAlignSelf = layoutParams.mAlignSelf;
            this.mFlexBasisPercent = layoutParams.mFlexBasisPercent;
            this.mMinWidth = layoutParams.mMinWidth;
            this.mMinHeight = layoutParams.mMinHeight;
            this.mMaxWidth = layoutParams.mMaxWidth;
            this.mMaxHeight = layoutParams.mMaxHeight;
            this.mWrapBefore = layoutParams.mWrapBefore;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LayoutParams(Parcel parcel) {
            super(-2, -2);
            this.mFlexGrow = 0.0f;
            this.mFlexShrink = 1.0f;
            this.mAlignSelf = -1;
            this.mFlexBasisPercent = -1.0f;
            this.mMaxWidth = FlexItem.MAX_SIZE;
            this.mMaxHeight = FlexItem.MAX_SIZE;
            this.mFlexGrow = parcel.readFloat();
            this.mFlexShrink = parcel.readFloat();
            this.mAlignSelf = parcel.readInt();
            this.mFlexBasisPercent = parcel.readFloat();
            this.mMinWidth = parcel.readInt();
            this.mMinHeight = parcel.readInt();
            this.mMaxWidth = parcel.readInt();
            this.mMaxHeight = parcel.readInt();
            this.mWrapBefore = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public FlexboxLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.e = -1;
        this.h = new ArrayList();
        this.i = new FlexboxHelper(this);
        this.f535m = new AnchorInfo();
        this.f539q = -1;
        this.f540r = Target.SIZE_ORIGINAL;
        this.f541s = Target.SIZE_ORIGINAL;
        this.f542t = Target.SIZE_ORIGINAL;
        this.f544v = new SparseArray<>();
        this.f547y = -1;
        this.f548z = new FlexboxHelper.FlexLinesResult();
        RecyclerView.LayoutManager.Properties properties = RecyclerView.LayoutManager.getProperties(context, attributeSet, i, i2);
        int i3 = properties.orientation;
        if (i3 != 0) {
            if (i3 == 1) {
                if (properties.reverseLayout) {
                    setFlexDirection(3);
                } else {
                    setFlexDirection(2);
                }
            }
        } else if (properties.reverseLayout) {
            setFlexDirection(1);
        } else {
            setFlexDirection(0);
        }
        setFlexWrap(1);
        setAlignItems(4);
        this.f545w = context;
    }

    @Override // com.google.android.flexbox.FlexContainer
    public void onNewFlexLineAdded(FlexLine flexLine) {
    }
}
