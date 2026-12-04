package com.mathsolvenow.panda.ui.calculator.backend;

import com.bytedance.adsdk.kq.a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: mathmodel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011\u001a!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "mathexp", "", "precision", "", "calc", "(Ljava/lang/Object;I)Ljava/lang/Number;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Number;I)Ljava/lang/String;", "a", "(Ljava/lang/Number;I)Ljava/lang/Number;", "intCheck", "(Ljava/lang/Number;)Ljava/lang/Number;", "", "deci2frac", "(Ljava/lang/Number;)Ljava/util/List;", "cont", "_contfrac2frac", "(Ljava/util/List;)Ljava/util/List;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MathmodelKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final List<Integer> _contfrac2frac(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "cont");
        List<Integer> listMutableListOf = CollectionsKt.mutableListOf(new Integer[]{1, 1});
        listMutableListOf.set(0, CollectionsKt.last(list));
        List mutableList = CollectionsKt.toMutableList(list);
        mutableList.remove(mutableList.size() - 1);
        for (int size = mutableList.size(); size > 0; size--) {
            CollectionsKt.reverse(listMutableListOf);
            listMutableListOf.set(0, Integer.valueOf(((Number) listMutableListOf.get(0)).intValue() + (((Number) CollectionsKt.last(listMutableListOf)).intValue() * ((Number) CollectionsKt.last(mutableList)).intValue())));
            mutableList.remove(mutableList.size() - 1);
        }
        return listMutableListOf;
    }

    public static final Number a(Number number, int i) {
        if (i <= 0 || (number instanceof Long) || (number instanceof Integer)) {
            return number;
        }
        double dDoubleValue = number.doubleValue();
        double dPow = Math.pow(10.0d, i);
        double dRint = Math.rint(dDoubleValue * dPow) / dPow;
        long j = (long) dRint;
        return ((double) j) == dRint ? Long.valueOf(j) : Double.valueOf(dRint);
    }

    public static final String b(Number number, int i) {
        if ((number instanceof Long) || (number instanceof Integer)) {
            return number.toString();
        }
        double dDoubleValue = number.doubleValue();
        if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
            return "Error";
        }
        long j = (long) dDoubleValue;
        if (Math.abs(dDoubleValue - j) < 1.0E-9d) {
            return String.valueOf(j);
        }
        String plainString = a.a(BigDecimal.valueOf(dDoubleValue).setScale(i, RoundingMode.HALF_UP)).toPlainString();
        Intrinsics.checkNotNullExpressionValue(plainString, "toPlainString(...)");
        return plainString;
    }

    @NotNull
    public static final Number calc(@NotNull Object obj, int i) {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(obj, "mathexp");
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            if (Math.abs(dDoubleValue) > 1.6331239353195368E16d) {
                dDoubleValue = dDoubleValue > 0.0d ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
            }
            numberValueOf = intCheck(Double.valueOf(dDoubleValue));
        } else if (obj instanceof String) {
            Double doubleOrNull = StringsKt.toDoubleOrNull((String) obj);
            double dDoubleValue2 = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
            if (Math.abs(dDoubleValue2) > 1.6331239353195368E16d) {
                dDoubleValue2 = dDoubleValue2 > 0.0d ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
            }
            numberValueOf = intCheck(Double.valueOf(dDoubleValue2));
        } else {
            try {
                Double doubleOrNull2 = StringsKt.toDoubleOrNull(obj.toString());
                double dDoubleValue3 = doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d;
                if (Math.abs(dDoubleValue3) > 1.6331239353195368E16d) {
                    dDoubleValue3 = dDoubleValue3 > 0.0d ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY;
                }
                numberValueOf = intCheck(Double.valueOf(dDoubleValue3));
            } catch (Exception unused) {
                numberValueOf = Double.valueOf(0.0d);
            }
        }
        return a(numberValueOf, i);
    }

    @NotNull
    public static final List<Integer> deci2frac(@NotNull Number number) throws Exception {
        Intrinsics.checkNotNullParameter(number, "a");
        double dDoubleValue = number.doubleValue();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 50; i++) {
            int i2 = (int) dDoubleValue;
            arrayList.add(Integer.valueOf(i2));
            double d = dDoubleValue - ((double) i2);
            double d2 = 1.0E-15d;
            while (i2 > 0) {
                i2 /= 10;
                d2 *= (double) 10;
            }
            if (Math.abs(d) < d2) {
                return _contfrac2frac(arrayList);
            }
            double d3 = 1;
            if (Math.abs(d3 - d) < d2) {
                int size = arrayList.size() - 1;
                arrayList.set(size, Integer.valueOf(((Number) arrayList.get(size)).intValue() + 1));
                return _contfrac2frac(arrayList);
            }
            dDoubleValue = d3 / d;
        }
        throw new Exception("Unable to transfer decimal to frac");
    }

    @NotNull
    public static final Number intCheck(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "a");
        double dDoubleValue = number.doubleValue();
        if (Math.ceil(dDoubleValue) != Math.floor(dDoubleValue)) {
            return Double.valueOf(dDoubleValue);
        }
        if (dDoubleValue < -9.223372036854776E18d || dDoubleValue > 9.223372036854776E18d) {
            throw new IllegalArgumentException("Integer out of Long range");
        }
        return Long.valueOf((long) dDoubleValue);
    }
}
