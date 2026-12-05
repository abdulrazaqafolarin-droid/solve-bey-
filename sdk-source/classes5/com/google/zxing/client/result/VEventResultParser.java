package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class VEventResultParser extends ResultParser {
    public static String g(CharSequence charSequence, String str) {
        List<String> listJ = VCardResultParser.j(charSequence, str, true, false);
        if (listJ == null || listJ.isEmpty()) {
            return null;
        }
        return listJ.get(0);
    }

    public static String[] h(CharSequence charSequence, String str) {
        List<List<String>> listK = VCardResultParser.k(charSequence, str, true, false);
        if (listK == null || listK.isEmpty()) {
            return null;
        }
        int size = listK.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = listK.get(i).get(0);
        }
        return strArr;
    }

    public static String i(String str) {
        if (str != null) {
            return (str.startsWith("mailto:") || str.startsWith("MAILTO:")) ? str.substring(7) : str;
        }
        return str;
    }

    @Override // com.google.zxing.client.result.ResultParser
    public CalendarParsedResult parse(Result result) {
        double d;
        double d2;
        String massagedText = ResultParser.getMassagedText(result);
        if (massagedText.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String strG = g("SUMMARY", massagedText);
        String strG2 = g("DTSTART", massagedText);
        if (strG2 == null) {
            return null;
        }
        String strG3 = g("DTEND", massagedText);
        String strG4 = g("DURATION", massagedText);
        String strG5 = g("LOCATION", massagedText);
        String strI = i(g("ORGANIZER", massagedText));
        String[] strArrH = h("ATTENDEE", massagedText);
        if (strArrH != null) {
            for (int i = 0; i < strArrH.length; i++) {
                strArrH[i] = i(strArrH[i]);
            }
        }
        String strG6 = g("DESCRIPTION", massagedText);
        String strG7 = g("GEO", massagedText);
        if (strG7 == null) {
            d = Double.NaN;
            d2 = Double.NaN;
        } else {
            int iIndexOf = strG7.indexOf(59);
            if (iIndexOf < 0) {
                return null;
            }
            try {
                d = Double.parseDouble(strG7.substring(0, iIndexOf));
                d2 = Double.parseDouble(strG7.substring(iIndexOf + 1));
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new CalendarParsedResult(strG, strG2, strG3, strG4, strG5, strI, strArrH, strG6, d, d2);
    }
}
