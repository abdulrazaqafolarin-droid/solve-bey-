package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.calculator.MyTogglesView;
import com.mathsolvenow.panda.ui.calculator.keyboard.MathKeyBoard;
import com.mathsolvenow.panda.ui.calculator.widgets.CalResult;
import com.mathsolvenow.panda.ui.calculator.widgets.MathBox;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityCalculatorBinding extends ViewDataBinding {

    @NonNull
    public final MathKeyBoard keyboard;

    @NonNull
    public final MathBox mathbox;

    @NonNull
    public final CalResult result;

    @NonNull
    public final TitleView titleView;

    @NonNull
    public final MyTogglesView viewToggles;

    public ActivityCalculatorBinding(Object obj, View view, int i, MathKeyBoard mathKeyBoard, MathBox mathBox, CalResult calResult, TitleView titleView, MyTogglesView myTogglesView) {
        super(obj, view, i);
        this.keyboard = mathKeyBoard;
        this.mathbox = mathBox;
        this.result = calResult;
        this.titleView = titleView;
        this.viewToggles = myTogglesView;
    }

    public static ActivityCalculatorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityCalculatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityCalculatorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityCalculatorBinding) ViewDataBinding.bind(obj, view, R.layout.activity_calculator);
    }

    @NonNull
    @Deprecated
    public static ActivityCalculatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityCalculatorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_calculator, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityCalculatorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityCalculatorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityCalculatorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_calculator, (ViewGroup) null, false, obj);
    }
}
