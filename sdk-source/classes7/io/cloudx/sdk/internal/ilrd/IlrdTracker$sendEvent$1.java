package io.cloudx.sdk.internal.ilrd;

import io.cloudx.sdk.CloudXError;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.ads.AuctionResult;
import io.cloudx.sdk.internal.ilrd.model.IlrdEvent;
import io.cloudx.sdk.internal.ilrd.model.IlrdProviderEvent;
import io.cloudx.sdk.internal.util.CXResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* JADX INFO: compiled from: IlrdTracker.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.ilrd.IlrdTracker$sendEvent$1", f = "IlrdTracker.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nIlrdTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IlrdTracker.kt\nio/cloudx/sdk/internal/ilrd/IlrdTracker$sendEvent$1\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n*L\n1#1,153:1\n24#2,5:154\n*S KotlinDebug\n*F\n+ 1 IlrdTracker.kt\nio/cloudx/sdk/internal/ilrd/IlrdTracker$sendEvent$1\n*L\n103#1:154,5\n*E\n"})
public final class IlrdTracker$sendEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IlrdProviderEvent $providerEvent;
    int label;
    final /* synthetic */ IlrdTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IlrdTracker$sendEvent$1(IlrdTracker ilrdTracker, IlrdProviderEvent ilrdProviderEvent, Continuation<? super IlrdTracker$sendEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = ilrdTracker;
        this.$providerEvent = ilrdProviderEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IlrdTracker$sendEvent$1(this.this$0, this.$providerEvent, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AuctionResult auctionResultA = this.this$0.a(this.$providerEvent.getAdFormat());
            String strC = this.this$0.c(new IlrdEvent(this.this$0.accountId, this.this$0.com.unity3d.services.core.device.reader.JsonStorageKeyNames.SESSION_ID_KEY java.lang.String, "android", this.this$0.sdkVersion, auctionResultA != null ? auctionResultA.getAuctionId() : null, auctionResultA != null ? auctionResultA.getAdUnitId() : null, this.$providerEvent));
            CloudXLogger.DefaultImpls.d$default(this.this$0.logger, "ILRD event: " + strC, null, 2, null);
            IlrdTrackerApi ilrdTrackerApi = this.this$0.trackerApi;
            this.label = 1;
            obj = ilrdTrackerApi.send(strC, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        CXResult cXResult = (CXResult) obj;
        IlrdTracker ilrdTracker = this.this$0;
        if (cXResult instanceof CXResult.Success) {
        } else {
            if (!(cXResult instanceof CXResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            CloudXError error = ((CXResult.Failure) cXResult).getError();
            CloudXLogger.DefaultImpls.w$default(ilrdTracker.logger, "Failed to send ILRD event: " + error.getFormattedMessage(), null, 2, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IlrdTracker$sendEvent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
