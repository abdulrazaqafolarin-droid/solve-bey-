package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class BizcardResultParser extends AbstractDoCoMoResultParser {
    public static String i(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }

    public static String[] j(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    @Override // com.google.zxing.client.result.ResultParser
    public AddressBookParsedResult parse(Result result) {
        String massagedText = ResultParser.getMassagedText(result);
        if (!massagedText.startsWith("BIZCARD:")) {
            return null;
        }
        String strI = i(AbstractDoCoMoResultParser.h("N:", massagedText, true), AbstractDoCoMoResultParser.h("X:", massagedText, true));
        String strH = AbstractDoCoMoResultParser.h("T:", massagedText, true);
        String strH2 = AbstractDoCoMoResultParser.h("C:", massagedText, true);
        return new AddressBookParsedResult(ResultParser.maybeWrap(strI), null, null, j(AbstractDoCoMoResultParser.h("B:", massagedText, true), AbstractDoCoMoResultParser.h("M:", massagedText, true), AbstractDoCoMoResultParser.h("F:", massagedText, true)), null, ResultParser.maybeWrap(AbstractDoCoMoResultParser.h("E:", massagedText, true)), null, null, null, AbstractDoCoMoResultParser.g("A:", massagedText), null, strH2, null, strH, null, null);
    }
}
