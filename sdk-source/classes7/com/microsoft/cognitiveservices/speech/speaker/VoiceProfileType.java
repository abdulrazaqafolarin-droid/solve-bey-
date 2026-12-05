package com.microsoft.cognitiveservices.speech.speaker;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public enum VoiceProfileType {
    TextIndependentIdentification(1),
    TextDependentVerification(2),
    TextIndependentVerification(3);

    private final int id;

    VoiceProfileType(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
