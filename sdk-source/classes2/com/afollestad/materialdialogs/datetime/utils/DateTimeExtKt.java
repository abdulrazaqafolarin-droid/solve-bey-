package com.afollestad.materialdialogs.datetime.utils;

import android.widget.TimePicker;
import com.afollestad.date.DatePicker;
import java.util.Calendar;
import java.util.GregorianCalendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DateTimeExt.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0003H\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0005H\u0000\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0005H\u0000¨\u0006\t"}, d2 = {"isFutureTime", "", "datePicker", "Lcom/afollestad/date/DatePicker;", "timePicker", "Landroid/widget/TimePicker;", "toCalendar", "Ljava/util/Calendar;", "isFutureDate", "datetime"}, k = 2, mv = {1, 1, 16})
public final class DateTimeExtKt {
    public static final boolean isFutureDate(@NotNull DatePicker datePicker) {
        Intrinsics.checkParameterIsNotNull(datePicker, "$this$isFutureDate");
        Calendar calendar = Calendar.getInstance();
        Calendar date = datePicker.getDate();
        if (date == null) {
            Intrinsics.throwNpe();
        }
        long timeInMillis = date.getTimeInMillis();
        Intrinsics.checkExpressionValueIsNotNull(calendar, "now");
        return timeInMillis >= calendar.getTimeInMillis();
    }

    public static final boolean isFutureTime(@NotNull DatePicker datePicker, @NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(datePicker, "datePicker");
        Intrinsics.checkParameterIsNotNull(timePicker, "timePicker");
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = toCalendar(datePicker, timePicker).getTimeInMillis();
        Intrinsics.checkExpressionValueIsNotNull(calendar, "now");
        return timeInMillis >= calendar.getTimeInMillis();
    }

    @NotNull
    public static final Calendar toCalendar(@NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$toCalendar");
        Calendar calendar = Calendar.getInstance();
        return new GregorianCalendar(calendar.get(1), calendar.get(2), calendar.get(5), ViewExtKt.hour(timePicker), ViewExtKt.minute(timePicker));
    }

    public static final boolean isFutureTime(@NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(timePicker, "$this$isFutureTime");
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = toCalendar(timePicker).getTimeInMillis();
        Intrinsics.checkExpressionValueIsNotNull(calendar, "now");
        return timeInMillis >= calendar.getTimeInMillis();
    }

    @NotNull
    public static final Calendar toCalendar(@NotNull DatePicker datePicker, @NotNull TimePicker timePicker) {
        Intrinsics.checkParameterIsNotNull(datePicker, "datePicker");
        Intrinsics.checkParameterIsNotNull(timePicker, "timePicker");
        Calendar date = datePicker.getDate();
        if (date == null) {
            Intrinsics.throwNpe();
        }
        date.set(11, ViewExtKt.hour(timePicker));
        date.set(12, ViewExtKt.minute(timePicker));
        return date;
    }
}
