package com.mathsolvenow.panda.ui.login.qr;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.login.qr.QrLoginFlow$signIn$2", f = "QrLoginFlow.kt", i = {}, l = {91, 99}, m = "invokeSuspend", n = {}, s = {})
public final class QrLoginFlow$signIn$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ QrLoginAccount $account;
    final /* synthetic */ String $id;
    final /* synthetic */ String $token;
    int label;
    final /* synthetic */ QrLoginFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QrLoginFlow$signIn$2(QrLoginFlow qrLoginFlow, String str, QrLoginAccount qrLoginAccount, String str2, Continuation<? super QrLoginFlow$signIn$2> continuation) {
        super(2, continuation);
        this.this$0 = qrLoginFlow;
        this.$token = str;
        this.$account = qrLoginAccount;
        this.$id = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QrLoginFlow$signIn$2(this.this$0, this.$token, this.$account, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            QrLoginGateway qrLoginGateway = this.this$0.gateway;
            String str = this.$token;
            String email = this.$account.getEmail();
            if (email == null) {
                email = "";
            }
            this.label = 1;
            if (qrLoginGateway.signIn(str, email, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            QrLoginFlow qrLoginFlow = this.this$0;
            String str2 = this.$id;
            String email2 = this.$account.getEmail();
            String str3 = email2 != null ? email2 : "";
            this.label = 2;
            if (qrLoginFlow.c(str2, str3, false, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (QrLoginSessionChanged unused) {
            this.this$0.b(QrLoginError.SESSION);
            return Unit.INSTANCE;
        } catch (Exception unused2) {
            this.this$0.b(QrLoginError.AUTH);
            return Unit.INSTANCE;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
