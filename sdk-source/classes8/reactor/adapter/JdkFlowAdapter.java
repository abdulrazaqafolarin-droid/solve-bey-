package reactor.adapter;

import java.util.concurrent.Flow;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public abstract class JdkFlowAdapter {

    public static class FlowPublisherAsFlux<T> extends Flux<T> implements Scannable {
        public final Flow.Publisher<T> g;

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return null;
        }

        @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
        public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
            this.g.subscribe(new SubscriberToRS(coreSubscriber));
        }

        public FlowPublisherAsFlux(Flow.Publisher<T> publisher) {
            this.g = publisher;
        }
    }

    public static class FlowSubscriber<T> implements CoreSubscriber<T>, Flow.Subscription {
        public final Flow.Subscriber<? super T> a;
        public Subscription b;

        public FlowSubscriber(Flow.Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void cancel() {
            this.b.cancel();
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
            this.b = subscription;
            this.a.onSubscribe(this);
        }

        @Override // java.util.concurrent.Flow.Subscription
        public void request(long j) {
            this.b.request(j);
        }
    }

    public static class PublisherAsFlowPublisher<T> implements Flow.Publisher<T> {
        public final Publisher<T> a;

        @Override // java.util.concurrent.Flow.Publisher
        public void subscribe(Flow.Subscriber<? super T> subscriber) {
            this.a.subscribe(new FlowSubscriber(subscriber));
        }

        public PublisherAsFlowPublisher(Publisher<T> publisher) {
            this.a = publisher;
        }
    }

    public static class SubscriberToRS<T> implements Flow.Subscriber<T>, Subscription {
        public final Subscriber<? super T> a;
        public Flow.Subscription b;

        public SubscriberToRS(Subscriber<? super T> subscriber) {
            this.a = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.b.cancel();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public void onSubscribe(Flow.Subscription subscription) {
            this.b = subscription;
            this.a.onSubscribe(this);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.b.request(j);
        }
    }

    public static <T> Flux<T> flowPublisherToFlux(Flow.Publisher<T> publisher) {
        return new FlowPublisherAsFlux(publisher);
    }

    public static <T> Flow.Publisher<T> publisherToFlowPublisher(Publisher<T> publisher) {
        return new PublisherAsFlowPublisher(publisher);
    }
}
