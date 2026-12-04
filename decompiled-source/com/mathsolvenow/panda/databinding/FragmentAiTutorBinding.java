package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.main.aitutor.ChatWebView;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class FragmentAiTutorBinding extends ViewDataBinding {

    @NonNull
    public final ChatWebView chatWebView;

    @NonNull
    public final LinearLayout layoutContent;

    @NonNull
    public final SolvelyInputView solvelyInputView;

    @NonNull
    public final View statusBarPlaceholder;

    @NonNull
    public final TitleView titleView;

    public FragmentAiTutorBinding(Object obj, View view, int i, ChatWebView chatWebView, LinearLayout linearLayout, SolvelyInputView solvelyInputView, View view2, TitleView titleView) {
        super(obj, view, i);
        this.chatWebView = chatWebView;
        this.layoutContent = linearLayout;
        this.solvelyInputView = solvelyInputView;
        this.statusBarPlaceholder = view2;
        this.titleView = titleView;
    }

    public static FragmentAiTutorBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static FragmentAiTutorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentAiTutorBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentAiTutorBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_ai_tutor);
    }

    @NonNull
    @Deprecated
    public static FragmentAiTutorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentAiTutorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_ai_tutor, viewGroup, z, obj);
    }

    @NonNull
    public static FragmentAiTutorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static FragmentAiTutorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentAiTutorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_ai_tutor, (ViewGroup) null, false, obj);
    }
}
