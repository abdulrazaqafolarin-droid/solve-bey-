package com.mathsolvenow.panda.ui.studyset;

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

/* JADX INFO: compiled from: StudySetCreationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$reconcile$1", f = "StudySetCreationViewModel.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetCreationViewModel$reconcile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationViewModel$reconcile$1(StudySetCreationViewModel studySetCreationViewModel, Continuation<? super StudySetCreationViewModel$reconcile$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$reconcile$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objReconcile;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        StudySetCreationStore studySetCreationStore = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, true, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 130045, null));
                StudySetCreationStore studySetCreationStore2 = this.this$0.store;
                if (studySetCreationStore2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                    studySetCreationStore2 = null;
                }
                StudySetCreationAttempt studySetCreationAttemptAttempt = studySetCreationStore2.attempt();
                if (studySetCreationAttemptAttempt == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                StudySetCreationRepository studySetCreationRepository = this.this$0.repository;
                this.label = 1;
                objReconcile = studySetCreationRepository.reconcile(studySetCreationAttemptAttempt, this);
                if (objReconcile == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objReconcile = obj;
            }
            Long l = (Long) objReconcile;
            if (l == null) {
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, "CREATION_UNKNOWN", false, false, null, null, null, null, 130045, null));
            } else {
                StudySetCreationStore studySetCreationStore3 = this.this$0.store;
                if (studySetCreationStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                } else {
                    studySetCreationStore = studySetCreationStore3;
                }
                studySetCreationStore.complete();
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.DONE, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, l, null, null, null, 122876, null));
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, "CREATION_UNKNOWN", false, false, null, null, null, null, 130045, null));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
