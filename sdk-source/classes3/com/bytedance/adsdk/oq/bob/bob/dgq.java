package com.bytedance.adsdk.oq.bob.bob;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.oq.bob.kq.ubx;
import com.bytedance.adsdk.oq.bob.oq.mxq;
import com.bytedance.adsdk.oq.fax;
import com.bytedance.adsdk.oq.kq.oq.nze;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class dgq extends com.bytedance.adsdk.oq.bob.bob.kq {
    private final Matrix dgq;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> ebt;
    private com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> fax;
    private com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> gm;
    private com.bytedance.adsdk.oq.kq.oq.kq<Typeface, Typeface> ibd;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> jhe;
    private com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> mq;
    private final com.bytedance.adsdk.oq.dgq mxq;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> nb;
    private final Paint nn;
    private final nze nze;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> ou;
    private final StringBuilder rjo;
    private final com.bytedance.adsdk.oq.rjo sns;
    private final List<kq> suf;
    private final RectF syt;
    private final Paint ubx;
    private com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> uml;
    private final Map<com.bytedance.adsdk.oq.bob.fou, List<com.bytedance.adsdk.oq.kq.kq.fou>> vvw;
    private com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> wcx;
    private final LongSparseArray<String> wki;

    /* JADX INFO: renamed from: com.bytedance.adsdk.oq.bob.bob.dgq$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] kq;

        static {
            int[] iArr = new int[com.bytedance.adsdk.oq.bob.oq.kq.values().length];
            kq = iArr;
            try {
                iArr[com.bytedance.adsdk.oq.bob.oq.kq.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                kq[com.bytedance.adsdk.oq.bob.oq.kq.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                kq[com.bytedance.adsdk.oq.bob.oq.kq.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class kq {
        private String kq;
        private float oq;

        private kq() {
            this.kq = "";
            this.oq = 0.0f;
        }

        public void kq(String str, float f) {
            this.kq = str;
            this.oq = f;
        }
    }

    public dgq(com.bytedance.adsdk.oq.dgq dgqVar, csi csiVar) {
        com.bytedance.adsdk.oq.bob.kq.oq oqVar;
        com.bytedance.adsdk.oq.bob.kq.oq oqVar2;
        com.bytedance.adsdk.oq.bob.kq.kq kqVar;
        com.bytedance.adsdk.oq.bob.kq.kq kqVar2;
        super(dgqVar, csiVar);
        this.rjo = new StringBuilder(2);
        this.syt = new RectF();
        this.dgq = new Matrix();
        int i = 1;
        this.nn = new Paint(i) { // from class: com.bytedance.adsdk.oq.bob.bob.dgq.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.ubx = new Paint(i) { // from class: com.bytedance.adsdk.oq.bob.bob.dgq.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.vvw = new HashMap();
        this.wki = new LongSparseArray<>();
        this.suf = new ArrayList();
        this.mxq = dgqVar;
        this.sns = csiVar.kq();
        nze nzeVarKq = csiVar.gm().kq();
        this.nze = nzeVarKq;
        nzeVarKq.kq(this);
        kq(nzeVarKq);
        ubx ubxVarFax = csiVar.fax();
        if (ubxVarFax != null && (kqVar2 = ubxVarFax.kq) != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq = kqVar2.kq();
            this.wcx = kqVarKq;
            kqVarKq.kq(this);
            kq(this.wcx);
        }
        if (ubxVarFax != null && (kqVar = ubxVarFax.oq) != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVarKq2 = kqVar.kq();
            this.fax = kqVarKq2;
            kqVarKq2.kq(this);
            kq(this.fax);
        }
        if (ubxVarFax != null && (oqVar2 = ubxVarFax.bob) != null) {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq3 = oqVar2.kq();
            this.jhe = kqVarKq3;
            kqVarKq3.kq(this);
            kq(this.jhe);
        }
        if (ubxVarFax == null || (oqVar = ubxVarFax.fou) == null) {
            return;
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVarKq4 = oqVar.kq();
        this.nb = kqVarKq4;
        kqVarKq4.kq(this);
        kq(this.nb);
    }

    private boolean bob(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 8 || Character.getType(i) == 19;
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq, com.bytedance.adsdk.oq.kq.kq.csi
    public void kq(RectF rectF, Matrix matrix, boolean z2) {
        super.kq(rectF, matrix, z2);
        rectF.set(0.0f, 0.0f, this.sns.fou().width(), this.sns.fou().height());
    }

    @Override // com.bytedance.adsdk.oq.bob.bob.kq
    public void oq(Canvas canvas, Matrix matrix, int i) {
        super.oq(canvas, matrix, i);
        com.bytedance.adsdk.oq.bob.oq oqVarRjo = this.nze.rjo();
        com.bytedance.adsdk.oq.bob.bob bobVar = this.sns.nze().get(oqVarRjo.oq);
        if (bobVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        kq(oqVarRjo, matrix);
        if (this.mxq.ou()) {
            kq(oqVarRjo, matrix, bobVar, canvas);
        } else {
            kq(oqVarRjo, bobVar, canvas);
        }
        canvas.restore();
    }

    private void kq(com.bytedance.adsdk.oq.bob.oq oqVar, Matrix matrix) {
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVar = this.gm;
        if (kqVar != null) {
            this.nn.setColor(kqVar.rjo().intValue());
        } else {
            com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVar2 = this.wcx;
            if (kqVar2 != null) {
                this.nn.setColor(kqVar2.rjo().intValue());
            } else {
                this.nn.setColor(oqVar.syt);
            }
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVar3 = this.mq;
        if (kqVar3 != null) {
            this.ubx.setColor(kqVar3.rjo().intValue());
        } else {
            com.bytedance.adsdk.oq.kq.oq.kq<Integer, Integer> kqVar4 = this.fax;
            if (kqVar4 != null) {
                this.ubx.setColor(kqVar4.rjo().intValue());
            } else {
                this.ubx.setColor(oqVar.dgq);
            }
        }
        int iIntValue = ((this.fou.kq() == null ? 100 : this.fou.kq().rjo().intValue()) * 255) / 100;
        this.nn.setAlpha(iIntValue);
        this.ubx.setAlpha(iIntValue);
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar5 = this.uml;
        if (kqVar5 != null) {
            this.ubx.setStrokeWidth(kqVar5.rjo().floatValue());
            return;
        }
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar6 = this.jhe;
        if (kqVar6 != null) {
            this.ubx.setStrokeWidth(kqVar6.rjo().floatValue());
        } else {
            this.ubx.setStrokeWidth(oqVar.nn * com.bytedance.adsdk.oq.rhi.rhi.kq());
        }
    }

    private kq oq(int i) {
        for (int size = this.suf.size(); size < i; size++) {
            this.suf.add(new kq());
        }
        return this.suf.get(i - 1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[LOOP:1: B:22:0x0075->B:24:0x007b, LOOP_END] */
    private void kq(com.bytedance.adsdk.oq.bob.oq oqVar, Matrix matrix, com.bytedance.adsdk.oq.bob.bob bobVar, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float f;
        int i;
        int i2;
        PointF pointF;
        float f2;
        List<kq> listKq;
        int i3;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar = this.ebt;
        if (kqVar != null) {
            fFloatValue = kqVar.rjo().floatValue();
        } else {
            fFloatValue = oqVar.bob;
        }
        float f3 = fFloatValue / 100.0f;
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq(matrix);
        List<String> listKq2 = kq(oqVar.kq);
        int size = listKq2.size();
        float f4 = oqVar.csi / 10.0f;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar2 = this.ou;
        if (kqVar2 != null) {
            fFloatValue2 = kqVar2.rjo().floatValue();
        } else {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar3 = this.nb;
            if (kqVar3 != null) {
                fFloatValue2 = kqVar3.rjo().floatValue();
            }
            f = f4;
            i = -1;
            i2 = 0;
            while (i2 < size) {
                String str = listKq2.get(i2);
                pointF = oqVar.wki;
                if (pointF == null) {
                    f2 = 0.0f;
                } else {
                    f2 = pointF.x;
                }
                int i4 = i2;
                listKq = kq(str, f2, bobVar, f3, f, true);
                i3 = 0;
                while (i3 < listKq.size()) {
                    kq kqVar4 = listKq.get(i3);
                    int i5 = i + 1;
                    canvas.save();
                    kq(canvas, oqVar, i5, kqVar4.oq);
                    kq(kqVar4.kq, oqVar, bobVar, canvas, fKq, f3, f);
                    canvas.restore();
                    i3++;
                    listKq = listKq;
                    i = i5;
                }
                i2 = i4 + 1;
            }
        }
        f4 += fFloatValue2;
        f = f4;
        i = -1;
        i2 = 0;
        while (i2 < size) {
            String str2 = listKq2.get(i2);
            pointF = oqVar.wki;
            if (pointF == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF.x;
            }
            int i6 = i2;
            listKq = kq(str2, f2, bobVar, f3, f, true);
            i3 = 0;
            while (i3 < listKq.size()) {
                kq kqVar5 = listKq.get(i3);
                int i7 = i + 1;
                canvas.save();
                kq(canvas, oqVar, i7, kqVar5.oq);
                kq(kqVar5.kq, oqVar, bobVar, canvas, fKq, f3, f);
                canvas.restore();
                i3++;
                listKq = listKq;
                i = i7;
            }
            i2 = i6 + 1;
        }
    }

    private void kq(String str, com.bytedance.adsdk.oq.bob.oq oqVar, com.bytedance.adsdk.oq.bob.bob bobVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.oq.bob.fou fouVar = this.sns.suf().get(com.bytedance.adsdk.oq.bob.fou.kq(str.charAt(i), bobVar.kq(), bobVar.bob()));
            if (fouVar != null) {
                kq(fouVar, f2, oqVar, canvas);
                canvas.translate((((float) fouVar.oq()) * f2 * com.bytedance.adsdk.oq.rhi.rhi.kq()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[LOOP:1: B:27:0x00b6->B:29:0x00bc, LOOP_END] */
    private void kq(com.bytedance.adsdk.oq.bob.oq oqVar, com.bytedance.adsdk.oq.bob.bob bobVar, Canvas canvas) {
        float fFloatValue;
        float fFloatValue2;
        float fKq;
        List<String> listKq;
        int size;
        int i;
        int i2;
        PointF pointF;
        float f;
        List<kq> listKq2;
        int i3;
        Typeface typefaceKq = kq(bobVar);
        if (typefaceKq == null) {
            return;
        }
        String strOq = oqVar.kq;
        fax faxVarNb = this.mxq.nb();
        if (faxVarNb != null) {
            strOq = faxVarNb.oq(dgq(), strOq);
        }
        this.nn.setTypeface(typefaceKq);
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar = this.ebt;
        if (kqVar != null) {
            fFloatValue = kqVar.rjo().floatValue();
        } else {
            fFloatValue = oqVar.bob;
        }
        this.nn.setTextSize(com.bytedance.adsdk.oq.rhi.rhi.kq() * fFloatValue);
        this.ubx.setTypeface(this.nn.getTypeface());
        this.ubx.setTextSize(this.nn.getTextSize());
        float f2 = oqVar.csi / 10.0f;
        com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar2 = this.ou;
        if (kqVar2 != null) {
            fFloatValue2 = kqVar2.rjo().floatValue();
        } else {
            com.bytedance.adsdk.oq.kq.oq.kq<Float, Float> kqVar3 = this.nb;
            if (kqVar3 != null) {
                fFloatValue2 = kqVar3.rjo().floatValue();
            }
            fKq = ((f2 * com.bytedance.adsdk.oq.rhi.rhi.kq()) * fFloatValue) / 100.0f;
            listKq = kq(strOq);
            size = listKq.size();
            i = -1;
            i2 = 0;
            while (i2 < size) {
                String str = listKq.get(i2);
                pointF = oqVar.wki;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                int i4 = i2;
                listKq2 = kq(str, f, bobVar, 0.0f, fKq, false);
                for (i3 = 0; i3 < listKq2.size(); i3++) {
                    kq kqVar4 = listKq2.get(i3);
                    i++;
                    canvas.save();
                    kq(canvas, oqVar, i, kqVar4.oq);
                    kq(kqVar4.kq, oqVar, canvas, fKq);
                    canvas.restore();
                }
                i2 = i4 + 1;
            }
        }
        f2 += fFloatValue2;
        fKq = ((f2 * com.bytedance.adsdk.oq.rhi.rhi.kq()) * fFloatValue) / 100.0f;
        listKq = kq(strOq);
        size = listKq.size();
        i = -1;
        i2 = 0;
        while (i2 < size) {
            String str2 = listKq.get(i2);
            pointF = oqVar.wki;
            if (pointF == null) {
                f = 0.0f;
            } else {
                f = pointF.x;
            }
            int i5 = i2;
            listKq2 = kq(str2, f, bobVar, 0.0f, fKq, false);
            while (i3 < listKq2.size()) {
                kq kqVar5 = listKq2.get(i3);
                i++;
                canvas.save();
                kq(canvas, oqVar, i, kqVar5.oq);
                kq(kqVar5.kq, oqVar, canvas, fKq);
                canvas.restore();
            }
            i2 = i5 + 1;
        }
    }

    private void kq(Canvas canvas, com.bytedance.adsdk.oq.bob.oq oqVar, int i, float f) {
        PointF pointF = oqVar.vvw;
        PointF pointF2 = oqVar.wki;
        float fKq = com.bytedance.adsdk.oq.rhi.rhi.kq();
        float f2 = (i * oqVar.rhi * fKq) + (pointF == null ? 0.0f : (oqVar.rhi * 0.6f * fKq) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.kq[oqVar.fou.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i2 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface kq(com.bytedance.adsdk.oq.bob.bob bobVar) {
        Typeface typefaceRjo;
        com.bytedance.adsdk.oq.kq.oq.kq<Typeface, Typeface> kqVar = this.ibd;
        if (kqVar != null && (typefaceRjo = kqVar.rjo()) != null) {
            return typefaceRjo;
        }
        Typeface typefaceKq = this.mxq.kq(bobVar);
        return typefaceKq != null ? typefaceKq : bobVar.fou();
    }

    private List<String> kq(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void kq(String str, com.bytedance.adsdk.oq.bob.oq oqVar, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strKq = kq(str, length);
            length += strKq.length();
            kq(strKq, oqVar, canvas);
            canvas.translate(this.nn.measureText(strKq) + f, 0.0f);
        }
    }

    private List<kq> kq(String str, float f, com.bytedance.adsdk.oq.bob.bob bobVar, float f2, float f3, boolean z2) {
        float fMeasureText;
        int i = 0;
        int i2 = 0;
        boolean z3 = false;
        int i3 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char cCharAt = str.charAt(i4);
            if (z2) {
                com.bytedance.adsdk.oq.bob.fou fouVar = this.sns.suf().get(com.bytedance.adsdk.oq.bob.fou.kq(cCharAt, bobVar.kq(), bobVar.bob()));
                if (fouVar != null) {
                    fMeasureText = ((float) fouVar.oq()) * f2 * com.bytedance.adsdk.oq.rhi.rhi.kq();
                }
            } else {
                fMeasureText = this.nn.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z3 = true;
                f6 = f7;
            } else if (z3) {
                z3 = false;
                i3 = i4;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i++;
                kq kqVarOq = oq(i);
                if (i3 == i2) {
                    String strSubstring = str.substring(i2, i4);
                    String strTrim = strSubstring.trim();
                    kqVarOq.kq(strTrim, (f4 - f7) - ((strTrim.length() - strSubstring.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i2, i3 - 1);
                    String strTrim2 = strSubstring2.trim();
                    kqVarOq.kq(strTrim2, ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            oq(i).kq(str.substring(i2), f4);
        }
        return this.suf.subList(0, i);
    }

    private void kq(com.bytedance.adsdk.oq.bob.fou fouVar, float f, com.bytedance.adsdk.oq.bob.oq oqVar, Canvas canvas) {
        List<com.bytedance.adsdk.oq.kq.kq.fou> listKq = kq(fouVar);
        for (int i = 0; i < listKq.size(); i++) {
            Path pathFou = listKq.get(i).fou();
            pathFou.computeBounds(this.syt, false);
            this.dgq.reset();
            this.dgq.preTranslate(0.0f, (-oqVar.rjo) * com.bytedance.adsdk.oq.rhi.rhi.kq());
            this.dgq.preScale(f, f);
            pathFou.transform(this.dgq);
            if (oqVar.ubx) {
                kq(pathFou, this.nn, canvas);
                kq(pathFou, this.ubx, canvas);
            } else {
                kq(pathFou, this.ubx, canvas);
                kq(pathFou, this.nn, canvas);
            }
        }
    }

    private void kq(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void kq(String str, com.bytedance.adsdk.oq.bob.oq oqVar, Canvas canvas) {
        if (oqVar.ubx) {
            kq(str, this.nn, canvas);
            kq(str, this.ubx, canvas);
        } else {
            kq(str, this.ubx, canvas);
            kq(str, this.nn, canvas);
        }
    }

    private void kq(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.oq.kq.kq.fou> kq(com.bytedance.adsdk.oq.bob.fou fouVar) {
        if (this.vvw.containsKey(fouVar)) {
            return this.vvw.get(fouVar);
        }
        List<mxq> listKq = fouVar.kq();
        int size = listKq.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.oq.kq.kq.fou(this.mxq, this, listKq.get(i), this.sns));
        }
        this.vvw.put(fouVar, arrayList);
        return arrayList;
    }

    private String kq(String str, int i) {
        int iCodePointAt = str.codePointAt(i);
        int iCharCount = Character.charCount(iCodePointAt) + i;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!bob(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j = iCodePointAt;
        if (this.wki.indexOfKey(j) >= 0) {
            return this.wki.get(j);
        }
        this.rjo.setLength(0);
        while (i < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i);
            this.rjo.appendCodePoint(iCodePointAt3);
            i += Character.charCount(iCodePointAt3);
        }
        String string = this.rjo.toString();
        this.wki.put(j, string);
        return string;
    }
}
