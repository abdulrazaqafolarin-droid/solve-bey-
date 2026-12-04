package com.mathsolvenow.libbaseimpl.base;

import android.os.Bundle;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.libbase.fragment.BaseVmDbFragment;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt;
import com.mathsolvenow.libbaseimpl.ext.LoadingDialogExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH&J\b\u0010\f\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\tH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\tH\u0016J\b\u0010\u0015\u001a\u00020\tH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/base/BaseFragment;", "VM", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "DB", "Landroidx/databinding/ViewDataBinding;", "Lcom/mathsolvenow/libbase/fragment/BaseVmDbFragment;", "<init>", "()V", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "lazyLoadData", "createObserver", "initData", "showLoading", "message", "", "isCancel", "", "dismissLoading", "onPause", "lazyLoadTime", "", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseFragment<VM extends BaseViewModel, DB extends ViewDataBinding> extends BaseVmDbFragment<VM, DB> {
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void dismissLoading() {
        LoadingDialogExtKt.dismissLoadingExt(this);
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public abstract void initView(@Nullable Bundle savedInstanceState);

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public long lazyLoadTime() {
        return 300L;
    }

    public void onPause() {
        super.onPause();
        CustomViewExtKt.hideSoftKeyboard(getActivity());
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void showLoading(@NotNull String message, boolean isCancel) {
        Intrinsics.checkNotNullParameter(message, "message");
        LoadingDialogExtKt.showLoadingExt(this, message, isCancel);
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void createObserver() {
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initData() {
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void lazyLoadData() {
    }
}
