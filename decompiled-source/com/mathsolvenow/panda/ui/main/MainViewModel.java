package com.mathsolvenow.panda.ui.main;

import android.app.Activity;
import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.SimpleActivityLifecycleCallbacks;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.model.bean.LiveDataEvent;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.ui.detail.SolveyDetailActivity;
import com.mathsolvenow.panda.ui.detail.SolveyStreamDetailActivityV2;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J?\u0010\u0011\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R#\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050)0\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0007R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/MainViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "Landroidx/lifecycle/LiveData;", "", "observeUnreadCount", "()Landroidx/lifecycle/LiveData;", "", "checkAndShowReview", "", "", CampaignEx.JSON_KEY_TITLE, "description", "starNumber", "Lkotlin/Function0;", "success", "feedback", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "onCleared", "", "isFromDetailActivity", "()Z", "position", "refreshPurchaseInfo", "(I)V", "i", "Landroid/app/Activity;", "activity", "h", "(Landroid/app/Activity;)Z", "fromDetailActivity", "Ljava/lang/String;", "Z", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activityLifecycleCallbacks", "Landroid/app/Application$ActivityLifecycleCallbacks;", "", "intervalTime", "J", "Landroidx/lifecycle/MutableLiveData;", "Lcom/mathsolvenow/panda/data/model/bean/LiveDataEvent;", "_reviewType", "Landroidx/lifecycle/MutableLiveData;", "reviewType", "Landroidx/lifecycle/LiveData;", "getReviewType", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "repository", "Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "getRepository", "()Lcom/mathsolvenow/panda/data/repository/local/SolveyRepository;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MainViewModel extends BaseViewModel {

    @NotNull
    private final MutableLiveData<LiveDataEvent<Integer>> _reviewType;

    @Nullable
    private Application.ActivityLifecycleCallbacks activityLifecycleCallbacks;

    @Nullable
    private String fromDetailActivity;
    private final long intervalTime = 2592000000L;
    private boolean isFromDetailActivity;

    @NotNull
    private final SolveyRepository repository;

    @NotNull
    private final LiveData<LiveDataEvent<Integer>> reviewType;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.MainViewModel$checkAndShowReview$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.MainViewModel$checkAndShowReview$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MainViewModel.this.isFromDetailActivity) {
                CacheUtil cacheUtil = CacheUtil.INSTANCE;
                if (!cacheUtil.isAlreadyCallGPReviewApi() && !cacheUtil.isAlreadyFeedback()) {
                    long lastShowGoodeReviewTime = cacheUtil.getLastShowGoodeReviewTime();
                    if (lastShowGoodeReviewTime == -1 || System.currentTimeMillis() - lastShowGoodeReviewTime > MainViewModel.this.intervalTime) {
                        if (!cacheUtil.isAlreadyShowReviewDialog(0) && cacheUtil.getGlobalUniqueQuestionCount() >= 3) {
                            MainViewModel.this._reviewType.postValue(new LiveDataEvent(Boxing.boxInt(0)));
                        } else if (!cacheUtil.isAlreadyShowReviewDialog(1) || !cacheUtil.isAlreadyShowReviewDialog(2)) {
                            long jCurrentTimeMillis = (System.currentTimeMillis() - Long.parseLong(cacheUtil.getFirstInstallTime())) / ((long) 86400000);
                            if (7 <= jCurrentTimeMillis && jCurrentTimeMillis < 30 && !cacheUtil.isAlreadyShowReviewDialog(1)) {
                                MainViewModel.this._reviewType.postValue(new LiveDataEvent(Boxing.boxInt(1)));
                            } else if (jCurrentTimeMillis >= 30 && !cacheUtil.isAlreadyShowReviewDialog(2)) {
                                MainViewModel.this._reviewType.postValue(new LiveDataEvent(Boxing.boxInt(2)));
                            }
                        }
                    }
                }
            }
            MainViewModel.this.fromDetailActivity = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.MainViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.MainViewModel$feedback$2", f = "MainViewModel.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Map<String, Object> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Map<String, Object> map, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$map = map;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$map, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ApiService apiService = ApiServiceKt.getApiService();
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(this.$map);
                this.label = 1;
                obj = apiService.feedback(mapAddCommonParts, this);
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

        public final Object invoke(Continuation<? super BaseResponse<Object>> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.MainViewModel$refreshPurchaseInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.MainViewModel$refreshPurchaseInfo$1", f = "MainViewModel.kt", i = {}, l = {191}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
                this.label = 1;
                if (remotePurchaseInfoManager.refreshPurchaseInfo("me_refresh", this) == coroutine_suspended) {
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

    public MainViewModel() {
        MutableLiveData<LiveDataEvent<Integer>> mutableLiveData = new MutableLiveData<>();
        this._reviewType = mutableLiveData;
        this.reviewType = mutableLiveData;
        this.repository = new SolveyRepository(AppDatabase.INSTANCE.getDatabase().solvedProblemDao());
        i();
    }

    public static final Unit e() {
        return Unit.INSTANCE;
    }

    public static final Unit f(Function0 function0, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void feedback$default(MainViewModel mainViewModel, List list, String str, Integer num, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.main.g0
                public final Object invoke() {
                    return MainViewModel.e();
                }
            };
        }
        mainViewModel.feedback(list, str, num, function0);
    }

    public static final Unit g(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        ToastUtils.showShort(appException.getMessage(), new Object[0]);
        return Unit.INSTANCE;
    }

    public final void checkAndShowReview() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void feedback(@NotNull List<String> title, @NotNull String description, @Nullable Integer starNumber, @NotNull final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(success, "success");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!title.isEmpty()) {
            linkedHashMap.put(CampaignEx.JSON_KEY_TITLE, CollectionsKt.joinToString$default(title, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (description.length() > 0) {
            linkedHashMap.put("description", description);
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        if (starNumber != null) {
            linkedHashMap.put("star", starNumber);
        }
        linkedHashMap.put("scene", "solve");
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(linkedHashMap, null), new Function1() { // from class: com.mathsolvenow.panda.ui.main.e0
            public final Object invoke(Object obj) {
                return MainViewModel.f(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.f0
            public final Object invoke(Object obj) {
                return MainViewModel.g((AppException) obj);
            }
        }, false, null, 24, null);
    }

    @NotNull
    public final SolveyRepository getRepository() {
        return this.repository;
    }

    @NotNull
    public final LiveData<LiveDataEvent<Integer>> getReviewType() {
        return this.reviewType;
    }

    public final boolean h(Activity activity) {
        return (activity instanceof SolveyDetailActivity) || (activity instanceof SolveyStreamDetailActivityV2);
    }

    public final void i() {
        this.activityLifecycleCallbacks = new SimpleActivityLifecycleCallbacks() { // from class: com.mathsolvenow.panda.ui.main.MainViewModel$registerActivityStackCallbacks$1
            @Override // com.mathsolvenow.panda.app.util.SimpleActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                super.onActivityPaused(activity);
                MainViewModel mainViewModel = this.a;
                mainViewModel.isFromDetailActivity = mainViewModel.h(activity);
            }

            @Override // com.mathsolvenow.panda.app.util.SimpleActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.h(activity)) {
                    this.a.fromDetailActivity = MainViewModelKt.DETAIL_ACTIVITY;
                }
            }
        };
        KtxKt.getAppContext().registerActivityLifecycleCallbacks(this.activityLifecycleCallbacks);
    }

    /* JADX INFO: renamed from: isFromDetailActivity, reason: from getter */
    public final boolean getIsFromDetailActivity() {
        return this.isFromDetailActivity;
    }

    @NotNull
    public final LiveData<Integer> observeUnreadCount() {
        return this.repository.observeUnreadCount();
    }

    public void onCleared() {
        super.onCleared();
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.activityLifecycleCallbacks;
        if (activityLifecycleCallbacks != null) {
            KtxKt.getAppContext().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public final void refreshPurchaseInfo(int position) {
        LogUtils.INSTANCE.debugInfo("Main", "首页点击，position:" + position);
        if (position == 0) {
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }
}
