package com.mathsolvenow.panda.ui.ocr.v9;

import android.graphics.RectF;
import androidx.annotation.StringRes;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.FileUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.data.model.bean.OcrErrorCode;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9Event;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J?\u0010\u0012\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b#\u0010\bJ\u001f\u0010'\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b+\u0010*J\u0019\u0010,\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b,\u0010\u0016J!\u00100\u001a\u00020\u00062\b\b\u0002\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00062\b\b\u0001\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105R(\u00107\u001a\u0004\u0018\u00010\n2\b\u00106\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001bR(\u0010:\u001a\u0004\u0018\u00010\n2\b\u00106\u001a\u0004\u0018\u00010\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b;\u0010\u001bR$\u0010\u000e\u001a\u00020\r2\u0006\u00106\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010<\u001a\u0004\b=\u0010>R(\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u00106\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010?\u001a\u0004\b\u0011\u0010@R(\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u00106\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010A\u001a\u0004\bB\u0010CR\u0016\u0010E\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00108R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u001d\u0010M\u001a\b\u0012\u0004\u0012\u00020I0L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0013\u0010R\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bQ\u0010\u001bR\u0013\u0010T\u001a\u0004\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\bS\u0010\u001b¨\u0006V"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrSolveBaseViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;", "event", "", "o", "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event;)V", CampaignEx.JSON_KEY_AD_R, "", "oPath", "cPath", "", "fromScan", "Landroid/graphics/RectF;", "cropRect", "isMultipleMode", "initArgs", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/graphics/RectF;Ljava/lang/Boolean;)V", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "updateCroppedPath", "(Ljava/lang/String;)V", "rectF", "updateCropRect", "(Landroid/graphics/RectF;)V", "getPrimaryImagePath", "()Ljava/lang/String;", "questionText", "", "suggestions", "emitFuzzyEditorEvent", "(Ljava/lang/String;Ljava/util/List;)V", "emitSupplementSheetEvent", "emitOcrFailEvent", "onSolveEventFromBase", "cropPath", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "solveViewModel", "onCropConfirmed", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;)V", "retryOcrRequest", "(Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;)V", CampaignEx.JSON_KEY_AD_Q, "n", "Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;", "error", "errorMsg", TtmlNode.TAG_P, "(Lcom/mathsolvenow/panda/ui/detail/v9/SolveDetailV9Event$ErrorEvent$ErrorType;Ljava/lang/String;)V", "", "resId", "m", "(I)V", "value", "originalPath", "Ljava/lang/String;", "getOriginalPath", "croppedPath", "getCroppedPath", "Z", "getFromScan", "()Z", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Landroid/graphics/RectF;", "getCropRect", "()Landroid/graphics/RectF;", "", "ocrRequestStartTime", "J", "ocrQuestionText", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "_uiEvent", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "uiEvent", "Lkotlinx/coroutines/flow/SharedFlow;", "getUiEvent", "()Lkotlinx/coroutines/flow/SharedFlow;", "getActiveQuestionId", "activeQuestionId", "getActiveAnswerId", "activeAnswerId", "UiEvent", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OcrActivityV9ViewModel extends OcrSolveBaseViewModel {

    @NotNull
    private final MutableSharedFlow<UiEvent> _uiEvent;

    @Nullable
    private RectF cropRect;

    @Nullable
    private String croppedPath;
    private boolean fromScan;

    @Nullable
    private Boolean isMultipleMode;

    @Nullable
    private String ocrQuestionText;
    private long ocrRequestStartTime;

    @Nullable
    private String originalPath;

    @NotNull
    private final SharedFlow<UiEvent> uiEvent;

    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "", "<init>", "()V", "ShowToast", "OcrSuccess", "OcrError", "ShowOcrFailDialog", "ShowOcrFuzzyEditor", "ShowOcrSupplementSheet", "ShowNetworkErrorDialog", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrError;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrSuccess;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowNetworkErrorDialog;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrFailDialog;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrFuzzyEditor;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrSupplementSheet;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowToast;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class UiEvent {

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrError;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "", "error", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrError;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "getError", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OcrError extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final Throwable error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OcrError(@NotNull Throwable th) {
                super(null);
                Intrinsics.checkNotNullParameter(th, "error");
                this.error = th;
            }

            public static /* synthetic */ OcrError copy$default(OcrError ocrError, Throwable th, int i, Object obj) {
                if ((i & 1) != 0) {
                    th = ocrError.error;
                }
                return ocrError.copy(th);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }

            @NotNull
            public final OcrError copy(@NotNull Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new OcrError(error);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OcrError) && Intrinsics.areEqual(this.error, ((OcrError) other).error);
            }

            @NotNull
            public final Throwable getError() {
                return this.error;
            }

            public int hashCode() {
                return this.error.hashCode();
            }

            @NotNull
            public String toString() {
                return "OcrError(error=" + this.error + ")";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrSuccess;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "", "questionText", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$OcrSuccess;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionText", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class OcrSuccess extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String questionText;

            public OcrSuccess(@Nullable String str) {
                super(null);
                this.questionText = str;
            }

            public static /* synthetic */ OcrSuccess copy$default(OcrSuccess ocrSuccess, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = ocrSuccess.questionText;
                }
                return ocrSuccess.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final OcrSuccess copy(@Nullable String questionText) {
                return new OcrSuccess(questionText);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OcrSuccess) && Intrinsics.areEqual(this.questionText, ((OcrSuccess) other).questionText);
            }

            @Nullable
            public final String getQuestionText() {
                return this.questionText;
            }

            public int hashCode() {
                String str = this.questionText;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "OcrSuccess(questionText=" + this.questionText + ")";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowNetworkErrorDialog;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowNetworkErrorDialog extends UiEvent {

            @NotNull
            public static final ShowNetworkErrorDialog INSTANCE = new ShowNetworkErrorDialog();

            public ShowNetworkErrorDialog() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowNetworkErrorDialog);
            }

            public int hashCode() {
                return 1007860522;
            }

            @NotNull
            public String toString() {
                return "ShowNetworkErrorDialog";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrFailDialog;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrFailDialog extends UiEvent {

            @NotNull
            public static final ShowOcrFailDialog INSTANCE = new ShowOcrFailDialog();

            public ShowOcrFailDialog() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowOcrFailDialog);
            }

            public int hashCode() {
                return 807825404;
            }

            @NotNull
            public String toString() {
                return "ShowOcrFailDialog";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ,\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrFuzzyEditor;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "", "questionText", "", "suggestions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrFuzzyEditor;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getQuestionText", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "getSuggestions", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrFuzzyEditor extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @Nullable
            public final String questionText;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final List<String> suggestions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowOcrFuzzyEditor(@Nullable String str, @NotNull List<String> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "suggestions");
                this.questionText = str;
                this.suggestions = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ShowOcrFuzzyEditor copy$default(ShowOcrFuzzyEditor showOcrFuzzyEditor, String str, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = showOcrFuzzyEditor.questionText;
                }
                if ((i & 2) != 0) {
                    list = showOcrFuzzyEditor.suggestions;
                }
                return showOcrFuzzyEditor.copy(str, list);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final List<String> component2() {
                return this.suggestions;
            }

            @NotNull
            public final ShowOcrFuzzyEditor copy(@Nullable String questionText, @NotNull List<String> suggestions) {
                Intrinsics.checkNotNullParameter(suggestions, "suggestions");
                return new ShowOcrFuzzyEditor(questionText, suggestions);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowOcrFuzzyEditor)) {
                    return false;
                }
                ShowOcrFuzzyEditor showOcrFuzzyEditor = (ShowOcrFuzzyEditor) other;
                return Intrinsics.areEqual(this.questionText, showOcrFuzzyEditor.questionText) && Intrinsics.areEqual(this.suggestions, showOcrFuzzyEditor.suggestions);
            }

            @Nullable
            public final String getQuestionText() {
                return this.questionText;
            }

            @NotNull
            public final List<String> getSuggestions() {
                return this.suggestions;
            }

            public int hashCode() {
                String str = this.questionText;
                return ((str == null ? 0 : str.hashCode()) * 31) + this.suggestions.hashCode();
            }

            @NotNull
            public String toString() {
                return "ShowOcrFuzzyEditor(questionText=" + this.questionText + ", suggestions=" + this.suggestions + ")";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowOcrSupplementSheet;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowOcrSupplementSheet extends UiEvent {

            @NotNull
            public static final ShowOcrSupplementSheet INSTANCE = new ShowOcrSupplementSheet();

            public ShowOcrSupplementSheet() {
                super(null);
            }

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof ShowOcrSupplementSheet);
            }

            public int hashCode() {
                return 1578003440;
            }

            @NotNull
            public String toString() {
                return "ShowOcrSupplementSheet";
            }
        }

        /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowToast;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;", "", "resId", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent$ShowToast;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getResId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ShowToast extends UiEvent {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int resId;

            public ShowToast(@StringRes int i) {
                super(null);
                this.resId = i;
            }

            public static /* synthetic */ ShowToast copy$default(ShowToast showToast, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = showToast.resId;
                }
                return showToast.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getResId() {
                return this.resId;
            }

            @NotNull
            public final ShowToast copy(@StringRes int resId) {
                return new ShowToast(resId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowToast) && this.resId == ((ShowToast) other).resId;
            }

            public final int getResId() {
                return this.resId;
            }

            public int hashCode() {
                return Integer.hashCode(this.resId);
            }

            @NotNull
            public String toString() {
                return "ShowToast(resId=" + this.resId + ")";
            }
        }

        public /* synthetic */ UiEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public UiEvent() {
        }
    }

    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OcrErrorCode.values().length];
            try {
                iArr[OcrErrorCode.FUZZY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OcrErrorCode.INCOMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitFuzzyEditorEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitFuzzyEditorEvent$1", f = "OcrActivityV9ViewModel.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $questionText;
        final /* synthetic */ List<String> $suggestions;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$questionText = str;
            this.$suggestions = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrActivityV9ViewModel.this.new AnonymousClass1(this.$questionText, this.$suggestions, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = OcrActivityV9ViewModel.this._uiEvent;
                UiEvent.ShowOcrFuzzyEditor showOcrFuzzyEditor = new UiEvent.ShowOcrFuzzyEditor(this.$questionText, this.$suggestions);
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrFuzzyEditor, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitOcrFailEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitOcrFailEvent$1", f = "OcrActivityV9ViewModel.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrActivityV9ViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = OcrActivityV9ViewModel.this._uiEvent;
                UiEvent.ShowOcrFailDialog showOcrFailDialog = UiEvent.ShowOcrFailDialog.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrFailDialog, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitSupplementSheetEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrActivityV9ViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9ViewModel$emitSupplementSheetEvent$1", f = "OcrActivityV9ViewModel.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrActivityV9ViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = OcrActivityV9ViewModel.this._uiEvent;
                UiEvent.ShowOcrSupplementSheet showOcrSupplementSheet = UiEvent.ShowOcrSupplementSheet.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(showOcrSupplementSheet, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public OcrActivityV9ViewModel() {
        MutableSharedFlow<UiEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, (BufferOverflow) null, 7, (Object) null);
        this._uiEvent = mutableSharedFlowMutableSharedFlow$default;
        this.uiEvent = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public static /* synthetic */ void initArgs$default(OcrActivityV9ViewModel ocrActivityV9ViewModel, String str, String str2, boolean z, RectF rectF, Boolean bool, int i, Object obj) {
        if ((i & 16) != 0) {
            bool = null;
        }
        ocrActivityV9ViewModel.initArgs(str, str2, z, rectF, bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o(SolveDetailV9Event event) throws NoWhenBranchMatchedException {
        if (event instanceof SolveDetailV9Event.InitEvent) {
            r();
            return;
        }
        if (event instanceof SolveDetailV9Event.OcrEvent) {
            SolveDetailV9Event.OcrEvent ocrEvent = (SolveDetailV9Event.OcrEvent) event;
            setCurrentQuestionText(ocrEvent.getQuestionText());
            n(ocrEvent.getQuestionText());
            Job solveEventJob = getSolveEventJob();
            if (solveEventJob != null) {
                Job.DefaultImpls.cancel$default(solveEventJob, (CancellationException) null, 1, (Object) null);
            }
            setSolveEventJob(null);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrActivityV9ViewModel$handleSolveEvent$1(this, event, null), 3, (Object) null);
            return;
        }
        if (event instanceof SolveDetailV9Event.ErrorEvent) {
            Job solveEventJob2 = getSolveEventJob();
            if (solveEventJob2 != null) {
                Job.DefaultImpls.cancel$default(solveEventJob2, (CancellationException) null, 1, (Object) null);
            }
            setSolveEventJob(null);
            SolveDetailV9Event.ErrorEvent errorEvent = (SolveDetailV9Event.ErrorEvent) event;
            if (errorEvent.getErrorType() != SolveDetailV9Event.ErrorEvent.ErrorType.SERVER_ERROR) {
                SolveDetailV9Event.ErrorEvent.ErrorType errorType = errorEvent.getErrorType();
                String contentSection = errorEvent.getContentSection();
                if (contentSection == null) {
                    contentSection = String.valueOf(errorEvent.getStatusCode());
                }
                p(errorType, contentSection);
                BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrActivityV9ViewModel$handleSolveEvent$2(this, event, null), 3, (Object) null);
                return;
            }
            if (shouldHandleFineGrainedOcrError()) {
                OcrErrorCode ocrErrorCodeFromCode = OcrErrorCode.INSTANCE.fromCode(errorEvent.getOcrErrorCode());
                int i = ocrErrorCodeFromCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[ocrErrorCodeFromCode.ordinal()];
                if (i != -1) {
                    if (i != 1 && i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    handleFineGrainedOcrError(errorEvent.getOcrErrorCode());
                    return;
                }
            }
            SolveDetailV9Event.ErrorEvent.ErrorType errorType2 = errorEvent.getErrorType();
            String contentSection2 = errorEvent.getContentSection();
            if (contentSection2 == null) {
                contentSection2 = String.valueOf(errorEvent.getStatusCode());
            }
            p(errorType2, contentSection2);
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrActivityV9ViewModel$handleSolveEvent$3(this, null), 3, (Object) null);
        }
    }

    private final void r() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent("Photograph_Upload_Submit");
        if (this.fromScan) {
            firebaseLogger.logEvent(FirebaseEvent.Photograph_TakePhoto_sublit);
        } else {
            firebaseLogger.logEvent(FirebaseEvent.Photograph_Upload_Submit_new);
        }
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitFuzzyEditorEvent(@Nullable String questionText, @NotNull List<String> suggestions) {
        Intrinsics.checkNotNullParameter(suggestions, "suggestions");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(questionText, suggestions, null), 3, (Object) null);
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitOcrFailEvent() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void emitSupplementSheetEvent() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Nullable
    public final String getActiveAnswerId() {
        return getCurrentAnswerId();
    }

    @Nullable
    public final String getActiveQuestionId() {
        return getCurrentQuestionId();
    }

    @Nullable
    public final RectF getCropRect() {
        return this.cropRect;
    }

    @Nullable
    public final String getCroppedPath() {
        return this.croppedPath;
    }

    public final boolean getFromScan() {
        return this.fromScan;
    }

    @Nullable
    public final String getOriginalPath() {
        return this.originalPath;
    }

    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    @Nullable
    public String getPrimaryImagePath() {
        return this.croppedPath;
    }

    @NotNull
    public final SharedFlow<UiEvent> getUiEvent() {
        return this.uiEvent;
    }

    public final void initArgs(@Nullable String oPath, @Nullable String cPath, boolean fromScan, @Nullable RectF cropRect, @Nullable Boolean isMultipleMode) {
        if (this.originalPath == null) {
            this.originalPath = oPath;
        }
        if (this.croppedPath == null) {
            this.croppedPath = cPath;
        }
        this.fromScan = fromScan;
        this.isMultipleMode = isMultipleMode;
        if (cropRect != null) {
            this.cropRect = cropRect;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: isMultipleMode, reason: from getter */
    public final Boolean getIsMultipleMode() {
        return this.isMultipleMode;
    }

    public final void m(@StringRes int resId) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrActivityV9ViewModel$emitToast$1(this, resId, null), 3, (Object) null);
    }

    public final void n(String questionText) {
        this.ocrQuestionText = questionText;
        if (this.ocrRequestStartTime > 0) {
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_recognition_time, MapsKt.mapOf(TuplesKt.to("use_time", Long.valueOf(System.currentTimeMillis() - this.ocrRequestStartTime))));
        }
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_recognition_success);
    }

    public final void onCropConfirmed(@Nullable String cropPath, @NotNull AppResolveDetailViewModelV3 solveViewModel) {
        Intrinsics.checkNotNullParameter(solveViewModel, "solveViewModel");
        if (cropPath == null || cropPath.length() == 0 || !FileUtils.isFileExists(cropPath)) {
            m(R.string.solvely_fail);
        } else {
            updateCroppedPath(cropPath);
            q(solveViewModel);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel
    public void onSolveEventFromBase(@NotNull SolveDetailV9Event event) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(event, "event");
        o(event);
    }

    public final void p(SolveDetailV9Event.ErrorEvent.ErrorType error, String errorMsg) {
        getLoadingChange().getDismissDialog().postValue(Boolean.TRUE);
        reportSolveFail(error, getCurrentQuestionId(), getCurrentAnswerId());
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new OcrActivityV9ViewModel$handleStartError$1(this, null), 3, (Object) null);
        handleOcrFail(error, errorMsg);
        deleteCurrentOcrData(getCurrentQuestionId(), getCurrentAnswerId());
        setCurrentQuestionId(null);
        setCurrentAnswerId(null);
        setCurrentQuestionText(null);
        setCurrentRenderProtocol(RenderProtocol.LEGACY_V4);
        Job solveEventJob = getSolveEventJob();
        if (solveEventJob != null) {
            Job.DefaultImpls.cancel$default(solveEventJob, (CancellationException) null, 1, (Object) null);
        }
        setSolveEventJob(null);
    }

    public final void q(AppResolveDetailViewModelV3 solveViewModel) {
        String str = this.croppedPath;
        if (str == null) {
            m(R.string.solvely_fail);
            return;
        }
        solveViewModel.cleanup();
        String strGenerateQuestionId = AppResolveDetailViewModelV3.INSTANCE.generateQuestionId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = strGenerateQuestionId + "#" + jCurrentTimeMillis;
        setCurrentQuestionId(strGenerateQuestionId);
        setCurrentAnswerId(str2);
        setCurrentQuestionText(null);
        this.ocrRequestStartTime = jCurrentTimeMillis;
        FirebaseLogger.INSTANCE.logEvent("Question_RequestOCR", MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, strGenerateQuestionId), TuplesKt.to("answerId", str2)}));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new OcrActivityV9ViewModel$startSolveInternal$1(this, strGenerateQuestionId, str, jCurrentTimeMillis, str2, solveViewModel, null), 2, (Object) null);
    }

    public final void retryOcrRequest(@NotNull AppResolveDetailViewModelV3 solveViewModel) {
        Intrinsics.checkNotNullParameter(solveViewModel, "solveViewModel");
        q(solveViewModel);
    }

    public final void updateCropRect(@NotNull RectF rectF) {
        Intrinsics.checkNotNullParameter(rectF, "rectF");
        this.cropRect = rectF;
    }

    public final void updateCroppedPath(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        this.croppedPath = path;
    }
}
