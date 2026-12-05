package reactor.core.publisher;

import reactor.util.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class StateLogger {
    public final Logger a;

    public static String a(long j, int i) {
        String binaryString = Long.toBinaryString(j);
        StringBuilder sb = new StringBuilder();
        int length = i - binaryString.length();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 != 0 && i2 % 4 == 0) {
                sb.append("_");
            }
            if (i2 < length) {
                sb.append("0");
            } else {
                sb.append(binaryString.charAt(i2 - length));
            }
        }
        sb.insert(0, "0b");
        return sb.toString();
    }

    public void b(String str, String str2, int i, int i2) {
        c(str, str2, i, i2, false);
    }

    public void c(String str, String str2, int i, int i2, boolean z) {
        if (z) {
            this.a.trace(String.format("[%s][%s][%s][%s-%s]", str, str2, str2, Long.valueOf(Thread.currentThread().getId()), a(i, 32), a(i2, 32)), new RuntimeException());
        } else {
            this.a.trace(String.format("[%s][%s][%s][%s-%s]", str, str2, Long.valueOf(Thread.currentThread().getId()), a(i, 32), a(i2, 32)));
        }
    }

    public void d(String str, String str2, long j, long j2) {
        e(str, str2, j, j2, false);
    }

    public void e(String str, String str2, long j, long j2, boolean z) {
        if (z) {
            this.a.trace(String.format("[%s][%s][%s][%s-%s]", str, str2, str2, Long.valueOf(Thread.currentThread().getId()), a(j, 64), a(j2, 64)), new RuntimeException());
        } else {
            this.a.trace(String.format("[%s][%s][%s][%s-%s]", str, str2, Long.valueOf(Thread.currentThread().getId()), a(j, 64), a(j2, 64)));
        }
    }
}
