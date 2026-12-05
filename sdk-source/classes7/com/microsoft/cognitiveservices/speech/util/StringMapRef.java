package com.microsoft.cognitiveservices.speech.util;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class StringMapRef {
    public Map<String, String> a = new HashMap();

    public Map<String, String> getValue() {
        return this.a;
    }

    public void setValue(String str, String str2) {
        this.a.put(str, str2);
    }
}
