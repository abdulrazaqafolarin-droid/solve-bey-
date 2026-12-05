package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SpeechRecognitionModel implements AutoCloseable {
    public String a;
    public List<String> b;
    public String c;
    public String d;
    public SafeHandle e;

    public SpeechRecognitionModel(IntRef intRef) {
        this.e = null;
        Contracts.throwIfNull(intRef, "modelInfo");
        SafeHandle safeHandle = new SafeHandle(intRef.getValue(), SafeHandleType.SpeechRecognitionModel);
        this.e = safeHandle;
        this.a = getName(safeHandle);
        String localesString = getLocalesString(this.e);
        this.b = localesString.isEmpty() ? new ArrayList<>() : Arrays.asList(localesString.split("\\|"));
        this.c = getPath(this.e);
        this.d = getVersion(this.e);
    }

    private final native String getLocalesString(SafeHandle safeHandle);

    private final native String getName(SafeHandle safeHandle);

    private final native String getPath(SafeHandle safeHandle);

    private final native String getVersion(SafeHandle safeHandle);

    @Override // java.lang.AutoCloseable
    public void close() {
        SafeHandle safeHandle = this.e;
        if (safeHandle != null) {
            safeHandle.close();
            this.e = null;
        }
    }

    public SafeHandle getImpl() {
        return this.e;
    }

    public List<String> getLocales() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public String getPath() {
        return this.c;
    }

    public String getVersion() {
        return this.d;
    }
}
