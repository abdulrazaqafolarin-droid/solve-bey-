package reactor.core.publisher;

import java.time.Duration;
import java.util.function.Consumer;
import reactor.core.Disposable;
import reactor.core.Fuseable;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class ConnectableFlux<T> extends Flux<T> {
    public static final Consumer<Disposable> g = new Consumer() { // from class: reactor.core.publisher.b
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ConnectableFlux.R1((Disposable) obj);
        }
    };

    public static /* synthetic */ void Q1(Disposable[] disposableArr, Disposable disposable) {
        disposableArr[0] = disposable;
    }

    public final Flux<T> autoConnect() {
        return autoConnect(1);
    }

    public final Disposable connect() {
        final Disposable[] disposableArr = {null};
        connect(new Consumer() { // from class: reactor.core.publisher.a
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ConnectableFlux.Q1(disposableArr, (Disposable) obj);
            }
        });
        return disposableArr[0];
    }

    public abstract void connect(Consumer<? super Disposable> consumer);

    public final Flux<T> refCount() {
        return refCount(1);
    }

    public final Flux<T> autoConnect(int i) {
        return autoConnect(i, g);
    }

    @Override // reactor.core.publisher.Flux
    public final ConnectableFlux<T> hide() {
        return new ConnectableFluxHide(this);
    }

    public final Flux<T> refCount(int i) {
        return Flux.onAssembly(new FluxRefCount(this, i));
    }

    public final Flux<T> autoConnect(int i, Consumer<? super Disposable> consumer) {
        if (i == 0) {
            connect(consumer);
            return this;
        }
        if (this instanceof Fuseable) {
            return Flux.onAssembly(new FluxAutoConnectFuseable(this, i, consumer));
        }
        return Flux.onAssembly(new FluxAutoConnect(this, i, consumer));
    }

    public final Flux<T> refCount(int i, Duration duration) {
        return refCount(i, duration, Schedulers.parallel());
    }

    public final Flux<T> refCount(int i, Duration duration, Scheduler scheduler) {
        return Flux.onAssembly(new FluxRefCountGrace(this, i, duration, scheduler));
    }

    public static /* synthetic */ void R1(Disposable disposable) {
    }
}
