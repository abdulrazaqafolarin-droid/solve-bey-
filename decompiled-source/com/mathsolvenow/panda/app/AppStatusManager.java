package com.mathsolvenow.panda.app;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AppStatusManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/app/AppStatusManager;", "", "<init>", "()V", "", "APP_FORCE_KILLED", "I", "APP_NORMAL", "a", "getAppStatus", "()I", "setAppStatus", "(I)V", "appStatus", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppStatusManager {
    public static final int APP_FORCE_KILLED = 0;
    public static final int APP_NORMAL = 1;

    @NotNull
    public static final AppStatusManager INSTANCE = new AppStatusManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static int appStatus;

    public final int getAppStatus() {
        return appStatus;
    }

    public final void setAppStatus(int i) {
        appStatus = i;
    }
}
