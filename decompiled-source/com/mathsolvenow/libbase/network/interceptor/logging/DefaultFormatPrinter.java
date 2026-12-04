package com.mathsolvenow.libbase.network.interceptor.logging;

import android.text.TextUtils;
import com.inmobi.media.core.config.models.AdConfig;
import com.mathsolvenow.libbase.util.CharacterHandler;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DefaultFormatPrinter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\\\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0016JH\u0010\u001a\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter;", "Lcom/mathsolvenow/libbase/network/interceptor/logging/FormatPrinter;", "<init>", "()V", "appendTag", "", "printJsonRequest", "", "request", "Lokhttp3/Request;", "bodyString", "printFileRequest", "printJsonResponse", "chainMs", "", "isSuccessful", "", "code", "", "headers", "contentType", "Lokhttp3/MediaType;", "segments", "", "message", "responseUrl", "printFileResponse", "getTag", "isRequest", "Companion", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultFormatPrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultFormatPrinter.kt\ncom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,389:1\n37#2:390\n36#2,3:391\n37#2:394\n36#2,3:395\n*S KotlinDebug\n*F\n+ 1 DefaultFormatPrinter.kt\ncom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter\n*L\n44#1:390\n44#1:391,3\n134#1:394\n134#1:395,3\n*E\n"})
public final class DefaultFormatPrinter implements FormatPrinter {

    @NotNull
    private static final String[] ARMS;

    @NotNull
    private static final String BODY_TAG = "Body:";

    @NotNull
    private static final String CENTER_LINE = "├ ";

    @NotNull
    private static final String CORNER_BOTTOM = "└ ";

    @NotNull
    private static final String CORNER_UP = "┌ ";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DEFAULT_LINE = "│ ";

    @NotNull
    private static final String DOUBLE_SEPARATOR;

    @NotNull
    private static final String END_LINE = "   └───────────────────────────────────────────────────────────────────────────────────────";

    @NotNull
    private static final String HEADERS_TAG = "Headers:";
    private static final String LINE_SEPARATOR;

    @NotNull
    private static final String METHOD_TAG = "Method: @";

    @NotNull
    private static final String N = "\n";

    @NotNull
    private static final String[] OMITTED_REQUEST;

    @NotNull
    private static final String[] OMITTED_RESPONSE;

    @NotNull
    private static final String RECEIVED_TAG = "Received in: ";

    @NotNull
    private static final String REQUEST_UP_LINE = "   ┌────── Request ────────────────────────────────────────────────────────────────────────";

    @NotNull
    private static final String RESPONSE_UP_LINE = "   ┌────── Response ───────────────────────────────────────────────────────────────────────";

    @NotNull
    private static final String STATUS_CODE_TAG = "Status Code: ";

    @NotNull
    private static final String T = "\t";

    @NotNull
    private static final String TAG = "HttpLog";

    @NotNull
    private static final String URL_TAG = "URL: ";

    @NotNull
    private static final ThreadLocal<Integer> last;

    @NotNull
    private String appendTag = "";

    /* JADX INFO: compiled from: DefaultFormatPrinter.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J-\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00052\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b2\u0006\u0010(\u001a\u00020\"H\u0002¢\u0006\u0002\u0010)J\b\u0010*\u001a\u00020\u0005H\u0002J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002J\u001d\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b2\u0006\u0010-\u001a\u00020.H\u0002¢\u0006\u0002\u0010/JM\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u000b2\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020\"2\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005072\u0006\u00108\u001a\u00020\u0005H\u0002¢\u0006\u0002\u00109J\u0018\u0010:\u001a\u00020\u00052\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000507H\u0002J\u0010\u0010;\u001a\u00020\u00052\u0006\u00101\u001a\u00020\u0005H\u0002J\u0010\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00050\u00050\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u001e\u0010\r\u001a\u0010\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00050\u00050\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter$Companion;", "", "<init>", "()V", "TAG", "", "LINE_SEPARATOR", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "DOUBLE_SEPARATOR", "OMITTED_RESPONSE", "", "[Ljava/lang/String;", "OMITTED_REQUEST", "N", "T", "REQUEST_UP_LINE", "END_LINE", "RESPONSE_UP_LINE", "BODY_TAG", "URL_TAG", "METHOD_TAG", "HEADERS_TAG", "STATUS_CODE_TAG", "RECEIVED_TAG", "CORNER_UP", "CORNER_BOTTOM", "CENTER_LINE", "DEFAULT_LINE", "ARMS", "last", "Ljava/lang/ThreadLocal;", "", "isEmpty", "", "line", "logLines", "", "tag", "lines", "withLineSize", "(Ljava/lang/String;[Ljava/lang/String;Z)V", "computeKey", "resolveTag", "getRequest", "request", "Lokhttp3/Request;", "(Lokhttp3/Request;)[Ljava/lang/String;", "getResponse", "header", "tookMs", "", "code", "isSuccessful", "segments", "", "message", "(Ljava/lang/String;JIZLjava/util/List;Ljava/lang/String;)[Ljava/lang/String;", "slashSegments", "dotHeaders", "md5", "string", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDefaultFormatPrinter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultFormatPrinter.kt\ncom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter$Companion\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,389:1\n108#2:390\n80#2,22:391\n37#3:413\n36#3,3:414\n37#3:417\n36#3,3:418\n37#3:421\n36#3,3:422\n*S KotlinDebug\n*F\n+ 1 DefaultFormatPrinter.kt\ncom/mathsolvenow/libbase/network/interceptor/logging/DefaultFormatPrinter$Companion\n*L\n237#1:390\n237#1:391,22\n304#1:413\n304#1:414,3\n322#1:417\n322#1:418,3\n341#1:421\n341#1:422,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String computeKey() {
            Object obj = DefaultFormatPrinter.last.get();
            Intrinsics.checkNotNull(obj);
            if (((Number) obj).intValue() >= 4) {
                DefaultFormatPrinter.last.set(0);
            }
            String[] strArr = DefaultFormatPrinter.ARMS;
            Object obj2 = DefaultFormatPrinter.last.get();
            Intrinsics.checkNotNull(obj2);
            String str = strArr[((Number) obj2).intValue()];
            ThreadLocal threadLocal = DefaultFormatPrinter.last;
            Object obj3 = DefaultFormatPrinter.last.get();
            Intrinsics.checkNotNull(obj3);
            threadLocal.set(Integer.valueOf(((Number) obj3).intValue() + 1));
            return str;
        }

        private final String dotHeaders(String header) {
            String str;
            String str2 = DefaultFormatPrinter.LINE_SEPARATOR;
            Intrinsics.checkNotNull(str2);
            List listSplit$default = StringsKt.split$default(header, new String[]{str2}, false, 0, 6, (Object) null);
            int i = 0;
            String[] strArr = (String[]) listSplit$default.toArray(new String[0]);
            StringBuilder sb = new StringBuilder();
            if (strArr.length > 1) {
                int length = strArr.length;
                while (i < length) {
                    if (i == 0) {
                        str = DefaultFormatPrinter.CORNER_UP;
                    } else {
                        str = i == strArr.length - 1 ? DefaultFormatPrinter.CORNER_BOTTOM : DefaultFormatPrinter.CENTER_LINE;
                    }
                    sb.append(str);
                    sb.append(strArr[i]);
                    sb.append(DefaultFormatPrinter.N);
                    i++;
                }
            } else {
                int length2 = strArr.length;
                while (i < length2) {
                    String str3 = strArr[i];
                    sb.append("─ ");
                    sb.append(str3);
                    sb.append(DefaultFormatPrinter.N);
                    i++;
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] getRequest(Request request) {
            String str;
            String string = request.headers().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strMethod = request.method();
            String str2 = DefaultFormatPrinter.DOUBLE_SEPARATOR;
            if (isEmpty(string)) {
                str = "";
            } else {
                str = DefaultFormatPrinter.HEADERS_TAG + DefaultFormatPrinter.LINE_SEPARATOR + dotHeaders(string);
            }
            String str3 = DefaultFormatPrinter.METHOD_TAG + strMethod + str2 + str;
            String str4 = DefaultFormatPrinter.LINE_SEPARATOR;
            Intrinsics.checkNotNull(str4);
            return (String[]) StringsKt.split$default(str3, new String[]{str4}, false, 0, 6, (Object) null).toArray(new String[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] getResponse(String header, long tookMs, int code, boolean isSuccessful, List<String> segments, String message) {
            String str;
            String strSlashSegments = slashSegments(segments);
            String str2 = "";
            if (TextUtils.isEmpty(strSlashSegments)) {
                str = "";
            } else {
                str = strSlashSegments + " - ";
            }
            String str3 = DefaultFormatPrinter.DOUBLE_SEPARATOR;
            String str4 = DefaultFormatPrinter.DOUBLE_SEPARATOR;
            if (!isEmpty(header)) {
                str2 = DefaultFormatPrinter.HEADERS_TAG + DefaultFormatPrinter.LINE_SEPARATOR + dotHeaders(header);
            }
            String str5 = str + "is success : " + isSuccessful + " - Received in: " + tookMs + "ms" + str3 + DefaultFormatPrinter.STATUS_CODE_TAG + code + " / " + message + str4 + str2;
            String str6 = DefaultFormatPrinter.LINE_SEPARATOR;
            Intrinsics.checkNotNull(str6);
            return (String[]) StringsKt.split$default(str5, new String[]{str6}, false, 0, 6, (Object) null).toArray(new String[0]);
        }

        private final boolean isEmpty(String line) {
            if (TextUtils.isEmpty(line) || Intrinsics.areEqual(DefaultFormatPrinter.N, line) || Intrinsics.areEqual(DefaultFormatPrinter.T, line)) {
                return true;
            }
            int length = line.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare(line.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            return TextUtils.isEmpty(line.subSequence(i, length + 1).toString());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void logLines(String tag, String[] lines, boolean withLineSize) {
            int i;
            for (String str : lines) {
                Intrinsics.checkNotNull(str);
                int length = str.length();
                int i2 = withLineSize ? 110 : length;
                int i3 = length / i2;
                if (i3 >= 0) {
                    while (true) {
                        int i4 = i * i2;
                        int i5 = i + 1;
                        int length2 = i5 * i2;
                        if (length2 > str.length()) {
                            length2 = str.length();
                        }
                        LogUtils logUtils = LogUtils.INSTANCE;
                        String strResolveTag = resolveTag(tag);
                        String strSubstring = str.substring(i4, length2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        logUtils.debugInfo(strResolveTag, DefaultFormatPrinter.DEFAULT_LINE + strSubstring);
                        i = i != i3 ? i5 : 0;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String md5(String string) {
            if (TextUtils.isEmpty(string)) {
                return "";
            }
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    if (hexString.length() == 1) {
                        hexString = "0" + hexString;
                    }
                    sb.append(hexString);
                }
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
                return "";
            }
        }

        private final String resolveTag(String tag) {
            return computeKey() + tag;
        }

        private final String slashSegments(List<String> segments) {
            StringBuilder sb = new StringBuilder();
            for (String str : segments) {
                sb.append("/");
                sb.append(str);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        private Companion() {
        }
    }

    static {
        String property = System.getProperty("line.separator");
        LINE_SEPARATOR = property;
        DOUBLE_SEPARATOR = property + property;
        OMITTED_RESPONSE = new String[]{property, "Omitted response body"};
        OMITTED_REQUEST = new String[]{property, "Omitted request body"};
        ARMS = new String[]{"-A-", "-R-", "-M-", "-S-"};
        last = new ThreadLocal<Integer>() { // from class: com.mathsolvenow.libbase.network.interceptor.logging.DefaultFormatPrinter$Companion$last$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public Integer initialValue() {
                return 0;
            }
        };
    }

    private final String getTag(boolean isRequest) {
        if (isRequest) {
            return "HttpLog-Request-" + this.appendTag;
        }
        return "HttpLog-Response-" + this.appendTag;
    }

    @Override // com.mathsolvenow.libbase.network.interceptor.logging.FormatPrinter
    public void printFileRequest(@NotNull Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Companion companion = INSTANCE;
        this.appendTag = companion.md5(URL_TAG + request.url());
        String tag = getTag(true);
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(tag, REQUEST_UP_LINE);
        companion.logLines(tag, new String[]{URL_TAG + request.url()}, false);
        companion.logLines(tag, companion.getRequest(request), true);
        companion.logLines(tag, OMITTED_REQUEST, true);
        logUtils.debugInfo(tag, END_LINE);
    }

    @Override // com.mathsolvenow.libbase.network.interceptor.logging.FormatPrinter
    public void printFileResponse(long chainMs, boolean isSuccessful, int code, @NotNull String headers, @NotNull List<String> segments, @NotNull String message, @NotNull String responseUrl) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(responseUrl, "responseUrl");
        Companion companion = INSTANCE;
        this.appendTag = companion.md5(URL_TAG + responseUrl);
        String tag = getTag(false);
        String[] strArr = {URL_TAG + responseUrl, N};
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(tag, RESPONSE_UP_LINE);
        companion.logLines(tag, strArr, true);
        companion.logLines(tag, companion.getResponse(headers, chainMs, code, isSuccessful, segments, message), true);
        companion.logLines(tag, OMITTED_RESPONSE, true);
        logUtils.debugInfo(tag, END_LINE);
    }

    @Override // com.mathsolvenow.libbase.network.interceptor.logging.FormatPrinter
    public void printJsonRequest(@NotNull Request request, @NotNull String bodyString) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(bodyString, "bodyString");
        Companion companion = INSTANCE;
        this.appendTag = companion.md5(URL_TAG + request.url());
        String str = LINE_SEPARATOR;
        String str2 = str + BODY_TAG + str + bodyString;
        String tag = getTag(true);
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(tag, REQUEST_UP_LINE);
        companion.logLines(tag, new String[]{URL_TAG + request.url()}, false);
        companion.logLines(tag, companion.getRequest(request), true);
        Intrinsics.checkNotNull(str);
        companion.logLines(tag, (String[]) StringsKt.split$default(str2, new String[]{str}, false, 0, 6, (Object) null).toArray(new String[0]), true);
        logUtils.debugInfo(tag, END_LINE);
    }

    @Override // com.mathsolvenow.libbase.network.interceptor.logging.FormatPrinter
    public void printJsonResponse(long chainMs, boolean isSuccessful, int code, @NotNull String headers, @Nullable MediaType contentType, @Nullable String bodyString, @NotNull List<String> segments, @NotNull String message, @NotNull String responseUrl) {
        String strXmlFormat;
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(responseUrl, "responseUrl");
        Companion companion = INSTANCE;
        this.appendTag = companion.md5(URL_TAG + responseUrl);
        LogInterceptor.Companion companion2 = LogInterceptor.INSTANCE;
        if (companion2.isJson(contentType)) {
            CharacterHandler.Companion companion3 = CharacterHandler.INSTANCE;
            Intrinsics.checkNotNull(bodyString);
            strXmlFormat = companion3.jsonFormat(bodyString);
        } else {
            strXmlFormat = companion2.isXml(contentType) ? CharacterHandler.INSTANCE.xmlFormat(bodyString) : bodyString;
        }
        String str = LINE_SEPARATOR;
        String str2 = str + BODY_TAG + str + strXmlFormat;
        String tag = getTag(false);
        String[] strArr = {URL_TAG + responseUrl, N};
        LogUtils logUtils = LogUtils.INSTANCE;
        logUtils.debugInfo(tag, RESPONSE_UP_LINE);
        companion.logLines(tag, strArr, true);
        companion.logLines(tag, companion.getResponse(headers, chainMs, code, isSuccessful, segments, message), true);
        Intrinsics.checkNotNull(str);
        companion.logLines(tag, (String[]) StringsKt.split$default(str2, new String[]{str}, false, 0, 6, (Object) null).toArray(new String[0]), true);
        logUtils.debugInfo(tag, END_LINE);
    }
}
