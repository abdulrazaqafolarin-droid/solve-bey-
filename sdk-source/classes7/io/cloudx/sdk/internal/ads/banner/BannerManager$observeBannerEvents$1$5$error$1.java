package io.cloudx.sdk.internal.ads.banner;

import io.cloudx.sdk.CloudXError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: BannerManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lio/cloudx/sdk/CloudXError;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ads.banner.BannerManager$observeBannerEvents$1$5$error$1", f = "BannerManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class BannerManager$observeBannerEvents$1$5$error$1 extends SuspendLambda implements Function2<CloudXError, Continuation<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public BannerManager$observeBannerEvents$1$5$error$1(Continuation<? super BannerManager$observeBannerEvents$1$5$error$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(CloudXError cloudXError, Continuation<? super Boolean> continuation) {
        return ((BannerManager$observeBannerEvents$1$5$error$1) create(cloudXError, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BannerManager$observeBannerEvents$1$5$error$1 bannerManager$observeBannerEvents$1$5$error$1 = new BannerManager$observeBannerEvents$1$5$error$1(continuation);
        bannerManager$observeBannerEvents$1$5$error$1.L$0 = obj;
        return bannerManager$observeBannerEvents$1$5$error$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return Boxing.boxBoolean(((CloudXError) this.L$0) != null);
    }
}
