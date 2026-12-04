package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: OnboardingSync.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingSync;", "", "<init>", "()V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "observe", "(Landroidx/lifecycle/LifecycleOwner;)V", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository;", "repository", "a", "(Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingRepository;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OnboardingSync {

    @NotNull
    public static final OnboardingSync INSTANCE = new OnboardingSync();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingSync$observe$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnboardingSync.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingSync$observe$1", f = "OnboardingSync.kt", i = {0}, l = {15, 16}, m = "invokeSuspend", n = {"repository"}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            final OnboardingRepository onboardingRepository;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    onboardingRepository = (OnboardingRepository) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
            ResultKt.throwOnFailure(obj);
            onboardingRepository = new OnboardingRepository();
            OnboardingSync onboardingSync = OnboardingSync.INSTANCE;
            this.L$0 = onboardingRepository;
            this.label = 1;
            if (onboardingSync.a(onboardingRepository, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
            FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingSync.observe.1.1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                    Object objA = OnboardingSync.INSTANCE.a(onboardingRepository, continuation);
                    return objA == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objA : Unit.INSTANCE;
                }
            };
            this.L$0 = null;
            this.label = 2;
            if (userEventFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(OnboardingRepository onboardingRepository, Continuation<? super Unit> continuation) {
        OnboardingSync$upload$1 onboardingSync$upload$1;
        if (continuation instanceof OnboardingSync$upload$1) {
            onboardingSync$upload$1 = (OnboardingSync$upload$1) continuation;
            int i = onboardingSync$upload$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                onboardingSync$upload$1.label = i - Integer.MIN_VALUE;
            } else {
                onboardingSync$upload$1 = new OnboardingSync$upload$1(this, continuation);
            }
        } else {
            onboardingSync$upload$1 = new OnboardingSync$upload$1(this, continuation);
        }
        Object obj = onboardingSync$upload$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = onboardingSync$upload$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                onboardingSync$upload$1.label = 1;
                if (onboardingRepository.uploadPending(onboardingSync$upload$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    public final void observe(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(owner), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }
}
