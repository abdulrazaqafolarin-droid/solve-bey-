package com.mathsolvenow.web.enhance.business;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ServiceAuthenticationInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B_\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u001e\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR,\u0010\u000b\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/web/enhance/business/ServiceAuthenticationInterceptor;", "Lokhttp3/Interceptor;", "Lkotlin/Function1;", "Lokhttp3/HttpUrl;", "", "matches", "Lkotlin/Function0;", "Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;", "identity", "Lkotlin/Function3;", "Lokhttp3/Request;", "authorize", "Lokhttp3/Response;", "unauthorized", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;)V", "Lokhttp3/Interceptor$Chain;", "chain", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "account", "", "c", "(Lcom/mathsolvenow/web/enhance/business/BusinessHttpIdentity;)V", "a", "Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "web-enhance-business_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nServiceAuthenticationInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceAuthenticationInterceptor.kt\ncom/mathsolvenow/web/enhance/business/ServiceAuthenticationInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
public final class ServiceAuthenticationInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<HttpUrl, Boolean> matches;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<BusinessHttpIdentity> identity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function3<Request, BusinessHttpIdentity, Boolean, Request> authorize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Response, Boolean> unauthorized;

    public ServiceAuthenticationInterceptor(@NotNull Function1<? super HttpUrl, Boolean> function1, @NotNull Function0<BusinessHttpIdentity> function0, @NotNull Function3<? super Request, ? super BusinessHttpIdentity, ? super Boolean, Request> function3, @NotNull Function1<? super Response, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function1, "matches");
        Intrinsics.checkNotNullParameter(function0, "identity");
        Intrinsics.checkNotNullParameter(function3, "authorize");
        Intrinsics.checkNotNullParameter(function2, "unauthorized");
        this.matches = function1;
        this.identity = function0;
        this.authorize = function3;
        this.unauthorized = function2;
    }

    public static final boolean b(Response response) {
        Intrinsics.checkNotNullParameter(response, "it");
        return response.code() == 401;
    }

    public final void c(BusinessHttpIdentity account) throws BusinessHttpAuthException {
        if (!((Boolean) account.getCurrent().invoke()).booleanValue()) {
            throw new BusinessHttpAuthException("SESSION_EXPIRED");
        }
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws BusinessHttpAuthException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        BusinessHttpIdentity businessHttpIdentity = (BusinessHttpIdentity) request.tag(BusinessHttpIdentity.class);
        if (businessHttpIdentity != null) {
            c(businessHttpIdentity);
        }
        if (!((Boolean) this.matches.invoke(request.url())).booleanValue()) {
            return chain.proceed(request);
        }
        BusinessHttpIdentity businessHttpIdentity2 = (BusinessHttpIdentity) request.tag(BusinessHttpIdentity.class);
        if (businessHttpIdentity2 == null) {
            businessHttpIdentity2 = (BusinessHttpIdentity) this.identity.invoke();
        }
        c(businessHttpIdentity2);
        Response responseProceed = chain.proceed((Request) this.authorize.invoke(request, businessHttpIdentity2, Boolean.FALSE));
        if (!((Boolean) this.unauthorized.invoke(responseProceed)).booleanValue()) {
            return responseProceed;
        }
        responseProceed.close();
        c(businessHttpIdentity2);
        return chain.proceed((Request) this.authorize.invoke(request, businessHttpIdentity2, Boolean.TRUE));
    }

    public /* synthetic */ ServiceAuthenticationInterceptor(Function1 function1, Function0 function0, Function3 function3, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function0, function3, (i & 8) != 0 ? new Function1() { // from class: com.mathsolvenow.web.enhance.business.c
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ServiceAuthenticationInterceptor.b((Response) obj));
            }
        } : function2);
    }
}
