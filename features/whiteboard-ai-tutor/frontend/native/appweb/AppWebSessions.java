package com.mathsolvenow.panda.ui.appweb;

import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebStorage;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.webkit.Profile;
import androidx.webkit.ProfileStore;
import androidx.webkit.WebStorageCompat;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.auth.AppAccountSession;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppWebSessions.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\u0003J-\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u000b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/AppWebSessions;", "", "<init>", "()V", "", "currentUid", "()Ljava/lang/String;", "uid", "", "isCurrentUser", "(Ljava/lang/String;)Z", "", "observeSignOut", "Landroid/webkit/WebView;", "webView", "Lkotlin/Function0;", "onReady", "prepare", "(Landroid/webkit/WebView;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z", "onSignedOut", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)V", "Landroidx/webkit/Profile;", "profile", "f", "(Landroidx/webkit/Profile;)V", "i", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Z", "onDone", "l", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlinx/coroutines/Job;", "a", "Lkotlinx/coroutines/Job;", "signOutJob", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppWebSessions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppWebSessions.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebSessions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,175:1\n1#2:176\n1869#3,2:177\n*S KotlinDebug\n*F\n+ 1 AppWebSessions.kt\ncom/mathsolvenow/panda/ui/appweb/AppWebSessions\n*L\n111#1:177,2\n*E\n"})
public final class AppWebSessions {

    @NotNull
    public static final AppWebSessions INSTANCE = new AppWebSessions();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static Job signOutJob;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.AppWebSessions$observeSignOut$1, reason: invalid class name */
    /* JADX INFO: compiled from: AppWebSessions.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebSessions$observeSignOut$1", f = "AppWebSessions.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
                FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebSessions.observeSignOut.1.1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                        if (userEvent instanceof UserEvent.LogoutSuccess) {
                            AppWebSessions.INSTANCE.onSignedOut();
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

    public static final Unit h() {
        LogUtils.INSTANCE.debugInfo("AppWebSessions", "shared profile wiped on sign out");
        return Unit.INSTANCE;
    }

    public static final Unit j(IPreferences iPreferences, String str, Function0 function0) {
        iPreferences.putString("app_web_shared_profile_owner", str);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void m(Function0 function0) {
        function0.invoke();
    }

    public static final void n(Function0 function0, Boolean bool) {
        CookieManager.getInstance().flush();
        function0.invoke();
    }

    @Nullable
    public final String currentUid() {
        return AppAccountSession.INSTANCE.currentUid();
    }

    public final void f(Profile profile) {
        if (WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
            WebStorage webStorage = profile.getWebStorage();
            Intrinsics.checkNotNullExpressionValue(webStorage, "getWebStorage(...)");
            if (WebViewFeature.isFeatureSupported("DELETE_BROWSING_DATA")) {
                WebStorageCompat.deleteBrowsingData(webStorage, new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.v1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AppWebSessions.g();
                    }
                });
                return;
            }
            CookieManager cookieManager = profile.getCookieManager();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getCookieManager(...)");
            cookieManager.removeAllCookies(null);
            cookieManager.flush();
            webStorage.deleteAllData();
        }
    }

    public final boolean i(String uid, final Function0<Unit> onReady) throws NoSuchAlgorithmException {
        final IPreferences global = Preferences.INSTANCE.getGlobal();
        global.putBoolean("app_web_shared_profile_used", true);
        AppWebSessionPolicy appWebSessionPolicy = AppWebSessionPolicy.INSTANCE;
        final String strAccountKey = appWebSessionPolicy.accountKey(uid);
        if (!appWebSessionPolicy.shouldWipeSharedProfile(global.getString("app_web_shared_profile_owner", null), strAccountKey)) {
            onReady.invoke();
            return true;
        }
        LogUtils.INSTANCE.debugInfo("AppWebSessions", "shared profile owner changed, wipe before load");
        try {
            l(new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.s1
                public final Object invoke() {
                    return AppWebSessions.j(global, strAccountKey, onReady);
                }
            });
            return true;
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebSessions", "wipe shared profile failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
    }

    public final boolean isCurrentUser(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return AppAccountSession.INSTANCE.isCurrentUser(uid);
    }

    public final void k(String currentUid) {
        boolean zDeleteProfile;
        Profile profile;
        if (WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
            ProfileStore profileStore = ProfileStore.getInstance();
            Intrinsics.checkNotNullExpressionValue(profileStore, "getInstance(...)");
            AppWebSessionPolicy appWebSessionPolicy = AppWebSessionPolicy.INSTANCE;
            List allProfileNames = profileStore.getAllProfileNames();
            Intrinsics.checkNotNullExpressionValue(allProfileNames, "getAllProfileNames(...)");
            for (String str : appWebSessionPolicy.staleProfiles(allProfileNames, currentUid)) {
                try {
                    zDeleteProfile = profileStore.deleteProfile(str);
                } catch (IllegalStateException unused) {
                    zDeleteProfile = false;
                }
                if (!zDeleteProfile && (profile = profileStore.getProfile(str)) != null) {
                    INSTANCE.f(profile);
                }
                LogUtils.INSTANCE.debugInfo("AppWebSessions", "stale profile handled, deleted=" + zDeleteProfile);
            }
        }
    }

    public final void l(final Function0<Unit> onDone) {
        WebStorage webStorage = WebStorage.getInstance();
        if (WebViewFeature.isFeatureSupported("DELETE_BROWSING_DATA")) {
            WebStorageCompat.deleteBrowsingDataForSite(webStorage, AppWebUrls.TRUSTED_SITE, new Runnable() { // from class: com.mathsolvenow.panda.ui.appweb.t1
                @Override // java.lang.Runnable
                public final void run() {
                    AppWebSessions.m(onDone);
                }
            });
        } else {
            webStorage.deleteAllData();
            CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.mathsolvenow.panda.ui.appweb.u1
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    AppWebSessions.n(onDone, (Boolean) obj);
                }
            });
        }
    }

    @MainThread
    public final void observeSignOut() {
        if (signOutJob != null) {
            return;
        }
        signOutJob = BuildersKt.launch$default(CoroutineScopeKt.MainScope(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @MainThread
    public final void onSignedOut() {
        AppHomePrefetcher.INSTANCE.reset();
        IPreferences global = Preferences.INSTANCE.getGlobal();
        try {
            if (global.getBoolean("app_web_profiles_used", false)) {
                k(null);
            }
            if (global.getBoolean("app_web_shared_profile_used", false)) {
                l(new Function0() { // from class: com.mathsolvenow.panda.ui.appweb.r1
                    public final Object invoke() {
                        return AppWebSessions.h();
                    }
                });
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebSessions", "clear on sign out failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        global.remove("app_web_shared_profile_owner");
    }

    @MainThread
    public final boolean prepare(@NotNull WebView webView, @NotNull String uid, @NotNull Function0<Unit> onReady) {
        Object obj;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        if (StringsKt.isBlank(uid)) {
            return false;
        }
        if (!WebViewFeature.isFeatureSupported("MULTI_PROFILE")) {
            return i(uid, onReady);
        }
        try {
            Preferences.INSTANCE.getGlobal().putBoolean("app_web_profiles_used", true);
            WebViewCompat.setProfile(webView, AppWebSessionPolicy.INSTANCE.profileName(uid));
            try {
                Result.Companion companion = Result.Companion;
                k(uid);
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                LogUtils.INSTANCE.warnInfo("AppWebSessions", "remove stale profiles failed: " + th2.getMessage());
            }
            onReady.invoke();
            return true;
        } catch (Exception e) {
            LogUtils.INSTANCE.warnInfo("AppWebSessions", "setProfile failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
    }

    public static final void g() {
    }
}
