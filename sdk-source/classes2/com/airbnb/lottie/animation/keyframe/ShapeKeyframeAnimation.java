package com.airbnb.lottie.animation.keyframe;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.animation.content.ShapeModifierContent;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.Keyframe;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ShapeKeyframeAnimation extends BaseKeyframeAnimation<ShapeData, Path> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeData f559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List<ShapeModifierContent> f561i;

    public ShapeKeyframeAnimation(List<Keyframe<ShapeData>> list) {
        super(list);
        this.f559g = new ShapeData();
        this.f560h = new Path();
    }

    public void setShapeModifiers(@Nullable List<ShapeModifierContent> list) {
        this.f561i = list;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation
    public Path getValue(Keyframe<ShapeData> keyframe, float f) {
        this.f559g.interpolateBetween(keyframe.startValue, keyframe.endValue, f);
        ShapeData shapeDataModifyShape = this.f559g;
        List<ShapeModifierContent> list = this.f561i;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                shapeDataModifyShape = this.f561i.get(size).modifyShape(shapeDataModifyShape);
            }
        }
        MiscUtils.getPathFromData(shapeDataModifyShape, this.f560h);
        return this.f560h;
    }
}
