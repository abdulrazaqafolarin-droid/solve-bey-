package com.azure.core.implementation.http.rest;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class UrlEscapers {
    public static final PercentEscaper PATH_ESCAPER = new PercentEscaper("-._~!$&'()*+,;=:@", false);
    public static final PercentEscaper QUERY_ESCAPER = new PercentEscaper("-._~/?", false);
    public static final PercentEscaper FORM_ESCAPER = new PercentEscaper("-._~", true);
}
