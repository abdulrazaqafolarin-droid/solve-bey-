package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ConnectionMessage implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b;
    public byte[] c = null;

    public ConnectionMessage(long j) {
        this.a = null;
        this.b = null;
        Contracts.throwIfNull(j, "message is null");
        this.a = new SafeHandle(j, SafeHandleType.ConnectionMessage);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.a, intRef));
        this.b = new PropertyCollection(intRef);
    }

    private final native byte[] getMessageData(SafeHandle safeHandle, IntRef intRef);

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
        PropertyCollection propertyCollection = this.b;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.b = null;
        }
        this.c = null;
    }

    public byte[] getBinaryMessage() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        if (this.c == null) {
            IntRef intRef = new IntRef(0L);
            this.c = getMessageData(this.a, intRef);
            Contracts.throwIfFail(intRef.getValue());
        }
        return this.c;
    }

    public String getPath() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        return this.b.getProperty("connection.message.path");
    }

    public PropertyCollection getProperties() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        return this.b;
    }

    public String getTextMessage() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        return this.b.getProperty("connection.message.text.message");
    }

    public boolean isBinaryMessage() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        return this.b.getProperty("connection.message.type").equals("binary");
    }

    public boolean isTextMessage() {
        Contracts.throwIfNull(this.a, "messageHandle is null");
        return this.b.getProperty("connection.message.type").equals("text");
    }

    public String toString() {
        StringBuilder sb;
        String textMessage;
        Contracts.throwIfNull(this.a, "messageHandle is null");
        if (isTextMessage()) {
            sb = new StringBuilder();
            sb.append("Path: ");
            sb.append(getPath());
            sb.append(", Type: text, Message: ");
            textMessage = getTextMessage();
        } else {
            if (!isBinaryMessage()) {
                return "";
            }
            sb = new StringBuilder();
            sb.append("Path: ");
            sb.append(getPath());
            sb.append(", Type: binary, Size: ");
            sb.append(getBinaryMessage() == null ? 0 : getBinaryMessage().length);
            textMessage = " bytes";
        }
        sb.append(textMessage);
        return sb.toString();
    }
}
