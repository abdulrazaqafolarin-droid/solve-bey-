package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ConnectionEventArgs extends SessionEventArgs {
    public ConnectionEventArgs(long j) {
        super(j);
        a(false);
    }

    public final void a(boolean z) {
        if (z) {
            super.close();
        }
    }

    public ConnectionEventArgs(long j, boolean z) {
        super(j);
        a(z);
    }
}
