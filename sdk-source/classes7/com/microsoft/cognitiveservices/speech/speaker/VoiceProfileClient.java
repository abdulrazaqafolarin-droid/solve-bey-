package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class VoiceProfileClient implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b = null;
    public boolean c = false;

    public VoiceProfileClient(SpeechConfig speechConfig) {
        this.a = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createFromConfig(intRef, speechConfig.getImpl()));
        this.a = new SafeHandle(intRef.getValue(), SafeHandleType.VoiceProfileClient);
        k();
    }

    private final native long createFromConfig(IntRef intRef, SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long createVoiceProfile(SafeHandle safeHandle, int i, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long deleteVoiceProfile(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long enrollVoiceProfile(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long getActivationPhrases(SafeHandle safeHandle, int i, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long getProfilesJson(SafeHandle safeHandle, int i, StringRef stringRef, IntRef intRef);

    private final native long getPropertyBagFromHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long resetVoiceProfile(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long retrieveEnrollmentResult(SafeHandle safeHandle, String str, int i, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
        PropertyCollection propertyCollection = this.b;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.b = null;
        }
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
        AsyncThreadService.shutdown();
        this.c = true;
    }

    public Future<VoiceProfile> createProfileAsync(final VoiceProfileType voiceProfileType, final String str) {
        return AsyncThreadService.submit(new Callable<VoiceProfile>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfile call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.createVoiceProfile(voiceProfileClient.a, voiceProfileType.getValue(), str, intRef));
                return new VoiceProfile(intRef.getValue());
            }
        });
    }

    public Future<VoiceProfileResult> deleteProfileAsync(final VoiceProfile voiceProfile) {
        return AsyncThreadService.submit(new Callable<VoiceProfileResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfileResult call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.deleteVoiceProfile(voiceProfileClient.a, voiceProfile.getImpl(), intRef));
                return new VoiceProfileResult(intRef.getValue());
            }
        });
    }

    public Future<VoiceProfileEnrollmentResult> enrollProfileAsync(final VoiceProfile voiceProfile, final AudioConfig audioConfig) {
        return AsyncThreadService.submit(new Callable<VoiceProfileEnrollmentResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfileEnrollmentResult call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.enrollVoiceProfile(voiceProfileClient.a, voiceProfile.getImpl(), audioConfig.getImpl(), intRef));
                return new VoiceProfileEnrollmentResult(intRef.getValue());
            }
        });
    }

    public Future<VoiceProfilePhraseResult> getActivationPhrasesAsync(final VoiceProfileType voiceProfileType, final String str) {
        return AsyncThreadService.submit(new Callable<VoiceProfilePhraseResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfilePhraseResult call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.getActivationPhrases(voiceProfileClient.a, voiceProfileType.getValue(), str, intRef));
                return new VoiceProfilePhraseResult(intRef.getValue());
            }
        });
    }

    public Future<List<VoiceProfile>> getAllProfilesAsync(final VoiceProfileType voiceProfileType) {
        return AsyncThreadService.submit(new Callable<List<VoiceProfile>>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.7
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<VoiceProfile> call() {
                ArrayList arrayList = new ArrayList();
                StringRef stringRef = new StringRef("");
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.getProfilesJson(voiceProfileClient.a, voiceProfileType.getValue(), stringRef, intRef));
                if (!stringRef.getValue().isEmpty()) {
                    Iterator it = Arrays.asList(stringRef.getValue().split("\\|")).iterator();
                    while (it.hasNext()) {
                        arrayList.add(new VoiceProfile((String) it.next(), voiceProfileType));
                    }
                }
                return arrayList;
            }
        });
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public PropertyCollection getProperties() {
        return this.b;
    }

    public final void k() {
        AsyncThreadService.initialize();
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromHandle(this.a, intRef));
        this.b = new PropertyCollection(intRef);
    }

    public Future<VoiceProfileResult> resetProfileAsync(final VoiceProfile voiceProfile) {
        return AsyncThreadService.submit(new Callable<VoiceProfileResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfileResult call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.resetVoiceProfile(voiceProfileClient.a, voiceProfile.getImpl(), intRef));
                return new VoiceProfileResult(intRef.getValue());
            }
        });
    }

    public Future<VoiceProfileEnrollmentResult> retrieveEnrollmentResultAsync(final VoiceProfile voiceProfile) {
        return AsyncThreadService.submit(new Callable<VoiceProfileEnrollmentResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.VoiceProfileClient.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public VoiceProfileEnrollmentResult call() {
                IntRef intRef = new IntRef(0L);
                VoiceProfileClient voiceProfileClient = VoiceProfileClient.this;
                Contracts.throwIfFail(voiceProfileClient.retrieveEnrollmentResult(voiceProfileClient.a, voiceProfile.getId(), voiceProfile.getType().getValue(), intRef));
                return new VoiceProfileEnrollmentResult(intRef.getValue());
            }
        });
    }
}
