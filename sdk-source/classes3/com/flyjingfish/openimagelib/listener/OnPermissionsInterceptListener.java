package com.flyjingfish.openimagelib.listener;

import com.flyjingfish.openimagelib.OpenImageActivity;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface OnPermissionsInterceptListener {
    boolean hasPermissions(OpenImageActivity openImageActivity, String[] strArr);

    void requestPermission(OpenImageActivity openImageActivity, String[] strArr, OnRequestPermissionListener onRequestPermissionListener);
}
