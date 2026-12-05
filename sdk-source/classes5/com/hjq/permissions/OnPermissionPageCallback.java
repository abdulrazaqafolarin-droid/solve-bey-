package com.hjq.permissions;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public interface OnPermissionPageCallback {
    void onGranted();

    default void onDenied() {
    }
}
