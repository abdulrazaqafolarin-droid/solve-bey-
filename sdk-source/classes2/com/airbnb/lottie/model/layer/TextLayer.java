package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import androidx.media3.extractor.ogg.OggPageHeader;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class TextLayer extends BaseLayer {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final Paint G;
    public final Paint H;
    public final Map<FontCharacter, List<ContentGroup>> I;
    public final LongSparseArray<String> J;
    public final List<TextSubLine> K;
    public final TextKeyframeAnimation L;
    public final LottieDrawable M;
    public final LottieComposition N;

    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> O;

    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> P;

    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> Q;

    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> R;

    @Nullable
    public BaseKeyframeAnimation<Float, Float> S;

    @Nullable
    public BaseKeyframeAnimation<Float, Float> T;

    @Nullable
    public BaseKeyframeAnimation<Float, Float> U;

    @Nullable
    public BaseKeyframeAnimation<Float, Float> V;

    @Nullable
    public BaseKeyframeAnimation<Float, Float> W;

    @Nullable
    public BaseKeyframeAnimation<Typeface, Typeface> X;

    /* JADX INFO: renamed from: com.airbnb.lottie.model.layer.TextLayer$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class TextSubLine {
        public String a;
        public float b;

        public TextSubLine() {
            this.a = "";
            this.b = 0.0f;
        }

        public void c(String str, float f) {
            this.a = str;
            this.b = f;
        }
    }

    public TextLayer(LottieDrawable lottieDrawable, Layer layer) {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableColorValue animatableColorValue;
        AnimatableColorValue animatableColorValue2;
        super(lottieDrawable, layer);
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        int i2 = 1;
        this.G = new Paint(i2) { // from class: com.airbnb.lottie.model.layer.TextLayer.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.H = new Paint(i2) { // from class: com.airbnb.lottie.model.layer.TextLayer.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.I = new HashMap();
        this.J = new LongSparseArray<>();
        this.K = new ArrayList();
        this.M = lottieDrawable;
        this.N = layer.a();
        TextKeyframeAnimation textKeyframeAnimationCreateAnimation = layer.m().createAnimation();
        this.L = textKeyframeAnimationCreateAnimation;
        textKeyframeAnimationCreateAnimation.addUpdateListener(this);
        addAnimation(textKeyframeAnimationCreateAnimation);
        AnimatableTextProperties animatableTextPropertiesN = layer.n();
        if (animatableTextPropertiesN != null && (animatableColorValue2 = animatableTextPropertiesN.color) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation = animatableColorValue2.createAnimation();
            this.O = baseKeyframeAnimationCreateAnimation;
            baseKeyframeAnimationCreateAnimation.addUpdateListener(this);
            addAnimation(this.O);
        }
        if (animatableTextPropertiesN != null && (animatableColorValue = animatableTextPropertiesN.stroke) != null) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationCreateAnimation2 = animatableColorValue.createAnimation();
            this.Q = baseKeyframeAnimationCreateAnimation2;
            baseKeyframeAnimationCreateAnimation2.addUpdateListener(this);
            addAnimation(this.Q);
        }
        if (animatableTextPropertiesN != null && (animatableFloatValue2 = animatableTextPropertiesN.strokeWidth) != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation3 = animatableFloatValue2.createAnimation();
            this.S = baseKeyframeAnimationCreateAnimation3;
            baseKeyframeAnimationCreateAnimation3.addUpdateListener(this);
            addAnimation(this.S);
        }
        if (animatableTextPropertiesN == null || (animatableFloatValue = animatableTextPropertiesN.tracking) == null) {
            return;
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation4 = animatableFloatValue.createAnimation();
        this.U = baseKeyframeAnimationCreateAnimation4;
        baseKeyframeAnimationCreateAnimation4.addUpdateListener(this);
        addAnimation(this.U);
    }

    public final void A(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void B(FontCharacter fontCharacter, float f, DocumentData documentData, Canvas canvas) {
        List<ContentGroup> listJ = J(fontCharacter);
        for (int i2 = 0; i2 < listJ.size(); i2++) {
            Path path = listJ.get(i2).getPath();
            path.computeBounds(this.E, false);
            this.F.reset();
            this.F.preTranslate(0.0f, (-documentData.baselineShift) * Utils.dpScale());
            this.F.preScale(f, f);
            path.transform(this.F);
            if (documentData.strokeOverFill) {
                E(path, this.G, canvas);
                E(path, this.H, canvas);
            } else {
                E(path, this.H, canvas);
                E(path, this.G, canvas);
            }
        }
    }

    public final void C(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.strokeOverFill) {
            A(str, this.G, canvas);
            A(str, this.H, canvas);
        } else {
            A(str, this.H, canvas);
            A(str, this.G, canvas);
        }
    }

    public final void D(String str, DocumentData documentData, Canvas canvas, float f) {
        int length = 0;
        while (length < str.length()) {
            String strY = y(str, length);
            length += strY.length();
            C(strY, documentData, canvas);
            canvas.translate(this.G.measureText(strY) + f, 0.0f);
        }
    }

    public final void E(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void F(String str, DocumentData documentData, Font font, Canvas canvas, float f, float f2, float f3) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            FontCharacter fontCharacter = (FontCharacter) this.N.getCharacters().get(FontCharacter.hashFor(str.charAt(i2), font.getFamily(), font.getStyle()));
            if (fontCharacter != null) {
                B(fontCharacter, f2, documentData, canvas);
                canvas.translate((((float) fontCharacter.getWidth()) * f2 * Utils.dpScale()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0094  */
    /* JADX WARN: Code duplicated, block: B:23:0x009f  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bc A[LOOP:1: B:27:0x00b6->B:29:0x00bc, LOOP_END] */
    public final void G(DocumentData documentData, Font font, Canvas canvas) {
        float fFloatValue;
        float fDpScale;
        List<String> listK;
        int size;
        int i2;
        int i3;
        PointF pointF;
        float f;
        List<TextSubLine> listO;
        int i4;
        Typeface typefaceL = L(font);
        if (typefaceL == null) {
            return;
        }
        String textInternal = documentData.text;
        TextDelegate textDelegate = this.M.getTextDelegate();
        if (textDelegate != null) {
            textInternal = textDelegate.getTextInternal(getName(), textInternal);
        }
        this.G.setTypeface(typefaceL);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.W;
        float fFloatValue2 = baseKeyframeAnimation != null ? baseKeyframeAnimation.getValue().floatValue() : documentData.size;
        this.G.setTextSize(Utils.dpScale() * fFloatValue2);
        this.H.setTypeface(this.G.getTypeface());
        this.H.setTextSize(this.G.getTextSize());
        float f2 = documentData.tracking / 10.0f;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.V;
        if (baseKeyframeAnimation2 == null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.U;
            if (baseKeyframeAnimation3 != null) {
                fFloatValue = baseKeyframeAnimation3.getValue().floatValue();
            }
            fDpScale = ((f2 * Utils.dpScale()) * fFloatValue2) / 100.0f;
            listK = K(textInternal);
            size = listK.size();
            i2 = -1;
            i3 = 0;
            while (i3 < size) {
                String str = listK.get(i3);
                pointF = documentData.boxSize;
                if (pointF == null) {
                    f = 0.0f;
                } else {
                    f = pointF.x;
                }
                int i5 = i3;
                listO = O(str, f, font, 0.0f, fDpScale, false);
                for (i4 = 0; i4 < listO.size(); i4++) {
                    TextSubLine textSubLine = listO.get(i4);
                    i2++;
                    canvas.save();
                    N(canvas, documentData, i2, textSubLine.b);
                    D(textSubLine.a, documentData, canvas, fDpScale);
                    canvas.restore();
                }
                i3 = i5 + 1;
            }
        }
        fFloatValue = baseKeyframeAnimation2.getValue().floatValue();
        f2 += fFloatValue;
        fDpScale = ((f2 * Utils.dpScale()) * fFloatValue2) / 100.0f;
        listK = K(textInternal);
        size = listK.size();
        i2 = -1;
        i3 = 0;
        while (i3 < size) {
            String str2 = listK.get(i3);
            pointF = documentData.boxSize;
            if (pointF == null) {
                f = 0.0f;
            } else {
                f = pointF.x;
            }
            int i6 = i3;
            listO = O(str2, f, font, 0.0f, fDpScale, false);
            while (i4 < listO.size()) {
                TextSubLine textSubLine2 = listO.get(i4);
                i2++;
                canvas.save();
                N(canvas, documentData, i2, textSubLine2.b);
                D(textSubLine2.a, documentData, canvas, fDpScale);
                canvas.restore();
            }
            i3 = i6 + 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b A[LOOP:1: B:22:0x0075->B:24:0x007b, LOOP_END] */
    public final void H(DocumentData documentData, Matrix matrix, Font font, Canvas canvas) {
        float fFloatValue;
        float f;
        int i2;
        int i3;
        PointF pointF;
        float f2;
        List<TextSubLine> listO;
        int i4;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation = this.W;
        float fFloatValue2 = (baseKeyframeAnimation != null ? baseKeyframeAnimation.getValue().floatValue() : documentData.size) / 100.0f;
        float scale = Utils.getScale(matrix);
        List<String> listK = K(documentData.text);
        int size = listK.size();
        float f3 = documentData.tracking / 10.0f;
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.V;
        if (baseKeyframeAnimation2 == null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.U;
            if (baseKeyframeAnimation3 != null) {
                fFloatValue = baseKeyframeAnimation3.getValue().floatValue();
            }
            f = f3;
            i2 = -1;
            i3 = 0;
            while (i3 < size) {
                String str = listK.get(i3);
                pointF = documentData.boxSize;
                if (pointF == null) {
                    f2 = 0.0f;
                } else {
                    f2 = pointF.x;
                }
                int i5 = i3;
                listO = O(str, f2, font, fFloatValue2, f, true);
                i4 = 0;
                while (i4 < listO.size()) {
                    TextSubLine textSubLine = listO.get(i4);
                    int i6 = i2 + 1;
                    canvas.save();
                    N(canvas, documentData, i6, textSubLine.b);
                    F(textSubLine.a, documentData, font, canvas, scale, fFloatValue2, f);
                    canvas.restore();
                    i4++;
                    listO = listO;
                    i2 = i6;
                }
                i3 = i5 + 1;
            }
        }
        fFloatValue = baseKeyframeAnimation2.getValue().floatValue();
        f3 += fFloatValue;
        f = f3;
        i2 = -1;
        i3 = 0;
        while (i3 < size) {
            String str2 = listK.get(i3);
            pointF = documentData.boxSize;
            if (pointF == null) {
                f2 = 0.0f;
            } else {
                f2 = pointF.x;
            }
            int i7 = i3;
            listO = O(str2, f2, font, fFloatValue2, f, true);
            i4 = 0;
            while (i4 < listO.size()) {
                TextSubLine textSubLine2 = listO.get(i4);
                int i8 = i2 + 1;
                canvas.save();
                N(canvas, documentData, i8, textSubLine2.b);
                F(textSubLine2.a, documentData, font, canvas, scale, fFloatValue2, f);
                canvas.restore();
                i4++;
                listO = listO;
                i2 = i8;
            }
            i3 = i7 + 1;
        }
    }

    public final TextSubLine I(int i2) {
        for (int size = this.K.size(); size < i2; size++) {
            this.K.add(new TextSubLine());
        }
        return this.K.get(i2 - 1);
    }

    public final List<ContentGroup> J(FontCharacter fontCharacter) {
        if (this.I.containsKey(fontCharacter)) {
            return this.I.get(fontCharacter);
        }
        List<ShapeGroup> shapes = fontCharacter.getShapes();
        int size = shapes.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ContentGroup(this.M, this, shapes.get(i2), this.N));
        }
        this.I.put(fontCharacter, arrayList);
        return arrayList;
    }

    public final List<String> K(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    @Nullable
    public final Typeface L(Font font) {
        Typeface value;
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation = this.X;
        if (baseKeyframeAnimation != null && (value = baseKeyframeAnimation.getValue()) != null) {
            return value;
        }
        Typeface typeface = this.M.getTypeface(font);
        return typeface != null ? typeface : font.getTypeface();
    }

    public final boolean M(int i2) {
        return Character.getType(i2) == 16 || Character.getType(i2) == 27 || Character.getType(i2) == 6 || Character.getType(i2) == 28 || Character.getType(i2) == 8 || Character.getType(i2) == 19;
    }

    public final void N(Canvas canvas, DocumentData documentData, int i2, float f) {
        PointF pointF = documentData.boxPosition;
        PointF pointF2 = documentData.boxSize;
        float fDpScale = Utils.dpScale();
        float f2 = (i2 * documentData.lineHeight * fDpScale) + (pointF == null ? 0.0f : (documentData.lineHeight * fDpScale) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i3 = AnonymousClass3.a[documentData.justification.ordinal()];
        if (i3 == 1) {
            canvas.translate(f3, f2);
        } else if (i3 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else {
            if (i3 != 3) {
                return;
            }
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    public final List<TextSubLine> O(String str, float f, Font font, float f2, float f3, boolean z) {
        float fMeasureText;
        int i2 = 0;
        int i3 = 0;
        boolean z2 = false;
        int i4 = 0;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < str.length(); i5++) {
            char cCharAt = str.charAt(i5);
            if (z) {
                FontCharacter fontCharacter = (FontCharacter) this.N.getCharacters().get(FontCharacter.hashFor(cCharAt, font.getFamily(), font.getStyle()));
                if (fontCharacter != null) {
                    fMeasureText = ((float) fontCharacter.getWidth()) * f2 * Utils.dpScale();
                }
            } else {
                fMeasureText = this.G.measureText(str.substring(i5, i5 + 1));
            }
            float f7 = fMeasureText + f3;
            if (cCharAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                z2 = false;
                i4 = i5;
                f5 = f7;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && cCharAt != ' ') {
                i2++;
                TextSubLine textSubLineI = I(i2);
                if (i4 == i3) {
                    String strSubstring = str.substring(i3, i5);
                    String strTrim = strSubstring.trim();
                    textSubLineI.c(strTrim, (f4 - f7) - ((strTrim.length() - strSubstring.length()) * f6));
                    i3 = i5;
                    i4 = i3;
                    f4 = f7;
                    f5 = f4;
                } else {
                    String strSubstring2 = str.substring(i3, i4 - 1);
                    String strTrim2 = strSubstring2.trim();
                    textSubLineI.c(strTrim2, ((f4 - f5) - ((strSubstring2.length() - strTrim2.length()) * f6)) - f6);
                    f4 = f5;
                    i3 = i4;
                }
            }
        }
        if (f4 > 0.0f) {
            i2++;
            I(i2).c(str.substring(i3), f4);
        }
        return this.K.subList(0, i2);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.COLOR) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.P;
            if (baseKeyframeAnimation != null) {
                removeAnimation(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.P = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.P = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.addUpdateListener(this);
            addAnimation(this.P);
            return;
        }
        if (t == LottieProperty.STROKE_COLOR) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.R;
            if (baseKeyframeAnimation2 != null) {
                removeAnimation(baseKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.R = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.R = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.addUpdateListener(this);
            addAnimation(this.R);
            return;
        }
        if (t == LottieProperty.STROKE_WIDTH) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.T;
            if (baseKeyframeAnimation3 != null) {
                removeAnimation(baseKeyframeAnimation3);
            }
            if (lottieValueCallback == null) {
                this.T = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.T = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.addUpdateListener(this);
            addAnimation(this.T);
            return;
        }
        if (t == LottieProperty.TEXT_TRACKING) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation4 = this.V;
            if (baseKeyframeAnimation4 != null) {
                removeAnimation(baseKeyframeAnimation4);
            }
            if (lottieValueCallback == null) {
                this.V = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.V = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.addUpdateListener(this);
            addAnimation(this.V);
            return;
        }
        if (t == LottieProperty.TEXT_SIZE) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.W;
            if (baseKeyframeAnimation5 != null) {
                removeAnimation(baseKeyframeAnimation5);
            }
            if (lottieValueCallback == null) {
                this.W = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation5 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.W = valueCallbackKeyframeAnimation5;
            valueCallbackKeyframeAnimation5.addUpdateListener(this);
            addAnimation(this.W);
            return;
        }
        if (t != LottieProperty.TYPEFACE) {
            if (t == LottieProperty.TEXT) {
                this.L.setStringValueCallback(lottieValueCallback);
                return;
            }
            return;
        }
        BaseKeyframeAnimation<Typeface, Typeface> baseKeyframeAnimation6 = this.X;
        if (baseKeyframeAnimation6 != null) {
            removeAnimation(baseKeyframeAnimation6);
        }
        if (lottieValueCallback == null) {
            this.X = null;
            return;
        }
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation6 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
        this.X = valueCallbackKeyframeAnimation6;
        valueCallbackKeyframeAnimation6.addUpdateListener(this);
        addAnimation(this.X);
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(Canvas canvas, Matrix matrix, int i2) {
        DocumentData value = this.L.getValue();
        Font font = this.N.getFonts().get(value.fontName);
        if (font == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        z(value, matrix);
        if (this.M.useTextGlyphs()) {
            H(value, matrix, font, canvas);
        } else {
            G(value, font, canvas);
        }
        canvas.restore();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.N.getBounds().width(), this.N.getBounds().height());
    }

    public final String y(String str, int i2) {
        int iCodePointAt = str.codePointAt(i2);
        int iCharCount = Character.charCount(iCodePointAt) + i2;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!M(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j2 = iCodePointAt;
        if (this.J.containsKey(j2)) {
            return (String) this.J.get(j2);
        }
        this.D.setLength(0);
        while (i2 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i2);
            this.D.appendCodePoint(iCodePointAt3);
            i2 += Character.charCount(iCodePointAt3);
        }
        String string = this.D.toString();
        this.J.put(j2, string);
        return string;
    }

    public final void z(DocumentData documentData, Matrix matrix) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.P;
        if (baseKeyframeAnimation != null) {
            this.G.setColor(baseKeyframeAnimation.getValue().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation2 = this.O;
            if (baseKeyframeAnimation2 != null) {
                this.G.setColor(baseKeyframeAnimation2.getValue().intValue());
            } else {
                this.G.setColor(documentData.color);
            }
        }
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation3 = this.R;
        if (baseKeyframeAnimation3 != null) {
            this.H.setColor(baseKeyframeAnimation3.getValue().intValue());
        } else {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation4 = this.Q;
            if (baseKeyframeAnimation4 != null) {
                this.H.setColor(baseKeyframeAnimation4.getValue().intValue());
            } else {
                this.H.setColor(documentData.strokeColor);
            }
        }
        int iIntValue = ((this.x.getOpacity() == null ? 100 : this.x.getOpacity().getValue().intValue()) * OggPageHeader.MAX_SEGMENT_COUNT) / 100;
        this.G.setAlpha(iIntValue);
        this.H.setAlpha(iIntValue);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation5 = this.T;
        if (baseKeyframeAnimation5 != null) {
            this.H.setStrokeWidth(baseKeyframeAnimation5.getValue().floatValue());
            return;
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.S;
        if (baseKeyframeAnimation6 != null) {
            this.H.setStrokeWidth(baseKeyframeAnimation6.getValue().floatValue());
        } else {
            this.H.setStrokeWidth(documentData.strokeWidth * Utils.dpScale());
        }
    }
}
