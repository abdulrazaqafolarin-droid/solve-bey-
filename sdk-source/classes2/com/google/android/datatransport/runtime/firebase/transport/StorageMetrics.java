package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class StorageMetrics {
    public static final StorageMetrics c = new Builder().build();
    public final long a;
    public final long b;

    public static final class Builder {
        public long a = 0;
        public long b = 0;

        public StorageMetrics build() {
            return new StorageMetrics(this.a, this.b);
        }

        public Builder setCurrentCacheSizeBytes(long j2) {
            this.a = j2;
            return this;
        }

        public Builder setMaxCacheSizeBytes(long j2) {
            this.b = j2;
            return this;
        }
    }

    public StorageMetrics(long j2, long j3) {
        this.a = j2;
        this.b = j3;
    }

    public static StorageMetrics getDefaultInstance() {
        return c;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Protobuf(tag = 1)
    public long getCurrentCacheSizeBytes() {
        return this.a;
    }

    @Protobuf(tag = 2)
    public long getMaxCacheSizeBytes() {
        return this.b;
    }
}
