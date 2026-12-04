package com.mathsolvenow.libbaseimpl.network;

import com.google.gson.Gson;
import com.mathsolvenow.libbaseimpl.network.TokenOutInterceptor;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TokenOutInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/libbaseimpl/network/TokenOutInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "libbaseimpl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TokenOutInterceptor implements Interceptor {

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gson = LazyKt.lazy(new Function0() { // from class: s0.a
        public final Object invoke() {
            return TokenOutInterceptor.gson_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$0() {
        return new Gson();
    }

    @NotNull
    public final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Response responseProceed = chain.proceed(chain.request());
        if (responseProceed.body() != null) {
            ResponseBody responseBodyBody = responseProceed.body();
            Intrinsics.checkNotNull(responseBodyBody);
            if (responseBodyBody.contentType() != null) {
                ResponseBody responseBodyBody2 = responseProceed.body();
                Intrinsics.checkNotNull(responseBodyBody2);
                MediaType mediaTypeContentType = responseBodyBody2.contentType();
                ResponseBody responseBodyBody3 = responseProceed.body();
                Intrinsics.checkNotNull(responseBodyBody3);
                Response responseBuild = responseProceed.newBuilder().body(ResponseBody.create(mediaTypeContentType, responseBodyBody3.string())).build();
                Intrinsics.checkNotNull(responseBuild);
                return responseBuild;
            }
        }
        Intrinsics.checkNotNull(responseProceed);
        return responseProceed;
    }
}
