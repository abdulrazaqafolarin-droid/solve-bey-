package reactor.util;

import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.regex.Matcher;
import org.slf4j.LoggerFactory;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Loggers {
    public static final String FALLBACK_PROPERTY = "reactor.logging.fallback";
    public static Function<String, ? extends Logger> a;

    public static final class ConsoleLoggerFactory implements Function<String, Logger> {
        public static final Map<ConsoleLoggerKey, WeakReference<Logger>> b = new WeakHashMap();
        public final boolean a;

        public ConsoleLoggerFactory(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Logger apply(String str) {
            Logger consoleLogger = null;
            ConsoleLoggerKey consoleLoggerKey = new ConsoleLoggerKey(str, this.a);
            Map<ConsoleLoggerKey, WeakReference<Logger>> map = b;
            synchronized (map) {
                try {
                    WeakReference<Logger> weakReference = map.get(consoleLoggerKey);
                    if (weakReference != null) {
                        consoleLogger = weakReference.get();
                    }
                    if (consoleLogger == null) {
                        consoleLogger = new ConsoleLogger(consoleLoggerKey);
                        map.put(consoleLoggerKey, new WeakReference<>(consoleLogger));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return consoleLogger;
        }
    }

    public static final class ConsoleLoggerKey {
        public final String a;
        public final boolean b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || ConsoleLoggerKey.class != obj.getClass()) {
                return false;
            }
            ConsoleLoggerKey consoleLoggerKey = (ConsoleLoggerKey) obj;
            return this.b == consoleLoggerKey.b && Objects.equals(this.a, consoleLoggerKey.a);
        }

        public int hashCode() {
            return Objects.hash(this.a, Boolean.valueOf(this.b));
        }

        public ConsoleLoggerKey(String str, boolean z) {
            this.a = str;
            this.b = z;
        }
    }

    public static final class JdkLogger implements Logger {
        public final java.util.logging.Logger a;

        public JdkLogger(java.util.logging.Logger logger) {
            this.a = logger;
        }

        @Nullable
        public final String a(@Nullable String str, @Nullable Object... objArr) {
            if (str == null) {
                return null;
            }
            if (objArr != null && objArr.length != 0) {
                for (Object obj : objArr) {
                    str = str.replaceFirst("\\{\\}", Matcher.quoteReplacement(String.valueOf(obj)));
                }
            }
            return str;
        }

        @Override // reactor.util.Logger
        public void debug(String str) {
            this.a.log(Level.FINE, str);
        }

        @Override // reactor.util.Logger
        public void error(String str) {
            this.a.log(Level.SEVERE, str);
        }

        @Override // reactor.util.Logger
        public String getName() {
            return this.a.getName();
        }

        @Override // reactor.util.Logger
        public void info(String str) {
            this.a.log(Level.INFO, str);
        }

        @Override // reactor.util.Logger
        public boolean isDebugEnabled() {
            return this.a.isLoggable(Level.FINE);
        }

        @Override // reactor.util.Logger
        public boolean isErrorEnabled() {
            return this.a.isLoggable(Level.SEVERE);
        }

        @Override // reactor.util.Logger
        public boolean isInfoEnabled() {
            return this.a.isLoggable(Level.INFO);
        }

        @Override // reactor.util.Logger
        public boolean isTraceEnabled() {
            return this.a.isLoggable(Level.FINEST);
        }

        @Override // reactor.util.Logger
        public boolean isWarnEnabled() {
            return this.a.isLoggable(Level.WARNING);
        }

        @Override // reactor.util.Logger
        public void trace(String str) {
            this.a.log(Level.FINEST, str);
        }

        @Override // reactor.util.Logger
        public void warn(String str) {
            this.a.log(Level.WARNING, str);
        }

        @Override // reactor.util.Logger
        public void debug(String str, Object... objArr) {
            this.a.log(Level.FINE, a(str, objArr));
        }

        @Override // reactor.util.Logger
        public void error(String str, Object... objArr) {
            this.a.log(Level.SEVERE, a(str, objArr));
        }

        @Override // reactor.util.Logger
        public void info(String str, Object... objArr) {
            this.a.log(Level.INFO, a(str, objArr));
        }

        @Override // reactor.util.Logger
        public void trace(String str, Object... objArr) {
            this.a.log(Level.FINEST, a(str, objArr));
        }

        @Override // reactor.util.Logger
        public void warn(String str, Object... objArr) {
            this.a.log(Level.WARNING, a(str, objArr));
        }

        @Override // reactor.util.Logger
        public void debug(String str, Throwable th) {
            this.a.log(Level.FINE, str, th);
        }

        @Override // reactor.util.Logger
        public void error(String str, Throwable th) {
            this.a.log(Level.SEVERE, str, th);
        }

        @Override // reactor.util.Logger
        public void info(String str, Throwable th) {
            this.a.log(Level.INFO, str, th);
        }

        @Override // reactor.util.Logger
        public void trace(String str, Throwable th) {
            this.a.log(Level.FINEST, str, th);
        }

        @Override // reactor.util.Logger
        public void warn(String str, Throwable th) {
            this.a.log(Level.WARNING, str, th);
        }
    }

    public static class JdkLoggerFactory implements Function<String, Logger> {
        public JdkLoggerFactory() {
        }

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Logger apply(String str) {
            return new JdkLogger(java.util.logging.Logger.getLogger(str));
        }
    }

    public static class Slf4JLogger implements Logger {
        public final org.slf4j.Logger a;

        public Slf4JLogger(org.slf4j.Logger logger) {
            this.a = logger;
        }

        @Override // reactor.util.Logger
        public void debug(String str) {
            this.a.debug(str);
        }

        @Override // reactor.util.Logger
        public void error(String str) {
            this.a.error(str);
        }

        @Override // reactor.util.Logger
        public String getName() {
            return this.a.getName();
        }

        @Override // reactor.util.Logger
        public void info(String str) {
            this.a.info(str);
        }

        @Override // reactor.util.Logger
        public boolean isDebugEnabled() {
            return this.a.isDebugEnabled();
        }

        @Override // reactor.util.Logger
        public boolean isErrorEnabled() {
            return this.a.isErrorEnabled();
        }

        @Override // reactor.util.Logger
        public boolean isInfoEnabled() {
            return this.a.isInfoEnabled();
        }

        @Override // reactor.util.Logger
        public boolean isTraceEnabled() {
            return this.a.isTraceEnabled();
        }

        @Override // reactor.util.Logger
        public boolean isWarnEnabled() {
            return this.a.isWarnEnabled();
        }

        @Override // reactor.util.Logger
        public void trace(String str) {
            this.a.trace(str);
        }

        @Override // reactor.util.Logger
        public void warn(String str) {
            this.a.warn(str);
        }

        @Override // reactor.util.Logger
        public void debug(String str, Object... objArr) {
            this.a.debug(str, objArr);
        }

        @Override // reactor.util.Logger
        public void error(String str, Object... objArr) {
            this.a.error(str, objArr);
        }

        @Override // reactor.util.Logger
        public void info(String str, Object... objArr) {
            this.a.info(str, objArr);
        }

        @Override // reactor.util.Logger
        public void trace(String str, Object... objArr) {
            this.a.trace(str, objArr);
        }

        @Override // reactor.util.Logger
        public void warn(String str, Object... objArr) {
            this.a.warn(str, objArr);
        }

        @Override // reactor.util.Logger
        public void debug(String str, Throwable th) {
            this.a.debug(str, th);
        }

        @Override // reactor.util.Logger
        public void error(String str, Throwable th) {
            this.a.error(str, th);
        }

        @Override // reactor.util.Logger
        public void info(String str, Throwable th) {
            this.a.info(str, th);
        }

        @Override // reactor.util.Logger
        public void trace(String str, Throwable th) {
            this.a.trace(str, th);
        }

        @Override // reactor.util.Logger
        public void warn(String str, Throwable th) {
            this.a.warn(str, th);
        }
    }

    public static class Slf4JLoggerFactory implements Function<String, Logger> {
        public Slf4JLoggerFactory() {
        }

        @Override // java.util.function.Function
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Logger apply(String str) {
            return new Slf4JLogger(LoggerFactory.getLogger(str));
        }
    }

    static {
        resetLoggerFactory();
    }

    public static boolean a() {
        return "JDK".equalsIgnoreCase(System.getProperty(FALLBACK_PROPERTY));
    }

    public static Logger getLogger(String str) {
        return a.apply(str);
    }

    public static void resetLoggerFactory() {
        try {
            useSl4jLoggers();
        } catch (Throwable unused) {
            if (a()) {
                useJdkLoggers();
            } else {
                useConsoleLoggers();
            }
        }
    }

    public static void useConsoleLoggers() {
        String name = Loggers.class.getName();
        ConsoleLoggerFactory consoleLoggerFactory = new ConsoleLoggerFactory(false);
        a = consoleLoggerFactory;
        consoleLoggerFactory.apply(name).debug("Using Console logging");
    }

    public static void useCustomLoggers(Function<String, ? extends Logger> function) {
        String name = Loggers.class.getName();
        a = function;
        function.apply(name).debug("Using custom logging");
    }

    public static void useJdkLoggers() {
        String name = Loggers.class.getName();
        JdkLoggerFactory jdkLoggerFactory = new JdkLoggerFactory();
        a = jdkLoggerFactory;
        jdkLoggerFactory.apply(name).debug("Using JDK logging framework");
    }

    public static void useSl4jLoggers() {
        String name = Loggers.class.getName();
        Slf4JLoggerFactory slf4JLoggerFactory = new Slf4JLoggerFactory();
        a = slf4JLoggerFactory;
        slf4JLoggerFactory.apply(name).debug("Using Slf4j logging framework");
    }

    public static void useVerboseConsoleLoggers() {
        String name = Loggers.class.getName();
        ConsoleLoggerFactory consoleLoggerFactory = new ConsoleLoggerFactory(true);
        a = consoleLoggerFactory;
        consoleLoggerFactory.apply(name).debug("Using Verbose Console logging");
    }

    public static final class ConsoleLogger implements Logger {
        public final ConsoleLoggerKey a;
        public final PrintStream b;
        public final PrintStream c;

        public ConsoleLogger(ConsoleLoggerKey consoleLoggerKey, PrintStream printStream, PrintStream printStream2) {
            this.a = consoleLoggerKey;
            this.c = printStream;
            this.b = printStream2;
        }

        @Nullable
        public final String a(@Nullable String str, @Nullable Object... objArr) {
            if (str == null) {
                return null;
            }
            if (objArr != null && objArr.length != 0) {
                for (Object obj : objArr) {
                    str = str.replaceFirst("\\{\\}", Matcher.quoteReplacement(String.valueOf(obj)));
                }
            }
            return str;
        }

        @Override // reactor.util.Logger
        public synchronized void debug(String str) {
            if (this.a.b) {
                this.c.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), str);
            }
        }

        @Override // reactor.util.Logger
        public synchronized void error(String str) {
            this.b.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), str);
        }

        @Override // reactor.util.Logger
        public String getName() {
            return this.a.a;
        }

        @Override // reactor.util.Logger
        public synchronized void info(String str) {
            this.c.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), str);
        }

        @Override // reactor.util.Logger
        public boolean isDebugEnabled() {
            return this.a.b;
        }

        @Override // reactor.util.Logger
        public boolean isErrorEnabled() {
            return true;
        }

        @Override // reactor.util.Logger
        public boolean isInfoEnabled() {
            return true;
        }

        @Override // reactor.util.Logger
        public boolean isTraceEnabled() {
            return this.a.b;
        }

        @Override // reactor.util.Logger
        public boolean isWarnEnabled() {
            return true;
        }

        public String toString() {
            return "ConsoleLogger[name=" + getName() + ", verbose=" + this.a.b + "]";
        }

        @Override // reactor.util.Logger
        public synchronized void trace(String str) {
            if (this.a.b) {
                this.c.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), str);
            }
        }

        @Override // reactor.util.Logger
        public synchronized void warn(String str) {
            this.b.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), str);
        }

        @Override // reactor.util.Logger
        public synchronized void error(String str, Object... objArr) {
            this.b.format("[ERROR] (%s) %s\n", Thread.currentThread().getName(), a(str, objArr));
        }

        @Override // reactor.util.Logger
        public synchronized void info(String str, Object... objArr) {
            this.c.format("[ INFO] (%s) %s\n", Thread.currentThread().getName(), a(str, objArr));
        }

        @Override // reactor.util.Logger
        public synchronized void warn(String str, Object... objArr) {
            this.b.format("[ WARN] (%s) %s\n", Thread.currentThread().getName(), a(str, objArr));
        }

        public ConsoleLogger(ConsoleLoggerKey consoleLoggerKey) {
            this(consoleLoggerKey, System.out, System.err);
        }

        @Override // reactor.util.Logger
        public synchronized void debug(String str, Object... objArr) {
            if (this.a.b) {
                this.c.format("[DEBUG] (%s) %s\n", Thread.currentThread().getName(), a(str, objArr));
            }
        }

        @Override // reactor.util.Logger
        public synchronized void error(String str, Throwable th) {
            this.b.format("[ERROR] (%s) %s - %s\n", Thread.currentThread().getName(), str, th);
            th.printStackTrace(this.b);
        }

        @Override // reactor.util.Logger
        public synchronized void info(String str, Throwable th) {
            this.c.format("[ INFO] (%s) %s - %s\n", Thread.currentThread().getName(), str, th);
            th.printStackTrace(this.c);
        }

        @Override // reactor.util.Logger
        public synchronized void trace(String str, Object... objArr) {
            if (this.a.b) {
                this.c.format("[TRACE] (%s) %s\n", Thread.currentThread().getName(), a(str, objArr));
            }
        }

        @Override // reactor.util.Logger
        public synchronized void warn(String str, Throwable th) {
            this.b.format("[ WARN] (%s) %s - %s\n", Thread.currentThread().getName(), str, th);
            th.printStackTrace(this.b);
        }

        @Override // reactor.util.Logger
        public synchronized void debug(String str, Throwable th) {
            if (this.a.b) {
                this.c.format("[DEBUG] (%s) %s - %s\n", Thread.currentThread().getName(), str, th);
                th.printStackTrace(this.c);
            }
        }

        @Override // reactor.util.Logger
        public synchronized void trace(String str, Throwable th) {
            if (this.a.b) {
                this.c.format("[TRACE] (%s) %s - %s\n", Thread.currentThread().getName(), str, th);
                th.printStackTrace(this.c);
            }
        }
    }

    public static Logger getLogger(Class<?> cls) {
        return a.apply(cls.getName());
    }
}
