package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class GrammarList extends Grammar implements AutoCloseable {
    public boolean c;

    public GrammarList(long j) {
        super(j);
        this.c = false;
    }

    private final native long add(SafeHandle safeHandle, SafeHandle safeHandle2);

    private static final native long fromRecognizer(IntRef intRef, SafeHandle safeHandle);

    public static GrammarList fromRecognizer(Recognizer recognizer) {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(fromRecognizer(intRef, recognizer.getImpl()));
        return new GrammarList(intRef.getValue());
    }

    public final void a(boolean z) {
        if (this.c) {
            return;
        }
        super.close();
        this.c = true;
    }

    public void add(Grammar grammar) {
        Contracts.throwIfFail(add(getImpl(), grammar.getImpl()));
    }

    @Override // com.microsoft.cognitiveservices.speech.Grammar, java.lang.AutoCloseable
    public void close() {
        a(true);
    }
}
