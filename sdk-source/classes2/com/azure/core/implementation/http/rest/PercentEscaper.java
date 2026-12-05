package com.azure.core.implementation.http.rest;

import com.azure.core.util.CoreUtils;
import com.azure.core.util.logging.ClientLogger;
import java.util.Arrays;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class PercentEscaper {
    public static final char[] c = "0123456789ABCDEF".toCharArray();
    public static final boolean[] d;
    public static final ClientLogger e;
    public final boolean a;
    public final boolean[] b;

    static {
        boolean[] zArr = new boolean[256];
        d = zArr;
        Arrays.fill(zArr, 97, 123, true);
        Arrays.fill(zArr, 65, 91, true);
        Arrays.fill(zArr, 48, 58, true);
        e = new ClientLogger((Class<?>) PercentEscaper.class);
    }

    public PercentEscaper(String str, boolean z) {
        this.a = z;
        if (z && str != null && str.contains(" ")) {
            throw e.logExceptionAsError(new IllegalArgumentException("' ' as a safe character with 'usePlusForSpace = true' is an invalid configuration."));
        }
        this.b = Arrays.copyOf(d, 256);
        if (CoreUtils.isNullOrEmpty(str)) {
            return;
        }
        str.codePoints().forEach(new IntConsumer() { // from class: com.azure.core.implementation.http.rest.t
            @Override // java.util.function.IntConsumer
            public final void accept(int i2) {
                this.a.c(i2);
            }
        });
    }

    public static int b(String str, int i2, int i3) {
        int i4 = i2 + 1;
        char cCharAt = str.charAt(i2);
        if (!Character.isSurrogate(cCharAt)) {
            return cCharAt;
        }
        if (!Character.isHighSurrogate(cCharAt)) {
            throw e.logExceptionAsError(new IllegalStateException("String contains low surrogate without leading high surrogate."));
        }
        if (i4 == i3) {
            throw e.logExceptionAsError(new IllegalStateException("String contains trailing high surrogate without paired low surrogate."));
        }
        char cCharAt2 = str.charAt(i4);
        if (Character.isLowSurrogate(cCharAt2)) {
            return Character.toCodePoint(cCharAt, cCharAt2);
        }
        throw e.logExceptionAsError(new IllegalStateException("String contains high surrogate without trailing low surrogate."));
    }

    public final /* synthetic */ void c(int i2) {
        this.b[i2] = true;
    }

    public String escape(String str) {
        if (CoreUtils.isNullOrEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i2 = 12;
        char[] cArr = new char[12];
        StringBuilder sb = null;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int iB = b(str, i3, length);
            if (iB >= 256 || !this.b[iB]) {
                int i5 = (Character.isSupplementaryCodePoint(iB) ? 2 : 1) + i3;
                if (sb == null) {
                    sb = new StringBuilder((int) Math.ceil(((double) str.length()) * 1.5d));
                }
                sb.append((CharSequence) str, i4, i3);
                if (this.a && iB == 32) {
                    sb.append('+');
                } else if (iB <= 127) {
                    sb.append('%');
                    char[] cArr2 = c;
                    sb.append(cArr2[iB >>> 4]);
                    sb.append(cArr2[iB & 15]);
                } else if (iB <= 2047) {
                    cArr[0] = '%';
                    cArr[3] = '%';
                    char[] cArr3 = c;
                    cArr[5] = cArr3[iB & 15];
                    cArr[4] = cArr3[((iB >>> 4) & 3) | 8];
                    cArr[2] = cArr3[(iB >>> 6) & 15];
                    cArr[1] = cArr3[(iB >>> 10) | i2];
                    sb.append(cArr, 0, 6);
                } else if (iB <= 65535) {
                    cArr[0] = '%';
                    cArr[1] = 'E';
                    cArr[3] = '%';
                    cArr[6] = '%';
                    char[] cArr4 = c;
                    cArr[8] = cArr4[iB & 15];
                    cArr[7] = cArr4[((iB >>> 4) & 3) | 8];
                    cArr[5] = cArr4[(iB >>> 6) & 15];
                    cArr[4] = cArr4[((iB >>> 10) & 3) | 8];
                    cArr[2] = cArr4[(iB >>> 12) & 15];
                    sb.append(cArr, 0, 9);
                } else if (iB <= 1114111) {
                    cArr[0] = '%';
                    cArr[1] = 'F';
                    cArr[3] = '%';
                    cArr[6] = '%';
                    cArr[9] = '%';
                    char[] cArr5 = c;
                    cArr[11] = cArr5[iB & 15];
                    cArr[10] = cArr5[((iB >>> 4) & 3) | 8];
                    cArr[8] = cArr5[(iB >>> 6) & 15];
                    cArr[7] = cArr5[((iB >>> 10) & 3) | 8];
                    cArr[5] = cArr5[(iB >>> 12) & 15];
                    cArr[4] = cArr5[((iB >>> 16) & 3) | 8];
                    cArr[2] = cArr5[(iB >>> 18) & 7];
                    sb.append(cArr);
                }
                i3 = i5;
                i4 = i3;
                i2 = 12;
            } else {
                i3++;
            }
        }
        if (sb == null) {
            return str;
        }
        if (i4 < length) {
            sb.append((CharSequence) str, i4, length);
        }
        return sb.toString();
    }
}
