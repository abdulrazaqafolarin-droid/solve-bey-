package com.qonversion.android.sdk.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: AppLifeCycleHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/qonversion/android/sdk/internal/LifecycleDelegate;", "", "onAppBackground", "", "onAppForeground", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface LifecycleDelegate {
    void onAppBackground();

    void onAppForeground();
}
