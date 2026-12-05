package com.microsoft.cognitiveservices.speech.intent;

import com.microsoft.cognitiveservices.speech.util.KeyedItem;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class PatternMatchingIntent implements KeyedItem {
    public Collection<String> Phrases;
    public String a;

    public PatternMatchingIntent(String str) {
        this.a = str;
        this.Phrases = new ArrayList();
    }

    @Override // com.microsoft.cognitiveservices.speech.util.KeyedItem
    public String getId() {
        return this.a;
    }

    public void setId(String str) {
        this.a = str;
    }

    public PatternMatchingIntent(String str, Collection<String> collection) {
        this.a = str;
        this.Phrases = collection;
    }

    public PatternMatchingIntent(String str, String... strArr) {
        this.a = str;
        this.Phrases = new ArrayList();
        for (String str2 : strArr) {
            this.Phrases.add(str2);
        }
    }
}
