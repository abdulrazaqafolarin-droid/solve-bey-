package com.mathsolvenow.panda.app.auth;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import com.blankj.utilcode.util.LogUtils;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.Identity;
import com.google.android.gms.auth.api.identity.SignInClient;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.mathsolvenow.panda.app.manager.LoginMethod;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GoogleAuth.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 G2\u00020\u0001:\u0001GB!\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010!\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00032\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0003H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(H\u0002¢\u0006\u0004\b+\u0010,R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0017\u0010F\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010\u001a¨\u0006H"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/GoogleAuth;", "Lcom/mathsolvenow/panda/app/auth/IAuth;", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "activityRef", "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "authCallback", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/mathsolvenow/panda/app/auth/IAuthCallback;)V", "", "auth", "()V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "intent", "onActivityResult", "(IILandroid/content/Intent;)V", "logout", "activity", "Lcom/google/android/gms/auth/api/identity/SignInClient;", "n", "(Landroid/app/Activity;)Lcom/google/android/gms/auth/api/identity/SignInClient;", "", "o", "()Ljava/lang/String;", "Lkotlin/Function0;", "signInFailed", "sendIntentFailed", CampaignEx.JSON_KEY_AD_Q, "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "failed", "u", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function0;)V", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "m", "(Landroid/app/Activity;)Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "y", "(Landroid/app/Activity;)V", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "completedTask", TtmlNode.TAG_P, "(Lcom/google/android/gms/tasks/Task;)V", "a", "Ljava/lang/ref/WeakReference;", "getActivityRef", "()Ljava/lang/ref/WeakReference;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "getAuthCallback", "()Lcom/mathsolvenow/panda/app/auth/IAuthCallback;", "c", "Lcom/google/android/gms/auth/api/identity/SignInClient;", "oneTapClient", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "googleSignInClient", "", "e", "J", "startTime", "", "f", "Z", "showOneTapUI", "g", "Ljava/lang/String;", "getThirdType", "thirdType", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleAuth implements IAuth {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final WeakReference<Activity> activityRef;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final IAuthCallback authCallback;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public SignInClient oneTapClient;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public GoogleSignInClient googleSignInClient;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long startTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean showOneTapUI = true;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String thirdType = LoginMethod.google.getMethod();

    public GoogleAuth(@Nullable WeakReference<Activity> weakReference, @Nullable IAuthCallback iAuthCallback) {
        this.activityRef = weakReference;
        this.authCallback = iAuthCallback;
    }

    public static final Unit j(final GoogleAuth googleAuth, final Activity activity) {
        googleAuth.u(activity, new Function0() { // from class: com.mathsolvenow.panda.app.auth.j
            public final Object invoke() {
                return GoogleAuth.k(this.a, activity);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit k(GoogleAuth googleAuth, Activity activity) {
        googleAuth.y(activity);
        return Unit.INSTANCE;
    }

    public static final Unit l(GoogleAuth googleAuth, Activity activity) {
        googleAuth.y(activity);
        return Unit.INSTANCE;
    }

    public static final Unit r(Activity activity, Function0 function0, BeginSignInResult beginSignInResult) {
        try {
            ActivityCompat.startIntentSenderForResult(activity, beginSignInResult.getPendingIntent().getIntentSender(), 1001, (Intent) null, 0, 0, 0, (Bundle) null);
        } catch (IntentSender.SendIntentException e) {
            Log.e(IAuthKt.TAG_GOOGLE_AUTH, "oneTapSignIn, SendIntentException, e:" + e.getLocalizedMessage());
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void s(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void t(Function0 function0, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        Log.e(IAuthKt.TAG_GOOGLE_AUTH, "oneTapSignIn, start one tap ui failed, e:" + exc.getLocalizedMessage());
        function0.invoke();
    }

    public static final Unit v(Activity activity, Function0 function0, BeginSignInResult beginSignInResult) {
        try {
            ActivityCompat.startIntentSenderForResult(activity, beginSignInResult.getPendingIntent().getIntentSender(), 1001, (Intent) null, 0, 0, 0, (Bundle) null);
        } catch (IntentSender.SendIntentException e) {
            Log.e(IAuthKt.TAG_GOOGLE_AUTH, "oneTapSignUp, SendIntentException, e:" + e.getLocalizedMessage());
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void w(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void x(Function0 function0, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "it");
        Log.e(IAuthKt.TAG_GOOGLE_AUTH, "oneTapSignUp, start one tap ui failed, e:" + exc.getLocalizedMessage());
        function0.invoke();
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    public void auth() {
        final Activity activity;
        WeakReference<Activity> activityRef = getActivityRef();
        if (activityRef == null || (activity = activityRef.get()) == null) {
            return;
        }
        this.startTime = System.currentTimeMillis();
        if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(activity.getApplicationContext()) == 0) {
            q(activity, new Function0() { // from class: com.mathsolvenow.panda.app.auth.e
                public final Object invoke() {
                    return GoogleAuth.j(this.a, activity);
                }
            }, new Function0() { // from class: com.mathsolvenow.panda.app.auth.f
                public final Object invoke() {
                    return GoogleAuth.l(this.a, activity);
                }
            });
            return;
        }
        IAuthCallback authCallback = getAuthCallback();
        if (authCallback != null) {
            authCallback.onFailed(this.startTime, this.thirdType, "google service no support", null);
        }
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
        Activity activity;
        WeakReference<Activity> activityRef = getActivityRef();
        if (activityRef == null || (activity = activityRef.get()) == null) {
            return;
        }
        n(activity).signOut();
        m(activity).signOut();
    }

    public final GoogleSignInClient m(Activity activity) {
        GoogleSignInClient googleSignInClient = this.googleSignInClient;
        if (googleSignInClient != null) {
            Intrinsics.checkNotNull(googleSignInClient);
            return googleSignInClient;
        }
        GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(o()).requestEmail().requestId().requestProfile().build();
        Intrinsics.checkNotNullExpressionValue(googleSignInOptionsBuild, "build(...)");
        GoogleSignInClient client = GoogleSignIn.getClient(activity, googleSignInOptionsBuild);
        this.googleSignInClient = client;
        Intrinsics.checkNotNull(client);
        return client;
    }

    public final SignInClient n(Activity activity) {
        SignInClient signInClient = this.oneTapClient;
        if (signInClient != null) {
            Intrinsics.checkNotNull(signInClient);
            return signInClient;
        }
        SignInClient signInClient2 = Identity.getSignInClient(activity);
        this.oneTapClient = signInClient2;
        Intrinsics.checkNotNull(signInClient2);
        return signInClient2;
    }

    public final String o() {
        return "824859577044-ba322b0u2uftp6mr950cjqd6m3kn2b5n.apps.googleusercontent.com";
    }

    @Override // com.mathsolvenow.panda.app.auth.IAuth
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent intent) {
        if (requestCode != 1001) {
            if (requestCode != 1002) {
                return;
            }
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            Intrinsics.checkNotNullExpressionValue(signedInAccountFromIntent, "getSignedInAccountFromIntent(...)");
            p(signedInAccountFromIntent);
            return;
        }
        try {
            SignInClient signInClient = this.oneTapClient;
            SignInCredential signInCredentialFromIntent = signInClient != null ? signInClient.getSignInCredentialFromIntent(intent) : null;
            String googleIdToken = signInCredentialFromIntent != null ? signInCredentialFromIntent.getGoogleIdToken() : null;
            if (googleIdToken != null) {
                IAuthCallback authCallback = getAuthCallback();
                if (authCallback != null) {
                    authCallback.onSuccess(this.startTime, this.thirdType, googleIdToken);
                    return;
                }
                return;
            }
            Log.e(IAuthKt.TAG_GOOGLE_AUTH, "No ID token");
            IAuthCallback authCallback2 = getAuthCallback();
            if (authCallback2 != null) {
                authCallback2.onFailed(this.startTime, this.thirdType, "no id token", 10002);
            }
        } catch (ApiException e) {
            Log.e(IAuthKt.TAG_GOOGLE_AUTH, "Get ID Token Exception, e:" + e.getLocalizedMessage());
            int statusCode = e.getStatusCode();
            if (statusCode == 7) {
                IAuthCallback authCallback3 = getAuthCallback();
                if (authCallback3 != null) {
                    long j = this.startTime;
                    String str = this.thirdType;
                    String message = e.getMessage();
                    authCallback3.onFailed(j, str, message == null ? "" : message, Integer.valueOf(e.getStatusCode()));
                    return;
                }
                return;
            }
            if (statusCode == 16) {
                this.showOneTapUI = false;
                IAuthCallback authCallback4 = getAuthCallback();
                if (authCallback4 != null) {
                    authCallback4.onCancel(this.startTime, this.thirdType);
                    return;
                }
                return;
            }
            IAuthCallback authCallback5 = getAuthCallback();
            if (authCallback5 != null) {
                long j2 = this.startTime;
                String str2 = this.thirdType;
                String message2 = e.getMessage();
                authCallback5.onFailed(j2, str2, message2 == null ? "" : message2, Integer.valueOf(e.getStatusCode()));
            }
        }
    }

    public final void p(Task<GoogleSignInAccount> completedTask) {
        IAuthCallback authCallback;
        try {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) completedTask.getResult(ApiException.class);
            LogUtils.d(new Object[]{IAuthKt.TAG_GOOGLE_AUTH, "handleSignInResult, account.id:" + googleSignInAccount.getId()});
            String idToken = googleSignInAccount.getIdToken();
            if (googleSignInAccount.isExpired() || idToken == null || idToken.length() == 0 || (authCallback = getAuthCallback()) == null) {
                return;
            }
            authCallback.onSuccess(this.startTime, this.thirdType, idToken);
        } catch (ApiException e) {
            Log.e(IAuthKt.TAG_GOOGLE_AUTH, "signInResult:failed code=" + e.getStatusCode() + ", errorMsg:" + e.getMessage());
            if (12501 == e.getStatusCode()) {
                IAuthCallback authCallback2 = getAuthCallback();
                if (authCallback2 != null) {
                    authCallback2.onCancel(this.startTime, this.thirdType);
                    return;
                }
                return;
            }
            IAuthCallback authCallback3 = getAuthCallback();
            if (authCallback3 != null) {
                long j = this.startTime;
                String str = this.thirdType;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                authCallback3.onFailed(j, str, message, Integer.valueOf(e.getStatusCode()));
            }
        }
    }

    public final void q(final Activity activity, final Function0<Unit> signInFailed, final Function0<Unit> sendIntentFailed) {
        BeginSignInRequest beginSignInRequestBuild = BeginSignInRequest.builder().setGoogleIdTokenRequestOptions(BeginSignInRequest.GoogleIdTokenRequestOptions.builder().setSupported(true).setServerClientId(o()).setFilterByAuthorizedAccounts(true).build()).setAutoSelectEnabled(true).build();
        Intrinsics.checkNotNullExpressionValue(beginSignInRequestBuild, "build(...)");
        Task taskBeginSignIn = n(activity).beginSignIn(beginSignInRequestBuild);
        final Function1 function1 = new Function1() { // from class: com.mathsolvenow.panda.app.auth.g
            public final Object invoke(Object obj) {
                return GoogleAuth.r(activity, sendIntentFailed, (BeginSignInResult) obj);
            }
        };
        taskBeginSignIn.addOnSuccessListener(new OnSuccessListener() { // from class: com.mathsolvenow.panda.app.auth.h
            public final void onSuccess(Object obj) {
                GoogleAuth.s(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.mathsolvenow.panda.app.auth.i
            public final void onFailure(Exception exc) {
                GoogleAuth.t(signInFailed, exc);
            }
        });
    }

    public final void u(final Activity activity, final Function0<Unit> failed) {
        BeginSignInRequest beginSignInRequestBuild = BeginSignInRequest.builder().setGoogleIdTokenRequestOptions(BeginSignInRequest.GoogleIdTokenRequestOptions.builder().setSupported(true).setServerClientId(o()).setFilterByAuthorizedAccounts(false).build()).build();
        Intrinsics.checkNotNullExpressionValue(beginSignInRequestBuild, "build(...)");
        Task taskBeginSignIn = n(activity).beginSignIn(beginSignInRequestBuild);
        final Function1 function1 = new Function1() { // from class: com.mathsolvenow.panda.app.auth.k
            public final Object invoke(Object obj) {
                return GoogleAuth.v(activity, failed, (BeginSignInResult) obj);
            }
        };
        taskBeginSignIn.addOnSuccessListener(new OnSuccessListener() { // from class: com.mathsolvenow.panda.app.auth.l
            public final void onSuccess(Object obj) {
                GoogleAuth.w(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.mathsolvenow.panda.app.auth.m
            public final void onFailure(Exception exc) {
                GoogleAuth.x(failed, exc);
            }
        });
    }

    public final void y(Activity activity) {
        Intent signInIntent = m(activity).getSignInIntent();
        Intrinsics.checkNotNullExpressionValue(signInIntent, "getSignInIntent(...)");
        activity.startActivityForResult(signInIntent, 1002);
    }
}
