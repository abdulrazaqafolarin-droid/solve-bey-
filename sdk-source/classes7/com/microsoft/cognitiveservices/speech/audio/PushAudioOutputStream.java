package com.microsoft.cognitiveservices.speech.audio;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PushAudioOutputStream extends AudioOutputStream {
    public PushAudioOutputStreamCallback b;

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public PushAudioOutputStream(IntRef intRef, PushAudioOutputStreamCallback pushAudioOutputStreamCallback) {
        super(intRef);
        this.b = pushAudioOutputStreamCallback;
        Contracts.throwIfFail(setStreamCallbacks(getImpl()));
    }

    public static PushAudioOutputStream create(PushAudioOutputStreamCallback pushAudioOutputStreamCallback) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createPushAudioOutputStream(intRef));
        return new PushAudioOutputStream(intRef, pushAudioOutputStreamCallback);
    }

    private static final native long createPushAudioOutputStream(IntRef intRef);

    private final native long setStreamCallbacks(SafeHandle safeHandle);
}
