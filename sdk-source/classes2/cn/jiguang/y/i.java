package cn.jiguang.y;

import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class i implements Serializable, Cloneable, Comparable {
    private static final DecimalFormat e;
    protected g a;
    protected int b;
    protected int c;
    protected long d;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        e = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(3);
    }

    public static i a(b bVar, int i2) throws IOException {
        g gVar = new g(bVar);
        int iG = bVar.g();
        int iG2 = bVar.g();
        return i2 == 0 ? a(gVar, iG, iG2) : a(gVar, iG, iG2, bVar.h(), bVar.g(), bVar);
    }

    public abstract void a(b bVar);

    public abstract void a(c cVar, a aVar, boolean z);

    public abstract String b();

    public String c() {
        return b();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        i iVar = (i) obj;
        if (this == iVar) {
            return 0;
        }
        int iCompareTo = this.a.compareTo(iVar.a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = this.c - iVar.c;
        if (i2 != 0) {
            return i2;
        }
        int i3 = this.b - iVar.b;
        if (i3 != 0) {
            return i3;
        }
        byte[] bArrA = a();
        byte[] bArrA2 = iVar.a();
        for (int i4 = 0; i4 < bArrA.length && i4 < bArrA2.length; i4++) {
            int i5 = (bArrA[i4] & 255) - (bArrA2[i4] & 255);
            if (i5 != 0) {
                return i5;
            }
        }
        return bArrA.length - bArrA2.length;
    }

    public g d() {
        return this.a;
    }

    public int e() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof i)) {
            i iVar = (i) obj;
            if (this.b == iVar.b && this.c == iVar.c && this.a.equals(iVar.a)) {
                return Arrays.equals(a(), iVar.a());
            }
        }
        return false;
    }

    public int f() {
        return this.b;
    }

    public int g() {
        return this.c;
    }

    public long h() {
        return this.d;
    }

    public int hashCode() {
        int i2 = 0;
        for (byte b : a(true)) {
            i2 += (i2 << 3) + (b & 255);
        }
        return i2;
    }

    public i i() {
        try {
            return (i) clone();
        } catch (CloneNotSupportedException unused) {
            throw new IllegalStateException();
        }
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.a);
        if (stringBuffer.length() < 8) {
            stringBuffer.append("\t");
        }
        if (stringBuffer.length() < 16) {
            stringBuffer.append("\t");
        }
        stringBuffer.append("\t");
        String strB = b();
        if (!strB.equals("")) {
            stringBuffer.append("\t");
            stringBuffer.append(strB);
        }
        return stringBuffer.toString();
    }

    public static i a(g gVar, int i2, int i3) {
        return a(gVar, i2, i3, 0L);
    }

    public static i a(g gVar, int i2, int i3, long j2) {
        if (gVar.a()) {
            return a(gVar, i2, i3, j2, false);
        }
        throw new j(gVar);
    }

    private static i a(g gVar, int i2, int i3, long j2, int i4, b bVar) throws IOException {
        i iVarA = a(gVar, i2, i3, j2, bVar != null);
        if (bVar != null) {
            if (bVar.b() < i4) {
                throw new IOException("truncated record");
            }
            bVar.a(i4);
            iVarA.a(bVar);
            if (bVar.b() > 0) {
                throw new IOException("invalid record length");
            }
            bVar.c();
        }
        return iVarA;
    }

    private static final i a(g gVar, int i2, int i3, long j2, boolean z) {
        m mVar = new m();
        mVar.a = gVar;
        mVar.b = i2;
        mVar.c = i3;
        mVar.d = j2;
        return mVar;
    }

    public void a(long j2) {
        this.d = j2;
    }

    public void a(c cVar, int i2, a aVar) {
        this.a.a(cVar, aVar);
        cVar.c(this.b);
        cVar.c(this.c);
    }

    private void a(c cVar, boolean z) {
        this.a.a(cVar);
        cVar.c(this.b);
        cVar.c(this.c);
        cVar.a(z ? 0L : this.d);
        int iA = cVar.a();
        cVar.c(0);
        a(cVar, (a) null, true);
        cVar.a((cVar.a() - iA) - 2, iA);
    }

    public boolean a(i iVar) {
        return f() == iVar.f() && this.c == iVar.c && this.a.equals(iVar.a);
    }

    public byte[] a() {
        c cVar = new c();
        a(cVar, (a) null, true);
        return cVar.b();
    }

    private byte[] a(boolean z) {
        c cVar = new c();
        a(cVar, z);
        return cVar.b();
    }
}
