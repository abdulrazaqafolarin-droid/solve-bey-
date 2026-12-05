package com.google.zxing.client.result;

import com.google.zxing.Result;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class BookmarkDoCoMoResultParser extends AbstractDoCoMoResultParser {
    @Override // com.google.zxing.client.result.ResultParser
    public URIParsedResult parse(Result result) {
        String text = result.getText();
        if (!text.startsWith("MEBKM:")) {
            return null;
        }
        String strH = AbstractDoCoMoResultParser.h("TITLE:", text, true);
        String[] strArrG = AbstractDoCoMoResultParser.g("URL:", text);
        if (strArrG == null) {
            return null;
        }
        String str = strArrG[0];
        if (URIResultParser.g(str)) {
            return new URIParsedResult(str, strH);
        }
        return null;
    }
}
