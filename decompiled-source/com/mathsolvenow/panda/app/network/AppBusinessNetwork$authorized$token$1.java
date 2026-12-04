package com.mathsolvenow.panda.app.network;

import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppBusinessNetwork.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/app/auth/IdTokenResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.network.AppBusinessNetwork$authorized$token$1", f = "AppBusinessNetwork.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
public final class AppBusinessNetwork$authorized$token$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IdTokenResult>, Object> {
    final /* synthetic */ boolean $force;
    final /* synthetic */ String $uid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBusinessNetwork$authorized$token$1(String str, boolean z, Continuation<? super AppBusinessNetwork$authorized$token$1> continuation) {
        super(2, continuation);
        this.$uid = str;
        this.$force = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppBusinessNetwork$authorized$token$1(this.$uid, this.$force, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
            String str = this.$uid;
            boolean z = this.$force;
            this.label = 1;
            obj = firebaseIdTokenProvider.getIdToken(str, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IdTokenResult> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
