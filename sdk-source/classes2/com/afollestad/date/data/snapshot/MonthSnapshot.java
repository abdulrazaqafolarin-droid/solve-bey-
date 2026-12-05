package com.afollestad.date.data.snapshot;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MonthSnapshot.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "", "", "month", "year", "<init>", "(II)V", "other", "compareTo", "(Lcom/afollestad/date/data/snapshot/MonthSnapshot;)I", "component1", "()I", "component2", "copy", "(II)Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "getMonth", "b", "getYear", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final /* data */ class MonthSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int month;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int year;

    public MonthSnapshot(int i2, int i3) {
        this.month = i2;
        this.year = i3;
    }

    public static /* synthetic */ MonthSnapshot copy$default(MonthSnapshot monthSnapshot, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = monthSnapshot.month;
        }
        if ((i4 & 2) != 0) {
            i3 = monthSnapshot.year;
        }
        return monthSnapshot.copy(i2, i3);
    }

    public final int compareTo(@NotNull MonthSnapshot other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        int i2 = this.month;
        int i3 = other.month;
        if (i2 == i3 && this.year == other.year) {
            return 0;
        }
        int i4 = this.year;
        int i5 = other.year;
        if (i4 < i5) {
            return -1;
        }
        return (i4 != i5 || i2 >= i3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    @NotNull
    public final MonthSnapshot copy(int month, int year) {
        return new MonthSnapshot(month, year);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MonthSnapshot)) {
            return false;
        }
        MonthSnapshot monthSnapshot = (MonthSnapshot) other;
        return this.month == monthSnapshot.month && this.year == monthSnapshot.year;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return (this.month * 31) + this.year;
    }

    @NotNull
    public String toString() {
        return "MonthSnapshot(month=" + this.month + ", year=" + this.year + ")";
    }
}
