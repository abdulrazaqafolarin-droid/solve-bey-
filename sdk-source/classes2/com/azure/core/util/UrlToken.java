package com.azure.core.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class UrlToken {
    public final String a;
    public final UrlTokenType b;

    public UrlToken(String str, UrlTokenType urlTokenType) {
        this.a = str;
        this.b = urlTokenType;
    }

    public static UrlToken b(String str) {
        return new UrlToken(str, UrlTokenType.HOST);
    }

    public static UrlToken c(String str) {
        return new UrlToken(str, UrlTokenType.PATH);
    }

    public static UrlToken d(String str) {
        return new UrlToken(str, UrlTokenType.PORT);
    }

    public static UrlToken e(String str) {
        return new UrlToken(str, UrlTokenType.QUERY);
    }

    public static UrlToken f(String str) {
        return new UrlToken(str, UrlTokenType.SCHEME);
    }

    public boolean a(UrlToken urlToken) {
        return urlToken != null && this.a.equals(urlToken.a) && this.b == urlToken.b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UrlToken) && a((UrlToken) obj);
    }

    public String g() {
        return this.a;
    }

    public UrlTokenType h() {
        return this.b;
    }

    public int hashCode() {
        String str = this.a;
        return (str == null ? 0 : str.hashCode()) ^ this.b.hashCode();
    }

    public String toString() {
        return "\"" + this.a + "\" (" + this.b + ")";
    }
}
