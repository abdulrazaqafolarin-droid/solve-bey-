package com.azure.core.implementation.util;

import com.azure.core.util.FluxUtil;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.serializer.ObjectSerializer;
import com.azure.core.util.serializer.TypeReference;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.AsynchronousByteChannel;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import org.reactivestreams.Publisher;
import reactor.core.Exceptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class FileContent extends BinaryDataContent {
    public static final ClientLogger f = new ClientLogger((Class<?>) FileContent.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater<FileContent, byte[]> f1231g = AtomicReferenceFieldUpdater.newUpdater(FileContent.class, byte[].class, "e");
    public final Path a;
    public final int b;
    public final long c;
    public final long d;
    public volatile byte[] e;

    public FileContent(Path path, int i2, Long l, Long l2) {
        this(i(path), h(i2), k(l), j(l2, path.toFile().length(), k(l)));
    }

    private byte[] d() {
        if (this.d > 2147483639) {
            throw f.logExceptionAsError(new IllegalStateException("The content length is too large for a byte array. Content length is: " + this.d));
        }
        try {
            InputStream stream = toStream();
            try {
                int i2 = (int) this.d;
                byte[] bArr = new byte[i2];
                int i3 = 0;
                do {
                    int i4 = stream.read(bArr, i3, i2);
                    if (i4 < 0) {
                        throw f.logExceptionAsError(new IllegalStateException("Premature EOF. File was modified concurrently."));
                    }
                    i2 -= i4;
                    i3 += i4;
                    throw f.logExceptionAsError(new UncheckedIOException(e));
                } while (i2 > 0);
                stream.close();
                return bArr;
            } catch (Throwable th) {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ byte[] e(byte[] bArr) {
        return bArr == null ? d() : bArr;
    }

    public static /* synthetic */ void g(AsynchronousFileChannel asynchronousFileChannel) {
        try {
            asynchronousFileChannel.close();
        } catch (IOException e) {
            throw f.logExceptionAsError(Exceptions.propagate(e));
        }
    }

    public static int h(int i2) {
        if (i2 > 0) {
            return i2;
        }
        throw f.logExceptionAsError(new IllegalArgumentException("'chunkSize' cannot be less than or equal to 0."));
    }

    public static Path i(Path path) {
        Objects.requireNonNull(path, "'file' cannot be null.");
        if (path.toFile().exists()) {
            return path;
        }
        throw f.logExceptionAsError(new UncheckedIOException(new FileNotFoundException("File does not exist " + path)));
    }

    public static long j(Long l, long j2, long j3) {
        if (l != null && l.longValue() < 0) {
            throw f.logExceptionAsError(new IllegalArgumentException("'length' cannot be negative."));
        }
        long j4 = j2 - j3;
        return l == null ? j4 : Math.min(l.longValue(), j4);
    }

    public static long k(Long l) {
        if (l != null && l.longValue() < 0) {
            throw f.logExceptionAsError(new IllegalArgumentException("'position' cannot be negative."));
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final /* synthetic */ Publisher f(AsynchronousFileChannel asynchronousFileChannel) {
        return FluxUtil.readFile(asynchronousFileChannel, this.b, this.c, this.d);
    }

    public int getChunkSize() {
        return this.b;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContentType getContentType() {
        return BinaryDataContentType.BINARY;
    }

    public Path getFile() {
        return this.a;
    }

    public FileInputStream getFileInputStream() throws FileNotFoundException {
        return new FileInputStream(this.a.toFile());
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Long getLength() {
        return Long.valueOf(this.d);
    }

    public long getPosition() {
        return this.c;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public boolean isReplayable() {
        return true;
    }

    public AsynchronousFileChannel openAsynchronousFileChannel() throws IOException {
        return AsynchronousFileChannel.open(this.a, StandardOpenOption.READ);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public ByteBuffer toByteBuffer() {
        if (this.d <= 2147483647L) {
            return toByteBufferInternal();
        }
        throw f.logExceptionAsError(new IllegalStateException("The content length is too large for a byte array. Content length is: " + this.d));
    }

    public ByteBuffer toByteBufferInternal() {
        try {
            FileChannel fileChannelOpen = FileChannel.open(this.a, new OpenOption[0]);
            try {
                MappedByteBuffer map = fileChannelOpen.map(FileChannel.MapMode.READ_ONLY, this.c, this.d);
                fileChannelOpen.close();
                return map;
            } catch (Throwable th) {
                if (fileChannelOpen != null) {
                    try {
                        fileChannelOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            throw f.logExceptionAsError(new UncheckedIOException(e));
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public byte[] toBytes() {
        return f1231g.updateAndGet(this, new UnaryOperator() { // from class: com.azure.core.implementation.util.h
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.e((byte[]) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Flux<ByteBuffer> toFluxByteBuffer() {
        return Flux.using(new Callable() { // from class: com.azure.core.implementation.util.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.openAsynchronousFileChannel();
            }
        }, new Function() { // from class: com.azure.core.implementation.util.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.f((AsynchronousFileChannel) obj);
            }
        }, new Consumer() { // from class: com.azure.core.implementation.util.g
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                FileContent.g((AsynchronousFileChannel) obj);
            }
        });
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public <T> T toObject(TypeReference<T> typeReference, ObjectSerializer objectSerializer) {
        return (T) objectSerializer.i(toStream(), typeReference);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<BinaryDataContent> toReplayableContentAsync() {
        return Mono.just(this);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public InputStream toStream() {
        try {
            return new SliceInputStream(new BufferedInputStream(getFileInputStream(), this.b), this.c, this.d);
        } catch (FileNotFoundException e) {
            throw f.logExceptionAsError(new UncheckedIOException("File not found " + this.a, e));
        }
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public String toString() {
        return new String(toBytes(), StandardCharsets.UTF_8);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(OutputStream outputStream) throws IOException {
        writeTo(Channels.newChannel(outputStream));
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public void writeTo(WritableByteChannel writableByteChannel) throws IOException {
        FileChannel fileChannelOpen = FileChannel.open(this.a, new OpenOption[0]);
        long j2 = 0;
        while (true) {
            try {
                long j3 = this.d;
                if (j2 >= j3) {
                    if (fileChannelOpen != null) {
                        fileChannelOpen.close();
                        return;
                    }
                    return;
                } else {
                    long jTransferTo = fileChannelOpen.transferTo(this.c + j2, j3 - j2, writableByteChannel);
                    if (jTransferTo < 0) {
                        fileChannelOpen.close();
                        return;
                    }
                    j2 += jTransferTo;
                }
            } catch (Throwable th) {
                if (fileChannelOpen != null) {
                    try {
                        fileChannelOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public FileContent(Path path, int i2, long j2, long j3) {
        this.a = path;
        this.b = i2;
        this.c = j2;
        this.d = j3;
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public Mono<Void> writeTo(AsynchronousByteChannel asynchronousByteChannel) {
        if (asynchronousByteChannel == null) {
            return FluxUtil.monoError(f, new NullPointerException("'channel' cannot be null."));
        }
        return FluxUtil.writeToAsynchronousByteChannel(toFluxByteBuffer(), asynchronousByteChannel);
    }

    @Override // com.azure.core.implementation.util.BinaryDataContent
    public BinaryDataContent toReplayableContent() {
        return this;
    }
}
