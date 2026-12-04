package com.mathsolvenow.libbaseimpl.ext;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.activity.BaseVmActivity;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.fragment.BaseVmFragment;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.network.ExceptionHandle;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.R;
import com.mathsolvenow.libbaseimpl.state.ResultState;
import com.mathsolvenow.libbaseimpl.state.ResultStateKt;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BaseViewModelExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u001a`\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000b\u001au\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u001aa\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\u00020\u00132\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00072\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0002\u0010\u001c\u001a[\u0010\u001d\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\u00020\u00132\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00072\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0002\u0010\u001c\u001aw\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\u00020\u00132\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00160\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0002\u0010 \u001aq\u0010\u001d\u001a\u00020\u0012\"\u0004\b\u0000\u0010\u0002*\u00020\u00132\u001c\u0010\u0014\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00072\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\r¢\u0006\u0002\u0010 \u001aQ\u0010!\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00162-\u0010\u001e\u001a)\b\u0001\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00170#¢\u0006\u0002\b%H\u0086@¢\u0006\u0002\u0010&\u001aH\u0010'\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u000b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00010\u0007¨\u0006)"}, d2 = {"parseState", "", "T", "Lcom/mathsolvenow/libbase/activity/BaseVmActivity;", "resultState", "Lcom/mathsolvenow/libbaseimpl/state/ResultState;", "onSuccess", "Lkotlin/Function1;", "onError", "Lcom/mathsolvenow/libbase/network/AppException;", "onLoading", "Lkotlin/Function0;", "Lcom/mathsolvenow/libbase/fragment/BaseVmFragment;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, "message", "request", "Lkotlinx/coroutines/Job;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "block", "Lkotlin/coroutines/Continuation;", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "Landroidx/lifecycle/MutableLiveData;", "isShowDialog", "", "loadingMessage", "(Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;Lkotlin/jvm/functions/Function1;Landroidx/lifecycle/MutableLiveData;ZLjava/lang/String;)Lkotlinx/coroutines/Job;", "requestNoCheck", "success", "error", "(Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;)Lkotlinx/coroutines/Job;", "executeResponse", "response", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/ExtensionFunctionType;", "(Lcom/mathsolvenow/libbase/network/BaseResponse;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launch", "", "libbaseimpl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseViewModelExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseViewModelExt.kt\ncom/mathsolvenow/libbaseimpl/ext/BaseViewModelExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
public final class BaseViewModelExtKt {

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$executeResponse$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$executeResponse$2", f = "BaseViewModelExt.kt", i = {}, l = {244}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResponse<T> $response;
        final /* synthetic */ Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $success;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(BaseResponse<T> baseResponse, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$response = baseResponse;
            this.$success = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$response, this.$success, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invokeSuspend(Object obj) throws AppException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (!this.$response.isSucces()) {
                    throw new AppException(this.$response.getResponseCode(), this.$response.getResponseMsg(), this.$response.getResponseMsg(), null, 8, null);
                }
                Function3<CoroutineScope, T, Continuation<? super Unit>, Object> function3 = this.$success;
                Object responseData = this.$response.getResponseData();
                this.label = 1;
                if (function3.invoke(coroutineScope, responseData, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$launch$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$launch$2", f = "BaseViewModelExt.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<T> $block;
        final /* synthetic */ Function1<Throwable, Unit> $error;
        final /* synthetic */ Function1<T, Unit> $success;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function0<? extends T> function0, Function1<? super T, Unit> function1, Function1<? super Throwable, Unit> function2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$block = function0;
            this.$success = function1;
            this.$error = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$block, this.$success, this.$error, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function0<T> function0 = this.$block;
                    Result.Companion companion = Result.Companion;
                    CoroutineDispatcher io = Dispatchers.getIO();
                    BaseViewModelExtKt$launch$2$1$1 baseViewModelExtKt$launch$2$1$1 = new BaseViewModelExtKt$launch$2$1$1(function0, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(io, baseViewModelExtKt$launch$2$1$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl(obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Function1<T, Unit> function1 = this.$success;
            if (Result.isSuccess-impl(obj2)) {
                function1.invoke(obj2);
            }
            Function1<Throwable, Unit> function2 = this.$error;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                function2.invoke(th2);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$request$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$request$1", f = "BaseViewModelExt.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super BaseResponse<T>>, Object> $block;
        final /* synthetic */ boolean $isShowDialog;
        final /* synthetic */ String $loadingMessage;
        final /* synthetic */ MutableLiveData<ResultState<T>> $resultState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, MutableLiveData<ResultState<T>> mutableLiveData, String str, Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isShowDialog = z;
            this.$resultState = mutableLiveData;
            this.$loadingMessage = str;
            this.$block = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isShowDialog, this.$resultState, this.$loadingMessage, this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.$isShowDialog;
                    MutableLiveData<ResultState<T>> mutableLiveData = this.$resultState;
                    String str = this.$loadingMessage;
                    Function1<Continuation<? super BaseResponse<T>>, Object> function1 = this.$block;
                    Result.Companion companion = Result.Companion;
                    if (z) {
                        mutableLiveData.setValue(ResultState.INSTANCE.onLoading(str));
                    }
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
                obj2 = Result.constructor-impl((BaseResponse) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            MutableLiveData<ResultState<T>> mutableLiveData2 = this.$resultState;
            if (Result.isSuccess-impl(obj2)) {
                ResultStateKt.paresResult((MutableLiveData) mutableLiveData2, (BaseResponse) obj2);
            }
            MutableLiveData<ResultState<T>> mutableLiveData3 = this.$resultState;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                String message = th2.getMessage();
                if (message != null) {
                    LogExtKt.loge$default(message, null, 1, null);
                }
                th2.printStackTrace();
                ResultStateKt.paresException(mutableLiveData3, th2);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$request$3, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$request$3", f = "BaseViewModelExt.kt", i = {0}, l = {166, 172}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super BaseResponse<T>>, Object> $block;
        final /* synthetic */ Function1<AppException, Unit> $error;
        final /* synthetic */ boolean $isShowDialog;
        final /* synthetic */ String $loadingMessage;
        final /* synthetic */ Function1<T, Unit> $success;
        final /* synthetic */ BaseViewModel $this_request;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(boolean z, BaseViewModel baseViewModel, String str, Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> function1, Function1<? super T, Unit> function2, Function1<? super AppException, Unit> function3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$isShowDialog = z;
            this.$this_request = baseViewModel;
            this.$loadingMessage = str;
            this.$block = function1;
            this.$success = function2;
            this.$error = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$isShowDialog, this.$this_request, this.$loadingMessage, this.$block, this.$success, this.$error, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:50:0x00db A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object obj3;
            Function1<AppException, Unit> function1;
            Object obj4;
            boolean z;
            BaseViewModel baseViewModel;
            Function1<AppException, Unit> function2;
            Throwable th;
            String message;
            Throwable th2;
            String message2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    boolean z2 = this.$isShowDialog;
                    BaseViewModel baseViewModel2 = this.$this_request;
                    String str = this.$loadingMessage;
                    Function1<Continuation<? super BaseResponse<T>>, Object> function3 = this.$block;
                    Result.Companion companion = Result.Companion;
                    if (z2) {
                        baseViewModel2.getLoadingChange().getShowDialog().postValue(str);
                    }
                    this.L$0 = coroutineScope;
                    this.label = 1;
                    obj = function3.invoke(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        function1 = (Function1) this.L$1;
                        obj3 = this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            obj4 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            th = th3;
                            Result.Companion companion2 = Result.Companion;
                            obj4 = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        th2 = Result.exceptionOrNull-impl(obj4);
                        if (th2 != null) {
                            message2 = th2.getMessage();
                            if (message2 != null) {
                                LogExtKt.loge$default(message2, null, 1, null);
                            }
                            th2.printStackTrace();
                            function1.invoke(ExceptionHandle.INSTANCE.handleException(th2));
                        }
                        z = this.$isShowDialog;
                        baseViewModel = this.$this_request;
                        function2 = this.$error;
                        th = Result.exceptionOrNull-impl(obj3);
                        if (th != null) {
                            if (z) {
                                baseViewModel.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
                            }
                            message = th.getMessage();
                            if (message != null) {
                                LogExtKt.loge$default(message, null, 1, null);
                            }
                            th.printStackTrace();
                            function2.invoke(ExceptionHandle.INSTANCE.handleException(th));
                        }
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((BaseResponse) obj);
            } catch (Throwable th4) {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th4));
            }
            obj3 = obj2;
            boolean z3 = this.$isShowDialog;
            BaseViewModel baseViewModel3 = this.$this_request;
            Function1<T, Unit> function4 = this.$success;
            Function1<AppException, Unit> function5 = this.$error;
            if (Result.isSuccess-impl(obj3)) {
                BaseResponse baseResponse = (BaseResponse) obj3;
                if (z3) {
                    baseViewModel3.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
                }
                try {
                    BaseViewModelExtKt$request$3$2$1$1 baseViewModelExtKt$request$3$2$1$1 = new BaseViewModelExtKt$request$3$2$1$1(function4, null);
                    this.L$0 = obj3;
                    this.L$1 = function5;
                    this.label = 2;
                    if (BaseViewModelExtKt.executeResponse(baseResponse, baseViewModelExtKt$request$3$2$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    function1 = function5;
                    obj4 = Result.constructor-impl(Unit.INSTANCE);
                    th2 = Result.exceptionOrNull-impl(obj4);
                    if (th2 != null) {
                        message2 = th2.getMessage();
                        if (message2 != null) {
                            LogExtKt.loge$default(message2, null, 1, null);
                        }
                        th2.printStackTrace();
                        function1.invoke(ExceptionHandle.INSTANCE.handleException(th2));
                    }
                } catch (Throwable th5) {
                    th = th5;
                    function1 = function5;
                    Result.Companion companion4 = Result.Companion;
                    obj4 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            z = this.$isShowDialog;
            baseViewModel = this.$this_request;
            function2 = this.$error;
            th = Result.exceptionOrNull-impl(obj3);
            if (th != null) {
                if (z) {
                    baseViewModel.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
                }
                message = th.getMessage();
                if (message != null) {
                    LogExtKt.loge$default(message, null, 1, null);
                }
                th.printStackTrace();
                function2.invoke(ExceptionHandle.INSTANCE.handleException(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$requestNoCheck$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$requestNoCheck$1", f = "BaseViewModelExt.kt", i = {}, l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        final /* synthetic */ boolean $isShowDialog;
        final /* synthetic */ String $loadingMessage;
        final /* synthetic */ MutableLiveData<ResultState<T>> $resultState;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, MutableLiveData<ResultState<T>> mutableLiveData, String str, Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isShowDialog = z;
            this.$resultState = mutableLiveData;
            this.$loadingMessage = str;
            this.$block = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$isShowDialog, this.$resultState, this.$loadingMessage, this.$block, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.$isShowDialog;
                    MutableLiveData<ResultState<T>> mutableLiveData = this.$resultState;
                    String str = this.$loadingMessage;
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    Result.Companion companion = Result.Companion;
                    if (z) {
                        mutableLiveData.setValue(ResultState.INSTANCE.onLoading(str));
                    }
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
                obj2 = Result.constructor-impl(obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            MutableLiveData<ResultState<T>> mutableLiveData2 = this.$resultState;
            if (Result.isSuccess-impl(obj2)) {
                ResultStateKt.paresResult(mutableLiveData2, obj2);
            }
            MutableLiveData<ResultState<T>> mutableLiveData3 = this.$resultState;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                String message = th2.getMessage();
                if (message != null) {
                    LogExtKt.loge$default(message, null, 1, null);
                }
                th2.printStackTrace();
                ResultStateKt.paresException(mutableLiveData3, th2);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$requestNoCheck$3, reason: invalid class name */
    /* JADX INFO: compiled from: BaseViewModelExt.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt$requestNoCheck$3", f = "BaseViewModelExt.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        final /* synthetic */ Function1<AppException, Unit> $error;
        final /* synthetic */ boolean $isShowDialog;
        final /* synthetic */ Function1<T, Unit> $success;
        final /* synthetic */ BaseViewModel $this_requestNoCheck;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Function1<? super Continuation<? super T>, ? extends Object> function1, boolean z, BaseViewModel baseViewModel, Function1<? super T, Unit> function2, Function1<? super AppException, Unit> function3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$block = function1;
            this.$isShowDialog = z;
            this.$this_requestNoCheck = baseViewModel;
            this.$success = function2;
            this.$error = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$block, this.$isShowDialog, this.$this_requestNoCheck, this.$success, this.$error, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function1<Continuation<? super T>, Object> function1 = this.$block;
                    Result.Companion companion = Result.Companion;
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
                obj2 = Result.constructor-impl(obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            boolean z = this.$isShowDialog;
            BaseViewModel baseViewModel = this.$this_requestNoCheck;
            Function1<T, Unit> function2 = this.$success;
            if (Result.isSuccess-impl(obj2)) {
                if (z) {
                    baseViewModel.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
                }
                function2.invoke(obj2);
            }
            boolean z2 = this.$isShowDialog;
            BaseViewModel baseViewModel2 = this.$this_requestNoCheck;
            Function1<AppException, Unit> function3 = this.$error;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                if (z2) {
                    baseViewModel2.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
                }
                String message = th2.getMessage();
                if (message != null) {
                    LogExtKt.loge$default(message, null, 1, null);
                }
                th2.printStackTrace();
                function3.invoke(ExceptionHandle.INSTANCE.handleException(th2));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Nullable
    public static final <T> Object executeResponse(@NotNull BaseResponse<T> baseResponse, @NotNull Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super Unit> continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(baseResponse, function3, null), continuation);
        return objCoroutineScope == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public static final <T> void launch(@NotNull BaseViewModel baseViewModel, @NotNull Function0<? extends T> function0, @NotNull Function1<? super T, Unit> function1, @NotNull Function1<? super Throwable, Unit> function2) {
        Intrinsics.checkNotNullParameter(baseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(function0, "block");
        Intrinsics.checkNotNullParameter(function1, "success");
        Intrinsics.checkNotNullParameter(function2, "error");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(baseViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(function0, function1, function2, null), 3, (Object) null);
    }

    public static /* synthetic */ void launch$default(BaseViewModel baseViewModel, Function0 function0, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 4) != 0) {
            function2 = new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.i
                public final Object invoke(Object obj2) {
                    return BaseViewModelExtKt.launch$lambda$5((Throwable) obj2);
                }
            };
        }
        launch(baseViewModel, function0, function1, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launch$lambda$5(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> void parseState(@NotNull BaseVmActivity<?> baseVmActivity, @NotNull ResultState<? extends T> resultState, @NotNull Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function2, @Nullable Function0<Unit> function0) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(baseVmActivity, "<this>");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        if (resultState instanceof ResultState.Loading) {
            BaseVmActivity.showLoading$default(baseVmActivity, ((ResultState.Loading) resultState).getLoadingMessage(), false, 2, null);
            return;
        }
        if (resultState instanceof ResultState.Success) {
            baseVmActivity.dismissLoading();
            function1.invoke(((ResultState.Success) resultState).getData());
        } else {
            if (!(resultState instanceof ResultState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            baseVmActivity.dismissLoading();
            if (function2 != null) {
                function2.invoke(((ResultState.Error) resultState).getError());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void parseState$default(BaseVmActivity baseVmActivity, ResultState resultState, Function1 function1, Function1 function2, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        parseState((BaseVmActivity<?>) baseVmActivity, resultState, function1, (Function1<? super AppException, Unit>) function2, (Function0<Unit>) function0);
    }

    @NotNull
    public static final <T> Job request(@NotNull BaseViewModel baseViewModel, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> function1, @NotNull MutableLiveData<ResultState<T>> mutableLiveData, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Intrinsics.checkNotNullParameter(mutableLiveData, "resultState");
        Intrinsics.checkNotNullParameter(str, "loadingMessage");
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(baseViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(z, mutableLiveData, str, function1, null), 3, (Object) null);
    }

    public static /* synthetic */ Job request$default(BaseViewModel baseViewModel, Function1 function1, MutableLiveData mutableLiveData, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = KtxKt.getAppContext().getString(R.string.impl_request_loading);
        }
        return request(baseViewModel, function1, mutableLiveData, z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit request$lambda$3(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public static final <T> Job requestNoCheck(@NotNull BaseViewModel baseViewModel, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull MutableLiveData<ResultState<T>> mutableLiveData, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Intrinsics.checkNotNullParameter(mutableLiveData, "resultState");
        Intrinsics.checkNotNullParameter(str, "loadingMessage");
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(baseViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(z, mutableLiveData, str, function1, null), 3, (Object) null);
    }

    public static /* synthetic */ Job requestNoCheck$default(BaseViewModel baseViewModel, Function1 function1, MutableLiveData mutableLiveData, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            str = "request network...";
        }
        return requestNoCheck(baseViewModel, function1, mutableLiveData, z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestNoCheck$lambda$4(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void parseState$default(BaseVmFragment baseVmFragment, ResultState resultState, Function1 function1, Function1 function2, Function1 function3, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            function3 = null;
        }
        parseState((BaseVmFragment<?>) baseVmFragment, resultState, function1, (Function1<? super AppException, Unit>) function2, (Function1<? super String, Unit>) function3);
    }

    @NotNull
    public static final <T> Job request(@NotNull BaseViewModel baseViewModel, @NotNull Function1<? super Continuation<? super BaseResponse<T>>, ? extends Object> function1, @NotNull Function1<? super T, Unit> function2, @NotNull Function1<? super AppException, Unit> function3, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Intrinsics.checkNotNullParameter(function2, "success");
        Intrinsics.checkNotNullParameter(function3, "error");
        Intrinsics.checkNotNullParameter(str, "loadingMessage");
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(baseViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(z, baseViewModel, str, function1, function2, function3, null), 3, (Object) null);
    }

    @NotNull
    public static final <T> Job requestNoCheck(@NotNull BaseViewModel baseViewModel, @NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Function1<? super T, Unit> function2, @NotNull Function1<? super AppException, Unit> function3, boolean z, @NotNull String str) {
        Intrinsics.checkNotNullParameter(baseViewModel, "<this>");
        Intrinsics.checkNotNullParameter(function1, "block");
        Intrinsics.checkNotNullParameter(function2, "success");
        Intrinsics.checkNotNullParameter(function3, "error");
        Intrinsics.checkNotNullParameter(str, "loadingMessage");
        if (z) {
            baseViewModel.getLoadingChange().getShowDialog().postValue(str);
        }
        return BuildersKt.launch$default(ViewModelKt.getViewModelScope(baseViewModel), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(function1, z, baseViewModel, function2, function3, null), 3, (Object) null);
    }

    public static /* synthetic */ Job request$default(BaseViewModel baseViewModel, Function1 function1, Function1 function2, Function1 function3, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.j
                public final Object invoke(Object obj2) {
                    return BaseViewModelExtKt.request$lambda$3((AppException) obj2);
                }
            };
        }
        Function1 function4 = function3;
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str = "request network...";
        }
        return request(baseViewModel, function1, function2, function4, z2, str);
    }

    public static /* synthetic */ Job requestNoCheck$default(BaseViewModel baseViewModel, Function1 function1, Function1 function2, Function1 function3, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            function3 = new Function1() { // from class: com.mathsolvenow.libbaseimpl.ext.k
                public final Object invoke(Object obj2) {
                    return BaseViewModelExtKt.requestNoCheck$lambda$4((AppException) obj2);
                }
            };
        }
        Function1 function4 = function3;
        if ((i & 8) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str = "request network...";
        }
        return requestNoCheck(baseViewModel, function1, function2, function4, z2, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> void parseState(@NotNull BaseVmFragment<?> baseVmFragment, @NotNull ResultState<? extends T> resultState, @NotNull Function1<? super T, Unit> function1, @Nullable Function1<? super AppException, Unit> function2, @Nullable Function1<? super String, Unit> function3) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(baseVmFragment, "<this>");
        Intrinsics.checkNotNullParameter(resultState, "resultState");
        Intrinsics.checkNotNullParameter(function1, "onSuccess");
        if (resultState instanceof ResultState.Loading) {
            if (function3 == null) {
                BaseVmFragment.showLoading$default(baseVmFragment, ((ResultState.Loading) resultState).getLoadingMessage(), false, 2, null);
                return;
            } else {
                function3.invoke(((ResultState.Loading) resultState).getLoadingMessage());
                return;
            }
        }
        if (resultState instanceof ResultState.Success) {
            baseVmFragment.dismissLoading();
            function1.invoke(((ResultState.Success) resultState).getData());
        } else {
            if (resultState instanceof ResultState.Error) {
                baseVmFragment.dismissLoading();
                if (function2 != null) {
                    function2.invoke(((ResultState.Error) resultState).getError());
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
