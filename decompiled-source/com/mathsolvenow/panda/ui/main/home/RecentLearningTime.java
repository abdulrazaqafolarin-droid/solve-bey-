package com.mathsolvenow.panda.ui.main.home;

import android.content.res.Resources;
import com.mathsolvenow.panda.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RecentLearningTime.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005J&\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime;", "", "<init>", "()V", "format", "", "resources", "Landroid/content/res/Resources;", "value", "relative", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "now", "Ljava/time/Instant;", "zone", "Ljava/time/ZoneId;", "Relative", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecentLearningTime.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecentLearningTime.kt\ncom/mathsolvenow/panda/ui/main/home/RecentLearningTime\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class RecentLearningTime {

    @NotNull
    public static final RecentLearningTime INSTANCE = new RecentLearningTime();

    /* JADX INFO: compiled from: RecentLearningTime.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "", "<init>", "()V", "Now", "Minutes", "Hours", "Yesterday", "Days", "Date", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Date;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Days;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Hours;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Minutes;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Now;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Yesterday;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Relative {

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Date;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "", "millis", "", "includeYear", "<init>", "(JZ)V", "component1", "()J", "component2", "()Z", "copy", "(JZ)Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Date;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getMillis", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getIncludeYear", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Date extends Relative {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long millis;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final boolean includeYear;

            public Date(long j, boolean z) {
                super(null);
                this.millis = j;
                this.includeYear = z;
            }

            public static /* synthetic */ Date copy$default(Date date, long j, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = date.millis;
                }
                if ((i & 2) != 0) {
                    z = date.includeYear;
                }
                return date.copy(j, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final long getMillis() {
                return this.millis;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final boolean getIncludeYear() {
                return this.includeYear;
            }

            @NotNull
            public final Date copy(long millis, boolean includeYear) {
                return new Date(millis, includeYear);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Date)) {
                    return false;
                }
                Date date = (Date) other;
                return this.millis == date.millis && this.includeYear == date.includeYear;
            }

            public final boolean getIncludeYear() {
                return this.includeYear;
            }

            public final long getMillis() {
                return this.millis;
            }

            public int hashCode() {
                return (Long.hashCode(this.millis) * 31) + Boolean.hashCode(this.includeYear);
            }

            @NotNull
            public String toString() {
                return "Date(millis=" + this.millis + ", includeYear=" + this.includeYear + ")";
            }
        }

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Days;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "", "count", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Days;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Days extends Relative {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int count;

            public Days(int i) {
                super(null);
                this.count = i;
            }

            public static /* synthetic */ Days copy$default(Days days, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = days.count;
                }
                return days.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final Days copy(int count) {
                return new Days(count);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Days) && this.count == ((Days) other).count;
            }

            public final int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @NotNull
            public String toString() {
                return "Days(count=" + this.count + ")";
            }
        }

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Hours;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "", "count", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Hours;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Hours extends Relative {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int count;

            public Hours(int i) {
                super(null);
                this.count = i;
            }

            public static /* synthetic */ Hours copy$default(Hours hours, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = hours.count;
                }
                return hours.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final Hours copy(int count) {
                return new Hours(count);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Hours) && this.count == ((Hours) other).count;
            }

            public final int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @NotNull
            public String toString() {
                return "Hours(count=" + this.count + ")";
            }
        }

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Minutes;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "", "count", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Minutes;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getCount", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Minutes extends Relative {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int count;

            public Minutes(int i) {
                super(null);
                this.count = i;
            }

            public static /* synthetic */ Minutes copy$default(Minutes minutes, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = minutes.count;
                }
                return minutes.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final Minutes copy(int count) {
                return new Minutes(count);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Minutes) && this.count == ((Minutes) other).count;
            }

            public final int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @NotNull
            public String toString() {
                return "Minutes(count=" + this.count + ")";
            }
        }

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Now;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Now extends Relative {

            @NotNull
            public static final Now INSTANCE = new Now();

            public Now() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RecentLearningTime.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative$Yesterday;", "Lcom/mathsolvenow/panda/ui/main/home/RecentLearningTime$Relative;", "<init>", "()V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Yesterday extends Relative {

            @NotNull
            public static final Yesterday INSTANCE = new Yesterday();

            public Yesterday() {
                super(null);
            }
        }

        public /* synthetic */ Relative(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Relative() {
        }
    }

    public static /* synthetic */ Relative relative$default(RecentLearningTime recentLearningTime, String str, Instant instant, ZoneId zoneId, int i, Object obj) {
        if ((i & 2) != 0) {
            instant = Instant.now();
        }
        if ((i & 4) != 0) {
            zoneId = ZoneId.systemDefault();
        }
        return recentLearningTime.relative(str, instant, zoneId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String format(@NotNull Resources resources, @Nullable String value) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Relative relativeRelative$default = relative$default(this, value, null, null, 6, null);
        if (Intrinsics.areEqual(relativeRelative$default, Relative.Now.INSTANCE)) {
            String string = resources.getString(R.string.new_home_just_now);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (relativeRelative$default instanceof Relative.Minutes) {
            Relative.Minutes minutes = (Relative.Minutes) relativeRelative$default;
            String quantityString = resources.getQuantityString(R.plurals.new_home_minutes_ago, minutes.getCount(), Integer.valueOf(minutes.getCount()));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            return quantityString;
        }
        if (relativeRelative$default instanceof Relative.Hours) {
            Relative.Hours hours = (Relative.Hours) relativeRelative$default;
            String quantityString2 = resources.getQuantityString(R.plurals.new_home_hours_ago, hours.getCount(), Integer.valueOf(hours.getCount()));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            return quantityString2;
        }
        if (Intrinsics.areEqual(relativeRelative$default, Relative.Yesterday.INSTANCE)) {
            String string2 = resources.getString(R.string.new_home_yesterday);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (relativeRelative$default instanceof Relative.Days) {
            Relative.Days days = (Relative.Days) relativeRelative$default;
            String quantityString3 = resources.getQuantityString(R.plurals.new_home_days_ago, days.getCount(), Integer.valueOf(days.getCount()));
            Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
            return quantityString3;
        }
        if (!(relativeRelative$default instanceof Relative.Date)) {
            if (relativeRelative$default == null) {
                return "";
            }
            throw new NoWhenBranchMatchedException();
        }
        Relative.Date date = (Relative.Date) relativeRelative$default;
        String str = new SimpleDateFormat(date.getIncludeYear() ? "MMM dd, yyyy" : "MMM dd", Locale.getDefault()).format(new Date(date.getMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Nullable
    public final Relative relative(@Nullable String value, @NotNull Instant now, @NotNull ZoneId zone) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(now, "now");
        Intrinsics.checkNotNullParameter(zone, "zone");
        if (value != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(Instant.parse(value));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Instant instant = (Instant) obj;
            if (instant == null) {
                try {
                    obj2 = Result.constructor-impl(LocalDateTime.parse(value).toInstant(ZoneOffset.UTC));
                } catch (Throwable th2) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                if (Result.isFailure-impl(obj2)) {
                    obj2 = null;
                }
                instant = (Instant) obj2;
            }
            if (instant != null) {
                long jCoerceAtLeast = RangesKt.coerceAtLeast(now.getEpochSecond() - instant.getEpochSecond(), 0L);
                if (jCoerceAtLeast < 60) {
                    return Relative.Now.INSTANCE;
                }
                if (jCoerceAtLeast < 3600) {
                    return new Relative.Minutes((int) (jCoerceAtLeast / ((long) 60)));
                }
                LocalDate localDate = instant.atZone(zone).toLocalDate();
                LocalDate localDate2 = now.atZone(zone).toLocalDate();
                int iBetween = (int) ChronoUnit.DAYS.between(localDate, localDate2);
                if (iBetween <= 0) {
                    return new Relative.Hours(RangesKt.coerceAtLeast((int) (jCoerceAtLeast / ((long) 3600)), 1));
                }
                if (iBetween == 1) {
                    return Relative.Yesterday.INSTANCE;
                }
                if (iBetween < 7) {
                    return new Relative.Days(iBetween);
                }
                return new Relative.Date(instant.toEpochMilli(), localDate.getYear() != localDate2.getYear());
            }
        }
        return null;
    }
}
