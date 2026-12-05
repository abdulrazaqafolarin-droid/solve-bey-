package com.bytedance.adsdk.oq.bob;

import android.util.Pair;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo<T> {
    T kq;
    T oq;

    private static boolean oq(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return oq(pair.first, this.kq) && oq(pair.second, this.oq);
    }

    public int hashCode() {
        T t2 = this.kq;
        int iHashCode = t2 == null ? 0 : t2.hashCode();
        T t3 = this.oq;
        return iHashCode ^ (t3 != null ? t3.hashCode() : 0);
    }

    public void kq(T t2, T t3) {
        this.kq = t2;
        this.oq = t3;
    }

    public String toString() {
        return "Pair{" + this.kq + " " + this.oq + "}";
    }
}
