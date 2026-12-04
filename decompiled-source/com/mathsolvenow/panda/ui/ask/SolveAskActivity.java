package com.mathsolvenow.panda.ui.ask;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ClipboardUtils;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.flexbox.FlexboxLayout;
import com.hjq.shape.builder.ShapeDrawableBuilder;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.libbaseimpl.ext.NumberExtKt;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.helper.BaseAdHelper;
import com.mathsolvenow.panda.app.ad.helper.InterstitialFollowUpBackAdHelper;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.TeXView;
import com.mathsolvenow.panda.app.util.ThirdPartyModelUsageTracker;
import com.mathsolvenow.panda.data.model.bean.AskMsgStatus;
import com.mathsolvenow.panda.data.model.bean.MessageUiEvent;
import com.mathsolvenow.panda.data.model.entity.ConversationWithMessages;
import com.mathsolvenow.panda.data.model.entity.ProblemConversation;
import com.mathsolvenow.panda.data.model.entity.ProblemMessage;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgCommand;
import com.mathsolvenow.panda.data.model.entity.ProblemMsgType;
import com.mathsolvenow.panda.databinding.ActivitySolveAskBinding;
import com.mathsolvenow.panda.ui.view.SolvelyInputView;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveAskActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u000f\u0018\u0000 f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0005J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0005J\u001b\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0005J#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0005J\u001d\u0010+\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\b2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000bH\u0002¢\u0006\u0004\b3\u00104J\u001f\u00108\u001a\u00020\b2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u001aH\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b>\u0010=J\u000f\u0010?\u001a\u00020\bH\u0002¢\u0006\u0004\b?\u0010\u0005J\u000f\u0010@\u001a\u00020\bH\u0002¢\u0006\u0004\b@\u0010\u0005J\u000f\u0010A\u001a\u00020\bH\u0002¢\u0006\u0004\bA\u0010\u0005R\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010%R \u0010J\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002000G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0016\u0010U\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010%R\u0016\u0010W\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010%R\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010%R\u0014\u0010a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010CR\u0016\u0010c\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010CR\u0016\u0010e\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010%¨\u0006g"}, d2 = {"Lcom/mathsolvenow/panda/ui/ask/SolveAskActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/ask/SolveAskViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivitySolveAskBinding;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/os/Bundle;)V", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onStop", "onDestroy", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "k0", "", "", "", "a0", "()Ljava/util/Map;", "Lcom/mathsolvenow/panda/app/ad/AdPosition;", "adPosition", "t0", "(Lcom/mathsolvenow/panda/app/ad/AdPosition;)V", "p0", "Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;", "message", "Z", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)Ljava/util/Map;", "m0", "", "Lcom/mathsolvenow/panda/data/model/entity/ConversationWithMessages;", "conversations", "B0", "(Ljava/util/List;)V", "isLast", "P", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;Z)V", "Lcom/mathsolvenow/panda/ui/ask/ServerMessageViewHolder;", "holder", "status", "W", "(Lcom/mathsolvenow/panda/ui/ask/ServerMessageViewHolder;I)V", "", "timestamp", "content", "V", "(JLjava/lang/String;)V", "D0", "(Lcom/mathsolvenow/panda/data/model/entity/ProblemMessage;)V", "z0", "(J)V", "A0", "b0", "Y", "X", "a", "I", "renderedMessageCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "autoScrollEnabled", "", "c", "Ljava/util/Map;", "viewHolderCache", "Landroid/view/View;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/view/View;", "lastViewReload", "e", "J", "onCreateTime", "f", "startRequestTime", "g", "isReportFirstToken", "h", "isReportLastToken", "", "i", "F", "touchStartX", "j", "touchStartY", CampaignEx.JSON_KEY_AD_K, "isScrolling", "l", "SCROLL_THRESHOLD", "m", "systemBarBottom", "n", "hasRecordedFollowupUsage", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveAskActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveAskActivity.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,1047:1\n1#2:1048\n1374#3:1049\n1460#3,5:1050\n470#4:1055\n470#4:1056\n*S KotlinDebug\n*F\n+ 1 SolveAskActivity.kt\ncom/mathsolvenow/panda/ui/ask/SolveAskActivity\n*L\n425#1:1049\n425#1:1050,5\n988#1:1055\n1013#1:1056\n*E\n"})
public final class SolveAskActivity extends BaseActivity<SolveAskViewModel, ActivitySolveAskBinding> {

    @NotNull
    public static final String ASK_CONTENT = "askContent";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int FROM_HISTORY = 1;
    public static final int FROM_SOLVE = 0;

    @NotNull
    public static final String LOG_TAG = "追问";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int renderedMessageCount;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public View lastViewReload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isReportFirstToken;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean isReportLastToken;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public float touchStartX;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float touchStartY;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean isScrolling;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int systemBarBottom;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean hasRecordedFollowupUsage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean autoScrollEnabled = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<Long, ServerMessageViewHolder> viewHolderCache = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long onCreateTime = System.currentTimeMillis();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public long startRequestTime = -1;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int SCROLL_THRESHOLD = NumberExtKt.getDp(10);

    /* JADX INFO: compiled from: SolveAskActivity.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/ask/SolveAskActivity$Companion;", "", "<init>", "()V", "ASK_CONTENT", "", "FROM_SOLVE", "", "FROM_HISTORY", "LOG_TAG", "start", "", "context", "Landroid/content/Context;", "askData", "Lcom/mathsolvenow/panda/ui/ask/AskIntentData;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void start(@NotNull Context context, @NotNull AskIntentData askData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(askData, "askData");
            Intent intent = new Intent(context, (Class<?>) SolveAskActivity.class);
            intent.putExtra(SolveAskActivity.ASK_CONTENT, askData);
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: SolveAskActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProblemMsgType.values().length];
            try {
                iArr[ProblemMsgType.StepMsg.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProblemMsgType.FollowExplainStep.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProblemMsgType.InputMsg.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProblemMsgType.FastExplainMsg.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProblemMsgType.FastWrongStepMsg.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProblemMsgType.ServerMsg.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ask.SolveAskActivity$initView$3, reason: invalid class name */
    /* JADX INFO: compiled from: SolveAskActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ask.SolveAskActivity$initView$3", f = "SolveAskActivity.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AskIntentData $askData;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(AskIntentData askIntentData, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$askData = askIntentData;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SolveAskActivity.this.new AnonymousClass3(this.$askData, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<MessageUiEvent> messageUpdateFlow = ((SolveAskViewModel) SolveAskActivity.this.getMViewModel()).getMessageUpdateFlow();
                final SolveAskActivity solveAskActivity = SolveAskActivity.this;
                final AskIntentData askIntentData = this.$askData;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity.initView.3.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(MessageUiEvent messageUiEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        String name = messageUiEvent.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (!StringsKt.contains$default(name, "AppendContent", false, 2, (Object) null)) {
                            LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "局部更新的Flow：" + messageUiEvent.getClass().getName());
                        }
                        if (messageUiEvent instanceof MessageUiEvent.StartRequest) {
                            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.setRightButtonState(SolvelyInputView.RightButtonState.STOP);
                            FlexboxLayout flexboxLayout = ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutBottomFast;
                            Intrinsics.checkNotNullExpressionValue(flexboxLayout, "layoutBottomFast");
                            if (flexboxLayout.getVisibility() == 0) {
                                solveAskActivity.X();
                            }
                            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_send, solveAskActivity.Z(((MessageUiEvent.StartRequest) messageUiEvent).getMessage()));
                            solveAskActivity.startRequestTime = System.currentTimeMillis();
                            solveAskActivity.isReportFirstToken = false;
                            solveAskActivity.isReportLastToken = false;
                        } else if (messageUiEvent instanceof MessageUiEvent.AppendContent) {
                            MessageUiEvent.AppendContent appendContent = (MessageUiEvent.AppendContent) messageUiEvent;
                            solveAskActivity.V(appendContent.getMessage().getTimestamp(), appendContent.getContentChunk());
                            if (!solveAskActivity.isReportFirstToken) {
                                solveAskActivity.isReportFirstToken = true;
                                Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("time", Boxing.boxLong(System.currentTimeMillis() - solveAskActivity.startRequestTime))});
                                mapMutableMapOf.putAll(solveAskActivity.Z(appendContent.getMessage()));
                                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_First_Token_time, mapMutableMapOf);
                            }
                        } else if (messageUiEvent instanceof MessageUiEvent.StreamDone) {
                            MessageUiEvent.StreamDone streamDone = (MessageUiEvent.StreamDone) messageUiEvent;
                            solveAskActivity.A0(streamDone.getMessage().getTimestamp());
                            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.resetButtonToAutoState();
                            if (askIntentData.isStep()) {
                                solveAskActivity.Y();
                            }
                            solveAskActivity.D0(streamDone.getMessage());
                            Map<String, ? extends Object> mapZ = solveAskActivity.Z(streamDone.getMessage());
                            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                            firebaseLogger.logEvent(FirebaseEvent.Followup_Success, mapZ);
                            if (!solveAskActivity.isReportLastToken) {
                                solveAskActivity.isReportLastToken = true;
                                Map<String, ? extends Object> mapMutableMapOf2 = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("time", Boxing.boxLong(System.currentTimeMillis() - solveAskActivity.startRequestTime))});
                                mapMutableMapOf2.putAll(mapZ);
                                firebaseLogger.logEvent(FirebaseEvent.Followup_Last_Token_time, mapMutableMapOf2);
                            }
                        } else if (messageUiEvent instanceof MessageUiEvent.StreamInterrupted) {
                            MessageUiEvent.StreamInterrupted streamInterrupted = (MessageUiEvent.StreamInterrupted) messageUiEvent;
                            solveAskActivity.A0(streamInterrupted.getMessage().getTimestamp());
                            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.resetButtonToAutoState();
                            if (askIntentData.isStep()) {
                                solveAskActivity.Y();
                            }
                            Map<String, ? extends Object> mapZ2 = solveAskActivity.Z(streamInterrupted.getMessage());
                            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
                            firebaseLogger2.logEvent(FirebaseEvent.Followup_Success, mapZ2);
                            if (!solveAskActivity.isReportLastToken) {
                                solveAskActivity.isReportLastToken = true;
                                Map<String, ? extends Object> mapMutableMapOf3 = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("time", Boxing.boxLong(System.currentTimeMillis() - solveAskActivity.startRequestTime))});
                                mapMutableMapOf3.putAll(mapZ2);
                                firebaseLogger2.logEvent(FirebaseEvent.Followup_Last_Token_time, mapMutableMapOf3);
                            }
                            solveAskActivity.D0(streamInterrupted.getMessage());
                        } else {
                            if (!(messageUiEvent instanceof MessageUiEvent.StreamError)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            MessageUiEvent.StreamError streamError = (MessageUiEvent.StreamError) messageUiEvent;
                            solveAskActivity.z0(streamError.getMessage().getTimestamp());
                            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.resetButtonToAutoState();
                            if (askIntentData.isStep()) {
                                solveAskActivity.Y();
                            }
                            Map<? extends String, ? extends Object> mapZ3 = solveAskActivity.Z(streamError.getMessage());
                            String errorMsg = streamError.getErrorMsg();
                            if (errorMsg == null) {
                                errorMsg = "";
                            }
                            Map<String, ? extends Object> mapMutableMapOf4 = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("error", errorMsg)});
                            mapMutableMapOf4.putAll(mapZ3);
                            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_Fail, mapMutableMapOf4);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (messageUpdateFlow.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C0(SolveAskActivity solveAskActivity) {
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutScrollAsk.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q(SolveAskActivity solveAskActivity, ProblemMessage problemMessage, ServerMessageViewHolder serverMessageViewHolder, View view) {
        if (((SolveAskViewModel) solveAskActivity.getMViewModel()).isSolveStreaming()) {
            return;
        }
        SolveAskViewModel.sendFollowUpRequest$default((SolveAskViewModel) solveAskActivity.getMViewModel(), Long.valueOf(problemMessage.getTimestamp()), null, 2, null);
        solveAskActivity.W(serverMessageViewHolder, AskMsgStatus.Pending.getStatus());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Conver_Reload, solveAskActivity.Z(problemMessage));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void R(SolveAskActivity solveAskActivity, ProblemMessage problemMessage, View view) {
        ((SolveAskViewModel) solveAskActivity.getMViewModel()).addAssistantMessagePending(problemMessage.getTimestamp());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Conver_Refresh, solveAskActivity.Z(problemMessage));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void S(ProblemMessage problemMessage, SolveAskActivity solveAskActivity, ServerMessageViewHolder serverMessageViewHolder, View view) {
        Integer feedback = problemMessage.getFeedback();
        if (feedback != null && feedback.intValue() == 1) {
            return;
        }
        ((SolveAskViewModel) solveAskActivity.getMViewModel()).setMessageFeedback(problemMessage, 1);
        serverMessageViewHolder.getViewGood().setBackgroundResource(R.mipmap.ic_feedback_good_select);
        serverMessageViewHolder.getViewBad().setVisibility(8);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Conver_Like, solveAskActivity.Z(problemMessage));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void T(ProblemMessage problemMessage, SolveAskActivity solveAskActivity, ServerMessageViewHolder serverMessageViewHolder, View view) {
        Integer feedback = problemMessage.getFeedback();
        if (feedback != null && feedback.intValue() == 0) {
            return;
        }
        ((SolveAskViewModel) solveAskActivity.getMViewModel()).setMessageFeedback(problemMessage, 0);
        serverMessageViewHolder.getViewGood().setVisibility(8);
        serverMessageViewHolder.getViewBad().setBackgroundResource(R.mipmap.ic_feedback_bad_select);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Conver_Dislike, solveAskActivity.Z(problemMessage));
    }

    public static final void U(ProblemMessage problemMessage, SolveAskActivity solveAskActivity, View view) {
        String content;
        if (problemMessage.getContent().length() > 100000) {
            content = problemMessage.getContent().substring(0, DefaultOggSeeker.MATCH_BYTE_RANGE);
            Intrinsics.checkNotNullExpressionValue(content, "substring(...)");
        } else {
            content = problemMessage.getContent();
        }
        ClipboardUtils.copyText(content);
        ToastUtils.showShort(R.string.copy_text);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_page_Conver_Copy, solveAskActivity.Z(problemMessage));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c0(final SolveAskActivity solveAskActivity, int i) {
        LogUtils.INSTANCE.debugInfo("监听软键盘隐藏显示：height：" + i);
        if (i > 0) {
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.setVoicePanelHeight(i);
        }
        if (!((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.isVoicePanelVisible()) {
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, (i > 0 ? NumberExtKt.getDp(8) : NumberExtKt.getDp(24)) + solveAskActivity.systemBarBottom);
        }
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutScrollAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.ask.p
            @Override // java.lang.Runnable
            public final void run() {
                SolveAskActivity.d0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d0(SolveAskActivity solveAskActivity) {
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutScrollAsk.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e0(SolveAskActivity solveAskActivity, String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, MimeTypes.BASE_TYPE_TEXT);
        if (str2.length() > 0) {
            if (((SolveAskViewModel) solveAskActivity.getMViewModel()).getAskData().getFromType() == 1 && !solveAskActivity.hasRecordedFollowupUsage) {
                ThirdPartyModelUsageTracker thirdPartyModelUsageTracker = ThirdPartyModelUsageTracker.INSTANCE;
                thirdPartyModelUsageTracker.recordFollowupUsage(str, thirdPartyModelUsageTracker.getFOLLOWUP_PURCHASE_CONFIG());
                solveAskActivity.hasRecordedFollowupUsage = true;
            }
            SolveAskViewModel solveAskViewModel = (SolveAskViewModel) solveAskActivity.getMViewModel();
            ProblemConversation latestConversation = ((SolveAskViewModel) solveAskActivity.getMViewModel()).getLatestConversation();
            solveAskViewModel.addNonStepMessagesToLastConversation(str2, latestConversation != null ? Long.valueOf(latestConversation.getId()) : null);
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.clearText();
            View view = solveAskActivity.lastViewReload;
            if (view != null) {
                view.setVisibility(8);
            }
            if (((SolveAskViewModel) solveAskActivity.getMViewModel()).getAskData().isStep()) {
                solveAskActivity.X();
            }
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.setRightButtonState(SolvelyInputView.RightButtonState.STOP);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Answer_Followup_Bottom_send, solveAskActivity.a0());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit f0(SolveAskActivity solveAskActivity) {
        ((SolveAskViewModel) solveAskActivity.getMViewModel()).interruptCurrentStreaming();
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.resetButtonToAutoState();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit g0(SolveAskActivity solveAskActivity) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) solveAskActivity, VipBuyMoreAIActivity.FROM_ASK_PAGE_ASK, true, false, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit h0(final SolveAskActivity solveAskActivity, boolean z, int i) {
        if (z) {
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(8) + solveAskActivity.systemBarBottom);
        } else {
            ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutSendAsk.setPadding(0, NumberExtKt.getDp(8), 0, NumberExtKt.getDp(24) + solveAskActivity.systemBarBottom);
        }
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutScrollAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.ask.q
            @Override // java.lang.Runnable
            public final void run() {
                SolveAskActivity.i0(this.a);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void i0(SolveAskActivity solveAskActivity) {
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutScrollAsk.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j0(SolveAskActivity solveAskActivity) {
        ((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).solvelyInputView.showKeyboard();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(SolveAskActivity solveAskActivity, View view) {
        if (CacheUtil.INSTANCE.isPlusUser()) {
            solveAskActivity.finish();
        } else {
            solveAskActivity.t0(AdPosition.FollowUpBack);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void n0(SolveAskActivity solveAskActivity, View view) {
        if (((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutExplain.isEnabled()) {
            ((SolveAskViewModel) solveAskActivity.getMViewModel()).processFastAsk(ProblemMsgCommand.ExplainStep.getValue());
            solveAskActivity.X();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o0(SolveAskActivity solveAskActivity, View view) {
        if (((ActivitySolveAskBinding) solveAskActivity.getMDatabind()).layoutExplain.isEnabled()) {
            ((SolveAskViewModel) solveAskActivity.getMViewModel()).processFastAsk(ProblemMsgCommand.WrongStep.getValue());
            solveAskActivity.X();
        }
    }

    public static final WindowInsetsCompat q0(SolveAskActivity solveAskActivity, View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        solveAskActivity.systemBarBottom = insets.bottom;
        return windowInsetsCompat;
    }

    public static final Unit r0(SolveAskActivity solveAskActivity, List list) {
        Intrinsics.checkNotNull(list);
        solveAskActivity.B0(list);
        return Unit.INSTANCE;
    }

    public static final void s0(SolveAskActivity solveAskActivity, View view, int i, int i2, int i3, int i4) {
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        if (childAt != null) {
            solveAskActivity.autoScrollEnabled = i2 + ((ViewGroup) view).getHeight() >= childAt.getHeight();
        }
    }

    public static final Unit u0(Map map, Ref.LongRef longRef, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v0(Map map, Ref.LongRef longRef, InterstitialFollowUpBackAdHelper interstitialFollowUpBackAdHelper, SolveAskActivity solveAskActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "ask追问 onAdClosed 广告关闭");
        BaseAdHelper.loadAdOfReload$default(interstitialFollowUpBackAdHelper, null, 1, null);
        solveAskActivity.finish();
        return Unit.INSTANCE;
    }

    public static final Unit w0(Map map, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit x0(Map map, SolveAskActivity solveAskActivity, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        map.put("errorMsg", str);
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "ask追问 onAdFailedToShow 广告异常");
        solveAskActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit y0(Map map, SolveAskActivity solveAskActivity) {
        map.put(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Reject, map);
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "ask追问 onAdFailedOfReject 广告被拒绝");
        solveAskActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(long timestamp) {
        View viewRetry;
        int childCount;
        ServerMessageViewHolder serverMessageViewHolder = this.viewHolderCache.get(Long.valueOf(timestamp));
        if (serverMessageViewHolder == null && (childCount = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildCount() - 1) >= 0) {
            View childAt = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildAt(childCount);
            if (Intrinsics.areEqual(childAt.getTag(), String.valueOf(timestamp))) {
                Intrinsics.checkNotNull(childAt);
                serverMessageViewHolder = new ServerMessageViewHolder(childAt);
                this.viewHolderCache.put(Long.valueOf(timestamp), serverMessageViewHolder);
            }
        }
        ServerMessageViewHolder serverMessageViewHolder2 = serverMessageViewHolder;
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "显示服务器消息的评价按钮 timestamp: " + timestamp + ",serverViewHolder:" + ((serverMessageViewHolder2 == null || (viewRetry = serverMessageViewHolder2.getViewRetry()) == null) ? null : Integer.valueOf(viewRetry.getVisibility())));
        if (serverMessageViewHolder2 != null) {
            AskMsgStatus askMsgStatus = AskMsgStatus.Done;
            serverMessageViewHolder2.m(askMsgStatus.getStatus());
            serverMessageViewHolder2.m(askMsgStatus.getStatus());
            this.lastViewReload = serverMessageViewHolder2.getViewReload();
            serverMessageViewHolder2.getGroupFeedBack().setVisibility(0);
            serverMessageViewHolder2.getServerLoading().setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B0(List<ConversationWithMessages> conversations) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = conversations.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((ConversationWithMessages) it.next()).getMessages());
        }
        int size = arrayList.size();
        int i = this.renderedMessageCount;
        if (size <= i) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            ProblemMessage problemMessage = (ProblemMessage) arrayList.get(i);
            boolean z = true;
            if (i != arrayList.size() - 1) {
                z = false;
            }
            P(problemMessage, z);
            i++;
        }
        this.renderedMessageCount = arrayList.size();
        ((ActivitySolveAskBinding) getMDatabind()).layoutScrollAsk.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.ask.h
            @Override // java.lang.Runnable
            public final void run() {
                SolveAskActivity.C0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D0(final ProblemMessage message) {
        final View layoutServer;
        TeXView webAskServerMsg;
        int childCount;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ServerMessageViewHolder serverMessageViewHolder = this.viewHolderCache.get(Long.valueOf(message.getTimestamp()));
        objectRef.element = serverMessageViewHolder;
        if (serverMessageViewHolder == null && (childCount = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildCount() - 1) >= 0) {
            View childAt = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildAt(childCount);
            if (Intrinsics.areEqual(childAt.getTag(), String.valueOf(message.getTimestamp()))) {
                Intrinsics.checkNotNull(childAt);
                objectRef.element = new ServerMessageViewHolder(childAt);
                this.viewHolderCache.put(Long.valueOf(message.getTimestamp()), (ServerMessageViewHolder) objectRef.element);
            }
        }
        LogUtils logUtils = LogUtils.INSTANCE;
        long id = message.getId();
        ServerMessageViewHolder serverMessageViewHolder2 = (ServerMessageViewHolder) objectRef.element;
        logUtils.debugInfo(LOG_TAG, "收到Done事件，messageId=" + id + ", height=" + ((serverMessageViewHolder2 == null || (webAskServerMsg = serverMessageViewHolder2.getWebAskServerMsg()) == null) ? null : Integer.valueOf(webAskServerMsg.getHeight())));
        ServerMessageViewHolder serverMessageViewHolder3 = (ServerMessageViewHolder) objectRef.element;
        if (serverMessageViewHolder3 == null || (layoutServer = serverMessageViewHolder3.getLayoutServer()) == null) {
            return;
        }
        layoutServer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$updateMessageViewLength$1$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int height = ((ServerMessageViewHolder) objectRef.element).getWebAskServerMsg().getHeight();
                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "更新消息高度: messageId=" + message.getId() + ", height=" + height);
                if (height > 0) {
                    ((SolveAskViewModel) this.getMViewModel()).updateMessageViewLength(message.getId(), height);
                }
                layoutServer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P(final ProblemMessage message, boolean isLast) {
        Integer viewLength;
        Integer viewLength2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        ProblemMsgType problemMsgTypeFromValue = ProblemMsgType.INSTANCE.fromValue(Integer.valueOf(message.getMsgType()));
        boolean z = true;
        switch (problemMsgTypeFromValue == null ? -1 : WhenMappings.$EnumSwitchMapping$0[problemMsgTypeFromValue.ordinal()]) {
            case 1:
                View viewInflate = layoutInflaterFrom.inflate(R.layout.item_ask_step, (ViewGroup) ((ActivitySolveAskBinding) getMDatabind()).layoutMsg, false);
                final TeXView teXView = (TeXView) viewInflate.findViewById(R.id.webAskStep);
                View viewFindViewById = viewInflate.findViewById(R.id.placeholderView);
                teXView.refreshAllContent(message.getContent());
                ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.addView(viewInflate);
                if (message.getViewLength() == null || ((viewLength = message.getViewLength()) != null && viewLength.intValue() == -1)) {
                    z = false;
                }
                if (z) {
                    ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                    Integer viewLength3 = message.getViewLength();
                    Intrinsics.checkNotNull(viewLength3);
                    layoutParams.height = viewLength3.intValue();
                    viewFindViewById.setLayoutParams(layoutParams);
                }
                teXView.setOnRequestScrollToBottomListener(new TeXView.OnRequestScrollToBottomListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$1$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mathsolvenow.panda.app.util.TeXView.OnRequestScrollToBottomListener
                    public void onRequestScrollToBottom() {
                        if (this.a.autoScrollEnabled) {
                            ((ActivitySolveAskBinding) this.a.getMDatabind()).layoutScrollAsk.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                        }
                    }
                });
                if (!z) {
                    teXView.setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$1$2
                        @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
                        public void onTypingComplete() {
                            ViewTreeObserver viewTreeObserver = teXView.getViewTreeObserver();
                            final TeXView teXView2 = teXView;
                            final ProblemMessage problemMessage = message;
                            final SolveAskActivity solveAskActivity = this;
                            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$1$2$onTypingComplete$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public void onGlobalLayout() {
                                    int height = teXView2.getHeight();
                                    LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "当前step没有高度，重新监听更新消息高度: messageId=" + problemMessage.getId() + ", height=" + height);
                                    if (height > 0) {
                                        ((SolveAskViewModel) solveAskActivity.getMViewModel()).updateMessageViewLength(problemMessage.getId(), height);
                                    }
                                    teXView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                }
                            });
                        }
                    });
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.item_ask_user, (ViewGroup) ((ActivitySolveAskBinding) getMDatabind()).layoutMsg, false);
                ((TextView) viewInflate2.findViewById(R.id.tvAskUserMsg)).setText(message.getContent());
                ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.addView(viewInflate2);
                break;
            case 6:
                View viewInflate3 = layoutInflaterFrom.inflate(R.layout.item_ask_server, (ViewGroup) ((ActivitySolveAskBinding) getMDatabind()).layoutMsg, false);
                viewInflate3.setTag(String.valueOf(message.getTimestamp()));
                Intrinsics.checkNotNull(viewInflate3);
                final ServerMessageViewHolder serverMessageViewHolder = new ServerMessageViewHolder(viewInflate3);
                ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.addView(viewInflate3);
                this.viewHolderCache.put(Long.valueOf(message.getTimestamp()), serverMessageViewHolder);
                W(serverMessageViewHolder, message.getLocalStatus());
                serverMessageViewHolder.getWebAskServerMsg().setIsNormalText(true);
                boolean z2 = message.getViewLength() != null && ((viewLength2 = message.getViewLength()) == null || viewLength2.intValue() != -1);
                if (z2) {
                    ViewGroup.LayoutParams layoutParams2 = serverMessageViewHolder.getWebAskServerMsg().getLayoutParams();
                    Integer viewLength4 = message.getViewLength();
                    Intrinsics.checkNotNull(viewLength4);
                    layoutParams2.height = viewLength4.intValue();
                    serverMessageViewHolder.getWebAskServerMsg().setLayoutParams(layoutParams2);
                    message.getViewLength();
                }
                serverMessageViewHolder.getWebAskServerMsg().setOnRequestScrollToBottomListener(new TeXView.OnRequestScrollToBottomListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$2$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.mathsolvenow.panda.app.util.TeXView.OnRequestScrollToBottomListener
                    public void onRequestScrollToBottom() {
                        if (this.a.autoScrollEnabled) {
                            ((ActivitySolveAskBinding) this.a.getMDatabind()).layoutScrollAsk.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
                        }
                    }
                });
                int localStatus = message.getLocalStatus();
                AskMsgStatus askMsgStatus = AskMsgStatus.Done;
                if (localStatus == askMsgStatus.getStatus() || message.getLocalStatus() == AskMsgStatus.Interrupted.getStatus()) {
                    serverMessageViewHolder.getWebAskServerMsg().refreshAllContent(message.getContent());
                    if (!z2) {
                        serverMessageViewHolder.getWebAskServerMsg().setTypingListener(new TeXView.TypingListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$3
                            @Override // com.mathsolvenow.panda.app.util.TeXView.TypingListener
                            public void onTypingComplete() {
                                LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "当前没有高度，重新监听: setTypingListener " + message.getId() + ", height=" + serverMessageViewHolder.getWebAskServerMsg().getHeight());
                                ViewTreeObserver viewTreeObserver = serverMessageViewHolder.getWebAskServerMsg().getViewTreeObserver();
                                final ServerMessageViewHolder serverMessageViewHolder2 = serverMessageViewHolder;
                                final ProblemMessage problemMessage = message;
                                final SolveAskActivity solveAskActivity = this;
                                viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$addMessageView$3$onTypingComplete$1
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                    public void onGlobalLayout() {
                                        int height = serverMessageViewHolder2.getWebAskServerMsg().getHeight();
                                        LogUtils.INSTANCE.debugInfo(SolveAskActivity.LOG_TAG, "当前没有高度，setTypingListener 重新监听更新消息高度: messageId=" + problemMessage.getId() + ", height=" + height);
                                        if (height > 0) {
                                            ((SolveAskViewModel) solveAskActivity.getMViewModel()).updateMessageViewLength(problemMessage.getId(), height);
                                        }
                                        serverMessageViewHolder2.getWebAskServerMsg().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    }
                                });
                            }
                        });
                    }
                }
                serverMessageViewHolder.getLayoutRetry().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.j
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SolveAskActivity.Q(this.a, message, serverMessageViewHolder, view);
                    }
                });
                if (isLast) {
                    serverMessageViewHolder.getViewReload().setVisibility(0);
                    View view = this.lastViewReload;
                    if (view != null) {
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(8);
                    }
                    this.lastViewReload = serverMessageViewHolder.getViewReload();
                    serverMessageViewHolder.getViewReload().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.k
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            SolveAskActivity.R(this.a, message, view2);
                        }
                    });
                } else {
                    serverMessageViewHolder.getViewReload().setVisibility(8);
                }
                serverMessageViewHolder.getGroupFeedBack().setVisibility((message.getLocalStatus() == askMsgStatus.getStatus() || message.getLocalStatus() == AskMsgStatus.Interrupted.getStatus()) ? 0 : 8);
                Integer feedback = message.getFeedback();
                if (feedback == null || feedback.intValue() == -1) {
                    serverMessageViewHolder.getViewGood().setVisibility(0);
                    serverMessageViewHolder.getViewBad().setVisibility(0);
                } else if (feedback.intValue() == 1) {
                    serverMessageViewHolder.getViewGood().setBackgroundResource(R.mipmap.ic_feedback_good_select);
                    serverMessageViewHolder.getViewBad().setVisibility(4);
                } else if (feedback.intValue() == 0) {
                    serverMessageViewHolder.getViewBad().setBackgroundResource(R.mipmap.ic_feedback_bad_select);
                    serverMessageViewHolder.getViewGood().setVisibility(4);
                }
                Integer feedback2 = message.getFeedback();
                if (feedback2 != null && feedback2.intValue() == 1) {
                    serverMessageViewHolder.getViewGood().setBackgroundResource(R.mipmap.ic_feedback_good_select);
                    serverMessageViewHolder.getViewBad().setVisibility(8);
                } else {
                    Integer feedback3 = message.getFeedback();
                    if (feedback3 != null && feedback3.intValue() == 0) {
                        serverMessageViewHolder.getViewGood().setVisibility(8);
                        serverMessageViewHolder.getViewBad().setBackgroundResource(R.mipmap.ic_feedback_bad_select);
                    }
                }
                serverMessageViewHolder.getViewGood().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SolveAskActivity.S(message, this, serverMessageViewHolder, view2);
                    }
                });
                serverMessageViewHolder.getViewBad().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SolveAskActivity.T(message, this, serverMessageViewHolder, view2);
                    }
                });
                serverMessageViewHolder.getViewCopy().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SolveAskActivity.U(message, this, view2);
                    }
                });
                break;
            default:
                LogUtils.INSTANCE.debugInfo(LOG_TAG, "未知类型：" + message.getRole());
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V(long timestamp, String content) {
        TeXView webAskServerMsg;
        int childCount;
        ServerMessageViewHolder serverMessageViewHolder = this.viewHolderCache.get(Long.valueOf(timestamp));
        if (serverMessageViewHolder == null && (childCount = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildCount() - 1) >= 0) {
            View childAt = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildAt(childCount);
            if (Intrinsics.areEqual(childAt.getTag(), String.valueOf(timestamp))) {
                Intrinsics.checkNotNull(childAt);
                serverMessageViewHolder = new ServerMessageViewHolder(childAt);
                this.viewHolderCache.put(Long.valueOf(timestamp), serverMessageViewHolder);
            }
        }
        ServerMessageViewHolder serverMessageViewHolder2 = serverMessageViewHolder;
        if (serverMessageViewHolder2 != null && (webAskServerMsg = serverMessageViewHolder2.getWebAskServerMsg()) != null) {
            TeXView.appendContent$default(webAskServerMsg, content, null, 2, null);
        }
        if (serverMessageViewHolder2 != null) {
            int localStatus = serverMessageViewHolder2.getLocalStatus();
            AskMsgStatus askMsgStatus = AskMsgStatus.Streaming;
            if (localStatus != askMsgStatus.getStatus()) {
                serverMessageViewHolder2.m(askMsgStatus.getStatus());
                W(serverMessageViewHolder2, askMsgStatus.getStatus());
            }
        }
    }

    public final void W(ServerMessageViewHolder holder, int status) {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(LOG_TAG, "更新当前服务器消息状态: " + status);
        if (status == AskMsgStatus.Pending.getStatus()) {
            holder.getWebAskServerMsg().setVisibility(8);
            holder.getLayoutError().setVisibility(8);
            holder.getServerLoading().setVisibility(0);
            if (holder.getServerLoading().getAnimation() == null) {
                holder.getServerLoading().setAnimation("lottie/ask_message_loading.json");
            }
            holder.getServerLoading().playAnimation();
            holder.getServerLoading().setRepeatCount(-1);
            holder.getGroupFeedBack().setVisibility(8);
            return;
        }
        if (status == AskMsgStatus.Streaming.getStatus()) {
            holder.getGroupFeedBack().setVisibility(8);
            holder.getWebAskServerMsg().setVisibility(0);
            holder.getServerLoading().setVisibility(8);
            if (holder.getServerLoading().getAnimation() != null) {
                holder.getServerLoading().cancelAnimation();
            }
            holder.getLayoutError().setVisibility(8);
            return;
        }
        if (status == AskMsgStatus.Interrupted.getStatus() || status == AskMsgStatus.Done.getStatus()) {
            holder.getGroupFeedBack().setVisibility(0);
            holder.getWebAskServerMsg().setVisibility(0);
            holder.getLayoutError().setVisibility(8);
            holder.getServerLoading().setVisibility(8);
            if (holder.getServerLoading().getAnimation() != null) {
                holder.getServerLoading().cancelAnimation();
                return;
            }
            return;
        }
        if (status != AskMsgStatus.Error.getStatus()) {
            logUtils.debugInfo(LOG_TAG, "消息状态未知：" + status);
            return;
        }
        holder.getGroupFeedBack().setVisibility(8);
        holder.getWebAskServerMsg().setVisibility(8);
        holder.getLayoutError().setVisibility(0);
        holder.getServerLoading().setVisibility(8);
        if (holder.getServerLoading().getAnimation() != null) {
            holder.getServerLoading().pauseAnimation();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(0);
        int color = Color.parseColor("#CCCCCC");
        int color2 = ContextCompat.getColor(this, 2131099817);
        ShapeDrawableBuilder shapeDrawableBuilder = ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.getShapeDrawableBuilder();
        shapeDrawableBuilder.setSolidColor(color2);
        shapeDrawableBuilder.setStrokeColor(color);
        shapeDrawableBuilder.intoBackground();
        ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.setEnabled(false);
        ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.setAlpha(0.3f);
        shapeDrawableBuilder.intoBackground();
        ShapeDrawableBuilder shapeDrawableBuilder2 = ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.getShapeDrawableBuilder();
        shapeDrawableBuilder2.setSolidColor(color2);
        shapeDrawableBuilder2.setStrokeColor(color);
        ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.setEnabled(false);
        ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.setAlpha(0.3f);
        shapeDrawableBuilder2.intoBackground();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y() {
        ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(0);
        int color = Color.parseColor("#97C9FF");
        int color2 = ContextCompat.getColor(this, 2131099817);
        ShapeDrawableBuilder shapeDrawableBuilder = ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.getShapeDrawableBuilder();
        shapeDrawableBuilder.setSolidColor(color2);
        shapeDrawableBuilder.setStrokeColor(color);
        shapeDrawableBuilder.intoBackground();
        ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.setEnabled(true);
        ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.setAlpha(1.0f);
        shapeDrawableBuilder.intoBackground();
        ShapeDrawableBuilder shapeDrawableBuilder2 = ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.getShapeDrawableBuilder();
        shapeDrawableBuilder2.setSolidColor(color2);
        shapeDrawableBuilder2.setStrokeColor(color);
        ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.setEnabled(true);
        ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.setAlpha(1.0f);
        shapeDrawableBuilder2.intoBackground();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> Z(ProblemMessage message) {
        String conversationTime;
        ProblemConversation conversation;
        List list = (List) ((SolveAskViewModel) getMViewModel()).getConversationsData().getValue();
        ConversationWithMessages conversationWithMessages = null;
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (((ConversationWithMessages) obj2).getConversation().getId() == message.getConversationId()) {
                    obj = obj2;
                    break;
                }
            }
            conversationWithMessages = (ConversationWithMessages) obj;
        }
        Pair pair = TuplesKt.to("question_id", ((SolveAskViewModel) getMViewModel()).getAskData().getQuestionId());
        Pair pair2 = TuplesKt.to("answerId", ((SolveAskViewModel) getMViewModel()).getAskData().getAnswerId());
        Pair pair3 = TuplesKt.to("answerPosition", Integer.valueOf(((SolveAskViewModel) getMViewModel()).getAskData().getAnswerPosition()));
        Pair pair4 = TuplesKt.to("message_id", ((SolveAskViewModel) getMViewModel()).getMESSAGE_ID_PREFIX() + message.getTimestamp());
        if (conversationWithMessages == null || (conversation = conversationWithMessages.getConversation()) == null || (conversationTime = conversation.getConversationTime()) == null) {
            conversationTime = "";
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("conversation_id", conversationTime)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> a0() {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("question_id", ((SolveAskViewModel) getMViewModel()).getAskData().getQuestionId()), TuplesKt.to("answerId", ((SolveAskViewModel) getMViewModel()).getAskData().getAnswerId()), TuplesKt.to("answerPosition", Integer.valueOf(((SolveAskViewModel) getMViewModel()).getAskData().getAnswerPosition()))});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0() {
        final String questionId = ((SolveAskViewModel) getMViewModel()).getAskData().getQuestionId();
        KeyboardUtils.registerSoftInputChangedListener(getWindow(), new KeyboardUtils.OnSoftInputChangedListener() { // from class: com.mathsolvenow.panda.ui.ask.x
            public final void onSoftInputChanged(int i) {
                SolveAskActivity.c0(this.a, i);
            }
        });
        KeyboardUtils.fixAndroidBug5497(getWindow());
        KeyboardUtils.fixSoftInputLeaks(getWindow());
        KeyboardUtils.clickBlankArea2HideSoftInput();
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setQuestionId(questionId);
        boolean z = ((SolveAskViewModel) getMViewModel()).getAskData().isFollowupLocked() || ThirdPartyModelUsageTracker.INSTANCE.shouldLockFollowup(questionId);
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setLocked(z);
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setOnSendClick(new Function1() { // from class: com.mathsolvenow.panda.ui.ask.y
            public final Object invoke(Object obj) {
                return SolveAskActivity.e0(this.a, questionId, (String) obj);
            }
        });
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setOnStopClick(new Function0() { // from class: com.mathsolvenow.panda.ui.ask.b
            public final Object invoke() {
                return SolveAskActivity.f0(this.a);
            }
        });
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setOnLockedClick(new Function0() { // from class: com.mathsolvenow.panda.ui.ask.c
            public final Object invoke() {
                return SolveAskActivity.g0(this.a);
            }
        });
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.setOnVoicePanelVisibilityChanged(new Function2() { // from class: com.mathsolvenow.panda.ui.ask.d
            public final Object invoke(Object obj, Object obj2) {
                return SolveAskActivity.h0(this.a, ((Boolean) obj).booleanValue(), ((Integer) obj2).intValue());
            }
        });
        if (((SolveAskViewModel) getMViewModel()).getAskData().isStep() || z) {
            return;
        }
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.getEditTextView().post(new Runnable() { // from class: com.mathsolvenow.panda.ui.ask.e
            @Override // java.lang.Runnable
            public final void run() {
                SolveAskActivity.j0(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action == 0) {
            this.touchStartX = ev.getRawX();
            this.touchStartY = ev.getRawY();
            this.isScrolling = false;
        } else if (action == 1) {
            if (!this.isScrolling) {
                ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.handleOutsideTouch(ev);
            }
            this.isScrolling = false;
        } else if (action == 2) {
            float fAbs = Math.abs(ev.getRawX() - this.touchStartX);
            float fAbs2 = Math.abs(ev.getRawY() - this.touchStartY);
            if (((float) Math.sqrt((fAbs * fAbs) + (fAbs2 * fAbs2))) > this.SCROLL_THRESHOLD) {
                this.isScrolling = true;
            }
        }
        return super/*android.app.Activity*/.dispatchTouchEvent(ev);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x010e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0114  */
    /* JADX WARN: Code duplicated, block: B:28:0x011f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x012e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0133  */
    /* JADX WARN: Code duplicated, block: B:42:0x0141  */
    /* JADX WARN: Code duplicated, block: B:43:0x014e  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x0114, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        String stepTitle;
        String str;
        Integer stepLength;
        int iIntValue;
        AskIntentData askIntentData = (AskIntentData) getIntent().getParcelableExtra(ASK_CONTENT);
        if (askIntentData == null || TextUtils.isEmpty(askIntentData.getQuestionId()) || TextUtils.isEmpty(askIntentData.getAnswerId())) {
            ToastUtils.showShort(StringUtils.getString(R.string.try_again), new Object[0]);
            finish();
            return;
        }
        ((SolveAskViewModel) getMViewModel()).setAskData(askIntentData);
        p0();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_Page, a0());
        ViewCompat.setOnApplyWindowInsetsListener(((ActivitySolveAskBinding) getMDatabind()).layoutCore, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.ask.u
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return SolveAskActivity.q0(this.a, view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(((ActivitySolveAskBinding) getMDatabind()).layoutCore);
        ((SolveAskViewModel) getMViewModel()).getConversationsData().observe(this, new SolveAskActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.ui.ask.v
            public final Object invoke(Object obj) {
                return SolveAskActivity.r0(this.a, (List) obj);
            }
        }));
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(askIntentData, null), 3, (Object) null);
        ((ActivitySolveAskBinding) getMDatabind()).layoutScrollAsk.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.mathsolvenow.panda.ui.ask.w
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                SolveAskActivity.s0(this.a, view, i, i2, i3, i4);
            }
        });
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "初始化数据，askData：" + askIntentData);
        ((SolveAskViewModel) getMViewModel()).getMsgData(Boolean.FALSE);
        if (((SolveAskViewModel) getMViewModel()).getAskData().getFromType() != 0) {
            ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(8);
        } else if (askIntentData.getCommand() != null) {
            Integer command = askIntentData.getCommand();
            int value = ProblemMsgCommand.MoreConcise.getValue();
            if (command == null || command.intValue() != value) {
                Integer command2 = askIntentData.getCommand();
                int value2 = ProblemMsgCommand.MoreDetailed.getValue();
                if (command2 == null || command2.intValue() != value2) {
                    if (askIntentData.isStep()) {
                        Y();
                        stepTitle = askIntentData.getStepTitle();
                        if (stepTitle == null) {
                            stepTitle = "";
                        }
                        String stepContent = askIntentData.getStepContent();
                        str = stepContent != null ? stepContent : "";
                        stepLength = askIntentData.getStepLength();
                        if (stepLength != null) {
                            iIntValue = stepLength.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        if (stepTitle.length() <= 0 || str.length() > 0) {
                            ((SolveAskViewModel) getMViewModel()).processStepInteraction(stepTitle, str, iIntValue);
                            X();
                        }
                    } else {
                        ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(8);
                        ((SolveAskViewModel) getMViewModel()).handleNonStepAsk();
                    }
                }
            }
            ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(8);
            ((SolveAskViewModel) getMViewModel()).processFastAsk(askIntentData.getCommand().intValue());
        } else if (askIntentData.isStep()) {
            Y();
            stepTitle = askIntentData.getStepTitle();
            if (stepTitle == null) {
                stepTitle = "";
            }
            String stepContent2 = askIntentData.getStepContent();
            if (stepContent2 != null) {
            }
            stepLength = askIntentData.getStepLength();
            if (stepLength != null) {
                iIntValue = stepLength.intValue();
            } else {
                iIntValue = -1;
            }
            if (stepTitle.length() <= 0) {
                ((SolveAskViewModel) getMViewModel()).processStepInteraction(stepTitle, str, iIntValue);
                X();
            } else {
                ((SolveAskViewModel) getMViewModel()).processStepInteraction(stepTitle, str, iIntValue);
                X();
            }
        } else {
            ((ActivitySolveAskBinding) getMDatabind()).layoutBottomFast.setVisibility(8);
            ((SolveAskViewModel) getMViewModel()).handleNonStepAsk();
        }
        m0();
        b0();
        k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.ask.SolveAskActivity$initBackListener$1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (CacheUtil.INSTANCE.isPlusUser()) {
                    this.a.finish();
                } else {
                    this.a.t0(AdPosition.FollowUpBack);
                }
            }
        });
        ((ActivitySolveAskBinding) getMDatabind()).titleView.getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveAskActivity.l0(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        ((ActivitySolveAskBinding) getMDatabind()).layoutExplain.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveAskActivity.n0(this.a, view);
            }
        });
        ((ActivitySolveAskBinding) getMDatabind()).layoutWrong.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ask.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SolveAskActivity.o0(this.a, view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        try {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Followup_Stay_Time, MapsKt.mapOf(new Pair[]{TuplesKt.to("question_id", ((SolveAskViewModel) getMViewModel()).getAskData().getQuestionId()), TuplesKt.to("time", Long.valueOf(System.currentTimeMillis() - this.onCreateTime)), TuplesKt.to("answerId", ((SolveAskViewModel) getMViewModel()).getAskData().getAnswerId()), TuplesKt.to("answerPosition", Integer.valueOf(((SolveAskViewModel) getMViewModel()).getAskData().getAnswerPosition()))}));
        } catch (Exception unused) {
            LogUtils.INSTANCE.debugInfo(LOG_TAG, "askData not initialized in onDestroy, skip logging");
        }
        this.viewHolderCache.clear();
        ((ActivitySolveAskBinding) getMDatabind()).solvelyInputView.release();
        super.onDestroy();
    }

    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        LogUtils.INSTANCE.debugInfo("solveyDetailActivity onKeyDown keyCode:" + keyCode);
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        if (CacheUtil.INSTANCE.isPlusUser()) {
            return super.onKeyDown(keyCode, event);
        }
        t0(AdPosition.FollowUpBack);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        super.onStop();
        ((SolveAskViewModel) getMViewModel()).saveUnsavedChanges();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0(AdPosition adPosition) {
        final InterstitialFollowUpBackAdHelper interstitialFollowUpBackAdHelper = InterstitialFollowUpBackAdHelper.INSTANCE;
        KeyboardUtils.hideSoftInput(this);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        final Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, string), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, adPosition.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName())});
        final Ref.LongRef longRef = new Ref.LongRef();
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Request_Sent, mapMutableMapOf);
        if (interstitialFollowUpBackAdHelper.isReadyToShowAd()) {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Success, mapMutableMapOf);
            interstitialFollowUpBackAdHelper.showAd(this, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.ask.a
                public final Object invoke(Object obj) {
                    return SolveAskActivity.u0(mapMutableMapOf, longRef, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.ask.l
                public final Object invoke(Object obj) {
                    return SolveAskActivity.v0(mapMutableMapOf, longRef, interstitialFollowUpBackAdHelper, this, (String) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.ask.r
                public final Object invoke(Object obj) {
                    return SolveAskActivity.w0(mapMutableMapOf, (String) obj);
                }
            }, new Function2() { // from class: com.mathsolvenow.panda.ui.ask.s
                public final Object invoke(Object obj, Object obj2) {
                    return SolveAskActivity.x0(mapMutableMapOf, this, (String) obj, (String) obj2);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.ask.t
                public final Object invoke() {
                    return SolveAskActivity.y0(mapMutableMapOf, this);
                }
            }));
        } else {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Fail, mapMutableMapOf);
            BaseAdHelper.loadAdOfReload$default(interstitialFollowUpBackAdHelper, null, 1, null);
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z0(long timestamp) {
        View viewRetry;
        int childCount;
        ServerMessageViewHolder serverMessageViewHolder = this.viewHolderCache.get(Long.valueOf(timestamp));
        if (serverMessageViewHolder == null && (childCount = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildCount() - 1) >= 0) {
            View childAt = ((ActivitySolveAskBinding) getMDatabind()).layoutMsg.getChildAt(childCount);
            if (Intrinsics.areEqual(childAt.getTag(), String.valueOf(timestamp))) {
                Intrinsics.checkNotNull(childAt);
                serverMessageViewHolder = new ServerMessageViewHolder(childAt);
                this.viewHolderCache.put(Long.valueOf(timestamp), serverMessageViewHolder);
            }
        }
        ServerMessageViewHolder serverMessageViewHolder2 = serverMessageViewHolder;
        LogUtils.INSTANCE.debugInfo(LOG_TAG, "显示错误按钮 timestamp: " + timestamp + ",serverViewHolder:" + ((serverMessageViewHolder2 == null || (viewRetry = serverMessageViewHolder2.getViewRetry()) == null) ? null : Integer.valueOf(viewRetry.getVisibility())));
        if (serverMessageViewHolder2 != null) {
            AskMsgStatus askMsgStatus = AskMsgStatus.Error;
            serverMessageViewHolder2.m(askMsgStatus.getStatus());
            serverMessageViewHolder2.m(askMsgStatus.getStatus());
            W(serverMessageViewHolder2, askMsgStatus.getStatus());
        }
    }

    public final void p0() {
    }
}
