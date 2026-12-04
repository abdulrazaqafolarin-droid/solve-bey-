package com.mathsolvenow.panda.ui.login;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.util.Patterns;
import androidx.lifecycle.ViewModelKt;
import com.blankj.utilcode.util.StringUtils;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserInfo;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.mathsolvenow.libbase.callback.livedata.event.EventLiveData;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.app.auth.AuthManager;
import com.mathsolvenow.panda.app.auth.IAuthCallback;
import com.mathsolvenow.panda.app.auth.IAuthKt;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.tasks.TasksKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoginViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\b\u0005*\u0001]\u0018\u0000 `2\u00020\u0001:\u0001`B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J6\u00102\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010!\u001a\u00020\u00042\b\b\u0002\u00101\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020.¢\u0006\u0004\b5\u00106J\"\u00108\u001a\u0004\u0018\u00010\f2\u0006\u00107\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b8\u00109J\u001d\u0010;\u001a\u00020\u00072\u0006\u0010:\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010=\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\b=\u0010\tJ\u0015\u0010>\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b@\u0010AJ'\u0010F\u001a\u00020\u00072\u0006\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020.2\b\u0010E\u001a\u0004\u0018\u00010D¢\u0006\u0004\bF\u0010GJ\u0015\u0010H\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\bH\u0010?J\u0015\u0010I\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\bI\u0010?J\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\u0003R\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020\"0Q8\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020\"0Q8\u0006¢\u0006\f\n\u0004\bH\u0010S\u001a\u0004\bH\u0010UR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020\"0Q8\u0006¢\u0006\f\n\u0004\bI\u0010S\u001a\u0004\bI\u0010UR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\"0Q8\u0006¢\u0006\f\n\u0004\bV\u0010S\u001a\u0004\bV\u0010UR\u001d\u0010W\u001a\b\u0012\u0004\u0012\u00020\"0Q8\u0006¢\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010UR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020.0Q8\u0006¢\u0006\f\n\u0004\bY\u0010S\u001a\u0004\bZ\u0010UR\u001d\u0010[\u001a\b\u0012\u0004\u0012\u00020.0Q8\u0006¢\u0006\f\n\u0004\b[\u0010S\u001a\u0004\b\\\u0010UR\u0014\u0010^\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006a"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/LoginViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "authType", BidResponsed.KEY_TOKEN, "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/google/firebase/auth/AuthCredential;", "credential", "Lcom/google/firebase/auth/AuthResult;", "n", "(Lcom/google/firebase/auth/AuthCredential;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/net/Uri;", "uri", "m", "(Landroid/net/Uri;)Ljava/lang/String;", "method", "g", "(Lcom/google/firebase/auth/AuthResult;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "l", "(Landroid/app/Activity;)V", CampaignEx.JSON_KEY_AD_K, "Lcom/google/firebase/auth/FirebaseUser;", "user", "", "", "o", "(Lcom/google/firebase/auth/FirebaseUser;)Ljava/util/Map;", "email", "", "h", "(Ljava/lang/String;)Z", "j", "(Ljava/lang/String;)Ljava/lang/String;", "message", "", "throwable", "i", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "Lcom/google/firebase/auth/FirebaseAuthException;", "exception", "", "e", "(Lcom/google/firebase/auth/FirebaseAuthException;)I", "password", "linkWithCredential", "(Ljava/lang/String;Lcom/google/firebase/auth/AuthCredential;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "length", "generateRandomString", "(I)Ljava/lang/String;", "emailAddress", "signInWithEmailAndPassword", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginType", "login", "(Ljava/lang/String;Landroid/app/Activity;)V", "onEmailLogin", "sendEmailLink", "(Ljava/lang/String;)V", "handleEmailLink", "(Landroid/net/Uri;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "handleOnActivityResult", "(IILandroid/content/Intent;)V", "isValidPassword", "isValidEmail", "togglePasswordVisible", "Lcom/mathsolvenow/panda/app/auth/AuthManager;", "authManager$delegate", "Lkotlin/Lazy;", "f", "()Lcom/mathsolvenow/panda/app/auth/AuthManager;", "authManager", "Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "loginResult", "Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "getLoginResult", "()Lcom/mathsolvenow/libbase/callback/livedata/event/EventLiveData;", "isPasswordVisible", "emailLinkSent", "getEmailLinkSent", "emailLinkError", "getEmailLinkError", "emailLoginError", "getEmailLoginError", "com/mathsolvenow/panda/ui/login/LoginViewModel$authCallback$1", "authCallback", "Lcom/mathsolvenow/panda/ui/login/LoginViewModel$authCallback$1;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoginViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginViewModel.kt\ncom/mathsolvenow/panda/ui/login/LoginViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,451:1\n1563#2:452\n1634#2,3:453\n*S KotlinDebug\n*F\n+ 1 LoginViewModel.kt\ncom/mathsolvenow/panda/ui/login/LoginViewModel\n*L\n138#1:452\n138#1:453,3\n*E\n"})
public final class LoginViewModel extends BaseViewModel {

    @NotNull
    private static final String EMAIL_LINK_MIN_VERSION = "21";

    @NotNull
    private static final String EMAIL_LINK_PACKAGE_NAME = "com.solvely.photo.math.solver.calculator.ai";

    @NotNull
    private static final String EMAIL_LINK_URL = "https://solvely-a3b82.firebaseapp.com/email-login";

    @NotNull
    private static final String KEY_PENDING_EMAIL_LINK_EMAIL = "pendingEmailLinkEmail";

    @NotNull
    private static final String TAG_EMAIL_LINK_AUTH = "EmailLinkAuth";

    /* JADX INFO: renamed from: authManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy authManager = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.ui.login.d0
        public final Object invoke() {
            return LoginViewModel.d(this.a);
        }
    });

    @NotNull
    private final EventLiveData<Boolean> loginResult = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Boolean> isValidPassword = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Boolean> isValidEmail = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Boolean> isPasswordVisible = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Boolean> emailLinkSent = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Integer> emailLinkError = new EventLiveData<>();

    @NotNull
    private final EventLiveData<Integer> emailLoginError = new EventLiveData<>();

    @NotNull
    private final LoginViewModel$authCallback$1 authCallback = new IAuthCallback() { // from class: com.mathsolvenow.panda.ui.login.LoginViewModel$authCallback$1
        @Override // com.mathsolvenow.panda.app.auth.IAuthCallback
        public void onCancel(long startTime, String authType) {
            Intrinsics.checkNotNullParameter(authType, "authType");
            this.a.getLoadingChange().getDismissDialog().postValue(Boolean.FALSE);
        }

        @Override // com.mathsolvenow.panda.app.auth.IAuthCallback
        public void onFailed(long startTime, String authType, String errorMsg, Integer errorCode) {
            String string;
            Intrinsics.checkNotNullParameter(authType, "authType");
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            if (Intrinsics.areEqual(authType, LoginMethod.google.getMethod())) {
                Log.e(IAuthKt.TAG_GOOGLE_AUTH, errorMsg + errorCode);
            } else if (Intrinsics.areEqual(authType, LoginMethod.facebook.getMethod())) {
                Log.e(IAuthKt.TAG_FB_AUTH, errorMsg + errorCode);
            }
            AuthManager.Companion companion = AuthManager.INSTANCE;
            if (errorCode != null && (string = errorCode.toString()) != null) {
                errorMsg = string;
            }
            companion.logLoginFailure(authType, errorMsg);
            EventLiveData<Boolean> dismissDialog = this.a.getLoadingChange().getDismissDialog();
            Boolean bool = Boolean.FALSE;
            dismissDialog.postValue(bool);
            this.a.getLoginResult().postValue(bool);
        }

        @Override // com.mathsolvenow.panda.app.auth.IAuthCallback
        public void onSuccess(long startTime, String authType, String token) {
            Intrinsics.checkNotNullParameter(authType, "authType");
            Intrinsics.checkNotNullParameter(token, BidResponsed.KEY_TOKEN);
            LogUtils.INSTANCE.debugInfo("authType=" + authType + ", token=" + token);
            this.a.c(authType, token);
        }
    };

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.LoginViewModel$handleEmailLink$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoginViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel$handleEmailLink$1", f = "LoginViewModel.kt", i = {}, l = {310}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $link;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$link = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LoginViewModel.this.new AnonymousClass1(this.$email, this.$link, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String simpleName;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoginViewModel loginViewModel = LoginViewModel.this;
                    String str = this.$email;
                    String str2 = this.$link;
                    Result.Companion companion = Result.Companion;
                    Log.d(LoginViewModel.TAG_EMAIL_LINK_AUTH, "signInWithEmailLink start email=" + loginViewModel.j(str));
                    Task taskSignInWithEmailLink = LoginViewModelKt.getFirebaseAuth().signInWithEmailLink(str, str2);
                    Intrinsics.checkNotNullExpressionValue(taskSignInWithEmailLink, "signInWithEmailLink(...)");
                    this.label = 1;
                    obj = TasksKt.await(taskSignInWithEmailLink, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = Result.constructor-impl((AuthResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            LoginViewModel loginViewModel2 = LoginViewModel.this;
            if (Result.isSuccess-impl(obj2)) {
                AuthResult authResult = (AuthResult) obj2;
                FirebaseUser user = authResult.getUser();
                String uid = user != null ? user.getUid() : null;
                if (uid == null) {
                    uid = "";
                }
                Log.d(LoginViewModel.TAG_EMAIL_LINK_AUTH, "signInWithEmailLink success uid=" + uid);
                Preferences.INSTANCE.getGlobal().remove(LoginViewModel.KEY_PENDING_EMAIL_LINK_EMAIL);
                loginViewModel2.g(authResult, LoginMethod.emailLink.getMethod());
            }
            LoginViewModel loginViewModel3 = LoginViewModel.this;
            Throwable th2 = Result.exceptionOrNull-impl(obj2);
            if (th2 != null) {
                loginViewModel3.i("signInWithEmailLink failed", th2);
                th2.printStackTrace();
                AuthManager.Companion companion3 = AuthManager.INSTANCE;
                String method = LoginMethod.emailLink.getMethod();
                FirebaseAuthException firebaseAuthException = th2 instanceof FirebaseAuthException ? (FirebaseAuthException) th2 : null;
                if (firebaseAuthException == null || (simpleName = firebaseAuthException.getErrorCode()) == null) {
                    simpleName = th2.getClass().getSimpleName();
                }
                companion3.logLoginFailure(method, simpleName);
                loginViewModel3.getEmailLinkError().postValue(Boxing.boxInt(R.string.login_toast_loginfailed));
            }
            LoginViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.LoginViewModel$linkWithCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoginViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel", f = "LoginViewModel.kt", i = {2, 2, 2, 2, 2}, l = {118, 120, 123, 128, TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m = "linkWithCredential", n = {"this", "method", "credential", "email", "password"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoginViewModel.this.linkWithCredential(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.LoginViewModel$onEmailLogin$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoginViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel$onEmailLogin$1", f = "LoginViewModel.kt", i = {}, l = {PsExtractor.VIDEO_STREAM_MASK}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ String $password;
        int label;
        final /* synthetic */ LoginViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, LoginViewModel loginViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$password = str2;
            this.this$0 = loginViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$email, this.$password, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AuthCredential credential = EmailAuthProvider.getCredential(this.$email, this.$password);
                Intrinsics.checkNotNullExpressionValue(credential, "getCredential(...)");
                LoginViewModel loginViewModel = this.this$0;
                String method = LoginMethod.email.getMethod();
                String str = this.$email;
                String str2 = this.$password;
                this.label = 1;
                obj = loginViewModel.linkWithCredential(method, credential, str, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.g((AuthResult) obj, LoginMethod.email.getMethod());
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.LoginViewModel$sendEmailLink$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoginViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel$sendEmailLink$1", f = "LoginViewModel.kt", i = {}, l = {265}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $normalizedEmail;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$normalizedEmail = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = LoginViewModel.this.new AnonymousClass1(this.$normalizedEmail, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String simpleName;
            LoginViewModel loginViewModel;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    loginViewModel = LoginViewModel.this;
                    String str2 = this.$normalizedEmail;
                    Result.Companion companion = Result.Companion;
                    Log.d(LoginViewModel.TAG_EMAIL_LINK_AUTH, "sendEmailLink start email=" + loginViewModel.j(str2) + ", url=https://solvely-a3b82.firebaseapp.com/email-login, package=com.solvely.photo.math.solver.calculator.ai, minVersion=21");
                    ActionCodeSettings actionCodeSettingsBuild = ActionCodeSettings.newBuilder().setUrl(LoginViewModel.EMAIL_LINK_URL).setHandleCodeInApp(true).setAndroidPackageName("com.solvely.photo.math.solver.calculator.ai", true, LoginViewModel.EMAIL_LINK_MIN_VERSION).build();
                    Intrinsics.checkNotNullExpressionValue(actionCodeSettingsBuild, "build(...)");
                    Task taskSendSignInLinkToEmail = LoginViewModelKt.getFirebaseAuth().sendSignInLinkToEmail(str2, actionCodeSettingsBuild);
                    Intrinsics.checkNotNullExpressionValue(taskSendSignInLinkToEmail, "sendSignInLinkToEmail(...)");
                    this.L$0 = loginViewModel;
                    this.L$1 = str2;
                    this.label = 1;
                    if (TasksKt.await(taskSendSignInLinkToEmail, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = str2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$1;
                    loginViewModel = (LoginViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                Log.d(LoginViewModel.TAG_EMAIL_LINK_AUTH, "sendEmailLink success email=" + loginViewModel.j(str));
                Preferences.INSTANCE.getGlobal().putString(LoginViewModel.KEY_PENDING_EMAIL_LINK_EMAIL, str);
                loginViewModel.getEmailLinkSent().postValue(Boxing.boxBoolean(true));
                obj2 = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            LoginViewModel loginViewModel2 = LoginViewModel.this;
            FirebaseAuthException firebaseAuthException = Result.exceptionOrNull-impl(obj2);
            if (firebaseAuthException != null) {
                loginViewModel2.i("sendEmailLink failed", firebaseAuthException);
                firebaseAuthException.printStackTrace();
                AuthManager.Companion companion3 = AuthManager.INSTANCE;
                String method = LoginMethod.emailLink.getMethod();
                FirebaseAuthException firebaseAuthException2 = firebaseAuthException instanceof FirebaseAuthException ? firebaseAuthException : null;
                if (firebaseAuthException2 == null || (simpleName = firebaseAuthException2.getErrorCode()) == null) {
                    simpleName = firebaseAuthException.getClass().getSimpleName();
                }
                companion3.logLoginFailure(method, "send_failed:" + simpleName);
                loginViewModel2.getEmailLinkError().postValue(Boxing.boxInt(R.string.login_toast_loginfailed));
            }
            LoginViewModel.this.getLoadingChange().getDismissDialog().postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.login.LoginViewModel$signInWithEmailAndPassword$1, reason: invalid class name */
    /* JADX INFO: compiled from: LoginViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.login.LoginViewModel", f = "LoginViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 3, 3}, l = {154, 162, 180, 188}, m = "signInWithEmailAndPassword", n = {"this", "emailAddress", "password", "auth", "userName", "this", "emailAddress", "password", "auth", "userName", "result", "this", "userName", "this", "signInResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LoginViewModel.this.signInWithEmailAndPassword(null, null, this);
        }
    }

    public static final AuthManager d(LoginViewModel loginViewModel) {
        return new AuthManager(loginViewModel.authCallback);
    }

    public final void c(String authType, String token) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new LoginViewModel$authLogin$1(authType, token, this, null), 2, (Object) null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x006c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0070 A[ORIG_RETURN, RETURN] */
    public final int e(FirebaseAuthException exception) {
        switch (exception.getErrorCode()) {
            case "ERROR_INVALID_CREDENTIAL":
                return R.string.login_email_toast_incorrpassword;
            case "ERROR_NETWORK_REQUEST_FAILED":
                return R.string.login_email_toast_network_error;
            case "ERROR_USER_NOT_FOUND":
                return R.string.login_email_toast_user_not_found;
            case "ERROR_USER_DISABLED":
                return R.string.login_email_toast_user_disabled;
            case "ERROR_WRONG_PASSWORD":
                return R.string.login_email_toast_incorrpassword;
            case "ERROR_TOO_MANY_REQUESTS":
                return R.string.login_email_toast_too_many_requests;
            case "ERROR_INVALID_EMAIL":
                return R.string.login_email_toast_invalid_email;
            case "ERROR_WEAK_PASSWORD":
                return R.string.login_email_toast_weak_password;
            default:
                return R.string.login_toast_loginfailed;
        }
    }

    public final AuthManager f() {
        return (AuthManager) this.authManager.getValue();
    }

    public final void g(AuthResult credential, String method) {
        Object obj;
        if ((credential != null ? credential.getUser() : null) == null) {
            Log.w("LoginViewModel", "login failed: empty Firebase auth result, method=" + method);
            AuthManager.INSTANCE.logLoginFailure(method, "empty_auth_result");
            EventLiveData<Boolean> dismissDialog = getLoadingChange().getDismissDialog();
            Boolean bool = Boolean.FALSE;
            dismissDialog.postValue(bool);
            if (Intrinsics.areEqual(method, LoginMethod.email.getMethod())) {
                return;
            }
            this.loginResult.postValue(bool);
            return;
        }
        Map mutableMap = MapsKt.toMutableMap(o(credential != null ? credential.getUser() : null));
        mutableMap.put("method", method);
        try {
            Result.Companion companion = Result.Companion;
            AuthManager.handleSignInSuccess$default(f(), mutableMap, null, 2, null);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            th2.printStackTrace();
        }
        this.loginResult.postValue(Boolean.TRUE);
        getLoadingChange().getDismissDialog().postValue(Boolean.FALSE);
    }

    @NotNull
    public final String generateRandomString(int length) {
        IntRange intRange = new IntRange(1, length);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            it.nextInt();
            arrayList.add(Character.valueOf(StringsKt.random("AaBbCcDdEeFfGgHhIiJjKkLlMmNnOoPpQqRrSsTtUuVvWwXxYyZz1234567890", Random.Default)));
        }
        return CollectionsKt.joinToString$default(arrayList, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final EventLiveData<Integer> getEmailLinkError() {
        return this.emailLinkError;
    }

    @NotNull
    public final EventLiveData<Boolean> getEmailLinkSent() {
        return this.emailLinkSent;
    }

    @NotNull
    public final EventLiveData<Integer> getEmailLoginError() {
        return this.emailLoginError;
    }

    @NotNull
    public final EventLiveData<Boolean> getLoginResult() {
        return this.loginResult;
    }

    public final boolean h(String email) {
        return Patterns.EMAIL_ADDRESS.matcher(StringsKt.trim(email).toString()).matches();
    }

    public final void handleEmailLink(@Nullable Uri uri) {
        String strM = m(uri);
        String host = uri != null ? uri.getHost() : null;
        if (host == null) {
            host = "";
        }
        String path = uri != null ? uri.getPath() : null;
        if (path == null) {
            path = "";
        }
        String host2 = Uri.parse(strM).getHost();
        if (host2 == null) {
            host2 = "";
        }
        Log.d(TAG_EMAIL_LINK_AUTH, "handleEmailLink uriHost=" + host + ", uriPath=" + path + ", resolvedHost=" + host2 + ", hasLink=" + (strM.length() > 0));
        if (strM.length() == 0) {
            return;
        }
        if (UserManager.INSTANCE.isRealLoggedIn()) {
            Log.d(TAG_EMAIL_LINK_AUTH, "handleEmailLink skipped: user already real logged in");
            this.loginResult.postValue(Boolean.TRUE);
            return;
        }
        if (!LoginViewModelKt.getFirebaseAuth().isSignInWithEmailLink(strM)) {
            Log.w(TAG_EMAIL_LINK_AUTH, "handleEmailLink invalid sign-in link");
            AuthManager.INSTANCE.logLoginFailure(LoginMethod.emailLink.getMethod(), "invalid_link");
            this.emailLinkError.postValue(Integer.valueOf(R.string.login_email_link_invalid));
            return;
        }
        String string = Preferences.INSTANCE.getGlobal().getString(KEY_PENDING_EMAIL_LINK_EMAIL, "");
        String str = string != null ? string : "";
        if (str.length() != 0) {
            getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.request_loading));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(str, strM, null), 2, (Object) null);
        } else {
            Log.w(TAG_EMAIL_LINK_AUTH, "handleEmailLink missing pending email");
            AuthManager.INSTANCE.logLoginFailure(LoginMethod.emailLink.getMethod(), "missing_email");
            this.emailLinkError.postValue(Integer.valueOf(R.string.login_email_link_missing_email));
        }
    }

    public final void handleOnActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        f().handleOnActivityResult(requestCode, resultCode, intent);
    }

    public final void i(String message, Throwable throwable) {
        FirebaseAuthException firebaseAuthException = throwable instanceof FirebaseAuthException ? (FirebaseAuthException) throwable : null;
        LogUtils logUtils = LogUtils.INSTANCE;
        String simpleName = throwable.getClass().getSimpleName();
        String errorCode = firebaseAuthException != null ? firebaseAuthException.getErrorCode() : null;
        if (errorCode == null) {
            errorCode = "";
        }
        String localizedMessage = throwable.getLocalizedMessage();
        logUtils.debugInfo("EmailLinkAuth," + message + ": class=" + simpleName + ", code=" + errorCode + ", message=" + (localizedMessage != null ? localizedMessage : "") + throwable);
    }

    @NotNull
    public final EventLiveData<Boolean> isPasswordVisible() {
        return this.isPasswordVisible;
    }

    @NotNull
    public final EventLiveData<Boolean> isValidEmail() {
        return this.isValidEmail;
    }

    @NotNull
    public final EventLiveData<Boolean> isValidPassword() {
        return this.isValidPassword;
    }

    public final String j(String email) {
        int iIndexOf$default = StringsKt.indexOf$default(email, '@', 0, false, 6, (Object) null);
        if (iIndexOf$default <= 0) {
            return "***";
        }
        String strTake = StringsKt.take(email, 1);
        String strSubstring = email.substring(iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strTake + "***" + strSubstring;
    }

    public final void k(Activity activity) {
        getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.request_loading));
        f().startAuth(LoginMethod.facebook.getMethod(), activity);
    }

    public final void l(Activity activity) {
        getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.request_loading));
        f().startAuth(LoginMethod.google.getMethod(), activity);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object linkWithCredential(@NotNull String str, @NotNull AuthCredential authCredential, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super AuthResult> continuation) {
        AnonymousClass1 anonymousClass1;
        LoginViewModel loginViewModel;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objAwait);
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(objAwait);
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    ResultKt.throwOnFailure(objAwait);
                    return (AuthResult) objAwait;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
                return (AuthResult) objAwait;
            }
            str3 = (String) anonymousClass1.L$4;
            str2 = (String) anonymousClass1.L$3;
            authCredential = (AuthCredential) anonymousClass1.L$2;
            str = (String) anonymousClass1.L$1;
            loginViewModel = (LoginViewModel) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(objAwait);
                return (AuthResult) objAwait;
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                if (Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
                    anonymousClass1.L$0 = null;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.label = 4;
                    objAwait = loginViewModel.signInWithEmailAndPassword(str2, str3, anonymousClass1);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return (AuthResult) objAwait;
                }
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 5;
                objAwait = loginViewModel.n(authCredential, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (AuthResult) objAwait;
            }
        }
        ResultKt.throwOnFailure(objAwait);
        FirebaseUser currentUser = LoginViewModelKt.getFirebaseAuth().getCurrentUser();
        if (currentUser == null) {
            if (Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
                anonymousClass1.label = 1;
                objAwait = signInWithEmailAndPassword(str2, str3, anonymousClass1);
                return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
            }
            anonymousClass1.label = 2;
            objAwait = n(authCredential, anonymousClass1);
            return objAwait == coroutine_suspended ? coroutine_suspended : objAwait;
        }
        try {
            Task taskLinkWithCredential = currentUser.linkWithCredential(authCredential);
            Intrinsics.checkNotNullExpressionValue(taskLinkWithCredential, "linkWithCredential(...)");
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.L$2 = authCredential;
            anonymousClass1.L$3 = str2;
            anonymousClass1.L$4 = str3;
            anonymousClass1.label = 3;
            objAwait = TasksKt.await(taskLinkWithCredential, anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            loginViewModel = this;
            return (AuthResult) objAwait;
        } catch (Exception e2) {
            e = e2;
            loginViewModel = this;
            e.printStackTrace();
            if (Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
                anonymousClass1.L$0 = null;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 4;
                objAwait = loginViewModel.signInWithEmailAndPassword(str2, str3, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (AuthResult) objAwait;
            }
            anonymousClass1.L$0 = null;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.label = 5;
            objAwait = loginViewModel.n(authCredential, anonymousClass1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (AuthResult) objAwait;
        }
    }

    public final void login(@NotNull String loginType, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(loginType, LoginMethod.google.getMethod())) {
            l(activity);
        } else if (Intrinsics.areEqual(loginType, LoginMethod.facebook.getMethod())) {
            k(activity);
        }
    }

    public final String m(Uri uri) {
        if (uri == null) {
            return "";
        }
        String queryParameter = uri.getQueryParameter("link");
        if (queryParameter != null && queryParameter.length() != 0) {
            return queryParameter;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(AuthCredential authCredential, Continuation<? super AuthResult> continuation) {
        LoginViewModel$signInWithCredential$1 loginViewModel$signInWithCredential$1;
        if (continuation instanceof LoginViewModel$signInWithCredential$1) {
            loginViewModel$signInWithCredential$1 = (LoginViewModel$signInWithCredential$1) continuation;
            int i = loginViewModel$signInWithCredential$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                loginViewModel$signInWithCredential$1.label = i - Integer.MIN_VALUE;
            } else {
                loginViewModel$signInWithCredential$1 = new LoginViewModel$signInWithCredential$1(this, continuation);
            }
        } else {
            loginViewModel$signInWithCredential$1 = new LoginViewModel$signInWithCredential$1(this, continuation);
        }
        Object objAwait = loginViewModel$signInWithCredential$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = loginViewModel$signInWithCredential$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                Task taskSignInWithCredential = LoginViewModelKt.getFirebaseAuth().signInWithCredential(authCredential);
                Intrinsics.checkNotNullExpressionValue(taskSignInWithCredential, "signInWithCredential(...)");
                loginViewModel$signInWithCredential$1.label = 1;
                objAwait = TasksKt.await(taskSignInWithCredential, loginViewModel$signInWithCredential$1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objAwait);
            }
            return (AuthResult) objAwait;
        } catch (FirebaseAuthException e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Map<String, Object> o(FirebaseUser user) {
        if (user == null) {
            return MapsKt.emptyMap();
        }
        List listListOf = CollectionsKt.listOf(new String[]{"google.com", "apple.com", "facebook.com", "password"});
        List listListOf2 = CollectionsKt.listOf(new String[]{"google", "apple", "facebook", "email"});
        String str = (String) listListOf2.get(0);
        List providerData = user.getProviderData();
        Intrinsics.checkNotNullExpressionValue(providerData, "getProviderData(...)");
        if (!providerData.isEmpty()) {
            int size = listListOf.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(((UserInfo) providerData.get(0)).getProviderId(), (String) listListOf.get(i))) {
                    str = (String) listListOf2.get(i);
                    break;
                }
            }
        }
        Pair pair = TuplesKt.to("isAnonymous", Boolean.valueOf(user.isAnonymous()));
        Pair pair2 = TuplesKt.to("isSigned", 1);
        Pair pair3 = TuplesKt.to("userID", user.getUid());
        String displayName = user.getDisplayName();
        if (displayName == null) {
            displayName = "";
        }
        Pair pair4 = TuplesKt.to("userName", displayName);
        String email = user.getEmail();
        return MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("email", email != null ? email : ""), TuplesKt.to("loginType", str), TuplesKt.to("role", 0)});
    }

    public final void onEmailLogin(@NotNull String email, @NotNull String password) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.request_loading));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(email, password, this, null), 2, (Object) null);
    }

    public final void sendEmailLink(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        String string = StringsKt.trim(email).toString();
        boolean zH = h(string);
        this.isValidEmail.postValue(Boolean.valueOf(zH));
        if (zH) {
            getLoadingChange().getShowDialog().postValue(StringUtils.getString(R.string.request_loading));
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(string, null), 2, (Object) null);
            return;
        }
        Log.w(TAG_EMAIL_LINK_AUTH, "sendEmailLink skipped: invalid email=" + j(string));
    }

    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9 A[Catch: Exception -> 0x0106, TryCatch #4 {Exception -> 0x0106, blocks: (B:48:0x00f1, B:50:0x00f9, B:52:0x00ff, B:57:0x0108), top: B:126:0x00f1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0133 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0134  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01da A[Catch: Exception -> 0x004a, TryCatch #2 {Exception -> 0x004a, blocks: (B:15:0x0045, B:22:0x005d, B:89:0x01d2, B:91:0x01da, B:93:0x01e0, B:95:0x01e6), top: B:123:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x020a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x020b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Nullable
    public final Object signInWithEmailAndPassword(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super AuthResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String simpleName;
        String simpleName2;
        FirebaseAuth firebaseAuth;
        String str3;
        LoginViewModel loginViewModel;
        Object obj;
        AuthResult authResult;
        FirebaseUser user;
        String displayName;
        Task taskUpdateProfile;
        AuthResult authResult2;
        String str4;
        String str5;
        LoginViewModel loginViewModel2;
        AuthResult authResult3;
        FirebaseUser user2;
        String displayName2;
        Task taskUpdateProfile2;
        AuthResult authResult4;
        String str6 = str;
        LoginViewModel loginViewModel3 = str2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    String str7 = (String) anonymousClass1.L$4;
                    firebaseAuth = (FirebaseAuth) anonymousClass1.L$3;
                    String str8 = (String) anonymousClass1.L$2;
                    String str9 = (String) anonymousClass1.L$1;
                    loginViewModel = (LoginViewModel) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwait);
                        str3 = str7;
                        str6 = str9;
                        obj = str8;
                        try {
                            authResult = (AuthResult) objAwait;
                            user = authResult.getUser();
                            if (user != null) {
                                return authResult;
                            }
                            displayName = user.getDisplayName();
                            if (displayName != null && displayName.length() != 0) {
                                return authResult;
                            }
                            UserProfileChangeRequest userProfileChangeRequestBuild = new UserProfileChangeRequest.Builder().setDisplayName(str3).build();
                            Intrinsics.checkNotNullExpressionValue(userProfileChangeRequestBuild, "build(...)");
                            taskUpdateProfile = user.updateProfile(userProfileChangeRequestBuild);
                            Intrinsics.checkNotNullExpressionValue(taskUpdateProfile, "updateProfile(...)");
                            anonymousClass1.L$0 = loginViewModel;
                            anonymousClass1.L$1 = str6;
                            anonymousClass1.L$2 = obj;
                            anonymousClass1.L$3 = firebaseAuth;
                            anonymousClass1.L$4 = str3;
                            anonymousClass1.L$5 = authResult;
                            anonymousClass1.label = 2;
                            if (TasksKt.await(taskUpdateProfile, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            authResult2 = authResult;
                            return authResult2;
                        } catch (Exception e) {
                            e = e;
                            str4 = obj;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str3 = str7;
                        str6 = str9;
                        str4 = str8;
                    }
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            str5 = (String) anonymousClass1.L$1;
                            loginViewModel2 = (LoginViewModel) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(objAwait);
                            authResult3 = (AuthResult) objAwait;
                            user2 = authResult3.getUser();
                            if (user2 != null) {
                                return authResult3;
                            }
                            displayName2 = user2.getDisplayName();
                            if (displayName2 == null && displayName2.length() != 0) {
                                return authResult3;
                            }
                            UserProfileChangeRequest userProfileChangeRequestBuild2 = new UserProfileChangeRequest.Builder().setDisplayName(str5).build();
                            Intrinsics.checkNotNullExpressionValue(userProfileChangeRequestBuild2, "build(...)");
                            taskUpdateProfile2 = user2.updateProfile(userProfileChangeRequestBuild2);
                            Intrinsics.checkNotNullExpressionValue(taskUpdateProfile2, "updateProfile(...)");
                            anonymousClass1.L$0 = loginViewModel2;
                            anonymousClass1.L$1 = authResult3;
                            anonymousClass1.label = 4;
                            if (TasksKt.await(taskUpdateProfile2, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            authResult4 = authResult3;
                        } else {
                            if (i2 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            authResult4 = (AuthResult) anonymousClass1.L$1;
                            ResultKt.throwOnFailure(objAwait);
                        }
                        return authResult4;
                    }
                    authResult2 = (AuthResult) anonymousClass1.L$5;
                    String str10 = (String) anonymousClass1.L$4;
                    firebaseAuth = (FirebaseAuth) anonymousClass1.L$3;
                    String str11 = (String) anonymousClass1.L$2;
                    String str12 = (String) anonymousClass1.L$1;
                    LoginViewModel loginViewModel4 = (LoginViewModel) anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwait);
                        return authResult2;
                    } catch (Exception e3) {
                        e = e3;
                        str6 = str12;
                        loginViewModel = loginViewModel4;
                        str3 = str10;
                        str4 = str11;
                    }
                }
                boolean z = e instanceof FirebaseAuthException;
                FirebaseAuthException firebaseAuthException = z ? (FirebaseAuthException) e : null;
                if (firebaseAuthException == null || (simpleName2 = firebaseAuthException.getErrorCode()) == null) {
                    simpleName2 = e.getClass().getSimpleName();
                }
                if (z) {
                    FirebaseAuthException firebaseAuthException2 = (FirebaseAuthException) e;
                    Log.w("LoginViewModel", "email sign up failed: code=" + firebaseAuthException2.getErrorCode(), e);
                    String errorCode = firebaseAuthException2.getErrorCode();
                    int iHashCode = errorCode.hashCode();
                    if (iHashCode != 635219534) {
                        if (iHashCode == 1866228075 && errorCode.equals("ERROR_WEAK_PASSWORD")) {
                            loginViewModel.emailLoginError.postValue(Boxing.boxInt(R.string.login_email_toast_weak_password));
                        }
                    } else if (errorCode.equals("ERROR_EMAIL_ALREADY_IN_USE")) {
                        try {
                            Task taskSignInWithEmailAndPassword = firebaseAuth.signInWithEmailAndPassword(str6, str4);
                            Intrinsics.checkNotNullExpressionValue(taskSignInWithEmailAndPassword, "signInWithEmailAndPassword(...)");
                            anonymousClass1.L$0 = loginViewModel;
                            anonymousClass1.L$1 = str3;
                            anonymousClass1.L$2 = null;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.L$5 = null;
                            anonymousClass1.label = 3;
                            objAwait = TasksKt.await(taskSignInWithEmailAndPassword, anonymousClass1);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str5 = str3;
                            loginViewModel2 = loginViewModel;
                            authResult3 = (AuthResult) objAwait;
                            user2 = authResult3.getUser();
                            if (user2 != null) {
                                return authResult3;
                            }
                            displayName2 = user2.getDisplayName();
                            if (displayName2 == null) {
                            }
                            UserProfileChangeRequest userProfileChangeRequestBuild3 = new UserProfileChangeRequest.Builder().setDisplayName(str5).build();
                            Intrinsics.checkNotNullExpressionValue(userProfileChangeRequestBuild3, "build(...)");
                            taskUpdateProfile2 = user2.updateProfile(userProfileChangeRequestBuild3);
                            Intrinsics.checkNotNullExpressionValue(taskUpdateProfile2, "updateProfile(...)");
                            anonymousClass1.L$0 = loginViewModel2;
                            anonymousClass1.L$1 = authResult3;
                            anonymousClass1.label = 4;
                            if (TasksKt.await(taskUpdateProfile2, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            authResult4 = authResult3;
                            return authResult4;
                        } catch (Exception e4) {
                            e = e4;
                            loginViewModel3 = loginViewModel;
                            boolean z2 = e instanceof FirebaseAuthException;
                            FirebaseAuthException firebaseAuthException3 = z2 ? (FirebaseAuthException) e : null;
                            if (firebaseAuthException3 == null || (simpleName = firebaseAuthException3.getErrorCode()) == null) {
                                simpleName = e.getClass().getSimpleName();
                            }
                            simpleName2 = simpleName;
                            if (z2) {
                                FirebaseAuthException firebaseAuthException4 = (FirebaseAuthException) e;
                                Log.w("LoginViewModel", "email sign in failed: code=" + firebaseAuthException4.getErrorCode(), e);
                                loginViewModel3.emailLoginError.postValue(Boxing.boxInt(loginViewModel3.e(firebaseAuthException4)));
                            } else {
                                e.printStackTrace();
                                loginViewModel3.emailLoginError.postValue(Boxing.boxInt(R.string.login_toast_loginfailed));
                            }
                            AuthManager.INSTANCE.logLoginFailure(LoginMethod.email.getMethod(), simpleName2);
                            return null;
                        }
                    }
                    loginViewModel.emailLoginError.postValue(Boxing.boxInt(loginViewModel.e(firebaseAuthException2)));
                } else {
                    e.printStackTrace();
                    loginViewModel.emailLoginError.postValue(Boxing.boxInt(R.string.login_toast_loginfailed));
                }
                AuthManager.INSTANCE.logLoginFailure(LoginMethod.email.getMethod(), simpleName2);
                return null;
            }
            ResultKt.throwOnFailure(objAwait);
            firebaseAuth = FirebaseAuth.getInstance();
            Intrinsics.checkNotNullExpressionValue(firebaseAuth, "getInstance(...)");
            FirebaseUser currentUser = firebaseAuth.getCurrentUser();
            String displayName3 = currentUser != null ? currentUser.getDisplayName() : null;
            if (displayName3 == null) {
                displayName3 = "";
            }
            if (displayName3.length() == 0) {
                displayName3 = generateRandomString(6);
            }
            str3 = displayName3;
            try {
                Task taskCreateUserWithEmailAndPassword = firebaseAuth.createUserWithEmailAndPassword(str6, (String) loginViewModel3);
                Intrinsics.checkNotNullExpressionValue(taskCreateUserWithEmailAndPassword, "createUserWithEmailAndPassword(...)");
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = str6;
                anonymousClass1.L$2 = loginViewModel3;
                anonymousClass1.L$3 = firebaseAuth;
                anonymousClass1.L$4 = str3;
                anonymousClass1.label = 1;
                objAwait = TasksKt.await(taskCreateUserWithEmailAndPassword, anonymousClass1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                loginViewModel = this;
                obj = loginViewModel3;
                authResult = (AuthResult) objAwait;
                user = authResult.getUser();
                if (user != null) {
                    return authResult;
                }
                displayName = user.getDisplayName();
                if (displayName != null) {
                    return authResult;
                }
                UserProfileChangeRequest userProfileChangeRequestBuild4 = new UserProfileChangeRequest.Builder().setDisplayName(str3).build();
                Intrinsics.checkNotNullExpressionValue(userProfileChangeRequestBuild4, "build(...)");
                taskUpdateProfile = user.updateProfile(userProfileChangeRequestBuild4);
                Intrinsics.checkNotNullExpressionValue(taskUpdateProfile, "updateProfile(...)");
                anonymousClass1.L$0 = loginViewModel;
                anonymousClass1.L$1 = str6;
                anonymousClass1.L$2 = obj;
                anonymousClass1.L$3 = firebaseAuth;
                anonymousClass1.L$4 = str3;
                anonymousClass1.L$5 = authResult;
                anonymousClass1.label = 2;
                if (TasksKt.await(taskUpdateProfile, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                authResult2 = authResult;
                return authResult2;
            } catch (Exception e5) {
                e = e5;
                loginViewModel = this;
                str4 = loginViewModel3;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    public final void togglePasswordVisible() {
        Boolean bool = (Boolean) this.isPasswordVisible.getValue();
        this.isPasswordVisible.setValue(Boolean.valueOf(!(bool != null ? bool.booleanValue() : false)));
    }

    public final void isValidEmail(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.isValidEmail.setValue(Boolean.valueOf(h(email)));
    }

    public final void isValidPassword(@NotNull String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.isValidPassword.setValue(Boolean.valueOf(new Regex("^[a-zA-Z0-9]{6,32}$").matches(password)));
    }
}
