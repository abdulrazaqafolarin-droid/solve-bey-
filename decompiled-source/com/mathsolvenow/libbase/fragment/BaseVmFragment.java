package com.mathsolvenow.libbase.fragment;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.mathsolvenow.libbase.ext.GetViewModelExtKt;
import com.mathsolvenow.libbase.fragment.BaseVmFragment;
import com.mathsolvenow.libbase.network.manager.NetState;
import com.mathsolvenow.libbase.network.manager.NetworkStateManager;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseVmFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0016\u001a\u00020\u0017H&J&\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(H\u0016J\r\u0010)\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\fJ\u0012\u0010*\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH&J\b\u0010+\u001a\u00020!H&J\b\u0010,\u001a\u00020!H&J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0002J\b\u0010/\u001a\u00020!H\u0016J\u001c\u00100\u001a\u00020!2\b\b\u0002\u00101\u001a\u0002022\b\b\u0002\u00103\u001a\u00020\tH&J\b\u00104\u001a\u00020!H&J\b\u00105\u001a\u00020!H\u0002J!\u00106\u001a\u00020!2\u0012\u00107\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000208\"\u00020\u0002H\u0004¢\u0006\u0002\u00109J\b\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020!H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006="}, d2 = {"Lcom/mathsolvenow/libbase/fragment/BaseVmFragment;", "VM", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "handler", "Landroid/os/Handler;", "isFirst", "", "mViewModel", "getMViewModel", "()Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "setMViewModel", "(Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;)V", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "mActivity", "Landroidx/appcompat/app/AppCompatActivity;", "getMActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "setMActivity", "(Landroidx/appcompat/app/AppCompatActivity;)V", "layoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onAttach", "", "context", "Landroid/content/Context;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onNetworkStateChanged", "netState", "Lcom/mathsolvenow/libbase/network/manager/NetState;", "createViewModel", "initView", "lazyLoadData", "createObserver", "onResume", "onVisible", "initData", "showLoading", "message", "", "isCancel", "dismissLoading", "registorDefUIChange", "addLoadingObserve", "viewModels", "", "([Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;)V", "lazyLoadTime", "", "onDestroy", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseVmFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseVmFragment.kt\ncom/mathsolvenow/libbase/fragment/BaseVmFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,170:1\n13402#2,2:171\n*S KotlinDebug\n*F\n+ 1 BaseVmFragment.kt\ncom/mathsolvenow/libbase/fragment/BaseVmFragment\n*L\n143#1:171,2\n*E\n"})
public abstract class BaseVmFragment<VM extends BaseViewModel> extends Fragment {

    @NotNull
    private final Handler handler = new Handler();
    private boolean isFirst = true;
    public AppCompatActivity mActivity;
    public VM mViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLoadingObserve$lambda$6$lambda$4(BaseVmFragment baseVmFragment, String str) {
        Intrinsics.checkNotNull(str);
        showLoading$default(baseVmFragment, str, false, 2, null);
    }

    private final void onVisible() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.STARTED && this.isFirst) {
            this.handler.postDelayed(new Runnable() { // from class: p0.c
                @Override // java.lang.Runnable
                public final void run() {
                    BaseVmFragment.onVisible$lambda$1(this.a);
                }
            }, lazyLoadTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVisible$lambda$1(final BaseVmFragment baseVmFragment) {
        baseVmFragment.lazyLoadData();
        NetworkStateManager.INSTANCE.getInstance().getMNetworkStateCallback().observe(baseVmFragment, new Observer() { // from class: p0.f
            public final void onChanged(Object obj) {
                BaseVmFragment.onVisible$lambda$1$lambda$0(this.a, (NetState) obj);
            }
        });
        baseVmFragment.isFirst = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onVisible$lambda$1$lambda$0(BaseVmFragment baseVmFragment, NetState netState) {
        if (baseVmFragment.isFirst) {
            return;
        }
        Intrinsics.checkNotNull(netState);
        baseVmFragment.onNetworkStateChanged(netState);
    }

    private final void registorDefUIChange() {
        getMViewModel().getLoadingChange().getShowDialog().observe(this, new Observer() { // from class: p0.d
            public final void onChanged(Object obj) {
                BaseVmFragment.registorDefUIChange$lambda$2(this.a, (String) obj);
            }
        });
        getMViewModel().getLoadingChange().getDismissDialog().observe(this, new Observer() { // from class: p0.e
            public final void onChanged(Object obj) {
                this.a.dismissLoading();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registorDefUIChange$lambda$2(BaseVmFragment baseVmFragment, String str) {
        Intrinsics.checkNotNull(str);
        showLoading$default(baseVmFragment, str, false, 2, null);
    }

    public static /* synthetic */ void showLoading$default(BaseVmFragment baseVmFragment, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = "Request network...";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseVmFragment.showLoading(str, z);
    }

    public final void addLoadingObserve(@NotNull BaseViewModel... viewModels) {
        Intrinsics.checkNotNullParameter(viewModels, "viewModels");
        for (BaseViewModel baseViewModel : viewModels) {
            baseViewModel.getLoadingChange().getShowDialog().observe(this, new Observer() { // from class: p0.a
                public final void onChanged(Object obj) {
                    BaseVmFragment.addLoadingObserve$lambda$6$lambda$4(this.a, (String) obj);
                }
            });
            baseViewModel.getLoadingChange().getDismissDialog().observe(this, new Observer() { // from class: p0.b
                public final void onChanged(Object obj) {
                    this.a.dismissLoading();
                }
            });
        }
    }

    public abstract void createObserver();

    @NotNull
    public VM createViewModel() {
        return (VM) new ViewModelProvider(this).get((Class) GetViewModelExtKt.getVmClazz(this));
    }

    public abstract void dismissLoading();

    @NotNull
    public final AppCompatActivity getMActivity() {
        AppCompatActivity appCompatActivity = this.mActivity;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mActivity");
        return null;
    }

    @NotNull
    public final VM getMViewModel() {
        VM vm = this.mViewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public abstract void initView(@Nullable Bundle savedInstanceState);

    public abstract int layoutId();

    public abstract void lazyLoadData();

    public long lazyLoadTime() {
        return 300L;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setMActivity((AppCompatActivity) context);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(layoutId(), container, false);
    }

    public void onDestroy() {
        super.onDestroy();
        this.handler.removeCallbacksAndMessages(null);
    }

    public void onNetworkStateChanged(@NotNull NetState netState) {
        Intrinsics.checkNotNullParameter(netState, "netState");
    }

    public void onResume() {
        super.onResume();
        onVisible();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, savedInstanceState);
        this.isFirst = true;
        setMViewModel(createViewModel());
        initView(savedInstanceState);
        createObserver();
        registorDefUIChange();
        initData();
    }

    public final void setMActivity(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.mActivity = appCompatActivity;
    }

    public final void setMViewModel(@NotNull VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.mViewModel = vm;
    }

    public abstract void showLoading(@NotNull String message, boolean isCancel);

    public void initData() {
    }
}
