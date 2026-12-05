package com.azure.core.util.logging;

import com.azure.core.implementation.logging.LoggingUtils;
import com.azure.core.util.CoreUtils;
import com.fasterxml.jackson.core.io.JsonStringEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class LoggingEventBuilder {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonStringEncoder f1278g = JsonStringEncoder.getInstance();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LoggingEventBuilder f1279h = new LoggingEventBuilder(null, null, null, false);
    public final Logger a;
    public final LogLevel b;
    public List<ContextKeyValuePair> c;
    public final String d;
    public final boolean e;
    public final boolean f;

    /* JADX INFO: renamed from: com.azure.core.util.logging.LoggingEventBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            a = iArr;
            try {
                iArr[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LogLevel.INFORMATIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LogLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LogLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public LoggingEventBuilder(Logger logger, LogLevel logLevel, String str, boolean z) {
        this.a = logger;
        this.b = logLevel;
        this.f = z;
        str = str == null ? "" : str;
        this.d = str;
        this.e = !str.isEmpty();
    }

    public static LoggingEventBuilder c(Logger logger, LogLevel logLevel, String str, boolean z) {
        return z ? new LoggingEventBuilder(logger, logLevel, str, true) : f1279h;
    }

    public static boolean e(Object obj) {
        return (obj instanceof Boolean) || (obj instanceof Number);
    }

    public static String h(Map<String, Object> map) {
        if (CoreUtils.isNullOrEmpty(map)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(map.size() * 20);
        boolean z = false;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (z) {
                sb.append(',');
            } else {
                z = true;
            }
            i(entry.getKey(), entry.getValue(), sb);
        }
        return sb.toString();
    }

    public static void i(String str, Object obj, StringBuilder sb) {
        sb.append('\"');
        JsonStringEncoder jsonStringEncoder = f1278g;
        jsonStringEncoder.quoteAsString(str, sb);
        sb.append("\":");
        if (obj == null) {
            sb.append("null");
        } else {
            if (e(obj)) {
                jsonStringEncoder.quoteAsString(obj.toString(), sb);
                return;
            }
            sb.append('\"');
            jsonStringEncoder.quoteAsString(obj.toString(), sb);
            sb.append('\"');
        }
    }

    public LoggingEventBuilder addKeyValue(String str, String str2) {
        if (this.f) {
            b(str, str2);
        }
        return this;
    }

    public final void b(String str, Object obj) {
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(new ContextKeyValuePair(str, obj));
    }

    public final String d(String str, Throwable th) {
        if (str == null) {
            str = "";
        }
        List<ContextKeyValuePair> list = this.c;
        StringBuilder sb = new StringBuilder(((list == null ? 0 : list.size()) * 20) + 20 + str.length() + this.d.length());
        sb.append("{\"az.sdk.message\":\"");
        JsonStringEncoder jsonStringEncoder = f1278g;
        jsonStringEncoder.quoteAsString(str, sb);
        sb.append('\"');
        if (th != null) {
            sb.append(",\"exception\":");
            String message = th.getMessage();
            if (message != null) {
                sb.append('\"');
                jsonStringEncoder.quoteAsString(message, sb);
                sb.append('\"');
            } else {
                sb.append("null");
            }
        }
        if (this.e) {
            sb.append(',');
            sb.append(this.d);
        }
        List<ContextKeyValuePair> list2 = this.c;
        if (list2 != null) {
            for (ContextKeyValuePair contextKeyValuePair : list2) {
                sb.append(',');
                contextKeyValuePair.a(sb);
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final void f(LogLevel logLevel, String str, Throwable th) {
        int i2 = AnonymousClass1.a[logLevel.ordinal()];
        if (i2 == 1) {
            this.a.debug(str, th);
            return;
        }
        if (i2 == 2) {
            this.a.info(str, th);
        } else if (i2 == 3) {
            this.a.warn(str, th);
        } else {
            if (i2 != 4) {
                return;
            }
            this.a.error(str, th);
        }
    }

    public final void g(LogLevel logLevel, String str, Object... objArr) {
        Throwable th = null;
        if (LoggingUtils.doesArgsHaveThrowable(objArr)) {
            Object obj = objArr[objArr.length - 1];
            th = obj instanceof Throwable ? (Throwable) obj : null;
            if (!this.a.isDebugEnabled()) {
                objArr = LoggingUtils.removeThrowable(objArr);
            }
        }
        FormattingTuple formattingTupleArrayFormat = MessageFormatter.arrayFormat(str, objArr);
        f(logLevel, d(formattingTupleArrayFormat.getMessage(), th), formattingTupleArrayFormat.getThrowable());
    }

    public void log(String str) {
        if (this.f) {
            f(this.b, d(str, null), null);
        }
    }

    public LoggingEventBuilder addKeyValue(String str, Object obj) {
        if (this.f) {
            b(str, obj);
        }
        return this;
    }

    public void log(Supplier<String> supplier) {
        if (this.f) {
            f(this.b, d(supplier != null ? supplier.get() : null, null), null);
        }
    }

    public static final class ContextKeyValuePair {
        public final String a;
        public final Object b;
        public final Supplier<String> c;

        public ContextKeyValuePair(String str, Object obj) {
            this.a = str;
            this.b = obj;
            this.c = null;
        }

        public void a(StringBuilder sb) {
            Supplier<String> supplier = this.c;
            if (supplier == null) {
                LoggingEventBuilder.i(this.a, this.b, sb);
            } else {
                LoggingEventBuilder.i(this.a, supplier.get(), sb);
            }
        }

        public ContextKeyValuePair(String str, Supplier<String> supplier) {
            this.a = str;
            this.b = null;
            this.c = supplier;
        }
    }

    public LoggingEventBuilder addKeyValue(String str, boolean z) {
        if (this.f) {
            b(str, Boolean.valueOf(z));
        }
        return this;
    }

    public void log(Supplier<String> supplier, Throwable th) {
        if (this.f) {
            String str = supplier != null ? supplier.get() : null;
            LogLevel logLevel = this.b;
            String strD = d(str, th);
            if (!this.a.isDebugEnabled()) {
                th = null;
            }
            f(logLevel, strD, th);
        }
    }

    public LoggingEventBuilder addKeyValue(String str, long j2) {
        if (this.f) {
            b(str, Long.valueOf(j2));
        }
        return this;
    }

    public LoggingEventBuilder addKeyValue(String str, Supplier<String> supplier) {
        if (this.f) {
            if (this.c == null) {
                this.c = new ArrayList();
            }
            this.c.add(new ContextKeyValuePair(str, supplier));
        }
        return this;
    }

    public void log(String str, Object... objArr) {
        if (this.f) {
            g(this.b, str, objArr);
        }
    }

    public Throwable log(Throwable th) {
        Objects.requireNonNull(th, "'throwable' cannot be null.");
        if (this.f) {
            f(this.b, d(null, th), this.a.isDebugEnabled() ? th : null);
        }
        return th;
    }

    public RuntimeException log(RuntimeException runtimeException) {
        Objects.requireNonNull(runtimeException, "'runtimeException' cannot be null.");
        if (this.f) {
            f(this.b, d(null, runtimeException), this.a.isDebugEnabled() ? runtimeException : null);
        }
        return runtimeException;
    }
}
