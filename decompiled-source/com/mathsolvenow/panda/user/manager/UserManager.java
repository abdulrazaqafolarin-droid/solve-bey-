package com.mathsolvenow.panda.user.manager;

import android.text.TextUtils;
import android.util.Base64;
import com.blankj.utilcode.util.EncryptUtils;
import com.blankj.utilcode.util.GsonUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.SNAnalytics;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.ui.main.MainActivity;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.user.provider.UserInfoDelegate;
import com.mathsolvenow.panda.viewmodel.FlutterMethodViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tencent.mmkv.MMKV;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0007J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010%\u001a\u00020\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\"H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020#¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020#¢\u0006\u0004\b)\u0010(J\r\u0010*\u001a\u00020#¢\u0006\u0004\b*\u0010(J\u000f\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b0\u0010\u0010J\u0015\u00101\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b1\u0010\u0010J\u0015\u00102\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b2\u0010\u0010J\u0015\u00103\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b3\u0010\u0010J\u0015\u00105\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0015J\r\u00106\u001a\u00020\u000e¢\u0006\u0004\b6\u0010\u0003J\u0013\u00108\u001a\b\u0012\u0004\u0012\u00020\u000407¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\u0015J\u000f\u0010;\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b;\u0010\tJ9\u0010=\u001a\u00020\u000e2\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010 2\u0014\b\u0002\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\b=\u0010&J\r\u0010>\u001a\u00020\u0004¢\u0006\u0004\b>\u0010\tJ\u0015\u0010?\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b?\u0010\u0010J+\u0010B\u001a\u00020\u000e2\b\b\u0002\u0010@\u001a\u00020\u00042\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\bB\u0010CJ5\u0010D\u001a\u00020\u000e2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010 2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000e0\"¢\u0006\u0004\bD\u0010&R\u0014\u0010E\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00188\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u0010HR\u001c\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001b\u0010Y\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010-R\u0014\u0010[\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010ZR\u0016\u0010]\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\\R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010`R\u001d\u0010f\u001a\b\u0012\u0004\u0012\u00020_0b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010c\u001a\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lcom/mathsolvenow/panda/user/manager/UserManager;", "", "<init>", "()V", "", "userId", "j", "(Ljava/lang/String;)Ljava/lang/String;", "g", "()Ljava/lang/String;", "Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "i", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "userResponse", "", "o", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;)V", "n", CampaignEx.JSON_KEY_AD_Q, "m", CampaignEx.JSON_KEY_AD_R, "(Ljava/lang/String;)V", "e", "h", "", "length", "f", "(I)Ljava/lang/String;", "userInfo", "type", "s", "(Lcom/mathsolvenow/panda/data/model/bean/UserInfo;I)V", "", "dict", "Lkotlin/Function1;", "", "completion", "t", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "isLoggedIn", "()Z", "isRealLoggedIn", "isAnonymous", "Lcom/mathsolvenow/panda/user/provider/IUserInfoProvider;", "getUserInfo", "()Lcom/mathsolvenow/panda/user/provider/IUserInfoProvider;", "getUserInfoData", "()Lcom/mathsolvenow/panda/data/model/bean/UserInfo;", "handleThreeSignInEvent", "handleSignInSyncEvent", "handleAnonymousSignInEvent", "handleAnonymousSignInSyncEvent", "error", "handleSignInFailure", "handleSignOut", "", "getAllStoredUserIds", "()Ljava/util/List;", "removeUserData", "getAnonymousUserId", "arguments", "handleSignInEvent", "generateGoogleLikeAnonymousId", "saveUserInfo", "defaultCountry", "callback", "getUserCountryCode", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "postUserInfo", "KEY_USER_LOGIN", "Ljava/lang/String;", "SYNCHRONOUS_SUCCESS", "I", "FLUTTER_LOGIN_SUCCESS", "Lkotlinx/coroutines/flow/MutableStateFlow;", "a", "Lkotlinx/coroutines/flow/MutableStateFlow;", "currentUser", "Lcom/tencent/mmkv/MMKV;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/tencent/mmkv/MMKV;", "mmkv", "Lkotlinx/coroutines/CoroutineScope;", "c", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_K, "userInfoProvider", "Ljava/lang/Object;", "initializationLock", "Z", "isInitialized", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/mathsolvenow/panda/user/manager/UserEvent;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_userEventFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "getUserEventFlow", "()Lkotlinx/coroutines/flow/SharedFlow;", "userEventFlow", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserManager.kt\ncom/mathsolvenow/panda/user/manager/UserManager\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,553:1\n3829#2:554\n4344#2,2:555\n1563#3:557\n1634#3,3:558\n1563#3:561\n1634#3,3:562\n*S KotlinDebug\n*F\n+ 1 UserManager.kt\ncom/mathsolvenow/panda/user/manager/UserManager\n*L\n270#1:554\n270#1:555,2\n271#1:557\n271#1:558,3\n389#1:561\n389#1:562,3\n*E\n"})
public final class UserManager {
    public static final int FLUTTER_LOGIN_SUCCESS = 1;

    @NotNull
    public static final UserManager INSTANCE;

    @NotNull
    public static final String KEY_USER_LOGIN = "key_user_login";
    public static final int SYNCHRONOUS_SUCCESS = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<UserInfo> currentUser;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MMKV mmkv;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy userInfoProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Object initializationLock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static boolean isInitialized;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final MutableSharedFlow<UserEvent> _userEventFlow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final SharedFlow<UserEvent> userEventFlow;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleAnonymousSignInEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleAnonymousSignInEvent$1", f = "UserManager.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserInfo $userInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userInfo = userInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$userInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.AnonymousLoginSuccess anonymousLoginSuccess = new UserEvent.AnonymousLoginSuccess(this.$userInfo);
                this.label = 1;
                if (mutableSharedFlow.emit(anonymousLoginSuccess, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleAnonymousSignInSyncEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleAnonymousSignInSyncEvent$1", f = "UserManager.kt", i = {}, l = {202}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserInfo $userInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userInfo = userInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$userInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.AnonymousSyncLoginSuccess anonymousSyncLoginSuccess = new UserEvent.AnonymousSyncLoginSuccess(this.$userInfo);
                this.label = 1;
                if (mutableSharedFlow.emit(anonymousSyncLoginSuccess, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleSignInFailure$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleSignInFailure$1", f = "UserManager.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $error;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$error = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$error, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.LoginFailure loginFailure = new UserEvent.LoginFailure(this.$error);
                this.label = 1;
                if (mutableSharedFlow.emit(loginFailure, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleSignInSyncEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleSignInSyncEvent$1", f = "UserManager.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserInfo $userInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userInfo = userInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$userInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.LoginSyncSuccess loginSyncSuccess = new UserEvent.LoginSyncSuccess(this.$userInfo);
                this.label = 1;
                if (mutableSharedFlow.emit(loginSyncSuccess, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleSignOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleSignOut$1", f = "UserManager.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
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
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.LogoutSuccess logoutSuccess = UserEvent.LogoutSuccess.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(logoutSuccess, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.mathsolvenow.panda.user.manager.UserManager$handleThreeSignInEvent$1, reason: invalid class name */
    /* JADX INFO: compiled from: UserManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.user.manager.UserManager$handleThreeSignInEvent$1", f = "UserManager.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ UserInfo $userInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserInfo userInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$userInfo = userInfo;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$userInfo, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = UserManager._userEventFlow;
                UserEvent.LoginSuccess loginSuccess = new UserEvent.LoginSuccess(this.$userInfo);
                this.label = 1;
                if (mutableSharedFlow.emit(loginSuccess, this) == coroutine_suspended) {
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

    static {
        UserManager userManager = new UserManager();
        INSTANCE = userManager;
        currentUser = StateFlowKt.MutableStateFlow((Object) null);
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("userInfo");
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        mmkv = mmkvMmkvWithID;
        coroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        userInfoProvider = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.user.manager.b
            public final Object invoke() {
                return UserManager.v();
            }
        });
        Object obj = new Object();
        initializationLock = obj;
        synchronized (obj) {
            try {
                if (!isInitialized) {
                    userManager.m();
                    isInitialized = true;
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        MutableSharedFlow<UserEvent> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 64, (BufferOverflow) null, 5, (Object) null);
        _userEventFlow = mutableSharedFlowMutableSharedFlow$default;
        userEventFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public static /* synthetic */ void getUserCountryCode$default(UserManager userManager, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        userManager.getUserCountryCode(str, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleSignInEvent$default(UserManager userManager, Map map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.user.manager.a
                public final Object invoke(Object obj2) {
                    return UserManager.l(((Boolean) obj2).booleanValue());
                }
            };
        }
        userManager.handleSignInEvent(map, function1);
    }

    public static final Unit l(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit p(UserInfo userInfo, Function1 function1, ApiResponse apiResponse) {
        Intrinsics.checkNotNullParameter(apiResponse, "it");
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo("postUserInfo result : " + apiResponse);
        if (apiResponse.isSucces()) {
            UserInfo userInfo2 = (UserInfo) currentUser.getValue();
            if (userInfo.isAnonymous() && userInfo2 != null && !userInfo2.isAnonymous() && !Intrinsics.areEqual(userInfo2.getUserID(), userInfo.getUserID())) {
                logUtils.debugInfo("user模块", "skip stale anonymous sync result, anonymousId:" + userInfo.getUserID() + ", currentId:" + userInfo2.getUserID());
                function1.invoke(Boolean.TRUE);
                return Unit.INSTANCE;
            }
            INSTANCE.s(userInfo, 0);
            function1.invoke(Boolean.TRUE);
            SNAnalytics.INSTANCE.logEvent("User_Register_Success", "wekmbs");
            FlutterMethodViewModel.userInfo$default(AppKt.getFlutterMethodViewModel(), userInfo.getUserID(), null, 2, null);
        } else {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static final Unit u(Map map, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "countryCode");
        Map<String, ? extends Object> mutableMap = MapsKt.toMutableMap(map);
        mutableMap.put("countryCode", str);
        INSTANCE.postUserInfo(mutableMap, function1);
        return Unit.INSTANCE;
    }

    public static final UserInfoDelegate v() {
        return new UserInfoDelegate(currentUser);
    }

    public final void e() {
        mmkv.removeValueForKey("anonymousUserId");
    }

    public final String f(int length) {
        IntRange intRange = new IntRange(1, length);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            it.nextInt();
            arrayList.add(Character.valueOf(StringsKt.random("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789", Random.Default)));
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String g() {
        return mmkv.decodeString("currentUserId");
    }

    @NotNull
    public final String generateGoogleLikeAnonymousId() {
        UUID uuidRandomUUID = UUID.randomUUID();
        if (!FirebaseRemoteConfig.getInstance().getBoolean("isCloseUUID2UID")) {
            String string = uuidRandomUUID.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[16]);
        byteBufferWrap.putLong(uuidRandomUUID.getMostSignificantBits());
        byteBufferWrap.putLong(uuidRandomUUID.getLeastSignificantBits());
        String strEncodeToString = Base64.encodeToString(byteBufferWrap.array(), 11);
        Intrinsics.checkNotNull(strEncodeToString);
        String strReplace = new Regex("[^A-Za-z0-9]").replace(strEncodeToString, "");
        if (strReplace.length() >= 28) {
            return StringsKt.take(strReplace, 28);
        }
        return strReplace + f(28 - strReplace.length());
    }

    @NotNull
    public final List<String> getAllStoredUserIds() {
        String[] strArrAllKeys = mmkv.allKeys();
        if (strArrAllKeys == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList<String> arrayList = new ArrayList();
        for (String str : strArrAllKeys) {
            Intrinsics.checkNotNull(str);
            if (StringsKt.startsWith$default(str, "user_info_", false, 2, (Object) null)) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (String str2 : arrayList) {
            Intrinsics.checkNotNull(str2);
            arrayList2.add(StringsKt.removePrefix(str2, "user_info_"));
        }
        return arrayList2;
    }

    @Nullable
    public final String getAnonymousUserId() {
        return mmkv.decodeString("anonymousUserId");
    }

    public final void getUserCountryCode(@NotNull final String defaultCountry, @NotNull final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(defaultCountry, "defaultCountry");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(defaultCountry)) {
            defaultCountry = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext());
        }
        try {
            FirebasePerfOkHttpClient.enqueue(new OkHttpClient().newCall(new Request.Builder().url("https://pro.ip-api.com/json/?key=iuxZzDSLolK6quo").build()), new Callback() { // from class: com.mathsolvenow.panda.user.manager.UserManager.getUserCountryCode.1
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    LogUtils.INSTANCE.debugInfo("user模块", "获取远端国家代码网络请求失败:" + e.getMessage());
                    callback.invoke(defaultCountry);
                }

                public void onResponse(Call call, Response response) {
                    String strOptString;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    String str = defaultCountry;
                    Function1<String, Unit> function1 = callback;
                    try {
                        try {
                            if (response.isSuccessful()) {
                                ResponseBody responseBodyBody = response.body();
                                String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                                if (strString != null) {
                                    strOptString = new JSONObject(strString).optString("countryCode", "");
                                    FirebaseLogger.INSTANCE.logEvent("user_country", MapsKt.mapOf(new Pair[]{TuplesKt.to("local", DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext())), TuplesKt.to("remote", strOptString)}));
                                    if (strOptString == null) {
                                    }
                                }
                                LogUtils.INSTANCE.debugInfo("user模块", "根据ip获取远端国家代码，country:" + strOptString);
                                function1.invoke(strOptString);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(response, (Throwable) null);
                            }
                            strOptString = str;
                            LogUtils.INSTANCE.debugInfo("user模块", "根据ip获取远端国家代码，country:" + strOptString);
                            function1.invoke(strOptString);
                        } catch (Exception e) {
                            e.printStackTrace();
                            LogUtils.INSTANCE.debugInfo("user模块", "获取远端国家代码异常:" + e);
                            function1.invoke(str);
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(response, (Throwable) null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(response, th);
                            throw th2;
                        }
                    }
                }
            });
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("user模块", "获取远端国家代码异常:" + e.getMessage());
            callback.invoke(defaultCountry);
        }
    }

    @NotNull
    public final SharedFlow<UserEvent> getUserEventFlow() {
        return userEventFlow;
    }

    @Nullable
    public final IUserInfoProvider getUserInfo() {
        if (isLoggedIn()) {
            return k();
        }
        return null;
    }

    @Nullable
    public final UserInfo getUserInfoData() {
        if (isLoggedIn()) {
            return (UserInfo) currentUser.getValue();
        }
        return null;
    }

    public final String h(String userId) {
        String strEncryptMD5ToString = EncryptUtils.encryptMD5ToString(userId);
        Intrinsics.checkNotNullExpressionValue(strEncryptMD5ToString, "encryptMD5ToString(...)");
        return strEncryptMD5ToString;
    }

    public final void handleAnonymousSignInEvent(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        LogUtils.INSTANCE.debugInfo("user模块", "handleAnonymousEvent 匿名登录成功，未同步服务器，userid:" + userInfo.getUserID());
        saveUserInfo(userInfo);
        r(userInfo.getUserID());
        o(userInfo);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(userInfo, null), 3, (Object) null);
    }

    public final void handleAnonymousSignInSyncEvent(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        LogUtils.INSTANCE.debugInfo("user模块", "handleAnonymousSignInSyncEvent 匿名登录成功，已同步服务器，当前线程：" + Thread.currentThread().getName() + " id:" + userInfo.getUserID());
        saveUserInfo(userInfo);
        o(userInfo);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(userInfo, null), 3, (Object) null);
    }

    public final void handleSignInEvent(@Nullable Map<String, ? extends Object> arguments, @NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        LogUtils.INSTANCE.debugInfo("handleSignInEvent arguments: " + arguments);
        if (arguments != null) {
            Object obj = arguments.get("isSigned");
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object obj2 = arguments.get("userID");
            String string = obj2 instanceof String ? (String) obj2 : null;
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            String str = string;
            Object obj3 = arguments.get("userName");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            String str3 = str2 == null ? "" : str2;
            Object obj4 = arguments.get("email");
            String str4 = obj4 instanceof String ? (String) obj4 : null;
            String str5 = str4 == null ? "" : str4;
            Object obj5 = arguments.get("loginType");
            String str6 = obj5 instanceof String ? (String) obj5 : null;
            String str7 = str6 == null ? "" : str6;
            Object obj6 = arguments.get("role");
            Integer num2 = obj6 instanceof Integer ? (Integer) obj6 : null;
            int iIntValue2 = num2 != null ? num2.intValue() : 0;
            Object obj7 = arguments.get("countryCode");
            String countryFromLocation = obj7 instanceof String ? (String) obj7 : null;
            if (countryFromLocation == null) {
                countryFromLocation = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext());
            }
            String str8 = countryFromLocation;
            Object obj8 = arguments.get("isAnonymous");
            UserInfo userInfo = new UserInfo(iIntValue, str, str3, str5, str7, null, str8, iIntValue2, Intrinsics.areEqual(obj8 instanceof Boolean ? (Boolean) obj8 : null, Boolean.TRUE), null, null, null, 3616, null);
            UserManager userManager = INSTANCE;
            userManager.s(userInfo, 1);
            userManager.t(arguments, completion);
        }
    }

    public final void handleSignInFailure(@NotNull String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        LogUtils.INSTANCE.debugInfo("user模块", "handleSignInFailure 登录错误:" + error);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(error, null), 3, (Object) null);
    }

    public final void handleSignInSyncEvent(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        LogUtils.INSTANCE.debugInfo("user模块", "handleSignInEvent 三方登录成功，已同步服务器，userid:" + userInfo.getUserID());
        saveUserInfo(userInfo);
        e();
        o(userInfo);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(userInfo, null), 3, (Object) null);
    }

    public final void handleSignOut() {
        FirebaseAuth.getInstance().signOut();
        LogUtils logUtils = LogUtils.INSTANCE;
        MutableStateFlow<UserInfo> mutableStateFlow = currentUser;
        UserInfo userInfo = (UserInfo) mutableStateFlow.getValue();
        logUtils.debugInfo("user模块", "handleSignOut 登出处理，userId:" + (userInfo != null ? userInfo.getUserID() : null));
        mutableStateFlow.setValue((Object) null);
        mmkv.removeValueForKey("currentUserId");
        e();
        q();
        n();
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final void handleThreeSignInEvent(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        LogUtils.INSTANCE.debugInfo("user模块", "fhandleThreeSignInEvent 三方登录成功，未同步服务器，userid:" + userInfo.getUserID());
        saveUserInfo(userInfo);
        o(userInfo);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(userInfo, null), 3, (Object) null);
    }

    public final UserInfo i(String userId) {
        String strDecodeString = mmkv.decodeString(j(userId));
        if (strDecodeString == null || strDecodeString.length() == 0) {
            return null;
        }
        try {
            return (UserInfo) GsonUtils.fromJson(strDecodeString, UserInfo.class);
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("user模块", "解析用户信息失败: " + e.getMessage());
            return null;
        }
    }

    public final boolean isAnonymous() {
        UserInfo userInfo = (UserInfo) currentUser.getValue();
        return userInfo != null && userInfo.isAnonymous();
    }

    public final boolean isLoggedIn() {
        return currentUser.getValue() != null;
    }

    public final boolean isRealLoggedIn() {
        return currentUser.getValue() != null && k().isValidUser();
    }

    public final String j(String userId) {
        return "user_info_" + h(userId);
    }

    public final IUserInfoProvider k() {
        return (IUserInfoProvider) userInfoProvider.getValue();
    }

    public final void m() {
        UserInfo userInfoI;
        String strG = g();
        if (strG != null && (userInfoI = i(strG)) != null) {
            currentUser.setValue(userInfoI);
        }
        LogUtils.INSTANCE.debugInfo("user模块", "初始化user模块，userId:" + strG);
    }

    public final void n() {
        LiveEventBus.get(KEY_USER_LOGIN, UserInfo.class).post(null);
        LiveEventBus.get(MainActivity.KEY_MAIN_USER_LOGIN, UserInfo.class).post(null);
    }

    public final void o(UserInfo userResponse) {
        LiveEventBus.get(KEY_USER_LOGIN, UserInfo.class).post(userResponse);
        LiveEventBus.get(MainActivity.KEY_MAIN_USER_LOGIN, UserInfo.class).post(userResponse);
    }

    public final void postUserInfo(@NotNull Map<String, ? extends Object> dict, @NotNull final Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(completion, "completion");
        Object obj = dict.get("isSigned");
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object obj2 = dict.get("userID");
        String string = obj2 instanceof String ? (String) obj2 : null;
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        String str = string;
        Object obj3 = dict.get("userName");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        String str3 = str2 == null ? "" : str2;
        Object obj4 = dict.get("email");
        String str4 = obj4 instanceof String ? (String) obj4 : null;
        String str5 = str4 == null ? "" : str4;
        Object obj5 = dict.get("loginType");
        String str6 = obj5 instanceof String ? (String) obj5 : null;
        String str7 = str6 == null ? "" : str6;
        Object obj6 = dict.get("role");
        Integer num2 = obj6 instanceof Integer ? (Integer) obj6 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        Object obj7 = dict.get("countryCode");
        String countryFromLocation = obj7 instanceof String ? (String) obj7 : null;
        if (countryFromLocation == null) {
            countryFromLocation = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext());
        }
        String str8 = countryFromLocation;
        Object obj8 = dict.get("isAnonymous");
        Boolean bool = obj8 instanceof Boolean ? (Boolean) obj8 : null;
        final UserInfo userInfo = new UserInfo(iIntValue, str, str3, str5, str7, null, str8, iIntValue2, bool != null ? bool.booleanValue() : false, null, null, null, 3616, null);
        FlutterMethodViewModel.postUserInfo$default(AppKt.getFlutterMethodViewModel(), userInfo, null, new Function1() { // from class: com.mathsolvenow.panda.user.manager.c
            public final Object invoke(Object obj9) {
                return UserManager.p(userInfo, completion, (ApiResponse) obj9);
            }
        }, 2, null);
    }

    public final void q() {
        AppKt.getAppViewModel().isUserHasOpenCoinsMode().postValue(Boolean.FALSE);
        AppKt.getAppViewModel().getBalanceCount().postValue("0");
        AppKt.getAppViewModel().getCoinsCount().postValue(0);
    }

    public final void r(String userId) {
        mmkv.encode("anonymousUserId", userId);
    }

    public final void removeUserData(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        LogUtils.INSTANCE.debugInfo("user模块", "removeUserData 删除用户数据，userId:" + userId);
        String strJ = j(userId);
        MMKV mmkv2 = mmkv;
        mmkv2.removeValueForKey(strJ);
        if (Intrinsics.areEqual(userId, g())) {
            mmkv2.removeValueForKey("currentUserId");
            currentUser.setValue((Object) null);
        }
    }

    public final void s(UserInfo userInfo, int type) {
        LogUtils.INSTANCE.debugInfo("用户信息", "保存用户信息，userInfo:" + userInfo);
        if (userInfo.isAnonymous()) {
            if (type == 0) {
                handleAnonymousSignInSyncEvent(userInfo);
                return;
            } else {
                handleAnonymousSignInEvent(userInfo);
                return;
            }
        }
        if (type == 0) {
            handleSignInSyncEvent(userInfo);
        } else {
            handleThreeSignInEvent(userInfo);
        }
    }

    public final synchronized void saveUserInfo(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        String strJ = j(userInfo.getUserID());
        String json = GsonUtils.toJson(userInfo);
        MMKV mmkv2 = mmkv;
        mmkv2.encode(strJ, json);
        mmkv2.encode("currentUserId", userInfo.getUserID());
        currentUser.setValue(userInfo);
        FirebaseLogger.INSTANCE.saveUserId(userInfo.getUserID());
    }

    public final void t(final Map<String, ? extends Object> dict, final Function1<? super Boolean, Unit> completion) {
        getUserCountryCode$default(this, null, new Function1() { // from class: com.mathsolvenow.panda.user.manager.d
            public final Object invoke(Object obj) {
                return UserManager.u(dict, completion, (String) obj);
            }
        }, 1, null);
    }
}
