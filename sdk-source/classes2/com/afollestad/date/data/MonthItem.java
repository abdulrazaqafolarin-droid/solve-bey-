package com.afollestad.date.data;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.afollestad.date.data.snapshot.MonthSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DayOfMonth.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/afollestad/date/data/MonthItem;", "", "()V", "DayOfMonth", "WeekHeader", "Lcom/afollestad/date/data/MonthItem$WeekHeader;", "Lcom/afollestad/date/data/MonthItem$DayOfMonth;", "com.afollestad.date-picker"}, k = 1, mv = {1, 1, 15})
public abstract class MonthItem {

    /* JADX INFO: compiled from: DayOfMonth.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0011J\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\t\u0010\u0013¨\u0006)"}, d2 = {"Lcom/afollestad/date/data/MonthItem$DayOfMonth;", "Lcom/afollestad/date/data/MonthItem;", "Lcom/afollestad/date/data/DayOfWeek;", "dayOfWeek", "Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "month", "", "date", "", "isSelected", "<init>", "(Lcom/afollestad/date/data/DayOfWeek;Lcom/afollestad/date/data/snapshot/MonthSnapshot;IZ)V", "component1", "()Lcom/afollestad/date/data/DayOfWeek;", "component2", "()Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "component3", "()I", "component4", "()Z", "copy", "(Lcom/afollestad/date/data/DayOfWeek;Lcom/afollestad/date/data/snapshot/MonthSnapshot;IZ)Lcom/afollestad/date/data/MonthItem$DayOfMonth;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lcom/afollestad/date/data/DayOfWeek;", "getDayOfWeek", "b", "Lcom/afollestad/date/data/snapshot/MonthSnapshot;", "getMonth", "c", "I", "getDate", "d", "Z", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class DayOfMonth extends MonthItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DayOfWeek dayOfWeek;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final MonthSnapshot month;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int date;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean isSelected;

        public /* synthetic */ DayOfMonth(DayOfWeek dayOfWeek, MonthSnapshot monthSnapshot, int i2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(dayOfWeek, monthSnapshot, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? false : z);
        }

        public static /* synthetic */ DayOfMonth copy$default(DayOfMonth dayOfMonth, DayOfWeek dayOfWeek, MonthSnapshot monthSnapshot, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                dayOfWeek = dayOfMonth.dayOfWeek;
            }
            if ((i3 & 2) != 0) {
                monthSnapshot = dayOfMonth.month;
            }
            if ((i3 & 4) != 0) {
                i2 = dayOfMonth.date;
            }
            if ((i3 & 8) != 0) {
                z = dayOfMonth.isSelected;
            }
            return dayOfMonth.copy(dayOfWeek, monthSnapshot, i2, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DayOfWeek getDayOfWeek() {
            return this.dayOfWeek;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MonthSnapshot getMonth() {
            return this.month;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getDate() {
            return this.date;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final DayOfMonth copy(@NotNull DayOfWeek dayOfWeek, @NotNull MonthSnapshot month, int date, boolean isSelected) {
            Intrinsics.checkParameterIsNotNull(dayOfWeek, "dayOfWeek");
            Intrinsics.checkParameterIsNotNull(month, "month");
            return new DayOfMonth(dayOfWeek, month, date, isSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayOfMonth)) {
                return false;
            }
            DayOfMonth dayOfMonth = (DayOfMonth) other;
            return Intrinsics.areEqual(this.dayOfWeek, dayOfMonth.dayOfWeek) && Intrinsics.areEqual(this.month, dayOfMonth.month) && this.date == dayOfMonth.date && this.isSelected == dayOfMonth.isSelected;
        }

        public final int getDate() {
            return this.date;
        }

        @NotNull
        public final DayOfWeek getDayOfWeek() {
            return this.dayOfWeek;
        }

        @NotNull
        public final MonthSnapshot getMonth() {
            return this.month;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            DayOfWeek dayOfWeek = this.dayOfWeek;
            int iHashCode = (dayOfWeek != null ? dayOfWeek.hashCode() : 0) * 31;
            MonthSnapshot monthSnapshot = this.month;
            int iHashCode2 = (((iHashCode + (monthSnapshot != null ? monthSnapshot.hashCode() : 0)) * 31) + this.date) * 31;
            boolean z = this.isSelected;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode2 + r1;
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "DayOfMonth(dayOfWeek=" + this.dayOfWeek + ", month=" + this.month + ", date=" + this.date + ", isSelected=" + this.isSelected + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DayOfMonth(@NotNull DayOfWeek dayOfWeek, @NotNull MonthSnapshot monthSnapshot, int i2, boolean z) {
            super(null);
            Intrinsics.checkParameterIsNotNull(dayOfWeek, "dayOfWeek");
            Intrinsics.checkParameterIsNotNull(monthSnapshot, "month");
            this.dayOfWeek = dayOfWeek;
            this.month = monthSnapshot;
            this.date = i2;
            this.isSelected = z;
        }
    }

    /* JADX INFO: compiled from: DayOfMonth.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/afollestad/date/data/MonthItem$WeekHeader;", "Lcom/afollestad/date/data/MonthItem;", "Lcom/afollestad/date/data/DayOfWeek;", "dayOfWeek", "<init>", "(Lcom/afollestad/date/data/DayOfWeek;)V", "component1", "()Lcom/afollestad/date/data/DayOfWeek;", "copy", "(Lcom/afollestad/date/data/DayOfWeek;)Lcom/afollestad/date/data/MonthItem$WeekHeader;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY, "Lcom/afollestad/date/data/DayOfWeek;", "getDayOfWeek", "com.afollestad.date-picker"}, k = 1, mv = {1, 4, 0})
    public static final /* data */ class WeekHeader extends MonthItem {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DayOfWeek dayOfWeek;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WeekHeader(@NotNull DayOfWeek dayOfWeek) {
            super(null);
            Intrinsics.checkParameterIsNotNull(dayOfWeek, "dayOfWeek");
            this.dayOfWeek = dayOfWeek;
        }

        public static /* synthetic */ WeekHeader copy$default(WeekHeader weekHeader, DayOfWeek dayOfWeek, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                dayOfWeek = weekHeader.dayOfWeek;
            }
            return weekHeader.copy(dayOfWeek);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DayOfWeek getDayOfWeek() {
            return this.dayOfWeek;
        }

        @NotNull
        public final WeekHeader copy(@NotNull DayOfWeek dayOfWeek) {
            Intrinsics.checkParameterIsNotNull(dayOfWeek, "dayOfWeek");
            return new WeekHeader(dayOfWeek);
        }

        public boolean equals(@Nullable Object other) {
            if (this != other) {
                return (other instanceof WeekHeader) && Intrinsics.areEqual(this.dayOfWeek, ((WeekHeader) other).dayOfWeek);
            }
            return true;
        }

        @NotNull
        public final DayOfWeek getDayOfWeek() {
            return this.dayOfWeek;
        }

        public int hashCode() {
            DayOfWeek dayOfWeek = this.dayOfWeek;
            if (dayOfWeek != null) {
                return dayOfWeek.hashCode();
            }
            return 0;
        }

        @NotNull
        public String toString() {
            return "WeekHeader(dayOfWeek=" + this.dayOfWeek + ")";
        }
    }

    public MonthItem() {
    }

    public /* synthetic */ MonthItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
