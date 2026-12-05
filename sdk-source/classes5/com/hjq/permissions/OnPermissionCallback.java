package com.hjq.permissions;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public interface OnPermissionCallback {
    void onGranted(@NonNull List<String> list, boolean z);

    default void onDenied(@NonNull List<String> list, boolean z) {
    }
}
