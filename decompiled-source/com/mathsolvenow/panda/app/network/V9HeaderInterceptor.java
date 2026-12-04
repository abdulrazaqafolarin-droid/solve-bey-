package com.mathsolvenow.panda.app.network;

import com.adjust.sdk.Adjust;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.ui.detail.v9.render.route.RenderProtocol;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: V9HeaderInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/mathsolvenow/panda/app/network/V9HeaderInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "", "a", "()Ljava/lang/String;", "Lokhttp3/RequestBody;", TtmlNode.TAG_BODY, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/RequestBody;)Ljava/lang/String;", "Lokhttp3/FormBody;", "c", "(Lokhttp3/FormBody;)Ljava/lang/String;", "Lokhttp3/MultipartBody;", "e", "(Lokhttp3/MultipartBody;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nV9HeaderInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 V9HeaderInterceptor.kt\ncom/mathsolvenow/panda/app/network/V9HeaderInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1#2:169\n1869#3,2:170\n*S KotlinDebug\n*F\n+ 1 V9HeaderInterceptor.kt\ncom/mathsolvenow/panda/app/network/V9HeaderInterceptor\n*L\n141#1:170,2\n*E\n"})
public final class V9HeaderInterceptor implements Interceptor {
    public final String a() {
        return RenderProtocol.INSTANCE.stripExperimentalTags(ABTest.INSTANCE.getABTestParams());
    }

    public final String b(RequestBody body) {
        String strE;
        try {
            if (body instanceof FormBody) {
                strE = c((FormBody) body);
            } else {
                strE = body instanceof MultipartBody ? e((MultipartBody) body) : d(body);
            }
        } catch (Exception unused) {
            strE = null;
        }
        if (strE == null || StringsKt.isBlank(strE)) {
            return null;
        }
        return strE;
    }

    public final String c(FormBody body) {
        int size = body.size();
        for (int i = 0; i < size; i++) {
            if (Intrinsics.areEqual(body.name(i), "experimental")) {
                return body.value(i);
            }
        }
        return null;
    }

    public final String d(RequestBody body) {
        if (body == null) {
            return null;
        }
        MediaType mediaTypeContentType = body.contentType();
        String string = mediaTypeContentType != null ? mediaTypeContentType.toString() : null;
        if (string == null) {
            string = "";
        }
        if (!StringsKt.contains(string, "json", true)) {
            return null;
        }
        Buffer buffer = new Buffer();
        body.writeTo(buffer);
        return new JSONObject(buffer.readUtf8()).optString("experimental");
    }

    public final String e(MultipartBody body) {
        for (MultipartBody.Part part : body.parts()) {
            Headers headers = part.headers();
            String str = headers != null ? headers.get("Content-Disposition") : null;
            if (str == null) {
                str = "";
            }
            if (StringsKt.contains$default(str, "name=\"experimental\"", false, 2, (Object) null)) {
                Buffer buffer = new Buffer();
                part.body().writeTo(buffer);
                return buffer.readUtf8();
            }
        }
        return null;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        String userId;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.addHeader("system", "Android");
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        if (userInfo != null) {
            builderNewBuilder.addHeader("deviceId", userInfo.getUserId());
        }
        String adid = Adjust.getAdid();
        if (adid != null) {
            builderNewBuilder.addHeader("adid", adid);
        }
        builderNewBuilder.addHeader(FlashcardsHeaders.APP_VERSION, BuildConfig.VERSION_NAME);
        builderNewBuilder.addHeader("packageName", BuildConfig.APPLICATION_ID);
        String strValueOf = String.valueOf(System.currentTimeMillis());
        builderNewBuilder.addHeader("timestamp", strValueOf);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        builderNewBuilder.addHeader("x-solvely-request-id", string);
        builderNewBuilder.addHeader("x-solvely-request-time", strValueOf);
        builderNewBuilder.addHeader("x-solvely-language", LanguageUtil.INSTANCE.getLanguage());
        builderNewBuilder.addHeader("x-solvely-platform", "android");
        builderNewBuilder.addHeader("x-solvely-app-version", BuildConfig.VERSION_NAME);
        IUserInfoProvider userInfo2 = userManager.getUserInfo();
        if (userInfo2 == null || (userId = userInfo2.getUserId()) == null) {
            userId = "";
        }
        builderNewBuilder.addHeader("x-solvely-device-id", userId);
        builderNewBuilder.addHeader("x-solvely-user-global-label", V9HeaderInterceptorKt.USER_GLOBAL_LABEL);
        String strHeader = request.header("experimental");
        if (strHeader == null || strHeader.length() == 0) {
            String strB = b(request.body());
            if (strB == null) {
                strB = a();
            }
            if (strB.length() > 0) {
                builderNewBuilder.header("experimental", strB);
            }
        }
        builderNewBuilder.addHeader("x-solvely-user-group-label", V9HeaderInterceptorKt.USER_GROUP_LABEL);
        builderNewBuilder.addHeader("x-solvely-system", "Android");
        builderNewBuilder.addHeader("x-solvely-installationTimestamp", CacheUtil.INSTANCE.getFirstInstallTime());
        return chain.proceed(builderNewBuilder.build());
    }
}
