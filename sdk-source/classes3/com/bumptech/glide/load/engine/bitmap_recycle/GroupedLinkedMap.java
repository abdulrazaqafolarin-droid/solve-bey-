package com.bumptech.glide.load.engine.bitmap_recycle;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class GroupedLinkedMap<K extends Poolable, V> {
    public final LinkedEntry<K, V> a = new LinkedEntry<>();
    public final Map<K, LinkedEntry<K, V>> b = new HashMap();

    public static class LinkedEntry<K, V> {
        public final K a;
        public List<V> b;
        public LinkedEntry<K, V> c;
        public LinkedEntry<K, V> d;

        public LinkedEntry() {
            this(null);
        }

        public void a(V v2) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            this.b.add(v2);
        }

        @Nullable
        public V b() {
            int iC = c();
            if (iC > 0) {
                return this.b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List<V> list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public LinkedEntry(K k) {
            this.d = this;
            this.c = this;
            this.a = k;
        }
    }

    public static <K, V> void e(LinkedEntry<K, V> linkedEntry) {
        LinkedEntry<K, V> linkedEntry2 = linkedEntry.d;
        linkedEntry2.c = linkedEntry.c;
        linkedEntry.c.d = linkedEntry2;
    }

    public static <K, V> void g(LinkedEntry<K, V> linkedEntry) {
        linkedEntry.c.d = linkedEntry;
        linkedEntry.d.c = linkedEntry;
    }

    @Nullable
    public V a(K k) {
        LinkedEntry<K, V> linkedEntry = this.b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            this.b.put(k, linkedEntry);
        } else {
            k.a();
        }
        b(linkedEntry);
        return linkedEntry.b();
    }

    public final void b(LinkedEntry<K, V> linkedEntry) {
        e(linkedEntry);
        LinkedEntry<K, V> linkedEntry2 = this.a;
        linkedEntry.d = linkedEntry2;
        linkedEntry.c = linkedEntry2.c;
        g(linkedEntry);
    }

    public final void c(LinkedEntry<K, V> linkedEntry) {
        e(linkedEntry);
        LinkedEntry<K, V> linkedEntry2 = this.a;
        linkedEntry.d = linkedEntry2.d;
        linkedEntry.c = linkedEntry2;
        g(linkedEntry);
    }

    public void d(K k, V v2) {
        LinkedEntry<K, V> linkedEntry = this.b.get(k);
        if (linkedEntry == null) {
            linkedEntry = new LinkedEntry<>(k);
            c(linkedEntry);
            this.b.put(k, linkedEntry);
        } else {
            k.a();
        }
        linkedEntry.a(v2);
    }

    @Nullable
    public V f() {
        for (LinkedEntry linkedEntry = this.a.d; !linkedEntry.equals(this.a); linkedEntry = linkedEntry.d) {
            V v2 = (V) linkedEntry.b();
            if (v2 != null) {
                return v2;
            }
            e(linkedEntry);
            this.b.remove(linkedEntry.a);
            ((Poolable) linkedEntry.a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        LinkedEntry linkedEntry = this.a.c;
        boolean z2 = false;
        while (!linkedEntry.equals(this.a)) {
            sb.append('{');
            sb.append(linkedEntry.a);
            sb.append(':');
            sb.append(linkedEntry.c());
            sb.append("}, ");
            linkedEntry = linkedEntry.c;
            z2 = true;
        }
        if (z2) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
