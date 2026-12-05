package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxConcatArray<T> extends Flux<T> implements SourceProducer<T> {
    public static final Object i = new Object();
    public static final Object j = new Object();
    public final Publisher<? extends T>[] g;
    public final boolean h;

    public static final class ConcatArrayDelayErrorSubscriber<T> extends ThreadLocal<Object> implements InnerOperator<T, T>, SubscriptionAware {
        public static final AtomicLongFieldUpdater<ConcatArrayDelayErrorSubscriber> i = AtomicLongFieldUpdater.newUpdater(ConcatArrayDelayErrorSubscriber.class, "f");
        public static final AtomicReferenceFieldUpdater<ConcatArrayDelayErrorSubscriber, Throwable> j = AtomicReferenceFieldUpdater.newUpdater(ConcatArrayDelayErrorSubscriber.class, Throwable.class, "g");
        public final CoreSubscriber<? super T> a;
        public final Publisher<? extends T>[] b;
        public int c;
        public long d;
        public Subscription e;
        public volatile long f;
        public volatile Throwable g;
        public volatile boolean h;

        public ConcatArrayDelayErrorSubscriber(CoreSubscriber<? super T> coreSubscriber, Publisher<? extends T>[] publisherArr) {
            this.a = coreSubscriber;
            this.b = publisherArr;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // reactor.core.publisher.FluxConcatArray.SubscriptionAware
        public Subscription b() {
            return this.e;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            remove();
            this.h = true;
            if ((this.f & Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.e.cancel();
            }
            Throwable thTerminate = Exceptions.terminate(j, this);
            if (thTerminate != null) {
                Operators.onErrorDropped(thTerminate, this.a.currentContext());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (get() == FluxConcatArray.i) {
                set(FluxConcatArray.j);
                return;
            }
            Publisher<? extends T>[] publisherArr = this.b;
            do {
                set(FluxConcatArray.i);
                int i2 = this.c;
                if (i2 == publisherArr.length) {
                    remove();
                    Throwable thTerminate = Exceptions.terminate(j, this);
                    if (thTerminate == Exceptions.TERMINATED) {
                        return;
                    }
                    if (thTerminate != null) {
                        this.a.onError(thTerminate);
                        return;
                    } else {
                        this.a.onComplete();
                        return;
                    }
                }
                Publisher<? extends T> publisher = publisherArr[i2];
                if (publisher == null) {
                    remove();
                    if (this.h) {
                        return;
                    }
                    NullPointerException nullPointerException = new NullPointerException("Source Publisher at index " + i2 + " is null");
                    AtomicReferenceFieldUpdater<ConcatArrayDelayErrorSubscriber, Throwable> atomicReferenceFieldUpdater = j;
                    if (!Exceptions.addThrowable(atomicReferenceFieldUpdater, this, nullPointerException)) {
                        Operators.onErrorDropped(nullPointerException, this.a.currentContext());
                        return;
                    }
                    Throwable thTerminate2 = Exceptions.terminate(atomicReferenceFieldUpdater, this);
                    if (thTerminate2 == Exceptions.TERMINATED) {
                        return;
                    }
                    this.a.onError(thTerminate2);
                    return;
                }
                long j2 = this.d;
                if (j2 != 0) {
                    this.d = 0L;
                    FluxConcatArray.S1(j2, i, this);
                }
                this.c = i2 + 1;
                if (this.h) {
                    return;
                } else {
                    publisher.subscribe(this);
                }
            } while (get() == FluxConcatArray.j);
            remove();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (Exceptions.addThrowable(j, this, th)) {
                onComplete();
            } else {
                remove();
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.d++;
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (this.h) {
                remove();
                subscription.cancel();
                return;
            }
            Subscription subscription2 = this.e;
            this.e = subscription;
            if (subscription2 == null) {
                this.a.onSubscribe(this);
                return;
            }
            long jO1 = FluxConcatArray.O1(i, this);
            if (jO1 > 0) {
                subscription.request(jO1);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j2) {
            Subscription subscriptionP1 = FluxConcatArray.P1(j2, i, this);
            if (subscriptionP1 == null) {
                return;
            }
            subscriptionP1.request(j2);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.DELAY_ERROR) {
                return Boolean.TRUE;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g == Exceptions.TERMINATED);
            }
            if (attr == Scannable.Attr.ERROR) {
                if (this.g != Exceptions.TERMINATED) {
                    return this.g;
                }
                return null;
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.h);
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(this.f) : super.scanUnsafe(attr);
        }
    }

    public static final class ConcatArraySubscriber<T> extends ThreadLocal<Object> implements InnerOperator<T, T>, SubscriptionAware {
        public static final AtomicLongFieldUpdater<ConcatArraySubscriber> h = AtomicLongFieldUpdater.newUpdater(ConcatArraySubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Publisher<? extends T>[] b;
        public int c;
        public long d;
        public Subscription e;
        public volatile long f;
        public volatile boolean g;

        public ConcatArraySubscriber(CoreSubscriber<? super T> coreSubscriber, Publisher<? extends T>[] publisherArr) {
            this.a = coreSubscriber;
            this.b = publisherArr;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // reactor.core.publisher.FluxConcatArray.SubscriptionAware
        public Subscription b() {
            return this.e;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            remove();
            this.g = true;
            if ((this.f & Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.e.cancel();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (get() == FluxConcatArray.i) {
                set(FluxConcatArray.j);
                return;
            }
            Publisher<? extends T>[] publisherArr = this.b;
            do {
                set(FluxConcatArray.i);
                int i = this.c;
                if (i == publisherArr.length) {
                    remove();
                    if (this.g) {
                        return;
                    }
                    this.a.onComplete();
                    return;
                }
                Publisher<? extends T> publisher = publisherArr[i];
                if (publisher == null) {
                    remove();
                    if (this.g) {
                        return;
                    }
                    this.a.onError(new NullPointerException("Source Publisher at index " + i + " is null"));
                    return;
                }
                long j = this.d;
                if (j != 0) {
                    this.d = 0L;
                    FluxConcatArray.S1(j, h, this);
                }
                this.c = i + 1;
                if (this.g) {
                    return;
                } else {
                    publisher.subscribe(this);
                }
            } while (get() == FluxConcatArray.j);
            remove();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            remove();
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.d++;
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (this.g) {
                remove();
                subscription.cancel();
                return;
            }
            Subscription subscription2 = this.e;
            this.e = subscription;
            if (subscription2 == null) {
                this.a.onSubscribe(this);
                return;
            }
            long jO1 = FluxConcatArray.O1(h, this);
            if (jO1 > 0) {
                subscription.request(jO1);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Subscription subscriptionP1 = FluxConcatArray.P1(j, h, this);
            if (subscriptionP1 == null) {
                return;
            }
            subscriptionP1.request(j);
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.g);
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(this.f) : super.scanUnsafe(attr);
        }
    }

    public interface SubscriptionAware {
        Subscription b();
    }

    @SafeVarargs
    public FluxConcatArray(boolean z, Publisher<? extends T>... publisherArr) {
        Objects.requireNonNull(publisherArr, "array");
        this.g = publisherArr;
        this.h = z;
    }

    public static <T> long O1(AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t) {
        long j2;
        long j3;
        do {
            j2 = atomicLongFieldUpdater.get(t);
            j3 = j2 & Long.MAX_VALUE;
        } while (!atomicLongFieldUpdater.compareAndSet(t, j2, j3));
        return j3;
    }

    /* JADX WARN: Incorrect types in method signature: <T::Lreactor/core/publisher/FluxConcatArray$SubscriptionAware;>(JLjava/util/concurrent/atomic/AtomicLongFieldUpdater<TT;>;TT;)Lorg/reactivestreams/Subscription; */
    @Nullable
    public static Subscription P1(long j2, AtomicLongFieldUpdater atomicLongFieldUpdater, SubscriptionAware subscriptionAware) {
        long j3;
        Subscription subscriptionB;
        long j4;
        long j5;
        do {
            j3 = atomicLongFieldUpdater.get(subscriptionAware);
            subscriptionB = subscriptionAware.b();
            j4 = j3 & Long.MAX_VALUE;
            j5 = j3 & Long.MIN_VALUE;
            if (j4 == Long.MAX_VALUE) {
                if (j5 == Long.MIN_VALUE) {
                    return null;
                }
                return subscriptionB;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(subscriptionAware, j3, Operators.addCap(j4, j2) | j5));
        if (j5 == Long.MIN_VALUE) {
            return null;
        }
        return subscriptionB;
    }

    public static <T> void S1(long j2, AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t) {
        long j3;
        do {
            j3 = atomicLongFieldUpdater.get(t);
        } while (!atomicLongFieldUpdater.compareAndSet(t, j3, j3 == Long.MAX_VALUE ? -1L : (j3 - j2) | Long.MIN_VALUE));
    }

    public FluxConcatArray<T> Q1(Publisher<? extends T> publisher) {
        Publisher<? extends T>[] publisherArr = this.g;
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 1, length);
        publisherArr2[0] = publisher;
        return new FluxConcatArray<>(this.h, publisherArr2);
    }

    public FluxConcatArray<T> R1(Publisher<? extends T> publisher) {
        Publisher<? extends T>[] publisherArr = this.g;
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = publisher;
        return new FluxConcatArray<>(this.h, publisherArr2);
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.DELAY_ERROR) {
            return Boolean.valueOf(this.h);
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Publisher<? extends T>[] publisherArr = this.g;
        if (publisherArr.length == 0) {
            Operators.complete(coreSubscriber);
            return;
        }
        if (publisherArr.length != 1) {
            if (this.h) {
                new ConcatArrayDelayErrorSubscriber(coreSubscriber, publisherArr).onComplete();
                return;
            } else {
                new ConcatArraySubscriber(coreSubscriber, publisherArr).onComplete();
                return;
            }
        }
        Publisher<? extends T> publisher = publisherArr[0];
        if (publisher == null) {
            Operators.error(coreSubscriber, new NullPointerException("The single source Publisher is null"));
        } else {
            publisher.subscribe(coreSubscriber);
        }
    }
}
