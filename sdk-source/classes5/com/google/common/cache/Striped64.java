package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class Striped64 extends Number {
    public static final ThreadLocal<int[]> d = new ThreadLocal<>();
    public static final Random e = new Random();
    public static final int f = Runtime.getRuntime().availableProcessors();
    public static final Unsafe g;
    public static final long h;
    public static final long i;

    @CheckForNull
    public volatile transient Cell[] a;
    public volatile transient long b;
    public volatile transient int c;

    public static final class Cell {
        public static final Unsafe b;
        public static final long c;
        public volatile long a;

        static {
            try {
                Unsafe unsafeL = Striped64.l();
                b = unsafeL;
                c = unsafeL.objectFieldOffset(Cell.class.getDeclaredField("a"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public Cell(long j) {
            this.a = j;
        }

        public final boolean a(long j, long j2) {
            return b.compareAndSwapLong(this, c, j, j2);
        }
    }

    static {
        try {
            Unsafe unsafeL = l();
            g = unsafeL;
            h = unsafeL.objectFieldOffset(Striped64.class.getDeclaredField("b"));
            i = unsafeL.objectFieldOffset(Striped64.class.getDeclaredField("c"));
        } catch (Exception e2) {
            throw new Error(e2);
        }
    }

    public static Unsafe l() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e2) {
                throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
                @Override // java.security.PrivilegedExceptionAction
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
    }

    public final boolean i(long j, long j2) {
        return g.compareAndSwapLong(this, h, j, j2);
    }

    public final boolean j() {
        return g.compareAndSwapInt(this, i, 0, 1);
    }

    public abstract long k(long j, long j2);

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final void m(long j, @CheckForNull int[] iArr, boolean z) {
        int iNextInt;
        int[] iArr2;
        boolean z2;
        int length;
        boolean z3;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            d.set(iArr2);
            iNextInt = e.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z4 = false;
        int i2 = iNextInt;
        boolean z5 = z;
        while (true) {
            Cell[] cellArr = this.a;
            if (cellArr != null && (length = cellArr.length) > 0) {
                Cell cell = cellArr[(length - 1) & i2];
                if (cell == null) {
                    if (this.c == 0) {
                        Cell cell2 = new Cell(j);
                        if (this.c == 0 && j()) {
                            try {
                                Cell[] cellArr2 = this.a;
                                if (cellArr2 == null || (length2 = cellArr2.length) <= 0) {
                                    z3 = false;
                                } else {
                                    int i3 = (length2 - 1) & i2;
                                    if (cellArr2[i3] == null) {
                                        cellArr2[i3] = cell2;
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                }
                                this.c = 0;
                                if (z3) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.c = 0;
                                throw th;
                            }
                        }
                    }
                    z4 = false;
                    int i4 = i2 ^ (i2 << 13);
                    int i5 = i4 ^ (i4 >>> 17);
                    i2 = i5 ^ (i5 << 5);
                    iArr2[0] = i2;
                } else {
                    if (z5) {
                        long j2 = cell.a;
                        if (cell.a(j2, k(j2, j))) {
                            return;
                        }
                        if (length >= f || this.a != cellArr) {
                            z4 = false;
                        } else if (!z4) {
                            z4 = true;
                        } else if (this.c == 0 && j()) {
                            try {
                                if (this.a == cellArr) {
                                    Cell[] cellArr3 = new Cell[length << 1];
                                    for (int i6 = 0; i6 < length; i6++) {
                                        cellArr3[i6] = cellArr[i6];
                                    }
                                    this.a = cellArr3;
                                }
                                this.c = 0;
                                z4 = false;
                            } catch (Throwable th2) {
                                this.c = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z5 = true;
                    }
                    int i7 = i2 ^ (i2 << 13);
                    int i8 = i7 ^ (i7 >>> 17);
                    i2 = i8 ^ (i8 << 5);
                    iArr2[0] = i2;
                }
            } else if (this.c == 0 && this.a == cellArr && j()) {
                try {
                    if (this.a == cellArr) {
                        Cell[] cellArr4 = new Cell[2];
                        cellArr4[i2 & 1] = new Cell(j);
                        this.a = cellArr4;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.c = 0;
                    if (z2) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.c = 0;
                    throw th3;
                }
            } else {
                long j3 = this.b;
                if (i(j3, k(j3, j))) {
                    return;
                }
            }
        }
    }
}
