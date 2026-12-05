package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.CancellationDetails;
import com.microsoft.cognitiveservices.speech.CancellationErrorCode;
import com.microsoft.cognitiveservices.speech.CancellationReason;
import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class ConversationTranscriptionCanceledEventArgs extends ConversationTranscriptionEventArgs {
    public String e;
    public CancellationReason f;
    public CancellationErrorCode g;
    public String h;

    public ConversationTranscriptionCanceledEventArgs(long j, boolean z) {
        super(j);
        a(z);
    }

    private void a(boolean z) {
        Contracts.throwIfNull(this.eventHandle, "eventHandle");
        String sessionId = getSessionId();
        this.e = sessionId;
        Contracts.throwIfNull(sessionId, "SessionId");
        CancellationDetails cancellationDetailsFromResult = CancellationDetails.fromResult(getResult());
        this.f = cancellationDetailsFromResult.getReason();
        this.g = cancellationDetailsFromResult.getErrorCode();
        this.h = cancellationDetailsFromResult.getErrorDetails();
        if (z) {
            super.close();
        }
    }

    public CancellationErrorCode getErrorCode() {
        return this.g;
    }

    public String getErrorDetails() {
        return this.h;
    }

    public CancellationReason getReason() {
        return this.f;
    }

    @Override // com.microsoft.cognitiveservices.speech.transcription.ConversationTranscriptionEventArgs, com.microsoft.cognitiveservices.speech.RecognitionEventArgs, com.microsoft.cognitiveservices.speech.SessionEventArgs
    public String toString() {
        return "SessionId:" + this.e + " ResultId:" + getResult().getResultId() + " CancellationReason:" + this.f + " CancellationErrorCode:" + this.g + " Error details:<" + this.h;
    }
}
