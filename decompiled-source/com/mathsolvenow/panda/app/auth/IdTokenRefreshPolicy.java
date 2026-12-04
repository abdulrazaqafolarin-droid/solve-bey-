package com.mathsolvenow.panda.app.auth;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IdTokenRefreshPolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\u0015\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/IdTokenRefreshPolicy;", "", "<init>", "()V", "REFRESH_THRESHOLD_MS", "", "needsForceRefresh", "", "expiresAtMillis", "nowMillis", "(Ljava/lang/Long;J)Z", "expirationSeconds", "(J)Ljava/lang/Long;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdTokenRefreshPolicy {

    @NotNull
    public static final IdTokenRefreshPolicy INSTANCE = new IdTokenRefreshPolicy();
    public static final long REFRESH_THRESHOLD_MS = 600000;

    @Nullable
    public final Long expiresAtMillis(long expirationSeconds) {
        if (expirationSeconds > 0) {
            return Long.valueOf(expirationSeconds * 1000);
        }
        return null;
    }

    public final boolean needsForceRefresh(@Nullable Long expiresAtMillis, long nowMillis) {
        return expiresAtMillis == null || expiresAtMillis.longValue() <= 0 || nowMillis + REFRESH_THRESHOLD_MS >= expiresAtMillis.longValue();
    }
}
