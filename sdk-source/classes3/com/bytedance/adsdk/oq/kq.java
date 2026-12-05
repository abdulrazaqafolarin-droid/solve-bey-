package com.bytedance.adsdk.oq;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class kq<E> implements Collection<E>, Set<E> {
    private static Object[] csi;
    private static int rhi;
    private static Object[] rjo;
    private static int syt;
    private int[] dgq;
    Object[] kq;
    private nze<E, E> nn;
    int oq;
    private static final int[] bob = new int[0];
    private static final Object[] fou = new Object[0];

    public kq() {
        this(0);
    }

    private void fou(int i) {
        if (i == 8) {
            synchronized (kq.class) {
                Object[] objArr = rjo;
                if (objArr != null) {
                    this.kq = objArr;
                    rjo = (Object[]) objArr[0];
                    this.dgq = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    syt--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (kq.class) {
                Object[] objArr2 = csi;
                if (objArr2 != null) {
                    this.kq = objArr2;
                    csi = (Object[]) objArr2[0];
                    this.dgq = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    rhi--;
                    return;
                }
            }
        }
        this.dgq = new int[i];
        this.kq = new Object[i];
    }

    private int kq(Object obj, int i) {
        int i2 = this.oq;
        if (i2 == 0) {
            return -1;
        }
        int iKq = oq.kq(this.dgq, i2, i);
        if (iKq < 0 || obj.equals(this.kq[iKq])) {
            return iKq;
        }
        int i3 = iKq + 1;
        while (i3 < i2 && this.dgq[i3] == i) {
            if (obj.equals(this.kq[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iKq - 1; i4 >= 0 && this.dgq[i4] == i; i4--) {
            if (obj.equals(this.kq[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iKq;
        if (e == null) {
            iKq = kq();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iKq = kq(e, iHashCode);
        }
        if (iKq >= 0) {
            return false;
        }
        int i2 = ~iKq;
        int i3 = this.oq;
        int[] iArr = this.dgq;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.kq;
            fou(i4);
            int[] iArr2 = this.dgq;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.kq, 0, objArr.length);
            }
            kq(iArr, objArr, this.oq);
        }
        int i5 = this.oq;
        if (i2 < i5) {
            int[] iArr3 = this.dgq;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.kq;
            System.arraycopy(objArr2, i2, objArr2, i6, this.oq - i2);
        }
        this.dgq[i2] = i;
        this.kq[i2] = e;
        this.oq++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        kq(this.oq + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    public E bob(int i) {
        Object[] objArr = this.kq;
        E e = (E) objArr[i];
        int i2 = this.oq;
        if (i2 <= 1) {
            kq(this.dgq, objArr, i2);
            this.dgq = bob;
            this.kq = fou;
            this.oq = 0;
        } else {
            int[] iArr = this.dgq;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i3 = i2 - 1;
                this.oq = i3;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, iArr, i, i3 - i);
                    Object[] objArr2 = this.kq;
                    System.arraycopy(objArr2, i4, objArr2, i, this.oq - i);
                }
                this.kq[this.oq] = null;
            } else {
                fou(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.oq--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.dgq, 0, i);
                    System.arraycopy(objArr, 0, this.kq, 0, i);
                }
                int i5 = this.oq;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, this.dgq, i, i5 - i);
                    System.arraycopy(objArr, i6, this.kq, i, this.oq - i);
                }
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.oq;
        if (i != 0) {
            kq(this.dgq, this.kq, i);
            this.dgq = bob;
            this.kq = fou;
            this.oq = 0;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return kq(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.oq; i++) {
                try {
                    if (!set.contains(oq(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.dgq;
        int i = this.oq;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.oq <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return oq().fou().iterator();
    }

    public E oq(int i) {
        return (E) this.kq[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iKq = kq(obj);
        if (iKq < 0) {
            return false;
        }
        bob(iKq);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z2 = false;
        for (int i = this.oq - 1; i >= 0; i--) {
            if (!collection.contains(this.kq[i])) {
                bob(i);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.oq;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.oq;
        Object[] objArr = new Object[i];
        System.arraycopy(this.kq, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.oq * 14);
        sb.append('{');
        for (int i = 0; i < this.oq; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eOq = oq(i);
            if (eOq != this) {
                sb.append(eOq);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public kq(int i) {
        if (i == 0) {
            this.dgq = bob;
            this.kq = fou;
        } else {
            fou(i);
        }
        this.oq = 0;
    }

    private nze<E, E> oq() {
        if (this.nn == null) {
            this.nn = new nze<E, E>() { // from class: com.bytedance.adsdk.oq.kq.1
                @Override // com.bytedance.adsdk.oq.nze
                public void bob() {
                    kq.this.clear();
                }

                @Override // com.bytedance.adsdk.oq.nze
                public int kq() {
                    return kq.this.oq;
                }

                @Override // com.bytedance.adsdk.oq.nze
                public Map<E, E> oq() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // com.bytedance.adsdk.oq.nze
                public Object kq(int i, int i2) {
                    return kq.this.kq[i];
                }

                @Override // com.bytedance.adsdk.oq.nze
                public int kq(Object obj) {
                    return kq.this.kq(obj);
                }

                @Override // com.bytedance.adsdk.oq.nze
                public void kq(int i) {
                    kq.this.bob(i);
                }
            };
        }
        return this.nn;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.oq) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.oq));
        }
        System.arraycopy(this.kq, 0, tArr, 0, this.oq);
        int length = tArr.length;
        int i = this.oq;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    private int kq() {
        int i = this.oq;
        if (i == 0) {
            return -1;
        }
        int iKq = oq.kq(this.dgq, i, 0);
        if (iKq < 0 || this.kq[iKq] == null) {
            return iKq;
        }
        int i2 = iKq + 1;
        while (i2 < i && this.dgq[i2] == 0) {
            if (this.kq[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iKq - 1; i3 >= 0 && this.dgq[i3] == 0; i3--) {
            if (this.kq[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private static void kq(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (kq.class) {
                try {
                    if (syt < 10) {
                        objArr[0] = rjo;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        rjo = objArr;
                        syt++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (kq.class) {
                try {
                    if (rhi < 10) {
                        objArr[0] = csi;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        csi = objArr;
                        rhi++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void kq(int i) {
        int[] iArr = this.dgq;
        if (iArr.length < i) {
            Object[] objArr = this.kq;
            fou(i);
            int i2 = this.oq;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.dgq, 0, i2);
                System.arraycopy(objArr, 0, this.kq, 0, this.oq);
            }
            kq(iArr, objArr, this.oq);
        }
    }

    public int kq(Object obj) {
        return obj == null ? kq() : kq(obj, obj.hashCode());
    }
}
