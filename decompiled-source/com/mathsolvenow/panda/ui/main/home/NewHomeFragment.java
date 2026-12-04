package com.mathsolvenow.panda.ui.main.home;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseVbFragment;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.gate.DenyReason;
import com.mathsolvenow.panda.app.gate.StudyAccessGate;
import com.mathsolvenow.panda.databinding.FragmentNewHomeBinding;
import com.mathsolvenow.panda.databinding.ItemNewHomeRecentBinding;
import com.mathsolvenow.panda.databinding.ViewNewHomeContentBinding;
import com.mathsolvenow.panda.ui.appweb.AppWebActivity;
import com.mathsolvenow.panda.ui.appweb.AppWebDestination;
import com.mathsolvenow.panda.ui.appweb.AppWebPayload;
import com.mathsolvenow.panda.ui.calculator.CalculatorActivity;
import com.mathsolvenow.panda.ui.examprep.ExamPrepActivity;
import com.mathsolvenow.panda.ui.examprep.ExamPrepLocation;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.studyset.StudySetActivity;
import com.mathsolvenow.panda.ui.studyset.StudySetCreationActivity;
import com.mathsolvenow.panda.ui.studyset.StudySetSourceSheet;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000³\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u000b*\u0001k\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001tB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0002H\u0014¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0005J\u0017\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u00020-H\u0016¢\u0006\u0004\b3\u00100J\u0017\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\u0005J\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0005R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u00060>R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010H\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010\\\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010WR\u0014\u0010^\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010WR\"\u0010d\u001a\u0010\u0012\f\u0012\n a*\u0004\u0018\u00010`0`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010f\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010WR\u0014\u0010h\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010WR\u0014\u0010j\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010WR\u0014\u0010n\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010q\u001a\u0004\u0018\u00010\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\br\u0010,¨\u0006u"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbFragment;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "Lcom/mathsolvenow/panda/databinding/FragmentNewHomeBinding;", "<init>", "()V", "", "n0", "", "I", "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;", "entry", "b0", "(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;)V", "g0", "entrance", "h0", "(Ljava/lang/String;)V", "Lcom/mathsolvenow/panda/app/gate/DenyReason;", "reason", "o0", "(Lcom/mathsolvenow/panda/app/gate/DenyReason;)V", "Lcom/mathsolvenow/panda/ui/main/MainActivity;", "c0", "()Lcom/mathsolvenow/panda/ui/main/MainActivity;", "", "value", "", "J", "(F)I", AppWebPayload.PRESENTATION_PAGE, "s0", "(I)V", "p0", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;", "state", "l0", "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel$RecentState;)V", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "record", "G", "(Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;)V", "createViewModel", "()Lcom/mathsolvenow/panda/ui/main/home/NewHomeViewModel;", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "", "hidden", "onHiddenChanged", "(Z)V", "onPause", "onDestroyView", "Lcom/mathsolvenow/panda/databinding/ViewNewHomeContentBinding;", "a", "Lcom/mathsolvenow/panda/databinding/ViewNewHomeContentBinding;", "contentBinding", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter;", "recentAdapter", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation;", "c", "Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation;", "entryContinuation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "deletingRecent", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "e", "Lcom/mathsolvenow/panda/ui/main/home/RecentDeleteAnalytics;", "deleteAnalytics", "Lcom/mathsolvenow/panda/ui/main/home/FailedPlanExposure;", "f", "Lcom/mathsolvenow/panda/ui/main/home/FailedPlanExposure;", "failedPlanExposure", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "g", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "recentLayoutListener", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "h", "Lcom/mathsolvenow/panda/app/gate/StudyAccessGate;", "recentGate", "i", "examPrepGate", "j", "tutorGate", CampaignEx.JSON_KEY_AD_K, "miniGamesGate", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "l", "Landroidx/activity/result/ActivityResultLauncher;", "studySetResult", "m", "flashcardsGate", "n", "quizGate", "o", "guideGate", "com/mathsolvenow/panda/ui/main/home/NewHomeFragment$pageCallback$1", TtmlNode.TAG_P, "Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$pageCallback$1;", "pageCallback", "M", "()Lcom/mathsolvenow/panda/databinding/FragmentNewHomeBinding;", "binding", "N", "viewModel", "RecentAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,447:1\n1310#2,2:448\n1#3:450\n1#3:467\n310#4:451\n326#4,4:452\n311#4:456\n256#4,2:472\n310#4:474\n326#4,4:475\n311#4:479\n256#4,2:484\n256#4,2:486\n157#4,8:488\n310#4:496\n326#4,4:497\n311#4:501\n1617#5,9:457\n1869#5:466\n1870#5:468\n1626#5:469\n1878#5,2:470\n1880#5:480\n774#5:481\n865#5,2:482\n*S KotlinDebug\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeFragment\n*L\n87#1:448,2\n213#1:467\n141#1:451\n141#1:452,4\n141#1:456\n280#1:472,2\n281#1:474\n281#1:475,4\n281#1:479\n303#1:484,2\n304#1:486,2\n111#1:488,8\n154#1:496\n154#1:497,4\n154#1:501\n213#1:457,9\n213#1:466\n213#1:468\n213#1:469\n279#1:470,2\n279#1:480\n302#1:481\n302#1:482,2\n*E\n"})
public final class NewHomeFragment extends BaseVbFragment<NewHomeViewModel, FragmentNewHomeBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ViewNewHomeContentBinding contentBinding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final RecentAdapter recentAdapter = new RecentAdapter();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public HomeEntryContinuation entryContinuation;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean deletingRecent;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RecentDeleteAnalytics deleteAnalytics;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final FailedPlanExposure failedPlanExposure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final ViewTreeObserver.OnGlobalLayoutListener recentLayoutListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate recentGate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate examPrepGate;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate tutorGate;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate miniGamesGate;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> studySetResult;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate flashcardsGate;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate quizGate;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final StudyAccessGate guideGate;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final NewHomeFragment$pageCallback$1 pageCallback;

    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00142\u000e\u0010\u0017\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter$Holder;", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment;", "<init>", "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment;)V", "", "getItemCount", "()I", "index", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "i", "(I)Lcom/mathsolvenow/panda/ui/main/home/RecentLearning;", "Landroid/view/ViewGroup;", "parent", "viewType", "g", "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter$Holder;", "", "next", "", "submit", "(Ljava/util/List;)V", "holder", "position", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter$Holder;I)V", "Ljava/util/List;", "records", "Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "j", "Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "openRow", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNewHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n256#2,2:448\n1#3:450\n*S KotlinDebug\n*F\n+ 1 NewHomeFragment.kt\ncom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter\n*L\n384#1:448,2\n*E\n"})
    public final class RecentAdapter extends RecyclerView.Adapter<Holder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public List<RecentLearning> records = CollectionsKt.emptyList();

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        @Nullable
        public RecentSwipeLayout openRow;

        /* JADX INFO: compiled from: NewHomeFragment.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "swipe", "<init>", "(Lcom/mathsolvenow/panda/ui/main/home/NewHomeFragment$RecentAdapter;Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;)V", "c", "Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "getSwipe", "()Lcom/mathsolvenow/panda/ui/main/home/RecentSwipeLayout;", "Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "getRow", "()Lcom/mathsolvenow/panda/databinding/ItemNewHomeRecentBinding;", "row", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public final class Holder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final RecentSwipeLayout swipe;
            public final /* synthetic */ RecentAdapter d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Holder(@NotNull RecentAdapter recentAdapter, RecentSwipeLayout recentSwipeLayout) {
                super(recentSwipeLayout);
                Intrinsics.checkNotNullParameter(recentSwipeLayout, "swipe");
                this.d = recentAdapter;
                this.swipe = recentSwipeLayout;
            }

            @NotNull
            public final ItemNewHomeRecentBinding getRow() {
                return this.swipe.getRow();
            }

            @NotNull
            public final RecentSwipeLayout getSwipe() {
                return this.swipe;
            }
        }

        /* JADX INFO: compiled from: NewHomeFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[RecentLearning.Kind.values().length];
                try {
                    iArr[RecentLearning.Kind.EXAM_PREP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RecentLearning.Kind.LECTURE_NOTES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RecentLearning.Kind.QUIZ.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[RecentLearning.Kind.STUDY_SET.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public RecentAdapter() {
        }

        public static final Unit e(RecentAdapter recentAdapter, NewHomeFragment newHomeFragment, RecentLearning recentLearning) {
            recentAdapter.openRow = null;
            newHomeFragment.G(recentLearning);
            return Unit.INSTANCE;
        }

        public static final Unit f(RecentAdapter recentAdapter, RecentLearning recentLearning, NewHomeFragment newHomeFragment, String str, View view) {
            String epId;
            MainActivity mainActivityC0;
            Intrinsics.checkNotNullParameter(view, "it");
            RecentSwipeLayout recentSwipeLayout = recentAdapter.openRow;
            if (recentSwipeLayout != null) {
                recentSwipeLayout.close();
                recentAdapter.openRow = null;
                return Unit.INSTANCE;
            }
            FirebaseLogger.INSTANCE.logEvent("NewHome_StudySet_Click", MapsKt.mapOf(TuplesKt.to("set_id", recentLearning.getId())));
            if (recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP && (epId = recentLearning.getEpId()) != null && !StringsKt.isBlank(epId) && !recentLearning.getFailed() && newHomeFragment.N().owns(recentLearning)) {
                ExamPrepLocation location = recentLearning.getLocation();
                if (location != null && (mainActivityC0 = newHomeFragment.c0()) != null) {
                    mainActivityC0.openExamPrepPlan(location);
                }
            } else if (recentLearning.getKind() == RecentLearning.Kind.STUDY_SET && newHomeFragment.N().owns(recentLearning)) {
                StudySetActivity.Companion companion = StudySetActivity.INSTANCE;
                Context contextRequireContext = newHomeFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                companion.start(contextRequireContext, recentLearning.getId());
            } else {
                MainActivity mainActivityC1 = newHomeFragment.c0();
                if (mainActivityC1 != null) {
                    mainActivityC1.showUnavailableHomeFeature(str);
                }
            }
            return Unit.INSTANCE;
        }

        public static final Unit h(RecentAdapter recentAdapter, RecentSwipeLayout recentSwipeLayout) {
            RecentSwipeLayout recentSwipeLayout2 = recentAdapter.openRow;
            if (recentSwipeLayout2 != recentSwipeLayout && recentSwipeLayout2 != null) {
                recentSwipeLayout2.close();
            }
            recentAdapter.openRow = recentSwipeLayout;
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull Holder holder, int position) throws NoWhenBranchMatchedException {
            int i;
            String string;
            String str;
            int i2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            final RecentLearning recentLearning = this.records.get(position);
            ItemNewHomeRecentBinding row = holder.getRow();
            holder.getSwipe().bind(recentLearning.getOwned());
            RecentSwipeLayout swipe = holder.getSwipe();
            final NewHomeFragment newHomeFragment = NewHomeFragment.this;
            swipe.setOnDelete(new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.e0
                public final Object invoke() {
                    return NewHomeFragment.RecentAdapter.e(this.a, newHomeFragment, recentLearning);
                }
            });
            row.title.setText(recentLearning.getTitle());
            NewHomeFragment newHomeFragment2 = NewHomeFragment.this;
            int i3 = WhenMappings.$EnumSwitchMapping$0[recentLearning.getKind().ordinal()];
            if (i3 == 1) {
                i = R.string.new_home_exam_prep;
            } else if (i3 == 2) {
                i = R.string.new_home_lecture_notes;
            } else if (i3 == 3) {
                i = R.string.new_home_quiz;
            } else {
                if (i3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.string.new_home_study_set;
            }
            final String string2 = newHomeFragment2.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (recentLearning.getFailed()) {
                string = NewHomeFragment.this.getString(R.string.new_home_failed);
            } else if (recentLearning.getProgress() != null) {
                string = NewHomeFragment.this.getString(R.string.new_home_complete, new Object[]{recentLearning.getProgress()});
            } else {
                RecentLearningTime recentLearningTime = RecentLearningTime.INSTANCE;
                Resources resources = NewHomeFragment.this.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                string = recentLearningTime.format(resources, recentLearning.getCreatedAt());
            }
            Intrinsics.checkNotNull(string);
            AppCompatTextView appCompatTextView = row.subtitle;
            if (string.length() == 0) {
                str = string2;
            } else {
                str = string2 + " · " + string;
            }
            appCompatTextView.setText(str);
            if (recentLearning.getKind() == RecentLearning.Kind.EXAM_PREP) {
                i2 = recentLearning.getPublicExam() ? 40 : 22;
            } else {
                i2 = 24;
            }
            RecentLearningBindingKt.bindRecentIcon(row, recentLearning, i2);
            ShapeTextView shapeTextView = row.failedTag;
            Intrinsics.checkNotNullExpressionValue(shapeTextView, "failedTag");
            shapeTextView.setVisibility(recentLearning.getFailed() ? 0 : 8);
            RecentLearningBindingKt.bindRecentProgress(row, recentLearning.getProgress());
            ShapeFrameLayout root = row.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            final NewHomeFragment newHomeFragment3 = NewHomeFragment.this;
            ViewExtKt.clickNoRepeat$default(root, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.f0
                public final Object invoke(Object obj) {
                    return NewHomeFragment.RecentAdapter.f(this.a, recentLearning, newHomeFragment3, string2, (View) obj);
                }
            }, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final RecentSwipeLayout recentSwipeLayout = new RecentSwipeLayout(context, null, 2, null);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
            NewHomeFragment newHomeFragment = NewHomeFragment.this;
            layoutParams.setMarginStart(newHomeFragment.J(20.0f));
            layoutParams.setMarginEnd(newHomeFragment.J(20.0f));
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = newHomeFragment.J(8.0f);
            recentSwipeLayout.setLayoutParams(layoutParams);
            recentSwipeLayout.setOnOpened(new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.d0
                public final Object invoke() {
                    return NewHomeFragment.RecentAdapter.h(this.a, recentSwipeLayout);
                }
            });
            return new Holder(this, recentSwipeLayout);
        }

        public int getItemCount() {
            return this.records.size();
        }

        @Nullable
        public final RecentLearning i(int index) {
            return (RecentLearning) CollectionsKt.getOrNull(this.records, index);
        }

        public final void submit(@NotNull final List<RecentLearning> next) {
            Intrinsics.checkNotNullParameter(next, "next");
            RecentSwipeLayout recentSwipeLayout = this.openRow;
            if (recentSwipeLayout != null) {
                recentSwipeLayout.close();
            }
            this.openRow = null;
            final List<RecentLearning> list = this.records;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: com.mathsolvenow.panda.ui.main.home.NewHomeFragment$RecentAdapter$submit$diff$1
                public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                    return Intrinsics.areEqual(list.get(oldItemPosition), next.get(newItemPosition));
                }

                public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                    String epId;
                    String epId2;
                    RecentLearning recentLearning = list.get(oldItemPosition);
                    RecentLearning recentLearning2 = next.get(newItemPosition);
                    if (recentLearning.getEpId() == null && recentLearning2.getEpId() == null) {
                        epId = recentLearning.getId();
                        epId2 = recentLearning2.getId();
                    } else {
                        epId = recentLearning.getEpId();
                        epId2 = recentLearning2.getEpId();
                    }
                    return Intrinsics.areEqual(epId, epId2);
                }

                public int getNewListSize() {
                    return next.size();
                }

                public int getOldListSize() {
                    return list.size();
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            this.records = next;
            diffResultCalculateDiff.dispatchUpdatesTo(this);
        }
    }

    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[HomeEntryContinuation.Entry.values().length];
            try {
                iArr[HomeEntryContinuation.Entry.TUTOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.MINI_GAMES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.RECENT_FILTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.EXAM_PREP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.FLASHCARDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.QUIZ.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[HomeEntryContinuation.Entry.STUDY_GUIDE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[RecentLearning.Filter.values().length];
            try {
                iArr2[RecentLearning.Filter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[RecentLearning.Filter.STUDY_SETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[RecentLearning.Filter.EXAM_PREP.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeFragment$initView$18, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.home.NewHomeFragment$initView$18", f = "NewHomeFragment.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass18 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass18(Continuation<? super AnonymousClass18> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NewHomeFragment.this.new AnonymousClass18(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
                final NewHomeFragment newHomeFragment = NewHomeFragment.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.main.home.NewHomeFragment.initView.18.1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                        if (userEvent instanceof UserEvent.LogoutSuccess) {
                            HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
                            if (homeEntryContinuation != null) {
                                homeEntryContinuation.loggedOut();
                            }
                        } else {
                            HomeEntryContinuation homeEntryContinuation2 = newHomeFragment.entryContinuation;
                            if (homeEntryContinuation2 != null) {
                                homeEntryContinuation2.sessionChanged();
                            }
                        }
                        if (!(userEvent instanceof UserEvent.LoginFailure)) {
                            if ((userEvent instanceof UserEvent.LoginSyncSuccess) || (userEvent instanceof UserEvent.AnonymousSyncLoginSuccess)) {
                                NewHomeViewModel.refresh$default(newHomeFragment.N(), false, false, 3, null);
                            } else {
                                NewHomeViewModel.invalidate$default(newHomeFragment.N(), false, false, 2, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (userEventFlow.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeFragment$initView$2, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<String> {
        public AnonymousClass2(Object obj) {
            super(0, obj, NewHomeFragment.class, "currentEntryUid", "currentEntryUid()Ljava/lang/String;", 0);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((NewHomeFragment) ((CallableReference) this).receiver).I();
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.home.NewHomeFragment$initView$4, reason: invalid class name */
    /* JADX INFO: compiled from: NewHomeFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<HomeEntryContinuation.Entry, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, NewHomeFragment.class, "openGrantedEntry", "openGrantedEntry(Lcom/mathsolvenow/panda/ui/main/home/HomeEntryContinuation$Entry;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(HomeEntryContinuation.Entry entry) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(entry, "p0");
            ((NewHomeFragment) ((CallableReference) this).receiver).g0(entry);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((HomeEntryContinuation.Entry) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.mathsolvenow.panda.ui.main.home.NewHomeFragment$pageCallback$1] */
    public NewHomeFragment() {
        RecentDeleteAnalytics recentDeleteAnalytics = new RecentDeleteAnalytics(null, 1, null);
        this.deleteAnalytics = recentDeleteAnalytics;
        this.failedPlanExposure = new FailedPlanExposure(recentDeleteAnalytics);
        this.recentLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.main.home.j
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                NewHomeFragment.k0(this.a);
            }
        };
        this.recentGate = new StudyAccessGate((Fragment) this, "home_recent_filter", false, (Function1<? super DenyReason, Unit>) new NewHomeFragment$recentGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.k
            public final Object invoke() {
                return NewHomeFragment.j0(this.a);
            }
        });
        this.examPrepGate = new StudyAccessGate((Fragment) this, "home_exam_prep", false, (Function1<? super DenyReason, Unit>) new NewHomeFragment$examPrepGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.l
            public final Object invoke() {
                return NewHomeFragment.K(this.a);
            }
        });
        AppWebDestination appWebDestination = AppWebDestination.TUTOR;
        this.tutorGate = new StudyAccessGate(this, appWebDestination.getGateKey(), appWebDestination.getRequiresSubscription(), new NewHomeFragment$tutorGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.m
            public final Object invoke() {
                return NewHomeFragment.r0(this.a);
            }
        });
        AppWebDestination appWebDestination2 = AppWebDestination.MINI_GAMES;
        this.miniGamesGate = new StudyAccessGate(this, appWebDestination2.getGateKey(), appWebDestination2.getRequiresSubscription(), new NewHomeFragment$miniGamesGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.n
            public final Object invoke() {
                return NewHomeFragment.d0(this.a);
            }
        });
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.main.home.o
            public final void onActivityResult(Object obj) {
                NewHomeFragment.q0(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.studySetResult = activityResultLauncherRegisterForActivityResult;
        this.flashcardsGate = new StudyAccessGate((Fragment) this, "home_flashcards", false, (Function1<? super DenyReason, Unit>) new NewHomeFragment$flashcardsGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.q
            public final Object invoke() {
                return NewHomeFragment.L(this.a);
            }
        });
        this.quizGate = new StudyAccessGate((Fragment) this, "home_quiz", false, (Function1<? super DenyReason, Unit>) new NewHomeFragment$quizGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.r
            public final Object invoke() {
                return NewHomeFragment.i0(this.a);
            }
        });
        this.guideGate = new StudyAccessGate((Fragment) this, "home_study_guide", false, (Function1<? super DenyReason, Unit>) new NewHomeFragment$guideGate$1(this), (Function0<Unit>) new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.s
            public final Object invoke() {
                return NewHomeFragment.O(this.a);
            }
        });
        this.pageCallback = new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.main.home.NewHomeFragment$pageCallback$1
            public void onPageSelected(int position) {
                this.a.s0(position);
            }
        };
    }

    public static final Unit H(NewHomeFragment newHomeFragment, RecentLearning recentLearning) {
        if (newHomeFragment.deletingRecent || !newHomeFragment.N().owns(recentLearning)) {
            return Unit.INSTANCE;
        }
        newHomeFragment.deleteAnalytics.confirmed(recentLearning);
        newHomeFragment.deletingRecent = true;
        LifecycleOwner viewLifecycleOwner = newHomeFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new NewHomeFragment$confirmRecentDelete$1$1(newHomeFragment, recentLearning, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static final Unit K(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.EXAM_PREP);
        }
        return Unit.INSTANCE;
    }

    public static final Unit L(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.FLASHCARDS);
        }
        return Unit.INSTANCE;
    }

    public static final Unit O(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.STUDY_GUIDE);
        }
        return Unit.INSTANCE;
    }

    public static final boolean P(NewHomeFragment newHomeFragment) {
        return (newHomeFragment.M() == null || newHomeFragment.isHidden()) ? false : true;
    }

    public static final void Q(NewHomeFragment newHomeFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual(bundle.getString("uid"), newHomeFragment.I())) {
            newHomeFragment.studySetResult.launch(new Intent(newHomeFragment.requireContext(), (Class<?>) StudySetCreationActivity.class).putExtra("createEntrance", bundle.getString("entrance")).putExtra("source", bundle.getString("source")));
        }
    }

    public static final WindowInsetsCompat R(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, view.getPaddingBottom());
        return windowInsetsCompat;
    }

    public static final Unit S(NewHomeFragment newHomeFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent("Home_Caculator");
        newHomeFragment.startActivity(new Intent(newHomeFragment.requireContext(), (Class<?>) CalculatorActivity.class));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit T(NewHomeFragment newHomeFragment, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent("NewHome_SnapSolve_Click");
        MainActivity mainActivityC0 = newHomeFragment.c0();
        if (mainActivityC0 != null) {
            mainActivityC0.openHomePage(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit U(NewHomeFragment newHomeFragment, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        FirebaseLogger.INSTANCE.logEvent("Home_whiteboard_Click");
        newHomeFragment.b0(HomeEntryContinuation.Entry.TUTOR);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void V(NewHomeFragment newHomeFragment, String str, Bundle bundle) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        NewHomeViewModel.RecentState recentState = (NewHomeViewModel.RecentState) newHomeFragment.N().getRecent().getValue();
        if (recentState != null) {
            newHomeFragment.l0(recentState);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit W(NewHomeFragment newHomeFragment, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        newHomeFragment.b0(HomeEntryContinuation.Entry.RECENT_FILTER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit X(NewHomeFragment newHomeFragment, HomeTool homeTool) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(homeTool, "tool");
        FirebaseLogger.INSTANCE.logEvent("NewHome_CreateStudySet_Click", MapsKt.mapOf(TuplesKt.to("item_name", homeTool.getEventName())));
        if (homeTool == HomeTool.e) {
            newHomeFragment.b0(HomeEntryContinuation.Entry.MINI_GAMES);
        } else if (homeTool == HomeTool.d) {
            newHomeFragment.b0(HomeEntryContinuation.Entry.EXAM_PREP);
        } else if (homeTool == HomeTool.a) {
            newHomeFragment.b0(HomeEntryContinuation.Entry.FLASHCARDS);
        } else if (homeTool == HomeTool.b) {
            newHomeFragment.b0(HomeEntryContinuation.Entry.QUIZ);
        } else if (homeTool == HomeTool.c) {
            newHomeFragment.b0(HomeEntryContinuation.Entry.STUDY_GUIDE);
        } else {
            MainActivity mainActivityC0 = newHomeFragment.c0();
            if (mainActivityC0 != null) {
                String string = newHomeFragment.getString(homeTool.getTitle());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                mainActivityC0.showUnavailableHomeFeature(string);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void Y(NewHomeFragment newHomeFragment, ViewNewHomeContentBinding viewNewHomeContentBinding, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        NewHomeTutorLayout.Metrics metricsMeasure = NewHomeTutorLayout.INSTANCE.measure((i3 - i) / newHomeFragment.getResources().getDisplayMetrics().density, newHomeFragment.getResources().getConfiguration().fontScale);
        float artworkScale = metricsMeasure.getArtworkScale();
        FrameLayout frameLayout = viewNewHomeContentBinding.tutor.artwork;
        frameLayout.setPivotX(frameLayout.getWidth());
        FrameLayout frameLayout2 = viewNewHomeContentBinding.tutor.artwork;
        frameLayout2.setPivotY(frameLayout2.getHeight() / 2.0f);
        viewNewHomeContentBinding.tutor.artwork.setScaleX(artworkScale);
        viewNewHomeContentBinding.tutor.artwork.setScaleY(artworkScale);
        int iJ = newHomeFragment.J(metricsMeasure.getCopyWidth());
        if (viewNewHomeContentBinding.tutor.copy.getLayoutParams().width != iJ) {
            LinearLayout linearLayout = viewNewHomeContentBinding.tutor.copy;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "copy");
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = iJ;
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z(NewHomeFragment newHomeFragment, NewHomeViewModel.RecentState recentState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(recentState);
        newHomeFragment.l0(recentState);
        return Unit.INSTANCE;
    }

    public static final void a0(NewHomeFragment newHomeFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        if (Intrinsics.areEqual(bundle.getString("uid"), newHomeFragment.I())) {
            NewHomeViewModel.invalidate$default(newHomeFragment.N(), false, false, 3, null);
        }
    }

    public static final Unit d0(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.MINI_GAMES);
        }
        return Unit.INSTANCE;
    }

    public static final void e0(NewHomeFragment newHomeFragment) {
        newHomeFragment.n0();
    }

    public static final void f0(NewHomeFragment newHomeFragment) {
        newHomeFragment.n0();
    }

    public static final Unit i0(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.QUIZ);
        }
        return Unit.INSTANCE;
    }

    public static final Unit j0(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.RECENT_FILTER);
        }
        return Unit.INSTANCE;
    }

    public static final void k0(NewHomeFragment newHomeFragment) {
        newHomeFragment.n0();
    }

    public static final void m0(NewHomeFragment newHomeFragment, View view) {
        NewHomeViewModel.refresh$default(newHomeFragment.N(), false, false, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0() {
        RecyclerView recyclerView;
        FragmentNewHomeBinding fragmentNewHomeBindingM = M();
        if (fragmentNewHomeBindingM == null || (recyclerView = fragmentNewHomeBindingM.learningList) == null || !isResumed() || isHidden() || !recyclerView.isShown()) {
            return;
        }
        LinearLayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
            return;
        }
        IntRange intRange = new IntRange(Math.max(iFindFirstVisibleItemPosition, 1), iFindLastVisibleItemPosition);
        ArrayList arrayList = new ArrayList();
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            RecentLearning recentLearningI = this.recentAdapter.i(it.nextInt() - 1);
            if (recentLearningI != null) {
                arrayList.add(recentLearningI);
            }
        }
        this.failedPlanExposure.rowsShown(I(), arrayList);
    }

    public static final void q0(NewHomeFragment newHomeFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        NewHomeViewModel.invalidate$default(newHomeFragment.N(), false, false, 3, null);
    }

    public static final Unit r0(NewHomeFragment newHomeFragment) {
        HomeEntryContinuation homeEntryContinuation = newHomeFragment.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.granted(HomeEntryContinuation.Entry.TUTOR);
        }
        return Unit.INSTANCE;
    }

    public final void G(final RecentLearning record) {
        if (!this.deletingRecent && record.getOwned() && N().owns(record)) {
            RecentDeleteDialogKt.showRecentDeleteDialog(this, record, this.deleteAnalytics, new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.t
                public final Object invoke() {
                    return NewHomeFragment.H(this.a, record);
                }
            });
        }
    }

    public final String I() {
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

    public final int J(float value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FragmentNewHomeBinding M() {
        return (FragmentNewHomeBinding) getBindingOrNull();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NewHomeViewModel N() {
        return (NewHomeViewModel) getMViewModel();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b0(HomeEntryContinuation.Entry entry) throws NoWhenBranchMatchedException {
        HomeEntryContinuation homeEntryContinuation = this.entryContinuation;
        if (homeEntryContinuation == null) {
            return;
        }
        homeEntryContinuation.start(entry, UserManager.INSTANCE.isRealLoggedIn() && I() == null);
        switch (WhenMappings.$EnumSwitchMapping$0[entry.ordinal()]) {
            case 1:
                this.tutorGate.launch();
                return;
            case 2:
                this.miniGamesGate.launch();
                return;
            case 3:
                this.recentGate.launch();
                return;
            case 4:
                this.examPrepGate.launch();
                return;
            case 5:
                this.flashcardsGate.launch();
                return;
            case 6:
                this.quizGate.launch();
                return;
            case 7:
                this.guideGate.launch();
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final MainActivity c0() {
        MainActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            return activity;
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void g0(HomeEntryContinuation.Entry entry) throws NoWhenBranchMatchedException {
        switch (WhenMappings.$EnumSwitchMapping$0[entry.ordinal()]) {
            case 1:
                AppWebActivity.Companion companion = AppWebActivity.INSTANCE;
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                AppWebActivity.Companion.start$default(companion, contextRequireContext, AppWebDestination.TUTOR, null, null, 12, null);
                return;
            case 2:
                AppWebActivity.Companion companion2 = AppWebActivity.INSTANCE;
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                AppWebActivity.Companion.start$default(companion2, contextRequireContext2, AppWebDestination.MINI_GAMES, null, null, 12, null);
                return;
            case 3:
                p0();
                return;
            case 4:
                ExamPrepActivity.Companion companion3 = ExamPrepActivity.INSTANCE;
                Context contextRequireContext3 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                ExamPrepActivity.Companion.start$default(companion3, contextRequireContext3, null, 2, null);
                return;
            case 5:
                h0("flashcards");
                return;
            case 6:
                h0("quiz");
                return;
            case 7:
                h0("guide");
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void h0(String entrance) {
        String strI = I();
        if (strI != null) {
            StudySetSourceSheet.Companion companion = StudySetSourceSheet.INSTANCE;
            FragmentManager parentFragmentManager = getParentFragmentManager();
            Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
            companion.show(parentFragmentManager, strI, entrance);
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void initView(@Nullable Bundle savedInstanceState) {
        HomeEntryContinuation.Entry entry;
        String string;
        FragmentNewHomeBinding fragmentNewHomeBindingM = M();
        if (fragmentNewHomeBindingM == null) {
            return;
        }
        getParentFragmentManager().setFragmentResultListener("epDataChanged", getViewLifecycleOwner(), new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.main.home.e
            public final void onFragmentResult(String str, Bundle bundle) {
                NewHomeFragment.a0(this.a, str, bundle);
            }
        });
        if (savedInstanceState != null && (string = savedInstanceState.getString("homePendingEntry")) != null) {
            HomeEntryContinuation.Entry[] entryArrValues = HomeEntryContinuation.Entry.values();
            int length = entryArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    entry = null;
                    break;
                }
                entry = entryArrValues[i];
                if (Intrinsics.areEqual(entry.name(), string)) {
                    break;
                } else {
                    i++;
                }
            }
        } else {
            entry = null;
            break;
        }
        this.entryContinuation = new HomeEntryContinuation(getViewLifecycleOwner().getLifecycle(), new AnonymousClass2(this), new Function0() { // from class: com.mathsolvenow.panda.ui.main.home.w
            public final Object invoke() {
                return Boolean.valueOf(NewHomeFragment.P(this.a));
            }
        }, new AnonymousClass4(this), entry != null ? new HomeEntryContinuation.Pending(entry, savedInstanceState.getString("homePendingSourceUid"), savedInstanceState.getString("homePendingGrantedUid")) : null);
        getParentFragmentManager().setFragmentResultListener(StudySetSourceSheet.RESULT, getViewLifecycleOwner(), new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.main.home.x
            public final void onFragmentResult(String str, Bundle bundle) {
                NewHomeFragment.Q(this.a, str, bundle);
            }
        });
        fragmentNewHomeBindingM.learningList.setLayoutManager(new LinearLayoutManager(requireContext()));
        final ViewNewHomeContentBinding viewNewHomeContentBindingInflate = ViewNewHomeContentBinding.inflate(getLayoutInflater(), fragmentNewHomeBindingM.learningList, false);
        this.contentBinding = viewNewHomeContentBindingInflate;
        Intrinsics.checkNotNullExpressionValue(viewNewHomeContentBindingInflate, "also(...)");
        RecyclerView recyclerView = fragmentNewHomeBindingM.learningList;
        LinearLayout root = viewNewHomeContentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        recyclerView.setAdapter(new ConcatAdapter(new RecyclerView.Adapter[]{new HomeHeaderAdapter(root), this.recentAdapter}));
        fragmentNewHomeBindingM.learningList.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.mathsolvenow.panda.ui.main.home.NewHomeFragment.initView.7
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                NewHomeFragment.this.n0();
            }
        });
        fragmentNewHomeBindingM.learningList.getViewTreeObserver().addOnGlobalLayoutListener(this.recentLayoutListener);
        ViewCompat.setOnApplyWindowInsetsListener(fragmentNewHomeBindingM.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.main.home.y
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return NewHomeFragment.R(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(fragmentNewHomeBindingM.getRoot());
        ShapeFrameLayout shapeFrameLayout = fragmentNewHomeBindingM.calculator;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "calculator");
        ViewExtKt.clickNoRepeat$default(shapeFrameLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.z
            public final Object invoke(Object obj) {
                return NewHomeFragment.S(this.a, (View) obj);
            }
        }, 1, null);
        ShapeLinearLayout shapeLinearLayout = viewNewHomeContentBindingInflate.snapSolve;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "snapSolve");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.a0
            public final Object invoke(Object obj) {
                return NewHomeFragment.T(this.a, (View) obj);
            }
        }, 1, null);
        ShapeFrameLayout root2 = viewNewHomeContentBindingInflate.tutor.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtKt.clickNoRepeat$default(root2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.b0
            public final Object invoke(Object obj) {
                return NewHomeFragment.U(this.a, (View) obj);
            }
        }, 1, null);
        getParentFragmentManager().setFragmentResultListener("recentFilterChanged", getViewLifecycleOwner(), new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.main.home.c0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onFragmentResult(String str, Bundle bundle) throws NoWhenBranchMatchedException {
                NewHomeFragment.V(this.a, str, bundle);
            }
        });
        AppCompatTextView appCompatTextView = viewNewHomeContentBindingInflate.allHistory;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "allHistory");
        ViewExtKt.clickNoRepeat$default(appCompatTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.f
            public final Object invoke(Object obj) {
                return NewHomeFragment.W(this.a, (View) obj);
            }
        }, 1, null);
        viewNewHomeContentBindingInflate.toolsPager.setAdapter(new ToolPagesAdapter(new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.g
            public final Object invoke(Object obj) {
                return NewHomeFragment.X(this.a, (HomeTool) obj);
            }
        }));
        ViewPager2 viewPager2 = viewNewHomeContentBindingInflate.toolsPager;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "toolsPager");
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = J(184 * RangesKt.coerceAtLeast(getResources().getConfiguration().fontScale, 1.0f));
        viewPager2.setLayoutParams(layoutParams);
        viewNewHomeContentBindingInflate.toolsPager.registerOnPageChangeCallback(this.pageCallback);
        viewNewHomeContentBindingInflate.toolsPager.setCurrentItem(savedInstanceState != null ? savedInstanceState.getInt("toolPage", 0) : 0, false);
        s0(viewNewHomeContentBindingInflate.toolsPager.getCurrentItem());
        viewNewHomeContentBindingInflate.tutor.getRoot().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.main.home.p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                NewHomeFragment.Y(this.a, viewNewHomeContentBindingInflate, view, i2, i3, i4, i5, i6, i7, i8, i9);
            }
        });
        N().getRecent().observe(getViewLifecycleOwner(), new NewHomeFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.main.home.v
            public final Object invoke(Object obj) {
                return NewHomeFragment.Z(this.a, (NewHomeViewModel.RecentState) obj);
            }
        }));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass18(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void l0(NewHomeViewModel.RecentState state) throws NoWhenBranchMatchedException {
        int i;
        int i2;
        ViewNewHomeContentBinding viewNewHomeContentBinding = this.contentBinding;
        if (viewNewHomeContentBinding == null) {
            return;
        }
        AppCompatTextView appCompatTextView = viewNewHomeContentBinding.allHistory;
        int i3 = WhenMappings.$EnumSwitchMapping$1[N().getFilter().ordinal()];
        if (i3 == 1) {
            i = R.string.new_home_all;
        } else if (i3 == 2) {
            i = R.string.new_home_study_sets;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.string.new_home_exam_prep;
        }
        appCompatTextView.setText(i);
        boolean z = state instanceof NewHomeViewModel.RecentState.Ready;
        NewHomeViewModel.RecentState.Ready ready = z ? (NewHomeViewModel.RecentState.Ready) state : null;
        List<RecentLearning> records = ready != null ? ready.getRecords() : null;
        if (records == null) {
            records = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : records) {
            RecentLearning recentLearning = (RecentLearning) obj;
            if (recentLearning.getAvailableInCurrentRelease() && N().getFilter().includes(recentLearning)) {
                arrayList.add(obj);
            }
        }
        AppCompatTextView appCompatTextView2 = viewNewHomeContentBinding.recentStatus;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "recentStatus");
        appCompatTextView2.setVisibility(arrayList.isEmpty() ? 0 : 8);
        AppCompatImageView appCompatImageView = viewNewHomeContentBinding.emptyIcon;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "emptyIcon");
        appCompatImageView.setVisibility(z && arrayList.isEmpty() ? 0 : 8);
        AppCompatTextView appCompatTextView3 = viewNewHomeContentBinding.recentStatus;
        if (Intrinsics.areEqual(state, NewHomeViewModel.RecentState.Loading.INSTANCE)) {
            i2 = R.string.new_home_loading;
        } else if (Intrinsics.areEqual(state, NewHomeViewModel.RecentState.Error.INSTANCE)) {
            i2 = R.string.new_home_error;
        } else {
            if (!z) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = R.string.new_home_empty;
        }
        appCompatTextView3.setText(i2);
        viewNewHomeContentBinding.recentStatus.setOnClickListener(state instanceof NewHomeViewModel.RecentState.Error ? new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.main.home.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewHomeFragment.m0(this.a, view);
            }
        } : null);
        this.recentAdapter.submit(arrayList);
    }

    public final void o0(DenyReason reason) {
        HomeEntryContinuation homeEntryContinuation = this.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.cancel();
        }
        if (reason == DenyReason.SESSION_INVALID || reason == DenyReason.ENTITLEMENT_UNAVAILABLE) {
            ToastUtils.showShort(R.string.please_try_again_later);
        }
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmVbFragment
    public void onDestroyView() {
        RecyclerView recyclerView;
        ViewPager2 viewPager2;
        ViewPager2 viewPager3;
        RecyclerView recyclerView2;
        ViewTreeObserver viewTreeObserver;
        FragmentNewHomeBinding fragmentNewHomeBindingM = M();
        if (fragmentNewHomeBindingM != null && (recyclerView2 = fragmentNewHomeBindingM.learningList) != null && (viewTreeObserver = recyclerView2.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.recentLayoutListener);
        }
        HomeEntryContinuation homeEntryContinuation = this.entryContinuation;
        if (homeEntryContinuation != null) {
            homeEntryContinuation.cancel();
        }
        this.entryContinuation = null;
        ViewNewHomeContentBinding viewNewHomeContentBinding = this.contentBinding;
        if (viewNewHomeContentBinding != null && (viewPager3 = viewNewHomeContentBinding.toolsPager) != null) {
            viewPager3.unregisterOnPageChangeCallback(this.pageCallback);
        }
        ViewNewHomeContentBinding viewNewHomeContentBinding2 = this.contentBinding;
        if (viewNewHomeContentBinding2 != null && (viewPager2 = viewNewHomeContentBinding2.toolsPager) != null) {
            viewPager2.setAdapter((RecyclerView.Adapter) null);
        }
        FragmentNewHomeBinding fragmentNewHomeBindingM2 = M();
        if (fragmentNewHomeBindingM2 != null && (recyclerView = fragmentNewHomeBindingM2.learningList) != null) {
            recyclerView.setAdapter((RecyclerView.Adapter) null);
        }
        this.contentBinding = null;
        super.onDestroyView();
    }

    public void onHiddenChanged(boolean hidden) {
        FragmentNewHomeBinding fragmentNewHomeBindingM;
        RecyclerView recyclerView;
        HomeEntryContinuation homeEntryContinuation;
        super.onHiddenChanged(hidden);
        if (hidden && (homeEntryContinuation = this.entryContinuation) != null) {
            homeEntryContinuation.cancel();
        }
        this.failedPlanExposure.setPageVisible(!hidden && isResumed());
        if (hidden || (fragmentNewHomeBindingM = M()) == null || (recyclerView = fragmentNewHomeBindingM.learningList) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.home.i
            @Override // java.lang.Runnable
            public final void run() {
                NewHomeFragment.e0(this.a);
            }
        });
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseVbFragment
    public void onPause() {
        this.failedPlanExposure.setPageVisible(false);
        super.onPause();
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    public void onResume() {
        RecyclerView recyclerView;
        super.onResume();
        this.failedPlanExposure.setPageVisible(!isHidden());
        FragmentNewHomeBinding fragmentNewHomeBindingM = M();
        if (fragmentNewHomeBindingM != null && (recyclerView = fragmentNewHomeBindingM.learningList) != null) {
            recyclerView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.main.home.h
                @Override // java.lang.Runnable
                public final void run() {
                    NewHomeFragment.f0(this.a);
                }
            });
        }
        FirebaseLogger.INSTANCE.logEvent("NewHome_Show");
        NewHomeViewModel.refresh$default(N(), false, false, 3, null);
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        HomeEntryContinuation.Pending pending;
        Intrinsics.checkNotNullParameter(outState, "outState");
        ViewNewHomeContentBinding viewNewHomeContentBinding = this.contentBinding;
        if (viewNewHomeContentBinding != null) {
            outState.putInt("toolPage", viewNewHomeContentBinding.toolsPager.getCurrentItem());
        }
        HomeEntryContinuation homeEntryContinuation = this.entryContinuation;
        if (homeEntryContinuation != null && (pending = homeEntryContinuation.getCom.mathsolvenow.panda.ui.detail.v9.V9EventType.Command.PENDING java.lang.String()) != null) {
            outState.putString("homePendingEntry", pending.getEntry().name());
            outState.putString("homePendingSourceUid", pending.getSourceUid());
            outState.putString("homePendingGrantedUid", pending.getGrantedUid());
        }
        super.onSaveInstanceState(outState);
    }

    public final void p0() {
        if (getParentFragmentManager().isStateSaved() || getParentFragmentManager().findFragmentByTag("recentFilter") != null) {
            return;
        }
        new RecentFilterSheet().show(getParentFragmentManager(), "recentFilter");
    }

    public final void s0(int page) {
        ViewNewHomeContentBinding viewNewHomeContentBinding = this.contentBinding;
        if (viewNewHomeContentBinding == null) {
            return;
        }
        RecyclerView.Adapter adapter = viewNewHomeContentBinding.toolsPager.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 1;
        int i = 0;
        for (Object obj : CollectionsKt.listOf(new ShapeTextView[]{viewNewHomeContentBinding.firstDot, viewNewHomeContentBinding.secondDot})) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ShapeTextView shapeTextView = (ShapeTextView) obj;
            Intrinsics.checkNotNull(shapeTextView);
            shapeTextView.setVisibility(itemCount > 1 && i < itemCount ? 0 : 8);
            ViewGroup.LayoutParams layoutParams = shapeTextView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = J(i == page ? 10.0f : 4.0f);
            shapeTextView.setLayoutParams(layoutParams);
            shapeTextView.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(requireContext(), i == page ? R.color.new_home_text : R.color.new_home_dot_inactive)).intoBackground();
            i = i2;
        }
        viewNewHomeContentBinding.toolsPager.setContentDescription(getString(R.string.new_home_tool_page, new Object[]{Integer.valueOf(page + 1), Integer.valueOf(itemCount)}));
    }

    @Override // com.mathsolvenow.libbase.fragment.BaseVmFragment
    @NotNull
    public NewHomeViewModel createViewModel() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return (NewHomeViewModel) new ViewModelProvider(fragmentActivityRequireActivity).get(NewHomeViewModel.class);
    }
}
