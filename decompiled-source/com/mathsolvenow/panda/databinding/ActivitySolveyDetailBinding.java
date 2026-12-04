package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.detail.HelpfulSolutionView;
import com.mathsolvenow.panda.ui.view.RoundCornerImageView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivitySolveyDetailBinding extends ViewDataBinding {

    @NonNull
    public final TextView btnBack;

    @NonNull
    public final LinearLayout lySteps;

    @NonNull
    public final HelpfulSolutionView viewHelpfulSolution;

    @NonNull
    public final RoundCornerImageView viewImage;

    public ActivitySolveyDetailBinding(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, HelpfulSolutionView helpfulSolutionView, RoundCornerImageView roundCornerImageView) {
        super(obj, view, i);
        this.btnBack = textView;
        this.lySteps = linearLayout;
        this.viewHelpfulSolution = helpfulSolutionView;
        this.viewImage = roundCornerImageView;
    }

    public static ActivitySolveyDetailBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivitySolveyDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivitySolveyDetailBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivitySolveyDetailBinding) ViewDataBinding.bind(obj, view, R.layout.activity_solvey_detail);
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivitySolveyDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_detail, viewGroup, z, obj);
    }

    @NonNull
    public static ActivitySolveyDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivitySolveyDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivitySolveyDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_solvey_detail, (ViewGroup) null, false, obj);
    }
}
