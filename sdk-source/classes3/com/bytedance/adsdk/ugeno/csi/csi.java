package com.bytedance.adsdk.ugeno.csi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.request.target.Target;
import com.bytedance.adsdk.ugeno.rjo.rjo;
import com.google.android.flexbox.FlexItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class csi extends ViewGroup implements com.bytedance.adsdk.ugeno.csi.kq {
    private int bob;
    private int csi;
    private int dgq;
    private int fou;
    private int kq;
    private List<bob> mxq;
    private int nn;
    private fou nze;
    private int oq;
    private int rhi;
    private Drawable rjo;
    private com.bytedance.adsdk.ugeno.fou sns;
    private SparseIntArray suf;
    private Drawable syt;
    private int ubx;
    private int vvw;
    private fou.kq wcx;
    private int[] wki;

    public static class kq extends ViewGroup.MarginLayoutParams implements oq {
        public static final Parcelable.Creator<kq> CREATOR = new Parcelable.Creator<kq>() { // from class: com.bytedance.adsdk.ugeno.csi.csi.kq.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public kq createFromParcel(Parcel parcel) {
                return new kq(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
            public kq[] newArray(int i) {
                return new kq[i];
            }
        };
        private float bob;
        private float csi;
        private int dgq;
        private int fou;
        private int kq;
        private boolean nn;
        private float oq;
        private int rhi;
        private int rjo;
        private int syt;

        public kq(kq kqVar) {
            super((ViewGroup.MarginLayoutParams) kqVar);
            this.kq = 1;
            this.oq = 0.0f;
            this.bob = 0.0f;
            this.fou = -1;
            this.csi = -1.0f;
            this.rhi = -1;
            this.rjo = -1;
            this.syt = FlexItem.MAX_SIZE;
            this.dgq = FlexItem.MAX_SIZE;
            this.kq = kqVar.kq;
            this.oq = kqVar.oq;
            this.bob = kqVar.bob;
            this.fou = kqVar.fou;
            this.csi = kqVar.csi;
            this.rhi = kqVar.rhi;
            this.rjo = kqVar.rjo;
            this.syt = kqVar.syt;
            this.dgq = kqVar.dgq;
            this.nn = kqVar.nn;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int bob() {
            return this.kq;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public float csi() {
            return this.bob;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int dgq() {
            return this.syt;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public float fou() {
            return this.oq;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int kq() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int mxq() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int nn() {
            return this.dgq;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int nze() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int oq() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int rhi() {
            return this.fou;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int rjo() {
            return this.rhi;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int suf() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int syt() {
            return this.rjo;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public boolean ubx() {
            return this.nn;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public float vvw() {
            return this.csi;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public int wki() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.kq);
            parcel.writeFloat(this.oq);
            parcel.writeFloat(this.bob);
            parcel.writeInt(this.fou);
            parcel.writeFloat(this.csi);
            parcel.writeInt(this.rhi);
            parcel.writeInt(this.rjo);
            parcel.writeInt(this.syt);
            parcel.writeInt(this.dgq);
            parcel.writeByte(this.nn ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public void bob(int i) {
            this.kq = i;
        }

        public void fou(int i) {
            this.fou = i;
        }

        public void kq(float f) {
            this.oq = f;
        }

        public void oq(float f) {
            this.bob = f;
        }

        public void bob(float f) {
            this.csi = f;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public void kq(int i) {
            this.rhi = i;
        }

        @Override // com.bytedance.adsdk.ugeno.csi.oq
        public void oq(int i) {
            this.rjo = i;
        }

        public kq(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.kq = 1;
            this.oq = 0.0f;
            this.bob = 0.0f;
            this.fou = -1;
            this.csi = -1.0f;
            this.rhi = -1;
            this.rjo = -1;
            this.syt = FlexItem.MAX_SIZE;
            this.dgq = FlexItem.MAX_SIZE;
        }

        public kq(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.kq = 1;
            this.oq = 0.0f;
            this.bob = 0.0f;
            this.fou = -1;
            this.csi = -1.0f;
            this.rhi = -1;
            this.rjo = -1;
            this.syt = FlexItem.MAX_SIZE;
            this.dgq = FlexItem.MAX_SIZE;
        }

        public kq(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.kq = 1;
            this.oq = 0.0f;
            this.bob = 0.0f;
            this.fou = -1;
            this.csi = -1.0f;
            this.rhi = -1;
            this.rjo = -1;
            this.syt = FlexItem.MAX_SIZE;
            this.dgq = FlexItem.MAX_SIZE;
        }

        public kq(Parcel parcel) {
            super(0, 0);
            this.kq = 1;
            this.oq = 0.0f;
            this.bob = 0.0f;
            this.fou = -1;
            this.csi = -1.0f;
            this.rhi = -1;
            this.rjo = -1;
            this.syt = FlexItem.MAX_SIZE;
            this.dgq = FlexItem.MAX_SIZE;
            this.kq = parcel.readInt();
            this.oq = parcel.readFloat();
            this.bob = parcel.readFloat();
            this.fou = parcel.readInt();
            this.csi = parcel.readFloat();
            this.rhi = parcel.readInt();
            this.rjo = parcel.readInt();
            this.syt = parcel.readInt();
            this.dgq = parcel.readInt();
            this.nn = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public csi(Context context) {
        super(context, null);
        this.rhi = -1;
        this.nze = new fou(this);
        this.mxq = new ArrayList();
        this.wcx = new fou.kq();
    }

    private boolean csi(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewBob = bob(i - i3);
            if (viewBob != null && viewBob.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    private boolean fou(int i, int i2) {
        if (csi(i, i2)) {
            if (kq()) {
                return (this.nn & 1) != 0;
            }
            return (this.dgq & 1) != 0;
        }
        if (kq()) {
            return (this.nn & 2) != 0;
        }
        return (this.dgq & 2) != 0;
    }

    private boolean rhi(int i) {
        if (i >= 0 && i < this.mxq.size()) {
            for (int i2 = i + 1; i2 < this.mxq.size(); i2++) {
                if (this.mxq.get(i2).oq() > 0) {
                    return false;
                }
            }
            if (kq()) {
                return (this.dgq & 4) != 0;
            }
            if ((this.nn & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.suf == null) {
            this.suf = new SparseIntArray(getChildCount());
        }
        this.wki = this.nze.kq(view, i, layoutParams, this.suf);
        super.addView(view, i, layoutParams);
    }

    public View bob(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.wki;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof kq;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof kq) {
            return new kq((kq) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new kq((ViewGroup.MarginLayoutParams) layoutParams) : new kq(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getAlignContent() {
        return this.csi;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getAlignItems() {
        return this.fou;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.rjo;
    }

    public Drawable getDividerDrawableVertical() {
        return this.syt;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getFlexDirection() {
        return this.kq;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<bob> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.mxq.size());
        for (bob bobVar : this.mxq) {
            if (bobVar.oq() != 0) {
                arrayList.add(bobVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public List<bob> getFlexLinesInternal() {
        return this.mxq;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getFlexWrap() {
        return this.oq;
    }

    public int getJustifyContent() {
        return this.bob;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getLargestMainSize() {
        Iterator<bob> it = this.mxq.iterator();
        int iMax = Target.SIZE_ORIGINAL;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().csi);
        }
        return iMax;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getMaxLine() {
        return this.rhi;
    }

    public int getShowDividerHorizontal() {
        return this.dgq;
    }

    public int getShowDividerVertical() {
        return this.nn;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int getSumOfCrossSize() {
        int size = this.mxq.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            bob bobVar = this.mxq.get(i2);
            if (fou(i2)) {
                i += kq() ? this.ubx : this.vvw;
            }
            if (rhi(i2)) {
                i += kq() ? this.ubx : this.vvw;
            }
            i += bobVar.rjo;
        }
        return i;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int kq(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.fou fouVar = this.sns;
        if (fouVar != null) {
            fouVar.rjo();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.fou fouVar = this.sns;
        if (fouVar != null) {
            fouVar.syt();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.syt == null && this.rjo == null) {
            return;
        }
        if (this.dgq == 0 && this.nn == 0) {
            return;
        }
        int iKq = rjo.kq(this);
        int i = this.kq;
        if (i == 0) {
            kq(canvas, iKq == 1, this.oq == 2);
            return;
        }
        if (i == 1) {
            kq(canvas, iKq != 1, this.oq == 2);
            return;
        }
        if (i == 2) {
            boolean z2 = iKq == 1;
            if (this.oq == 2) {
                z2 = !z2;
            }
            oq(canvas, z2, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z3 = iKq == 1;
        if (this.oq == 2) {
            z3 = !z3;
        }
        oq(canvas, z3, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        boolean z3;
        com.bytedance.adsdk.ugeno.fou fouVar = this.sns;
        if (fouVar != null) {
            fouVar.rhi();
        }
        int iKq = rjo.kq(this);
        int i5 = this.kq;
        if (i5 == 0) {
            kq(iKq == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            kq(iKq != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            z3 = iKq == 1;
            kq(this.oq == 2 ? !z3 : z3, false, i, i2, i3, i4);
        } else {
            if (i5 != 3) {
                throw new IllegalStateException("Invalid flex direction is set: " + this.kq);
            }
            z3 = iKq == 1;
            kq(this.oq == 2 ? !z3 : z3, true, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.fou fouVar2 = this.sns;
        if (fouVar2 != null) {
            fouVar2.kq(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.fou fouVar = this.sns;
        if (fouVar != null) {
            int[] iArrKq = fouVar.kq(i, i2);
            kq(iArrKq[0], iArrKq[1]);
        } else {
            kq(i, i2);
        }
        com.bytedance.adsdk.ugeno.fou fouVar2 = this.sns;
        if (fouVar2 != null) {
            fouVar2.csi();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.fou fouVar = this.sns;
        if (fouVar != null) {
            fouVar.oq(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public View oq(int i) {
        return bob(i);
    }

    public void setAlignContent(int i) {
        if (this.csi != i) {
            this.csi = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.fou != i) {
            this.fou = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.rjo) {
            return;
        }
        this.rjo = drawable;
        if (drawable != null) {
            this.ubx = drawable.getIntrinsicHeight();
        } else {
            this.ubx = 0;
        }
        oq();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.syt) {
            return;
        }
        this.syt = drawable;
        if (drawable != null) {
            this.vvw = drawable.getIntrinsicWidth();
        } else {
            this.vvw = 0;
        }
        oq();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.kq != i) {
            this.kq = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public void setFlexLines(List<bob> list) {
        this.mxq = list;
    }

    public void setFlexWrap(int i) {
        if (this.oq != i) {
            this.oq = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.bob != i) {
            this.bob = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.rhi != i) {
            this.rhi = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.dgq) {
            this.dgq = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.nn) {
            this.nn = i;
            requestLayout();
        }
    }

    private void kq(int i, int i2) {
        if (this.suf == null) {
            this.suf = new SparseIntArray(getChildCount());
        }
        if (this.nze.oq(this.suf)) {
            this.wki = this.nze.kq(this.suf);
        }
        int i3 = this.kq;
        if (i3 == 0 || i3 == 1) {
            oq(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            bob(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.kq);
        }
    }

    private void oq(int i, int i2) {
        this.mxq.clear();
        this.wcx.kq();
        this.nze.kq(this.wcx, i, i2);
        this.mxq = this.wcx.kq;
        this.nze.kq(i, i2);
        if (this.fou == 3) {
            for (bob bobVar : this.mxq) {
                int iMax = Target.SIZE_ORIGINAL;
                for (int i3 = 0; i3 < bobVar.syt; i3++) {
                    View viewBob = bob(bobVar.nze + i3);
                    if (viewBob != null && viewBob.getVisibility() != 8) {
                        kq kqVar = (kq) viewBob.getLayoutParams();
                        iMax = this.oq != 2 ? Math.max(iMax, viewBob.getMeasuredHeight() + Math.max(bobVar.vvw - viewBob.getBaseline(), ((ViewGroup.MarginLayoutParams) kqVar).topMargin) + ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin) : Math.max(iMax, viewBob.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) kqVar).topMargin + Math.max((bobVar.vvw - viewBob.getMeasuredHeight()) + viewBob.getBaseline(), ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin));
                    }
                }
                bobVar.rjo = iMax;
            }
        }
        this.nze.oq(i, i2, getPaddingTop() + getPaddingBottom());
        this.nze.kq();
        kq(this.kq, i, i2, this.wcx.oq);
    }

    private void bob(int i, int i2) {
        this.mxq.clear();
        this.wcx.kq();
        this.nze.oq(this.wcx, i, i2);
        this.mxq = this.wcx.kq;
        this.nze.kq(i, i2);
        this.nze.oq(i, i2, getPaddingLeft() + getPaddingRight());
        this.nze.kq();
        kq(this.kq, i, i2, this.wcx.oq);
    }

    private boolean csi(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.mxq.get(i2).oq() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean fou(int i) {
        if (i >= 0 && i < this.mxq.size()) {
            if (csi(i)) {
                if (kq()) {
                    return (this.dgq & 1) != 0;
                }
                return (this.nn & 1) != 0;
            }
            if (kq()) {
                return (this.dgq & 2) != 0;
            }
            if ((this.nn & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public View kq(int i) {
        return getChildAt(i);
    }

    private void kq(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i != 2 && i != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    private void oq(Canvas canvas, boolean z2, boolean z3) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.mxq.size();
        for (int i3 = 0; i3 < size; i3++) {
            bob bobVar = this.mxq.get(i3);
            for (int i4 = 0; i4 < bobVar.syt; i4++) {
                int i5 = bobVar.nze + i4;
                View viewBob = bob(i5);
                if (viewBob != null && viewBob.getVisibility() != 8) {
                    kq kqVar = (kq) viewBob.getLayoutParams();
                    if (fou(i5, i4)) {
                        if (z3) {
                            top = viewBob.getBottom() + ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin;
                        } else {
                            top = (viewBob.getTop() - ((ViewGroup.MarginLayoutParams) kqVar).topMargin) - this.ubx;
                        }
                        oq(canvas, bobVar.kq, top, bobVar.rjo);
                    }
                    if (i4 == bobVar.syt - 1 && (this.dgq & 4) > 0) {
                        if (z3) {
                            bottom = (viewBob.getTop() - ((ViewGroup.MarginLayoutParams) kqVar).topMargin) - this.ubx;
                        } else {
                            bottom = viewBob.getBottom() + ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin;
                        }
                        oq(canvas, bobVar.kq, bottom, bobVar.rjo);
                    }
                }
            }
            if (fou(i3)) {
                if (z2) {
                    i2 = bobVar.bob;
                } else {
                    i2 = bobVar.kq - this.vvw;
                }
                kq(canvas, i2, paddingTop, iMax);
            }
            if (rhi(i3) && (this.nn & 4) > 0) {
                if (z2) {
                    i = bobVar.kq - this.vvw;
                } else {
                    i = bobVar.bob;
                }
                kq(canvas, i, paddingTop, iMax);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public boolean kq() {
        int i = this.kq;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0114  */
    /* JADX WARN: Code duplicated, block: B:54:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x0181  */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:70:0x0200  */
    /* JADX WARN: Code duplicated, block: B:71:0x020b  */
    private void kq(boolean z2, int i, int i2, int i3, int i4) {
        float measuredWidth;
        float f;
        float f2;
        float fMax;
        int i5;
        int i6;
        View viewBob;
        int i7;
        int i8;
        int i9;
        char c;
        kq kqVar;
        float f3;
        float f4;
        float f5;
        int i10;
        char c2;
        int i11;
        kq kqVar2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i12 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.mxq.size();
        int i13 = 0;
        while (i13 < size) {
            bob bobVar = this.mxq.get(i13);
            if (fou(i13)) {
                int i14 = this.ubx;
                paddingBottom -= i14;
                paddingTop += i14;
            }
            int i15 = this.bob;
            char c3 = 4;
            int i16 = 1;
            if (i15 == 0) {
                measuredWidth = paddingLeft;
                f = i12 - paddingRight;
            } else if (i15 == 1) {
                int i17 = bobVar.csi;
                f = i17 - paddingLeft;
                measuredWidth = (i12 - i17) + paddingRight;
            } else {
                if (i15 == 2) {
                    int i18 = bobVar.csi;
                    measuredWidth = paddingLeft + ((i12 - i18) / 2.0f);
                    f = (i12 - paddingRight) - ((i12 - i18) / 2.0f);
                } else if (i15 == 3) {
                    measuredWidth = paddingLeft;
                    int iOq = bobVar.oq();
                    f2 = (i12 - bobVar.csi) / (iOq != 1 ? iOq - 1 : 1.0f);
                    f = i12 - paddingRight;
                } else if (i15 == 4) {
                    int iOq2 = bobVar.oq();
                    f2 = iOq2 != 0 ? (i12 - bobVar.csi) / iOq2 : 0.0f;
                    float f6 = f2 / 2.0f;
                    measuredWidth = paddingLeft + f6;
                    f = (i12 - paddingRight) - f6;
                } else if (i15 == 5) {
                    int iOq3 = bobVar.oq();
                    f2 = iOq3 != 0 ? (i12 - bobVar.csi) / (iOq3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i12 - paddingRight) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.bob);
                }
                fMax = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < bobVar.syt) {
                    i6 = bobVar.nze + i5;
                    viewBob = bob(i6);
                    if (viewBob != null) {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        c = c3;
                    } else if (viewBob.getVisibility() != 8) {
                        kqVar = (kq) viewBob.getLayoutParams();
                        f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) kqVar).leftMargin;
                        f4 = f - ((ViewGroup.MarginLayoutParams) kqVar).rightMargin;
                        if (fou(i6, i5)) {
                            int i19 = this.vvw;
                            float f7 = i19;
                            f3 += f7;
                            i10 = i19;
                            f5 = f4 - f7;
                        } else {
                            f5 = f4;
                            i10 = 0;
                        }
                        if (i5 == bobVar.syt - i16) {
                            c2 = 4;
                            i11 = (this.nn & 4) > 0 ? this.vvw : 0;
                            if (this.oq == 2) {
                                i7 = paddingLeft;
                                i8 = i16;
                                i9 = i5;
                                kqVar2 = kqVar;
                                c = c2;
                                if (z2) {
                                    this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewBob.getMeasuredHeight());
                                } else {
                                    this.nze.kq(viewBob, bobVar, Math.round(f3), paddingTop, Math.round(f3) + viewBob.getMeasuredWidth(), paddingTop + viewBob.getMeasuredHeight());
                                }
                            } else if (z2) {
                                i8 = i16;
                                i9 = i5;
                                i7 = paddingLeft;
                                kqVar2 = kqVar;
                                c = c2;
                                this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f5), paddingBottom);
                            } else {
                                i7 = paddingLeft;
                                i8 = i16;
                                i9 = i5;
                                kqVar2 = kqVar;
                                c = c2;
                                this.nze.kq(viewBob, bobVar, Math.round(f3), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f3) + viewBob.getMeasuredWidth(), paddingBottom);
                            }
                            measuredWidth = f3 + viewBob.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) kqVar2).rightMargin;
                            float measuredWidth2 = f5 - ((viewBob.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar2).leftMargin);
                            if (z2) {
                                bobVar.kq(viewBob, i11, 0, i10, 0);
                            } else {
                                bobVar.kq(viewBob, i10, 0, i11, 0);
                            }
                            f = measuredWidth2;
                        } else {
                            c2 = 4;
                        }
                        if (this.oq == 2) {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            kqVar2 = kqVar;
                            c = c2;
                            if (z2) {
                                this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewBob.getMeasuredHeight());
                            } else {
                                this.nze.kq(viewBob, bobVar, Math.round(f3), paddingTop, Math.round(f3) + viewBob.getMeasuredWidth(), paddingTop + viewBob.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i8 = i16;
                            i9 = i5;
                            i7 = paddingLeft;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, Math.round(f3), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f3) + viewBob.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f3 + viewBob.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) kqVar2).rightMargin;
                        float measuredWidth3 = f5 - ((viewBob.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar2).leftMargin);
                        if (z2) {
                            bobVar.kq(viewBob, i11, 0, i10, 0);
                        } else {
                            bobVar.kq(viewBob, i10, 0, i11, 0);
                        }
                        f = measuredWidth3;
                    } else {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        c = 4;
                    }
                    i5 = i9 + 1;
                    c3 = c;
                    i16 = i8;
                    paddingLeft = i7;
                }
                int i20 = paddingLeft;
                int i21 = bobVar.rjo;
                paddingTop += i21;
                paddingBottom -= i21;
                i13++;
                paddingLeft = i20;
            }
            f2 = 0.0f;
            fMax = Math.max(f2, 0.0f);
            i5 = 0;
            while (i5 < bobVar.syt) {
                i6 = bobVar.nze + i5;
                viewBob = bob(i6);
                if (viewBob != null) {
                    i7 = paddingLeft;
                    i8 = i16;
                    i9 = i5;
                    c = c3;
                } else if (viewBob.getVisibility() != 8) {
                    kqVar = (kq) viewBob.getLayoutParams();
                    f3 = measuredWidth + ((ViewGroup.MarginLayoutParams) kqVar).leftMargin;
                    f4 = f - ((ViewGroup.MarginLayoutParams) kqVar).rightMargin;
                    if (fou(i6, i5)) {
                        int i110 = this.vvw;
                        float f8 = i110;
                        f3 += f8;
                        i10 = i110;
                        f5 = f4 - f8;
                    } else {
                        f5 = f4;
                        i10 = 0;
                    }
                    if (i5 == bobVar.syt - i16) {
                        c2 = 4;
                        if ((this.nn & 4) > 0) {
                        }
                        if (this.oq == 2) {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            kqVar2 = kqVar;
                            c = c2;
                            if (z2) {
                                this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewBob.getMeasuredHeight());
                            } else {
                                this.nze.kq(viewBob, bobVar, Math.round(f3), paddingTop, Math.round(f3) + viewBob.getMeasuredWidth(), paddingTop + viewBob.getMeasuredHeight());
                            }
                        } else if (z2) {
                            i8 = i16;
                            i9 = i5;
                            i7 = paddingLeft;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f5), paddingBottom);
                        } else {
                            i7 = paddingLeft;
                            i8 = i16;
                            i9 = i5;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, Math.round(f3), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f3) + viewBob.getMeasuredWidth(), paddingBottom);
                        }
                        measuredWidth = f3 + viewBob.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) kqVar2).rightMargin;
                        float measuredWidth4 = f5 - ((viewBob.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar2).leftMargin);
                        if (z2) {
                            bobVar.kq(viewBob, i11, 0, i10, 0);
                        } else {
                            bobVar.kq(viewBob, i10, 0, i11, 0);
                        }
                        f = measuredWidth4;
                    } else {
                        c2 = 4;
                    }
                    if (this.oq == 2) {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        kqVar2 = kqVar;
                        c = c2;
                        if (z2) {
                            this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingTop, Math.round(f5), paddingTop + viewBob.getMeasuredHeight());
                        } else {
                            this.nze.kq(viewBob, bobVar, Math.round(f3), paddingTop, Math.round(f3) + viewBob.getMeasuredWidth(), paddingTop + viewBob.getMeasuredHeight());
                        }
                    } else if (z2) {
                        i8 = i16;
                        i9 = i5;
                        i7 = paddingLeft;
                        kqVar2 = kqVar;
                        c = c2;
                        this.nze.kq(viewBob, bobVar, Math.round(f5) - viewBob.getMeasuredWidth(), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f5), paddingBottom);
                    } else {
                        i7 = paddingLeft;
                        i8 = i16;
                        i9 = i5;
                        kqVar2 = kqVar;
                        c = c2;
                        this.nze.kq(viewBob, bobVar, Math.round(f3), paddingBottom - viewBob.getMeasuredHeight(), Math.round(f3) + viewBob.getMeasuredWidth(), paddingBottom);
                    }
                    measuredWidth = f3 + viewBob.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) kqVar2).rightMargin;
                    float measuredWidth5 = f5 - ((viewBob.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar2).leftMargin);
                    if (z2) {
                        bobVar.kq(viewBob, i11, 0, i10, 0);
                    } else {
                        bobVar.kq(viewBob, i10, 0, i11, 0);
                    }
                    f = measuredWidth5;
                } else {
                    i7 = paddingLeft;
                    i8 = i16;
                    i9 = i5;
                    c = 4;
                }
                i5 = i9 + 1;
                c3 = c;
                i16 = i8;
                paddingLeft = i7;
            }
            int i22 = paddingLeft;
            int i23 = bobVar.rjo;
            paddingTop += i23;
            paddingBottom -= i23;
            i13++;
            paddingLeft = i22;
        }
    }

    private void oq(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.rjo;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.ubx + i2);
        this.rjo.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int oq(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void oq() {
        if (this.rjo == null && this.syt == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0122 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0153  */
    /* JADX WARN: Code duplicated, block: B:61:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0185  */
    /* JADX WARN: Code duplicated, block: B:64:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01de  */
    /* JADX WARN: Code duplicated, block: B:68:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0203  */
    private void kq(boolean z2, boolean z3, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float f3;
        float fMax;
        int i6;
        int i7;
        View viewBob;
        int i8;
        boolean z4;
        char c;
        kq kqVar;
        float f4;
        float f5;
        float f6;
        float f7;
        int i9;
        char c2;
        int i10;
        kq kqVar2;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i11 = i4 - i2;
        int i12 = (i3 - i) - paddingRight;
        int size = this.mxq.size();
        for (int i13 = 0; i13 < size; i13++) {
            bob bobVar = this.mxq.get(i13);
            if (fou(i13)) {
                int i14 = this.vvw;
                paddingLeft += i14;
                i12 -= i14;
            }
            int i15 = this.bob;
            char c3 = 4;
            boolean z5 = true;
            if (i15 != 0) {
                if (i15 == 1) {
                    int i16 = bobVar.csi;
                    f = (i11 - i16) + paddingBottom;
                    i5 = i16 - paddingTop;
                } else if (i15 == 2) {
                    int i17 = bobVar.csi;
                    f2 = (i11 - paddingBottom) - ((i11 - i17) / 2.0f);
                    f = paddingTop + ((i11 - i17) / 2.0f);
                    f3 = 0.0f;
                } else if (i15 == 3) {
                    f = paddingTop;
                    int iOq = bobVar.oq();
                    f3 = (i11 - bobVar.csi) / (iOq != 1 ? iOq - 1 : 1.0f);
                    f2 = i11 - paddingBottom;
                } else if (i15 == 4) {
                    int iOq2 = bobVar.oq();
                    f3 = iOq2 != 0 ? (i11 - bobVar.csi) / iOq2 : 0.0f;
                    float f8 = f3 / 2.0f;
                    f = paddingTop + f8;
                    f2 = (i11 - paddingBottom) - f8;
                } else if (i15 == 5) {
                    int iOq3 = bobVar.oq();
                    f3 = iOq3 != 0 ? (i11 - bobVar.csi) / (iOq3 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i11 - paddingBottom) - f3;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.bob);
                }
                fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < bobVar.syt) {
                    i7 = bobVar.nze + i6;
                    viewBob = bob(i7);
                    if (viewBob != null) {
                        i8 = i6;
                        z4 = z5;
                        c = c3;
                    } else if (viewBob.getVisibility() != 8) {
                        kqVar = (kq) viewBob.getLayoutParams();
                        f4 = f + ((ViewGroup.MarginLayoutParams) kqVar).topMargin;
                        f5 = f2 - ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin;
                        if (fou(i7, i6)) {
                            int i18 = this.ubx;
                            float f9 = i18;
                            f6 = f4 + f9;
                            i9 = i18;
                            f7 = f5 - f9;
                        } else {
                            f6 = f4;
                            f7 = f5;
                            i9 = 0;
                        }
                        if (i6 == bobVar.syt - 1) {
                            c2 = 4;
                            i10 = (this.dgq & 4) > 0 ? this.ubx : 0;
                            if (z2) {
                                i8 = i6;
                                z4 = true;
                                kqVar2 = kqVar;
                                c = c2;
                                if (z3) {
                                    this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f7) - viewBob.getMeasuredHeight(), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f7));
                                } else {
                                    this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f6), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f6) + viewBob.getMeasuredHeight());
                                }
                            } else if (z3) {
                                i8 = i6;
                                z4 = true;
                                kqVar2 = kqVar;
                                c = c2;
                                this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f7) - viewBob.getMeasuredHeight(), i12, Math.round(f7));
                            } else {
                                i8 = i6;
                                z4 = true;
                                kqVar2 = kqVar;
                                c = c2;
                                this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewBob.getMeasuredHeight());
                            }
                            kq kqVar3 = kqVar2;
                            float measuredHeight = f6 + viewBob.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) kqVar3).bottomMargin;
                            float measuredHeight2 = f7 - ((viewBob.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar3).topMargin);
                            if (z3) {
                                bobVar.kq(viewBob, 0, i10, 0, i9);
                            } else {
                                bobVar.kq(viewBob, 0, i9, 0, i10);
                            }
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        } else {
                            c2 = 4;
                        }
                        if (z2) {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            if (z3) {
                                this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f7) - viewBob.getMeasuredHeight(), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f6), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f6) + viewBob.getMeasuredHeight());
                            }
                        } else if (z3) {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f7) - viewBob.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewBob.getMeasuredHeight());
                        }
                        kq kqVar4 = kqVar2;
                        float measuredHeight3 = f6 + viewBob.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) kqVar4).bottomMargin;
                        float measuredHeight4 = f7 - ((viewBob.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar4).topMargin);
                        if (z3) {
                            bobVar.kq(viewBob, 0, i10, 0, i9);
                        } else {
                            bobVar.kq(viewBob, 0, i9, 0, i10);
                        }
                        f = measuredHeight3;
                        f2 = measuredHeight4;
                    } else {
                        i8 = i6;
                        z4 = true;
                        c = 4;
                    }
                    i6 = i8 + 1;
                    z5 = z4;
                    c3 = c;
                }
                int i19 = bobVar.rjo;
                paddingLeft += i19;
                i12 -= i19;
            } else {
                f = paddingTop;
                i5 = i11 - paddingBottom;
            }
            f2 = i5;
            f3 = 0.0f;
            fMax = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < bobVar.syt) {
                i7 = bobVar.nze + i6;
                viewBob = bob(i7);
                if (viewBob != null) {
                    i8 = i6;
                    z4 = z5;
                    c = c3;
                } else if (viewBob.getVisibility() != 8) {
                    kqVar = (kq) viewBob.getLayoutParams();
                    f4 = f + ((ViewGroup.MarginLayoutParams) kqVar).topMargin;
                    f5 = f2 - ((ViewGroup.MarginLayoutParams) kqVar).bottomMargin;
                    if (fou(i7, i6)) {
                        int i110 = this.ubx;
                        float f10 = i110;
                        f6 = f4 + f10;
                        i9 = i110;
                        f7 = f5 - f10;
                    } else {
                        f6 = f4;
                        f7 = f5;
                        i9 = 0;
                    }
                    if (i6 == bobVar.syt - 1) {
                        c2 = 4;
                        if ((this.dgq & 4) > 0) {
                        }
                        if (z2) {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            if (z3) {
                                this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f7) - viewBob.getMeasuredHeight(), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f7));
                            } else {
                                this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f6), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f6) + viewBob.getMeasuredHeight());
                            }
                        } else if (z3) {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f7) - viewBob.getMeasuredHeight(), i12, Math.round(f7));
                        } else {
                            i8 = i6;
                            z4 = true;
                            kqVar2 = kqVar;
                            c = c2;
                            this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewBob.getMeasuredHeight());
                        }
                        kq kqVar5 = kqVar2;
                        float measuredHeight5 = f6 + viewBob.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) kqVar5).bottomMargin;
                        float measuredHeight6 = f7 - ((viewBob.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar5).topMargin);
                        if (z3) {
                            bobVar.kq(viewBob, 0, i10, 0, i9);
                        } else {
                            bobVar.kq(viewBob, 0, i9, 0, i10);
                        }
                        f = measuredHeight5;
                        f2 = measuredHeight6;
                    } else {
                        c2 = 4;
                    }
                    if (z2) {
                        i8 = i6;
                        z4 = true;
                        kqVar2 = kqVar;
                        c = c2;
                        if (z3) {
                            this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f7) - viewBob.getMeasuredHeight(), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f7));
                        } else {
                            this.nze.kq(viewBob, bobVar, false, paddingLeft, Math.round(f6), paddingLeft + viewBob.getMeasuredWidth(), Math.round(f6) + viewBob.getMeasuredHeight());
                        }
                    } else if (z3) {
                        i8 = i6;
                        z4 = true;
                        kqVar2 = kqVar;
                        c = c2;
                        this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f7) - viewBob.getMeasuredHeight(), i12, Math.round(f7));
                    } else {
                        i8 = i6;
                        z4 = true;
                        kqVar2 = kqVar;
                        c = c2;
                        this.nze.kq(viewBob, bobVar, true, i12 - viewBob.getMeasuredWidth(), Math.round(f6), i12, Math.round(f6) + viewBob.getMeasuredHeight());
                    }
                    kq kqVar6 = kqVar2;
                    float measuredHeight7 = f6 + viewBob.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) kqVar6).bottomMargin;
                    float measuredHeight8 = f7 - ((viewBob.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) kqVar6).topMargin);
                    if (z3) {
                        bobVar.kq(viewBob, 0, i10, 0, i9);
                    } else {
                        bobVar.kq(viewBob, 0, i9, 0, i10);
                    }
                    f = measuredHeight7;
                    f2 = measuredHeight8;
                } else {
                    i8 = i6;
                    z4 = true;
                    c = 4;
                }
                i6 = i8 + 1;
                z5 = z4;
                c3 = c;
            }
            int i111 = bobVar.rjo;
            paddingLeft += i111;
            i12 -= i111;
        }
    }

    private void kq(Canvas canvas, boolean z2, boolean z3) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.mxq.size();
        for (int i3 = 0; i3 < size; i3++) {
            bob bobVar = this.mxq.get(i3);
            for (int i4 = 0; i4 < bobVar.syt; i4++) {
                int i5 = bobVar.nze + i4;
                View viewBob = bob(i5);
                if (viewBob != null && viewBob.getVisibility() != 8) {
                    kq kqVar = (kq) viewBob.getLayoutParams();
                    if (fou(i5, i4)) {
                        if (z2) {
                            left = viewBob.getRight() + ((ViewGroup.MarginLayoutParams) kqVar).rightMargin;
                        } else {
                            left = (viewBob.getLeft() - ((ViewGroup.MarginLayoutParams) kqVar).leftMargin) - this.vvw;
                        }
                        kq(canvas, left, bobVar.oq, bobVar.rjo);
                    }
                    if (i4 == bobVar.syt - 1 && (this.nn & 4) > 0) {
                        if (z2) {
                            right = (viewBob.getLeft() - ((ViewGroup.MarginLayoutParams) kqVar).leftMargin) - this.vvw;
                        } else {
                            right = viewBob.getRight() + ((ViewGroup.MarginLayoutParams) kqVar).rightMargin;
                        }
                        kq(canvas, right, bobVar.oq, bobVar.rjo);
                    }
                }
            }
            if (fou(i3)) {
                if (z3) {
                    i2 = bobVar.fou;
                } else {
                    i2 = bobVar.oq - this.ubx;
                }
                oq(canvas, paddingLeft, i2, iMax);
            }
            if (rhi(i3) && (this.dgq & 4) > 0) {
                if (z3) {
                    i = bobVar.oq - this.ubx;
                } else {
                    i = bobVar.fou;
                }
                oq(canvas, paddingLeft, i, iMax);
            }
        }
    }

    private void kq(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.syt;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.vvw + i, i3 + i2);
        this.syt.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int kq(View view, int i, int i2) {
        int i3;
        int i4;
        if (kq()) {
            i3 = fou(i, i2) ? this.vvw : 0;
            if ((this.nn & 4) <= 0) {
                return i3;
            }
            i4 = this.vvw;
        } else {
            i3 = fou(i, i2) ? this.ubx : 0;
            if ((this.dgq & 4) <= 0) {
                return i3;
            }
            i4 = this.ubx;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public void kq(bob bobVar) {
        if (kq()) {
            if ((this.nn & 4) > 0) {
                int i = bobVar.csi;
                int i2 = this.vvw;
                bobVar.csi = i + i2;
                bobVar.rhi += i2;
                return;
            }
            return;
        }
        if ((this.dgq & 4) > 0) {
            int i3 = bobVar.csi;
            int i4 = this.ubx;
            bobVar.csi = i3 + i4;
            bobVar.rhi += i4;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public int kq(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.csi.kq
    public void kq(View view, int i, int i2, bob bobVar) {
        if (fou(i, i2)) {
            if (kq()) {
                int i3 = bobVar.csi;
                int i4 = this.vvw;
                bobVar.csi = i3 + i4;
                bobVar.rhi += i4;
                return;
            }
            int i5 = bobVar.csi;
            int i6 = this.ubx;
            bobVar.csi = i5 + i6;
            bobVar.rhi += i6;
        }
    }

    public void kq(com.bytedance.adsdk.ugeno.oq.bob bobVar) {
        this.sns = bobVar;
    }
}
