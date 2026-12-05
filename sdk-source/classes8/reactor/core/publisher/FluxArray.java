package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxArray<T> extends Flux<T> implements Fuseable, SourceProducer<T> {
    public final T[] g;

    public static final class ArrayConditionalSubscription<T> implements InnerProducer<T>, Fuseable.SynchronousSubscription<T> {
        public static final AtomicLongFieldUpdater<ArrayConditionalSubscription> f = AtomicLongFieldUpdater.newUpdater(ArrayConditionalSubscription.class, "e");
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final T[] b;
        public int c;
        public volatile boolean d;
        public volatile long e;

        public ArrayConditionalSubscription(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, T[] tArr) {
            this.a = conditionalSubscriber;
            this.b = tArr;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            T[] tArr = this.b;
            int length = tArr.length;
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            for (int i = this.c; i != length; i++) {
                if (this.d) {
                    return;
                }
                T t = tArr[i];
                if (t == null) {
                    conditionalSubscriber.onError(new NullPointerException("The " + i + "th array element was null"));
                    return;
                }
                conditionalSubscriber.onNext(t);
            }
            if (this.d) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d = true;
        }

        @Override // java.util.Collection
        public void clear() {
            this.c = this.b.length;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c == this.b.length;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            T t = tArr[i];
            Objects.requireNonNull(t, "Array returned null value");
            this.c = i + 1;
            return t;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(f, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    b();
                } else {
                    u(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(isEmpty());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(this.e) : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.b.length - this.c;
        }

        public void u(long j) {
            T[] tArr = this.b;
            int length = tArr.length;
            Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
            int i = this.c;
            do {
                int i2 = 0;
                while (!this.d) {
                    while (i != length && i2 != j) {
                        T t = tArr[i];
                        if (t == null) {
                            conditionalSubscriber.onError(new NullPointerException("The " + i + "th array element was null"));
                            return;
                        }
                        boolean zTryOnNext = conditionalSubscriber.tryOnNext(t);
                        if (this.d) {
                            return;
                        }
                        i++;
                        if (zTryOnNext) {
                            i2++;
                        }
                    }
                    if (i == length) {
                        conditionalSubscriber.onComplete();
                        return;
                    }
                    j = this.e;
                    if (j == i2) {
                        this.c = i;
                        j = f.addAndGet(this, -i2);
                    }
                }
                return;
            } while (j != 0);
        }
    }

    public static final class ArraySubscription<T> implements InnerProducer<T>, Fuseable.SynchronousSubscription<T> {
        public static final AtomicLongFieldUpdater<ArraySubscription> f = AtomicLongFieldUpdater.newUpdater(ArraySubscription.class, "e");
        public final CoreSubscriber<? super T> a;
        public final T[] b;
        public int c;
        public volatile boolean d;
        public volatile long e;

        public ArraySubscription(CoreSubscriber<? super T> coreSubscriber, T[] tArr) {
            this.a = coreSubscriber;
            this.b = tArr;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            T[] tArr = this.b;
            int length = tArr.length;
            CoreSubscriber<? super T> coreSubscriber = this.a;
            for (int i = this.c; i != length; i++) {
                if (this.d) {
                    return;
                }
                T t = tArr[i];
                if (t == null) {
                    coreSubscriber.onError(new NullPointerException("The " + i + "th array element was null"));
                    return;
                }
                coreSubscriber.onNext(t);
            }
            if (this.d) {
                return;
            }
            coreSubscriber.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d = true;
        }

        @Override // java.util.Collection
        public void clear() {
            this.c = this.b.length;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.c == this.b.length;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            int i = this.c;
            T[] tArr = this.b;
            if (i == tArr.length) {
                return null;
            }
            T t = tArr[i];
            Objects.requireNonNull(t);
            this.c = i + 1;
            return t;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(f, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    b();
                } else {
                    u(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(isEmpty());
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(size());
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(this.e) : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.b.length - this.c;
        }

        public void u(long j) {
            T[] tArr = this.b;
            int length = tArr.length;
            CoreSubscriber<? super T> coreSubscriber = this.a;
            int i = this.c;
            do {
                int i2 = 0;
                while (!this.d) {
                    while (i != length && i2 != j) {
                        T t = tArr[i];
                        if (t == null) {
                            coreSubscriber.onError(new NullPointerException("The " + i + "th array element was null"));
                            return;
                        }
                        coreSubscriber.onNext(t);
                        if (this.d) {
                            return;
                        }
                        i++;
                        i2++;
                    }
                    if (i == length) {
                        coreSubscriber.onComplete();
                        return;
                    }
                    j = this.e;
                    if (j == i2) {
                        this.c = i;
                        j = f.addAndGet(this, -i2);
                    }
                }
                return;
            } while (j != 0);
        }
    }

    @SafeVarargs
    public FluxArray(T... tArr) {
        Objects.requireNonNull(tArr, "array");
        this.g = tArr;
    }

    public static <T> void O1(CoreSubscriber<? super T> coreSubscriber, T[] tArr) {
        if (tArr.length == 0) {
            Operators.complete(coreSubscriber);
        } else if (coreSubscriber instanceof Fuseable.ConditionalSubscriber) {
            coreSubscriber.onSubscribe(new ArrayConditionalSubscription((Fuseable.ConditionalSubscriber) coreSubscriber, tArr));
        } else {
            coreSubscriber.onSubscribe(new ArraySubscription(coreSubscriber, tArr));
        }
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(this.g.length);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        O1(coreSubscriber, this.g);
    }
}
