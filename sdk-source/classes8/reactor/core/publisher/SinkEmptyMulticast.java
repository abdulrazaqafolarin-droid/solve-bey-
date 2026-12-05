package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class SinkEmptyMulticast<T> extends Mono<T> implements InternalEmptySink<T> {
    public static final AtomicReferenceFieldUpdater<SinkEmptyMulticast, Inner[]> d = AtomicReferenceFieldUpdater.newUpdater(SinkEmptyMulticast.class, Inner[].class, "b");
    public static final Inner[] e = new Inner[0];
    public static final Inner[] f = new Inner[0];
    public static final Inner[] g = new Inner[0];
    public volatile Inner<T>[] b;

    @Nullable
    public Throwable c;

    public interface Inner<T> extends InnerProducer<T> {
        void complete();

        void complete(T t);

        void error(Throwable th);

        boolean isCancelled();
    }

    public static final class VoidInner<T> extends AtomicBoolean implements Inner<T> {
        final CoreSubscriber<? super T> actual;
        final SinkEmptyMulticast<T> parent;

        public VoidInner(CoreSubscriber<? super T> coreSubscriber, SinkEmptyMulticast<T> sinkEmptyMulticast) {
            this.actual = coreSubscriber;
            this.parent = sinkEmptyMulticast;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (getAndSet(true)) {
                return;
            }
            this.parent.y1(this);
        }

        @Override // reactor.core.publisher.SinkEmptyMulticast.Inner
        public void complete(T t) {
        }

        @Override // reactor.core.publisher.SinkEmptyMulticast.Inner
        public void error(Throwable th) {
            if (get()) {
                Operators.onOperatorError(th, this.actual.currentContext());
            } else {
                this.actual.onError(th);
            }
        }

        @Override // reactor.core.publisher.SinkEmptyMulticast.Inner
        public boolean isCancelled() {
            return get();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Operators.validate(j);
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.parent;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(get());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.SinkEmptyMulticast.Inner
        public void complete() {
            if (get()) {
                return;
            }
            this.actual.onComplete();
        }
    }

    public SinkEmptyMulticast() {
        d.lazySet(this, e);
    }

    @Override // reactor.core.publisher.ContextHolder
    public Context currentContext() {
        return Operators.o(this.b);
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public int currentSubscriberCount() {
        return this.b.length;
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Stream.of((Object[]) this.b);
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(x1(this.b));
        }
        if (attr == Scannable.Attr.ERROR) {
            if (this.b == g) {
                return this.c;
            }
            return null;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        VoidInner voidInner = new VoidInner(coreSubscriber, this);
        coreSubscriber.onSubscribe(voidInner);
        int iW1 = w1(voidInner);
        if (iW1 == 0) {
            if (voidInner.isCancelled()) {
                y1(voidInner);
            }
        } else if (iW1 == -1) {
            coreSubscriber.onError(this.c);
        } else {
            voidInner.complete();
        }
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public Sinks.EmitResult tryEmitEmpty() {
        Inner<T>[] innerArr;
        do {
            innerArr = this.b;
            if (x1(innerArr)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        } while (!androidx.concurrent.futures.a.a(d, this, innerArr, f));
        for (Inner<T> inner : innerArr) {
            inner.complete();
        }
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public Sinks.EmitResult tryEmitError(Throwable th) {
        Objects.requireNonNull(th, "onError cannot be null");
        Inner<T>[] innerArr = this.b;
        if (x1(innerArr)) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        this.c = th;
        while (!androidx.concurrent.futures.a.a(d, this, innerArr, g)) {
            innerArr = this.b;
            if (x1(innerArr)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        }
        for (Inner<T> inner : innerArr) {
            inner.error(th);
        }
        return Sinks.EmitResult.OK;
    }

    public int w1(Inner<T> inner) {
        Inner<T>[] innerArr;
        Inner[] innerArr2;
        do {
            innerArr = this.b;
            if (innerArr == f) {
                return -2;
            }
            if (innerArr == g) {
                return -1;
            }
            int length = innerArr.length;
            innerArr2 = new Inner[length + 1];
            System.arraycopy(innerArr, 0, innerArr2, 0, length);
            innerArr2[length] = inner;
        } while (!androidx.concurrent.futures.a.a(d, this, innerArr, innerArr2));
        return 0;
    }

    public boolean x1(Inner<?>[] innerArr) {
        return innerArr == f || innerArr == g;
    }

    public void y1(Inner<T> inner) {
        Inner<T>[] innerArr;
        Inner[] innerArr2;
        do {
            innerArr = this.b;
            int length = innerArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (innerArr[i] == inner) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                innerArr2 = e;
            } else {
                Inner[] innerArr3 = new Inner[length - 1];
                System.arraycopy(innerArr, 0, innerArr3, 0, i);
                System.arraycopy(innerArr, i + 1, innerArr3, i, (length - i) - 1);
                innerArr2 = innerArr3;
            }
        } while (!androidx.concurrent.futures.a.a(d, this, innerArr, innerArr2));
    }

    @Override // reactor.core.publisher.Sinks.Empty
    public Mono<T> asMono() {
        return this;
    }
}
