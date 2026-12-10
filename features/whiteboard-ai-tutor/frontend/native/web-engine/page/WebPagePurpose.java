package com.mathsolvenow.web.page;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebPageContainer.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/mathsolvenow/web/page/WebPagePurpose;", "", "<init>", "(Ljava/lang/String;I)V", "PAGE", "PREFETCH", "PRINT", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum WebPagePurpose {
    PAGE,
    PREFETCH,
    PRINT;

    public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

    @NotNull
    public static EnumEntries<WebPagePurpose> getEntries() {
        return b;
    }
}
