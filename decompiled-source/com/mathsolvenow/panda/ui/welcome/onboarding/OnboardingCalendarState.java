package com.mathsolvenow.panda.ui.welcome.onboarding;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OnboardingCalendarState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 32\u00020\u0001:\u00013B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u0019R\u0011\u0010/\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b.\u0010\u0016R\u0011\u00102\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "", "Ljava/time/LocalDate;", "today", "selectedDate", "Ljava/time/YearMonth;", "displayedMonth", "<init>", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/YearMonth;)V", "Ljava/time/DayOfWeek;", "firstWeekday", "", "days", "(Ljava/time/DayOfWeek;)Ljava/util/List;", OnboardingCalendarSheet.DATE_KEY, "select", "(Ljava/time/LocalDate;)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "", "offset", "moveMonth", "(J)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "component1", "()Ljava/time/LocalDate;", "component2", "component3", "()Ljava/time/YearMonth;", "copy", "(Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/time/YearMonth;)Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/time/LocalDate;", "getToday", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getSelectedDate", "c", "Ljava/time/YearMonth;", "getDisplayedMonth", "getMinimumDate", "minimumDate", "getCanMoveBack", "()Z", "canMoveBack", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnboardingCalendarState {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate today;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final LocalDate selectedDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final YearMonth displayedMonth;

    /* JADX INFO: compiled from: OnboardingCalendarState.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007¨\u0006\t"}, d2 = {"Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState$Companion;", "", "<init>", "()V", "create", "Lcom/mathsolvenow/panda/ui/welcome/onboarding/OnboardingCalendarState;", "initialDate", "Ljava/time/LocalDate;", "today", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ OnboardingCalendarState create$default(Companion companion, LocalDate localDate, LocalDate localDate2, int i, Object obj) {
            if ((i & 2) != 0) {
                localDate2 = LocalDate.now();
            }
            return companion.create(localDate, localDate2);
        }

        @NotNull
        public final OnboardingCalendarState create(@Nullable LocalDate initialDate, @NotNull LocalDate today) {
            Intrinsics.checkNotNullParameter(today, "today");
            if (initialDate == null) {
                initialDate = today.plusDays(1L);
            }
            Intrinsics.checkNotNull(initialDate);
            LocalDate localDatePlusDays = today.plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            LocalDate localDate = (LocalDate) ComparisonsKt.maxOf(initialDate, localDatePlusDays);
            Intrinsics.checkNotNull(localDate);
            YearMonth yearMonthFrom = YearMonth.from(localDate);
            Intrinsics.checkNotNullExpressionValue(yearMonthFrom, "from(...)");
            return new OnboardingCalendarState(today, localDate, yearMonthFrom);
        }

        public Companion() {
        }
    }

    public OnboardingCalendarState(@NotNull LocalDate localDate, @NotNull LocalDate localDate2, @NotNull YearMonth yearMonth) {
        Intrinsics.checkNotNullParameter(localDate, "today");
        Intrinsics.checkNotNullParameter(localDate2, "selectedDate");
        Intrinsics.checkNotNullParameter(yearMonth, "displayedMonth");
        this.today = localDate;
        this.selectedDate = localDate2;
        this.displayedMonth = yearMonth;
    }

    public static /* synthetic */ OnboardingCalendarState copy$default(OnboardingCalendarState onboardingCalendarState, LocalDate localDate, LocalDate localDate2, YearMonth yearMonth, int i, Object obj) {
        if ((i & 1) != 0) {
            localDate = onboardingCalendarState.today;
        }
        if ((i & 2) != 0) {
            localDate2 = onboardingCalendarState.selectedDate;
        }
        if ((i & 4) != 0) {
            yearMonth = onboardingCalendarState.displayedMonth;
        }
        return onboardingCalendarState.copy(localDate, localDate2, yearMonth);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDate getToday() {
        return this.today;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final YearMonth getDisplayedMonth() {
        return this.displayedMonth;
    }

    @NotNull
    public final OnboardingCalendarState copy(@NotNull LocalDate today, @NotNull LocalDate selectedDate, @NotNull YearMonth displayedMonth) {
        Intrinsics.checkNotNullParameter(today, "today");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(displayedMonth, "displayedMonth");
        return new OnboardingCalendarState(today, selectedDate, displayedMonth);
    }

    @NotNull
    public final List<LocalDate> days(@NotNull DayOfWeek firstWeekday) {
        Intrinsics.checkNotNullParameter(firstWeekday, "firstWeekday");
        int value = ((this.displayedMonth.atDay(1).getDayOfWeek().getValue() - firstWeekday.getValue()) + 7) % 7;
        ArrayList arrayList = new ArrayList(42);
        for (int i = 0; i < 42; i++) {
            int i2 = (i - value) + 1;
            arrayList.add((1 > i2 || i2 > this.displayedMonth.lengthOfMonth()) ? null : this.displayedMonth.atDay(i2));
        }
        return arrayList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingCalendarState)) {
            return false;
        }
        OnboardingCalendarState onboardingCalendarState = (OnboardingCalendarState) other;
        return Intrinsics.areEqual(this.today, onboardingCalendarState.today) && Intrinsics.areEqual(this.selectedDate, onboardingCalendarState.selectedDate) && Intrinsics.areEqual(this.displayedMonth, onboardingCalendarState.displayedMonth);
    }

    public final boolean getCanMoveBack() {
        return this.displayedMonth.compareTo(YearMonth.from(getMinimumDate())) > 0;
    }

    @NotNull
    public final YearMonth getDisplayedMonth() {
        return this.displayedMonth;
    }

    @NotNull
    public final LocalDate getMinimumDate() {
        LocalDate localDatePlusDays = this.today.plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        return localDatePlusDays;
    }

    @NotNull
    public final LocalDate getSelectedDate() {
        return this.selectedDate;
    }

    @NotNull
    public final LocalDate getToday() {
        return this.today;
    }

    public int hashCode() {
        return (((this.today.hashCode() * 31) + this.selectedDate.hashCode()) * 31) + this.displayedMonth.hashCode();
    }

    @NotNull
    public final OnboardingCalendarState moveMonth(long offset) {
        YearMonth yearMonthPlusMonths = this.displayedMonth.plusMonths(offset);
        if (yearMonthPlusMonths.compareTo(YearMonth.from(getMinimumDate())) < 0) {
            return this;
        }
        Intrinsics.checkNotNull(yearMonthPlusMonths);
        return copy$default(this, null, null, yearMonthPlusMonths, 3, null);
    }

    @NotNull
    public final OnboardingCalendarState select(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, OnboardingCalendarSheet.DATE_KEY);
        return date.compareTo((ChronoLocalDate) getMinimumDate()) < 0 ? this : copy$default(this, null, date, null, 5, null);
    }

    @NotNull
    public String toString() {
        return "OnboardingCalendarState(today=" + this.today + ", selectedDate=" + this.selectedDate + ", displayedMonth=" + this.displayedMonth + ")";
    }
}
