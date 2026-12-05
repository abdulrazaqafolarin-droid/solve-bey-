package com.azure.core.implementation.logging;

import com.azure.core.implementation.StringBuilderWriter;
import com.azure.core.implementation.util.EnvironmentConfiguration;
import com.azure.core.util.Configuration;
import com.azure.core.util.logging.LogLevel;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.InvalidPathException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoField;
import org.slf4j.Logger;
import org.slf4j.Marker;
import org.slf4j.helpers.FormattingTuple;
import org.slf4j.helpers.MessageFormatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class DefaultLogger implements Logger {
    public static final String DEBUG = "DEBUG";
    public static final String ERROR = "ERROR";
    public static final String INFO = "INFO";
    public static final String TRACE = "TRACE";
    public static final String WARN = "WARN";
    public final String a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PrintStream f1230g;

    public DefaultLogger(Class<?> cls) {
        this(cls.getCanonicalName(), System.out, a());
    }

    public static LogLevel a() {
        return LogLevel.fromString(EnvironmentConfiguration.getGlobalConfiguration().get(Configuration.PROPERTY_AZURE_LOG_LEVEL));
    }

    public static String b(String str) {
        try {
            return Class.forName(str).getCanonicalName();
        } catch (ClassNotFoundException | InvalidPathException unused) {
            return str;
        }
    }

    public static String c() {
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        int year = localDateTimeNow.getYear();
        int i2 = year / 1000;
        int i3 = year - (i2 * 1000);
        int i4 = i3 / 100;
        int i5 = i3 - (i4 * 100);
        int i6 = i5 / 10;
        byte[] bArr = {(byte) (i2 + 48), (byte) (i4 + 48), (byte) (i6 + 48), (byte) ((i5 - (i6 * 10)) + 48), 45, 0, 0, 45, 0, 0, 32, 0, 0, 58, 0, 0, 58, 0, 0, 46, (byte) (i + 48), (byte) (i + 48), (byte) ((i - (i * 10)) + 48)};
        g(localDateTimeNow.getMonthValue(), bArr, 5);
        g(localDateTimeNow.getDayOfMonth(), bArr, 8);
        g(localDateTimeNow.getHour(), bArr, 11);
        g(localDateTimeNow.getMinute(), bArr, 14);
        g(localDateTimeNow.getSecond(), bArr, 17);
        int i7 = localDateTimeNow.get(ChronoField.MILLI_OF_SECOND);
        int i8 = i7 / 100;
        int i9 = i7 - (i8 * 100);
        int i10 = i9 / 10;
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static void g(int i2, byte[] bArr, int i3) {
        if (i2 < 10) {
            bArr[i3] = 48;
            bArr[i3 + 1] = (byte) (i2 + 48);
        } else {
            int i4 = i2 / 10;
            bArr[i3] = (byte) (i4 + 48);
            bArr[i3 + 1] = (byte) ((i2 - (i4 * 10)) + 48);
        }
    }

    public final void d(String str, String str2, Throwable th) {
        String strC = c();
        String name = Thread.currentThread().getName();
        StringBuilder sb = new StringBuilder(256);
        sb.append(strC);
        sb.append(" [");
        sb.append(name);
        sb.append("]");
        sb.append(" [");
        sb.append(str);
        sb.append("]");
        sb.append(" ");
        sb.append(this.a);
        sb.append(" - ");
        sb.append(str2);
        sb.append(System.lineSeparator());
        f(sb, th);
    }

    public void debug(String str) {
        e(DEBUG, str, new Object[0]);
    }

    public final void e(String str, String str2, Object... objArr) {
        FormattingTuple formattingTupleArrayFormat = MessageFormatter.arrayFormat(str2, objArr);
        d(str, formattingTupleArrayFormat.getMessage(), formattingTupleArrayFormat.getThrowable());
    }

    public void error(String str, Object obj) {
        e(ERROR, str, obj);
    }

    public void f(StringBuilder sb, Throwable th) {
        if (th != null) {
            PrintWriter printWriter = new PrintWriter(new StringBuilderWriter(sb));
            try {
                th.printStackTrace(printWriter);
                printWriter.close();
            } catch (Throwable th2) {
                try {
                    printWriter.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        this.f1230g.print(sb.toString());
    }

    public String getName() {
        return this.a;
    }

    public void info(String str) {
        e(INFO, str, new Object[0]);
    }

    public boolean isDebugEnabled() {
        return this.c;
    }

    public boolean isErrorEnabled() {
        return this.f;
    }

    public boolean isInfoEnabled() {
        return this.d;
    }

    public boolean isTraceEnabled() {
        return this.b;
    }

    public boolean isWarnEnabled() {
        return this.e;
    }

    public void trace(String str) {
        e(TRACE, str, new Object[0]);
    }

    public void warn(String str) {
        e(WARN, str, new Object[0]);
    }

    public DefaultLogger(String str) {
        this(b(str), System.out, a());
    }

    public void debug(String str, Object obj) {
        e(DEBUG, str, obj);
    }

    public void error(String str) {
        e(ERROR, str, new Object[0]);
    }

    public void info(String str, Object obj) {
        e(INFO, str, obj);
    }

    public boolean isDebugEnabled(Marker marker) {
        return isDebugEnabled();
    }

    public boolean isErrorEnabled(Marker marker) {
        return isErrorEnabled();
    }

    public boolean isInfoEnabled(Marker marker) {
        return isInfoEnabled();
    }

    public boolean isTraceEnabled(Marker marker) {
        return isTraceEnabled();
    }

    public boolean isWarnEnabled(Marker marker) {
        return isWarnEnabled();
    }

    public void trace(String str, Object obj) {
        e(TRACE, str, obj);
    }

    public void warn(String str, Object obj) {
        e(WARN, str, obj);
    }

    public DefaultLogger(String str, PrintStream printStream, LogLevel logLevel) {
        this.a = b(str);
        int logLevel2 = logLevel.getLogLevel();
        LogLevel logLevel3 = LogLevel.VERBOSE;
        this.b = logLevel3.getLogLevel() > logLevel2;
        this.c = logLevel3.getLogLevel() >= logLevel2;
        this.d = LogLevel.INFORMATIONAL.getLogLevel() >= logLevel2;
        this.e = LogLevel.WARNING.getLogLevel() >= logLevel2;
        this.f = LogLevel.ERROR.getLogLevel() >= logLevel2;
        this.f1230g = printStream;
    }

    public void debug(String str, Object obj, Object obj2) {
        e(DEBUG, str, obj, obj2);
    }

    public void error(String str, Object obj, Object obj2) {
        e(ERROR, str, obj, obj2);
    }

    public void info(String str, Object obj, Object obj2) {
        e(INFO, str, obj, obj2);
    }

    public void trace(String str, Object obj, Object obj2) {
        e(TRACE, str, obj, obj2);
    }

    public void warn(String str, Object obj, Object obj2) {
        e(WARN, str, obj, obj2);
    }

    public void debug(String str, Object... objArr) {
        e(DEBUG, str, objArr);
    }

    public void error(String str, Object... objArr) {
        e(ERROR, str, objArr);
    }

    public void info(String str, Object... objArr) {
        e(INFO, str, objArr);
    }

    public void trace(String str, Object... objArr) {
        e(TRACE, str, objArr);
    }

    public void warn(String str, Object... objArr) {
        e(WARN, str, objArr);
    }

    public void debug(String str, Throwable th) {
        d(DEBUG, str, th);
    }

    public void error(String str, Throwable th) {
        d(ERROR, str, th);
    }

    public void info(String str, Throwable th) {
        d(INFO, str, th);
    }

    public void trace(String str, Throwable th) {
        d(TRACE, str, th);
    }

    public void warn(String str, Throwable th) {
        d(WARN, str, th);
    }

    public void debug(Marker marker, String str) {
        debug(str);
    }

    public void error(Marker marker, String str) {
        error(str);
    }

    public void info(Marker marker, String str) {
        info(str);
    }

    public void trace(Marker marker, String str) {
        trace(str);
    }

    public void warn(Marker marker, String str) {
        warn(str);
    }

    public void debug(Marker marker, String str, Object obj) {
        debug(str, obj);
    }

    public void error(Marker marker, String str, Object obj) {
        error(str, obj);
    }

    public void info(Marker marker, String str, Object obj) {
        info(str, obj);
    }

    public void trace(Marker marker, String str, Object obj) {
        trace(str, obj);
    }

    public void warn(Marker marker, String str, Object obj) {
        warn(str, obj);
    }

    public void debug(Marker marker, String str, Object obj, Object obj2) {
        debug(str, obj, obj2);
    }

    public void error(Marker marker, String str, Object obj, Object obj2) {
        error(str, obj, obj2);
    }

    public void info(Marker marker, String str, Object obj, Object obj2) {
        info(str, obj, obj2);
    }

    public void trace(Marker marker, String str, Object obj, Object obj2) {
        trace(str, obj, obj2);
    }

    public void warn(Marker marker, String str, Object obj, Object obj2) {
        warn(str, obj, obj2);
    }

    public void debug(Marker marker, String str, Object... objArr) {
        debug(str, objArr);
    }

    public void error(Marker marker, String str, Object... objArr) {
        error(str, objArr);
    }

    public void info(Marker marker, String str, Object... objArr) {
        info(str, objArr);
    }

    public void trace(Marker marker, String str, Object... objArr) {
        trace(str, objArr);
    }

    public void warn(Marker marker, String str, Object... objArr) {
        warn(str, objArr);
    }

    public void debug(Marker marker, String str, Throwable th) {
        debug(str, th);
    }

    public void error(Marker marker, String str, Throwable th) {
        error(str, th);
    }

    public void info(Marker marker, String str, Throwable th) {
        info(str, th);
    }

    public void trace(Marker marker, String str, Throwable th) {
        trace(str, th);
    }

    public void warn(Marker marker, String str, Throwable th) {
        warn(str, th);
    }
}
