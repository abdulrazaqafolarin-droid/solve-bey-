package com.mathsolvenow.panda.ui.welcome.onboarding;

import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.qonversion.android.sdk.dto.products.QProduct;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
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
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$complete$2$annual$1", f = "NewOnboardingViewModel.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {}, s = {})
public final class NewOnboardingViewModel$complete$2$annual$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends QProduct>>>, Object> {
    int label;

    public NewOnboardingViewModel$complete$2$annual$1(Continuation<? super NewOnboardingViewModel$complete$2$annual$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewOnboardingViewModel$complete$2$annual$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objM225awaitAvailableProductsIoAF18A;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QSViewModel qsViewModel = App.INSTANCE.getQsViewModel();
            this.label = 1;
            objM225awaitAvailableProductsIoAF18A = qsViewModel.m225awaitAvailableProductsIoAF18A(this);
            if (objM225awaitAvailableProductsIoAF18A == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM225awaitAvailableProductsIoAF18A = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objM225awaitAvailableProductsIoAF18A);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<QProduct>>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
