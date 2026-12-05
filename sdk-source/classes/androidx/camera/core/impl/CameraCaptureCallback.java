package androidx.camera.core.impl;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
public abstract class CameraCaptureCallback {
    public void onCaptureCancelled(int i) {
    }

    public void onCaptureStarted(int i) {
    }

    public void onCaptureCompleted(int i, @NonNull CameraCaptureResult cameraCaptureResult) {
    }

    public void onCaptureFailed(int i, @NonNull CameraCaptureFailure cameraCaptureFailure) {
    }

    public void onCaptureProcessProgressed(int i, int i2) {
    }
}
