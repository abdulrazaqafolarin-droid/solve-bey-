package com.azure.core.util;

import java.nio.ByteBuffer;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class BufferedFluxByteBuffer extends Flux<ByteBuffer> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Flux<ByteBuffer> f1244g;

    public void subscribe(CoreSubscriber<? super ByteBuffer> coreSubscriber) {
        this.f1244g.subscribe(coreSubscriber);
    }
}
