package androidx.media3.common;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@UnstableApi
public interface OnInputFrameProcessedListener {
    void onInputFrameProcessed(int i, long j) throws VideoFrameProcessingException;
}
