package com.mathsolvenow.panda.ui.coins;

import android.util.Log;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.UserPurch;
import com.mathsolvenow.panda.ui.detail.SolveModel;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CoinsViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\rJ\u001c\u0010\u000e\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\rJ\u0016\u0010\u000f\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010J2\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\t2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\rH\u0007J\u001c\u0010\u0016\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\rJN\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00132\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\r2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u000b0\rJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\tJ$\u0010\u001e\u001a\u00020\u000b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020!0 2\b\b\u0002\u0010\b\u001a\u00020\tJ\b\u0010\"\u001a\u00020\tH\u0007J\u0006\u0010#\u001a\u00020\tJ\u0006\u0010$\u001a\u00020\u0005J\u0006\u0010%\u001a\u00020\tJ\u000e\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013J\u0006\u0010&\u001a\u00020\u0013J\u0006\u0010(\u001a\u00020\u0013R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/ui/coins/CoinsViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "KEY_IS_SHOW_NEW_USER_COIN", "", "getKEY_IS_SHOW_NEW_USER_COIN", "()Ljava/lang/String;", "needPauseRefresh", "", "checkHasGiftPurch", "", "callback", "Lkotlin/Function1;", "getPurchaseInfo", "openUserCoinsMode", "Lkotlin/Function0;", "collectRewardCoins", "coins", "", "isFirstAd", "", "showRewardedVideoSuccess", "addUserCoins", "uuid", "retryCount", "errorCallBack", "", "refreshCoinsInfo", "getNeedPauseRefresh", "updateCoins", "coinsInfo", "", "", "isCoinModelLegal", "isCoinMode", "getSolveModel", "canResolve", "getUserModeCoins", "coinMode", "getNewUserCoins", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoinsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoinsViewModel.kt\ncom/mathsolvenow/panda/ui/coins/CoinsViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,334:1\n1208#2,2:335\n1236#2,4:337\n*S KotlinDebug\n*F\n+ 1 CoinsViewModel.kt\ncom/mathsolvenow/panda/ui/coins/CoinsViewModel\n*L\n44#1:335,2\n44#1:337,4\n*E\n"})
public final class CoinsViewModel extends BaseViewModel {

    @NotNull
    private final String KEY_IS_SHOW_NEW_USER_COIN = "key_is_show_new_user_coin";
    private boolean needPauseRefresh;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$addUserCoins$3, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$addUserCoins$3", f = "CoinsViewModel.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
        final /* synthetic */ Map<String, Object> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Map<String, ? extends Object> map, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$params = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService entryApiService = ApiServiceKt.getEntryApiService();
                Map<String, Object> map = this.$params;
                this.label = 1;
                obj = entryApiService.addUserCoinNumber(map, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$checkHasGiftPurch$2, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "Lcom/mathsolvenow/panda/data/model/bean/UserPurch;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$checkHasGiftPurch$2", f = "CoinsViewModel.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<List<? extends UserPurch>>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$collectRewardCoins$2, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$collectRewardCoins$2", f = "CoinsViewModel.kt", i = {}, l = {127}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
        final /* synthetic */ Map<String, Object> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, ? extends Object> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$params = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$params, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> map = this.$params;
                this.label = 1;
                obj = apiService.collectCoins(map, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$getPurchaseInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$getPurchaseInfo$2", f = "CoinsViewModel.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.emptyMap());
                this.label = 1;
                obj = apiService.coinsInfo(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$openUserCoinsMode$2, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$openUserCoinsMode$2", f = "CoinsViewModel.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.emptyMap());
                this.label = 1;
                obj = apiService.openUserCoinsMode(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.coins.CoinsViewModel$refreshCoinsInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: CoinsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.coins.CoinsViewModel$refreshCoinsInfo$1", f = "CoinsViewModel.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Map<String, ? extends Object>>>, Object> {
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
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.emptyMap());
                this.label = 1;
                obj = apiService.coinsInfo(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit A(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        Log.d(LogExtKt.TAG, "userPurchList: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit B(Number number) {
        Intrinsics.checkNotNullParameter(number, "it");
        return Unit.INSTANCE;
    }

    public static final Unit C(CoinsViewModel coinsViewModel, Function1 function1, Ref.IntRef intRef, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        coinsViewModel.refreshCoinsInfo();
        function1.invoke(Integer.valueOf(intRef.element));
        return Unit.INSTANCE;
    }

    public static final Unit D(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        return Unit.INSTANCE;
    }

    public static final Unit E(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit F(Function1 function1, Map map) {
        Intrinsics.checkNotNullParameter(map, DataSchemeDataSource.SCHEME_DATA);
        Object obj = map.get("hasPurchase");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        LogUtils.INSTANCE.debugInfo("getPurchaseInfo: hasPurchase: " + zBooleanValue);
        CacheUtil.INSTANCE.setUserHasPurchase(zBooleanValue);
        function1.invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static final Unit G(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        Log.d(LogExtKt.TAG, "getUserCoinsInfo: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit H() {
        return Unit.INSTANCE;
    }

    public static final Unit I(Function0 function0, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        CacheUtil.INSTANCE.setUserHasOpenCoinsMode(true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit J(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        LogUtils.INSTANCE.debugInfo(LogExtKt.TAG, "openUserCoinsMode: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit K(CoinsViewModel coinsViewModel, Map map) {
        Intrinsics.checkNotNullParameter(map, DataSchemeDataSource.SCHEME_DATA);
        updateCoins$default(coinsViewModel, map, false, 2, null);
        return Unit.INSTANCE;
    }

    public static final Unit L(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        return Unit.INSTANCE;
    }

    public static final Unit M(Number number) {
        Intrinsics.checkNotNullParameter(number, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void addUserCoins$default(CoinsViewModel coinsViewModel, int i, String str, int i2, Function1 function1, Function1 function2, int i3, Object obj) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int i5 = (i3 & 4) != 0 ? 0 : i2;
        if ((i3 & 8) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.a
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.u((Number) obj2);
                }
            };
        }
        Function1 function3 = function1;
        if ((i3 & 16) != 0) {
            function2 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.k
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.v((Throwable) obj2);
                }
            };
        }
        coinsViewModel.addUserCoins(i4, str, i5, function3, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void checkHasGiftPurch$default(CoinsViewModel coinsViewModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.c
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.y(((Boolean) obj2).booleanValue());
                }
            };
        }
        coinsViewModel.checkHasGiftPurch(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void collectRewardCoins$default(CoinsViewModel coinsViewModel, int i, boolean z, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            z = CacheUtil.INSTANCE.isFirstUserEarnedReward();
        }
        if ((i2 & 4) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.j
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.B((Number) obj2);
                }
            };
        }
        coinsViewModel.collectRewardCoins(i, z, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void getPurchaseInfo$default(CoinsViewModel coinsViewModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.e
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.E(((Boolean) obj2).booleanValue());
                }
            };
        }
        coinsViewModel.getPurchaseInfo(function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void openUserCoinsMode$default(CoinsViewModel coinsViewModel, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.coins.d
                public final Object invoke() {
                    return CoinsViewModel.H();
                }
            };
        }
        coinsViewModel.openUserCoinsMode(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showRewardedVideoSuccess$default(CoinsViewModel coinsViewModel, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.ui.coins.l
                public final Object invoke(Object obj2) {
                    return CoinsViewModel.M((Number) obj2);
                }
            };
        }
        coinsViewModel.showRewardedVideoSuccess(function1);
    }

    public static final Unit u(Number number) {
        Intrinsics.checkNotNullParameter(number, "it");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void updateCoins$default(CoinsViewModel coinsViewModel, Map map, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        coinsViewModel.updateCoins(map, z);
    }

    public static final Unit v(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        return Unit.INSTANCE;
    }

    public static final Unit w(CoinsViewModel coinsViewModel, Function1 function1, int i, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        coinsViewModel.needPauseRefresh = false;
        coinsViewModel.refreshCoinsInfo();
        function1.invoke(Integer.valueOf(i));
        return Unit.INSTANCE;
    }

    public static final Unit x(CoinsViewModel coinsViewModel, int i, int i2, String str, Function1 function1, Function1 function2, AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "t");
        coinsViewModel.needPauseRefresh = false;
        coinsViewModel.addUserCoins(i2, str, i + 1, function1, function2);
        appException.printStackTrace();
        return Unit.INSTANCE;
    }

    public static final Unit y(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit z(Function1 function1, List list) {
        Intrinsics.checkNotNullParameter(list, "userPurchList");
        List list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (Object obj : list2) {
            linkedHashMap.put(((UserPurch) obj).getProductId(), obj);
        }
        if (linkedHashMap.keySet().contains("8000001")) {
            function1.invoke(Boolean.TRUE);
        } else {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public final void addUserCoins(final int coins, @NotNull final String uuid, final int retryCount, @NotNull final Function1<? super Number, Unit> callback, @NotNull final Function1<? super Throwable, Unit> errorCallBack) {
        String userId;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        if (retryCount > 3) {
            LogUtils.INSTANCE.debugInfo(LogExtKt.TAG, "addUserCoins: 重试超过了3次");
            errorCallBack.invoke(new Exception("重试超过了3次"));
            return;
        }
        String strFromValue = CoinsScene.INSTANCE.fromValue(coins);
        if (strFromValue == null) {
            strFromValue = CoinsScene.REWARDED.getScene();
        }
        Pair pair = TuplesKt.to("scene", strFromValue);
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        BaseViewModelExtKt.request$default(this, new AnonymousClass3(HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("deviceId", userId), TuplesKt.to("uuid", uuid)})), null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.o
            public final Object invoke(Object obj) {
                return CoinsViewModel.w(this.a, callback, coins, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.p
            public final Object invoke(Object obj) {
                return CoinsViewModel.x(this.a, retryCount, coins, uuid, callback, errorCallBack, (AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final boolean canResolve() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        return cacheUtil.getCoinsCount() >= cacheUtil.getDiamondRuleConsumCoins();
    }

    public final void checkHasGiftPurch(@NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.f
            public final Object invoke(Object obj) {
                return CoinsViewModel.z(callback, (List) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.g
            public final Object invoke(Object obj) {
                return CoinsViewModel.A((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @Deprecated(message = "已弃用,新版见 addUserCoins 方法")
    public final void collectRewardCoins(int coins, boolean isFirstAd, @NotNull final Function1<? super Number, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = coins;
        if (coins == 0) {
            intRef.element = isFirstAd ? 75 : 25;
        }
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(HeadInterceptorKt.addCommonParts(MapsKt.mapOf(new Pair[]{TuplesKt.to("coins", Integer.valueOf(intRef.element)), TuplesKt.to("isFirstAd", Boolean.valueOf(isFirstAd))})), null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.s
            public final Object invoke(Object obj) {
                return CoinsViewModel.C(this.a, callback, intRef, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.b
            public final Object invoke(Object obj) {
                return CoinsViewModel.D((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final String getKEY_IS_SHOW_NEW_USER_COIN() {
        return this.KEY_IS_SHOW_NEW_USER_COIN;
    }

    public final boolean getNeedPauseRefresh() {
        return this.needPauseRefresh;
    }

    public final int getNewUserCoins() {
        return 0;
    }

    public final void getPurchaseInfo(@NotNull final Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.q
            public final Object invoke(Object obj) {
                return CoinsViewModel.F(callback, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.r
            public final Object invoke(Object obj) {
                return CoinsViewModel.G((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final String getSolveModel() {
        return isCoinMode() ? SolveModel.COINS.getType() : SolveModel.AD.getType();
    }

    public final int getUserModeCoins(int coinMode) {
        return (coinMode == -1 || coinMode == 0) ? 0 : 20;
    }

    public final boolean isCoinMode() {
        return false;
    }

    @Deprecated(message = "已弃用,新版见 isCoinMode 方法")
    public final boolean isCoinModelLegal() {
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        return cacheUtil.isUserHasOpenCoinsMode() && !cacheUtil.isUserHasPurchase();
    }

    public final void openUserCoinsMode(@NotNull final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.m
            public final Object invoke(Object obj) {
                return CoinsViewModel.I(callback, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.n
            public final Object invoke(Object obj) {
                return CoinsViewModel.J((AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void refreshCoinsInfo() {
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(null), new Function1() { // from class: com.mathsolvenow.panda.ui.coins.h
            public final Object invoke(Object obj) {
                return CoinsViewModel.K(this.a, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.coins.i
            public final Object invoke(Object obj) {
                return CoinsViewModel.L((AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void showRewardedVideoSuccess(@NotNull Function1<? super Number, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    public final void updateCoins(@NotNull Map<String, ? extends Object> coinsInfo, boolean needPauseRefresh) {
        Intrinsics.checkNotNullParameter(coinsInfo, "coinsInfo");
        this.needPauseRefresh = needPauseRefresh;
        Object obj = coinsInfo.get("hasFirstAd");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Object obj2 = coinsInfo.get("hasPurchase");
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Object obj3 = coinsInfo.get("enabled");
        Boolean bool3 = obj3 instanceof Boolean ? (Boolean) obj3 : null;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
        Object obj4 = coinsInfo.get("coins");
        Number number = obj4 instanceof Number ? (Number) obj4 : null;
        if (number == null) {
            number = 0;
        }
        int iIntValue = number.intValue();
        int i = iIntValue >= 0 ? iIntValue : 0;
        MapsKt.mapOf(new Pair[]{TuplesKt.to("hasFirstAd", Boolean.valueOf(zBooleanValue)), TuplesKt.to("coins", Integer.valueOf(i)), TuplesKt.to("hasPurchase", Boolean.valueOf(zBooleanValue2)), TuplesKt.to("addCoins", Integer.valueOf(getUserModeCoins()))});
        if (zBooleanValue3) {
            CacheUtil.INSTANCE.setUserHasOpenCoinsMode(true);
        }
        if (zBooleanValue) {
            CacheUtil.INSTANCE.setUserEarnedReward();
        }
        CacheUtil cacheUtil = CacheUtil.INSTANCE;
        cacheUtil.setCoinsCount(i);
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("updateCoins: hasPurchase: " + zBooleanValue2);
        cacheUtil.setUserHasPurchase(zBooleanValue2);
        logUtils.debugInfo("updateCoins: coins: " + i);
        FirebaseLogger.INSTANCE.logEvent("Free_Coins", MapsKt.mapOf(TuplesKt.to("coin", Integer.valueOf(i))));
    }

    public final int getUserModeCoins() {
        return getUserModeCoins(0);
    }
}
