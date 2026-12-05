package com.android.billingclient.api;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AccountIdentifiers {

    @Nullable
    public final String a;

    @Nullable
    public final String b;

    public AccountIdentifiers(@Nullable String str, @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    @Nullable
    public String getObfuscatedAccountId() {
        return this.a;
    }

    @Nullable
    public String getObfuscatedProfileId() {
        return this.b;
    }
}
