package reactor.core.publisher;

import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;
import java.util.Spliterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class Operators {
    public static final Fuseable.ConditionalSubscriber<?> a = new Fuseable.ConditionalSubscriber<Object>() { // from class: reactor.core.publisher.Operators.1
        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Context.empty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            Operators.b.error("Unexpected call to Operators.emptySubscriber()", new IllegalStateException("onComplete should not be used"));
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Operators.b.error("Unexpected call to Operators.emptySubscriber()", new IllegalStateException("onError should not be used", th));
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
            Operators.b.error("Unexpected call to Operators.emptySubscriber()", new IllegalStateException("onNext should not be used, got " + obj));
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            Operators.b.error("Unexpected call to Operators.emptySubscriber()", new IllegalStateException("onSubscribe should not be used"));
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(Object obj) {
            Operators.b.error("Unexpected call to Operators.emptySubscriber()", new IllegalStateException("tryOnNext should not be used, got " + obj));
            return false;
        }
    };
    public static final Logger b = Loggers.getLogger((Class<?>) Operators.class);

    public static final class ConditionalSubscriberAdapter<T> implements Fuseable.ConditionalSubscriber<T> {
        public final CoreSubscriber<T> a;

        public ConditionalSubscriberAdapter(CoreSubscriber<T> coreSubscriber) {
            this.a = coreSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.onSubscribe(subscription);
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            this.a.onNext(t);
            return true;
        }
    }

    public static final class CorePublisherAdapter<T> implements CorePublisher<T>, OptimizableOperator<T, T> {
        public final Publisher<T> a;

        @Nullable
        public final OptimizableOperator<?, T> b;

        public CorePublisherAdapter(Publisher<T> publisher) {
            this.a = publisher;
            if (publisher instanceof OptimizableOperator) {
                this.b = (OptimizableOperator) publisher;
            } else {
                this.b = null;
            }
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public final OptimizableOperator<?, ? extends T> b() {
            return this.b;
        }

        @Override // reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            this.a.subscribe(coreSubscriber);
        }

        @Override // org.reactivestreams.Publisher
        public void subscribe(Subscriber<? super T> subscriber) {
            this.a.subscribe(subscriber);
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public final CorePublisher<? extends T> source() {
            return this;
        }

        @Override // reactor.core.publisher.OptimizableOperator
        public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
            return coreSubscriber;
        }
    }

    public static class DeferredSubscription implements Subscription, Scannable {
        public static final AtomicLongFieldUpdater<DeferredSubscription> c = AtomicLongFieldUpdater.newUpdater(DeferredSubscription.class, "b");
        public Subscription a;
        public volatile long b;

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            long andSet = c.getAndSet(this, -2L);
            if (andSet != -2 && andSet == -1) {
                this.a.cancel();
            }
        }

        public boolean isCancelled() {
            return this.b == -2;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            long j2 = this.b;
            if (j2 > -1) {
                long j3 = j2;
                while (j3 != Long.MAX_VALUE) {
                    if (c.compareAndSet(this, j3, Operators.addCap(j3, j))) {
                        return;
                    }
                    j3 = this.b;
                    if (j3 < 0) {
                        j2 = j3;
                    }
                }
                return;
            }
            if (j2 == -2) {
                return;
            }
            this.a.request(j);
        }

        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            long j = this.b;
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                if (j < 0) {
                    j = 0;
                }
                return Long.valueOf(j);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            return null;
        }

        public final boolean set(Subscription subscription) {
            Objects.requireNonNull(subscription, "s");
            long j = this.b;
            Subscription subscription2 = this.a;
            if (j == -2) {
                subscription.cancel();
                return false;
            }
            if (subscription2 != null) {
                subscription.cancel();
                Operators.reportSubscriptionSet();
                return false;
            }
            long j2 = 0;
            while (true) {
                long j3 = this.b;
                if (j3 == -2 || j3 == -1) {
                    subscription.cancel();
                    return false;
                }
                this.a = subscription;
                long j4 = j3 - j2;
                if (j4 > 0) {
                    subscription.request(j4);
                }
                long j5 = j2 + j4;
                if (c.compareAndSet(this, j3, -1L)) {
                    return true;
                }
                j2 = j5;
            }
        }

        public void terminate() {
            c.getAndSet(this, -2L);
        }
    }

    public static final class LiftFunction<I, O> implements Function<Publisher<I>, Publisher<O>> {
        public final Predicate<Publisher> a;
        public final String b;
        public final BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> c;

        public LiftFunction(@Nullable Predicate<Publisher> predicate, BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> biFunction, String str) {
            this.a = predicate;
            Objects.requireNonNull(biFunction, "lifter");
            this.c = biFunction;
            Objects.requireNonNull(str, "name");
            this.b = str;
        }

        public static /* synthetic */ boolean d(Predicate predicate, Publisher publisher) {
            return predicate.test(Scannable.from(publisher));
        }

        public static /* synthetic */ CoreSubscriber e(BiFunction biFunction, Publisher publisher, CoreSubscriber coreSubscriber) {
            return (CoreSubscriber) biFunction.apply(Scannable.from(publisher), coreSubscriber);
        }

        public static final <I, O> LiftFunction<I, O> f(@Nullable Predicate<Publisher> predicate, BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> biFunction) {
            Objects.requireNonNull(biFunction, "lifter");
            return new LiftFunction<>(predicate, biFunction, biFunction.toString());
        }

        public static final <I, O> LiftFunction<I, O> g(@Nullable final Predicate<Scannable> predicate, final BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> biFunction) {
            Objects.requireNonNull(biFunction, "lifter");
            return new LiftFunction<>(predicate != null ? new Predicate() { // from class: reactor.core.publisher.t4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Operators.LiftFunction.d(predicate, (Publisher) obj);
                }
            } : null, new BiFunction() { // from class: reactor.core.publisher.u4
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    return Operators.LiftFunction.e(biFunction, (Publisher) obj, (CoreSubscriber) obj2);
                }
            }, biFunction.toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Publisher<O> apply(Publisher<I> publisher) {
            Predicate<Publisher> predicate = this.a;
            if (predicate != null && !predicate.test(publisher)) {
                return publisher;
            }
            if (publisher instanceof Fuseable) {
                if (publisher instanceof Mono) {
                    return new MonoLiftFuseable(publisher, this);
                }
                if (publisher instanceof ParallelFlux) {
                    return new ParallelLiftFuseable((ParallelFlux) publisher, this);
                }
                if (publisher instanceof ConnectableFlux) {
                    return new ConnectableLiftFuseable((ConnectableFlux) publisher, this);
                }
                return publisher instanceof GroupedFlux ? new GroupedLiftFuseable((GroupedFlux) publisher, this) : new FluxLiftFuseable(publisher, this);
            }
            if (publisher instanceof Mono) {
                return new MonoLift(publisher, this);
            }
            if (publisher instanceof ParallelFlux) {
                return new ParallelLift((ParallelFlux) publisher, this);
            }
            if (publisher instanceof ConnectableFlux) {
                return new ConnectableLift((ConnectableFlux) publisher, this);
            }
            return publisher instanceof GroupedFlux ? new GroupedLift((GroupedFlux) publisher, this) : new FluxLift(publisher, this);
        }
    }

    public static abstract class MultiSubscriptionSubscriber<I, O> implements InnerOperator<I, O> {
        public static final AtomicReferenceFieldUpdater<MultiSubscriptionSubscriber, Subscription> j = AtomicReferenceFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, Subscription.class, "e");
        public static final AtomicLongFieldUpdater<MultiSubscriptionSubscriber> k = AtomicLongFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "f");
        public static final AtomicLongFieldUpdater<MultiSubscriptionSubscriber> l = AtomicLongFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "g");
        public static final AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> m = AtomicIntegerFieldUpdater.newUpdater(MultiSubscriptionSubscriber.class, "h");
        public final CoreSubscriber<? super O> a;
        public boolean b;
        public Subscription c;
        public long d;
        public volatile Subscription e;
        public volatile long f;
        public volatile long g;
        public volatile int h;
        public volatile boolean i;

        public MultiSubscriptionSubscriber(CoreSubscriber<? super O> coreSubscriber) {
            this.a = coreSubscriber;
        }

        public final boolean H() {
            return this.b;
        }

        public final void I() {
            if (this.b) {
                return;
            }
            if (this.h == 0) {
                AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> atomicIntegerFieldUpdater = m;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    long j2 = this.d;
                    if (j2 != Long.MAX_VALUE) {
                        long j3 = j2 - 1;
                        if (j3 < 0) {
                            Operators.reportMoreProduced();
                            j3 = 0;
                        }
                        this.d = j3;
                    } else {
                        this.b = true;
                    }
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) == 0) {
                        return;
                    }
                    u();
                    return;
                }
            }
            Operators.addCap(l, this, 1L);
            b();
        }

        public final void J(Subscription subscription) {
            if (this.i) {
                subscription.cancel();
                return;
            }
            Objects.requireNonNull(subscription);
            if (this.h == 0) {
                AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> atomicIntegerFieldUpdater = m;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    Subscription subscription2 = this.c;
                    if (subscription2 != null && K()) {
                        subscription2.cancel();
                    }
                    this.c = subscription;
                    long j2 = this.d;
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                        u();
                    }
                    if (j2 != 0) {
                        subscription.request(j2);
                        return;
                    }
                    return;
                }
            }
            Subscription andSet = j.getAndSet(this, subscription);
            if (andSet != null && K()) {
                andSet.cancel();
            }
            b();
        }

        public boolean K() {
            return false;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super O> actual() {
            return this.a;
        }

        public final void b() {
            if (m.getAndIncrement(this) != 0) {
                return;
            }
            u();
        }

        public void cancel() {
            if (this.i) {
                return;
            }
            this.i = true;
            b();
        }

        public final boolean isCancelled() {
            return this.i;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            J(subscription);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j2) {
            if (!Operators.validate(j2) || this.b) {
                return;
            }
            if (this.h == 0) {
                AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> atomicIntegerFieldUpdater = m;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    long j3 = this.d;
                    if (j3 != Long.MAX_VALUE) {
                        long jAddCap = Operators.addCap(j3, j2);
                        this.d = jAddCap;
                        if (jAddCap == Long.MAX_VALUE) {
                            this.b = true;
                        }
                    }
                    Subscription subscription = this.c;
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) != 0) {
                        u();
                    }
                    if (subscription != null) {
                        subscription.request(j2);
                        return;
                    }
                    return;
                }
            }
            Operators.addCap(k, this, j2);
            b();
        }

        public final void s(long j2) {
            if (this.b) {
                return;
            }
            if (this.h == 0) {
                AtomicIntegerFieldUpdater<MultiSubscriptionSubscriber> atomicIntegerFieldUpdater = m;
                if (atomicIntegerFieldUpdater.compareAndSet(this, 0, 1)) {
                    long j3 = this.d;
                    if (j3 != Long.MAX_VALUE) {
                        long j4 = j3 - j2;
                        if (j4 < 0) {
                            Operators.reportMoreProduced();
                            j4 = 0;
                        }
                        this.d = j4;
                    } else {
                        this.b = true;
                    }
                    if (atomicIntegerFieldUpdater.decrementAndGet(this) == 0) {
                        return;
                    }
                    u();
                    return;
                }
            }
            Operators.addCap(l, this, j2);
            b();
        }

        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e != null ? this.e : this.c;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            return attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM ? Long.valueOf(Operators.addCap(this.d, this.f)) : super.scanUnsafe(attr);
        }

        public final void u() {
            int iAddAndGet = 1;
            long j2 = 0;
            long jAddCap = 0;
            long j3 = 0;
            Subscription subscription = null;
            while (true) {
                Subscription andSet = this.e;
                if (andSet != null) {
                    andSet = j.getAndSet(this, null);
                }
                long andSet2 = this.f;
                if (andSet2 != j2) {
                    andSet2 = k.getAndSet(this, j2);
                }
                long andSet3 = this.g;
                if (andSet3 != j2) {
                    andSet3 = l.getAndSet(this, j2);
                }
                Subscription subscription2 = this.c;
                if (this.i) {
                    if (subscription2 != null) {
                        subscription2.cancel();
                        this.c = null;
                    }
                    if (andSet != null) {
                        andSet.cancel();
                    }
                } else {
                    long jAddCap2 = this.d;
                    if (jAddCap2 != Long.MAX_VALUE) {
                        jAddCap2 = Operators.addCap(jAddCap2, andSet2);
                        if (jAddCap2 != Long.MAX_VALUE) {
                            jAddCap2 -= andSet3;
                            if (jAddCap2 < 0) {
                                Operators.reportMoreProduced();
                                jAddCap2 = 0;
                            }
                        }
                        this.d = jAddCap2;
                    }
                    if (andSet != null) {
                        if (subscription2 != null && K()) {
                            subscription2.cancel();
                        }
                        this.c = andSet;
                        if (jAddCap2 != 0) {
                            jAddCap = Operators.addCap(jAddCap, jAddCap2 - j3);
                            subscription = andSet;
                        }
                    } else if (andSet2 != 0 && subscription2 != null) {
                        jAddCap = Operators.addCap(jAddCap, andSet2);
                        j3 += andSet2;
                        subscription = subscription2;
                    }
                }
                iAddAndGet = m.addAndGet(this, -iAddAndGet);
                if (iAddAndGet == 0) {
                    break;
                } else {
                    j2 = 0;
                }
            }
            if (jAddCap != 0) {
                subscription.request(jAddCap);
            }
        }
    }

    public static final class ScalarSubscription<T> implements Fuseable.SynchronousSubscription<T>, InnerProducer<T> {
        public static final AtomicIntegerFieldUpdater<ScalarSubscription> e = AtomicIntegerFieldUpdater.newUpdater(ScalarSubscription.class, "d");
        public final CoreSubscriber<? super T> a;
        public final T b;

        @Nullable
        public final String c;
        public volatile int d;

        public ScalarSubscription(CoreSubscriber<? super T> coreSubscriber, T t) {
            this(coreSubscriber, t, null);
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.d == 0) {
                Operators.onDiscard(this.b, this.a.currentContext());
            }
            e.lazySet(this, 2);
        }

        @Override // java.util.Collection
        public void clear() {
            if (this.d == 0) {
                Operators.onDiscard(this.b, this.a.currentContext());
            }
            e.lazySet(this, 1);
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.d != 0;
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            if (this.d != 0) {
                return null;
            }
            e.lazySet(this, 1);
            return this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j) && e.compareAndSet(this, 0, 1)) {
                CoreSubscriber<? super T> coreSubscriber = this.a;
                coreSubscriber.onNext(this.b);
                if (this.d != 2) {
                    coreSubscriber.onComplete();
                }
            }
        }

        @Override // reactor.core.Fuseable.SynchronousSubscription, reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return (i & 1) != 0 ? 1 : 0;
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d == 1);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == 2);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return !isEmpty() ? 1 : 0;
        }

        @Override // reactor.core.Scannable
        public String stepName() {
            String str = this.c;
            if (str != null) {
                return str;
            }
            return "scalarSubscription(" + this.b + ")";
        }

        public ScalarSubscription(CoreSubscriber<? super T> coreSubscriber, T t, String str) {
            Objects.requireNonNull(t, "value");
            this.b = t;
            Objects.requireNonNull(coreSubscriber, "actual");
            this.a = coreSubscriber;
            this.c = str;
        }
    }

    public static long addCap(long j, long j2) {
        long j3 = j + j2;
        if (j3 < 0) {
            return Long.MAX_VALUE;
        }
        return j3;
    }

    @Nullable
    public static <T> Fuseable.QueueSubscription<T> as(Subscription subscription) {
        if (subscription instanceof Fuseable.QueueSubscription) {
            return (Fuseable.QueueSubscription) subscription;
        }
        return null;
    }

    public static boolean canAppearAfterOnSubscribe(Subscription subscription) {
        return subscription == EmptySubscription.b;
    }

    public static Subscription cancelledSubscription() {
        return CancelledSubscription.a;
    }

    public static void complete(Subscriber<?> subscriber) {
        subscriber.onSubscribe(EmptySubscription.a);
        subscriber.onComplete();
    }

    public static <T> CoreSubscriber<T> drainSubscriber() {
        return DrainSubscriber.a;
    }

    public static <T> CoreSubscriber<T> emptySubscriber() {
        return a;
    }

    public static Subscription emptySubscription() {
        return EmptySubscription.a;
    }

    public static final Context enableOnDiscard(@Nullable Context context, Consumer<?> consumer) {
        Objects.requireNonNull(consumer, "discardConsumer must be provided");
        return context == null ? Context.of("reactor.onDiscard.local", consumer) : context.put("reactor.onDiscard.local", consumer);
    }

    public static void error(Subscriber<?> subscriber, Throwable th) {
        subscriber.onSubscribe(EmptySubscription.a);
        subscriber.onError(th);
    }

    public static <T> long g(AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t, long j) {
        long j2;
        do {
            j2 = atomicLongFieldUpdater.get(t);
            if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(t, j2, addCap(j2, j)));
        return j2;
    }

    public static final <R> Function<Context, Context> h(final Class<R> cls, final Consumer<? super R> consumer) {
        Objects.requireNonNull(cls, "onDiscard must be based on a type");
        Objects.requireNonNull(consumer, "onDiscard must be provided a discardHook Consumer");
        final Consumer consumer2 = new Consumer() { // from class: reactor.core.publisher.o4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Operators.i(cls, consumer, obj);
            }
        };
        return new Function() { // from class: reactor.core.publisher.p4
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Operators.j(consumer2, (Context) obj);
            }
        };
    }

    public static /* synthetic */ void i(Class cls, Consumer consumer, Object obj) {
        if (cls.isInstance(obj)) {
            consumer.accept(cls.cast(obj));
        }
    }

    public static /* synthetic */ Context j(Consumer consumer, Context context) {
        Consumer consumer2 = (Consumer) context.getOrDefault("reactor.onDiscard.local", null);
        return consumer2 == null ? context.put("reactor.onDiscard.local", consumer) : context.put("reactor.onDiscard.local", consumer.andThen(consumer2));
    }

    public static /* synthetic */ void k(Consumer consumer, Object obj) {
        try {
            consumer.accept(obj);
        } catch (Throwable th) {
            b.warn("Error while discarding a stream element, continuing with next element", th);
        }
    }

    public static /* synthetic */ void l(Consumer consumer, Object obj) {
        if (obj != null) {
            try {
                consumer.accept(obj);
            } catch (Throwable th) {
                b.warn("Error while discarding element from an Iterator, continuing with next element", th);
            }
        }
    }

    public static <I, O> Function<? super Publisher<I>, ? extends Publisher<O>> lift(BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> biFunction) {
        return LiftFunction.g(null, biFunction);
    }

    public static <I, O> Function<? super Publisher<I>, ? extends Publisher<O>> liftPublisher(BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super I>> biFunction) {
        return LiftFunction.f(null, biFunction);
    }

    public static /* synthetic */ void m(Consumer consumer, Object obj) {
        if (obj != null) {
            try {
                consumer.accept(obj);
            } catch (Throwable th) {
                b.warn("Error while discarding element from an Spliterator, continuing with next element", th);
            }
        }
    }

    public static long multiplyCap(long j, long j2) {
        long j3 = j * j2;
        if (((j | j2) >>> 31) == 0 || j3 / j == j2) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    public static /* synthetic */ void n(Consumer consumer, Object obj) {
        try {
            consumer.accept(obj);
        } catch (Throwable th) {
            b.warn("Error while discarding item extracted from a queue element, continuing with next item", th);
        }
    }

    public static Context o(InnerProducer<?>[] innerProducerArr) {
        return innerProducerArr.length > 0 ? innerProducerArr[0].actual().currentContext() : Context.empty();
    }

    public static <T> void onDiscard(@Nullable T t, Context context) {
        Consumer consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null);
        if (t == null || consumer == null) {
            return;
        }
        try {
            consumer.accept(t);
        } catch (Throwable th) {
            b.warn("Error in discard hook", th);
        }
    }

    public static void onDiscardMultiple(Stream<?> stream, Context context) {
        final Consumer consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null);
        if (consumer != null) {
            try {
                stream.filter(new com.azure.core.util.paging.b()).forEach(new Consumer() { // from class: reactor.core.publisher.q4
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Operators.k(consumer, obj);
                    }
                });
            } catch (Throwable th) {
                b.warn("Error while discarding stream, stopping", th);
            }
        }
    }

    public static <T> void onDiscardQueueWithClear(@Nullable Queue<T> queue, Context context, @Nullable Function<T, Stream<?>> function) {
        if (queue == null) {
            return;
        }
        final Consumer consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null);
        if (consumer == null) {
            queue.clear();
            return;
        }
        while (true) {
            try {
                T tPoll = queue.poll();
                if (tPoll == null) {
                    return;
                }
                if (function != null) {
                    try {
                        function.apply(tPoll).forEach(new Consumer() { // from class: reactor.core.publisher.s4
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj) {
                                Operators.n(consumer, obj);
                            }
                        });
                    } catch (Throwable th) {
                        b.warn("Error while extracting items to discard from queue element, continuing with next queue element", th);
                    }
                } else {
                    try {
                        consumer.accept(tPoll);
                    } catch (Throwable th2) {
                        b.warn("Error while discarding a queue element, continuing with next queue element", th2);
                    }
                }
            } catch (Throwable th3) {
                b.warn("Cannot further apply discard hook while discarding and clearing a queue", th3);
                return;
            }
        }
    }

    public static void onErrorDropped(Throwable th, Context context) {
        Consumer<? super Throwable> consumer = (Consumer) context.getOrDefault("reactor.onErrorDropped.local", null);
        if (consumer == null) {
            consumer = Hooks.d;
        }
        if (consumer == null) {
            b.error("Operator called default onErrorDropped", th);
        } else {
            consumer.accept(th);
        }
    }

    public static <T> CorePublisher<T> onLastAssembly(CorePublisher<T> corePublisher) {
        Function<Publisher, Publisher> function = Hooks.b;
        if (function == null) {
            return corePublisher;
        }
        Publisher publisherApply = function.apply(corePublisher);
        Objects.requireNonNull(publisherApply, "LastOperator hook returned null");
        Publisher publisher = publisherApply;
        return publisher instanceof CorePublisher ? (CorePublisher) publisher : new CorePublisherAdapter(publisher);
    }

    public static <T> void onNextDropped(T t, Context context) {
        Objects.requireNonNull(t, "onNext");
        Objects.requireNonNull(context, "context");
        Consumer<Object> consumer = (Consumer) context.getOrDefault("reactor.onNextDropped.local", null);
        if (consumer == null) {
            consumer = Hooks.e;
        }
        if (consumer != null) {
            consumer.accept(t);
            return;
        }
        Logger logger = b;
        if (logger.isDebugEnabled()) {
            logger.debug("onNextDropped: " + t);
        }
    }

    @Nullable
    public static <T> Throwable onNextError(@Nullable T t, Throwable th, Context context, Subscription subscription) {
        Throwable thW = w(th);
        OnNextFailureStrategy onNextFailureStrategyR = r(context);
        if (!onNextFailureStrategyR.test(thW, (Object) t)) {
            return onOperatorError(subscription, thW, t, context);
        }
        Throwable thProcess = onNextFailureStrategyR.process(thW, t, context);
        if (thProcess != null) {
            subscription.cancel();
        }
        return thProcess;
    }

    public static final BiFunction<? super Throwable, Object, ? extends Throwable> onNextErrorFunction(Context context) {
        return r(context);
    }

    public static <T> Throwable onNextInnerError(Throwable th, Context context, @Nullable Subscription subscription) {
        Throwable thW = w(th);
        OnNextFailureStrategy onNextFailureStrategyR = r(context);
        if (onNextFailureStrategyR.test(thW, (Object) null) && (thW = onNextFailureStrategyR.process(thW, null, context)) != null && subscription != null) {
            subscription.cancel();
        }
        return thW;
    }

    @Nullable
    public static <T> RuntimeException onNextPollError(@Nullable T t, Throwable th, Context context) {
        Throwable thW = w(th);
        OnNextFailureStrategy onNextFailureStrategyR = r(context);
        if (!onNextFailureStrategyR.test(thW, (Object) t)) {
            return Exceptions.propagate(onOperatorError(null, thW, t, context));
        }
        Throwable thProcess = onNextFailureStrategyR.process(thW, t, context);
        if (thProcess != null) {
            return Exceptions.propagate(thProcess);
        }
        return null;
    }

    public static Throwable onOperatorError(Throwable th, Context context) {
        return onOperatorError(null, th, context);
    }

    public static RuntimeException onRejectedExecution(Throwable th, Context context) {
        return onRejectedExecution(th, null, null, null, context);
    }

    public static void p(Throwable th, InnerProducer<?>[] innerProducerArr) {
        onErrorDropped(th, o(innerProducerArr));
    }

    public static <T> long produced(AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t, long j) {
        long j2;
        long jSubOrZero;
        do {
            j2 = atomicLongFieldUpdater.get(t);
            if (j2 == 0 || j2 == Long.MAX_VALUE) {
                return j2;
            }
            jSubOrZero = subOrZero(j2, j);
        } while (!atomicLongFieldUpdater.compareAndSet(t, j2, jSubOrZero));
        return jSubOrZero;
    }

    public static <T> void q(T t, InnerProducer<?>[] innerProducerArr) {
        onNextDropped(t, o(innerProducerArr));
    }

    public static final OnNextFailureStrategy r(Context context) {
        OnNextFailureStrategy lambdaOnNextErrorStrategy = null;
        BiFunction biFunction = (BiFunction) context.getOrDefault("reactor.onNextError.localStrategy", null);
        if (biFunction instanceof OnNextFailureStrategy) {
            lambdaOnNextErrorStrategy = (OnNextFailureStrategy) biFunction;
        } else if (biFunction != null) {
            lambdaOnNextErrorStrategy = new OnNextFailureStrategy.LambdaOnNextErrorStrategy(biFunction);
        }
        if (lambdaOnNextErrorStrategy == null) {
            lambdaOnNextErrorStrategy = Hooks.f;
        }
        return lambdaOnNextErrorStrategy == null ? OnNextFailureStrategy.D8 : lambdaOnNextErrorStrategy;
    }

    public static <F> boolean replace(AtomicReferenceFieldUpdater<F, Subscription> atomicReferenceFieldUpdater, F f, Subscription subscription) {
        Subscription subscription2;
        do {
            subscription2 = atomicReferenceFieldUpdater.get(f);
            if (subscription2 == CancelledSubscription.a) {
                subscription.cancel();
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, f, subscription2, subscription));
        return true;
    }

    public static void reportBadRequest(long j) {
        Logger logger = b;
        if (logger.isDebugEnabled()) {
            logger.debug("Negative request", Exceptions.nullOrNegativeRequestException(j));
        }
    }

    public static void reportMoreProduced() {
        Logger logger = b;
        if (logger.isDebugEnabled()) {
            logger.debug("More data produced than requested", Exceptions.failWithOverflow());
        }
    }

    public static void reportSubscriptionSet() {
        Logger logger = b;
        if (logger.isDebugEnabled()) {
            logger.debug("Duplicate Subscription has been detected", Exceptions.duplicateOnSubscribeException());
        }
    }

    public static void reportThrowInSubscribe(CoreSubscriber<?> coreSubscriber, Throwable th) {
        try {
            coreSubscriber.onSubscribe(EmptySubscription.b);
        } catch (Throwable th2) {
            Exceptions.throwIfFatal(th2);
            th.addSuppressed(th2);
        }
        coreSubscriber.onError(onOperatorError(th, coreSubscriber.currentContext()));
    }

    public static <T> long s(AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t, long j) {
        long j2;
        long j3;
        do {
            j2 = atomicLongFieldUpdater.get(t);
            if (j2 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
            long j4 = j2 - j;
            if (j4 < 0) {
                reportBadRequest(j4);
                j3 = 0;
            } else {
                j3 = j4;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(t, j2, j3));
        return j3;
    }

    public static <T> Subscription scalarSubscription(CoreSubscriber<? super T> coreSubscriber, T t) {
        return new ScalarSubscription(coreSubscriber, t);
    }

    public static <T> CoreSubscriber<T> serialize(CoreSubscriber<? super T> coreSubscriber) {
        return new SerializedSubscriber(coreSubscriber);
    }

    public static <F> boolean set(AtomicReferenceFieldUpdater<F, Subscription> atomicReferenceFieldUpdater, F f, Subscription subscription) {
        Subscription subscription2;
        do {
            subscription2 = atomicReferenceFieldUpdater.get(f);
            if (subscription2 == CancelledSubscription.a) {
                subscription.cancel();
                return false;
            }
        } while (!androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, f, subscription2, subscription));
        if (subscription2 == null) {
            return true;
        }
        subscription2.cancel();
        return true;
    }

    public static <F> boolean setOnce(AtomicReferenceFieldUpdater<F, Subscription> atomicReferenceFieldUpdater, F f, Subscription subscription) {
        Objects.requireNonNull(subscription, "subscription");
        Subscription subscription2 = atomicReferenceFieldUpdater.get(f);
        CancelledSubscription cancelledSubscription = CancelledSubscription.a;
        if (subscription2 == cancelledSubscription) {
            subscription.cancel();
            return false;
        }
        if (subscription2 != null) {
            subscription.cancel();
            reportSubscriptionSet();
            return false;
        }
        if (androidx.concurrent.futures.a.a(atomicReferenceFieldUpdater, f, (Object) null, subscription)) {
            return true;
        }
        if (atomicReferenceFieldUpdater.get(f) == cancelledSubscription) {
            subscription.cancel();
            return false;
        }
        subscription.cancel();
        reportSubscriptionSet();
        return false;
    }

    public static long subOrZero(long j, long j2) {
        long j3 = j - j2;
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    public static int t(int i) {
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return i - (i >> 2);
    }

    public static <F> boolean terminate(AtomicReferenceFieldUpdater<F, Subscription> atomicReferenceFieldUpdater, F f) {
        Subscription andSet;
        Subscription subscription = atomicReferenceFieldUpdater.get(f);
        CancelledSubscription cancelledSubscription = CancelledSubscription.a;
        if (subscription == cancelledSubscription || (andSet = atomicReferenceFieldUpdater.getAndSet(f, cancelledSubscription)) == null || andSet == cancelledSubscription) {
            return false;
        }
        andSet.cancel();
        return true;
    }

    public static <T> Fuseable.ConditionalSubscriber<? super T> toConditionalSubscriber(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "actual");
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? (Fuseable.ConditionalSubscriber) coreSubscriber : new ConditionalSubscriberAdapter(coreSubscriber);
    }

    public static <T> CoreSubscriber<? super T> toCoreSubscriber(Subscriber<? super T> subscriber) {
        Objects.requireNonNull(subscriber, "actual");
        return subscriber instanceof CoreSubscriber ? (CoreSubscriber) subscriber : new StrictSubscriber(subscriber);
    }

    public static int u(int i, int i2) {
        if (i2 <= 0) {
            return i;
        }
        if (i2 >= i) {
            return t(i);
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return i2;
    }

    public static long v(int i) {
        if (i == Integer.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        return i;
    }

    public static boolean validate(@Nullable Subscription subscription, Subscription subscription2) {
        Objects.requireNonNull(subscription2, "Subscription cannot be null");
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        return false;
    }

    public static Throwable w(Throwable th) {
        return Exceptions.isBubbling(th) ? th : Exceptions.unwrap(th);
    }

    public static <T> long addCap(AtomicLongFieldUpdater<T> atomicLongFieldUpdater, T t, long j) {
        long j2;
        do {
            j2 = atomicLongFieldUpdater.get(t);
            if (j2 == Long.MAX_VALUE) {
                return Long.MAX_VALUE;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(t, j2, addCap(j2, j)));
        return j2;
    }

    public static <O> Function<? super Publisher<O>, ? extends Publisher<O>> lift(Predicate<Scannable> predicate, BiFunction<Scannable, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super O>> biFunction) {
        return LiftFunction.g(predicate, biFunction);
    }

    public static <O> Function<? super Publisher<O>, ? extends Publisher<O>> liftPublisher(Predicate<Publisher> predicate, BiFunction<Publisher, ? super CoreSubscriber<? super O>, ? extends CoreSubscriber<? super O>> biFunction) {
        return LiftFunction.f(predicate, biFunction);
    }

    public static Throwable onOperatorError(@Nullable Subscription subscription, Throwable th, Context context) {
        return onOperatorError(subscription, th, null, context);
    }

    public static RuntimeException onRejectedExecution(Throwable th, @Nullable Subscription subscription, @Nullable Throwable th2, @Nullable Object obj, Context context) {
        if (context.hasKey("reactor.onRejectedExecution.local")) {
            context = context.put("reactor.onOperatorError.local", context.get("reactor.onRejectedExecution.local"));
        }
        RejectedExecutionException rejectedExecutionExceptionFailWithRejected = Exceptions.failWithRejected(th);
        if (th2 != null) {
            rejectedExecutionExceptionFailWithRejected.addSuppressed(th2);
        }
        return obj != null ? Exceptions.propagate(onOperatorError(subscription, rejectedExecutionExceptionFailWithRejected, obj, context)) : Exceptions.propagate(onOperatorError(subscription, rejectedExecutionExceptionFailWithRejected, context));
    }

    public static <T> Subscription scalarSubscription(CoreSubscriber<? super T> coreSubscriber, T t, String str) {
        return new ScalarSubscription(coreSubscriber, t, str);
    }

    public static Throwable onOperatorError(@Nullable Subscription subscription, Throwable th, @Nullable Object obj, Context context) {
        Exceptions.throwIfFatal(th);
        if (subscription != null) {
            subscription.cancel();
        }
        Throwable thUnwrap = Exceptions.unwrap(th);
        BiFunction<? super Throwable, Object, ? extends Throwable> biFunction = (BiFunction) context.getOrDefault("reactor.onOperatorError.local", null);
        if (biFunction == null) {
            biFunction = Hooks.c;
        }
        if (biFunction == null) {
            return (obj == null || obj == thUnwrap || !(obj instanceof Throwable)) ? thUnwrap : Exceptions.addSuppressed(thUnwrap, (Throwable) obj);
        }
        return biFunction.apply(th, obj);
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        reportBadRequest(j);
        return false;
    }

    public static void onDiscardMultiple(@Nullable Collection<?> collection, Context context) {
        Consumer consumer;
        if (collection == null || (consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null)) == null) {
            return;
        }
        try {
            if (collection.isEmpty()) {
                return;
            }
            for (Object obj : collection) {
                if (obj != null) {
                    try {
                        consumer.accept(obj);
                    } catch (Throwable th) {
                        b.warn("Error while discarding element from a Collection, continuing with next element", th);
                    }
                }
            }
        } catch (Throwable th2) {
            b.warn("Error while discarding collection, stopping", th2);
        }
    }

    @Nullable
    public static <T> Throwable onNextError(@Nullable T t, Throwable th, Context context) {
        Throwable thW = w(th);
        OnNextFailureStrategy onNextFailureStrategyR = r(context);
        if (onNextFailureStrategyR.test(thW, (Object) t)) {
            return onNextFailureStrategyR.process(thW, t, context);
        }
        return onOperatorError(null, thW, t, context);
    }

    public static class MonoInnerProducerBase<O> implements InnerProducer<O> {
        public static final AtomicIntegerFieldUpdater<MonoInnerProducerBase> d = AtomicIntegerFieldUpdater.newUpdater(MonoInnerProducerBase.class, "c");
        public final CoreSubscriber<? super O> a;
        public O b;
        public volatile int c;

        public MonoInnerProducerBase(CoreSubscriber<? super O> coreSubscriber) {
            this.a = coreSubscriber;
        }

        public static boolean K(int i) {
            return (i & 4) == 4;
        }

        private static boolean L(int i) {
            return (i & 2) == 2;
        }

        private static boolean M(int i) {
            return (i & 1) == 1;
        }

        private static boolean N(int i) {
            return i == 128;
        }

        public final void O(@Nullable O o) {
            int i;
            this.b = o;
            do {
                i = this.c;
                if (N(i)) {
                    u();
                    return;
                }
            } while (!d.compareAndSet(this, i, i | 1));
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super O> actual() {
            return this.a;
        }

        public final void b(@Nullable O o) {
            Operators.onDiscard(o, this.a.currentContext());
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            int andSet = d.getAndSet(this, 128);
            if (N(andSet)) {
                return;
            }
            H();
            if (!M(andSet) || (andSet & 6) == 6) {
                return;
            }
            u();
        }

        public final void complete(O o) {
            int i;
            do {
                i = this.c;
                if (N(i)) {
                    b(o);
                    return;
                }
                if (L(i) && d.compareAndSet(this, i, i | 5)) {
                    this.b = null;
                    I(o);
                    this.a.onNext(o);
                    this.a.onComplete();
                    return;
                }
                this.b = o;
            } while (!d.compareAndSet(this, i, i | 5));
        }

        public final boolean isCancelled() {
            return this.c == 128;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            int i;
            if (Operators.validate(j)) {
                do {
                    i = this.c;
                    if (N(i) || L(i)) {
                        return;
                    }
                } while (!d.compareAndSet(this, i, i | 2));
                J(j);
                if (M(i) && K(i)) {
                    O o = this.b;
                    this.b = null;
                    I(o);
                    this.a.onNext(o);
                    this.a.onComplete();
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(K(this.c));
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            return super.scanUnsafe(attr);
        }

        public final void u() {
            b(this.b);
            this.b = null;
        }

        public final void complete() {
            while (true) {
                int i = this.c;
                if (N(i)) {
                    return;
                }
                if (d.compareAndSet(this, i, i | 4)) {
                    if (M(i) && L(i)) {
                        O o = this.b;
                        this.b = null;
                        I(o);
                        this.a.onNext(o);
                        this.a.onComplete();
                        return;
                    }
                    if (!M(i)) {
                        this.a.onComplete();
                        return;
                    } else if (!L(i)) {
                        return;
                    }
                }
            }
        }

        public void H() {
        }

        public void I(O o) {
        }

        public void J(long j) {
        }
    }

    public static void onDiscardMultiple(@Nullable Iterator<?> it, boolean z, Context context) {
        final Consumer consumer;
        if (it == null || !z || (consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null)) == null) {
            return;
        }
        try {
            it.forEachRemaining(new Consumer() { // from class: reactor.core.publisher.r4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Operators.l(consumer, obj);
                }
            });
        } catch (Throwable th) {
            b.warn("Error while discarding Iterator, stopping", th);
        }
    }

    public static void onDiscardMultiple(@Nullable Spliterator<?> spliterator, boolean z, Context context) {
        final Consumer consumer;
        if (spliterator == null || !z || (consumer = (Consumer) context.getOrDefault("reactor.onDiscard.local", null)) == null) {
            return;
        }
        try {
            spliterator.forEachRemaining(new Consumer() { // from class: reactor.core.publisher.n4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Operators.m(consumer, obj);
                }
            });
        } catch (Throwable th) {
            b.warn("Error while discarding Spliterator, stopping", th);
        }
    }

    public static final class CancelledSubscription implements Subscription, Scannable {
        public static final CancelledSubscription a = new CancelledSubscription();

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.TRUE;
            }
            return null;
        }

        @Override // reactor.core.Scannable
        public String stepName() {
            return "cancelledSubscription";
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
        }
    }

    public static final class DrainSubscriber<T> implements CoreSubscriber<T> {
        public static final DrainSubscriber a = new DrainSubscriber();

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return Context.empty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            Operators.onErrorDropped(Exceptions.errorCallbackNotImplemented(th), Context.empty());
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            subscription.request(Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(Object obj) {
        }
    }

    public static final class EmptySubscription implements Fuseable.QueueSubscription<Object>, Scannable {
        public static final EmptySubscription a = new EmptySubscription();
        public static final EmptySubscription b = new EmptySubscription();

        @Override // java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // java.util.Queue
        @Nullable
        public Object poll() {
            return null;
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return 0;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.TRUE;
            }
            return null;
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // reactor.core.Scannable
        public String stepName() {
            return "emptySubscription";
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
        }

        @Override // java.util.Collection
        public void clear() {
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
        }
    }

    public static class MonoSubscriber<I, O> implements InnerOperator<I, O>, Fuseable, Fuseable.QueueSubscription<O> {
        public static final AtomicIntegerFieldUpdater<MonoSubscriber> b = AtomicIntegerFieldUpdater.newUpdater(MonoSubscriber.class, "a");
        public volatile int a;
        protected final CoreSubscriber<? super O> actual;

        @Nullable
        protected O value;

        public MonoSubscriber(CoreSubscriber<? super O> coreSubscriber) {
            this.actual = coreSubscriber;
        }

        @Override // reactor.core.publisher.InnerProducer
        public final CoreSubscriber<? super O> actual() {
            return this.actual;
        }

        public void cancel() {
            O o = this.value;
            this.value = null;
            b.set(this, 4);
            discard(o);
        }

        @Override // java.util.Collection
        public final void clear() {
            this.value = null;
        }

        public final void complete(@Nullable O o) {
            while (true) {
                int i = this.a;
                if ((i & (-3)) != 0) {
                    this.value = null;
                    discard(o);
                    return;
                } else {
                    if (i == 2 && b.compareAndSet(this, 2, 3)) {
                        this.value = null;
                        CoreSubscriber<? super O> coreSubscriber = this.actual;
                        coreSubscriber.onNext(o);
                        coreSubscriber.onComplete();
                        return;
                    }
                    setValue(o);
                    if (i == 0 && b.compareAndSet(this, 0, 1)) {
                        return;
                    }
                }
            }
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public /* bridge */ /* synthetic */ Context currentContext() {
            return super.currentContext();
        }

        public void discard(@Nullable O o) {
            Operators.onDiscard(o, this.actual.currentContext());
        }

        public final boolean isCancelled() {
            return this.a == 4;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.actual.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.actual.onError(th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public void onNext(I i) {
            setValue(i);
        }

        @Override // java.util.Queue
        @Nullable
        public final O poll() {
            return null;
        }

        public void request(long j) {
            if (Operators.validate(j)) {
                do {
                    int i = this.a;
                    if (i == 4 || (i & (-2)) != 0) {
                        return;
                    }
                    if (i == 1 && b.compareAndSet(this, 1, 3)) {
                        O o = this.value;
                        if (o != null) {
                            this.value = null;
                            CoreSubscriber<? super O> coreSubscriber = this.actual;
                            coreSubscriber.onNext(o);
                            coreSubscriber.onComplete();
                            return;
                        }
                        return;
                    }
                } while (!b.compareAndSet(this, 0, 2));
            }
        }

        public int requestFusion(int i) {
            return 0;
        }

        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(isCancelled());
            }
            if (attr != Scannable.Attr.TERMINATED) {
                if (attr == Scannable.Attr.PREFETCH) {
                    return Integer.MAX_VALUE;
                }
                return super.scanUnsafe(attr);
            }
            boolean z = true;
            if (this.a != 3 && this.a != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }

        public void setValue(@Nullable O o) {
            if (b.get(this) == 4) {
                discard(o);
            } else {
                this.value = o;
            }
        }

        @Override // java.util.Collection
        public int size() {
            return !isEmpty() ? 1 : 0;
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
        }
    }
}
