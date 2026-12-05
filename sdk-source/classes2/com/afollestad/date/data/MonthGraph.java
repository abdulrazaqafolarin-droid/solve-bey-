package com.afollestad.date.data;

import androidx.annotation.CheckResult;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.CalendarsKt;
import com.afollestad.date.data.snapshot.DateSnapshot;
import com.afollestad.date.data.snapshot.MonthSnapshot;
import com.afollestad.date.data.snapshot.MonthSnapshotKt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MonthGraph.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR1\u0010\u0016\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8F@FX\u0087\u008e\u0002¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u001f\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/afollestad/date/data/MonthGraph;", "", "Ljava/util/Calendar;", "calendar", "<init>", "(Ljava/util/Calendar;)V", "Lcom/afollestad/date/data/snapshot/DateSnapshot;", "selectedDate", "", "Lcom/afollestad/date/data/MonthItem;", "getMonthItems", "(Lcom/afollestad/date/data/snapshot/DateSnapshot;)Ljava/util/List;", "", "<set-?>", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/properties/ReadWriteProperty;", "getDaysInMonth", "()I", "setDaysInMonth", "(I)V", "daysInMonth$annotations", "()V", "daysInMonth", "Lcom/afollestad/date/data/DayOfWeek;", "b", "Lcom/afollestad/date/data/DayOfWeek;", "getFirstWeekDayInMonth", "()Lcom/afollestad/date/data/DayOfWeek;", "setFirstWeekDayInMonth", "(Lcom/afollestad/date/data/DayOfWeek;)V", "firstWeekDayInMonth$annotations", "firstWeekDayInMonth", "c", "Ljava/util/List;", "getOrderedWeekDays", "()Ljava/util/List;", "setOrderedWeekDays", "(Ljava/util/List;)V", "orderedWeekDays", "d", "Ljava/util/Calendar;", "getCalendar", "()Ljava/util/Calendar;", "Companion", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
public final class MonthGraph {
    public static final int EXPECTED_SIZE = 49;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty daysInMonth;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public DayOfWeek firstWeekDayInMonth;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<? extends DayOfWeek> orderedWeekDays;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Calendar calendar;
    public static final /* synthetic */ KProperty[] e = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(Reflection.getOrCreateKotlinClass(MonthGraph.class), "daysInMonth", "getDaysInMonth()I"))};

    public MonthGraph(@VisibleForTesting @NotNull Calendar calendar) {
        Intrinsics.checkParameterIsNotNull(calendar, "calendar");
        this.calendar = calendar;
        this.daysInMonth = Delegates.INSTANCE.notNull();
        CalendarsKt.setDayOfMonth(calendar, 1);
        setDaysInMonth(CalendarsKt.getTotalDaysInMonth(calendar));
        this.firstWeekDayInMonth = CalendarsKt.getDayOfWeek(calendar);
        this.orderedWeekDays = DayOfWeekKt.andTheRest(DayOfWeekKt.asDayOfWeek(calendar.getFirstDayOfWeek()));
    }

    @NotNull
    public final Calendar getCalendar() {
        return this.calendar;
    }

    public final int getDaysInMonth() {
        return ((Number) this.daysInMonth.getValue(this, e[0])).intValue();
    }

    @NotNull
    public final DayOfWeek getFirstWeekDayInMonth() {
        return this.firstWeekDayInMonth;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.TypeCastException */
    @CheckResult
    @NotNull
    public final List<MonthItem> getMonthItems(@NotNull DateSnapshot selectedDate) throws NoWhenBranchMatchedException, TypeCastException {
        Intrinsics.checkParameterIsNotNull(selectedDate, "selectedDate");
        ArrayList arrayList = new ArrayList();
        MonthSnapshot monthSnapshotSnapshotMonth = MonthSnapshotKt.snapshotMonth(this.calendar);
        List<? extends DayOfWeek> list = this.orderedWeekDays;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(new MonthItem.WeekHeader((DayOfWeek) it.next()));
        }
        arrayList.addAll(arrayList2);
        List<? extends DayOfWeek> list2 = this.orderedWeekDays;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : list2) {
            if (((DayOfWeek) obj) == this.firstWeekDayInMonth) {
                break;
            }
            arrayList3.add(obj);
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(new MonthItem.DayOfMonth((DayOfWeek) it2.next(), monthSnapshotSnapshotMonth, 0, false, 12, null));
        }
        arrayList.addAll(arrayList4);
        int daysInMonth = getDaysInMonth();
        if (1 <= daysInMonth) {
            int i2 = 1;
            while (true) {
                CalendarsKt.setDayOfMonth(this.calendar, i2);
                arrayList.add(new MonthItem.DayOfMonth(CalendarsKt.getDayOfWeek(this.calendar), monthSnapshotSnapshotMonth, i2, Intrinsics.areEqual(selectedDate, new DateSnapshot(CalendarsKt.getMonth(this.calendar), i2, CalendarsKt.getYear(this.calendar)))));
                if (i2 == daysInMonth) {
                    break;
                }
                i2++;
            }
        }
        if (arrayList.size() < 49) {
            DayOfWeek dayOfWeekNextDayOfWeek = DayOfWeekKt.nextDayOfWeek((DayOfWeek) CollectionsKt.last(this.orderedWeekDays));
            Object objLast = CollectionsKt.last(arrayList);
            if (objLast == null) {
                throw new TypeCastException("null cannot be cast to non-null type com.afollestad.date.data.MonthItem.DayOfMonth");
            }
            List<DayOfWeek> listAndTheRest = DayOfWeekKt.andTheRest(DayOfWeekKt.nextDayOfWeek(((MonthItem.DayOfMonth) objLast).getDayOfWeek()));
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listAndTheRest) {
                if (((DayOfWeek) obj2) == dayOfWeekNextDayOfWeek) {
                    break;
                }
                arrayList5.add(obj2);
            }
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                arrayList6.add(new MonthItem.DayOfMonth((DayOfWeek) it3.next(), monthSnapshotSnapshotMonth, 0, false, 12, null));
            }
            arrayList.addAll(arrayList6);
        }
        while (arrayList.size() < 49) {
            List<? extends DayOfWeek> list3 = this.orderedWeekDays;
            ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList7.add(new MonthItem.DayOfMonth((DayOfWeek) it4.next(), monthSnapshotSnapshotMonth, -1, false, 8, null));
            }
            arrayList.addAll(arrayList7);
        }
        if (arrayList.size() == 49) {
            return arrayList;
        }
        throw new IllegalStateException((arrayList.size() + " must equal 49").toString());
    }

    @NotNull
    public final List<DayOfWeek> getOrderedWeekDays() {
        return this.orderedWeekDays;
    }

    public final void setDaysInMonth(int i2) {
        this.daysInMonth.setValue(this, e[0], Integer.valueOf(i2));
    }

    public final void setFirstWeekDayInMonth(@NotNull DayOfWeek dayOfWeek) {
        Intrinsics.checkParameterIsNotNull(dayOfWeek, "<set-?>");
        this.firstWeekDayInMonth = dayOfWeek;
    }

    public final void setOrderedWeekDays(@NotNull List<? extends DayOfWeek> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.orderedWeekDays = list;
    }

    @VisibleForTesting
    public static /* synthetic */ void daysInMonth$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void firstWeekDayInMonth$annotations() {
    }
}
