package com.azure.core.credential;

import java.time.OffsetDateTime;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AccessToken {
    public final String a;
    public final OffsetDateTime b;
    public final OffsetDateTime c;

    public AccessToken(String str, OffsetDateTime offsetDateTime) {
        this.a = str;
        this.b = offsetDateTime;
        this.c = null;
    }

    public OffsetDateTime getExpiresAt() {
        return this.b;
    }

    public OffsetDateTime getRefreshAt() {
        return this.c;
    }

    public String getToken() {
        return this.a;
    }

    public boolean isExpired() {
        return OffsetDateTime.now().isAfter(this.b);
    }

    public AccessToken(String str, OffsetDateTime offsetDateTime, OffsetDateTime offsetDateTime2) {
        this.a = str;
        this.b = offsetDateTime;
        this.c = offsetDateTime2;
    }
}
