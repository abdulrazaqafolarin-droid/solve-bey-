package com.hjq.shape.config;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
public interface IShapeDrawableStyleable {
    int getLineGravityStyleable();

    int getRadiusInBottomEndStyleable();

    int getRadiusInBottomLeftStyleable();

    int getRadiusInBottomRightStyleable();

    int getRadiusInBottomStartStyleable();

    int getRadiusInTopEndStyleable();

    int getRadiusInTopLeftStyleable();

    int getRadiusInTopRightStyleable();

    int getRadiusInTopStartStyleable();

    int getRadiusStyleable();

    int getRingInnerRadiusRatioStyleable();

    int getRingInnerRadiusSizeStyleable();

    int getRingThicknessRatioStyleable();

    int getRingThicknessSizeStyleable();

    int getShadowColorStyleable();

    int getShadowOffsetXStyleable();

    int getShadowOffsetYStyleable();

    int getShadowSizeStyleable();

    int getShapeHeightStyleable();

    int getShapeTypeStyleable();

    int getShapeWidthStyleable();

    default int getSolidCheckedColorStyleable() {
        return 0;
    }

    int getSolidColorStyleable();

    int getSolidDisabledColorStyleable();

    int getSolidFocusedColorStyleable();

    int getSolidGradientCenterColorStyleable();

    int getSolidGradientCenterXStyleable();

    int getSolidGradientCenterYStyleable();

    int getSolidGradientEndColorStyleable();

    int getSolidGradientOrientationStyleable();

    int getSolidGradientRadiusStyleable();

    int getSolidGradientStartColorStyleable();

    int getSolidGradientTypeStyleable();

    int getSolidPressedColorStyleable();

    int getSolidSelectedColorStyleable();

    default int getStrokeCheckedColorStyleable() {
        return 0;
    }

    int getStrokeColorStyleable();

    int getStrokeDashGapStyleable();

    int getStrokeDashSizeStyleable();

    int getStrokeDisabledColorStyleable();

    int getStrokeFocusedColorStyleable();

    int getStrokeGradientCenterColorStyleable();

    int getStrokeGradientEndColorStyleable();

    int getStrokeGradientOrientationStyleable();

    int getStrokeGradientStartColorStyleable();

    int getStrokePressedColorStyleable();

    int getStrokeSelectedColorStyleable();

    int getStrokeSizeStyleable();
}
