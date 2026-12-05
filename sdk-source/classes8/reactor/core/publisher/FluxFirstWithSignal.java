package reactor.core.publisher;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxFirstWithSignal<T> extends Flux<T> implements SourceProducer<T> {
    public final Publisher<? extends T>[] g;
    public final Iterable<? extends Publisher<? extends T>> h;

    public static final class FirstEmittingSubscriber<T> extends Operators.DeferredSubscription implements InnerOperator<T, T> {
        public final RaceCoordinator<T> d;
        public final CoreSubscriber<? super T> e;
        public final int f;
        public boolean g;

        public FirstEmittingSubscriber(CoreSubscriber<? super T> coreSubscriber, RaceCoordinator<T> raceCoordinator, int i) {
            this.e = coreSubscriber;
            this.d = raceCoordinator;
            this.f = i;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.e;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                this.e.onComplete();
            } else if (this.d.u(this.f)) {
                this.g = true;
                this.e.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                this.e.onError(th);
            } else if (this.d.u(this.f)) {
                this.g = true;
                this.e.onError(th);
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
                return Boolean.valueOf(this.d.b);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public static final class RaceCoordinator<T> implements Subscription, Scannable {
        public static final AtomicIntegerFieldUpdater<RaceCoordinator> d = AtomicIntegerFieldUpdater.newUpdater(RaceCoordinator.class, "c");
        public final FirstEmittingSubscriber<T>[] a;
        public volatile boolean b;
        public volatile int c = Queues.CAPACITY_UNSURE;

        public RaceCoordinator(int i) {
            this.a = new FirstEmittingSubscriber[i];
        }

        public void b(Publisher<? extends T>[] publisherArr, int i, CoreSubscriber<? super T> coreSubscriber) {
            FirstEmittingSubscriber<T>[] firstEmittingSubscriberArr = this.a;
            for (int i2 = 0; i2 < i; i2++) {
                firstEmittingSubscriberArr[i2] = new FirstEmittingSubscriber<>(coreSubscriber, this, i2);
            }
            coreSubscriber.onSubscribe(this);
            for (int i3 = 0; i3 < i && !this.b && this.c == Integer.MIN_VALUE; i3++) {
                Publisher<? extends T> publisher = publisherArr[i3];
                if (publisher == null) {
                    if (d.compareAndSet(this, Queues.CAPACITY_UNSURE, -1)) {
                        coreSubscriber.onError(new NullPointerException("The " + i3 + " th Publisher source is null"));
                        return;
                    }
                    return;
                }
                publisher.subscribe(firstEmittingSubscriberArr[i3]);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.b) {
                return;
            }
            this.b = true;
            int i = this.c;
            if (i >= 0) {
                this.a[i].cancel();
                return;
            }
            for (FirstEmittingSubscriber<T> firstEmittingSubscriber : this.a) {
                firstEmittingSubscriber.cancel();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.a);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                int i = this.c;
                if (i >= 0) {
                    this.a[i].request(j);
                    return;
                }
                for (FirstEmittingSubscriber<T> firstEmittingSubscriber : this.a) {
                    firstEmittingSubscriber.request(j);
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b);
            }
            return null;
        }

        public boolean u(int i) {
            if (this.c != Integer.MIN_VALUE || !d.compareAndSet(this, Queues.CAPACITY_UNSURE, i)) {
                return false;
            }
            FirstEmittingSubscriber<T>[] firstEmittingSubscriberArr = this.a;
            int length = firstEmittingSubscriberArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != i) {
                    firstEmittingSubscriberArr[i2].cancel();
                }
            }
            return true;
        }
    }

    @SafeVarargs
    public FluxFirstWithSignal(Publisher<? extends T>... publisherArr) {
        Objects.requireNonNull(publisherArr, "array");
        this.g = publisherArr;
        this.h = null;
    }

    @Nullable
    public FluxFirstWithSignal<T> O1(Publisher<? extends T> publisher) {
        Publisher<? extends T>[] publisherArr = this.g;
        if (publisherArr == null) {
            return null;
        }
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        return new FluxFirstWithSignal<>(publisherArr2);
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
            new RaceCoordinator(length).b(publisherArr, length, coreSubscriber);
            return;
        }
        Publisher<? extends T> publisher2 = publisherArr[0];
        if (publisher2 == null) {
            Operators.error(coreSubscriber, new NullPointerException("The single source Publisher is null"));
        } else {
            publisher2.subscribe(coreSubscriber);
        }
    }

    public FluxFirstWithSignal(Iterable<? extends Publisher<? extends T>> iterable) {
        this.g = null;
        Objects.requireNonNull(iterable);
        this.h = iterable;
    }
}
