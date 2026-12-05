package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PronunciationAssessmentResult {
    public double a;
    public double b;
    public double c;
    public double d;
    public double e;
    public ContentAssessmentResult f;
    public List<WordLevelTimingResult> g;

    public PronunciationAssessmentResult(PropertyCollection propertyCollection) {
        this.a = Double.parseDouble(propertyCollection.getProperty("AccuracyScore", "-1"));
        this.b = Double.parseDouble(propertyCollection.getProperty("PronScore", "-1"));
        this.c = Double.parseDouble(propertyCollection.getProperty("CompletenessScore", "-1"));
        this.d = Double.parseDouble(propertyCollection.getProperty("FluencyScore", "-1"));
        this.e = Double.parseDouble(propertyCollection.getProperty("ProsodyScore", "-1"));
        if (!propertyCollection.getProperty("ContentAssessment_GrammarScore").isEmpty()) {
            this.f = new ContentAssessmentResult(propertyCollection);
        }
        String property = propertyCollection.getProperty(PropertyId.SpeechServiceResponse_JsonResult);
        if (property == null || property.isEmpty()) {
            return;
        }
        this.g = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(property).getJSONArray("NBest").getJSONObject(0).getJSONArray("Words");
            for (int i = 0; i < jSONArray.length(); i++) {
                this.g.add(new WordLevelTimingResult(jSONArray.getJSONObject(i)));
            }
        } catch (JSONException unused) {
        }
    }

    public static PronunciationAssessmentResult fromResult(SpeechRecognitionResult speechRecognitionResult) {
        Contracts.throwIfNull(speechRecognitionResult, "speechRecognitionResult cannot be null");
        if (speechRecognitionResult.getProperties().getProperty("AccuracyScore").isEmpty() && speechRecognitionResult.getProperties().getProperty("ContentAssessment_GrammarScore").isEmpty()) {
            return null;
        }
        return new PronunciationAssessmentResult(speechRecognitionResult.getProperties());
    }

    public Double getAccuracyScore() {
        return Double.valueOf(this.a);
    }

    public Double getCompletenessScore() {
        return Double.valueOf(this.c);
    }

    public ContentAssessmentResult getContentAssessmentResult() {
        return this.f;
    }

    public Double getFluencyScore() {
        return Double.valueOf(this.d);
    }

    public Double getPronunciationScore() {
        return Double.valueOf(this.b);
    }

    public Double getProsodyScore() {
        double d = this.e;
        if (d >= 0.0d) {
            return Double.valueOf(d);
        }
        return null;
    }

    public List<WordLevelTimingResult> getWords() {
        return this.g;
    }
}
