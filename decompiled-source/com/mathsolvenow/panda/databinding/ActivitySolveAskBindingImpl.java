package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.flexbox.FlexboxLayout;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.TitleView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivitySolveAskBindingImpl extends ActivitySolveAskBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts b = null;

    @Nullable
    public static final SparseIntArray c;
    public long a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        c = sparseIntArray;
        sparseIntArray.put(R.id.main, 1);
        sparseIntArray.put(R.id.titleView, 2);
        sparseIntArray.put(R.id.layoutScrollAsk, 3);
        sparseIntArray.put(R.id.layoutMsg, 4);
        sparseIntArray.put(R.id.layoutSendAsk, 5);
        sparseIntArray.put(R.id.layoutBottomFast, 6);
        sparseIntArray.put(R.id.layoutExplain, 7);
        sparseIntArray.put(R.id.tvExplain, 8);
        sparseIntArray.put(R.id.layoutWrong, 9);
        sparseIntArray.put(R.id.tvWrongFlag, 10);
        sparseIntArray.put(R.id.tvWrong, 11);
        sparseIntArray.put(R.id.solvelyInputView, 12);
    }

    public ActivitySolveAskBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, b, c));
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

    public ActivitySolveAskBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FlexboxLayout) objArr[6], (StatusBarHolderLinearLayout) objArr[0], (ShapeFrameLayout) objArr[7], (LinearLayout) objArr[4], (NestedScrollView) objArr[3], (ConstraintLayout) objArr[5], (ShapeLinearLayout) objArr[9], (ConstraintLayout) objArr[1], (SolvelyInputView) objArr[12], (TitleView) objArr[2], (AppCompatTextView) objArr[8], (AutofitTextView) objArr[11], (AutofitTextView) objArr[10]);
        this.a = -1L;
        this.layoutCore.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
