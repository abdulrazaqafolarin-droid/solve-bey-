package reactor.core.publisher;

import java.time.Duration;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import reactor.core.Disposable;
import reactor.core.scheduler.Scheduler;
import reactor.util.concurrent.Queues;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SinksSpecs {
    public static final Sinks.RootSpec a = new UnsafeSpecImpl();
    public static final DefaultSinksSpecs b = new DefaultSinksSpecs();

    public static abstract class AbstractSerializedSink {
        public static final AtomicIntegerFieldUpdater<AbstractSerializedSink> c = AtomicIntegerFieldUpdater.newUpdater(AbstractSerializedSink.class, "a");
        public static final AtomicReferenceFieldUpdater<AbstractSerializedSink, Thread> d = AtomicReferenceFieldUpdater.newUpdater(AbstractSerializedSink.class, Thread.class, "b");
        public volatile int a;
        public volatile Thread b;

        public boolean b(Thread thread) {
            AtomicIntegerFieldUpdater<AbstractSerializedSink> atomicIntegerFieldUpdater = c;
            if (atomicIntegerFieldUpdater.get(this) == 0 && atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                d.lazySet(this, thread);
            } else {
                if (d.get(this) != thread) {
                    return false;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
            return true;
        }
    }

    public static final class UnsafeSpecImpl implements Sinks.RootSpec, Sinks.ManySpec, Sinks.ManyWithUpstreamUnsafeSpec, Sinks.MulticastSpec, Sinks.MulticastReplaySpec {
        public final Sinks.UnicastSpec a = new UnicastSpecImpl(false);

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> all() {
            return ReplayProcessor.create();
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> directAllOrNothing() {
            return new SinkManyBestEffort(true);
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> directBestEffort() {
            return new SinkManyBestEffort(false);
        }

        @Override // reactor.core.publisher.Sinks.RootSpec
        public <T> Sinks.Empty<T> empty() {
            return new SinkEmptyMulticast();
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> latest() {
            return ReplayProcessor.cacheLast();
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> latestOrDefault(T t) {
            return ReplayProcessor.cacheLastOrDefault(t);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i) {
            return ReplayProcessor.create(i);
        }

        @Override // reactor.core.publisher.Sinks.ManyWithUpstreamUnsafeSpec
        public <T> Sinks.ManyWithUpstream<T> multicastOnBackpressureBuffer() {
            return new EmitterProcessor(true, Queues.SMALL_BUFFER_SIZE);
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            return new EmitterProcessor(true, Queues.SMALL_BUFFER_SIZE);
        }

        @Override // reactor.core.publisher.Sinks.RootSpec
        public <T> Sinks.One<T> one() {
            return new SinkOneMulticast();
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.UnicastSpec unicast() {
            return this.a;
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> all(int i) {
            return ReplayProcessor.create(i);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(Duration duration) {
            return ReplayProcessor.createTimeout(duration);
        }

        @Override // reactor.core.publisher.Sinks.ManyWithUpstreamUnsafeSpec
        public <T> Sinks.ManyWithUpstream<T> multicastOnBackpressureBuffer(int i, boolean z) {
            return new EmitterProcessor(z, i);
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(int i) {
            return new EmitterProcessor(true, i);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(Duration duration, Scheduler scheduler) {
            return ReplayProcessor.createTimeout(duration, scheduler);
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(int i, boolean z) {
            return new EmitterProcessor(z, i);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i, Duration duration) {
            return ReplayProcessor.createSizeAndTimeout(i, duration);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i, Duration duration, Scheduler scheduler) {
            return ReplayProcessor.createSizeAndTimeout(i, duration, scheduler);
        }

        @Override // reactor.core.publisher.Sinks.RootSpec
        public Sinks.ManySpec many() {
            return this;
        }

        @Override // reactor.core.publisher.Sinks.RootSpec
        public Sinks.ManyWithUpstreamUnsafeSpec manyWithUpstream() {
            return this;
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.MulticastSpec multicast() {
            return this;
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.MulticastReplaySpec replay() {
            return this;
        }
    }

    public static final class DefaultSinksSpecs implements Sinks.ManySpec, Sinks.MulticastSpec, Sinks.MulticastReplaySpec {
        public final Sinks.UnicastSpec a = new UnicastSpecImpl(true);

        public <T> Sinks.Empty<T> a() {
            return d(new SinkEmptyMulticast());
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> all() {
            return e(ReplayProcessor.create());
        }

        public <T> Sinks.One<T> c() {
            return f(new SinkOneMulticast());
        }

        /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;EMPTY::Lreactor/core/publisher/Sinks$Empty<TT;>;:Lreactor/core/publisher/ContextHolder;>(TEMPTY;)Lreactor/core/publisher/Sinks$Empty<TT;>; */
        public Sinks.Empty d(Sinks.Empty empty) {
            return new SinkEmptySerialized(empty, (ContextHolder) empty);
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> directAllOrNothing() {
            return e(SinkManyBestEffort.O1());
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> directBestEffort() {
            return e(SinkManyBestEffort.P1());
        }

        /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;MANY::Lreactor/core/publisher/Sinks$Many<TT;>;:Lreactor/core/publisher/ContextHolder;>(TMANY;)Lreactor/core/publisher/Sinks$Many<TT;>; */
        public Sinks.Many e(Sinks.Many many) {
            return new SinkManySerialized(many, (ContextHolder) many);
        }

        /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;ONE::Lreactor/core/publisher/Sinks$One<TT;>;:Lreactor/core/publisher/ContextHolder;>(TONE;)Lreactor/core/publisher/Sinks$One<TT;>; */
        public Sinks.One f(Sinks.One one) {
            return new SinkOneSerialized(one, (ContextHolder) one);
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> latest() {
            return e(ReplayProcessor.cacheLast());
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> latestOrDefault(T t) {
            return e(ReplayProcessor.cacheLastOrDefault(t));
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i) {
            if (i > 0) {
                return e(ReplayProcessor.create(i));
            }
            throw new IllegalArgumentException("historySize must be > 0");
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            return e(EmitterProcessor.create());
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.UnicastSpec unicast() {
            return this.a;
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> all(int i) {
            return e(ReplayProcessor.create(i, true));
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(int i) {
            return e(EmitterProcessor.create(i));
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(Duration duration) {
            return e(ReplayProcessor.createTimeout(duration));
        }

        @Override // reactor.core.publisher.Sinks.MulticastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(int i, boolean z) {
            return e(EmitterProcessor.create(i, z));
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(Duration duration, Scheduler scheduler) {
            return e(ReplayProcessor.createTimeout(duration, scheduler));
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i, Duration duration) {
            if (i > 0) {
                return e(ReplayProcessor.createSizeAndTimeout(i, duration));
            }
            throw new IllegalArgumentException("historySize must be > 0");
        }

        @Override // reactor.core.publisher.Sinks.MulticastReplaySpec
        public <T> Sinks.Many<T> limit(int i, Duration duration, Scheduler scheduler) {
            if (i > 0) {
                return e(ReplayProcessor.createSizeAndTimeout(i, duration, scheduler));
            }
            throw new IllegalArgumentException("historySize must be > 0");
        }

        public Sinks.ManySpec b() {
            return this;
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.MulticastSpec multicast() {
            return this;
        }

        @Override // reactor.core.publisher.Sinks.ManySpec
        public Sinks.MulticastReplaySpec replay() {
            return this;
        }
    }

    public static final class UnicastSpecImpl implements Sinks.UnicastSpec {
        public final boolean a;

        public UnicastSpecImpl(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;MANY::Lreactor/core/publisher/Sinks$Many<TT;>;:Lreactor/core/publisher/ContextHolder;>(TMANY;)Lreactor/core/publisher/Sinks$Many<TT;>; */
        public Sinks.Many a(Sinks.Many many) {
            return this.a ? new SinkManySerialized(many, (ContextHolder) many) : many;
        }

        @Override // reactor.core.publisher.Sinks.UnicastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer() {
            return a(UnicastProcessor.create());
        }

        @Override // reactor.core.publisher.Sinks.UnicastSpec
        public <T> Sinks.Many<T> onBackpressureError() {
            return a(UnicastManySinkNoBackpressure.O1());
        }

        @Override // reactor.core.publisher.Sinks.UnicastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(Queue<T> queue) {
            return a(UnicastProcessor.create(queue));
        }

        @Override // reactor.core.publisher.Sinks.UnicastSpec
        public <T> Sinks.Many<T> onBackpressureBuffer(Queue<T> queue, Disposable disposable) {
            return a(UnicastProcessor.create(queue, disposable));
        }
    }
}
