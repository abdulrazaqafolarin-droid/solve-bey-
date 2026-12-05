package com.unity3d.scar.adapter.common.signals;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SignalsResult {
    public Map<String, String> a = new HashMap();
    public String b = null;

    public void addToSignalsMap(String str, String str2) {
        this.a.put(str, str2);
    }

    public String getErrorMessage() {
        return this.b;
    }

    public Map<String, String> getSignalsMap() {
        return this.a;
    }

    public void setErrorMessage(String str) {
        this.b = str;
    }
}
