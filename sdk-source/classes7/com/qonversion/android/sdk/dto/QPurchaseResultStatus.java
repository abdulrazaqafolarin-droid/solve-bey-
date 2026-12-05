package com.qonversion.android.sdk.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QPurchaseResultStatus.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/dto/QPurchaseResultStatus;", "", "(Ljava/lang/String;I)V", "Success", "UserCanceled", "Pending", "Error", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QPurchaseResultStatus {
    Success,
    UserCanceled,
    Pending,
    Error;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<QPurchaseResultStatus> getEntries() {
        return $ENTRIES;
    }
}
