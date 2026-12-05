package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.KeywordRecognitionModel;
import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.RecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SessionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionCanceledEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionResult;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.util.AsyncThreadService;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.EventHandlerImpl;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class DialogServiceConnector implements AutoCloseable {
    public static Class<?> f;
    public static Set<DialogServiceConnector> g;
    public AtomicInteger a;
    public EventHandlerImpl<ActivityReceivedEventArgs> activityReceived;
    public AudioConfig b;
    public PropertyCollection c;
    public EventHandlerImpl<SpeechRecognitionCanceledEventArgs> canceled;
    public SafeHandle d;
    public boolean e;
    public EventHandlerImpl<SpeechRecognitionEventArgs> recognized;
    public EventHandlerImpl<SpeechRecognitionEventArgs> recognizing;
    public EventHandlerImpl<SessionEventArgs> sessionStarted;
    public EventHandlerImpl<SessionEventArgs> sessionStopped;
    public EventHandlerImpl<RecognitionEventArgs> speechEndDetected;
    public EventHandlerImpl<RecognitionEventArgs> speechStartDetected;
    public EventHandlerImpl<TurnStatusReceivedEventArgs> turnStatusReceived;

    public class DialogSpeechRecognitionResult extends SpeechRecognitionResult {
        public DialogSpeechRecognitionResult(long j) {
            super(j);
        }
    }

    static {
        try {
            Class.forName(DialogServiceConfig.class.getName());
            f = DialogServiceConnector.class;
            g = Collections.synchronizedSet(new HashSet());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public DialogServiceConnector(DialogServiceConfig dialogServiceConfig) {
        this(dialogServiceConfig, AudioConfig.fromDefaultMicrophoneInput());
    }

    private void activityReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
                return;
            }
            ActivityReceivedEventArgs activityReceivedEventArgs = new ActivityReceivedEventArgs(j);
            EventHandlerImpl<ActivityReceivedEventArgs> eventHandlerImpl = this.activityReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, activityReceivedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long activityReceivedSetCallback(long j);

    private void canceledEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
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

    /* JADX INFO: Access modifiers changed from: private */
    public final native long connect(SafeHandle safeHandle);

    private static final native long createDialogServiceConnectorFomConfig(SafeHandle safeHandle, SafeHandle safeHandle2, SafeHandle safeHandle3);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long disconnect(SafeHandle safeHandle);

    private final native long getPropertyBagFromDialogServiceConnectorHandle(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long listenOnce(SafeHandle safeHandle, IntRef intRef);

    private void recognizedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
                return;
            }
            SpeechRecognitionEventArgs speechRecognitionEventArgs = new SpeechRecognitionEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionEventArgs> eventHandlerImpl = this.recognized;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long recognizedSetCallback(long j);

    private void recognizingEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
                return;
            }
            SpeechRecognitionEventArgs speechRecognitionEventArgs = new SpeechRecognitionEventArgs(j, true);
            EventHandlerImpl<SpeechRecognitionEventArgs> eventHandlerImpl = this.recognizing;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, speechRecognitionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long recognizingSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long sendActivity(SafeHandle safeHandle, StringRef stringRef, String str);

    private void sessionStartedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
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
            Contracts.throwIfNull(this, "connector");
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

    private void speechEndDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final native long speechEndDetectedSetCallback(long j);

    private void speechStartDetectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final native long speechStartDetectedSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long startKeywordRecognition(SafeHandle safeHandle, SafeHandle safeHandle2);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long stopKeywordRecognition(SafeHandle safeHandle);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long stopListening(SafeHandle safeHandle);

    private void turnStatusReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connector");
            if (this.e) {
                return;
            }
            TurnStatusReceivedEventArgs turnStatusReceivedEventArgs = new TurnStatusReceivedEventArgs(j);
            EventHandlerImpl<TurnStatusReceivedEventArgs> eventHandlerImpl = this.turnStatusReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, turnStatusReceivedEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long turnStatusReceivedSetCallback(long j);

    @Override // java.lang.AutoCloseable
    public void close() {
        r(true);
    }

    public Future<Void> connectAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.connect(dialogServiceConnector.d));
                return null;
            }
        });
    }

    public Future<Void> disconnectAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.disconnect(dialogServiceConnector.d));
                return null;
            }
        });
    }

    public String getAuthorizationToken() {
        return this.c.getProperty(PropertyId.SpeechServiceAuthorization_Token);
    }

    public SafeHandle getImpl() {
        return this.d;
    }

    public PropertyCollection getProperties() {
        return this.c;
    }

    public Future<SpeechRecognitionResult> listenOnceAsync() {
        return AsyncThreadService.submit(new Callable<SpeechRecognitionResult>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.4
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechRecognitionResult call() {
                IntRef intRef = new IntRef(0L);
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.listenOnce(dialogServiceConnector.d, intRef));
                return DialogServiceConnector.this.new DialogSpeechRecognitionResult(intRef.getValue());
            }
        });
    }

    public final void r(boolean z) {
        if (!this.e && z) {
            PropertyCollection propertyCollection = this.c;
            if (propertyCollection != null) {
                propertyCollection.close();
                this.c = null;
            }
            SafeHandle safeHandle = this.d;
            if (safeHandle != null) {
                safeHandle.close();
                this.d = null;
            }
            this.b = null;
            g.remove(this);
            AsyncThreadService.shutdown();
            this.e = true;
        }
    }

    public final void s() {
        AsyncThreadService.initialize();
        this.recognizing.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.8
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.recognizingSetCallback(this.d.getValue()));
            }
        });
        this.recognized.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.9
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.recognizedSetCallback(this.d.getValue()));
            }
        });
        this.sessionStarted.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.10
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.sessionStartedSetCallback(this.d.getValue()));
            }
        });
        this.sessionStopped.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.11
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.sessionStoppedSetCallback(this.d.getValue()));
            }
        });
        this.speechStartDetected.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.12
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.speechStartDetectedSetCallback(this.d.getValue()));
            }
        });
        this.speechEndDetected.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.13
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.speechEndDetectedSetCallback(this.d.getValue()));
            }
        });
        this.canceled.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.14
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.canceledSetCallback(this.d.getValue()));
            }
        });
        this.activityReceived.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.15
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.activityReceivedSetCallback(this.d.getValue()));
            }
        });
        this.turnStatusReceived.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.16
            @Override // java.lang.Runnable
            public void run() {
                DialogServiceConnector.g.add(this);
                Contracts.throwIfFail(DialogServiceConnector.this.turnStatusReceivedSetCallback(this.d.getValue()));
            }
        });
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromDialogServiceConnectorHandle(this.d, intRef));
        this.c = new PropertyCollection(intRef);
    }

    public Future<String> sendActivityAsync(final String str) {
        Contracts.throwIfNull(str, "activity");
        return AsyncThreadService.submit(new Callable<String>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.3
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public String call() {
                StringRef stringRef = new StringRef("");
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.sendActivity(dialogServiceConnector.d, stringRef, str));
                return stringRef.getValue();
            }
        });
    }

    public void setAuthorizationToken(String str) {
        Contracts.throwIfNullOrWhitespace(str, "token");
        this.c.setProperty(PropertyId.SpeechServiceAuthorization_Token, str);
    }

    public void setSpeechActivityTemplate(String str) {
        Contracts.throwIfNullOrWhitespace(str, "template");
        this.c.setProperty(PropertyId.Conversation_Speech_Activity_Template, str);
    }

    public Future<Void> startKeywordRecognitionAsync(final KeywordRecognitionModel keywordRecognitionModel) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.6
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.startKeywordRecognition(dialogServiceConnector.d, keywordRecognitionModel.getImpl()));
                return null;
            }
        });
    }

    public Future<Void> stopKeywordRecognitionAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.7
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                DialogServiceConnector dialogServiceConnector = DialogServiceConnector.this;
                Contracts.throwIfFail(dialogServiceConnector.stopKeywordRecognition(dialogServiceConnector.d));
                return null;
            }
        });
    }

    public Future<Void> stopListeningAsync() {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector.5
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                DialogServiceConnector dialogServiceConnector = this;
                Contracts.throwIfFail(dialogServiceConnector.stopListening(dialogServiceConnector.d));
                return null;
            }
        });
    }

    public DialogServiceConnector(DialogServiceConfig dialogServiceConfig, AudioConfig audioConfig) {
        long jCreateDialogServiceConnectorFomConfig;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.a = atomicInteger;
        this.b = null;
        this.recognizing = new EventHandlerImpl<>(atomicInteger);
        this.recognized = new EventHandlerImpl<>(this.a);
        this.sessionStarted = new EventHandlerImpl<>(this.a);
        this.sessionStopped = new EventHandlerImpl<>(this.a);
        this.speechStartDetected = new EventHandlerImpl<>(this.a);
        this.speechEndDetected = new EventHandlerImpl<>(this.a);
        this.canceled = new EventHandlerImpl<>(this.a);
        this.activityReceived = new EventHandlerImpl<>(this.a);
        this.turnStatusReceived = new EventHandlerImpl<>(this.a);
        this.d = null;
        this.e = false;
        Contracts.throwIfNull(dialogServiceConfig, "config");
        if (audioConfig == null) {
            SafeHandle safeHandle = new SafeHandle(0L, SafeHandleType.DialogServiceConnector);
            this.d = safeHandle;
            jCreateDialogServiceConnectorFomConfig = createDialogServiceConnectorFomConfig(safeHandle, dialogServiceConfig.getImpl(), null);
        } else {
            SafeHandle safeHandle2 = new SafeHandle(0L, SafeHandleType.DialogServiceConnector);
            this.d = safeHandle2;
            jCreateDialogServiceConnectorFomConfig = createDialogServiceConnectorFomConfig(safeHandle2, dialogServiceConfig.getImpl(), audioConfig.getImpl());
        }
        Contracts.throwIfFail(jCreateDialogServiceConnectorFomConfig);
        this.b = audioConfig;
        s();
    }
}
