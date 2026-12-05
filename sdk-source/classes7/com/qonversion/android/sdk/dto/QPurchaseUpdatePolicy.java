package com.qonversion.android.sdk.dto;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QPurchaseUpdatePolicy.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0003\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;", "", "(Ljava/lang/String;I)V", "toReplacementMode", "", "toReplacementMode$sdk_release", "ChargeFullPrice", "ChargeProratedPrice", "WithTimeProration", "Deferred", "WithoutProration", "Unknown", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QPurchaseUpdatePolicy {
    ChargeFullPrice,
    ChargeProratedPrice,
    WithTimeProration,
    Deferred,
    WithoutProration,
    Unknown;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: compiled from: QPurchaseUpdatePolicy.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QPurchaseUpdatePolicy.values().length];
            try {
                iArr[QPurchaseUpdatePolicy.ChargeFullPrice.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QPurchaseUpdatePolicy.ChargeProratedPrice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QPurchaseUpdatePolicy.WithTimeProration.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QPurchaseUpdatePolicy.Deferred.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QPurchaseUpdatePolicy.WithoutProration.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static EnumEntries<QPurchaseUpdatePolicy> getEntries() {
        return $ENTRIES;
    }

    public final int toReplacementMode$sdk_release() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return 5;
        }
        int i2 = 2;
        if (i != 2) {
            i2 = 3;
            if (i == 3) {
                return 1;
            }
            if (i == 4) {
                return 6;
            }
            if (i != 5) {
                return 0;
            }
        }
        return i2;
    }
}
