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
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class Recognizer implements AutoCloseable {
    protected static final String AUTH_TOKEN_ERROR_PROPERTY = "service.auth.token.lasterror";
    protected static final String AUTH_TOKEN_EXPIRY_PROPERTY = "service.auth.token.expirems";
    protected static final String AUTH_TOKEN_REFRESH_INTERVAL_MS_PROPERTY = "service.auth.token.refreshintervalms";
    public static final String[] f = {"https://cognitiveservices.azure.com/.default"};
    public final TokenCredential a;
    public SafeHandle b;
    public AudioConfig c;
    public final Object d;
    protected boolean disposed;
    public int e;
    protected AtomicInteger eventCounter;
    public final EventHandlerImpl<SessionEventArgs> sessionStarted;
    public final EventHandlerImpl<SessionEventArgs> sessionStopped;
    public final EventHandlerImpl<RecognitionEventArgs> speechEndDetected;
    public final EventHandlerImpl<RecognitionEventArgs> speechStartDetected;
    protected final EventHandlerImpl<SessionEventArgs> tokenRequested;

    public Recognizer(AudioConfig audioConfig, TokenCredential tokenCredential) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.eventCounter = atomicInteger;
        this.tokenRequested = new EventHandlerImpl<>(atomicInteger);
        this.sessionStarted = new EventHandlerImpl<>(this.eventCounter);
        this.sessionStopped = new EventHandlerImpl<>(this.eventCounter);
        this.speechStartDetected = new EventHandlerImpl<>(this.eventCounter);
        this.speechEndDetected = new EventHandlerImpl<>(this.eventCounter);
        this.b = null;
        this.disposed = false;
        this.c = null;
        this.d = new Object();
        this.e = 0;
        AsyncThreadService.initialize();
        this.b = new SafeHandle(0L, SafeHandleType.Recognizer);
        this.a = tokenCredential;
        this.c = audioConfig;
    }

    private final native long recognizeOnce(SafeHandle safeHandle, IntRef intRef);

    public final /* synthetic */ void b(PropertyCollection propertyCollection, Object obj, SessionEventArgs sessionEventArgs) {
        updateAuthToken(propertyCollection);
    }

    public final native long canceledSetCallback(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            try {
                if (this.e != 0) {
                    throw new IllegalStateException("Cannot dispose a recognizer while async recognition is running. Await async recognitions to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dispose(boolean z) {
        if (this.disposed) {
            return;
        }
        SafeHandle safeHandle = this.b;
        if (safeHandle != null) {
            safeHandle.close();
            this.b = null;
        }
        AsyncThreadService.shutdown();
        this.c = null;
        this.disposed = true;
    }

    public void doAsyncRecognitionAction(Runnable runnable) {
        synchronized (this.d) {
            this.e++;
        }
        if (this.disposed) {
            throw new IllegalStateException(getClass().getName());
        }
        try {
            runnable.run();
            synchronized (this.d) {
                this.e--;
            }
        } catch (Throwable th) {
            synchronized (this.d) {
                this.e--;
                throw th;
            }
        }
    }

    public SafeHandle getImpl() {
        return this.b;
    }

    public final native long getPropertyBagFromRecognizerHandle(SafeHandle safeHandle, IntRef intRef);

    public long recognize() {
        Contracts.throwIfNull(this.b, "Invalid recognizer handle");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(recognizeOnce(this.b, intRef));
        return intRef.getValue();
    }

    public final native long recognizedSetCallback(long j);

    public final native long recognizingSetCallback(long j);

    public void sessionStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.sessionStarted;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public final native long sessionStartedSetCallback(long j);

    public void sessionStoppedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.sessionStopped;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public final native long sessionStoppedSetCallback(long j);

    public void setUpTokenRefreshCallback(final PropertyCollection propertyCollection) {
        if (this.a == null || propertyCollection == null) {
            return;
        }
        this.tokenRequested.addEventListener(new EventHandler() { // from class: com.microsoft.cognitiveservices.speech.a
            @Override // com.microsoft.cognitiveservices.speech.util.EventHandler
            public final void onEvent(Object obj, Object obj2) {
                this.a.b(propertyCollection, obj, (SessionEventArgs) obj2);
            }
        });
        propertyCollection.setProperty(AUTH_TOKEN_EXPIRY_PROPERTY, "infinite");
    }

    public void speechEndDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            RecognitionEventArgs recognitionEventArgs = new RecognitionEventArgs(j, true);
            EventHandlerImpl<RecognitionEventArgs> eventHandlerImpl = this.speechEndDetected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, recognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public final native long speechEndDetectedSetCallback(long j);

    public void speechStartDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            RecognitionEventArgs recognitionEventArgs = new RecognitionEventArgs(j, true);
            EventHandlerImpl<RecognitionEventArgs> eventHandlerImpl = this.speechStartDetected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, recognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public final native long speechStartDetectedSetCallback(long j);

    public final native long startContinuousRecognition(SafeHandle safeHandle);

    public final native long startKeywordRecognition(SafeHandle safeHandle, SafeHandle safeHandle2);

    public final native long stopContinuousRecognition(SafeHandle safeHandle);

    public final native long stopKeywordRecognition(SafeHandle safeHandle);

    public void tokenRefreshEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "recognizer");
            if (this.disposed) {
                return;
            }
            SessionEventArgs sessionEventArgs = new SessionEventArgs(j, true);
            EventHandlerImpl<SessionEventArgs> eventHandlerImpl = this.tokenRequested;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, sessionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public final native long tokenRefreshSetCallback(long j);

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
                AccessToken accessToken = (AccessToken) this.a.getToken(new TokenRequestContext().addScopes(f)).block();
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
}
