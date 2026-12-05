package com.google.zxing.client.result;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
abstract class AbstractDoCoMoResultParser extends ResultParser {
    public static String[] g(String str, String str2) {
        return ResultParser.c(str, str2, ';', true);
    }

    public static String h(String str, String str2, boolean z) {
        return ResultParser.d(str, str2, ';', z);
    }
}
