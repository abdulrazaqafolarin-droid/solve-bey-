package com.azure.core.implementation.util;

import com.azure.core.util.logging.ClientLogger;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import reactor.util.function.Tuple2;
import reactor.util.function.Tuples;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class StreamUtil {
    public static final ClientLogger a = new ClientLogger((Class<?>) StreamUtil.class);

    public static Tuple2<Long, List<ByteBuffer>> readStreamToListOfByteBuffers(InputStream inputStream, Long l, int i2, int i3) throws IOException {
        int i4;
        ByteBuffer byteBufferAllocate;
        Objects.requireNonNull(inputStream, "'inputStream' must not be null");
        if (i2 <= 0) {
            throw a.logExceptionAsError(new IllegalArgumentException("'initialBufferSize' must be positive integer"));
        }
        if (i3 < i2) {
            throw a.logExceptionAsError(new IllegalArgumentException("'maxBufferSize' must not be smaller than 'maxBufferSize'"));
        }
        long j2 = 0;
        if (l != null && l.longValue() < 0) {
            throw a.logExceptionAsError(new IllegalArgumentException("'length' must not be negative"));
        }
        if (l != null) {
            i2 = (int) Math.max(1L, Math.min(i3, l.longValue()));
        }
        long jLongValue = l != null ? l.longValue() : Long.MAX_VALUE;
        ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStream);
        LinkedList linkedList = new LinkedList();
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i2);
        do {
            i4 = readableByteChannelNewChannel.read(byteBufferAllocate2);
            if (i4 >= 0) {
                j2 += (long) i4;
                if (!byteBufferAllocate2.hasRemaining()) {
                    int i5 = i2 * 2;
                    if (i5 <= jLongValue - j2 && i5 <= i3) {
                        i2 = i5;
                    }
                    byteBufferAllocate2.flip();
                    linkedList.add(byteBufferAllocate2);
                    if (j2 == jLongValue) {
                        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(1);
                        i4 = readableByteChannelNewChannel.read(byteBufferAllocate3);
                        if (i4 != -1) {
                            byteBufferAllocate = ByteBuffer.allocate(i2);
                            byteBufferAllocate3.flip();
                            byteBufferAllocate.put(byteBufferAllocate3);
                        } else {
                            byteBufferAllocate = null;
                        }
                    } else {
                        byteBufferAllocate = ByteBuffer.allocate(i2);
                    }
                    byteBufferAllocate2 = byteBufferAllocate;
                }
            } else {
                byteBufferAllocate2.flip();
                if (byteBufferAllocate2.hasRemaining()) {
                    linkedList.add(byteBufferAllocate2);
                }
            }
        } while (i4 >= 0);
        return Tuples.of(Long.valueOf(j2), Collections.unmodifiableList(linkedList));
    }
}
