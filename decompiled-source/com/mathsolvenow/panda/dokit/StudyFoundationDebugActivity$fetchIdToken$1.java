package com.mathsolvenow.panda.dokit;

import com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudyFoundationDebugActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.dokit.StudyFoundationDebugActivity$fetchIdToken$1", f = "StudyFoundationDebugActivity.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
public final class StudyFoundationDebugActivity$fetchIdToken$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StudyFoundationDebugActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyFoundationDebugActivity$fetchIdToken$1(StudyFoundationDebugActivity studyFoundationDebugActivity, Continuation<? super StudyFoundationDebugActivity$fetchIdToken$1> continuation) {
        super(2, continuation);
        this.this$0 = studyFoundationDebugActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyFoundationDebugActivity$fetchIdToken$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FirebaseIdTokenProvider firebaseIdTokenProvider = FirebaseIdTokenProvider.INSTANCE;
            this.label = 1;
            obj = FirebaseIdTokenProvider.getIdTokenForLoggedInUser$default(firebaseIdTokenProvider, false, this, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        IdTokenResult idTokenResult = (IdTokenResult) obj;
        if (idTokenResult instanceof IdTokenResult.Success) {
            this.this$0.z("idToken ✓ length=" + ((IdTokenResult.Success) idTokenResult).getToken().length());
        } else {
            if (!(idTokenResult instanceof IdTokenResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            IdTokenResult.Failure failure = (IdTokenResult.Failure) idTokenResult;
            this.this$0.z("idToken ✗ " + failure.getReason() + ": " + failure.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
