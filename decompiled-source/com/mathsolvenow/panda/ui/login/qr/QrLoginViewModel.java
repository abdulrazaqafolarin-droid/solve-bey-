package com.mathsolvenow.panda.ui.login.qr;

import androidx.lifecycle.ViewModelKt;
import com.google.firebase.auth.FirebaseUser;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.ui.login.LoginViewModelKt;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "value", "", "scan", "(Ljava/lang/String;)V", "reset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "startingUid", "Ljava/lang/String;", "startingLocalUid", "", "startingLoggedIn", "Z", "confirmedUid", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginFlow;", "flow", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QrLoginViewModel extends BaseViewModel {

    @Nullable
    private String confirmedUid;

    @NotNull
    private final QrLoginFlow flow;

    @Nullable
    private final String startingLocalUid;
    private final boolean startingLoggedIn;

    @Nullable
    private final String startingUid;

    @NotNull
    private final StateFlow<QrLoginState> state;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginViewModel$scan$1, reason: invalid class name */
    /* JADX INFO: compiled from: QrLoginViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginViewModel$scan$1", f = "QrLoginViewModel.kt", i = {1}, l = {103, 107}, m = "invokeSuspend", n = {"result"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $value;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$value = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QrLoginViewModel.this.new AnonymousClass1(this.$value, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0074  */
        public final Object invokeSuspend(Object obj) {
            QrLoginState qrLoginState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qrLoginState = (QrLoginState) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (QrLoginViewModel.this.getState().getValue() == qrLoginState) {
                    QrLoginViewModel.this.flow.reset();
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            QrLoginFlow qrLoginFlow = QrLoginViewModel.this.flow;
            String str = this.$value;
            this.label = 1;
            if (qrLoginFlow.scan(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            QrLoginState qrLoginState2 = (QrLoginState) QrLoginViewModel.this.getState().getValue();
            if (qrLoginState2.getStage() == QrLoginStage.SAME_ACCOUNT || (qrLoginState2.getStage() == QrLoginStage.ERROR && qrLoginState2.getError() != QrLoginError.SESSION)) {
                this.L$0 = qrLoginState2;
                this.label = 2;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qrLoginState = qrLoginState2;
                if (QrLoginViewModel.this.getState().getValue() == qrLoginState) {
                    QrLoginViewModel.this.flow.reset();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public QrLoginViewModel() {
        FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
        this.startingUid = currentUser != null ? currentUser.getUid() : null;
        UserManager userManager = UserManager.INSTANCE;
        UserInfo userInfoData = userManager.getUserInfoData();
        this.startingLocalUid = userInfoData != null ? userInfoData.getUserID() : null;
        this.startingLoggedIn = userManager.isRealLoggedIn();
        QrLoginFlow qrLoginFlow = new QrLoginFlow(new QrLoginViewModel$flow$1(this));
        this.flow = qrLoginFlow;
        this.state = qrLoginFlow.getState();
    }

    public final void b() {
        String str = this.confirmedUid;
        if (str != null) {
            FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
            if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, str)) {
                UserManager userManager = UserManager.INSTANCE;
                UserInfo userInfoData = userManager.getUserInfoData();
                if (Intrinsics.areEqual(userInfoData != null ? userInfoData.getUserID() : null, str) && userManager.isRealLoggedIn()) {
                    return;
                }
            }
            throw new QrLoginSessionChanged();
        }
        if (this.startingLoggedIn) {
            FirebaseUser currentUser2 = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
            if (Intrinsics.areEqual(currentUser2 != null ? currentUser2.getUid() : null, this.startingUid)) {
                UserManager userManager2 = UserManager.INSTANCE;
                UserInfo userInfoData2 = userManager2.getUserInfoData();
                if (Intrinsics.areEqual(userInfoData2 != null ? userInfoData2.getUserID() : null, this.startingLocalUid) && userManager2.isRealLoggedIn()) {
                    return;
                }
            }
        }
        throw new QrLoginSessionChanged();
    }

    @NotNull
    public final StateFlow<QrLoginState> getState() {
        return this.state;
    }

    public final void reset() {
        this.flow.reset();
    }

    public final void scan(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(value, null), 3, (Object) null);
    }
}
