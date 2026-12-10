package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityWebHostBinding extends ViewDataBinding {

    @NonNull
    public final FragmentContainerView webHost;

    public ActivityWebHostBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.webHost = fragmentContainerView;
    }

    public static ActivityWebHostBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityWebHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityWebHostBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityWebHostBinding) ViewDataBinding.bind(obj, view, R.layout.activity_web_host);
    }

    @NonNull
    @Deprecated
    public static ActivityWebHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityWebHostBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_web_host, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityWebHostBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityWebHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityWebHostBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_web_host, (ViewGroup) null, false, obj);
    }
}
