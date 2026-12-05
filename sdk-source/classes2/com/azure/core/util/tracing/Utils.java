package com.azure.core.util.tracing;

import com.azure.core.util.Context;
import com.azure.core.util.logging.ClientLogger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class Utils {
    public static final AutoCloseable a = new AutoCloseable() { // from class: com.azure.core.util.tracing.e
        @Override // java.lang.AutoCloseable
        public final void close() throws Exception {
            Utils.d();
        }
    };
    public static final ClientLogger b = new ClientLogger((Class<?>) Utils.class);

    public static void b(StartSpanOptions startSpanOptions, Context context) {
        String str = (String) c(context, Tracer.ENTITY_PATH_KEY, String.class);
        if (str != null) {
            startSpanOptions.setAttribute(Tracer.ENTITY_PATH_KEY, str);
        }
        String str2 = (String) c(context, Tracer.HOST_NAME_KEY, String.class);
        if (str2 != null) {
            startSpanOptions.setAttribute(Tracer.HOST_NAME_KEY, str2);
        }
        Long l = (Long) c(context, Tracer.MESSAGE_ENQUEUED_TIME, Long.class);
        if (l != null) {
            startSpanOptions.setAttribute(Tracer.MESSAGE_ENQUEUED_TIME, l);
        }
    }

    public static <T> T c(Context context, String str, Class<T> cls) {
        T t = (T) context.getData(str).orElse(null);
        if (t == null || !cls.isAssignableFrom(t.getClass())) {
            return null;
        }
        return t;
    }

    public static /* synthetic */ void d() throws Exception {
    }
}
