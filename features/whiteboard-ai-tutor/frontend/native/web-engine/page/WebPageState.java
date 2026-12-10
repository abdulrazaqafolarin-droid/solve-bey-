package com.mathsolvenow.web.page;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebPageContainer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/web/page/WebPageState;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZING", "LOADING", "READY", "FAILED", "RECOVERING", "DISPOSED", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WebPageState {
    INITIALIZING,
    LOADING,
    READY,
    FAILED,
    RECOVERING,
    DISPOSED;

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    @NotNull
    public static EnumEntries<WebPageState> getEntries() {
        return b;
    }
}
