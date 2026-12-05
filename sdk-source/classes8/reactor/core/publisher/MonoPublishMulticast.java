package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoPublishMulticast<T, R> extends InternalMonoOperator<T, R> implements Fuseable {
    public final Function<? super Mono<T>, ? extends Mono<? extends R>> c;

    public static final class MonoPublishMulticaster<T> extends Mono<T> implements InnerConsumer<T>, FluxPublishMulticast.PublishMulticasterParent {
        public static final AtomicReferenceFieldUpdater<MonoPublishMulticaster, Subscription> j = AtomicReferenceFieldUpdater.newUpdater(MonoPublishMulticaster.class, Subscription.class, "b");
        public static final AtomicIntegerFieldUpdater<MonoPublishMulticaster> k = AtomicIntegerFieldUpdater.newUpdater(MonoPublishMulticaster.class, "c");
        public static final AtomicReferenceFieldUpdater<MonoPublishMulticaster, PublishMulticastInner[]> l = AtomicReferenceFieldUpdater.newUpdater(MonoPublishMulticaster.class, PublishMulticastInner[].class, "d");
        public static final PublishMulticastInner[] m = new PublishMulticastInner[0];
        public static final PublishMulticastInner[] n = new PublishMulticastInner[0];
        public volatile Subscription b;
        public volatile int c;
        public volatile PublishMulticastInner<T>[] d;
        public volatile boolean e;

        @Nullable
        public T f;
        public Throwable g;
        public volatile boolean h;
        public final Context i;

        public MonoPublishMulticaster(Context context) {
            l.lazySet(this, m);
            this.i = context;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.i;
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of((Object[]) this.d);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.e = true;
            x1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.i);
                return;
            }
            this.g = th;
            this.e = true;
            x1();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.i);
                return;
            }
            this.f = t;
            this.e = true;
            x1();
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(j, this, subscription)) {
                this.h = true;
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.g;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return 1;
            }
            if (attr == Scannable.Attr.BUFFERED) {
                return Integer.valueOf(this.f != null ? 1 : 0);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            PublishMulticastInner<T> publishMulticastInner = new PublishMulticastInner<>(this, coreSubscriber);
            coreSubscriber.onSubscribe(publishMulticastInner);
            if (w1(publishMulticastInner)) {
                if (publishMulticastInner.c == 1) {
                    y1(publishMulticastInner);
                    return;
                } else {
                    x1();
                    return;
                }
            }
            Throwable th = this.g;
            if (th != null) {
                coreSubscriber.onError(th);
            } else {
                coreSubscriber.onComplete();
            }
        }

        @Override // reactor.core.publisher.FluxPublishMulticast.PublishMulticasterParent
        public void terminate() {
            Operators.terminate(j, this);
            if (k.getAndIncrement(this) == 0 && this.h) {
                this.f = null;
            }
        }

        public boolean w1(PublishMulticastInner<T> publishMulticastInner) {
            PublishMulticastInner<T>[] publishMulticastInnerArr;
            PublishMulticastInner[] publishMulticastInnerArr2;
            do {
                publishMulticastInnerArr = this.d;
                if (publishMulticastInnerArr == n) {
                    return false;
                }
                int length = publishMulticastInnerArr.length;
                publishMulticastInnerArr2 = new PublishMulticastInner[length + 1];
                System.arraycopy(publishMulticastInnerArr, 0, publishMulticastInnerArr2, 0, length);
                publishMulticastInnerArr2[length] = publishMulticastInner;
            } while (!androidx.concurrent.futures.a.a(l, this, publishMulticastInnerArr, publishMulticastInnerArr2));
            return true;
        }

        public void x1() {
            if (k.getAndIncrement(this) != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                if (this.h) {
                    if (this.b == Operators.cancelledSubscription()) {
                        this.f = null;
                        return;
                    }
                    T t = this.f;
                    if (this.d.length != 0) {
                        if (this.b == Operators.cancelledSubscription()) {
                            this.f = null;
                            return;
                        }
                        PublishMulticastInner[] andSet = l.getAndSet(this, n);
                        int length = andSet.length;
                        Throwable th = this.g;
                        int i = 0;
                        if (th != null) {
                            while (i < length) {
                                andSet[i].b.onError(th);
                                i++;
                            }
                            return;
                        } else if (t == null) {
                            while (i < length) {
                                andSet[i].b.onComplete();
                                i++;
                            }
                            return;
                        } else {
                            while (i < length) {
                                andSet[i].b.onNext(t);
                                andSet[i].b.onComplete();
                                i++;
                            }
                            this.f = null;
                            return;
                        }
                    }
                }
                iAddAndGet = k.addAndGet(this, -iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void y1(PublishMulticastInner<T> publishMulticastInner) {
            PublishMulticastInner<T>[] publishMulticastInnerArr;
            PublishMulticastInner[] publishMulticastInnerArr2;
            do {
                publishMulticastInnerArr = this.d;
                if (publishMulticastInnerArr == n || publishMulticastInnerArr == m) {
                    return;
                }
                int length = publishMulticastInnerArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (publishMulticastInnerArr[i] == publishMulticastInner) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    publishMulticastInnerArr2 = m;
                } else {
                    PublishMulticastInner[] publishMulticastInnerArr3 = new PublishMulticastInner[length - 1];
                    System.arraycopy(publishMulticastInnerArr, 0, publishMulticastInnerArr3, 0, i);
                    System.arraycopy(publishMulticastInnerArr, i + 1, publishMulticastInnerArr3, i, (length - i) - 1);
                    publishMulticastInnerArr2 = publishMulticastInnerArr3;
                }
            } while (!androidx.concurrent.futures.a.a(l, this, publishMulticastInnerArr, publishMulticastInnerArr2));
        }
    }

    public static final class PublishMulticastInner<T> implements InnerProducer<T> {
        public static final AtomicIntegerFieldUpdater<PublishMulticastInner> d = AtomicIntegerFieldUpdater.newUpdater(PublishMulticastInner.class, "c");
        public final MonoPublishMulticaster<T> a;
        public final CoreSubscriber<? super T> b;
        public volatile int c;

        public PublishMulticastInner(MonoPublishMulticaster<T> monoPublishMulticaster, CoreSubscriber<? super T> coreSubscriber) {
            this.a = monoPublishMulticaster;
            this.b = coreSubscriber;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.b;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (d.compareAndSet(this, 0, 1)) {
                this.a.y1(this);
                this.a.x1();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (Operators.validate(j)) {
                this.a.x1();
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.c == 1);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoPublishMulticast(Mono<? extends T> mono, Function<? super Mono<T>, ? extends Mono<? extends R>> function) {
        super(mono);
        Objects.requireNonNull(function, "transform");
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        MonoPublishMulticaster monoPublishMulticaster = new MonoPublishMulticaster(coreSubscriber.currentContext());
        Mono<? extends R> monoApply = this.c.apply(Mono.fromDirect(monoPublishMulticaster));
        Objects.requireNonNull(monoApply, "The transform returned a null Mono");
        Mono<? extends R> mono = monoApply;
        if (mono instanceof Fuseable) {
            mono.subscribe((CoreSubscriber<? super Object>) new FluxPublishMulticast.CancelFuseableMulticaster(coreSubscriber, monoPublishMulticaster));
        } else {
            mono.subscribe((CoreSubscriber<? super Object>) new FluxPublishMulticast.CancelMulticaster(coreSubscriber, monoPublishMulticaster));
        }
        return monoPublishMulticaster;
    }
}
