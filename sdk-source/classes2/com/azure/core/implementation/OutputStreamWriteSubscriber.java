package com.azure.core.implementation;

import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.publisher.MonoSink;
import reactor.core.publisher.Operators;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class OutputStreamWriteSubscriber implements Subscriber<ByteBuffer> {
    public final MonoSink<Void> a;
    public final OutputStream b;
    public final ClientLogger c;
    public Subscription d;

    public OutputStreamWriteSubscriber(MonoSink<Void> monoSink, OutputStream outputStream, ClientLogger clientLogger) {
        this.a = monoSink;
        this.b = outputStream;
        this.c = clientLogger;
    }

    public void onComplete() {
        this.a.success();
    }

    public void onError(Throwable th) {
        this.d.cancel();
        this.a.error(this.c.logThrowableAsError(th));
    }

    public void onSubscribe(Subscription subscription) {
        if (Operators.validate(this.d, subscription)) {
            this.d = subscription;
            subscription.request(1L);
        }
    }

    public void onNext(ByteBuffer byteBuffer) {
        try {
            ImplUtils.writeByteBufferToStream(byteBuffer, this.b);
            this.d.request(1L);
        } catch (IOException e) {
            onError(new UncheckedIOException(e));
        }
    }
}
