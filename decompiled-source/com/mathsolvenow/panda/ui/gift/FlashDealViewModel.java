package com.mathsolvenow.panda.ui.gift;

import android.util.Log;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.data.model.bean.UserPurch;
import com.mathsolvenow.panda.user.manager.UserManager;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FlashDealViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00050\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/gift/FlashDealViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "userPurchList", "", "callBack", "Lkotlin/Function1;", "", "Lcom/mathsolvenow/panda/data/model/bean/UserPurch;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlashDealViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.gift.FlashDealViewModel$userPurchList$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlashDealViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "Lcom/mathsolvenow/panda/data/model/bean/UserPurch;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.gift.FlashDealViewModel$userPurchList$1", f = "FlashDealViewModel.kt", i = {}, l = {27}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends UserPurch>>>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to("purchaseType", "comsumable"), TuplesKt.to("abTest", ABTest.INSTANCE.subscribeOnStr())}));
                this.label = 1;
                obj = apiService.userPurchList(mapAddCommonParts, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }

        public final Object invoke(Continuation<? super BaseResponse<List<UserPurch>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit d(Function1 function1, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        Log.d(LogExtKt.TAG, "userPurchList result: " + list);
        function1.invoke(list);
        return Unit.INSTANCE;
    }

    public static final Unit e(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        Log.d(LogExtKt.TAG, "userPurchList: " + appException);
        return Unit.INSTANCE;
    }

    public final void userPurchList(@NotNull final Function1<? super List<UserPurch>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (UserManager.INSTANCE.getUserInfo() == null) {
            return;
        }
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(null), new Function1() { // from class: com.mathsolvenow.panda.ui.gift.a
            public final Object invoke(Object obj) {
                return FlashDealViewModel.d(callBack, (List) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.gift.b
            public final Object invoke(Object obj) {
                return FlashDealViewModel.e((AppException) obj);
            }
        }, false, null, 24, null);
    }
}
