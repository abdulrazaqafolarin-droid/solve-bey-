package com.mathsolvenow.panda.ui.main.aitutor;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.model.entity.AiTutor;
import com.mathsolvenow.panda.data.repository.local.AiTutorRepository;
import java.util.Map;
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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.aitutor.AiTutorViewModel$handlerStreamChatData$2", f = "AiTutorViewModel.kt", i = {0}, l = {353}, m = "invokeSuspend", n = {"key"}, s = {"L$0"})
public final class AiTutorViewModel$handlerStreamChatData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $askTime;
    final /* synthetic */ AiTutor $requestBean;
    Object L$0;
    int label;
    final /* synthetic */ AiTutorViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTutorViewModel$handlerStreamChatData$2(AiTutorViewModel aiTutorViewModel, long j, AiTutor aiTutor, Continuation<? super AiTutorViewModel$handlerStreamChatData$2> continuation) {
        super(2, continuation);
        this.this$0 = aiTutorViewModel;
        this.$askTime = j;
        this.$requestBean = aiTutor;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiTutorViewModel$handlerStreamChatData$2(this.this$0, this.$askTime, this.$requestBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objFindAiTutor;
        Pair pair;
        String answer;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pairG = this.this$0.g(this.$askTime, 2);
            AiTutorRepository repository = this.this$0.getRepository();
            long j = this.$askTime;
            this.L$0 = pairG;
            this.label = 1;
            objFindAiTutor = repository.findAiTutor(j, 2, this);
            if (objFindAiTutor == coroutine_suspended) {
                return coroutine_suspended;
            }
            pair = pairG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pair = (Pair) this.L$0;
            ResultKt.throwOnFailure(obj);
            objFindAiTutor = obj;
        }
        AiTutor aiTutor = (AiTutor) objFindAiTutor;
        if (aiTutor != null) {
            AiTutorViewModel aiTutorViewModel = this.this$0;
            long j2 = this.$askTime;
            AiTutor aiTutor2 = this.$requestBean;
            StreamingState streamingState = (StreamingState) ((Map) aiTutorViewModel._streamingStates.getValue()).get(pair);
            if (streamingState == null || (answer = streamingState.getAnswer()) == null) {
                answer = aiTutor.getAnswer();
            }
            aiTutorViewModel.updateMessage(new AiTutor(aiTutor.getMessageType(), aiTutor.getAskTime(), 0, 2, aiTutor.getTitle(), aiTutor.getDialogueText(), answer, aiTutor.getEmoji(), aiTutor.getResponseTime(), aiTutor.getRequestTime()));
            aiTutorViewModel.h(pair);
            aiTutorViewModel.resetSessionIdAskTimes.remove(Boxing.boxLong(j2));
            if (((Map) aiTutorViewModel._streamingStates.getValue()).isEmpty() || ((Number) ((Pair) aiTutorViewModel._isStreaming.getValue()).getFirst()).longValue() == aiTutor2.getAskTime()) {
                aiTutorViewModel._isStreaming.setValue(new Pair(Boxing.boxLong(aiTutor2.getAskTime()), Boxing.boxBoolean(false)));
                LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "✅ 所有流式完成，恢复发送按钮");
            }
            LogUtils.INSTANCE.debugInfo("AiTutorViewModel", "✅ 流式完成，已写入数据库并清理流式数据: askTime=" + j2);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
