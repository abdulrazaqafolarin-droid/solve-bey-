package reactor.core.publisher;

import java.time.Duration;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SinkOneMulticast<O> extends SinkEmptyMulticast<O> implements InternalOneSink<O> {
    public static final SinkEmptyMulticast.Inner[] i = new SinkEmptyMulticast.Inner[0];

    @Nullable
    public O h;

    public static final class NextInner<T> extends Operators.MonoInnerProducerBase<T> implements SinkEmptyMulticast.Inner<T> {
        public final SinkOneMulticast<T> e;

        public NextInner(CoreSubscriber<? super T> coreSubscriber, SinkOneMulticast<T> sinkOneMulticast) {
            super(coreSubscriber);
            this.e = sinkOneMulticast;
        }

        @Override // reactor.core.publisher.Operators.MonoInnerProducerBase
        public void H() {
            this.e.y1(this);
        }

        @Override // reactor.core.publisher.SinkEmptyMulticast.Inner
        public void error(Throwable th) {
            if (isCancelled()) {
                return;
            }
            actual().onError(th);
        }

        @Override // reactor.core.publisher.Operators.MonoInnerProducerBase, reactor.core.publisher.InnerProducer, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    @Override // reactor.core.publisher.Mono
    @Nullable
    public O block(Duration duration) {
        return duration.isNegative() ? (O) super.block(Duration.ZERO) : (O) super.block(duration);
    }

    @Override // reactor.core.publisher.SinkEmptyMulticast, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(x1(this.b));
        }
        if (attr == Scannable.Attr.ERROR) {
            if (this.b == SinkEmptyMulticast.g) {
                return this.c;
            }
            return null;
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.SinkEmptyMulticast, reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super O> coreSubscriber) {
        NextInner nextInner = new NextInner(coreSubscriber, this);
        coreSubscriber.onSubscribe(nextInner);
        int iW1 = w1(nextInner);
        if (iW1 == 0) {
            if (nextInner.isCancelled()) {
                y1(nextInner);
            }
        } else if (iW1 == -1) {
            coreSubscriber.onError(this.c);
        } else if (iW1 == -2) {
            nextInner.complete();
        } else {
            nextInner.complete(this.h);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // reactor.core.publisher.Sinks.One
    public Sinks.EmitResult tryEmitValue(@Nullable O o) {
        SinkEmptyMulticast.Inner[] innerArr = this.b;
        if (x1(innerArr)) {
            return Sinks.EmitResult.FAIL_TERMINATED;
        }
        if (o == null) {
            return tryEmitEmpty();
        }
        this.h = o;
        while (!androidx.concurrent.futures.a.a(SinkEmptyMulticast.d, this, innerArr, i)) {
            innerArr = this.b;
            if (x1(innerArr)) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
        }
        for (SinkEmptyMulticast.Inner inner : innerArr) {
            inner.complete(o);
        }
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.SinkEmptyMulticast
    public int w1(SinkEmptyMulticast.Inner<O> inner) {
        SinkEmptyMulticast.Inner[] innerArr;
        SinkEmptyMulticast.Inner[] innerArr2;
        do {
            innerArr = this.b;
            if (innerArr == SinkEmptyMulticast.f) {
                return -2;
            }
            if (innerArr == SinkEmptyMulticast.g) {
                return -1;
            }
            if (innerArr == i) {
                return 1;
            }
            int length = innerArr.length;
            innerArr2 = new SinkEmptyMulticast.Inner[length + 1];
            System.arraycopy(innerArr, 0, innerArr2, 0, length);
            innerArr2[length] = inner;
        } while (!androidx.concurrent.futures.a.a(SinkEmptyMulticast.d, this, innerArr, innerArr2));
        return 0;
    }

    @Override // reactor.core.publisher.SinkEmptyMulticast
    public boolean x1(SinkEmptyMulticast.Inner<?>[] innerArr) {
        return innerArr == i || super.x1(innerArr);
    }
}
