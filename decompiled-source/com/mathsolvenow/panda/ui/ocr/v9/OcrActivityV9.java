package com.mathsolvenow.panda.ui.ocr.v9;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import com.afollestad.materialdialogs.DialogBehavior;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.lifecycle.LifecycleExtKt;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.ad.ADShowRejectReason;
import com.mathsolvenow.panda.app.ad.AdPosition;
import com.mathsolvenow.panda.app.ad.AdType;
import com.mathsolvenow.panda.app.ad.OcrAdExperimentHelper;
import com.mathsolvenow.panda.app.ad.SolveBackAdHelper;
import com.mathsolvenow.panda.app.ad.cloudx.bid.BidSession;
import com.mathsolvenow.panda.app.ad.manager.AdCallbacks;
import com.mathsolvenow.panda.app.manager.LoginInFrom;
import com.mathsolvenow.panda.app.manager.LoginManager;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.TeXViewPreloader;
import com.mathsolvenow.panda.data.model.bean.MoreAIType;
import com.mathsolvenow.panda.databinding.ActivityOcrBinding;
import com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3;
import com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import com.mathsolvenow.panda.ui.multiphoto.MultiPhotoActivity;
import com.mathsolvenow.panda.ui.ocr.OcrFailDialog;
import com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView;
import com.mathsolvenow.panda.ui.view.OcrUCropView;
import com.mathsolvenow.panda.ui.vip.UpgradePopupManager;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J'\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0005J'\u0010\u001c\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\u0014H\u0014¢\u0006\u0004\b \u0010!J\u0019\u0010$\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0014¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0005R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000206058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityOcrBinding;", "<init>", "()V", "", "b0", "Landroid/net/Uri;", "inputUri", "outputUri", "Landroid/graphics/RectF;", "cropRect", "c0", "(Landroid/net/Uri;Landroid/net/Uri;Landroid/graphics/RectF;)V", "X", "O", "Q", "", "sessionId", "", "f0", "(Ljava/lang/String;)Z", "a0", "o0", "questionText", "", "suggestions", "s0", "(Ljava/lang/String;Ljava/util/List;)V", "u0", "l0", "navigationBarContrastEnforced", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "onResume", "createObserver", "Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "a", "Lkotlin/Lazy;", "P", "()Lcom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3;", "solveViewModel", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "isBuySuccess", "c", "isShowVipDialog", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "isWatchAdClick", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "e", "Landroidx/activity/result/ActivityResultLauncher;", "multiPhotoLauncher", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOcrActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrActivityV9.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MaterialDialog.kt\ncom/afollestad/materialdialogs/MaterialDialog\n*L\n1#1,547:1\n1#2:548\n362#3,4:549\n*S KotlinDebug\n*F\n+ 1 OcrActivityV9.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9\n*L\n466#1:549,4\n*E\n"})
public final class OcrActivityV9 extends BaseActivity<OcrActivityV9ViewModel, ActivityOcrBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isBuySuccess;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean isShowVipDialog;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isWatchAdClick;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy solveViewModel = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.a
        public final Object invoke() {
            return OcrActivityV9.x0();
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> multiPhotoLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.mathsolvenow.panda.ui.ocr.v9.l
        public final void onActivityResult(Object obj) {
            OcrActivityV9.Z(this.a, (ActivityResult) obj);
        }
    });

    /* JADX INFO: compiled from: OcrActivityV9.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "oPath", "", "cPath", "fromScan", "", "cropRect", "Landroid/graphics/RectF;", "isMultipleMode", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;ZLandroid/graphics/RectF;Ljava/lang/Boolean;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOcrActivityV9.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrActivityV9.kt\ncom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,547:1\n1#2:548\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void launch(@NotNull Context context, @NotNull String oPath, @Nullable String cPath, boolean fromScan, @Nullable RectF cropRect, @Nullable Boolean isMultipleMode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(oPath, "oPath");
            if (UserManager.INSTANCE.getUserInfo() == null) {
                LoginManager.Companion.jumpToLoginPage$default(LoginManager.INSTANCE, 0, LoginInFrom.HOME, null, 4, null);
                return;
            }
            LogUtils.INSTANCE.debugInfo("OcrActivityV9", "启动: oPath=" + oPath + ", cPath=" + cPath + ", fromScan=" + fromScan + ", isMultipleMode=" + isMultipleMode);
            Intent intent = new Intent(context, (Class<?>) OcrActivityV9.class);
            intent.putExtra("oPath", oPath);
            if (cPath != null) {
                intent.putExtra("cPath", cPath);
            }
            intent.putExtra("fromScan", fromScan);
            if (isMultipleMode != null) {
                intent.putExtra("isMultipleMode", isMultipleMode.booleanValue());
            }
            if (cropRect != null) {
                intent.putExtra("cropRect", new float[]{cropRect.left, cropRect.top, cropRect.right, cropRect.bottom});
            }
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9$createObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: OcrActivityV9.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9$createObserver$1", f = "OcrActivityV9.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9$createObserver$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: OcrActivityV9.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "event", "Lcom/mathsolvenow/panda/ui/ocr/v9/OcrActivityV9ViewModel$UiEvent;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9$createObserver$1$1", f = "OcrActivityV9.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00551 extends SuspendLambda implements Function2<OcrActivityV9ViewModel.UiEvent, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ OcrActivityV9 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00551(OcrActivityV9 ocrActivityV9, Continuation<? super C00551> continuation) {
                super(2, continuation);
                this.this$0 = ocrActivityV9;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(OcrActivityV9ViewModel.UiEvent uiEvent, Continuation<? super Unit> continuation) {
                return create(uiEvent, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00551 c00551 = new C00551(this.this$0, continuation);
                c00551.L$0 = obj;
                return c00551;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                OcrActivityV9ViewModel.UiEvent uiEvent = (OcrActivityV9ViewModel.UiEvent) this.L$0;
                if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.ShowToast) {
                    ToastUtils.showShort(((OcrActivityV9ViewModel.UiEvent.ShowToast) uiEvent).getResId());
                } else if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.OcrSuccess) {
                    this.this$0.Q();
                } else if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.OcrError) {
                    this.this$0.dismissLoading();
                } else if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.ShowOcrFailDialog) {
                    this.this$0.dismissLoading();
                    this.this$0.o0();
                } else if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.ShowOcrFuzzyEditor) {
                    this.this$0.dismissLoading();
                    OcrActivityV9ViewModel.UiEvent.ShowOcrFuzzyEditor showOcrFuzzyEditor = (OcrActivityV9ViewModel.UiEvent.ShowOcrFuzzyEditor) uiEvent;
                    this.this$0.s0(showOcrFuzzyEditor.getQuestionText(), showOcrFuzzyEditor.getSuggestions());
                } else if (uiEvent instanceof OcrActivityV9ViewModel.UiEvent.ShowOcrSupplementSheet) {
                    this.this$0.dismissLoading();
                    this.this$0.u0();
                } else {
                    if (!(uiEvent instanceof OcrActivityV9ViewModel.UiEvent.ShowNetworkErrorDialog)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.this$0.dismissLoading();
                    this.this$0.l0();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OcrActivityV9.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<OcrActivityV9ViewModel.UiEvent> uiEvent = ((OcrActivityV9ViewModel) OcrActivityV9.this.getMViewModel()).getUiEvent();
                C00551 c00551 = new C00551(OcrActivityV9.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(uiEvent, c00551, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final AppResolveDetailViewModelV3 P() {
        return (AppResolveDetailViewModelV3) this.solveViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q() {
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("OcrActivityV9", "OCR成功");
        dismissLoading();
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (CacheUtil.INSTANCE.isPlusUser()) {
            a0();
            return;
        }
        UpgradePopupManager upgradePopupManager = UpgradePopupManager.INSTANCE;
        boolean zShouldShowUpgradePopup = upgradePopupManager.shouldShowUpgradePopup();
        boolean zIsUS = zShouldShowUpgradePopup ? App.INSTANCE.getQsViewModel().isUS() : false;
        if (!zShouldShowUpgradePopup || zIsUS) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.ads_int_scan_finished);
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Scan_Finished, MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, string)));
            if (!f0(string)) {
                a0();
                OcrAdExperimentHelper.INSTANCE.loadAds();
            }
        } else {
            logUtils.debugInfo("OcrActivityV9", "显示升级弹窗");
            upgradePopupManager.showUpgradePopup(this, new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.b
                public final Object invoke() {
                    return OcrActivityV9.R(this.a);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.c
                public final Object invoke() {
                    return OcrActivityV9.S(this.a);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.d
                public final Object invoke() {
                    return OcrActivityV9.T(this.a, string);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.e
                public final Object invoke() {
                    return OcrActivityV9.U(this.a);
                }
            });
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Show);
        }
        SolveBackAdHelper.INSTANCE.loadAds();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit R(OcrActivityV9 ocrActivityV9) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) ocrActivityV9, "ocr", false, false, 12, (Object) null);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Click);
        return Unit.INSTANCE;
    }

    public static final Unit S(OcrActivityV9 ocrActivityV9) {
        ocrActivityV9.isWatchAdClick = true;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.OCR_Plus_Entry_Ad_Solve_Click);
        return Unit.INSTANCE;
    }

    public static final Unit T(OcrActivityV9 ocrActivityV9, String str) {
        if (!ocrActivityV9.isBuySuccess) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent(FirebaseEvent.ads_int_scan_finished);
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Scan_Finished, MapsKt.mapOf(TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, str)));
            if (!ocrActivityV9.f0(str)) {
                ocrActivityV9.a0();
            }
            if (!ocrActivityV9.isWatchAdClick) {
                firebaseLogger.logEvent(FirebaseEvent.OCR_Plus_Entry_Close_Click);
            }
        }
        ocrActivityV9.isShowVipDialog = false;
        return Unit.INSTANCE;
    }

    public static final Unit U(OcrActivityV9 ocrActivityV9) {
        ocrActivityV9.isShowVipDialog = true;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void V(OcrActivityV9 ocrActivityV9, View view) {
        FirebaseLogger.INSTANCE.logEvent("Photograph_TakePhoto_Quit");
        ocrActivityV9.finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void W(OcrActivityV9 ocrActivityV9, Boolean bool) {
        ocrActivityV9.isBuySuccess = bool.booleanValue();
        ((ActivityOcrBinding) ocrActivityV9.getMDatabind()).multiPhotoOcrCropView.setBuyStatus(bool);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit Y(OcrActivityV9 ocrActivityV9, String str, RectF rectF, boolean z, String str2) {
        if (str2 != null) {
            ocrActivityV9.multiPhotoLauncher.launch(MultiPhotoActivity.INSTANCE.createIntent(ocrActivityV9, str, str2, ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getFromScan(), ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getIsMultipleMode(), rectF, z));
        } else {
            ToastUtils.showShort(R.string.try_again);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Z(OcrActivityV9 ocrActivityV9, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "result");
        if (activityResult.getResultCode() == 100) {
            ocrActivityV9.finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a0() {
        String activeAnswerId;
        String activeQuestionId = ((OcrActivityV9ViewModel) getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null || (activeAnswerId = ((OcrActivityV9ViewModel) getMViewModel()).getActiveAnswerId()) == null) {
            return;
        }
        SolveyStreamDetailActivityV9.INSTANCE.launch(this, activeQuestionId, activeAnswerId, ((OcrActivityV9ViewModel) getMViewModel()).getCroppedPath(), ((OcrActivityV9ViewModel) getMViewModel()).getFromScan(), ((OcrActivityV9ViewModel) getMViewModel()).getIsMultipleMode());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit d0(OcrActivityV9 ocrActivityV9, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "modelName");
        if (!z && !Intrinsics.areEqual(str, MoreAIType.Solvely.getValue())) {
            VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) ocrActivityV9, VipBuyMoreAIActivity.FROM_OCR_MODEL_LIST, false, false, 12, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit e0(OcrActivityV9 ocrActivityV9) {
        VipBuyMoreAIActivity.Companion.start$default(VipBuyMoreAIActivity.INSTANCE, (Context) ocrActivityV9, VipBuyMoreAIActivity.FROM_OCR_MULTIPLE_LIMIT, true, false, 8, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean f0(String sessionId) {
        final Map<String, ? extends Object> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(FirebaseEvent.PARAMS_SESSION_ID, sessionId), TuplesKt.to(FirebaseEvent.PARAMS_AD_POSITION, AdPosition.Ocr.getValue()), TuplesKt.to(FirebaseEvent.PARAMS_AD_FORMAT, AdType.INTERSTITIAL.getTypeName())});
        BidSession.INSTANCE.decorate(mapMutableMapOf);
        LogUtils logUtils = LogUtils.INSTANCE;
        OcrAdExperimentHelper ocrAdExperimentHelper = OcrAdExperimentHelper.INSTANCE;
        logUtils.debugInfo("InterstitialAd", "showInterstitialAd :" + ocrAdExperimentHelper.isReadyToShowAd());
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Request_Sent, mapMutableMapOf);
        if (!ocrAdExperimentHelper.isReadyToShowAd()) {
            firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Fail, mapMutableMapOf);
            return false;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        mapMutableMapOf.put(FirebaseEvent.PARAMS_AD_ID, ocrAdExperimentHelper.getReadyAdId());
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Load_Success, mapMutableMapOf);
        logUtils.debugInfo("InterstitialAd", "showInterstitialAd 可以显示广告");
        ocrAdExperimentHelper.showAd(this, new AdCallbacks(new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.i
            public final Object invoke(Object obj) {
                return OcrActivityV9.g0(mapMutableMapOf, longRef, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.j
            public final Object invoke(Object obj) {
                return OcrActivityV9.h0(mapMutableMapOf, longRef, this, (String) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.k
            public final Object invoke(Object obj) {
                return OcrActivityV9.i0(mapMutableMapOf, (String) obj);
            }
        }, new Function2() { // from class: com.mathsolvenow.panda.ui.ocr.v9.m
            public final Object invoke(Object obj, Object obj2) {
                return OcrActivityV9.j0(mapMutableMapOf, this, (String) obj, (String) obj2);
            }
        }, new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.n
            public final Object invoke() {
                return OcrActivityV9.k0(mapMutableMapOf, this);
            }
        }));
        return true;
    }

    public static final Unit g0(Map map, Ref.LongRef longRef, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Success, map);
        longRef.element = System.currentTimeMillis();
        return Unit.INSTANCE;
    }

    public static final Unit h0(Map map, Ref.LongRef longRef, OcrActivityV9 ocrActivityV9, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_Closed, map);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        linkedHashMap.put("time", Long.valueOf(System.currentTimeMillis() - longRef.element));
        linkedHashMap.put(FirebaseEvent.PARAMS_AD_ID, str);
        firebaseLogger.logEvent(FirebaseEvent.Intmode_Int_show_to_close_time, linkedHashMap);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "onAdClosed 广告关闭");
        ocrActivityV9.a0();
        OcrAdExperimentHelper.INSTANCE.loadAds();
        return Unit.INSTANCE;
    }

    public static final Unit i0(Map map, String str) {
        Intrinsics.checkNotNullParameter(str, "adUid");
        map.put(FirebaseEvent.PARAMS_AD_ID, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Clicked, map);
        return Unit.INSTANCE;
    }

    public static final Unit j0(Map map, OcrActivityV9 ocrActivityV9, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "msg");
        Intrinsics.checkNotNullParameter(str2, "adUid");
        map.put("errorMsg", str);
        map.put(FirebaseEvent.PARAMS_AD_ID, str2);
        map.put(FirebaseEvent.PARAMS_Error_Msg, str);
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Fail, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "onAdFailedToShow 广告异常");
        ocrActivityV9.a0();
        return Unit.INSTANCE;
    }

    public static final Unit k0(Map map, OcrActivityV9 ocrActivityV9) {
        map.put(FirebaseEvent.PARAMS_Reject_Reason, ADShowRejectReason.Freq_30s.getValue());
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Intmode_Int_Show_Reject, map);
        LogUtils.INSTANCE.debugInfo("InterstitialAd", "历史记录 onAdFailedOfReject 广告被拒绝");
        ocrActivityV9.a0();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit m0(OcrActivityV9 ocrActivityV9, OcrFailDialog ocrFailDialog) {
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ocrActivityV9.showLoading(string, false);
        ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).retryOcrRequest(ocrActivityV9.P());
        ocrFailDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final Unit n0(OcrFailDialog ocrFailDialog) {
        ocrFailDialog.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o0() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((OcrActivityV9ViewModel) getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.ocr_fail_pop, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        MaterialDialog materialDialog = new MaterialDialog(this, (DialogBehavior) null, 2, (DefaultConstructorMarker) null);
        MaterialDialog.message$default(materialDialog, Integer.valueOf(R.string.no_valid_content), (CharSequence) null, (Function1) null, 6, (Object) null);
        MaterialDialog.positiveButton$default(materialDialog, Integer.valueOf(R.string.retake_photo), (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.q
            public final Object invoke(Object obj) {
                return OcrActivityV9.p0(this.a, (MaterialDialog) obj);
            }
        }, 2, (Object) null);
        DialogCallbackExtKt.onDismiss(materialDialog, new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.r
            public final Object invoke(Object obj) {
                return OcrActivityV9.q0(this.a, (MaterialDialog) obj);
            }
        });
        DialogCallbackExtKt.onCancel(materialDialog, new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.s
            public final Object invoke(Object obj) {
                return OcrActivityV9.r0(this.a, (MaterialDialog) obj);
            }
        });
        LifecycleExtKt.lifecycleOwner(materialDialog, this);
        materialDialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit p0(OcrActivityV9 ocrActivityV9, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.ocr_fail_pop_up_retake_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        firebaseLogger.logEvent("Photograph_OCR_Fail_Retake");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit q0(OcrActivityV9 ocrActivityV9, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).deleteCurrentOcrData(((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getActiveQuestionId(), ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getActiveAnswerId());
        ocrActivityV9.finish();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit r0(OcrActivityV9 ocrActivityV9, MaterialDialog materialDialog) {
        Intrinsics.checkNotNullParameter(materialDialog, "it");
        ocrActivityV9.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(String questionText, List<String> suggestions) {
        OcrFuzzyEditorDialog ocrFuzzyEditorDialogNewInstance = OcrFuzzyEditorDialog.INSTANCE.newInstance(questionText, suggestions);
        ocrFuzzyEditorDialogNewInstance.setOnSolveClick(new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.t
            public final Object invoke(Object obj) {
                return OcrActivityV9.t0(this.a, (String) obj);
            }
        });
        ocrFuzzyEditorDialogNewInstance.show(getSupportFragmentManager(), "ocrFuzzyEditor");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit t0(OcrActivityV9 ocrActivityV9, String str) {
        Intrinsics.checkNotNullParameter(str, "editedText");
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ocrActivityV9.showLoading(string, false);
        ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).retryWithFuzzyQuestion(ocrActivityV9.P(), str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void u0() {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((OcrActivityV9ViewModel) getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_popup_show, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        OcrSupplementSheetFragment ocrSupplementSheetFragmentNewInstance = OcrSupplementSheetFragment.INSTANCE.newInstance();
        ocrSupplementSheetFragmentNewInstance.setOnSolve(new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.g
            public final Object invoke(Object obj) {
                return OcrActivityV9.v0(this.a, (String) obj);
            }
        });
        ocrSupplementSheetFragmentNewInstance.setOnSkip(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.h
            public final Object invoke() {
                return OcrActivityV9.w0(this.a);
            }
        });
        ocrSupplementSheetFragmentNewInstance.show(getSupportFragmentManager(), "ocrSupplementSheet");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit v0(OcrActivityV9 ocrActivityV9, String str) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_solve_click, MapsKt.mapOf(new Pair[]{TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId), TuplesKt.to("has_instruction", Boolean.valueOf(true ^ (str == null || StringsKt.isBlank(str))))}));
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ocrActivityV9.showLoading(string, false);
        ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).resumeWithInstructions(ocrActivityV9.P(), str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit w0(OcrActivityV9 ocrActivityV9) {
        FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
        String activeQuestionId = ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).getActiveQuestionId();
        if (activeQuestionId == null) {
            activeQuestionId = "";
        }
        firebaseLogger.logEvent(FirebaseEvent.incomplete_skip_click, MapsKt.mapOf(TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, activeQuestionId)));
        String string = StringUtils.getString(R.string.analyzing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ocrActivityV9.showLoading(string, false);
        ((OcrActivityV9ViewModel) ocrActivityV9.getMViewModel()).resumeWithInstructions(ocrActivityV9.P(), null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AppResolveDetailViewModelV3 x0() {
        return App.INSTANCE.getSolveVMV3();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O() {
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setMultiplePhotoLocked(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Photograph_Add_More_Click);
        final String originalPath = ((OcrActivityV9ViewModel) getMViewModel()).getOriginalPath();
        if (originalPath == null) {
            return;
        }
        final RectF cropRectInImage = ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.getCropRectInImage();
        final boolean zIsGuideTextHidden = ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.isGuideTextHidden();
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.cropForAddMore(new Function1() { // from class: com.mathsolvenow.panda.ui.ocr.v9.f
            public final Object invoke(Object obj) {
                return OcrActivityV9.Y(this.a, originalPath, cropRectInImage, zIsGuideTextHidden, (String) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0() {
        ((ActivityOcrBinding) getMDatabind()).groupOldOcr.setVisibility(8);
        RectF cropRect = ((OcrActivityV9ViewModel) getMViewModel()).getCropRect();
        if (cropRect == null) {
            cropRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        String originalPath = ((OcrActivityV9ViewModel) getMViewModel()).getOriginalPath();
        if (originalPath == null) {
            ToastUtils.showShort(R.string.solvely_fail);
            finish();
            return;
        }
        File file = new File(originalPath);
        Uri uriFromFile = Uri.fromFile(file);
        Uri uriFromFile2 = Uri.fromFile(new File(file.getParent(), FilesKt.getNameWithoutExtension(file) + OcrUCropView.CROP_LAST_NAME));
        Intrinsics.checkNotNull(uriFromFile);
        Intrinsics.checkNotNull(uriFromFile2);
        c0(uriFromFile, uriFromFile2, cropRect);
        O();
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.photo_crop_confirm_page);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c0(Uri inputUri, Uri outputUri, RectF cropRect) {
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setVisibility(0);
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setViewData(inputUri, outputUri, cropRect);
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setCallback(new MultiPhotoOcrUCropView.Callback() { // from class: com.mathsolvenow.panda.ui.ocr.v9.OcrActivityV9$setupMultiPhotoCropView$1
            @Override // com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView.Callback
            public void onAddMoreClick() {
                this.a.X();
            }

            @Override // com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView.Callback
            public void onCancel() {
                this.a.finish();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView.Callback
            public void onConfirmCrop(String cropPath) {
                ((OcrActivityV9ViewModel) this.a.getMViewModel()).onCropConfirmed(cropPath, this.a.P());
            }

            @Override // com.mathsolvenow.panda.ui.view.MultiPhotoOcrUCropView.Callback
            public void onConfirmCropFail(Throwable t) {
                Intrinsics.checkNotNullParameter(t, "t");
                ToastUtils.showShort(R.string.solvely_fail);
                LogUtils.INSTANCE.debugInfo("OcrActivityV9", "裁剪失败: " + t.getMessage());
            }
        });
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setOnAISelectCallback(new Function2() { // from class: com.mathsolvenow.panda.ui.ocr.v9.o
            public final Object invoke(Object obj, Object obj2) {
                return OcrActivityV9.d0(this.a, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
        ((ActivityOcrBinding) getMDatabind()).multiPhotoOcrCropView.setOnLockedClickCallback(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.p
            public final Object invoke() {
                return OcrActivityV9.e0(this.a);
            }
        });
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        LifecycleOwnerKt.getLifecycleScope(this).launchWhenStarted(new AnonymousClass1(null));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        RectF rectF;
        TeXViewPreloader teXViewPreloader = TeXViewPreloader.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        teXViewPreloader.preload(applicationContext, TeXViewPreloader.TeXViewType.V4);
        Context applicationContext2 = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        teXViewPreloader.preload(applicationContext2, TeXViewPreloader.TeXViewType.V3);
        float[] floatArrayExtra = getIntent().getFloatArrayExtra("cropRect");
        if (floatArrayExtra == null) {
            rectF = null;
        } else {
            if (floatArrayExtra.length != 4) {
                floatArrayExtra = null;
            }
            if (floatArrayExtra != null) {
                rectF = new RectF(floatArrayExtra[0], floatArrayExtra[1], floatArrayExtra[2], floatArrayExtra[3]);
            } else {
                rectF = null;
            }
        }
        ((OcrActivityV9ViewModel) getMViewModel()).initArgs(getIntent().getStringExtra("oPath"), getIntent().getStringExtra("cPath"), getIntent().getBooleanExtra("fromScan", false), rectF, getIntent().hasExtra("isMultipleMode") ? Boolean.valueOf(getIntent().getBooleanExtra("isMultipleMode", false)) : null);
        addLoadingObserve(P());
        String originalPath = ((OcrActivityV9ViewModel) getMViewModel()).getOriginalPath();
        if (originalPath == null || originalPath.length() == 0) {
            ToastUtils.showShort(R.string.solvely_fail);
            finish();
        } else {
            b0();
            ((ActivityOcrBinding) getMDatabind()).back.setOnClickListener(new View.OnClickListener() { // from class: com.mathsolvenow.panda.ui.ocr.v9.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OcrActivityV9.V(this.a, view);
                }
            });
            LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).observe(this, new Observer() { // from class: com.mathsolvenow.panda.ui.ocr.v9.v
                public final void onChanged(Object obj) {
                    OcrActivityV9.W(this.a, (Boolean) obj);
                }
            });
        }
    }

    public final void l0() {
        final OcrFailDialog ocrFailDialog = new OcrFailDialog();
        String string = StringUtils.getString(R.string.disconnected);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = StringUtils.getString(R.string.you_are_currently_offline);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = StringUtils.getString(R.string.try_again);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ocrFailDialog.initData(string, string2, string3, true);
        ocrFailDialog.setNextClick(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.w
            public final Object invoke() {
                return OcrActivityV9.m0(this.a, ocrFailDialog);
            }
        });
        ocrFailDialog.setBackClick(new Function0() { // from class: com.mathsolvenow.panda.ui.ocr.v9.x
            public final Object invoke() {
                return OcrActivityV9.n0(ocrFailDialog);
            }
        });
        ocrFailDialog.show(getSupportFragmentManager(), "ocrNetFailDialog");
    }

    @Override // com.mathsolvenow.libbase.activity.BaseVmActivity
    public boolean navigationBarContrastEnforced() {
        return false;
    }

    public void onResume() {
        super/*androidx.fragment.app.FragmentActivity*/.onResume();
        if (this.isShowVipDialog && this.isBuySuccess) {
            a0();
        }
    }
}
