package com.google.zxing.client.result;

import com.google.zxing.Result;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class AddressBookDoCoMoResultParser extends AbstractDoCoMoResultParser {
    public static String i(String str) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf < 0) {
            return str;
        }
        return str.substring(iIndexOf + 1) + ' ' + str.substring(0, iIndexOf);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public AddressBookParsedResult parse(Result result) {
        String[] strArrG;
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith("MECARD:") || (strArrG = AbstractDoCoMoResultParser.g("N:", massagedText)) == null) {
            return null;
        }
        String strI = i(strArrG[0]);
        String strH = AbstractDoCoMoResultParser.h("SOUND:", massagedText, true);
        String[] strArrG2 = AbstractDoCoMoResultParser.g("TEL:", massagedText);
        String[] strArrG3 = AbstractDoCoMoResultParser.g("EMAIL:", massagedText);
        String strH2 = AbstractDoCoMoResultParser.h("NOTE:", massagedText, false);
        String[] strArrG4 = AbstractDoCoMoResultParser.g("ADR:", massagedText);
        String strH3 = AbstractDoCoMoResultParser.h("BDAY:", massagedText, true);
        return new AddressBookParsedResult(ResultParser.maybeWrap(strI), null, strH, strArrG2, null, strArrG3, null, null, strH2, strArrG4, null, AbstractDoCoMoResultParser.h("ORG:", massagedText, true), !ResultParser.isStringOfDigits(strH3, 8) ? null : strH3, null, AbstractDoCoMoResultParser.g("URL:", massagedText), null);
    }
}
