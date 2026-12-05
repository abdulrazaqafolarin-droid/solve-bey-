package com.qonversion.android.sdk.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LoadStoreProductsState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/internal/LoadStoreProductsState;", "", "(Ljava/lang/String;I)V", "NotStartedYet", "Loading", "Loaded", "Failed", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum LoadStoreProductsState {
    NotStartedYet,
    Loading,
    Loaded,
    Failed;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<LoadStoreProductsState> getEntries() {
        return $ENTRIES;
    }
}
