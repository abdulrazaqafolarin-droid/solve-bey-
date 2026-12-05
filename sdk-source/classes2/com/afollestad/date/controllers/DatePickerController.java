package com.afollestad.date.controllers;

import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.CalendarsKt;
import com.afollestad.date.data.MonthGraph;
import com.afollestad.date.data.MonthItem;
import com.afollestad.date.data.snapshot.DateSnapshot;
import com.afollestad.date.data.snapshot.DateSnapshotKt;
import com.afollestad.date.data.snapshot.MonthSnapshot;
import com.afollestad.date.data.snapshot.MonthSnapshotKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DatePickerController.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\b0\n\u0012!\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n\u0012!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0014\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ%\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00072\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\b¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\b¢\u0006\u0004\b&\u0010$J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u0010-J7\u0010,\u001a\u00020\b2\n\b\u0003\u0010.\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020'2\n\b\u0003\u0010/\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010+\u001a\u00020\u000e¢\u0006\u0004\b,\u00100J\u0011\u00101\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b1\u0010\"J\u0015\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020'¢\u0006\u0004\b3\u0010*J\u0015\u00104\u001a\u00020\b2\u0006\u0010.\u001a\u00020'¢\u0006\u0004\b4\u0010*JI\u00109\u001a\u00020\b2:\u00108\u001a6\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\b0\u0006j\u0002`7¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\b¢\u0006\u0004\b;\u0010$R(\u0010B\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010<\u0012\u0004\bA\u0010$\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@RN\u0010E\u001a<\u00128\u00126\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(5\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\b0\u0006j\u0002`70C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010DR*\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010G\u0012\u0004\bL\u0010$\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010U\u001a\u0004\u0018\u00010N8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010O\u0012\u0004\bT\u0010$\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR4\u0010/\u001a\u0004\u0018\u00010V2\b\u0010W\u001a\u0004\u0018\u00010V8\u0006@FX\u0087\u000e¢\u0006\u0018\n\u0004\bX\u0010Y\u0012\u0004\b^\u0010$\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR&\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR/\u0010\u0012\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010iR/\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010iR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010m¨\u0006o"}, d2 = {"Lcom/afollestad/date/controllers/DatePickerController;", "", "Lcom/afollestad/date/controllers/VibratorController;", "vibrator", "Lcom/afollestad/date/controllers/MinMaxController;", "minMaxController", "Lkotlin/Function2;", "Ljava/util/Calendar;", "", "renderHeaders", "Lkotlin/Function1;", "", "Lcom/afollestad/date/data/MonthItem;", "renderMonthItems", "", "Lkotlin/ParameterName;", "name", "visible", "goBackVisibility", "goForwardVisibility", "Lkotlin/Function0;", "switchToDaysOfMonthMode", "getNow", "<init>", "(Lcom/afollestad/date/controllers/VibratorController;Lcom/afollestad/date/controllers/MinMaxController;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "calendar", "d", "(Ljava/util/Calendar;)V", "c", "old", "block", "b", "(Ljava/util/Calendar;Lkotlin/jvm/functions/Function0;)V", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/Calendar;", "maybeInit", "()V", "previousMonth", "nextMonth", "", "month", "setMonth", "(I)V", "notifyListeners", "setFullDate", "(Ljava/util/Calendar;Z)V", "year", "selectedDate", "(Ljava/lang/Integer;ILjava/lang/Integer;Z)V", "getFullDate", "day", "setDayOfMonth", "setYear", "previous", "date", "Lcom/afollestad/date/OnDateChanged;", "listener", "addDateChangedListener", "(Lkotlin/jvm/functions/Function2;)V", "clearDateChangedListeners", "Z", "getDidInit", "()Z", "setDidInit", "(Z)V", "didInit$annotations", "didInit", "", "Ljava/util/List;", "dateChangedListeners", "Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "getViewingMonth", "()Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "setViewingMonth", "(Lcom/afollestad/date/data/snapshot/MonthSnapshot;)V", "viewingMonth$annotations", "viewingMonth", "Lcom/afollestad/date/data/MonthGraph;", "Lcom/afollestad/date/data/MonthGraph;", "getMonthGraph", "()Lcom/afollestad/date/data/MonthGraph;", "setMonthGraph", "(Lcom/afollestad/date/data/MonthGraph;)V", "monthGraph$annotations", "monthGraph", "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "value", "e", "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "getSelectedDate", "()Lcom/afollestad/date/data/snapshot/DateSnapshot;", "setSelectedDate", "(Lcom/afollestad/date/data/snapshot/DateSnapshot;)V", "selectedDate$annotations", "f", "Ljava/util/Calendar;", "selectedDateCalendar", "g", "Lcom/afollestad/date/controllers/VibratorController;", CmcdData.Factory.STREAMING_FORMAT_HLS, "Lcom/afollestad/date/controllers/MinMaxController;", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/jvm/functions/Function2;", "j", "Lkotlin/jvm/functions/Function1;", "k", CmcdData.Factory.STREAM_TYPE_LIVE, "m", "Lkotlin/jvm/functions/Function0;", "n", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class DatePickerController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean didInit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List<Function2<Calendar, Calendar, Unit>> dateChangedListeners;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public MonthSnapshot viewingMonth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public MonthGraph monthGraph;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public DateSnapshot selectedDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Calendar selectedDateCalendar;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final VibratorController vibrator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final MinMaxController minMaxController;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Function2<Calendar, Calendar, Unit> renderHeaders;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final Function1<List<? extends MonthItem>, Unit> renderMonthItems;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final Function1<Boolean, Unit> goBackVisibility;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function1<Boolean, Unit> goForwardVisibility;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Function0<Unit> switchToDaysOfMonthMode;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Function0<Calendar> getNow;

    /* JADX WARN: Multi-variable type inference failed */
    public DatePickerController(@NotNull VibratorController vibratorController, @NotNull MinMaxController minMaxController, @NotNull Function2<? super Calendar, ? super Calendar, Unit> function2, @NotNull Function1<? super List<? extends MonthItem>, Unit> function1, @NotNull Function1<? super Boolean, Unit> function3, @NotNull Function1<? super Boolean, Unit> function4, @NotNull Function0<Unit> function0, @NotNull Function0<? extends Calendar> function5) {
        Intrinsics.checkParameterIsNotNull(vibratorController, "vibrator");
        Intrinsics.checkParameterIsNotNull(minMaxController, "minMaxController");
        Intrinsics.checkParameterIsNotNull(function2, "renderHeaders");
        Intrinsics.checkParameterIsNotNull(function1, "renderMonthItems");
        Intrinsics.checkParameterIsNotNull(function3, "goBackVisibility");
        Intrinsics.checkParameterIsNotNull(function4, "goForwardVisibility");
        Intrinsics.checkParameterIsNotNull(function0, "switchToDaysOfMonthMode");
        Intrinsics.checkParameterIsNotNull(function5, "getNow");
        this.vibrator = vibratorController;
        this.minMaxController = minMaxController;
        this.renderHeaders = function2;
        this.renderMonthItems = function1;
        this.goBackVisibility = function3;
        this.goForwardVisibility = function4;
        this.switchToDaysOfMonthMode = function0;
        this.getNow = function5;
        this.dateChangedListeners = new ArrayList();
    }

    public static /* synthetic */ void setFullDate$default(DatePickerController datePickerController, Calendar calendar, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        datePickerController.setFullDate(calendar, z);
    }

    public final Calendar a() {
        Calendar calendar = this.selectedDateCalendar;
        return calendar != null ? calendar : (Calendar) this.getNow.invoke();
    }

    public final void addDateChangedListener(@NotNull Function2<? super Calendar, ? super Calendar, Unit> listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.dateChangedListeners.add(listener);
    }

    public final void b(Calendar old, Function0<? extends Calendar> block) {
        if (this.dateChangedListeners.isEmpty()) {
            return;
        }
        Calendar calendar = (Calendar) block.invoke();
        DateSnapshot dateSnapshotSnapshot = DateSnapshotKt.snapshot(calendar);
        if (this.minMaxController.isOutOfMinRange(dateSnapshotSnapshot) || this.minMaxController.isOutOfMaxRange(dateSnapshotSnapshot)) {
            return;
        }
        Iterator<T> it = this.dateChangedListeners.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(old, calendar);
        }
    }

    public final void c(Calendar calendar) {
        Function2<Calendar, Calendar, Unit> function2 = this.renderHeaders;
        Calendar calendar2 = this.selectedDateCalendar;
        if (calendar2 == null) {
            Intrinsics.throwNpe();
        }
        function2.invoke(calendar, calendar2);
        Function1<List<? extends MonthItem>, Unit> function1 = this.renderMonthItems;
        MonthGraph monthGraph = this.monthGraph;
        if (monthGraph == null) {
            Intrinsics.throwNpe();
        }
        DateSnapshot dateSnapshot = this.selectedDate;
        if (dateSnapshot == null) {
            Intrinsics.throwNpe();
        }
        function1.invoke(monthGraph.getMonthItems(dateSnapshot));
        this.goBackVisibility.invoke(Boolean.valueOf(this.minMaxController.canGoBack(calendar)));
        this.goForwardVisibility.invoke(Boolean.valueOf(this.minMaxController.canGoForward(calendar)));
    }

    public final void clearDateChangedListeners() {
        this.dateChangedListeners.clear();
    }

    public final void d(Calendar calendar) {
        this.viewingMonth = MonthSnapshotKt.snapshotMonth(calendar);
        this.monthGraph = new MonthGraph(calendar);
    }

    public final boolean getDidInit() {
        return this.didInit;
    }

    @CheckResult
    @Nullable
    public final Calendar getFullDate() {
        if (this.minMaxController.isOutOfMinRange(this.selectedDate) || this.minMaxController.isOutOfMaxRange(this.selectedDate)) {
            return null;
        }
        return this.selectedDateCalendar;
    }

    @Nullable
    public final MonthGraph getMonthGraph() {
        return this.monthGraph;
    }

    @Nullable
    public final DateSnapshot getSelectedDate() {
        return this.selectedDate;
    }

    @Nullable
    public final MonthSnapshot getViewingMonth() {
        return this.viewingMonth;
    }

    public final void maybeInit() {
        if (this.didInit) {
            return;
        }
        Calendar minDate = (Calendar) this.getNow.invoke();
        DateSnapshot dateSnapshotSnapshot = DateSnapshotKt.snapshot(minDate);
        if (this.minMaxController.isOutOfMaxRange(dateSnapshotSnapshot)) {
            minDate = this.minMaxController.getMaxDate();
            if (minDate == null) {
                Intrinsics.throwNpe();
            }
        } else if (this.minMaxController.isOutOfMinRange(dateSnapshotSnapshot) && (minDate = this.minMaxController.getMinDate()) == null) {
            Intrinsics.throwNpe();
        }
        setFullDate(minDate, false);
    }

    public final void nextMonth() {
        this.switchToDaysOfMonthMode.invoke();
        MonthSnapshot monthSnapshot = this.viewingMonth;
        if (monthSnapshot == null) {
            Intrinsics.throwNpe();
        }
        Calendar calendarIncrementMonth = CalendarsKt.incrementMonth(MonthSnapshotKt.asCalendar(monthSnapshot, 1));
        d(calendarIncrementMonth);
        c(calendarIncrementMonth);
        this.vibrator.vibrateForSelection();
    }

    public final void previousMonth() {
        this.switchToDaysOfMonthMode.invoke();
        MonthSnapshot monthSnapshot = this.viewingMonth;
        if (monthSnapshot == null) {
            Intrinsics.throwNpe();
        }
        Calendar calendarDecrementMonth = CalendarsKt.decrementMonth(MonthSnapshotKt.asCalendar(monthSnapshot, 1));
        d(calendarDecrementMonth);
        c(calendarDecrementMonth);
        this.vibrator.vibrateForSelection();
    }

    public final void setDayOfMonth(int day) {
        if (!this.didInit) {
            Calendar calendar = (Calendar) this.getNow.invoke();
            CalendarsKt.setDayOfMonth(calendar, day);
            setFullDate$default(this, calendar, false, 2, null);
            return;
        }
        Calendar calendarA = a();
        MonthSnapshot monthSnapshot = this.viewingMonth;
        if (monthSnapshot == null) {
            Intrinsics.throwNpe();
        }
        final Calendar calendarAsCalendar = MonthSnapshotKt.asCalendar(monthSnapshot, day);
        setSelectedDate(DateSnapshotKt.snapshot(calendarAsCalendar));
        this.vibrator.vibrateForSelection();
        b(calendarA, new Function0<Calendar>() { // from class: com.afollestad.date.controllers.DatePickerController.setDayOfMonth.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Calendar invoke() {
                return calendarAsCalendar;
            }
        });
        c(calendarAsCalendar);
    }

    public final void setDidInit(boolean z) {
        this.didInit = z;
    }

    public final void setFullDate(@NotNull final Calendar calendar, boolean notifyListeners) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        Calendar calendarA = a();
        this.didInit = true;
        setSelectedDate(DateSnapshotKt.snapshot(calendar));
        if (notifyListeners) {
            b(calendarA, new Function0<Calendar>() { // from class: com.afollestad.date.controllers.DatePickerController.setFullDate.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
                @NotNull
                /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
                public final Calendar invoke() throws TypeCastException {
                    Object objClone = calendar.clone();
                    if (objClone != null) {
                        return (Calendar) objClone;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.util.Calendar");
                }
            });
        }
        d(calendar);
        c(calendar);
    }

    public final void setMonth(int month) {
        this.switchToDaysOfMonthMode.invoke();
        MonthSnapshot monthSnapshot = this.viewingMonth;
        if (monthSnapshot == null) {
            Intrinsics.throwNpe();
        }
        Calendar calendarAsCalendar = MonthSnapshotKt.asCalendar(monthSnapshot, 1);
        CalendarsKt.setMonth(calendarAsCalendar, month);
        d(calendarAsCalendar);
        c(calendarAsCalendar);
        this.vibrator.vibrateForSelection();
    }

    public final void setMonthGraph(@Nullable MonthGraph monthGraph) {
        this.monthGraph = monthGraph;
    }

    public final void setSelectedDate(@Nullable DateSnapshot dateSnapshot) {
        this.selectedDate = dateSnapshot;
        this.selectedDateCalendar = dateSnapshot != null ? dateSnapshot.asCalendar() : null;
    }

    public final void setViewingMonth(@Nullable MonthSnapshot monthSnapshot) {
        this.viewingMonth = monthSnapshot;
    }

    public final void setYear(int year) {
        int month;
        MonthSnapshot monthSnapshot = this.viewingMonth;
        if (monthSnapshot != null) {
            month = monthSnapshot.getMonth();
        } else {
            DateSnapshot dateSnapshot = this.selectedDate;
            if (dateSnapshot == null) {
                Intrinsics.throwNpe();
            }
            month = dateSnapshot.getMonth();
        }
        int i2 = month;
        Integer numValueOf = Integer.valueOf(year);
        DateSnapshot dateSnapshot2 = this.selectedDate;
        setFullDate$default(this, numValueOf, i2, dateSnapshot2 != null ? Integer.valueOf(dateSnapshot2.getDay()) : null, false, 8, null);
        this.switchToDaysOfMonthMode.invoke();
    }

    public static /* synthetic */ void setFullDate$default(DatePickerController datePickerController, Integer num, int i2, Integer num2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 4) != 0) {
            num2 = null;
        }
        if ((i3 & 8) != 0) {
            z = true;
        }
        datePickerController.setFullDate(num, i2, num2, z);
    }

    public /* synthetic */ DatePickerController(VibratorController vibratorController, MinMaxController minMaxController, Function2 function2, Function1 function1, Function1 function3, Function1 function4, Function0 function0, Function0 function5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(vibratorController, minMaxController, function2, function1, function3, function4, function0, (i2 & 128) != 0 ? new Function0<Calendar>() { // from class: com.afollestad.date.controllers.DatePickerController.1
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final Calendar invoke() {
                Calendar calendar = Calendar.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(calendar, "Calendar.getInstance()");
                return calendar;
            }
        } : function5);
    }

    public final void setFullDate(@IntRange(from = 1, to = Long.MAX_VALUE) @Nullable Integer year, int month, @IntRange(from = 1, to = 31) @Nullable Integer selectedDate, boolean notifyListeners) {
        Calendar calendar = (Calendar) this.getNow.invoke();
        if (year != null) {
            CalendarsKt.setYear(calendar, year.intValue());
        }
        CalendarsKt.setMonth(calendar, month);
        if (selectedDate != null) {
            CalendarsKt.setDayOfMonth(calendar, selectedDate.intValue());
        }
        setFullDate(calendar, notifyListeners);
    }

    @VisibleForTesting
    public static /* synthetic */ void didInit$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void monthGraph$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void selectedDate$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void viewingMonth$annotations() {
    }
}
