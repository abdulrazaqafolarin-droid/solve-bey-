package org.tensorflow.lite;

import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class TensorImpl implements Tensor {
    public long a;
    public final DataType b;
    public int[] c;
    public final int[] d;
    public final Tensor.QuantizationParams e;

    public TensorImpl(long j) {
        this.a = j;
        this.b = DataTypeUtils.a(dtype(j));
        this.c = shape(j);
        this.d = shapeSignature(j);
        this.e = new Tensor.QuantizationParams(quantizationScale(j), quantizationZeroPoint(j));
    }

    private static native ByteBuffer buffer(long j);

    public static int c(Object obj) {
        if (obj == null || !obj.getClass().isArray()) {
            return 0;
        }
        if (Array.getLength(obj) != 0) {
            return c(Array.get(obj, 0)) + 1;
        }
        throw new IllegalArgumentException("Array lengths cannot be 0.");
    }

    private static native long create(long j, int i, int i2);

    private static native long createSignatureInputTensor(long j, String str);

    private static native long createSignatureOutputTensor(long j, String str);

    public static int d(int[] iArr) {
        int i = 1;
        for (int i2 : iArr) {
            i *= i2;
        }
        return i;
    }

    private static native void delete(long j);

    private static native int dtype(long j);

    private static native boolean hasDelegateBufferHandle(long j);

    public static void i(Object obj, int i, int[] iArr) {
        if (iArr == null || i == iArr.length) {
            return;
        }
        int length = Array.getLength(obj);
        int i2 = iArr[i];
        if (i2 == 0) {
            iArr[i] = length;
        } else if (i2 != length) {
            throw new IllegalArgumentException(String.format("Mismatched lengths (%d and %d) in dimension %d", Integer.valueOf(iArr[i]), Integer.valueOf(length), Integer.valueOf(i)));
        }
        int i3 = i + 1;
        if (i3 == iArr.length) {
            return;
        }
        for (int i4 = 0; i4 < length; i4++) {
            i(Array.get(obj, i4), i3, iArr);
        }
    }

    private static native int index(long j);

    public static TensorImpl j(long j, int i) {
        return new TensorImpl(create(j, i, 0));
    }

    public static TensorImpl k(long j, String str) {
        long jCreateSignatureInputTensor = createSignatureInputTensor(j, str);
        if (jCreateSignatureInputTensor != -1) {
            return new TensorImpl(jCreateSignatureInputTensor);
        }
        throw new IllegalArgumentException("Input error: input " + str + " not found.");
    }

    public static TensorImpl l(long j, String str) {
        long jCreateSignatureOutputTensor = createSignatureOutputTensor(j, str);
        if (jCreateSignatureOutputTensor != -1) {
            return new TensorImpl(jCreateSignatureOutputTensor);
        }
        throw new IllegalArgumentException("Input error: output " + str + " not found.");
    }

    public static boolean n(Object obj) {
        return obj instanceof Buffer;
    }

    private static native String name(long j);

    private static native int numBytes(long j);

    public static boolean o(Object obj) {
        return obj instanceof ByteBuffer;
    }

    private static native float quantizationScale(long j);

    private static native int quantizationZeroPoint(long j);

    private static native void readMultiDimensionalArray(long j, Object obj);

    private static native int[] shape(long j);

    private static native int[] shapeSignature(long j);

    private static native void writeDirectBuffer(long j, Buffer buffer);

    private static native void writeMultiDimensionalArray(long j, Object obj);

    private static native void writeScalar(long j, Object obj);

    public final ByteBuffer a() {
        return buffer(this.a).order(ByteOrder.nativeOrder());
    }

    @Override // org.tensorflow.lite.Tensor
    public ByteBuffer asReadOnlyBuffer() {
        return a().asReadOnlyBuffer().order(ByteOrder.nativeOrder());
    }

    public void b() {
        delete(this.a);
        this.a = 0L;
    }

    @Override // org.tensorflow.lite.Tensor
    public DataType dataType() {
        return this.b;
    }

    public final int[] e(Object obj) {
        int iC = c(obj);
        if (this.b == DataType.STRING) {
            Class<?> componentType = obj.getClass();
            if (componentType.isArray()) {
                while (componentType.isArray()) {
                    componentType = componentType.getComponentType();
                }
                if (Byte.TYPE.equals(componentType)) {
                    iC--;
                }
            }
        }
        int[] iArr = new int[iC];
        i(obj, 0, iArr);
        return iArr;
    }

    public void f(Object obj) {
        if (obj == null) {
            if (!hasDelegateBufferHandle(this.a)) {
                throw new IllegalArgumentException("Null outputs are allowed only if the Tensor is bound to a buffer handle.");
            }
            return;
        }
        u(obj);
        s(obj);
        if (n(obj)) {
            g((Buffer) obj);
        } else {
            readMultiDimensionalArray(this.a, obj);
        }
    }

    public final void g(Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            ((ByteBuffer) buffer).put(a());
            return;
        }
        if (buffer instanceof FloatBuffer) {
            ((FloatBuffer) buffer).put(a().asFloatBuffer());
            return;
        }
        if (buffer instanceof LongBuffer) {
            ((LongBuffer) buffer).put(a().asLongBuffer());
            return;
        }
        if (buffer instanceof IntBuffer) {
            ((IntBuffer) buffer).put(a().asIntBuffer());
        } else {
            if (buffer instanceof ShortBuffer) {
                ((ShortBuffer) buffer).put(a().asShortBuffer());
                return;
            }
            throw new IllegalArgumentException("Unexpected output buffer type: " + buffer);
        }
    }

    public DataType h(Object obj) {
        Class<?> componentType = obj.getClass();
        if (componentType.isArray()) {
            while (componentType.isArray()) {
                componentType = componentType.getComponentType();
            }
            if (Float.TYPE.equals(componentType)) {
                return DataType.FLOAT32;
            }
            if (Integer.TYPE.equals(componentType)) {
                return DataType.INT32;
            }
            if (Short.TYPE.equals(componentType)) {
                return DataType.INT16;
            }
            if (Byte.TYPE.equals(componentType)) {
                DataType dataType = this.b;
                DataType dataType2 = DataType.STRING;
                return dataType == dataType2 ? dataType2 : DataType.UINT8;
            }
            if (Long.TYPE.equals(componentType)) {
                return DataType.INT64;
            }
            if (Boolean.TYPE.equals(componentType)) {
                return DataType.BOOL;
            }
            if (String.class.equals(componentType)) {
                return DataType.STRING;
            }
        } else {
            if (Float.class.equals(componentType) || (obj instanceof FloatBuffer)) {
                return DataType.FLOAT32;
            }
            if (Integer.class.equals(componentType) || (obj instanceof IntBuffer)) {
                return DataType.INT32;
            }
            if (Short.class.equals(componentType) || (obj instanceof ShortBuffer)) {
                return DataType.INT16;
            }
            if (Byte.class.equals(componentType)) {
                return DataType.UINT8;
            }
            if (Long.class.equals(componentType) || (obj instanceof LongBuffer)) {
                return DataType.INT64;
            }
            if (Boolean.class.equals(componentType)) {
                return DataType.BOOL;
            }
            if (String.class.equals(componentType)) {
                return DataType.STRING;
            }
        }
        throw new IllegalArgumentException("DataType error: cannot resolve DataType of " + obj.getClass().getName());
    }

    @Override // org.tensorflow.lite.Tensor
    public int index() {
        return index(this.a);
    }

    public int[] m(Object obj) {
        if (obj == null || n(obj)) {
            return null;
        }
        u(obj);
        int[] iArrE = e(obj);
        if (Arrays.equals(this.c, iArrE)) {
            return null;
        }
        return iArrE;
    }

    @Override // org.tensorflow.lite.Tensor
    public String name() {
        return name(this.a);
    }

    @Override // org.tensorflow.lite.Tensor
    public int numBytes() {
        return numBytes(this.a);
    }

    @Override // org.tensorflow.lite.Tensor
    public int numDimensions() {
        return this.c.length;
    }

    @Override // org.tensorflow.lite.Tensor
    public int numElements() {
        return d(this.c);
    }

    public void p() {
        this.c = shape(this.a);
    }

    public void q(Object obj) {
        if (obj == null) {
            if (!hasDelegateBufferHandle(this.a)) {
                throw new IllegalArgumentException("Null inputs are allowed only if the Tensor is bound to a buffer handle.");
            }
            return;
        }
        u(obj);
        t(obj);
        if (n(obj)) {
            r((Buffer) obj);
            return;
        }
        if (this.b == DataType.STRING && this.c.length == 0) {
            writeScalar(this.a, obj);
        } else if (obj.getClass().isArray()) {
            writeMultiDimensionalArray(this.a, obj);
        } else {
            writeScalar(this.a, obj);
        }
    }

    @Override // org.tensorflow.lite.Tensor
    public Tensor.QuantizationParams quantizationParams() {
        return this.e;
    }

    public final void r(Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            ByteBuffer byteBuffer = (ByteBuffer) buffer;
            if (byteBuffer.isDirect() && byteBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.a, buffer);
                return;
            } else {
                a().put(byteBuffer);
                return;
            }
        }
        if (buffer instanceof LongBuffer) {
            LongBuffer longBuffer = (LongBuffer) buffer;
            if (longBuffer.isDirect() && longBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.a, buffer);
                return;
            } else {
                a().asLongBuffer().put(longBuffer);
                return;
            }
        }
        if (buffer instanceof FloatBuffer) {
            FloatBuffer floatBuffer = (FloatBuffer) buffer;
            if (floatBuffer.isDirect() && floatBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.a, buffer);
                return;
            } else {
                a().asFloatBuffer().put(floatBuffer);
                return;
            }
        }
        if (buffer instanceof IntBuffer) {
            IntBuffer intBuffer = (IntBuffer) buffer;
            if (intBuffer.isDirect() && intBuffer.order() == ByteOrder.nativeOrder()) {
                writeDirectBuffer(this.a, buffer);
                return;
            } else {
                a().asIntBuffer().put(intBuffer);
                return;
            }
        }
        if (!(buffer instanceof ShortBuffer)) {
            throw new IllegalArgumentException("Unexpected input buffer type: " + buffer);
        }
        ShortBuffer shortBuffer = (ShortBuffer) buffer;
        if (shortBuffer.isDirect() && shortBuffer.order() == ByteOrder.nativeOrder()) {
            writeDirectBuffer(this.a, buffer);
        } else {
            a().asShortBuffer().put(shortBuffer);
        }
    }

    public final void s(Object obj) {
        if (!n(obj)) {
            int[] iArrE = e(obj);
            if (!Arrays.equals(iArrE, this.c)) {
                throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with shape %s to a Java object with shape %s.", name(), Arrays.toString(this.c), Arrays.toString(iArrE)));
            }
        } else {
            Buffer buffer = (Buffer) obj;
            int iNumBytes = numBytes();
            int iCapacity = o(obj) ? buffer.capacity() : buffer.capacity() * this.b.byteSize();
            if (iNumBytes > iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy from a TensorFlowLite tensor (%s) with %d bytes to a Java Buffer with %d bytes.", name(), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        }
    }

    @Override // org.tensorflow.lite.Tensor
    public int[] shape() {
        return this.c;
    }

    @Override // org.tensorflow.lite.Tensor
    public int[] shapeSignature() {
        return this.d;
    }

    public final void t(Object obj) {
        if (!n(obj)) {
            int[] iArrE = e(obj);
            if (!Arrays.equals(iArrE, this.c)) {
                throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with shape %s from a Java object with shape %s.", name(), Arrays.toString(this.c), Arrays.toString(iArrE)));
            }
        } else {
            Buffer buffer = (Buffer) obj;
            int iNumBytes = numBytes();
            int iCapacity = o(obj) ? buffer.capacity() : buffer.capacity() * this.b.byteSize();
            if (iNumBytes != iCapacity) {
                throw new IllegalArgumentException(String.format("Cannot copy to a TensorFlowLite tensor (%s) with %d bytes from a Java Buffer with %d bytes.", name(), Integer.valueOf(iNumBytes), Integer.valueOf(iCapacity)));
            }
        }
    }

    public final void u(Object obj) {
        DataType dataTypeH;
        if (!o(obj) && (dataTypeH = h(obj)) != this.b && !DataTypeUtils.b(dataTypeH).equals(DataTypeUtils.b(this.b))) {
            throw new IllegalArgumentException(String.format("Cannot convert between a TensorFlowLite tensor with type %s and a Java object of type %s (which is compatible with the TensorFlowLite type %s).", this.b, obj.getClass().getName(), dataTypeH));
        }
    }
}
