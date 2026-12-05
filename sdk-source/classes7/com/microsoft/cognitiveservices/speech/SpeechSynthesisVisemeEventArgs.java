package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechSynthesisVisemeEventArgs {
    public String a;
    public long b;
    public long c;
    public String d;

    public SpeechSynthesisVisemeEventArgs(long j) {
        Contracts.throwIfNull(j, "eventArgs");
        SafeHandle safeHandle = new SafeHandle(j, SafeHandleType.SynthesisEvent);
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getResultId(safeHandle, stringRef));
        this.a = stringRef.getValue();
        IntRef intRef = new IntRef(0L);
        IntRef intRef2 = new IntRef(0L);
        Contracts.throwIfFail(getVisemeEventValues(safeHandle, intRef, intRef2));
        this.b = intRef.getValue();
        this.c = intRef2.getValue();
        Contracts.throwIfFail(getAnimationFromHandle(safeHandle, stringRef));
        this.d = stringRef.getValue();
        safeHandle.close();
    }

    private final native long getAnimationFromHandle(SafeHandle safeHandle, StringRef stringRef);

    private final native long getResultId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getVisemeEventValues(SafeHandle safeHandle, IntRef intRef, IntRef intRef2);

    public String getAnimation() {
        return this.d;
    }

    public long getAudioOffset() {
        return this.b;
    }

    public String getResultId() {
        return this.a;
    }

    public long getVisemeId() {
        return this.c;
    }
}
