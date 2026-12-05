package com.microsoft.cognitiveservices.speech.intent;

import com.microsoft.cognitiveservices.speech.util.KeyedItemHashMap;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PatternMatchingModel extends LanguageUnderstandingModel {
    public KeyedItemHashMap<PatternMatchingIntent> b;
    public KeyedItemHashMap<PatternMatchingEntity> c;

    public PatternMatchingModel(String str) {
        this.modelId = str;
        this.b = new KeyedItemHashMap<>();
        this.c = new KeyedItemHashMap<>();
    }

    public KeyedItemHashMap<PatternMatchingEntity> getEntities() {
        return this.c;
    }

    public KeyedItemHashMap<PatternMatchingIntent> getIntents() {
        return this.b;
    }
}
