package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.SessionEventArgs;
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
public class ConversationTranslator implements AutoCloseable {
    public static Set<ConversationTranslator> h = Collections.synchronizedSet(new HashSet());
    public AtomicInteger a;
    public SafeHandle b;
    public final Object c;
    public final EventHandlerImpl<ConversationTranslationCanceledEventArgs> canceled;
    public final EventHandlerImpl<ConversationExpirationEventArgs> conversationExpiration;
    public PropertyCollection d;
    public boolean e;
    public int f;
    public AudioConfig g;
    public final EventHandlerImpl<ConversationParticipantsChangedEventArgs> participantsChanged;
    public final EventHandlerImpl<SessionEventArgs> sessionStarted;
    public final EventHandlerImpl<SessionEventArgs> sessionStopped;
    public final EventHandlerImpl<ConversationTranslationEventArgs> textMessageReceived;
    public final EventHandlerImpl<ConversationTranslationEventArgs> transcribed;
    public final EventHandlerImpl<ConversationTranslationEventArgs> transcribing;

    public ConversationTranslator() {
        this(null);
    }

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationTranslationCanceledEventArgs conversationTranslationCanceledEventArgs = new ConversationTranslationCanceledEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationCanceledEventArgs> eventHandlerImpl = this.canceled;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationCanceledEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long canceledSetCallback(long j);

    private void conversationExpireEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationExpirationEventArgs conversationExpirationEventArgs = new ConversationExpirationEventArgs(j, true);
            EventHandlerImpl<ConversationExpirationEventArgs> eventHandlerImpl = this.conversationExpiration;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationExpirationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long conversationExpireSetCallback(long j);

    private final native long createConversationTranslatorFromConfig(SafeHandle safeHandle, SafeHandle safeHandle2);

    private final native long getPropertyBagFromHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long joinConversation(SafeHandle safeHandle, SafeHandle safeHandle2, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long joinConversationId(SafeHandle safeHandle, String str, String str2, String str3);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long leaveConversation(SafeHandle safeHandle);

    private void participantsChangedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationParticipantsChangedEventArgs conversationParticipantsChangedEventArgs = new ConversationParticipantsChangedEventArgs(j, true);
            EventHandlerImpl<ConversationParticipantsChangedEventArgs> eventHandlerImpl = this.participantsChanged;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationParticipantsChangedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long participantsChangedSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long sendText(SafeHandle safeHandle, String str);

    private void sessionStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final native long sessionStartedSetCallback(long j);

    private void sessionStoppedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final native long sessionStoppedSetCallback(long j);

    private final native long setAuthToken(SafeHandle safeHandle, String str, String str2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long startTranscribing(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long stopTranscribing(SafeHandle safeHandle);

    private void textMessageEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.textMessageReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long textMessageSetCallback(long j);

    private void transcribedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.transcribed;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long transcribedSetCallback(long j);

    private void transcribingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "conversationTranslator");
            if (this.e) {
                return;
            }
            ConversationTranslationEventArgs conversationTranslationEventArgs = new ConversationTranslationEventArgs(j, true);
            EventHandlerImpl<ConversationTranslationEventArgs> eventHandlerImpl = this.transcribing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, conversationTranslationEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long transcribingSetCallback(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.c) {
            try {
                if (this.f != 0) {
                    throw new IllegalStateException("Cannot dispose a conversationTranslator while async transcription is running. Await async recognitions to avoid unexpected disposals.");
                }
                q(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getAuthorizationToken() {
        return this.d.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.b;
    }

    public PropertyCollection getProperties() {
        return this.d;
    }

    public String getSpeechRecognitionLanguage() {
        return this.d.getProperty(PropertyId.SpeechServiceConnection_RecoLanguage);
    }

    public Future<Void> joinConversationAsync(final Conversation conversation, final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        Contracts.throwIfFail(this.joinConversation(ConversationTranslator.this.b, conversation.getImpl(), str));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> leaveConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                        Contracts.throwIfFail(this.leaveConversation(ConversationTranslator.this.b));
                    }
                });
                return null;
            }
        });
    }

    public final void q(boolean z) {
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
            h.remove(this);
            this.g = null;
            AsyncThreadService.shutdown();
            this.e = true;
        }
    }

    public final void r(Runnable runnable) {
        synchronized (this.c) {
            this.f++;
        }
        if (this.e) {
            throw new IllegalStateException(getClass().getName());
        }
        try {
            runnable.run();
            synchronized (this.c) {
                this.f--;
            }
        } catch (Throwable th) {
            synchronized (this.c) {
                this.f--;
                throw th;
            }
        }
    }

    public final void s() {
        AsyncThreadService.initialize();
        this.sessionStarted.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.7
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.sessionStartedSetCallback(this.b.getValue()));
            }
        });
        this.sessionStopped.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.8
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.sessionStoppedSetCallback(this.b.getValue()));
            }
        });
        this.canceled.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.9
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.canceledSetCallback(this.b.getValue()));
            }
        });
        this.conversationExpiration.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.10
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.conversationExpireSetCallback(this.b.getValue()));
            }
        });
        this.participantsChanged.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.11
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.participantsChangedSetCallback(this.b.getValue()));
            }
        });
        this.transcribing.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.12
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.transcribingSetCallback(this.b.getValue()));
            }
        });
        this.transcribed.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.13
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.transcribedSetCallback(this.b.getValue()));
            }
        });
        this.textMessageReceived.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.14
            @Override // java.lang.Runnable
            public void run() {
                ConversationTranslator.h.add(this);
                Contracts.throwIfFail(ConversationTranslator.this.textMessageSetCallback(this.b.getValue()));
            }
        });
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromHandle(this.b, intRef));
        this.d = new PropertyCollection(intRef);
    }

    public Future<Void> sendTextMessageAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        Contracts.throwIfFail(this.sendText(ConversationTranslator.this.b, str));
                    }
                });
                return null;
            }
        });
    }

    public void setAuthorizationToken(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, "authToken");
        Contracts.throwIfNullOrWhitespace(str2, "region");
        Contracts.throwIfFail(setAuthToken(this.b, str, str2));
    }

    public Future<Void> startTranscribingAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        Contracts.throwIfFail(this.startTranscribing(ConversationTranslator.this.b));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> stopTranscribingAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                        Contracts.throwIfFail(this.stopTranscribing(ConversationTranslator.this.b));
                    }
                });
                return null;
            }
        });
    }

    public ConversationTranslator(AudioConfig audioConfig) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.a = atomicInteger;
        this.canceled = new EventHandlerImpl<>(atomicInteger);
        this.conversationExpiration = new EventHandlerImpl<>(this.a);
        this.participantsChanged = new EventHandlerImpl<>(this.a);
        this.sessionStarted = new EventHandlerImpl<>(this.a);
        this.sessionStopped = new EventHandlerImpl<>(this.a);
        this.textMessageReceived = new EventHandlerImpl<>(this.a);
        this.transcribed = new EventHandlerImpl<>(this.a);
        this.transcribing = new EventHandlerImpl<>(this.a);
        this.b = null;
        this.c = new Object();
        this.d = null;
        this.e = false;
        this.f = 0;
        this.g = null;
        SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.ConversationTranslator);
        this.b = safeHandle;
        this.g = audioConfig;
        Contracts.throwIfFail(audioConfig == null ? createConversationTranslatorFromConfig(safeHandle, null) : createConversationTranslatorFromConfig(safeHandle, audioConfig.getImpl()));
        s();
    }

    public Future<Void> joinConversationAsync(final String str, final String str2, final String str3) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        ConversationTranslator conversationTranslator = this;
                        SafeHandle safeHandle = ConversationTranslator.this.b;
                        AnonymousClass2 anonymousClass3 = AnonymousClass2.this;
                        Contracts.throwIfFail(conversationTranslator.joinConversationId(safeHandle, str, str2, str3));
                    }
                });
                return null;
            }
        });
    }
}
