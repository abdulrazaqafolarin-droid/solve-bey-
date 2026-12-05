package com.microsoft.cognitiveservices.speech.translation;

import com.microsoft.cognitiveservices.speech.ResultReason;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class TranslationSynthesisResult {
    public byte[] a;
    public SafeHandle b;
    public ResultReason c;

    public TranslationSynthesisResult(long j) {
        Contracts.throwIfNull(j, "result");
        this.b = new SafeHandle(j, SafeHandleType.RecognitionResult);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getResultReason(this.b, intRef));
        this.c = ResultReason.values()[(int) intRef.getValue()];
        IntRef intRef2 = new IntRef(0L);
        this.a = getAudio(this.b, intRef2);
        Contracts.throwIfFail(intRef2.getValue());
    }

    private final native byte[] getAudio(SafeHandle safeHandle, IntRef intRef);

    private final native long getResultReason(SafeHandle safeHandle, IntRef intRef);

    public void close() {
        SafeHandle safeHandle = this.b;
        if (safeHandle != null) {
            safeHandle.close();
        }
        this.b = null;
    }

    public byte[] getAudio() {
        return this.a;
    }

    public ResultReason getReason() {
        return this.c;
    }

    public String toString() {
        return "TranslationSynthesisResult Reason:" + this.c + " Audio.length:" + this.a.length + ".";
    }
}
