package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityAboutMeBindingImpl extends ActivityAboutMeBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts c = null;

    @Nullable
    public static final SparseIntArray d;

    @NonNull
    public final StatusBarHolderLinearLayout a;
    public long b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d = sparseIntArray;
        sparseIntArray.put(R.id.titleView, 1);
        sparseIntArray.put(R.id.layoutScroll, 2);
        sparseIntArray.put(R.id.main, 3);
        sparseIntArray.put(R.id.ivAboutTop, 4);
        sparseIntArray.put(R.id.tvTitleTop, 5);
        sparseIntArray.put(R.id.tvTitleDes, 6);
        sparseIntArray.put(R.id.ivFeatures, 7);
        sparseIntArray.put(R.id.tvFeatures, 8);
        sparseIntArray.put(R.id.barrierFeatures, 9);
        sparseIntArray.put(R.id.layoutFeatures, 10);
        sparseIntArray.put(R.id.ivWhy, 11);
        sparseIntArray.put(R.id.tvWhy, 12);
        sparseIntArray.put(R.id.barrierWhy, 13);
        sparseIntArray.put(R.id.layoutWhy, 14);
        sparseIntArray.put(R.id.tvWhyDes, 15);
        sparseIntArray.put(R.id.ivCore, 16);
        sparseIntArray.put(R.id.tvCore, 17);
        sparseIntArray.put(R.id.barrierCore, 18);
        sparseIntArray.put(R.id.layoutCore, 19);
        sparseIntArray.put(R.id.tvAboutBottom, 20);
        sparseIntArray.put(R.id.tvTerms, 21);
        sparseIntArray.put(R.id.tvPrivacy, 22);
    }

    public ActivityAboutMeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, c, d));
    }

    public void executeBindings() {
        synchronized (this) {
            this.b = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.b != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.b = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    public ActivityAboutMeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Barrier) objArr[18], (Barrier) objArr[9], (Barrier) objArr[13], (AppCompatImageView) objArr[4], (AppCompatImageView) objArr[16], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[11], (ShapeLinearLayout) objArr[19], (ShapeLinearLayout) objArr[10], (NestedScrollView) objArr[2], (ShapeLinearLayout) objArr[14], (ConstraintLayout) objArr[3], (TitleView) objArr[1], (AppCompatTextView) objArr[20], (AppCompatTextView) objArr[17], (AppCompatTextView) objArr[8], (AppCompatTextView) objArr[22], (AppCompatTextView) objArr[21], (AppCompatTextView) objArr[6], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[12], (AppCompatTextView) objArr[15]);
        this.b = -1L;
        StatusBarHolderLinearLayout statusBarHolderLinearLayout = (StatusBarHolderLinearLayout) objArr[0];
        this.a = statusBarHolderLinearLayout;
        statusBarHolderLinearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
