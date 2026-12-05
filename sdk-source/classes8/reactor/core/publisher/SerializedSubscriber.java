package reactor.core.publisher;

import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SerializedSubscriber<T> implements InnerOperator<T, T> {
    public final CoreSubscriber<? super T> a;
    public boolean b;
    public boolean c;
    public volatile boolean d;
    public volatile boolean e;
    public LinkedArrayNode<T> f;
    public LinkedArrayNode<T> g;
    public Throwable h;
    public Subscription i;

    public static final class LinkedArrayNode<T> {
        public final T[] a;
        public int b;
        public LinkedArrayNode<T> c;

        public LinkedArrayNode(T t) {
            T[] tArr = (T[]) new Object[16];
            this.a = tArr;
            tArr[0] = t;
            this.b = 1;
        }
    }

    public SerializedSubscriber(CoreSubscriber<? super T> coreSubscriber) {
        this.a = coreSubscriber;
    }

    public void H(T t) {
        if (this.e) {
            Operators.onDiscard(t, this.a.currentContext());
            return;
        }
        LinkedArrayNode<T> linkedArrayNode = this.g;
        if (linkedArrayNode == null) {
            LinkedArrayNode<T> linkedArrayNode2 = new LinkedArrayNode<>(t);
            this.f = linkedArrayNode2;
            this.g = linkedArrayNode2;
        } else {
            int i = linkedArrayNode.b;
            if (i == 16) {
                LinkedArrayNode<T> linkedArrayNode3 = new LinkedArrayNode<>(t);
                linkedArrayNode.c = linkedArrayNode3;
                this.g = linkedArrayNode3;
            } else {
                T[] tArr = linkedArrayNode.a;
                linkedArrayNode.b = i + 1;
                tArr[i] = t;
            }
        }
        if (this.e) {
            Operators.onDiscard(t, this.a.currentContext());
        }
    }

    public void I(CoreSubscriber<? super T> coreSubscriber) {
        while (!this.e) {
            synchronized (this) {
                try {
                    if (this.e) {
                        b(this.f);
                        return;
                    }
                    if (!this.c) {
                        this.b = false;
                        return;
                    }
                    this.c = false;
                    boolean z = this.d;
                    Throwable th = this.h;
                    this.f = null;
                    this.g = null;
                    for (LinkedArrayNode<T> linkedArrayNode = this.f; linkedArrayNode != null; linkedArrayNode = linkedArrayNode.c) {
                        T[] tArr = linkedArrayNode.a;
                        int i = linkedArrayNode.b;
                        for (int i2 = 0; i2 < i; i2++) {
                            if (this.e) {
                                synchronized (this) {
                                    b(linkedArrayNode);
                                }
                                return;
                            }
                            coreSubscriber.onNext(tArr[i2]);
                        }
                    }
                    if (this.e) {
                        synchronized (this) {
                            b(this.f);
                        }
                        return;
                    } else if (th != null) {
                        coreSubscriber.onError(th);
                        return;
                    } else if (z) {
                        coreSubscriber.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (this) {
            b(this.f);
        }
    }

    @Override // reactor.core.publisher.InnerProducer
    public CoreSubscriber<? super T> actual() {
        return this.a;
    }

    public final void b(LinkedArrayNode<T> linkedArrayNode) {
        LinkedArrayNode<T> linkedArrayNode2;
        while (true) {
            LinkedArrayNode<T> linkedArrayNode3 = linkedArrayNode;
            while (linkedArrayNode != null) {
                for (int i = 0; i < linkedArrayNode.b; i++) {
                    Operators.onDiscard(linkedArrayNode.a[i], this.a.currentContext());
                }
                linkedArrayNode = linkedArrayNode.c;
                if (linkedArrayNode == null && (linkedArrayNode2 = this.f) != linkedArrayNode3) {
                    linkedArrayNode = linkedArrayNode2;
                }
            }
            return;
        }
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.e = true;
        this.i.cancel();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.e || this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.e && !this.d) {
                    this.d = true;
                    if (this.b) {
                        this.c = true;
                    } else {
                        this.a.onComplete();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.e || this.d) {
            return;
        }
        synchronized (this) {
            try {
                if (!this.e && !this.d) {
                    this.d = true;
                    this.h = th;
                    if (this.b) {
                        this.c = true;
                    } else {
                        this.a.onError(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        if (this.e) {
            Operators.onDiscard(t, this.a.currentContext());
            return;
        }
        if (this.d) {
            Operators.onNextDropped(t, this.a.currentContext());
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    Operators.onDiscard(t, this.a.currentContext());
                    return;
                }
                if (this.d) {
                    Operators.onNextDropped(t, this.a.currentContext());
                    return;
                }
                if (this.b) {
                    H(t);
                    this.c = true;
                } else {
                    this.b = true;
                    this.a.onNext(t);
                    I(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (Operators.validate(this.i, subscription)) {
            this.i = subscription;
            this.a.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        this.i.request(j);
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.i;
        }
        if (attr == Scannable.Attr.ERROR) {
            return this.h;
        }
        if (attr == Scannable.Attr.BUFFERED) {
            return Integer.valueOf(u());
        }
        if (attr == Scannable.Attr.CAPACITY) {
            return 16;
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(this.e);
        }
        return attr == Scannable.Attr.TERMINATED ? Boolean.valueOf(this.d) : super.scanUnsafe(attr);
    }

    public int u() {
        LinkedArrayNode<T> linkedArrayNode = this.g;
        if (linkedArrayNode != null) {
            return linkedArrayNode.b;
        }
        return 0;
    }
}
