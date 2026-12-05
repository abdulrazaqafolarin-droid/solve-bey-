package reactor.core.publisher;

import java.util.ArrayList;
import java.util.List;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCollectList<T> extends MonoFromFluxOperator<T, List<T>> implements Fuseable {

    public static final class MonoCollectListSubscriber<T> extends Operators.MonoSubscriber<T, List<T>> {
        public List<T> c;
        public Subscription d;
        public boolean e;

        public MonoCollectListSubscriber(CoreSubscriber<? super List<T>> coreSubscriber) {
            super(coreSubscriber);
            this.c = new ArrayList();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void discard(List<T> list) {
            Operators.onDiscardMultiple(list, this.actual.currentContext());
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            List<T> list;
            int andSet = Operators.MonoSubscriber.b.getAndSet(this, 4);
            if (andSet != 4) {
                this.d.cancel();
            }
            synchronized (this) {
                list = null;
                if (andSet <= 2) {
                    try {
                        List<T> list2 = this.c;
                        this.value = null;
                        this.c = null;
                        list = list2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            if (list != null) {
                discard(list);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            List<T> list;
            if (this.e) {
                return;
            }
            this.e = true;
            synchronized (this) {
                list = this.c;
                this.c = null;
            }
            if (list != null) {
                complete(list);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            List<T> list;
            if (this.e) {
                Operators.onErrorDropped(th, this.actual.currentContext());
                return;
            }
            this.e = true;
            synchronized (this) {
                list = this.c;
                this.c = null;
            }
            discard(list);
            this.actual.onError(th);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                try {
                    List<T> list = this.c;
                    if (list != null) {
                        list.add(t);
                    } else {
                        Operators.onDiscard(t, this.actual.currentContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoCollectList(Flux<? extends T> flux) {
        super(flux);
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super List<T>> coreSubscriber) {
        return new MonoCollectListSubscriber(coreSubscriber);
    }
}
