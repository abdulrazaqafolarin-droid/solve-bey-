package com.bytedance.adsdk.ugeno.csi;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.blankj.utilcode.constant.MemoryConstants;
import com.bumptech.glide.request.target.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class fou {
    static final /* synthetic */ boolean bob = true;
    private boolean[] csi;
    private final com.bytedance.adsdk.ugeno.csi.kq fou;
    int[] kq;
    long[] oq;
    private long[] rhi;

    public static class kq {
        List<bob> kq;
        int oq;

        public void kq() {
            this.kq = null;
            this.oq = 0;
        }
    }

    public static class oq implements Comparable<oq> {
        int kq;
        int oq;

        private oq() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public int compareTo(oq oqVar) {
            int i = this.oq;
            int i2 = oqVar.oq;
            return i != i2 ? i - i2 : this.kq - oqVar.kq;
        }

        public String toString() {
            return "Order{order=" + this.oq + ", index=" + this.kq + '}';
        }
    }

    public fou(com.bytedance.adsdk.ugeno.csi.kq kqVar) {
        this.fou = kqVar;
    }

    private int bob(boolean z2) {
        return z2 ? this.fou.getPaddingTop() : this.fou.getPaddingStart();
    }

    private int csi(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        return z2 ? oqVar.suf() : oqVar.wki();
    }

    private int fou(boolean z2) {
        return z2 ? this.fou.getPaddingBottom() : this.fou.getPaddingEnd();
    }

    private int rhi(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        return z2 ? oqVar.mxq() : oqVar.nze();
    }

    public int kq(long j) {
        return (int) j;
    }

    public int oq(long j) {
        return (int) (j >> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int[] kq(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.fou.getFlexItemCount();
        List<oq> listOq = oq(flexItemCount);
        oq oqVar = new oq();
        if (view == null || !(layoutParams instanceof com.bytedance.adsdk.ugeno.csi.oq)) {
            oqVar.oq = 1;
        } else {
            oqVar.oq = ((com.bytedance.adsdk.ugeno.csi.oq) layoutParams).bob();
        }
        if (i == -1 || i == flexItemCount || i >= this.fou.getFlexItemCount()) {
            oqVar.kq = flexItemCount;
        } else {
            oqVar.kq = i;
            while (i < flexItemCount) {
                listOq.get(i).kq++;
                i++;
            }
        }
        listOq.add(oqVar);
        return kq(flexItemCount + 1, listOq, sparseIntArray);
    }

    public long oq(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    private int bob(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        if (z2) {
            return oqVar.wki();
        }
        return oqVar.suf();
    }

    private int fou(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        if (z2) {
            return oqVar.nze();
        }
        return oqVar.mxq();
    }

    private List<oq> oq(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) this.fou.kq(i2).getLayoutParams();
            oq oqVar2 = new oq();
            oqVar2.oq = oqVar.bob();
            oqVar2.kq = i2;
            arrayList.add(oqVar2);
        }
        return arrayList;
    }

    private void bob(int i) {
        boolean[] zArr = this.csi;
        if (zArr == null) {
            this.csi = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.csi = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    public boolean oq(SparseIntArray sparseIntArray) {
        int flexItemCount = this.fou.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return bob;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewKq = this.fou.kq(i);
            if (viewKq != null && ((com.bytedance.adsdk.ugeno.csi.oq) viewKq.getLayoutParams()).bob() != sparseIntArray.get(i)) {
                return bob;
            }
        }
        return false;
    }

    public void oq(kq kqVar, int i, int i2) {
        kq(kqVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<bob>) null);
    }

    private int oq(boolean z2) {
        if (z2) {
            return this.fou.getPaddingEnd();
        }
        return this.fou.getPaddingBottom();
    }

    public int[] kq(SparseIntArray sparseIntArray) {
        int flexItemCount = this.fou.getFlexItemCount();
        return kq(flexItemCount, oq(flexItemCount), sparseIntArray);
    }

    private int oq(View view, boolean z2) {
        if (z2) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    private int[] kq(int i, List<oq> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (oq oqVar : list) {
            int i3 = oqVar.kq;
            iArr[i2] = i3;
            sparseIntArray.append(i3, oqVar.oq);
            i2++;
        }
        return iArr;
    }

    private int oq(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        if (z2) {
            return oqVar.oq();
        }
        return oqVar.kq();
    }

    private void oq(int i, int i2, bob bobVar, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        int iMax;
        int i7 = bobVar.csi;
        float f = bobVar.ubx;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i7) {
            return;
        }
        float f3 = (i7 - i3) / f;
        bobVar.csi = i4 + bobVar.rhi;
        if (!z2) {
            bobVar.rjo = Target.SIZE_ORIGINAL;
        }
        int i8 = 0;
        boolean z3 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < bobVar.syt) {
            int i10 = bobVar.nze + i8;
            View viewOq = this.fou.oq(i10);
            if (viewOq == null || viewOq.getVisibility() == 8) {
                i5 = i7;
                i6 = i8;
            } else {
                com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) viewOq.getLayoutParams();
                int flexDirection = this.fou.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewOq.getMeasuredHeight();
                    long[] jArr = this.rhi;
                    if (jArr != null) {
                        measuredHeight = oq(jArr[i10]);
                    }
                    int measuredWidth = viewOq.getMeasuredWidth();
                    long[] jArr2 = this.rhi;
                    if (jArr2 != null) {
                        measuredWidth = kq(jArr2[i10]);
                    }
                    if (this.csi[i10] || oqVar.csi() <= f2) {
                        i5 = i7;
                        i6 = i8;
                    } else {
                        float fCsi = measuredHeight - (oqVar.csi() * f3);
                        if (i8 == bobVar.syt - 1) {
                            fCsi += f4;
                            f4 = f2;
                        }
                        int iRound = Math.round(fCsi);
                        if (iRound < oqVar.syt()) {
                            iRound = oqVar.syt();
                            this.csi[i10] = bob;
                            bobVar.ubx -= oqVar.csi();
                            i5 = i7;
                            i6 = i8;
                            z3 = bob;
                        } else {
                            f4 += fCsi - iRound;
                            i5 = i7;
                            i6 = i8;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                        }
                        int iKq = kq(i, oqVar, bobVar.wki);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, MemoryConstants.GB);
                        viewOq.measure(iKq, iMakeMeasureSpec);
                        measuredWidth = viewOq.getMeasuredWidth();
                        int measuredHeight2 = viewOq.getMeasuredHeight();
                        kq(i10, iKq, iMakeMeasureSpec, viewOq);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + oqVar.wki() + oqVar.nze() + this.fou.kq(viewOq));
                    bobVar.csi += measuredHeight + oqVar.suf() + oqVar.mxq();
                } else {
                    i5 = i7;
                    int i11 = i8;
                    int measuredWidth2 = viewOq.getMeasuredWidth();
                    long[] jArr3 = this.rhi;
                    if (jArr3 != null) {
                        measuredWidth2 = kq(jArr3[i10]);
                    }
                    int measuredHeight3 = viewOq.getMeasuredHeight();
                    long[] jArr4 = this.rhi;
                    if (jArr4 != null) {
                        measuredHeight3 = oq(jArr4[i10]);
                    }
                    if (this.csi[i10] || oqVar.csi() <= 0.0f) {
                        i6 = i11;
                    } else {
                        float fCsi2 = measuredWidth2 - (oqVar.csi() * f3);
                        if (i6 == bobVar.syt - 1) {
                            i6 = i11;
                            fCsi2 += f4;
                            f4 = 0.0f;
                        }
                        i6 = i11;
                        int iRound2 = Math.round(fCsi2);
                        if (iRound2 < oqVar.rjo()) {
                            iRound2 = oqVar.rjo();
                            this.csi[i10] = bob;
                            bobVar.ubx -= oqVar.csi();
                            z3 = true;
                        } else {
                            f4 += fCsi2 - iRound2;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f4 += 1.0f;
                            }
                        }
                        int iOq = oq(i2, oqVar, bobVar.wki);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, MemoryConstants.GB);
                        viewOq.measure(iMakeMeasureSpec2, iOq);
                        int measuredWidth3 = viewOq.getMeasuredWidth();
                        int measuredHeight4 = viewOq.getMeasuredHeight();
                        kq(i10, iMakeMeasureSpec2, iOq, viewOq);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + oqVar.suf() + oqVar.mxq() + this.fou.kq(viewOq));
                    bobVar.csi += measuredWidth2 + oqVar.wki() + oqVar.nze();
                    iMax = iMax2;
                }
                bobVar.rjo = Math.max(bobVar.rjo, iMax);
                i9 = iMax;
            }
            i8 = i6 + 1;
            i7 = i5;
            f2 = 0.0f;
        }
        int i12 = i7;
        if (!z3 || i12 == bobVar.csi) {
            return;
        }
        oq(i, i2, bobVar, i3, i4, bob);
    }

    public void kq(kq kqVar, int i, int i2) {
        kq(kqVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<bob>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void kq(kq kqVar, int i, int i2, int i3, int i4, int i5, List<bob> list) {
        int i6;
        int i7;
        List<bob> list2;
        int i8;
        View view;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = i2;
        int i17 = i5;
        boolean zKq = this.fou.kq();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<bob> arrayList = list == null ? new ArrayList() : list;
        kqVar.kq = arrayList;
        int i18 = i17 == -1 ? 1 : 0;
        int iKq = kq(zKq);
        int iOq = oq(zKq);
        int iBob = bob(zKq);
        int iFou = fou(zKq);
        bob bobVar = new bob();
        int i19 = i4;
        bobVar.nze = i19;
        int i20 = iOq + iKq;
        bobVar.csi = i20;
        int flexItemCount = this.fou.getFlexItemCount();
        int i21 = i18;
        int i22 = Integer.MIN_VALUE;
        int i23 = 0;
        int iCombineMeasuredStates = 0;
        int i24 = 0;
        while (i19 < flexItemCount) {
            View viewOq = this.fou.oq(i19);
            if (viewOq == null) {
                if (kq(i19, flexItemCount, bobVar)) {
                    kq(arrayList, bobVar, i19, i23);
                }
            } else {
                if (viewOq.getVisibility() == 8) {
                    bobVar.dgq++;
                    bobVar.syt++;
                    if (kq(i19, flexItemCount, bobVar)) {
                        kq(arrayList, bobVar, i19, i23);
                    }
                } else {
                    if (viewOq instanceof CompoundButton) {
                        kq((CompoundButton) viewOq);
                    }
                    com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) viewOq.getLayoutParams();
                    int i25 = flexItemCount;
                    if (oqVar.rhi() == 4) {
                        bobVar.suf.add(Integer.valueOf(i19));
                    }
                    int iKq2 = kq(oqVar, zKq);
                    if (oqVar.vvw() != -1.0f && mode == 1073741824) {
                        iKq2 = Math.round(size * oqVar.vvw());
                    }
                    if (zKq) {
                        int iKq3 = this.fou.kq(i, i20 + bob(oqVar, bob) + fou(oqVar, bob), iKq2);
                        int iOq2 = this.fou.oq(i16, iBob + iFou + csi(oqVar, bob) + rhi(oqVar, bob) + i23, oq(oqVar, bob));
                        viewOq.measure(iKq3, iOq2);
                        kq(i19, iKq3, iOq2, viewOq);
                        i7 = iKq3;
                    } else {
                        int iKq4 = this.fou.kq(i16, iBob + iFou + csi(oqVar, false) + rhi(oqVar, false) + i23, oq(oqVar, false));
                        int iOq3 = this.fou.oq(i, bob(oqVar, false) + i20 + fou(oqVar, false), iKq2);
                        viewOq.measure(iKq4, iOq3);
                        kq(i19, iKq4, iOq3, viewOq);
                        i7 = iOq3;
                    }
                    kq(viewOq, i19);
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewOq.getMeasuredState());
                    int i26 = i23;
                    int i27 = i20;
                    bob bobVar2 = bobVar;
                    int i28 = i19;
                    list2 = arrayList;
                    int i29 = i7;
                    if (kq(viewOq, mode, size, bobVar.csi, fou(oqVar, zKq) + kq(viewOq, zKq) + bob(oqVar, zKq), oqVar, i28, i24, arrayList.size())) {
                        i19 = i28;
                        if (bobVar2.oq() > 0) {
                            kq(list2, bobVar2, i19 > 0 ? i19 - 1 : 0, i26);
                            i23 = bobVar2.rjo + i26;
                        } else {
                            i23 = i26;
                        }
                        if (zKq) {
                            if (oqVar.oq() == -1) {
                                com.bytedance.adsdk.ugeno.csi.kq kqVar2 = this.fou;
                                i8 = i2;
                                i9 = -1;
                                view = viewOq;
                                view.measure(i29, kqVar2.oq(i8, kqVar2.getPaddingTop() + this.fou.getPaddingBottom() + oqVar.suf() + oqVar.mxq() + i23, oqVar.oq()));
                                kq(view, i19);
                            } else {
                                i8 = i2;
                                view = viewOq;
                                i9 = -1;
                            }
                        } else {
                            i8 = i2;
                            view = viewOq;
                            i9 = -1;
                            if (oqVar.kq() == -1) {
                                com.bytedance.adsdk.ugeno.csi.kq kqVar3 = this.fou;
                                view.measure(kqVar3.kq(i8, kqVar3.getPaddingLeft() + this.fou.getPaddingRight() + oqVar.wki() + oqVar.nze() + i23, oqVar.kq()), i29);
                                kq(view, i19);
                            }
                        }
                        bobVar = new bob();
                        i11 = 1;
                        bobVar.syt = 1;
                        i10 = i27;
                        bobVar.csi = i10;
                        bobVar.nze = i19;
                        i13 = Integer.MIN_VALUE;
                        i12 = 0;
                    } else {
                        i8 = i2;
                        i19 = i28;
                        view = viewOq;
                        i9 = -1;
                        bobVar = bobVar2;
                        i10 = i27;
                        i11 = 1;
                        bobVar.syt++;
                        i12 = i24 + 1;
                        i23 = i26;
                        i13 = i22;
                    }
                    bobVar.sns = (bobVar.sns ? 1 : 0) | (oqVar.fou() != 0.0f ? i11 : 0);
                    bobVar.wcx = (bobVar.wcx ? 1 : 0) | (oqVar.csi() != 0.0f ? i11 : 0);
                    int[] iArr = this.kq;
                    if (iArr != null) {
                        iArr[i19] = list2.size();
                    }
                    bobVar.csi += kq(view, zKq) + bob(oqVar, zKq) + fou(oqVar, zKq);
                    bobVar.nn += oqVar.fou();
                    bobVar.ubx += oqVar.csi();
                    this.fou.kq(view, i19, i12, bobVar);
                    int iMax = Math.max(i13, oq(view, zKq) + csi(oqVar, zKq) + rhi(oqVar, zKq) + this.fou.kq(view));
                    bobVar.rjo = Math.max(bobVar.rjo, iMax);
                    if (zKq) {
                        if (this.fou.getFlexWrap() != 2) {
                            bobVar.vvw = Math.max(bobVar.vvw, view.getBaseline() + oqVar.suf());
                        } else {
                            bobVar.vvw = Math.max(bobVar.vvw, (view.getMeasuredHeight() - view.getBaseline()) + oqVar.mxq());
                        }
                    }
                    i14 = i25;
                    if (kq(i19, i14, bobVar)) {
                        kq(list2, bobVar, i19, i23);
                        i23 += bobVar.rjo;
                    }
                    i15 = i5;
                    if (i15 != i9 && list2.size() > 0 && list2.get(list2.size() - i11).mxq >= i15 && i19 >= i15 && i21 == 0) {
                        i23 = -bobVar.kq();
                        i21 = i11;
                    }
                    if (i23 > i3 && i21 != 0) {
                        i6 = iCombineMeasuredStates;
                        kqVar.oq = i6;
                    } else {
                        i24 = i12;
                        i22 = iMax;
                    }
                }
                i19++;
                flexItemCount = i14;
                i16 = i8;
                i20 = i10;
                arrayList = list2;
                size = size;
                mode = mode;
                i17 = i15;
            }
            size = size;
            mode = mode;
            i8 = i16;
            i15 = i17;
            i10 = i20;
            list2 = arrayList;
            i14 = flexItemCount;
            i19++;
            flexItemCount = i14;
            i16 = i8;
            i20 = i10;
            arrayList = list2;
            size = size;
            mode = mode;
            i17 = i15;
        }
        i6 = iCombineMeasuredStates;
        kqVar.oq = i6;
    }

    private int oq(int i, com.bytedance.adsdk.ugeno.csi.oq oqVar, int i2) {
        com.bytedance.adsdk.ugeno.csi.kq kqVar = this.fou;
        int iOq = kqVar.oq(i, kqVar.getPaddingTop() + this.fou.getPaddingBottom() + oqVar.suf() + oqVar.mxq() + i2, oqVar.oq());
        int size = View.MeasureSpec.getSize(iOq);
        if (size > oqVar.nn()) {
            return View.MeasureSpec.makeMeasureSpec(oqVar.nn(), View.MeasureSpec.getMode(iOq));
        }
        return size < oqVar.syt() ? View.MeasureSpec.makeMeasureSpec(oqVar.syt(), View.MeasureSpec.getMode(iOq)) : iOq;
    }

    public void oq(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.fou.getFlexDirection();
        if (flexDirection != 0 && flexDirection != 1) {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        }
        List<bob> flexLinesInternal = this.fou.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.fou.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).rjo = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.fou.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    bob bobVar = new bob();
                    bobVar.rjo = i5;
                    flexLinesInternal.add(0, bobVar);
                    return;
                }
                if (alignContent == 2) {
                    this.fou.setFlexLines(kq(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                bob bobVar2 = new bob();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    bobVar2.rjo = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    bobVar2.rjo = Math.round(size3);
                                }
                                int i6 = bobVar2.rjo;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    bobVar2.rjo = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    bobVar2.rjo = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(bobVar2);
                            }
                            i4++;
                        }
                        this.fou.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.fou.setFlexLines(kq(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    bob bobVar3 = new bob();
                    bobVar3.rjo = size5;
                    for (bob bobVar4 : flexLinesInternal) {
                        arrayList2.add(bobVar3);
                        arrayList2.add(bobVar4);
                        arrayList2.add(bobVar3);
                    }
                    this.fou.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        bob bobVar5 = flexLinesInternal.get(i4);
                        float f3 = bobVar5.rjo + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        bobVar5.rjo = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    private void kq(CompoundButton compoundButton) {
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) compoundButton.getLayoutParams();
        int iRjo = oqVar.rjo();
        int iSyt = oqVar.syt();
        Drawable drawableKq = com.bytedance.adsdk.ugeno.rjo.csi.kq(compoundButton);
        int minimumWidth = drawableKq == null ? 0 : drawableKq.getMinimumWidth();
        int minimumHeight = drawableKq != null ? drawableKq.getMinimumHeight() : 0;
        if (iRjo == -1) {
            iRjo = minimumWidth;
        }
        oqVar.kq(iRjo);
        if (iSyt == -1) {
            iSyt = minimumHeight;
        }
        oqVar.oq(iSyt);
    }

    private int kq(boolean z2) {
        if (z2) {
            return this.fou.getPaddingStart();
        }
        return this.fou.getPaddingTop();
    }

    private int kq(View view, boolean z2) {
        if (z2) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    private void oq(View view, int i, int i2) {
        int measuredHeight;
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - oqVar.wki()) - oqVar.nze()) - this.fou.kq(view), oqVar.rjo()), oqVar.dgq());
        long[] jArr = this.rhi;
        if (jArr != null) {
            measuredHeight = oq(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.GB);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, MemoryConstants.GB);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        kq(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    private int kq(com.bytedance.adsdk.ugeno.csi.oq oqVar, boolean z2) {
        if (z2) {
            return oqVar.kq();
        }
        return oqVar.oq();
    }

    private boolean kq(View view, int i, int i2, int i3, int i4, com.bytedance.adsdk.ugeno.csi.oq oqVar, int i5, int i6, int i7) {
        if (this.fou.getFlexWrap() == 0) {
            return false;
        }
        if (oqVar.ubx()) {
            return bob;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.fou.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iKq = this.fou.kq(view, i5, i6);
        if (iKq > 0) {
            i4 += iKq;
        }
        if (i2 < i3 + i4) {
            return bob;
        }
        return false;
    }

    private boolean kq(int i, int i2, bob bobVar) {
        if (i != i2 - 1 || bobVar.oq() == 0) {
            return false;
        }
        return bob;
    }

    private void kq(List<bob> list, bob bobVar, int i, int i2) {
        bobVar.wki = i2;
        this.fou.kq(bobVar);
        bobVar.mxq = i;
        list.add(bobVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x003d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    private void kq(View view, int i) {
        boolean z2;
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iRjo = oqVar.rjo();
        boolean z3 = bob;
        if (measuredWidth < iRjo) {
            measuredWidth = oqVar.rjo();
        } else {
            if (measuredWidth > oqVar.dgq()) {
                measuredWidth = oqVar.dgq();
            } else {
                z2 = false;
            }
            if (measuredHeight < oqVar.syt()) {
                measuredHeight = oqVar.syt();
            } else if (measuredHeight > oqVar.nn()) {
                measuredHeight = oqVar.nn();
            } else {
                z3 = z2;
            }
            if (z3) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, MemoryConstants.GB);
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.GB);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                kq(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            }
        }
        z2 = true;
        if (measuredHeight < oqVar.syt()) {
            measuredHeight = oqVar.syt();
        } else if (measuredHeight > oqVar.nn()) {
            measuredHeight = oqVar.nn();
        } else {
            z3 = z2;
        }
        if (z3) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth, MemoryConstants.GB);
            int iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.GB);
            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
            kq(i, iMakeMeasureSpec3, iMakeMeasureSpec4, view);
        }
    }

    public void kq(int i, int i2) {
        kq(i, i2, 0);
    }

    public void kq(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        bob(this.fou.getFlexItemCount());
        if (i3 >= this.fou.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.fou.getFlexDirection();
        int flexDirection2 = this.fou.getFlexDirection();
        if (flexDirection2 != 0 && flexDirection2 != 1) {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
            }
            int mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode != 1073741824) {
                size = this.fou.getLargestMainSize();
            }
            paddingLeft = this.fou.getPaddingTop();
            paddingRight = this.fou.getPaddingBottom();
        } else {
            int mode2 = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.fou.getLargestMainSize();
            if (mode2 != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.fou.getPaddingLeft();
            paddingRight = this.fou.getPaddingRight();
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.kq;
        List<bob> flexLinesInternal = this.fou.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            bob bobVar = flexLinesInternal.get(i5);
            int i6 = bobVar.csi;
            if (i6 < size && bobVar.sns) {
                kq(i, i2, bobVar, size, i4, false);
            } else if (i6 > size && bobVar.wcx) {
                oq(i, i2, bobVar, size, i4, false);
            }
        }
    }

    private void kq(int i, int i2, bob bobVar, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        int iMax;
        double d;
        int i7;
        double d2;
        float f = bobVar.nn;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = bobVar.csi)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        bobVar.csi = i4 + bobVar.rhi;
        if (!z2) {
            bobVar.rjo = Target.SIZE_ORIGINAL;
        }
        int i8 = 0;
        boolean z3 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < bobVar.syt) {
            int i10 = bobVar.nze + i8;
            View viewOq = this.fou.oq(i10);
            if (viewOq == null || viewOq.getVisibility() == 8) {
                i6 = i5;
            } else {
                com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) viewOq.getLayoutParams();
                int flexDirection = this.fou.getFlexDirection();
                if (flexDirection != 0 && flexDirection != 1) {
                    int measuredHeight = viewOq.getMeasuredHeight();
                    long[] jArr = this.rhi;
                    if (jArr != null) {
                        measuredHeight = oq(jArr[i10]);
                    }
                    int measuredWidth = viewOq.getMeasuredWidth();
                    long[] jArr2 = this.rhi;
                    if (jArr2 != null) {
                        measuredWidth = kq(jArr2[i10]);
                    }
                    if (this.csi[i10] || oqVar.fou() <= f2) {
                        i7 = i5;
                    } else {
                        float fFou = measuredHeight + (oqVar.fou() * f3);
                        if (i8 == bobVar.syt - 1) {
                            fFou += f4;
                            f4 = f2;
                        }
                        int iRound = Math.round(fFou);
                        if (iRound > oqVar.nn()) {
                            iRound = oqVar.nn();
                            this.csi[i10] = bob;
                            bobVar.nn -= oqVar.fou();
                            i7 = i5;
                            z3 = bob;
                        } else {
                            f4 += fFou - iRound;
                            i7 = i5;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                iRound++;
                                d2 = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d2 = d3 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int iKq = kq(i, oqVar, bobVar.wki);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, MemoryConstants.GB);
                        viewOq.measure(iKq, iMakeMeasureSpec);
                        measuredWidth = viewOq.getMeasuredWidth();
                        int measuredHeight2 = viewOq.getMeasuredHeight();
                        kq(i10, iKq, iMakeMeasureSpec, viewOq);
                        measuredHeight = measuredHeight2;
                    }
                    iMax = Math.max(i9, measuredWidth + oqVar.wki() + oqVar.nze() + this.fou.kq(viewOq));
                    bobVar.csi += measuredHeight + oqVar.suf() + oqVar.mxq();
                    i6 = i7;
                } else {
                    int i11 = i5;
                    int measuredWidth2 = viewOq.getMeasuredWidth();
                    long[] jArr3 = this.rhi;
                    if (jArr3 != null) {
                        measuredWidth2 = kq(jArr3[i10]);
                    }
                    int measuredHeight3 = viewOq.getMeasuredHeight();
                    long[] jArr4 = this.rhi;
                    i6 = i11;
                    if (jArr4 != null) {
                        measuredHeight3 = oq(jArr4[i10]);
                    }
                    if (!this.csi[i10] && oqVar.fou() > 0.0f) {
                        float fFou2 = measuredWidth2 + (oqVar.fou() * f3);
                        if (i8 == bobVar.syt - 1) {
                            fFou2 += f4;
                            f4 = 0.0f;
                        }
                        int iRound2 = Math.round(fFou2);
                        if (iRound2 > oqVar.dgq()) {
                            iRound2 = oqVar.dgq();
                            this.csi[i10] = bob;
                            bobVar.nn -= oqVar.fou();
                            z3 = true;
                        } else {
                            f4 += fFou2 - iRound2;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d = d4 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int iOq = oq(i2, oqVar, bobVar.wki);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, MemoryConstants.GB);
                        viewOq.measure(iMakeMeasureSpec2, iOq);
                        int measuredWidth3 = viewOq.getMeasuredWidth();
                        int measuredHeight4 = viewOq.getMeasuredHeight();
                        kq(i10, iMakeMeasureSpec2, iOq, viewOq);
                        measuredWidth2 = measuredWidth3;
                        measuredHeight3 = measuredHeight4;
                    }
                    int iMax2 = Math.max(i9, measuredHeight3 + oqVar.suf() + oqVar.mxq() + this.fou.kq(viewOq));
                    bobVar.csi += measuredWidth2 + oqVar.wki() + oqVar.nze();
                    iMax = iMax2;
                }
                bobVar.rjo = Math.max(bobVar.rjo, iMax);
                i9 = iMax;
            }
            i8++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i12 = i5;
        if (!z3 || i12 == bobVar.csi) {
            return;
        }
        kq(i, i2, bobVar, i3, i4, bob);
    }

    private int kq(int i, com.bytedance.adsdk.ugeno.csi.oq oqVar, int i2) {
        com.bytedance.adsdk.ugeno.csi.kq kqVar = this.fou;
        int iKq = kqVar.kq(i, kqVar.getPaddingLeft() + this.fou.getPaddingRight() + oqVar.wki() + oqVar.nze() + i2, oqVar.kq());
        int size = View.MeasureSpec.getSize(iKq);
        if (size > oqVar.dgq()) {
            return View.MeasureSpec.makeMeasureSpec(oqVar.dgq(), View.MeasureSpec.getMode(iKq));
        }
        return size < oqVar.rjo() ? View.MeasureSpec.makeMeasureSpec(oqVar.rjo(), View.MeasureSpec.getMode(iKq)) : iKq;
    }

    private List<bob> kq(List<bob> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        bob bobVar = new bob();
        bobVar.rjo = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(bobVar);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(bobVar);
            }
        }
        return arrayList;
    }

    public void kq() {
        kq(0);
    }

    public void kq(int i) {
        View viewOq;
        if (i >= this.fou.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.fou.getFlexDirection();
        if (this.fou.getAlignItems() == 4) {
            int[] iArr = this.kq;
            List<bob> flexLinesInternal = this.fou.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                bob bobVar = flexLinesInternal.get(i2);
                int i3 = bobVar.syt;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = bobVar.nze + i4;
                    if (i4 < this.fou.getFlexItemCount() && (viewOq = this.fou.oq(i5)) != null && viewOq.getVisibility() != 8) {
                        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) viewOq.getLayoutParams();
                        if (oqVar.rhi() == -1 || oqVar.rhi() == 4) {
                            if (flexDirection != 0 && flexDirection != 1) {
                                if (flexDirection != 2 && flexDirection != 3) {
                                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                                }
                                oq(viewOq, bobVar.rjo, i5);
                            } else {
                                kq(viewOq, bobVar.rjo, i5);
                            }
                        }
                    }
                }
            }
            return;
        }
        for (bob bobVar2 : this.fou.getFlexLinesInternal()) {
            for (Integer num : bobVar2.suf) {
                View viewOq2 = this.fou.oq(num.intValue());
                if (flexDirection != 0 && flexDirection != 1) {
                    if (flexDirection != 2 && flexDirection != 3) {
                        throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                    }
                    oq(viewOq2, bobVar2.rjo, num.intValue());
                } else {
                    kq(viewOq2, bobVar2.rjo, num.intValue());
                }
            }
        }
    }

    private void kq(View view, int i, int i2) {
        int measuredWidth;
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - oqVar.suf()) - oqVar.mxq()) - this.fou.kq(view), oqVar.syt()), oqVar.nn());
        long[] jArr = this.rhi;
        if (jArr != null) {
            measuredWidth = kq(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, MemoryConstants.GB);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, MemoryConstants.GB);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        kq(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    public void kq(View view, bob bobVar, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) view.getLayoutParams();
        int alignItems = this.fou.getAlignItems();
        if (oqVar.rhi() != -1) {
            alignItems = oqVar.rhi();
        }
        int i5 = bobVar.rjo;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.fou.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - oqVar.mxq(), i3, i6 - oqVar.mxq());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + oqVar.suf(), i3, (i4 - i5) + view.getMeasuredHeight() + oqVar.suf());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + oqVar.suf()) - oqVar.mxq()) / 2;
                if (this.fou.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.fou.getFlexWrap() != 2) {
                    int iMax = Math.max(bobVar.vvw - view.getBaseline(), oqVar.suf());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((bobVar.vvw - view.getMeasuredHeight()) + view.getBaseline(), oqVar.mxq());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.fou.getFlexWrap() != 2) {
            view.layout(i, i2 + oqVar.suf(), i3, i4 + oqVar.suf());
        } else {
            view.layout(i, i2 - oqVar.mxq(), i3, i4 - oqVar.mxq());
        }
    }

    public void kq(View view, bob bobVar, boolean z2, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.csi.oq oqVar = (com.bytedance.adsdk.ugeno.csi.oq) view.getLayoutParams();
        int alignItems = this.fou.getAlignItems();
        if (oqVar.rhi() != -1) {
            alignItems = oqVar.rhi();
        }
        int i5 = bobVar.rjo;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z2) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - oqVar.nze(), i2, ((i3 + i5) - view.getMeasuredWidth()) - oqVar.nze(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + oqVar.wki(), i2, (i3 - i5) + view.getMeasuredWidth() + oqVar.wki(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + com.bytedance.adsdk.ugeno.rjo.rhi.kq(marginLayoutParams)) - com.bytedance.adsdk.ugeno.rjo.rhi.oq(marginLayoutParams)) / 2;
                if (!z2) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z2) {
            view.layout(i + oqVar.wki(), i2, i3 + oqVar.wki(), i4);
        } else {
            view.layout(i - oqVar.nze(), i2, i3 - oqVar.nze(), i4);
        }
    }

    private void kq(int i, int i2, int i3, View view) {
        long[] jArr = this.oq;
        if (jArr != null) {
            jArr[i] = oq(i2, i3);
        }
        long[] jArr2 = this.rhi;
        if (jArr2 != null) {
            jArr2[i] = oq(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }
}
