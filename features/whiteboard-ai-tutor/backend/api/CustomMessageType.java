package com.mathsolvenow.panda.app.service;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: JPushReceiver.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/mathsolvenow/panda/app/service/CustomMessageType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "solve", "aitutor", "inviteCodeBindSuccess", "tuling", "figureOcr", "questionVideo", "questionVideoCover", "questionVisuals", "answerVisualAnnotation", "refreshData", "spCheckoutPaid", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum CustomMessageType {
    solve(1),
    aitutor(2),
    inviteCodeBindSuccess(3),
    tuling(4),
    figureOcr(5),
    questionVideo(8),
    questionVideoCover(9),
    questionVisuals(10),
    answerVisualAnnotation(11),
    refreshData(12),
    spCheckoutPaid(13);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    CustomMessageType(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<CustomMessageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
