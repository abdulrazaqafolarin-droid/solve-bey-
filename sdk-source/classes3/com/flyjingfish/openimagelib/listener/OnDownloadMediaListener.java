package com.flyjingfish.openimagelib.listener;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface OnDownloadMediaListener {
    void onDownloadFailed();

    void onDownloadProgress(int i);

    void onDownloadStart(boolean z2);

    void onDownloadSuccess(String str);
}
