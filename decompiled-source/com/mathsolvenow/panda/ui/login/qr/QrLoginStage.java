package com.mathsolvenow.panda.ui.login.qr;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QrLoginFlow.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/mathsolvenow/panda/ui/login/qr/QrLoginStage;", "", "<init>", "(Ljava/lang/String;I)V", "SCANNING", "LOADING", "LOGIN_REQUIRED", "SIGNING_IN", "SUCCESS", "SAME_ACCOUNT", "ERROR", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum QrLoginStage {
    SCANNING,
    LOADING,
    LOGIN_REQUIRED,
    SIGNING_IN,
    SUCCESS,
    SAME_ACCOUNT,
    ERROR;

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    @NotNull
    public static EnumEntries<QrLoginStage> getEntries() {
        return b;
    }
}
