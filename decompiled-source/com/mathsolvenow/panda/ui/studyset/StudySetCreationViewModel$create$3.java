package com.mathsolvenow.panda.ui.studyset;

import com.mathsolvenow.panda.analytics.FirebaseLogger;
import java.util.concurrent.CancellationException;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudySetCreationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.studyset.StudySetCreationViewModel$create$3", f = "StudySetCreationViewModel.kt", i = {0}, l = {270}, m = "invokeSuspend", n = {"rememberedHere"}, s = {"L$0"})
public final class StudySetCreationViewModel$create$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StudySetCreationInput $input;
    final /* synthetic */ boolean $resumedAfterPurchase;
    Object L$0;
    int label;
    final /* synthetic */ StudySetCreationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudySetCreationViewModel$create$3(StudySetCreationViewModel studySetCreationViewModel, StudySetCreationInput studySetCreationInput, boolean z, Continuation<? super StudySetCreationViewModel$create$3> continuation) {
        super(2, continuation);
        this.this$0 = studySetCreationViewModel;
        this.$input = studySetCreationInput;
        this.$resumedAfterPurchase = z;
    }

    public static final Unit c(StudySetCreationViewModel studySetCreationViewModel, StudySetCreationInput studySetCreationInput, Ref.BooleanRef booleanRef) {
        StudySetCreationStore studySetCreationStore = studySetCreationViewModel.store;
        if (studySetCreationStore == null) {
            Intrinsics.throwUninitializedPropertyAccessException("store");
            studySetCreationStore = null;
        }
        studySetCreationStore.remember(studySetCreationInput);
        booleanRef.element = true;
        return Unit.INSTANCE;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudySetCreationViewModel$create$3(this.this$0, this.$input, this.$resumedAfterPurchase, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objCreate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Ref.BooleanRef booleanRef = this.label;
        try {
            if (booleanRef == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), null, true, 0.0f, null, null, null, null, null, 0, false, null, false, false, null, null, null, null, 127997, null));
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                StudySetCreationRepository studySetCreationRepository = this.this$0.repository;
                final StudySetCreationInput studySetCreationInput = this.$input;
                final StudySetCreationViewModel studySetCreationViewModel = this.this$0;
                Function0<Unit> function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.studyset.m1
                    public final Object invoke() {
                        return StudySetCreationViewModel$create$3.c(studySetCreationViewModel, studySetCreationInput, booleanRef2);
                    }
                };
                this.L$0 = booleanRef2;
                this.label = 1;
                objCreate = studySetCreationRepository.create(studySetCreationInput, function0, this);
                booleanRef = booleanRef2;
                if (objCreate == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (booleanRef != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
                objCreate = obj;
                booleanRef = booleanRef3;
            }
            long jLongValue = ((Number) objCreate).longValue();
            StudySetCreationStore studySetCreationStore = this.this$0.store;
            if (studySetCreationStore == null) {
                Intrinsics.throwUninitializedPropertyAccessException("store");
                studySetCreationStore = null;
            }
            studySetCreationStore.complete();
            FirebaseLogger.INSTANCE.logEvent("StudySet_Creation_Success", MapsKt.mapOf(new Pair[]{TuplesKt.to("deckId", Boxing.boxLong(jLongValue)), TuplesKt.to("createEntrance", this.this$0.getEntrance())}));
            this.this$0.getAnalytics().created(jLongValue, this.$input.getResources());
            this.this$0.getState$Solvely_v3_0_6_11_27_00_41_release().setValue(StudySetCreationViewModel.State.copy$default(this.this$0.c(), StudySetCreationViewModel.Stage.DONE, false, 0.0f, null, null, null, null, null, 0, false, null, false, false, Boxing.boxLong(jLongValue), null, null, null, 122876, null));
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.this$0.d(e2, this.$resumedAfterPurchase, booleanRef.element);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
