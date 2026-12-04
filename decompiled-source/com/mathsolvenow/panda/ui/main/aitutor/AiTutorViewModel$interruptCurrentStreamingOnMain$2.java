package com.mathsolvenow.panda.ui.main.aitutor;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.data.repository.local.AiTutorRepository;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AiTutorViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$interruptCurrentStreamingOnMain$2", f = "AiTutorViewModel.kt", i = {}, l = {542}, m = "invokeSuspend", n = {}, s = {})
public final class AiTutorViewModel$interruptCurrentStreamingOnMain$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $currentStreamingAskTime;
    final /* synthetic */ Pair<Long, Integer> $key;
    final /* synthetic */ StreamingState $streamingState;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$interruptCurrentStreamingOnMain$2(AiTutorViewModel aiTutorViewModel, long j, Pair<Long, Integer> pair, StreamingState streamingState, Continuation<? super AiTutorViewModel$interruptCurrentStreamingOnMain$2> continuation) {
        super(2, continuation);
        this.this$0 = aiTutorViewModel;
        this.$currentStreamingAskTime = j;
        this.$key = pair;
        this.$streamingState = streamingState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$interruptCurrentStreamingOnMain$2(this.this$0, this.$currentStreamingAskTime, this.$key, this.$streamingState, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objFindAiTutor;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AiTutorRepository repository = this.this$0.getRepository();
            long j = this.$currentStreamingAskTime;
            this.label = 1;
            objFindAiTutor = repository.findAiTutor(j, 2, this);
            if (objFindAiTutor == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objFindAiTutor = obj;
        }
        AiTutor aiTutor = (AiTutor) objFindAiTutor;
        if (aiTutor != null) {
            StreamingState streamingState = this.$streamingState;
            long j2 = this.$currentStreamingAskTime;
            AiTutorViewModel aiTutorViewModel = this.this$0;
            if (streamingState == null || streamingState.getAnswer().length() <= 0) {
                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "❌ 中断请求且无数据返回，记录为错误状态: askTime=" + j2);
                aiTutorViewModel.updateMessage(new AiTutor(aiTutor.getMessageType(), aiTutor.getAskTime(), 100, 2, aiTutor.getTitle(), aiTutor.getDialogueText(), aiTutor.getAnswer(), aiTutor.getEmoji(), aiTutor.getResponseTime(), aiTutor.getRequestTime()));
            } else {
                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "✅ 中断请求但有数据返回，记录为完成状态: askTime=" + j2 + ", answer长度=" + streamingState.getAnswer().length());
                aiTutorViewModel.updateMessage(new AiTutor(aiTutor.getMessageType(), aiTutor.getAskTime(), 0, 2, aiTutor.getTitle(), aiTutor.getDialogueText(), streamingState.getAnswer(), aiTutor.getEmoji(), aiTutor.getResponseTime(), aiTutor.getRequestTime()));
            }
        }
        this.this$0.h(this.$key);
        this.this$0._isStreaming.setValue(new Pair(Boxing.boxLong(0L), Boxing.boxBoolean(false)));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
