package com.google.zxing.client.result;

import com.google.zxing.Result;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class WifiResultParser extends ResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public WifiParsedResult parse(Result result) {
        String strSubstring;
        String strD;
        String str;
        boolean z;
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith("WIFI:") || (strD = ResultParser.d("S:", (strSubstring = massagedText.substring(5)), ';', false)) == null || strD.isEmpty()) {
            return null;
        }
        String strD2 = ResultParser.d("P:", strSubstring, ';', false);
        String strD3 = ResultParser.d("T:", strSubstring, ';', false);
        if (strD3 == null) {
            strD3 = "nopass";
        }
        String str2 = strD3;
        String strD4 = ResultParser.d("PH2:", strSubstring, ';', false);
        String strD5 = ResultParser.d("H:", strSubstring, ';', false);
        if (strD5 != null) {
            if (strD4 != null || "true".equalsIgnoreCase(strD5) || "false".equalsIgnoreCase(strD5)) {
                str = strD4;
                z = Boolean.parseBoolean(strD5);
            } else {
                str = strD5;
            }
            return new WifiParsedResult(str2, strD, strD2, z, ResultParser.d("I:", strSubstring, ';', false), ResultParser.d("A:", strSubstring, ';', false), ResultParser.d("E:", strSubstring, ';', false), str);
        }
        str = strD4;
        z = false;
        return new WifiParsedResult(str2, strD, strD2, z, ResultParser.d("I:", strSubstring, ';', false), ResultParser.d("A:", strSubstring, ';', false), ResultParser.d("E:", strSubstring, ';', false), str);
    }
}
