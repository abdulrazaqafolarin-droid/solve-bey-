package com.mathsolvenow.panda.ui.welcome.onboarding;

import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.products.QProductOfferDetails;
import com.qonversion.android.sdk.dto.products.QProductPrice;
import com.qonversion.android.sdk.dto.products.QProductPricingPhase;
import com.qonversion.android.sdk.dto.products.QProductStoreDetails;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: NewOnboardingViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.onboarding.NewOnboardingViewModel$complete$2", f = "NewOnboardingViewModel.kt", i = {}, l = {PsExtractor.PRIVATE_STREAM_1}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nNewOnboardingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NewOnboardingViewModel.kt\ncom/mathsolvenow/panda/ui/welcome/onboarding/NewOnboardingViewModel$complete$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class NewOnboardingViewModel$complete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $grade;
    int label;
    final /* synthetic */ NewOnboardingViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewOnboardingViewModel$complete$2(NewOnboardingViewModel newOnboardingViewModel, int i, Continuation<? super NewOnboardingViewModel$complete$2> continuation) {
        super(2, continuation);
        this.this$0 = newOnboardingViewModel;
        this.$grade = i;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewOnboardingViewModel$complete$2(this.this$0, this.$grade, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    public final Object invokeSuspend(Object obj) {
        QProduct qProduct;
        QProductStoreDetails storeDetails;
        QProductOfferDetails basePlanSubscriptionOfferDetails;
        QProductPricingPhase basePlan;
        QProductPrice price;
        String formattedPrice;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NewOnboardingViewModel$complete$2$annual$1 newOnboardingViewModel$complete$2$annual$1 = new NewOnboardingViewModel$complete$2$annual$1(null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(2000L, newOnboardingViewModel$complete$2$annual$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result != null) {
                Object obj2 = result.unbox-impl();
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((QProduct) next).getBasePlanId(), QSViewModel.ANNUAL_ID));
                    qProduct = (QProduct) next;
                } else {
                    qProduct = null;
                }
            } else {
                qProduct = null;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
        boolean z2 = (qProduct == null || (storeDetails = qProduct.getStoreDetails()) == null || (basePlanSubscriptionOfferDetails = storeDetails.getBasePlanSubscriptionOfferDetails()) == null || (basePlan = basePlanSubscriptionOfferDetails.getBasePlan()) == null || (price = basePlan.getPrice()) == null || (formattedPrice = price.getFormattedPrice()) == null || !StringsKt.contains$default(formattedPrice, QSViewModel.US_ANNUAL_PRICE, false, 2, (Object) null)) ? false : true;
        MutableLiveData<NewOnboardingViewModel.Destination> destination = this.this$0.getDestination();
        boolean z3 = (qProduct == null || CacheUtil.INSTANCE.isPlusUser()) ? false : true;
        if (!z2 && !CollectionsKt.listOf(new Integer[]{Boxing.boxInt(4), Boxing.boxInt(5)}).contains(Boxing.boxInt(this.$grade))) {
            z = false;
        }
        destination.setValue(new NewOnboardingViewModel.Destination(z3, z2, z));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
