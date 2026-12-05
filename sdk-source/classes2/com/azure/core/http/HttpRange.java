package com.azure.core.http;

import com.azure.core.util.logging.ClientLogger;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class HttpRange {
    public static final ClientLogger c = new ClientLogger((Class<?>) HttpRange.class);
    public final long a;
    public final Long b;

    public HttpRange(long j2) {
        this(j2, null);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HttpRange)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        HttpRange httpRange = (HttpRange) obj;
        return httpRange.a == this.a && Objects.equals(httpRange.b, this.b);
    }

    public Long getLength() {
        return this.b;
    }

    public long getOffset() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.a), this.b);
    }

    public String toString() {
        StringBuilder sb;
        if (this.b == null) {
            sb = new StringBuilder();
            sb.append("bytes=");
            sb.append(this.a);
            sb.append("-");
        } else {
            sb = new StringBuilder();
            sb.append("bytes=");
            sb.append(this.a);
            sb.append("-");
            sb.append((this.a + this.b.longValue()) - 1);
        }
        return sb.toString();
    }

    public HttpRange(long j2, Long l) {
        if (j2 < 0) {
            throw c.logExceptionAsError(new IllegalArgumentException("'offset' cannot be less than 0."));
        }
        if (l != null && l.longValue() <= 0) {
            throw c.logExceptionAsError(new IllegalArgumentException("'length' cannot be equal to or less than 0."));
        }
        this.a = j2;
        this.b = l;
    }
}
