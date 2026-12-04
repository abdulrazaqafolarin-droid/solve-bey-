package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class FragmentMathKeyboardBinding extends ViewDataBinding {

    @NonNull
    public final RecyclerView recyclerView;

    public FragmentMathKeyboardBinding(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.recyclerView = recyclerView;
    }

    public static FragmentMathKeyboardBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentMathKeyboardBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentMathKeyboardBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_math_keyboard);
    }

    @NonNull
    @Deprecated
    public static FragmentMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentMathKeyboardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_math_keyboard, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentMathKeyboardBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentMathKeyboardBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_math_keyboard, (ViewGroup) null, false, obj);
    }
}
