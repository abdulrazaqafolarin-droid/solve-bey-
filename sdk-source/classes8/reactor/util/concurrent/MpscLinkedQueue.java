package reactor.util.concurrent;

import java.util.AbstractQueue;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiPredicate;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MpscLinkedQueue<E> extends AbstractQueue<E> implements BiPredicate<E, E> {
    public static final AtomicReferenceFieldUpdater<MpscLinkedQueue, LinkedQueueNode> c = AtomicReferenceFieldUpdater.newUpdater(MpscLinkedQueue.class, LinkedQueueNode.class, "a");
    public static final AtomicReferenceFieldUpdater<MpscLinkedQueue, LinkedQueueNode> d = AtomicReferenceFieldUpdater.newUpdater(MpscLinkedQueue.class, LinkedQueueNode.class, "b");
    public volatile LinkedQueueNode<E> a;
    public volatile LinkedQueueNode<E> b;

    public static final class LinkedQueueNode<E> {
        public static final AtomicReferenceFieldUpdater<LinkedQueueNode, LinkedQueueNode> c = AtomicReferenceFieldUpdater.newUpdater(LinkedQueueNode.class, LinkedQueueNode.class, "a");
        public volatile LinkedQueueNode<E> a;
        public E b;

        public LinkedQueueNode() {
            this(null);
        }

        @Nullable
        public E a() {
            E eB = b();
            e(null);
            return eB;
        }

        @Nullable
        public E b() {
            return this.b;
        }

        @Nullable
        public LinkedQueueNode<E> c() {
            return this.a;
        }

        public void d(@Nullable LinkedQueueNode<E> linkedQueueNode) {
            c.lazySet(this, linkedQueueNode);
        }

        public void e(@Nullable E e) {
            this.b = e;
        }

        public LinkedQueueNode(@Nullable E e) {
            e(e);
        }
    }

    public MpscLinkedQueue() {
        LinkedQueueNode linkedQueueNode = new LinkedQueueNode();
        d.lazySet(this, linkedQueueNode);
        c.getAndSet(this, linkedQueueNode);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.b == this.a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Queue
    public final boolean offer(E e) {
        Objects.requireNonNull(e, "The offered value 'e' must be non-null");
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e);
        c.getAndSet(this, linkedQueueNode).d(linkedQueueNode);
        return true;
    }

    @Override // java.util.Queue
    @Nullable
    public E peek() {
        LinkedQueueNode<E> linkedQueueNodeC;
        LinkedQueueNode<E> linkedQueueNode = this.b;
        LinkedQueueNode<E> linkedQueueNodeC2 = linkedQueueNode.c();
        if (linkedQueueNodeC2 != null) {
            return linkedQueueNodeC2.b();
        }
        if (linkedQueueNode == this.a) {
            return null;
        }
        do {
            linkedQueueNodeC = linkedQueueNode.c();
        } while (linkedQueueNodeC == null);
        return linkedQueueNodeC.b();
    }

    @Override // java.util.Queue
    @Nullable
    public E poll() {
        LinkedQueueNode<E> linkedQueueNodeC;
        LinkedQueueNode<E> linkedQueueNode = this.b;
        LinkedQueueNode<E> linkedQueueNodeC2 = linkedQueueNode.c();
        if (linkedQueueNodeC2 != null) {
            E eA = linkedQueueNodeC2.a();
            linkedQueueNode.d(linkedQueueNode);
            d.lazySet(this, linkedQueueNodeC2);
            return eA;
        }
        if (linkedQueueNode == this.a) {
            return null;
        }
        do {
            linkedQueueNodeC = linkedQueueNode.c();
        } while (linkedQueueNodeC == null);
        E eA2 = linkedQueueNodeC.a();
        linkedQueueNode.d(linkedQueueNode);
        d.lazySet(this, linkedQueueNodeC);
        return eA2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        LinkedQueueNode<E> linkedQueueNode = this.b;
        LinkedQueueNode<E> linkedQueueNode2 = this.a;
        int i = 0;
        while (linkedQueueNode != linkedQueueNode2 && linkedQueueNode != null && i < Integer.MAX_VALUE) {
            LinkedQueueNode<E> linkedQueueNodeC = linkedQueueNode.c();
            if (linkedQueueNodeC == linkedQueueNode) {
                return i;
            }
            i++;
            linkedQueueNode = linkedQueueNodeC;
        }
        return i;
    }

    @Override // java.util.function.BiPredicate
    public boolean test(E e, E e3) {
        Objects.requireNonNull(e, "The offered value 'e1' must be non-null");
        Objects.requireNonNull(e3, "The offered value 'e2' must be non-null");
        LinkedQueueNode<E> linkedQueueNode = new LinkedQueueNode<>(e);
        LinkedQueueNode<E> linkedQueueNode2 = new LinkedQueueNode<>(e3);
        LinkedQueueNode andSet = c.getAndSet(this, linkedQueueNode2);
        linkedQueueNode.d(linkedQueueNode2);
        andSet.d(linkedQueueNode);
        return true;
    }
}
