package com.azure.core.util.logging;

import com.azure.core.implementation.accesshelpers.ClientLoggerAccessHelper;
import com.azure.core.implementation.logging.DefaultLogger;
import com.azure.core.implementation.logging.LoggingUtils;
import com.azure.core.util.CoreUtils;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.helpers.NOPLogger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ClientLogger {
    public final Logger a;
    public final String b;
    public final boolean c;

    /* JADX INFO: renamed from: com.azure.core.util.logging.ClientLogger$1, reason: invalid class name */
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

    static {
        ClientLoggerAccessHelper.setAccessor(new ClientLoggerAccessHelper.ClientLoggerAccessor() { // from class: com.azure.core.util.logging.a
            @Override // com.azure.core.implementation.accesshelpers.ClientLoggerAccessHelper.ClientLoggerAccessor
            public final ClientLogger createClientLogger(Logger logger, Map map) {
                return new ClientLogger(logger, (Map<String, Object>) map);
            }
        });
    }

    public ClientLogger(Class<?> cls) {
        this(cls.getName());
    }

    public static Logger a(String str) {
        Logger logger = LoggerFactory.getLogger(str);
        return logger instanceof NOPLogger ? new DefaultLogger(str) : logger;
    }

    public LoggingEventBuilder atError() {
        Logger logger = this.a;
        LogLevel logLevel = LogLevel.ERROR;
        return LoggingEventBuilder.c(logger, logLevel, this.b, canLogAtLevel(logLevel));
    }

    public LoggingEventBuilder atInfo() {
        Logger logger = this.a;
        LogLevel logLevel = LogLevel.INFORMATIONAL;
        return LoggingEventBuilder.c(logger, logLevel, this.b, canLogAtLevel(logLevel));
    }

    public LoggingEventBuilder atLevel(LogLevel logLevel) {
        return LoggingEventBuilder.c(this.a, logLevel, this.b, canLogAtLevel(logLevel));
    }

    public LoggingEventBuilder atVerbose() {
        Logger logger = this.a;
        LogLevel logLevel = LogLevel.VERBOSE;
        return LoggingEventBuilder.c(logger, logLevel, this.b, canLogAtLevel(logLevel));
    }

    public LoggingEventBuilder atWarning() {
        Logger logger = this.a;
        LogLevel logLevel = LogLevel.WARNING;
        return LoggingEventBuilder.c(logger, logLevel, this.b, canLogAtLevel(logLevel));
    }

    public final void b(LogLevel logLevel, Supplier<String> supplier, Throwable th) {
        if (this.c) {
            LoggingEventBuilder.c(this.a, logLevel, this.b, true).log(supplier, th);
            return;
        }
        String strRemoveNewLinesFromLogMessage = LoggingUtils.removeNewLinesFromLogMessage(supplier.get());
        String message = th != null ? th.getMessage() : "";
        int i2 = AnonymousClass1.a[logLevel.ordinal()];
        if (i2 == 1) {
            if (th != null) {
                this.a.debug(strRemoveNewLinesFromLogMessage, th);
                return;
            } else {
                this.a.debug(strRemoveNewLinesFromLogMessage);
                return;
            }
        }
        if (i2 == 2) {
            this.a.info(strRemoveNewLinesFromLogMessage);
            return;
        }
        if (i2 == 3) {
            if (!CoreUtils.isNullOrEmpty(message)) {
                strRemoveNewLinesFromLogMessage = strRemoveNewLinesFromLogMessage + System.lineSeparator() + message;
            }
            this.a.warn(strRemoveNewLinesFromLogMessage);
            return;
        }
        if (i2 != 4) {
            return;
        }
        if (!CoreUtils.isNullOrEmpty(message)) {
            strRemoveNewLinesFromLogMessage = strRemoveNewLinesFromLogMessage + System.lineSeparator() + message;
        }
        this.a.error(strRemoveNewLinesFromLogMessage);
    }

    public final void c(LogLevel logLevel, boolean z, String str, Object... objArr) {
        if (this.c) {
            LoggingEventBuilder.c(this.a, logLevel, this.b, true).log(str, objArr);
            return;
        }
        String message = "";
        if (LoggingUtils.doesArgsHaveThrowable(objArr)) {
            if (!z) {
                Object obj = objArr[objArr.length - 1];
                if (obj instanceof Throwable) {
                    message = ((Throwable) obj).getMessage();
                }
            }
            if (!this.a.isDebugEnabled()) {
                objArr = LoggingUtils.removeThrowable(objArr);
            }
        }
        String strRemoveNewLinesFromLogMessage = LoggingUtils.removeNewLinesFromLogMessage(str);
        int i2 = AnonymousClass1.a[logLevel.ordinal()];
        if (i2 == 1) {
            this.a.debug(strRemoveNewLinesFromLogMessage, objArr);
            return;
        }
        if (i2 == 2) {
            this.a.info(strRemoveNewLinesFromLogMessage, objArr);
            return;
        }
        if (i2 == 3) {
            if (!CoreUtils.isNullOrEmpty(message)) {
                strRemoveNewLinesFromLogMessage = strRemoveNewLinesFromLogMessage + System.lineSeparator() + message;
            }
            this.a.warn(strRemoveNewLinesFromLogMessage, objArr);
            return;
        }
        if (i2 != 4) {
            return;
        }
        if (!CoreUtils.isNullOrEmpty(message)) {
            strRemoveNewLinesFromLogMessage = strRemoveNewLinesFromLogMessage + System.lineSeparator() + message;
        }
        this.a.error(strRemoveNewLinesFromLogMessage, objArr);
    }

    public boolean canLogAtLevel(LogLevel logLevel) {
        if (logLevel == null) {
            return false;
        }
        int i2 = AnonymousClass1.a[logLevel.ordinal()];
        if (i2 == 1) {
            return this.a.isDebugEnabled();
        }
        if (i2 == 2) {
            return this.a.isInfoEnabled();
        }
        if (i2 == 3) {
            return this.a.isWarnEnabled();
        }
        if (i2 != 4) {
            return false;
        }
        return this.a.isErrorEnabled();
    }

    public void error(String str) {
        if (this.a.isErrorEnabled()) {
            if (this.c) {
                atError().log(str);
            } else {
                this.a.error(LoggingUtils.removeNewLinesFromLogMessage(str));
            }
        }
    }

    public void info(String str) {
        if (this.a.isInfoEnabled()) {
            if (this.c) {
                atInfo().log(str);
            } else {
                this.a.info(LoggingUtils.removeNewLinesFromLogMessage(str));
            }
        }
    }

    public void log(LogLevel logLevel, Supplier<String> supplier) {
        log(logLevel, supplier, null);
    }

    public RuntimeException logExceptionAsError(RuntimeException runtimeException) {
        Objects.requireNonNull(runtimeException, "'runtimeException' cannot be null.");
        return (RuntimeException) logThrowableAsError(runtimeException);
    }

    public RuntimeException logExceptionAsWarning(RuntimeException runtimeException) {
        Objects.requireNonNull(runtimeException, "'runtimeException' cannot be null.");
        return (RuntimeException) logThrowableAsWarning(runtimeException);
    }

    @Deprecated
    public <T extends Throwable> T logThowableAsWarning(T t) {
        Objects.requireNonNull(t, "'throwable' cannot be null.");
        if (!this.a.isWarnEnabled()) {
            return t;
        }
        c(LogLevel.WARNING, true, t.getMessage(), t);
        return t;
    }

    public <T extends Throwable> T logThrowableAsError(T t) {
        Objects.requireNonNull(t, "'throwable' cannot be null.");
        if (!this.a.isErrorEnabled()) {
            return t;
        }
        c(LogLevel.ERROR, true, t.getMessage(), t);
        return t;
    }

    public <T extends Throwable> T logThrowableAsWarning(T t) {
        Objects.requireNonNull(t, "'throwable' cannot be null.");
        if (this.a.isWarnEnabled()) {
            c(LogLevel.WARNING, true, t.getMessage(), t);
        }
        return t;
    }

    public void verbose(String str) {
        if (this.a.isDebugEnabled()) {
            if (this.c) {
                atVerbose().log(str);
            } else {
                this.a.debug(LoggingUtils.removeNewLinesFromLogMessage(str));
            }
        }
    }

    public void warning(String str) {
        if (this.a.isWarnEnabled()) {
            if (this.c) {
                atWarning().log(str);
            } else {
                this.a.warn(LoggingUtils.removeNewLinesFromLogMessage(str));
            }
        }
    }

    public ClientLogger(String str) {
        this(str, (Map<String, Object>) Collections.emptyMap());
    }

    public void log(LogLevel logLevel, Supplier<String> supplier, Throwable th) {
        if (supplier == null || !canLogAtLevel(logLevel)) {
            return;
        }
        b(logLevel, supplier, th);
    }

    public ClientLogger(Class<?> cls, Map<String, Object> map) {
        this(cls.getName(), map);
    }

    public ClientLogger(String str, Map<String, Object> map) {
        this(a(str), map);
    }

    public ClientLogger(Logger logger, Map<String, Object> map) {
        this.a = logger;
        String strH = LoggingEventBuilder.h(map);
        this.b = strH;
        this.c = !CoreUtils.isNullOrEmpty(strH);
    }

    public void error(String str, Object... objArr) {
        if (this.a.isErrorEnabled()) {
            c(LogLevel.ERROR, false, str, objArr);
        }
    }

    public void info(String str, Object... objArr) {
        if (this.a.isInfoEnabled()) {
            c(LogLevel.INFORMATIONAL, false, str, objArr);
        }
    }

    public void verbose(String str, Object... objArr) {
        if (this.a.isDebugEnabled()) {
            c(LogLevel.VERBOSE, false, str, objArr);
        }
    }

    public void warning(String str, Object... objArr) {
        if (this.a.isWarnEnabled()) {
            c(LogLevel.WARNING, false, str, objArr);
        }
    }
}
