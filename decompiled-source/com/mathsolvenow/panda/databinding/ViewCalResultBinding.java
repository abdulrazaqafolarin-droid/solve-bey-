package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import me.grantland.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ViewCalResultBinding extends ViewDataBinding {

    @NonNull
    public final AutofitTextView tvResult;

    public ViewCalResultBinding(Object obj, View view, int i, AutofitTextView autofitTextView) {
        super(obj, view, i);
        this.tvResult = autofitTextView;
    }

    public static ViewCalResultBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewCalResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewCalResultBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewCalResultBinding) ViewDataBinding.bind(obj, view, R.layout.view_cal_result);
    }

    @NonNull
    @Deprecated
    public static ViewCalResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ViewCalResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_cal_result, viewGroup, z, obj);
    }

    @NonNull
    public static ViewCalResultBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewCalResultBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewCalResultBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_cal_result, (ViewGroup) null, false, obj);
    }
}
