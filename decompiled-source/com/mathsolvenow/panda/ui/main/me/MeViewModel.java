package com.mathsolvenow.panda.ui.main.me;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MeViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/me/MeViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "checkStatus", "checkLoginStatus", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userInfo", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "Landroidx/lifecycle/MutableLiveData;", "", "loginState", "Landroidx/lifecycle/MutableLiveData;", "getLoginState", "()Landroidx/lifecycle/MutableLiveData;", "", "username", "getUsername", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeViewModel.kt\ncom/mathsolvenow/panda/ui/main/me/MeViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public final class MeViewModel extends BaseViewModel {

    @NotNull
    private final MutableLiveData<Boolean> loginState = new MutableLiveData<>();

    @NotNull
    private final MutableLiveData<String> username = new MutableLiveData<>();

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.main.me.MeViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: MeViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.main.me.MeViewModel$1", f = "MeViewModel.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MeViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
                final MeViewModel meViewModel = MeViewModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.main.me.MeViewModel.1.1
                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                        UserInfo userInfo;
                        boolean z = userEvent instanceof UserEvent.LoginSuccess;
                        if (z || (userEvent instanceof UserEvent.LoginSyncSuccess)) {
                            if (z) {
                                userInfo = ((UserEvent.LoginSuccess) userEvent).getUserInfo();
                            } else if (userEvent instanceof UserEvent.LoginSyncSuccess) {
                                userInfo = ((UserEvent.LoginSyncSuccess) userEvent).getUserInfo();
                            } else if (userEvent instanceof UserEvent.AnonymousLoginSuccess) {
                                userInfo = ((UserEvent.AnonymousLoginSuccess) userEvent).getUserInfo();
                            } else {
                                userInfo = userEvent instanceof UserEvent.AnonymousSyncLoginSuccess ? ((UserEvent.AnonymousSyncLoginSuccess) userEvent).getUserInfo() : null;
                            }
                            if (userInfo != null) {
                                meViewModel.b(userInfo);
                            }
                        } else if ((userEvent instanceof UserEvent.AnonymousLoginSuccess) || (userEvent instanceof UserEvent.AnonymousSyncLoginSuccess) || (userEvent instanceof UserEvent.LogoutSuccess)) {
                            meViewModel.getLoginState().postValue(Boxing.boxBoolean(false));
                            meViewModel.getUsername().postValue("");
                        } else {
                            if (!(userEvent instanceof UserEvent.LoginFailure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            meViewModel.getLoginState().postValue(Boxing.boxBoolean(false));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (userEventFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MeViewModel() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        checkLoginStatus();
    }

    public final void b(UserInfo userInfo) {
        this.loginState.postValue(Boolean.TRUE);
        MutableLiveData<String> mutableLiveData = this.username;
        String userName = userInfo.getUserName();
        if (userName == null) {
            userName = "";
        }
        mutableLiveData.postValue(userName);
    }

    public final void checkLoginStatus() {
        UserManager userManager = UserManager.INSTANCE;
        boolean zIsRealLoggedIn = userManager.isRealLoggedIn();
        this.loginState.postValue(Boolean.valueOf(zIsRealLoggedIn));
        if (!zIsRealLoggedIn) {
            this.username.postValue("");
            return;
        }
        UserInfo userInfoData = userManager.getUserInfoData();
        if (userInfoData != null) {
            b(userInfoData);
        }
    }

    public final void checkStatus() {
        checkLoginStatus();
    }

    @NotNull
    public final MutableLiveData<Boolean> getLoginState() {
        return this.loginState;
    }

    @NotNull
    public final MutableLiveData<String> getUsername() {
        return this.username;
    }
}
