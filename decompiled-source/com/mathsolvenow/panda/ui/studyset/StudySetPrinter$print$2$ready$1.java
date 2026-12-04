package com.mathsolvenow.panda.ui.studyset;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetPrinter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetPrinter$print$2$ready$1", f = "StudySetPrinter.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetPrinter$print$2$ready$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $html;
    int label;
    final /* synthetic */ StudySetPrinter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetPrinter$print$2$ready$1(StudySetPrinter studySetPrinter, String str, Continuation<? super StudySetPrinter$print$2$ready$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetPrinter;
        this.$html = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetPrinter$print$2$ready$1(this.this$0, this.$html, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StudySetPrinter studySetPrinter = this.this$0;
            String str = this.$html;
            this.label = 1;
            obj = studySetPrinter.f(str, this);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
