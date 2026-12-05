package com.azure.core.implementation;

import com.azure.core.http.HttpHeaderName;
import com.azure.core.http.HttpHeaders;
import com.azure.core.http.policy.RetryOptions;
import com.azure.core.http.policy.RetryStrategy;
import com.azure.core.implementation.accesshelpers.ExponentialBackoffAccessHelper;
import com.azure.core.implementation.accesshelpers.FixedDelayAccessHelper;
import com.azure.core.util.Configuration;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.DateTimeRfc1123;
import com.azure.core.util.FluxUtil;
import com.azure.core.util.UrlBuilder;
import com.azure.core.util.logging.ClientLogger;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.nio.charset.StandardCharsets;
import java.nio.charset.UnsupportedCharsetException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.time.DateTimeException;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ImplUtils {
    public static final int MAX_CACHE_SIZE = 10000;
    public static final HttpHeaderName a = HttpHeaderName.fromString("retry-after-ms");
    public static final HttpHeaderName b = HttpHeaderName.fromString("x-ms-retry-after-ms");
    public static final Charset c = Charset.forName("UTF-32BE");
    public static final Charset d = Charset.forName("UTF-32LE");
    public static final ClientLogger e = new ClientLogger((Class<?>) ImplUtils.class);
    public static final Pattern f = Pattern.compile("charset=(\\S+)\\b", 2);

    public static final class QueryParameterIterator implements Iterator<Map.Entry<String, String>> {
        public final String a;
        public final int b;
        public boolean c = false;
        public int d;

        public QueryParameterIterator(String str) {
            this.a = str;
            this.b = str.length();
            this.d = str.startsWith("?") ? 1 : 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.c;
        }

        @Override // java.util.Iterator
        public Map.Entry<String, String> next() {
            String strSubstring;
            char cCharAt;
            if (this.c) {
                throw new NoSuchElementException();
            }
            int i2 = this.d;
            while (i2 < this.b && (cCharAt = this.a.charAt(i2)) != '=') {
                if (cCharAt == '&') {
                    String strSubstring2 = this.a.substring(this.d, i2);
                    this.d = i2 + 1;
                    return new AbstractMap.SimpleImmutableEntry(strSubstring2, "");
                }
                i2++;
            }
            if (i2 == this.b) {
                this.c = true;
                return new AbstractMap.SimpleImmutableEntry(this.a.substring(this.d), "");
            }
            String strSubstring3 = this.a.substring(this.d, i2);
            int i3 = i2 + 1;
            this.d = i3;
            int iIndexOf = this.a.indexOf(38, i3);
            if (iIndexOf == -1) {
                this.c = true;
                strSubstring = this.a.substring(this.d);
            } else {
                String strSubstring4 = this.a.substring(this.d, iIndexOf);
                this.d = iIndexOf + 1;
                strSubstring = strSubstring4;
            }
            return new AbstractMap.SimpleImmutableEntry(strSubstring3, strSubstring);
        }
    }

    public static final class ShutdownHookAccessHelperHolder {
        public static boolean a = Boolean.parseBoolean(Configuration.getGlobalConfiguration().get("AZURE_ENABLE_SHUTDOWN_HOOK_WITH_PRIVILEGE"));
    }

    public static Thread addShutdownHookSafely(final Thread thread) {
        if (thread == null) {
            return null;
        }
        if (ShutdownHookAccessHelperHolder.a) {
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.azure.core.implementation.n
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return ImplUtils.e(thread);
                }
            });
        } else {
            Runtime.getRuntime().addShutdownHook(thread);
        }
        return thread;
    }

    public static String bomAwareToString(byte[] bArr, int i2, int i3, String str) {
        if (bArr == null) {
            return null;
        }
        if (i3 >= 3 && bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
            return new String(bArr, 3, bArr.length - 3, StandardCharsets.UTF_8);
        }
        if (i3 >= 4 && bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == -2 && bArr[i2 + 3] == -1) {
            return new String(bArr, 4, bArr.length - 4, c);
        }
        if (i3 >= 4 && bArr[i2] == -1 && bArr[i2 + 1] == -2 && bArr[i2 + 2] == 0 && bArr[i2 + 3] == 0) {
            return new String(bArr, 4, bArr.length - 4, d);
        }
        if (i3 >= 2 && bArr[i2] == -2 && bArr[i2 + 1] == -1) {
            return new String(bArr, 2, bArr.length - 2, StandardCharsets.UTF_16BE);
        }
        if (i3 >= 2 && bArr[i2] == -1 && bArr[i2 + 1] == -2) {
            return new String(bArr, 2, bArr.length - 2, StandardCharsets.UTF_16LE);
        }
        if (CoreUtils.isNullOrEmpty(str)) {
            return new String(bArr, i2, i3, StandardCharsets.UTF_8);
        }
        try {
            Matcher matcher = f.matcher(str);
            return matcher.find() ? new String(bArr, i2, i3, Charset.forName(matcher.group(1))) : new String(bArr, i2, i3, StandardCharsets.UTF_8);
        } catch (IllegalCharsetNameException | UnsupportedCharsetException unused) {
            return new String(bArr, i2, i3, StandardCharsets.UTF_8);
        }
    }

    public static URL createUrl(String str) throws MalformedURLException {
        return new URL(str);
    }

    public static /* synthetic */ Void e(Thread thread) {
        Runtime.getRuntime().addShutdownHook(thread);
        return null;
    }

    public static /* synthetic */ Duration f(Supplier supplier, String str) {
        return k(str, supplier);
    }

    public static void fullyWriteBuffer(ByteBuffer byteBuffer, WritableByteChannel writableByteChannel) throws IOException {
        while (byteBuffer.hasRemaining()) {
            writableByteChannel.write(byteBuffer);
        }
    }

    public static /* synthetic */ Void g(Thread thread) {
        Runtime.getRuntime().removeShutdownHook(thread);
        return null;
    }

    public static <T> Class<? extends T> getClassByName(String str) {
        Objects.requireNonNull(str, "'className' cannot be null");
        try {
            return (Class<? extends T>) Class.forName(str, false, ImplUtils.class.getClassLoader());
        } catch (ClassNotFoundException e2) {
            throw e.logExceptionAsError(new RuntimeException("Class '" + str + "' is not found on the classpath.", e2));
        }
    }

    public static <T> T getResultWithTimeout(Future<T> future, long j2) throws Throwable {
        Objects.requireNonNull(future, "'future' cannot be null.");
        if (j2 <= 0) {
            return future.get();
        }
        try {
            return future.get(j2, TimeUnit.MILLISECONDS);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            sneakyThrows(cause);
            throw e2;
        } catch (TimeoutException e3) {
            future.cancel(true);
            throw e3;
        }
    }

    public static Duration getRetryAfterFromHeaders(HttpHeaders httpHeaders, final Supplier<OffsetDateTime> supplier) {
        Duration durationI = i(httpHeaders, b, new Function() { // from class: com.azure.core.implementation.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImplUtils.h((String) obj);
            }
        });
        if (durationI != null) {
            return durationI;
        }
        Duration durationI2 = i(httpHeaders, a, new Function() { // from class: com.azure.core.implementation.o
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImplUtils.h((String) obj);
            }
        });
        return durationI2 != null ? durationI2 : i(httpHeaders, HttpHeaderName.RETRY_AFTER, new Function() { // from class: com.azure.core.implementation.p
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImplUtils.f(supplier, (String) obj);
            }
        });
    }

    public static RetryStrategy getRetryStrategyFromOptions(RetryOptions retryOptions) {
        Objects.requireNonNull(retryOptions, "'retryOptions' cannot be null.");
        if (retryOptions.getExponentialBackoffOptions() != null) {
            return ExponentialBackoffAccessHelper.create(retryOptions.getExponentialBackoffOptions(), retryOptions.getShouldRetryCondition());
        }
        if (retryOptions.getFixedDelayOptions() != null) {
            return FixedDelayAccessHelper.create(retryOptions.getFixedDelayOptions(), retryOptions.getShouldRetryCondition());
        }
        throw new IllegalArgumentException("'retryOptions' didn't define any retry strategy options");
    }

    public static Duration h(String str) {
        long j2 = j(str);
        if (j2 >= 0) {
            return Duration.ofMillis(j2);
        }
        return null;
    }

    public static Duration i(HttpHeaders httpHeaders, HttpHeaderName httpHeaderName, Function<String, Duration> function) {
        String value = httpHeaders.getValue(httpHeaderName);
        if (CoreUtils.isNullOrEmpty(value)) {
            return null;
        }
        return function.apply(value);
    }

    public static long j(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Duration k(String str, Supplier<OffsetDateTime> supplier) {
        long j2;
        try {
            j2 = supplier.get().until(new DateTimeRfc1123(str).getDateTime(), ChronoUnit.SECONDS);
        } catch (DateTimeException unused) {
            j2 = j(str);
        }
        if (j2 >= 0) {
            return Duration.ofSeconds(j2);
        }
        return null;
    }

    public static UrlBuilder parseUrl(URL url, boolean z) {
        UrlBuilder urlBuilder = new UrlBuilder();
        if (url != null) {
            String protocol = url.getProtocol();
            if (protocol != null && !protocol.isEmpty()) {
                urlBuilder.setScheme(protocol);
            }
            String host = url.getHost();
            if (host != null && !host.isEmpty()) {
                urlBuilder.setHost(host);
            }
            int port = url.getPort();
            if (port != -1) {
                urlBuilder.setPort(port);
            }
            String path = url.getPath();
            if (path != null && !path.isEmpty()) {
                urlBuilder.setPath(path);
            }
            String query = url.getQuery();
            if (query != null && !query.isEmpty() && z) {
                urlBuilder.setQuery(query);
            }
        }
        return urlBuilder;
    }

    public static void removeShutdownHookSafely(final Thread thread) {
        if (thread == null) {
            return;
        }
        if (ShutdownHookAccessHelperHolder.a) {
            AccessController.doPrivileged(new PrivilegedAction() { // from class: com.azure.core.implementation.q
                @Override // java.security.PrivilegedAction
                public final Object run() {
                    return ImplUtils.g(thread);
                }
            });
        } else {
            Runtime.getRuntime().removeShutdownHook(thread);
        }
    }

    public static void writeByteBufferToStream(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        if (byteBuffer.hasArray()) {
            outputStream.write(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining());
            byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        } else if (outputStream instanceof FileOutputStream) {
            ((FileOutputStream) outputStream).getChannel().write(byteBuffer);
        } else {
            outputStream.write(FluxUtil.byteBufferToArray(byteBuffer));
        }
    }

    public static <E extends Throwable> void sneakyThrows(Throwable th) throws Throwable {
        throw th;
    }
}
