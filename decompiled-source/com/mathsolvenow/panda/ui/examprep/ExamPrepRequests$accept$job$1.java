package com.mathsolvenow.panda.ui.examprep;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: ExamPrepRequests.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepRequests$accept$job$1", f = "ExamPrepRequests.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
public final class ExamPrepRequests$accept$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    final /* synthetic */ String $operation;
    final /* synthetic */ JsonObject $payload;
    int label;
    final /* synthetic */ ExamPrepRequests this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepRequests$accept$job$1(String str, ExamPrepRequests examPrepRequests, JsonObject jsonObject, String str2, Continuation<? super ExamPrepRequests$accept$job$1> continuation) {
        super(2, continuation);
        this.$operation = str;
        this.this$0 = examPrepRequests;
        this.$payload = jsonObject;
        this.$id = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExamPrepRequests$accept$job$1(this.$operation, this.this$0, this.$payload, this.$id, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String code;
        JsonElement jsonElement;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                try {
                    try {
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            if (Intrinsics.areEqual(this.$operation, "releaseMaterials")) {
                                this.this$0.materials.release(this.$payload);
                                jsonElement = JsonNull.INSTANCE;
                            } else {
                                ExamPrepRequests$accept$job$1$result$1 examPrepRequests$accept$job$1$result$1 = new ExamPrepRequests$accept$job$1$result$1(this.this$0, this.$id, this.$payload, null);
                                this.label = 1;
                                obj = TimeoutKt.withTimeout(ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, examPrepRequests$accept$job$1$result$1, this);
                                if (obj == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.this$0.b(WebkitBridgeScripts.INSTANCE.success(this.$id, jsonElement));
                            this.this$0.jobs.remove(this.$id);
                            return Unit.INSTANCE;
                        }
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        jsonElement = (JsonElement) obj;
                        this.this$0.b(WebkitBridgeScripts.INSTANCE.success(this.$id, jsonElement));
                    } catch (TimeoutCancellationException unused) {
                        this.this$0.b(WebkitBridgeScripts.INSTANCE.failure(this.$id, "TIMEOUT", "Material upload timed out"));
                    }
                } catch (Exception e) {
                    ExamPrepOperations.Failure failure = e instanceof ExamPrepOperations.Failure ? (ExamPrepOperations.Failure) e : null;
                    if (failure == null || (code = failure.getCode()) == null) {
                        code = e instanceof IllegalArgumentException ? "INVALID_PAYLOAD" : "NETWORK_ERROR";
                    }
                    LogUtils.INSTANCE.debugInfo("ExamPrepRequest", "failed operation=" + this.$operation + " code=" + code);
                    this.this$0.b(WebkitBridgeScripts.INSTANCE.failure(this.$id, code, "Material request failed"));
                }
                this.this$0.jobs.remove(this.$id);
                return Unit.INSTANCE;
            } catch (CancellationException e2) {
                throw e2;
            }
        } catch (Throwable th) {
            this.this$0.jobs.remove(this.$id);
            throw th;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
