package com.mathsolvenow.panda.ui.detail.v9;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initLanguageSwitchButton$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1554}, m = "invokeSuspend", n = {}, s = {})
public final class SolveyStreamDetailActivityV9$initLanguageSwitchButton$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$initLanguageSwitchButton$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super SolveyStreamDetailActivityV9$initLanguageSwitchButton$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$initLanguageSwitchButton$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow<SolveDetailV9ViewModel.LanguageButtonState> languageButtonState = ((SolveDetailV9ViewModel) this.this$0.getMViewModel()).getLanguageButtonState();
            final SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$initLanguageSwitchButton$1.1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(SolveDetailV9ViewModel.LanguageButtonState languageButtonState2, Continuation<? super Unit> continuation) {
                    if (solveyStreamDetailActivityV9.isFinishing() || solveyStreamDetailActivityV9.isDestroyed()) {
                        return Unit.INSTANCE;
                    }
                    solveyStreamDetailActivityV9.t2(languageButtonState2);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (languageButtonState.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
