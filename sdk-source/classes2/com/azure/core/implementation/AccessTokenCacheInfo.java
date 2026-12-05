package com.azure.core.implementation;

import com.azure.core.credential.AccessToken;
import java.time.OffsetDateTime;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AccessTokenCacheInfo {
    public final AccessToken a;
    public final OffsetDateTime b;

    public AccessTokenCacheInfo(AccessToken accessToken, OffsetDateTime offsetDateTime) {
        this.a = accessToken;
        this.b = offsetDateTime;
    }

    public AccessToken getCachedAccessToken() {
        return this.a;
    }

    public OffsetDateTime getNextTokenRefresh() {
        return this.b;
    }
}
