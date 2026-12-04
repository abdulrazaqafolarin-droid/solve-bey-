package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.FaqAreaView;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.TitleView;
import com.mathsolvenow.panda.ui.view.VipPurchasedView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityVipPurchasedBindingImpl extends ActivityVipPurchasedBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.layoutIntroduceMoreAi, 2);
        sparseIntArray.put(R.id.titleView, 3);
        sparseIntArray.put(R.id.main, 4);
        sparseIntArray.put(R.id.vipPurchasedView, 5);
        sparseIntArray.put(R.id.tvBenefits, 6);
        sparseIntArray.put(R.id.viewFAQ, 7);
    }

    public ActivityVipPurchasedBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, b, c));
    }

    public void executeBindings() {
        synchronized (this) {
            this.a = 0L;
        }
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            try {
                return this.a != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.a = 1L;
        }
        requestRebind();
    }

    public boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActivityVipPurchasedBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        FrameLayout frameLayout = (FrameLayout) objArr[1];
        Object obj = objArr[2];
        super(dataBindingComponent, view, 0, frameLayout, obj != null ? LayoutVipIntroduceMoreAiBinding.bind((View) obj) : null, (StatusBarHolderLinearLayout) objArr[0], (ConstraintLayout) objArr[4], (TitleView) objArr[3], (AppCompatTextView) objArr[6], (FaqAreaView) objArr[7], (VipPurchasedView) objArr[5]);
        this.a = -1L;
        this.groupDivider.setTag(null);
        this.layoutVipRoot.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
