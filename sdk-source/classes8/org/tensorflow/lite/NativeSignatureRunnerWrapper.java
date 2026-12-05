package org.tensorflow.lite;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class NativeSignatureRunnerWrapper {
    public final long a;
    public final long b;
    public boolean c = false;

    public NativeSignatureRunnerWrapper(long j, long j2, String str) {
        this.b = j2;
        long jNativeGetSignatureRunner = nativeGetSignatureRunner(j, str);
        this.a = jNativeGetSignatureRunner;
        if (jNativeGetSignatureRunner != -1) {
            return;
        }
        throw new IllegalArgumentException("Input error: Signature " + str + " not found.");
    }

    private static native void nativeAllocateTensors(long j, long j2);

    private static native int nativeGetInputIndex(long j, String str);

    private static native int nativeGetOutputIndex(long j, String str);

    private static native long nativeGetSignatureRunner(long j, String str);

    private static native int nativeGetSubgraphIndex(long j);

    private static native String[] nativeInputNames(long j);

    private static native void nativeInvoke(long j, long j2);

    private static native String[] nativeOutputNames(long j);

    private static native boolean nativeResizeInput(long j, long j2, String str, int[] iArr);

    public void a() {
        if (this.c) {
            return;
        }
        nativeAllocateTensors(this.a, this.b);
        this.c = true;
    }

    public int b(String str) {
        int iNativeGetInputIndex = nativeGetInputIndex(this.a, str);
        if (iNativeGetInputIndex != -1) {
            return iNativeGetInputIndex;
        }
        throw new IllegalArgumentException("Input error: input " + str + " not found.");
    }

    public TensorImpl c(String str) {
        return TensorImpl.k(this.a, str);
    }

    public int d(String str) {
        int iNativeGetOutputIndex = nativeGetOutputIndex(this.a, str);
        if (iNativeGetOutputIndex != -1) {
            return iNativeGetOutputIndex;
        }
        throw new IllegalArgumentException("Input error: output " + str + " not found.");
    }

    public TensorImpl e(String str) {
        return TensorImpl.l(this.a, str);
    }

    public int f() {
        return nativeGetSubgraphIndex(this.a);
    }

    public String[] g() {
        return nativeInputNames(this.a);
    }

    public void h() {
        nativeInvoke(this.a, this.b);
    }

    public String[] i() {
        return nativeOutputNames(this.a);
    }

    public boolean j(String str, int[] iArr) {
        this.c = false;
        return nativeResizeInput(this.a, this.b, str, iArr);
    }
}
