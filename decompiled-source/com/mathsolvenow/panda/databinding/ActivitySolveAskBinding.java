package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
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
public abstract class ActivitySolveAskBinding extends ViewDataBinding {

    @NonNull
    public final FlexboxLayout layoutBottomFast;

    @NonNull
    public final StatusBarHolderLinearLayout layoutCore;

    @NonNull
    public final ShapeFrameLayout layoutExplain;

    @NonNull
    public final LinearLayout layoutMsg;

    @NonNull
    public final NestedScrollView layoutScrollAsk;

    @NonNull
    public final ConstraintLayout layoutSendAsk;

    @NonNull
    public final ShapeLinearLayout layoutWrong;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final SolvelyInputView solvelyInputView;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvExplain;

    @NonNull
    public final AutofitTextView tvWrong;

    @NonNull
    public final AutofitTextView tvWrongFlag;

    public ActivitySolveAskBinding(Object obj, View view, int i, FlexboxLayout flexboxLayout, StatusBarHolderLinearLayout statusBarHolderLinearLayout, ShapeFrameLayout shapeFrameLayout, LinearLayout linearLayout, NestedScrollView nestedScrollView, ConstraintLayout constraintLayout, ShapeLinearLayout shapeLinearLayout, ConstraintLayout constraintLayout2, SolvelyInputView solvelyInputView, TitleView titleView, AppCompatTextView appCompatTextView, AutofitTextView autofitTextView, AutofitTextView autofitTextView2) {
        super(obj, view, i);
        this.layoutBottomFast = flexboxLayout;
        this.layoutCore = statusBarHolderLinearLayout;
        this.layoutExplain = shapeFrameLayout;
        this.layoutMsg = linearLayout;
        this.layoutScrollAsk = nestedScrollView;
        this.layoutSendAsk = constraintLayout;
        this.layoutWrong = shapeLinearLayout;
        this.main = constraintLayout2;
        this.solvelyInputView = solvelyInputView;
        this.titleView = titleView;
        this.tvExplain = appCompatTextView;
        this.tvWrong = autofitTextView;
        this.tvWrongFlag = autofitTextView2;
    }

    public static ActivitySolveAskBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySolveAskBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySolveAskBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivitySolveAskBinding) ViewDataBinding.bind(obj, view, R.layout.activity_solve_ask);
    }

    @NonNull
    @Deprecated
    public static ActivitySolveAskBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivitySolveAskBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solve_ask, viewGroup, z, obj);
    }

    @NonNull
    public static ActivitySolveAskBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivitySolveAskBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivitySolveAskBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solve_ask, (ViewGroup) null, false, obj);
    }
}
