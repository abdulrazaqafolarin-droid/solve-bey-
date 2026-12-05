package com.afollestad.date.data.snapshot;

import androidx.annotation.CheckResult;
import com.afollestad.date.CalendarsKt;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MonthSnapshot.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0001\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0001H\u0001¨\u0006\u0006"}, d2 = {"asCalendar", "Ljava/util/Calendar;", "Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "day", "", "snapshotMonth", "com.afollestad.date-picker"}, k = 2, mv = {1, 1, 15})
public final class MonthSnapshotKt {
    @CheckResult
    @NotNull
    public static final Calendar asCalendar(@NotNull MonthSnapshot monthSnapshot, int i2) {
        Intrinsics.checkParameterIsNotNull(monthSnapshot, "$this$asCalendar");
        Calendar calendar = Calendar.getInstance(Locale.getDefault());
        Intrinsics.checkExpressionValueIsNotNull(calendar, "this");
        CalendarsKt.setYear(calendar, monthSnapshot.getYear());
        CalendarsKt.setMonth(calendar, monthSnapshot.getMonth());
        CalendarsKt.setDayOfMonth(calendar, i2);
        Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance(Loc….dayOfMonth = day\n      }");
        return calendar;
    }

    @CheckResult
    @NotNull
    public static final MonthSnapshot snapshotMonth(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "$this$snapshotMonth");
        return new MonthSnapshot(CalendarsKt.getMonth(calendar), CalendarsKt.getYear(calendar));
    }
}
