package com.mathsolvenow.web.network;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Authenticator;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NativeResourceProxy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u000278B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0013\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010'R\"\u0010.\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0006\u0012\u0004\u0018\u00010+0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00105\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/mathsolvenow/web/network/NativeResourceProxy;", "Ljava/io/Closeable;", "Lcom/mathsolvenow/web/network/NativeNetworkConfig;", "config", "Lokhttp3/OkHttpClient;", "client", "<init>", "(Lcom/mathsolvenow/web/network/NativeNetworkConfig;Lokhttp3/OkHttpClient;)V", "(Lcom/mathsolvenow/web/network/NativeNetworkConfig;)V", "Lcom/mathsolvenow/web/network/NativeResourceRequest;", "request", "Lcom/mathsolvenow/web/network/NativeResourceResponse;", "intercept", "(Lcom/mathsolvenow/web/network/NativeResourceRequest;)Lcom/mathsolvenow/web/network/NativeResourceResponse;", "", "cancelForNavigation", "()V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "", "dispose", "c", "(Z)V", "Lokhttp3/HttpUrl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/mathsolvenow/web/network/NativeResourceRequest;)Lokhttp3/HttpUrl;", "url", "", "e", "(Lokhttp3/HttpUrl;)Ljava/lang/String;", "a", "Lcom/mathsolvenow/web/network/NativeNetworkConfig;", "Lokhttp3/OkHttpClient;", "transport", "", "Ljava/util/Set;", "allowedOrigins", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "allowedPrefixes", "", "Ljava/lang/Object;", "lock", "", "Lokhttp3/Call;", "Ljava/io/InputStream;", "f", "Ljava/util/Map;", "active", "", "g", "J", "generation", "h", "Z", "disposed", "i", "ResponseStream", "Companion", "web-network_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNativeResourceProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeResourceProxy.kt\ncom/mathsolvenow/web/network/NativeResourceProxy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,225:1\n1611#2,9:226\n1863#2:235\n1864#2:238\n1620#2:239\n774#2:240\n865#2,2:241\n1246#2,4:254\n1863#2,2:258\n1755#2,3:262\n2632#2,3:265\n1#3:236\n1#3:237\n216#4,2:243\n487#5,7:245\n462#5:252\n412#5:253\n1088#6,2:260\n*S KotlinDebug\n*F\n+ 1 NativeResourceProxy.kt\ncom/mathsolvenow/web/network/NativeResourceProxy\n*L\n71#1:226,9\n71#1:235\n71#1:238\n71#1:239\n77#1:240\n77#1:241,2\n132#1:254,4\n152#1:258,2\n166#1:262,3\n171#1:265,3\n71#1:237\n90#1:243,2\n130#1:245,7\n132#1:252\n132#1:253\n165#1:260,2\n*E\n"})
public final class NativeResourceProxy implements Closeable {

    @Deprecated
    public static final int MAX_ACTIVE_REQUESTS = 16;

    @NotNull
    public static final Set<String> j = SetsKt.setOf(new String[]{"authorization", "proxy-authorization", "cookie", "range", "if-range", "x-api-key", "x-auth-token"});

    @NotNull
    public static final Set<String> k = SetsKt.setOf(new String[]{"accept", "accept-language", "user-agent", TtmlNode.ATTR_TTS_ORIGIN});

    @NotNull
    public static final Set<String> l = SetsKt.setOf(new String[]{"set-cookie", "set-cookie2", "connection", "transfer-encoding"});

    @NotNull
    public static final Set<String> m = SetsKt.setOf(new String[]{"js", "mjs", "css", "png", "jpg", "jpeg", "gif", "webp", "avif", "svg", "ico", "woff", "woff2", "ttf", "otf"});

    @NotNull
    public static final Set<String> n = SetsKt.setOf(new String[]{"application/javascript", "text/javascript", "application/x-javascript", "text/css", "image/png", "image/jpeg", "image/gif", "image/webp", "image/avif", "image/svg+xml", "image/x-icon", "image/vnd.microsoft.icon", "font/woff", "font/woff2", "font/ttf", "font/otf", "application/font-woff", "application/vnd.ms-fontobject"});

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final NativeNetworkConfig config;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient transport;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<String> allowedOrigins;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<String> allowedPrefixes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<Call, InputStream> active;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long generation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean disposed;

    /* JADX WARN: Code duplicated, block: B:23:0x00af  */
    public NativeResourceProxy(@NotNull NativeNetworkConfig nativeNetworkConfig, @NotNull OkHttpClient okHttpClient) {
        String strE;
        Intrinsics.checkNotNullParameter(nativeNetworkConfig, "config");
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        this.config = nativeNetworkConfig;
        OkHttpClient.Builder builderCookieJar = okHttpClient.newBuilder().followRedirects(false).followSslRedirects(false).cookieJar(CookieJar.NO_COOKIES);
        Authenticator authenticator = Authenticator.NONE;
        OkHttpClient.Builder builderCache = builderCookieJar.authenticator(authenticator).proxyAuthenticator(authenticator).cache((Cache) null);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.transport = builderCache.connectTimeout(5L, timeUnit).readTimeout(10L, timeUnit).callTimeout(15L, timeUnit).build();
        Set<String> allowedOrigins = nativeNetworkConfig.getAllowedOrigins();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = allowedOrigins.iterator();
        while (it.hasNext()) {
            HttpUrl httpUrl = HttpUrl.Companion.parse((String) it.next());
            if (httpUrl == null) {
                strE = null;
            } else {
                httpUrl = (Intrinsics.areEqual(httpUrl.scheme(), "https") && httpUrl.username().length() == 0 && httpUrl.password().length() == 0 && Intrinsics.areEqual(httpUrl.encodedPath(), "/") && httpUrl.query() == null && httpUrl.fragment() == null) ? httpUrl : null;
                if (httpUrl != null) {
                    strE = e(httpUrl);
                } else {
                    strE = null;
                }
            }
            if (strE != null) {
                arrayList.add(strE);
            }
        }
        this.allowedOrigins = CollectionsKt.toSet(arrayList);
        Set<String> allowedPathPrefixes = this.config.getAllowedPathPrefixes();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : allowedPathPrefixes) {
            String str = (String) obj;
            if (StringsKt.startsWith$default(str, '/', false, 2, (Object) null) && StringsKt.endsWith$default(str, '/', false, 2, (Object) null) && !Intrinsics.areEqual(str, "/") && !StringsKt.contains$default(str, "..", false, 2, (Object) null) && !StringsKt.contains$default(str, '%', false, 2, (Object) null) && !StringsKt.contains$default(str, '\\', false, 2, (Object) null) && !StringsKt.contains$default(str, "//", false, 2, (Object) null)) {
                arrayList2.add(obj);
            }
        }
        this.allowedPrefixes = CollectionsKt.toSet(arrayList2);
        this.lock = new Object();
        this.active = new LinkedHashMap();
    }

    public static final Unit d(NativeResourceProxy nativeResourceProxy, Call call) {
        synchronized (nativeResourceProxy.lock) {
            nativeResourceProxy.active.remove(call);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:? A[LOOP:1: B:53:0x00eb->B:67:?, LOOP_END, SYNTHETIC] */
    public final HttpUrl b(NativeResourceRequest request) {
        HttpUrl httpUrl;
        Set<String> set;
        Iterator<T> it;
        Set<String> set2;
        String lowerCase;
        if (this.config.getEnabled() && Intrinsics.areEqual(request.getMethod(), "GET") && !request.isMainFrame()) {
            String url = request.getUrl();
            for (int i = 0; i < url.length(); i++) {
                char cCharAt = url.charAt(i);
                if (Intrinsics.compare(cCharAt, 32) > 0 && cCharAt != '\\') {
                }
            }
            Set<String> setKeySet = request.getHeaders().keySet();
            if ((setKeySet instanceof Collection) && setKeySet.isEmpty()) {
                httpUrl = HttpUrl.Companion.parse(request.getUrl());
                if (httpUrl == null) {
                    return null;
                }
                set = this.allowedPrefixes;
                if (set instanceof Collection) {
                    it = set.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.startsWith$default(httpUrl.encodedPath(), (String) it.next(), false, 2, (Object) null)) {
                            set2 = m;
                            String strSubstringAfterLast = StringsKt.substringAfterLast((String) CollectionsKt.last(httpUrl.pathSegments()), '.', "");
                            Locale locale = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                            lowerCase = strSubstringAfterLast.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (!set2.contains(lowerCase)) {
                                break;
                            }
                            return httpUrl;
                        }
                    }
                } else {
                    it = set.iterator();
                    while (it.hasNext()) {
                        if (StringsKt.startsWith$default(httpUrl.encodedPath(), (String) it.next(), false, 2, (Object) null)) {
                            set2 = m;
                            String strSubstringAfterLast2 = StringsKt.substringAfterLast((String) CollectionsKt.last(httpUrl.pathSegments()), '.', "");
                            Locale locale2 = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
                            lowerCase = strSubstringAfterLast2.toLowerCase(locale2);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (!set2.contains(lowerCase)) {
                                break;
                            }
                            return httpUrl;
                        }
                    }
                }
            } else {
                for (String str : setKeySet) {
                    Set<String> set3 = j;
                    Locale locale3 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(locale3, "ROOT");
                    String lowerCase2 = str.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (set3.contains(lowerCase2)) {
                    }
                }
                httpUrl = HttpUrl.Companion.parse(request.getUrl());
                if (httpUrl == null && Intrinsics.areEqual(httpUrl.scheme(), "https") && httpUrl.username().length() <= 0 && httpUrl.password().length() <= 0 && httpUrl.query() == null && httpUrl.fragment() == null && this.allowedOrigins.contains(e(httpUrl)) && !StringsKt.contains$default(httpUrl.encodedPath(), '%', false, 2, (Object) null)) {
                    set = this.allowedPrefixes;
                    if ((set instanceof Collection) || !set.isEmpty()) {
                        it = set.iterator();
                        while (it.hasNext()) {
                            if (StringsKt.startsWith$default(httpUrl.encodedPath(), (String) it.next(), false, 2, (Object) null)) {
                                set2 = m;
                                String strSubstringAfterLast3 = StringsKt.substringAfterLast((String) CollectionsKt.last(httpUrl.pathSegments()), '.', "");
                                Locale locale4 = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(locale4, "ROOT");
                                lowerCase = strSubstringAfterLast3.toLowerCase(locale4);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                if (!set2.contains(lowerCase)) {
                                    break;
                                }
                                return httpUrl;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final void c(boolean dispose) {
        List<Pair> list;
        synchronized (this.lock) {
            this.disposed = this.disposed || dispose;
            this.generation++;
            list = MapsKt.toList(this.active);
            this.active.clear();
        }
        for (Pair pair : list) {
            Call call = (Call) pair.component1();
            InputStream inputStream = (InputStream) pair.component2();
            call.cancel();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused) {
                }
            }
        }
        if (dispose) {
            this.transport.connectionPool().evictAll();
        }
    }

    public final void cancelForNavigation() {
        c(false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        c(true);
    }

    public final String e(HttpUrl url) {
        return url.newBuilder().encodedPath("/").query((String) null).fragment((String) null).build().toString();
    }

    @Nullable
    public final NativeResourceResponse intercept(@NotNull NativeResourceRequest request) {
        Response responseExecute;
        boolean z;
        Charset charsetCharset$default;
        Intrinsics.checkNotNullParameter(request, "request");
        HttpUrl httpUrlB = b(request);
        if (httpUrlB == null) {
            return null;
        }
        Request.Builder builder = new Request.Builder().url(httpUrlB).get();
        try {
            for (Map.Entry<String, String> entry : request.getHeaders().entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                Set<String> set = k;
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(locale, "ROOT");
                String lowerCase = key.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (set.contains(lowerCase)) {
                    builder.header(key, value);
                }
            }
            final Call callNewCall = this.transport.newCall(builder.build());
            synchronized (this.lock) {
                if (!this.disposed && this.active.size() < 16) {
                    this.active.put(callNewCall, null);
                    long j2 = this.generation;
                    try {
                        responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                        try {
                            ResponseBody responseBodyBody = responseExecute.body();
                            MediaType mediaTypeContentType = responseBodyBody != null ? responseBodyBody.contentType() : null;
                            String str = mediaTypeContentType != null ? mediaTypeContentType.type() + "/" + mediaTypeContentType.subtype() : null;
                            int iCode = responseExecute.code();
                            if (200 > iCode || iCode >= 300 || responseBodyBody == null || !CollectionsKt.contains(n, str)) {
                                responseExecute.close();
                                synchronized (this.lock) {
                                    this.active.remove(callNewCall);
                                }
                                return null;
                            }
                            ResponseStream responseStream = new ResponseStream(responseExecute, new Function0() { // from class: com.mathsolvenow.web.network.a
                                public final Object invoke() {
                                    return NativeResourceProxy.d(this.a, callNewCall);
                                }
                            });
                            synchronized (this.lock) {
                                if (this.disposed || this.generation != j2 || callNewCall.isCanceled()) {
                                    z = false;
                                } else {
                                    this.active.put(callNewCall, responseStream);
                                    z = true;
                                }
                            }
                            if (!z) {
                                responseStream.close();
                                return null;
                            }
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            String strName = (mediaTypeContentType == null || (charsetCharset$default = MediaType.charset$default(mediaTypeContentType, (Charset) null, 1, (Object) null)) == null) ? null : charsetCharset$default.name();
                            int iCode2 = responseExecute.code();
                            String strMessage = responseExecute.message();
                            if (StringsKt.isBlank(strMessage)) {
                                strMessage = null;
                            }
                            if (strMessage == null) {
                                strMessage = "OK";
                            }
                            String str2 = strMessage;
                            Map multimap = responseExecute.headers().toMultimap();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            for (Map.Entry entry2 : multimap.entrySet()) {
                                String str3 = (String) entry2.getKey();
                                Set<String> set2 = l;
                                Locale locale2 = Locale.ROOT;
                                Intrinsics.checkNotNullExpressionValue(locale2, "ROOT");
                                String lowerCase2 = str3.toLowerCase(locale2);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                if (!set2.contains(lowerCase2)) {
                                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                }
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                            for (Object obj : linkedHashMap.entrySet()) {
                                linkedHashMap2.put(((Map.Entry) obj).getKey(), CollectionsKt.joinToString$default((Iterable) ((Map.Entry) obj).getValue(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                            }
                            return new NativeResourceResponse(str, strName, iCode2, str2, linkedHashMap2, responseStream);
                        } catch (IOException unused) {
                        }
                    } catch (IOException unused2) {
                        responseExecute = null;
                    }
                    if (responseExecute != null) {
                        responseExecute.close();
                    }
                    synchronized (this.lock) {
                        this.active.remove(callNewCall);
                    }
                    return null;
                }
                return null;
            }
        } catch (IllegalArgumentException unused3) {
            return null;
        }
    }

    /* JADX INFO: compiled from: NativeResourceProxy.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/web/network/NativeResourceProxy$ResponseStream;", "Ljava/io/FilterInputStream;", "Lokhttp3/Response;", "response", "Lkotlin/Function0;", "", "released", "<init>", "(Lokhttp3/Response;Lkotlin/jvm/functions/Function0;)V", "", "read", "()I", "", "buffer", "offset", "length", "([BII)I", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "a", "Lokhttp3/Response;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function0;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "closed", "web-network_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNativeResourceProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NativeResourceProxy.kt\ncom/mathsolvenow/web/network/NativeResourceProxy$ResponseStream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n192#1,3:226\n195#1,3:230\n192#1,3:233\n195#1,3:237\n1#2:229\n1#2:236\n1#2:240\n*S KotlinDebug\n*F\n+ 1 NativeResourceProxy.kt\ncom/mathsolvenow/web/network/NativeResourceProxy$ResponseStream\n*L\n186#1:226,3\n186#1:230,3\n189#1:233,3\n189#1:237,3\n186#1:229\n189#1:236\n*E\n"})
    public static final class ResponseStream extends FilterInputStream {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Response response;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> released;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final AtomicBoolean closed;

        /* JADX WARN: Illegal instructions before constructor call */
        public ResponseStream(@NotNull Response response, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(function0, "released");
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            super(responseBodyBody.byteStream());
            this.response = response;
            this.released = function0;
            this.closed = new AtomicBoolean();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed.compareAndSet(false, true)) {
                try {
                    this.response.close();
                } finally {
                    this.released.invoke();
                }
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.closed.get()) {
                throw new IOException("Resource stream is closed");
            }
            try {
                int i = super.read();
                if (i == -1) {
                    close();
                }
                return i;
            } catch (IOException e) {
                close();
                throw e;
            }
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(@NotNull byte[] buffer, int offset, int length) throws IOException {
            Intrinsics.checkNotNullParameter(buffer, "buffer");
            if (!this.closed.get()) {
                try {
                    int i = super.read(buffer, offset, length);
                    if (i == -1) {
                        close();
                    }
                    return i;
                } catch (IOException e) {
                    close();
                    throw e;
                }
            }
            throw new IOException("Resource stream is closed");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeResourceProxy(@NotNull NativeNetworkConfig nativeNetworkConfig) {
        this(nativeNetworkConfig, new OkHttpClient());
        Intrinsics.checkNotNullParameter(nativeNetworkConfig, "config");
    }

    public /* synthetic */ NativeResourceProxy(NativeNetworkConfig nativeNetworkConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new NativeNetworkConfig(false, null, null, 7, null) : nativeNetworkConfig);
    }
}
