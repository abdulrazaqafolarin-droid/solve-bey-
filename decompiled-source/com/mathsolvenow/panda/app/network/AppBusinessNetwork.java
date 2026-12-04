package com.mathsolvenow.panda.app.network;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.auth.AppAccountSession;
import com.mathsolvenow.panda.app.auth.IdTokenResult;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.web.enhance.business.BusinessHttpAuthException;
import com.mathsolvenow.web.enhance.business.BusinessHttpIdentity;
import com.mathsolvenow.web.enhance.business.ServiceAuthenticationInterceptor;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppBusinessNetwork.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010'\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/app/network/AppBusinessNetwork;", "", "<init>", "()V", "Lokhttp3/Interceptor;", "interceptor", "", "headersForWeb", "legacy", "(Lokhttp3/Interceptor;Z)Lokhttp3/Interceptor;", "logging", "(Lokhttp3/Interceptor;)Lokhttp3/Interceptor;", "Lokhttp3/Request;", "request", "", "uid", "Lkotlin/Function0;", "current", "force", "l", "(Lokhttp3/Request;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Z)Lokhttp3/Request;", "Lokhttp3/HttpUrl;", "url", "n", "(Lokhttp3/HttpUrl;)Z", "o", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "s", "(Lokhttp3/HttpUrl;Lokhttp3/HttpUrl;)Z", "Lokhttp3/OkHttpClient;", "Lkotlin/Lazy;", "getClient", "()Lokhttp3/OkHttpClient;", "client", "Lcom/mathsolvenow/web/enhance/business/ServiceAuthenticationInterceptor;", "Lcom/mathsolvenow/web/enhance/business/ServiceAuthenticationInterceptor;", "getAuthentication", "()Lcom/mathsolvenow/web/enhance/business/ServiceAuthenticationInterceptor;", "authentication", "Lcom/mathsolvenow/panda/app/network/LearningServicePolicy;", TtmlNode.TAG_P, "()Lcom/mathsolvenow/panda/app/network/LearningServicePolicy;", "services", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBusinessNetwork.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBusinessNetwork.kt\ncom/mathsolvenow/panda/app/network/AppBusinessNetwork\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,92:1\n216#2,2:93\n*S KotlinDebug\n*F\n+ 1 AppBusinessNetwork.kt\ncom/mathsolvenow/panda/app/network/AppBusinessNetwork\n*L\n81#1:93,2\n*E\n"})
public final class AppBusinessNetwork {

    @NotNull
    public static final AppBusinessNetwork INSTANCE;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Lazy client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ServiceAuthenticationInterceptor authentication;

    static {
        AppBusinessNetwork appBusinessNetwork = new AppBusinessNetwork();
        INSTANCE = appBusinessNetwork;
        client = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.e
            public final Object invoke() {
                return AppBusinessNetwork.m();
            }
        });
        authentication = new ServiceAuthenticationInterceptor(new AppBusinessNetwork$authentication$1(appBusinessNetwork), new Function0() { // from class: com.mathsolvenow.panda.app.network.f
            public final Object invoke() {
                return AppBusinessNetwork.h();
            }
        }, new Function3() { // from class: com.mathsolvenow.panda.app.network.g
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AppBusinessNetwork.j((Request) obj, (BusinessHttpIdentity) obj2, ((Boolean) obj3).booleanValue());
            }
        }, new Function1() { // from class: com.mathsolvenow.panda.app.network.h
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AppBusinessNetwork.k((Response) obj));
            }
        });
    }

    public static final BusinessHttpIdentity h() throws BusinessHttpAuthException {
        final String strCurrentUid = AppAccountSession.INSTANCE.currentUid();
        if (strCurrentUid != null) {
            return new BusinessHttpIdentity(strCurrentUid, new Function0() { // from class: com.mathsolvenow.panda.app.network.i
                public final Object invoke() {
                    return Boolean.valueOf(AppBusinessNetwork.i(strCurrentUid));
                }
            });
        }
        throw new BusinessHttpAuthException("NOT_LOGGED_IN");
    }

    public static final boolean i(String str) {
        return AppAccountSession.INSTANCE.isCurrentUser(str);
    }

    public static final Request j(Request request, BusinessHttpIdentity businessHttpIdentity, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(businessHttpIdentity, "account");
        return INSTANCE.l(request, businessHttpIdentity.getUid(), businessHttpIdentity.getCurrent(), z);
    }

    public static final boolean k(Response response) {
        Object obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.code() == 401) {
            return true;
        }
        if (INSTANCE.o(response.request().url())) {
            String strHeader$default = Response.header$default(response, "Content-Type", (String) null, 2, (Object) null);
            if (strHeader$default == null) {
                strHeader$default = "";
            }
            if (StringsKt.contains$default(strHeader$default, "json", false, 2, (Object) null)) {
                try {
                    Result.Companion companion = Result.Companion;
                    JsonElement jsonElement = JsonParser.parseString(response.peekBody(65536L).string()).getAsJsonObject().get("code");
                    obj = Result.constructor-impl(Boolean.valueOf(jsonElement != null && jsonElement.getAsInt() == 401));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                Boolean bool = Boolean.FALSE;
                if (Result.isFailure-impl(obj)) {
                    obj = bool;
                }
                if (((Boolean) obj).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static /* synthetic */ Interceptor legacy$default(AppBusinessNetwork appBusinessNetwork, Interceptor interceptor, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return appBusinessNetwork.legacy(interceptor, z);
    }

    public static final OkHttpClient m() {
        return NetworkApi.Companion.getINSTANCE().getOkHttpClient().newBuilder().followRedirects(false).followSslRedirects(false).cookieJar(CookieJar.NO_COOKIES).readTimeout(60L, TimeUnit.SECONDS).build();
    }

    public static final Response q(boolean z, Interceptor interceptor, Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        return ((request.tag(BusinessHttpIdentity.class) == null || (z && INSTANCE.s(request.url(), HttpUrl.Companion.get(AppUrlConfig.INSTANCE.getBASE_API_URL())))) && !INSTANCE.n(request.url())) ? interceptor.intercept(chain) : chain.proceed(chain.request());
    }

    public static final Response r(Interceptor interceptor, Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (chain.request().tag(BusinessHttpIdentity.class) == null && !INSTANCE.n(chain.request().url())) {
            return interceptor.intercept(chain);
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(chain.request());
            LogUtils.INSTANCE.debugInfo("BusinessHttp", chain.request().method() + " http=" + responseProceed.code() + " elapsedMs=" + ((System.nanoTime() - jNanoTime) / ((long) 1000000)));
            return responseProceed;
        } catch (IOException e) {
            LogUtils.INSTANCE.debugInfo("BusinessHttp", chain.request().method() + " failed=" + e.getClass().getSimpleName());
            throw e;
        }
    }

    @NotNull
    public final ServiceAuthenticationInterceptor getAuthentication() {
        return authentication;
    }

    @NotNull
    public final OkHttpClient getClient() {
        return (OkHttpClient) client.getValue();
    }

    public final Request l(Request request, String uid, Function0<Boolean> current, boolean force) throws BusinessHttpAuthException {
        if (!((Boolean) current.invoke()).booleanValue()) {
            throw new BusinessHttpAuthException("SESSION_EXPIRED");
        }
        Object objRunBlocking$default = BuildersKt.runBlocking$default((CoroutineContext) null, new AppBusinessNetwork$authorized$token$1(uid, force, null), 1, (Object) null);
        IdTokenResult.Success success = objRunBlocking$default instanceof IdTokenResult.Success ? (IdTokenResult.Success) objRunBlocking$default : null;
        if (success == null) {
            throw new BusinessHttpAuthException("AUTH_UNAVAILABLE");
        }
        if (!((Boolean) current.invoke()).booleanValue()) {
            throw new BusinessHttpAuthException("SESSION_EXPIRED");
        }
        Request.Builder builderHeader = request.newBuilder().header(FlashcardsHeaders.AUTHORIZATION, "Bearer " + success.getToken());
        for (Map.Entry<String, String> entry : p().headers(request.url(), uid, BuildConfig.VERSION_NAME, LanguageUtil.INSTANCE.getLanguage()).entrySet()) {
            builderHeader.header(entry.getKey(), entry.getValue());
        }
        return builderHeader.build();
    }

    @NotNull
    public final Interceptor legacy(@NotNull final Interceptor interceptor, final boolean headersForWeb) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        return new Interceptor() { // from class: com.mathsolvenow.panda.app.network.d
            public final Response intercept(Interceptor.Chain chain) {
                return AppBusinessNetwork.q(headersForWeb, interceptor, chain);
            }
        };
    }

    @NotNull
    public final Interceptor logging(@NotNull final Interceptor legacy) {
        Intrinsics.checkNotNullParameter(legacy, "legacy");
        return new Interceptor() { // from class: com.mathsolvenow.panda.app.network.c
            public final Response intercept(Interceptor.Chain chain) {
                return AppBusinessNetwork.r(legacy, chain);
            }
        };
    }

    public final boolean n(HttpUrl url) {
        return p().matches(url);
    }

    public final boolean o(HttpUrl url) {
        return p().flashcards(url);
    }

    public final LearningServicePolicy p() {
        AppUrlConfig appUrlConfig = AppUrlConfig.INSTANCE;
        return new LearningServicePolicy(appUrlConfig.getPURCHASE_INFO_API_URL(), appUrlConfig.getFLASHCARDS_API_URL(), Intrinsics.areEqual(appUrlConfig.getFLASHCARDS_API_URL(), AppUrlConfig.FLASHCARDS_API_URL_DEV) ? "test" : "prod");
    }

    public final boolean s(HttpUrl a, HttpUrl b) {
        return Intrinsics.areEqual(a.scheme(), b.scheme()) && Intrinsics.areEqual(a.host(), b.host()) && a.port() == b.port();
    }
}
