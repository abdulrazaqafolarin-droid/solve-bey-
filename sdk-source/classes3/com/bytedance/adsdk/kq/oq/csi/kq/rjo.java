package com.bytedance.adsdk.kq.oq.csi.kq;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class rjo {
    private static Object kq(int i, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(i * number.intValue());
        }
        if (number instanceof Long) {
            return Long.valueOf(((long) i) * number.longValue());
        }
        if (number instanceof Float) {
            return Float.valueOf(i * number.floatValue());
        }
        if (number instanceof Double) {
            return Double.valueOf(((double) i) * number.doubleValue());
        }
        throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
    }

    private static Object kq(long j, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Long.valueOf(j * number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(j * number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(j * number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Long.valueOf(j * ((long) number.intValue()));
    }

    private static Object kq(float f, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Float.valueOf(f * number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(f * number.floatValue());
            }
            if (number instanceof Double) {
                return Double.valueOf(((double) f) * number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Float.valueOf(f * number.intValue());
    }

    private static Object kq(double d, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Double.valueOf(d * number.longValue());
            }
            if (number instanceof Float) {
                return Double.valueOf(d * ((double) number.floatValue()));
            }
            if (number instanceof Double) {
                return Double.valueOf(d * number.doubleValue());
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return Double.valueOf(d * ((double) number.intValue()));
    }

    public static Object kq(Number number, Number number2) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return kq(number.longValue(), number2);
            }
            if (number instanceof Float) {
                return kq(number.floatValue(), number2);
            }
            if (number instanceof Double) {
                return kq(number.doubleValue(), number2);
            }
            throw new UnsupportedOperationException(number.getClass().getName() + "This type of addition operation is not supported");
        }
        return kq(number.intValue(), number2);
    }
}
