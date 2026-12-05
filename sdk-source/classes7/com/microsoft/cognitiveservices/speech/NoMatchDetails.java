package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class NoMatchDetails {
    public NoMatchReason a;

    public NoMatchDetails(RecognitionResult recognitionResult) {
        Contracts.throwIfNull(recognitionResult, "result");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getResultReason(recognitionResult.getImpl(), intRef));
        this.a = NoMatchReason.values()[((int) intRef.getValue()) - 1];
    }

    public static NoMatchDetails fromResult(RecognitionResult recognitionResult) {
        return new NoMatchDetails(recognitionResult);
    }

    private final native long getResultReason(SafeHandle safeHandle, IntRef intRef);

    public NoMatchReason getReason() {
        return this.a;
    }

    public String toString() {
        return "NoMatchReason:" + this.a;
    }

    public void close() {
    }
}
