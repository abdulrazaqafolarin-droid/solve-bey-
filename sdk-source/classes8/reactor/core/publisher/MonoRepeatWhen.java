package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoRepeatWhen<T> extends FluxFromMonoOperator<T, T> {
    public final Function<? super Flux<Long>, ? extends Publisher<?>> i;

    public MonoRepeatWhen(Mono<? extends T> mono, Function<? super Flux<Long>, ? extends Publisher<?>> function) {
        super(mono);
        Objects.requireNonNull(function, "whenSourceFactory");
        this.i = function;
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        FluxRepeatWhen.RepeatWhenOtherSubscriber repeatWhenOtherSubscriber = new FluxRepeatWhen.RepeatWhenOtherSubscriber();
        CoreSubscriber coreSubscriberSerialize = Operators.serialize(coreSubscriber);
        FluxRepeatWhen.RepeatWhenMainSubscriber<?> repeatWhenMainSubscriber = new FluxRepeatWhen.RepeatWhenMainSubscriber<>(coreSubscriberSerialize, repeatWhenOtherSubscriber.h, this.g);
        repeatWhenOtherSubscriber.g = repeatWhenMainSubscriber;
        coreSubscriberSerialize.onSubscribe(repeatWhenMainSubscriber);
        try {
            Publisher<?> publisherApply = this.i.apply(repeatWhenOtherSubscriber);
            Objects.requireNonNull(publisherApply, "The whenSourceFactory returned a null Publisher");
            publisherApply.subscribe(repeatWhenOtherSubscriber);
            if (repeatWhenMainSubscriber.i) {
                return null;
            }
            return repeatWhenMainSubscriber;
        } catch (Throwable th) {
            coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
            return null;
        }
    }
}
