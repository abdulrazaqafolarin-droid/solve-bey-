package com.mathsolvenow.panda.ui.login.qr;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.Preview;
import androidx.camera.core.UseCase;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.google.common.util.concurrent.ListenableFuture;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.hjq.shape.layout.ShapeLinearLayout;
import com.hjq.shape.view.ShapeTextView;
import com.mathsolvenow.libbase.ext.view.ViewExtKt;
import com.mathsolvenow.libbaseimpl.base.BaseActivity;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.databinding.ActivityQrLoginBinding;
import com.mathsolvenow.panda.ui.login.LoginActivity;
import com.mathsolvenow.panda.ui.vip.VipBuyMoreAIActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0019\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0005R\u001c\u0010\u001c\u001a\n \u0019*\u0004\u0018\u00010\u00180\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010=\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginActivity;", "Lcom/mathsolvenow/libbaseimpl/base/BaseActivity;", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginViewModel;", "Lcom/mathsolvenow/panda/databinding/ActivityQrLoginBinding;", "<init>", "()V", "", "M", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "createObserver", "onPause", "onStop", "onDestroy", "L", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;", "state", "K", "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;)V", "Q", "S", "B", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "Ljava/util/concurrent/ExecutorService;", "cameraExecutor", "Lcom/mathsolvenow/panda/ui/login/qr/QrFrameDecoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/ui/login/qr/QrFrameDecoder;", "decoder", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "c", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "cameraProvider", "Landroidx/camera/core/Preview;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/camera/core/Preview;", "preview", "Landroidx/camera/core/ImageAnalysis;", "e", "Landroidx/camera/core/ImageAnalysis;", "analysis", "", "f", "I", "cameraGeneration", "", "g", "Z", "permissionDeniedPermanently", "Landroid/animation/ObjectAnimator;", "h", "Landroid/animation/ObjectAnimator;", "scanAnimator", "i", "Lkotlin/Lazy;", "D", "()Z", "fromMe", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQrLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QrLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n256#2,2:264\n256#2,2:266\n256#2,2:268\n256#2,2:270\n256#2,2:272\n256#2,2:274\n256#2,2:276\n256#2,2:278\n254#2,4:280\n256#2,2:284\n163#2,2:287\n256#2,2:289\n256#2,2:291\n256#2,2:293\n1#3:286\n*S KotlinDebug\n*F\n+ 1 QrLoginActivity.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginActivity\n*L\n133#1:264,2\n134#1:266,2\n137#1:268,2\n138#1:270,2\n139#1:272,2\n140#1:274,2\n141#1:276,2\n142#1:278,2\n144#1:280,4\n229#1:284,2\n59#1:287,2\n201#1:289,2\n203#1:291,2\n213#1:293,2\n*E\n"})
public final class QrLoginActivity extends BaseActivity<QrLoginViewModel, ActivityQrLoginBinding> {

    @NotNull
    public static final String EXTRA_FROM_ME = "qr_from_me";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public ProcessCameraProvider cameraProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Preview preview;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ImageAnalysis analysis;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int cameraGeneration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean permissionDeniedPermanently;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public ObjectAnimator scanAnimator;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ExecutorService cameraExecutor = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final QrFrameDecoder decoder = new QrFrameDecoder();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy fromMe = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.login.qr.j
        public final Object invoke() {
            return Boolean.valueOf(QrLoginActivity.C(this.a));
        }
    });

    /* JADX INFO: compiled from: QrLoginActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QrLoginError.values().length];
            try {
                iArr[QrLoginError.INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QrLoginError.EXPIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QrLoginError.SESSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QrLoginError.AUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QrLoginStage.values().length];
            try {
                iArr2[QrLoginStage.SCANNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[QrLoginStage.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[QrLoginStage.LOGIN_REQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[QrLoginStage.SIGNING_IN.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[QrLoginStage.SAME_ACCOUNT.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[QrLoginStage.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[QrLoginStage.ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: QrLoginActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1", f = "QrLoginActivity.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: QrLoginActivity.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1$1", f = "QrLoginActivity.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ QrLoginActivity this$0;

            /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: QrLoginActivity.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "state", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$createObserver$1$1$1", f = "QrLoginActivity.kt", i = {0}, l = {108}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
            public static final class C00461 extends SuspendLambda implements Function2<QrLoginState, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ QrLoginActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00461(QrLoginActivity qrLoginActivity, Continuation<? super C00461> continuation) {
                    super(2, continuation);
                    this.this$0 = qrLoginActivity;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(QrLoginState qrLoginState, Continuation<? super Unit> continuation) {
                    return create(qrLoginState, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00461 c00461 = new C00461(this.this$0, continuation);
                    c00461.L$0 = obj;
                    return c00461;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    QrLoginState qrLoginState;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        QrLoginState qrLoginState2 = (QrLoginState) this.L$0;
                        this.this$0.K(qrLoginState2);
                        if (qrLoginState2.getStage() == QrLoginStage.SUCCESS || (qrLoginState2.getStage() == QrLoginStage.LOGIN_REQUIRED && !this.this$0.D())) {
                            this.L$0 = qrLoginState2;
                            this.label = 1;
                            if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            qrLoginState = qrLoginState2;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qrLoginState = (QrLoginState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (qrLoginState.getStage() == QrLoginStage.SUCCESS) {
                        this.this$0.setResult(-1);
                    }
                    this.this$0.finish();
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00451(QrLoginActivity qrLoginActivity, Continuation<? super C00451> continuation) {
                super(2, continuation);
                this.this$0 = qrLoginActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00451(this.this$0, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow<QrLoginState> state = ((QrLoginViewModel) this.this$0.getMViewModel()).getState();
                    C00461 c00461 = new C00461(this.this$0, null);
                    this.label = 1;
                    if (FlowKt.collectLatest(state, c00461, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QrLoginActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QrLoginActivity qrLoginActivity = QrLoginActivity.this;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                C00451 c00451 = new C00451(qrLoginActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(qrLoginActivity, state, c00451, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$initView$3, reason: invalid class name */
    /* JADX INFO: compiled from: QrLoginActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/mathsolvenow/panda/ui/login/qr/QrLoginActivity$initView$3", "Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;", "onFragmentDetached", "", "fm", "Landroidx/fragment/app/FragmentManager;", "fragment", "Landroidx/fragment/app/Fragment;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnonymousClass3 extends FragmentManager.FragmentLifecycleCallbacks {
        public AnonymousClass3() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void b(QrLoginActivity qrLoginActivity) throws NoWhenBranchMatchedException {
            if (qrLoginActivity.isFinishing() || qrLoginActivity.isDestroyed() || !qrLoginActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                return;
            }
            qrLoginActivity.K((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onFragmentDetached(FragmentManager fm, Fragment fragment) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (fragment instanceof QrGuideSheet) {
                View root = ((ActivityQrLoginBinding) QrLoginActivity.this.getMDatabind()).getRoot();
                final QrLoginActivity qrLoginActivity = QrLoginActivity.this;
                root.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.login.qr.m
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    @Override // java.lang.Runnable
                    public final void run() throws NoWhenBranchMatchedException {
                        QrLoginActivity.AnonymousClass3.b(qrLoginActivity);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean C(QrLoginActivity qrLoginActivity) {
        return qrLoginActivity.getIntent().getBooleanExtra(EXTRA_FROM_ME, false);
    }

    public static final WindowInsetsCompat E(View view, WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "insets");
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(insets.left, insets.top, insets.right, insets.bottom);
        return windowInsetsCompat;
    }

    public static final Unit F(QrLoginActivity qrLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (!qrLoginActivity.getSupportFragmentManager().isStateSaved() && qrLoginActivity.getSupportFragmentManager().findFragmentByTag("qrGuide") == null) {
            qrLoginActivity.S();
            new QrGuideSheet().show(qrLoginActivity.getSupportFragmentManager(), "qrGuide");
        }
        return Unit.INSTANCE;
    }

    public static final Unit G(QrLoginActivity qrLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        qrLoginActivity.B();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit H(QrLoginActivity qrLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        if (qrLoginActivity.permissionDeniedPermanently) {
            XXPermissions.startPermissionActivity(qrLoginActivity, new String[]{"android.permission.CAMERA"});
        } else {
            qrLoginActivity.L();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit I(QrLoginActivity qrLoginActivity, View view) {
        Intrinsics.checkNotNullParameter(view, "it");
        qrLoginActivity.startActivity(new Intent((Context) qrLoginActivity, (Class<?>) LoginActivity.class));
        qrLoginActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J(QrLoginActivity qrLoginActivity, View view) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "it");
        ((QrLoginViewModel) qrLoginActivity.getMViewModel()).reset();
        qrLoginActivity.K((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void M() {
        if (this.analysis != null) {
            return;
        }
        final int i = this.cameraGeneration + 1;
        this.cameraGeneration = i;
        final ListenableFuture companion = ProcessCameraProvider.Companion.getInstance(this);
        companion.addListener(new Runnable() { // from class: com.mathsolvenow.panda.ui.login.qr.b
            @Override // java.lang.Runnable
            public final void run() {
                QrLoginActivity.N(i, this, companion);
            }
        }, ContextCompat.getMainExecutor(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void N(final int i, final QrLoginActivity qrLoginActivity, ListenableFuture listenableFuture) {
        if (i == qrLoginActivity.cameraGeneration && !qrLoginActivity.isFinishing() && !qrLoginActivity.isDestroyed() && qrLoginActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && ((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue()).getStage() == QrLoginStage.SCANNING && qrLoginActivity.getSupportFragmentManager().findFragmentByTag("qrGuide") == null) {
            try {
                ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) listenableFuture.get();
                qrLoginActivity.cameraProvider = processCameraProvider;
                UseCase useCaseBuild = new Preview.Builder().build();
                useCaseBuild.setSurfaceProvider(((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).cameraPreview.getSurfaceProvider());
                Intrinsics.checkNotNullExpressionValue(useCaseBuild, "also(...)");
                UseCase useCaseBuild2 = new ImageAnalysis.Builder().setBackpressureStrategy(0).build();
                Intrinsics.checkNotNullExpressionValue(useCaseBuild2, "build(...)");
                qrLoginActivity.preview = useCaseBuild;
                qrLoginActivity.analysis = useCaseBuild2;
                useCaseBuild2.setAnalyzer(qrLoginActivity.cameraExecutor, new ImageAnalysis.Analyzer() { // from class: com.mathsolvenow.panda.ui.login.qr.k
                    public final void analyze(ImageProxy imageProxy) {
                        QrLoginActivity.O(this.a, i, imageProxy);
                    }
                });
                CameraSelector cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA;
                Intrinsics.checkNotNullExpressionValue(cameraSelector, "DEFAULT_BACK_CAMERA");
                processCameraProvider.bindToLifecycle(qrLoginActivity, cameraSelector, new UseCase[]{useCaseBuild, useCaseBuild2});
                qrLoginActivity.Q();
            } catch (Exception unused) {
                qrLoginActivity.S();
                ShapeTextView shapeTextView = ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).tvStatus;
                Intrinsics.checkNotNullExpressionValue(shapeTextView, "tvStatus");
                shapeTextView.setVisibility(0);
                ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).tvStatus.setText(R.string.qr_login_camera_unavailable);
                ShapeTextView shapeTextView2 = ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).btnRetry;
                Intrinsics.checkNotNullExpressionValue(shapeTextView2, "btnRetry");
                shapeTextView2.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void O(final QrLoginActivity qrLoginActivity, final int i, ImageProxy imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "frame");
        try {
            if (((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue()).getStage() == QrLoginStage.SCANNING) {
                ImageProxy.PlaneProxy planeProxy = imageProxy.getPlanes()[0];
                QrFrameDecoder qrFrameDecoder = qrLoginActivity.decoder;
                ByteBuffer buffer = planeProxy.getBuffer();
                Intrinsics.checkNotNullExpressionValue(buffer, "getBuffer(...)");
                final String strDecode = qrFrameDecoder.decode(buffer, imageProxy.getWidth(), imageProxy.getHeight(), planeProxy.getRowStride(), planeProxy.getPixelStride());
                if (strDecode != null) {
                    qrLoginActivity.runOnUiThread(new Runnable() { // from class: com.mathsolvenow.panda.ui.login.qr.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            QrLoginActivity.P(i, qrLoginActivity, strDecode);
                        }
                    });
                }
            }
        } finally {
            imageProxy.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(int i, QrLoginActivity qrLoginActivity, String str) {
        if (i == qrLoginActivity.cameraGeneration && qrLoginActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            ((QrLoginViewModel) qrLoginActivity.getMViewModel()).scan(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void R(QrLoginActivity qrLoginActivity) {
        if (qrLoginActivity.analysis != null && qrLoginActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) && ((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue()).getStage() == QrLoginStage.SCANNING && qrLoginActivity.scanAnimator == null) {
            AppCompatImageView appCompatImageView = ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).scanLine;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "scanLine");
            appCompatImageView.setVisibility(0);
            int i = ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).scanLine.getLayoutParams().height;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).scanLine, (Property<AppCompatImageView, Float>) View.TRANSLATION_Y, (-i) / 2.0f, ((ActivityQrLoginBinding) qrLoginActivity.getMDatabind()).cameraContainer.getHeight() - i);
            objectAnimatorOfFloat.setDuration(2000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
            qrLoginActivity.scanAnimator = objectAnimatorOfFloat;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        if (((QrLoginState) ((QrLoginViewModel) getMViewModel()).getState().getValue()).getStage() == QrLoginStage.SIGNING_IN) {
            return;
        }
        ((QrLoginViewModel) getMViewModel()).reset();
        finish();
    }

    public final boolean D() {
        return ((Boolean) this.fromMe.getValue()).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void K(QrLoginState state) throws NoWhenBranchMatchedException {
        boolean z;
        String string;
        int i;
        QrLoginStage stage = state.getStage();
        QrLoginStage qrLoginStage = QrLoginStage.SCANNING;
        boolean z2 = stage == qrLoginStage && getSupportFragmentManager().findFragmentByTag("qrGuide") == null;
        boolean zIsGranted = XXPermissions.isGranted(this, new String[]{"android.permission.CAMERA"});
        ShapeTextView shapeTextView = ((ActivityQrLoginBinding) getMDatabind()).btnPermission;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnPermission");
        shapeTextView.setVisibility(z2 && !zIsGranted ? 0 : 8);
        ShapeTextView shapeTextView2 = ((ActivityQrLoginBinding) getMDatabind()).btnRetry;
        Intrinsics.checkNotNullExpressionValue(shapeTextView2, "btnRetry");
        shapeTextView2.setVisibility(8);
        ((ActivityQrLoginBinding) getMDatabind()).btnClose.setEnabled(state.getStage() != QrLoginStage.SIGNING_IN);
        boolean z3 = state.getStage() == QrLoginStage.SUCCESS;
        NestedScrollView nestedScrollView = ((ActivityQrLoginBinding) getMDatabind()).successPanel;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "successPanel");
        nestedScrollView.setVisibility(z3 ? 0 : 8);
        FrameLayout frameLayout = ((ActivityQrLoginBinding) getMDatabind()).cameraContainer;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "cameraContainer");
        frameLayout.setVisibility(!z3 ? 0 : 8);
        NestedScrollView nestedScrollView2 = ((ActivityQrLoginBinding) getMDatabind()).scrollControls;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView2, "scrollControls");
        nestedScrollView2.setVisibility(!z3 ? 0 : 8);
        AppCompatTextView appCompatTextView = ((ActivityQrLoginBinding) getMDatabind()).tvTitle;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "tvTitle");
        appCompatTextView.setVisibility(!z3 ? 0 : 8);
        AppCompatImageButton appCompatImageButton = ((ActivityQrLoginBinding) getMDatabind()).btnClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageButton, "btnClose");
        appCompatImageButton.setVisibility(!z3 ? 0 : 8);
        ShapeLinearLayout shapeLinearLayout = ((ActivityQrLoginBinding) getMDatabind()).loginCard;
        Intrinsics.checkNotNullExpressionValue(shapeLinearLayout, "loginCard");
        QrLoginStage stage2 = state.getStage();
        QrLoginStage qrLoginStage2 = QrLoginStage.LOGIN_REQUIRED;
        shapeLinearLayout.setVisibility(stage2 == qrLoginStage2 && D() ? 0 : 8);
        ((ActivityQrLoginBinding) getMDatabind()).tvStepTwo.setText((state.getStage() == qrLoginStage2 && D()) ? R.string.qr_login_step_login : R.string.qr_login_step_two);
        ShapeTextView shapeTextView3 = ((ActivityQrLoginBinding) getMDatabind()).tvStatus;
        Intrinsics.checkNotNullExpressionValue(shapeTextView3, "tvStatus");
        if (z3) {
            z = false;
        } else {
            ShapeLinearLayout shapeLinearLayout2 = ((ActivityQrLoginBinding) getMDatabind()).loginCard;
            Intrinsics.checkNotNullExpressionValue(shapeLinearLayout2, "loginCard");
            if (shapeLinearLayout2.getVisibility() == 0 || (state.getStage() == qrLoginStage && zIsGranted)) {
                z = false;
            } else {
                z = true;
            }
        }
        shapeTextView3.setVisibility(z ? 0 : 8);
        ShapeTextView shapeTextView4 = ((ActivityQrLoginBinding) getMDatabind()).tvStatus;
        switch (WhenMappings.$EnumSwitchMapping$1[state.getStage().ordinal()]) {
            case 1:
                string = getString(zIsGranted ? R.string.qr_login_scanning : R.string.qr_login_camera);
                break;
            case 2:
                string = getString(R.string.qr_login_loading);
                break;
            case 3:
                string = getString(R.string.qr_login_mobile_required);
                break;
            case 4:
                string = getString(R.string.qr_login_signing_in);
                break;
            case 5:
                string = getString(R.string.qr_login_same_account, state.getEmail());
                break;
            case 6:
                string = "";
                break;
            case 7:
                QrLoginError error = state.getError();
                int i2 = error == null ? -1 : WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
                if (i2 == 1) {
                    i = R.string.qr_login_invalid;
                } else if (i2 == 2) {
                    i = R.string.qr_login_expired;
                } else if (i2 != 3) {
                    i = i2 != 4 ? R.string.qr_login_network : R.string.qr_login_auth_failed;
                } else {
                    i = R.string.qr_login_session;
                }
                string = getString(i);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        shapeTextView4.setText(string);
        ((ActivityQrLoginBinding) getMDatabind()).tvSuccessDescription.setText(state.getMobileToWeb() ? R.string.qr_login_success_web : R.string.qr_login_success_mobile);
        ((ActivityQrLoginBinding) getMDatabind()).tvSuccessEmail.setText(state.getEmail());
        if (z2 && zIsGranted && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            M();
        } else {
            S();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L() {
        XXPermissions.with(this).permission(new String[]{"android.permission.CAMERA"}).request(new OnPermissionCallback() { // from class: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity$requestCamera$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public void onDenied(List<String> permissions, boolean doNotAskAgain) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                this.a.permissionDeniedPermanently = doNotAskAgain;
                if (this.a.isFinishing() || this.a.isDestroyed()) {
                    return;
                }
                QrLoginActivity qrLoginActivity = this.a;
                qrLoginActivity.K((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue());
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public void onGranted(List<String> permissions, boolean allGranted) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                if (!allGranted || this.a.isFinishing() || this.a.isDestroyed()) {
                    return;
                }
                QrLoginActivity qrLoginActivity = this.a;
                qrLoginActivity.K((QrLoginState) ((QrLoginViewModel) qrLoginActivity.getMViewModel()).getState().getValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q() {
        ((ActivityQrLoginBinding) getMDatabind()).scanLine.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.login.qr.c
            @Override // java.lang.Runnable
            public final void run() {
                QrLoginActivity.R(this.a);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S() {
        ProcessCameraProvider processCameraProvider;
        ProcessCameraProvider processCameraProvider2;
        ObjectAnimator objectAnimator = this.scanAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.scanAnimator = null;
        AppCompatImageView appCompatImageView = ((ActivityQrLoginBinding) getMDatabind()).scanLine;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView, "scanLine");
        appCompatImageView.setVisibility(8);
        this.cameraGeneration++;
        ImageAnalysis imageAnalysis = this.analysis;
        if (imageAnalysis != null) {
            imageAnalysis.clearAnalyzer();
        }
        UseCase useCase = this.analysis;
        if (useCase != null && (processCameraProvider2 = this.cameraProvider) != null) {
            processCameraProvider2.unbind(new UseCase[]{useCase});
        }
        UseCase useCase2 = this.preview;
        if (useCase2 != null && (processCameraProvider = this.cameraProvider) != null) {
            processCameraProvider.unbind(new UseCase[]{useCase2});
        }
        this.analysis = null;
        this.preview = null;
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void createObserver() {
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity, com.mathsolvenow.libbase.activity.BaseVmActivity
    public void initView(@Nullable Bundle savedInstanceState) {
        ViewCompat.setOnApplyWindowInsetsListener(((ActivityQrLoginBinding) getMDatabind()).layoutRoot, new OnApplyWindowInsetsListener() { // from class: com.mathsolvenow.panda.ui.login.qr.d
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return QrLoginActivity.E(view, windowInsetsCompat);
            }
        });
        LinearLayout linearLayout = ((ActivityQrLoginBinding) getMDatabind()).guide;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "guide");
        ViewExtKt.clickNoRepeat$default(linearLayout, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.qr.e
            public final Object invoke(Object obj) {
                return QrLoginActivity.F(this.a, (View) obj);
            }
        }, 1, null);
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new AnonymousClass3(), false);
        AppCompatImageButton appCompatImageButton = ((ActivityQrLoginBinding) getMDatabind()).btnClose;
        Intrinsics.checkNotNullExpressionValue(appCompatImageButton, "btnClose");
        ViewExtKt.clickNoRepeat$default(appCompatImageButton, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.qr.f
            public final Object invoke(Object obj) {
                return QrLoginActivity.G(this.a, (View) obj);
            }
        }, 1, null);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.mathsolvenow.panda.ui.login.qr.QrLoginActivity.initView.5
            {
                super(true);
            }

            public void handleOnBackPressed() {
                QrLoginActivity.this.B();
            }
        });
        ShapeTextView shapeTextView = ((ActivityQrLoginBinding) getMDatabind()).btnPermission;
        Intrinsics.checkNotNullExpressionValue(shapeTextView, "btnPermission");
        ViewExtKt.clickNoRepeat$default(shapeTextView, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.qr.g
            public final Object invoke(Object obj) {
                return QrLoginActivity.H(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView2 = ((ActivityQrLoginBinding) getMDatabind()).btnLoginOnMobile;
        Intrinsics.checkNotNullExpressionValue(shapeTextView2, "btnLoginOnMobile");
        ViewExtKt.clickNoRepeat$default(shapeTextView2, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.qr.h
            public final Object invoke(Object obj) {
                return QrLoginActivity.I(this.a, (View) obj);
            }
        }, 1, null);
        ShapeTextView shapeTextView3 = ((ActivityQrLoginBinding) getMDatabind()).btnRetry;
        Intrinsics.checkNotNullExpressionValue(shapeTextView3, "btnRetry");
        ViewExtKt.clickNoRepeat$default(shapeTextView3, 0L, new Function1() { // from class: com.mathsolvenow.panda.ui.login.qr.i
            public final Object invoke(Object obj) {
                return QrLoginActivity.J(this.a, (View) obj);
            }
        }, 1, null);
        if (savedInstanceState == null) {
            FirebaseLogger.INSTANCE.logEvent("QRcode_Scan_Page_Viewed", MapsKt.mapOf(TuplesKt.to("source", D() ? VipBuyMoreAIActivity.FROM_HOME : "login")));
        }
        if (XXPermissions.isGranted(this, new String[]{"android.permission.CAMERA"})) {
            return;
        }
        L();
    }

    @Override // com.mathsolvenow.libbaseimpl.base.BaseActivity
    public void onDestroy() {
        S();
        this.cameraExecutor.shutdown();
        super.onDestroy();
    }

    public void onPause() {
        S();
        super/*androidx.fragment.app.FragmentActivity*/.onPause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onStop() {
        if (!isChangingConfigurations()) {
            ((QrLoginViewModel) getMViewModel()).reset();
        }
        super.onStop();
    }
}
