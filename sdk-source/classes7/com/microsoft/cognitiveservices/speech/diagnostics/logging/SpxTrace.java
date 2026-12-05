package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class SpxTrace {

    public static class CallerInfo {
        public String a;
        public int b;

        public CallerInfo(String str, int i) {
            this.a = str;
            this.b = i;
        }
    }

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public static void SPX_TRACE_ERROR(String str) {
        CallerInfo callerInfoC = c();
        SPX_TRACE_ERROR(str, b(new Object[0]), callerInfoC.b, callerInfoC.a);
    }

    public static void SPX_TRACE_INFO(String str) {
        CallerInfo callerInfoC = c();
        SPX_TRACE_INFO(str, b(new Object[0]), callerInfoC.b, callerInfoC.a);
    }

    public static void SPX_TRACE_VERBOSE(String str) {
        CallerInfo callerInfoC = c();
        SPX_TRACE_VERBOSE(str, b(new Object[0]), callerInfoC.b, callerInfoC.a);
    }

    public static void SPX_TRACE_WARNING(String str) {
        CallerInfo callerInfoC = c();
        SPX_TRACE_WARNING(str, b(new Object[0]), callerInfoC.b, callerInfoC.a);
    }

    public static void a(int i, String str, String str2, Object[] objArr, int i2, String str3) {
        Contracts.throwIfNull(str, "title");
        Contracts.throwIfNull(str2, "format");
        Contracts.throwIfNull(objArr, "args");
        Contracts.throwIfNull(str3, "file");
        Contracts.throwIfFail(logTraceString(i, str, str3, i2, String.format(str2, objArr)));
    }

    public static CallerInfo c() {
        String str = "";
        int lineNumber = 0;
        try {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[2];
            if (stackTraceElement != null) {
                String fileName = stackTraceElement.getFileName();
                try {
                    lineNumber = stackTraceElement.getLineNumber();
                    if (fileName != null) {
                        str = fileName;
                    }
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
        }
        return new CallerInfo(str, lineNumber);
    }

    private static final native long logTraceString(int i, String str, String str2, int i2, String str3);

    public static void SPX_TRACE_ERROR(String str, Object[] objArr, int i, String str2) {
        a(2, "SPX_TRACE_ERROR", str, objArr, i, str2);
    }

    public static void SPX_TRACE_INFO(String str, Object[] objArr, int i, String str2) {
        a(8, "SPX_TRACE_INFO", str, objArr, i, str2);
    }

    public static void SPX_TRACE_VERBOSE(String str, Object[] objArr, int i, String str2) {
        a(16, "SPX_TRACE_VERBOSE", str, objArr, i, str2);
    }

    public static void SPX_TRACE_WARNING(String str, Object[] objArr, int i, String str2) {
        a(4, "SPX_TRACE_WARNING", str, objArr, i, str2);
    }

    public static Object[] b(Object... objArr) {
        return objArr;
    }
}
