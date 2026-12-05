package com.mbridge.msdk.thrid.okhttp;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CookieJar.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface l {
    public static final l a = new a();

    /* JADX INFO: compiled from: CookieJar.java */
    public static class a implements l {
        @Override // com.mbridge.msdk.thrid.okhttp.l
        public void a(s sVar, List<k> list) {
        }

        @Override // com.mbridge.msdk.thrid.okhttp.l
        public List<k> a(s sVar) {
            return Collections.emptyList();
        }
    }

    List<k> a(s sVar);

    void a(s sVar, List<k> list);
}
