package com.mathsolvenow.panda.ui.detail.v9;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.Reader;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1", f = "AppResolveDetailViewModelV3.kt", i = {0, 0}, l = {454}, m = "invokeSuspend", n = {"reader", "line"}, s = {"L$3", "L$4"})
@SourceDebugExtension({"SMAP\nAppResolveDetailViewModelV3.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppResolveDetailViewModelV3.kt\ncom/mathsolvenow/panda/ui/detail/v9/AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2058:1\n1#2:2059\n*E\n"})
public final class AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $questionId;
    final /* synthetic */ Response $response;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1(Response response, AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, Continuation<? super AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1> continuation) {
        super(2, continuation);
        this.$response = response;
        this.this$0 = appResolveDetailViewModelV3;
        this.$questionId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV3$streamSolveV9ModelData$1$onResponse$1(this.$response, this.this$0, this.$questionId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x008c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.BufferedReader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public final Object invokeSuspend(Object obj) {
        Reader readerCharStream;
        Closeable bufferedReader;
        AppResolveDetailViewModelV3 appResolveDetailViewModelV3;
        String str;
        Ref.ObjectRef objectRef;
        ?? r3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ResponseBody responseBodyBody = this.$response.body();
                    if (responseBodyBody != null && (readerCharStream = responseBodyBody.charStream()) != null) {
                        bufferedReader = readerCharStream instanceof BufferedReader ? (BufferedReader) readerCharStream : new BufferedReader(readerCharStream, 8192);
                        appResolveDetailViewModelV3 = this.this$0;
                        str = this.$questionId;
                        objectRef = new Ref.ObjectRef();
                        r3 = bufferedReader;
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$4;
                BufferedReader bufferedReader2 = (BufferedReader) this.L$3;
                str = (String) this.L$2;
                appResolveDetailViewModelV3 = (AppResolveDetailViewModelV3) this.L$1;
                bufferedReader = (Closeable) this.L$0;
                ResultKt.throwOnFailure(obj);
                r3 = bufferedReader2;
                while (true) {
                    String line = r3.readLine();
                    objectRef.element = line;
                    if (line == null) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                        break;
                    }
                    if (line != null) {
                        this.L$0 = bufferedReader;
                        this.L$1 = appResolveDetailViewModelV3;
                        this.L$2 = str;
                        this.L$3 = r3;
                        this.L$4 = objectRef;
                        this.label = 1;
                        if (appResolveDetailViewModelV3.x(str, line, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    if (!(e instanceof CancellationException)) {
                        AppResolveDetailViewModelV3.p(this.this$0, this.$questionId, e, null, 4, null);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            if (!(e instanceof CancellationException)) {
                AppResolveDetailViewModelV3.p(this.this$0, this.$questionId, e, null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
