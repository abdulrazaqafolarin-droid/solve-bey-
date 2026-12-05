package io.cloudx.sdk.internal.initialization;

import android.content.Context;
import io.cloudx.sdk.internal.appinfo.InstallSourceProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InitializationService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.initialization.InitializationService$initialize$telemetrySdkContext$1$appDistribution$1", f = "InitializationService.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
public final class InitializationService$initialize$telemetrySdkContext$1$appDistribution$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ Context $appContext;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializationService$initialize$telemetrySdkContext$1$appDistribution$1(Context context, Continuation<? super InitializationService$initialize$telemetrySdkContext$1$appDistribution$1> continuation) {
        super(2, continuation);
        this.$appContext = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InitializationService$initialize$telemetrySdkContext$1$appDistribution$1(this.$appContext, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InstallSourceProvider installSourceProviderInstance = InstallSourceProvider.INSTANCE.instance(this.$appContext);
            this.label = 1;
            obj = installSourceProviderInstance.getInstallerPackage(this);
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

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((InitializationService$initialize$telemetrySdkContext$1$appDistribution$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
