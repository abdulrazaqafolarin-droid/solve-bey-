package com.mathsolvenow.panda.app.auth;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.blankj.utilcode.util.LogUtils;
import com.facebook.AccessToken;
import com.facebook.CallbackManager;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.login.LoginManager;
import com.facebook.login.LoginResult;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FacebookAuth.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bR*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/app/auth/FacebookAuth;", "Lcom/mathsolvenow/panda/app/auth/IAuth;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activityRef", "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "authCallback", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/mathsolvenow/panda/app/auth/IAuthCallback;)V", "", "auth", "()V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "onActivityResult", "(IILandroid/content/Intent;)V", "logout", "a", "Ljava/lang/ref/WeakReference;", "getActivityRef", "()Ljava/lang/ref/WeakReference;", "setActivityRef", "(Ljava/lang/ref/WeakReference;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "getAuthCallback", "()Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "Lcom/facebook/CallbackManager;", "c", "Lcom/facebook/CallbackManager;", "callbackManager", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getThirdType", "()Ljava/lang/String;", "thirdType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacebookAuth implements IAuth {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public WeakReference<Activity> activityRef;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final IAuthCallback authCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public CallbackManager callbackManager = CallbackManager.Factory.create();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String thirdType = LoginMethod.facebook.getMethod();

    public FacebookAuth(@Nullable WeakReference<Activity> weakReference, @Nullable IAuthCallback iAuthCallback) {
        this.activityRef = weakReference;
        this.authCallback = iAuthCallback;
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    public void auth() {
        Activity activity;
        WeakReference<Activity> activityRef = getActivityRef();
        if (activityRef == null || (activity = activityRef.get()) == null) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        LoginManager.Companion companion = LoginManager.Companion;
        companion.getInstance().registerCallback(this.callbackManager, new FacebookCallback<LoginResult>() { // from class: com.mathsolvenow.panda.app.auth.FacebookAuth.auth.1
            public void onCancel() {
                LogUtils.d(new Object[]{IAuthKt.TAG_FB_AUTH, "Facebook auth onCancel"});
                IAuthCallback authCallback = FacebookAuth.this.getAuthCallback();
                if (authCallback != null) {
                    authCallback.onCancel(jCurrentTimeMillis, FacebookAuth.this.getThirdType());
                }
            }

            public void onError(FacebookException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Log.e(IAuthKt.TAG_FB_AUTH, "Facebook auth onError, " + error);
                IAuthCallback authCallback = FacebookAuth.this.getAuthCallback();
                if (authCallback != null) {
                    long j = jCurrentTimeMillis;
                    String thirdType = FacebookAuth.this.getThirdType();
                    String message = error.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    authCallback.onFailed(j, thirdType, message, null);
                }
                if ((error instanceof FacebookAuthorizationException) && AccessToken.Companion.getCurrentAccessToken() != null) {
                    LoginManager.Companion.getInstance().logOut();
                }
                if (FacebookAuth.this.callbackManager != null) {
                    LoginManager.Companion.getInstance().unregisterCallback(FacebookAuth.this.callbackManager);
                }
            }

            public void onSuccess(LoginResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                LogUtils.d(new Object[]{IAuthKt.TAG_FB_AUTH, "Facebook auth onSuccess"});
                WeakReference<Activity> activityRef2 = FacebookAuth.this.getActivityRef();
                if ((activityRef2 != null ? activityRef2.get() : null) == null) {
                    return;
                }
                String token = result.getAccessToken().getToken();
                if (token.length() == 0) {
                    IAuthCallback authCallback = FacebookAuth.this.getAuthCallback();
                    if (authCallback != null) {
                        authCallback.onFailed(jCurrentTimeMillis, FacebookAuth.this.getThirdType(), "token null", null);
                        return;
                    }
                    return;
                }
                IAuthCallback authCallback2 = FacebookAuth.this.getAuthCallback();
                if (authCallback2 != null) {
                    authCallback2.onSuccess(jCurrentTimeMillis, FacebookAuth.this.getThirdType(), token);
                }
            }
        });
        companion.getInstance().logInWithReadPermissions(activity, IAuthKt.getFbReadPermissionNeeds());
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    @Nullable
    public WeakReference<Activity> getActivityRef() {
        return this.activityRef;
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    @Nullable
    public IAuthCallback getAuthCallback() {
        return this.authCallback;
    }

    @NotNull
    public final String getThirdType() {
        return this.thirdType;
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    public void logout() {
        try {
            LoginManager.Companion.getInstance().logOut();
        } catch (Exception e) {
            Log.e(IAuthKt.TAG_FB_AUTH, "logout exp:" + e);
        }
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        CallbackManager callbackManager = this.callbackManager;
        if (callbackManager != null) {
            callbackManager.onActivityResult(requestCode, resultCode, intent);
        }
    }

    public void setActivityRef(@Nullable WeakReference<Activity> weakReference) {
        this.activityRef = weakReference;
    }
}
