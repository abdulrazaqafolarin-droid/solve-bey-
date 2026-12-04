package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding;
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

/* JADX INFO: compiled from: NewOnboardingActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$buildSocial$3", f = "NewOnboardingActivity.kt", i = {}, l = {442}, m = "invokeSuspend", n = {}, s = {})
public final class NewOnboardingActivity$buildSocial$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NewOnboardingActivity.ReviewAdapter $adapter;
    final /* synthetic */ List<OnboardingReviews.Review> $reviews;
    final /* synthetic */ ViewOnboardingSocialBinding $social;
    int label;
    final /* synthetic */ NewOnboardingActivity this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$buildSocial$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: NewOnboardingActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$buildSocial$3$1", f = "NewOnboardingActivity.kt", i = {}, l = {444}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NewOnboardingActivity.ReviewAdapter $adapter;
        final /* synthetic */ List<OnboardingReviews.Review> $reviews;
        final /* synthetic */ ViewOnboardingSocialBinding $social;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ViewOnboardingSocialBinding viewOnboardingSocialBinding, NewOnboardingActivity.ReviewAdapter reviewAdapter, List<OnboardingReviews.Review> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$social = viewOnboardingSocialBinding;
            this.$adapter = reviewAdapter;
            this.$reviews = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$social, this.$adapter, this.$reviews, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0024 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x002f  */
        /* JADX WARN: Code duplicated, block: B:16:0x0040  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:12:0x0025). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0024
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r6)
                goto L25
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                kotlin.ResultKt.throwOnFailure(r6)
            L1a:
                r5.label = r2
                r3 = 3000(0xbb8, double:1.482E-320)
                java.lang.Object r6 = kotlinx.coroutines.DelayKt.delay(r3, r5)
                if (r6 != r0) goto L25
                return r0
            L25:
                com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding r6 = r5.$social
                androidx.viewpager2.widget.ViewPager2 r6 = r6.reviews
                int r6 = r6.getScrollState()
                if (r6 != 0) goto L1a
                com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding r6 = r5.$social
                androidx.viewpager2.widget.ViewPager2 r6 = r6.reviews
                int r6 = r6.getCurrentItem()
                com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$ReviewAdapter r1 = r5.$adapter
                int r1 = r1.getItemCount()
                int r1 = r1 - r2
                if (r6 < r1) goto L51
                com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding r6 = r5.$social
                androidx.viewpager2.widget.ViewPager2 r6 = r6.reviews
                java.util.List<com.mathsolvenow.panda.ui.welcome.onboarding.OnboardingReviews$Review> r1 = r5.$reviews
                int r1 = r1.size()
                int r1 = r1 * 300
                int r1 = r1 - r2
                r3 = 0
                r6.setCurrentItem(r1, r3)
            L51:
                com.mathsolvenow.panda.databinding.ViewOnboardingSocialBinding r6 = r5.$social
                androidx.viewpager2.widget.ViewPager2 r6 = r6.reviews
                int r1 = r6.getCurrentItem()
                int r1 = r1 + r2
                r6.setCurrentItem(r1, r2)
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingActivity$buildSocial$3.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOnboardingActivity$buildSocial$3(NewOnboardingActivity newOnboardingActivity, ViewOnboardingSocialBinding viewOnboardingSocialBinding, NewOnboardingActivity.ReviewAdapter reviewAdapter, List<OnboardingReviews.Review> list, Continuation<? super NewOnboardingActivity$buildSocial$3> continuation) {
        super(2, continuation);
        this.this$0 = newOnboardingActivity;
        this.$social = viewOnboardingSocialBinding;
        this.$adapter = reviewAdapter;
        this.$reviews = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewOnboardingActivity$buildSocial$3(this.this$0, this.$social, this.$adapter, this.$reviews, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            NewOnboardingActivity newOnboardingActivity = this.this$0;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$social, this.$adapter, this.$reviews, null);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(newOnboardingActivity, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
