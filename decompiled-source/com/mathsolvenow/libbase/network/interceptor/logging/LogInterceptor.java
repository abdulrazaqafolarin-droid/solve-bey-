package com.mathsolvenow.libbase.network.interceptor.logging;

import android.util.Log;
import com.mathsolvenow.libbase.util.CharacterHandler;
import com.mathsolvenow.libbase.util.UrlEncoderUtils;
import com.mathsolvenow.libbase.util.ZipHelper;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LogInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J&\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/libbase/network/interceptor/logging/LogInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "printLevel", "Lcom/mathsolvenow/libbase/network/interceptor/logging/LogInterceptor$Level;", "(Lcom/mathsolvenow/libbase/network/interceptor/logging/LogInterceptor$Level;)V", "mPrinter", "Lcom/mathsolvenow/libbase/network/interceptor/logging/FormatPrinter;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "printResult", "", "request", "Lokhttp3/Request;", "response", "logResponse", "", "parseContent", "responseBody", "Lokhttp3/ResponseBody;", "encoding", "clone", "Lokio/Buffer;", "Level", "Companion", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogInterceptor implements Interceptor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final FormatPrinter mPrinter = new DefaultFormatPrinter();

    @NotNull
    private final Level printLevel = Level.ALL;

    /* JADX INFO: compiled from: LogInterceptor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\r\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\u000e\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0011\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mathsolvenow/libbase/network/interceptor/logging/LogInterceptor$Companion;", "", "<init>", "()V", "parseParams", "", "request", "Lokhttp3/Request;", "isParseable", "", "mediaType", "Lokhttp3/MediaType;", "isText", "isPlain", "isJson", "isXml", "isHtml", "isForm", "convertCharset", "charset", "Ljava/nio/charset/Charset;", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String convertCharset(@Nullable Charset charset) {
            String strValueOf = String.valueOf(charset);
            int iIndexOf$default = StringsKt.indexOf$default(strValueOf, "[", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return strValueOf;
            }
            String strSubstring = strValueOf.substring(iIndexOf$default + 1, strValueOf.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        public final boolean isForm(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.subtype() : null) == null) {
                return false;
            }
            String strSubtype = mediaType.subtype();
            Intrinsics.checkNotNullExpressionValue(strSubtype, "subtype(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubtype.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, "x-www-form-urlencoded", false, 2, (Object) null);
        }

        public final boolean isHtml(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.subtype() : null) == null) {
                return false;
            }
            String strSubtype = mediaType.subtype();
            Intrinsics.checkNotNullExpressionValue(strSubtype, "subtype(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubtype.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, "html", false, 2, (Object) null);
        }

        @JvmStatic
        public final boolean isJson(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.subtype() : null) == null) {
                return false;
            }
            String strSubtype = mediaType.subtype();
            Intrinsics.checkNotNullExpressionValue(strSubtype, "subtype(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubtype.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, "json", false, 2, (Object) null);
        }

        public final boolean isParseable(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.type() : null) == null) {
                return false;
            }
            return isText(mediaType) || isPlain(mediaType) || isJson(mediaType) || isForm(mediaType) || isHtml(mediaType) || isXml(mediaType);
        }

        public final boolean isPlain(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.subtype() : null) == null) {
                return false;
            }
            String strSubtype = mediaType.subtype();
            Intrinsics.checkNotNullExpressionValue(strSubtype, "subtype(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubtype.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, "plain", false, 2, (Object) null);
        }

        public final boolean isText(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.type() : null) == null) {
                return false;
            }
            return Intrinsics.areEqual(MimeTypes.BASE_TYPE_TEXT, mediaType.type());
        }

        @JvmStatic
        public final boolean isXml(@Nullable MediaType mediaType) {
            if ((mediaType != null ? mediaType.subtype() : null) == null) {
                return false;
            }
            String strSubtype = mediaType.subtype();
            Intrinsics.checkNotNullExpressionValue(strSubtype, "subtype(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strSubtype.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return StringsKt.contains$default(lowerCase, "xml", false, 2, (Object) null);
        }

        @NotNull
        public final String parseParams(@NotNull Request request) throws UnsupportedEncodingException {
            Intrinsics.checkNotNullParameter(request, "request");
            try {
                RequestBody requestBodyBody = request.newBuilder().build().body();
                if (requestBodyBody == null) {
                    return "";
                }
                Buffer buffer = new Buffer();
                requestBodyBody.writeTo(buffer);
                Charset charsetForName = Charset.forName(C.UTF8_NAME);
                MediaType mediaTypeContentType = requestBodyBody.contentType();
                if (mediaTypeContentType != null) {
                    charsetForName = mediaTypeContentType.charset(charsetForName);
                }
                String string = buffer.readString(charsetForName);
                UrlEncoderUtils.Companion companion = UrlEncoderUtils.INSTANCE;
                Intrinsics.checkNotNull(string);
                if (companion.hasUrlEncoded(string)) {
                    string = URLDecoder.decode(string, convertCharset(charsetForName));
                }
                CharacterHandler.Companion companion2 = CharacterHandler.INSTANCE;
                Intrinsics.checkNotNull(string);
                return companion2.jsonFormat(string);
            } catch (IOException e) {
                e.printStackTrace();
                return "{\"error\": \"" + e.getMessage() + "\"}";
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LogInterceptor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/libbase/network/interceptor/logging/LogInterceptor$Level;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "REQUEST", "RESPONSE", "ALL", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Level {
        NONE,
        REQUEST,
        RESPONSE,
        ALL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<Level> getEntries() {
            return $ENTRIES;
        }
    }

    public LogInterceptor() {
    }

    @JvmStatic
    public static final boolean isJson(@Nullable MediaType mediaType) {
        return INSTANCE.isJson(mediaType);
    }

    @JvmStatic
    public static final boolean isXml(@Nullable MediaType mediaType) {
        return INSTANCE.isXml(mediaType);
    }

    private final String parseContent(ResponseBody responseBody, String encoding, Buffer clone) {
        Charset charsetForName = Charset.forName(C.UTF8_NAME);
        Intrinsics.checkNotNull(responseBody);
        MediaType mediaTypeContentType = responseBody.contentType();
        if (mediaTypeContentType != null) {
            charsetForName = mediaTypeContentType.charset(charsetForName);
        }
        if (StringsKt.equals("gzip", encoding, true)) {
            ZipHelper.Companion companion = ZipHelper.INSTANCE;
            byte[] byteArray = clone.readByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "readByteArray(...)");
            return companion.decompressForGzip(byteArray, INSTANCE.convertCharset(charsetForName));
        }
        if (!StringsKt.equals("zlib", encoding, true)) {
            return clone.readString(charsetForName);
        }
        ZipHelper.Companion companion2 = ZipHelper.INSTANCE;
        byte[] byteArray2 = clone.readByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray2, "readByteArray(...)");
        return companion2.decompressToStringForZlib(byteArray2, INSTANCE.convertCharset(charsetForName));
    }

    private final String printResult(Request request, Response response, boolean logResponse) throws IOException {
        try {
            ResponseBody responseBodyBody = response.newBuilder().build().body();
            Intrinsics.checkNotNull(responseBodyBody);
            BufferedSource bufferedSourceSource = responseBodyBody.source();
            bufferedSourceSource.request(Long.MAX_VALUE);
            Buffer buffer = bufferedSourceSource.buffer();
            String str = response.headers().get("Content-Encoding");
            Buffer bufferClone = buffer.clone();
            Intrinsics.checkNotNullExpressionValue(bufferClone, "clone(...)");
            return parseContent(responseBodyBody, str, bufferClone);
        } catch (IOException e) {
            e.printStackTrace();
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws Exception {
        String strPrintResult;
        String string;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        Level level = this.printLevel;
        Level level2 = Level.ALL;
        if (level == level2 || (level != Level.NONE && level == Level.REQUEST)) {
            if (request.body() != null) {
                Companion companion = INSTANCE;
                RequestBody requestBodyBody = request.body();
                Intrinsics.checkNotNull(requestBodyBody);
                if (companion.isParseable(requestBodyBody.contentType())) {
                    FormatPrinter formatPrinter = this.mPrinter;
                    Intrinsics.checkNotNull(request);
                    formatPrinter.printJsonRequest(request, companion.parseParams(request));
                } else {
                    FormatPrinter formatPrinter2 = this.mPrinter;
                    Intrinsics.checkNotNull(request);
                    formatPrinter2.printFileRequest(request);
                }
            } else {
                FormatPrinter formatPrinter3 = this.mPrinter;
                Intrinsics.checkNotNull(request);
                formatPrinter3.printFileRequest(request);
            }
        }
        Level level3 = this.printLevel;
        boolean z = level3 == level2 || (level3 != Level.NONE && level3 == Level.RESPONSE);
        long jNanoTime = z ? System.nanoTime() : 0L;
        try {
            Response responseProceed = chain.proceed(request);
            long jNanoTime2 = z ? System.nanoTime() : 0L;
            ResponseBody responseBodyBody = responseProceed.body();
            if (responseBodyBody == null || !INSTANCE.isParseable(responseBodyBody.contentType())) {
                strPrintResult = null;
            } else {
                Intrinsics.checkNotNull(request);
                strPrintResult = printResult(request, responseProceed, z);
            }
            String str = strPrintResult;
            if (z) {
                List<String> listEncodedPathSegments = request.url().encodedPathSegments();
                if (responseProceed.networkResponse() == null) {
                    string = responseProceed.headers().toString();
                    Intrinsics.checkNotNull(string);
                } else {
                    Response responseNetworkResponse = responseProceed.networkResponse();
                    Intrinsics.checkNotNull(responseNetworkResponse);
                    string = responseNetworkResponse.request().headers().toString();
                    Intrinsics.checkNotNull(string);
                }
                String str2 = string;
                int iCode = responseProceed.code();
                boolean zIsSuccessful = responseProceed.isSuccessful();
                String strMessage = responseProceed.message();
                String string2 = responseProceed.request().url().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                if (responseBodyBody == null || !INSTANCE.isParseable(responseBodyBody.contentType())) {
                    FormatPrinter formatPrinter4 = this.mPrinter;
                    long millis = TimeUnit.NANOSECONDS.toMillis(jNanoTime2 - jNanoTime);
                    Intrinsics.checkNotNull(listEncodedPathSegments);
                    Intrinsics.checkNotNull(strMessage);
                    formatPrinter4.printFileResponse(millis, zIsSuccessful, iCode, str2, listEncodedPathSegments, strMessage, string2);
                } else {
                    FormatPrinter formatPrinter5 = this.mPrinter;
                    long millis2 = TimeUnit.NANOSECONDS.toMillis(jNanoTime2 - jNanoTime);
                    MediaType mediaTypeContentType = responseBodyBody.contentType();
                    Intrinsics.checkNotNull(listEncodedPathSegments);
                    Intrinsics.checkNotNull(strMessage);
                    formatPrinter5.printJsonResponse(millis2, zIsSuccessful, iCode, str2, mediaTypeContentType, str, listEncodedPathSegments, strMessage, string2);
                }
            }
            return responseProceed;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                throw e;
            }
            Log.d("Http Error: %s", message);
            throw e;
        }
    }

    public LogInterceptor(@Nullable Level level) {
    }
}
