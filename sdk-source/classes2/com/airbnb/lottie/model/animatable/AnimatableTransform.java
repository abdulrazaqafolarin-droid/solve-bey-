package com.airbnb.lottie.model.animatable;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ModifierContent;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.BaseLayer;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AnimatableTransform implements ModifierContent, ContentModel {

    @Nullable
    public final AnimatablePathValue a;

    @Nullable
    public final AnimatableValue<PointF, PointF> b;

    @Nullable
    public final AnimatableScaleValue c;

    @Nullable
    public final AnimatableFloatValue d;

    @Nullable
    public final AnimatableIntegerValue e;

    @Nullable
    public final AnimatableFloatValue f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final AnimatableFloatValue f572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final AnimatableFloatValue f573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final AnimatableFloatValue f574i;

    public AnimatableTransform() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public TransformKeyframeAnimation createAnimation() {
        return new TransformKeyframeAnimation(this);
    }

    @Nullable
    public AnimatablePathValue getAnchorPoint() {
        return this.a;
    }

    @Nullable
    public AnimatableFloatValue getEndOpacity() {
        return this.f574i;
    }

    @Nullable
    public AnimatableIntegerValue getOpacity() {
        return this.e;
    }

    @Nullable
    public AnimatableValue<PointF, PointF> getPosition() {
        return this.b;
    }

    @Nullable
    public AnimatableFloatValue getRotation() {
        return this.d;
    }

    @Nullable
    public AnimatableScaleValue getScale() {
        return this.c;
    }

    @Nullable
    public AnimatableFloatValue getSkew() {
        return this.f;
    }

    @Nullable
    public AnimatableFloatValue getSkewAngle() {
        return this.f572g;
    }

    @Nullable
    public AnimatableFloatValue getStartOpacity() {
        return this.f573h;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    @Nullable
    public Content toContent(LottieDrawable lottieDrawable, LottieComposition lottieComposition, BaseLayer baseLayer) {
        return null;
    }

    public AnimatableTransform(@Nullable AnimatablePathValue animatablePathValue, @Nullable AnimatableValue<PointF, PointF> animatableValue, @Nullable AnimatableScaleValue animatableScaleValue, @Nullable AnimatableFloatValue animatableFloatValue, @Nullable AnimatableIntegerValue animatableIntegerValue, @Nullable AnimatableFloatValue animatableFloatValue2, @Nullable AnimatableFloatValue animatableFloatValue3, @Nullable AnimatableFloatValue animatableFloatValue4, @Nullable AnimatableFloatValue animatableFloatValue5) {
        this.a = animatablePathValue;
        this.b = animatableValue;
        this.c = animatableScaleValue;
        this.d = animatableFloatValue;
        this.e = animatableIntegerValue;
        this.f573h = animatableFloatValue2;
        this.f574i = animatableFloatValue3;
        this.f = animatableFloatValue4;
        this.f572g = animatableFloatValue5;
    }
}
