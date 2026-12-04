package com.mathsolvenow.panda.viewmodel;

import android.text.TextUtils;
import android.util.Log;
import cn.jpush.android.api.JPushInterface;
import com.adjust.sdk.Adjust;
import com.blankj.utilcode.util.DeviceUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mathsolvenow.libbase.ext.util.LogExtKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.task.JPushTask;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlutterMethodViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072$\u0010\b\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u000b0\n\u0012\u0004\u0012\u00020\u00050\tJ4\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\u00050\tJ6\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\u00050\tJ*\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\n\u0012\u0004\u0012\u00020\u00050\tJ,\u0010\u0014\u001a\u00020\u00052$\u0010\u0015\u001a \u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u0016¨\u0006\u0019"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/FlutterMethodViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "diamondBalance", "", "deviceId", "", "callBack", "Lkotlin/Function1;", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "", "", "postUserInfo", "userInfo", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "registrationId", "uploadPushToken", "jpushToken", "fcmToken", "diamondRule", "completion", "Lkotlin/Function4;", "", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlutterMethodViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$diamondBalance$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$diamondBalance$1", f = "FlutterMethodViewModel.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ApiResponse<Map<String, ? extends Object>>>, Object> {
        final /* synthetic */ String $deviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$deviceId = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$deviceId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                String str = this.$deviceId;
                this.label = 1;
                obj = apiService.diamondBalance(str, this);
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

        public final Object invoke(Continuation<? super ApiResponse<Map<String, Object>>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$diamondRule$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$diamondRule$1", f = "FlutterMethodViewModel.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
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
                this.label = 1;
                obj = apiService.diamondRule(this);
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$postUserInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$postUserInfo$1", f = "FlutterMethodViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super ApiResponse<Object>>, Object> {
        final /* synthetic */ Map<String, ? extends Object> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Map<String, ? extends Object> map, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$map = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$map, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(this.$map);
                this.label = 1;
                obj = apiService.postUserInfo(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super ApiResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$uploadPushToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$uploadPushToken$2", f = "FlutterMethodViewModel.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ApiResponse<Object>>, Object> {
        final /* synthetic */ Map<String, Object> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, Object> map, Continuation<? super AnonymousClass2> continuation) {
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
                obj = apiService.savePushToken(map, this);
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

        public final Object invoke(Continuation<? super ApiResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$userInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: FlutterMethodViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbaseimpl/network/response/ApiResponse;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel$userInfo$2", f = "FlutterMethodViewModel.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super ApiResponse<UserInfo>>, Object> {
        final /* synthetic */ String $deviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$deviceId = str;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$deviceId, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                String str = this.$deviceId;
                this.label = 1;
                obj = apiService.userInfo(str, this);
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

        public final Object invoke(Continuation<? super ApiResponse<UserInfo>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit m(Function1 function1, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        Log.d(LogExtKt.TAG, "diamondBalance result: " + apiResponse);
        function1.invoke(apiResponse);
        return Unit.INSTANCE;
    }

    public static final Unit n(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        Log.d(LogExtKt.TAG, "diamondBalance: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit o(Function4 function4, int i, int i2, int i3, AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        function4.invoke(Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        Log.d(LogExtKt.TAG, "userInfo: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit p(int i, int i2, int i3, Function4 function4, Map map) {
        Intrinsics.checkNotNullParameter(map, "consumChannels");
        Log.d(LogExtKt.TAG, "diamondRule result: " + map);
        Object obj = map.get("consumScan");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : i;
        Object obj2 = map.get("consumTutor");
        Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : i2;
        Object obj3 = map.get("consumCoins");
        Integer num3 = obj3 instanceof Integer ? (Integer) obj3 : null;
        int iIntValue3 = num3 != null ? num3.intValue() : i3;
        if (iIntValue < 0 || iIntValue2 < 0) {
            function4.invoke(Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
        } else {
            function4.invoke(Boolean.TRUE, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void postUserInfo$default(FlutterMethodViewModel flutterMethodViewModel, UserInfo userInfo, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        flutterMethodViewModel.postUserInfo(userInfo, str, function1);
    }

    public static final Unit q(Function1 function1, Ref.ObjectRef objectRef, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        Log.d("user模块", "userInfo result: " + apiResponse);
        function1.invoke(apiResponse);
        Preferences.INSTANCE.getGlobal().putString(FirebaseEvent.JPUSH_TOKEN, (String) objectRef.element);
        JPushTask.INSTANCE.uploadPushToken();
        return Unit.INSTANCE;
    }

    public static final Unit r(Function1 function1, AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        function1.invoke(new ApiResponse(0, "", ""));
        appException.printStackTrace();
        Log.d("user模块", "userInfo: " + appException);
        return Unit.INSTANCE;
    }

    public static final Unit s(ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        return Unit.INSTANCE;
    }

    public static final Unit t(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "error");
        LogUtils.INSTANCE.debugInfo("推送", "双通道推送 token 上报失败:" + appException.getMessage());
        return Unit.INSTANCE;
    }

    public static final Unit u(ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void uploadPushToken$default(FlutterMethodViewModel flutterMethodViewModel, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.viewmodel.h0
                public final Object invoke(Object obj2) {
                    return FlutterMethodViewModel.s((ApiResponse) obj2);
                }
            };
        }
        flutterMethodViewModel.uploadPushToken(str, str2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void userInfo$default(FlutterMethodViewModel flutterMethodViewModel, String str, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.viewmodel.e0
                public final Object invoke(Object obj2) {
                    return FlutterMethodViewModel.u((ApiResponse) obj2);
                }
            };
        }
        flutterMethodViewModel.userInfo(str, function1);
    }

    public static final Unit v(Function1 function1, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        Log.d(LogExtKt.TAG, "userInfo result: " + apiResponse);
        if (apiResponse.getStatusCode() == 200) {
            CacheUtil.INSTANCE.setBalance(((UserInfo) apiResponse.getData()).getBalance());
        }
        function1.invoke(apiResponse);
        return Unit.INSTANCE;
    }

    public static final Unit w(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        Log.d(LogExtKt.TAG, "userInfo: " + appException);
        return Unit.INSTANCE;
    }

    public final void diamondBalance(@NotNull String deviceId, @NotNull final Function1<? super ApiResponse<Map<String, Object>>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BaseViewModelExtKt.requestNoCheck$default(this, new AnonymousClass1(deviceId, null), new Function1() { // from class: com.mathsolvenow.panda.viewmodel.c0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.m(callBack, (ApiResponse) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.d0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.n((AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void diamondRule(@NotNull final Function4<? super Boolean, ? super Integer, ? super Integer, ? super Integer, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        final int i = 10;
        final int i2 = 3;
        BaseViewModelExtKt.request$default(this, new AnonymousClass1(null), new Function1() { // from class: com.mathsolvenow.panda.viewmodel.a0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.p(i, i2, i, completion, (Map) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.b0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.o(completion, i, i2, i, (AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void postUserInfo(@NotNull UserInfo userInfo, @Nullable String registrationId, @NotNull final Function1<? super ApiResponse<Object>, Unit> callBack) {
        String id;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Log.d("user模块", "params: " + userInfo);
        String str = "0";
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(App.INSTANCE.getInstance());
            if (advertisingIdInfo != null && (id = advertisingIdInfo.getId()) != null) {
                str = id;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str2 = registrationId == null ? "" : registrationId;
        objectRef.element = str2;
        if (TextUtils.isEmpty(str2)) {
            String registrationID = JPushInterface.getRegistrationID(App.INSTANCE.getInstance());
            if (registrationID == null) {
                registrationID = "";
            }
            objectRef.element = registrationID;
        }
        Pair pair = TuplesKt.to("userName", userInfo.getUserName());
        Pair pair2 = TuplesKt.to("pushToken", objectRef.element);
        Preferences preferences = Preferences.INSTANCE;
        String string = preferences.getGlobal().getString(JPushTask.FCM_TOKEN_KEY, "");
        if (string == null) {
            string = "";
        }
        Pair pair3 = TuplesKt.to("fcmToken", string);
        Pair pair4 = TuplesKt.to("email", userInfo.getEmail());
        Pair pair5 = TuplesKt.to("loginType", userInfo.getLoginType());
        Pair pair6 = TuplesKt.to("isSigned", String.valueOf(userInfo.isSignedIn()));
        Pair pair7 = TuplesKt.to("deviceId", userInfo.getUserID());
        Pair pair8 = TuplesKt.to("country", userInfo.getCountryCode());
        Pair pair9 = TuplesKt.to("adid", Adjust.getAdid());
        Pair pair10 = TuplesKt.to(MetaAppDataContract.KEY_GPS_ADID, str);
        Pair pair11 = TuplesKt.to("role", String.valueOf(userInfo.getRole()));
        Pair pair12 = TuplesKt.to("isAnonymous", Integer.valueOf(userInfo.isAnonymous() ? 1 : 0));
        Pair pair13 = TuplesKt.to("identity", userInfo.getIdentity());
        Pair pair14 = TuplesKt.to("grade", userInfo.getGrade());
        Pair pair15 = TuplesKt.to("experimental", ABTest.INSTANCE.getABTestParams());
        String string2 = preferences.getGlobal().getString(FirebaseLogger.KEY_FIREBASE_PSEUDO_ID, "");
        if (string2 == null) {
            string2 = "";
        }
        Pair pair16 = TuplesKt.to("userPseudoId", string2);
        Pair pair17 = TuplesKt.to("hardwareId", DeviceUtils.getAndroidID());
        String string3 = ((MMKVGlobalPreferences) preferences.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).getString(QSViewModel.KEY_SAVE_QON_VERSION_ID, "");
        Map mutableMap = MapsKt.toMutableMap(MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, TuplesKt.to("qonversionId", string3 != null ? string3 : "")}));
        String anonymousUserId = UserManager.INSTANCE.getAnonymousUserId();
        if (!userInfo.isAnonymous() && !TextUtils.isEmpty(anonymousUserId)) {
            LogUtils.INSTANCE.debugInfo("user模块", "之前是匿名登录，将匿名登录id 传给后台，AnonymousUserId:" + anonymousUserId + ",curId:" + userInfo.getUserID());
            mutableMap.put("fromDeviceId", anonymousUserId);
        }
        BaseViewModelExtKt.requestNoCheck$default(this, new AnonymousClass1(mutableMap, null), new Function1() { // from class: com.mathsolvenow.panda.viewmodel.x
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.q(callBack, objectRef, (ApiResponse) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.z
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.r(callBack, (AppException) obj);
            }
        }, false, null, 24, null);
        Map<String, ? extends Object> mapMapOf = MapsKt.mapOf(new Pair[]{TuplesKt.to("userId", userInfo.getUserID()), TuplesKt.to("aId", DeviceUtils.getAndroidID()), TuplesKt.to("uId", DeviceUtils.getUniqueDeviceId())});
        FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.USER_TOKEN, mapMapOf);
        LogUtils.INSTANCE.debugInfo("当前用户id : " + mapMapOf);
    }

    public final void uploadPushToken(@Nullable String jpushToken, @Nullable String fcmToken, @NotNull Function1<? super ApiResponse<Object>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        if (userInfoData == null) {
            return;
        }
        Pair pair = TuplesKt.to("deviceId", userInfoData.getUserID());
        if (jpushToken == null) {
            jpushToken = "";
        }
        Pair pair2 = TuplesKt.to("pushToken", jpushToken);
        if (fcmToken == null) {
            fcmToken = "";
        }
        BaseViewModelExtKt.requestNoCheck$default(this, new AnonymousClass2(MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("fcmToken", fcmToken)}), null), callBack, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.y
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.t((AppException) obj);
            }
        }, false, null, 24, null);
    }

    public final void userInfo(@NotNull String deviceId, @NotNull final Function1<? super ApiResponse<UserInfo>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        BaseViewModelExtKt.requestNoCheck$default(this, new AnonymousClass2(deviceId, null), new Function1() { // from class: com.mathsolvenow.panda.viewmodel.f0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.v(callBack, (ApiResponse) obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.g0
            public final Object invoke(Object obj) {
                return FlutterMethodViewModel.w((AppException) obj);
            }
        }, false, null, 24, null);
    }
}
