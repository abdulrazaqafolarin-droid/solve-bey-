package com.mathsolvenow.panda.app.speech;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SpeechRecognitionListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0005H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SimpleSpeechRecognitionListener;", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "<init>", "()V", "onRecognizing", "", "result", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionResult;", "onSessionStarted", "onSessionStopped", "onError", "error", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionError;", "onAudioLevel", "level", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class SimpleSpeechRecognitionListener implements SpeechRecognitionListener {
    @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
    public void onError(@NotNull SpeechRecognitionError error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
    public void onRecognizing(@NotNull SpeechRecognitionResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
    public void onSessionStarted() {
    }

    @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
    public void onSessionStopped() {
    }

    @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
    public void onAudioLevel(int level) {
    }
}
