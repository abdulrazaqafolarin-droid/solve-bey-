package com.bytedance.adsdk.oq.csi;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.SparseArray;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class fax {
    private static final Interpolator kq = new LinearInterpolator();
    private static SparseArray<WeakReference<Interpolator>> oq;

    private static SparseArray<WeakReference<Interpolator>> kq() {
        if (oq == null) {
            oq = new SparseArray<>();
        }
        return oq;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x02c3  */
    private static <T> com.bytedance.adsdk.oq.rjo.kq<T> oq(com.bytedance.adsdk.oq.rjo rjoVar, JsonReader jsonReader, float f, tvh<T> tvhVar) throws IOException {
        Interpolator interpolatorKq;
        Interpolator interpolatorKq2;
        T t2;
        Interpolator interpolatorKq3;
        com.bytedance.adsdk.oq.rjo.kq<T> kqVar;
        PointF pointF;
        String str;
        String str2;
        String str3;
        PointF pointF2;
        T t3;
        String str4 = "y";
        String str5 = "x";
        jsonReader.beginObject();
        PointF pointF3 = null;
        PointF pointFOq = null;
        PointF pointFOq2 = null;
        boolean z2 = false;
        PointF pointFOq3 = null;
        PointF pointFOq4 = null;
        PointF pointF4 = null;
        T tOq = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        float fNextDouble = 0.0f;
        T tOq2 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            byte b = -1;
            switch (strNextName.hashCode()) {
                case 101:
                    pointF = pointFOq2;
                    if (strNextName.equals("e")) {
                        b = 0;
                    }
                    break;
                case 104:
                    pointF = pointFOq2;
                    if (strNextName.equals("h")) {
                        b = 1;
                    }
                    break;
                case 105:
                    pointF = pointFOq2;
                    if (strNextName.equals("i")) {
                        b = 2;
                    }
                    break;
                case 111:
                    pointF = pointFOq2;
                    if (strNextName.equals("o")) {
                        b = 3;
                    }
                    break;
                case 115:
                    pointF = pointFOq2;
                    if (strNextName.equals("s")) {
                        b = 4;
                    }
                    break;
                case 116:
                    pointF = pointFOq2;
                    if (strNextName.equals("t")) {
                        b = 5;
                    }
                    break;
                case 3701:
                    pointF = pointFOq2;
                    if (strNextName.equals("ti")) {
                        b = 6;
                    }
                    break;
                case 3707:
                    pointF = pointFOq2;
                    if (strNextName.equals("to")) {
                        b = 7;
                    }
                    break;
                default:
                    pointF = pointFOq2;
                    break;
            }
            switch (b) {
                case 0:
                    str = str4;
                    tOq2 = tvhVar.oq(jsonReader, f);
                    pointFOq2 = pointF;
                    tOq = tOq;
                    str4 = str;
                    break;
                case 1:
                    String str6 = str4;
                    String str7 = str5;
                    PointF pointF7 = pointFOq;
                    T t4 = tOq;
                    PointF pointF8 = pointF5;
                    PointF pointF9 = pointF3;
                    z2 = jsonReader.nextInt() == 1;
                    pointF5 = pointF8;
                    pointF3 = pointF9;
                    pointFOq = pointF7;
                    pointFOq2 = pointF;
                    tOq = t4;
                    str4 = str6;
                    str5 = str7;
                    break;
                case 2:
                    PointF pointF10 = pointFOq;
                    PointF pointF11 = pointF3;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble2 = 0.0f;
                        float fNextDouble3 = 0.0f;
                        float fNextDouble4 = 0.0f;
                        float fNextDouble5 = 0.0f;
                        while (jsonReader.hasNext()) {
                            String strNextName2 = jsonReader.nextName();
                            strNextName2.hashCode();
                            if (strNextName2.equals(str5)) {
                                str2 = str4;
                                str3 = str5;
                                JsonToken jsonTokenPeek = jsonReader.peek();
                                JsonToken jsonToken = JsonToken.NUMBER;
                                if (jsonTokenPeek == jsonToken) {
                                    fNextDouble4 = (float) jsonReader.nextDouble();
                                    fNextDouble2 = fNextDouble4;
                                } else {
                                    jsonReader.beginArray();
                                    PointF pointF12 = pointF5;
                                    fNextDouble2 = (float) jsonReader.nextDouble();
                                    fNextDouble4 = jsonReader.peek() == jsonToken ? (float) jsonReader.nextDouble() : fNextDouble2;
                                    jsonReader.endArray();
                                    pointF5 = pointF12;
                                }
                            } else if (strNextName2.equals(str4)) {
                                JsonToken jsonTokenPeek2 = jsonReader.peek();
                                JsonToken jsonToken2 = JsonToken.NUMBER;
                                if (jsonTokenPeek2 == jsonToken2) {
                                    str2 = str4;
                                    str3 = str5;
                                    fNextDouble5 = (float) jsonReader.nextDouble();
                                    fNextDouble3 = fNextDouble5;
                                } else {
                                    str2 = str4;
                                    str3 = str5;
                                    jsonReader.beginArray();
                                    fNextDouble3 = (float) jsonReader.nextDouble();
                                    fNextDouble5 = jsonReader.peek() == jsonToken2 ? (float) jsonReader.nextDouble() : fNextDouble3;
                                    jsonReader.endArray();
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                            str4 = str2;
                            str5 = str3;
                        }
                        str = str4;
                        pointF6 = new PointF(fNextDouble2, fNextDouble3);
                        pointF3 = new PointF(fNextDouble4, fNextDouble5);
                        jsonReader.endObject();
                    } else {
                        str = str4;
                        pointFOq4 = gm.oq(jsonReader, f);
                        pointF3 = pointF11;
                    }
                    pointFOq = pointF10;
                    pointFOq2 = pointF;
                    tOq = tOq;
                    str4 = str;
                    break;
                case 3:
                    PointF pointF13 = pointFOq;
                    if (jsonReader.peek() == JsonToken.BEGIN_OBJECT) {
                        jsonReader.beginObject();
                        float fNextDouble6 = 0.0f;
                        float f2 = 0.0f;
                        float fNextDouble7 = 0.0f;
                        float fNextDouble8 = 0.0f;
                        while (jsonReader.hasNext()) {
                            pointF13 = pointF13;
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.hashCode();
                            if (strNextName3.equals(str5)) {
                                T t5 = tOq;
                                JsonToken jsonTokenPeek3 = jsonReader.peek();
                                JsonToken jsonToken3 = JsonToken.NUMBER;
                                if (jsonTokenPeek3 == jsonToken3) {
                                    fNextDouble7 = (float) jsonReader.nextDouble();
                                    tOq = t5;
                                    fNextDouble6 = fNextDouble7;
                                } else {
                                    jsonReader.beginArray();
                                    PointF pointF14 = pointF3;
                                    fNextDouble6 = (float) jsonReader.nextDouble();
                                    fNextDouble7 = jsonReader.peek() == jsonToken3 ? (float) jsonReader.nextDouble() : fNextDouble6;
                                    jsonReader.endArray();
                                    pointF3 = pointF14;
                                    tOq = t5;
                                }
                            } else if (strNextName3.equals(str4)) {
                                JsonToken jsonTokenPeek4 = jsonReader.peek();
                                JsonToken jsonToken4 = JsonToken.NUMBER;
                                if (jsonTokenPeek4 == jsonToken4) {
                                    fNextDouble8 = (float) jsonReader.nextDouble();
                                    tOq = tOq;
                                    f2 = fNextDouble8;
                                } else {
                                    T t6 = tOq;
                                    jsonReader.beginArray();
                                    float fNextDouble9 = (float) jsonReader.nextDouble();
                                    if (jsonReader.peek() == jsonToken4) {
                                        f2 = fNextDouble9;
                                        fNextDouble8 = (float) jsonReader.nextDouble();
                                    } else {
                                        f2 = fNextDouble9;
                                        fNextDouble8 = f2;
                                    }
                                    jsonReader.endArray();
                                    tOq = t6;
                                }
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        pointF2 = pointF13;
                        t3 = tOq;
                        PointF pointF15 = pointF3;
                        PointF pointF16 = new PointF(fNextDouble6, f2);
                        PointF pointF17 = new PointF(fNextDouble7, fNextDouble8);
                        jsonReader.endObject();
                        pointF4 = pointF16;
                        pointF5 = pointF17;
                        pointF3 = pointF15;
                    } else {
                        pointF2 = pointF13;
                        t3 = tOq;
                        pointFOq3 = gm.oq(jsonReader, f);
                    }
                    pointFOq = pointF2;
                    pointFOq2 = pointF;
                    tOq = t3;
                    break;
                case 4:
                    tOq = tvhVar.oq(jsonReader, f);
                    pointFOq2 = pointF;
                    break;
                case 5:
                    fNextDouble = (float) jsonReader.nextDouble();
                    pointFOq2 = pointF;
                    pointFOq = pointFOq;
                    break;
                case 6:
                    pointFOq2 = gm.oq(jsonReader, f);
                    break;
                case 7:
                    pointFOq = gm.oq(jsonReader, f);
                    pointFOq2 = pointF;
                    break;
                default:
                    jsonReader.skipValue();
                    pointFOq2 = pointF;
                    break;
            }
        }
        PointF pointF18 = pointFOq;
        PointF pointF19 = pointFOq2;
        T t7 = tOq;
        PointF pointF20 = pointF5;
        PointF pointF21 = pointF3;
        jsonReader.endObject();
        if (!z2) {
            if (pointFOq3 != null && pointFOq4 != null) {
                interpolatorKq3 = kq(pointFOq3, pointFOq4);
                t2 = tOq2;
                interpolatorKq = null;
                interpolatorKq2 = null;
            } else if (pointF4 != null && pointF20 != null && pointF6 != null && pointF21 != null) {
                interpolatorKq = kq(pointF4, pointF6);
                interpolatorKq2 = kq(pointF20, pointF21);
                t2 = tOq2;
                interpolatorKq3 = null;
            }
            if (interpolatorKq != null || interpolatorKq2 == null) {
                kqVar = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, t7, t2, interpolatorKq3, fNextDouble, null);
            } else {
                kqVar = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, t7, t2, interpolatorKq, interpolatorKq2, fNextDouble, null);
            }
            kqVar.syt = pointF18;
            kqVar.dgq = pointF19;
            return kqVar;
        }
        tOq2 = t7;
        interpolatorKq3 = kq;
        t2 = tOq2;
        interpolatorKq = null;
        interpolatorKq2 = null;
        if (interpolatorKq != null) {
            kqVar = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, t7, t2, interpolatorKq3, fNextDouble, null);
        } else {
            kqVar = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, t7, t2, interpolatorKq3, fNextDouble, null);
        }
        kqVar.syt = pointF18;
        kqVar.dgq = pointF19;
        return kqVar;
    }

    private static WeakReference<Interpolator> kq(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (fax.class) {
            weakReference = kq().get(i);
        }
        return weakReference;
    }

    private static void kq(int i, WeakReference<Interpolator> weakReference) {
        synchronized (fax.class) {
            oq.put(i, weakReference);
        }
    }

    public static <T> com.bytedance.adsdk.oq.rjo.kq<T> kq(JsonReader jsonReader, com.bytedance.adsdk.oq.rjo rjoVar, float f, tvh<T> tvhVar, boolean z2, boolean z3) throws IOException {
        if (z2 && z3) {
            return oq(rjoVar, jsonReader, f, tvhVar);
        }
        if (z2) {
            return kq(rjoVar, jsonReader, f, tvhVar);
        }
        return kq(jsonReader, f, tvhVar);
    }

    private static <T> com.bytedance.adsdk.oq.rjo.kq<T> kq(com.bytedance.adsdk.oq.rjo rjoVar, JsonReader jsonReader, float f, tvh<T> tvhVar) throws IOException {
        Interpolator interpolatorKq;
        jsonReader.beginObject();
        PointF pointFOq = null;
        T tOq = null;
        T tOq2 = null;
        PointF pointFOq2 = null;
        PointF pointFOq3 = null;
        float fNextDouble = 0.0f;
        boolean z2 = false;
        PointF pointFOq4 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.hashCode();
            switch (strNextName) {
                case "e":
                    tOq = tvhVar.oq(jsonReader, f);
                    break;
                case "h":
                    if (jsonReader.nextInt() != 1) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                    break;
                case "i":
                    pointFOq4 = gm.oq(jsonReader, 1.0f);
                    break;
                case "o":
                    pointFOq = gm.oq(jsonReader, 1.0f);
                    break;
                case "s":
                    tOq2 = tvhVar.oq(jsonReader, f);
                    break;
                case "t":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ti":
                    pointFOq3 = gm.oq(jsonReader, f);
                    break;
                case "to":
                    pointFOq2 = gm.oq(jsonReader, f);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        if (!z2) {
            if (pointFOq != null && pointFOq4 != null) {
                interpolatorKq = kq(pointFOq, pointFOq4);
            }
            com.bytedance.adsdk.oq.rjo.kq<T> kqVar = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, tOq2, tOq, interpolatorKq, fNextDouble, null);
            kqVar.syt = pointFOq2;
            kqVar.dgq = pointFOq3;
            return kqVar;
        }
        tOq = tOq2;
        interpolatorKq = kq;
        com.bytedance.adsdk.oq.rjo.kq<T> kqVar2 = new com.bytedance.adsdk.oq.rjo.kq<>(rjoVar, tOq2, tOq, interpolatorKq, fNextDouble, null);
        kqVar2.syt = pointFOq2;
        kqVar2.dgq = pointFOq3;
        return kqVar2;
    }

    private static Interpolator kq(PointF pointF, PointF pointF2) {
        Interpolator linearInterpolator;
        pointF.x = com.bytedance.adsdk.oq.rhi.csi.oq(pointF.x, -1.0f, 1.0f);
        pointF.y = com.bytedance.adsdk.oq.rhi.csi.oq(pointF.y, -100.0f, 100.0f);
        pointF2.x = com.bytedance.adsdk.oq.rhi.csi.oq(pointF2.x, -1.0f, 1.0f);
        float fOq = com.bytedance.adsdk.oq.rhi.csi.oq(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fOq;
        int iKq = com.bytedance.adsdk.oq.rhi.rhi.kq(pointF.x, pointF.y, pointF2.x, fOq);
        WeakReference<Interpolator> weakReferenceKq = com.bytedance.adsdk.oq.csi.kq() ? null : kq(iKq);
        Interpolator interpolator = weakReferenceKq != null ? weakReferenceKq.get() : null;
        if (weakReferenceKq == null || interpolator == null) {
            try {
                linearInterpolator = com.bytedance.adsdk.oq.sns.kq(pointF.x, pointF.y, pointF2.x, pointF2.y);
            } catch (IllegalArgumentException e) {
                if ("The Path cannot loop back on itself.".equals(e.getMessage())) {
                    linearInterpolator = com.bytedance.adsdk.oq.sns.kq(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, 0.0f), pointF2.y);
                } else {
                    linearInterpolator = new LinearInterpolator();
                }
            }
            interpolator = linearInterpolator;
            if (!com.bytedance.adsdk.oq.csi.kq()) {
                try {
                    kq(iKq, (WeakReference<Interpolator>) new WeakReference(interpolator));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return interpolator;
    }

    private static <T> com.bytedance.adsdk.oq.rjo.kq<T> kq(JsonReader jsonReader, float f, tvh<T> tvhVar) throws IOException {
        return new com.bytedance.adsdk.oq.rjo.kq<>(tvhVar.oq(jsonReader, f));
    }
}
