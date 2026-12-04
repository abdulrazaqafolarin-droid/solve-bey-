package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonObject;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: ExamPrepRequests.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1", f = "ExamPrepRequests.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nExamPrepRequests.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExamPrepRequests.kt\ncom/mathsolvenow/panda/ui/examprep/ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ long $sent;
    final /* synthetic */ long $total;
    int label;
    final /* synthetic */ ExamPrepRequests this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1(ExamPrepRequests examPrepRequests, String str, long j, long j2, Continuation<? super ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1> continuation) {
        super(2, continuation);
        this.this$0 = examPrepRequests;
        this.$id = str;
        this.$sent = j;
        this.$total = j2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepRequests$execute$requestBody$1$writeTo$progressSink$1$write$1(this.this$0, this.$id, this.$sent, this.$total, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Job job = (Job) this.this$0.jobs.get(this.$id);
        if (job != null && job.isActive()) {
            ExamPrepRequests examPrepRequests = this.this$0;
            JsonObject jsonObject = new JsonObject();
            String str = this.$id;
            long j = this.$sent;
            long j2 = this.$total;
            jsonObject.addProperty("requestId", str);
            jsonObject.addProperty("success", Boxing.boxBoolean(true));
            jsonObject.addProperty("progress", Boxing.boxBoolean(true));
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("loaded", Boxing.boxLong(j));
            jsonObject2.addProperty("total", Boxing.boxLong(j2));
            Unit unit = Unit.INSTANCE;
            jsonObject.add(DataSchemeDataSource.SCHEME_DATA, jsonObject2);
            examPrepRequests.b(jsonObject);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
