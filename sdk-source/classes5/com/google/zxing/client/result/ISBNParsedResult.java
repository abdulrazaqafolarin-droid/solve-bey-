package com.google.zxing.client.result;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public final class ISBNParsedResult extends ParsedResult {
    public final String b;

    public ISBNParsedResult(String str) {
        super(ParsedResultType.ISBN);
        this.b = str;
    }

    @Override // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        return this.b;
    }

    public String getISBN() {
        return this.b;
    }
}
