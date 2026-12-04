package com.mathsolvenow.libbase.activity;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.mathsolvenow.libbase.activity.BaseVmActivity;
import com.mathsolvenow.libbase.ext.GetViewModelExtKt;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.network.manager.NetState;
import com.mathsolvenow.libbase.network.manager.NetworkStateManager;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseVmActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH&J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0012\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u001c\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H&J\b\u0010\u0018\u001a\u00020\u000fH&J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\u0012\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\r\u0010 \u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\bJ\b\u0010!\u001a\u00020\u000fH&J\b\u0010\"\u001a\u00020\u000fH\u0002J!\u0010#\u001a\u00020\u000f2\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020%\"\u00020\u0002H\u0004¢\u0006\u0002\u0010&J\n\u0010'\u001a\u0004\u0018\u00010(H\u0016R\u001c\u0010\u0006\u001a\u00028\u0000X\u0086.¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006)"}, d2 = {"Lcom/mathsolvenow/libbase/activity/BaseVmActivity;", "VM", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "mViewModel", "getMViewModel", "()Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "setMViewModel", "(Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;)V", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "layoutId", "", "initView", "", "savedInstanceState", "Landroid/os/Bundle;", "initCommon", "showLoading", "message", "", "isCancel", "", "dismissLoading", "shouldEnableEdgeToEdge", "navigationBarContrastEnforced", "onCreate", V9EventType.Type.INIT, "onNetworkStateChanged", "netState", "Lcom/mathsolvenow/libbase/network/manager/NetState;", "createViewModel", "createObserver", "registerUiChange", "addLoadingObserve", "viewModels", "", "([Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;)V", "initDataBind", "Landroid/view/View;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseVmActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseVmActivity.kt\ncom/mathsolvenow/libbase/activity/BaseVmActivity\n+ 2 CommonExt.kt\ncom/mathsolvenow/libbase/ext/util/CommonExtKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,125:1\n32#2,6:126\n13402#3,2:132\n*S KotlinDebug\n*F\n+ 1 BaseVmActivity.kt\ncom/mathsolvenow/libbase/activity/BaseVmActivity\n*L\n51#1:126,6\n107#1:132,2\n*E\n"})
public abstract class BaseVmActivity<VM extends BaseViewModel> extends AppCompatActivity {
    public VM mViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addLoadingObserve$lambda$7$lambda$5(BaseVmActivity baseVmActivity, String str) {
        Intrinsics.checkNotNull(str);
        showLoading$default(baseVmActivity, str, false, 2, null);
    }

    private final VM createViewModel() {
        return (VM) new ViewModelProvider(this).get((Class) GetViewModelExtKt.getVmClazz(this));
    }

    private final void init(Bundle savedInstanceState) {
        setMViewModel(createViewModel());
        registerUiChange();
        initCommon(savedInstanceState);
        initView(savedInstanceState);
        createObserver();
        NetworkStateManager.INSTANCE.getInstance().getMNetworkStateCallback().observe(this, new Observer() { // from class: n0.e
            public final void onChanged(Object obj) {
                BaseVmActivity.init$lambda$2(this.a, (NetState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(BaseVmActivity baseVmActivity, NetState netState) {
        Intrinsics.checkNotNull(netState);
        baseVmActivity.onNetworkStateChanged(netState);
    }

    private final void registerUiChange() {
        getMViewModel().getLoadingChange().getShowDialog().observe(this, new Observer() { // from class: n0.c
            public final void onChanged(Object obj) {
                BaseVmActivity.registerUiChange$lambda$3(this.a, (String) obj);
            }
        });
        getMViewModel().getLoadingChange().getDismissDialog().observe(this, new Observer() { // from class: n0.d
            public final void onChanged(Object obj) {
                this.a.dismissLoading();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerUiChange$lambda$3(BaseVmActivity baseVmActivity, String str) {
        Intrinsics.checkNotNull(str);
        showLoading$default(baseVmActivity, str, false, 2, null);
    }

    public static /* synthetic */ void showLoading$default(BaseVmActivity baseVmActivity, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showLoading");
        }
        if ((i & 1) != 0) {
            str = "request network...";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseVmActivity.showLoading(str, z);
    }

    public final void addLoadingObserve(@NotNull BaseViewModel... viewModels) {
        Intrinsics.checkNotNullParameter(viewModels, "viewModels");
        for (BaseViewModel baseViewModel : viewModels) {
            baseViewModel.getLoadingChange().getShowDialog().observe(this, new Observer() { // from class: n0.a
                public final void onChanged(Object obj) {
                    BaseVmActivity.addLoadingObserve$lambda$7$lambda$5(this.a, (String) obj);
                }
            });
            baseViewModel.getLoadingChange().getDismissDialog().observe(this, new Observer() { // from class: n0.b
                public final void onChanged(Object obj) {
                    this.a.dismissLoading();
                }
            });
        }
    }

    public abstract void createObserver();

    public abstract void dismissLoading();

    @NotNull
    public final VM getMViewModel() {
        VM vm = this.mViewModel;
        if (vm != null) {
            return vm;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewModel");
        return null;
    }

    public abstract void initCommon(@Nullable Bundle savedInstanceState);

    @Nullable
    public View initDataBind() {
        return null;
    }

    public abstract void initView(@Nullable Bundle savedInstanceState);

    public abstract int layoutId();

    public boolean navigationBarContrastEnforced() {
        return true;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (shouldEnableEdgeToEdge()) {
            EdgeToEdgeExtKt.setupEdgeToEdge(this, navigationBarContrastEnforced());
        }
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(savedInstanceState);
        View viewInitDataBind = initDataBind();
        if (viewInitDataBind != null) {
            setContentView(viewInitDataBind);
        } else {
            setContentView(layoutId());
        }
        init(savedInstanceState);
    }

    public void onNetworkStateChanged(@NotNull NetState netState) {
        Intrinsics.checkNotNullParameter(netState, "netState");
    }

    public final void setMViewModel(@NotNull VM vm) {
        Intrinsics.checkNotNullParameter(vm, "<set-?>");
        this.mViewModel = vm;
    }

    public boolean shouldEnableEdgeToEdge() {
        return true;
    }

    public abstract void showLoading(@NotNull String message, boolean isCancel);
}
