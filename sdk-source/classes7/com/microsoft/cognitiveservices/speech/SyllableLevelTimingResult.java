package com.microsoft.cognitiveservices.speech;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class SyllableLevelTimingResult extends TimingResult {
    public String c;
    public String d;
    public double e;

    public SyllableLevelTimingResult(JSONObject jSONObject) {
        super(jSONObject);
        this.c = jSONObject.optString("Syllable");
        this.d = jSONObject.optString("Grapheme");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("PronunciationAssessment");
        if (jSONObjectOptJSONObject != null) {
            this.e = jSONObjectOptJSONObject.optDouble("AccuracyScore");
        }
    }

    public double getAccuracyScore() {
        return this.e;
    }

    public String getGrapheme() {
        return this.d;
    }

    public String getSyllable() {
        return this.c;
    }
}
