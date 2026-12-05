package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.RecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class MeetingTranscriptionEventArgs extends RecognitionEventArgs {
    public MeetingTranscriptionResult d;

    public MeetingTranscriptionEventArgs(long j) {
        super(j);
        a(false);
    }

    private void a(boolean z) {
        Contracts.throwIfNull(this.eventHandle, "eventHandle");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getRecognitionResult(this.eventHandle, intRef));
        this.d = new MeetingTranscriptionResult(intRef.getValue());
        Contracts.throwIfNull(getSessionId(), "SessionId");
        if (z) {
            super.close();
        }
    }

    public final MeetingTranscriptionResult getResult() {
        return this.d;
    }

    @Override // com.microsoft.cognitiveservices.speech.RecognitionEventArgs, com.microsoft.cognitiveservices.speech.SessionEventArgs
    public String toString() {
        return "SessionId:" + getSessionId() + " ResultId:" + this.d.getResultId() + " Reason:" + this.d.getReason() + " UserId:" + this.d.getUserId() + " UtteranceId:" + this.d.getUtteranceId() + " Recognized text:<" + this.d.getText() + ">.";
    }

    public MeetingTranscriptionEventArgs(long j, boolean z) {
        super(j);
        a(z);
    }
}
