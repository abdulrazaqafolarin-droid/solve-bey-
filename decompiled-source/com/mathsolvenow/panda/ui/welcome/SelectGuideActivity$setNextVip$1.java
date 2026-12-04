package com.mathsolvenow.panda.ui.welcome;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.products.QProductOfferDetails;
import com.qonversion.android.sdk.dto.products.QProductPrice;
import com.qonversion.android.sdk.dto.products.QProductPricingPhase;
import com.qonversion.android.sdk.dto.products.QProductStoreDetails;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: SelectGuideActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.welcome.SelectGuideActivity$setNextVip$1", f = "SelectGuideActivity.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSelectGuideActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectGuideActivity.kt\ncom/mathsolvenow/panda/ui/welcome/SelectGuideActivity$setNextVip$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,296:1\n1#2:297\n*E\n"})
public final class SelectGuideActivity$setNextVip$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SelectGuideActivity.GradeItem $item;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SelectGuideActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectGuideActivity$setNextVip$1(SelectGuideActivity selectGuideActivity, SelectGuideActivity.GradeItem gradeItem, Continuation<? super SelectGuideActivity$setNextVip$1> continuation) {
        super(2, continuation);
        this.this$0 = selectGuideActivity;
        this.$item = gradeItem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SelectGuideActivity$setNextVip$1 selectGuideActivity$setNextVip$1 = new SelectGuideActivity$setNextVip$1(this.this$0, this.$item, continuation);
        selectGuideActivity$setNextVip$1.L$0 = obj;
        return selectGuideActivity$setNextVip$1;
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        QProduct qProduct;
        SelectGuideActivity.GradeItem gradeItem;
        QProductOfferDetails basePlanSubscriptionOfferDetails;
        QProductPricingPhase basePlan;
        QProductPrice price;
        Object next;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "发起请求");
                SelectGuideActivity$setNextVip$1$productsRes$1 selectGuideActivity$setNextVip$1$productsRes$1 = new SelectGuideActivity$setNextVip$1$productsRes$1(BuildersKt.async$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new SelectGuideActivity$setNextVip$1$productsDeferred$1(null), 3, (Object) null), null);
                this.label = 1;
                obj = TimeoutKt.withTimeoutOrNull(2000L, selectGuideActivity$setNextVip$1$productsRes$1, this);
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
            LogUtils logUtils = LogUtils.INSTANCE;
            String str = this.this$0.TAG;
            if (result != null) {
                Object obj2 = result.unbox-impl();
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                list = (List) obj2;
            } else {
                list = null;
            }
            logUtils.debugInfo(str, "获取产品，productsRes：" + list);
            this.this$0.dismissLoading();
            if (result != null && !Result.isFailure-impl(result.unbox-impl())) {
                Object obj3 = result.unbox-impl();
                if (Result.isFailure-impl(obj3)) {
                    obj3 = null;
                }
                List list2 = (List) obj3;
                if (list2 == null || !list2.isEmpty()) {
                    Object obj4 = result.unbox-impl();
                    if (Result.isFailure-impl(obj4)) {
                        obj4 = null;
                    }
                    List list3 = (List) obj4;
                    if (list3 != null) {
                        Iterator it = list3.iterator();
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
                    if (qProduct == null) {
                        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Test_OnBoarding_Buy_Interrupt, MapsKt.mapOf(new Pair[]{TuplesKt.to("errorMsg", "产品列表中没有年包产品"), TuplesKt.to("errorCode", "1000")}));
                        this.this$0.x();
                        return Unit.INSTANCE;
                    }
                    QProductStoreDetails storeDetails = qProduct.getStoreDetails();
                    String formattedPrice = (storeDetails == null || (basePlanSubscriptionOfferDetails = storeDetails.getBasePlanSubscriptionOfferDetails()) == null || (basePlan = basePlanSubscriptionOfferDetails.getBasePlan()) == null || (price = basePlan.getPrice()) == null) ? null : price.getFormattedPrice();
                    LogUtils logUtils2 = LogUtils.INSTANCE;
                    logUtils2.debugInfo(this.this$0.TAG, "找到产品" + qProduct.getBasePlanId() + " ,价格：" + formattedPrice);
                    FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
                    firebaseLogger.logEvent("Onboarding_Annual_BasePrice", MapsKt.mapOf(TuplesKt.to("basePrice", formattedPrice == null ? "" : formattedPrice)));
                    if (CacheUtil.INSTANCE.isPlusUser()) {
                        logUtils2.debugInfo(this.this$0.TAG, "用户已订阅,调整首页");
                        firebaseLogger.logEvent(FirebaseEvent.Test_OnBoarding_Buy_Interrupt, MapsKt.mapOf(new Pair[]{TuplesKt.to("errorMsg", "用户已订阅"), TuplesKt.to("errorCode", "1001")}));
                        this.this$0.x();
                        return Unit.INSTANCE;
                    }
                    if (formattedPrice != null && StringsKt.contains$default(formattedPrice, QSViewModel.US_ANNUAL_PRICE, false, 2, (Object) null)) {
                        logUtils2.debugInfo(this.this$0.TAG, "美国用户直接跳转vip页面");
                        this.this$0.w(true, true);
                        return Unit.INSTANCE;
                    }
                    SelectGuideActivity.GradeItem gradeItem2 = this.$item;
                    if ((gradeItem2 == null || gradeItem2.getType() != UserGuideType.UNIVERSITY.getValue()) && ((gradeItem = this.$item) == null || gradeItem.getType() != UserGuideType.NOT_SCHOOL.getValue())) {
                        z = false;
                    }
                    this.this$0.w(false, z);
                    return Unit.INSTANCE;
                }
            }
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Test_OnBoarding_Buy_Interrupt, MapsKt.mapOf(new Pair[]{TuplesKt.to("errorMsg", "未获取到产品列表"), TuplesKt.to("errorCode", "1000")}));
            this.this$0.x();
            return Unit.INSTANCE;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "未获取到产品列表,接口异常，" + e);
            FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Test_OnBoarding_Buy_Interrupt, MapsKt.mapOf(new Pair[]{TuplesKt.to("errorMsg", "未获取到产品列表,接口异常"), TuplesKt.to("errorCode", "1000")}));
            e.printStackTrace();
            this.this$0.x();
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
