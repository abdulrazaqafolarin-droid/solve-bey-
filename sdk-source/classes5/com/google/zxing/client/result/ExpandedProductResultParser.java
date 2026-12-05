package com.google.zxing.client.result;

import com.google.common.base.Ascii;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import java.util.HashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ExpandedProductResultParser extends ResultParser {
    public static String g(int i, String str) {
        if (str.charAt(i) != '(') {
            return null;
        }
        String strSubstring = str.substring(i + 1);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            char cCharAt = strSubstring.charAt(i2);
            if (cCharAt == ')') {
                return sb.toString();
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String h(int i, String str) {
        StringBuilder sb = new StringBuilder();
        String strSubstring = str.substring(i);
        for (int i2 = 0; i2 < strSubstring.length(); i2++) {
            char cCharAt = strSubstring.charAt(i2);
            if (cCharAt != '(') {
                sb.append(cCharAt);
            } else {
                if (g(i2, strSubstring) != null) {
                    break;
                }
                sb.append('(');
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.zxing.client.result.ResultParser
    public ExpandedProductParsedResult parse(Result result) {
        if (result.getBarcodeFormat() != BarcodeFormat.RSS_EXPANDED) {
            return null;
        }
        String massagedText = ResultParser.getMassagedText(result);
        HashMap map = new HashMap();
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strSubstring = null;
        String strSubstring2 = null;
        String strSubstring3 = null;
        String strSubstring4 = null;
        int length = 0;
        while (length < massagedText.length()) {
            String strG = g(length, massagedText);
            if (strG == null) {
                return null;
            }
            int length2 = length + strG.length() + 2;
            String strH = h(length2, massagedText);
            length = length2 + strH.length();
            byte b = -1;
            switch (strG.hashCode()) {
                case 1536:
                    if (strG.equals("00")) {
                        b = 0;
                    }
                    break;
                case 1537:
                    if (strG.equals("01")) {
                        b = 1;
                    }
                    break;
                case 1567:
                    if (strG.equals("10")) {
                        b = 2;
                    }
                    break;
                case 1568:
                    if (strG.equals("11")) {
                        b = 3;
                    }
                    break;
                case 1570:
                    if (strG.equals("13")) {
                        b = 4;
                    }
                    break;
                case 1572:
                    if (strG.equals("15")) {
                        b = 5;
                    }
                    break;
                case 1574:
                    if (strG.equals("17")) {
                        b = 6;
                    }
                    break;
                case 1567966:
                    if (strG.equals("3100")) {
                        b = 7;
                    }
                    break;
                case 1567967:
                    if (strG.equals("3101")) {
                        b = 8;
                    }
                    break;
                case 1567968:
                    if (strG.equals("3102")) {
                        b = 9;
                    }
                    break;
                case 1567969:
                    if (strG.equals("3103")) {
                        b = 10;
                    }
                    break;
                case 1567970:
                    if (strG.equals("3104")) {
                        b = Ascii.VT;
                    }
                    break;
                case 1567971:
                    if (strG.equals("3105")) {
                        b = Ascii.FF;
                    }
                    break;
                case 1567972:
                    if (strG.equals("3106")) {
                        b = Ascii.CR;
                    }
                    break;
                case 1567973:
                    if (strG.equals("3107")) {
                        b = Ascii.SO;
                    }
                    break;
                case 1567974:
                    if (strG.equals("3108")) {
                        b = Ascii.SI;
                    }
                    break;
                case 1567975:
                    if (strG.equals("3109")) {
                        b = Ascii.DLE;
                    }
                    break;
                case 1568927:
                    if (strG.equals("3200")) {
                        b = 17;
                    }
                    break;
                case 1568928:
                    if (strG.equals("3201")) {
                        b = Ascii.DC2;
                    }
                    break;
                case 1568929:
                    if (strG.equals("3202")) {
                        b = 19;
                    }
                    break;
                case 1568930:
                    if (strG.equals("3203")) {
                        b = Ascii.DC4;
                    }
                    break;
                case 1568931:
                    if (strG.equals("3204")) {
                        b = Ascii.NAK;
                    }
                    break;
                case 1568932:
                    if (strG.equals("3205")) {
                        b = Ascii.SYN;
                    }
                    break;
                case 1568933:
                    if (strG.equals("3206")) {
                        b = Ascii.ETB;
                    }
                    break;
                case 1568934:
                    if (strG.equals("3207")) {
                        b = Ascii.CAN;
                    }
                    break;
                case 1568935:
                    if (strG.equals("3208")) {
                        b = Ascii.EM;
                    }
                    break;
                case 1568936:
                    if (strG.equals("3209")) {
                        b = Ascii.SUB;
                    }
                    break;
                case 1575716:
                    if (strG.equals("3920")) {
                        b = Ascii.ESC;
                    }
                    break;
                case 1575717:
                    if (strG.equals("3921")) {
                        b = Ascii.FS;
                    }
                    break;
                case 1575718:
                    if (strG.equals("3922")) {
                        b = Ascii.GS;
                    }
                    break;
                case 1575719:
                    if (strG.equals("3923")) {
                        b = Ascii.RS;
                    }
                    break;
                case 1575747:
                    if (strG.equals("3930")) {
                        b = Ascii.US;
                    }
                    break;
                case 1575748:
                    if (strG.equals("3931")) {
                        b = 32;
                    }
                    break;
                case 1575749:
                    if (strG.equals("3932")) {
                        b = 33;
                    }
                    break;
                case 1575750:
                    if (strG.equals("3933")) {
                        b = 34;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    str2 = strH;
                    continue;
                case 1:
                    str = strH;
                    continue;
                case 2:
                    str3 = strH;
                    continue;
                case 3:
                    str4 = strH;
                    continue;
                case 4:
                    str5 = strH;
                    continue;
                case 5:
                    str6 = strH;
                    continue;
                case 6:
                    str7 = strH;
                    continue;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    strSubstring = strG.substring(3);
                    str9 = ExpandedProductParsedResult.KILOGRAM;
                    break;
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    strSubstring = strG.substring(3);
                    str9 = ExpandedProductParsedResult.POUND;
                    break;
                case 27:
                case 28:
                case 29:
                case 30:
                    strSubstring3 = strG.substring(3);
                    strSubstring2 = strH;
                    continue;
                case 31:
                case 32:
                case 33:
                case 34:
                    if (strH.length() < 4) {
                        return null;
                    }
                    strSubstring2 = strH.substring(3);
                    strSubstring4 = strH.substring(0, 3);
                    strSubstring3 = strG.substring(3);
                    continue;
                    break;
                default:
                    map.put(strG, strH);
                    continue;
            }
            str8 = strH;
        }
        return new ExpandedProductParsedResult(massagedText, str, str2, str3, str4, str5, str6, str7, str8, str9, strSubstring, strSubstring2, strSubstring3, strSubstring4, map);
    }
}
