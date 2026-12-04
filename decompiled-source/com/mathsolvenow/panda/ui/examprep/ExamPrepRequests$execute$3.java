package com.mathsolvenow.panda.ui.examprep;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonElement;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* JADX INFO: compiled from: ExamPrepRequests.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$3", f = "ExamPrepRequests.kt", i = {0}, l = {102}, m = "invokeSuspend", n = {"cancellation"}, s = {"L$0"})
public final class ExamPrepRequests$execute$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonElement>, Object> {
    final /* synthetic */ Call $call;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ExamPrepRequests this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: ExamPrepRequests.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$3$1", f = "ExamPrepRequests.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nExamPrepRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepRequests.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRequests$execute$3$1\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,120:1\n375#2:121\n*S KotlinDebug\n*F\n+ 1 ExamPrepRequests.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRequests$execute$3$1\n*L\n107#1:121\n*E\n"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonElement>, Object> {
        final /* synthetic */ Call $call;
        int label;
        final /* synthetic */ ExamPrepRequests this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Call call, ExamPrepRequests examPrepRequests, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$call = call;
            this.this$0 = examPrepRequests;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$call, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Response responseExecute = FirebasePerfOkHttpClient.execute(this.$call);
            ExamPrepRequests examPrepRequests = this.this$0;
            try {
                if (!responseExecute.isSuccessful()) {
                    throw new ExamPrepOperations.Failure("HTTP_" + responseExecute.code());
                }
                ResponseBody responseBodyBody = responseExecute.body();
                if (responseBodyBody == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                BufferedSource bufferedSourceSource = responseBodyBody.source();
                if (bufferedSourceSource.request(20000001L)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                JobKt.ensureActive(getContext());
                if (!((Boolean) examPrepRequests.current.invoke()).booleanValue() || examPrepRequests.closed) {
                    throw new IllegalStateException("Check failed.");
                }
                JsonElement jsonElementUnwrap = ExamPrepOperations.INSTANCE.unwrap(bufferedSourceSource.readUtf8(), false, false);
                CloseableKt.closeFinally(responseExecute, (Throwable) null);
                return jsonElementUnwrap;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonElement> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepRequests$execute$3(Call call, ExamPrepRequests examPrepRequests, Continuation<? super ExamPrepRequests$execute$3> continuation) {
        super(2, continuation);
        this.$call = call;
        this.this$0 = examPrepRequests;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExamPrepRequests$execute$3 examPrepRequests$execute$3 = new ExamPrepRequests$execute$3(this.$call, this.this$0, continuation);
        examPrepRequests$execute$3.L$0 = obj;
        return examPrepRequests$execute$3;
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Job job;
        Throwable th;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job jobLaunch = BuildersKt.launch((CoroutineScope) this.L$0, Dispatchers.getUnconfined(), CoroutineStart.UNDISPATCHED, new ExamPrepRequests$execute$3$cancellation$1(this.$call, null));
            try {
                CoroutineDispatcher io = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$call, this.this$0, null);
                this.L$0 = jobLaunch;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(io, anonymousClass1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                job = jobLaunch;
                obj = objWithContext;
            } catch (Throwable th2) {
                job = jobLaunch;
                th = th2;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.$call.cancel();
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            job = (Job) this.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.$call.cancel();
                throw th;
            }
        }
        JsonElement jsonElement = (JsonElement) obj;
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        this.$call.cancel();
        return jsonElement;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonElement> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
