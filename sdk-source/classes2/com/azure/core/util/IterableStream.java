package com.azure.core.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class IterableStream<T> implements Iterable<T> {
    public static final IterableStream<Object> c = new IterableStream<>(new ArrayList());
    public final Flux<T> a;
    public final Iterable<T> b;

    public IterableStream(Flux<T> flux) {
        Objects.requireNonNull(flux, "'flux' cannot be null.");
        this.a = flux;
        this.b = null;
    }

    public static <T> IterableStream<T> of(Iterable<T> iterable) {
        return iterable == null ? (IterableStream<T>) c : new IterableStream<>(iterable);
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        Flux<T> flux = this.a;
        return (flux != null ? flux.toIterable(1) : this.b).iterator();
    }

    public Stream<T> stream() {
        Flux<T> flux = this.a;
        return flux != null ? flux.toStream(1) : StreamSupport.stream(this.b.spliterator(), false);
    }

    public IterableStream(Iterable<T> iterable) {
        Objects.requireNonNull(iterable, "'iterable' cannot be null.");
        this.b = iterable;
        this.a = null;
    }
}
