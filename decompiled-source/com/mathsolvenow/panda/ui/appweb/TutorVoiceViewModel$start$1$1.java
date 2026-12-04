package com.mathsolvenow.panda.ui.appweb;

import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$start$1$1", f = "TutorVoiceViewModel.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
public final class TutorVoiceViewModel$start$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TutorVoiceViewModel.Session $current;
    int label;
    final /* synthetic */ TutorVoiceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorVoiceViewModel$start$1$1(TutorVoiceViewModel tutorVoiceViewModel, TutorVoiceViewModel.Session session, Continuation<? super TutorVoiceViewModel$start$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tutorVoiceViewModel;
        this.$current = session;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TutorVoiceViewModel$start$1$1(this.this$0, this.$current, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(MBInterstitialActivity.WEB_LOAD_TIME, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.this$0.d(this.$current)) {
            this.this$0.i(this.$current, "Started", "unavailable", "capture", "recorder_start_timeout");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
