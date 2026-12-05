package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ContentAssessmentResult {
    public double a;
    public double b;
    public double c;

    public ContentAssessmentResult(PropertyCollection propertyCollection) {
        this.a = Double.parseDouble(propertyCollection.getProperty("ContentAssessment_GrammarScore"));
        this.b = Double.parseDouble(propertyCollection.getProperty("ContentAssessment_VocabularyScore"));
        this.c = Double.parseDouble(propertyCollection.getProperty("ContentAssessment_TopicScore"));
    }

    public Double getGrammarScore() {
        return Double.valueOf(this.a);
    }

    public Double getTopicScore() {
        return Double.valueOf(this.c);
    }

    public Double getVocabularyScore() {
        return Double.valueOf(this.b);
    }
}
