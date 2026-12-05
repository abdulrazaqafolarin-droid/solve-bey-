package com.azure.core.exception;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class UnexpectedLengthException extends IllegalStateException {
    private final long bytesExpected;
    private final long bytesRead;

    public UnexpectedLengthException(String str, long j2, long j3) {
        super(str);
        this.bytesRead = j2;
        this.bytesExpected = j3;
    }

    public long getBytesExpected() {
        return this.bytesExpected;
    }

    public long getBytesRead() {
        return this.bytesRead;
    }
}
