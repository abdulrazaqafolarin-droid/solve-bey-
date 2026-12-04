package com.mathsolvenow.panda.app;

import ai.solvely.bugtags.Bugtags;
import ai.solvely.bugtags.BugtagsKit;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.multidex.MultiDex;
import androidx.work.impl.utils.d;
import com.alibaba.android.alpha.AlphaManager;
import com.alibaba.android.alpha.OnGetMonitorRecordCallback;
import com.alibaba.android.alpha.OnProjectExecuteListener;
import com.alibaba.android.alpha.Project;
import com.blankj.utilcode.util.LanguageUtils;
import com.didichuxing.doraemonkit.DoKit;
import com.didichuxing.doraemonkit.kit.AbstractKit;
import com.kingja.loadsir.core.LoadSir;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.EmptyCallback;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.ErrorCallback;
import com.mathsolvenow.libbaseimpl.weight.loadCallBack.LoadingCallback;
import com.mathsolvenow.panda.analytics.AdjustLogger;
import com.mathsolvenow.panda.analytics.FacebookLogger;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.event.AppViewModel;
import com.mathsolvenow.panda.app.task.ADMobTask;
import com.mathsolvenow.panda.app.task.BillingTask;
import com.mathsolvenow.panda.app.task.CrashParamsTask;
import com.mathsolvenow.panda.app.task.JPushTask;
import com.mathsolvenow.panda.app.task.LoginTask;
import com.mathsolvenow.panda.app.task.OtherSdkInitTask;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.BuildType;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mathsolvenow.panda.app.util.TimeMonitorUtil;
import com.mathsolvenow.panda.app.util.abtest.RemoteABTestManager;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.dokit.ABTestChangeKit;
import com.mathsolvenow.panda.dokit.AdMobCheckKit;
import com.mathsolvenow.panda.dokit.AppWebContainerKit;
import com.mathsolvenow.panda.dokit.CXbidDebugKit;
import com.mathsolvenow.panda.dokit.H5DevServerKit;
import com.mathsolvenow.panda.dokit.NetChangeKit;
import com.mathsolvenow.panda.dokit.RemoteABTestChangeKit;
import com.mathsolvenow.panda.dokit.StudyFoundationKit;
import com.mathsolvenow.panda.dokit.StudySetQaKit;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.appweb.AppWebSessions;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2;
import com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tencent.mmkv.MMKV;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: App.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ,2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001,B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006-"}, d2 = {"Lcom/mathsolvenow/panda/app/App;", "Landroid/app/Application;", "Landroidx/lifecycle/ViewModelStoreOwner;", "Landroidx/lifecycle/LifecycleObserver;", "<init>", "()V", "Landroidx/lifecycle/ViewModelProvider;", "getAppViewModelProvider", "()Landroidx/lifecycle/ViewModelProvider;", "Landroid/content/Context;", "base", "", "attachBaseContext", "(Landroid/content/Context;)V", "onCreate", "onMoveToForeground", "onMoveToBackground", "Landroidx/lifecycle/ViewModelProvider$Factory;", "f", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "n", "i", "h", "o", "s", "j", "context", "", TtmlNode.TAG_P, "(Landroid/content/Context;)Z", "", "g", "(Landroid/content/Context;)Ljava/lang/String;", "a", "Landroidx/lifecycle/ViewModelProvider$Factory;", "mFactory", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "attachTime", "Landroidx/lifecycle/ViewModelStore;", "getViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 App.kt\ncom/mathsolvenow/panda/app/App\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,389:1\n295#2,2:390\n1#3:392\n*S KotlinDebug\n*F\n+ 1 App.kt\ncom/mathsolvenow/panda/app/App\n*L\n372#1:390,2\n*E\n"})
public final class App extends Application implements ViewModelStoreOwner, LifecycleObserver {
    public static AppResolveDetailViewModelV2 appResolveDetailViewModelV2;
    public static AppViewModel appViewModelInstance;

    @Nullable
    public static Activity d;

    @Nullable
    public static ActivityTracker e;
    public static FlutterMethodViewModel flutterMethodViewModel;
    public static App instance;
    public static ViewModelStore mAppViewModelStore;
    public static AppResolveDetailViewModelV3 solveVMV3;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ViewModelProvider.Factory mFactory;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long attachTime;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Lazy<QSViewModel> c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: u0.d
        public final Object invoke() {
            return App.r();
        }
    });

    @NotNull
    public static MutableLiveData<Boolean> f = new MutableLiveData<>();
    public static long g = System.currentTimeMillis();

    /* JADX INFO: compiled from: App.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010*\u001a\u00020)8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00105\u001a\u0002008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R$\u00107\u001a\u0004\u0018\u0001068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010>\u001a\u0004\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010F\u001a\b\u0012\u0004\u0012\u00020E0D8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lcom/mathsolvenow/panda/app/App$Companion;", "", "<init>", "()V", "", "a", "Lcom/mathsolvenow/panda/app/App;", "instance", "Lcom/mathsolvenow/panda/app/App;", "getInstance", "()Lcom/mathsolvenow/panda/app/App;", "setInstance", "(Lcom/mathsolvenow/panda/app/App;)V", "Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", "flutterMethodViewModel", "Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", "getFlutterMethodViewModel", "()Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", "setFlutterMethodViewModel", "(Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;)V", "Lcom/mathsolvenow/panda/app/event/AppViewModel;", "appViewModelInstance", "Lcom/mathsolvenow/panda/app/event/AppViewModel;", "getAppViewModelInstance", "()Lcom/mathsolvenow/panda/app/event/AppViewModel;", "setAppViewModelInstance", "(Lcom/mathsolvenow/panda/app/event/AppViewModel;)V", "Landroidx/lifecycle/ViewModelStore;", "mAppViewModelStore", "Landroidx/lifecycle/ViewModelStore;", "getMAppViewModelStore", "()Landroidx/lifecycle/ViewModelStore;", "setMAppViewModelStore", "(Landroidx/lifecycle/ViewModelStore;)V", "Lcom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2;", "appResolveDetailViewModelV2", "Lcom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2;", "getAppResolveDetailViewModelV2", "()Lcom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2;", "setAppResolveDetailViewModelV2", "(Lcom/mathsolvenow/panda/viewmodel/AppResolveDetailViewModelV2;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "solveVMV3", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "getSolveVMV3", "()Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "setSolveVMV3", "(Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;)V", "Lcom/mathsolvenow/panda/viewmodel/QSViewModel;", "qsViewModel$delegate", "Lkotlin/Lazy;", "getQsViewModel", "()Lcom/mathsolvenow/panda/viewmodel/QSViewModel;", "qsViewModel", "Landroid/app/Activity;", "mCurrentActivity", "Landroid/app/Activity;", "getMCurrentActivity", "()Landroid/app/Activity;", "setMCurrentActivity", "(Landroid/app/Activity;)V", "Lcom/mathsolvenow/panda/app/ActivityTracker;", "mActivityTracker", "Lcom/mathsolvenow/panda/app/ActivityTracker;", "getMActivityTracker", "()Lcom/mathsolvenow/panda/app/ActivityTracker;", "setMActivityTracker", "(Lcom/mathsolvenow/panda/app/ActivityTracker;)V", "Landroidx/lifecycle/MutableLiveData;", "", "moveToForegroundLiveData", "Landroidx/lifecycle/MutableLiveData;", "getMoveToForegroundLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setMoveToForegroundLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "", "appLunchTime", "J", "getAppLunchTime", "()J", "setAppLunchTime", "(J)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            if (App.mAppViewModelStore != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (App.mAppViewModelStore == null) {
                        App.INSTANCE.setMAppViewModelStore(new ViewModelStore());
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final long getAppLunchTime() {
            return App.g;
        }

        @NotNull
        public final AppResolveDetailViewModelV2 getAppResolveDetailViewModelV2() {
            AppResolveDetailViewModelV2 appResolveDetailViewModelV2 = App.appResolveDetailViewModelV2;
            if (appResolveDetailViewModelV2 != null) {
                return appResolveDetailViewModelV2;
            }
            Intrinsics.throwUninitializedPropertyAccessException("appResolveDetailViewModelV2");
            return null;
        }

        @NotNull
        public final AppViewModel getAppViewModelInstance() {
            AppViewModel appViewModel = App.appViewModelInstance;
            if (appViewModel != null) {
                return appViewModel;
            }
            Intrinsics.throwUninitializedPropertyAccessException("appViewModelInstance");
            return null;
        }

        @NotNull
        public final FlutterMethodViewModel getFlutterMethodViewModel() {
            FlutterMethodViewModel flutterMethodViewModel = App.flutterMethodViewModel;
            if (flutterMethodViewModel != null) {
                return flutterMethodViewModel;
            }
            Intrinsics.throwUninitializedPropertyAccessException("flutterMethodViewModel");
            return null;
        }

        @NotNull
        public final App getInstance() {
            App app = App.instance;
            if (app != null) {
                return app;
            }
            Intrinsics.throwUninitializedPropertyAccessException("instance");
            return null;
        }

        @Nullable
        public final ActivityTracker getMActivityTracker() {
            return App.e;
        }

        @NotNull
        public final ViewModelStore getMAppViewModelStore() {
            ViewModelStore viewModelStore = App.mAppViewModelStore;
            if (viewModelStore != null) {
                return viewModelStore;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mAppViewModelStore");
            return null;
        }

        @Nullable
        public final Activity getMCurrentActivity() {
            return App.d;
        }

        @NotNull
        public final MutableLiveData<Boolean> getMoveToForegroundLiveData() {
            return App.f;
        }

        @NotNull
        public final QSViewModel getQsViewModel() {
            return (QSViewModel) App.c.getValue();
        }

        @NotNull
        public final AppResolveDetailViewModelV3 getSolveVMV3() {
            AppResolveDetailViewModelV3 appResolveDetailViewModelV3 = App.solveVMV3;
            if (appResolveDetailViewModelV3 != null) {
                return appResolveDetailViewModelV3;
            }
            Intrinsics.throwUninitializedPropertyAccessException("solveVMV3");
            return null;
        }

        public final void setAppLunchTime(long j) {
            App.g = j;
        }

        public final void setAppResolveDetailViewModelV2(@NotNull AppResolveDetailViewModelV2 appResolveDetailViewModelV2) {
            Intrinsics.checkNotNullParameter(appResolveDetailViewModelV2, "<set-?>");
            App.appResolveDetailViewModelV2 = appResolveDetailViewModelV2;
        }

        public final void setAppViewModelInstance(@NotNull AppViewModel appViewModel) {
            Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
            App.appViewModelInstance = appViewModel;
        }

        public final void setFlutterMethodViewModel(@NotNull FlutterMethodViewModel flutterMethodViewModel) {
            Intrinsics.checkNotNullParameter(flutterMethodViewModel, "<set-?>");
            App.flutterMethodViewModel = flutterMethodViewModel;
        }

        public final void setInstance(@NotNull App app) {
            Intrinsics.checkNotNullParameter(app, "<set-?>");
            App.instance = app;
        }

        public final void setMActivityTracker(@Nullable ActivityTracker activityTracker) {
            App.e = activityTracker;
        }

        public final void setMAppViewModelStore(@NotNull ViewModelStore viewModelStore) {
            Intrinsics.checkNotNullParameter(viewModelStore, "<set-?>");
            App.mAppViewModelStore = viewModelStore;
        }

        public final void setMCurrentActivity(@Nullable Activity activity) {
            App.d = activity;
        }

        public final void setMoveToForegroundLiveData(@NotNull MutableLiveData<Boolean> mutableLiveData) {
            Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
            App.f = mutableLiveData;
        }

        public final void setSolveVMV3(@NotNull AppResolveDetailViewModelV3 appResolveDetailViewModelV3) {
            Intrinsics.checkNotNullParameter(appResolveDetailViewModelV3, "<set-?>");
            App.solveVMV3 = appResolveDetailViewModelV3;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: App.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NetEnvironment.values().length];
            try {
                iArr[NetEnvironment.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetEnvironment.RELEASE_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetEnvironment.RELEASE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final String k() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[AppConstantInfo.INSTANCE.getNetEnvironment().ordinal()];
        if (i == 1) {
            return "test";
        }
        if (i == 2) {
            return "gray";
        }
        if (i == 3) {
            return "production";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Map l() {
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        Pair pair = TuplesKt.to("uid", userInfo != null ? userInfo.getUserId() : null);
        IUserInfoProvider userInfo2 = userManager.getUserInfo();
        return MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("email", userInfo2 != null ? userInfo2.getEmail() : null), TuplesKt.to("loggedIn", Boolean.valueOf(userManager.isRealLoggedIn()))});
    }

    public static final Map m() {
        return MapsKt.mapOf(TuplesKt.to("ab", ABTest.INSTANCE.getABTestParams()));
    }

    public static final Unit q(App app) {
        app.n();
        return Unit.INSTANCE;
    }

    public static final QSViewModel r() {
        if (instance == null) {
            throw new IllegalStateException("App.instance has not been initialized yet");
        }
        Companion companion = INSTANCE;
        companion.a();
        return (QSViewModel) companion.getInstance().getAppViewModelProvider().get(QSViewModel.class);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(@Nullable Context base) {
        super.attachBaseContext(base);
        this.attachTime = System.currentTimeMillis();
        MultiDex.install(this);
        MMKV.initialize(this);
    }

    public final ViewModelProvider.Factory f() {
        if (this.mFactory == null) {
            this.mFactory = ViewModelProvider.AndroidViewModelFactory.Companion.getInstance(this);
        }
        ViewModelProvider.Factory factory = this.mFactory;
        Intrinsics.checkNotNull(factory, "null cannot be cast to non-null type androidx.lifecycle.ViewModelProvider.Factory");
        return factory;
    }

    public final String g(Context context) {
        Object next;
        String str;
        String strA;
        if (Build.VERSION.SDK_INT >= 28 && (strA = d.a()) != null && strA.length() != 0) {
            return strA;
        }
        try {
            int iMyPid = Process.myPid();
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                return "";
            }
            Iterator<T> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ActivityManager.RunningAppProcessInfo) next).pid != iMyPid);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
            return (runningAppProcessInfo == null || (str = runningAppProcessInfo.processName) == null) ? "" : str;
        } catch (Exception unused) {
            return "";
        }
    }

    @NotNull
    public final ViewModelProvider getAppViewModelProvider() {
        return new ViewModelProvider(this, f());
    }

    @NotNull
    public ViewModelStore getViewModelStore() {
        return INSTANCE.getMAppViewModelStore();
    }

    public final void h() {
        LanguageUtils.attachBaseContext(this);
        String language = LanguageUtil.INSTANCE.getLanguage();
        String language2 = LanguageUtils.getSystemLanguage().getLanguage();
        Preferences preferences = Preferences.INSTANCE;
        if (Intrinsics.areEqual(language + "@" + language2, preferences.getGlobal().getString("userLanguage", ""))) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.User_Language, MapsKt.mapOf(new Pair[]{TuplesKt.to("appLanguage", language), TuplesKt.to("systemLanguage", language2)}));
        preferences.getGlobal().putString("userLanguage", language + "@" + language2);
    }

    public final void i() {
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        appearanceManager.initDefaultNightMode();
        String curModeType = appearanceManager.getCurModeType();
        boolean zIsDarkMode = appearanceManager.isDarkMode(this);
        Preferences preferences = Preferences.INSTANCE;
        if (Intrinsics.areEqual(curModeType + "-" + zIsDarkMode, preferences.getGlobal().getString("userColor", ""))) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.ColorMode_Start, MapsKt.mapOf(new Pair[]{TuplesKt.to("ColorMode", curModeType), TuplesKt.to("isDark", Boolean.valueOf(zIsDarkMode))}));
        preferences.getGlobal().putString("userColor", curModeType + "-" + zIsDarkMode);
    }

    public final void j() {
        if (AppConstantInfo.INSTANCE.isDebug()) {
            Bugtags.start(this, new Bugtags.Options((String) null, new Function0() { // from class: u0.e
                public final Object invoke() {
                    return App.k();
                }
            }, new Function0() { // from class: u0.f
                public final Object invoke() {
                    return App.l();
                }
            }, new Function0() { // from class: u0.g
                public final Object invoke() {
                    return App.m();
                }
            }, (Function0) null, (Function0) null, 49, (DefaultConstructorMarker) null));
            new DoKit.Builder(KtxKt.getAppContext()).customKits(CollectionsKt.listOf(new AbstractKit[]{new BugtagsKit(), new AppWebContainerKit(), new NetChangeKit(), new ABTestChangeKit(), new RemoteABTestChangeKit(), new AdMobCheckKit(), new CXbidDebugKit(), new H5DevServerKit(), new StudyFoundationKit(), new StudySetQaKit()})).build();
        }
    }

    public final void n() {
        int netEnvironment;
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        Locale locale = Locale.ROOT;
        String lowerCase = "release".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        BuildType buildType = BuildType.RELEASE;
        String lowerCase2 = buildType.getValue().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        boolean z = !Intrinsics.areEqual(lowerCase, lowerCase2);
        BuildType buildTypeFromValue = BuildType.INSTANCE.fromValue("release");
        if (buildTypeFromValue != null) {
            buildType = buildTypeFromValue;
        }
        appConstantInfo.init(z, buildType);
        if (appConstantInfo.isDebug() && (netEnvironment = CacheUtil.INSTANCE.getNetEnvironment()) > -1) {
            appConstantInfo.setNetEnvironment(NetEnvironment.values()[netEnvironment]);
        }
        LogUtils.INSTANCE.init(appConstantInfo.isDebug());
        s();
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
        Companion companion = INSTANCE;
        companion.setMAppViewModelStore(new ViewModelStore());
        companion.setAppViewModelInstance((AppViewModel) getAppViewModelProvider().get(AppViewModel.class));
        companion.setFlutterMethodViewModel((FlutterMethodViewModel) getAppViewModelProvider().get(FlutterMethodViewModel.class));
        companion.getQsViewModel();
        companion.setAppResolveDetailViewModelV2((AppResolveDetailViewModelV2) getAppViewModelProvider().get(AppResolveDetailViewModelV2.class));
        companion.setSolveVMV3((AppResolveDetailViewModelV3) getAppViewModelProvider().get(AppResolveDetailViewModelV3.class));
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.initialize(this);
        AdjustLogger.INSTANCE.initialize(this);
        FacebookLogger.INSTANCE.initialize(this);
        firebaseLogger.logEvent(FirebaseEvent.solve_app_launch);
        FirebaseConfigManager.INSTANCE.initialize();
        RemoteABTestManager.INSTANCE.getInstance().onAppStart();
        LoadSir.beginBuilder().addCallback(new LoadingCallback()).addCallback(new ErrorCallback()).addCallback(new EmptyCallback()).setDefaultCallback(LoadingCallback.class).commit();
        CacheUtil.INSTANCE.cleanQuestionAnswerMap();
        ABTest.INSTANCE.groupLoginTest();
        j();
        AppWebSessions.INSTANCE.observeSignOut();
        o();
        i();
        h();
    }

    public final void o() {
        ADMobTask aDMobTask = new ADMobTask();
        JPushTask jPushTask = new JPushTask();
        LoginTask loginTask = new LoginTask();
        BillingTask billingTask = new BillingTask();
        OtherSdkInitTask otherSdkInitTask = new OtherSdkInitTask();
        CrashParamsTask crashParamsTask = new CrashParamsTask();
        Project.Builder builder = new Project.Builder();
        builder.add(crashParamsTask);
        builder.add(jPushTask);
        builder.add(aDMobTask);
        builder.add(loginTask);
        builder.add(billingTask);
        builder.add(otherSdkInitTask);
        builder.setOnGetMonitorRecordCallback(new OnGetMonitorRecordCallback() { // from class: com.mathsolvenow.panda.app.App$initStartTask$1
            public void onGetProjectExecuteTime(long p2) {
                LogUtils.INSTANCE.debugInfo("耗时", "task框架 初始化框架耗时 : " + p2 + "}");
            }

            public void onGetTaskExecuteRecord(Map<String, Long> p2) {
                LogUtils.INSTANCE.debugInfo("耗时", "task框架 TaskExecuteRecord: " + (p2 != null ? p2.toString() : null));
            }
        });
        builder.setOnProjectExecuteListener(new OnProjectExecuteListener() { // from class: com.mathsolvenow.panda.app.App$initStartTask$2
            public void onProjectFinish() {
                LogUtils.INSTANCE.debugInfo("耗时", "task框架 onProjectFinish: " + System.currentTimeMillis() + "}");
            }

            public void onProjectStart() {
                LogUtils.INSTANCE.debugInfo("耗时", "task框架 onProjectStart: " + System.currentTimeMillis() + "}");
            }

            public void onTaskFinish(String p2) {
                LogUtils.INSTANCE.debugInfo("耗时", "task框架 onTaskFinish，taskName: " + p2 + " ，time:" + System.currentTimeMillis() + "}");
            }
        });
        AlphaManager.getInstance(this).addProject(builder.create());
        AlphaManager.getInstance(this).start();
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Log.d("App", "onCreate pid:" + Process.myPid());
        INSTANCE.setInstance(this);
        if (p(this)) {
            TimeMonitorUtil.INSTANCE.measureTime("app初始化时间", new Function0() { // from class: u0.c
                public final Object invoke() {
                    return App.q(this.a);
                }
            });
            LogUtils.INSTANCE.debugInfo("app启动耗时", String.valueOf(System.currentTimeMillis() - this.attachTime));
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onMoveToBackground() {
        if (d != null) {
            LogUtils.INSTANCE.debugInfo("app onMoveToBackground");
            f.setValue(Boolean.FALSE);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onMoveToForeground() {
        if (d != null) {
            LogUtils.INSTANCE.debugInfo("app onMoveToForeground");
            f.setValue(Boolean.TRUE);
        }
    }

    public final boolean p(Context context) {
        return Intrinsics.areEqual(context.getPackageName(), g(context));
    }

    public final void s() {
        if (e == null) {
            ActivityTracker activityTracker = new ActivityTracker();
            e = activityTracker;
            registerActivityLifecycleCallbacks(activityTracker);
        }
    }
}
