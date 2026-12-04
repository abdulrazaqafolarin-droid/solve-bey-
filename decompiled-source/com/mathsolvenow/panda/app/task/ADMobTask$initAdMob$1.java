package com.mathsolvenow.panda.app.task;

import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.app.ad.AdMobHandler;
import com.mathsolvenow.panda.app.ad.cloudx.CloudXHandler;
import com.mathsolvenow.panda.app.ad.cloudx.bid.OcrFloorPriceConfig;
import com.mathsolvenow.panda.app.util.ABTest;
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

/* JADX INFO: compiled from: ADMobTask.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.task.ADMobTask$initAdMob$1", f = "ADMobTask.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ADMobTask$initAdMob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public ADMobTask$initAdMob$1(Continuation<? super ADMobTask$initAdMob$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ADMobTask$initAdMob$1(continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AdMobHandler.initAdMob$default(AdMobHandler.INSTANCE, KtxKt.getAppContext(), null, 2, null);
        if (ABTest.INSTANCE.isCloudXExperiment()) {
            CloudXHandler.initCloudX$default(CloudXHandler.INSTANCE, KtxKt.getAppContext(), null, 2, null);
            OcrFloorPriceConfig.INSTANCE.reload();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
