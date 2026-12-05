package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class InterpreterImpl implements InterpreterApi {
    public NativeInterpreterWrapper a;

    public static class Options extends InterpreterApi.Options {
        public Boolean i;
        public Boolean j;

        public Options() {
        }

        public Options(InterpreterApi.Options options) {
            super(options);
        }

        public Options(Options options) {
            super(options);
            this.i = options.i;
            this.j = options.j;
        }
    }

    public InterpreterImpl(File file, Options options) {
        this.a = new NativeInterpreterWrapper(file.getAbsolutePath(), options);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public void allocateTensors() {
        d();
        this.a.allocateTensors();
    }

    @Override // org.tensorflow.lite.InterpreterApi, java.lang.AutoCloseable
    public void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.a;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.a = null;
        }
    }

    public void d() {
        if (this.a == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    public void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public int getInputIndex(String str) {
        d();
        return this.a.getInputIndex(str);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public Tensor getInputTensor(int i) {
        d();
        return this.a.e(i);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public int getInputTensorCount() {
        d();
        return this.a.getInputTensorCount();
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public Long getLastNativeInferenceDurationNanoseconds() {
        d();
        return this.a.getLastNativeInferenceDurationNanoseconds();
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public int getOutputIndex(String str) {
        d();
        return this.a.getOutputIndex(str);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public Tensor getOutputTensor(int i) {
        d();
        return this.a.g(i);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public int getOutputTensorCount() {
        d();
        return this.a.getOutputTensorCount();
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public void resizeInput(int i, int[] iArr) {
        d();
        this.a.resizeInput(i, iArr, false);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public void run(Object obj, Object obj2) {
        HashMap map = new HashMap();
        map.put(0, obj2);
        runForMultipleInputsOutputs(new Object[]{obj}, map);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public void runForMultipleInputsOutputs(Object[] objArr, Map<Integer, Object> map) {
        d();
        this.a.q(objArr, map);
    }

    public InterpreterImpl(ByteBuffer byteBuffer, Options options) {
        this.a = new NativeInterpreterWrapper(byteBuffer, options);
    }

    @Override // org.tensorflow.lite.InterpreterApi
    public void resizeInput(int i, int[] iArr, boolean z) {
        d();
        this.a.resizeInput(i, iArr, z);
    }

    public InterpreterImpl(NativeInterpreterWrapper nativeInterpreterWrapper) {
        this.a = nativeInterpreterWrapper;
    }
}
