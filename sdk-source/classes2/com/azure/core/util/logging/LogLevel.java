package com.azure.core.util.logging;

import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.service.WakedResultReceiver;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public enum LogLevel {
    VERBOSE(1, "1", "verbose", "debug"),
    INFORMATIONAL(2, WakedResultReceiver.WAKE_TYPE_KEY, "info", TtmlNode.TAG_INFORMATION, "informational"),
    WARNING(3, "3", "warn", "warning"),
    ERROR(4, "4", "err", "error"),
    NOT_SET(5, "5");

    public static final HashMap<String, LogLevel> a = new HashMap<>();
    private final String[] allowedLogLevelVariables;
    private final int numericValue;

    static {
        for (LogLevel logLevel : values()) {
            for (String str : logLevel.allowedLogLevelVariables) {
                a.put(str, logLevel);
            }
        }
    }

    LogLevel(int i2, String... strArr) {
        this.numericValue = i2;
        this.allowedLogLevelVariables = strArr;
    }

    public static LogLevel fromString(String str) {
        if (str == null) {
            return NOT_SET;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        HashMap<String, LogLevel> map = a;
        if (map.containsKey(lowerCase)) {
            return map.get(lowerCase);
        }
        throw new IllegalArgumentException("We currently do not support the log level you set. LogLevel: " + str);
    }

    public int getLogLevel() {
        return this.numericValue;
    }
}
