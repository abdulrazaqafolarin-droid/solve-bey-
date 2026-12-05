package com.microsoft.cognitiveservices.speech.intent;

import com.microsoft.cognitiveservices.speech.CancellationDetails;
import com.microsoft.cognitiveservices.speech.CancellationErrorCode;
import com.microsoft.cognitiveservices.speech.CancellationReason;
import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public final class IntentRecognitionCanceledEventArgs extends IntentRecognitionEventArgs {
    public CancellationReason e;
    public CancellationErrorCode f;
    public String g;

    public IntentRecognitionCanceledEventArgs(long j, boolean z) {
        super(j);
        a(z);
    }

    private void a(boolean z) {
        Contracts.throwIfNull(this.eventHandle, "eventHandle");
        CancellationDetails cancellationDetailsFromResult = CancellationDetails.fromResult(getResult());
        this.e = cancellationDetailsFromResult.getReason();
        this.f = cancellationDetailsFromResult.getErrorCode();
        this.g = cancellationDetailsFromResult.getErrorDetails();
        if (z) {
            super.close();
        }
    }

    public CancellationErrorCode getErrorCode() {
        return this.f;
    }

    public String getErrorDetails() {
        return this.g;
    }

    public CancellationReason getReason() {
        return this.e;
    }

    @Override // com.microsoft.cognitiveservices.speech.intent.IntentRecognitionEventArgs, com.microsoft.cognitiveservices.speech.RecognitionEventArgs, com.microsoft.cognitiveservices.speech.SessionEventArgs
    public String toString() {
        return "SessionId:" + getSessionId() + " ResultId:" + getResult().getResultId() + " IntentId:" + getResult().getIntentId() + " CancellationReason:" + this.e + " CancellationErrorCode:" + this.f + " Error details:" + this.g;
    }
}
