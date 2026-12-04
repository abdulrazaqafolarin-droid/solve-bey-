package com.mathsolvenow.panda.ui.welcome.onboarding;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.VideoView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.LanguageUtils;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.hjq.shape.layout.ShapeFrameLayout;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.hjq.shape.view.ShapeView;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseVbActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.databinding.ActivityNewOnboardingBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingMetricBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingOptionBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingReviewBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingRoleBinding;
import com.mathsolvenow.panda.databinding.ItemOnboardingStatBinding;
import com.mathsolvenow.panda.databinding.ViewOnboardingLogoRowBinding;
import com.mathsolvenow.panda.databinding.ViewOnboardingMediaBinding;
import com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding;
import com.mathsolvenow.panda.databinding.ViewOnboardingValueBinding;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewOnboardingActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\nJ#\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JG\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00172\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00172\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\nJ\u0017\u0010\"\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0005J\u0017\u0010&\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\nJ\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\nJ\u001f\u0010+\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J-\u00102\u001a\u00020\b2\u0006\u0010)\u001a\u00020(2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00106\u001a\u00020\u00122\u0006\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b9\u00107J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\u0005J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;H\u0014¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u000200H\u0014¢\u0006\u0004\b?\u0010@J\u0019\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010\u0005J\u000f\u0010F\u001a\u00020\bH\u0014¢\u0006\u0004\bF\u0010\u0005J\u000f\u0010G\u001a\u00020\bH\u0014¢\u0006\u0004\bG\u0010\u0005J\u000f\u0010H\u001a\u00020\bH\u0014¢\u0006\u0004\bH\u0010\u0005R\u0018\u0010K\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR \u0010O\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001e0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR \u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020P0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010NR\u0016\u0010U\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u0016\u0010_\u001a\u00020\\8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010f\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010i\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006n"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseVbActivity;", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityNewOnboardingBinding;", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;", "state", "", "w0", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;)V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;", "step", "X", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;)V", "L", "E0", "R", "", CampaignEx.JSON_KEY_TITLE, "subtitle", "g0", "(ILjava/lang/Integer;)V", "", "key", "label", "emoji", "detail", "Lkotlin/Function0;", "onClick", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingOptionBinding;", "q0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/mathsolvenow/panda/databinding/ItemOnboardingOptionBinding;", "v0", "y0", "z0", "B0", "u0", "N", "U", "Lcom/mathsolvenow/panda/databinding/ViewOnboardingSocialBinding;", "social", "count", "M", "(Lcom/mathsolvenow/panda/databinding/ViewOnboardingSocialBinding;I)V", "", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews$Review;", "reviews", "", "examPrep", "p0", "(Lcom/mathsolvenow/panda/databinding/ViewOnboardingSocialBinding;Ljava/util/List;Z)V", "V", "resource", "W", "(I)I", "value", "d0", "D0", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "createObserver", "onResume", "onPause", "onDestroy", "a", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingStep;", "renderedStep", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "optionRows", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingRoleBinding;", "c", "roleCards", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "searchEditing", "Lkotlinx/coroutines/Job;", "e", "Lkotlinx/coroutines/Job;", "carouselJob", "f", "navigating", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation;", "g", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingWelcomeAnimation;", "welcomeAnimation", "Landroidx/core/graphics/Insets;", "h", "Landroidx/core/graphics/Insets;", "systemInsets", "i", "I", "keyboardBottom", "e0", "()Lcom/mathsolvenow/panda/databinding/ActivityNewOnboardingBinding;", "binding", "f0", "()Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel;", "model", "ReviewAdapter", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNewOnboardingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewOnboardingActivity.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,570:1\n58#2,23:571\n93#2,3:594\n256#3,2:597\n256#3,2:599\n256#3,2:601\n256#3,2:603\n256#3,2:605\n256#3,2:607\n254#3,4:609\n256#3,2:613\n254#3:615\n254#3:616\n256#3,2:630\n256#3,2:632\n256#3,2:634\n256#3,2:640\n256#3,2:644\n256#3,2:646\n256#3,2:649\n256#3,2:652\n256#3,2:654\n256#3,2:656\n256#3,2:660\n65#3,4:663\n37#3:667\n53#3:668\n72#3:669\n65#3,2:670\n81#3:672\n68#3:673\n37#3:674\n53#3:675\n72#3:676\n254#3:679\n256#3,2:680\n1#4:617\n1869#5:618\n1869#5,2:619\n1870#5:621\n1869#5,2:622\n1869#5,2:624\n1869#5,2:626\n1869#5,2:628\n1869#5,2:642\n1869#5:648\n1870#5:651\n1878#5,2:658\n1880#5:662\n1869#5,2:677\n216#6,2:636\n216#6,2:638\n*S KotlinDebug\n*F\n+ 1 NewOnboardingActivity.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity\n*L\n90#1:571,23\n90#1:594,3\n136#1:597,2\n137#1:599,2\n138#1:601,2\n140#1:603,2\n142#1:605,2\n143#1:607,2\n148#1:609,4\n156#1:613,2\n189#1:615\n197#1:616\n280#1:630,2\n287#1:632,2\n288#1:634,2\n328#1:640,2\n344#1:644,2\n355#1:646,2\n359#1:649,2\n375#1:652,2\n401#1:654,2\n402#1:656,2\n426#1:660,2\n437#1:663,4\n437#1:667\n437#1:668\n437#1:669\n495#1:670,2\n504#1:672\n495#1:673\n495#1:674\n495#1:675\n495#1:676\n533#1:679\n362#1:680,2\n222#1:618\n224#1:619,2\n222#1:621\n239#1:622,2\n245#1:624,2\n252#1:626,2\n267#1:628,2\n340#1:642,2\n357#1:648\n357#1:651\n424#1:658,2\n424#1:662\n514#1:677,2\n309#1:636,2\n316#1:638,2\n*E\n"})
public final class NewOnboardingActivity extends BaseVbActivity<NewOnboardingViewModel, ActivityNewOnboardingBinding> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public OnboardingStep renderedStep;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ItemOnboardingOptionBinding> optionRows = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, ItemOnboardingRoleBinding> roleCards = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean searchEditing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Job carouselJob;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean navigating;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public OnboardingWelcomeAnimation welcomeAnimation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public Insets systemInsets;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int keyboardBottom;

    /* JADX INFO: compiled from: NewOnboardingActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter$Holder;", "", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingReviews$Review;", "reviews", "", "examPrep", "<init>", "(Ljava/util/List;Z)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/view/ViewGroup;I)Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter$Holder;", "getItemCount", "()I", "holder", "position", "", "a", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter$Holder;I)V", "i", "Ljava/util/List;", "j", "Z", "Holder", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNewOnboardingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewOnboardingActivity.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,570:1\n256#2,2:571\n*S KotlinDebug\n*F\n+ 1 NewOnboardingActivity.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter\n*L\n563#1:571,2\n*E\n"})
    public static final class ReviewAdapter extends RecyclerView.Adapter<Holder> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<OnboardingReviews.Review> reviews;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean examPrep;

        /* JADX INFO: compiled from: NewOnboardingActivity.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingActivity$ReviewAdapter$Holder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingReviewBinding;", "binding", "<init>", "(Lcom/mathsolvenow/panda/databinding/ItemOnboardingReviewBinding;)V", "c", "Lcom/mathsolvenow/panda/databinding/ItemOnboardingReviewBinding;", "getBinding", "()Lcom/mathsolvenow/panda/databinding/ItemOnboardingReviewBinding;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Holder extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final ItemOnboardingReviewBinding binding;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Holder(@NotNull ItemOnboardingReviewBinding itemOnboardingReviewBinding) {
                super(itemOnboardingReviewBinding.getRoot());
                Intrinsics.checkNotNullParameter(itemOnboardingReviewBinding, "binding");
                this.binding = itemOnboardingReviewBinding;
            }

            @NotNull
            public final ItemOnboardingReviewBinding getBinding() {
                return this.binding;
            }
        }

        public ReviewAdapter(@NotNull List<OnboardingReviews.Review> list, boolean z) {
            Intrinsics.checkNotNullParameter(list, "reviews");
            this.reviews = list;
            this.examPrep = z;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull Holder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            List<OnboardingReviews.Review> list = this.reviews;
            OnboardingReviews.Review review = list.get(position % list.size());
            holder.getBinding().avatar.setImageResource(review.getAvatar());
            holder.getBinding().author.setText(review.getAuthor());
            holder.getBinding().identity.setText(review.getIdentity());
            holder.getBinding().title.setText(review.getTitle());
            holder.getBinding().body.setText(review.getBody());
            AppCompatImageView appCompatImageView = holder.getBinding().examStars;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "examStars");
            appCompatImageView.setVisibility(this.examPrep ? 0 : 8);
            LinearLayout linearLayout = holder.getBinding().stars;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "stars");
            linearLayout.setVisibility(this.examPrep ? 8 : 0);
            holder.getBinding().reviewCard.getShapeDrawableBuilder().setSolidColor(ContextCompat.getColor(((RecyclerView.ViewHolder) holder).itemView.getContext(), this.examPrep ? 2131099817 : R.color.ob_review_card)).setStrokeSize(this.examPrep ? 0 : (int) ((RecyclerView.ViewHolder) holder).itemView.getResources().getDisplayMetrics().density).intoBackground();
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Holder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            ItemOnboardingReviewBinding itemOnboardingReviewBindingInflate = ItemOnboardingReviewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(itemOnboardingReviewBindingInflate, "inflate(...)");
            return new Holder(itemOnboardingReviewBindingInflate);
        }

        public int getItemCount() {
            return this.reviews.size() * 1000;
        }
    }

    /* JADX INFO: compiled from: NewOnboardingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            try {
                iArr[OnboardingStep.ROLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingStep.EDUCATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OnboardingStep.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OnboardingStep.SUBJECTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[OnboardingStep.GOAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[OnboardingStep.EXAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[OnboardingStep.DATE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[OnboardingStep.WELCOME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[OnboardingStep.EP_VALUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[OnboardingStep.SOCIAL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[OnboardingStep.SNAP.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[OnboardingStep.MODELS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[OnboardingStep.TUTOR.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[OnboardingStep.AIO.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[OnboardingStep.SUBJECT_VALUE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$createObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewOnboardingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<OnboardingState, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, NewOnboardingActivity.class, "render", "render(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingState;)V", 0);
        }

        public final void a(OnboardingState onboardingState) {
            Intrinsics.checkNotNullParameter(onboardingState, "p0");
            ((NewOnboardingActivity) ((CallableReference) this).receiver).w0(onboardingState);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((OnboardingState) obj);
            return Unit.INSTANCE;
        }
    }

    public NewOnboardingActivity() {
        Insets insets = Insets.NONE;
        Intrinsics.checkNotNullExpressionValue(insets, "NONE");
        this.systemInsets = insets;
    }

    public static final Unit A0(NewOnboardingActivity newOnboardingActivity, String str) {
        NewOnboardingViewModel.selectExam$default(newOnboardingActivity.f0(), str, null, false, 6, null);
        newOnboardingActivity.searchEditing = true;
        newOnboardingActivity.e0().search.setText(str);
        newOnboardingActivity.searchEditing = false;
        newOnboardingActivity.e0().search.clearFocus();
        return Unit.INSTANCE;
    }

    public static final void C0(NewOnboardingActivity newOnboardingActivity, String str, String str2, View view) {
        NewOnboardingViewModel.selectExam$default(newOnboardingActivity.f0(), str, str2, false, 4, null);
        newOnboardingActivity.searchEditing = true;
        newOnboardingActivity.e0().search.setText(str);
        newOnboardingActivity.searchEditing = false;
        newOnboardingActivity.e0().searchResults.removeAllViews();
        AppCompatTextView appCompatTextView = newOnboardingActivity.e0().searchStatus;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "searchStatus");
        appCompatTextView.setVisibility(8);
        newOnboardingActivity.e0().search.clearFocus();
    }

    public static final void O(NewOnboardingActivity newOnboardingActivity, MediaPlayer mediaPlayer) {
        mediaPlayer.setLooping(true);
        mediaPlayer.setVolume(0.0f, 0.0f);
        if (newOnboardingActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            newOnboardingActivity.e0().media.video.start();
        }
    }

    public static final boolean P(MediaPlayer mediaPlayer, int i, int i2) {
        return true;
    }

    public static final void Q(NewOnboardingActivity newOnboardingActivity) {
        newOnboardingActivity.E0();
    }

    public static final void S(NewOnboardingActivity newOnboardingActivity, int i, View view) {
        newOnboardingActivity.f0().select(String.valueOf(i));
    }

    public static final Unit T(NewOnboardingActivity newOnboardingActivity) {
        newOnboardingActivity.u0();
        return Unit.INSTANCE;
    }

    public static final Unit Y(NewOnboardingActivity newOnboardingActivity, Boolean bool) {
        newOnboardingActivity.B0();
        return Unit.INSTANCE;
    }

    public static final Unit Z(NewOnboardingActivity newOnboardingActivity, Boolean bool) {
        newOnboardingActivity.B0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit a0(NewOnboardingActivity newOnboardingActivity, NewOnboardingViewModel.Destination destination) {
        if (destination != null && !newOnboardingActivity.navigating) {
            newOnboardingActivity.navigating = true;
            if (destination.getShowPaywall()) {
                VipBuyMoreAIActivity.INSTANCE.start((Context) newOnboardingActivity, "onBoarding", destination.isUsPrice(), destination.getGradeAllowed());
            } else {
                MainActivity.Companion.start$default(MainActivity.INSTANCE, newOnboardingActivity, null, 2, null);
            }
            newOnboardingActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit b0(NewOnboardingActivity newOnboardingActivity, List list) {
        if (newOnboardingActivity.renderedStep == OnboardingStep.EXAM) {
            newOnboardingActivity.z0();
        }
        return Unit.INSTANCE;
    }

    public static final Unit c0(NewOnboardingActivity newOnboardingActivity, List list) {
        newOnboardingActivity.B0();
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void h0(NewOnboardingActivity newOnboardingActivity, int i, Integer num, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        newOnboardingActivity.g0(i, num);
    }

    public static final WindowInsetsCompat i0(NewOnboardingActivity newOnboardingActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        newOnboardingActivity.systemInsets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        newOnboardingActivity.keyboardBottom = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        newOnboardingActivity.L();
        return windowInsetsCompat;
    }

    public static final void j0(NewOnboardingActivity newOnboardingActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i3 - i == i7 - i5 && i4 - i2 == i8 - i6) {
            return;
        }
        newOnboardingActivity.E0();
    }

    public static final void k0(NewOnboardingActivity newOnboardingActivity, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i4 - i2 != i8 - i6) {
            newOnboardingActivity.E0();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void l0(NewOnboardingActivity newOnboardingActivity, View view) throws NoWhenBranchMatchedException {
        newOnboardingActivity.f0().back();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void m0(NewOnboardingActivity newOnboardingActivity, View view) throws NoWhenBranchMatchedException {
        newOnboardingActivity.f0().next();
    }

    public static final void n0(NewOnboardingActivity newOnboardingActivity, View view) {
        NewOnboardingViewModel newOnboardingViewModelF0 = newOnboardingActivity.f0();
        Editable text = newOnboardingActivity.e0().search.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        newOnboardingViewModelF0.search(string);
    }

    public static final void o0(NewOnboardingActivity newOnboardingActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "result");
        String string = bundle.getString(OnboardingCalendarSheet.DATE_KEY);
        if (string != null) {
            newOnboardingActivity.f0().selectCalendarDate(string);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ItemOnboardingOptionBinding r0(NewOnboardingActivity newOnboardingActivity, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "";
        }
        return newOnboardingActivity.q0(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : function0);
    }

    public static final void s0(Function0 function0, final NewOnboardingActivity newOnboardingActivity, final String str, View view) {
        if (function0 == null) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.n
                public final Object invoke() {
                    return NewOnboardingActivity.t0(this.a, str);
                }
            };
        }
        function0.invoke();
    }

    public static final Unit t0(NewOnboardingActivity newOnboardingActivity, String str) {
        newOnboardingActivity.f0().select(str);
        return Unit.INSTANCE;
    }

    public static final void x0(NewOnboardingActivity newOnboardingActivity, float f) {
        ShapeFrameLayout shapeFrameLayout = newOnboardingActivity.e0().progress;
        ViewGroup.LayoutParams layoutParams = newOnboardingActivity.e0().progress.getLayoutParams();
        layoutParams.width = (int) (newOnboardingActivity.e0().progressTrack.getWidth() * f);
        shapeFrameLayout.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0() {
        Editable text;
        if (this.renderedStep != OnboardingStep.EXAM) {
            return;
        }
        e0().searchResults.removeAllViews();
        List<Pair> listEmptyList = (List) f0().getSearchResults().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        Object value = f0().getSearching().getValue();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(value, bool);
        boolean zAreEqual2 = Intrinsics.areEqual(f0().getSearchFailed().getValue(), bool);
        AppCompatTextView appCompatTextView = e0().searchStatus;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "searchStatus");
        boolean z = true;
        if (!zAreEqual && !zAreEqual2 && ((text = e0().search.getText()) == null || !(!StringsKt.isBlank(text)) || !listEmptyList.isEmpty())) {
            z = false;
        }
        appCompatTextView.setVisibility(z ? 0 : 8);
        e0().searchStatus.setText(zAreEqual ? R.string.new_home_loading : zAreEqual2 ? R.string.new_home_error : R.string.ob_onboarding_exam_no_results);
        for (Pair pair : listEmptyList) {
            final String str = (String) pair.component1();
            final String str2 = (String) pair.component2();
            ItemOnboardingOptionBinding itemOnboardingOptionBindingInflate = ItemOnboardingOptionBinding.inflate(getLayoutInflater(), e0().searchResults, false);
            Intrinsics.checkNotNullExpressionValue(itemOnboardingOptionBindingInflate, "inflate(...)");
            AppCompatTextView appCompatTextView2 = itemOnboardingOptionBindingInflate.emoji;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "emoji");
            appCompatTextView2.setVisibility(8);
            itemOnboardingOptionBindingInflate.label.setText(str2);
            itemOnboardingOptionBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NewOnboardingActivity.C0(this.a, str2, str, view);
                }
            });
            e0().searchResults.addView(itemOnboardingOptionBindingInflate.getRoot());
        }
    }

    public final void D0() {
        if (this.renderedStep == OnboardingStep.WELCOME) {
            OnboardingWelcomeAnimation onboardingWelcomeAnimation = this.welcomeAnimation;
            if (onboardingWelcomeAnimation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("welcomeAnimation");
                onboardingWelcomeAnimation = null;
            }
            onboardingWelcomeAnimation.resume();
        }
        FrameLayout root = e0().media.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            LottieAnimationView lottieAnimationView = e0().media.animation;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "animation");
            if (lottieAnimationView.getVisibility() == 0) {
                e0().media.animation.resumeAnimation();
            } else {
                e0().media.video.start();
            }
        }
    }

    public final void E0() {
        FrameLayout root = e0().media.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (root.getVisibility() == 0) {
            ViewOnboardingMediaBinding viewOnboardingMediaBinding = e0().media;
            Intrinsics.checkNotNullExpressionValue(viewOnboardingMediaBinding, "media");
            int iD0 = d0(110) + this.systemInsets.bottom;
            if (viewOnboardingMediaBinding.captions.getPaddingBottom() != iD0) {
                viewOnboardingMediaBinding.captions.setPadding(d0(24), d0(24), d0(24), iD0);
            }
            OnboardingStep onboardingStep = this.renderedStep;
            int iCoerceAtLeast = (onboardingStep == OnboardingStep.AIO || onboardingStep == OnboardingStep.SUBJECT_VALUE) ? -1 : RangesKt.coerceAtLeast(viewOnboardingMediaBinding.getRoot().getHeight() - viewOnboardingMediaBinding.captions.getHeight(), 0);
            if (viewOnboardingMediaBinding.viewport.getLayoutParams().height != iCoerceAtLeast) {
                FrameLayout frameLayout = viewOnboardingMediaBinding.viewport;
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                layoutParams.height = iCoerceAtLeast;
                frameLayout.setLayoutParams(layoutParams);
            }
            int i = this.renderedStep == OnboardingStep.SNAP ? 81 : 17;
            ViewGroup.LayoutParams layoutParams2 = viewOnboardingMediaBinding.video.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            if (layoutParams3.gravity != i) {
                VideoView videoView = viewOnboardingMediaBinding.video;
                layoutParams3.gravity = i;
                videoView.setLayoutParams(layoutParams3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    public final void L() {
        int i;
        if (this.renderedStep != OnboardingStep.EP_VALUE) {
            FrameLayout root = e0().media.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            if (root.getVisibility() == 0) {
                i = 0;
            } else {
                i = this.systemInsets.top;
            }
        } else {
            i = 0;
        }
        int i2 = this.renderedStep == OnboardingStep.EXAM ? this.keyboardBottom : 0;
        LinearLayout linearLayout = e0().safeContent;
        Insets insets = this.systemInsets;
        linearLayout.setPadding(insets.left, i, insets.right, Math.max(insets.bottom, i2));
        E0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(final ViewOnboardingSocialBinding social, final int count) {
        int i = 0;
        while (i < count) {
            View shapeView = new ShapeView(this);
            int i2 = 6;
            int iD0 = d0((i == 0 || i == count + (-1)) ? 4 : 6);
            if (i == 0 || i == count - 1) {
                i2 = 4;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iD0, d0(i2));
            layoutParams.setMarginStart(d0(4));
            layoutParams.setMarginEnd(d0(4));
            shapeView.setLayoutParams(layoutParams);
            shapeView.getShapeDrawableBuilder().setRadius(d0(3)).setSolidColor(W(R.color.ob_dot_inactive)).intoBackground();
            social.dots.addView(shapeView);
            i++;
        }
        social.reviews.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$bindReviewDots$2
            public void onPageSelected(int position) {
                int i3 = 0;
                while (i3 < count) {
                    ShapeView childAt = social.dots.getChildAt(i3);
                    Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.hjq.shape.view.ShapeView");
                    childAt.getShapeDrawableBuilder().setSolidColor(this.W(i3 == position % count ? R.color.ob_brand : R.color.ob_dot_inactive)).intoBackground();
                    i3++;
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(OnboardingState state) {
        Triple triple;
        ScrollView scrollView = e0().stepScroll;
        Intrinsics.checkNotNullExpressionValue(scrollView, "stepScroll");
        scrollView.setVisibility(8);
        FrameLayout root = e0().media.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(0);
        Integer role = state.getRole();
        boolean z = role != null && role.intValue() == 1;
        OnboardingStep step = state.getStep();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        switch (iArr[step.ordinal()]) {
            case 11:
                triple = new Triple(Integer.valueOf(R.string.ob_scan_subject_title), Integer.valueOf(R.string.ob_scan_subject_subtitle), "onboarding_snap");
                break;
            case 12:
                triple = new Triple(Integer.valueOf(R.string.ob_accuracy_title), Integer.valueOf(R.string.ob_accuracy_description), "");
                break;
            case 13:
                triple = new Triple(Integer.valueOf(R.string.ob_onboarding_title), Integer.valueOf(R.string.ob_onboarding_subtitle), "aitutor_ob");
                break;
            case 14:
                triple = new Triple(Integer.valueOf(z ? R.string.ob_study_tool_title_parent : R.string.ob_aio_title), Integer.valueOf(z ? R.string.ob_study_tool_subtitle_parent : R.string.ob_aio_subtitle), "onboarding_aio");
                break;
            case 15:
                String strCategory = state.category();
                if (!Intrinsics.areEqual(strCategory, "business")) {
                    triple = !Intrinsics.areEqual(strCategory, "medicine") ? new Triple(Integer.valueOf(R.string.ob_general_value_title), Integer.valueOf(R.string.ob_general_value_subtitle), "visual_answer") : new Triple(Integer.valueOf(R.string.ob_medicine_value_title), Integer.valueOf(R.string.ob_medicine_value_subtitle), "subject_medicine");
                } else {
                    triple = new Triple(Integer.valueOf(R.string.ob_business_value_title), Integer.valueOf(R.string.ob_business_value_subtitle), "subject_business_v2");
                }
                break;
            default:
                triple = new Triple(Integer.valueOf(R.string.ob_writing_onboarding_title), Integer.valueOf(R.string.ob_writing_onboarding_subtitle), "onboarding_aio_writing");
                break;
        }
        e0().media.title.setText(((Number) triple.getFirst()).intValue());
        e0().media.subtitle.setText(((Number) triple.getSecond()).intValue());
        AppCompatTextView appCompatTextView = e0().media.title;
        OnboardingStep step2 = state.getStep();
        OnboardingStep onboardingStep = OnboardingStep.MODELS;
        appCompatTextView.setTypeface(ResourcesCompat.getFont(this, step2 == onboardingStep ? R.font.inter_bold : R.font.poppins_semibold));
        e0().media.subtitle.setTextSize(state.getStep() == onboardingStep ? 14.0f : 16.0f);
        FrameLayout frameLayout = e0().media.viewport;
        int i = iArr[state.getStep().ordinal()];
        frameLayout.setBackgroundResource(i != 11 ? i != 14 ? 2131099818 : R.color.ob_aio_video_bg : R.color.ob_snap_video_bg);
        e0().media.captions.setBackgroundResource(state.getStep() != onboardingStep ? 2131099817 : 2131099818);
        boolean z2 = (getResources().getConfiguration().uiMode & 48) == 32;
        LottieAnimationView lottieAnimationView = e0().media.animation;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "animation");
        lottieAnimationView.setVisibility(state.getStep() == onboardingStep ? 0 : 8);
        VideoView videoView = e0().media.video;
        Intrinsics.checkNotNullExpressionValue(videoView, MimeTypes.BASE_TYPE_VIDEO);
        videoView.setVisibility(state.getStep() != onboardingStep ? 0 : 8);
        if (state.getStep() == onboardingStep) {
            e0().media.animation.setAnimation("onboarding/multi_model_verification_" + (z2 ? "black" : "light") + ".json");
        } else {
            e0().media.video.setVideoURI(Uri.parse("android.resource://" + getPackageName() + "/" + getResources().getIdentifier("ob_" + triple.getThird() + "_" + (z2 ? "dark" : "light"), "raw", getPackageName())));
            e0().media.video.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.j
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    NewOnboardingActivity.O(this.a, mediaPlayer);
                }
            });
            e0().media.video.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.k
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                    return NewOnboardingActivity.P(mediaPlayer, i2, i3);
                }
            });
        }
        if (state.getStep() == OnboardingStep.SUBJECT_VALUE) {
            e0().continueButton.setText(R.string.ob_business_value_cta);
        }
        e0().media.getRoot().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.m
            @Override // java.lang.Runnable
            public final void run() {
                NewOnboardingActivity.Q(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(OnboardingState state) {
        switch (WhenMappings.$EnumSwitchMapping$0[state.getStep().ordinal()]) {
            case 1:
                g0(R.string.ob_onboarding_role_title, Integer.valueOf(R.string.ob_onboarding_role_subtitle));
                for (List<Pair> list : CollectionsKt.chunked(CollectionsKt.listOf(new Pair[]{TuplesKt.to(0, TuplesKt.to(Integer.valueOf(R.string.ob_onboarding_role_student), Integer.valueOf(R.drawable.ob_onboarding_role_full_time_student))), TuplesKt.to(3, TuplesKt.to(Integer.valueOf(R.string.ob_onboarding_role_other), Integer.valueOf(R.drawable.ob_onboarding_role_part_time_learner))), TuplesKt.to(2, TuplesKt.to(Integer.valueOf(R.string.ob_onboarding_role_teacher), Integer.valueOf(R.drawable.ob_onboarding_role_educator))), TuplesKt.to(1, TuplesKt.to(Integer.valueOf(R.string.ob_onboarding_role_parent), Integer.valueOf(R.drawable.ob_onboarding_role_parent)))}), 2)) {
                    LinearLayout linearLayout = new LinearLayout(this);
                    linearLayout.setOrientation(0);
                    for (Pair pair : list) {
                        final int iIntValue = ((Number) pair.component1()).intValue();
                        Pair pair2 = (Pair) pair.component2();
                        ItemOnboardingRoleBinding itemOnboardingRoleBindingInflate = ItemOnboardingRoleBinding.inflate(getLayoutInflater(), linearLayout, false);
                        Intrinsics.checkNotNullExpressionValue(itemOnboardingRoleBindingInflate, "inflate(...)");
                        itemOnboardingRoleBindingInflate.image.setImageResource(((Number) pair2.getSecond()).intValue());
                        itemOnboardingRoleBindingInflate.label.setText(((Number) pair2.getFirst()).intValue());
                        itemOnboardingRoleBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.f
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                NewOnboardingActivity.S(this.a, iIntValue, view);
                            }
                        });
                        this.roleCards.put(String.valueOf(iIntValue), itemOnboardingRoleBindingInflate);
                        linearLayout.addView(itemOnboardingRoleBindingInflate.getRoot());
                    }
                    e0().options.addView(linearLayout);
                }
                break;
            case 2:
                Integer role = state.getRole();
                int i = (role != null && role.intValue() == 1) ? R.string.ob_onboarding_grade_title : R.string.ob_education_title;
                Integer role2 = state.getRole();
                g0(i, Integer.valueOf((role2 != null && role2.intValue() == 1) ? R.string.ob_onboarding_grade_subtitle : R.string.ob_education_subtitle));
                Map mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("university", TuplesKt.to("🎓", Integer.valueOf(R.string.ob_education_university))), TuplesKt.to("communityCollege", TuplesKt.to("🏫", Integer.valueOf(R.string.ob_education_community))), TuplesKt.to("highSchool", TuplesKt.to("📚", Integer.valueOf(R.string.ob_education_high_school))), TuplesKt.to("middleSchool", TuplesKt.to("✏️", Integer.valueOf(R.string.ob_education_middle_school))), TuplesKt.to("elementarySchool", TuplesKt.to("🎒", Integer.valueOf(R.string.ob_onboarding_grade_elementary))), TuplesKt.to("others", TuplesKt.to("🧩", Integer.valueOf(R.string.ob_education_others)))});
                for (String str : state.educationOptions()) {
                    Pair pair3 = (Pair) MapsKt.getValue(mapMapOf, str);
                    String string = getString(((Number) pair3.getSecond()).intValue());
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    r0(this, str, string, (String) pair3.getFirst(), null, null, 24, null);
                }
                break;
            case 3:
                g0(R.string.ob_source_title, Integer.valueOf(R.string.ob_source_subtitle));
                for (Pair pair4 : CollectionsKt.listOf(new Pair[]{TuplesKt.to("news_article_blog", Integer.valueOf(R.string.ob_source_news)), TuplesKt.to("friends_family", Integer.valueOf(R.string.ob_source_friends)), TuplesKt.to("google_search", Integer.valueOf(R.string.ob_source_google)), TuplesKt.to("app_store", Integer.valueOf(R.string.ob_source_appstore)), TuplesKt.to("youtube", Integer.valueOf(R.string.ob_source_youtube)), TuplesKt.to("instagram", Integer.valueOf(R.string.ob_source_instagram)), TuplesKt.to("tiktok", Integer.valueOf(R.string.ob_source_tiktok)), TuplesKt.to("others", Integer.valueOf(R.string.ob_source_other))})) {
                    String str2 = (String) pair4.getFirst();
                    String string2 = getString(((Number) pair4.getSecond()).intValue());
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    r0(this, str2, string2, null, null, null, 28, null);
                }
                break;
            case 4:
                g0(R.string.ob_subject_title, Integer.valueOf(R.string.ob_subject_subtitle));
                for (Triple triple : CollectionsKt.listOf(new Triple[]{new Triple("math", "🔢", Integer.valueOf(R.string.ob_subject_math)), new Triple("business_economics", "📊", Integer.valueOf(R.string.ob_subject_business)), new Triple("medicine_health", "🏥", Integer.valueOf(R.string.ob_subject_medicine)), new Triple("science_engineering", "🔬", Integer.valueOf(R.string.ob_subject_science)), new Triple("social_science_humanities", "📝", Integer.valueOf(R.string.ob_subject_social)), new Triple("arts_media", "🎙️", Integer.valueOf(R.string.ob_subject_arts)), new Triple("general_studies", "📚", Integer.valueOf(R.string.ob_subject_general))})) {
                    String str3 = (String) triple.getFirst();
                    String string3 = getString(((Number) triple.getThird()).intValue());
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    r0(this, str3, string3, (String) triple.getSecond(), null, null, 24, null);
                }
                break;
            case 5:
                g0(R.string.ob_onboarding_goal_title, Integer.valueOf(R.string.ob_onboarding_goal_subtitle));
                String string4 = getString(R.string.ob_onboarding_goal_daily_title);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                r0(this, "daily_study", string4, "📚", getString(R.string.ob_onboarding_goal_daily_body), null, 16, null);
                String string5 = getString(R.string.ob_onboarding_goal_exam_title);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                r0(this, "exam_prep", string5, "🎯", getString(R.string.ob_onboarding_goal_exam_body), null, 16, null);
                break;
            case 6:
                g0(R.string.ob_onboarding_exam_title, Integer.valueOf(R.string.ob_onboarding_exam_subtitle));
                this.searchEditing = true;
                e0().search.setText(state.getExamName());
                this.searchEditing = false;
                z0();
                break;
            case 7:
                g0(R.string.ob_onboarding_exam_date_title, Integer.valueOf(R.string.ob_onboarding_exam_date_subtitle));
                for (Pair pair5 : CollectionsKt.listOf(new Pair[]{TuplesKt.to(1, Integer.valueOf(R.string.ob_onboarding_exam_date_tomorrow)), TuplesKt.to(2, Integer.valueOf(R.string.ob_onboarding_exam_date_in_2_days)), TuplesKt.to(3, Integer.valueOf(R.string.ob_onboarding_exam_date_in_3_days)), TuplesKt.to(7, Integer.valueOf(R.string.ob_onboarding_exam_date_in_7_days))})) {
                    int iIntValue2 = ((Number) pair5.component1()).intValue();
                    int iIntValue3 = ((Number) pair5.component2()).intValue();
                    String string6 = LocalDate.now().plusDays(iIntValue2).toString();
                    Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                    String string7 = getString(iIntValue3);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    r0(this, string6, string7, null, null, null, 28, null);
                }
                String string8 = getString(R.string.ob_onboarding_exam_date_pick);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                r0(this, "customDate", string8, null, null, new Function0() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.g
                    public final Object invoke() {
                        return NewOnboardingActivity.T(this.a);
                    }
                }, 12, null);
                break;
            case 8:
                break;
            case 9:
                V();
                break;
            case 10:
                U(state);
                break;
            default:
                N(state);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(OnboardingState state) {
        Integer role = state.getRole();
        h0(this, (role == null || role.intValue() != 1 || Intrinsics.areEqual(state.getGoal(), "exam_prep")) ? R.string.ob_social_title : R.string.ob_social_proof_title_parent, null, 2, null);
        e0().continueButton.setText(R.string.ob_social_continue);
        final ViewOnboardingSocialBinding viewOnboardingSocialBindingInflate = ViewOnboardingSocialBinding.inflate(getLayoutInflater(), e0().options, false);
        Intrinsics.checkNotNullExpressionValue(viewOnboardingSocialBindingInflate, "inflate(...)");
        List listMutableListOf = CollectionsKt.mutableListOf(new Pair[]{TuplesKt.to("30,000+", Integer.valueOf(R.string.ob_social_proof_ratings_caption))});
        if (Intrinsics.areEqual(state.getGoal(), "exam_prep")) {
            listMutableListOf.add(TuplesKt.to("290,000+", Integer.valueOf(R.string.ob_social_proof_exam_plans_caption)));
        }
        listMutableListOf.add(TuplesKt.to("200,000,000+", Integer.valueOf(R.string.ob_social_proof_questions_caption)));
        int i = 0;
        for (Object obj : listMutableListOf) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            String str = (String) pair.component1();
            int iIntValue = ((Number) pair.component2()).intValue();
            ItemOnboardingStatBinding itemOnboardingStatBindingInflate = ItemOnboardingStatBinding.inflate(getLayoutInflater(), viewOnboardingSocialBindingInflate.stats, false);
            Intrinsics.checkNotNullExpressionValue(itemOnboardingStatBindingInflate, "inflate(...)");
            itemOnboardingStatBindingInflate.number.setText(str);
            itemOnboardingStatBindingInflate.caption.setText(iIntValue);
            AppCompatImageView appCompatImageView = itemOnboardingStatBindingInflate.stars;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "stars");
            appCompatImageView.setVisibility(i == 0 ? 0 : 8);
            if (i == 0) {
                itemOnboardingStatBindingInflate.leftLaurel.setImageResource(R.drawable.ob_social_proof_laurel_top);
                itemOnboardingStatBindingInflate.rightLaurel.setImageResource(R.drawable.ob_social_proof_laurel_top);
            }
            viewOnboardingSocialBindingInflate.stats.addView(itemOnboardingStatBindingInflate.getRoot());
            i = i2;
        }
        final List<OnboardingReviews.Review> listForState = OnboardingReviews.INSTANCE.forState(this, state);
        final boolean zAreEqual = Intrinsics.areEqual(state.getGoal(), "exam_prep");
        ReviewAdapter reviewAdapter = new ReviewAdapter(listForState, zAreEqual);
        viewOnboardingSocialBindingInflate.reviews.setAdapter(reviewAdapter);
        viewOnboardingSocialBindingInflate.reviews.setOffscreenPageLimit(1);
        M(viewOnboardingSocialBindingInflate, listForState.size());
        ViewPager2 viewPager2 = viewOnboardingSocialBindingInflate.reviews;
        Intrinsics.checkNotNullExpressionValue(viewPager2, "reviews");
        if (!viewPager2.isLaidOut() || viewPager2.isLayoutRequested()) {
            viewPager2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$buildSocial$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(@NotNull View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    this.a.p0(viewOnboardingSocialBindingInflate, listForState, zAreEqual);
                }
            });
        } else {
            p0(viewOnboardingSocialBindingInflate, listForState, zAreEqual);
        }
        e0().options.addView(viewOnboardingSocialBindingInflate.getRoot());
        this.carouselJob = BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new NewOnboardingActivity$buildSocial$3(this, viewOnboardingSocialBindingInflate, reviewAdapter, listForState, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V() {
        g0(R.string.ob_onboarding_value_intro_title, Integer.valueOf(R.string.ob_onboarding_value_intro_subtitle));
        ViewOnboardingValueBinding viewOnboardingValueBindingInflate = ViewOnboardingValueBinding.inflate(getLayoutInflater(), e0().options, false);
        Intrinsics.checkNotNullExpressionValue(viewOnboardingValueBindingInflate, "inflate(...)");
        for (Triple triple : CollectionsKt.listOf(new Triple[]{new Triple(Integer.valueOf(R.drawable.ob_onboarding_value_expert_icon), Integer.valueOf(R.string.ob_onboarding_value_intro_plan_title), Integer.valueOf(R.string.ob_onboarding_value_intro_plan_body)), new Triple(Integer.valueOf(R.drawable.ob_onboarding_value_mock_icon), Integer.valueOf(R.string.ob_onboarding_value_intro_practice_title), Integer.valueOf(R.string.ob_onboarding_value_intro_practice_body)), new Triple(Integer.valueOf(R.drawable.ob_onboarding_value_analysis_icon), Integer.valueOf(R.string.ob_onboarding_value_intro_review_title), Integer.valueOf(R.string.ob_onboarding_value_intro_review_body))})) {
            int iIntValue = ((Number) triple.component1()).intValue();
            int iIntValue2 = ((Number) triple.component2()).intValue();
            int iIntValue3 = ((Number) triple.component3()).intValue();
            ItemOnboardingMetricBinding itemOnboardingMetricBindingInflate = ItemOnboardingMetricBinding.inflate(getLayoutInflater(), viewOnboardingValueBindingInflate.metrics, false);
            Intrinsics.checkNotNullExpressionValue(itemOnboardingMetricBindingInflate, "inflate(...)");
            itemOnboardingMetricBindingInflate.icon.setImageResource(iIntValue);
            itemOnboardingMetricBindingInflate.title.setText(iIntValue2);
            itemOnboardingMetricBindingInflate.subtitle.setText(iIntValue3);
            viewOnboardingValueBindingInflate.metrics.addView(itemOnboardingMetricBindingInflate.getRoot());
        }
        e0().options.addView(viewOnboardingValueBindingInflate.getRoot());
        e0().stepContent.removeView(e0().stepTitle);
        e0().stepContent.removeView(e0().stepSubtitle);
        e0().stepContent.addView(e0().stepTitle);
        e0().stepContent.addView(e0().stepSubtitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int W(int resource) {
        return ContextCompat.getColor(this, resource);
    }

    public final void X(OnboardingStep step) {
        int i;
        int i2;
        OnboardingStep onboardingStep = OnboardingStep.SOCIAL;
        boolean z = step == onboardingStep || step == OnboardingStep.EP_VALUE;
        int i3 = 20;
        e0().stepContent.setPadding(z ? 0 : d0(20), 0, z ? 0 : d0(20), step == onboardingStep ? 0 : d0(20));
        LinearLayout linearLayout = e0().options;
        ViewGroup.LayoutParams layoutParams = e0().options.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = step == onboardingStep ? 0 : -2;
        layoutParams2.weight = step == onboardingStep ? 1.0f : 0.0f;
        OnboardingStep onboardingStep2 = OnboardingStep.EP_VALUE;
        if (step == onboardingStep2) {
            i = 0;
        } else {
            i = step == onboardingStep ? 16 : 20;
        }
        layoutParams2.topMargin = d0(i);
        linearLayout.setLayoutParams(layoutParams2);
        AppCompatTextView appCompatTextView = e0().stepTitle;
        ViewGroup.LayoutParams layoutParams3 = e0().stepTitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        if (step == onboardingStep2) {
            i3 = 24;
        } else if (!z) {
            i3 = 0;
        }
        int iD0 = d0(i3);
        layoutParams4.setMarginStart(iD0);
        layoutParams4.setMarginEnd(iD0);
        if (step == onboardingStep2) {
            i2 = 50;
        } else {
            i2 = step == onboardingStep ? 24 : 8;
        }
        layoutParams4.topMargin = d0(i2);
        appCompatTextView.setLayoutParams(layoutParams4);
        AppCompatTextView appCompatTextView2 = e0().stepSubtitle;
        ViewGroup.LayoutParams layoutParams5 = e0().stepSubtitle.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        layoutParams6.setMarginStart(d0(z ? 24 : 0));
        layoutParams6.setMarginEnd(layoutParams6.getMarginStart());
        layoutParams6.topMargin = d0(step != onboardingStep2 ? 8 : 16);
        appCompatTextView2.setLayoutParams(layoutParams6);
    }

    public void attachBaseContext(@NotNull Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(LanguageUtils.attachBaseContext(newBase));
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseVbActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        f0().getState().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new AnonymousClass1(this)));
        f0().getRecommendations().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.u
            public final Object invoke(Object obj) {
                return NewOnboardingActivity.b0(this.a, (List) obj);
            }
        }));
        f0().getSearchResults().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.v
            public final Object invoke(Object obj) {
                return NewOnboardingActivity.c0(this.a, (List) obj);
            }
        }));
        f0().getSearching().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.b
            public final Object invoke(Object obj) {
                return NewOnboardingActivity.Y(this.a, (Boolean) obj);
            }
        }));
        f0().getSearchFailed().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.c
            public final Object invoke(Object obj) {
                return NewOnboardingActivity.Z(this.a, (Boolean) obj);
            }
        }));
        f0().getDestination().observe(this, new NewOnboardingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.d
            public final Object invoke(Object obj) {
                return NewOnboardingActivity.a0(this.a, (NewOnboardingViewModel.Destination) obj);
            }
        }));
    }

    public final int d0(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ActivityNewOnboardingBinding e0() {
        return (ActivityNewOnboardingBinding) getMViewBind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NewOnboardingViewModel f0() {
        return (NewOnboardingViewModel) getMViewModel();
    }

    public final void g0(int title, Integer subtitle) {
        e0().stepTitle.setText(title);
        AppCompatTextView appCompatTextView = e0().stepSubtitle;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "stepSubtitle");
        appCompatTextView.setVisibility(subtitle != null ? 0 : 8);
        if (subtitle != null) {
            e0().stepSubtitle.setText(subtitle.intValue());
        }
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        this.welcomeAnimation = new OnboardingWelcomeAnimation(CollectionsKt.listOf(new ViewOnboardingLogoRowBinding[]{e0().welcome.logo1, e0().welcome.logo2, e0().welcome.logo3}));
        ViewCompat.setOnApplyWindowInsetsListener(e0().safeContent, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.l
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return NewOnboardingActivity.i0(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(e0().safeContent);
        LinearLayout linearLayout = e0().welcome.content;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "content");
        EdgeToEdgeExtKt.applySystemBarsInsets$default(linearLayout, false, false, false, false, false, false, false, 119, null);
        e0().media.getRoot().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.o
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                NewOnboardingActivity.j0(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        e0().media.captions.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                NewOnboardingActivity.k0(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        EdgeToEdgeExtKt.setAppearanceLightStatusBars(this, (getResources().getConfiguration().uiMode & 48) != 32);
        e0().back.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.q
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                NewOnboardingActivity.l0(this.a, view);
            }
        });
        e0().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.r
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                NewOnboardingActivity.m0(this.a, view);
            }
        });
        AppCompatEditText appCompatEditText = e0().search;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "search");
        appCompatEditText.addTextChangedListener(new TextWatcher() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$initView$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                if (this.a.searchEditing) {
                    return;
                }
                OnboardingState onboardingState = (OnboardingState) this.a.f0().getState().getValue();
                if ((onboardingState != null ? onboardingState.getStep() : null) == OnboardingStep.EXAM) {
                    NewOnboardingViewModel newOnboardingViewModelF0 = this.a.f0();
                    String string = s != null ? s.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    newOnboardingViewModelF0.search(string);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }
        });
        e0().searchStatus.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewOnboardingActivity.n0(this.a, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(OnboardingCalendarSheet.RESULT_KEY, this, new FragmentResultListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.t
            public final void onFragmentResult(String str, Bundle bundle) {
                NewOnboardingActivity.o0(this.a, str, bundle);
            }
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity.initView.9
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (NewOnboardingActivity.this.f0().back()) {
                    return;
                }
                NewOnboardingActivity.this.finish();
            }
        });
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    public void onDestroy() {
        OnboardingWelcomeAnimation onboardingWelcomeAnimation = this.welcomeAnimation;
        if (onboardingWelcomeAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("welcomeAnimation");
            onboardingWelcomeAnimation = null;
        }
        onboardingWelcomeAnimation.dispose();
        e0().media.video.stopPlayback();
        Job job = this.carouselJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        super.onDestroy();
    }

    public void onPause() {
        e0().media.video.pause();
        e0().media.animation.pauseAnimation();
        OnboardingWelcomeAnimation onboardingWelcomeAnimation = this.welcomeAnimation;
        if (onboardingWelcomeAnimation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("welcomeAnimation");
            onboardingWelcomeAnimation = null;
        }
        onboardingWelcomeAnimation.pause();
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        D0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p0(final ViewOnboardingSocialBinding social, final List<OnboardingReviews.Review> reviews, final boolean examPrep) {
        final int iMin = examPrep ? Math.min(d0(289), social.reviews.getWidth() - d0(64)) : (int) (social.reviews.getWidth() * 0.78f);
        RecyclerView childAt = social.reviews.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = childAt;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(((social.reviews.getWidth() - iMin) - d0(12)) / 2, 0);
        recyclerView.setPadding(iCoerceAtLeast, 0, iCoerceAtLeast, 0);
        recyclerView.setClipToPadding(false);
        recyclerView.setClipChildren(false);
        recyclerView.setOverScrollMode(2);
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(14 * getResources().getDisplayMetrics().scaledDensity);
        textPaint.setTypeface(ResourcesCompat.getFont(this, R.font.inter_regular));
        Iterator<T> it = reviews.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        OnboardingReviews.Review review = (OnboardingReviews.Review) it.next();
        int height = StaticLayout.Builder.obtain(review.getBody(), 0, review.getBody().length(), textPaint, RangesKt.coerceAtLeast(iMin - d0(32), 1)).setIncludePad(false).setLineSpacing(d0(3), 1.0f).build().getHeight();
        while (it.hasNext()) {
            OnboardingReviews.Review review2 = (OnboardingReviews.Review) it.next();
            int height2 = StaticLayout.Builder.obtain(review2.getBody(), 0, review2.getBody().length(), textPaint, RangesKt.coerceAtLeast(iMin - d0(32), 1)).setIncludePad(false).setLineSpacing(d0(3), 1.0f).build().getHeight();
            if (height < height2) {
                height = height2;
            }
        }
        ViewPager2 viewPager2 = social.reviews;
        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
        layoutParams.height = Math.max(d0(241), height + d0(examPrep ? 158 : 154));
        viewPager2.setLayoutParams(layoutParams);
        if (!recyclerView.isLaidOut() || recyclerView.isLayoutRequested()) {
            recyclerView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$layoutReviewCarousel$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(@NotNull View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    social.reviews.setPageTransformer(new NewOnboardingActivity$layoutReviewCarousel$2$1(iMin, this, examPrep));
                    social.reviews.setCurrentItem(reviews.size() * 300, false);
                    ViewPager2 viewPager3 = social.reviews;
                    Intrinsics.checkNotNullExpressionValue(viewPager3, "reviews");
                    OneShotPreDrawListener.add(viewPager3, new NewOnboardingActivity$layoutReviewCarousel$lambda$52$$inlined$doOnPreDraw$1(viewPager3, social));
                }
            });
            return;
        }
        social.reviews.setPageTransformer(new NewOnboardingActivity$layoutReviewCarousel$2$1(iMin, this, examPrep));
        social.reviews.setCurrentItem(reviews.size() * 300, false);
        ViewPager2 viewPager3 = social.reviews;
        Intrinsics.checkNotNullExpressionValue(viewPager3, "reviews");
        OneShotPreDrawListener.add(viewPager3, new NewOnboardingActivity$layoutReviewCarousel$lambda$52$$inlined$doOnPreDraw$1(viewPager3, social));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ItemOnboardingOptionBinding q0(final String key, String label, String emoji, String detail, final Function0<Unit> onClick) {
        ItemOnboardingOptionBinding itemOnboardingOptionBindingInflate = ItemOnboardingOptionBinding.inflate(getLayoutInflater(), e0().options, false);
        Intrinsics.checkNotNullExpressionValue(itemOnboardingOptionBindingInflate, "inflate(...)");
        itemOnboardingOptionBindingInflate.label.setText(label);
        itemOnboardingOptionBindingInflate.emoji.setText(emoji);
        AppCompatTextView appCompatTextView = itemOnboardingOptionBindingInflate.emoji;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "emoji");
        appCompatTextView.setVisibility(!StringsKt.isBlank(emoji) ? 0 : 8);
        itemOnboardingOptionBindingInflate.detail.setText(detail);
        AppCompatTextView appCompatTextView2 = itemOnboardingOptionBindingInflate.detail;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "detail");
        appCompatTextView2.setVisibility(detail != null ? 0 : 8);
        itemOnboardingOptionBindingInflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NewOnboardingActivity.s0(onClick, this, key, view);
            }
        });
        this.optionRows.put(key, itemOnboardingOptionBindingInflate);
        e0().options.addView(itemOnboardingOptionBindingInflate.getRoot());
        return itemOnboardingOptionBindingInflate;
    }

    public final void u0() {
        OnboardingCalendarSheet.Companion companion = OnboardingCalendarSheet.INSTANCE;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        OnboardingState onboardingState = (OnboardingState) f0().getState().getValue();
        companion.show(supportFragmentManager, onboardingState != null ? onboardingState.getExamDate() : null);
    }

    public final void v0(OnboardingState state) {
        Set of;
        switch (WhenMappings.$EnumSwitchMapping$0[state.getStep().ordinal()]) {
            case 1:
                Integer role = state.getRole();
                of = SetsKt.setOf(role != null ? role.toString() : null);
                break;
            case 2:
                of = SetsKt.setOf(state.getEducation());
                break;
            case 3:
                of = SetsKt.setOf(state.getSource());
                break;
            case 4:
                of = CollectionsKt.toSet(state.getSubjects());
                break;
            case 5:
                of = SetsKt.setOf(state.getGoal());
                break;
            case 6:
                of = SetsKt.setOf(state.getExamName());
                break;
            case 7:
                if (state.getExamDate() == null) {
                    of = SetsKt.emptySet();
                } else if (state.getExamDateCustom() || !this.optionRows.containsKey(state.getExamDate())) {
                    of = SetsKt.setOf("customDate");
                } else {
                    of = SetsKt.setOf(state.getExamDate());
                }
                break;
            default:
                of = SetsKt.emptySet();
                break;
        }
        Iterator<Map.Entry<String, ItemOnboardingOptionBinding>> it = this.optionRows.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i = R.color.ob_brand;
            int i2 = R.color.ob_card;
            if (!zHasNext) {
                for (Map.Entry<String, ItemOnboardingRoleBinding> entry : this.roleCards.entrySet()) {
                    String key = entry.getKey();
                    ItemOnboardingRoleBinding value = entry.getValue();
                    boolean zContains = of.contains(key);
                    value.getRoot().setRotation(zContains ? -3.0f : 0.0f);
                    value.getRoot().getShapeDrawableBuilder().setSolidColor(W(zContains ? 2131100598 : 2131100599)).intoBackground();
                    value.label.setTextColor(W(zContains ? android.R.color.white : 2131099844));
                }
                y0(state);
                return;
            }
            Map.Entry<String, ItemOnboardingOptionBinding> next = it.next();
            String key2 = next.getKey();
            ItemOnboardingOptionBinding value2 = next.getValue();
            boolean zContains2 = of.contains(key2);
            value2.getRoot().setSelected(zContains2);
            ShapeDrawableBuilder shapeDrawableBuilder = value2.getRoot().getShapeDrawableBuilder();
            if (zContains2) {
                i2 = R.color.ob_selected;
            }
            ShapeDrawableBuilder solidColor = shapeDrawableBuilder.setSolidColor(W(i2));
            if (!zContains2) {
                i = state.getStep() == OnboardingStep.DATE ? 2131099824 : android.R.color.transparent;
            }
            solidColor.setStrokeColor(W(i)).setStrokeSize(zContains2 ? d0(2) : state.getStep() == OnboardingStep.DATE ? RangesKt.coerceAtLeast((int) (getResources().getDisplayMetrics().density * 0.5f), 1) : 0).intoBackground();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0(OnboardingState state) {
        final float f;
        if (this.renderedStep != state.getStep()) {
            OnboardingStep onboardingStep = this.renderedStep;
            OnboardingStep onboardingStep2 = OnboardingStep.EXAM;
            if (onboardingStep == onboardingStep2) {
                e0().search.clearFocus();
                WindowCompat.getInsetsController(getWindow(), e0().root).hide(WindowInsetsCompat.Type.ime());
                this.keyboardBottom = 0;
            }
            e0().media.video.stopPlayback();
            e0().media.animation.cancelAnimation();
            OnboardingWelcomeAnimation onboardingWelcomeAnimation = this.welcomeAnimation;
            if (onboardingWelcomeAnimation == null) {
                Intrinsics.throwUninitializedPropertyAccessException("welcomeAnimation");
                onboardingWelcomeAnimation = null;
            }
            onboardingWelcomeAnimation.pause();
            Job job = this.carouselJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.optionRows.clear();
            this.roleCards.clear();
            e0().options.removeAllViews();
            e0().stepContent.removeView(e0().stepTitle);
            e0().stepContent.removeView(e0().stepSubtitle);
            e0().stepContent.addView((View) e0().stepTitle, 0);
            e0().stepContent.addView((View) e0().stepSubtitle, 1);
            e0().root.setBackgroundResource(state.getStep() == OnboardingStep.SOCIAL ? R.drawable.ob_social_proof_bg : 2131099818);
            ShapeFrameLayout shapeFrameLayout = e0().searchBox;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "searchBox");
            shapeFrameLayout.setVisibility(8);
            AppCompatTextView appCompatTextView = e0().searchStatus;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "searchStatus");
            appCompatTextView.setVisibility(8);
            e0().searchResults.removeAllViews();
            AppCompatTextView appCompatTextView2 = e0().stepSubtitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "stepSubtitle");
            appCompatTextView2.setVisibility(0);
            ScrollView scrollView = e0().stepScroll;
            Intrinsics.checkNotNullExpressionValue(scrollView, "stepScroll");
            scrollView.setVisibility(0);
            FrameLayout root = e0().media.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            root.setVisibility(8);
            FrameLayout root2 = e0().welcome.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            OnboardingStep step = state.getStep();
            OnboardingStep onboardingStep3 = OnboardingStep.WELCOME;
            root2.setVisibility(step == onboardingStep3 ? 0 : 8);
            LinearLayout linearLayout = e0().navigation;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "navigation");
            OnboardingStep onboardingStep4 = OnboardingStep.ROLE;
            OnboardingStep onboardingStep5 = OnboardingStep.EDUCATION;
            linearLayout.setVisibility(CollectionsKt.listOf(new OnboardingStep[]{onboardingStep4, onboardingStep5, OnboardingStep.SOURCE, OnboardingStep.SUBJECTS, OnboardingStep.GOAL, onboardingStep2, OnboardingStep.DATE}).contains(state.getStep()) ? 0 : 8);
            ScrollView scrollView2 = e0().stepScroll;
            Intrinsics.checkNotNullExpressionValue(scrollView2, "stepScroll");
            scrollView2.setVisibility(state.getStep() != onboardingStep3 ? 0 : 8);
            ShapeTextView shapeTextView = e0().continueButton;
            Intrinsics.checkNotNullExpressionValue(shapeTextView, "continueButton");
            shapeTextView.setVisibility(!CollectionsKt.listOf(new OnboardingStep[]{onboardingStep4, onboardingStep5}).contains(state.getStep()) ? 0 : 8);
            e0().continueButton.setText(state.getStep() == onboardingStep3 ? R.string.ob_welcome_get_started : R.string.ob_common_continue);
            this.renderedStep = state.getStep();
            X(state.getStep());
            R(state);
            Space space = e0().mediaSpacer;
            Intrinsics.checkNotNullExpressionValue(space, "mediaSpacer");
            FrameLayout root3 = e0().media.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            space.setVisibility(root3.getVisibility() == 0 ? 0 : 8);
            L();
            if (state.getStep() == onboardingStep3) {
                e0().stepScroll.setVisibility(4);
            }
            e0().stepScroll.scrollTo(0, 0);
            switch (WhenMappings.$EnumSwitchMapping$0[state.getStep().ordinal()]) {
                case 1:
                    f = 0.25f;
                    break;
                case 2:
                    f = 0.5f;
                    break;
                case 3:
                    f = 0.75f;
                    break;
                case 4:
                case 7:
                    f = 1.0f;
                    break;
                case 5:
                    f = 0.33333334f;
                    break;
                case 6:
                    f = 0.6666667f;
                    break;
                default:
                    f = 0.0f;
                    break;
            }
            ShapeFrameLayout shapeFrameLayout2 = e0().progressTrack;
            Intrinsics.checkNotNullExpressionValue(shapeFrameLayout2, "progressTrack");
            shapeFrameLayout2.setVisibility((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0 ? 0 : 8);
            e0().progressTrack.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.a
                @Override // java.lang.Runnable
                public final void run() {
                    NewOnboardingActivity.x0(this.a, f);
                }
            });
            if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                D0();
            }
        }
        e0().continueButton.setEnabled(f0().canContinue());
        e0().continueButton.setAlpha(f0().canContinue() ? 1.0f : 0.4f);
        v0(state);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y0(OnboardingState state) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(LocalDate.parse(state.getExamDate()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        LocalDate localDate = (LocalDate) obj;
        ShapeLinearLayout root = e0().dateSummary.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        OnboardingStep step = state.getStep();
        OnboardingStep onboardingStep = OnboardingStep.DATE;
        root.setVisibility(step == onboardingStep && localDate != null ? 0 : 8);
        if (state.getStep() != onboardingStep || localDate == null) {
            return;
        }
        e0().dateSummary.selectedDate.setText(localDate.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(getResources().getConfiguration().getLocales().get(0))));
        int iCoerceAtLeast = (int) RangesKt.coerceAtLeast(ChronoUnit.DAYS.between(LocalDate.now(), localDate), 0L);
        e0().dateSummary.daysLeft.setText(iCoerceAtLeast == 1 ? getString(R.string.ob_onboarding_exam_date_days_left_one) : getString(R.string.ob_onboarding_exam_date_days_left_other, Integer.valueOf(iCoerceAtLeast)));
    }

    public final void z0() {
        e0().options.removeAllViews();
        this.optionRows.clear();
        List<String> listEmptyList = (List) f0().getRecommendations().getValue();
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        for (final String str : listEmptyList) {
            r0(this, str, str, null, null, new Function0() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.e
                public final Object invoke() {
                    return NewOnboardingActivity.A0(this.a, str);
                }
            }, 12, null);
        }
        ShapeFrameLayout shapeFrameLayout = e0().searchBox;
        Intrinsics.checkNotNullExpressionValue(shapeFrameLayout, "searchBox");
        shapeFrameLayout.setVisibility(0);
        OnboardingState onboardingState = (OnboardingState) f0().getState().getValue();
        if (onboardingState != null) {
            v0(onboardingState);
        }
    }
}
