package com.fasterxml.jackson.datatype.jsr310.util;

import com.fasterxml.jackson.datatype.jsr310.util.DurationUnitConverter;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class DurationUnitConverter {
    public static final Map<String, DurationSerialization> b;
    public final DurationSerialization a;

    public static class DurationSerialization {
        public final Function<Duration, Long> a;
        public final Function<Long, Duration> b;

        public DurationSerialization(Function<Duration, Long> function, Function<Long, Duration> function2) {
            this.a = function;
            this.b = function2;
        }

        public static Function<Long, Duration> b(final TemporalUnit temporalUnit) {
            return new Function() { // from class: b0.i
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return DurationUnitConverter.DurationSerialization.c(temporalUnit, (Long) obj);
                }
            };
        }

        public static /* synthetic */ Duration c(TemporalUnit temporalUnit, Long l2) {
            return Duration.of(l2.longValue(), temporalUnit);
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ChronoUnit chronoUnit = ChronoUnit.NANOS;
        linkedHashMap.put(chronoUnit.name(), new DurationSerialization(new Function() { // from class: b0.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toNanos());
            }
        }, DurationSerialization.b(chronoUnit)));
        ChronoUnit chronoUnit2 = ChronoUnit.MICROS;
        linkedHashMap.put(chronoUnit2.name(), new DurationSerialization(new Function() { // from class: b0.b
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DurationUnitConverter.c((Duration) obj);
            }
        }, DurationSerialization.b(chronoUnit2)));
        ChronoUnit chronoUnit3 = ChronoUnit.MILLIS;
        linkedHashMap.put(chronoUnit3.name(), new DurationSerialization(new Function() { // from class: b0.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toMillis());
            }
        }, DurationSerialization.b(chronoUnit3)));
        ChronoUnit chronoUnit4 = ChronoUnit.SECONDS;
        linkedHashMap.put(chronoUnit4.name(), new DurationSerialization(new Function() { // from class: b0.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).getSeconds());
            }
        }, DurationSerialization.b(chronoUnit4)));
        ChronoUnit chronoUnit5 = ChronoUnit.MINUTES;
        linkedHashMap.put(chronoUnit5.name(), new DurationSerialization(new Function() { // from class: b0.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toMinutes());
            }
        }, DurationSerialization.b(chronoUnit5)));
        ChronoUnit chronoUnit6 = ChronoUnit.HOURS;
        linkedHashMap.put(chronoUnit6.name(), new DurationSerialization(new Function() { // from class: b0.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toHours());
            }
        }, DurationSerialization.b(chronoUnit6)));
        ChronoUnit chronoUnit7 = ChronoUnit.HALF_DAYS;
        linkedHashMap.put(chronoUnit7.name(), new DurationSerialization(new Function() { // from class: b0.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DurationUnitConverter.d((Duration) obj);
            }
        }, DurationSerialization.b(chronoUnit7)));
        ChronoUnit chronoUnit8 = ChronoUnit.DAYS;
        linkedHashMap.put(chronoUnit8.name(), new DurationSerialization(new Function() { // from class: b0.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((Duration) obj).toDays());
            }
        }, DurationSerialization.b(chronoUnit8)));
        b = linkedHashMap;
    }

    public DurationUnitConverter(DurationSerialization durationSerialization) {
        this.a = durationSerialization;
    }

    public static /* synthetic */ Long c(Duration duration) {
        return Long.valueOf(duration.toNanos() / 1000);
    }

    public static /* synthetic */ Long d(Duration duration) {
        return Long.valueOf(duration.toHours() / 12);
    }

    public static String descForAllowed() {
        return "\"" + ((String) b.keySet().stream().collect(Collectors.joining("\", \""))) + "\"";
    }

    public static DurationUnitConverter from(String str) {
        DurationSerialization durationSerialization = b.get(str);
        if (durationSerialization == null) {
            return null;
        }
        return new DurationUnitConverter(durationSerialization);
    }

    public Duration convert(long j) {
        return this.a.b.apply(Long.valueOf(j));
    }

    public long convert(Duration duration) {
        return this.a.a.apply(duration).longValue();
    }
}
