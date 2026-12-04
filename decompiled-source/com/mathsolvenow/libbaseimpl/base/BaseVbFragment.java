package com.mathsolvenow.libbaseimpl.base;

import androidx.viewbinding.ViewBinding;
import com.mathsolvenow.libbase.fragment.BaseVmVbFragment;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.CustomViewExtKt;
import com.mathsolvenow.libbaseimpl.ext.LoadingDialogExtKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BaseVbFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/base/BaseVbFragment;", "VM", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "VB", "Landroidx/viewbinding/ViewBinding;", "Lcom/mathsolvenow/libbase/fragment/BaseVmVbFragment;", "<init>", "()V", "lazyLoadData", "", "createObserver", "showLoading", "message", "", "isCancel", "", "dismissLoading", "onPause", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseVbFragment<VM extends BaseViewModel, VB extends ViewBinding> extends BaseVmVbFragment<VM, VB> {
    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void dismissLoading() {
        LoadingDialogExtKt.dismissLoadingExt(this);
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
    public void lazyLoadData() {
    }
}
