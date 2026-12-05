package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public enum ProfanityOption {
    Masked(0),
    Removed(1),
    Raw(2);

    private final int profanity;

    ProfanityOption(int i) {
        this.profanity = i;
    }

    public int getValue() {
        return this.profanity;
    }
}
