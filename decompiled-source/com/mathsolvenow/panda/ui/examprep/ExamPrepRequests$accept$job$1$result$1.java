package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ExamPrepRequests.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonElement;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$accept$job$1$result$1", f = "ExamPrepRequests.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
public final class ExamPrepRequests$accept$job$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JsonElement>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ JsonObject $payload;
    int label;
    final /* synthetic */ ExamPrepRequests this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepRequests$accept$job$1$result$1(ExamPrepRequests examPrepRequests, String str, JsonObject jsonObject, Continuation<? super ExamPrepRequests$accept$job$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = examPrepRequests;
        this.$id = str;
        this.$payload = jsonObject;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepRequests$accept$job$1$result$1(this.this$0, this.$id, this.$payload, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ExamPrepRequests examPrepRequests = this.this$0;
            String str = this.$id;
            JsonObject jsonObject = this.$payload;
            this.label = 1;
            obj = examPrepRequests.a(str, jsonObject, this);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JsonElement> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
