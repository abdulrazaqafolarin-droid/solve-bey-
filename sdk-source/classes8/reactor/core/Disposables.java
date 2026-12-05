package reactor.core;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public final class Disposables {
    public static final Disposable a = disposed();

    public static final class ListCompositeDisposable implements Disposable.Composite, Scannable {

        @Nullable
        public List<Disposable> a;
        public volatile boolean b;

        public ListCompositeDisposable() {
        }

        @Override // reactor.core.Disposable.Composite
        public boolean add(Disposable disposable) {
            Objects.requireNonNull(disposable, "d is null");
            if (!this.b) {
                synchronized (this) {
                    try {
                        if (!this.b) {
                            List linkedList = this.a;
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                                this.a = linkedList;
                            }
                            linkedList.add(disposable);
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            disposable.dispose();
            return false;
        }

        @Override // reactor.core.Disposable.Composite
        public boolean addAll(Collection<? extends Disposable> collection) {
            Objects.requireNonNull(collection, "ds is null");
            if (!this.b) {
                synchronized (this) {
                    try {
                        if (!this.b) {
                            List linkedList = this.a;
                            if (linkedList == null) {
                                linkedList = new LinkedList();
                                this.a = linkedList;
                            }
                            for (Disposable disposable : collection) {
                                Objects.requireNonNull(disposable, "d is null");
                                linkedList.add(disposable);
                            }
                            return true;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Iterator<? extends Disposable> it = collection.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            return false;
        }

        public Stream<Disposable> b() {
            List<Disposable> list = this.a;
            return list == null ? Stream.empty() : list.stream();
        }

        @Override // reactor.core.Disposable.Composite, reactor.core.Disposable
        public void dispose() {
            if (this.b) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    List<Disposable> list = this.a;
                    this.a = null;
                    u(list);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            final Class<Scannable> cls = Scannable.class;
            return b().filter(new Predicate() { // from class: reactor.core.a
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return cls.isInstance((Disposable) obj);
                }
            }).map(new Function() { // from class: reactor.core.b
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Scannable.from((Disposable) obj);
                }
            });
        }

        @Override // reactor.core.Disposable.Composite, reactor.core.Disposable
        public boolean isDisposed() {
            return this.b;
        }

        @Override // reactor.core.Disposable.Composite
        public boolean remove(Disposable disposable) {
            Objects.requireNonNull(disposable, "Disposable item is null");
            if (this.b) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.b) {
                        return false;
                    }
                    List<Disposable> list = this.a;
                    if (list != null && list.remove(disposable)) {
                        return true;
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isDisposed());
            }
            return null;
        }

        @Override // reactor.core.Disposable.Composite
        public int size() {
            List<Disposable> list = this.a;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        public void u(@Nullable List<Disposable> list) {
            if (list == null) {
                return;
            }
            Iterator<Disposable> it = list.iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                try {
                    it.next().dispose();
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
            if (arrayList != null) {
                if (arrayList.size() != 1) {
                    throw Exceptions.multiple(arrayList);
                }
                throw Exceptions.propagate((Throwable) arrayList.get(0));
            }
        }

        public ListCompositeDisposable(Disposable... disposableArr) {
            Objects.requireNonNull(disposableArr, "resources is null");
            this.a = new LinkedList();
            for (Disposable disposable : disposableArr) {
                Objects.requireNonNull(disposable, "Disposable item is null");
                this.a.add(disposable);
            }
        }

        public ListCompositeDisposable(Iterable<? extends Disposable> iterable) {
            Objects.requireNonNull(iterable, "resources is null");
            this.a = new LinkedList();
            for (Disposable disposable : iterable) {
                Objects.requireNonNull(disposable, "Disposable item is null");
                this.a.add(disposable);
            }
        }
    }

    public static final class SimpleDisposable extends AtomicBoolean implements Disposable {
        @Override // reactor.core.Disposable
        public void dispose() {
            set(true);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return get();
        }
    }

    public static final class SwapDisposable implements Disposable.Swap {
        public static final AtomicReferenceFieldUpdater<SwapDisposable, Disposable> b = AtomicReferenceFieldUpdater.newUpdater(SwapDisposable.class, Disposable.class, "a");
        public volatile Disposable a;

        @Override // java.util.function.Supplier
        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Disposable get() {
            return this.a;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
            Disposables.a(b, this);
        }

        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return Disposables.b(b.get(this));
        }

        @Override // reactor.core.Disposable.Swap
        public boolean replace(@Nullable Disposable disposable) {
            return Disposables.c(b, this, disposable);
        }

        @Override // reactor.core.Disposable.Swap
        public boolean update(@Nullable Disposable disposable) {
            return Disposables.d(b, this, disposable);
        }
    }

    public static <T> boolean a(AtomicReferenceFieldUpdater<T, Disposable> atomicReferenceFieldUpdater, T t) {
        Disposable andSet;
        Disposable disposable = atomicReferenceFieldUpdater.get(t);
        Disposable disposable2 = a;
        if (disposable == disposable2 || (andSet = atomicReferenceFieldUpdater.getAndSet(t, disposable2)) == disposable2) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean b(Disposable disposable) {
        return disposable == a;
    }

    public static <T> boolean c(AtomicReferenceFieldUpdater<T, Disposable> atomicReferenceFieldUpdater, T t, @Nullable Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = atomicReferenceFieldUpdater.get(t);
            if (disposable2 == a) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, t, disposable2, disposable));
        return true;
    }

    public static Disposable.Composite composite() {
        return new ListCompositeDisposable();
    }

    public static <T> boolean d(AtomicReferenceFieldUpdater<T, Disposable> atomicReferenceFieldUpdater, T t, @Nullable Disposable disposable) {
        Disposable disposable2;
        do {
            disposable2 = atomicReferenceFieldUpdater.get(t);
            if (disposable2 == a) {
                if (disposable == null) {
                    return false;
                }
                disposable.dispose();
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, t, disposable2, disposable));
        if (disposable2 == null) {
            return true;
        }
        disposable2.dispose();
        return true;
    }

    public static Disposable disposed() {
        return new AlwaysDisposable();
    }

    public static Disposable never() {
        return new NeverDisposable();
    }

    public static Disposable single() {
        return new SimpleDisposable();
    }

    public static Disposable.Swap swap() {
        return new SwapDisposable();
    }

    public static Disposable.Composite composite(Disposable... disposableArr) {
        return new ListCompositeDisposable(disposableArr);
    }

    public static Disposable.Composite composite(Iterable<? extends Disposable> iterable) {
        return new ListCompositeDisposable(iterable);
    }

    public static final class AlwaysDisposable implements Disposable {
        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return true;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
        }
    }

    public static final class NeverDisposable implements Disposable {
        @Override // reactor.core.Disposable
        public boolean isDisposed() {
            return false;
        }

        @Override // reactor.core.Disposable
        public void dispose() {
        }
    }
}
