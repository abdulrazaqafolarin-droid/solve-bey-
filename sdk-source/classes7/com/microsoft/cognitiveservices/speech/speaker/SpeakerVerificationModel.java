package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeakerVerificationModel implements AutoCloseable {
    public boolean a = false;
    public SafeHandle b;

    static {
        Class<?> cls = SpeechConfig.speechConfigClass;
    }

    public SpeakerVerificationModel(IntRef intRef) {
        this.b = null;
        Contracts.throwIfNull(intRef, "modelHandle");
        this.b = new SafeHandle(intRef.getValue(), SafeHandleType.SpeakerVerificationModel);
    }

    private static final native long createSpeakerVerificationModel(IntRef intRef, SafeHandle safeHandle);

    public static SpeakerVerificationModel fromProfile(VoiceProfile voiceProfile) {
        Contracts.throwIfNull(voiceProfile, "profile cannot be null");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createSpeakerVerificationModel(intRef, voiceProfile.getImpl()));
        return new SpeakerVerificationModel(intRef);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.a) {
            return;
        }
        SafeHandle safeHandle = this.b;
        if (safeHandle != null) {
            safeHandle.close();
            this.b = null;
        }
        this.a = true;
    }

    public SafeHandle getImpl() {
        return this.b;
    }
}
