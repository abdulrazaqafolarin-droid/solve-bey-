package com.mathsolvenow.panda.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.HelpfulSolutionView;
import com.mathsolvenow.panda.ui.view.UpgradeVipView;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public class LayoutAnswerAttemptPlaceholderBindingImpl extends LayoutAnswerAttemptPlaceholderBinding {

    @Nullable
    public static final ViewDataBinding.IncludedLayouts c = null;

    @Nullable
    public static final SparseIntArray d;

    @NonNull
    public final ConstraintLayout a;
    public long b;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d = sparseIntArray;
        sparseIntArray.put(R.id.placeholderView, 1);
        sparseIntArray.put(R.id.ly_steps, 2);
        sparseIntArray.put(R.id.upgradeVipView, 3);
        sparseIntArray.put(R.id.helpfulSolutionView, 4);
        sparseIntArray.put(R.id.layoutAskHistory, 5);
        sparseIntArray.put(R.id.viewAskHistory, 6);
        sparseIntArray.put(R.id.tvAskHistory, 7);
        sparseIntArray.put(R.id.viewAskHistoryArrow, 8);
        sparseIntArray.put(R.id.errorView, 9);
        sparseIntArray.put(R.id.imgEorroView, 10);
        sparseIntArray.put(R.id.animationLayout, 11);
        sparseIntArray.put(R.id.solveAnimationView, 12);
        sparseIntArray.put(R.id.tvSolveAnimation, 13);
    }

    public LayoutAnswerAttemptPlaceholderBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 14, c, d));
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

    public LayoutAnswerAttemptPlaceholderBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ConstraintLayout) objArr[11], (LinearLayout) objArr[9], (HelpfulSolutionView) objArr[4], (AppCompatImageView) objArr[10], (ConstraintLayout) objArr[5], (LinearLayout) objArr[2], (View) objArr[1], (LottieAnimationView) objArr[12], (AppCompatTextView) objArr[7], (AutofitTextView) objArr[13], (UpgradeVipView) objArr[3], (View) objArr[6], (View) objArr[8]);
        this.b = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.a = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
