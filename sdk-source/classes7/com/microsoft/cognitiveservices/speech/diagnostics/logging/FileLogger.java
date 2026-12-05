package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.Diagnostics;
import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class FileLogger {
    public static void setFilters() {
        Logger.a(new String[0]);
    }

    public static void setLevel(Level level) {
        Contracts.throwIfNull(level, "level");
        Logger.g(Logger.Type.File, level);
    }

    public static void start(String str) {
        Contracts.throwIfNullOrWhitespace(str, "filePath");
        start(str, false);
    }

    public static void stop() {
        Diagnostics.stopFileLogging();
    }

    public static void setFilters(String[] strArr) {
        Contracts.throwIfNull(strArr, "filters");
        Logger.a(strArr);
    }

    public static void start(String str, boolean z) {
        Contracts.throwIfNullOrWhitespace(str, "filePath");
        Diagnostics.startFileLogging(str, z);
    }
}
