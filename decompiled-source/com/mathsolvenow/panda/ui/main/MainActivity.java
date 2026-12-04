package com.mathsolvenow.panda.ui.main;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.afollestad.materialdialogs.DialogBehavior;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.lifecycle.LifecycleExtKt;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.analytics.VisualAnnotationAnalytics;
import com.mathsolvenow.panda.app.ad.AppOpenAdPreloader;
import com.mathsolvenow.panda.app.gate.DenyReason;
import com.mathsolvenow.panda.app.gate.StudyAccessGate;
import com.mathsolvenow.panda.app.util.AppReviewManager;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.TimeMonitorUtil;
import com.mathsolvenow.panda.data.model.bean.LiveDataEvent;
import com.mathsolvenow.panda.databinding.ActivityMainBinding;
import com.mathsolvenow.panda.ui.appweb.AppHomePrefetcher;
import com.mathsolvenow.panda.ui.appweb.AppWebDestination;
import com.mathsolvenow.panda.ui.appweb.AppWebFragment;
import com.mathsolvenow.panda.ui.examprep.ExamPrepActivity;
import com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment;
import com.mathsolvenow.panda.ui.examprep.ExamPrepLocation;
import com.mathsolvenow.panda.ui.examprep.ExamPrepRoute;
import com.mathsolvenow.panda.ui.main.aitutor.AITutorFragment;
import com.mathsolvenow.panda.ui.main.history.HistoryFragment;
import com.mathsolvenow.panda.ui.main.home.HomeHistoryChatActivity;
import com.mathsolvenow.panda.ui.main.home.NewHomeExperiment;
import com.mathsolvenow.panda.ui.main.home.NewHomeFragment;
import com.mathsolvenow.panda.ui.main.home.NewHomeNavigation;
import com.mathsolvenow.panda.ui.main.me.MeFragment;
import com.mathsolvenow.panda.ui.main.scan.ScanFragment;
import com.mathsolvenow.panda.ui.view.GoodReviewDialogV2;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingSync;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\b\u0012*\u0001m\u0018\u0000 }2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001}B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0018\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0005J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0005J\u0010\u0010\"\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u000fJ\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u0017\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u000fJ\u0017\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u000fJ\u000f\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b/\u0010\u0005J\u000f\u00101\u001a\u000200H\u0014¢\u0006\u0004\b1\u00102J\u0019\u00105\u001a\u00020\u00062\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u000203H\u0014¢\u0006\u0004\b8\u00106J\u000f\u00109\u001a\u00020\u0006H\u0014¢\u0006\u0004\b9\u0010\u0005J\u0015\u0010:\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b:\u0010\u000fJ\u0015\u0010<\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u0019\u0010?\u001a\u00020\u00062\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b?\u0010=J\u0015\u0010B\u001a\u00020\u00062\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0006¢\u0006\u0004\bD\u0010\u0005J\u0015\u0010G\u001a\u00020\u00062\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u0006¢\u0006\u0004\bI\u0010\u0005J\u0017\u0010J\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0011¢\u0006\u0004\bJ\u0010=J\r\u0010K\u001a\u00020\f¢\u0006\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u001b\u0010_\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u00102R\u0016\u0010c\u001a\u0004\u0018\u00010`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010NR\u0018\u0010h\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010NR\u0016\u0010l\u001a\u0004\u0018\u00010`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010bR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010v\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010x\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010rR\u0016\u0010z\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010rR\u0016\u0010|\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010u¨\u0006~"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/MainActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/main/MainViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityMainBinding;", "<init>", "()V", "", "g0", "Lcom/mathsolvenow/panda/app/gate/DenyReason;", "reason", "G0", "(Lcom/mathsolvenow/panda/app/gate/DenyReason;)V", "", "index", "t0", "(I)V", "M0", "", "a0", "()Ljava/lang/String;", "f0", "(I)Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/main/scan/ScanFragment;", "exitingScan", "H0", "(ILcom/mathsolvenow/panda/ui/main/scan/ScanFragment;)V", "O0", "s0", "R0", "scan", "c0", "(Lcom/mathsolvenow/panda/ui/main/scan/ScanFragment;)V", "N0", "X", "W", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e0", "()Lcom/mathsolvenow/panda/ui/main/scan/ScanFragment;", "w0", "u0", "position", "T", "Q0", "height", "P0", "type", "z0", "D0", "", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onResume", "openHomePage", CampaignEx.JSON_KEY_TITLE, "showUnavailableHomeFeature", "(Ljava/lang/String;)V", "epId", "openExamPrepPage", "Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;", "location", "openExamPrepPlan", "(Lcom/mathsolvenow/panda/ui/examprep/ExamPrepLocation;)V", "closeSolvePage", "Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;", "fragment", "closeWritingTab", "(Lcom/mathsolvenow/panda/ui/appweb/AppWebFragment;)V", "showRequestPermissionDialog", "syncBottomOverlayHeights", "getBottomNavigationHeight", "()I", "a", "Ljava/lang/String;", "TAG", "Landroidx/viewpager2/widget/ViewPager2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/viewpager2/widget/ViewPager2;", "viewPager", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "c", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "bottomNavigation", "Lcom/google/android/material/badge/BadgeDrawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/google/android/material/badge/BadgeDrawable;", "historyBadgeDrawable", "e", "Lkotlin/Lazy;", "d0", "newHomeEnabled", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "f", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "writingHumanizerGate", "g", "writingUid", "h", "Ljava/lang/Integer;", "examEntryTab", "i", "examEntryUid", "j", "examPrepGate", "com/mathsolvenow/panda/ui/main/MainActivity$homeBackCallback$1", CampaignEx.JSON_KEY_AD_K, "Lcom/mathsolvenow/panda/ui/main/MainActivity$homeBackCallback$1;", "homeBackCallback", "l", "I", "solveSourceTab", "m", "Z", "closingSolve", "n", "tabIndex", "o", "bottomNavHeightCache", TtmlNode.TAG_P, "isFirstCheckDialog", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainActivity.kt\ncom/mathsolvenow/panda/ui/main/MainActivity\n+ 2 Menu.kt\nandroidx/core/view/MenuKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 6 MaterialDialog.kt\ncom/afollestad/materialdialogs/MaterialDialog\n+ 7 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,864:1\n29#2:865\n1#3:866\n774#4:867\n865#4,2:868\n1869#4,2:870\n295#4,2:887\n426#5,11:872\n362#6,4:883\n157#7,8:889\n*S KotlinDebug\n*F\n+ 1 MainActivity.kt\ncom/mathsolvenow/panda/ui/main/MainActivity\n*L\n369#1:865\n442#1:867\n442#1:868,2\n442#1:870,2\n670#1:887,2\n608#1:872,11\n653#1:883,4\n680#1:889,8\n*E\n"})
public final class MainActivity extends BaseActivity<MainViewModel, ActivityMainBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEY_MAIN_USER_LOGIN = "key_main_user_login";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ViewPager2 viewPager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public BottomNavigationView bottomNavigation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public BadgeDrawable historyBadgeDrawable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public final StudyAccessGate writingHumanizerGate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public String writingUid;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public Integer examEntryTab;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    public String examEntryUid;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public final StudyAccessGate examPrepGate;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MainActivity$homeBackCallback$1 homeBackCallback;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int solveSourceTab;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean closingSolve;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int tabIndex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public int bottomNavHeightCache;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public boolean isFirstCheckDialog;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MainActivity";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy newHomeEnabled = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.main.y
        public final Object invoke() {
            return Boolean.valueOf(MainActivity.q0());
        }
    });

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/MainActivity$Companion;", "", "<init>", "()V", "KEY_TAB_INDEX", "", "KEY_SOLVE_SOURCE_TAB", "EXTRA_TAB_INDEX", "KEY_MAIN_USER_LOGIN", "start", "", "context", "Landroid/content/Context;", "tabIndex", "", "(Landroid/content/Context;Ljava/lang/Integer;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, Integer num, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            companion.start(context, num);
        }

        public final void start(@NotNull Context context, @Nullable Integer tabIndex) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MainActivity.class);
            if (tabIndex != null) {
                intent.putExtra("extra_tab_index", tabIndex.intValue());
            }
            intent.setFlags(268468224);
            context.startActivity(intent);
            Log.d("MainActivity", "EXTRA_TAB_INDEX:" + tabIndex);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.MainActivity$initView$6, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.MainActivity$initView$6", f = "MainActivity.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.MainActivity$initView$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class AnonymousClass1<T> implements FlowCollector {
            public final /* synthetic */ MainActivity a;

            public AnonymousClass1(MainActivity mainActivity) {
                this.a = mainActivity;
            }

            public static final void c(MainActivity mainActivity) {
                mainActivity.O0();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                FragmentContainerView fragmentContainerView = ((ActivityMainBinding) this.a.getMDatabind()).homeTabsHost;
                final MainActivity mainActivity = this.a;
                fragmentContainerView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.AnonymousClass6.AnonymousClass1.c(mainActivity);
                    }
                });
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass6(Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainActivity.this.new AnonymousClass6(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(MainActivity.this);
                this.label = 1;
                if (userEventFlow.collect(anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.mathsolvenow.panda.ui.main.MainActivity$homeBackCallback$1] */
    public MainActivity() {
        this.writingHumanizerGate = d0() ? new StudyAccessGate((ComponentActivity) this, AppWebDestination.WRITING_HUMANIZER.getGateKey(), false, (Function1<? super DenyReason, Unit>) new MainActivity$writingHumanizerGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.z
            public final Object invoke() {
                return MainActivity.T0(this.a);
            }
        }) : null;
        this.examPrepGate = d0() ? new StudyAccessGate((ComponentActivity) this, "home_exam_prep", false, (Function1<? super DenyReason, Unit>) new MainActivity$examPrepGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.a0
            public final Object invoke() {
                return MainActivity.b0(this.a);
            }
        }) : null;
        this.homeBackCallback = new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.main.MainActivity$homeBackCallback$1
            {
                super(false);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public void handleOnBackPressed() throws NoWhenBranchMatchedException {
                if (this.a.tabIndex == 0) {
                    this.a.closeSolvePage();
                } else {
                    this.a.M0(4);
                }
            }
        };
        this.solveSourceTab = 4;
        this.tabIndex = -1;
        this.isFirstCheckDialog = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit A0(MainActivity mainActivity, String str, List list, int i) {
        Intrinsics.checkNotNullParameter(str, "feedback");
        Intrinsics.checkNotNullParameter(list, "selectedTags");
        if (i == 5) {
            mainActivity.D0();
        }
        if (str.length() > 0 || !list.isEmpty()) {
            ((MainViewModel) mainActivity.getMViewModel()).feedback(list, str, Integer.valueOf(i), new Function0() { // from class: com.mathsolvenow.panda.ui.main.r
                public final Object invoke() {
                    return MainActivity.B0();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Unit B0() {
        CacheUtil.INSTANCE.setAlreadyFeedback(true);
        return Unit.INSTANCE;
    }

    public static final void C0(int i, DialogInterface dialogInterface) {
        FirebaseLogger.INSTANCE.logEvent("Rate_Popup_Viewed");
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        cacheUtil.setLastShowGoodeReviewTime(System.currentTimeMillis());
        cacheUtil.setAlreadyShowReviewDialog(i, true);
    }

    public static final Unit E0() {
        LogUtils.INSTANCE.debugInfo("appReviewManager success");
        return Unit.INSTANCE;
    }

    public static final Unit F0(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        LogUtils.INSTANCE.debugInfo("ReviewFlow", "Error launching review flow exception:" + exc);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void I0(MainActivity mainActivity, int i, ScanFragment scanFragment, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            scanFragment = null;
        }
        mainActivity.H0(i, scanFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J0(MainActivity mainActivity, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        XXPermissions.startPermissionActivity(mainActivity);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Camera_Request_To_Enable_Click);
        return Unit.INSTANCE;
    }

    public static final Unit K0(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        return Unit.INSTANCE;
    }

    public static final Unit L0(MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        return Unit.INSTANCE;
    }

    public static final void S0(MainActivity mainActivity) {
        mainActivity.syncBottomOverlayHeights("closeSolve");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T0(MainActivity mainActivity) throws NoWhenBranchMatchedException {
        mainActivity.M0(5);
        return Unit.INSTANCE;
    }

    public static final void U(MainActivity mainActivity) {
        mainActivity.syncBottomOverlayHeights("tab0");
    }

    public static final void V(MainActivity mainActivity, int i) {
        mainActivity.syncBottomOverlayHeights("tab" + i + "_retry");
    }

    public static final void Y(MainActivity mainActivity, ScanFragment scanFragment) {
        mainActivity.c0(scanFragment);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z(MainActivity mainActivity, AppWebFragment appWebFragment) {
        if (mainActivity.getSupportFragmentManager().isStateSaved() || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
            return;
        }
        if (appWebFragment.isAdded()) {
            mainActivity.getSupportFragmentManager().beginTransaction().remove(appWebFragment).commitNow();
        }
        if (mainActivity.tabIndex == 5) {
            I0(mainActivity, 4, null, 2, null);
        }
        mainActivity.writingUid = null;
    }

    public static final Unit b0(MainActivity mainActivity) {
        Integer num = mainActivity.examEntryTab;
        String str = mainActivity.examEntryUid;
        mainActivity.examEntryTab = null;
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(mainActivity), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$examPrepGate$2$1(mainActivity, num, str, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final Unit h0() {
        if (!CacheUtil.INSTANCE.isPlusUser()) {
            AppOpenAdPreloader.INSTANCE.preloadAds();
        }
        return Unit.INSTANCE;
    }

    public static final Unit i0(MainActivity mainActivity, LiveDataEvent liveDataEvent) {
        Integer num = (Integer) liveDataEvent.getContentIfNotHandled();
        if (num != null) {
            mainActivity.z0(num.intValue());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void j0(MainActivity mainActivity, Integer num) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(num);
        mainActivity.M0(num.intValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void k0(MainActivity mainActivity, View view) throws NoWhenBranchMatchedException {
        mainActivity.M0(0);
    }

    public static final boolean l0(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            view.setAlpha(0.7f);
            return false;
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return false;
        }
        view.setAlpha(1.0f);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean m0(MainActivity mainActivity, MenuItem menuItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(menuItem, "item");
        FirebaseLogger.INSTANCE.logEvent("Tab_Clicked");
        int i = 0;
        if (mainActivity.d0() && menuItem.getItemId() == 2131363040) {
            mainActivity.s0();
            return false;
        }
        if (mainActivity.d0() && menuItem.getItemId() == 2131363043) {
            StudyAccessGate studyAccessGate = mainActivity.writingHumanizerGate;
            if (studyAccessGate != null) {
                studyAccessGate.launch();
            }
            return false;
        }
        switch (menuItem.getItemId()) {
            case R.id.aitutor /* 2131361883 */:
            case R.id.history /* 2131362413 */:
            case R.id.me /* 2131362952 */:
                int itemId = menuItem.getItemId();
                if (itemId == 2131361883) {
                    i = 2;
                } else if (itemId == 2131362413) {
                    i = 1;
                } else {
                    i = 3;
                }
                break;
            case R.id.newHome /* 2131363041 */:
                i = 4;
                break;
            case R.id.scan /* 2131363225 */:
                break;
            default:
                return false;
        }
        mainActivity.M0(i);
        return true;
    }

    public static final void n0(MainActivity mainActivity) {
        mainActivity.O0();
    }

    public static final void o0(MainActivity mainActivity) {
        try {
            ViewPager2 viewPager2 = mainActivity.viewPager;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            int currentItem = viewPager2.getCurrentItem();
            if (NewHomeNavigation.INSTANCE.isValidPage(mainActivity.d0(), currentItem)) {
                mainActivity.tabIndex = currentItem;
                mainActivity.t0(currentItem);
                mainActivity.T(currentItem);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(mainActivity.TAG, "恢复状态时 changeBottomNavStyle 异常");
            e.printStackTrace();
        }
    }

    public static /* synthetic */ void openExamPrepPage$default(MainActivity mainActivity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        mainActivity.openExamPrepPage(str);
    }

    public static final Unit p0(MainActivity mainActivity, Integer num) {
        BadgeDrawable badgeDrawable = mainActivity.historyBadgeDrawable;
        if (badgeDrawable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyBadgeDrawable");
            badgeDrawable = null;
        }
        badgeDrawable.setVisible(!mainActivity.d0() && num.intValue() > 0);
        return Unit.INSTANCE;
    }

    public static final boolean q0() {
        return NewHomeExperiment.INSTANCE.initialize();
    }

    public static final void r0(MainActivity mainActivity) {
        mainActivity.O0();
    }

    public static /* synthetic */ void syncBottomOverlayHeights$default(MainActivity mainActivity, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = VisualAnnotationAnalytics.SOURCE_MANUAL;
        }
        mainActivity.syncBottomOverlayHeights(str);
    }

    public static final void v0(MainActivity mainActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        mainActivity.syncBottomOverlayHeights(TtmlNode.TAG_LAYOUT);
    }

    public static final WindowInsetsCompat x0(final MainActivity mainActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.bottom);
        view.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.s
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.y0(this.a);
            }
        });
        return new WindowInsetsCompat.Builder(windowInsetsCompat).setInsets(WindowInsetsCompat.Type.navigationBars(), Insets.NONE).build();
    }

    public static final void y0(MainActivity mainActivity) {
        mainActivity.syncBottomOverlayHeights("insets");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0() {
        AppReviewManager appReviewManager = new AppReviewManager(this);
        LogUtils.INSTANCE.debugInfo("appReviewManager onClick");
        appReviewManager.launchReviewFlow(new Function0() { // from class: com.mathsolvenow.panda.ui.main.t
            public final Object invoke() {
                return MainActivity.E0();
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.u
            public final Object invoke(Object obj) {
                return MainActivity.F0((Exception) obj);
            }
        });
    }

    public final void G0(DenyReason reason) {
        if (reason == DenyReason.SESSION_INVALID || reason == DenyReason.ENTITLEMENT_UNAVAILABLE) {
            ToastUtils.showShort(R.string.please_try_again_later);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H0(int index, ScanFragment exitingScan) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        Iterator it;
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        Fragment scanFragment;
        int i;
        if (getSupportFragmentManager().isStateSaved() || isFinishing() || isDestroyed()) {
            return;
        }
        boolean z = index == 0 && this.tabIndex != index;
        if (z && (i = this.tabIndex) >= 0) {
            this.solveSourceTab = i;
        }
        if (index == 5) {
            O0();
        }
        if (index == 6) {
            N0();
        }
        String strF0 = f0(index);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(strF0);
        if (fragmentFindFragmentByTag == null) {
            if (index == 0) {
                scanFragment = new ScanFragment();
            } else if (index == 6) {
                scanFragment = new ExamPrepHomeFragment();
                Bundle bundle = new Bundle();
                String strA0 = a0();
                if (strA0 == null) {
                    return;
                }
                bundle.putString("tabUid", strA0);
                scanFragment.setArguments(bundle);
            } else if (index == 3) {
                scanFragment = new MeFragment();
            } else if (index != 4) {
                return;
            } else {
                scanFragment = new NewHomeFragment();
            }
            fragmentFindFragmentByTag = scanFragment;
        }
        boolean z2 = this.tabIndex != index;
        this.closingSolve = exitingScan != null;
        ScanFragment scanFragmentE0 = e0();
        if (scanFragmentE0 != null && (view = scanFragmentE0.getView()) != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null && (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorAnimate2.withEndAction(null)) != null) {
            viewPropertyAnimatorWithEndAction.cancel();
        }
        ((ActivityMainBinding) getMDatabind()).homeTabsHost.animate().cancel();
        ((ActivityMainBinding) getMDatabind()).homeTabsHost.setTranslationY(0.0f);
        this.tabIndex = index;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        List fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        ArrayList<Fragment> arrayList = new ArrayList();
        Iterator it2 = fragments.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Fragment fragment = (Fragment) next;
            String tag = fragment.getTag();
            if (tag != null) {
                it = it2;
                if (StringsKt.startsWith$default(tag, "newHomeTab:", false, 2, (Object) null) && fragment != fragmentFindFragmentByTag) {
                    arrayList.add(next);
                }
            } else {
                it = it2;
            }
            it2 = it;
        }
        for (Fragment fragment2 : arrayList) {
            if (fragment2 != exitingScan) {
                if (fragment2 instanceof ScanFragment) {
                    fragmentTransactionBeginTransaction.remove(fragment2);
                } else {
                    fragmentTransactionBeginTransaction.hide(fragment2).setMaxLifecycle(fragment2, Lifecycle.State.STARTED);
                }
            }
        }
        if (!fragmentFindFragmentByTag.isAdded()) {
            fragmentTransactionBeginTransaction.add(R.id.homeTabsHost, fragmentFindFragmentByTag, strF0);
        }
        fragmentTransactionBeginTransaction.show(fragmentFindFragmentByTag).setMaxLifecycle(fragmentFindFragmentByTag, Lifecycle.State.RESUMED).commitNow();
        t0(index);
        T(index);
        R0();
        if (z) {
            View view2 = fragmentFindFragmentByTag.getView();
            if (view2 != null) {
                view2.setTranslationY(((ActivityMainBinding) getMDatabind()).homeTabsHost.getHeight());
            }
            View view3 = fragmentFindFragmentByTag.getView();
            if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null && (duration = viewPropertyAnimatorTranslationY.setDuration(350L)) != null && (interpolator = duration.setInterpolator(new PathInterpolator(0.16f, 1.0f, 0.3f, 1.0f))) != null) {
                interpolator.start();
            }
        }
        if (z2) {
            if (index == 0) {
                FirebaseLogger.INSTANCE.logEvent("Home_Record");
            } else if (index == 3) {
                FirebaseLogger.INSTANCE.logEvent("Home_ME");
            }
            if (index == 0) {
                BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$showHomeTab$3(this, null), 3, (Object) null);
            }
            ((MainViewModel) getMViewModel()).refreshPurchaseInfo(index);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void M0(int index) throws NoWhenBranchMatchedException {
        NewHomeNavigation newHomeNavigation = NewHomeNavigation.INSTANCE;
        if (newHomeNavigation.isValidPage(d0(), index)) {
            ViewPager2 viewPager2 = null;
            if (!d0()) {
                if (index == this.tabIndex) {
                    return;
                }
                ViewPager2 viewPager3 = this.viewPager;
                if (viewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                } else {
                    viewPager2 = viewPager3;
                }
                viewPager2.setCurrentItem(index, false);
                t0(index);
                if (newHomeNavigation.isValidPage(d0(), index)) {
                    T(index);
                    return;
                }
                return;
            }
            if (index == 1 || index == 2) {
                if (this.tabIndex < 0) {
                    I0(this, 4, null, 2, null);
                }
                HomeHistoryChatActivity.INSTANCE.start(this, index);
                return;
            }
            if (index == 6 && a0() == null) {
                if (this.tabIndex < 0) {
                    I0(this, 4, null, 2, null);
                }
                s0();
            } else {
                if (index != 5 || a0() != null) {
                    I0(this, index, null, 2, null);
                    return;
                }
                if (this.tabIndex < 0) {
                    I0(this, 4, null, 2, null);
                }
                StudyAccessGate studyAccessGate = this.writingHumanizerGate;
                if (studyAccessGate != null) {
                    studyAccessGate.launch();
                }
            }
        }
    }

    public final void N0() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f0(6));
        if (fragmentFindFragmentByTag == null) {
            return;
        }
        String strA0 = a0();
        if ((fragmentFindFragmentByTag instanceof ExamPrepHomeFragment) && strA0 != null) {
            Bundle arguments = ((ExamPrepHomeFragment) fragmentFindFragmentByTag).getArguments();
            if (Intrinsics.areEqual(arguments != null ? arguments.getString("tabUid") : null, strA0)) {
                return;
            }
        }
        getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitNow();
        if (this.tabIndex == 6) {
            I0(this, 4, null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O0() {
        Bundle arguments;
        if (!d0() || getSupportFragmentManager().isStateSaved() || isFinishing() || isDestroyed()) {
            return;
        }
        N0();
        String strA0 = a0();
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f0(5));
        String string = this.writingUid;
        if (string == null) {
            string = (fragmentFindFragmentByTag == null || (arguments = fragmentFindFragmentByTag.getArguments()) == null) ? null : arguments.getString("tabUid");
        }
        if (fragmentFindFragmentByTag != null && !Intrinsics.areEqual(string, strA0)) {
            getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitNow();
            if (this.tabIndex == 5) {
                I0(this, 4, null, 2, null);
            }
        }
        this.writingUid = strA0;
        AppHomePrefetcher appHomePrefetcher = AppHomePrefetcher.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        appHomePrefetcher.schedule(applicationContext, strA0);
        if (strA0 == null || getSupportFragmentManager().findFragmentByTag(f0(5)) != null) {
            return;
        }
        AppWebFragment appWebFragmentNewInstance$default = AppWebFragment.Companion.newInstance$default(AppWebFragment.INSTANCE, AppWebDestination.WRITING_HUMANIZER, null, VipBuyMoreAIActivity.FROM_HOME, true, 2, null);
        appWebFragmentNewInstance$default.requireArguments().putString("tabUid", strA0);
        getSupportFragmentManager().beginTransaction().add(R.id.homeTabsHost, appWebFragmentNewInstance$default, f0(5)).hide(appWebFragmentNewInstance$default).setMaxLifecycle(appWebFragmentNewInstance$default, Lifecycle.State.STARTED).commitNow();
    }

    public final void P0(int height) {
        if (1 > height || height >= 601) {
            return;
        }
        int i = this.bottomNavHeightCache;
        if (height != i) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "缓存 BottomNavHeight：" + height + " (was " + i + ")");
        }
        this.bottomNavHeightCache = height;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q0() {
        if (d0()) {
            EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, (this.tabIndex == 0 || AppearanceManager.INSTANCE.isDarkMode(this)) ? false : true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R0() {
        boolean z = this.tabIndex == 0;
        View view = this.bottomNavigation;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            view = null;
        }
        view.setVisibility(z ? 8 : 0);
        ((ActivityMainBinding) getMDatabind()).newHomeCamera.setVisibility(z ? 8 : 0);
        ((ActivityMainBinding) getMDatabind()).homeTabsHost.setPadding(0, 0, 0, z ? 0 : getBottomNavigationHeight());
        if (z) {
            ScanFragment scanFragmentE0 = e0();
            if (scanFragmentE0 != null) {
                scanFragmentE0.updateBottomMargin(0);
                return;
            }
            return;
        }
        View view3 = this.bottomNavigation;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
        } else {
            view2 = view3;
        }
        view2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.k
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.S0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(final int position) {
        if (!NewHomeNavigation.INSTANCE.isValidPage(d0(), position)) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "changeBottomNavStyle: position " + position + " 超出范围，跳过");
            return;
        }
        View view = this.bottomNavigation;
        if (view == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "changeBottomNavStyle: bottomNavigation 未初始化，跳过");
            return;
        }
        NavigationBarView navigationBarView = null;
        try {
            if (position == 0) {
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    view = null;
                }
                view.setBackgroundResource(R.drawable.bottom_navigator_shape);
                NavigationBarView navigationBarView2 = this.bottomNavigation;
                if (navigationBarView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    navigationBarView2 = null;
                }
                navigationBarView2.setItemTextColor(ContextCompat.getColorStateList(this, R.color.home_nav_text_selector_color_scan));
                ((ActivityMainBinding) getMDatabind()).viewPager.setPadding(0, 0, 0, 0);
                View view2 = this.bottomNavigation;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    view2 = null;
                }
                view2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        MainActivity.U(this.a);
                    }
                });
            } else {
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    view = null;
                }
                view.setBackgroundColor(getColor(2131099817));
                NavigationBarView navigationBarView3 = this.bottomNavigation;
                if (navigationBarView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    navigationBarView3 = null;
                }
                navigationBarView3.setItemTextColor(ContextCompat.getColorStateList(this, R.color.home_nav_text_selector_color));
                syncBottomOverlayHeights("tab" + position);
                View view3 = this.bottomNavigation;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    view3 = null;
                }
                if (view3.getHeight() <= 0) {
                    View view4 = this.bottomNavigation;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                        view4 = null;
                    }
                    view4.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity.V(this.a, position);
                        }
                    });
                }
            }
            if (d0()) {
                View view5 = this.bottomNavigation;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    view5 = null;
                }
                view5.setBackgroundColor(getColor(R.color.ep_home_nav_background));
                NavigationBarView navigationBarView4 = this.bottomNavigation;
                if (navigationBarView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                    navigationBarView4 = null;
                }
                navigationBarView4.setItemTextColor(ContextCompat.getColorStateList(this, R.color.home_nav_text_selector_color));
                ((ActivityMainBinding) getMDatabind()).newHomeCamera.setSelected(position == 0);
                Q0();
                NavigationBarView navigationBarView5 = this.bottomNavigation;
                if (navigationBarView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                } else {
                    navigationBarView = navigationBarView5;
                }
                navigationBarView.setItemIconTintList(ContextCompat.getColorStateList(this, R.color.home_nav_icon_selector_color));
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "changeBottomNavStyle 异常: position=" + position);
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object W(Continuation<? super Unit> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (this.isFirstCheckDialog) {
            this.isFirstCheckDialog = false;
            if (!XXPermissions.isGranted(this, new String[]{"android.permission.CAMERA"})) {
                XXPermissions.with(this).permission(new String[]{"android.permission.CAMERA"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.main.MainActivity$checkCameraPermission$2$1
                    public void onDenied(List<String> permissions, boolean doNotAskAgain) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        if (doNotAskAgain) {
                            if (cancellableContinuationImpl.isActive()) {
                                CancellableContinuation<Unit> cancellableContinuation = cancellableContinuationImpl;
                                Result.Companion companion = Result.Companion;
                                cancellableContinuation.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                            }
                            this.a.showRequestPermissionDialog();
                        }
                        Log.d(this.a.TAG, "onDenied :" + permissions + ", doNotAskAgain: " + doNotAskAgain);
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Camera_Request_deny);
                    }

                    public void onGranted(List<String> permissions, boolean allGranted) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        Log.d(this.a.TAG, "onGranted :" + allGranted);
                        if (allGranted) {
                            ScanFragment scanFragmentE0 = this.a.e0();
                            if (scanFragmentE0 != null) {
                                scanFragmentE0.startCamera();
                            }
                            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Camera_Request_Allow);
                        }
                    }
                });
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Camera_Request);
            } else if (cancellableContinuationImpl.isActive()) {
                Result.Companion companion = Result.Companion;
                cancellableContinuationImpl.resumeWith(Result.constructor-impl(Unit.INSTANCE));
            }
        } else if (cancellableContinuationImpl.isActive()) {
            Result.Companion companion2 = Result.Companion;
            cancellableContinuationImpl.resumeWith(Result.constructor-impl(Unit.INSTANCE));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void X() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.getMain(), (CoroutineStart) null, new MainActivity$checkRequestDialog$1(this, null), 2, (Object) null);
    }

    public final String a0() {
        String uid;
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null || (uid = currentUser.getUid()) == null) {
            return null;
        }
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isRealLoggedIn()) {
            return null;
        }
        IUserInfoProvider userInfo = userManager.getUserInfo();
        if (Intrinsics.areEqual(uid, userInfo != null ? userInfo.getUserId() : null)) {
            return uid;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0(ScanFragment scan) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        if (this.tabIndex == 0) {
            return;
        }
        this.closingSolve = false;
        View view = scan.getView();
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorWithEndAction = viewPropertyAnimatorAnimate.withEndAction(null)) != null) {
            viewPropertyAnimatorWithEndAction.cancel();
        }
        if (isDestroyed() || !scan.isAdded()) {
            return;
        }
        getSupportFragmentManager().beginTransaction().remove(scan).commitNowAllowingStateLoss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void closeSolvePage() {
        if (!d0() || this.tabIndex != 0 || this.closingSolve || getSupportFragmentManager().isStateSaved() || isFinishing() || isDestroyed()) {
            return;
        }
        final ScanFragment scanFragmentE0 = e0();
        View view = scanFragmentE0 != null ? scanFragmentE0.getView() : null;
        Integer numValueOf = Integer.valueOf(this.solveSourceTab);
        if (!SetsKt.setOf(new Integer[]{4, 6, 5, 3}).contains(Integer.valueOf(numValueOf.intValue()))) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 4;
        boolean z = iIntValue == 6 || iIntValue == 5;
        int height = ((ActivityMainBinding) getMDatabind()).homeTabsHost.getHeight();
        int i = (z && a0() == null) ? 4 : iIntValue;
        if (scanFragmentE0 == null || view == null || !scanFragmentE0.isAdded() || view.getParent() != ((ActivityMainBinding) getMDatabind()).homeTabsHost || view.getLayoutParams() == null || height <= 0) {
            I0(this, i, null, 2, null);
            this.closingSolve = false;
            return;
        }
        H0(i, scanFragmentE0);
        if (this.tabIndex != i) {
            this.closingSolve = false;
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!scanFragmentE0.isAdded() || scanFragmentE0.isRemoving() || scanFragmentE0.getView() != view || view.getParent() != ((ActivityMainBinding) getMDatabind()).homeTabsHost || layoutParams == null) {
            c0(scanFragmentE0);
            return;
        }
        layoutParams.height = height;
        view.setLayoutParams(layoutParams);
        view.bringToFront();
        view.animate().translationY(height).setDuration(250L).withEndAction(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.c0
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.Y(this.a, scanFragmentE0);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void closeWritingTab(@NotNull final AppWebFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((ActivityMainBinding) getMDatabind()).homeTabsHost.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.j
            @Override // java.lang.Runnable
            public final void run() {
                MainActivity.Z(this.a, fragment);
            }
        });
    }

    public final boolean d0() {
        return ((Boolean) this.newHomeEnabled.getValue()).booleanValue();
    }

    public final ScanFragment e0() {
        Object next;
        if (d0()) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(f0(0));
            if (fragmentFindFragmentByTag instanceof ScanFragment) {
                return (ScanFragment) fragmentFindFragmentByTag;
            }
            return null;
        }
        List fragments = getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator it = fragments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Fragment) next) instanceof ScanFragment));
        if (next instanceof ScanFragment) {
            return (ScanFragment) next;
        }
        return null;
    }

    public final String f0(int index) {
        return "newHomeTab:" + index;
    }

    public final void g0() {
        TimeMonitorUtil.INSTANCE.measureTime("加载广告", new Function0() { // from class: com.mathsolvenow.panda.ui.main.m
            public final Object invoke() {
                return MainActivity.h0();
            }
        });
    }

    public final int getBottomNavigationHeight() {
        if (d0() && this.tabIndex == 0) {
            return 0;
        }
        View view = this.bottomNavigation;
        if (view != null) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                view = null;
            }
            int height = view.getHeight();
            if (1 <= height && height < 601) {
                if (height != this.bottomNavHeightCache) {
                    this.bottomNavHeightCache = height;
                }
                return height;
            }
        }
        int i = this.bottomNavHeightCache;
        return (1 > i || i >= 601) ? (int) (56 * getResources().getDisplayMetrics().density) : i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Integer numValueOf;
        OnboardingSync.INSTANCE.observe(this);
        this.viewPager = ((ActivityMainBinding) getMDatabind()).viewPager;
        ((ActivityMainBinding) getMDatabind()).bottomNavigationChat.setVisibility(0);
        NavigationBarView navigationBarView = ((ActivityMainBinding) getMDatabind()).bottomNavigationChat;
        this.bottomNavigation = navigationBarView;
        ViewPager2 viewPager2 = null;
        if (navigationBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            navigationBarView = null;
        }
        navigationBarView.setItemIconTintList((ColorStateList) null);
        if (d0()) {
            this.solveSourceTab = savedInstanceState != null ? savedInstanceState.getInt("key_solve_source_tab", 4) : 4;
            NavigationBarView navigationBarView2 = this.bottomNavigation;
            if (navigationBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView2 = null;
            }
            navigationBarView2.getMenu().clear();
            NavigationBarView navigationBarView3 = this.bottomNavigation;
            if (navigationBarView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView3 = null;
            }
            navigationBarView3.inflateMenu(R.menu.bottom_navigation_new_home);
            BottomNavigationView bottomNavigationView = this.bottomNavigation;
            if (bottomNavigationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                bottomNavigationView = null;
            }
            bottomNavigationView.setItemHorizontalTranslationEnabled(false);
            NavigationBarView navigationBarView4 = this.bottomNavigation;
            if (navigationBarView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView4 = null;
            }
            navigationBarView4.setItemActiveIndicatorEnabled(false);
            NavigationBarView navigationBarView5 = this.bottomNavigation;
            if (navigationBarView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView5 = null;
            }
            navigationBarView5.setItemIconSize((int) (20 * getResources().getDisplayMetrics().density));
            NavigationBarView navigationBarView6 = this.bottomNavigation;
            if (navigationBarView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView6 = null;
            }
            navigationBarView6.setItemTextAppearanceActive(R.style.EPHomeTabLabel);
            NavigationBarView navigationBarView7 = this.bottomNavigation;
            if (navigationBarView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView7 = null;
            }
            navigationBarView7.setItemTextAppearanceInactive(R.style.EPHomeTabLabel);
            NavigationBarView navigationBarView8 = this.bottomNavigation;
            if (navigationBarView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
                navigationBarView8 = null;
            }
            navigationBarView8.getMenu().findItem(R.id.scan).setIcon(new ColorDrawable(0));
            ((ActivityMainBinding) getMDatabind()).newHomeCamera.setVisibility(0);
            ((ActivityMainBinding) getMDatabind()).newHomeCamera.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.b
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws NoWhenBranchMatchedException {
                    MainActivity.k0(this.a, view);
                }
            });
            ((ActivityMainBinding) getMDatabind()).newHomeCamera.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.main.c
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return MainActivity.l0(view, motionEvent);
                }
            });
            getOnBackPressedDispatcher().addCallback(this, this.homeBackCallback);
        }
        NavigationBarView navigationBarView9 = this.bottomNavigation;
        if (navigationBarView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            navigationBarView9 = null;
        }
        BadgeDrawable orCreateBadge = navigationBarView9.getOrCreateBadge(d0() ? R.id.newHome : R.id.history);
        this.historyBadgeDrawable = orCreateBadge;
        if (orCreateBadge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("historyBadgeDrawable");
            orCreateBadge = null;
        }
        orCreateBadge.setBackgroundColor(ContextCompat.getColor(this, R.color.c_f30a34));
        w0();
        u0();
        if (!d0()) {
            ViewPager2 viewPager3 = this.viewPager;
            if (viewPager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager3 = null;
            }
            viewPager3.setAdapter(new FragmentStateAdapter(this) { // from class: com.mathsolvenow.panda.ui.main.MainActivity.initView.3
                {
                    super(this);
                }

                public Fragment createFragment(int position) {
                    if (position == 0) {
                        return new ScanFragment();
                    }
                    if (position != 1) {
                        return position != 2 ? new MeFragment() : new AITutorFragment();
                    }
                    return new HistoryFragment();
                }

                public int getItemCount() {
                    return 4;
                }
            });
        }
        NavigationBarView navigationBarView10 = this.bottomNavigation;
        if (navigationBarView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            navigationBarView10 = null;
        }
        navigationBarView10.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() { // from class: com.mathsolvenow.panda.ui.main.d
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return MainActivity.m0(this.a, menuItem);
            }
        });
        if (d0()) {
            View view = this.viewPager;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                view = null;
            }
            view.setVisibility(8);
            ((ActivityMainBinding) getMDatabind()).homeTabsHost.setVisibility(0);
            if (savedInstanceState != null) {
                numValueOf = Integer.valueOf(savedInstanceState.getInt("key_tab_index"));
            } else {
                numValueOf = getIntent().hasExtra("extra_tab_index") ? Integer.valueOf(getIntent().getIntExtra("extra_tab_index", 4)) : null;
            }
            M0(NewHomeNavigation.INSTANCE.initialPage(true, numValueOf));
            ((ActivityMainBinding) getMDatabind()).homeTabsHost.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.e
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.n0(this.a);
                }
            });
            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass6(null), 3, (Object) null);
        } else if (savedInstanceState != null) {
            this.tabIndex = savedInstanceState.getInt("key_tab_index", 0);
            View view2 = this.viewPager;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                view2 = null;
            }
            view2.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.f
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.o0(this.a);
                }
            });
        } else {
            Intent intent = getIntent();
            M0(NewHomeNavigation.INSTANCE.initialPage(d0(), (intent == null || !intent.hasExtra("extra_tab_index")) ? null : Integer.valueOf(getIntent().getIntExtra("extra_tab_index", 0))));
        }
        if (!d0()) {
            ViewPager2 viewPager4 = this.viewPager;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            viewPager4.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.main.MainActivity.initView.8
                /* JADX WARN: Multi-variable type inference failed */
                public void onPageSelected(int position) {
                    MainActivity.this.tabIndex = position;
                    MainActivity.this.t0(position);
                    MainActivity.this.T(position);
                    if (position == 0) {
                        FirebaseLogger.INSTANCE.logEvent("Home_Record");
                        if (MainActivity.this.d0()) {
                            BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(MainActivity.this), (CoroutineContext) null, (CoroutineStart) null, new MainActivity$initView$8$onPageSelected$1(MainActivity.this, null), 3, (Object) null);
                        }
                    } else if (position == 1) {
                        FirebaseLogger.INSTANCE.logEvent("Recode_History_PageEnter");
                    } else if (position == 2) {
                        FirebaseLogger.INSTANCE.logEvent("Home_AITutor");
                    } else if (position == 3) {
                        FirebaseLogger.INSTANCE.logEvent("Home_ME");
                    }
                    ((MainViewModel) MainActivity.this.getMViewModel()).refreshPurchaseInfo(position);
                }
            });
        }
        ViewPager2 viewPager5 = this.viewPager;
        if (viewPager5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager5;
        }
        viewPager2.setUserInputEnabled(false);
        SNAnalytics.INSTANCE.logAppFirstOpen();
        ((MainViewModel) getMViewModel()).observeUnreadCount().observe(this, new MainActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.g
            public final Object invoke(Object obj) {
                return MainActivity.p0(this.a, (Integer) obj);
            }
        }));
        ((MainViewModel) getMViewModel()).getReviewType().observe(this, new MainActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.h
            public final Object invoke(Object obj) {
                return MainActivity.i0(this.a, (LiveDataEvent) obj);
            }
        }));
        LiveEventBus.get("switchMainTabIndex", Integer.TYPE).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.main.i
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                MainActivity.j0(this.a, (Integer) obj);
            }
        });
        g0();
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        X();
        if (d0()) {
            Q0();
            ((ActivityMainBinding) getMDatabind()).homeTabsHost.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.b0
                @Override // java.lang.Runnable
                public final void run() {
                    MainActivity.r0(this.a);
                }
            });
        }
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(outState);
        outState.putInt("key_tab_index", this.tabIndex);
        outState.putInt("key_solve_source_tab", this.solveSourceTab);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void openExamPrepPage(@Nullable String epId) {
        if (!d0() || getSupportFragmentManager().isStateSaved() || isFinishing() || isDestroyed() || a0() == null) {
            return;
        }
        if (epId != null) {
            openExamPrepPlan(new ExamPrepLocation(epId, null, null, null, null, null, null, null, 254, null));
        } else {
            N0();
            I0(this, 6, null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void openExamPrepPlan(@NotNull ExamPrepLocation location) {
        Intrinsics.checkNotNullParameter(location, "location");
        if (a0() == null || !d0() || isFinishing() || isDestroyed()) {
            return;
        }
        ExamPrepActivity.INSTANCE.start((Context) this, ExamPrepRoute.INSTANCE.plan(location));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void openHomePage(int index) throws NoWhenBranchMatchedException {
        M0(index);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void s0() throws NoWhenBranchMatchedException {
        this.examEntryTab = Integer.valueOf(this.tabIndex);
        this.examEntryUid = a0();
        StudyAccessGate studyAccessGate = this.examPrepGate;
        if (studyAccessGate != null) {
            studyAccessGate.launch();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showRequestPermissionDialog() {
        MaterialDialog materialDialog = new MaterialDialog(this, (DialogBehavior) null, 2, (DefaultConstructorMarker) null);
        MaterialDialog.message$default(materialDialog, Integer.valueOf(R.string.camera_permission_is_needed_to_scan_questions), (CharSequence) null, (Function1) null, 6, (Object) null);
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.enable_now), (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.main.v
            public final Object invoke(Object obj) {
                return MainActivity.J0(this.a, (MaterialDialog) obj);
            }
        }, 2, (Object) null);
        DialogCallbackExtKt.onDismiss(materialDialog, new Function1() { // from class: com.mathsolvenow.panda.ui.main.w
            public final Object invoke(Object obj) {
                return MainActivity.K0((MaterialDialog) obj);
            }
        });
        DialogCallbackExtKt.onCancel(materialDialog, new Function1() { // from class: com.mathsolvenow.panda.ui.main.x
            public final Object invoke(Object obj) {
                return MainActivity.L0((MaterialDialog) obj);
            }
        });
        LifecycleExtKt.lifecycleOwner(materialDialog, this);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Camera_Request_Popup_Show);
        materialDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showUnavailableHomeFeature(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        new AlertDialog.Builder(this).setTitle(title).setMessage(R.string.new_home_unavailable).setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void syncBottomOverlayHeights(@NotNull String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        View view = this.bottomNavigation;
        if (view == null || this.viewPager == null) {
            return;
        }
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            view = null;
        }
        if (view.getVisibility() != 0) {
            return;
        }
        View view3 = this.bottomNavigation;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
        } else {
            view2 = view3;
        }
        int height = view2.getHeight();
        if (1 > height || height >= 601) {
            return;
        }
        boolean z = height != this.bottomNavHeightCache;
        P0(height);
        if (d0()) {
            ((ActivityMainBinding) getMDatabind()).homeTabsHost.setPadding(0, 0, 0, this.tabIndex == 0 ? 0 : height);
        }
        if (this.tabIndex != 0) {
            if (z || ((ActivityMainBinding) getMDatabind()).viewPager.getPaddingBottom() != height) {
                ((ActivityMainBinding) getMDatabind()).viewPager.setPadding(0, 0, 0, height);
                LogUtils.INSTANCE.debugInfo(this.TAG, "syncBottomOverlayHeights(" + reason + ") viewPager padding=" + height);
                return;
            }
            return;
        }
        ((ActivityMainBinding) getMDatabind()).viewPager.setPadding(0, 0, 0, 0);
        ScanFragment scanFragmentE0 = e0();
        if (scanFragmentE0 != null) {
            scanFragmentE0.updateBottomMargin(height);
        }
        if (z) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "syncBottomOverlayHeights(" + reason + ") scan margin=" + height);
        }
    }

    public final void t0(int index) {
        int i;
        NavigationBarView navigationBarView = null;
        if (!d0()) {
            NavigationBarView navigationBarView2 = this.bottomNavigation;
            if (navigationBarView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            } else {
                navigationBarView = navigationBarView2;
            }
            Menu menu = navigationBarView.getMenu();
            Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
            menu.getItem(index).setChecked(true);
            return;
        }
        if (index == 0) {
            i = R.id.scan;
        } else if (index == 3) {
            i = R.id.me;
        } else if (index != 5) {
            i = index != 6 ? R.id.newHome : R.id.newExamPrep;
        } else {
            i = R.id.newWriting;
        }
        NavigationBarView navigationBarView3 = this.bottomNavigation;
        if (navigationBarView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
        } else {
            navigationBarView = navigationBarView3;
        }
        navigationBarView.getMenu().findItem(i).setChecked(true);
        setEnabled(index != 4);
    }

    public final void u0() {
        View view = this.bottomNavigation;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            view = null;
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.main.q
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                MainActivity.v0(this.a, view2, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    public final void w0() {
        View view = this.bottomNavigation;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
            view = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.p
            public final WindowInsetsCompat onApplyWindowInsets(View view3, WindowInsetsCompat windowInsetsCompat) {
                return MainActivity.x0(this.a, view3, windowInsetsCompat);
            }
        });
        View view3 = this.bottomNavigation;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomNavigation");
        } else {
            view2 = view3;
        }
        ViewCompat.requestApplyInsets(view2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(final int type) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "显示要好评弹窗，" + type);
        GoodReviewDialogV2 goodReviewDialogV2 = new GoodReviewDialogV2(this);
        GoodReviewDialogV2.setTitle$default(goodReviewDialogV2, getString(R.string.enjoy_solvely), null, 2, null).setActionButton(getString(R.string.submit), new Function3() { // from class: com.mathsolvenow.panda.ui.main.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MainActivity.A0(this.a, (String) obj, (List) obj2, ((Integer) obj3).intValue());
            }
        });
        goodReviewDialogV2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.mathsolvenow.panda.ui.main.o
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MainActivity.C0(type, dialogInterface);
            }
        });
        if (isFinishing()) {
            return;
        }
        goodReviewDialogV2.show();
    }
}
