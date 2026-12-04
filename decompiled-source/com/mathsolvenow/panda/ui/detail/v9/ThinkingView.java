package com.mathsolvenow.panda.ui.detail.v9;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.blankj.utilcode.util.StringUtils;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.mathsolvenow.libbase.ext.util.CommonExtKt;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.util.AppearanceManager;
import com.mathsolvenow.panda.app.util.TeXViewPreloader;
import com.mathsolvenow.panda.app.util.TeXViewV3;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.LayoutThinkingViewBinding;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ThinkingView.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0003\n\u0002\b\u0007*\u0004\u009c\u0001\u009f\u0001\u0018\u00002\u00020\u0001:\u0004£\u0001¤\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0019J)\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010!J\u001f\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00062\b\b\u0002\u0010$\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\f2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010\u0019J\u0015\u0010*\u001a\u00020\f2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010!J\u000f\u0010-\u001a\u00020\fH\u0014¢\u0006\u0004\b-\u0010!J\u000f\u0010.\u001a\u00020\fH\u0014¢\u0006\u0004\b.\u0010!J\r\u0010/\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u00100J\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u0010!J\u000f\u00103\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u0010!J\u000f\u00104\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u0010!J\u000f\u00105\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010!J\u000f\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b6\u0010!J\u000f\u00107\u001a\u00020\fH\u0002¢\u0006\u0004\b7\u0010!J\u0017\u00108\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b8\u0010\u0019J\u000f\u00109\u001a\u00020\fH\u0002¢\u0006\u0004\b9\u0010!J\u000f\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010!J\u000f\u0010;\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010!J'\u0010@\u001a\u00020\f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\f0<2\b\b\u0002\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010!J\u000f\u0010C\u001a\u00020\fH\u0002¢\u0006\u0004\bC\u0010!J!\u0010G\u001a\u00020\f2\u0006\u0010E\u001a\u00020D2\b\b\u0002\u0010F\u001a\u00020\u0012H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\f2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\f2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020\fH\u0002¢\u0006\u0004\bL\u0010!J\u000f\u0010M\u001a\u00020\fH\u0002¢\u0006\u0004\bM\u0010!J\u000f\u0010N\u001a\u00020\fH\u0002¢\u0006\u0004\bN\u0010!J\u000f\u0010O\u001a\u00020\fH\u0002¢\u0006\u0004\bO\u0010!J\u000f\u0010P\u001a\u00020\fH\u0002¢\u0006\u0004\bP\u0010!J\u000f\u0010Q\u001a\u00020\fH\u0002¢\u0006\u0004\bQ\u0010!J\u000f\u0010R\u001a\u00020\fH\u0002¢\u0006\u0004\bR\u0010!J\u000f\u0010S\u001a\u00020\fH\u0002¢\u0006\u0004\bS\u0010!J\u0017\u0010T\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\fH\u0002¢\u0006\u0004\bV\u0010!J\u000f\u0010W\u001a\u00020\fH\u0002¢\u0006\u0004\bW\u0010!J\u000f\u0010X\u001a\u00020\fH\u0002¢\u0006\u0004\bX\u0010!J\u000f\u0010Y\u001a\u00020\fH\u0002¢\u0006\u0004\bY\u0010!J\u000f\u0010Z\u001a\u00020\fH\u0002¢\u0006\u0004\bZ\u0010!J\u000f\u0010[\u001a\u00020\fH\u0002¢\u0006\u0004\b[\u0010!J\u000f\u0010\\\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\\\u0010\u0014J\u000f\u0010]\u001a\u00020\fH\u0002¢\u0006\u0004\b]\u0010!J!\u0010`\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u00162\b\b\u0002\u0010_\u001a\u00020\u0012H\u0002¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\fH\u0002¢\u0006\u0004\bb\u0010!J\u000f\u0010c\u001a\u00020\fH\u0002¢\u0006\u0004\bc\u0010!J\u000f\u0010d\u001a\u00020\fH\u0002¢\u0006\u0004\bd\u0010!R\u0014\u0010g\u001a\u00020\u00168\u0002X\u0082D¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010fR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010q\u001a\u0004\u0018\u00010n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010t\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010w\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010|\u001a\u00060xj\u0002`y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010\u007f\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0081\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u00105R\u001b\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bV\u0010\u0083\u0001R\u0015\u0010\u0085\u0001\u001a\u00020>8\u0002X\u0082D¢\u0006\u0006\n\u0004\bS\u0010\\R&\u0010\u0089\u0001\u001a\u0012\u0012\r\u0012\u000b \u0087\u0001*\u0004\u0018\u00010\u00160\u00160\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u0088\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00105R\u0015\u0010\u008b\u0001\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\bN\u00105R\u0015\u0010\u008c\u0001\u001a\u00020>8\u0002X\u0082D¢\u0006\u0006\n\u0004\bO\u0010\\R\u0017\u0010\u008d\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00105R\u0017\u0010\u008e\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00105R\u0017\u0010\u0091\u0001\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0090\u0001R\u0017\u0010\u0092\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010]R\u0017\u0010\u0093\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010]R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0099\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010]R\u0019\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010fR\u0015\u0010\u009b\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00105R\u0017\u0010\u009e\u0001\u001a\u00030\u009c\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u009d\u0001R\u0018\u0010¢\u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnScrollEnabledChangeListener;", "listener", "", "setOnScrollEnabledChangeListener", "(Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnScrollEnabledChangeListener;)V", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnExpandStateChangeListener;", "setOnExpandStateChangeListener", "(Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnExpandStateChangeListener;)V", "", "isExpanded", "()Z", "isThinkingCompleted", "", "answerDisplayModel", "setAnswerDisplayModel", "(Ljava/lang/String;)V", "content", "appendContent", "setFinishedState", "isHistory", "updateContent", "(Ljava/lang/String;ZZ)V", "onUserExpandRequest", "()V", "onUserCollapseRequest", "maxHeightValue", "isFinish", "initThinkData", "(IZ)V", CampaignEx.JSON_KEY_TITLE, "setTitle", "seconds", "setThinkingTime", "(I)V", "clearContent", "onAttachedToWindow", "onDetachedFromWindow", "onSolvingCompleteEvent", "()I", "getThinkingTime", "showWaitState", "t", "s", "I", "C", "V", "W", "U", "A", "B", "Lkotlin/Function0;", "onComplete", "", "maxWaitTime", "a0", "(Lkotlin/jvm/functions/Function0;J)V", "G", "H", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingStatus;", "state", "force", "E", "(Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingStatus;Z)V", "x", "(Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingStatus;)V", "y", CampaignEx.JSON_KEY_AD_R, "m", "n", "o", TtmlNode.TAG_P, CampaignEx.JSON_KEY_AD_Q, "K", CampaignEx.JSON_KEY_AD_K, "w", "(I)I", "j", "l", "P", "S", "Q", "T", "J", "Z", MimeTypes.BASE_TYPE_TEXT, "animate", "X", "(Ljava/lang/String;Z)V", "O", "R", "M", "a", "Ljava/lang/String;", "TAG", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "contentId", "Lcom/mathsolvenow/panda/databinding/LayoutThinkingViewBinding;", "c", "Lcom/mathsolvenow/panda/databinding/LayoutThinkingViewBinding;", "binding", "Lcom/mathsolvenow/panda/app/util/TeXViewV3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/mathsolvenow/panda/app/util/TeXViewV3;", "texViewThinking", "e", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnScrollEnabledChangeListener;", "scrollEnabledChangeListener", "f", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnExpandStateChangeListener;", "expandStateChangeListener", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "g", "Ljava/lang/StringBuilder;", "currentContent", "h", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingStatus;", "thinkingStatus", "i", "lastSentLength", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "pendingRenderRunnable", "renderDebounceDelay", "", "kotlin.jvm.PlatformType", "Ljava/util/List;", "titleList", "layoutMaxHeight", "halfScreenTexHeightDp", "titleTickerInterval", "tickerIndex", "elapsedSeconds", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainHandler", "tickerRunning", "timerRunning", "Landroid/animation/ObjectAnimator;", "u", "Landroid/animation/ObjectAnimator;", "rotateAnimator", "v", "isMultiModelThinkingTitle", "thinkingTitleLottieAsset", "expandedScrollDeltaPx", "com/mathsolvenow/panda/ui/detail/v9/ThinkingView$tickerRunnable$1", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$tickerRunnable$1;", "tickerRunnable", "com/mathsolvenow/panda/ui/detail/v9/ThinkingView$timerRunnable$1", "z", "Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$timerRunnable$1;", "timerRunnable", "OnScrollEnabledChangeListener", "OnExpandStateChangeListener", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThinkingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThinkingView.kt\ncom/mathsolvenow/panda/ui/detail/v9/ThinkingView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,1129:1\n1#2:1130\n296#3:1131\n*S KotlinDebug\n*F\n+ 1 ThinkingView.kt\ncom/mathsolvenow/panda/ui/detail/v9/ThinkingView\n*L\n366#1:1131\n*E\n"})
public final class ThinkingView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String contentId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LayoutThinkingViewBinding binding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public TeXViewV3 texViewThinking;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public OnScrollEnabledChangeListener scrollEnabledChangeListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public OnExpandStateChangeListener expandStateChangeListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public StringBuilder currentContent;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public ThinkingStatus thinkingStatus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int lastSentLength;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Runnable pendingRenderRunnable;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final long renderDebounceDelay;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final List<String> titleList;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int layoutMaxHeight;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int halfScreenTexHeightDp;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final long titleTickerInterval;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public int tickerIndex;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public int elapsedSeconds;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public boolean tickerRunning;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public boolean timerRunning;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @Nullable
    public ObjectAnimator rotateAnimator;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public boolean isMultiModelThinkingTitle;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String thinkingTitleLottieAsset;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int expandedScrollDeltaPx;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final ThinkingView$tickerRunnable$1 tickerRunnable;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final ThinkingView$timerRunnable$1 timerRunnable;

    /* JADX INFO: compiled from: ThinkingView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnExpandStateChangeListener;", "", "onExpandStateChanged", "", "isExpanded", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnExpandStateChangeListener {
        void onExpandStateChanged(boolean isExpanded);
    }

    /* JADX INFO: compiled from: ThinkingView.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/ThinkingView$OnScrollEnabledChangeListener;", "", "onScrollEnabledChanged", "", "enabled", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnScrollEnabledChangeListener {
        void onScrollEnabledChanged(boolean enabled);
    }

    /* JADX INFO: compiled from: ThinkingView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThinkingStatus.values().length];
            try {
                iArr[ThinkingStatus.Thinking_Expanded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThinkingStatus.Thinking_Finish.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThinkingStatus.Thinking_Finished_Expanded.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ThinkingStatus.Finished_Expanded.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ThinkingStatus.Thinking_Finished_Closed.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ThinkingStatus.Finished_Closed.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ThinkingStatus.Thinking_Closed.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ThinkingStatus.Wait.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThinkingView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void D(ThinkingView thinkingView) {
        thinkingView.V();
        thinkingView.pendingRenderRunnable = null;
    }

    public static /* synthetic */ void F(ThinkingView thinkingView, ThinkingStatus thinkingStatus, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        thinkingView.E(thinkingStatus, z);
    }

    public static final Unit L(ThinkingView thinkingView, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        thinkingView.onUserCollapseRequest();
        return Unit.INSTANCE;
    }

    public static final void N(ThinkingView thinkingView) {
        TeXViewV3 teXViewV3 = thinkingView.texViewThinking;
        Integer numValueOf = teXViewV3 != null ? Integer.valueOf(teXViewV3.getContentHeight()) : null;
        LogUtils.INSTANCE.debugInfo(thinkingView.TAG, "smoothScrollToBottom fullContentHeight:" + numValueOf);
        TeXViewV3 teXViewV4 = thinkingView.texViewThinking;
        Float fValueOf = teXViewV4 != null ? Float.valueOf(teXViewV4.getScale()) : null;
        if (fValueOf == null || numValueOf == null) {
            return;
        }
        int iIntValue = (int) (numValueOf.intValue() * fValueOf.floatValue());
        TeXViewV3 teXViewV5 = thinkingView.texViewThinking;
        if (teXViewV5 != null) {
            teXViewV5.scrollTo(0, iIntValue);
        }
    }

    public static /* synthetic */ void Y(ThinkingView thinkingView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        thinkingView.X(str, z);
    }

    public static final void b0(final long j, final ThinkingView thinkingView, final long j2, final Function0<Unit> function0) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        TeXViewV3 teXViewV3 = thinkingView.texViewThinking;
        if (Intrinsics.areEqual(teXViewV3 != null ? Boolean.valueOf(teXViewV3.getIsTypingRendering()) : null, Boolean.FALSE) || jCurrentTimeMillis >= j2) {
            function0.invoke();
        } else {
            thinkingView.mainHandler.postDelayed(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.q4
                @Override // java.lang.Runnable
                public final void run() {
                    ThinkingView.c0(j, thinkingView, j2, function0);
                }
            }, 50L);
        }
    }

    public static final void c0(long j, ThinkingView thinkingView, long j2, Function0 function0) {
        b0(j, thinkingView, j2, function0);
    }

    public static /* synthetic */ void d0(ThinkingView thinkingView, Function0 function0, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 3000;
        }
        thinkingView.a0(function0, j);
    }

    public static /* synthetic */ void initThinkData$default(ThinkingView thinkingView, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        thinkingView.initThinkData(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setTeXExpandedHeight$lambda$13(ThinkingView thinkingView) {
        ViewGroup.LayoutParams layoutParams = thinkingView.binding.texViewThinkingContainer.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = CommonExtKt.dp2px((View) thinkingView, thinkingView.layoutMaxHeight) - thinkingView.binding.layoutThinkingTitle.getMeasuredHeight();
        }
        thinkingView.binding.texViewThinkingContainer.setLayoutParams(layoutParams);
        LogUtils.INSTANCE.debugInfo(thinkingView.TAG, "流式展开状态时高度: " + thinkingView.layoutMaxHeight + " ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setTeXThinkingCloseHeight$lambda$14(ThinkingView thinkingView) {
        ViewGroup.LayoutParams layoutParams = thinkingView.binding.texViewThinkingContainer.getLayoutParams();
        layoutParams.height = CommonExtKt.dp2px((View) thinkingView, thinkingView.halfScreenTexHeightDp);
        thinkingView.binding.texViewThinkingContainer.setLayoutParams(layoutParams);
        LogUtils.INSTANCE.debugInfo(thinkingView.TAG, "设置流式折叠状态时高度: " + thinkingView.halfScreenTexHeightDp + "dp ");
    }

    public static final void u(ThinkingView thinkingView, View view) {
        thinkingView.U();
    }

    public static /* synthetic */ void updateContent$default(ThinkingView thinkingView, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        thinkingView.updateContent(str, z, z2);
    }

    public static final void v(ThinkingView thinkingView, View view) {
        thinkingView.onUserCollapseRequest();
    }

    public static final Unit z(ThinkingView thinkingView) {
        ThinkingStatus thinkingStatus;
        int i = WhenMappings.$EnumSwitchMapping$0[thinkingView.thinkingStatus.ordinal()];
        if (i == 1) {
            F(thinkingView, ThinkingStatus.Thinking_Finish, false, 2, null);
        } else if (i == 3) {
            F(thinkingView, ThinkingStatus.Thinking_Finished_Expanded, false, 2, null);
        } else if (i != 7) {
            ThinkingStatus thinkingStatus2 = thinkingView.thinkingStatus;
            if (thinkingStatus2 != ThinkingStatus.Thinking_Finish && thinkingStatus2 != (thinkingStatus = ThinkingStatus.Thinking_Finished_Closed)) {
                F(thinkingView, thinkingStatus, false, 2, null);
            }
        } else {
            F(thinkingView, ThinkingStatus.Thinking_Finished_Closed, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    public final void A() {
        try {
            Runnable runnable = this.pendingRenderRunnable;
            if (runnable != null) {
                this.mainHandler.removeCallbacks(runnable);
                this.pendingRenderRunnable = null;
            }
            TeXViewV3 teXViewV3 = this.texViewThinking;
            if (teXViewV3 != null) {
                teXViewV3.onFragmentPause();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "暂停ThinkingView的WebView");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "暂停WebView失败: " + e.getMessage());
        }
    }

    public final void B() {
        try {
            TeXViewV3 teXViewV3 = this.texViewThinking;
            if (teXViewV3 != null) {
                teXViewV3.onFragmentResume();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "恢复ThinkingView的WebView");
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "恢复WebView失败: " + e.getMessage());
        }
    }

    public final void C() {
        Runnable runnable = this.pendingRenderRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.r4
            @Override // java.lang.Runnable
            public final void run() {
                ThinkingView.D(this.a);
            }
        };
        this.pendingRenderRunnable = runnable2;
        this.mainHandler.postDelayed(runnable2, this.renderDebounceDelay);
    }

    public final void E(ThinkingStatus state, boolean force) {
        if (force || this.thinkingStatus != state) {
            this.thinkingStatus = state;
            switch (WhenMappings.$EnumSwitchMapping$0[state.ordinal()]) {
                case 1:
                    n();
                    break;
                case 2:
                    o();
                    break;
                case 3:
                    q();
                    break;
                case 4:
                    l();
                    break;
                case 5:
                    p();
                    break;
                case 6:
                    j();
                    break;
                case 7:
                    m();
                    break;
                case 8:
                    r();
                    break;
            }
            Z();
            y(state);
            x(state);
            LogUtils.INSTANCE.debugInfo(this.TAG, "Thinking状态切换为: " + state);
        }
    }

    public final void G() {
        if (this.layoutMaxHeight > 0) {
            this.binding.layoutShowAnswer.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.p4
                @Override // java.lang.Runnable
                public final void run() {
                    ThinkingView.setTeXExpandedHeight$lambda$13(this.a);
                }
            });
        }
    }

    public final void H() {
        if (this.layoutMaxHeight > 0) {
            this.binding.layoutShowAnswer.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.s4
                @Override // java.lang.Runnable
                public final void run() {
                    ThinkingView.setTeXThinkingCloseHeight$lambda$14(this.a);
                }
            });
        }
    }

    public final void I() {
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.setCallback(new TeXViewV3.Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.ThinkingView$setupTeXViewV3Callback$1
                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onHeightChange(int i) {
                    TeXViewV3.Callback.DefaultImpls.onHeightChange(this, i);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onPageFinished() {
                    TeXViewV3.Callback.DefaultImpls.onPageFinished(this);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onReAnswerClick() {
                    TeXViewV3.Callback.DefaultImpls.onReAnswerClick(this);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onReady() {
                    TeXViewV3.Callback.DefaultImpls.onReady(this);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onScrollBoundaryChanged(boolean isAtTop, boolean isAtBottom) {
                    TeXViewV3 teXViewV4;
                    if (this.a.thinkingStatus != ThinkingStatus.Thinking_Expanded || !isAtBottom || (teXViewV4 = this.a.texViewThinking) == null || teXViewV4.getAutoScrollEnabled()) {
                        return;
                    }
                    TeXViewV3 teXViewV5 = this.a.texViewThinking;
                    if (teXViewV5 != null) {
                        teXViewV5.resetAutoScroll();
                    }
                    LogUtils.INSTANCE.debugInfo(this.a.TAG, "用户滚动到底部，恢复自动滚动");
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onStepAsk(String str, String str2, String str3, String str4, int i) {
                    TeXViewV3.Callback.DefaultImpls.onStepAsk(this, str, str2, str3, str4, i);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onStepAskClick(String str, String str2, String str3) {
                    TeXViewV3.Callback.DefaultImpls.onStepAskClick(this, str, str2, str3);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onStepComplete() {
                    TeXViewV3.Callback.DefaultImpls.onStepComplete(this);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onTypingComplete() {
                    TeXViewV3.Callback.DefaultImpls.onTypingComplete(this);
                }

                @Override // com.mathsolvenow.panda.app.util.TeXViewV3.Callback
                public void onUserScrollContent() {
                    if (this.a.thinkingStatus == ThinkingStatus.Thinking_Closed) {
                        this.a.onUserExpandRequest();
                        LogUtils.INSTANCE.debugInfo(this.a.TAG, "用户滑动内容，自动展开");
                    }
                }
            });
        }
    }

    public final boolean J() {
        return this.isMultiModelThinkingTitle && SetsKt.setOf(new ThinkingStatus[]{ThinkingStatus.Wait, ThinkingStatus.Thinking_Closed, ThinkingStatus.Thinking_Expanded}).contains(this.thinkingStatus);
    }

    public final void K() {
        this.binding.layoutShowAnswer.setVisibility(0);
        ShapeLinearLayout shapeLinearLayout = this.binding.layoutShowAnswer;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "layoutShowAnswer");
        ViewExtKt.clickNoRepeat$default(shapeLinearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.o4
            public final Object invoke(Object obj) {
                return ThinkingView.L(this.a, (View) obj);
            }
        }, 1, null);
    }

    public final void M() {
        TeXViewV3 teXViewV3;
        TeXViewV3 teXViewV4 = this.texViewThinking;
        if (teXViewV4 == null || !teXViewV4.getAutoScrollEnabled() || (teXViewV3 = this.texViewThinking) == null) {
            return;
        }
        teXViewV3.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.t4
            @Override // java.lang.Runnable
            public final void run() {
                ThinkingView.N(this.a);
            }
        });
    }

    public final void O() {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2 = this.rotateAnimator;
        if (objectAnimator2 != null) {
            if ((objectAnimator2 == null || !objectAnimator2.isRunning()) && (objectAnimator = this.rotateAnimator) != null) {
                objectAnimator.start();
                return;
            }
            return;
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "开启动画：startIconRotate");
        if (this.rotateAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.binding.ivThinkingIcon, (Property<AppCompatImageView, Float>) View.ROTATION, 0.0f, 360.0f);
            objectAnimatorOfFloat.setDuration(1200L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            this.rotateAnimator = objectAnimatorOfFloat;
        }
        ObjectAnimator objectAnimator3 = this.rotateAnimator;
        if (objectAnimator3 != null) {
            objectAnimator3.start();
        }
    }

    public final void P() {
        if (this.tickerRunning || this.titleList.isEmpty()) {
            return;
        }
        this.tickerRunning = true;
        this.mainHandler.postDelayed(this.tickerRunnable, this.titleTickerInterval);
    }

    public final void Q() {
        if (this.timerRunning) {
            return;
        }
        this.timerRunning = true;
        this.mainHandler.postDelayed(this.timerRunnable, 1000L);
    }

    public final void R() {
        LogUtils.INSTANCE.debugInfo(this.TAG, "关闭动画：stopIconRotate");
        ObjectAnimator objectAnimator = this.rotateAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.binding.ivThinkingIcon.setRotation(0.0f);
    }

    public final void S() {
        if (this.tickerRunning) {
            this.tickerRunning = false;
            LogUtils.INSTANCE.debugInfo(this.TAG, "关闭title动画：stopThinkingTicker");
            this.mainHandler.removeCallbacks(this.tickerRunnable);
        }
    }

    public final void T() {
        if (this.timerRunning) {
            this.timerRunning = false;
            this.mainHandler.removeCallbacks(this.timerRunnable);
        }
    }

    public final void U() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                onUserCollapseRequest();
                break;
            case 5:
            case 6:
            case 7:
                onUserExpandRequest();
                break;
        }
    }

    public final void V() {
        String string = this.currentContent.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int length = string.length();
        if (length > this.lastSentLength) {
            TeXViewV3 teXViewV3 = this.texViewThinking;
            if (teXViewV3 != null) {
                TeXViewV3.renderMarkdownThinking$default(teXViewV3, string, false, 2, null);
            }
            this.lastSentLength = length;
            M();
            LogUtils.INSTANCE.debugInfo(this.TAG, "🎨 markdown 全量更新: totalLength=" + length);
        }
    }

    public final void W(String content) {
        this.lastSentLength = 0;
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.scrollTo(0, 0);
        }
        TeXViewV3 teXViewV4 = this.texViewThinking;
        if (teXViewV4 != null) {
            teXViewV4.renderMarkdownThinking(content, true);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "完整渲染（历史记录）: contentLength=" + content.length());
    }

    public final void X(String text, boolean animate) {
        if (text.length() == 0) {
            return;
        }
        Z();
        if (J()) {
            this.binding.tvThinkingTitle.setText(text);
            return;
        }
        if (!animate) {
            this.binding.tvThinkingTitle.setText(text);
            return;
        }
        this.binding.tvThinkingTitle.animate().cancel();
        Integer numValueOf = Integer.valueOf(this.binding.tvThinkingTitle.getHeight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        this.binding.tvThinkingTitle.setTranslationY(numValueOf != null ? numValueOf.intValue() : 20.0f);
        this.binding.tvThinkingTitle.setAlpha(0.0f);
        this.binding.tvThinkingTitle.setText(text);
        this.binding.tvThinkingTitle.animate().translationY(0.0f).alpha(1.0f).setDuration(260L).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z() {
        if (!J()) {
            this.binding.lottieThinkingTitle.cancelAnimation();
            this.binding.lottieThinkingTitle.setVisibility(8);
            this.binding.tvThinkingTitle.setVisibility(0);
            return;
        }
        AppearanceManager appearanceManager = AppearanceManager.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str = "flutter_tex/js/Shared/mathpix/thinking_content_multimodel_" + (appearanceManager.isDarkMode(context) ? "dark" : "light") + ".json";
        if (!Intrinsics.areEqual(this.thinkingTitleLottieAsset, str)) {
            try {
                this.binding.lottieThinkingTitle.setAnimation(str);
                this.binding.lottieThinkingTitle.setRepeatCount(-1);
                this.thinkingTitleLottieAsset = str;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "设置 MultiModel Thinking 标题 Lottie 失败: " + e.getMessage());
                this.binding.lottieThinkingTitle.setVisibility(8);
                this.binding.tvThinkingTitle.setVisibility(0);
                return;
            }
        }
        this.binding.tvThinkingTitle.setVisibility(8);
        this.binding.lottieThinkingTitle.setVisibility(0);
        if (this.binding.lottieThinkingTitle.isAnimating()) {
            return;
        }
        this.binding.lottieThinkingTitle.playAnimation();
    }

    public final void a0(Function0<Unit> onComplete, long maxWaitTime) {
        b0(System.currentTimeMillis(), this, maxWaitTime, onComplete);
    }

    public final void appendContent(@NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (TextUtils.isEmpty(content)) {
            return;
        }
        this.currentContent.append(content);
        if (this.thinkingStatus == ThinkingStatus.Wait) {
            F(this, ThinkingStatus.Thinking_Closed, false, 2, null);
        } else if (!this.timerRunning && CollectionsKt.listOf(new ThinkingStatus[]{ThinkingStatus.Thinking_Closed, ThinkingStatus.Thinking_Expanded}).contains(this.thinkingStatus)) {
            Q();
            LogUtils.INSTANCE.debugInfo(this.TAG, "appendContent: 启动计时器，当前状态=" + this.thinkingStatus + ", elapsedSeconds=" + this.elapsedSeconds);
        }
        C();
        LogUtils.INSTANCE.debugInfo(this.TAG, "追加Thinking内容: totalLength=" + this.currentContent.length());
    }

    public final void clearContent() {
        StringsKt.clear(this.currentContent);
        this.lastSentLength = 0;
        B();
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.clear();
        }
        S();
        T();
        R();
        Runnable runnable = this.pendingRenderRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
            this.pendingRenderRunnable = null;
        }
        E(ThinkingStatus.Wait, true);
    }

    /* JADX INFO: renamed from: getThinkingTime, reason: from getter */
    public final int getElapsedSeconds() {
        return this.elapsedSeconds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void initThinkData(int maxHeightValue, boolean isFinish) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(this.TAG, "初始化ThinkingView 最大高度限制: " + maxHeightValue + ", isFinish=" + isFinish + ",curState: " + this.thinkingStatus);
        if (maxHeightValue > 0) {
            this.layoutMaxHeight = RangesKt.coerceAtLeast(CommonExtKt.px2dp((View) this, maxHeightValue) - 40, 120);
            if (isExpanded()) {
                G();
            }
        }
        if (!isFinish && this.currentContent.length() <= 0) {
            E(ThinkingStatus.Wait, true);
            return;
        }
        logUtils.debugInfo(this.TAG, "已有内容或已完成，不重置状态: currentContentLength=" + this.currentContent.length() + ", currentStatus=" + this.thinkingStatus);
    }

    public final boolean isExpanded() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    public final boolean isThinkingCompleted() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()];
        return i == 2 || i == 3 || i == 4 || i == 5 || i == 6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        this.binding.layoutThinkingContent.setVisibility(8);
        this.binding.layoutShowAnswer.setVisibility(8);
        this.binding.tvSeeAll.setVisibility(0);
        this.binding.tvSeeAll.setText(getContext().getString(R.string.see_all));
        this.binding.viewGradientMask.setVisibility(8);
        this.binding.ivCollapse.setVisibility(8);
        S();
        T();
        R();
        this.binding.ivThinkingIcon.setImageResource(R.mipmap.icon_thinking_finish);
        String string = StringUtils.getString(R.string.tap_to_read_thoughts);
        Intrinsics.checkNotNull(string);
        X(string, false);
    }

    public final void k() {
        S();
        T();
        R();
        this.binding.ivThinkingIcon.setImageResource(R.mipmap.icon_thinking_finish);
        String string = StringUtils.getString(R.string.thought_for, new Object[]{Integer.valueOf(w(this.elapsedSeconds))});
        Intrinsics.checkNotNull(string);
        X(string, false);
    }

    public final void l() {
        n();
        S();
        T();
        R();
        this.binding.ivThinkingIcon.setImageResource(R.mipmap.icon_thinking_finish);
        String string = StringUtils.getString(R.string.tap_to_read_thoughts);
        Intrinsics.checkNotNull(string);
        X(string, false);
        B();
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m() {
        this.binding.layoutThinkingContent.setVisibility(0);
        this.binding.layoutShowAnswer.setVisibility(8);
        this.binding.tvSeeAll.setVisibility(0);
        this.binding.tvSeeAll.setText(getContext().getString(R.string.see_all));
        this.binding.ivCollapse.setVisibility(8);
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.resetAutoScroll();
        }
        H();
        if (!this.timerRunning) {
            Q();
            LogUtils.INSTANCE.debugInfo(this.TAG, "applyThinkingClosedState: 启动计时器, elapsedSeconds=" + this.elapsedSeconds);
        }
        if (!this.tickerRunning) {
            P();
        }
        ObjectAnimator objectAnimator = this.rotateAnimator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            O();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n() {
        this.binding.layoutThinkingContent.setVisibility(0);
        this.binding.layoutShowAnswer.setVisibility(8);
        this.binding.tvSeeAll.setVisibility(0);
        this.binding.tvSeeAll.setText(getContext().getString(R.string.less));
        this.binding.ivCollapse.setVisibility(0);
        this.binding.viewGradientMask.setVisibility(0);
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.resetAutoScroll();
        }
        G();
        if (!this.timerRunning) {
            Q();
            LogUtils.INSTANCE.debugInfo(this.TAG, "applyThinkingExpandedState: 启动计时器, elapsedSeconds=" + this.elapsedSeconds);
        }
        if (!this.tickerRunning) {
            P();
        }
        ObjectAnimator objectAnimator = this.rotateAnimator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            O();
        }
    }

    public final void o() {
        n();
        k();
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(this.TAG, "onAttachedToWindow");
        int i = WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()];
        if (i != 1 && i != 7) {
            if (i != 8) {
                return;
            }
            ObjectAnimator objectAnimator = this.rotateAnimator;
            if (objectAnimator == null || !objectAnimator.isRunning()) {
                O();
            }
            if (!this.tickerRunning) {
                P();
            }
            if (!this.timerRunning) {
                Q();
            }
            logUtils.debugInfo(this.TAG, "onAttachedToWindow: 恢复 Wait 状态的动画和定时器");
            return;
        }
        ObjectAnimator objectAnimator2 = this.rotateAnimator;
        if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
            O();
        }
        if (!this.tickerRunning) {
            P();
        }
        if (!this.timerRunning) {
            Q();
        }
        logUtils.debugInfo(this.TAG, "onAttachedToWindow: 恢复 Thinking 状态的动画和定时器, status=" + this.thinkingStatus);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        LogUtils.INSTANCE.debugInfo(this.TAG, "onDetachedFromWindow");
        S();
        T();
        R();
        this.mainHandler.removeCallbacksAndMessages(null);
    }

    public final int onSolvingCompleteEvent() {
        int i = this.elapsedSeconds;
        int iW = w(i);
        LogUtils.INSTANCE.debugInfo(this.TAG, "think完成, thinking时间: raw=" + i + "秒, display=" + iW + "秒");
        Runnable runnable = this.pendingRenderRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
            V();
            this.pendingRenderRunnable = null;
        }
        d0(this, new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.n4
            public final Object invoke() {
                return ThinkingView.z(this.a);
            }
        }, 0L, 2, null);
        return iW;
    }

    public final void onUserCollapseRequest() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()];
        if (i == 1) {
            F(this, ThinkingStatus.Thinking_Closed, false, 2, null);
            return;
        }
        if (i == 2 || i == 3) {
            F(this, ThinkingStatus.Thinking_Finished_Closed, false, 2, null);
        } else {
            if (i != 4) {
                return;
            }
            F(this, ThinkingStatus.Finished_Closed, false, 2, null);
        }
    }

    public final void onUserExpandRequest() {
        int i = WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()];
        if (i == 5) {
            F(this, ThinkingStatus.Thinking_Finished_Expanded, false, 2, null);
        } else if (i == 6) {
            F(this, ThinkingStatus.Finished_Expanded, false, 2, null);
        } else {
            if (i != 7) {
                return;
            }
            F(this, ThinkingStatus.Thinking_Expanded, false, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        this.binding.layoutThinkingContent.setVisibility(8);
        this.binding.layoutShowAnswer.setVisibility(8);
        this.binding.tvSeeAll.setVisibility(0);
        this.binding.tvSeeAll.setText(getContext().getString(R.string.see_all));
        this.binding.viewGradientMask.setVisibility(8);
        this.binding.ivCollapse.setVisibility(8);
        k();
        A();
    }

    public final void q() {
        n();
        k();
        B();
        K();
    }

    public final void r() {
        this.binding.layoutThinkingContent.setVisibility(8);
        this.binding.layoutShowAnswer.setVisibility(8);
        this.binding.tvSeeAll.setVisibility(8);
        this.binding.viewGradientMask.setVisibility(8);
        this.binding.ivCollapse.setVisibility(8);
        this.binding.ivThinkingIcon.setImageResource(R.mipmap.icon_thinking_loading);
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.resetAutoScroll();
        }
        this.elapsedSeconds = 0;
        this.tickerIndex = 0;
        String str = (String) CollectionsKt.firstOrNull(this.titleList);
        if (str == null) {
            str = "";
        }
        X(str, false);
        O();
        P();
        Q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        View preloadedWebView;
        TeXViewV3 teXViewV3;
        TeXViewV3 teXViewV4 = null;
        try {
            try {
                TeXViewPreloader teXViewPreloader = TeXViewPreloader.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                preloadedWebView = teXViewPreloader.getPreloadedWebView(context, TeXViewPreloader.TeXViewType.V3);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "❌ 初始化 TeXViewV3 失败: " + e.getMessage());
                try {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    TeXViewV3 teXViewV5 = new TeXViewV3(context2, null, 0, 6, null);
                    this.binding.texViewThinkingContainer.addView(teXViewV5);
                    teXViewV4 = teXViewV5;
                } catch (Exception e2) {
                    LogUtils.INSTANCE.debugInfo(this.TAG, "❌ 降级创建 WebView 也失败: " + e2.getMessage());
                }
                this.texViewThinking = teXViewV4;
                return;
            }
        } catch (Exception e3) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "获取预加载 WebView 失败: " + e3.getMessage());
            preloadedWebView = null;
        }
        if (preloadedWebView == null || !(preloadedWebView instanceof TeXViewV3)) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "⚠️ 预加载的 TeXViewV3 不可用，创建新实例");
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            teXViewV3 = new TeXViewV3(context3, null, 0, 6, null);
            this.binding.texViewThinkingContainer.addView(teXViewV3);
        } else {
            LogUtils.INSTANCE.debugInfo(this.TAG, "✅ 使用预加载的 TeXViewV3");
            this.binding.texViewThinkingContainer.addView((TeXViewV3) preloadedWebView);
            teXViewV3 = (TeXViewV3) preloadedWebView;
        }
        this.texViewThinking = teXViewV3;
    }

    public final void setAnswerDisplayModel(@Nullable String answerDisplayModel) {
        boolean zIsMultiModel = MoreAIType.INSTANCE.isMultiModel(answerDisplayModel);
        if (this.isMultiModelThinkingTitle == zIsMultiModel) {
            Z();
            return;
        }
        this.isMultiModelThinkingTitle = zIsMultiModel;
        this.thinkingTitleLottieAsset = null;
        Z();
    }

    public final void setOnExpandStateChangeListener(@NotNull OnExpandStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.expandStateChangeListener = listener;
    }

    public final void setOnScrollEnabledChangeListener(@NotNull OnScrollEnabledChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.scrollEnabledChangeListener = listener;
    }

    public final void setThinkingTime(int seconds) {
        this.binding.tvThinkingTitle.setText("Thought for " + w(seconds) + "s");
    }

    public final void setTitle(@NotNull String title) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        this.binding.tvThinkingTitle.setText(title);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showWaitState() {
        switch (WhenMappings.$EnumSwitchMapping$0[this.thinkingStatus.ordinal()]) {
            case 1:
            case 7:
                if (isAttachedToWindow()) {
                    ObjectAnimator objectAnimator = this.rotateAnimator;
                    if (objectAnimator == null || !objectAnimator.isRunning()) {
                        LogUtils.INSTANCE.debugInfo(this.TAG, "showWaitState: 当前是思考进行中状态，恢复动画和定时器: " + this.thinkingStatus);
                        O();
                    }
                    if (!this.tickerRunning) {
                        LogUtils.INSTANCE.debugInfo(this.TAG, "showWaitState: 当前是思考进行中状态，恢复动画和定时器1: " + this.thinkingStatus);
                        P();
                    }
                    if (!this.timerRunning) {
                        LogUtils.INSTANCE.debugInfo(this.TAG, "showWaitState: 当前是思考进行中状态，恢复动画和定时器2: " + this.thinkingStatus);
                        Q();
                    }
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                LogUtils.INSTANCE.debugInfo(this.TAG, "showWaitState: 当前已是展开状态、思考进行中状态或历史记录状态，不重置: " + this.thinkingStatus);
                break;
            default:
                F(this, ThinkingStatus.Wait, false, 2, null);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t() {
        s();
        this.binding.layoutThinkingTitle.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.l4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThinkingView.u(this.a, view);
            }
        });
        this.binding.tvThinkingTitle.setText(getContext().getString(R.string.extra_time_for_higher_accuracy));
        this.binding.ivCollapse.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.m4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ThinkingView.v(this.a, view);
            }
        });
        I();
        TeXViewV3 teXViewV3 = this.texViewThinking;
        if (teXViewV3 != null) {
            teXViewV3.setSelfTouchEvent(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateContent(@NotNull String content, boolean setFinishedState, boolean isHistory) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (TextUtils.isEmpty(content)) {
            return;
        }
        StringsKt.clear(this.currentContent);
        this.currentContent.append(content);
        this.lastSentLength = 0;
        if (getVisibility() == 8) {
            setVisibility(0);
        }
        W(content);
        if (setFinishedState) {
            S();
            T();
            R();
            E(isHistory ? ThinkingStatus.Finished_Closed : ThinkingStatus.Thinking_Finished_Closed, true);
        } else if (this.thinkingStatus == ThinkingStatus.Wait) {
            E(ThinkingStatus.Thinking_Closed, false);
            ObjectAnimator objectAnimator = this.rotateAnimator;
            if (objectAnimator == null || !objectAnimator.isRunning()) {
                O();
            }
            if (!this.tickerRunning) {
                P();
            }
            if (!this.timerRunning) {
                Q();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "updateContent: 从 Wait 状态转换为 Thinking_Closed，保持动画运行");
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "更新Thinking内容: length=" + content.length() + ", setFinishedState=" + setFinishedState + ", isHistory=" + isHistory);
    }

    public final int w(int seconds) {
        if (seconds <= 0) {
            return 1;
        }
        return seconds;
    }

    public final void x(ThinkingStatus state) {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        boolean z = true;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            z = false;
        }
        OnExpandStateChangeListener onExpandStateChangeListener = this.expandStateChangeListener;
        if (onExpandStateChangeListener != null) {
            onExpandStateChangeListener.onExpandStateChanged(z);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "通知展开/收起状态变化: isExpanded=" + z + ", state=" + state);
    }

    public final void y(ThinkingStatus state) {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        boolean z = (i == 1 || i == 2 || i == 3 || i == 4) ? false : true;
        OnScrollEnabledChangeListener onScrollEnabledChangeListener = this.scrollEnabledChangeListener;
        if (onScrollEnabledChangeListener != null) {
            onScrollEnabledChangeListener.onScrollEnabledChanged(z);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "通知外部ScrollView滑动状态: enabled=" + z + ", state=" + state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThinkingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ThinkingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.mathsolvenow.panda.ui.detail.v9.ThinkingView$tickerRunnable$1] */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.mathsolvenow.panda.ui.detail.v9.ThinkingView$timerRunnable$1] */
    @JvmOverloads
    public ThinkingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "ThinkingView";
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.contentId = string;
        LayoutThinkingViewBinding layoutThinkingViewBindingInflate = LayoutThinkingViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(layoutThinkingViewBindingInflate, "inflate(...)");
        this.binding = layoutThinkingViewBindingInflate;
        this.currentContent = new StringBuilder();
        this.thinkingStatus = ThinkingStatus.Wait;
        this.renderDebounceDelay = 150L;
        this.titleList = CollectionsKt.mutableListOf(new String[]{StringUtils.getString(R.string.extra_time_for_higher_accuracy), StringUtils.getString(R.string.analyzing_question_concepts), StringUtils.getString(R.string.understanding_your_question), StringUtils.getString(R.string.finding_the_best_explanations_for_you)});
        this.layoutMaxHeight = 300;
        this.halfScreenTexHeightDp = 216;
        this.titleTickerInterval = 2500L;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.expandedScrollDeltaPx = RangesKt.coerceAtLeast(CommonExtKt.dp2px((View) this, 120), 80);
        this.tickerRunnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.ThinkingView$tickerRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                if (this.a.titleList.isEmpty()) {
                    return;
                }
                ThinkingView thinkingView = this.a;
                thinkingView.tickerIndex = (thinkingView.tickerIndex + 1) % this.a.titleList.size();
                ThinkingView thinkingView2 = this.a;
                Object obj = thinkingView2.titleList.get(this.a.tickerIndex);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                ThinkingView.Y(thinkingView2, (String) obj, false, 2, null);
                this.a.mainHandler.postDelayed(this, this.a.titleTickerInterval);
            }
        };
        this.timerRunnable = new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.ThinkingView$timerRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                this.a.elapsedSeconds++;
                this.a.mainHandler.postDelayed(this, 1000L);
            }
        };
        t();
    }
}
