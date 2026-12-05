package com.microsoft.cognitiveservices.speech;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class WordLevelTimingResult extends TimingResult {
    public String c;
    public double d;
    public String e;
    public List<PhonemeLevelTimingResult> f;
    public List<SyllableLevelTimingResult> g;

    public WordLevelTimingResult(JSONObject jSONObject) {
        super(jSONObject);
        this.c = jSONObject.optString("Word");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("PronunciationAssessment");
        if (jSONObjectOptJSONObject != null) {
            this.d = jSONObjectOptJSONObject.optDouble("AccuracyScore");
            this.e = jSONObjectOptJSONObject.optString("ErrorType");
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("Phonemes");
        if (jSONArrayOptJSONArray != null) {
            this.f = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.f.add(new PhonemeLevelTimingResult(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("Syllables");
        if (jSONArrayOptJSONArray2 != null) {
            this.g = new ArrayList();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                this.g.add(new SyllableLevelTimingResult(jSONArrayOptJSONArray2.optJSONObject(i2)));
            }
        }
    }

    public double getAccuracyScore() {
        return this.d;
    }

    public String getErrorType() {
        return this.e;
    }

    public List<PhonemeLevelTimingResult> getPhonemes() {
        return this.f;
    }

    public List<SyllableLevelTimingResult> getSyllables() {
        return this.g;
    }

    public String getWord() {
        return this.c;
    }
}
