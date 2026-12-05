package kotlin.collections;

import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UArraySorting.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a'\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\t\u001a'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001d\u0010\u000e\u001a'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001e\u0010\u0013\u001a'\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u001f\u0010\u0018¨\u0006 "}, d2 = {"Lkotlin/UByteArray;", "array", "", "left", "right", "b", "([BII)I", "", "f", "([BII)V", "Lkotlin/UShortArray;", "c", "([SII)I", "g", "([SII)V", "Lkotlin/UIntArray;", "d", "([III)I", "h", "([III)V", "Lkotlin/ULongArray;", "a", "([JII)I", "e", "([JII)V", "fromIndex", "toIndex", "sortArray-4UcCI2c", "sortArray", "sortArray-Aa5vz7o", "sortArray-oBK06Vg", "sortArray--nroSd4", "kotlin-stdlib"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UArraySortingKt {
    @ExperimentalUnsignedTypes
    public static final int a(long[] jArr, int i, int i2) {
        long jM353getsVKNKU = ULongArray.m353getsVKNKU(jArr, (i + i2) / 2);
        while (i <= i2) {
            while (Long.compareUnsigned(ULongArray.m353getsVKNKU(jArr, i), jM353getsVKNKU) < 0) {
                i++;
            }
            while (Long.compareUnsigned(ULongArray.m353getsVKNKU(jArr, i2), jM353getsVKNKU) > 0) {
                i2--;
            }
            if (i <= i2) {
                long jM353getsVKNKU2 = ULongArray.m353getsVKNKU(jArr, i);
                ULongArray.m358setk8EXiF4(jArr, i, ULongArray.m353getsVKNKU(jArr, i2));
                ULongArray.m358setk8EXiF4(jArr, i2, jM353getsVKNKU2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    public static final int b(byte[] bArr, int i, int i2) {
        int i3;
        byte bM305getw2LRezQ = UByteArray.m305getw2LRezQ(bArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM305getw2LRezQ = UByteArray.m305getw2LRezQ(bArr, i) & UByte.MAX_VALUE;
                i3 = bM305getw2LRezQ & UByte.MAX_VALUE;
                if (Intrinsics.compare(iM305getw2LRezQ, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UByteArray.m305getw2LRezQ(bArr, i2) & UByte.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                byte bM305getw2LRezQ2 = UByteArray.m305getw2LRezQ(bArr, i);
                UByteArray.m310setVurrAj0(bArr, i, UByteArray.m305getw2LRezQ(bArr, i2));
                UByteArray.m310setVurrAj0(bArr, i2, bM305getw2LRezQ2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    public static final int c(short[] sArr, int i, int i2) {
        int i3;
        short sM377getMh2AYeg = UShortArray.m377getMh2AYeg(sArr, (i + i2) / 2);
        while (i <= i2) {
            while (true) {
                int iM377getMh2AYeg = UShortArray.m377getMh2AYeg(sArr, i) & UShort.MAX_VALUE;
                i3 = sM377getMh2AYeg & UShort.MAX_VALUE;
                if (Intrinsics.compare(iM377getMh2AYeg, i3) >= 0) {
                    break;
                }
                i++;
            }
            while (Intrinsics.compare(UShortArray.m377getMh2AYeg(sArr, i2) & UShort.MAX_VALUE, i3) > 0) {
                i2--;
            }
            if (i <= i2) {
                short sM377getMh2AYeg2 = UShortArray.m377getMh2AYeg(sArr, i);
                UShortArray.m382set01HTLdE(sArr, i, UShortArray.m377getMh2AYeg(sArr, i2));
                UShortArray.m382set01HTLdE(sArr, i2, sM377getMh2AYeg2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    public static final int d(int[] iArr, int i, int i2) {
        int iM329getpVg5ArA = UIntArray.m329getpVg5ArA(iArr, (i + i2) / 2);
        while (i <= i2) {
            while (Integer.compareUnsigned(UIntArray.m329getpVg5ArA(iArr, i), iM329getpVg5ArA) < 0) {
                i++;
            }
            while (Integer.compareUnsigned(UIntArray.m329getpVg5ArA(iArr, i2), iM329getpVg5ArA) > 0) {
                i2--;
            }
            if (i <= i2) {
                int iM329getpVg5ArA2 = UIntArray.m329getpVg5ArA(iArr, i);
                UIntArray.m334setVXSXFK8(iArr, i, UIntArray.m329getpVg5ArA(iArr, i2));
                UIntArray.m334setVXSXFK8(iArr, i2, iM329getpVg5ArA2);
                i++;
                i2--;
            }
        }
        return i;
    }

    @ExperimentalUnsignedTypes
    public static final void e(long[] jArr, int i, int i2) {
        int iA = a(jArr, i, i2);
        int i3 = iA - 1;
        if (i < i3) {
            e(jArr, i, i3);
        }
        if (iA < i2) {
            e(jArr, iA, i2);
        }
    }

    @ExperimentalUnsignedTypes
    public static final void f(byte[] bArr, int i, int i2) {
        int iB = b(bArr, i, i2);
        int i3 = iB - 1;
        if (i < i3) {
            f(bArr, i, i3);
        }
        if (iB < i2) {
            f(bArr, iB, i2);
        }
    }

    @ExperimentalUnsignedTypes
    public static final void g(short[] sArr, int i, int i2) {
        int iC = c(sArr, i, i2);
        int i3 = iC - 1;
        if (i < i3) {
            g(sArr, i, i3);
        }
        if (iC < i2) {
            g(sArr, iC, i2);
        }
    }

    @ExperimentalUnsignedTypes
    public static final void h(int[] iArr, int i, int i2) {
        int iD = d(iArr, i, i2);
        int i3 = iD - 1;
        if (i < i3) {
            h(iArr, i, i3);
        }
        if (iD < i2) {
            h(iArr, iD, i2);
        }
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray--nroSd4, reason: not valid java name */
    public static final void m403sortArraynroSd4(@NotNull long[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        e(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-4UcCI2c, reason: not valid java name */
    public static final void m404sortArray4UcCI2c(@NotNull byte[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        f(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-Aa5vz7o, reason: not valid java name */
    public static final void m405sortArrayAa5vz7o(@NotNull short[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        g(array, i, i2 - 1);
    }

    @ExperimentalUnsignedTypes
    /* JADX INFO: renamed from: sortArray-oBK06Vg, reason: not valid java name */
    public static final void m406sortArrayoBK06Vg(@NotNull int[] array, int i, int i2) {
        Intrinsics.checkNotNullParameter(array, "array");
        h(array, i, i2 - 1);
    }
}
