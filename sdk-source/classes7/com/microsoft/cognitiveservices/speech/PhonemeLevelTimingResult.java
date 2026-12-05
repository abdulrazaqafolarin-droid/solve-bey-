package com.microsoft.cognitiveservices.speech;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PhonemeLevelTimingResult extends TimingResult {
    public String c;
    public double d;
    public List<NBestPhoneme> e;

    public PhonemeLevelTimingResult(JSONObject jSONObject) {
        super(jSONObject);
        this.c = jSONObject.optString("Phoneme");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("PronunciationAssessment");
        if (jSONObjectOptJSONObject != null) {
            this.d = jSONObjectOptJSONObject.optDouble("AccuracyScore");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("NBestPhonemes");
        if (jSONArrayOptJSONArray != null) {
            this.e = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.e.add(new NBestPhoneme(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
    }

    public double getAccuracyScore() {
        return this.d;
    }

    public List<NBestPhoneme> getNBestPhonemes() {
        return this.e;
    }

    public String getPhoneme() {
        return this.c;
    }
}
