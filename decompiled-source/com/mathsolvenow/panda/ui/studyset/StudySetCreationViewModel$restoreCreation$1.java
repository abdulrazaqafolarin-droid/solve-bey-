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
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$restoreCreation$1", f = "StudySetCreationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class StudySetCreationViewModel$restoreCreation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $restoreDraft;
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationViewModel$restoreCreation$1(StudySetCreationViewModel studySetCreationViewModel, boolean z, Continuation<? super StudySetCreationViewModel$restoreCreation$1> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
        this.$restoreDraft = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$restoreCreation$1(this.this$0, this.$restoreDraft, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        StudySetCreationInput input;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            if (!this.this$0.getIdentity().validSession()) {
                throw new IllegalStateException("Check failed.");
            }
            StudySetCreationStore studySetCreationStore = this.this$0.store;
            StudySetCreationInput studySetCreationInputDraft = null;
            StudySetCreationStore studySetCreationStore2 = null;
            if (studySetCreationStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("store");
                studySetCreationStore = null;
            }
            StudySetCreationAttempt studySetCreationAttemptAttempt = studySetCreationStore.attempt();
            if (studySetCreationAttemptAttempt != null && (input = studySetCreationAttemptAttempt.getInput()) != null) {
                studySetCreationInputDraft = input;
            } else if (this.$restoreDraft) {
                StudySetCreationStore studySetCreationStore3 = this.this$0.store;
                if (studySetCreationStore3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("store");
                } else {
                    studySetCreationStore2 = studySetCreationStore3;
                }
                studySetCreationInputDraft = studySetCreationStore2.draft();
            }
            boolean z = true;
            this.this$0.storageReady = true;
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, true, null, false, false, null, null, null, null, 129535, null));
            if (studySetCreationInputDraft != null) {
                StudySetCreationViewModel studySetCreationViewModel = this.this$0;
                if (studySetCreationAttemptAttempt == null) {
                    z = false;
                }
                studySetCreationViewModel.h(studySetCreationInputDraft, z);
            }
            return Unit.INSTANCE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, false, 0.0f, null, null, null, null, null, 0, false, "CREATION_STORAGE_UNAVAILABLE", false, false, null, null, null, null, 130047, null));
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
