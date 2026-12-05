package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.nio.ByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.util.concurrent.ExecutionException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.publisher.MonoSink;
import reactor.core.publisher.Operators;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class AsynchronousByteChannelWriteSubscriber implements Subscriber<ByteBuffer> {
    public static final ClientLogger e = new ClientLogger((Class<?>) AsynchronousByteChannelWriteSubscriber.class);
    public final AsynchronousByteChannel a;
    public final MonoSink<Void> b;
    public Subscription c;
    public boolean d = false;

    public AsynchronousByteChannelWriteSubscriber(AsynchronousByteChannel asynchronousByteChannel, MonoSink<Void> monoSink) {
        this.a = asynchronousByteChannel;
        this.b = monoSink;
    }

    public final void b(ByteBuffer byteBuffer) {
        while (byteBuffer.hasRemaining()) {
            try {
                this.a.write(byteBuffer).get();
            } catch (Exception e2) {
                if (e2 instanceof ExecutionException) {
                    onError(e2.getCause());
                    return;
                } else {
                    onError(e2);
                    return;
                }
            }
        }
    }

    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.b.success();
    }

    public void onError(Throwable th) {
        if (this.d) {
            Operators.onErrorDropped(th, Context.of(this.b.contextView()));
            return;
        }
        this.d = true;
        this.c.cancel();
        this.b.error(e.logThrowableAsError(th));
    }

    public void onSubscribe(Subscription subscription) {
        if (Operators.validate(this.c, subscription)) {
            this.c = subscription;
            subscription.request(1L);
        }
    }

    public void onNext(ByteBuffer byteBuffer) {
        if (this.d) {
            Operators.onNextDropped(byteBuffer, Context.of(this.b.contextView()));
            return;
        }
        if (!byteBuffer.hasRemaining()) {
            this.c.request(1L);
            return;
        }
        b(byteBuffer);
        if (this.d) {
            return;
        }
        this.c.request(1L);
    }
}
