package com.azure.core.http;

import com.azure.core.util.Header;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class HttpHeader extends Header {
    public HttpHeader(String str, String str2) {
        super(str, str2);
    }

    public HttpHeader(String str, List<String> list) {
        super(str, list);
    }
}
