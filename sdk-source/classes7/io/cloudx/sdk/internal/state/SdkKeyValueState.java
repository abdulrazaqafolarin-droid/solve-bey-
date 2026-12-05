package io.cloudx.sdk.internal.state;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SdkKeyValueState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lio/cloudx/sdk/internal/state/SdkKeyValueState;", "", "<init>", "()V", "", "clear", "", "a", "Ljava/lang/String;", "getHashedUserId", "()Ljava/lang/String;", "setHashedUserId", "(Ljava/lang/String;)V", "hashedUserId", "", "b", "Ljava/util/Map;", "getUserKeyValues", "()Ljava/util/Map;", "userKeyValues", "c", "getAppKeyValues", "appKeyValues", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkKeyValueState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static volatile String hashedUserId;

    @NotNull
    public static final SdkKeyValueState INSTANCE = new SdkKeyValueState();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, String> userKeyValues = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, String> appKeyValues = new ConcurrentHashMap();

    public final void clear() {
        hashedUserId = null;
        userKeyValues.clear();
        appKeyValues.clear();
    }

    @NotNull
    public final Map<String, String> getAppKeyValues() {
        return appKeyValues;
    }

    @Nullable
    public final String getHashedUserId() {
        return hashedUserId;
    }

    @NotNull
    public final Map<String, String> getUserKeyValues() {
        return userKeyValues;
    }

    public final void setHashedUserId(@Nullable String str) {
        hashedUserId = str;
    }
}
