package cn.jiguang.ag;

import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class e {
    public static final e a = new e(new UUID(0, 0));
    private final UUID b;

    public e() {
        this(null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && e.class == obj.getClass() && this.b.compareTo(((e) obj).b) == 0;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        return this.b.toString().replace("-", "");
    }

    public e(UUID uuid) {
        this.b = uuid == null ? UUID.randomUUID() : uuid;
    }
}
