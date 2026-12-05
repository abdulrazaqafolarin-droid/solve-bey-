package com.microsoft.cognitiveservices.speech.diagnostics.logging;

import com.microsoft.cognitiveservices.speech.Diagnostics;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class MemoryLogger {
    public static List<String> dump() {
        ArrayList arrayList = new ArrayList();
        long jC = Logger.c();
        for (long jD = Logger.d(); jD < jC; jD++) {
            arrayList.add(Logger.b(jD));
        }
        return arrayList;
    }

    public static void setFilters() {
        Logger.h(new String[0]);
    }

    public static void setLevel(Level level) {
        Contracts.throwIfNull(level, "level");
        Logger.g(Logger.Type.Memory, level);
    }

    public static void start() {
        Diagnostics.startMemoryLogging();
    }

    public static void stop() {
        Diagnostics.stopMemoryLogging();
    }

    public static void dump(OutputStream outputStream) throws IOException {
        Contracts.throwIfNull(outputStream, "outStream");
        long jC = Logger.c();
        for (long jD = Logger.d(); jD < jC; jD++) {
            outputStream.write(Logger.b(jD).getBytes());
        }
    }

    public static void setFilters(String[] strArr) {
        Contracts.throwIfNull(strArr, "filters");
        Logger.h(strArr);
    }

    public static void dump(String str) {
        Contracts.throwIfNullOrWhitespace(str, "filePath");
        Diagnostics.dumpMemoryLog(str, "", false, false);
    }
}
