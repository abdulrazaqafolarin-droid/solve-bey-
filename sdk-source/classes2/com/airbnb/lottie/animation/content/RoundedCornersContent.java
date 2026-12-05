package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {
    public final LottieDrawable a;
    public final String b;
    public final BaseKeyframeAnimation<Float, Float> c;

    @Nullable
    public ShapeData d;

    public RoundedCornersContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, RoundedCorners roundedCorners) {
        this.a = lottieDrawable;
        this.b = roundedCorners.getName();
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationCreateAnimation = roundedCorners.getCornerRadius().createAnimation();
        this.c = baseKeyframeAnimationCreateAnimation;
        baseLayer.addAnimation(baseKeyframeAnimationCreateAnimation);
        baseKeyframeAnimationCreateAnimation.addUpdateListener(this);
    }

    public static int a(int i2, int i3) {
        int i4 = i2 / i3;
        return ((i2 ^ i3) >= 0 || i3 * i4 == i2) ? i4 : i4 - 1;
    }

    public static int b(int i2, int i3) {
        return i2 - (a(i2, i3) * i3);
    }

    @NonNull
    public final ShapeData c(ShapeData shapeData) {
        List<CubicCurveData> curves = shapeData.getCurves();
        boolean zIsClosed = shapeData.isClosed();
        int size = curves.size() - 1;
        int i2 = 0;
        while (size >= 0) {
            CubicCurveData cubicCurveData = curves.get(size);
            CubicCurveData cubicCurveData2 = curves.get(b(size - 1, curves.size()));
            PointF vertex = (size != 0 || zIsClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            i2 = (((size != 0 || zIsClosed) ? cubicCurveData2.getControlPoint2() : vertex).equals(vertex) && cubicCurveData.getControlPoint1().equals(vertex) && !(!shapeData.isClosed() && size == 0 && size == curves.size() - 1)) ? i2 + 2 : i2 + 1;
            size--;
        }
        ShapeData shapeData2 = this.d;
        if (shapeData2 == null || shapeData2.getCurves().size() != i2) {
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(new CubicCurveData());
            }
            this.d = new ShapeData(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.d.setClosed(zIsClosed);
        return this.d;
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.b;
    }

    public BaseKeyframeAnimation<Float, Float> getRoundedCorners() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    @Override // com.airbnb.lottie.animation.content.ShapeModifierContent
    public ShapeData modifyShape(ShapeData shapeData) {
        boolean z;
        List<CubicCurveData> curves = shapeData.getCurves();
        if (curves.size() <= 2) {
            return shapeData;
        }
        float fFloatValue = this.c.getValue().floatValue();
        if (fFloatValue == 0.0f) {
            return shapeData;
        }
        ShapeData shapeDataC = c(shapeData);
        shapeDataC.setInitialPoint(shapeData.getInitialPoint().x, shapeData.getInitialPoint().y);
        List<CubicCurveData> curves2 = shapeDataC.getCurves();
        boolean zIsClosed = shapeData.isClosed();
        int i2 = 0;
        int i3 = 0;
        while (i2 < curves.size()) {
            CubicCurveData cubicCurveData = curves.get(i2);
            CubicCurveData cubicCurveData2 = curves.get(b(i2 - 1, curves.size()));
            CubicCurveData cubicCurveData3 = curves.get(b(i2 - 2, curves.size()));
            PointF vertex = (i2 != 0 || zIsClosed) ? cubicCurveData2.getVertex() : shapeData.getInitialPoint();
            PointF controlPoint2 = (i2 != 0 || zIsClosed) ? cubicCurveData2.getControlPoint2() : vertex;
            PointF controlPoint1 = cubicCurveData.getControlPoint1();
            PointF vertex2 = cubicCurveData3.getVertex();
            PointF vertex3 = cubicCurveData.getVertex();
            if (!shapeData.isClosed() && i2 == 0) {
                z = i2 == curves.size() + (-1);
            }
            if (controlPoint2.equals(vertex) && controlPoint1.equals(vertex) && !z) {
                float f = vertex.x;
                float f2 = f - vertex2.x;
                float f3 = vertex.y;
                float f4 = f3 - vertex2.y;
                float f5 = vertex3.x - f;
                float f6 = vertex3.y - f3;
                float fHypot = (float) Math.hypot(f2, f4);
                float fHypot2 = (float) Math.hypot(f5, f6);
                float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                float f7 = vertex.x;
                float f8 = ((vertex2.x - f7) * fMin) + f7;
                float f9 = vertex.y;
                float f10 = ((vertex2.y - f9) * fMin) + f9;
                float f11 = ((vertex3.x - f7) * fMin2) + f7;
                float f12 = ((vertex3.y - f9) * fMin2) + f9;
                float f13 = f8 - ((f8 - f7) * 0.5519f);
                float f14 = f10 - ((f10 - f9) * 0.5519f);
                float f15 = f11 - ((f11 - f7) * 0.5519f);
                float f16 = f12 - ((f12 - f9) * 0.5519f);
                CubicCurveData cubicCurveData4 = curves2.get(b(i3 - 1, curves2.size()));
                CubicCurveData cubicCurveData5 = curves2.get(i3);
                cubicCurveData4.setControlPoint2(f8, f10);
                cubicCurveData4.setVertex(f8, f10);
                if (i2 == 0) {
                    shapeDataC.setInitialPoint(f8, f10);
                }
                cubicCurveData5.setControlPoint1(f13, f14);
                CubicCurveData cubicCurveData6 = curves2.get(i3 + 1);
                cubicCurveData5.setControlPoint2(f15, f16);
                cubicCurveData5.setVertex(f11, f12);
                cubicCurveData6.setControlPoint1(f11, f12);
                i3 += 2;
            } else {
                CubicCurveData cubicCurveData7 = curves2.get(b(i3 - 1, curves2.size()));
                CubicCurveData cubicCurveData8 = curves2.get(i3);
                cubicCurveData7.setControlPoint2(cubicCurveData2.getControlPoint2().x, cubicCurveData2.getControlPoint2().y);
                cubicCurveData7.setVertex(cubicCurveData2.getVertex().x, cubicCurveData2.getVertex().y);
                cubicCurveData8.setControlPoint1(cubicCurveData.getControlPoint1().x, cubicCurveData.getControlPoint1().y);
                i3++;
            }
            i2++;
            curves = curves;
        }
        return shapeDataC;
    }

    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation.AnimationListener
    public void onValueChanged() {
        this.a.invalidateSelf();
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
    }
}
