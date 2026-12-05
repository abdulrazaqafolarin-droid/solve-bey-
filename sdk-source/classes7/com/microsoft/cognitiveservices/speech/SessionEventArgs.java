package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SessionEventArgs {
    public String a;
    public final int b = 36;
    public final int c = 37;
    protected SafeHandle eventHandle;

    public SessionEventArgs(long j) {
        this.eventHandle = null;
        Contracts.throwIfNull(j, "eventArgs");
        this.eventHandle = new SafeHandle(j, SafeHandleType.Event);
        a(false);
    }

    private void a(boolean z) {
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getSessionId(this.eventHandle, stringRef, 37));
        String value = stringRef.getValue();
        this.a = value;
        Contracts.throwIfNull(value, "SessionId");
        if (z) {
            close();
        }
    }

    private final native long getSessionId(SafeHandle safeHandle, StringRef stringRef, int i);

    public void close() {
        SafeHandle safeHandle = this.eventHandle;
        if (safeHandle != null) {
            safeHandle.close();
            this.eventHandle = null;
        }
    }

    public String getSessionId() {
        return this.a;
    }

    public String toString() {
        return "SessionId: " + this.a + ".";
    }

    public SessionEventArgs(long j, boolean z) {
        this.eventHandle = null;
        Contracts.throwIfNull(j, "eventArgs");
        this.eventHandle = new SafeHandle(j, SafeHandleType.Event);
        a(z);
    }
}
