package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;
import com.microsoft.cognitiveservices.speech.util.SafeHandleType;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import com.qonversion.android.sdk.internal.redemption.RedemptionManager;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TurnStatusReceivedEventArgs {
    public SafeHandle a;
    public String b;
    public String c;
    public int d;

    public TurnStatusReceivedEventArgs(long j) {
        this.a = null;
        this.b = "";
        this.c = "";
        this.d = RedemptionManager.HTTP_NOT_FOUND;
        Contracts.throwIfNull(j, "eventArgs");
        this.a = new SafeHandle(j, SafeHandleType.TurnStatusReceivedEvent);
        StringRef stringRef = new StringRef("");
        Contracts.throwIfFail(getInteractionId(this.a, stringRef));
        this.b = stringRef.getValue();
        StringRef stringRef2 = new StringRef("");
        Contracts.throwIfFail(getConversationId(this.a, stringRef2));
        this.c = stringRef2.getValue();
        IntRef intRef = new IntRef(0L);
        getStatusCode(this.a, intRef);
        this.d = (int) intRef.getValue();
    }

    private final native long getConversationId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getInteractionId(SafeHandle safeHandle, StringRef stringRef);

    private final native long getStatusCode(SafeHandle safeHandle, IntRef intRef);

    public String getConversationId() {
        return this.c;
    }

    public String getInteractionId() {
        return this.b;
    }

    public int getStatusCode() {
        return this.d;
    }
}
