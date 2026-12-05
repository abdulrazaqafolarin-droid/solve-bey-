package com.bytedance.adsdk.oq.bob.oq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq implements bob {
    private final boolean bob;
    private final String kq;
    private final kq oq;

    public enum kq {
        MERGE,
        ADD,
        SUBTRACT,
        INTERSECT,
        EXCLUDE_INTERSECTIONS;

        public static kq kq(int i) {
            if (i == 1) {
                return MERGE;
            }
            if (i == 2) {
                return ADD;
            }
            if (i == 3) {
                return SUBTRACT;
            }
            if (i != 4) {
                return i != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
            }
            return INTERSECT;
        }
    }

    public dgq(String str, kq kqVar, boolean z2) {
        this.kq = str;
        this.oq = kqVar;
        this.bob = z2;
    }

    public boolean bob() {
        return this.bob;
    }

    public String kq() {
        return this.kq;
    }

    public kq oq() {
        return this.oq;
    }

    public String toString() {
        return "MergePaths{mode=" + this.oq + '}';
    }

    @Override // com.bytedance.adsdk.oq.bob.oq.bob
    public com.bytedance.adsdk.oq.kq.kq.bob kq(com.bytedance.adsdk.oq.dgq dgqVar, com.bytedance.adsdk.oq.rjo rjoVar, com.bytedance.adsdk.oq.bob.bob.kq kqVar) {
        return new com.bytedance.adsdk.oq.kq.kq.vvw(this);
    }
}
