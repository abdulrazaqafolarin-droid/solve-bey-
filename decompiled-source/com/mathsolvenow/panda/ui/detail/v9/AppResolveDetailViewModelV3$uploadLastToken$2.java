package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.data.dao.AnswerAttemptDao;
import com.mathsolvenow.panda.data.model.entity.AnswerAttemptEntity;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3$uploadLastToken$2", f = "AppResolveDetailViewModelV3.kt", i = {0}, l = {1932}, m = "invokeSuspend", n = {"t"}, s = {"J$0"})
public final class AppResolveDetailViewModelV3$uploadLastToken$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    long J$0;
    int label;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$uploadLastToken$2(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, String str, Continuation<? super AppResolveDetailViewModelV3$uploadLastToken$2> continuation) {
        super(2, continuation);
        this.this$0 = appResolveDetailViewModelV3;
        this.$answerId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppResolveDetailViewModelV3$uploadLastToken$2(this.this$0, this.$answerId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.this$0.fromScan || Intrinsics.areEqual(this.this$0.isUploadLastTokenMap.get(this.$answerId), Boxing.boxBoolean(true))) {
                return Unit.INSTANCE;
            }
            Long l = (Long) this.this$0.answerStartTimeMap.get(this.$answerId);
            if (l == null) {
                return Unit.INSTANCE;
            }
            long jLongValue = l.longValue();
            this.this$0.isUploadLastTokenMap.put(this.$answerId, Boxing.boxBoolean(true));
            long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
            AnswerAttemptDao answerAttemptDao = this.this$0.answerAttemptDao;
            String str = this.$answerId;
            this.J$0 = jCurrentTimeMillis;
            this.label = 1;
            obj = answerAttemptDao.getByAnswerId(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        AnswerAttemptEntity answerAttemptEntity = (AnswerAttemptEntity) obj;
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.solve_time_last_token, MapsKt.mapOf(new Pair[]{TuplesKt.to("use_time", Boxing.boxLong(j)), TuplesKt.to("answerPosition", Boxing.boxInt(answerAttemptEntity != null ? answerAttemptEntity.getAttemptNo() : 0)), TuplesKt.to("answerId", this.$answerId)}));
        LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "上报 solve_time_last_token: answerId=" + this.$answerId + ", use_time=" + j + ", fromScan=" + this.this$0.fromScan);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
