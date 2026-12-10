package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.panda.app.speech.SpeechRecognitionManager;
import java.io.File;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$beginRecognition$1", f = "TutorVoiceViewModel.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
public final class TutorVoiceViewModel$beginRecognition$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TutorVoiceViewModel.Session $current;
    final /* synthetic */ File $output;
    int label;
    final /* synthetic */ TutorVoiceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorVoiceViewModel$beginRecognition$1(TutorVoiceViewModel tutorVoiceViewModel, TutorVoiceViewModel.Session session, File file, Continuation<? super TutorVoiceViewModel$beginRecognition$1> continuation) {
        super(2, continuation);
        this.this$0 = tutorVoiceViewModel;
        this.$current = session;
        this.$output = file;
    }

    public static final Unit c(TutorVoiceViewModel tutorVoiceViewModel, TutorVoiceViewModel.Session session, File file, boolean z, String str) {
        if (!tutorVoiceViewModel.d(session)) {
            return Unit.INSTANCE;
        }
        if (!z) {
            session.getResult().markFailed();
        }
        tutorVoiceViewModel.l(session, file, z);
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TutorVoiceViewModel$beginRecognition$1(this.this$0, this.$current, this.$output, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TutorVoiceViewModel$beginRecognition$1$token$1 tutorVoiceViewModel$beginRecognition$1$token$1 = new TutorVoiceViewModel$beginRecognition$1$token$1(this.this$0, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(4000L, tutorVoiceViewModel$beginRecognition$1$token$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        if (!this.this$0.d(this.$current)) {
            return Unit.INSTANCE;
        }
        if (pair == null) {
            Deferred deferred = this.this$0.preparation;
            if (deferred != null) {
                Job.DefaultImpls.cancel$default(deferred, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.preparation = null;
            this.$current.getResult().markFailed();
            this.this$0.l(this.$current, this.$output, false);
        } else {
            SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
            String str = (String) pair.getFirst();
            String str2 = (String) pair.getSecond();
            final TutorVoiceViewModel tutorVoiceViewModel = this.this$0;
            final TutorVoiceViewModel.Session session = this.$current;
            final File file = this.$output;
            speechRecognitionManager.configure(str, str2, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.a2
                public final Object invoke(Object obj2, Object obj3) {
                    return TutorVoiceViewModel$beginRecognition$1.c(tutorVoiceViewModel, session, file, ((Boolean) obj2).booleanValue(), (String) obj3);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
