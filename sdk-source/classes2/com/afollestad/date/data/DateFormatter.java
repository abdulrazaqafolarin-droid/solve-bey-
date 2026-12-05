package com.afollestad.date.data;

import androidx.annotation.CheckResult;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DateFormatter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/afollestad/date/data/DateFormatter;", "", "<init>", "()V", "Ljava/util/Calendar;", "calendar", "", "monthAndYear", "(Ljava/util/Calendar;)Ljava/lang/String;", "year", "date", "month", "Ljava/text/SimpleDateFormat;", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Ljava/text/SimpleDateFormat;", "monthAndYearFormatter", "b", "yearFormatter", "c", "dateFormatter", "d", "monthFormatter", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class DateFormatter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SimpleDateFormat monthAndYearFormatter = new SimpleDateFormat("MMMM yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SimpleDateFormat yearFormatter = new SimpleDateFormat("yyyy", Locale.getDefault());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SimpleDateFormat dateFormatter = new SimpleDateFormat("EEE, MMM dd", Locale.getDefault());

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SimpleDateFormat monthFormatter = new SimpleDateFormat("MMMM", Locale.getDefault());

    @CheckResult
    @NotNull
    public final String date(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        String str = this.dateFormatter.format(calendar.getTime());
        Intrinsics.checkExpressionValueIsNotNull(str, "dateFormatter.format(calendar.time)");
        return str;
    }

    @CheckResult
    @NotNull
    public final String month(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        String str = this.monthFormatter.format(calendar.getTime());
        Intrinsics.checkExpressionValueIsNotNull(str, "monthFormatter.format(calendar.time)");
        return str;
    }

    @CheckResult
    @NotNull
    public final String monthAndYear(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        String str = this.monthAndYearFormatter.format(calendar.getTime());
        Intrinsics.checkExpressionValueIsNotNull(str, "monthAndYearFormatter.format(calendar.time)");
        return str;
    }

    @CheckResult
    @NotNull
    public final String year(@NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        String str = this.yearFormatter.format(calendar.getTime());
        Intrinsics.checkExpressionValueIsNotNull(str, "yearFormatter.format(calendar.time)");
        return str;
    }
}
