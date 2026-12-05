package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class SpeakerRecognizer implements AutoCloseable {
    public SafeHandle a;
    public AudioConfig b;
    public PropertyCollection c = null;
    public boolean d = false;

    public SpeakerRecognizer(SpeechConfig speechConfig, AudioConfig audioConfig) {
        this.a = null;
        this.b = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createFromConfig(intRef, speechConfig.getImpl(), audioConfig != null ? audioConfig.getImpl() : null));
        this.a = new SafeHandle(intRef.getValue(), SafeHandleType.SpeakerRecognizer);
        this.b = audioConfig;
        d();
    }

    private final native long createFromConfig(IntRef intRef, SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long getPropertyBagFromRecognizerHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long identifyOnce(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long verifyOnce(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.d) {
            return;
        }
        PropertyCollection propertyCollection = this.c;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.c = null;
        }
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
        this.b = null;
        AsyncThreadService.shutdown();
        this.d = true;
    }

    public final void d() {
        AsyncThreadService.initialize();
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromRecognizerHandle(this.a, intRef));
        this.c = new PropertyCollection(intRef);
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public PropertyCollection getProperties() {
        return this.c;
    }

    public Future<SpeakerRecognitionResult> recognizeOnceAsync(final SpeakerIdentificationModel speakerIdentificationModel) {
        return AsyncThreadService.submit(new Callable<SpeakerRecognitionResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.SpeakerRecognizer.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeakerRecognitionResult call() {
                IntRef intRef = new IntRef(0L);
                SpeakerRecognizer speakerRecognizer = SpeakerRecognizer.this;
                Contracts.throwIfFail(speakerRecognizer.identifyOnce(speakerRecognizer.a, speakerIdentificationModel.getImpl(), intRef));
                return new SpeakerRecognitionResult(intRef.getValue());
            }
        });
    }

    public Future<SpeakerRecognitionResult> recognizeOnceAsync(final SpeakerVerificationModel speakerVerificationModel) {
        return AsyncThreadService.submit(new Callable<SpeakerRecognitionResult>() { // from class: com.microsoft.cognitiveservices.speech.speaker.SpeakerRecognizer.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeakerRecognitionResult call() {
                IntRef intRef = new IntRef(0L);
                SpeakerRecognizer speakerRecognizer = SpeakerRecognizer.this;
                Contracts.throwIfFail(speakerRecognizer.verifyOnce(speakerRecognizer.a, speakerVerificationModel.getImpl(), intRef));
                return new SpeakerRecognitionResult(intRef.getValue());
            }
        });
    }
}
