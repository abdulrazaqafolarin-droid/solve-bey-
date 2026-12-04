package com.mathsolvenow.panda.ui.main.scan;

import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.libbase.network.AppException;
import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.libbaseimpl.ext.BaseViewModelExtKt;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.model.bean.ClaimableBean;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ScanViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007J,\u0010\t\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/scan/ScanViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "checkIsClaimable", "", "callback", "Lkotlin/Function1;", "Lcom/mathsolvenow/panda/data/model/bean/ClaimableBean;", "feedback", CampaignEx.JSON_KEY_TITLE, "", "", "description", "success", "Lkotlin/Function0;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScanViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.scan.ScanViewModel$feedback$2, reason: invalid class name */
    /* JADX INFO: compiled from: ScanViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanViewModel$feedback$2", f = "ScanViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<Object>>, Object> {
        final /* synthetic */ Ref.ObjectRef<Map<String, String>> $map;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref.ObjectRef<Map<String, String>> objectRef, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$map = objectRef;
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
                Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts((Map) this.$map.element);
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

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void feedback$default(ScanViewModel scanViewModel, List list, String str, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.mathsolvenow.panda.ui.main.scan.y
                public final Object invoke() {
                    return ScanViewModel.i();
                }
            };
        }
        scanViewModel.feedback(list, str, function0);
    }

    public static final Unit g(Function1 function1, ClaimableBean claimableBean) {
        Intrinsics.checkNotNullParameter(claimableBean, "claimable");
        boolean zIsClaimable = claimableBean.isClaimable();
        claimableBean.getGems();
        if (zIsClaimable) {
            function1.invoke(claimableBean);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function0 function0, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(AppException appException) {
        Intrinsics.checkNotNullParameter(appException, "it");
        ToastUtils.showShort(appException.getMessage(), new Object[0]);
        return Unit.INSTANCE;
    }

    public final void checkIsClaimable(@NotNull final Function1<? super ClaimableBean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo != null) {
            BaseViewModelExtKt.request$default(this, new ScanViewModel$checkIsClaimable$1$1(userInfo, null), new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.b0
                public final Object invoke(Object obj) {
                    return ScanViewModel.g(callback, (ClaimableBean) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.c0
                public final Object invoke(Object obj) {
                    return ScanViewModel.h((AppException) obj);
                }
            }, false, null, 24, null);
        }
    }

    public final void feedback(@NotNull List<String> title, @NotNull String description, @NotNull final Function0<Unit> success) {
        Intrinsics.checkNotNullParameter(title, CampaignEx.JSON_KEY_TITLE);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(success, "success");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new LinkedHashMap();
        if (!title.isEmpty()) {
            ((Map) objectRef.element).put(CampaignEx.JSON_KEY_TITLE, CollectionsKt.joinToString$default(title, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        }
        if (description.length() > 0) {
            ((Map) objectRef.element).put("description", description);
        }
        if (((Map) objectRef.element).isEmpty()) {
            return;
        }
        BaseViewModelExtKt.request$default(this, new AnonymousClass2(objectRef, null), new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.z
            public final Object invoke(Object obj) {
                return ScanViewModel.j(success, obj);
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.ui.main.scan.a0
            public final Object invoke(Object obj) {
                return ScanViewModel.k((AppException) obj);
            }
        }, false, null, 24, null);
    }
}
