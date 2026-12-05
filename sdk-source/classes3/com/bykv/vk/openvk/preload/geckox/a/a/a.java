package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: compiled from: CacheConfig.java */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class a {
    final int a;
    final c b;
    private final b c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheConfig.java */
    public static final class C0009a {
        private int a;
        private b b = b.a;
        private c c;

        public final C0009a a() {
            this.a = 20;
            return this;
        }

        public final a b() {
            return new a(this, (byte) 0);
        }

        public final C0009a a(b bVar) {
            if (bVar == null) {
                bVar = b.a;
            }
            this.b = bVar;
            return this;
        }
    }

    public /* synthetic */ a(C0009a c0009a, byte b) {
        this(c0009a);
    }

    public final b a() {
        return this.c;
    }

    private a(C0009a c0009a) {
        this.a = c0009a.a;
        this.c = c0009a.b;
        this.b = c0009a.c;
    }
}
