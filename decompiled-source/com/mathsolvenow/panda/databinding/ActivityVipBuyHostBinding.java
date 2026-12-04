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
public abstract class ActivityVipBuyHostBinding extends ViewDataBinding {

    @NonNull
    public final FragmentContainerView paywallContainer;

    public ActivityVipBuyHostBinding(Object obj, View view, int i, FragmentContainerView fragmentContainerView) {
        super(obj, view, i);
        this.paywallContainer = fragmentContainerView;
    }

    public static ActivityVipBuyHostBinding bind(@NonNull View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    public static ActivityVipBuyHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return inflate(layoutInflater, viewGroup, z, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static ActivityVipBuyHostBinding bind(@NonNull View view, @Nullable Object obj) {
        return (ActivityVipBuyHostBinding) ViewDataBinding.bind(obj, view, R.layout.activity_vip_buy_host);
    }

    @NonNull
    @Deprecated
    public static ActivityVipBuyHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (ActivityVipBuyHostBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_buy_host, viewGroup, z, obj);
    }

    @NonNull
    public static ActivityVipBuyHostBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.getDefaultComponent());
    }

    @NonNull
    @Deprecated
    public static ActivityVipBuyHostBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (ActivityVipBuyHostBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.activity_vip_buy_host, (ViewGroup) null, false, obj);
    }
}
