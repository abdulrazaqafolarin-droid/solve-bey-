package com.mathsolvenow.panda.app.service;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.data.model.bean.JPushMessageBean;
import com.mathsolvenow.panda.ui.main.MainActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JPushMessageDispatcher.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/app/service/JPushMessageDispatcher;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;", "message", "", "dispatch", "(Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "eventKey", "a", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/JPushMessageBean;)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JPushMessageDispatcher {

    @NotNull
    public static final JPushMessageDispatcher INSTANCE = new JPushMessageDispatcher();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.service.JPushMessageDispatcher$dispatch$1, reason: invalid class name */
    /* JADX INFO: compiled from: JPushMessageDispatcher.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.service.JPushMessageDispatcher", f = "JPushMessageDispatcher.kt", i = {0}, l = {28}, m = "dispatch", n = {"message"}, s = {"L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JPushMessageDispatcher.this.dispatch(null, this);
        }
    }

    public final void a(String eventKey, JPushMessageBean message) {
        LiveEventBus.get(eventKey, JPushMessageBean.class).post(message);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object dispatch(@NotNull JPushMessageBean jPushMessageBean, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            int messageType = jPushMessageBean.getExtras().getMessageType();
            if (messageType == CustomMessageType.tuling.getValue()) {
                a(JPushReceiverKt.PUSH_TULIN_KEY, jPushMessageBean);
            } else if (messageType == CustomMessageType.solve.getValue() || messageType == CustomMessageType.questionVideo.getValue() || messageType == CustomMessageType.questionVideoCover.getValue() || messageType == CustomMessageType.questionVisuals.getValue() || messageType == CustomMessageType.answerVisualAnnotation.getValue() || messageType == CustomMessageType.refreshData.getValue()) {
                SolvePushHandler solvePushHandler = SolvePushHandler.INSTANCE;
                anonymousClass1.L$0 = jPushMessageBean;
                anonymousClass1.label = 1;
                if (solvePushHandler.handle(jPushMessageBean, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (messageType == CustomMessageType.aitutor.getValue()) {
                a(JPushReceiverKt.PUSH_AITUTOR_KEY, jPushMessageBean);
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jPushMessageBean = (JPushMessageBean) anonymousClass1.L$0;
        ResultKt.throwOnFailure(obj);
        if (App.INSTANCE.getMCurrentActivity() instanceof MainActivity) {
            PushBannerPresenter.INSTANCE.showAppAlert(jPushMessageBean);
        }
        return Unit.INSTANCE;
    }
}
