package com.bytedance.adsdk.ugeno.csi;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
interface kq {
    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<bob> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    int kq(int i, int i2, int i3);

    int kq(View view);

    int kq(View view, int i, int i2);

    View kq(int i);

    void kq(View view, int i, int i2, bob bobVar);

    void kq(bob bobVar);

    boolean kq();

    int oq(int i, int i2, int i3);

    View oq(int i);

    void setFlexLines(List<bob> list);
}
