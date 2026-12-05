package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.math.BigInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class RecognitionResult implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b;
    public String c;
    public ResultReason d;
    public String e;
    public BigInteger f;
    public BigInteger g;
    public int h;

    public RecognitionResult(long j) {
        this.a = null;
        this.b = null;
        if (j != 0) {
            this.a = new SafeHandle(j, SafeHandleType.RecognitionResult);
            StringRef stringRef = new StringRef("");
            Contracts.throwIfFail(getResultId(this.a, stringRef));
            this.c = stringRef.getValue();
            IntRef intRef = new IntRef(0L);
            Contracts.throwIfFail(getResultReason(this.a, intRef));
            this.d = ResultReason.values()[(int) intRef.getValue()];
            Contracts.throwIfFail(getResultText(this.a, stringRef));
            this.e = stringRef.getValue();
            this.f = getResultDuration(this.a, intRef);
            Contracts.throwIfFail(intRef.getValue());
            this.g = getResultOffset(this.a, intRef);
            Contracts.throwIfFail(intRef.getValue());
            this.h = getResultChannel(this.a, intRef);
            Contracts.throwIfFail(intRef.getValue());
            IntRef intRef2 = new IntRef(0L);
            Contracts.throwIfFail(getPropertyBagFromResult(this.a, intRef2));
            this.b = new PropertyCollection(intRef2);
        }
    }

    private final native long getPropertyBagFromResult(SafeHandle safeHandle, IntRef intRef);

    private final native int getResultChannel(SafeHandle safeHandle, IntRef intRef);

    private final native BigInteger getResultDuration(SafeHandle safeHandle, IntRef intRef);

    private final native long getResultId(SafeHandle safeHandle, StringRef stringRef);

    private final native BigInteger getResultOffset(SafeHandle safeHandle, IntRef intRef);

    private final native long getResultReason(SafeHandle safeHandle, IntRef intRef);

    private final native long getResultText(SafeHandle safeHandle, StringRef stringRef);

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
    }

    public int getChannel() {
        return this.h;
    }

    public BigInteger getDuration() {
        return this.f;
    }

    public SafeHandle getImpl() {
        Contracts.throwIfNull(this.a, "result");
        return this.a;
    }

    public BigInteger getOffset() {
        return this.g;
    }

    public PropertyCollection getProperties() {
        return this.b;
    }

    public ResultReason getReason() {
        return this.d;
    }

    public String getResultId() {
        return this.c;
    }

    public String getText() {
        return this.e;
    }
}
