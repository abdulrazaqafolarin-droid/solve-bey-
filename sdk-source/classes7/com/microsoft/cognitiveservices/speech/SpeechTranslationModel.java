package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechTranslationModel implements AutoCloseable {
    public String a;
    public List<String> b;
    public List<String> c;
    public String d;
    public String e;
    public SafeHandle f;

    public SpeechTranslationModel(IntRef intRef) {
        this.f = null;
        Contracts.throwIfNull(intRef, "modelInfo");
        SafeHandle safeHandle = new SafeHandle(intRef.getValue(), SafeHandleType.SpeechTranslationModel);
        this.f = safeHandle;
        this.a = getName(safeHandle);
        String sourceLanguagesString = getSourceLanguagesString(this.f);
        this.b = sourceLanguagesString.isEmpty() ? new ArrayList<>() : Arrays.asList(sourceLanguagesString.split("\\|"));
        String targetLanguagesString = getTargetLanguagesString(this.f);
        this.c = targetLanguagesString.isEmpty() ? new ArrayList<>() : Arrays.asList(targetLanguagesString.split("\\|"));
        this.d = getPath(this.f);
        this.e = getVersion(this.f);
    }

    private final native String getName(SafeHandle safeHandle);

    private final native String getPath(SafeHandle safeHandle);

    private final native String getSourceLanguagesString(SafeHandle safeHandle);

    private final native String getTargetLanguagesString(SafeHandle safeHandle);

    private final native String getVersion(SafeHandle safeHandle);

    @Override // java.lang.AutoCloseable
    public void close() {
        SafeHandle safeHandle = this.f;
        if (safeHandle != null) {
            safeHandle.close();
            this.f = null;
        }
    }

    public SafeHandle getImpl() {
        return this.f;
    }

    public String getName() {
        return this.a;
    }

    public String getPath() {
        return this.d;
    }

    public List<String> getSourceLanguages() {
        return this.b;
    }

    public List<String> getTargetLanguages() {
        return this.c;
    }

    public String getVersion() {
        return this.e;
    }
}
