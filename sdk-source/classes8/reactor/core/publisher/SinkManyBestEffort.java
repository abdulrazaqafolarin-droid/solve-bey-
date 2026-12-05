package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SinkManyBestEffort<T> extends Flux<T> implements InternalManySink<T>, Scannable, DirectInnerContainer<T> {
    public static final DirectInner[] j = new DirectInner[0];
    public static final DirectInner[] k = new DirectInner[0];
    public static final AtomicReferenceFieldUpdater<SinkManyBestEffort, DirectInner[]> l = AtomicReferenceFieldUpdater.newUpdater(SinkManyBestEffort.class, DirectInner[].class, "i");
    public final boolean g;
    public Throwable h;
    public volatile DirectInner<T>[] i;

    public static class DirectInner<T> extends AtomicBoolean implements InnerProducer<T> {
        public static final AtomicLongFieldUpdater<DirectInner> a = AtomicLongFieldUpdater.newUpdater(DirectInner.class, "requested");
        final CoreSubscriber<? super T> actual;
        final DirectInnerContainer<T> parent;
        volatile long requested;

        public DirectInner(CoreSubscriber<? super T> coreSubscriber, DirectInnerContainer<T> directInnerContainer) {
            this.actual = coreSubscriber;
            this.parent = directInnerContainer;
        }

        public void H(T t) {
            if (this.requested == 0) {
                this.parent.remove(this);
                this.actual.onError(Exceptions.failWithOverflow("Can't deliver value due to lack of requests"));
            } else {
                this.actual.onNext(t);
                if (this.requested != Long.MAX_VALUE) {
                    a.decrementAndGet(this);
                }
            }
        }

        public void I() {
            if (isCancelled()) {
                return;
            }
            this.actual.onComplete();
        }

        public void J(Throwable th) {
            if (isCancelled()) {
                return;
            }
            this.actual.onError(th);
        }

        public boolean K(T t) {
            if (this.requested == 0 || isCancelled()) {
                return false;
            }
            this.actual.onNext(t);
            if (this.requested == Long.MAX_VALUE) {
                return true;
            }
            a.decrementAndGet(this);
            return true;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (compareAndSet(false, true)) {
                this.parent.remove(this);
            }
        }

        public boolean isCancelled() {
            return get();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                Operators.addCap(a, this, j);
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.parent;
            }
            return attr == Scannable.Attr.CANCELLED ? Boolean.valueOf(isCancelled()) : super.scanUnsafe(attr);
        }
    }

    public SinkManyBestEffort(boolean z) {
        this.g = z;
        l.lazySet(this, j);
    }

    public static final <T> SinkManyBestEffort<T> O1() {
        return new SinkManyBestEffort<>(true);
    }

    public static final <T> SinkManyBestEffort<T> P1() {
        return new SinkManyBestEffort<>(false);
    }

    public boolean add(DirectInner<T> directInner) {
        DirectInner<T>[] directInnerArr;
        DirectInner[] directInnerArr2;
        if (this.i == k) {
            return false;
        }
        do {
            directInnerArr = this.i;
            if (directInnerArr == k) {
                return false;
            }
            int length = directInnerArr.length;
            directInnerArr2 = new DirectInner[length + 1];
            System.arraycopy(directInnerArr, 0, directInnerArr2, 0, length);
            directInnerArr2[length] = directInner;
        } while (!androidx.concurrent.futures.a.a(l, this, directInnerArr, directInnerArr2));
        return true;
    }

    @Override // reactor.core.publisher.ContextHolder
    public Context currentContext() {
        return Operators.o(this.i);
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.i.length;
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.i);
    }

    @Override // reactor.core.publisher.DirectInnerContainer
    public void remove(DirectInner<T> directInner) {
        DirectInner<T>[] directInnerArr;
        DirectInner[] directInnerArr2;
        DirectInner<T>[] directInnerArr3 = this.i;
        if (directInnerArr3 == k || directInnerArr3 == j) {
            return;
        }
        do {
            directInnerArr = this.i;
            if (directInnerArr == k || directInnerArr == j) {
                return;
            }
            int length = directInnerArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (directInnerArr[i] == directInner) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                directInnerArr2 = j;
            } else {
                DirectInner[] directInnerArr4 = new DirectInner[length - 1];
                System.arraycopy(directInnerArr, 0, directInnerArr4, 0, i);
                System.arraycopy(directInnerArr, i + 1, directInnerArr4, i, (length - i) - 1);
                directInnerArr2 = directInnerArr4;
            }
        } while (!androidx.concurrent.futures.a.a(l, this, directInnerArr, directInnerArr2));
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(this.i == k);
        }
        if (attr == Scannable.Attr.ERROR) {
            return this.h;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe(null) is forbidden");
        DirectInner<T> directInner = new DirectInner<>(coreSubscriber, this);
        coreSubscriber.onSubscribe(directInner);
        if (directInner.isCancelled()) {
            return;
        }
        if (add(directInner)) {
            if (directInner.isCancelled()) {
                remove(directInner);
            }
        } else {
            Throwable th = this.h;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitComplete() {
        AtomicReferenceFieldUpdater<SinkManyBestEffort, DirectInner[]> atomicReferenceFieldUpdater = l;
        DirectInner[] directInnerArr = k;
        DirectInner[] andSet = atomicReferenceFieldUpdater.getAndSet(this, directInnerArr);
        if (andSet == directInnerArr) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        for (DirectInner directInner : andSet) {
            directInner.I();
        }
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "tryEmitError(null) is forbidden");
        AtomicReferenceFieldUpdater<SinkManyBestEffort, DirectInner[]> atomicReferenceFieldUpdater = l;
        DirectInner[] directInnerArr = k;
        DirectInner[] andSet = atomicReferenceFieldUpdater.getAndSet(this, directInnerArr);
        if (andSet == directInnerArr) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.h = th;
        for (DirectInner directInner : andSet) {
            directInner.J(th);
        }
        return Sinks.EmitResult.OK;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitNext(T t) {
        Objects.requireNonNull(t, "tryEmitNext(null) is forbidden");
        DirectInner<T>[] directInnerArr = this.i;
        if (directInnerArr == j) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        if (directInnerArr == k) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        int length = directInnerArr.length;
        if (this.g) {
            long j2 = Long.MAX_VALUE;
            int i = 0;
            for (DirectInner<T> directInner : directInnerArr) {
                long j3 = directInner.requested;
                if (directInner.isCancelled()) {
                    i++;
                } else if (j3 < j2) {
                    j2 = j3;
                }
            }
            if (j2 == 0) {
                return Sinks.EmitResult.FAIL_OVERFLOW;
            }
            if (i == length) {
                return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
            }
        }
        int i2 = 0;
        int i3 = 0;
        for (DirectInner<T> directInner2 : directInnerArr) {
            if (directInner2.isCancelled()) {
                i2++;
            } else if (directInner2.K(t)) {
                i3++;
            } else if (directInner2.isCancelled()) {
                i2++;
            }
        }
        if (i2 == length) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        if (i2 + i3 == length) {
            return Sinks.EmitResult.OK;
        }
        return (i3 <= 0 || this.g) ? Sinks.EmitResult.FAIL_OVERFLOW : Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this;
    }
}
