package com.mathsolvenow.panda.app.auth;

import android.app.Activity;
import android.content.Intent;
import com.inmobi.unification.sdk.InitializationStatus;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AuthManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0001.B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001c\u001a\u00020\n2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00172\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n0\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u001fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/AuthManager;", "", "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "authCallback", "<init>", "(Lcom/mathsolvenow/panda/app/auth/IAuthCallback;)V", "", "loginMethod", "Landroid/app/Activity;", "activity", "", "startAuth", "(Ljava/lang/String;Landroid/app/Activity;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "handleOnActivityResult", "(IILandroid/content/Intent;)V", "logout", "signInAnonymously", "()V", "", "dict", "Lkotlin/Function1;", "", "completion", "handleSignInSuccess", "(Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "e", "(Landroid/app/Activity;)V", "f", "a", "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "Lcom/mathsolvenow/panda/app/auth/FacebookAuth;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/auth/FacebookAuth;", "fbAuth", "Lcom/mathsolvenow/panda/app/auth/GoogleAuth;", "c", "Lcom/mathsolvenow/panda/app/auth/GoogleAuth;", "googleAuth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "TAG", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final IAuthCallback authCallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public FacebookAuth fbAuth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public GoogleAuth googleAuth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX INFO: compiled from: AuthManager.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/AuthManager$Companion;", "", "<init>", "()V", "logLoginFailure", "", "method", "", "errorCode", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void logLoginFailure$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = null;
            }
            companion.logLoginFailure(str, str2);
        }

        public final void logLoginFailure(@NotNull String method, @Nullable String errorCode) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (errorCode == null) {
                errorCode = "";
            }
            if (Intrinsics.areEqual(method, LoginMethod.qrcode.getMethod())) {
                FirebaseLogger.INSTANCE.logEvent("User_Login_Qrcode", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("Reason", errorCode)}));
                return;
            }
            if (Intrinsics.areEqual(method, LoginMethod.email.getMethod())) {
                FirebaseLogger.INSTANCE.logEvent("User_Login_Email", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("APP", "EMAIL"), TuplesKt.to("Reason", errorCode)}));
                return;
            }
            if (Intrinsics.areEqual(method, LoginMethod.google.getMethod())) {
                FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("APP", "GOOGLE"), TuplesKt.to("Reason", errorCode)}));
                return;
            }
            if (Intrinsics.areEqual(method, LoginMethod.facebook.getMethod())) {
                FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("APP", "FB"), TuplesKt.to("Reason", errorCode)}));
            } else if (Intrinsics.areEqual(method, LoginMethod.emailLink.getMethod())) {
                FirebaseLogger.INSTANCE.logEvent("User_Login_EmailLink", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("Reason", errorCode)}));
            } else {
                FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", "Fail"), TuplesKt.to("Reason", errorCode)}));
            }
        }

        public Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AuthManager() {
        IAuthCallback iAuthCallback = null;
        this(iAuthCallback, 1, iAuthCallback);
    }

    public static final Unit d(boolean z) {
        return Unit.INSTANCE;
    }

    public static final Unit g(String str) {
        String loginType;
        String strGenerateGoogleLikeAnonymousId;
        Intrinsics.checkNotNullParameter(str, "code");
        try {
            UserManager userManager = UserManager.INSTANCE;
            UserInfo userInfoData = userManager.getUserInfoData();
            Pair pair = TuplesKt.to("isAnonymous", Boolean.valueOf(userInfoData != null ? userInfoData.isAnonymous() : true));
            Pair pair2 = TuplesKt.to("isSigned", Integer.valueOf(userInfoData != null ? userInfoData.isSignedIn() : 1));
            String userName = userInfoData != null ? userInfoData.getUserName() : null;
            String str2 = "";
            if (userName == null) {
                userName = "";
            }
            Pair pair3 = TuplesKt.to("userName", userName);
            String email = userInfoData != null ? userInfoData.getEmail() : null;
            if (email != null) {
                str2 = email;
            }
            Pair pair4 = TuplesKt.to("email", str2);
            if (userInfoData == null || (loginType = userInfoData.getLoginType()) == null) {
                loginType = "custom";
            }
            Pair pair5 = TuplesKt.to("loginType", loginType);
            Pair pair6 = TuplesKt.to("countryCode", str);
            if (userInfoData == null || (strGenerateGoogleLikeAnonymousId = userInfoData.getUserID()) == null) {
                strGenerateGoogleLikeAnonymousId = userManager.generateGoogleLikeAnonymousId();
            }
            userManager.postUserInfo(MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, pair5, pair6, TuplesKt.to("userID", strGenerateGoogleLikeAnonymousId), TuplesKt.to("role", Integer.valueOf(userInfoData != null ? userInfoData.getRole() : 0))}), new Function1() { // from class: com.mathsolvenow.panda.app.auth.c
                public final Object invoke(Object obj) {
                    return AuthManager.h(((Boolean) obj).booleanValue());
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    public static final Unit h(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleSignInSuccess$default(AuthManager authManager, Map map, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.mathsolvenow.panda.app.auth.b
                public final Object invoke(Object obj2) {
                    return AuthManager.d(((Boolean) obj2).booleanValue());
                }
            };
        }
        authManager.handleSignInSuccess(map, function1);
    }

    public final void e(Activity activity) {
        if (this.fbAuth == null) {
            this.fbAuth = new FacebookAuth(new WeakReference(activity), this.authCallback);
        }
    }

    public final void f(Activity activity) {
        if (this.googleAuth == null) {
            this.googleAuth = new GoogleAuth(new WeakReference(activity), this.authCallback);
        }
    }

    public final void handleOnActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "requestCode=" + requestCode + ",resultCode=" + resultCode + ", intent=" + intent + " ");
        FacebookAuth facebookAuth = this.fbAuth;
        if (facebookAuth != null) {
            facebookAuth.onActivityResult(requestCode, resultCode, intent);
        }
        GoogleAuth googleAuth = this.googleAuth;
        if (googleAuth != null) {
            googleAuth.onActivityResult(requestCode, resultCode, intent);
        }
    }

    public final void handleSignInSuccess(@NotNull Map<String, ? extends Object> dict, @NotNull Function1<? super Boolean, Unit> completion) {
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(completion, "completion");
        UserManager.INSTANCE.handleSignInEvent(dict, completion);
        String str = (String) dict.get("method");
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, LoginMethod.qrcode.getMethod())) {
            FirebaseLogger firebaseLogger = FirebaseLogger.INSTANCE;
            firebaseLogger.logEvent("User_Login_Qrcode", MapsKt.mapOf(TuplesKt.to("Status", InitializationStatus.SUCCESS)));
            firebaseLogger.logEvent("User_Login_Success");
            return;
        }
        if (Intrinsics.areEqual(str, LoginMethod.apple.getMethod())) {
            FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", InitializationStatus.SUCCESS), TuplesKt.to("APP", "APPLE")}));
        } else if (Intrinsics.areEqual(str, LoginMethod.google.getMethod())) {
            FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", InitializationStatus.SUCCESS), TuplesKt.to("APP", "GOOGLE")}));
        } else if (Intrinsics.areEqual(str, LoginMethod.facebook.getMethod())) {
            FirebaseLogger.INSTANCE.logEvent("User_Login_ThirdParty", MapsKt.mapOf(new Pair[]{TuplesKt.to("Status", InitializationStatus.SUCCESS), TuplesKt.to("APP", "FB")}));
        } else if (Intrinsics.areEqual(str, LoginMethod.emailLink.getMethod())) {
            FirebaseLogger firebaseLogger2 = FirebaseLogger.INSTANCE;
            firebaseLogger2.logEvent("User_Login_EmailLink", MapsKt.mapOf(TuplesKt.to("Status", InitializationStatus.SUCCESS)));
            firebaseLogger2.logEvent("User_Register_Success");
        } else {
            if (!Intrinsics.areEqual(str, LoginMethod.email.getMethod())) {
                return;
            }
            FirebaseLogger firebaseLogger3 = FirebaseLogger.INSTANCE;
            firebaseLogger3.logEvent("User_Login_Email", MapsKt.mapOf(TuplesKt.to("Status", InitializationStatus.SUCCESS)));
            firebaseLogger3.logEvent("User_Register_Success");
        }
        FirebaseLogger firebaseLogger4 = FirebaseLogger.INSTANCE;
        firebaseLogger4.logEvent("User_Login_Success");
        firebaseLogger4.logEvent("User_Register_Success");
    }

    public final void logout(@Nullable String loginMethod, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(loginMethod, LoginMethod.facebook.getMethod())) {
            e(activity);
            FacebookAuth facebookAuth = this.fbAuth;
            if (facebookAuth != null) {
                facebookAuth.logout();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(loginMethod, LoginMethod.google.getMethod())) {
            f(activity);
            GoogleAuth googleAuth = this.googleAuth;
            if (googleAuth != null) {
                googleAuth.logout();
            }
        }
    }

    public final void signInAnonymously() {
        LogUtils logUtils = LogUtils.INSTANCE;
        String str = this.TAG;
        UserManager userManager = UserManager.INSTANCE;
        logUtils.debugInfo(str, "调用匿名登录，user:" + userManager.getUserInfoData());
        if (userManager.getUserInfo() != null) {
            UserManager.getUserCountryCode$default(userManager, null, new Function1() { // from class: com.mathsolvenow.panda.app.auth.a
                public final Object invoke(Object obj) {
                    return AuthManager.g((String) obj);
                }
            }, 1, null);
        } else {
            UserManager.handleSignInEvent$default(userManager, MapsKt.mapOf(new Pair[]{TuplesKt.to("isAnonymous", Boolean.TRUE), TuplesKt.to("isSigned", 1), TuplesKt.to("loginType", "custom"), TuplesKt.to("userID", userManager.generateGoogleLikeAnonymousId())}), null, 2, null);
        }
    }

    public final void startAuth(@NotNull String loginMethod, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(loginMethod, "loginMethod");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(loginMethod, LoginMethod.facebook.getMethod())) {
            e(activity);
            FacebookAuth facebookAuth = this.fbAuth;
            if (facebookAuth != null) {
                facebookAuth.auth();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(loginMethod, LoginMethod.google.getMethod())) {
            f(activity);
            GoogleAuth googleAuth = this.googleAuth;
            if (googleAuth != null) {
                googleAuth.auth();
            }
        }
    }

    public AuthManager(@Nullable IAuthCallback iAuthCallback) {
        this.authCallback = iAuthCallback;
        this.TAG = "user模块";
    }

    public /* synthetic */ AuthManager(IAuthCallback iAuthCallback, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : iAuthCallback);
    }
}
