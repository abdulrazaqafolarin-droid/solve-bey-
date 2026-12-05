package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class Grammar implements AutoCloseable {
    public SafeHandle a;
    public boolean b = false;

    public Grammar(long j) {
        this.a = null;
        Contracts.throwIfNull(j, "grammarHandleValue");
        this.a = new SafeHandle(j, SafeHandleType.Grammar);
    }

    private void a(boolean z) {
        SafeHandle safeHandle;
        if (this.b) {
            return;
        }
        if (z && (safeHandle = this.a) != null) {
            safeHandle.close();
            this.a = null;
        }
        this.b = true;
    }

    private static final native long fromStorageId(IntRef intRef, String str);

    public static Grammar fromStorageId(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromStorageId(intRef, str));
        return new Grammar(intRef.getValue());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        a(true);
    }

    public SafeHandle getImpl() {
        return this.a;
    }
}
