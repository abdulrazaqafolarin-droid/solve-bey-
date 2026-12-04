package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: NewOnboardingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$showStep$1", f = "NewOnboardingViewModel.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
public final class NewOnboardingViewModel$showStep$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ OnboardingState $current;
    Object L$0;
    int label;
    final /* synthetic */ NewOnboardingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOnboardingViewModel$showStep$1(NewOnboardingViewModel newOnboardingViewModel, OnboardingState onboardingState, Continuation<? super NewOnboardingViewModel$showStep$1> continuation) {
        super(2, continuation);
        this.this$0 = newOnboardingViewModel;
        this.$current = onboardingState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewOnboardingViewModel$showStep$1(this.this$0, this.$current, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        MutableLiveData<List<String>> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<List<String>> recommendations = this.this$0.getRecommendations();
            OnboardingRepository onboardingRepository = this.this$0.repository;
            OnboardingState onboardingState = this.$current;
            this.L$0 = recommendations;
            this.label = 1;
            Object objRecommendations = onboardingRepository.recommendations(onboardingState, this);
            if (objRecommendations == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData = recommendations;
            obj = objRecommendations;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.setValue(obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
