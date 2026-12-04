package com.mathsolvenow.panda.ui.login.qr;

import com.inmobi.media.core.config.models.CrashConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0015\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u0019\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0082@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u001d\u0010\nJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\"R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020$0'8\u0006¢\u0006\f\n\u0004\b\u0015\u0010(\u001a\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010-¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginFlow;", "", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginGateway;", "gateway", "<init>", "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginGateway;)V", "", "value", "", "scan", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "()V", "id", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;", "account", "f", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginAccount;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "email", "", "mobileToWeb", "c", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;", DataSchemeDataSource.SCHEME_DATA, "e", "(Ljava/lang/String;Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginData;)Ljava/lang/String;", "a", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;", "error", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/ui/login/qr/QrLoginError;)V", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginGateway;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/mathsolvenow/panda/ui/login/qr/QrLoginState;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "mutableState", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "", "I", "generation", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQrLoginFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QrLoginFlow.kt\ncom/mathsolvenow/panda/ui/login/qr/QrLoginFlow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n1#2:148\n*E\n"})
public final class QrLoginFlow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final QrLoginGateway gateway;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final MutableStateFlow<QrLoginState> mutableState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final StateFlow<QrLoginState> state;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int generation;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.qr.QrLoginFlow$scan$1, reason: invalid class name */
    /* JADX INFO: compiled from: QrLoginFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginFlow", f = "QrLoginFlow.kt", i = {0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5}, l = {52, 57, 60, 63, 64, 67}, m = "scan", n = {"this", "id", "request", "this", "request", "this", "request", "this", "request", "this", "request", "this", "request"}, s = {"L$0", "L$1", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QrLoginFlow.this.scan(null, this);
        }
    }

    public QrLoginFlow(@NotNull QrLoginGateway qrLoginGateway) {
        Intrinsics.checkNotNullParameter(qrLoginGateway, "gateway");
        this.gateway = qrLoginGateway;
        MutableStateFlow<QrLoginState> MutableStateFlow = StateFlowKt.MutableStateFlow(new QrLoginState(null, null, null, false, 15, null));
        this.mutableState = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Continuation<? super Unit> continuation) {
        QrLoginFlow$acknowledge$1 qrLoginFlow$acknowledge$1;
        if (continuation instanceof QrLoginFlow$acknowledge$1) {
            qrLoginFlow$acknowledge$1 = (QrLoginFlow$acknowledge$1) continuation;
            int i = qrLoginFlow$acknowledge$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qrLoginFlow$acknowledge$1.label = i - Integer.MIN_VALUE;
            } else {
                qrLoginFlow$acknowledge$1 = new QrLoginFlow$acknowledge$1(this, continuation);
            }
        } else {
            qrLoginFlow$acknowledge$1 = new QrLoginFlow$acknowledge$1(this, continuation);
        }
        Object obj = qrLoginFlow$acknowledge$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qrLoginFlow$acknowledge$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                QrLoginGateway qrLoginGateway = this.gateway;
                qrLoginFlow$acknowledge$1.label = 1;
                if (qrLoginGateway.acknowledge(str, qrLoginFlow$acknowledge$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (QrLoginSessionChanged e) {
            throw e;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public final void b(QrLoginError error) {
        this.mutableState.setValue(new QrLoginState(QrLoginStage.ERROR, null, error, false, 10, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, boolean z, Continuation<? super Unit> continuation) {
        QrLoginFlow$finishSync$1 qrLoginFlow$finishSync$1;
        QrLoginFlow qrLoginFlow;
        String str3;
        boolean z2;
        int i;
        if (continuation instanceof QrLoginFlow$finishSync$1) {
            qrLoginFlow$finishSync$1 = (QrLoginFlow$finishSync$1) continuation;
            int i2 = qrLoginFlow$finishSync$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qrLoginFlow$finishSync$1.label = i2 - Integer.MIN_VALUE;
            } else {
                qrLoginFlow$finishSync$1 = new QrLoginFlow$finishSync$1(this, continuation);
            }
        } else {
            qrLoginFlow$finishSync$1 = new QrLoginFlow$finishSync$1(this, continuation);
        }
        Object obj = qrLoginFlow$finishSync$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = qrLoginFlow$finishSync$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int i4 = this.generation;
            qrLoginFlow$finishSync$1.L$0 = this;
            qrLoginFlow$finishSync$1.L$1 = str2;
            qrLoginFlow$finishSync$1.Z$0 = z;
            qrLoginFlow$finishSync$1.I$0 = i4;
            qrLoginFlow$finishSync$1.label = 1;
            if (a(str, qrLoginFlow$finishSync$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            qrLoginFlow = this;
            str3 = str2;
            z2 = z;
            i = i4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = qrLoginFlow$finishSync$1.I$0;
            boolean z3 = qrLoginFlow$finishSync$1.Z$0;
            String str4 = (String) qrLoginFlow$finishSync$1.L$1;
            qrLoginFlow = (QrLoginFlow) qrLoginFlow$finishSync$1.L$0;
            ResultKt.throwOnFailure(obj);
            str3 = str4;
            z2 = z3;
        }
        if (i != qrLoginFlow.generation) {
            return Unit.INSTANCE;
        }
        qrLoginFlow.mutableState.setValue(new QrLoginState(QrLoginStage.SUCCESS, str3, null, z2, 4, null));
        return Unit.INSTANCE;
    }

    public final String d(QrLoginData data) {
        QrLoginAccount iosAccount;
        String email;
        if (data != null && (iosAccount = data.getIosAccount()) != null && (email = iosAccount.getEmail()) != null) {
            if (StringsKt.isBlank(email)) {
                email = null;
            }
            if (email != null) {
                return email;
            }
        }
        return this.gateway.getCurrentEmail();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, QrLoginData qrLoginData, Continuation<? super Unit> continuation) {
        QrLoginFlow$sameAccount$1 qrLoginFlow$sameAccount$1;
        QrLoginFlow qrLoginFlow;
        int i;
        if (continuation instanceof QrLoginFlow$sameAccount$1) {
            qrLoginFlow$sameAccount$1 = (QrLoginFlow$sameAccount$1) continuation;
            int i2 = qrLoginFlow$sameAccount$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qrLoginFlow$sameAccount$1.label = i2 - Integer.MIN_VALUE;
            } else {
                qrLoginFlow$sameAccount$1 = new QrLoginFlow$sameAccount$1(this, continuation);
            }
        } else {
            qrLoginFlow$sameAccount$1 = new QrLoginFlow$sameAccount$1(this, continuation);
        }
        Object obj = qrLoginFlow$sameAccount$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = qrLoginFlow$sameAccount$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.gateway.isLoggedIn()) {
                b(QrLoginError.SESSION);
                return Unit.INSTANCE;
            }
            int i4 = this.generation;
            qrLoginFlow$sameAccount$1.L$0 = this;
            qrLoginFlow$sameAccount$1.L$1 = qrLoginData;
            qrLoginFlow$sameAccount$1.I$0 = i4;
            qrLoginFlow$sameAccount$1.label = 1;
            if (a(str, qrLoginFlow$sameAccount$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            qrLoginFlow = this;
            i = i4;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = qrLoginFlow$sameAccount$1.I$0;
            qrLoginData = (QrLoginData) qrLoginFlow$sameAccount$1.L$1;
            qrLoginFlow = (QrLoginFlow) qrLoginFlow$sameAccount$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (i != qrLoginFlow.generation) {
            return Unit.INSTANCE;
        }
        qrLoginFlow.mutableState.setValue(new QrLoginState(QrLoginStage.SAME_ACCOUNT, qrLoginFlow.d(qrLoginData), null, false, 12, null));
        return Unit.INSTANCE;
    }

    public final Object f(String str, QrLoginAccount qrLoginAccount, Continuation<? super Unit> continuation) {
        String customToken;
        if (qrLoginAccount != null && (customToken = qrLoginAccount.getCustomToken()) != null) {
            if (StringsKt.isBlank(customToken)) {
                customToken = null;
            }
            String str2 = customToken;
            if (str2 != null) {
                if (!this.gateway.canSignIn()) {
                    b(QrLoginError.SESSION);
                    return Unit.INSTANCE;
                }
                this.mutableState.setValue(new QrLoginState(QrLoginStage.SIGNING_IN, null, null, false, 14, null));
                Object objWithContext = BuildersKt.withContext(NonCancellable.INSTANCE, new QrLoginFlow$signIn$2(this, str2, qrLoginAccount, str, null), continuation);
                return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
            }
        }
        b(QrLoginError.NETWORK);
        return Unit.INSTANCE;
    }

    @NotNull
    public final StateFlow<QrLoginState> getState() {
        return this.state;
    }

    public final void reset() {
        if (((QrLoginState) this.state.getValue()).getStage() == QrLoginStage.SIGNING_IN || ((QrLoginState) this.state.getValue()).getStage() == QrLoginStage.SUCCESS) {
            return;
        }
        this.generation++;
        this.mutableState.setValue(new QrLoginState(null, null, null, false, 15, null));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:107:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00df A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e7 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0101 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0108 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x010f A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0122 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0123 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0129 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x016c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0174 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x017c A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x0193 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c7 A[Catch: Exception -> 0x0064, CancellationException -> 0x0067, QrLoginSessionChanged -> 0x006b, TryCatch #4 {QrLoginSessionChanged -> 0x006b, CancellationException -> 0x0067, Exception -> 0x0064, blocks: (B:22:0x0060, B:45:0x00ce, B:47:0x00d4, B:49:0x00d7, B:51:0x00df, B:53:0x00e7, B:54:0x00ed, B:55:0x00f0, B:56:0x00f3, B:57:0x00fa, B:58:0x0101, B:59:0x0108, B:60:0x010f, B:63:0x0123, B:65:0x0129, B:81:0x016d, B:76:0x0153, B:78:0x0159, B:69:0x0132, B:71:0x0138, B:82:0x0174, B:84:0x017c, B:87:0x0193, B:89:0x0199, B:91:0x01a3, B:93:0x01ad, B:94:0x01c1, B:96:0x01c7, B:98:0x01cd), top: B:123:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01cc  */
    @Nullable
    public final Object scan(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String str2;
        int i;
        QrLoginFlow qrLoginFlow;
        QrLoginFlow qrLoginFlow2;
        QrLoginReply qrLoginReply;
        int statusCode;
        QrLoginData data;
        QrLoginAccount webAccount;
        String strD;
        QrLoginData data2;
        Integer loginType;
        QrLoginAccount webAccount2;
        QrLoginData data3;
        QrLoginData data4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objExchange = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure(objExchange);
                if (((QrLoginState) this.state.getValue()).getStage() != QrLoginStage.SCANNING) {
                    return Unit.INSTANCE;
                }
                str2 = QrLoginLink.INSTANCE.parse(str);
                if (str2 == null) {
                    b(QrLoginError.INVALID);
                    return Unit.INSTANCE;
                }
                if (!this.gateway.canSignIn()) {
                    b(QrLoginError.SESSION);
                    return Unit.INSTANCE;
                }
                i = this.generation + 1;
                this.generation = i;
                this.mutableState.setValue(new QrLoginState(QrLoginStage.LOADING, null, null, false, 14, null));
                try {
                    QrLoginGateway qrLoginGateway = this.gateway;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = str2;
                    anonymousClass1.I$0 = i;
                    anonymousClass1.label = 1;
                    objExchange = qrLoginGateway.exchange(str2, anonymousClass1);
                    if (objExchange == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    qrLoginFlow2 = this;
                    qrLoginReply = (QrLoginReply) objExchange;
                    if (i != qrLoginFlow2.generation) {
                        return Unit.INSTANCE;
                    }
                    if (!qrLoginFlow2.gateway.canSignIn()) {
                        qrLoginFlow2.b(QrLoginError.SESSION);
                        return Unit.INSTANCE;
                    }
                    statusCode = qrLoginReply.getStatusCode();
                    switch (statusCode) {
                        case CrashConfig.DEFAULT_MAX_NO_OF_LINES /* 200 */:
                            if (qrLoginFlow2.gateway.isLoggedIn()) {
                                strD = qrLoginFlow2.d(qrLoginReply.getData());
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 2;
                                if (qrLoginFlow2.c(str2, strD, true, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else if (qrLoginReply.getData() == null && qrLoginReply.getData().getIosAccount() == null && qrLoginReply.getData().getWebAccount() == null) {
                                qrLoginFlow2.mutableState.setValue(new QrLoginState(QrLoginStage.LOGIN_REQUIRED, null, null, false, 14, null));
                            } else {
                                data = qrLoginReply.getData();
                                if (data != null) {
                                    webAccount = data.getWebAccount();
                                } else {
                                    webAccount = null;
                                }
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 3;
                                if (qrLoginFlow2.f(str2, webAccount, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            break;
                        case 201:
                            data2 = qrLoginReply.getData();
                            if (data2 != null) {
                                loginType = data2.getLoginType();
                            } else {
                                loginType = null;
                            }
                            if (loginType != null && loginType.intValue() == 1) {
                                webAccount2 = qrLoginReply.getData().getWebAccount();
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 4;
                                if (qrLoginFlow2.f(str2, webAccount2, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else if (loginType == null || loginType.intValue() != 2) {
                                qrLoginFlow2.b(QrLoginError.NETWORK);
                            } else {
                                data3 = qrLoginReply.getData();
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 5;
                                if (qrLoginFlow2.e(str2, data3, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            break;
                        case 202:
                            data4 = qrLoginReply.getData();
                            anonymousClass1.L$0 = qrLoginFlow2;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 6;
                            if (qrLoginFlow2.e(str2, data4, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        default:
                            switch (statusCode) {
                                case 505:
                                    qrLoginFlow2.b(QrLoginError.EXPIRED);
                                    break;
                                case 506:
                                    qrLoginFlow2.b(QrLoginError.SESSION);
                                    break;
                                case 507:
                                    qrLoginFlow2.b(QrLoginError.INVALID);
                                    break;
                                default:
                                    qrLoginFlow2.b(QrLoginError.NETWORK);
                                    break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                } catch (QrLoginSessionChanged unused) {
                    qrLoginFlow = this;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.SESSION);
                    }
                } catch (CancellationException e) {
                    e = e;
                    qrLoginFlow = this;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.reset();
                    }
                    throw e;
                } catch (Exception unused2) {
                    qrLoginFlow = this;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.NETWORK);
                    }
                }
                break;
            case 1:
                i = anonymousClass1.I$0;
                str2 = (String) anonymousClass1.L$1;
                qrLoginFlow2 = (QrLoginFlow) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objExchange);
                    qrLoginReply = (QrLoginReply) objExchange;
                    if (i != qrLoginFlow2.generation) {
                        return Unit.INSTANCE;
                    }
                    if (!qrLoginFlow2.gateway.canSignIn()) {
                        qrLoginFlow2.b(QrLoginError.SESSION);
                        return Unit.INSTANCE;
                    }
                    statusCode = qrLoginReply.getStatusCode();
                    switch (statusCode) {
                        case CrashConfig.DEFAULT_MAX_NO_OF_LINES /* 200 */:
                            if (qrLoginFlow2.gateway.isLoggedIn()) {
                                strD = qrLoginFlow2.d(qrLoginReply.getData());
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 2;
                                if (qrLoginFlow2.c(str2, strD, true, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else if (qrLoginReply.getData() == null) {
                                data = qrLoginReply.getData();
                                if (data != null) {
                                    webAccount = data.getWebAccount();
                                } else {
                                    webAccount = null;
                                }
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 3;
                                if (qrLoginFlow2.f(str2, webAccount, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                data = qrLoginReply.getData();
                                if (data != null) {
                                    webAccount = data.getWebAccount();
                                } else {
                                    webAccount = null;
                                }
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 3;
                                if (qrLoginFlow2.f(str2, webAccount, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            break;
                        case 201:
                            data2 = qrLoginReply.getData();
                            if (data2 != null) {
                                loginType = data2.getLoginType();
                            } else {
                                loginType = null;
                            }
                            if (loginType != null) {
                                webAccount2 = qrLoginReply.getData().getWebAccount();
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 4;
                                if (qrLoginFlow2.f(str2, webAccount2, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (loginType == null) {
                                data3 = qrLoginReply.getData();
                                anonymousClass1.L$0 = qrLoginFlow2;
                                anonymousClass1.L$1 = null;
                                anonymousClass1.I$0 = i;
                                anonymousClass1.label = 5;
                                if (qrLoginFlow2.e(str2, data3, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            qrLoginFlow2.b(QrLoginError.NETWORK);
                            break;
                        case 202:
                            data4 = qrLoginReply.getData();
                            anonymousClass1.L$0 = qrLoginFlow2;
                            anonymousClass1.L$1 = null;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 6;
                            if (qrLoginFlow2.e(str2, data4, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        default:
                            switch (statusCode) {
                                case 505:
                                    qrLoginFlow2.b(QrLoginError.EXPIRED);
                                    break;
                                case 506:
                                    qrLoginFlow2.b(QrLoginError.SESSION);
                                    break;
                                case 507:
                                    qrLoginFlow2.b(QrLoginError.INVALID);
                                    break;
                                default:
                                    qrLoginFlow2.b(QrLoginError.NETWORK);
                                    break;
                            }
                            break;
                    }
                    return Unit.INSTANCE;
                } catch (QrLoginSessionChanged unused3) {
                    qrLoginFlow = qrLoginFlow2;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.SESSION);
                    }
                } catch (CancellationException e2) {
                    e = e2;
                    qrLoginFlow = qrLoginFlow2;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.reset();
                    }
                    throw e;
                } catch (Exception unused4) {
                    qrLoginFlow = qrLoginFlow2;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.NETWORK);
                    }
                }
                break;
            case 2:
                i = anonymousClass1.I$0;
                qrLoginFlow = (QrLoginFlow) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(objExchange);
                    break;
                } catch (QrLoginSessionChanged unused5) {
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.SESSION);
                    }
                } catch (CancellationException e3) {
                    e = e3;
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.reset();
                    }
                    throw e;
                } catch (Exception unused6) {
                    if (i == qrLoginFlow.generation) {
                        qrLoginFlow.b(QrLoginError.NETWORK);
                    }
                }
                return Unit.INSTANCE;
            case 3:
                i = anonymousClass1.I$0;
                qrLoginFlow = (QrLoginFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objExchange);
                return Unit.INSTANCE;
            case 4:
                i = anonymousClass1.I$0;
                qrLoginFlow = (QrLoginFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objExchange);
                return Unit.INSTANCE;
            case 5:
                i = anonymousClass1.I$0;
                qrLoginFlow = (QrLoginFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objExchange);
                return Unit.INSTANCE;
            case 6:
                i = anonymousClass1.I$0;
                qrLoginFlow = (QrLoginFlow) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objExchange);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
