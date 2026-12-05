package org.tensorflow.lite;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.tensorflow.lite.annotations.UsedByReflection;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class NativeInterpreterWrapper implements AutoCloseable {
    public static final RuntimeFlavor o = RuntimeFlavor.APPLICATION;
    public long a;
    public long b;
    public long c;
    public ByteBuffer e;
    public Map<String, Integer> f;
    public Map<String, Integer> g;
    public Map<String, NativeSignatureRunnerWrapper> h;
    public TensorImpl[] i;
    public TensorImpl[] j;
    public long d = 0;

    @UsedByReflection("nativeinterpreterwrapper_jni.cc")
    private long inferenceDurationNanoseconds = -1;
    public boolean k = false;
    public boolean l = false;
    public final List<Delegate> m = new ArrayList();
    public final List<Delegate> n = new ArrayList();

    public NativeInterpreterWrapper(String str, InterpreterImpl.Options options) {
        TensorFlowLite.init();
        long jCreateErrorReporter = createErrorReporter(512);
        n(jCreateErrorReporter, createModel(str, jCreateErrorReporter), options);
    }

    private static native long allocateTensors(long j, long j2);

    private static native void allowBufferHandleOutput(long j, boolean z);

    private static native void allowFp16PrecisionForFp32(long j, boolean z);

    private static native long createCancellationFlag(long j);

    private static native long createErrorReporter(int i);

    private static native long createInterpreter(long j, long j2, int i, boolean z, List<Long> list);

    private static native long createModel(String str, long j);

    private static native long createModelWithBuffer(ByteBuffer byteBuffer, long j);

    private static native void delete(long j, long j2, long j3);

    private static native long deleteCancellationFlag(long j);

    private static native int getInputCount(long j);

    private static native String[] getInputNames(long j);

    private static native int getInputTensorIndex(long j, int i);

    private static native int getOutputCount(long j);

    private static native String[] getOutputNames(long j);

    private static native int getOutputTensorIndex(long j, int i);

    private static native String[] getSignatureKeys(long j);

    private static native boolean hasUnresolvedFlexOp(long j);

    public static Delegate p(List<Delegate> list) {
        try {
            Class<?> cls = Class.forName("org.tensorflow.lite.flex.FlexDelegate");
            Iterator<Delegate> it = list.iterator();
            while (it.hasNext()) {
                if (cls.isInstance(it.next())) {
                    return null;
                }
            }
            return (Delegate) cls.getConstructor(null).newInstance(null);
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | SecurityException | InvocationTargetException unused) {
            return null;
        }
    }

    private static native boolean resizeInput(long j, long j2, int i, int[] iArr, boolean z);

    private static native void run(long j, long j2);

    private static native void setCancelled(long j, long j2, boolean z);

    public final void a(InterpreterImpl.Options options) {
        Delegate delegateP;
        if (this.l && (delegateP = p(options.getDelegates())) != null) {
            this.n.add(delegateP);
            this.m.add(delegateP);
        }
        b(options);
        Iterator<DelegateFactory> it = options.getDelegateFactories().iterator();
        while (it.hasNext()) {
            Delegate delegateCreate = it.next().create(o);
            this.n.add(delegateCreate);
            this.m.add(delegateCreate);
        }
        if (options.getUseNNAPI()) {
            NnApiDelegate nnApiDelegate = new NnApiDelegate();
            this.n.add(nnApiDelegate);
            this.m.add(nnApiDelegate);
        }
    }

    public void allocateTensors() {
        d();
    }

    public final void b(InterpreterImpl.Options options) {
        for (Delegate delegate : options.getDelegates()) {
            if (options.getRuntime() != InterpreterApi.Options.TfLiteRuntime.FROM_APPLICATION_ONLY && !(delegate instanceof NnApiDelegate)) {
                throw new IllegalArgumentException("Instantiated delegates (other than NnApiDelegate) are not allowed when using TF Lite from Google Play Services. Please use InterpreterApi.Options.addDelegateFactory() with an appropriate DelegateFactory instead.");
            }
            this.m.add(delegate);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        int i = 0;
        while (true) {
            TensorImpl[] tensorImplArr = this.i;
            if (i >= tensorImplArr.length) {
                break;
            }
            TensorImpl tensorImpl = tensorImplArr[i];
            if (tensorImpl != null) {
                tensorImpl.b();
                this.i[i] = null;
            }
            i++;
        }
        int i2 = 0;
        while (true) {
            TensorImpl[] tensorImplArr2 = this.j;
            if (i2 >= tensorImplArr2.length) {
                break;
            }
            TensorImpl tensorImpl2 = tensorImplArr2[i2];
            if (tensorImpl2 != null) {
                tensorImpl2.b();
                this.j[i2] = null;
            }
            i2++;
        }
        delete(this.a, this.c, this.b);
        deleteCancellationFlag(this.d);
        this.a = 0L;
        this.c = 0L;
        this.b = 0L;
        this.d = 0L;
        this.e = null;
        this.f = null;
        this.g = null;
        this.k = false;
        this.m.clear();
        Iterator<Delegate> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
        this.n.clear();
    }

    public final boolean d() {
        if (this.k) {
            return false;
        }
        this.k = true;
        allocateTensors(this.b, this.a);
        for (TensorImpl tensorImpl : this.j) {
            if (tensorImpl != null) {
                tensorImpl.p();
            }
        }
        return true;
    }

    public TensorImpl e(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.i;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.b;
                TensorImpl tensorImplJ = TensorImpl.j(j, getInputTensorIndex(j, i));
                tensorImplArr[i] = tensorImplJ;
                return tensorImplJ;
            }
        }
        throw new IllegalArgumentException("Invalid input Tensor index: " + i);
    }

    public TensorImpl f(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Invalid input tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperM = m(str2);
        return nativeSignatureRunnerWrapperM.f() == 0 ? e(nativeSignatureRunnerWrapperM.b(str)) : nativeSignatureRunnerWrapperM.c(str);
    }

    public TensorImpl g(int i) {
        if (i >= 0) {
            TensorImpl[] tensorImplArr = this.j;
            if (i < tensorImplArr.length) {
                TensorImpl tensorImpl = tensorImplArr[i];
                if (tensorImpl != null) {
                    return tensorImpl;
                }
                long j = this.b;
                TensorImpl tensorImplJ = TensorImpl.j(j, getOutputTensorIndex(j, i));
                tensorImplArr[i] = tensorImplJ;
                return tensorImplJ;
            }
        }
        throw new IllegalArgumentException("Invalid output Tensor index: " + i);
    }

    public int getInputIndex(String str) {
        if (this.f == null) {
            String[] inputNames = getInputNames(this.b);
            this.f = new HashMap();
            if (inputNames != null) {
                for (int i = 0; i < inputNames.length; i++) {
                    this.f.put(inputNames[i], Integer.valueOf(i));
                }
            }
        }
        if (this.f.containsKey(str)) {
            return this.f.get(str).intValue();
        }
        throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any input. Names of inputs and their indexes are %s", str, this.f));
    }

    public int getInputTensorCount() {
        return this.i.length;
    }

    public Long getLastNativeInferenceDurationNanoseconds() {
        long j = this.inferenceDurationNanoseconds;
        if (j < 0) {
            return null;
        }
        return Long.valueOf(j);
    }

    public int getOutputIndex(String str) {
        if (this.g == null) {
            String[] outputNames = getOutputNames(this.b);
            this.g = new HashMap();
            if (outputNames != null) {
                for (int i = 0; i < outputNames.length; i++) {
                    this.g.put(outputNames[i], Integer.valueOf(i));
                }
            }
        }
        if (this.g.containsKey(str)) {
            return this.g.get(str).intValue();
        }
        throw new IllegalArgumentException(String.format("Input error: '%s' is not a valid name for any output. Names of outputs and their indexes are %s", str, this.g));
    }

    public int getOutputTensorCount() {
        return this.j.length;
    }

    public TensorImpl h(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Invalid output tensor name provided (null)");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperM = m(str2);
        return nativeSignatureRunnerWrapperM.f() == 0 ? g(nativeSignatureRunnerWrapperM.d(str)) : nativeSignatureRunnerWrapperM.e(str);
    }

    public String[] i(String str) {
        return m(str).g();
    }

    public String[] k() {
        return getSignatureKeys(this.b);
    }

    public String[] l(String str) {
        return m(str).i();
    }

    public final NativeSignatureRunnerWrapper m(String str) {
        if (this.h == null) {
            this.h = new HashMap();
        }
        if (!this.h.containsKey(str)) {
            this.h.put(str, new NativeSignatureRunnerWrapper(this.b, this.a, str));
        }
        return this.h.get(str);
    }

    public final void n(long j, long j2, InterpreterImpl.Options options) {
        if (options == null) {
            options = new InterpreterImpl.Options();
        }
        if (options.getAccelerationConfig() != null) {
            options.getAccelerationConfig().apply(options);
        }
        this.a = j;
        this.c = j2;
        ArrayList arrayList = new ArrayList();
        long jCreateInterpreter = createInterpreter(j2, j, options.getNumThreads(), options.getUseXNNPACK(), arrayList);
        this.b = jCreateInterpreter;
        this.l = hasUnresolvedFlexOp(jCreateInterpreter);
        a(options);
        o();
        arrayList.ensureCapacity(this.m.size());
        Iterator<Delegate> it = this.m.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getNativeHandle()));
        }
        if (!arrayList.isEmpty()) {
            delete(0L, 0L, this.b);
            this.b = createInterpreter(j2, j, options.getNumThreads(), options.getUseXNNPACK(), arrayList);
        }
        Boolean bool = options.i;
        if (bool != null) {
            allowFp16PrecisionForFp32(this.b, bool.booleanValue());
        }
        Boolean bool2 = options.j;
        if (bool2 != null) {
            allowBufferHandleOutput(this.b, bool2.booleanValue());
        }
        if (options.isCancellable()) {
            this.d = createCancellationFlag(this.b);
        }
        this.i = new TensorImpl[getInputCount(this.b)];
        this.j = new TensorImpl[getOutputCount(this.b)];
        Boolean bool3 = options.i;
        if (bool3 != null) {
            allowFp16PrecisionForFp32(this.b, bool3.booleanValue());
        }
        Boolean bool4 = options.j;
        if (bool4 != null) {
            allowBufferHandleOutput(this.b, bool4.booleanValue());
        }
        allocateTensors(this.b, j);
        this.k = true;
    }

    public final void o() {
        InterpreterFactoryImpl interpreterFactoryImpl = new InterpreterFactoryImpl();
        for (Delegate delegate : this.m) {
            if (delegate instanceof NnApiDelegate) {
                ((NnApiDelegate) delegate).initWithInterpreterFactoryApi(interpreterFactoryImpl);
            }
        }
    }

    public void q(Object[] objArr, Map<Integer, Object> map) {
        this.inferenceDurationNanoseconds = -1L;
        if (objArr == null || objArr.length == 0) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        for (int i = 0; i < objArr.length; i++) {
            int[] iArrM = e(i).m(objArr[i]);
            if (iArrM != null) {
                resizeInput(i, iArrM);
            }
        }
        boolean zD = d();
        for (int i2 = 0; i2 < objArr.length; i2++) {
            e(i2).q(objArr[i2]);
        }
        long jNanoTime = System.nanoTime();
        run(this.b, this.a);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        if (zD) {
            for (TensorImpl tensorImpl : this.j) {
                if (tensorImpl != null) {
                    tensorImpl.p();
                }
            }
        }
        for (Map.Entry<Integer, Object> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                g(entry.getKey().intValue()).f(entry.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }

    public void r(Map<String, Object> map, Map<String, Object> map2, String str) {
        this.inferenceDurationNanoseconds = -1L;
        if (map == null || map.isEmpty()) {
            throw new IllegalArgumentException("Input error: Inputs should not be null or empty.");
        }
        if (map2 == null) {
            throw new IllegalArgumentException("Input error: Outputs should not be null.");
        }
        NativeSignatureRunnerWrapper nativeSignatureRunnerWrapperM = m(str);
        if (nativeSignatureRunnerWrapperM.f() == 0) {
            Object[] objArr = new Object[map.size()];
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                objArr[nativeSignatureRunnerWrapperM.b(entry.getKey())] = entry.getValue();
            }
            TreeMap treeMap = new TreeMap();
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                treeMap.put(Integer.valueOf(nativeSignatureRunnerWrapperM.d(entry2.getKey())), entry2.getValue());
            }
            q(objArr, treeMap);
            return;
        }
        for (Map.Entry<String, Object> entry3 : map.entrySet()) {
            int[] iArrM = f(entry3.getKey(), str).m(entry3.getValue());
            if (iArrM != null) {
                try {
                    nativeSignatureRunnerWrapperM.j(entry3.getKey(), iArrM);
                } catch (IllegalArgumentException e) {
                    throw ((IllegalArgumentException) new IllegalArgumentException(String.format("Tensor passed for input '%s' of signature '%s' has different shape than expected", entry3.getKey(), str)).initCause(e));
                }
            }
        }
        nativeSignatureRunnerWrapperM.a();
        for (Map.Entry<String, Object> entry4 : map.entrySet()) {
            nativeSignatureRunnerWrapperM.c(entry4.getKey()).q(entry4.getValue());
        }
        long jNanoTime = System.nanoTime();
        nativeSignatureRunnerWrapperM.h();
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        for (Map.Entry<String, Object> entry5 : map2.entrySet()) {
            if (entry5.getValue() != null) {
                nativeSignatureRunnerWrapperM.e(entry5.getKey()).f(entry5.getValue());
            }
        }
        this.inferenceDurationNanoseconds = jNanoTime2;
    }

    public void resizeInput(int i, int[] iArr) {
        resizeInput(i, iArr, false);
    }

    public void s(boolean z) {
        long j = this.d;
        if (j == 0) {
            throw new IllegalStateException("Cannot cancel the inference. Have you called InterpreterApi.Options.setCancellable?");
        }
        setCancelled(this.b, j, z);
    }

    public void resizeInput(int i, int[] iArr, boolean z) {
        if (resizeInput(this.b, this.a, i, iArr, z)) {
            this.k = false;
            TensorImpl tensorImpl = this.i[i];
            if (tensorImpl != null) {
                tensorImpl.p();
            }
        }
    }

    public NativeInterpreterWrapper(ByteBuffer byteBuffer, InterpreterImpl.Options options) {
        TensorFlowLite.init();
        if (byteBuffer != null && ((byteBuffer instanceof MappedByteBuffer) || (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()))) {
            this.e = byteBuffer;
            long jCreateErrorReporter = createErrorReporter(512);
            n(jCreateErrorReporter, createModelWithBuffer(this.e, jCreateErrorReporter), options);
            return;
        }
        throw new IllegalArgumentException("Model ByteBuffer should be either a MappedByteBuffer of the model file, or a direct ByteBuffer using ByteOrder.nativeOrder() which contains bytes of model content.");
    }
}
