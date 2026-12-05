package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class KeywordRecognizer implements AutoCloseable {
    public static Set<KeywordRecognizer> f = Collections.synchronizedSet(new HashSet());
    public AtomicInteger a;
    public SafeHandle b;
    public AudioConfig c;
    public final EventHandlerImpl<SpeechRecognitionCanceledEventArgs> canceled;
    public PropertyCollection d;
    public boolean e;
    public final EventHandlerImpl<KeywordRecognitionEventArgs> recognized;

    public KeywordRecognizer(AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.a = atomicInteger;
        this.recognized = new EventHandlerImpl<>(atomicInteger);
        this.canceled = new EventHandlerImpl<>(this.a);
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = false;
        this.b = new SafeHandle(0L, SafeHandleType.KeywordRecognizer);
        Contracts.throwIfFail(createKeywordRecognizerFromConfig(this.b, audioConfig != null ? audioConfig.getImpl() : null));
        this.c = audioConfig;
        h();
    }

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.e) {
                return;
            }
            SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs = new SpeechRecognitionCanceledEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionCanceledEventArgs> eventHandlerImpl = this.canceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionCanceledEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long canceledSetCallback(long j);

    private final native long createKeywordRecognizerFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long getPropertyBagFromRecognizerHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long recognizeOnce(SafeHandle safeHandle, SafeHandle safeHandle2, IntRef intRef);

    private void recognizedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.e) {
                return;
            }
            KeywordRecognitionEventArgs keywordRecognitionEventArgs = new KeywordRecognitionEventArgs(j, true);
            EventHandlerImpl<KeywordRecognitionEventArgs> eventHandlerImpl = this.recognized;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, keywordRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long recognizedSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long stopRecognition(SafeHandle safeHandle);

    @Override // java.lang.AutoCloseable
    public void close() {
        f(true);
    }

    public final void f(boolean z) {
        if (!this.e && z) {
            PropertyCollection propertyCollection = this.d;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.d = null;
            }
            SafeHandle safeHandle = this.b;
            if (safeHandle != null) {
                safeHandle.close();
                this.b = null;
            }
            this.c = null;
            f.remove(this);
            AsyncThreadService.shutdown();
            this.e = true;
        }
    }

    public SafeHandle getImpl() {
        return this.b;
    }

    public PropertyCollection getProperties() {
        return this.d;
    }

    public final void h() {
        AsyncThreadService.initialize();
        this.recognized.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.KeywordRecognizer.3
            @Override // java.lang.Runnable
            public void run() {
                KeywordRecognizer.f.add(this);
                Contracts.throwIfFail(KeywordRecognizer.this.recognizedSetCallback(this.b.getValue()));
            }
        });
        this.canceled.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.KeywordRecognizer.4
            @Override // java.lang.Runnable
            public void run() {
                KeywordRecognizer.f.add(this);
                Contracts.throwIfFail(KeywordRecognizer.this.canceledSetCallback(this.b.getValue()));
            }
        });
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromRecognizerHandle(this.b, intRef));
        this.d = new PropertyCollection(intRef);
    }

    public Future<KeywordRecognitionResult> recognizeOnceAsync(final KeywordRecognitionModel keywordRecognitionModel) {
        return AsyncThreadService.submit(new Callable<KeywordRecognitionResult>() { // from class: com.microsoft.cognitiveservices.speech.KeywordRecognizer.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public KeywordRecognitionResult call() {
                IntRef intRef = new IntRef(0L);
                KeywordRecognizer keywordRecognizer = KeywordRecognizer.this;
                Contracts.throwIfFail(keywordRecognizer.recognizeOnce(keywordRecognizer.b, keywordRecognitionModel.getImpl(), intRef));
                return new KeywordRecognitionResult(intRef.getValue());
            }
        });
    }

    public Future<Void> stopRecognitionAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.KeywordRecognizer.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                new Runnable() { // from class: com.microsoft.cognitiveservices.speech.KeywordRecognizer.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        this.stopRecognition(KeywordRecognizer.this.b);
                    }
                };
                return null;
            }
        });
    }
}
