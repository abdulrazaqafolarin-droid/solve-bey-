package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoIgnoreThen<T> extends Mono<T> implements Scannable {
    public final Publisher<?>[] b;
    public final Mono<T> c;

    public static final class ThenIgnoreMain<T> implements InnerOperator<T, T> {
        public static final AtomicIntegerFieldUpdater<ThenIgnoreMain> i = AtomicIntegerFieldUpdater.newUpdater(ThenIgnoreMain.class, "h");
        public final Publisher<?>[] a;
        public final Mono<T> b;
        public final CoreSubscriber<? super T> c;
        public T d;
        public int e;
        public Subscription f;
        public boolean g;
        public volatile int h;

        public ThenIgnoreMain(CoreSubscriber<? super T> coreSubscriber, Publisher<?>[] publisherArr, Mono<T> mono) {
            this.c = coreSubscriber;
            this.a = publisherArr;
            this.b = mono;
        }

        public static boolean H(int i2) {
            return (i2 & 8) == 8;
        }

        public static boolean I(int i2) {
            return i2 == 128;
        }

        public static boolean b(int i2) {
            return (i2 & 2) == 2;
        }

        public static boolean u(int i2) {
            return (i2 & 4) == 4;
        }

        public final int J() {
            int i2;
            do {
                i2 = this.h;
                if (i2 == 128) {
                    return i2;
                }
            } while (!i.compareAndSet(this, i2, 128));
            return i2;
        }

        public final int K() {
            int i2;
            do {
                i2 = this.h;
                if (i2 == 128) {
                    return i2;
                }
                if ((i2 & 4) == 4) {
                    return i2;
                }
            } while (!i.compareAndSet(this, i2, i2 | 4));
            return i2;
        }

        public final int L() {
            int i2;
            do {
                i2 = this.h;
                if (I(i2)) {
                    return i2;
                }
                if (!u(i2)) {
                    return i2;
                }
            } while (!i.compareAndSet(this, i2, i2 & (-5)));
            return i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void M() {
            Publisher<?>[] publisherArr = this.a;
            while (true) {
                int i2 = this.e;
                if (i2 == publisherArr.length) {
                    Mono<T> mono = this.b;
                    if (!(mono instanceof Callable)) {
                        mono.subscribe((CoreSubscriber) this);
                        return;
                    }
                    if (I(this.h)) {
                        return;
                    }
                    try {
                        Object objCall = ((Callable) mono).call();
                        if (objCall != null) {
                            onNext(objCall);
                        }
                        onComplete();
                        return;
                    } catch (Throwable th) {
                        onError(Operators.onOperatorError(th, currentContext()));
                        return;
                    }
                }
                Publisher<?> publisher = publisherArr[i2];
                if (!(publisher instanceof Callable)) {
                    publisher.subscribe(this);
                    return;
                } else {
                    if (I(this.h)) {
                        return;
                    }
                    try {
                        Operators.onDiscard(((Callable) publisher).call(), currentContext());
                        this.e = i2 + 1;
                    } catch (Throwable th2) {
                        onError(Operators.onOperatorError(th2, currentContext()));
                        return;
                    }
                }
            }
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.c;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (u(J())) {
                this.f.cancel();
            }
        }

        public final void complete(T t) {
            int i2;
            do {
                i2 = this.h;
                if (I(i2)) {
                    Operators.onDiscard(t, this.c.currentContext());
                    return;
                } else {
                    if (b(i2) && i.compareAndSet(this, i2, i2 | 24)) {
                        CoreSubscriber<? super T> coreSubscriber = this.c;
                        coreSubscriber.onNext(t);
                        coreSubscriber.onComplete();
                        return;
                    }
                    this.d = t;
                }
            } while (!i.compareAndSet(this, i2, i2 | 24));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                return;
            }
            if (this.e == this.a.length) {
                this.g = true;
                this.c.onComplete();
            } else {
                if (I(L())) {
                    return;
                }
                this.f = null;
                this.e++;
                M();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                Operators.onErrorDropped(th, actual().currentContext());
            } else {
                this.g = true;
                this.c.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g) {
                Operators.onDiscard(t, currentContext());
            } else if (this.e != this.a.length) {
                Operators.onDiscard(t, currentContext());
            } else {
                this.g = true;
                complete(t);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                if (I(K())) {
                    subscription.cancel();
                } else {
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            int i2;
            if (Operators.validate(j)) {
                do {
                    i2 = this.h;
                    if (I(i2) || b(i2)) {
                        return;
                    }
                } while (!i.compareAndSet(this, i2, i2 | 2));
                if (H(i2)) {
                    CoreSubscriber<? super T> coreSubscriber = this.c;
                    coreSubscriber.onNext(this.d);
                    coreSubscriber.onComplete();
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(I(this.h));
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoIgnoreThen(Publisher<?>[] publisherArr, Mono<T> mono) {
        Objects.requireNonNull(publisherArr, "ignore");
        this.b = publisherArr;
        Objects.requireNonNull(mono, "last");
        this.c = mono;
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        ThenIgnoreMain thenIgnoreMain = new ThenIgnoreMain(coreSubscriber, this.b, this.c);
        coreSubscriber.onSubscribe(thenIgnoreMain);
        thenIgnoreMain.M();
    }

    public <U> MonoIgnoreThen<U> w1(Mono<U> mono) {
        Objects.requireNonNull(mono, "newLast");
        Publisher<?>[] publisherArr = this.b;
        int length = publisherArr.length;
        Publisher[] publisherArr2 = new Publisher[length + 1];
        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
        publisherArr2[length] = this.c;
        return new MonoIgnoreThen<>(publisherArr2, mono);
    }
}
