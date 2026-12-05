package com.microsoft.cognitiveservices.speech.speaker;

import com.microsoft.cognitiveservices.speech.PropertyCollection;
import com.microsoft.cognitiveservices.speech.PropertyId;
import com.microsoft.cognitiveservices.speech.ResultReason;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.math.BigInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class VoiceProfileEnrollmentResult implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b;
    public String c;
    public ResultReason d;
    public String e;
    public int f;
    public BigInteger g;
    public int h;
    public BigInteger i;
    public BigInteger j;
    public BigInteger k;
    public BigInteger l;
    public String m;
    public String n;

    public VoiceProfileEnrollmentResult(long j) {
        this.a = null;
        this.b = null;
        this.c = "";
        this.e = "";
        this.f = 0;
        this.h = 0;
        this.m = "";
        this.n = "";
        this.a = new SafeHandle(j, SafeHandleType.VoiceProfileEnrollmentResult);
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getResultId(this.a, stringRef));
        this.c = stringRef.getValue();
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getResultReason(this.a, intRef));
        this.d = ResultReason.values()[(int) intRef.getValue()];
        IntRef intRef2 = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBagFromResult(this.a, intRef2));
        PropertyCollection propertyCollection = new PropertyCollection(intRef2);
        this.b = propertyCollection;
        this.e = propertyCollection.getProperty("enrollment.profileId");
        String property = this.b.getProperty("enrollment.enrollmentsCount");
        this.f = property.isEmpty() ? 0 : Integer.parseInt(property);
        String property2 = this.b.getProperty("enrollment.remainingEnrollmentsCount");
        this.h = property2.isEmpty() ? 0 : Integer.parseInt(property2);
        String property3 = this.b.getProperty("enrollment.enrollmentsLengthInSec");
        this.g = property3.isEmpty() ? BigInteger.ZERO : new BigInteger(property3);
        String property4 = this.b.getProperty("enrollment.remainingEnrollmentsSpeechLengthInSec");
        this.i = property4.isEmpty() ? BigInteger.ZERO : new BigInteger(property4);
        String property5 = this.b.getProperty("enrollment.audioLengthInSec");
        this.j = property5.isEmpty() ? BigInteger.ZERO : new BigInteger(property5);
        String property6 = this.b.getProperty("enrollment.audioSpeechLengthInSec");
        this.k = property6.isEmpty() ? BigInteger.ZERO : new BigInteger(property6);
        String property7 = this.b.getProperty("enrollment.enrollmentsSpeechLengthInSec");
        this.l = property7.isEmpty() ? BigInteger.ZERO : new BigInteger(property7);
        this.m = this.b.getProperty("enrollment.createdDateTime");
        this.n = this.b.getProperty("enrollment.lastUpdatedDateTime");
    }

    private final native long getPropertyBagFromResult(SafeHandle safeHandle, IntRef intRef);

    private final native long getResultId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getResultReason(SafeHandle safeHandle, IntRef intRef);

    @Override // java.lang.AutoCloseable
    public void close() {
        PropertyCollection propertyCollection = this.b;
        if (propertyCollection != null) {
            propertyCollection.close();
            this.b = null;
        }
        SafeHandle safeHandle = this.a;
        if (safeHandle != null) {
            safeHandle.close();
            this.a = null;
        }
    }

    public BigInteger getAudioLength() {
        return this.j;
    }

    public BigInteger getAudioSpeechLength() {
        return this.k;
    }

    public String getCreatedTime() {
        return this.m;
    }

    public int getEnrollmentsCount() {
        return this.f;
    }

    public BigInteger getEnrollmentsLength() {
        return this.g;
    }

    public BigInteger getEnrollmentsSpeechLength() {
        return this.l;
    }

    public SafeHandle getImpl() {
        Contracts.throwIfNull(this.a, "result");
        return this.a;
    }

    public String getLastUpdatedDateTime() {
        return this.n;
    }

    public String getProfileId() {
        return this.e;
    }

    public PropertyCollection getProperties() {
        return this.b;
    }

    public ResultReason getReason() {
        return this.d;
    }

    public int getRemainingEnrollmentsCount() {
        return this.h;
    }

    public BigInteger getRemainingEnrollmentsSpeechLength() {
        return this.i;
    }

    public String getResultId() {
        return this.c;
    }

    public String toString() {
        return "ResultId:" + getResultId() + " Reason:" + getReason() + " Json:" + this.b.getProperty(PropertyId.SpeechServiceResponse_JsonResult);
    }
}
