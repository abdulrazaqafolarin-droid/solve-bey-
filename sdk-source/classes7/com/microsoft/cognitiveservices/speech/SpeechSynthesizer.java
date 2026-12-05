package com.microsoft.cognitiveservices.speech;

import com.azure.core.credential.AccessToken;
import com.azure.core.credential.TokenCredential;
import com.azure.core.credential.TokenRequestContext;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandler;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechSynthesizer implements AutoCloseable {
    protected static final String AUTH_TOKEN_ERROR_PROPERTY = "service.auth.token.lasterror";
    protected static final String AUTH_TOKEN_EXPIRY_PROPERTY = "service.auth.token.expirems";
    protected static final String AUTH_TOKEN_REFRESH_INTERVAL_MS_PROPERTY = "service.auth.token.refreshintervalms";
    public static final String[] j = {"https://cognitiveservices.azure.com/.default"};
    public static Set<SpeechSynthesizer> k = Collections.synchronizedSet(new HashSet());
    public static Integer l = 100;
    public final EventHandlerImpl<SpeechSynthesisBookmarkEventArgs> BookmarkReached;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisCanceled;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisCompleted;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> SynthesisStarted;
    public final EventHandlerImpl<SpeechSynthesisEventArgs> Synthesizing;
    public final EventHandlerImpl<SpeechSynthesisVisemeEventArgs> VisemeReceived;
    public final EventHandlerImpl<SpeechSynthesisWordBoundaryEventArgs> WordBoundary;
    public final TokenCredential a;
    public AtomicInteger b;
    public final EventHandlerImpl<SessionEventArgs> c;
    public SafeHandle d;
    public PropertyCollection e;
    public boolean f;
    public final Object g;
    public int h;
    public AudioConfig i;

    public SpeechSynthesizer(EmbeddedSpeechConfig embeddedSpeechConfig) {
        this(embeddedSpeechConfig.a);
    }

    private void bookmarkReachedEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisBookmarkEventArgs speechSynthesisBookmarkEventArgs = new SpeechSynthesisBookmarkEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisBookmarkEventArgs> eventHandlerImpl = this.BookmarkReached;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisBookmarkEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long bookmarkReachedSetCallback(SafeHandle safeHandle);

    private final native long createSpeechSynthesizerFromAutoDetectSourceLangConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3, SafeHandle safeHandle4);

    private final native long createSpeechSynthesizerFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3);

    private final native long getPropertyBagFromSynthesizerHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long getVoices(SafeHandle safeHandle, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long speakSsml(SafeHandle safeHandle, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long speakText(SafeHandle safeHandle, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long startSpeakingSsml(SafeHandle safeHandle, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long startSpeakingText(SafeHandle safeHandle, String str, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long stopSpeaking(SafeHandle safeHandle);

    private void synthesisCanceledEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisCanceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long synthesisCanceledSetCallback(SafeHandle safeHandle);

    private void synthesisCompletedEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisCompleted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long synthesisCompletedSetCallback(SafeHandle safeHandle);

    private void synthesisStartedEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.SynthesisStarted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long synthesisStartedSetCallback(SafeHandle safeHandle);

    private void synthesisTokenRefreshEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j2, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.c;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long synthesisTokenRefreshSetCallback(SafeHandle safeHandle);

    private void synthesizingEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisEventArgs speechSynthesisEventArgs = new SpeechSynthesisEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisEventArgs> eventHandlerImpl = this.Synthesizing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long synthesizingSetCallback(SafeHandle safeHandle);

    private void visemeReceivedEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisVisemeEventArgs speechSynthesisVisemeEventArgs = new SpeechSynthesisVisemeEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisVisemeEventArgs> eventHandlerImpl = this.VisemeReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisVisemeEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long visemeReceivedSetCallback(SafeHandle safeHandle);

    private void wordBoundaryEventCallback(long j2) {
        try {
            Contracts.throwIfNull(this, "synthesizer");
            if (this.f) {
                return;
            }
            SpeechSynthesisWordBoundaryEventArgs speechSynthesisWordBoundaryEventArgs = new SpeechSynthesisWordBoundaryEventArgs(j2);
            EventHandlerImpl<SpeechSynthesisWordBoundaryEventArgs> eventHandlerImpl = this.WordBoundary;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechSynthesisWordBoundaryEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long wordBoundarySetCallback(SafeHandle safeHandle);

    public SpeechSynthesisResult SpeakSsml(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(speakSsml(this.d, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> SpeakSsmlAsync(final String str) {
        return AsyncThreadService.submit(new Callable<SpeechSynthesisResult>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechSynthesisResult call() {
                final SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntRef intRef = new IntRef(0L);
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        Contracts.throwIfFail(speechSynthesizer.speakSsml(speechSynthesizer.d, str, intRef));
                        speechSynthesisResultArr[0] = new SpeechSynthesisResult(intRef);
                    }
                });
                return speechSynthesisResultArr[0];
            }
        });
    }

    public SpeechSynthesisResult SpeakText(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(speakText(this.d, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> SpeakTextAsync(final String str) {
        return AsyncThreadService.submit(new Callable<SpeechSynthesisResult>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechSynthesisResult call() {
                final SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntRef intRef = new IntRef(0L);
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        Contracts.throwIfFail(speechSynthesizer.speakText(speechSynthesizer.d, str, intRef));
                        speechSynthesisResultArr[0] = new SpeechSynthesisResult(intRef);
                    }
                });
                return speechSynthesisResultArr[0];
            }
        });
    }

    public SpeechSynthesisResult StartSpeakingSsml(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(startSpeakingSsml(this.d, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> StartSpeakingSsmlAsync(final String str) {
        return AsyncThreadService.submit(new Callable<SpeechSynthesisResult>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechSynthesisResult call() {
                final SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntRef intRef = new IntRef(0L);
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        Contracts.throwIfFail(speechSynthesizer.startSpeakingSsml(speechSynthesizer.d, str, intRef));
                        speechSynthesisResultArr[0] = new SpeechSynthesisResult(intRef);
                    }
                });
                return speechSynthesisResultArr[0];
            }
        });
    }

    public SpeechSynthesisResult StartSpeakingText(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(startSpeakingText(this.d, str, intRef));
        return new SpeechSynthesisResult(intRef);
    }

    public Future<SpeechSynthesisResult> StartSpeakingTextAsync(final String str) {
        return AsyncThreadService.submit(new Callable<SpeechSynthesisResult>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechSynthesisResult call() {
                final SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntRef intRef = new IntRef(0L);
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        Contracts.throwIfFail(speechSynthesizer.startSpeakingText(speechSynthesizer.d, str, intRef));
                        speechSynthesisResultArr[0] = new SpeechSynthesisResult(intRef);
                    }
                });
                return speechSynthesisResultArr[0];
            }
        });
    }

    public Future<Void> StopSpeakingAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        speechSynthesizer.stopSpeaking(speechSynthesizer.d);
                    }
                });
                return null;
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.g) {
            if (this.h != 0) {
                try {
                    this.g.wait(l.intValue());
                } catch (InterruptedException unused) {
                }
            }
            if (this.h != 0) {
                throw new IllegalStateException("Cannot dispose a synthesizer while async synthesis is running. Await async synthesis to avoid unexpected disposals.");
            }
            s(true);
        }
    }

    public String getAuthorizationToken() {
        return this.e.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.d;
    }

    public PropertyCollection getProperties() {
        return this.e;
    }

    public Future<SynthesisVoicesResult> getVoicesAsync() {
        return getVoicesAsync("");
    }

    public final void s(boolean z) {
        if (!this.f && z) {
            PropertyCollection propertyCollection = this.e;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.e = null;
            }
            SafeHandle safeHandle = this.d;
            if (safeHandle != null) {
                safeHandle.close();
                this.d = null;
            }
            this.i = null;
            k.remove(this);
            AsyncThreadService.shutdown();
            this.f = true;
        }
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.e.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public void setUpTokenRefreshCallback(final PropertyCollection propertyCollection) {
        if (this.a == null || propertyCollection == null) {
            return;
        }
        this.c.addEventListener(new EventHandler() { // from class: com.microsoft.cognitiveservices.speech.b
            @Override // com.microsoft.cognitiveservices.speech.util.EventHandler
            public final void onEvent(Object obj, Object obj2) {
                this.a.v(propertyCollection, obj, (SessionEventArgs) obj2);
            }
        });
        propertyCollection.setProperty(AUTH_TOKEN_EXPIRY_PROPERTY, "infinite");
    }

    public final void t(Runnable runnable) {
        synchronized (this.g) {
            this.h++;
        }
        if (this.f) {
            throw new IllegalStateException(getClass().getName());
        }
        try {
            runnable.run();
            synchronized (this.g) {
                this.h--;
                this.g.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.g) {
                this.h--;
                this.g.notifyAll();
                throw th;
            }
        }
    }

    public final void u() {
        AsyncThreadService.initialize();
        this.SynthesisStarted.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.7
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.synthesisStartedSetCallback(this.d));
            }
        });
        this.Synthesizing.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.8
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.synthesizingSetCallback(this.d));
            }
        });
        this.SynthesisCompleted.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.9
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.synthesisCompletedSetCallback(this.d));
            }
        });
        this.SynthesisCanceled.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.10
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.synthesisCanceledSetCallback(this.d));
            }
        });
        this.WordBoundary.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.11
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.wordBoundarySetCallback(this.d));
            }
        });
        this.VisemeReceived.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.12
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.visemeReceivedSetCallback(this.d));
            }
        });
        this.BookmarkReached.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.13
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.bookmarkReachedSetCallback(this.d));
            }
        });
        this.c.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.14
            @Override // java.lang.Runnable
            public void run() {
                SpeechSynthesizer.k.add(this);
                Contracts.throwIfFail(SpeechSynthesizer.this.synthesisTokenRefreshSetCallback(this.d));
            }
        });
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromSynthesizerHandle(this.d, intRef));
        PropertyCollection propertyCollection = new PropertyCollection(intRef);
        this.e = propertyCollection;
        setUpTokenRefreshCallback(propertyCollection);
    }

    public void updateAuthToken(PropertyCollection propertyCollection) {
        long epochMilli;
        if (propertyCollection == null || this.a == null) {
            return;
        }
        String property = propertyCollection.getProperty(PropertyId.SpeechServiceAuthorization_Token);
        String property2 = propertyCollection.getProperty(AUTH_TOKEN_EXPIRY_PROPERTY, "");
        String property3 = propertyCollection.getProperty(AUTH_TOKEN_REFRESH_INTERVAL_MS_PROPERTY, "");
        try {
            try {
                AccessToken accessToken = (AccessToken) this.a.getToken(new TokenRequestContext().addScopes(j)).block();
                property = accessToken.getToken();
                if (property3 != null && !property3.isEmpty()) {
                    try {
                        property2 = String.valueOf(OffsetDateTime.now().plusSeconds(((long) Integer.parseInt(property3)) / 1000).toInstant().toEpochMilli());
                    } catch (NumberFormatException unused) {
                        epochMilli = accessToken.getExpiresAt().toInstant().toEpochMilli();
                        property2 = String.valueOf(epochMilli);
                    }
                    propertyCollection.setProperty(AUTH_TOKEN_ERROR_PROPERTY, "");
                }
                epochMilli = accessToken.getExpiresAt().toInstant().toEpochMilli();
                property2 = String.valueOf(epochMilli);
                propertyCollection.setProperty(AUTH_TOKEN_ERROR_PROPERTY, "");
            } catch (Exception e) {
                propertyCollection.setProperty(AUTH_TOKEN_ERROR_PROPERTY, e.toString());
            }
        } finally {
            propertyCollection.setProperty(PropertyId.SpeechServiceAuthorization_Token, property);
            propertyCollection.setProperty(AUTH_TOKEN_EXPIRY_PROPERTY, property2);
        }
    }

    public final /* synthetic */ void v(PropertyCollection propertyCollection, Object obj, SessionEventArgs sessionEventArgs) {
        updateAuthToken(propertyCollection);
    }

    public SpeechSynthesizer(EmbeddedSpeechConfig embeddedSpeechConfig, AudioConfig audioConfig) {
        this(embeddedSpeechConfig.a, audioConfig);
    }

    public Future<SynthesisVoicesResult> getVoicesAsync(final String str) {
        return AsyncThreadService.submit(new Callable<SynthesisVoicesResult>() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SynthesisVoicesResult call() {
                final SynthesisVoicesResult[] synthesisVoicesResultArr = new SynthesisVoicesResult[1];
                this.t(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.SpeechSynthesizer.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IntRef intRef = new IntRef(0L);
                        SpeechSynthesizer speechSynthesizer = SpeechSynthesizer.this;
                        Contracts.throwIfFail(speechSynthesizer.getVoices(speechSynthesizer.d, str, intRef));
                        synthesisVoicesResultArr[0] = new SynthesisVoicesResult(intRef);
                    }
                });
                return synthesisVoicesResultArr[0];
            }
        });
    }

    public SpeechSynthesizer(HybridSpeechConfig hybridSpeechConfig) {
        this(hybridSpeechConfig.a);
    }

    public SpeechSynthesizer(HybridSpeechConfig hybridSpeechConfig, AudioConfig audioConfig) {
        this(hybridSpeechConfig.a, audioConfig);
    }

    public SpeechSynthesizer(SpeechConfig speechConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.b = atomicInteger;
        this.c = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.b);
        this.Synthesizing = new EventHandlerImpl<>(this.b);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.b);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.b);
        this.WordBoundary = new EventHandlerImpl<>(this.b);
        this.VisemeReceived = new EventHandlerImpl<>(this.b);
        this.BookmarkReached = new EventHandlerImpl<>(this.b);
        this.d = null;
        this.f = false;
        this.g = new Object();
        this.h = 0;
        this.i = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        this.d = new SafeHandle(0L, SafeHandleType.Synthesizer);
        AudioConfig audioConfigFromDefaultSpeakerOutput = AudioConfig.fromDefaultSpeakerOutput();
        Contracts.throwIfFail(createSpeechSynthesizerFromConfig(this.d, speechConfig.getImpl(), audioConfigFromDefaultSpeakerOutput.getImpl()));
        Contracts.throwIfNull(this.d.getValue(), "synthHandle");
        audioConfigFromDefaultSpeakerOutput.close();
        this.a = speechConfig.getTokenCredential();
        u();
    }

    public SpeechSynthesizer(SpeechConfig speechConfig, AutoDetectSourceLanguageConfig autoDetectSourceLanguageConfig, AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.b = atomicInteger;
        this.c = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.b);
        this.Synthesizing = new EventHandlerImpl<>(this.b);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.b);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.b);
        this.WordBoundary = new EventHandlerImpl<>(this.b);
        this.VisemeReceived = new EventHandlerImpl<>(this.b);
        this.BookmarkReached = new EventHandlerImpl<>(this.b);
        this.d = null;
        this.f = false;
        this.g = new Object();
        this.h = 0;
        this.i = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        Contracts.throwIfNull(autoDetectSourceLanguageConfig, "autoDetectSourceLangConfig");
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.Synthesizer);
        this.d = safeHandle;
        Contracts.throwIfFail(createSpeechSynthesizerFromAutoDetectSourceLangConfig(safeHandle, speechConfig.getImpl(), autoDetectSourceLanguageConfig.getImpl(), audioConfig != null ? audioConfig.getImpl() : null));
        Contracts.throwIfNull(this.d.getValue(), "synthHandle");
        this.i = audioConfig;
        this.a = speechConfig.getTokenCredential();
        u();
    }

    public SpeechSynthesizer(SpeechConfig speechConfig, AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.b = atomicInteger;
        this.c = new EventHandlerImpl<>(atomicInteger);
        this.SynthesisStarted = new EventHandlerImpl<>(this.b);
        this.Synthesizing = new EventHandlerImpl<>(this.b);
        this.SynthesisCompleted = new EventHandlerImpl<>(this.b);
        this.SynthesisCanceled = new EventHandlerImpl<>(this.b);
        this.WordBoundary = new EventHandlerImpl<>(this.b);
        this.VisemeReceived = new EventHandlerImpl<>(this.b);
        this.BookmarkReached = new EventHandlerImpl<>(this.b);
        this.d = null;
        this.f = false;
        this.g = new Object();
        this.h = 0;
        this.i = null;
        Contracts.throwIfNull(speechConfig, "speechConfig");
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.Synthesizer);
        this.d = safeHandle;
        Contracts.throwIfFail(createSpeechSynthesizerFromConfig(safeHandle, speechConfig.getImpl(), audioConfig != null ? audioConfig.getImpl() : null));
        Contracts.throwIfNull(this.d.getValue(), "synthHandle");
        this.i = audioConfig;
        this.a = speechConfig.getTokenCredential();
        u();
    }
}
