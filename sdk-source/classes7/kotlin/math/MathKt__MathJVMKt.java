package kotlin.math;

import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: MathJVM.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0015\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u001f\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0003\u001a\u0017\u0010\n\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0003\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0007\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0007\u0010\u0012\u001a\u0017\u0010\t\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\t\u0010\u0013\u001a\u0017\u0010\n\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\n\u0010\u0013\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\u0011H\u0007¢\u0006\u0004\b\f\u0010\u0014\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0011H\u0007¢\u0006\u0004\b\u000f\u0010\u0015\"\u001f\u0010\u0019\u001a\u00020\u0000*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u0003\"\u001f\u0010\u001c\u001a\u00020\u0000*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u0003\"\u001f\u0010\u001f\u001a\u00020\u0000*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001d\u0010\u0003\"\u001f\u0010\u0019\u001a\u00020\u0011*\u00020\u00118Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010 \u001a\u0004\b\u0016\u0010\u0013\"\u001f\u0010\u001c\u001a\u00020\u0011*\u00020\u00118Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010 \u001a\u0004\b\u001a\u0010\u0013\"\u001f\u0010\u001f\u001a\u00020\u0011*\u00020\u00118Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010 \u001a\u0004\b\u001d\u0010\u0013\"\u001f\u0010\u0019\u001a\u00020\u000b*\u00020\u000b8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\"\u001a\u0004\b\u0016\u0010!\"\u001e\u0010\u001c\u001a\u00020\u000b*\u00020\u000b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\"\u001a\u0004\b\u001a\u0010!\"\u001f\u0010\u0019\u001a\u00020\u000e*\u00020\u000e8Æ\u0002X\u0087\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010$\u001a\u0004\b\u0016\u0010#\"\u001e\u0010\u001c\u001a\u00020\u000b*\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006&"}, d2 = {"", "x", "asinh", "(D)D", "acosh", "atanh", "base", "log", "(DD)D", "log2", "truncate", "", "roundToInt", "(D)I", "", "roundToLong", "(D)J", "", "(FF)F", "(F)F", "(F)I", "(F)J", "getAbsoluteValue", "getAbsoluteValue$annotations", "(D)V", "absoluteValue", "getSign", "getSign$annotations", "sign", "getUlp", "getUlp$annotations", "ulp", "(F)V", "(I)I", "(I)V", "(J)J", "(J)V", "(J)I", "kotlin-stdlib"}, k = 5, mv = {2, 1, 0}, xi = 49, xs = "kotlin/math/MathKt")
public class MathKt__MathJVMKt extends MathKt__MathHKt {
    @SinceKotlin(version = "1.2")
    public static final double acosh(double d) {
        if (d < 1.0d) {
            return Double.NaN;
        }
        if (d > Constants.upper_taylor_2_bound) {
            return Math.log(d) + Constants.LN2;
        }
        double d3 = 1;
        double d4 = d - d3;
        if (d4 >= Constants.taylor_n_bound) {
            return Math.log(d + Math.sqrt((d * d) - d3));
        }
        double dSqrt = Math.sqrt(d4);
        if (dSqrt >= Constants.taylor_2_bound) {
            dSqrt -= ((dSqrt * dSqrt) * dSqrt) / ((double) 12);
        }
        return dSqrt * Math.sqrt(2.0d);
    }

    @SinceKotlin(version = "1.2")
    public static final double asinh(double d) {
        double d3 = Constants.taylor_n_bound;
        if (d < d3) {
            if (d <= (-d3)) {
                return -asinh(-d);
            }
            return Math.abs(d) >= Constants.taylor_2_bound ? d - (((d * d) * d) / ((double) 6)) : d;
        }
        if (d <= Constants.upper_taylor_n_bound) {
            return Math.log(d + Math.sqrt((d * d) + ((double) 1)));
        }
        if (d > Constants.upper_taylor_2_bound) {
            return Math.log(d) + Constants.LN2;
        }
        double d4 = d * ((double) 2);
        return Math.log(d4 + (((double) 1) / d4));
    }

    @SinceKotlin(version = "1.2")
    public static final double atanh(double d) {
        if (Math.abs(d) < Constants.taylor_n_bound) {
            return Math.abs(d) > Constants.taylor_2_bound ? d + (((d * d) * d) / ((double) 3)) : d;
        }
        double d3 = 1;
        return Math.log((d3 + d) / (d3 - d)) / ((double) 2);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getAbsoluteValue$annotations(double d) {
    }

    public static int getSign(int i) {
        return Integer.signum(i);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getSign$annotations(double d) {
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getUlp$annotations(double d) {
    }

    @SinceKotlin(version = "1.2")
    public static final double log(double d, double d3) {
        if (d3 <= 0.0d || d3 == 1.0d) {
            return Double.NaN;
        }
        return Math.log(d) / Math.log(d3);
    }

    @SinceKotlin(version = "1.2")
    public static final double log2(double d) {
        return Math.log(d) / Constants.LN2;
    }

    @SinceKotlin(version = "1.2")
    public static int roundToInt(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d > 2.147483647E9d) {
            return IntCompanionObject.MAX_VALUE;
        }
        return d < -2.147483648E9d ? IntCompanionObject.MIN_VALUE : (int) Math.round(d);
    }

    @SinceKotlin(version = "1.2")
    public static long roundToLong(double d) {
        if (Double.isNaN(d)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d);
    }

    @SinceKotlin(version = "1.2")
    public static final double truncate(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return d;
        }
        return d > 0.0d ? Math.floor(d) : Math.ceil(d);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getAbsoluteValue$annotations(float f) {
    }

    public static int getSign(long j) {
        return Long.signum(j);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getSign$annotations(float f) {
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getUlp$annotations(float f) {
    }

    @SinceKotlin(version = "1.2")
    public static final float log(float f, float f2) {
        if (f2 <= 0.0f || f2 == 1.0f) {
            return Float.NaN;
        }
        return (float) (Math.log(f) / Math.log(f2));
    }

    @SinceKotlin(version = "1.2")
    public static final float log2(float f) {
        return (float) (Math.log(f) / Constants.LN2);
    }

    @SinceKotlin(version = "1.2")
    public static final long roundToLong(float f) {
        return MathKt.roundToLong(f);
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getAbsoluteValue$annotations(int i) {
    }

    @SinceKotlin(version = "1.2")
    public static /* synthetic */ void getSign$annotations(int i) {
    }

    @SinceKotlin(version = "1.2")
    @InlineOnly
    public static /* synthetic */ void getAbsoluteValue$annotations(long j) {
    }

    @SinceKotlin(version = "1.2")
    public static /* synthetic */ void getSign$annotations(long j) {
    }

    @SinceKotlin(version = "1.2")
    public static int roundToInt(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    @SinceKotlin(version = "1.2")
    public static final float truncate(float f) {
        double dCeil;
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return f;
        }
        if (f > 0.0f) {
            dCeil = Math.floor(f);
        } else {
            dCeil = Math.ceil(f);
        }
        return (float) dCeil;
    }
}
