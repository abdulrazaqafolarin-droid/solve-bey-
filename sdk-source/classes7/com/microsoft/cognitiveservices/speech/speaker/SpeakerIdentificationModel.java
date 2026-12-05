package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeakerIdentificationModel implements AutoCloseable {
    public boolean a = false;
    public SafeHandle b;

    static {
        Class<?> cls = SpeechConfig.speechConfigClass;
    }

    public SpeakerIdentificationModel(IntRef intRef) {
        this.b = null;
        Contracts.throwIfNull(intRef, "modelHandle");
        this.b = new SafeHandle(intRef.getValue(), SafeHandleType.SpeakerIdentificationModel);
    }

    private static final native long createSpeakerIdentificationModel(IntRef intRef);

    public static SpeakerIdentificationModel fromProfiles(List<VoiceProfile> list) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfNull(list, "profiles cannot be null");
        Contracts.throwIfFail(createSpeakerIdentificationModel(intRef));
        Iterator<VoiceProfile> it = list.iterator();
        while (it.hasNext()) {
            Contracts.throwIfFail(speakerIdentificationModelAddProfile(intRef, it.next().getImpl()));
        }
        return new SpeakerIdentificationModel(intRef);
    }

    private static final native long speakerIdentificationModelAddProfile(IntRef intRef, SafeHandle safeHandle);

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
