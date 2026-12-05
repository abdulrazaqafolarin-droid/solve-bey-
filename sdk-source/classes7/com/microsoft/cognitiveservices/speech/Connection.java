package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.dialog.DialogServiceConnector;
import com.microsoft.cognitiveservices.speech.transcription.ConversationTranslator;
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
public final class Connection implements AutoCloseable {
    public static Set<Connection> f = Collections.synchronizedSet(new HashSet());
    public AtomicInteger a;
    public SafeHandle b;
    public boolean c;
    public final EventHandlerImpl<ConnectionEventArgs> connected;
    public final Object d;
    public final EventHandlerImpl<ConnectionEventArgs> disconnected;
    public int e;
    public final EventHandlerImpl<ConnectionMessageEventArgs> messageReceived;

    public Connection(IntRef intRef) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.a = atomicInteger;
        this.connected = new EventHandlerImpl<>(atomicInteger);
        this.disconnected = new EventHandlerImpl<>(this.a);
        this.messageReceived = new EventHandlerImpl<>(this.a);
        this.c = false;
        this.d = new Object();
        this.e = 0;
        Contracts.throwIfNull(intRef, "Connection");
        this.b = new SafeHandle(intRef.getValue(), SafeHandleType.Connection);
        k();
    }

    private final native long closeConnection(SafeHandle safeHandle);

    private void connectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.c) {
                return;
            }
            ConnectionEventArgs connectionEventArgs = new ConnectionEventArgs(j, true);
            EventHandlerImpl<ConnectionEventArgs> eventHandlerImpl = this.connected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native long connectionConnectedSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long connectionDisconnectedSetCallback(long j);

    private static final native long connectionFromConversationTranslator(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromDialogServiceConnector(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromRecognizer(SafeHandle safeHandle, IntRef intRef);

    private static final native long connectionFromSpeechSynthesizer(SafeHandle safeHandle, IntRef intRef);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long connectionMessageReceivedSetCallback(long j);

    /* JADX INFO: Access modifiers changed from: private */
    public final native long connectionSendMessage(SafeHandle safeHandle, String str, String str2);

    private final native long connectionSetMessageProperty(SafeHandle safeHandle, String str, String str2, String str3);

    private void disconnectedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.c) {
                return;
            }
            ConnectionEventArgs connectionEventArgs = new ConnectionEventArgs(j, true);
            EventHandlerImpl<ConnectionEventArgs> eventHandlerImpl = this.disconnected;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    public static Connection fromConversationTranslator(ConversationTranslator conversationTranslator) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromConversationTranslator(conversationTranslator.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromDialogServiceConnector(DialogServiceConnector dialogServiceConnector) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromDialogServiceConnector(dialogServiceConnector.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromRecognizer(Recognizer recognizer) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromRecognizer(recognizer.getImpl(), intRef));
        return new Connection(intRef);
    }

    public static Connection fromSpeechSynthesizer(SpeechSynthesizer speechSynthesizer) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(connectionFromSpeechSynthesizer(speechSynthesizer.getImpl(), intRef));
        return new Connection(intRef);
    }

    private void messageReceivedEventCallback(long j) {
        try {
            Contracts.throwIfNull(this, "connection");
            if (this.c) {
                return;
            }
            ConnectionMessageEventArgs connectionMessageEventArgs = new ConnectionMessageEventArgs(j);
            EventHandlerImpl<ConnectionMessageEventArgs> eventHandlerImpl = this.messageReceived;
            if (eventHandlerImpl != null) {
                eventHandlerImpl.fireEvent(this, connectionMessageEventArgs);
            }
        } catch (Exception unused) {
        }
    }

    private final native long openConnection(SafeHandle safeHandle, boolean z);

    @Override // java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            try {
                if (this.e != 0) {
                    throw new IllegalStateException("Cannot dispose a connection while async method is running. Await async method to avoid unexpected disposals.");
                }
                g(true);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void closeConnection() {
        Contracts.throwIfFail(closeConnection(this.b));
    }

    public final void g(boolean z) {
        if (!this.c && z) {
            SafeHandle safeHandle = this.b;
            if (safeHandle != null) {
                safeHandle.close();
                this.b = null;
            }
            f.remove(this);
            AsyncThreadService.shutdown();
            this.c = true;
        }
    }

    public final void h(Runnable runnable) {
        synchronized (this.d) {
            this.e++;
        }
        if (this.c) {
            throw new IllegalStateException(Connection.class.getName());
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

    public final void k() {
        AsyncThreadService.initialize();
        this.connected.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.Connection.2
            @Override // java.lang.Runnable
            public void run() {
                Connection.f.add(this);
                Connection connection = Connection.this;
                connection.connectionConnectedSetCallback(connection.b.getValue());
            }
        });
        this.disconnected.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.Connection.3
            @Override // java.lang.Runnable
            public void run() {
                Connection.f.add(this);
                Connection connection = Connection.this;
                connection.connectionDisconnectedSetCallback(connection.b.getValue());
            }
        });
        this.messageReceived.updateNotificationOnConnected(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.Connection.4
            @Override // java.lang.Runnable
            public void run() {
                Connection.f.add(this);
                Connection connection = Connection.this;
                connection.connectionMessageReceivedSetCallback(connection.b.getValue());
            }
        });
    }

    public void openConnection(boolean z) {
        Contracts.throwIfFail(openConnection(this.b, z));
    }

    public Future<Void> sendMessageAsync(final String str, final String str2) {
        return AsyncThreadService.submit(new Callable<Void>() { // from class: com.microsoft.cognitiveservices.speech.Connection.1
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() {
                this.h(new Runnable() { // from class: com.microsoft.cognitiveservices.speech.Connection.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Connection connection = Connection.this;
                        SafeHandle safeHandle = connection.b;
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        Contracts.throwIfFail(connection.connectionSendMessage(safeHandle, str, str2));
                    }
                });
                return null;
            }
        });
    }

    public void setMessageProperty(String str, String str2, String str3) {
        Contracts.throwIfFail(connectionSetMessageProperty(this.b, str, str2, str3));
    }
}
