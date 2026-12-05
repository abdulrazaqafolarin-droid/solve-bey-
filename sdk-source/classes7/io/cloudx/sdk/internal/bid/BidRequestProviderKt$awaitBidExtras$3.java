package io.cloudx.sdk.internal.bid;

import io.cloudx.sdk.internal.util.CXResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BidRequestProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lio/cloudx/sdk/internal/util/CXResult;", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidRequestProviderKt$awaitBidExtras$3", f = "BidRequestProvider.kt", i = {}, l = {397}, m = "invokeSuspend", n = {}, s = {})
public final class BidRequestProviderKt$awaitBidExtras$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CXResult<? extends Map<String, ? extends String>>>, Object> {
    final /* synthetic */ Function1<Continuation<? super CXResult<? extends Map<String, String>>>, Object> $block;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BidRequestProviderKt$awaitBidExtras$3(Function1<? super Continuation<? super CXResult<? extends Map<String, String>>>, ? extends Object> function1, Continuation<? super BidRequestProviderKt$awaitBidExtras$3> continuation) {
        super(2, continuation);
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BidRequestProviderKt$awaitBidExtras$3(this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Map<String, ? extends String>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super CXResult<? extends Map<String, String>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Function1<Continuation<? super CXResult<? extends Map<String, String>>>, Object> function1 = this.$block;
            this.label = 1;
            obj = function1.invoke(this);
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

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super CXResult<? extends Map<String, String>>> continuation) {
        return ((BidRequestProviderKt$awaitBidExtras$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
