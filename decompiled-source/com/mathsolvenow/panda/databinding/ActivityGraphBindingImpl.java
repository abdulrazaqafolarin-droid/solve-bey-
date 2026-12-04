package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.ui.view.DotProgressBar;
import com.mathsolvenow.panda.ui.view.StatusBarHolderLinearLayout;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class ActivityGraphBindingImpl extends ActivityGraphBinding {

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
        sparseIntArray.put(R.id.main, 1);
        sparseIntArray.put(R.id.titleView, 2);
        sparseIntArray.put(R.id.graphView, 3);
        sparseIntArray.put(R.id.graphLoading, 4);
        sparseIntArray.put(R.id.tvGraphLoadingMsg, 5);
        sparseIntArray.put(R.id.groupGraphLoading, 6);
    }

    public ActivityGraphBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, c, d));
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

    public ActivityGraphBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (DotProgressBar) objArr[4], (TeXView) objArr[3], (Group) objArr[6], (ConstraintLayout) objArr[1], (TitleView) objArr[2], (AppCompatTextView) objArr[5]);
        this.b = -1L;
        StatusBarHolderLinearLayout statusBarHolderLinearLayout = (StatusBarHolderLinearLayout) objArr[0];
        this.a = statusBarHolderLinearLayout;
        statusBarHolderLinearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
