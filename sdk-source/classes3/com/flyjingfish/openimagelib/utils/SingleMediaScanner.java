package com.flyjingfish.openimagelib.utils;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class SingleMediaScanner implements MediaScannerConnection.MediaScannerConnectionClient {
    public MediaScannerConnection a;
    public final String b;
    public final ScanListener c;

    public interface ScanListener {
        void onScanFinish();
    }

    public SingleMediaScanner(@Nullable Context context, @NonNull String str, @Nullable ScanListener scanListener) {
        this.b = str;
        this.c = scanListener;
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context, this);
        this.a = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
    public void onMediaScannerConnected() {
        this.a.scanFile(this.b, null);
    }

    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    public void onScanCompleted(String str, Uri uri) {
        this.a.disconnect();
        this.a = null;
        ScanListener scanListener = this.c;
        if (scanListener != null) {
            scanListener.onScanFinish();
        }
    }
}
