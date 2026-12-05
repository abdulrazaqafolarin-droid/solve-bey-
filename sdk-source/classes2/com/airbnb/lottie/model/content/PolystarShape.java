package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.PolystarContent;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PolystarShape implements ContentModel {
    public final String a;
    public final Type b;
    public final AnimatableFloatValue c;
    public final AnimatableValue<PointF, PointF> d;
    public final AnimatableFloatValue e;
    public final AnimatableFloatValue f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnimatableFloatValue f584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AnimatableFloatValue f585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AnimatableFloatValue f586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f588k;

    public enum Type {
        STAR(1),
        POLYGON(2);

        private final int value;

        Type(int i2) {
            this.value = i2;
        }

        public static Type forValue(int i2) {
            for (Type type : values()) {
                if (type.value == i2) {
                    return type;
                }
            }
            return null;
        }
    }

    public PolystarShape(String str, Type type, AnimatableFloatValue animatableFloatValue, AnimatableValue<PointF, PointF> animatableValue, AnimatableFloatValue animatableFloatValue2, AnimatableFloatValue animatableFloatValue3, AnimatableFloatValue animatableFloatValue4, AnimatableFloatValue animatableFloatValue5, AnimatableFloatValue animatableFloatValue6, boolean z, boolean z2) {
        this.a = str;
        this.b = type;
        this.c = animatableFloatValue;
        this.d = animatableValue;
        this.e = animatableFloatValue2;
        this.f = animatableFloatValue3;
        this.f584g = animatableFloatValue4;
        this.f585h = animatableFloatValue5;
        this.f586i = animatableFloatValue6;
        this.f587j = z;
        this.f588k = z2;
    }

    public AnimatableFloatValue getInnerRadius() {
        return this.f;
    }

    public AnimatableFloatValue getInnerRoundedness() {
        return this.f585h;
    }

    public String getName() {
        return this.a;
    }

    public AnimatableFloatValue getOuterRadius() {
        return this.f584g;
    }

    public AnimatableFloatValue getOuterRoundedness() {
        return this.f586i;
    }

    public AnimatableFloatValue getPoints() {
        return this.c;
    }

    public AnimatableValue<PointF, PointF> getPosition() {
        return this.d;
    }

    public AnimatableFloatValue getRotation() {
        return this.e;
    }

    public Type getType() {
        return this.b;
    }

    public boolean isHidden() {
        return this.f587j;
    }

    public boolean isReversed() {
        return this.f588k;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        return new PolystarContent(lottieDrawable, baseLayer, this);
    }
}
