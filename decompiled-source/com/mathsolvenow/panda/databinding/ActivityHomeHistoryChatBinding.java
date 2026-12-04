package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentContainerView;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.ui.view.TitleView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public abstract class ActivityHomeHistoryChatBinding extends ViewDataBinding {

    @NonNull
    public final FragmentContainerView contentHost;

    @NonNull
    public final LinearLayout layoutRoot;

    @NonNull
    public final TitleView titleView;

    public ActivityHomeHistoryChatBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView, LinearLayout linearLayout, TitleView titleView) {
        super(obj, view, i);
        this.contentHost = fragmentContainerView;
        this.layoutRoot = linearLayout;
        this.titleView = titleView;
    }

    public static ActivityHomeHistoryChatBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityHomeHistoryChatBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityHomeHistoryChatBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityHomeHistoryChatBinding) ViewDataBinding.bind(obj, view, R.layout.activity_home_history_chat);
    }

    @NonNull
    @Deprecated
    public static ActivityHomeHistoryChatBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityHomeHistoryChatBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_home_history_chat, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityHomeHistoryChatBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityHomeHistoryChatBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityHomeHistoryChatBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_home_history_chat, (ViewGroup) null, false, obj);
    }
}
