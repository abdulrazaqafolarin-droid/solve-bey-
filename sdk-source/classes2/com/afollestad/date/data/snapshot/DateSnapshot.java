package com.afollestad.date.data.snapshot;

import androidx.annotation.CheckResult;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.CalendarsKt;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DateSnapshot.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u000f¨\u0006\""}, d2 = {"Lcom/afollestad/date/data/snapshot/DateSnapshot;", "", "", "month", "day", "year", "<init>", "(III)V", "Ljava/util/Calendar;", "asCalendar", "()Ljava/util/Calendar;", "other", "compareTo", "(Lcom/afollestad/date/data/snapshot/DateSnapshot;)I", "component1", "()I", "component2", "component3", "copy", "(III)Lcom/afollestad/date/data/snapshot/DateSnapshot;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "I", "getMonth", "b", "getDay", "c", "getYear", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final /* data */ class DateSnapshot {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int month;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int day;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int year;

    public DateSnapshot(int i2, int i3, int i4) {
        this.month = i2;
        this.day = i3;
        this.year = i4;
    }

    public static /* synthetic */ DateSnapshot copy$default(DateSnapshot dateSnapshot, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = dateSnapshot.month;
        }
        if ((i5 & 2) != 0) {
            i3 = dateSnapshot.day;
        }
        if ((i5 & 4) != 0) {
            i4 = dateSnapshot.year;
        }
        return dateSnapshot.copy(i2, i3, i4);
    }

    @CheckResult
    @NotNull
    public final Calendar asCalendar() {
        int i2 = this.month;
        int i3 = this.day;
        int i4 = this.year;
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        Intrinsics.checkExpressionValueIsNotNull(calendar, "this");
        CalendarsKt.setYear(calendar, i4);
        CalendarsKt.setMonth(calendar, i2);
        CalendarsKt.setDayOfMonth(calendar, i3);
        Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance(Loc…fMonth = newDay\n        }");
        return calendar;
    }

    public final int compareTo(@NotNull DateSnapshot other) {
        Intrinsics.checkParameterIsNotNull(other, "other");
        int i2 = this.month;
        int i3 = other.month;
        if (i2 == i3 && this.year == other.year && this.day == other.day) {
            return 0;
        }
        int i4 = this.year;
        int i5 = other.year;
        if (i4 < i5) {
            return -1;
        }
        if (i4 != i5 || i2 >= i3) {
            return (i4 == i5 && i2 == i3 && this.day < other.day) ? -1 : 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    @NotNull
    public final DateSnapshot copy(int month, int day, int year) {
        return new DateSnapshot(month, day, year);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateSnapshot)) {
            return false;
        }
        DateSnapshot dateSnapshot = (DateSnapshot) other;
        return this.month == dateSnapshot.month && this.day == dateSnapshot.day && this.year == dateSnapshot.year;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return (((this.month * 31) + this.day) * 31) + this.year;
    }

    @NotNull
    public String toString() {
        return "DateSnapshot(month=" + this.month + ", day=" + this.day + ", year=" + this.year + ")";
    }
}
