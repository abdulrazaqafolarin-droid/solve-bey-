package com.mathsolvenow.panda.app.network;

import com.blankj.utilcode.util.EncryptUtils;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: SignInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J7\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ7\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ7\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010!\u001a\u00020 2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130$2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0015J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u0004\u0018\u00010\r2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020'2\u0006\u0010.\u001a\u00020\u0013H\u0002¢\u0006\u0004\b/\u00100J#\u00101\u001a\u00020\r2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u00104R\u0014\u00106\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u00105R\u0014\u00107\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u00105R\u0014\u00108\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u00105R\u0014\u00109\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u00105R\u001c\u0010=\u001a\n ;*\u0004\u0018\u00010:0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010<¨\u0006>"}, d2 = {"Lcom/mathsolvenow/panda/app/network/SignInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "Lokhttp3/Request;", "request", "Lokhttp3/Request$Builder;", "builder", "", "sign", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lokhttp3/Request;Lokhttp3/Request$Builder;Ljava/lang/String;)V", "", "", "e", "(Lokhttp3/Request;)Ljava/util/Map;", "Lokhttp3/Headers;", "headers", "signParams", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/Headers;Ljava/util/Map;)Ljava/util/Map;", "a", "(Lokhttp3/Request;Ljava/util/Map;)Ljava/util/Map;", "params", "h", "(Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/HttpUrl;", "url", "c", "(Lokhttp3/HttpUrl;Ljava/util/Map;)Ljava/util/Map;", "", "g", "str", "", "i", "(Ljava/lang/String;)Z", "Lorg/json/JSONArray;", "jsonArray", CampaignEx.JSON_KEY_AD_K, "(Lorg/json/JSONArray;)Ljava/lang/String;", "element", "j", "(Ljava/lang/Object;)Z", "f", "(Ljava/util/Map;)Ljava/lang/String;", "l", "(Lokhttp3/Request;)Ljava/lang/String;", "Ljava/lang/String;", "KEY_BODY", "KEY_SIGN", "KEY_TIMESTAMP", "APP_KEY", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "Ljava/nio/charset/Charset;", "charsetUTF8", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSignInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignInterceptor.kt\ncom/mathsolvenow/panda/app/network/SignInterceptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,280:1\n1869#2,2:281\n774#2:285\n865#2,2:286\n1563#2:288\n1634#2,3:289\n32#3,2:283\n216#4,2:292\n*S KotlinDebug\n*F\n+ 1 SignInterceptor.kt\ncom/mathsolvenow/panda/app/network/SignInterceptor\n*L\n164#1:281,2\n222#1:285\n222#1:286,2\n223#1:288\n223#1:289,3\n182#1:283,2\n248#1:292,2\n*E\n"})
public final class SignInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String KEY_BODY = "body-key";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String KEY_SIGN = "sign";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String KEY_TIMESTAMP = "timestamp";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String APP_KEY = HeadInterceptorKt.APP_KEY;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Charset charsetUTF8 = Charset.forName(C.UTF8_NAME);

    public final Map<String, Object> a(Request request, Map<String, Object> signParams) {
        signParams.putAll(g(request));
        return signParams;
    }

    public final Map<String, Object> b(Headers headers, Map<String, Object> signParams) {
        Long longOrNull;
        String str = this.KEY_TIMESTAMP;
        String str2 = headers.get(str);
        signParams.put(str, Long.valueOf((str2 == null || (longOrNull = StringsKt.toLongOrNull(str2)) == null) ? 0L : longOrNull.longValue()));
        return signParams;
    }

    public final Map<String, Object> c(HttpUrl url, Map<String, Object> signParams) {
        for (String str : CollectionsKt.sorted(CollectionsKt.toList(url.queryParameterNames()))) {
            String strQueryParameter = url.queryParameter(str);
            if (strQueryParameter == null) {
                strQueryParameter = "";
            }
            signParams.put(str, strQueryParameter);
        }
        return signParams;
    }

    public final void d(Request request, Request.Builder builder, String sign) throws JSONException {
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        RequestBody requestBodyBody = request.body();
        long jLongValue = 0;
        if (requestBodyBody == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(this.KEY_SIGN, sign);
            String str = this.KEY_TIMESTAMP;
            String str2 = request.headers().get(this.KEY_TIMESTAMP);
            if (str2 != null && (longOrNull = StringsKt.toLongOrNull(str2)) != null) {
                jLongValue = longOrNull.longValue();
            }
            jSONObject.put(str, jLongValue);
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            builder.method(request.method(), RequestBody.Companion.create(string, MediaType.Companion.get("application/json")));
            return;
        }
        MediaType mediaTypeContentType = requestBodyBody.contentType();
        if (mediaTypeContentType == null || !StringsKt.contains$default(mediaTypeContentType.toString(), "json", false, 2, (Object) null)) {
            LogUtils.INSTANCE.debugInfo("okHttp", "非JSON格式的body，不添加签名到body中");
            Unit unit = Unit.INSTANCE;
            return;
        }
        String strL = l(request);
        if (StringsKt.isBlank(strL)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(this.KEY_SIGN, sign);
            String str3 = this.KEY_TIMESTAMP;
            String str4 = request.headers().get(this.KEY_TIMESTAMP);
            if (str4 != null && (longOrNull3 = StringsKt.toLongOrNull(str4)) != null) {
                jLongValue = longOrNull3.longValue();
            }
            jSONObject2.put(str3, jLongValue);
            strL = jSONObject2.toString();
            Intrinsics.checkNotNull(strL);
        } else {
            try {
                if (!i(strL)) {
                    JSONObject jSONObject3 = new JSONObject(strL);
                    jSONObject3.put(this.KEY_SIGN, sign);
                    String str5 = this.KEY_TIMESTAMP;
                    String str6 = request.headers().get(this.KEY_TIMESTAMP);
                    if (str6 != null && (longOrNull2 = StringsKt.toLongOrNull(str6)) != null) {
                        jLongValue = longOrNull2.longValue();
                    }
                    jSONObject3.put(str5, jLongValue);
                    String string2 = jSONObject3.toString();
                    Intrinsics.checkNotNull(string2);
                    strL = string2;
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("okHttp", "解析JSON失败，保持原body: " + e.getMessage());
            }
        }
        builder.method(request.method(), RequestBody.Companion.create(strL, mediaTypeContentType));
    }

    public final Map<String, Object> e(Request request) {
        MediaType mediaTypeContentType;
        Map<String, Object> mapC = c(request.url(), b(request.headers(), new LinkedHashMap()));
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody != null && (mediaTypeContentType = requestBodyBody.contentType()) != null && StringsKt.contains$default(mediaTypeContentType.toString(), "json", false, 2, (Object) null)) {
            mapC = a(request, mapC);
        }
        return MapsKt.toSortedMap(mapC);
    }

    public final String f(Map<String, Object> signParams) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Object> entry : signParams.entrySet()) {
            if (Intrinsics.areEqual(entry.getKey(), this.KEY_BODY)) {
                sb.append(entry.getValue());
                sb.append("&");
            } else {
                String key = entry.getKey();
                sb.append(((Object) key) + "=" + entry.getValue());
                sb.append("&");
            }
        }
        sb.deleteCharAt(StringsKt.getLastIndex(sb));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Map<String, Object> g(Request request) throws JSONException {
        String strL = l(request);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!StringsKt.isBlank(strL)) {
            if (i(strL)) {
                String strK = k(new JSONArray(strL));
                if (strK != null) {
                    linkedHashMap.put(this.KEY_BODY, strK);
                }
            } else {
                JSONObject jSONObject = new JSONObject(strL);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject.get(next);
                    if (!(obj instanceof JSONObject)) {
                        if (obj instanceof JSONArray) {
                            String strK2 = k((JSONArray) obj);
                            if (strK2 != null) {
                                linkedHashMap.put(next, strK2);
                            }
                        } else if (!(obj instanceof Map)) {
                            if (obj instanceof Number) {
                                linkedHashMap.put(next, Integer.valueOf(((Number) obj).intValue()));
                            } else {
                                linkedHashMap.put(next, obj);
                            }
                        }
                    }
                }
            }
        }
        return MapsKt.toSortedMap(linkedHashMap);
    }

    public final String h(String params) {
        return params + this.APP_KEY;
    }

    public final boolean i(String str) {
        return new JSONTokener(str).nextValue() instanceof JSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0086  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws JSONException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        String strH = h(f(e(request)));
        String strEncryptMD5ToString = EncryptUtils.encryptMD5ToString(strH);
        Intrinsics.checkNotNullExpressionValue(strEncryptMD5ToString, "encryptMD5ToString(...)");
        Locale locale = Locale.ROOT;
        String lowerCase = strEncryptMD5ToString.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        LogUtils.INSTANCE.debugInfo("okHttp", "需要签名的数据：" + strH + "，签名：" + lowerCase);
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.addHeader(this.KEY_SIGN, lowerCase);
        String upperCase = request.method().toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 70454:
                if (upperCase.equals("GET")) {
                    HttpUrl.Builder builderAddQueryParameter = request.url().newBuilder().addQueryParameter(this.KEY_SIGN, lowerCase);
                    String str = this.KEY_TIMESTAMP;
                    String str2 = request.headers().get(this.KEY_TIMESTAMP);
                    if (str2 == null) {
                        str2 = "";
                    }
                    builderNewBuilder.url(builderAddQueryParameter.addQueryParameter(str, str2).build());
                }
                break;
            case 79599:
                if (upperCase.equals("PUT")) {
                    d(request, builderNewBuilder, lowerCase);
                }
                break;
            case 2461856:
                if (upperCase.equals("POST")) {
                    d(request, builderNewBuilder, lowerCase);
                }
                break;
            case 75900968:
                if (upperCase.equals("PATCH")) {
                    d(request, builderNewBuilder, lowerCase);
                }
                break;
        }
        return chain.proceed(builderNewBuilder.build());
    }

    public final boolean j(Object element) {
        if (element instanceof String) {
            return false;
        }
        return StringsKt.startsWith$default(StringsKt.trim(element.toString()).toString(), "[", false, 2, (Object) null);
    }

    public final String k(JSONArray jsonArray) throws JSONException {
        if (jsonArray.length() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            arrayList.add(obj);
        }
        Object obj2 = arrayList.get(0);
        if ((obj2 instanceof JSONObject) || j(obj2)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!Intrinsics.areEqual(obj3.toString(), "null")) {
                arrayList2.add(obj3);
            }
        }
        List mutableList = CollectionsKt.toMutableList(arrayList2);
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mutableList, 10));
        for (Object objValueOf : mutableList) {
            if (objValueOf instanceof String) {
                objValueOf = StringsKt.trim(StringsKt.removeSuffix(StringsKt.removePrefix(StringsKt.trim((String) objValueOf).toString(), "\""), "\"")).toString();
            } else if (objValueOf instanceof Number) {
                objValueOf = Integer.valueOf(((Number) objValueOf).intValue());
            }
            arrayList3.add(objValueOf);
        }
        return CollectionsKt.joinToString$default(CollectionsKt.toMutableList(arrayList3), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final String l(Request request) {
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody == null) {
            return "";
        }
        Buffer buffer = new Buffer();
        requestBodyBody.writeTo(buffer);
        Charset charset = this.charsetUTF8;
        MediaType mediaTypeContentType = requestBodyBody.contentType();
        if (mediaTypeContentType != null) {
            charset = mediaTypeContentType.charset(this.charsetUTF8);
        }
        Intrinsics.checkNotNull(charset);
        return buffer.readString(charset);
    }
}
