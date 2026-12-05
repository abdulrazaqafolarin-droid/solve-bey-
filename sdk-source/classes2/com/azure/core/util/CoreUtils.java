package com.azure.core.util;

import androidx.webkit.ProxyConfig;
import com.applovin.shadow.okhttp3.internal.http2.Http2Stream;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.policy.HttpLogOptions;
import com.azure.core.http.rest.PagedResponse;
import com.azure.core.implementation.ImplUtils;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalQueries;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class CoreUtils {
    public static final ClientLogger a = new ClientLogger((Class<?>) CoreUtils.class);
    public static final char[] b = "0123456789abcdef".toCharArray();

    public static ExecutorService addShutdownHookSafely(ExecutorService executorService, Duration duration) {
        if (executorService == null) {
            return null;
        }
        Objects.requireNonNull(duration, "'shutdownTimeout' cannot be null.");
        if (duration.isZero() || duration.isNegative()) {
            throw new IllegalArgumentException("'shutdownTimeout' must be a non-zero positive duration.");
        }
        addShutdownHookSafely(e(executorService, duration));
        return executorService;
    }

    public static <T> String arrayToString(T[] tArr, Function<T, String> function) {
        if (isNullOrEmpty(tArr)) {
            return null;
        }
        return (String) Arrays.stream(tArr).map(function).collect(Collectors.joining(","));
    }

    public static String bomAwareToString(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        return ImplUtils.bomAwareToString(bArr, 0, bArr.length, str);
    }

    public static String bytesToHexString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i2 = 0; i2 < bArr.length; i2++) {
            byte b2 = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = b;
            cArr[i3] = cArr2[(b2 & 255) >>> 4];
            cArr[i3 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public static byte[] clone(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public static HttpHeaders createHttpHeadersFromClientOptions(ClientOptions clientOptions) {
        if (clientOptions == null) {
            return null;
        }
        Iterator<Header> it = clientOptions.getHeaders().iterator();
        if (!it.hasNext()) {
            return null;
        }
        HttpHeaders httpHeaders = new HttpHeaders();
        do {
            Header next = it.next();
            httpHeaders.set(next.getName(), next.getValue());
        } while (it.hasNext());
        return httpHeaders;
    }

    public static String durationToStringWithDays(Duration duration) {
        if (duration == null) {
            return null;
        }
        if (duration.isZero()) {
            return "PT0S";
        }
        StringBuilder sb = new StringBuilder();
        if (duration.isNegative()) {
            sb.append("-P");
            duration = duration.negated();
        } else {
            sb.append('P');
        }
        long days = duration.toDays();
        if (days > 0) {
            sb.append(days);
            sb.append('D');
            duration = duration.minusDays(days);
        }
        long hours = duration.toHours();
        if (hours > 0) {
            sb.append('T');
            sb.append(hours);
            sb.append('H');
            duration = duration.minusHours(hours);
        }
        long minutes = duration.toMinutes();
        if (minutes > 0) {
            if (hours == 0) {
                sb.append('T');
            }
            sb.append(minutes);
            sb.append('M');
            duration = duration.minusMinutes(minutes);
        }
        long seconds = duration.getSeconds();
        if (seconds > 0) {
            if (hours == 0 && minutes == 0) {
                sb.append('T');
            }
            sb.append(seconds);
            duration = duration.minusSeconds(seconds);
        }
        long millis = duration.toMillis();
        if (millis > 0) {
            if (hours == 0 && minutes == 0 && seconds == 0) {
                sb.append("T");
            }
            if (seconds == 0) {
                sb.append("0");
            }
            sb.append('.');
            if (millis <= 99) {
                sb.append('0');
                if (millis <= 9) {
                    sb.append('0');
                }
            }
            while (millis % 10 == 0) {
                millis /= 10;
            }
            sb.append(millis);
        }
        if (seconds > 0 || millis > 0) {
            sb.append('S');
        }
        return sb.toString();
    }

    public static Thread e(final ExecutorService executorService, Duration duration) {
        final long nanos = duration.toNanos();
        return new Thread(new Runnable() { // from class: com.azure.core.util.a0
            @Override // java.lang.Runnable
            public final void run() {
                CoreUtils.f(executorService, nanos);
            }
        });
    }

    @Deprecated
    public static <T> Publisher<T> extractAndFetch(PagedResponse<T> pagedResponse, Context context, BiFunction<String, Context, Publisher<T>> biFunction) {
        String continuationToken = pagedResponse.getContinuationToken();
        return continuationToken == null ? Flux.fromIterable(pagedResponse.getElements()) : Flux.fromIterable(pagedResponse.getElements()).concatWith(biFunction.apply(continuationToken, context));
    }

    public static long extractSizeFromContentRange(String str) {
        Objects.requireNonNull(str, "Cannot extract length from null 'contentRange'.");
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            String strTrim = str.substring(iIndexOf + 1).trim();
            if (ProxyConfig.MATCH_ALL_SCHEMES.equals(strTrim)) {
                return -1L;
            }
            return Long.parseLong(strTrim);
        }
        throw a.logExceptionAsError(new IllegalArgumentException("The Content-Range header wasn't properly formatted and didn't contain a '/size' segment. The 'contentRange' was: " + str));
    }

    public static /* synthetic */ void f(ExecutorService executorService, long j2) {
        try {
            executorService.shutdown();
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (executorService.awaitTermination(j2 / 2, timeUnit)) {
                return;
            }
            executorService.shutdownNow();
            executorService.awaitTermination(j2 / 2, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            executorService.shutdown();
        }
    }

    public static <T> T findFirstOfType(Object[] objArr, Class<T> cls) {
        if (isNullOrEmpty(objArr)) {
            return null;
        }
        for (Object obj : objArr) {
            if (cls.isInstance(obj)) {
                return cls.cast(obj);
            }
        }
        return null;
    }

    public static /* synthetic */ String g(Map.Entry entry) {
        return (String) entry.getKey();
    }

    public static String getApplicationId(ClientOptions clientOptions, HttpLogOptions httpLogOptions) {
        if (clientOptions != null && !isNullOrEmpty(clientOptions.getApplicationId())) {
            return clientOptions.getApplicationId();
        }
        if (httpLogOptions == null || isNullOrEmpty(httpLogOptions.getApplicationId())) {
            return null;
        }
        return httpLogOptions.getApplicationId();
    }

    public static Duration getDefaultTimeoutFromEnvironment(Configuration configuration, String str, Duration duration, ClientLogger clientLogger) {
        String str2 = configuration.get(str);
        if (isNullOrEmpty(str2)) {
            return duration;
        }
        try {
            long j2 = Long.parseLong(str2);
            if (j2 >= 0) {
                return Duration.ofMillis(j2);
            }
            clientLogger.atVerbose().addKeyValue(str, j2).log("Negative timeout values are not allowed. Using 'Duration.ZERO' to indicate no timeout.");
            return Duration.ZERO;
        } catch (NumberFormatException e) {
            clientLogger.atInfo().addKeyValue(str, str2).addKeyValue("defaultTimeout", duration).log("Timeout is not valid number. Using default value.", e);
            return duration;
        }
    }

    public static Map<String, String> getProperties(final String str) {
        try {
            InputStream resourceAsStream = CoreUtils.class.getClassLoader().getResourceAsStream(str);
            if (resourceAsStream != null) {
                try {
                    Properties properties = new Properties();
                    properties.load(resourceAsStream);
                    Map<String, String> mapUnmodifiableMap = Collections.unmodifiableMap((Map) properties.entrySet().stream().collect(Collectors.toMap(new Function() { // from class: com.azure.core.util.x
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return CoreUtils.g((Map.Entry) obj);
                        }
                    }, new Function() { // from class: com.azure.core.util.y
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return CoreUtils.h((Map.Entry) obj);
                        }
                    })));
                    resourceAsStream.close();
                    return mapUnmodifiableMap;
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        } catch (IOException e) {
            a.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.util.z
                @Override // java.util.function.Supplier
                public final Object get() {
                    return CoreUtils.i(str);
                }
            }, e);
        }
        return Collections.emptyMap();
    }

    public static <T> T getResultWithTimeout(Future<T> future, Duration duration) throws ExecutionException, InterruptedException, TimeoutException {
        Objects.requireNonNull(future, "'future' cannot be null.");
        return duration == null ? future.get() : (T) ImplUtils.getResultWithTimeout(future, duration.toMillis());
    }

    public static /* synthetic */ String h(Map.Entry entry) {
        return (String) entry.getValue();
    }

    public static /* synthetic */ String i(String str) {
        return "Failed to get properties from " + str;
    }

    public static boolean isNullOrEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    public static UUID j(long j2, long j3) {
        return new UUID((j2 & (-61441)) | Http2Stream.EMIT_BUFFER_SIZE, (j3 & 4611686018427387903L) | Long.MIN_VALUE);
    }

    public static Context mergeContexts(Context context, Context context2) {
        Objects.requireNonNull(context, "'into' cannot be null.");
        Objects.requireNonNull(context2, "'from' cannot be null.");
        Context context3 = Context.NONE;
        if (context == context3) {
            return context2;
        }
        if (context2 == context3) {
            return context;
        }
        for (Context context4 : context2.c()) {
            if (context4 != null) {
                context = context.addData(context4.d(), context4.e());
            }
        }
        return context;
    }

    public static OffsetDateTime parseBestOffsetDateTime(String str) {
        if (str == null) {
            return null;
        }
        TemporalAccessor best = DateTimeFormatter.ISO_DATE_TIME.parseBest(str, new com.azure.core.implementation.jackson.a(), new com.azure.core.implementation.jackson.b());
        return best.query(TemporalQueries.offset()) == null ? LocalDateTime.from(best).atOffset(ZoneOffset.UTC) : OffsetDateTime.from(best);
    }

    public static Iterator<Map.Entry<String, String>> parseQueryParameters(String str) {
        return isNullOrEmpty(str) ? Collections.emptyIterator() : new ImplUtils.QueryParameterIterator(str);
    }

    public static UUID randomUuid() {
        return j(ThreadLocalRandom.current().nextLong(), ThreadLocalRandom.current().nextLong());
    }

    public static String stringJoin(String str, List<String> list) {
        Objects.requireNonNull(str, "'delimiter' cannot be null.");
        Objects.requireNonNull(list, "'values' cannot be null.");
        switch (list.size()) {
            case 0:
                return "";
            case 1:
                return list.get(0);
            case 2:
                return list.get(0) + str + list.get(1);
            case 3:
                return list.get(0) + str + list.get(1) + str + list.get(2);
            case 4:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3);
            case 5:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4);
            case 6:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4) + str + list.get(5);
            case 7:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4) + str + list.get(5) + str + list.get(6);
            case 8:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4) + str + list.get(5) + str + list.get(6) + str + list.get(7);
            case 9:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4) + str + list.get(5) + str + list.get(6) + str + list.get(7) + str + list.get(8);
            case 10:
                return list.get(0) + str + list.get(1) + str + list.get(2) + str + list.get(3) + str + list.get(4) + str + list.get(5) + str + list.get(6) + str + list.get(7) + str + list.get(8) + str + list.get(9);
            default:
                return String.join(str, list);
        }
    }

    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    public static int[] clone(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean isNullOrEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static Thread addShutdownHookSafely(Thread thread) {
        return ImplUtils.addShutdownHookSafely(thread);
    }

    public static <T> T[] clone(T[] tArr) {
        if (tArr == null) {
            return null;
        }
        return (T[]) Arrays.copyOf(tArr, tArr.length);
    }
}
