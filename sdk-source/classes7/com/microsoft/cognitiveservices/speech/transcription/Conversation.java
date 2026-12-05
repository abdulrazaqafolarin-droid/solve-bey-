package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class Conversation implements AutoCloseable {
    public SafeHandle a;
    public boolean b = false;
    public final Object c = new Object();
    public int d = 0;
    public PropertyCollection e;

    public Conversation(long j) {
        this.a = new SafeHandle(j, SafeHandleType.Conversation);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.a, intRef));
        this.e = new PropertyCollection(intRef);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long addParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long addParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    public static Future<Conversation> createConversationAsync(final SpeechConfig speechConfig) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Callable<Conversation>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Conversation call() {
                IntRef intRef = new IntRef(0L);
                Contracts.throwIfFail(Conversation.createConversationFromConfig(intRef, speechConfig.getImpl(), ""));
                return new Conversation(intRef.getValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native long createConversationFromConfig(IntRef intRef, SafeHandle safeHandle, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long deleteConversation(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long endConversation(SafeHandle safeHandle);

    private final native long getConversationId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long lockConversation(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long muteAll(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long muteParticipant(SafeHandle safeHandle, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long removeParticipant(SafeHandle safeHandle, SafeHandle safeHandle2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long removeParticipantByUser(SafeHandle safeHandle, SafeHandle safeHandle2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long removeParticipantByUserId(SafeHandle safeHandle, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long startConversation(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long unlockConversation(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long unmuteAll(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long unmuteParticipant(SafeHandle safeHandle, String str);

    public Future<Participant> addParticipantAsync(final Participant participant) {
        return AsyncThreadService.submit(new Callable<Participant>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Participant call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.addParticipant(conversation.a, participant.getImpl()));
                    }
                });
                return participant;
            }
        });
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.c) {
            try {
                if (this.d != 0) {
                    throw new IllegalStateException("Cannot dispose a recognizer while async recognition is running. Await async recognitions to avoid unexpected disposals.");
                }
                dispose(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Future<Void> deleteConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.11
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.11.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.deleteConversation(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public void dispose(boolean z) {
        if (!this.b && z) {
            SafeHandle safeHandle = this.a;
            if (safeHandle != null) {
                safeHandle.close();
                this.a = null;
            }
            PropertyCollection propertyCollection = this.e;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.e = null;
            }
            AsyncThreadService.shutdown();
            this.b = true;
        }
    }

    public Future<Void> endConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.9
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.endConversation(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public String getAuthorizationToken() {
        return this.e.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public String getConversationId() {
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getConversationId(this.a, stringRef));
        return stringRef.getValue();
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public PropertyCollection getProperties() {
        return this.e;
    }

    public Future<Void> lockConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.12
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.12.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.lockConversation(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> muteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.14
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.14.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.muteAll(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> muteParticipantAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.16
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.16.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.muteParticipant(conversation.a, str));
                    }
                });
                return null;
            }
        });
    }

    public final void r(Runnable runnable) {
        synchronized (this.c) {
            this.d++;
        }
        if (this.b) {
            throw new IllegalStateException(Conversation.class.getName());
        }
        try {
            runnable.run();
            synchronized (this.c) {
                this.d--;
            }
        } catch (Throwable th) {
            synchronized (this.c) {
                this.d--;
                throw th;
            }
        }
    }

    public Future<Void> removeParticipantAsync(final Participant participant) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.7
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.removeParticipant(conversation.a, participant.getImpl()));
                    }
                });
                return null;
            }
        });
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.e.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public Future<Void> startConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.10
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.10.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.startConversation(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> unlockConversationAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.13
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.13.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.unlockConversation(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> unmuteAllParticipantsAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.15
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.15.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.unmuteAll(conversation.a));
                    }
                });
                return null;
            }
        });
    }

    public Future<Void> unmuteParticipantAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.17
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.17.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.unmuteParticipant(conversation.a, str));
                    }
                });
                return null;
            }
        });
    }

    public static Future<Conversation> createConversationAsync(final SpeechConfig speechConfig, final String str) {
        Contracts.throwIfNull(speechConfig, "speechConfig");
        Contracts.throwIfNull(str, "conversationId");
        AsyncThreadService.initialize();
        return AsyncThreadService.submit(new Callable<Conversation>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Conversation call() {
                IntRef intRef = new IntRef(0L);
                Contracts.throwIfFail(Conversation.createConversationFromConfig(intRef, speechConfig.getImpl(), str));
                return new Conversation(intRef.getValue());
            }
        });
    }

    public Future<User> addParticipantAsync(final User user) {
        return AsyncThreadService.submit(new Callable<User>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public User call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.addParticipantByUser(conversation.a, user.getImpl()));
                    }
                });
                return user;
            }
        });
    }

    public Future<Void> removeParticipantAsync(final User user) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.removeParticipantByUser(conversation.a, user.getImpl()));
                    }
                });
                return null;
            }
        });
    }

    public Future<Participant> addParticipantAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Participant>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Participant call() {
                final Participant[] participantArr = new Participant[1];
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Participant participantFrom = Participant.from(str);
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.addParticipant(conversation.a, participantFrom.getImpl()));
                        participantArr[0] = participantFrom;
                    }
                });
                return participantArr[0];
            }
        });
    }

    public Future<Void> removeParticipantAsync(final String str) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.8
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.r(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.transcription.Conversation.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Conversation conversation = Conversation.this;
                        Contracts.throwIfFail(conversation.removeParticipantByUserId(conversation.a, str));
                    }
                });
                return null;
            }
        });
    }
}
