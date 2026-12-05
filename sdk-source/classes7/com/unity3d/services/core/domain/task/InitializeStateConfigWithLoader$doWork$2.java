package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ConfigurationLoader;
import com.unity3d.services.core.configuration.ConfigurationRequestFactory;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.IConfigurationLoader;
import com.unity3d.services.core.configuration.InitRequestType;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.configuration.PrivacyConfigStorage;
import com.unity3d.services.core.configuration.PrivacyConfigurationLoader;
import com.unity3d.services.core.device.reader.DeviceInfoDataFactory;
import com.unity3d.services.core.extensions.AbortRetryException;
import com.unity3d.services.core.extensions.TaskExtensionsKt;
import com.unity3d.services.core.network.core.HttpClient;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializeStateConfigWithLoader.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lkotlin/Result;", "Lcom/unity3d/services/core/configuration/Configuration;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(c = "com.unity3d.services.core.domain.task.InitializeStateConfigWithLoader$doWork$2", f = "InitializeStateConfigWithLoader.kt", i = {0, 0, 0, 1, 1, 2}, l = {58, 101, 109}, m = "invokeSuspend", n = {"$this$withContext", "configurationLoader", "config", "configurationLoader", "config", "config"}, s = {"L$0", "L$3", "L$4", "L$2", "L$3", "L$0"})
@SourceDebugExtension({"SMAP\nInitializeStateConfigWithLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InitializeStateConfigWithLoader.kt\ncom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader$doWork$2\n+ 2 CoroutineExtensions.kt\ncom/unity3d/services/core/extensions/CoroutineExtensionsKt\n+ 3 IServiceComponent.kt\ncom/unity3d/services/core/di/IServiceComponentKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n24#2:151\n14#2,2:152\n16#2,10:162\n26#2:173\n16#3,4:154\n16#3,4:158\n1#4:172\n*S KotlinDebug\n*F\n+ 1 InitializeStateConfigWithLoader.kt\ncom/unity3d/services/core/domain/task/InitializeStateConfigWithLoader$doWork$2\n*L\n34#1:151\n34#1:152,2\n34#1:162,10\n34#1:173\n44#1:154,4\n53#1:158,4\n34#1:172\n*E\n"})
public final class InitializeStateConfigWithLoader$doWork$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Configuration>>, Object> {
    final /* synthetic */ InitializeStateConfigWithLoader.Params $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ InitializeStateConfigWithLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitializeStateConfigWithLoader$doWork$2(InitializeStateConfigWithLoader initializeStateConfigWithLoader, InitializeStateConfigWithLoader.Params params, Continuation<? super InitializeStateConfigWithLoader$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = initializeStateConfigWithLoader;
        this.$params = params;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        InitializeStateConfigWithLoader$doWork$2 initializeStateConfigWithLoader$doWork$2 = new InitializeStateConfigWithLoader$doWork$2(this.this$0, this.$params, continuation);
        initializeStateConfigWithLoader$doWork$2.L$0 = obj;
        return initializeStateConfigWithLoader$doWork$2;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01b2 A[Catch: all -> 0x0024, CancellationException -> 0x0027, TryCatch #7 {CancellationException -> 0x0027, all -> 0x0024, blocks: (B:8:0x001f, B:60:0x01e0, B:66:0x0211, B:54:0x01ac, B:56:0x01b2, B:61:0x01ea, B:62:0x01fc, B:53:0x01a1, B:41:0x0164, B:43:0x016a, B:63:0x01fd, B:64:0x020a, B:65:0x020b, B:40:0x0159, B:27:0x0086), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x01dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01de  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ea A[Catch: all -> 0x0024, CancellationException -> 0x0027, TryCatch #7 {CancellationException -> 0x0027, all -> 0x0024, blocks: (B:8:0x001f, B:60:0x01e0, B:66:0x0211, B:54:0x01ac, B:56:0x01b2, B:61:0x01ea, B:62:0x01fc, B:53:0x01a1, B:41:0x0164, B:43:0x016a, B:63:0x01fd, B:64:0x020a, B:65:0x020b, B:40:0x0159, B:27:0x0086), top: B:88:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:71:0x022a  */
    /* JADX WARN: Code duplicated, block: B:72:0x022f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0235  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, com.unity3d.services.core.configuration.Configuration] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, com.unity3d.services.core.configuration.PrivacyConfigurationLoader] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.unity3d.services.core.configuration.ConfigurationLoader] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objM282constructorimpl;
        Throwable thM285exceptionOrNullimpl;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        InitializeStateConfigWithLoader initializeStateConfigWithLoader;
        InitializeStateConfigWithLoader.Params params;
        Object objM282constructorimpl2;
        InitializeStateConfigWithLoader initializeStateConfigWithLoader2;
        InitializeStateConfigWithLoader.Params params2;
        Ref.ObjectRef objectRef4;
        Ref.ObjectRef objectRef5;
        Ref.ObjectRef objectRef6;
        Object objMo33invokegIAlus;
        Object objM282constructorimpl3;
        Ref.ObjectRef objectRef7;
        InitializeStateConfigWithLoader.Params params3;
        CoroutineDispatcher io2;
        InitializeStateConfigWithLoader$doWork$2$1$1 initializeStateConfigWithLoader$doWork$2$1$1;
        Ref.ObjectRef objectRef8;
        Ref.ObjectRef objectRef9;
        T t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    objectRef2 = (Ref.ObjectRef) this.L$4;
                    objectRef3 = (Ref.ObjectRef) this.L$3;
                    params = (InitializeStateConfigWithLoader.Params) this.L$2;
                    initializeStateConfigWithLoader = (InitializeStateConfigWithLoader) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion = Result.INSTANCE;
                        objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                    }
                } else if (i == 2) {
                    objectRef2 = (Ref.ObjectRef) this.L$4;
                    objectRef6 = (Ref.ObjectRef) this.L$3;
                    objectRef4 = (Ref.ObjectRef) this.L$2;
                    params2 = (InitializeStateConfigWithLoader.Params) this.L$1;
                    initializeStateConfigWithLoader2 = (InitializeStateConfigWithLoader) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        objMo33invokegIAlus = ((Result) obj).getValue();
                        objM282constructorimpl3 = Result.m282constructorimpl(Result.m281boximpl(objMo33invokegIAlus));
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM282constructorimpl3 = Result.m282constructorimpl(ResultKt.createFailure(th));
                    }
                    objectRef7 = objectRef6;
                    params3 = params2;
                    if (Result.m288isSuccessimpl(objM282constructorimpl3)) {
                        throw new InitializationException(ErrorState.NetworkConfigRequest, new Exception("No connected events within the timeout!"), params3.getConfig());
                    }
                    InitializeEventsMetricSender.getInstance().onRetryConfig();
                    io2 = initializeStateConfigWithLoader2.dispatchers.getIo();
                    initializeStateConfigWithLoader$doWork$2$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$1(objectRef4, objectRef7, initializeStateConfigWithLoader2, params3, null);
                    this.L$0 = objectRef7;
                    this.L$1 = objectRef2;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(io2, initializeStateConfigWithLoader$doWork$2$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef8 = objectRef2;
                    objectRef9 = objectRef7;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef8 = (Ref.ObjectRef) this.L$1;
                    objectRef9 = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Configuration configuration = (Configuration) objectRef9.element;
                Ref.ObjectRef objectRef10 = objectRef9;
                objectRef2 = objectRef8;
                objectRef5 = objectRef10;
                t = configuration;
                objectRef2.element = t;
                objM282constructorimpl = Result.m282constructorimpl(objectRef5.element);
                if (Result.m288isSuccessimpl(objM282constructorimpl)) {
                    objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
                } else {
                    thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
                    if (thM285exceptionOrNullimpl != null) {
                        objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
                    }
                }
                return Result.m281boximpl(objM282constructorimpl);
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            InitializeStateConfigWithLoader initializeStateConfigWithLoader3 = this.this$0;
            InitializeStateConfigWithLoader.Params params4 = this.$params;
            Result.Companion companion3 = Result.INSTANCE;
            PrivacyConfigStorage privacyConfigStorage = PrivacyConfigStorage.getInstance();
            DeviceInfoDataFactory deviceInfoDataFactory = new DeviceInfoDataFactory(initializeStateConfigWithLoader3.sdkMetricsSender);
            Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
            ?? configurationLoader = new ConfigurationLoader(new ConfigurationRequestFactory(params4.getConfig(), deviceInfoDataFactory.getDeviceInfoData(InitRequestType.TOKEN)), initializeStateConfigWithLoader3.sdkMetricsSender, (HttpClient) initializeStateConfigWithLoader3.getServiceProvider().getRegistry().getService("", Reflection.getOrCreateKotlinClass(HttpClient.class)));
            objectRef11.element = configurationLoader;
            objectRef11.element = new PrivacyConfigurationLoader((IConfigurationLoader) configurationLoader, new ConfigurationRequestFactory(params4.getConfig(), deviceInfoDataFactory.getDeviceInfoData(InitRequestType.PRIVACY)), privacyConfigStorage, (HttpClient) initializeStateConfigWithLoader3.getServiceProvider().getRegistry().getService("", Reflection.getOrCreateKotlinClass(HttpClient.class)));
            Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
            objectRef12.element = new Configuration();
            try {
                int maxRetries = params4.getConfig().getMaxRetries();
                double retryScalingFactor = params4.getConfig().getRetryScalingFactor();
                long retryDelay = params4.getConfig().getRetryDelay();
                InitializationException initializationException = new InitializationException(ErrorState.NetworkConfigRequest, new Exception(), params4.getConfig());
                InitializeStateConfigWithLoader$doWork$2$1$configResult$1$1 initializeStateConfigWithLoader$doWork$2$1$configResult$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$configResult$1$1(initializeStateConfigWithLoader3, objectRef11, objectRef12, null);
                this.L$0 = coroutineScope;
                this.L$1 = initializeStateConfigWithLoader3;
                this.L$2 = params4;
                this.L$3 = objectRef11;
                this.L$4 = objectRef12;
                this.label = 1;
                objectRef = objectRef11;
                try {
                    if (TaskExtensionsKt.withRetry(retryDelay, maxRetries, retryScalingFactor, initializationException, initializeStateConfigWithLoader$doWork$2$1$configResult$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef12;
                    objectRef3 = objectRef;
                    initializeStateConfigWithLoader = initializeStateConfigWithLoader3;
                    params = params4;
                } catch (Throwable th3) {
                    th = th3;
                    objectRef2 = objectRef12;
                    objectRef3 = objectRef;
                    initializeStateConfigWithLoader = initializeStateConfigWithLoader3;
                    params = params4;
                    Result.Companion companion4 = Result.INSTANCE;
                    objM282constructorimpl2 = Result.m282constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th4) {
                th = th4;
                objectRef = objectRef11;
            }
            objM282constructorimpl2 = Result.m282constructorimpl(Unit.INSTANCE);
            initializeStateConfigWithLoader2 = initializeStateConfigWithLoader;
            params2 = params;
            objectRef4 = objectRef3;
            if (Result.m287isFailureimpl(objM282constructorimpl2)) {
                Throwable thM285exceptionOrNullimpl2 = Result.m285exceptionOrNullimpl(objM282constructorimpl2);
                if (thM285exceptionOrNullimpl2 instanceof AbortRetryException) {
                    throw new InitializationException(ErrorState.NetworkConfigRequest, (Exception) thM285exceptionOrNullimpl2, params2.getConfig());
                }
                try {
                    InitializeStateNetworkError initializeStateNetworkError = initializeStateConfigWithLoader2.initializeStateNetworkError;
                    InitializeStateNetworkError.Params params5 = new InitializeStateNetworkError.Params(params2.getConfig());
                    this.L$0 = initializeStateConfigWithLoader2;
                    this.L$1 = params2;
                    this.L$2 = objectRef4;
                    this.L$3 = objectRef2;
                    this.L$4 = objectRef2;
                    this.label = 2;
                    objMo33invokegIAlus = initializeStateNetworkError.mo33invokegIAlus(params5, this);
                    if (objMo33invokegIAlus == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef6 = objectRef2;
                    objM282constructorimpl3 = Result.m282constructorimpl(Result.m281boximpl(objMo33invokegIAlus));
                    objectRef7 = objectRef6;
                    params3 = params2;
                    if (Result.m288isSuccessimpl(objM282constructorimpl3)) {
                        throw new InitializationException(ErrorState.NetworkConfigRequest, new Exception("No connected events within the timeout!"), params3.getConfig());
                    }
                    InitializeEventsMetricSender.getInstance().onRetryConfig();
                    io2 = initializeStateConfigWithLoader2.dispatchers.getIo();
                    initializeStateConfigWithLoader$doWork$2$1$1 = new InitializeStateConfigWithLoader$doWork$2$1$1(objectRef4, objectRef7, initializeStateConfigWithLoader2, params3, null);
                    this.L$0 = objectRef7;
                    this.L$1 = objectRef2;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 3;
                    if (BuildersKt.withContext(io2, initializeStateConfigWithLoader$doWork$2$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef8 = objectRef2;
                    objectRef9 = objectRef7;
                    Configuration configuration2 = (Configuration) objectRef9.element;
                    Ref.ObjectRef objectRef13 = objectRef9;
                    objectRef2 = objectRef8;
                    objectRef5 = objectRef13;
                    t = configuration2;
                } catch (Throwable th5) {
                    th = th5;
                    objectRef6 = objectRef2;
                    Result.Companion companion5 = Result.INSTANCE;
                    objM282constructorimpl3 = Result.m282constructorimpl(ResultKt.createFailure(th));
                }
            } else {
                objectRef5 = objectRef2;
                t = (Configuration) objectRef2.element;
            }
            objectRef2.element = t;
            objM282constructorimpl = Result.m282constructorimpl(objectRef5.element);
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th6) {
            Result.Companion companion6 = Result.INSTANCE;
            objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m288isSuccessimpl(objM282constructorimpl)) {
            objM282constructorimpl = Result.m282constructorimpl(objM282constructorimpl);
        } else {
            thM285exceptionOrNullimpl = Result.m285exceptionOrNullimpl(objM282constructorimpl);
            if (thM285exceptionOrNullimpl != null) {
                objM282constructorimpl = Result.m282constructorimpl(ResultKt.createFailure(thM285exceptionOrNullimpl));
            }
        }
        return Result.m281boximpl(objM282constructorimpl);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<? extends Configuration>> continuation) {
        return ((InitializeStateConfigWithLoader$doWork$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
