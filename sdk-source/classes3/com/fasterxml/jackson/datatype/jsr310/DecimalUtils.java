package com.fasterxml.jackson.datatype.jsr310;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class DecimalUtils {
    public static final BigDecimal a = new BigDecimal(1000000000L);

    @Deprecated
    public static int extractNanosecondDecimal(BigDecimal bigDecimal, long j) {
        return bigDecimal.subtract(new BigDecimal(j)).multiply(a).intValue();
    }

    public static <T> T extractSecondsAndNanos(BigDecimal bigDecimal, BiFunction<Long, Integer, T> biFunction) {
        long j;
        BigDecimal bigDecimalScaleByPowerOfTen = bigDecimal.scaleByPowerOfTen(9);
        int i = 0;
        if (bigDecimalScaleByPowerOfTen.precision() - bigDecimalScaleByPowerOfTen.scale() > 0 && bigDecimal.scale() >= -63) {
            long jLongValue = bigDecimal.longValue();
            int iIntValue = bigDecimalScaleByPowerOfTen.subtract(new BigDecimal(jLongValue).scaleByPowerOfTen(9)).intValue();
            if (jLongValue < 0 && jLongValue > Instant.MIN.getEpochSecond()) {
                iIntValue = Math.abs(iIntValue);
            }
            j = jLongValue;
            i = iIntValue;
        } else {
            j = 0;
        }
        return biFunction.apply(Long.valueOf(j), Integer.valueOf(i));
    }

    public static BigDecimal toBigDecimal(long j, int i) {
        if (i == 0) {
            return j == 0 ? BigDecimal.ZERO.setScale(1) : BigDecimal.valueOf(j).setScale(9);
        }
        return new BigDecimal(toDecimal(j, i));
    }

    public static String toDecimal(long j, int i) {
        StringBuilder sb = new StringBuilder(20);
        sb.append(j);
        sb.append('.');
        if (i != 0) {
            StringBuilder sb2 = new StringBuilder(9);
            sb2.append(i);
            int length = 9 - sb2.length();
            while (length > 0) {
                length--;
                sb.append('0');
            }
            sb.append((CharSequence) sb2);
        } else {
            if (j == 0) {
                return "0.0";
            }
            sb.append("000000000");
        }
        return sb.toString();
    }
}
