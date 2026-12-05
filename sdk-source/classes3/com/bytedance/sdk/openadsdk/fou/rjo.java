package com.bytedance.sdk.openadsdk.fou;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    private long bob;
    private long csi;
    private long fou;
    private long kq;
    private long oq;

    public void bob(long j) {
        if (this.bob <= 0) {
            this.bob = j;
        }
    }

    public void csi(long j) {
        if (this.csi <= 0) {
            this.csi = j;
        }
    }

    public void fou(long j) {
        if (this.fou <= 0) {
            this.fou = j;
        }
    }

    public void kq(long j) {
        if (this.kq <= 0) {
            this.kq = j;
        }
    }

    public void oq(long j) {
        if (this.oq <= 0) {
            this.oq = j;
        }
    }

    public boolean kq() {
        return this.kq > 0;
    }

    public JSONObject oq() {
        return kq((JSONObject) null);
    }

    public void kq(long j, float f) {
        if (f > 0.0f) {
            kq(j);
        }
        double d = f;
        if (d >= 0.25d) {
            kq(j);
            oq(j);
        }
        if (d >= 0.5d) {
            kq(j);
            oq(j);
            bob(j);
        }
        if (d >= 0.75d) {
            kq(j);
            oq(j);
            bob(j);
            fou(j);
        }
        if (f >= 1.0f) {
            kq(j);
            oq(j);
            bob(j);
            fou(j);
            csi(j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0031 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c A[Catch: Exception -> 0x0042, TRY_LEAVE, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0010 A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b A[Catch: Exception -> 0x0042, TryCatch #0 {Exception -> 0x0042, blocks: (B:3:0x0002, B:4:0x0008, B:6:0x0010, B:8:0x001b, B:10:0x0026, B:12:0x0031, B:14:0x003c), top: B:17:0x0002 }] */
    public JSONObject kq(JSONObject jSONObject) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
                j = this.kq;
                if (j > 0) {
                    jSONObject.put("show_start", j);
                    j2 = this.oq;
                    if (j2 > 0) {
                        jSONObject.put("show_firstQuartile", j2);
                        j3 = this.bob;
                        if (j3 > 0) {
                            jSONObject.put("show_mid", j3);
                            j4 = this.fou;
                            if (j4 > 0) {
                                jSONObject.put("show_thirdQuartile", j4);
                                j5 = this.csi;
                                if (j5 > 0) {
                                    jSONObject.put("show_full", j5);
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } else {
            j = this.kq;
            if (j > 0) {
                jSONObject.put("show_start", j);
                j2 = this.oq;
                if (j2 > 0) {
                    jSONObject.put("show_firstQuartile", j2);
                    j3 = this.bob;
                    if (j3 > 0) {
                        jSONObject.put("show_mid", j3);
                        j4 = this.fou;
                        if (j4 > 0) {
                            jSONObject.put("show_thirdQuartile", j4);
                            j5 = this.csi;
                            if (j5 > 0) {
                                jSONObject.put("show_full", j5);
                            }
                        }
                    }
                }
            }
        }
        return jSONObject;
    }
}
