package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.ui.view.DotProgressBar;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityGraphBinding extends ViewDataBinding {

    @NonNull
    public final DotProgressBar graphLoading;

    @NonNull
    public final TeXView graphView;

    @NonNull
    public final Group groupGraphLoading;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final AppCompatTextView tvGraphLoadingMsg;

    public ActivityGraphBinding(Object obj, View view, int i, DotProgressBar dotProgressBar, TeXView teXView, Group group, ConstraintLayout constraintLayout, TitleView titleView, AppCompatTextView appCompatTextView) {
        super(obj, view, i);
        this.graphLoading = dotProgressBar;
        this.graphView = teXView;
        this.groupGraphLoading = group;
        this.main = constraintLayout;
        this.titleView = titleView;
        this.tvGraphLoadingMsg = appCompatTextView;
    }

    public static ActivityGraphBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityGraphBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityGraphBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityGraphBinding) ViewDataBinding.bind(obj, view, R.layout.activity_graph);
    }

    @NonNull
    @Deprecated
    public static ActivityGraphBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityGraphBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_graph, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityGraphBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityGraphBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityGraphBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_graph, (ViewGroup) null, false, obj);
    }
}
