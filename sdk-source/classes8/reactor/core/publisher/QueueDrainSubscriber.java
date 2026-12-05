package reactor.core.publisher;

import java.util.Queue;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
abstract class QueueDrainSubscriber<T, U, V> extends QueueDrainSubscriberPad4 implements InnerOperator<T, V> {
    public final CoreSubscriber<? super V> d;
    public final Queue<U> e;
    public volatile boolean f;
    public volatile boolean g;
    public Throwable h;

    public QueueDrainSubscriber(CoreSubscriber<? super V> coreSubscriber, Queue<U> queue) {
        this.d = coreSubscriber;
        this.e = queue;
    }

    public final boolean D() {
        return this.a.getAndIncrement() == 0;
    }

    public final long E() {
        return this.b;
    }

    public final void H(long j) {
        if (Operators.validate(j)) {
            Operators.addCap(QueueDrainSubscriberPad3.c, this, j);
        }
    }

    @Override // reactor.core.publisher.InnerProducer
    public CoreSubscriber<? super V> actual() {
        return this.d;
    }

    public final boolean b() {
        return this.a.get() == 0 && this.a.compareAndSet(0, 1);
    }

    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(this.g);
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(this.f);
        }
        if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
            return Long.valueOf(this.b);
        }
        return attr == Scannable.Attr.ERROR ? this.h : super.scanUnsafe(attr);
    }

    public final long u(long j) {
        return QueueDrainSubscriberPad3.c.addAndGet(this, -j);
    }

    public final int v(int i) {
        return this.a.addAndGet(i);
    }
}
