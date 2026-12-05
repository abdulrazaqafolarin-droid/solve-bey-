package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechSynthesisEventArgs implements AutoCloseable {
    public SpeechSynthesisResult a;
    public SafeHandle b;

    public SpeechSynthesisEventArgs(long j) {
        Contracts.throwIfNull(j, "eventArgs");
        this.b = new SafeHandle(j, SafeHandleType.SynthesisEvent);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getSynthesisResult(this.b, intRef));
        this.a = new SpeechSynthesisResult(intRef);
    }

    private final native long getSynthesisResult(SafeHandle safeHandle, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        SafeHandle safeHandle = this.b;
        if (safeHandle != null) {
            safeHandle.close();
            this.b = null;
        }
        SpeechSynthesisResult speechSynthesisResult = this.a;
        if (speechSynthesisResult != null) {
            speechSynthesisResult.close();
            this.a = null;
        }
    }

    public SpeechSynthesisResult getResult() {
        return this.a;
    }
}
