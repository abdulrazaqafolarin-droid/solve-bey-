package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> a = new Comparator<Comparable>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> comparator;
    private LinkedHashTreeMap<K, V>.EntrySet entrySet;
    final Node<K, V> header;
    private LinkedHashTreeMap<K, V>.KeySet keySet;
    int modCount;
    int size;
    Node<K, V>[] table;
    int threshold;

    public static final class AvlBuilder<K, V> {
        public Node<K, V> a;
        public int b;
        public int c;
        public int d;

        public void a(Node<K, V> node) {
            node.c = null;
            node.a = null;
            node.b = null;
            node.f611i = 1;
            int i2 = this.b;
            if (i2 > 0) {
                int i3 = this.d;
                if ((i3 & 1) == 0) {
                    this.d = i3 + 1;
                    this.b = i2 - 1;
                    this.c++;
                }
            }
            node.a = this.a;
            this.a = node;
            int i4 = this.d;
            int i5 = i4 + 1;
            this.d = i5;
            int i6 = this.b;
            if (i6 > 0 && (i5 & 1) == 0) {
                this.d = i4 + 2;
                this.b = i6 - 1;
                this.c++;
            }
            int i7 = 4;
            while (true) {
                int i8 = i7 - 1;
                if ((this.d & i8) != i8) {
                    return;
                }
                int i9 = this.c;
                if (i9 == 0) {
                    Node<K, V> node2 = this.a;
                    Node<K, V> node3 = node2.a;
                    Node<K, V> node4 = node3.a;
                    node3.a = node4.a;
                    this.a = node3;
                    node3.b = node4;
                    node3.c = node2;
                    node3.f611i = node2.f611i + 1;
                    node4.a = node3;
                    node2.a = node3;
                } else if (i9 == 1) {
                    Node<K, V> node5 = this.a;
                    Node<K, V> node6 = node5.a;
                    this.a = node6;
                    node6.c = node5;
                    node6.f611i = node5.f611i + 1;
                    node5.a = node6;
                    this.c = 0;
                } else if (i9 == 2) {
                    this.c = 0;
                }
                i7 *= 2;
            }
        }

        public void b(int i2) {
            this.b = ((Integer.highestOneBit(i2) * 2) - 1) - i2;
            this.d = 0;
            this.c = 0;
            this.a = null;
        }

        public Node<K, V> c() {
            Node<K, V> node = this.a;
            if (node.a == null) {
                return node;
            }
            throw new IllegalStateException();
        }
    }

    public static class AvlIterator<K, V> {
        public Node<K, V> a;

        public Node<K, V> a() {
            Node<K, V> node = this.a;
            if (node == null) {
                return null;
            }
            Node<K, V> node2 = node.a;
            node.a = null;
            Node<K, V> node3 = node.c;
            while (true) {
                Node<K, V> node4 = node2;
                node2 = node3;
                if (node2 == null) {
                    this.a = node4;
                    return node;
                }
                node2.a = node4;
                node3 = node2.b;
            }
        }

        public void b(Node<K, V> node) {
            Node<K, V> node2 = null;
            while (node != null) {
                node.a = node2;
                node2 = node;
                node = node.b;
            }
            this.a = node2;
        }
    }

    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && LinkedHashTreeMap.this.h((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Map.Entry<K, V>>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.EntrySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return a();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Node<K, V> nodeH;
            if (!(obj instanceof Map.Entry) || (nodeH = LinkedHashTreeMap.this.h((Map.Entry) obj)) == null) {
                return false;
            }
            LinkedHashTreeMap.this.l(nodeH, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public final class KeySet extends AbstractSet<K> {
        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            LinkedHashTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedHashTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>() { // from class: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.KeySet.1
                {
                    LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return a().f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return LinkedHashTreeMap.this.n(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashTreeMap.this.size;
        }
    }

    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public Node<K, V> a;
        public Node<K, V> b = null;
        public int c;

        public LinkedTreeMapIterator() {
            this.a = LinkedHashTreeMap.this.header.d;
            this.c = LinkedHashTreeMap.this.modCount;
        }

        public final Node<K, V> a() {
            Node<K, V> node = this.a;
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            if (node == linkedHashTreeMap.header) {
                throw new NoSuchElementException();
            }
            if (linkedHashTreeMap.modCount != this.c) {
                throw new ConcurrentModificationException();
            }
            this.a = node.d;
            this.b = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a != LinkedHashTreeMap.this.header;
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node<K, V> node = this.b;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap.this.l(node, true);
            this.b = null;
            this.c = LinkedHashTreeMap.this.modCount;
        }
    }

    public LinkedHashTreeMap() {
        this(null);
    }

    public static <K, V> Node<K, V>[] e(Node<K, V>[] nodeArr) {
        int length = nodeArr.length;
        Node<K, V>[] nodeArr2 = new Node[length * 2];
        AvlIterator avlIterator = new AvlIterator();
        AvlBuilder avlBuilder = new AvlBuilder();
        AvlBuilder avlBuilder2 = new AvlBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            Node<K, V> node = nodeArr[i2];
            if (node != null) {
                avlIterator.b(node);
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Node<K, V> nodeA = avlIterator.a();
                    if (nodeA == null) {
                        break;
                    }
                    if ((nodeA.f609g & length) == 0) {
                        i3++;
                    } else {
                        i4++;
                    }
                }
                avlBuilder.b(i3);
                avlBuilder2.b(i4);
                avlIterator.b(node);
                while (true) {
                    Node<K, V> nodeA2 = avlIterator.a();
                    if (nodeA2 == null) {
                        break;
                    }
                    if ((nodeA2.f609g & length) == 0) {
                        avlBuilder.a(nodeA2);
                    } else {
                        avlBuilder2.a(nodeA2);
                    }
                }
                nodeArr2[i2] = i3 > 0 ? avlBuilder.c() : null;
                nodeArr2[i2 + length] = i4 > 0 ? avlBuilder2.c() : null;
            }
        }
        return nodeArr2;
    }

    public static int r(int i2) {
        int i3 = i2 ^ ((i2 >>> 20) ^ (i2 >>> 12));
        return (i3 >>> 4) ^ ((i3 >>> 7) ^ i3);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.table, (Object) null);
        this.size = 0;
        this.modCount++;
        Node<K, V> node = this.header;
        Node<K, V> node2 = node.d;
        while (node2 != node) {
            Node<K, V> node3 = node2.d;
            node2.e = null;
            node2.d = null;
            node2 = node3;
        }
        node.e = node;
        node.d = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return i(obj) != null;
    }

    public final void d() {
        Node<K, V>[] nodeArrE = e(this.table);
        this.table = nodeArrE;
        this.threshold = (nodeArrE.length / 2) + (nodeArrE.length / 4);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        LinkedHashTreeMap<K, V>.EntrySet entrySet = this.entrySet;
        if (entrySet != null) {
            return entrySet;
        }
        LinkedHashTreeMap<K, V>.EntrySet entrySet2 = new EntrySet();
        this.entrySet = entrySet2;
        return entrySet2;
    }

    public final boolean f(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public Node<K, V> g(K k2, boolean z) {
        int iCompareTo;
        Node<K, V> node;
        Comparator<? super K> comparator = this.comparator;
        Node<K, V>[] nodeArr = this.table;
        int iR = r(k2.hashCode());
        int length = (nodeArr.length - 1) & iR;
        Node<K, V> node2 = nodeArr[length];
        if (node2 != null) {
            Comparable comparable = comparator == a ? (Comparable) k2 : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(node2.f) : comparator.compare(k2, node2.f);
                if (iCompareTo == 0) {
                    return node2;
                }
                Node<K, V> node3 = iCompareTo < 0 ? node2.b : node2.c;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            iCompareTo = 0;
        }
        Node<K, V> node4 = node2;
        int i2 = iCompareTo;
        if (!z) {
            return null;
        }
        Node<K, V> node5 = this.header;
        if (node4 != null) {
            node = new Node<>(node4, k2, iR, node5, node5.e);
            if (i2 < 0) {
                node4.b = node;
            } else {
                node4.c = node;
            }
            j(node4, true);
        } else {
            if (comparator == a && !(k2 instanceof Comparable)) {
                throw new ClassCastException(k2.getClass().getName() + " is not Comparable");
            }
            node = new Node<>(node4, k2, iR, node5, node5.e);
            nodeArr[length] = node;
        }
        int i3 = this.size;
        this.size = i3 + 1;
        if (i3 > this.threshold) {
            d();
        }
        this.modCount++;
        return node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Node<K, V> nodeI = i(obj);
        if (nodeI != null) {
            return nodeI.f610h;
        }
        return null;
    }

    public Node<K, V> h(Map.Entry<?, ?> entry) {
        Node<K, V> nodeI = i(entry.getKey());
        if (nodeI == null || !f(nodeI.f610h, entry.getValue())) {
            return null;
        }
        return nodeI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Node<K, V> i(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return g(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public final void j(Node<K, V> node, boolean z) {
        while (node != null) {
            Node<K, V> node2 = node.b;
            Node<K, V> node3 = node.c;
            int i2 = node2 != null ? node2.f611i : 0;
            int i3 = node3 != null ? node3.f611i : 0;
            int i4 = i2 - i3;
            if (i4 == -2) {
                Node<K, V> node4 = node3.b;
                Node<K, V> node5 = node3.c;
                int i5 = (node4 != null ? node4.f611i : 0) - (node5 != null ? node5.f611i : 0);
                if (i5 == -1 || (i5 == 0 && !z)) {
                    p(node);
                } else {
                    q(node3);
                    p(node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 2) {
                Node<K, V> node6 = node2.b;
                Node<K, V> node7 = node2.c;
                int i6 = (node6 != null ? node6.f611i : 0) - (node7 != null ? node7.f611i : 0);
                if (i6 == 1 || (i6 == 0 && !z)) {
                    q(node);
                } else {
                    p(node2);
                    q(node);
                }
                if (z) {
                    return;
                }
            } else if (i4 == 0) {
                node.f611i = i2 + 1;
                if (z) {
                    return;
                }
            } else {
                node.f611i = Math.max(i2, i3) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.a;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        LinkedHashTreeMap<K, V>.KeySet keySet = this.keySet;
        if (keySet != null) {
            return keySet;
        }
        LinkedHashTreeMap<K, V>.KeySet keySet2 = new KeySet();
        this.keySet = keySet2;
        return keySet2;
    }

    public void l(Node<K, V> node, boolean z) {
        int i2;
        if (z) {
            Node<K, V> node2 = node.e;
            node2.d = node.d;
            node.d.e = node2;
            node.e = null;
            node.d = null;
        }
        Node<K, V> node3 = node.b;
        Node<K, V> node4 = node.c;
        Node<K, V> node5 = node.a;
        int i3 = 0;
        if (node3 == null || node4 == null) {
            if (node3 != null) {
                o(node, node3);
                node.b = null;
            } else if (node4 != null) {
                o(node, node4);
                node.c = null;
            } else {
                o(node, null);
            }
            j(node5, false);
            this.size--;
            this.modCount++;
            return;
        }
        Node<K, V> nodeB = node3.f611i > node4.f611i ? node3.b() : node4.a();
        l(nodeB, false);
        Node<K, V> node6 = node.b;
        if (node6 != null) {
            i2 = node6.f611i;
            nodeB.b = node6;
            node6.a = nodeB;
            node.b = null;
        } else {
            i2 = 0;
        }
        Node<K, V> node7 = node.c;
        if (node7 != null) {
            i3 = node7.f611i;
            nodeB.c = node7;
            node7.a = nodeB;
            node.c = null;
        }
        nodeB.f611i = Math.max(i2, i3) + 1;
        o(node, nodeB);
    }

    public Node<K, V> n(Object obj) {
        Node<K, V> nodeI = i(obj);
        if (nodeI != null) {
            l(nodeI, true);
        }
        return nodeI;
    }

    public final void o(Node<K, V> node, Node<K, V> node2) {
        Node<K, V> node3 = node.a;
        node.a = null;
        if (node2 != null) {
            node2.a = node3;
        }
        if (node3 == null) {
            int i2 = node.f609g;
            Node<K, V>[] nodeArr = this.table;
            nodeArr[i2 & (nodeArr.length - 1)] = node2;
        } else if (node3.b == node) {
            node3.b = node2;
        } else {
            node3.c = node2;
        }
    }

    public final void p(Node<K, V> node) {
        Node<K, V> node2 = node.b;
        Node<K, V> node3 = node.c;
        Node<K, V> node4 = node3.b;
        Node<K, V> node5 = node3.c;
        node.c = node4;
        if (node4 != null) {
            node4.a = node;
        }
        o(node, node3);
        node3.b = node;
        node.a = node3;
        int iMax = Math.max(node2 != null ? node2.f611i : 0, node4 != null ? node4.f611i : 0) + 1;
        node.f611i = iMax;
        node3.f611i = Math.max(iMax, node5 != null ? node5.f611i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k2, V v) {
        if (k2 == null) {
            throw new NullPointerException("key == null");
        }
        Node<K, V> nodeG = g(k2, true);
        V v2 = nodeG.f610h;
        nodeG.f610h = v;
        return v2;
    }

    public final void q(Node<K, V> node) {
        Node<K, V> node2 = node.b;
        Node<K, V> node3 = node.c;
        Node<K, V> node4 = node2.b;
        Node<K, V> node5 = node2.c;
        node.b = node5;
        if (node5 != null) {
            node5.a = node;
        }
        o(node, node2);
        node2.c = node;
        node.a = node2;
        int iMax = Math.max(node3 != null ? node3.f611i : 0, node5 != null ? node5.f611i : 0) + 1;
        node.f611i = iMax;
        node2.f611i = Math.max(iMax, node4 != null ? node4.f611i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Node<K, V> nodeN = n(obj);
        if (nodeN != null) {
            return nodeN.f610h;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    public LinkedHashTreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator == null ? a : comparator;
        this.header = new Node<>();
        Node<K, V>[] nodeArr = new Node[16];
        this.table = nodeArr;
        this.threshold = (nodeArr.length / 2) + (nodeArr.length / 4);
    }

    public static final class Node<K, V> implements Map.Entry<K, V> {
        public Node<K, V> a;
        public Node<K, V> b;
        public Node<K, V> c;
        public Node<K, V> d;
        public Node<K, V> e;
        public final K f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f609g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public V f610h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f611i;

        public Node() {
            this.f = null;
            this.f609g = -1;
            this.e = this;
            this.d = this;
        }

        public Node<K, V> a() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.b; node2 != null; node2 = node2.b) {
                node = node2;
            }
            return node;
        }

        public Node<K, V> b() {
            Node<K, V> node = this;
            for (Node<K, V> node2 = this.c; node2 != null; node2 = node2.c) {
                node = node2;
            }
            return node;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k2 = this.f;
            if (k2 == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k2.equals(entry.getKey())) {
                return false;
            }
            V v = this.f610h;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f610h;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k2 = this.f;
            int iHashCode = k2 == null ? 0 : k2.hashCode();
            V v = this.f610h;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.f610h;
            this.f610h = v;
            return v2;
        }

        public String toString() {
            return this.f + "=" + this.f610h;
        }

        public Node(Node<K, V> node, K k2, int i2, Node<K, V> node2, Node<K, V> node3) {
            this.a = node;
            this.f = k2;
            this.f609g = i2;
            this.f611i = 1;
            this.d = node2;
            this.e = node3;
            node3.d = this;
            node2.e = this;
        }
    }
}
