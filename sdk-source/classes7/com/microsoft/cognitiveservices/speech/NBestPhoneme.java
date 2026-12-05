package com.microsoft.cognitiveservices.speech;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class NBestPhoneme {
    public String a;
    public double b;

    public NBestPhoneme(JSONObject jSONObject) {
        this.a = jSONObject.optString("Phoneme");
        this.b = jSONObject.optDouble("Score");
    }

    public String getPhoneme() {
        return this.a;
    }

    public double getScore() {
        return this.b;
    }
}
