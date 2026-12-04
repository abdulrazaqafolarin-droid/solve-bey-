package com.mathsolvenow.panda.app.network;

import com.adjust.sdk.Adjust;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HeadInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/app/network/HeadInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeadInterceptor implements Interceptor {
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.addHeader("system", "Android").build();
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo != null) {
            builderNewBuilder.addHeader("deviceId", userInfo.getUserId()).build();
        }
        String adid = Adjust.getAdid();
        if (adid != null) {
            builderNewBuilder.addHeader("adid", adid).build();
        }
        builderNewBuilder.addHeader(FlashcardsHeaders.APP_VERSION, BuildConfig.VERSION_NAME).build();
        builderNewBuilder.addHeader("packageName", BuildConfig.APPLICATION_ID).build();
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis);
        builderNewBuilder.addHeader("timestamp", sb.toString()).build();
        return chain.proceed(builderNewBuilder.build());
    }
}
