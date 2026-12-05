package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class AddressBookAUResultParser extends ResultParser {
    public static String[] g(String str, String str2) {
        ArrayList arrayList = null;
        for (int i = 1; i <= 3; i++) {
            String strD = ResultParser.d(str + i + ':', str2, '\r', true);
            if (strD == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(3);
            }
            arrayList.add(strD);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(ResultParser.e);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public AddressBookParsedResult parse(Result result) {
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.contains("MEMORY") || !massagedText.contains("\r\n")) {
            return null;
        }
        String strD = ResultParser.d("NAME1:", massagedText, '\r', true);
        String strD2 = ResultParser.d("NAME2:", massagedText, '\r', true);
        String[] strArrG = g("TEL", massagedText);
        String[] strArrG2 = g("MAIL", massagedText);
        String strD3 = ResultParser.d("MEMORY:", massagedText, '\r', false);
        String strD4 = ResultParser.d("ADD:", massagedText, '\r', true);
        return new AddressBookParsedResult(ResultParser.maybeWrap(strD), null, strD2, strArrG, null, strArrG2, null, null, strD3, strD4 != null ? new String[]{strD4} : null, null, null, null, null, null, null);
    }
}
