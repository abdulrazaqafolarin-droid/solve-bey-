package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public enum PronunciationAssessmentGranularity {
    Phoneme(1),
    Word(2),
    FullText(3);

    private final int id;

    PronunciationAssessmentGranularity(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
