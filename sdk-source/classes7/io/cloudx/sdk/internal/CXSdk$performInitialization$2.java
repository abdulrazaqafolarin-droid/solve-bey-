package io.cloudx.sdk.internal;

import android.content.Context;
import io.cloudx.sdk.CloudXInitializationConfiguration;
import io.cloudx.sdk.internal.initialization.InitializationService;
import io.cloudx.sdk.internal.util.CXResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.TimeSource;
import kotlin.time.TimedValue;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CXSdk.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/time/TimedValue;", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/CXSdkContext;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.cloudx.sdk.internal.CXSdk$performInitialization$2", f = "CXSdk.kt", i = {0}, l = {101}, m = "invokeSuspend", n = {"mark$iv$iv"}, s = {"J$0"})
@SourceDebugExtension({"SMAP\nCXSdk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk$performInitialization$2\n+ 2 measureTime.kt\nkotlin/time/MeasureTimeKt\n*L\n1#1,188:1\n95#2:189\n135#2,3:190\n*S KotlinDebug\n*F\n+ 1 CXSdk.kt\nio/cloudx/sdk/internal/CXSdk$performInitialization$2\n*L\n100#1:189\n100#1:190,3\n*E\n"})
public final class CXSdk$performInitialization$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimedValue<CXResult<? extends CXSdkContext>>>, Object> {
    final /* synthetic */ CloudXInitializationConfiguration $configuration;
    final /* synthetic */ Context $context;
    long J$0;
    int label;
    final /* synthetic */ CXSdk this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CXSdk$performInitialization$2(CXSdk cXSdk, Context context, CloudXInitializationConfiguration cloudXInitializationConfiguration, Continuation<? super CXSdk$performInitialization$2> continuation) {
        super(2, continuation);
        this.this$0 = cXSdk;
        this.$context = context;
        this.$configuration = cloudXInitializationConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CXSdk$performInitialization$2(this.this$0, this.$context, this.$configuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super TimedValue<CXResult<? extends CXSdkContext>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super TimedValue<CXResult<CXSdkContext>>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CXSdk cXSdk = this.this$0;
            Context context = this.$context;
            CloudXInitializationConfiguration cloudXInitializationConfiguration = this.$configuration;
            long j2 = TimeSource.Monotonic.INSTANCE.markNow-z9LOYto();
            InitializationService initializationService = cXSdk.initService;
            String appKey = cloudXInitializationConfiguration.getAppKey();
            String pluginVersion = cloudXInitializationConfiguration.getPluginVersion();
            this.J$0 = j2;
            this.label = 1;
            obj = initializationService.initialize(context, appKey, pluginVersion, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = j2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        return new TimedValue((CXResult) obj, TimeSource.Monotonic.ValueTimeMark.elapsedNow-UwyO8pc(j), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super TimedValue<CXResult<CXSdkContext>>> continuation) {
        return ((CXSdk$performInitialization$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
