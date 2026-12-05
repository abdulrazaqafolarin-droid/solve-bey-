package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechSynthesisWordBoundaryEventArgs {
    public String a;
    public long b;
    public long c;
    public long d;
    public long e;
    public String f;
    public SpeechSynthesisBoundaryType g;

    public SpeechSynthesisWordBoundaryEventArgs(long j) {
        Contracts.throwIfNull(j, "eventArgs");
        SafeHandle safeHandle = new SafeHandle(j, SafeHandleType.SynthesisEvent);
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getResultId(safeHandle, stringRef));
        this.a = stringRef.getValue();
        IntRef intRef = new IntRef(0L);
        IntRef intRef2 = new IntRef(0L);
        IntRef intRef3 = new IntRef(0L);
        IntRef intRef4 = new IntRef(0L);
        IntRef intRef5 = new IntRef(0L);
        Contracts.throwIfFail(getWordBoundaryEventValues(safeHandle, intRef, intRef2, intRef3, intRef4, intRef5));
        this.b = intRef.getValue();
        this.c = intRef2.getValue();
        long value = intRef3.getValue();
        this.d = value;
        if (value > 2147483647L) {
            this.d = -1L;
        }
        this.e = intRef4.getValue();
        this.g = SpeechSynthesisBoundaryType.values()[(int) intRef5.getValue()];
        this.f = getTextFromHandle(safeHandle);
        safeHandle.close();
    }

    private final native long getResultId(SafeHandle safeHandle, StringRef stringRef);

    private final native String getTextFromHandle(SafeHandle safeHandle);

    private final native long getWordBoundaryEventValues(SafeHandle safeHandle, IntRef intRef, IntRef intRef2, IntRef intRef3, IntRef intRef4, IntRef intRef5);

    public long getAudioOffset() {
        return this.b;
    }

    public SpeechSynthesisBoundaryType getBoundaryType() {
        return this.g;
    }

    public long getDuration() {
        return this.c;
    }

    public String getResultId() {
        return this.a;
    }

    public String getText() {
        return this.f;
    }

    public long getTextOffset() {
        return this.d;
    }

    public long getWordLength() {
        return this.e;
    }
}
