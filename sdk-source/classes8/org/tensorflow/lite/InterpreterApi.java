package org.tensorflow.lite;

import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.tensorflow.lite.acceleration.ValidatedAccelerationConfig;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface InterpreterApi extends AutoCloseable {
    static InterpreterApi create(File file, Options options) {
        return TensorFlowLite.b(options == null ? null : options.getRuntime()).create(file, options);
    }

    void allocateTensors();

    @Override // java.lang.AutoCloseable
    void close();

    int getInputIndex(String str);

    Tensor getInputTensor(int i);

    int getInputTensorCount();

    Long getLastNativeInferenceDurationNanoseconds();

    int getOutputIndex(String str);

    Tensor getOutputTensor(int i);

    int getOutputTensorCount();

    void resizeInput(int i, int[] iArr);

    void resizeInput(int i, int[] iArr, boolean z);

    void run(Object obj, Object obj2);

    void runForMultipleInputsOutputs(Object[] objArr, Map<Integer, Object> map);

    static InterpreterApi create(ByteBuffer byteBuffer, Options options) {
        return TensorFlowLite.b(options == null ? null : options.getRuntime()).create(byteBuffer, options);
    }

    public static class Options {
        public TfLiteRuntime a;
        public int b;
        public Boolean c;
        public Boolean d;
        public Boolean e;
        public ValidatedAccelerationConfig f;
        public final List<Delegate> g;
        public final List<DelegateFactory> h;

        public enum TfLiteRuntime {
            FROM_APPLICATION_ONLY,
            FROM_SYSTEM_ONLY,
            PREFER_SYSTEM_OVER_APPLICATION
        }

        public Options() {
            this.a = TfLiteRuntime.FROM_APPLICATION_ONLY;
            this.b = -1;
            this.g = new ArrayList();
            this.h = new ArrayList();
        }

        public Options addDelegate(Delegate delegate) {
            this.g.add(delegate);
            return this;
        }

        public Options addDelegateFactory(DelegateFactory delegateFactory) {
            this.h.add(delegateFactory);
            return this;
        }

        public ValidatedAccelerationConfig getAccelerationConfig() {
            return this.f;
        }

        public List<DelegateFactory> getDelegateFactories() {
            return Collections.unmodifiableList(this.h);
        }

        public List<Delegate> getDelegates() {
            return Collections.unmodifiableList(this.g);
        }

        public int getNumThreads() {
            return this.b;
        }

        public TfLiteRuntime getRuntime() {
            return this.a;
        }

        public boolean getUseNNAPI() {
            Boolean bool = this.c;
            return bool != null && bool.booleanValue();
        }

        public boolean getUseXNNPACK() {
            Boolean bool = this.d;
            return bool == null || bool.booleanValue();
        }

        public boolean isCancellable() {
            Boolean bool = this.e;
            return bool != null && bool.booleanValue();
        }

        public Options setAccelerationConfig(ValidatedAccelerationConfig validatedAccelerationConfig) {
            this.f = validatedAccelerationConfig;
            return this;
        }

        public Options setCancellable(boolean z) {
            this.e = Boolean.valueOf(z);
            return this;
        }

        public Options setNumThreads(int i) {
            this.b = i;
            return this;
        }

        public Options setRuntime(TfLiteRuntime tfLiteRuntime) {
            this.a = tfLiteRuntime;
            return this;
        }

        public Options setUseNNAPI(boolean z) {
            this.c = Boolean.valueOf(z);
            return this;
        }

        public Options setUseXNNPACK(boolean z) {
            this.d = Boolean.valueOf(z);
            return this;
        }

        public Options(Options options) {
            this.a = TfLiteRuntime.FROM_APPLICATION_ONLY;
            this.b = -1;
            this.b = options.b;
            this.c = options.c;
            this.e = options.e;
            this.g = new ArrayList(options.g);
            this.h = new ArrayList(options.h);
            this.a = options.a;
            this.f = options.f;
            this.d = options.d;
        }
    }
}
