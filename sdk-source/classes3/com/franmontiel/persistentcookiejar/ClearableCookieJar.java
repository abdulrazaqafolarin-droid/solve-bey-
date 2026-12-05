package com.franmontiel.persistentcookiejar;

import okhttp3.CookieJar;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface ClearableCookieJar extends CookieJar {
    void clear();

    void clearSession();
}
