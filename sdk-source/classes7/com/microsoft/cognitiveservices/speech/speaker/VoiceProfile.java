package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class VoiceProfile implements AutoCloseable {
    public SafeHandle a;
    public boolean b = false;

    public VoiceProfile(long j) {
        this.a = null;
        Contracts.throwIfNull(j, "handle");
        this.a = new SafeHandle(j, SafeHandleType.VoiceProfile);
    }

    private final native long createVoiceProfileFromIdAndType(String str, int i, IntRef intRef);

    private final native long getId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getType(SafeHandle safeHandle, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.b) {
            return;
        }
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
        this.b = true;
    }

    public String getId() {
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getId(this.a, stringRef));
        return stringRef.getValue();
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public VoiceProfileType getType() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getType(this.a, intRef));
        return VoiceProfileType.values()[((int) intRef.getValue()) - 1];
    }

    public VoiceProfile(String str, VoiceProfileType voiceProfileType) {
        this.a = null;
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createVoiceProfileFromIdAndType(str, voiceProfileType.getValue(), intRef));
        this.a = new SafeHandle(intRef.getValue(), SafeHandleType.VoiceProfile);
    }
}
