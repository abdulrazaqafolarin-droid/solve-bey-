package com.mathsolvenow.libbaseimpl.base;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.databinding.ViewDataBinding;
import com.mathsolvenow.libbase.activity.BaseVmDbActivity;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.LoadingDialogExtKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0018\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0016J\b\u0010\u001a\u001a\u00020\u000fH\u0014R\u001b\u0010\b\u001a\u00020\t8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "VM", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "DB", "Landroidx/databinding/ViewDataBinding;", "Lcom/mathsolvenow/libbase/activity/BaseVmDbActivity;", "<init>", "()V", "mBaseHandler", "Landroid/os/Handler;", "getMBaseHandler", "()Landroid/os/Handler;", "mBaseHandler$delegate", "Lkotlin/Lazy;", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "initCommon", "createObserver", "showLoading", "message", "", "isCancel", "", "dismissLoading", "onDestroy", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseActivity<VM extends BaseViewModel, DB extends ViewDataBinding> extends BaseVmDbActivity<VM, DB> {

    /* JADX INFO: renamed from: mBaseHandler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBaseHandler = LazyKt.lazy(new Function0() { // from class: r0.a
        public final Object invoke() {
            return BaseActivity.mBaseHandler_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mBaseHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void dismissLoading() {
        LoadingDialogExtKt.dismissLoadingExt((Activity) this);
    }

    @NotNull
    public final Handler getMBaseHandler() {
        return (Handler) this.mBaseHandler.getValue();
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public abstract void initView(@Nullable Bundle savedInstanceState);

    public void onDestroy() {
        super.onDestroy();
        getMBaseHandler().removeCallbacksAndMessages(null);
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void showLoading(@NotNull String message, boolean isCancel) {
        Intrinsics.checkNotNullParameter(message, "message");
        LoadingDialogExtKt.showLoadingExt(this, message, isCancel);
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initCommon(@Nullable Bundle savedInstanceState) {
    }
}
