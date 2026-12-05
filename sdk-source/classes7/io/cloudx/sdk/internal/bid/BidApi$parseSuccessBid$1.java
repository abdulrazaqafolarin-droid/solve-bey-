package io.cloudx.sdk.internal.bid;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BidApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.bid.BidApi", f = "BidApi.kt", i = {0}, l = {62}, m = "parseSuccessBid", n = {"json"}, s = {"L$0"})
public final class BidApi$parseSuccessBid$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BidApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidApi$parseSuccessBid$1(BidApi bidApi, Continuation<? super BidApi$parseSuccessBid$1> continuation) {
        super(continuation);
        this.this$0 = bidApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= IntCompanionObject.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
