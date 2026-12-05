package reactor.core.publisher;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxFirstWithValue<T> extends Flux<T> implements SourceProducer<T> {
    public final Publisher<? extends T>[] g;
    public final Iterable<? extends Publisher<? extends T>> h;

    public static final class FirstValuesEmittingSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T> {
        public final RaceValuesCoordinator<T> d;
        public final CoreSubscriber<? super T> e;
        public final int f;
        public boolean g;

        public FirstValuesEmittingSubscriber(CoreSubscriber<? super T> coreSubscriber, RaceValuesCoordinator<T> raceValuesCoordinator, int i) {
            this.e = coreSubscriber;
            this.d = raceValuesCoordinator;
            this.f = i;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.e;
        }

        public void b(Throwable th) {
            RaceValuesCoordinator<T> raceValuesCoordinator = this.d;
            raceValuesCoordinator.b[this.f] = th;
            if (RaceValuesCoordinator.g.incrementAndGet(raceValuesCoordinator) == this.d.a.length) {
                NoSuchElementException noSuchElementException = new NoSuchElementException("All sources completed with error or without values");
                noSuchElementException.initCause(Exceptions.multiple(this.d.b));
                this.e.onError(noSuchElementException);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                this.e.onComplete();
                return;
            }
            b(new NoSuchElementException("source at index " + this.f + " completed empty"));
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                this.e.onError(th);
            } else {
                b(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g) {
                this.e.onNext(t);
            } else if (this.d.u(this.f)) {
                this.g = true;
                this.e.onNext(t);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            set(subscription);
        }

        @Override // reactor.core.publisher.Operators.DeferredSubscription, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d.c);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class RaceValuesCoordinator<T> implements Subscription, Scannable {
        public static final AtomicIntegerFieldUpdater<RaceValuesCoordinator> f = AtomicIntegerFieldUpdater.newUpdater(RaceValuesCoordinator.class, "d");
        public static final AtomicIntegerFieldUpdater<RaceValuesCoordinator> g = AtomicIntegerFieldUpdater.newUpdater(RaceValuesCoordinator.class, "e");
        public final FirstValuesEmittingSubscriber<T>[] a;
        public final Throwable[] b;
        public volatile boolean c;
        public volatile int d = Queues.CAPACITY_UNSURE;
        public volatile int e;

        public RaceValuesCoordinator(int i) {
            this.a = new FirstValuesEmittingSubscriber[i];
            this.b = new Throwable[i];
        }

        public void b(Publisher<? extends T>[] publisherArr, int i, CoreSubscriber<? super T> coreSubscriber) {
            for (int i2 = 0; i2 < i; i2++) {
                this.a[i2] = new FirstValuesEmittingSubscriber<>(coreSubscriber, this, i2);
            }
            coreSubscriber.onSubscribe(this);
            for (int i3 = 0; i3 < i && !this.c && this.d == Integer.MIN_VALUE; i3++) {
                Publisher<? extends T> publisher = publisherArr[i3];
                if (publisher == null) {
                    coreSubscriber.onError(new NullPointerException("The " + i3 + " th Publisher source is null"));
                    return;
                }
                publisher.subscribe(this.a[i3]);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.c) {
                return;
            }
            this.c = true;
            int i = this.d;
            if (i >= 0) {
                this.a[i].cancel();
                return;
            }
            for (FirstValuesEmittingSubscriber<T> firstValuesEmittingSubscriber : this.a) {
                firstValuesEmittingSubscriber.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                int i = this.d;
                if (i >= 0) {
                    this.a[i].request(j);
                    return;
                }
                for (FirstValuesEmittingSubscriber<T> firstValuesEmittingSubscriber : this.a) {
                    firstValuesEmittingSubscriber.request(j);
                }
            }
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c);
            }
            return null;
        }

        public boolean u(int i) {
            int i2 = 0;
            if (this.d != Integer.MIN_VALUE || !f.compareAndSet(this, Queues.CAPACITY_UNSURE, i)) {
                return false;
            }
            while (true) {
                FirstValuesEmittingSubscriber<T>[] firstValuesEmittingSubscriberArr = this.a;
                if (i2 >= firstValuesEmittingSubscriberArr.length) {
                    return true;
                }
                if (i2 != i) {
                    firstValuesEmittingSubscriberArr[i2].cancel();
                    this.b[i2] = null;
                }
                i2++;
            }
        }
    }

    public FluxFirstWithValue(Publisher<? extends T>[] publisherArr) {
        Objects.requireNonNull(publisherArr, "array");
        this.g = publisherArr;
        this.h = null;
    }

    @SafeVarargs
    @Nullable
    public final FluxFirstWithValue<T> O1(Publisher<? extends T>... publisherArr) {
        Objects.requireNonNull(publisherArr, "others");
        if (publisherArr.length == 0) {
            return this;
        }
        Publisher<? extends T>[] publisherArr2 = this.g;
        if (publisherArr2 == null) {
            return null;
        }
        int length = publisherArr2.length;
        int length2 = publisherArr.length;
        Publisher[] publisherArr3 = new Publisher[length + length2];
        System.arraycopy(publisherArr2, 0, publisherArr3, 0, length);
        System.arraycopy(publisherArr, 0, publisherArr3, length, length2);
        return new FluxFirstWithValue<>(publisherArr3);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.g;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator<? extends Publisher<? extends T>> it = this.h.iterator();
                Objects.requireNonNull(it, "The iterator returned is null");
                Iterator<? extends Publisher<? extends T>> it2 = it;
                length = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> next = it2.next();
                            Objects.requireNonNull(next, "The Publisher returned by the iterator is null");
                            Publisher<? extends T> publisher = next;
                            if (length == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = publisher;
                            length++;
                        } catch (Throwable th) {
                            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                            return;
                        }
                    } catch (Throwable th2) {
                        Operators.error(coreSubscriber, Operators.onOperatorError(th2, coreSubscriber.currentContext()));
                        return;
                    }
                }
            } catch (Throwable th3) {
                Operators.error(coreSubscriber, Operators.onOperatorError(th3, coreSubscriber.currentContext()));
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            Operators.complete(coreSubscriber);
            return;
        }
        if (length != 1) {
            new RaceValuesCoordinator(length).b(publisherArr, length, coreSubscriber);
            return;
        }
        Publisher<? extends T> publisher2 = publisherArr[0];
        if (publisher2 == null) {
            Operators.error(coreSubscriber, new NullPointerException("The single source Publisher is null"));
        } else {
            publisher2.subscribe(coreSubscriber);
        }
    }

    @SafeVarargs
    public FluxFirstWithValue(Publisher<? extends T> publisher, Publisher<? extends T>... publisherArr) {
        Objects.requireNonNull(publisher, "first");
        Objects.requireNonNull(publisherArr, "others");
        Publisher<? extends T>[] publisherArr2 = new Publisher[publisherArr.length + 1];
        publisherArr2[0] = publisher;
        System.arraycopy(publisherArr, 0, publisherArr2, 1, publisherArr.length);
        this.g = publisherArr2;
        this.h = null;
    }

    public FluxFirstWithValue(Iterable<? extends Publisher<? extends T>> iterable) {
        this.g = null;
        Objects.requireNonNull(iterable);
        this.h = iterable;
    }
}
