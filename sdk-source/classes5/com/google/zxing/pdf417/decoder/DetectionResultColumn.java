package com.google.zxing.pdf417.decoder;

import java.util.Formatter;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
class DetectionResultColumn {
    public final BoundingBox a;
    public final Codeword[] b;

    public DetectionResultColumn(BoundingBox boundingBox) {
        this.a = new BoundingBox(boundingBox);
        this.b = new Codeword[(boundingBox.e() - boundingBox.g()) + 1];
    }

    public final BoundingBox a() {
        return this.a;
    }

    public final Codeword b(int i) {
        return this.b[e(i)];
    }

    public final Codeword c(int i) {
        Codeword codeword;
        Codeword codeword2;
        Codeword codewordB = b(i);
        if (codewordB != null) {
            return codewordB;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int iE = e(i) - i2;
            if (iE >= 0 && (codeword2 = this.b[iE]) != null) {
                return codeword2;
            }
            int iE2 = e(i) + i2;
            Codeword[] codewordArr = this.b;
            if (iE2 < codewordArr.length && (codeword = codewordArr[iE2]) != null) {
                return codeword;
            }
        }
        return null;
    }

    public final Codeword[] d() {
        return this.b;
    }

    public final int e(int i) {
        return i - this.a.g();
    }

    public final void f(int i, Codeword codeword) {
        this.b[e(i)] = codeword;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        try {
            int i = 0;
            for (Codeword codeword : this.b) {
                if (codeword == null) {
                    formatter.format("%3d:    |   %n", Integer.valueOf(i));
                    i++;
                } else {
                    formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(codeword.c()), Integer.valueOf(codeword.e()));
                    i++;
                }
            }
            String string = formatter.toString();
            formatter.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    formatter.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
