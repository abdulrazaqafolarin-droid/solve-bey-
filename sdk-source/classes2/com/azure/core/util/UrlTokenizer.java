package com.azure.core.util;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class UrlTokenizer {
    public final String a;
    public final int b;
    public UrlTokenizerState c;
    public int d;
    public UrlToken e;

    /* JADX INFO: renamed from: com.azure.core.util.UrlTokenizer$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[UrlTokenizerState.values().length];
            a = iArr;
            try {
                iArr[UrlTokenizerState.SCHEME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[UrlTokenizerState.SCHEME_OR_HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[UrlTokenizerState.HOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[UrlTokenizerState.PORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[UrlTokenizerState.PATH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[UrlTokenizerState.QUERY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public UrlTokenizer(String str, UrlTokenizerState urlTokenizerState) {
        this.a = str;
        this.b = str == null ? 0 : str.length();
        this.c = urlTokenizerState;
        this.d = 0;
        this.e = null;
    }

    public UrlToken a() {
        return this.e;
    }

    public final char b() {
        return this.a.charAt(this.d);
    }

    public final boolean c() {
        return this.d < this.b;
    }

    public boolean d() {
        String strSubstring;
        if (c()) {
            switch (AnonymousClass1.a[this.c.ordinal()]) {
                case 1:
                    this.e = UrlToken.f(i());
                    if (!c()) {
                        this.c = UrlTokenizerState.DONE;
                    } else {
                        this.c = UrlTokenizerState.HOST;
                    }
                    break;
                case 2:
                    String strH = h(true);
                    if (!c()) {
                        this.e = UrlToken.b(strH);
                        this.c = UrlTokenizerState.DONE;
                    } else {
                        char cB = b();
                        if (cB != ':') {
                            if (cB == '/') {
                                this.e = UrlToken.b(strH);
                                this.c = UrlTokenizerState.PATH;
                            } else if (cB == '?') {
                                this.e = UrlToken.b(strH);
                                this.c = UrlTokenizerState.QUERY;
                            }
                        } else if (!f(false)) {
                            this.e = UrlToken.b(strH);
                            this.c = UrlTokenizerState.PORT;
                        } else {
                            this.e = UrlToken.f(strH);
                            this.c = UrlTokenizerState.HOST;
                        }
                    }
                    break;
                case 3:
                    f(true);
                    this.e = UrlToken.b(h(true));
                    if (!c()) {
                        this.c = UrlTokenizerState.DONE;
                    } else {
                        char cB2 = b();
                        if (cB2 == ':') {
                            this.c = UrlTokenizerState.PORT;
                        } else if (cB2 != '/') {
                            this.c = UrlTokenizerState.QUERY;
                        } else {
                            this.c = UrlTokenizerState.PATH;
                        }
                    }
                    break;
                case 4:
                    if (b() == ':') {
                        e();
                    }
                    this.e = UrlToken.d(h(false));
                    if (!c()) {
                        this.c = UrlTokenizerState.DONE;
                    } else if (b() != '/') {
                        this.c = UrlTokenizerState.QUERY;
                    } else {
                        this.c = UrlTokenizerState.PATH;
                    }
                    break;
                case 5:
                    int iIndexOf = this.a.indexOf(63, this.d);
                    if (iIndexOf == -1) {
                        strSubstring = this.a.substring(this.d);
                        this.d = this.b;
                    } else {
                        String strSubstring2 = this.a.substring(this.d, iIndexOf);
                        this.d = iIndexOf;
                        strSubstring = strSubstring2;
                    }
                    this.e = UrlToken.c(strSubstring);
                    if (!c()) {
                        this.c = UrlTokenizerState.DONE;
                    } else {
                        this.c = UrlTokenizerState.QUERY;
                    }
                    break;
                case 6:
                    if (b() == '?') {
                        e();
                    }
                    this.e = UrlToken.e(g());
                    this.c = UrlTokenizerState.DONE;
                    break;
            }
        } else {
            this.e = null;
        }
        return this.e != null;
    }

    public final void e() {
        if (c()) {
            this.d++;
        }
    }

    public final boolean f(boolean z) {
        if (!"://".regionMatches(0, this.a, this.d, 3)) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.d += 3;
        return true;
    }

    public final String g() {
        int i2 = this.d;
        int i3 = this.b;
        if (i2 >= i3) {
            return "";
        }
        String strSubstring = this.a.substring(i2, i3);
        this.d = this.b;
        return strSubstring;
    }

    public final String h(boolean z) {
        if (!c()) {
            return "";
        }
        int i2 = this.d;
        while (c()) {
            char cB = b();
            if ((z && cB == ':') || cB == '/' || cB == '?') {
                return this.a.substring(i2, this.d);
            }
            e();
        }
        return this.a.substring(i2);
    }

    public final String i() {
        if (!c()) {
            return "";
        }
        int i2 = this.d;
        while (c()) {
            if (!Character.isLetterOrDigit(b())) {
                return this.a.substring(i2, this.d);
            }
            e();
        }
        return this.a.substring(i2);
    }
}
