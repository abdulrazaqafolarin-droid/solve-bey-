package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager2.widget.ViewPager2;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ViewMathKeyboardBinding extends ViewDataBinding {

    @NonNull
    public final ViewPager2 viewPager2;

    public ViewMathKeyboardBinding(Object obj, View view, int i, ViewPager2 viewPager2) {
        super(obj, view, i);
        this.viewPager2 = viewPager2;
    }

    public static ViewMathKeyboardBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ViewMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ViewMathKeyboardBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ViewMathKeyboardBinding) ViewDataBinding.bind(obj, view, R.layout.view_math_keyboard);
    }

    @NonNull
    @Deprecated
    public static ViewMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ViewMathKeyboardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_math_keyboard, viewGroup, z, obj);
    }

    @NonNull
    public static ViewMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ViewMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ViewMathKeyboardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.view_math_keyboard, (ViewGroup) null, false, obj);
    }
}
