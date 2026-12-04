package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class FragmentPlaceholderBinding extends ViewDataBinding {

    @NonNull
    public final LinearLayout errorView;

    @NonNull
    public final FrameLayout fragmentContainer;

    @NonNull
    public final Button retryButton;

    public FragmentPlaceholderBinding(Object obj, View view, int i, LinearLayout linearLayout, FrameLayout frameLayout, Button button) {
        super(obj, view, i);
        this.errorView = linearLayout;
        this.fragmentContainer = frameLayout;
        this.retryButton = button;
    }

    public static FragmentPlaceholderBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlaceholderBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentPlaceholderBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_placeholder);
    }

    @NonNull
    @Deprecated
    public static FragmentPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_placeholder, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentPlaceholderBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentPlaceholderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_placeholder, (ViewGroup) null, false, obj);
    }
}
