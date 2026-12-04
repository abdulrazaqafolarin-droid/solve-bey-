package com.mathsolvenow.panda.ui.detail.v9.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.mathsolvenow.libbase.ext.view.EdgeToEdgeExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.TeXViewV4;
import com.mathsolvenow.panda.databinding.ActivityVisualAnnotationFullscreenBinding;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: VisualAnnotationFullscreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 a2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010%\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u001fJ\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0005J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010\u0005J\u0019\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0014¢\u0006\u0004\b2\u0010\u0005J\u000f\u00103\u001a\u00020\u0006H\u0017¢\u0006\u0004\b3\u0010\u0005R\u001b\u00107\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u0015R!\u0010=\u001a\b\u0012\u0004\u0012\u000209088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00105\u001a\u0004\b?\u0010\u0015R\u001b\u0010C\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00105\u001a\u0004\bB\u0010\u0015R\u001b\u0010F\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00105\u001a\u0004\bE\u0010\u0015R\u0018\u0010I\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010\u0014R\u0016\u0010N\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010\u0014R\u0016\u0010R\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010HR\u0016\u0010U\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010&R\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010\u0014R\u0016\u0010`\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010&¨\u0006b"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityVisualAnnotationFullscreenBinding;", "<init>", "()V", "", "m0", "j0", "Landroid/view/MotionEvent;", "event", "R", "(Landroid/view/MotionEvent;)V", "", "velocityY", "i0", "(F)V", "targetRatio", "X", "", "I", "()Ljava/lang/String;", "ratio", "c0", "(F)Ljava/lang/String;", "C", "", "height", "h0", "(I)V", "J", "()F", "a0", "(F)I", "Y", "()I", "L", "b0", "Z", "K", "top", "g0", "G", "f0", "e0", "W", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onDestroy", "onBackPressed", "a", "Lkotlin/Lazy;", "O", "imagePath", "", "Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationItem;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "M", "()Ljava/util/List;", "annotations", "c", "Q", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "N", "answerId", "e", "P", "initialAnnotationId", "f", "Ljava/lang/String;", VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID, "g", "currentPanelHeight", "h", "F", "dragStartRawY", "i", "dragStartHeight", "j", "dragStartPanelMode", "", CampaignEx.JSON_KEY_AD_K, "hasPanelDragged", "Landroid/view/VelocityTracker;", "l", "Landroid/view/VelocityTracker;", "velocityTracker", "m", "Ljava/lang/Integer;", "pendingAnnotationWebScrollTop", "n", "pendingAnnotationWebScrollRetryCount", "o", "isPendingAnnotationWebScrollScheduled", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVisualAnnotationFullscreenActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisualAnnotationFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,462:1\n1#2:463\n157#3,8:464\n*S KotlinDebug\n*F\n+ 1 VisualAnnotationFullscreenActivity.kt\ncom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenActivity\n*L\n131#1:464,8\n*E\n"})
public final class VisualAnnotationFullscreenActivity extends BaseActivity<VisualAnnotationFullscreenViewModel, ActivityVisualAnnotationFullscreenBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String RESULT_SELECTED_ANNOTATION_ID = "selectedAnnotationId";

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public String selectedAnnotationId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int currentPanelHeight;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public float dragStartRawY;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int dragStartHeight;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean hasPanelDragged;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public VelocityTracker velocityTracker;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Integer pendingAnnotationWebScrollTop;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public int pendingAnnotationWebScrollRetryCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean isPendingAnnotationWebScrollScheduled;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy imagePath = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.u0
        public final Object invoke() {
            return VisualAnnotationFullscreenActivity.S(this.a);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy annotations = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.v0
        public final Object invoke() {
            return VisualAnnotationFullscreenActivity.E(this.a);
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy questionId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.w0
        public final Object invoke() {
            return VisualAnnotationFullscreenActivity.d0(this.a);
        }
    });

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy answerId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.x0
        public final Object invoke() {
            return VisualAnnotationFullscreenActivity.F(this.a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy initialAnnotationId = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.y0
        public final Object invoke() {
            return VisualAnnotationFullscreenActivity.V(this.a);
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public String dragStartPanelMode = "half";

    /* JADX INFO: compiled from: VisualAnnotationFullscreenActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005J:\u0010\"\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/detail/v9/media/VisualAnnotationFullscreenActivity$Companion;", "", "<init>", "()V", "EXTRA_IMAGE_PATH", "", "EXTRA_ANNOTATIONS", "EXTRA_QUESTION_ID", "EXTRA_ANSWER_ID", "EXTRA_INITIAL_ANNOTATION_ID", "TAG", "PANEL_HALF_RATIO", "", "PANEL_FULL_RATIO", "PANEL_MINIMIZED_RATIO", "PANEL_MINIMIZED_LARGE_SCREEN_RATIO", "PANEL_MINIMIZED_THRESHOLD", "PANEL_FULL_THRESHOLD", "PANEL_QUICK_FLICK_VELOCITY", "MAX_PENDING_WEB_SCROLL_RETRY_COUNT", "", "PANEL_MODE_FULL", "PANEL_MODE_HALF", "PANEL_MODE_MINIMIZED", "RESULT_SELECTED_ANNOTATION_ID", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "imagePath", "annotationsJson", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "initialAnnotationId", "start", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 32) != 0) {
                str5 = null;
            }
            return companion.createIntent(context, str, str2, str3, str4, str5);
        }

        public static /* synthetic */ void start$default(Companion companion, Context context, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 32) != 0) {
                str5 = null;
            }
            companion.start(context, str, str2, str3, str4, str5);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @NotNull String imagePath, @NotNull String annotationsJson, @NotNull String questionId, @NotNull String answerId, @Nullable String initialAnnotationId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            Intrinsics.checkNotNullParameter(annotationsJson, "annotationsJson");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            Intent intent = new Intent(context, (Class<?>) VisualAnnotationFullscreenActivity.class);
            intent.putExtra("imagePath", imagePath);
            intent.putExtra("annotations", annotationsJson);
            intent.putExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, questionId);
            intent.putExtra("answerId", answerId);
            if (initialAnnotationId == null) {
                initialAnnotationId = "";
            }
            intent.putExtra("initialAnnotationId", initialAnnotationId);
            return intent;
        }

        public final void start(@NotNull Context context, @NotNull String imagePath, @NotNull String annotationsJson, @NotNull String questionId, @NotNull String answerId, @Nullable String initialAnnotationId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            Intrinsics.checkNotNullParameter(annotationsJson, "annotationsJson");
            Intrinsics.checkNotNullParameter(questionId, ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
            Intrinsics.checkNotNullParameter(answerId, "answerId");
            if (StringsKt.isBlank(imagePath) || StringsKt.isBlank(annotationsJson)) {
                return;
            }
            context.startActivity(createIntent(context, imagePath, annotationsJson, questionId, answerId, initialAnnotationId));
        }

        public Companion() {
        }
    }

    public static final void D(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "animator");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        visualAnnotationFullscreenActivity.h0(((Integer) animatedValue).intValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List E(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        return VisualAnnotationParser.INSTANCE.parse(visualAnnotationFullscreenActivity.getIntent().getStringExtra("annotations"), 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String F(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        String stringExtra = visualAnnotationFullscreenActivity.getIntent().getStringExtra("answerId");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void H(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        Integer num = visualAnnotationFullscreenActivity.pendingAnnotationWebScrollTop;
        if (num != null) {
            int iIntValue = num.intValue();
            float scale = ((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).annotationWebView.getScale();
            int iRoundToInt = MathKt.roundToInt(iIntValue * scale);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt((((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).annotationWebView.getContentHeight() * scale) - ((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).annotationWebView.getHeight()), 0);
            if (iRoundToInt > 0 && iRoundToInt > iCoerceAtLeast && visualAnnotationFullscreenActivity.pendingAnnotationWebScrollRetryCount < 8) {
                visualAnnotationFullscreenActivity.f0();
                return;
            }
            ((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).annotationWebView.scrollTo(0, RangesKt.coerceIn(iRoundToInt, 0, iCoerceAtLeast));
            visualAnnotationFullscreenActivity.pendingAnnotationWebScrollTop = null;
            visualAnnotationFullscreenActivity.pendingAnnotationWebScrollRetryCount = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<VisualAnnotationItem> M() {
        return (List) this.annotations.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String N() {
        return (String) this.answerId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Q() {
        return (String) this.questionId.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String S(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        String stringExtra = visualAnnotationFullscreenActivity.getIntent().getStringExtra("imagePath");
        return stringExtra == null ? "" : stringExtra;
    }

    public static final void T(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity, View view) {
        visualAnnotationFullscreenActivity.K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit U(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity, VisualAnnotationItem visualAnnotationItem) {
        Intrinsics.checkNotNullParameter(visualAnnotationItem, "item");
        visualAnnotationFullscreenActivity.selectedAnnotationId = visualAnnotationItem.getId();
        TeXViewV4.selectAnnotation$default(((ActivityVisualAnnotationFullscreenBinding) visualAnnotationFullscreenActivity.getMDatabind()).annotationWebView, visualAnnotationItem.getId(), false, 2, null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solution_keyword_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, visualAnnotationFullscreenActivity.Q()), TuplesKt.to("answerId", visualAnnotationFullscreenActivity.N()), TuplesKt.to("source", "questionImage")}));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String V(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        String stringExtra = visualAnnotationFullscreenActivity.getIntent().getStringExtra("initialAnnotationId");
        return stringExtra == null ? "" : stringExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final String d0(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        String stringExtra = visualAnnotationFullscreenActivity.getIntent().getStringExtra(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID);
        return stringExtra == null ? "" : stringExtra;
    }

    public static final boolean k0(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNull(motionEvent);
        visualAnnotationFullscreenActivity.R(motionEvent);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l0(VisualAnnotationFullscreenActivity visualAnnotationFullscreenActivity) {
        if (visualAnnotationFullscreenActivity.isFinishing() || visualAnnotationFullscreenActivity.isDestroyed()) {
            return;
        }
        visualAnnotationFullscreenActivity.h0(visualAnnotationFullscreenActivity.a0(0.5f));
    }

    public static final WindowInsetsCompat n0(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, "v");
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        view.setPadding(view.getPaddingLeft(), Math.max(windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars()).top, windowInsetsCompat.getInsets(WindowInsetsCompat.Type.displayCutout()).top), view.getPaddingRight(), view.getPaddingBottom());
        return windowInsetsCompat;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C(float ratio) {
        Integer numValueOf = Integer.valueOf(this.currentPanelHeight);
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(numValueOf != null ? numValueOf.intValue() : ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebContainer.getHeight(), a0(ratio));
        valueAnimatorOfInt.setDuration(280L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.z0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                VisualAnnotationFullscreenActivity.D(this.a, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G() {
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.a1
            @Override // java.lang.Runnable
            public final void run() {
                VisualAnnotationFullscreenActivity.H(this.a);
            }
        });
    }

    public final String I() {
        return c0(J());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final float J() {
        Integer numValueOf = Integer.valueOf(L());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 0.5f;
        }
        int iIntValue = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(this.currentPanelHeight);
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        return (num != null ? num.intValue() : ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebContainer.getHeight()) / iIntValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void K() {
        String str = this.selectedAnnotationId;
        if (str == null) {
            str = ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).photoView.getCom.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity.RESULT_SELECTED_ANNOTATION_ID java.lang.String();
        }
        Intent intent = new Intent();
        if (str == null) {
            str = "";
        }
        intent.putExtra(RESULT_SELECTED_ANNOTATION_ID, str);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int L() {
        Integer numValueOf = Integer.valueOf(((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout.getHeight());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : getResources().getDisplayMetrics().heightPixels;
        Integer numValueOf2 = Integer.valueOf(((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).topBar.getHeight());
        Integer num = numValueOf2.intValue() > 0 ? numValueOf2 : null;
        return RangesKt.coerceAtLeast(iIntValue - (num != null ? num.intValue() : MathKt.roundToInt(getResources().getDisplayMetrics().density * 88.0f)), 1);
    }

    public final String O() {
        return (String) this.imagePath.getValue();
    }

    public final String P() {
        return (String) this.initialAnnotationId.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(MotionEvent event) {
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0) {
            VelocityTracker velocityTracker = this.velocityTracker;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            velocityTrackerObtain.addMovement(event);
            this.velocityTracker = velocityTrackerObtain;
            this.dragStartRawY = event.getRawY();
            Integer numValueOf = Integer.valueOf(this.currentPanelHeight);
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            this.dragStartHeight = num != null ? num.intValue() : ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebContainer.getHeight();
            this.dragStartPanelMode = I();
            this.hasPanelDragged = false;
            ViewParent parent = ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                VelocityTracker velocityTracker2 = this.velocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.addMovement(event);
                }
                int iRoundToInt = this.dragStartHeight + MathKt.roundToInt(this.dragStartRawY - event.getRawY());
                if (Math.abs(iRoundToInt - this.dragStartHeight) > getResources().getDisplayMetrics().density * 2.0f) {
                    this.hasPanelDragged = true;
                }
                h0(RangesKt.coerceIn(iRoundToInt, Y(), L()));
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        VelocityTracker velocityTracker3 = this.velocityTracker;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(event);
            velocityTracker3.computeCurrentVelocity(1000);
            i0(velocityTracker3.getYVelocity());
            velocityTracker3.recycle();
        } else {
            i0(0.0f);
        }
        this.velocityTracker = null;
        ViewParent parent2 = ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout.getParent();
        if (parent2 != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W() {
        RequestBuilder requestBuilderLoad = (StringsKt.startsWith$default(O(), "http://", false, 2, (Object) null) || StringsKt.startsWith$default(O(), "https://", false, 2, (Object) null)) ? Glide.with(this).load(O()) : Glide.with(this).load(new File(O()));
        Intrinsics.checkNotNull(requestBuilderLoad);
        requestBuilderLoad.override(Integer.MIN_VALUE, Integer.MIN_VALUE).listener(new VisualAnnotationFullscreenActivity$loadImage$1(this)).into(((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).photoView);
    }

    public final void X(float targetRatio) {
        String str;
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.VisualAnnotation_Grabber_Drag);
        String strC0 = c0(targetRatio);
        if (Intrinsics.areEqual(strC0, this.dragStartPanelMode)) {
            return;
        }
        if (Intrinsics.areEqual(strC0, "full")) {
            str = FirebaseEvent.VisualAnnotation_Grabber_To_Full;
        } else {
            str = Intrinsics.areEqual(strC0, "minimized") ? FirebaseEvent.VisualAnnotation_Grabber_To_Minimized : FirebaseEvent.VisualAnnotation_Grabber_To_Half;
        }
        firebaseLogger.logEvent(str, MapsKt.mapOf(TuplesKt.to("fromState", this.dragStartPanelMode)));
    }

    public final int Y() {
        return b0(Z());
    }

    public final float Z() {
        return getResources().getConfiguration().screenHeightDp >= 800 ? 0.213f : 0.245f;
    }

    public final int a0(float ratio) {
        return RangesKt.coerceIn(MathKt.roundToInt(L() * ratio), Y(), L());
    }

    public final int b0(float ratio) {
        return MathKt.roundToInt(L() * ratio);
    }

    public final String c0(float ratio) {
        if (ratio >= 0.6f) {
            return "full";
        }
        return ratio <= 0.3f ? "minimized" : "half";
    }

    public final void e0() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new VisualAnnotationFullscreenActivity$renderAnnotationSteps$1(this, null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f0() {
        if (this.isPendingAnnotationWebScrollScheduled) {
            return;
        }
        this.isPendingAnnotationWebScrollScheduled = true;
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity$schedulePendingAnnotationWebScroll$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                ViewTreeObserver viewTreeObserver = ((ActivityVisualAnnotationFullscreenBinding) this.a.getMDatabind()).annotationWebView.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnPreDrawListener(this);
                }
                this.a.isPendingAnnotationWebScrollScheduled = false;
                this.a.pendingAnnotationWebScrollRetryCount++;
                this.a.G();
                return true;
            }
        });
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.invalidate();
    }

    public final void g0(int top) {
        this.pendingAnnotationWebScrollTop = Integer.valueOf(RangesKt.coerceAtLeast(top, 0));
        this.pendingAnnotationWebScrollRetryCount = 0;
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h0(int height) {
        if (((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout.getHeight() <= 0) {
            return;
        }
        this.currentPanelHeight = RangesKt.coerceIn(height, Y(), L());
        ConstraintLayout.LayoutParams layoutParams = ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = this.currentPanelHeight;
        layoutParams2.verticalBias = 1.0f;
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebContainer.setLayoutParams(layoutParams2);
    }

    public final void i0(float velocityY) {
        float fZ = 1.0f;
        if (Math.abs(velocityY) <= 1500.0f || velocityY >= 0.0f) {
            if ((Math.abs(velocityY) > 1500.0f && velocityY > 0.0f) || J() < 0.3f) {
                fZ = Z();
            } else if (J() <= 0.6f) {
                fZ = 0.5f;
            }
        }
        if (this.hasPanelDragged) {
            X(fZ);
        }
        C(fZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        if (StringsKt.isBlank(O()) || M().isEmpty()) {
            ToastUtils.showShort(R.string.annotation_null);
            finish();
            return;
        }
        EdgeToEdgeExtKt.hideSystemBars(this);
        m0();
        String strP = P();
        String id = null;
        if (StringsKt.isBlank(strP)) {
            strP = null;
        }
        if (strP == null) {
            VisualAnnotationItem visualAnnotationItem = (VisualAnnotationItem) CollectionsKt.firstOrNull(M());
            if (visualAnnotationItem != null) {
                id = visualAnnotationItem.getId();
            }
        } else {
            id = strP;
        }
        this.selectedAnnotationId = id;
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).btnClose.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VisualAnnotationFullscreenActivity.T(this.a, view);
            }
        });
        j0();
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.setBackgroundColor(0);
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.setCallback(new TeXViewV4.Callback() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.VisualAnnotationFullscreenActivity.initView.3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onAnnotationSelected(String annoId) {
                Intrinsics.checkNotNullParameter(annoId, "annoId");
                VisualAnnotationFullscreenActivity.this.selectedAnnotationId = annoId;
                if (VisualAnnotationFullscreenActivity.this.J() <= 0.3f) {
                    VisualAnnotationFullscreenActivity.this.C(0.5f);
                }
                ((ActivityVisualAnnotationFullscreenBinding) VisualAnnotationFullscreenActivity.this.getMDatabind()).photoView.selectAnnotation(annoId, false, true);
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solution_keyword_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, VisualAnnotationFullscreenActivity.this.Q()), TuplesKt.to("answerId", VisualAnnotationFullscreenActivity.this.N()), TuplesKt.to("source", "popupSteps")}));
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onAskHistoryClick() {
                TeXViewV4.Callback.DefaultImpls.onAskHistoryClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onChemistryCopy(String str) {
                TeXViewV4.Callback.DefaultImpls.onChemistryCopy(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onChemistryFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onChemistryFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onCompatSolveContentDispatched() {
                TeXViewV4.Callback.DefaultImpls.onCompatSolveContentDispatched(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onCopyText(String str, String str2, String str3) {
                TeXViewV4.Callback.DefaultImpls.onCopyText(this, str, str2, str3);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphFullScreenClick(String str) {
                TeXViewV4.Callback.DefaultImpls.onGraphFullScreenClick(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphLoadError() {
                TeXViewV4.Callback.DefaultImpls.onGraphLoadError(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onGraphTypingComplete() {
                TeXViewV4.Callback.DefaultImpls.onGraphTypingComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onH5Analytics(JSONObject jSONObject) {
                TeXViewV4.Callback.DefaultImpls.onH5Analytics(this, jSONObject);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onH5StepAsk(String str, String str2, String str3, Integer num, Integer num2) {
                TeXViewV4.Callback.DefaultImpls.onH5StepAsk(this, str, str2, str3, num, num2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHeightChange(int i) {
                TeXViewV4.Callback.DefaultImpls.onHeightChange(this, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionNoClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionNoClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionTellClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionTellClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionVisible() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionVisible(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onHelpfulSolutionYesClick() {
                TeXViewV4.Callback.DefaultImpls.onHelpfulSolutionYesClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onIllustrationDownload(String str) {
                TeXViewV4.Callback.DefaultImpls.onIllustrationDownload(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onIllustrationFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onIllustrationFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onImageGalleryClick(int i, String str) {
                TeXViewV4.Callback.DefaultImpls.onImageGalleryClick(this, i, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onJsxGraphFullscreen(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onJsxGraphFullscreen(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onPageFinished() {
                TeXViewV4.Callback.DefaultImpls.onPageFinished(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onPlotlyFullscreen(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onPlotlyFullscreen(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onReAnswerClick() {
                TeXViewV4.Callback.DefaultImpls.onReAnswerClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onReady() {
                VisualAnnotationFullscreenActivity.this.e0();
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onRenderProcessGone(boolean z) {
                TeXViewV4.Callback.DefaultImpls.onRenderProcessGone(this, z);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onScrollToOffset(int top, boolean animated) {
                VisualAnnotationFullscreenActivity.this.g0(top);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onSectionTabClick(String str, String str2) {
                TeXViewV4.Callback.DefaultImpls.onSectionTabClick(this, str, str2);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepAsk(String str, String str2, String str3, String str4, int i) {
                TeXViewV4.Callback.DefaultImpls.onStepAsk(this, str, str2, str3, str4, i);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepAskClick(String str, String str2, String str3) {
                TeXViewV4.Callback.DefaultImpls.onStepAskClick(this, str, str2, str3);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onStepComplete() {
                TeXViewV4.Callback.DefaultImpls.onStepComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onTableFullscreen(String str) {
                TeXViewV4.Callback.DefaultImpls.onTableFullscreen(this, str);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onTypingComplete() {
                TeXViewV4.Callback.DefaultImpls.onTypingComplete(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onUpgradeVipClick() {
                TeXViewV4.Callback.DefaultImpls.onUpgradeVipClick(this);
            }

            @Override // com.mathsolvenow.panda.app.util.TeXViewV4.Callback
            public void onVideoEntryClick(String str) {
                TeXViewV4.Callback.DefaultImpls.onVideoEntryClick(this, str);
            }
        });
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.ensureCompatPageLoaded();
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).photoView.setOnAnnotationClickListener(new Function1() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.t0
            public final Object invoke(Object obj) {
                return VisualAnnotationFullscreenActivity.U(this.a, (VisualAnnotationItem) obj);
            }
        });
        W();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0() {
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.b1
            @Override // java.lang.Runnable
            public final void run() {
                VisualAnnotationFullscreenActivity.l0(this.a);
            }
        });
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).dragArea.bringToFront();
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).dragArea.setOnTouchListener(new View.OnTouchListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.r0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VisualAnnotationFullscreenActivity.k0(this.a, view, motionEvent);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0() {
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).topBar, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.detail.v9.media.s0
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return VisualAnnotationFullscreenActivity.n0(view, windowInsetsCompat);
            }
        });
        ViewCompat.requestApplyInsets(((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).rootLayout);
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        K();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        ((ActivityVisualAnnotationFullscreenBinding) getMDatabind()).annotationWebView.onFragmentDestroyView();
        super.onDestroy();
    }
}
