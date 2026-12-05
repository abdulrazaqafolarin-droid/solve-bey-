package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class LogEventDropped {
    public static final LogEventDropped c = new Builder().build();
    public final long a;
    public final Reason b;

    public static final class Builder {
        public long a = 0;
        public Reason b = Reason.REASON_UNKNOWN;

        public LogEventDropped build() {
            return new LogEventDropped(this.a, this.b);
        }

        public Builder setEventsDroppedCount(long j2) {
            this.a = j2;
            return this;
        }

        public Builder setReason(Reason reason) {
            this.b = reason;
            return this;
        }
    }

    public enum Reason implements ProtoEnum {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i2) {
            this.number_ = i2;
        }

        public int getNumber() {
            return this.number_;
        }
    }

    public LogEventDropped(long j2, Reason reason) {
        this.a = j2;
        this.b = reason;
    }

    public static LogEventDropped getDefaultInstance() {
        return c;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Protobuf(tag = 1)
    public long getEventsDroppedCount() {
        return this.a;
    }

    @Protobuf(tag = 3)
    public Reason getReason() {
        return this.b;
    }
}
