package com.afollestad.date.controllers;

import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.CalendarsKt;
import com.afollestad.date.R;
import com.afollestad.date.data.snapshot.DateSnapshot;
import com.afollestad.date.data.snapshot.DateSnapshotKt;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MinMaxController.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ)\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0006J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\nJ)\u0010\u0011\u001a\u00020\b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001c\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Lcom/afollestad/date/controllers/MinMaxController;", "", "<init>", "()V", "Ljava/util/Calendar;", "getMinDate", "()Ljava/util/Calendar;", "date", "", "setMinDate", "(Ljava/util/Calendar;)V", "", "year", "month", "dayOfMonth", "(III)V", "getMaxDate", "setMaxDate", "from", "", "canGoBack", "(Ljava/util/Calendar;)Z", "canGoForward", "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "isOutOfMinRange", "(Lcom/afollestad/date/data/snapshot/DateSnapshot;)Z", "getOutOfMinRangeBackgroundRes", "(Lcom/afollestad/date/data/snapshot/DateSnapshot;)I", "isOutOfMaxRange", "getOutOfMaxRangeBackgroundRes", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "minDate", "b", "maxDate", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MinMaxController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public DateSnapshot minDate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DateSnapshot maxDate;

    public final void a() {
        DateSnapshot dateSnapshot = this.minDate;
        if (dateSnapshot == null || this.maxDate == null) {
            return;
        }
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        DateSnapshot dateSnapshot2 = this.maxDate;
        if (dateSnapshot2 == null) {
            Intrinsics.throwNpe();
        }
        if (!(dateSnapshot.compareTo(dateSnapshot2) < 0)) {
            throw new IllegalStateException("Min date must be less than max date.");
        }
    }

    @CheckResult
    public final boolean canGoBack(@NotNull Calendar from) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        if (this.minDate == null) {
            return true;
        }
        return !isOutOfMinRange(DateSnapshotKt.snapshot(CalendarsKt.decrementMonth(from)));
    }

    @CheckResult
    public final boolean canGoForward(@NotNull Calendar from) {
        Intrinsics.checkParameterIsNotNull(from, "from");
        if (this.maxDate == null) {
            return true;
        }
        return !isOutOfMaxRange(DateSnapshotKt.snapshot(CalendarsKt.incrementMonth(from)));
    }

    @CheckResult
    @Nullable
    public final Calendar getMaxDate() {
        DateSnapshot dateSnapshot = this.maxDate;
        if (dateSnapshot != null) {
            return dateSnapshot.asCalendar();
        }
        return null;
    }

    @CheckResult
    @Nullable
    public final Calendar getMinDate() {
        DateSnapshot dateSnapshot = this.minDate;
        if (dateSnapshot != null) {
            return dateSnapshot.asCalendar();
        }
        return null;
    }

    @CheckResult
    @DrawableRes
    public final int getOutOfMaxRangeBackgroundRes(@NotNull DateSnapshot date) {
        Intrinsics.checkParameterIsNotNull(date, "date");
        Calendar calendarAsCalendar = date.asCalendar();
        boolean z = CalendarsKt.getDayOfMonth(calendarAsCalendar) == CalendarsKt.getTotalDaysInMonth(calendarAsCalendar);
        if (date.getDay() == 1) {
            return R.drawable.ic_tube_start;
        }
        int day = date.getDay();
        DateSnapshot dateSnapshot = this.maxDate;
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        if (day == dateSnapshot.getDay() + 1) {
            int month = date.getMonth();
            DateSnapshot dateSnapshot2 = this.maxDate;
            if (dateSnapshot2 == null) {
                Intrinsics.throwNpe();
            }
            if (month == dateSnapshot2.getMonth()) {
                int year = date.getYear();
                DateSnapshot dateSnapshot3 = this.maxDate;
                if (dateSnapshot3 == null) {
                    Intrinsics.throwNpe();
                }
                if (year == dateSnapshot3.getYear()) {
                    return R.drawable.ic_tube_start;
                }
            }
        }
        return z ? R.drawable.ic_tube_end : R.drawable.ic_tube_middle;
    }

    @CheckResult
    @DrawableRes
    public final int getOutOfMinRangeBackgroundRes(@NotNull DateSnapshot date) {
        Intrinsics.checkParameterIsNotNull(date, "date");
        Calendar calendarAsCalendar = date.asCalendar();
        if (CalendarsKt.getDayOfMonth(calendarAsCalendar) == CalendarsKt.getTotalDaysInMonth(calendarAsCalendar)) {
            return R.drawable.ic_tube_end;
        }
        if (date.getDay() == 1) {
            return R.drawable.ic_tube_start;
        }
        int day = date.getDay();
        DateSnapshot dateSnapshot = this.minDate;
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        if (day == dateSnapshot.getDay() - 1) {
            int month = date.getMonth();
            DateSnapshot dateSnapshot2 = this.minDate;
            if (dateSnapshot2 == null) {
                Intrinsics.throwNpe();
            }
            if (month == dateSnapshot2.getMonth()) {
                int year = date.getYear();
                DateSnapshot dateSnapshot3 = this.minDate;
                if (dateSnapshot3 == null) {
                    Intrinsics.throwNpe();
                }
                if (year == dateSnapshot3.getYear()) {
                    return R.drawable.ic_tube_end;
                }
            }
        }
        return R.drawable.ic_tube_middle;
    }

    @CheckResult
    public final boolean isOutOfMaxRange(@Nullable DateSnapshot date) {
        DateSnapshot dateSnapshot;
        if (date == null || (dateSnapshot = this.maxDate) == null) {
            return false;
        }
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        return date.compareTo(dateSnapshot) > 0;
    }

    @CheckResult
    public final boolean isOutOfMinRange(@Nullable DateSnapshot date) {
        DateSnapshot dateSnapshot;
        if (date == null || (dateSnapshot = this.minDate) == null) {
            return false;
        }
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        return date.compareTo(dateSnapshot) < 0;
    }

    public final void setMaxDate(@NotNull Calendar date) {
        Intrinsics.checkParameterIsNotNull(date, "date");
        this.maxDate = DateSnapshotKt.snapshot(date);
        a();
    }

    public final void setMinDate(@NotNull Calendar date) {
        Intrinsics.checkParameterIsNotNull(date, "date");
        this.minDate = DateSnapshotKt.snapshot(date);
        a();
    }

    public final void setMaxDate(@IntRange(from = 1, to = Long.MAX_VALUE) int year, int month, @IntRange(from = 1, to = 31) int dayOfMonth) {
        this.maxDate = new DateSnapshot(month, dayOfMonth, year);
        a();
    }

    public final void setMinDate(@IntRange(from = 1, to = Long.MAX_VALUE) int year, int month, @IntRange(from = 1, to = 31) int dayOfMonth) {
        this.minDate = new DateSnapshot(month, dayOfMonth, year);
        a();
    }
}
