package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.tiktok.appevents.contents.TTContentsEventConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PronunciationAssessmentConfig implements AutoCloseable {
    public SafeHandle a;
    public PropertyCollection b;
    public boolean c;

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public PronunciationAssessmentConfig(long j) {
        this.a = null;
        this.b = null;
        this.c = false;
        f(j);
    }

    private final native long applyTo(SafeHandle safeHandle, SafeHandle safeHandle2);

    private static final native long create(IntRef intRef, String str, int i, int i2, boolean z);

    private static final native long fromJson(IntRef intRef, String str);

    public static PronunciationAssessmentConfig fromJson(String str) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromJson(intRef, str));
        return new PronunciationAssessmentConfig(intRef.getValue());
    }

    private final native long getPropertyBag(SafeHandle safeHandle, IntRef intRef);

    private final native String toJson(SafeHandle safeHandle);

    public void applyTo(Recognizer recognizer) {
        Contracts.throwIfNull(this.a, "configHandle");
        Contracts.throwIfNull(recognizer, "recognizer");
        Contracts.throwIfNull(recognizer.getImpl(), "recoHandle");
        applyTo(this.a, recognizer.getImpl());
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.c) {
            return;
        }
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
        this.c = true;
    }

    public void enableContentAssessmentWithTopic(String str) {
        Contracts.throwIfNull(str, "topic");
        this.b.setProperty(PropertyId.PronunciationAssessment_ContentTopic, str);
    }

    public void enableProsodyAssessment() {
        this.b.setProperty(PropertyId.PronunciationAssessment_EnableProsodyAssessment, "true");
    }

    public final void f(long j) {
        Contracts.throwIfNull(j, "handleValue");
        this.a = new SafeHandle(j, SafeHandleType.PronunciationAssessmentConfig);
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getPropertyBag(this.a, intRef));
        this.b = new PropertyCollection(intRef);
    }

    public SafeHandle getImpl() {
        return this.a;
    }

    public String getReferenceText() {
        return this.b.getProperty(PropertyId.PronunciationAssessment_ReferenceText);
    }

    public void setNBestPhonemeCount(int i) {
        this.b.setProperty(PropertyId.PronunciationAssessment_NBestPhonemeCount, String.valueOf(i));
    }

    public void setPhonemeAlphabet(String str) {
        Contracts.throwIfNull(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.b.setProperty(PropertyId.PronunciationAssessment_PhonemeAlphabet, str);
    }

    public void setReferenceText(String str) {
        Contracts.throwIfNull(str, TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE);
        this.b.setProperty(PropertyId.PronunciationAssessment_ReferenceText, str);
    }

    public String toJson() {
        Contracts.throwIfNull(this.a, "configHandle");
        return toJson(this.a);
    }

    public PronunciationAssessmentConfig(String str) {
        this(str, PronunciationAssessmentGradingSystem.FivePoint, PronunciationAssessmentGranularity.Phoneme);
    }

    public PronunciationAssessmentConfig(String str, PronunciationAssessmentGradingSystem pronunciationAssessmentGradingSystem, PronunciationAssessmentGranularity pronunciationAssessmentGranularity) {
        this(str, pronunciationAssessmentGradingSystem, pronunciationAssessmentGranularity, false);
    }

    public PronunciationAssessmentConfig(String str, PronunciationAssessmentGradingSystem pronunciationAssessmentGradingSystem, PronunciationAssessmentGranularity pronunciationAssessmentGranularity, boolean z) {
        this.a = null;
        this.b = null;
        this.c = false;
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(create(intRef, str, pronunciationAssessmentGradingSystem.getValue(), pronunciationAssessmentGranularity.getValue(), z));
        f(intRef.getValue());
    }
}
