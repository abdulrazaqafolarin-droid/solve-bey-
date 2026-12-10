package com.mathsolvenow.panda.ui.main.aitutor;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import java.io.BufferedReader;
import java.io.Reader;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAiTutorViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiTutorViewModel.kt\ncom/mathsolvenow/panda/ui/main/aitutor/AiTutorViewModel$handleStreamResponse$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,774:1\n1#2:775\n*E\n"})
public final class AiTutorViewModel$handleStreamResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Call $call;
    final /* synthetic */ AiTutor $requestBean;
    final /* synthetic */ Response $response;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$2", f = "AiTutorViewModel.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Call $call;
        final /* synthetic */ Exception $e;
        final /* synthetic */ AiTutor $requestBean;
        int label;
        final /* synthetic */ AiTutorViewModel this$0;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: AiTutorViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$2$1", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Exception $e;
            final /* synthetic */ AiTutor $requestBean;
            int label;
            final /* synthetic */ AiTutorViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, Exception exc, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = aiTutorViewModel;
                this.$requestBean = aiTutor;
                this.$e = exc;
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
                this.this$0.s(this.$requestBean, this.$e, false);
                return Unit.INSTANCE;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Call call, AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$call = call;
            this.this$0 = aiTutorViewModel;
            this.$requestBean = aiTutor;
            this.$e = exc;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$call, this.this$0, this.$requestBean, this.$e, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.$call, this.this$0.currentCall)) {
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$requestBean, this.$e, null);
                    this.label = 1;
                    if (BuildersKt.withContext(immediate, anonymousClass1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: AiTutorViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handleStreamResponse$1$3", f = "AiTutorViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Call $call;
        int label;
        final /* synthetic */ AiTutorViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Call call, AiTutorViewModel aiTutorViewModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$call = call;
            this.this$0 = aiTutorViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$call, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$call, this.this$0.currentCall)) {
                this.this$0.currentCall = null;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$handleStreamResponse$1(Response response, Call call, AiTutorViewModel aiTutorViewModel, AiTutor aiTutor, Continuation<? super AiTutorViewModel$handleStreamResponse$1> continuation) {
        super(2, continuation);
        this.$response = response;
        this.$call = call;
        this.this$0 = aiTutorViewModel;
        this.$requestBean = aiTutor;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$handleStreamResponse$1(this.$response, this.$call, this.this$0, this.$requestBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        AnonymousClass3 anonymousClass3;
        Reader readerCharStream;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            try {
                ResponseBody responseBodyBody = this.$response.body();
                if (responseBodyBody != null && (readerCharStream = responseBodyBody.charStream()) != null) {
                    BufferedReader bufferedReader = readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192);
                    Call call = this.$call;
                    AiTutorViewModel aiTutorViewModel = this.this$0;
                    AiTutor aiTutor = this.$requestBean;
                    try {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        while (true) {
                            String line = bufferedReader.readLine();
                            objectRef.element = line;
                            if (line == null) {
                                break;
                            }
                            if (call.isCanceled()) {
                                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "⏭️ 请求在处理过程中被取消，停止处理");
                                break;
                            }
                            aiTutorViewModel.t();
                            String str = (String) objectRef.element;
                            if (str != null) {
                                aiTutorViewModel.k(aiTutor, str);
                            }
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                this.$response.close();
                coroutineScope = this.this$0.callStateScope;
                anonymousClass3 = new AnonymousClass3(this.$call, this.this$0, null);
            } catch (Throwable th3) {
                this.$response.close();
                BuildersKt.launch$default(this.this$0.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass3(this.$call, this.this$0, null), 3, (Object) null);
                throw th3;
            }
        } catch (Exception e) {
            if (!(e instanceof CancellationException) && !this.$call.isCanceled()) {
                BuildersKt.launch$default(this.this$0.callStateScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(this.$call, this.this$0, this.$requestBean, e, null), 3, (Object) null);
            }
            this.$response.close();
            coroutineScope = this.this$0.callStateScope;
            anonymousClass3 = new AnonymousClass3(this.$call, this.this$0, null);
        }
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, anonymousClass3, 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
