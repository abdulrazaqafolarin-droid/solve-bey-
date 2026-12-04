package com.mathsolvenow.panda.ui.welcome;

import com.qonversion.android.sdk.dto.products.QProduct;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: compiled from: SelectGuideActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.SelectGuideActivity$setNextVip$1$productsRes$1", f = "SelectGuideActivity.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
public final class SelectGuideActivity$setNextVip$1$productsRes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends QProduct>>>, Object> {
    final /* synthetic */ Deferred<Result<List<QProduct>>> $productsDeferred;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectGuideActivity$setNextVip$1$productsRes$1(Deferred<? extends Result<? extends List<QProduct>>> deferred, Continuation<? super SelectGuideActivity$setNextVip$1$productsRes$1> continuation) {
        super(2, continuation);
        this.$productsDeferred = deferred;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectGuideActivity$setNextVip$1$productsRes$1(this.$productsDeferred, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred<Result<List<QProduct>>> deferred = this.$productsDeferred;
            this.label = 1;
            obj = deferred.await(this);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<QProduct>>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
