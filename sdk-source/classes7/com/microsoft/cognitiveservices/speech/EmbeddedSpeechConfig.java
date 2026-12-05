package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.TelemetryManager;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class EmbeddedSpeechConfig implements AutoCloseable {
    public SpeechConfig a;
    public boolean b = false;

    static {
        try {
            Class.forName(SpeechConfig.class.getName());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    public EmbeddedSpeechConfig(long j) {
        this.a = null;
        this.a = new SpeechConfig(j);
        TelemetryManager.getSingleton();
    }

    private static final native long createEmbeddedSpeechConfig(IntRef intRef);

    private static final native long embeddedSpeechConfigAddPath(SafeHandle safeHandle, String str);

    public static final EmbeddedSpeechConfig fromPath(String str) {
        Contracts.throwIfNullOrWhitespace(str, "path");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createEmbeddedSpeechConfig(intRef));
        EmbeddedSpeechConfig embeddedSpeechConfig = new EmbeddedSpeechConfig(intRef.getValue());
        Contracts.throwIfFail(embeddedSpeechConfigAddPath(embeddedSpeechConfig.a.getImpl(), str));
        return embeddedSpeechConfig;
    }

    public static final EmbeddedSpeechConfig fromPaths(List<String> list) {
        if (list == null || list.size() == 0) {
            throw new IllegalArgumentException("paths cannot be null or empty");
        }
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(createEmbeddedSpeechConfig(intRef));
        EmbeddedSpeechConfig embeddedSpeechConfig = new EmbeddedSpeechConfig(intRef.getValue());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            Contracts.throwIfFail(embeddedSpeechConfigAddPath(embeddedSpeechConfig.a.getImpl(), it.next()));
        }
        return embeddedSpeechConfig;
    }

    private final native long getNumSpeechRecognitionModels(SafeHandle safeHandle, IntRef intRef);

    private final native long getNumSpeechTranslationModels(SafeHandle safeHandle, IntRef intRef);

    private final native long getSpeechRecognitionModel(SafeHandle safeHandle, int i, IntRef intRef);

    private final native long getSpeechTranslationModel(SafeHandle safeHandle, int i, IntRef intRef);

    private final native long setKeywordRecognitionModel(SafeHandle safeHandle, String str, String str2);

    private final native long setSpeechRecognitionModel(SafeHandle safeHandle, String str, String str2);

    private final native long setSpeechSynthesisVoice(SafeHandle safeHandle, String str, String str2);

    private final native long setSpeechTranslationModel(SafeHandle safeHandle, String str, String str2);

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        SpeechConfig speechConfig = this.a;
        if (speechConfig != null) {
            speechConfig.close();
            this.a = null;
        }
        this.b = true;
    }

    public SafeHandle getImpl() {
        Contracts.throwIfNull(this.a, "config");
        return this.a.getImpl();
    }

    public final String getKeywordRecognitionModelName() {
        return this.a.getProperty(PropertyId.KeywordRecognition_ModelName);
    }

    public String getProperty(PropertyId propertyId) {
        return this.a.getProperty(propertyId);
    }

    public final String getSpeechRecognitionModelName() {
        return this.a.getProperty(PropertyId.SpeechServiceConnection_RecoModelName);
    }

    public final List<SpeechRecognitionModel> getSpeechRecognitionModels() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getNumSpeechRecognitionModels(this.a.getImpl(), intRef));
        int value = (int) intRef.getValue();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < value; i++) {
            IntRef intRef2 = new IntRef(0L);
            Contracts.throwIfFail(getSpeechRecognitionModel(this.a.getImpl(), i, intRef2));
            arrayList.add(new SpeechRecognitionModel(intRef2));
        }
        return arrayList;
    }

    public final OutputFormat getSpeechRecognitionOutputFormat() {
        return this.a.getOutputFormat();
    }

    public final String getSpeechSynthesisOutputFormat() {
        return this.a.getSpeechSynthesisOutputFormat();
    }

    public final String getSpeechSynthesisVoiceName() {
        return this.a.getProperty(PropertyId.SpeechServiceConnection_SynthOfflineVoice);
    }

    public final String getSpeechTranslationModelName() {
        return this.a.getProperty(PropertyId.SpeechTranslation_ModelName);
    }

    public final List<SpeechTranslationModel> getSpeechTranslationModels() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getNumSpeechTranslationModels(this.a.getImpl(), intRef));
        int value = (int) intRef.getValue();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < value; i++) {
            IntRef intRef2 = new IntRef(0L);
            Contracts.throwIfFail(getSpeechTranslationModel(this.a.getImpl(), i, intRef2));
            arrayList.add(new SpeechTranslationModel(intRef2));
        }
        return arrayList;
    }

    public final void setKeywordRecognitionModel(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfFail(setKeywordRecognitionModel(this.a.getImpl(), str, str2));
    }

    public final void setProfanity(ProfanityOption profanityOption) {
        this.a.setProfanity(profanityOption);
    }

    public void setProperty(PropertyId propertyId, String str) {
        this.a.setProperty(propertyId, str);
    }

    public final void setSpeechRecognitionModel(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfFail(setSpeechRecognitionModel(this.a.getImpl(), str, str2));
    }

    public final void setSpeechRecognitionOutputFormat(OutputFormat outputFormat) {
        this.a.setOutputFormat(outputFormat);
    }

    public final void setSpeechSynthesisOutputFormat(SpeechSynthesisOutputFormat speechSynthesisOutputFormat) {
        this.a.setSpeechSynthesisOutputFormat(speechSynthesisOutputFormat);
    }

    public final void setSpeechSynthesisVoice(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfFail(setSpeechSynthesisVoice(this.a.getImpl(), str, str2));
    }

    public final void setSpeechTranslationModel(String str, String str2) {
        Contracts.throwIfNullOrWhitespace(str, MediationMetaData.KEY_NAME);
        Contracts.throwIfFail(setSpeechTranslationModel(this.a.getImpl(), str, str2));
    }

    public String getProperty(String str) {
        return this.a.getProperty(str);
    }

    public void setProperty(String str, String str2) {
        this.a.setProperty(str, str2);
    }
}
