package org.tensorflow.lite;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
public interface Tensor {

    public static class QuantizationParams {
        public final float a;
        public final int b;

        public QuantizationParams(float f, int i) {
            this.a = f;
            this.b = i;
        }

        public float getScale() {
            return this.a;
        }

        public int getZeroPoint() {
            return this.b;
        }
    }

    ByteBuffer asReadOnlyBuffer();

    DataType dataType();

    int index();

    String name();

    int numBytes();

    int numDimensions();

    int numElements();

    QuantizationParams quantizationParams();

    int[] shape();

    int[] shapeSignature();
}
