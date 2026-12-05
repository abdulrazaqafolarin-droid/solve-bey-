package reactor.core.publisher;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxRange extends Flux<Integer> implements Fuseable, SourceProducer<Integer> {
    public final long g;
    public final long h;

    public static final class RangeSubscription implements InnerProducer<Integer>, Fuseable.SynchronousSubscription<Integer> {
        public static final AtomicLongFieldUpdater<RangeSubscription> f = AtomicLongFieldUpdater.newUpdater(RangeSubscription.class, "e");
        public final CoreSubscriber<? super Integer> a;
        public final long b;
        public volatile boolean c;
        public long d;
        public volatile long e;

        public RangeSubscription(CoreSubscriber<? super Integer> coreSubscriber, long j, long j2) {
            this.a = coreSubscriber;
            this.d = j;
            this.b = j2;
        }

        public void H(long j) {
            CoreSubscriber<? super Integer> coreSubscriber = this.a;
            long j2 = this.b;
            long j3 = this.d;
            do {
                long j4 = 0;
                while (!this.c) {
                    while (j4 != j && j3 != j2) {
                        coreSubscriber.onNext(Integer.valueOf((int) j3));
                        if (this.c) {
                            return;
                        }
                        j4++;
                        j3++;
                    }
                    if (this.c) {
                        return;
                    }
                    if (j3 == j2) {
                        coreSubscriber.onComplete();
                        return;
                    }
                    j = this.e;
                    if (j == j4) {
                        this.d = j3;
                        j = f.addAndGet(this, -j4);
                    }
                }
                return;
            } while (j != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Integer> actual() {
            return this.a;
        }

        public void b() {
            long j = this.b;
            CoreSubscriber<? super Integer> coreSubscriber = this.a;
            for (long j2 = this.d; j2 != j; j2++) {
                if (this.c) {
                    return;
                }
                coreSubscriber.onNext(Integer.valueOf((int) j2));
            }
            if (this.c) {
                return;
            }
            coreSubscriber.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c = true;
        }

        @Override // java.util.Collection
        public void clear() {
            this.d = this.b;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d == this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(f, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    b();
                } else {
                    H(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(isEmpty());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return (int) (this.b - this.d);
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Integer poll() {
            long j = this.d;
            if (j == this.b) {
                return null;
            }
            this.d = 1 + j;
            return Integer.valueOf((int) j);
        }
    }

    public static final class RangeSubscriptionConditional implements InnerProducer<Integer>, Fuseable.SynchronousSubscription<Integer> {
        public static final AtomicLongFieldUpdater<RangeSubscriptionConditional> f = AtomicLongFieldUpdater.newUpdater(RangeSubscriptionConditional.class, "e");
        public final Fuseable.ConditionalSubscriber<? super Integer> a;
        public final long b;
        public volatile boolean c;
        public long d;
        public volatile long e;

        public RangeSubscriptionConditional(Fuseable.ConditionalSubscriber<? super Integer> conditionalSubscriber, long j, long j2) {
            this.a = conditionalSubscriber;
            this.d = j;
            this.b = j2;
        }

        public void H(long j) {
            Fuseable.ConditionalSubscriber<? super Integer> conditionalSubscriber = this.a;
            long j2 = this.b;
            long j3 = this.d;
            do {
                long j4 = 0;
                while (!this.c) {
                    while (j4 != j && j3 != j2) {
                        boolean zTryOnNext = conditionalSubscriber.tryOnNext(Integer.valueOf((int) j3));
                        if (this.c) {
                            return;
                        }
                        if (zTryOnNext) {
                            j4++;
                        }
                        j3++;
                    }
                    if (this.c) {
                        return;
                    }
                    if (j3 == j2) {
                        conditionalSubscriber.onComplete();
                        return;
                    }
                    j = this.e;
                    if (j == j4) {
                        this.d = j3;
                        j = f.addAndGet(this, -j4);
                    }
                }
                return;
            } while (j != 0);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super Integer> actual() {
            return this.a;
        }

        public void b() {
            long j = this.b;
            Fuseable.ConditionalSubscriber<? super Integer> conditionalSubscriber = this.a;
            for (long j2 = this.d; j2 != j; j2++) {
                if (this.c) {
                    return;
                }
                conditionalSubscriber.tryOnNext(Integer.valueOf((int) j2));
            }
            if (this.c) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c = true;
        }

        @Override // java.util.Collection
        public void clear() {
            this.d = this.b;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d == this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && Operators.addCap(f, this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    b();
                } else {
                    H(j);
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.e);
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(isEmpty());
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return (int) (this.b - this.d);
        }

        @Override // java.util.Queue
        @Nullable
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public Integer poll() {
            long j = this.d;
            if (j == this.b) {
                return null;
            }
            this.d = 1 + j;
            return Integer.valueOf((int) j);
        }
    }

    public FluxRange(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("count >= required but it was " + i2);
        }
        long j = i;
        long j2 = ((long) i2) + j;
        if (j2 - 1 > 2147483647L) {
            throw new IllegalArgumentException("start + count must be less than Integer.MAX_VALUE + 1");
        }
        this.g = j;
        this.h = j2;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super Integer> coreSubscriber) {
        long j = this.g;
        long j2 = this.h;
        if (j == j2) {
            Operators.complete(coreSubscriber);
            return;
        }
        if (1 + j == j2) {
            coreSubscriber.onSubscribe(Operators.scalarSubscription(coreSubscriber, Integer.valueOf((int) j)));
        } else if (coreSubscriber instanceof Fuseable.ConditionalSubscriber) {
            coreSubscriber.onSubscribe(new RangeSubscriptionConditional((Fuseable.ConditionalSubscriber) coreSubscriber, j, j2));
        } else {
            coreSubscriber.onSubscribe(new RangeSubscription(coreSubscriber, j, j2));
        }
    }
}
