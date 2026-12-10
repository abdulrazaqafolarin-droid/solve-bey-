package com.mathsolvenow.panda.app.speech;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SpeechRecognitionListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "", "onRecognizing", "", "result", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionResult;", "onRecognized", "onSessionStarted", "onSessionStopped", "onError", "error", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionError;", "onAudioLevel", "level", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SpeechRecognitionListener {
    void onAudioLevel(int level);

    void onError(@NotNull SpeechRecognitionError error);

    void onRecognized(@NotNull SpeechRecognitionResult result);

    void onRecognizing(@NotNull SpeechRecognitionResult result);

    void onSessionStarted();

    void onSessionStopped();

    /* JADX INFO: compiled from: SpeechRecognitionListener.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onAudioLevel(@NotNull SpeechRecognitionListener speechRecognitionListener, int i) {
        }
    }
}
