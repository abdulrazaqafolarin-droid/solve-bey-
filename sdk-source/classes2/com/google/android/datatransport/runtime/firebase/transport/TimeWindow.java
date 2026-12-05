package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class TimeWindow {
    public static final TimeWindow c = new Builder().build();
    public final long a;
    public final long b;

    public static final class Builder {
        public long a = 0;
        public long b = 0;

        public TimeWindow build() {
            return new TimeWindow(this.a, this.b);
        }

        public Builder setEndMs(long j2) {
            this.b = j2;
            return this;
        }

        public Builder setStartMs(long j2) {
            this.a = j2;
            return this;
        }
    }

    public TimeWindow(long j2, long j3) {
        this.a = j2;
        this.b = j3;
    }

    public static TimeWindow getDefaultInstance() {
        return c;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Protobuf(tag = 2)
    public long getEndMs() {
        return this.b;
    }

    @Protobuf(tag = 1)
    public long getStartMs() {
        return this.a;
    }
}
