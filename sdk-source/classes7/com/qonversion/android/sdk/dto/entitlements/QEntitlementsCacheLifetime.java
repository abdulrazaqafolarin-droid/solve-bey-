package com.qonversion.android.sdk.dto.entitlements;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.IntCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: QEntitlementsCacheLifetime.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/qonversion/android/sdk/dto/entitlements/QEntitlementsCacheLifetime;", "", "days", "", "(Ljava/lang/String;II)V", "getDays", "()I", "Week", "TwoWeeks", "Month", "TwoMonths", "ThreeMonths", "SixMonths", "Year", "Unlimited", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum QEntitlementsCacheLifetime {
    Week(7),
    TwoWeeks(14),
    Month(30),
    TwoMonths(60),
    ThreeMonths(90),
    SixMonths(180),
    Year(365),
    Unlimited(IntCompanionObject.MAX_VALUE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int days;

    QEntitlementsCacheLifetime(int i) {
        this.days = i;
    }

    @NotNull
    public static EnumEntries<QEntitlementsCacheLifetime> getEntries() {
        return $ENTRIES;
    }

    public final int getDays() {
        return this.days;
    }
}
