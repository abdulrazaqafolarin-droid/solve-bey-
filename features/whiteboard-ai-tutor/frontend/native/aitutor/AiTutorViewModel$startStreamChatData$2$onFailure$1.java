package com.mathsolvenow.panda.ui.main.aitutor;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.Call;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$startStreamChatData$2$onFailure$1", f = "AiTutorViewModel.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
public final class AiTutorViewModel$startStreamChatData$2$onFailure$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Call $call;
    final /* synthetic */ IOException $e;
    final /* synthetic */ AiTutor $requestBean;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$startStreamChatData$2$onFailure$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$startStreamChatData$2$onFailure$1$1", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ IOException $e;
        final /* synthetic */ AiTutor $requestBean;
        int label;
        final /* synthetic */ AiTutorViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, IOException iOException, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = aiTutorViewModel;
            this.$requestBean = aiTutor;
            this.$e = iOException;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$requestBean, this.$e, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.s(this.$requestBean, this.$e, true);
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$startStreamChatData$2$onFailure$1(Call call, AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, IOException iOException, Continuation<? super AiTutorViewModel$startStreamChatData$2$onFailure$1> continuation) {
        super(2, continuation);
        this.$call = call;
        this.this$0 = aiTutorViewModel;
        this.$requestBean = aiTutor;
        this.$e = iOException;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$startStreamChatData$2$onFailure$1(this.$call, this.this$0, this.$requestBean, this.$e, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(this.$call, this.this$0.currentCall)) {
                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "⏭️ 不是当前请求，不处理失败: call=" + this.$call + ", currentCall=" + this.this$0.currentCall);
                return Unit.INSTANCE;
            }
            this.this$0.currentCall = null;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$requestBean, this.$e, null);
            this.label = 1;
            if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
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
