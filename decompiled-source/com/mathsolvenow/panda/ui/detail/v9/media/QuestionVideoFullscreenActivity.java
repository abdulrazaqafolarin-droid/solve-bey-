package com.mathsolvenow.panda.ui.detail.v9.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.makeramen.roundedimageview.RoundedDrawable;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.ActiveDurationTracker;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBinding;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.detail.ActivityGraphModel;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: QuestionVideoFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u008b\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u008b\u0001\u008c\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0013\u0010\u0012\u001a\u00020\u0006*\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J!\u0010/\u001a\u00020\u00062\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010-H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0004\b2\u0010\u001eJ\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0005J\u0017\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00062\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b9\u00108J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010\u0005J\u000f\u0010;\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010\u0005J\u000f\u0010<\u001a\u00020\u0019H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0005J\u000f\u0010?\u001a\u00020\u0006H\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0005J-\u0010E\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00142\u0014\b\u0002\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020C0BH\u0002¢\u0006\u0004\bE\u0010FJ5\u0010N\u001a\u00020M2\u0006\u0010H\u001a\u00020G2\u0006\u0010J\u001a\u00020I2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010G2\b\b\u0002\u0010L\u001a\u00020IH\u0002¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020G2\u0006\u0010P\u001a\u00020GH\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020G2\u0006\u0010S\u001a\u00020IH\u0002¢\u0006\u0004\bT\u0010UJ\u0019\u0010X\u001a\u00020\u00062\b\u0010W\u001a\u0004\u0018\u00010VH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0006H\u0014¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\u0006H\u0014¢\u0006\u0004\b[\u0010\u0005J\u000f\u0010\\\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\\\u0010\u0005R\u001b\u0010`\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010\u0016R\u001b\u0010c\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bb\u0010\u0016R\u001b\u0010f\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010^\u001a\u0004\be\u0010=R\u001b\u0010k\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010^\u001a\u0004\bi\u0010jR\u001f\u0010p\u001a\u00060lR\u00020\u00008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bm\u0010^\u001a\u0004\bn\u0010oR\u001b\u0010s\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010^\u001a\u0004\br\u0010\u0016R&\u0010z\u001a\r\u0012\t\u0012\u00070u¢\u0006\u0002\bv0t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010^\u001a\u0004\bx\u0010yR\u0016\u0010}\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0017\u0010\u0080\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u0018\u0010\u0084\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010|R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0018\u0010\u008a\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001¨\u0006\u008d\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/ActivityGraphModel;", "Lcom/mathsolvenow/panda/databinding/ActivityQuestionVideoFullscreenBinding;", "<init>", "()V", "", "K0", "T0", "w0", "Landroid/webkit/WebChromeClient;", "W", "()Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebViewClient;", "X", "()Landroid/webkit/WebViewClient;", "r0", "Landroid/webkit/WebView;", "s0", "(Landroid/webkit/WebView;)V", "", "T", "()Ljava/lang/String;", "Landroid/net/Uri;", "uri", "", "t0", "(Landroid/net/Uri;)Z", "reason", "X0", "(Ljava/lang/String;)V", "messageJson", "I0", "(Ljava/lang/String;)Ljava/lang/String;", "event", "A0", "autoHidden", "U0", "(Z)V", "G0", "E0", "Z0", "Y0", "V0", "S", "Lkotlin/Function0;", "onEnd", "Y", "(Lkotlin/jvm/functions/Function0;)V", "option", "D0", "d1", "g1", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "W0", "(Landroid/view/View;)V", "n0", "m0", "C0", "l0", "()Z", "d0", "x0", "B0", "eventName", "", "", "extraParams", "y0", "(Ljava/lang/String;Ljava/util/Map;)V", "", "solidColor", "", "radiusDp", "strokeColor", "strokeWidthDp", "Landroid/graphics/drawable/GradientDrawable;", "U", "(IFLjava/lang/Integer;F)Landroid/graphics/drawable/GradientDrawable;", "colorRes", "e0", "(I)I", "value", "b0", "(F)I", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onPause", "onResume", "onDestroy", "a", "Lkotlin/Lazy;", "k0", "videoUrl", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g0", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "c", "u0", "isStudyGuide", "Lcom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i0", "()Lcom/mathsolvenow/panda/ui/detail/v9/media/StudyGuideVideoViewModel;", "studyGuideModel", "Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity$VideoBridge;", "e", "j0", "()Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity$VideoBridge;", "videoBridge", "f", "h0", "stayTrackerKey", "", "Lcom/hjq/shape/view/ShapeTextView;", "Lkotlin/jvm/internal/EnhancedNullability;", "g", "f0", "()Ljava/util/List;", "feedbackOptionViews", "h", "Z", "hasFeedbackState", "i", "Ljava/lang/String;", "feedbackSource", "j", "selectedFeedbackOption", CampaignEx.JSON_KEY_AD_K, "hasLoggedExit", "Ljava/lang/Runnable;", "l", "Ljava/lang/Runnable;", "autoShowFeedbackRunnable", "m", "autoHideAskingRunnable", "Companion", "VideoBridge", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuestionVideoFullscreenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionVideoFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,689:1\n1869#2,2:690\n1869#2,2:692\n*S KotlinDebug\n*F\n+ 1 QuestionVideoFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity\n*L\n142#1:690,2\n479#1:692,2\n*E\n"})
public final class QuestionVideoFullscreenActivity extends BaseActivity<ActivityGraphModel, ActivityQuestionVideoFullscreenBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean hasFeedbackState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public String selectedFeedbackOption;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean hasLoggedExit;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoUrl = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.p
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.i1(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.a0
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.J0(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy isStudyGuide = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.h0
        public final Object invoke() {
            return Boolean.valueOf(QuestionVideoFullscreenActivity.v0(this.a));
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy studyGuideModel = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.i0
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.c1(this.a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy videoBridge = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.j0
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.h1(this.a);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy stayTrackerKey = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.k0
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.b1(this.a);
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy feedbackOptionViews = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.l0
        public final Object invoke() {
            return QuestionVideoFullscreenActivity.c0(this.a);
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String feedbackSource = "start";

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Runnable autoShowFeedbackRunnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.m0
        @Override // java.lang.Runnable
        public final void run() {
            QuestionVideoFullscreenActivity.R(this.a);
        }
    };

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Runnable autoHideAskingRunnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.n0
        @Override // java.lang.Runnable
        public final void run() {
            QuestionVideoFullscreenActivity.Q(this.a);
        }
    };

    /* JADX INFO: compiled from: QuestionVideoFullscreenActivity.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_VIDEO_URL", "", "EXTRA_QUESTION_ID", "EXTRA_STUDY_GUIDE", "TAG", "KEY_HAS_QUESTION_VIDEO_FEEDBACK", "FEEDBACK_SOURCE_START", "FEEDBACK_SOURCE_END", "start", "", "context", "Landroid/content/Context;", "videoUrl", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "startStudyGuide", "", "payload", "Lcom/google/gson/JsonObject;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQuestionVideoFullscreenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuestionVideoFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,689:1\n1#2:690\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull String videoUrl, @NotNull String questionId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            if (StringsKt.isBlank(videoUrl)) {
                return;
            }
            Intent intent = new Intent(context, (Class<?>) QuestionVideoFullscreenActivity.class);
            intent.putExtra("videoUrl", videoUrl);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            context.startActivity(intent);
        }

        public final boolean startStudyGuide(@NotNull Context context, @NotNull JsonObject payload) {
            String asString;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(payload, "payload");
            JsonElement jsonElement = payload.get("playbackUrl");
            if (jsonElement != null) {
                if (!jsonElement.isJsonPrimitive()) {
                    jsonElement = null;
                }
                if (jsonElement == null || (asString = jsonElement.getAsString()) == null || !StudyGuideVideoViewModel.INSTANCE.isPlaybackPage(asString)) {
                    return false;
                }
                Intent intent = new Intent(context, (Class<?>) QuestionVideoFullscreenActivity.class);
                intent.putExtra("videoUrl", asString);
                intent.putExtra("studyGuidePayload", payload.toString());
                context.startActivity(intent);
                return true;
            }
            return false;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: QuestionVideoFullscreenActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity$VideoBridge;", "", "<init>", "(Lcom/mathsolvenow/panda/ui/detail/v9/media/QuestionVideoFullscreenActivity;)V", "postMessage", "", "messageJson", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class VideoBridge {
        public VideoBridge() {
        }

        public static final void b(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, String str) {
            questionVideoFullscreenActivity.A0(questionVideoFullscreenActivity.I0(str));
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Activity, com.mathsolvenow.panda.ui.detail.v9.media.QuestionVideoFullscreenActivity] */
        @JavascriptInterface
        public final void postMessage(@NotNull final String messageJson) {
            Intrinsics.checkNotNullParameter(messageJson, "messageJson");
            final ?? r2 = QuestionVideoFullscreenActivity.this;
            r2.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.p0
                @Override // java.lang.Runnable
                public final void run() {
                    QuestionVideoFullscreenActivity.VideoBridge.b(r2, messageJson);
                }
            });
        }
    }

    public static final void F0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        questionVideoFullscreenActivity.Y0();
    }

    public static final void H0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        questionVideoFullscreenActivity.Z0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String J0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        String stringExtra = questionVideoFullscreenActivity.getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        return stringExtra == null ? "" : stringExtra;
    }

    public static final void L0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.G0();
    }

    public static final void M0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.E0();
    }

    public static final void N0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.V0();
    }

    public static final void O0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.S();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackAskingView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackAskingView");
        questionVideoFullscreenActivity.n0(shapeLinearLayout);
    }

    public static final void Q0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.S();
    }

    public static final void R(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        questionVideoFullscreenActivity.U0(true);
    }

    public static final void R0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.d1();
    }

    public static final void S0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, ShapeTextView shapeTextView, View view) {
        CharSequence text = shapeTextView.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        questionVideoFullscreenActivity.D0(string);
    }

    public static /* synthetic */ GradientDrawable V(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, int i, float f, Integer num, float f2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            f2 = 0.0f;
        }
        return questionVideoFullscreenActivity.U(i, f, num, f2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Z(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        questionVideoFullscreenActivity.Y(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, Function0 function0) {
        ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOverlay.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackPopupContainer.setTranslationX(0.0f);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackPositiveView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackPositiveView");
        questionVideoFullscreenActivity.n0(shapeLinearLayout);
    }

    public static final String b1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        return "question_video:" + questionVideoFullscreenActivity.g0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List c0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        return CollectionsKt.listOf(new ShapeTextView[]{((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionFast, ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionGlitch, ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionQuality, ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionUnderstand, ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionDetail, ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackOptionWrong});
    }

    public static final StudyGuideVideoViewModel c1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        return (StudyGuideVideoViewModel) new ViewModelProvider(questionVideoFullscreenActivity).get(StudyGuideVideoViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e1(final QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackNegativeView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackNegativeView");
        questionVideoFullscreenActivity.n0(shapeLinearLayout);
        ShapeLinearLayout shapeLinearLayout2 = ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackThanksView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "feedbackThanksView");
        questionVideoFullscreenActivity.W0(shapeLinearLayout2);
        questionVideoFullscreenActivity.getMBaseHandler().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.f0
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.f1(this.a);
            }
        }, 2000L);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) questionVideoFullscreenActivity.getMDatabind()).feedbackThanksView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackThanksView");
        questionVideoFullscreenActivity.n0(shapeLinearLayout);
    }

    private final String g0() {
        return (String) this.questionId.getValue();
    }

    public static final VideoBridge h1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        return questionVideoFullscreenActivity.new VideoBridge();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String i1(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        String stringExtra = questionVideoFullscreenActivity.getIntent().getStringExtra("videoUrl");
        return stringExtra == null ? "" : stringExtra;
    }

    public static final void o0(View view) {
        view.setVisibility(8);
        view.setTranslationY(0.0f);
        view.setAlpha(1.0f);
    }

    public static final void p0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.w0();
    }

    public static final void q0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, View view) {
        questionVideoFullscreenActivity.d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean t0(Uri uri) {
        return Intrinsics.areEqual(uri.getScheme(), "http") || Intrinsics.areEqual(uri.getScheme(), "https");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean v0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity) {
        return questionVideoFullscreenActivity.getIntent().hasExtra("studyGuidePayload");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void z0(QuestionVideoFullscreenActivity questionVideoFullscreenActivity, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        questionVideoFullscreenActivity.y0(str, map);
    }

    public final void A0(String event) {
        String str;
        if (u0()) {
            i0().event(event);
            return;
        }
        switch (event) {
            case "playStart":
                str = FirebaseEvent.video_start;
                break;
            case "playOrPause":
                str = FirebaseEvent.video_pause_and_play;
                break;
            case "playEnd":
                str = FirebaseEvent.video_end;
                break;
            case "playSeekBackward":
                str = FirebaseEvent.video_seek_backward;
                break;
            case "playReplay":
                str = FirebaseEvent.video_replay;
                break;
            case "playSeekForward":
                str = FirebaseEvent.video_seek_forward;
                break;
            default:
                return;
        }
        FirebaseLogger.INSTANCE.logEvent(str, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, g0()), TuplesKt.to("timestamp", Long.valueOf(System.currentTimeMillis()))}));
        if (Intrinsics.areEqual(event, "playEnd")) {
            U0(false);
        }
    }

    public final void B0() {
        if (u0()) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_html_page_view_duration, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, g0()), TuplesKt.to("duration_ms", String.valueOf(ActiveDurationTracker.INSTANCE.stop(h0())))}));
    }

    public final void C0() {
        Set<String> linkedHashSet;
        List listFilterNotNull;
        this.hasFeedbackState = true;
        if (StringsKt.isBlank(g0())) {
            return;
        }
        Preferences preferences = Preferences.INSTANCE;
        Set<String> stringSet = preferences.getCurrent().getStringSet("kHasQuestionVideoFeedback", SetsKt.emptySet());
        if (stringSet == null || (listFilterNotNull = CollectionsKt.filterNotNull(stringSet)) == null || (linkedHashSet = CollectionsKt.toMutableSet(listFilterNotNull)) == null) {
            linkedHashSet = new LinkedHashSet<>();
        }
        linkedHashSet.add(g0());
        preferences.getCurrent().putStringSet("kHasQuestionVideoFeedback", linkedHashSet);
    }

    public final void D0(String option) {
        if (Intrinsics.areEqual(this.selectedFeedbackOption, option)) {
            option = null;
        }
        this.selectedFeedbackOption = option;
        g1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E0() {
        if (this.hasFeedbackState) {
            return;
        }
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbDown.setImageResource(R.mipmap.video_thumb_down_select);
        y0(FirebaseEvent.video_negative_feedback_click, MapsKt.mapOf(TuplesKt.to("source", this.feedbackSource)));
        C0();
        getMBaseHandler().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.c0
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.F0(this.a);
            }
        }, 1000L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0() {
        if (this.hasFeedbackState) {
            return;
        }
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbUp.setImageResource(R.mipmap.video_thumb_up_select);
        y0(FirebaseEvent.video_positive_feedback_click, MapsKt.mapOf(TuplesKt.to("source", this.feedbackSource)));
        C0();
        getMBaseHandler().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.d0
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.H0(this.a);
            }
        }, 1000L);
    }

    public final String I0(String messageJson) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(new JSONObject(messageJson).optString("event"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = messageJson;
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "getOrDefault(...)");
        return StringsKt.trim((String) obj2).toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K0() {
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackNegativeText.setText(getString(R.string.video_feedback_3) + " " + getString(R.string.video_feedback_4));
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbUp.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.L0(this.a, view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbDown.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.M0(this.a, view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackNegativeView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.N0(this.a, view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.O0(this.a, view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPopupContainer.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.P0(view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackCancelButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.Q0(this.a, view);
            }
        });
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackSendButton.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuestionVideoFullscreenActivity.R0(this.a, view);
            }
        });
        for (final ShapeTextView shapeTextView : f0()) {
            shapeTextView.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.y
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuestionVideoFullscreenActivity.S0(this.a, shapeTextView, view);
                }
            });
        }
        g1();
    }

    public final void S() {
        y0(FirebaseEvent.video_negative_feedback_tag_cancel, MapsKt.mapOf(TuplesKt.to("source", this.feedbackSource)));
        Z(this, null, 1, null);
    }

    public final String T() {
        return "(function() {\n  if (window.__solvelyAndroidQuestionVideoBridgeReady) return;\n  window.__solvelyAndroidQuestionVideoBridgeReady = true;\n  window.webkit = window.webkit || {};\n  window.webkit.messageHandlers = window.webkit.messageHandlers || {};\n  window.webkit.messageHandlers.pocHybridCall = window.webkit.messageHandlers.pocHybridCall || {\n    postMessage: function(message) {\n      try {\n        window.QuestionVideoBridge.postMessage(JSON.stringify(message || {}));\n      } catch (e) {}\n    }\n  };\n})();";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"SetJavaScriptEnabled"})
    public final void T0() {
        WebView webView = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView;
        webView.setBackgroundColor(RoundedDrawable.DEFAULT_BORDER_COLOR);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.getSettings().setMixedContentMode(2);
        webView.getSettings().setCacheMode(-1);
        webView.getSettings().setLoadWithOverviewMode(true);
        webView.getSettings().setUseWideViewPort(true);
        webView.getSettings().setSupportZoom(false);
        webView.addJavascriptInterface(j0(), "QuestionVideoBridge");
        webView.addJavascriptInterface(j0(), "pocHybridCall");
        Intrinsics.checkNotNull(webView);
        s0(webView);
        webView.setWebChromeClient(W());
        webView.setWebViewClient(X());
    }

    public final GradientDrawable U(int solidColor, float radiusDp, Integer strokeColor, float strokeWidthDp) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(b0(radiusDp));
        gradientDrawable.setColor(solidColor);
        if (strokeColor != null && strokeWidthDp > 0.0f) {
            gradientDrawable.setStroke(b0(strokeWidthDp), strokeColor.intValue());
        }
        return gradientDrawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U0(boolean autoHidden) {
        if (u0() || this.hasFeedbackState) {
            return;
        }
        String str = autoHidden ? "start" : TtmlNode.END;
        this.feedbackSource = str;
        y0(FirebaseEvent.video_feedback_expose, MapsKt.mapOf(TuplesKt.to("source", str)));
        m0();
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbUp.setImageResource(R.mipmap.video_thumb_up);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThumbDown.setImageResource(R.mipmap.video_thumb_down);
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackAskingView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackAskingView");
        W0(shapeLinearLayout);
        if (autoHidden) {
            getMBaseHandler().removeCallbacks(this.autoHideAskingRunnable);
            getMBaseHandler().postDelayed(this.autoHideAskingRunnable, 5000L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0() {
        this.selectedFeedbackOption = null;
        g1();
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackOverlay.setVisibility(0);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPopupContainer.setTranslationX(b0(359.0f));
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPopupContainer.animate().translationX(0.0f).setDuration(300L).start();
    }

    public final WebChromeClient W() {
        return new WebChromeClient() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.QuestionVideoFullscreenActivity$createWebChromeClient$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView view, int newProgress) {
                ((ActivityQuestionVideoFullscreenBinding) this.a.getMDatabind()).loadingProgress.setProgress(newProgress);
                ((ActivityQuestionVideoFullscreenBinding) this.a.getMDatabind()).loadingProgress.setVisibility(newProgress >= 100 ? 8 : 0);
            }
        };
    }

    public final void W0(View view) {
        view.setVisibility(0);
        view.setAlpha(0.0f);
        view.setTranslationY(-b0(24.0f));
        view.animate().translationY(0.0f).alpha(1.0f).setDuration(250L).start();
    }

    public final WebViewClient X() {
        return new WebViewClient() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.QuestionVideoFullscreenActivity$createWebViewClient$1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                this.a.r0();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                CharSequence description;
                super.onReceivedError(view, request, error);
                if (request == null || !request.isForMainFrame()) {
                    return;
                }
                QuestionVideoFullscreenActivity questionVideoFullscreenActivity = this.a;
                String string = (error == null || (description = error.getDescription()) == null) ? null : description.toString();
                if (string == null) {
                    string = "";
                }
                questionVideoFullscreenActivity.X0(string);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri url;
                if (request == null || (url = request.getUrl()) == null || this.a.t0(url)) {
                    return false;
                }
                LogUtils.INSTANCE.debugInfo("QuestionVideoFullscreen", "ignore non-http navigation: " + url);
                return true;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(String reason) {
        LogUtils.INSTANCE.debugInfo("QuestionVideoFullscreen", "load video page error: " + reason);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).loadingProgress.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).errorText.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(final Function0<Unit> onEnd) {
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPopupContainer.animate().translationX(b0(359.0f)).setDuration(300L).withEndAction(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.b0
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.a0(this.a, onEnd);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0() {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackAskingView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackAskingView");
        n0(shapeLinearLayout);
        ShapeLinearLayout shapeLinearLayout2 = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackNegativeView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "feedbackNegativeView");
        W0(shapeLinearLayout2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0() {
        ShapeLinearLayout shapeLinearLayout = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackAskingView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "feedbackAskingView");
        n0(shapeLinearLayout);
        ShapeLinearLayout shapeLinearLayout2 = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPositiveView;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "feedbackPositiveView");
        W0(shapeLinearLayout2);
        getMBaseHandler().postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.g0
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.a1(this.a);
            }
        }, 2000L);
    }

    public final int b0(float value) {
        return (int) ((value * getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        x0();
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        String str = this.selectedFeedbackOption;
        if (str == null) {
            return;
        }
        y0(FirebaseEvent.video_negative_feedback_tag_submit, MapsKt.mapOf(new Pair[]{TuplesKt.to("selectedTags", str), TuplesKt.to("source", this.feedbackSource)}));
        ActivityGraphModel.submitQuestionVideoFeedback$default((ActivityGraphModel) getMViewModel(), g0(), str, null, 4, null);
        Y(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.e0
            public final Object invoke() {
                return QuestionVideoFullscreenActivity.e1(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int e0(int colorRes) {
        return ContextCompat.getColor(this, colorRes);
    }

    public final List<ShapeTextView> f0() {
        return (List) this.feedbackOptionViews.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1() {
        for (ShapeTextView shapeTextView : f0()) {
            CharSequence text = shapeTextView.getText();
            boolean zAreEqual = Intrinsics.areEqual(text != null ? text.toString() : null, this.selectedFeedbackOption);
            shapeTextView.setTextColor(e0(zAreEqual ? 2131099840 : 2131099844));
            shapeTextView.setBackground(U(e0(zAreEqual ? 2131099820 : 2131099823), 12.0f, Integer.valueOf(e0(zAreEqual ? 2131099840 : 2131099824)), zAreEqual ? 2.0f : 1.0f));
        }
        boolean z = this.selectedFeedbackOption != null;
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackSendButton.setEnabled(z);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackSendButton.setTextColor(e0(z ? 2131099821 : 2131099822));
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackSendButton.setBackground(V(this, e0(z ? 2131099808 : 2131099730), 24.0f, null, 0.0f, 12, null));
    }

    public final String h0() {
        return (String) this.stayTrackerKey.getValue();
    }

    public final StudyGuideVideoViewModel i0() {
        return (StudyGuideVideoViewModel) this.studyGuideModel.getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        if (r4.initialize(r0, r1) == false) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView(@org.jetbrains.annotations.Nullable android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.String r4 = r3.k0()
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 != 0) goto L7f
            boolean r4 = r3.u0()
            if (r4 == 0) goto L2e
            com.mathsolvenow.panda.ui.detail.v9.media.StudyGuideVideoViewModel r4 = r3.i0()
            java.lang.String r0 = r3.k0()
            android.content.Intent r1 = r3.getIntent()
            java.lang.String r2 = "studyGuidePayload"
            java.lang.String r1 = r1.getStringExtra(r2)
            if (r1 != 0) goto L27
            java.lang.String r1 = ""
        L27:
            boolean r4 = r4.initialize(r0, r1)
            if (r4 != 0) goto L2e
            goto L7f
        L2e:
            r4 = 6
            r3.setRequestedOrientation(r4)
            com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt.hideSystemBars(r3)
            boolean r4 = r3.u0()
            if (r4 != 0) goto L58
            boolean r4 = r3.l0()
            r3.hasFeedbackState = r4
            com.mathsolvenow.panda.analytics.ActiveDurationTracker r4 = com.mathsolvenow.panda.analytics.ActiveDurationTracker.INSTANCE
            java.lang.String r0 = r3.h0()
            r4.start(r0)
            r3.K0()
            android.os.Handler r4 = r3.getMBaseHandler()
            java.lang.Runnable r0 = r3.autoShowFeedbackRunnable
            r1 = 5000(0x1388, double:2.4703E-320)
            r4.postDelayed(r0, r1)
        L58:
            androidx.databinding.ViewDataBinding r4 = r3.getMDatabind()
            com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBinding r4 = (com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBinding) r4
            androidx.appcompat.widget.AppCompatImageView r4 = r4.btnClose
            com.mathsolvenow.panda.ui.detail.v9.media.o0 r0 = new com.mathsolvenow.panda.ui.detail.v9.media.o0
            r0.<init>()
            r4.setOnClickListener(r0)
            androidx.databinding.ViewDataBinding r4 = r3.getMDatabind()
            com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBinding r4 = (com.mathsolvenow.panda.databinding.ActivityQuestionVideoFullscreenBinding) r4
            androidx.appcompat.widget.AppCompatTextView r4 = r4.errorText
            com.mathsolvenow.panda.ui.detail.v9.media.q r0 = new com.mathsolvenow.panda.ui.detail.v9.media.q
            r0.<init>()
            r4.setOnClickListener(r0)
            r3.T0()
            r3.w0()
            return
        L7f:
            r3.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.detail.v9.media.QuestionVideoFullscreenActivity.initView(android.os.Bundle):void");
    }

    public final VideoBridge j0() {
        return (VideoBridge) this.videoBridge.getValue();
    }

    public final String k0() {
        return (String) this.videoUrl.getValue();
    }

    public final boolean l0() {
        Set<String> stringSet;
        return (StringsKt.isBlank(g0()) || (stringSet = Preferences.INSTANCE.getCurrent().getStringSet("kHasQuestionVideoFeedback", SetsKt.emptySet())) == null || !stringSet.contains(g0())) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackAskingView.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackPositiveView.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackNegativeView.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).feedbackThanksView.setVisibility(8);
    }

    public final void n0(final View view) {
        if (view.getVisibility() != 0) {
            return;
        }
        view.animate().translationY(-b0(24.0f)).alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.z
            @Override // java.lang.Runnable
            public final void run() {
                QuestionVideoFullscreenActivity.o0(view);
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        getMBaseHandler().removeCallbacks(this.autoShowFeedbackRunnable);
        getMBaseHandler().removeCallbacks(this.autoHideAskingRunnable);
        x0();
        B0();
        WebView webView = ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView;
        webView.stopLoading();
        webView.loadUrl("about:blank");
        webView.removeJavascriptInterface("QuestionVideoBridge");
        webView.removeJavascriptInterface("pocHybridCall");
        webView.setWebChromeClient(null);
        webView.destroy();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPause() {
        if (u0()) {
            StudyGuideVideoViewModel.finishSession$default(i0(), null, 1, null);
        }
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView.onPause();
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (u0() && !i0().validSession()) {
            finish();
            return;
        }
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView.onResume();
        if (u0()) {
            return;
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.video_view, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, g0()), TuplesKt.to("timestamp", Long.valueOf(System.currentTimeMillis()))}));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0() {
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView.evaluateJavascript(T(), null);
    }

    public final void s0(WebView webView) {
        if (WebViewFeature.isFeatureSupported("DOCUMENT_START_SCRIPT")) {
            WebViewCompat.addDocumentStartJavaScript(webView, T(), SetsKt.setOf("*"));
        }
    }

    public final boolean u0() {
        return ((Boolean) this.isStudyGuide.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).errorText.setVisibility(8);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).loadingProgress.setVisibility(0);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).loadingProgress.setProgress(0);
        ((ActivityQuestionVideoFullscreenBinding) getMDatabind()).videoWebView.loadUrl(k0());
    }

    public final void x0() {
        if (u0()) {
            StudyGuideVideoViewModel.finishSession$default(i0(), null, 1, null);
        } else {
            if (this.hasLoggedExit) {
                return;
            }
            this.hasLoggedExit = true;
            z0(this, FirebaseEvent.video_html_page_exit, null, 2, null);
        }
    }

    public final void y0(String eventName, Map<String, ? extends Object> extraParams) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, g0())});
        mapMutableMapOf.putAll(extraParams);
        Unit unit = Unit.INSTANCE;
        firebaseLogger.logEvent(eventName, mapMutableMapOf);
    }

    public static final void P0(View view) {
    }
}
