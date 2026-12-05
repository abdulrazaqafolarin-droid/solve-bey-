package reactor.core.publisher;

import java.util.function.BiFunction;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class ContextTrackingFunctionWrapper<T, V> implements Function<Publisher<T>, CorePublisher<V>> {
    public final Function<? super Publisher<T>, ? extends Publisher<V>> a;
    public final String b;

    public ContextTrackingFunctionWrapper(Function<? super Publisher<T>, ? extends Publisher<V>> function) {
        this(function, function.toString());
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CorePublisher<V> apply(Publisher<T> publisher) {
        final String str = "reactor.core.context.marker." + System.identityHashCode(publisher);
        final Publisher<V> publisherApply = this.a.apply((Publisher) Operators.liftPublisher(new BiFunction() { // from class: reactor.core.publisher.c
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.c(str, (Publisher) obj, (CoreSubscriber) obj2);
            }
        }).apply(publisher));
        return new CorePublisher<V>() { // from class: reactor.core.publisher.ContextTrackingFunctionWrapper.1
            @Override // reactor.core.CorePublisher
            public void subscribe(CoreSubscriber<? super V> coreSubscriber) {
                FluxContextWrite.ContextWriteSubscriber contextWriteSubscriber = new FluxContextWrite.ContextWriteSubscriber(coreSubscriber, coreSubscriber.currentContext().put(str, Boolean.TRUE));
                Publisher publisher2 = publisherApply;
                if (publisher2 instanceof CorePublisher) {
                    ((CorePublisher) publisher2).subscribe((CoreSubscriber) contextWriteSubscriber);
                } else {
                    publisher2.subscribe(contextWriteSubscriber);
                }
            }

            @Override // org.reactivestreams.Publisher
            public void subscribe(Subscriber<? super V> subscriber) {
                subscribe((CoreSubscriber) Operators.toCoreSubscriber(subscriber));
            }
        };
    }

    public final /* synthetic */ CoreSubscriber c(String str, Publisher publisher, CoreSubscriber coreSubscriber) {
        Context contextCurrentContext = coreSubscriber.currentContext();
        if (contextCurrentContext.hasKey(str)) {
            return new FluxContextWrite.ContextWriteSubscriber(coreSubscriber, contextCurrentContext.delete(str));
        }
        throw new IllegalStateException("Context loss after applying " + this.b);
    }

    public ContextTrackingFunctionWrapper(Function<? super Publisher<T>, ? extends Publisher<V>> function, String str) {
        this.a = function;
        this.b = str;
    }
}
