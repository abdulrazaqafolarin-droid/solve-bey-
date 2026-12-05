package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.SessionEventArgs;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class ConversationParticipantsChangedEventArgs extends SessionEventArgs {
    public List<Participant> d;
    public ParticipantChangedReason e;

    public ConversationParticipantsChangedEventArgs(long j, boolean z) {
        super(j);
        b(j, z);
    }

    private final native long getParticipantAt(SafeHandle safeHandle, int i, IntRef intRef);

    private final native long getReason(SafeHandle safeHandle, IntRef intRef);

    public final void b(long j, boolean z) {
        Contracts.throwIfNull(this.eventHandle, "eventHandle");
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(getReason(this.eventHandle, intRef));
        this.e = ParticipantChangedReason.values()[(int) intRef.getValue()];
        this.d = new ArrayList();
        IntRef intRef2 = new IntRef(0L);
        SafeHandle safeHandle = this.eventHandle;
        int i = 0;
        while (true) {
            getParticipantAt(safeHandle, i, intRef2);
            if (intRef2.getValue() == 0 || intRef2.getValue() == -1) {
                break;
            }
            this.d.add(new Participant(intRef2.getValue()));
            intRef2 = new IntRef(0L);
            i++;
            safeHandle = this.eventHandle;
        }
        if (z) {
            super.close();
        }
    }

    public List<Participant> getParticipants() {
        return this.d;
    }

    public ParticipantChangedReason getReason() {
        return this.e;
    }

    @Override // com.microsoft.cognitiveservices.speech.SessionEventArgs
    public String toString() {
        return "SessionId:" + getSessionId() + " Reason:" + this.e + " Participants:" + this.d.size();
    }
}
