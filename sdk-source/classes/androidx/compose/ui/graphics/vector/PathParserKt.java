package androidx.compose.ui.graphics.vector;

import androidx.camera.video.AudioStats;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PathParser.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001aX\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0002\u001aX\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u001a\u001a\u0010\u001a\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u001c0\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0007\u001a\r\u0010\u001e\u001a\u00020\t*\u00020\tH\u0082\b\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u001f"}, d2 = {"EmptyArray", "", "getEmptyArray", "()[F", "arcToBezier", "", "p", "Landroidx/compose/ui/graphics/Path;", "cx", "", "cy", "a", "b", "e1x", "e1y", "theta", "start", "sweep", "drawArc", "x0", "y0", "x1", "y1", "isMoreThanHalf", "", "isPositiveArc", "toPath", "", "Landroidx/compose/ui/graphics/vector/PathNode;", TypedValues.AttributesType.S_TARGET, "toRadians", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,589:1\n588#1:596\n33#2,6:590\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParserKt\n*L\n441#1:596\n211#1:590,6\n*E\n"})
public final class PathParserKt {

    @NotNull
    private static final float[] EmptyArray = new float[0];

    private static final void arcToBezier(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, double d10) {
        double d11 = d4;
        double d12 = 4;
        int iCeil = (int) Math.ceil(Math.abs((d10 * d12) / 3.141592653589793d));
        double dCos = Math.cos(d8);
        double dSin = Math.sin(d8);
        double dCos2 = Math.cos(d9);
        double dSin2 = Math.sin(d9);
        double d13 = -d11;
        double d14 = d13 * dCos;
        double d15 = d5 * dSin;
        double d16 = (d14 * dSin2) - (d15 * dCos2);
        double d17 = d13 * dSin;
        double d18 = d5 * dCos;
        double d19 = (dSin2 * d17) + (dCos2 * d18);
        double d20 = d10 / ((double) iCeil);
        double d21 = d6;
        double d22 = d19;
        double d23 = d16;
        int i = 0;
        double d24 = d7;
        double d25 = d9;
        while (i < iCeil) {
            double d26 = d25 + d20;
            double dSin3 = Math.sin(d26);
            double dCos3 = Math.cos(d26);
            int i2 = iCeil;
            double d27 = (d2 + ((d11 * dCos) * dCos3)) - (d15 * dSin3);
            double d28 = d3 + (d11 * dSin * dCos3) + (d18 * dSin3);
            double d29 = (d14 * dSin3) - (d15 * dCos3);
            double d30 = (dSin3 * d17) + (dCos3 * d18);
            double d31 = d26 - d25;
            double dTan = Math.tan(d31 / ((double) 2));
            double dSin4 = (Math.sin(d31) * (Math.sqrt(d12 + ((3.0d * dTan) * dTan)) - ((double) 1))) / ((double) 3);
            path.cubicTo((float) (d21 + (d23 * dSin4)), (float) (d24 + (d22 * dSin4)), (float) (d27 - (dSin4 * d29)), (float) (d28 - (dSin4 * d30)), (float) d27, (float) d28);
            i++;
            d20 = d20;
            dSin = dSin;
            d21 = d27;
            d17 = d17;
            d25 = d26;
            d22 = d30;
            d12 = d12;
            d23 = d29;
            dCos = dCos;
            iCeil = i2;
            d24 = d28;
            d11 = d4;
        }
    }

    private static final void drawArc(Path path, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = (d8 / ((double) 180)) * 3.141592653589793d;
        double dCos = Math.cos(d11);
        double dSin = Math.sin(d11);
        double d12 = ((d2 * dCos) + (d3 * dSin)) / d6;
        double d13 = (((-d2) * dSin) + (d3 * dCos)) / d7;
        double d14 = ((d4 * dCos) + (d5 * dSin)) / d6;
        double d15 = (((-d4) * dSin) + (d5 * dCos)) / d7;
        double d16 = d12 - d14;
        double d17 = d13 - d15;
        double d18 = 2;
        double d19 = (d12 + d14) / d18;
        double d20 = (d13 + d15) / d18;
        double d21 = (d16 * d16) + (d17 * d17);
        if (d21 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < AudioStats.AUDIO_AMPLITUDE_NONE) {
            double dSqrt = (float) (Math.sqrt(d21) / 1.99999d);
            drawArc(path, d2, d3, d4, d5, d6 * dSqrt, d7 * dSqrt, d8, z, z2);
            return;
        }
        double dSqrt2 = Math.sqrt(d22);
        double d23 = d16 * dSqrt2;
        double d24 = dSqrt2 * d17;
        if (z == z2) {
            d9 = d19 - d24;
            d10 = d20 + d23;
        } else {
            d9 = d19 + d24;
            d10 = d20 - d23;
        }
        double dAtan2 = Math.atan2(d13 - d10, d12 - d9);
        double dAtan3 = Math.atan2(d15 - d10, d14 - d9) - dAtan2;
        if (z2 != (dAtan3 >= AudioStats.AUDIO_AMPLITUDE_NONE)) {
            dAtan3 = dAtan3 > AudioStats.AUDIO_AMPLITUDE_NONE ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d25 = d9 * d6;
        double d26 = d10 * d7;
        arcToBezier(path, (d25 * dCos) - (d26 * dSin), (d25 * dSin) + (d26 * dCos), d6, d7, d2, d3, d11, dAtan2, dAtan3);
    }

    @NotNull
    public static final float[] getEmptyArray() {
        return EmptyArray;
    }

    @NotNull
    public static final Path toPath(@NotNull List<? extends PathNode> list, @NotNull Path path) {
        float f2;
        float f3;
        float x1;
        float dy1;
        float dy;
        float x2;
        float y2;
        float dy2;
        float f4;
        float f5;
        float y1;
        float x3;
        float y3;
        float f6;
        float f7;
        List<? extends PathNode> list2 = list;
        Path path2 = path;
        int iMo395getFillTypeRgk1Os = path.mo395getFillTypeRgk1Os();
        path.rewind();
        path2.mo397setFillTypeoQ8Xj4U(iMo395getFillTypeRgk1Os);
        PathNode pathNode = list.isEmpty() ? PathNode.Close.INSTANCE : list2.get(0);
        int size = list.size();
        float f8 = 0.0f;
        int i = 0;
        float x4 = 0.0f;
        float arcStartY = 0.0f;
        float arcStartX = 0.0f;
        float y = 0.0f;
        float f9 = 0.0f;
        float f10 = 0.0f;
        while (i < size) {
            PathNode pathNode2 = list2.get(i);
            if (pathNode2 instanceof PathNode.Close) {
                path.close();
                pathNode2 = pathNode2;
                f8 = f8;
                i = i;
                size = size;
                x4 = f9;
                arcStartX = x4;
                arcStartY = f10;
                y = arcStartY;
            } else {
                if (pathNode2 instanceof PathNode.RelativeMoveTo) {
                    PathNode.RelativeMoveTo relativeMoveTo = (PathNode.RelativeMoveTo) pathNode2;
                    arcStartX += relativeMoveTo.getDx();
                    y += relativeMoveTo.getDy();
                    path2.relativeMoveTo(relativeMoveTo.getDx(), relativeMoveTo.getDy());
                    f9 = arcStartX;
                } else if (pathNode2 instanceof PathNode.MoveTo) {
                    PathNode.MoveTo moveTo = (PathNode.MoveTo) pathNode2;
                    float x = moveTo.getX();
                    float y4 = moveTo.getY();
                    path2.moveTo(moveTo.getX(), moveTo.getY());
                    arcStartX = x;
                    f9 = arcStartX;
                    y = y4;
                } else {
                    if (pathNode2 instanceof PathNode.RelativeLineTo) {
                        PathNode.RelativeLineTo relativeLineTo = (PathNode.RelativeLineTo) pathNode2;
                        path2.relativeLineTo(relativeLineTo.getDx(), relativeLineTo.getDy());
                        arcStartX += relativeLineTo.getDx();
                        dy2 = relativeLineTo.getDy();
                    } else {
                        if (pathNode2 instanceof PathNode.LineTo) {
                            PathNode.LineTo lineTo = (PathNode.LineTo) pathNode2;
                            path2.lineTo(lineTo.getX(), lineTo.getY());
                            x2 = lineTo.getX();
                            y2 = lineTo.getY();
                        } else {
                            if (pathNode2 instanceof PathNode.RelativeHorizontalTo) {
                                PathNode.RelativeHorizontalTo relativeHorizontalTo = (PathNode.RelativeHorizontalTo) pathNode2;
                                path2.relativeLineTo(relativeHorizontalTo.getDx(), f8);
                                arcStartX += relativeHorizontalTo.getDx();
                            } else if (pathNode2 instanceof PathNode.HorizontalTo) {
                                PathNode.HorizontalTo horizontalTo = (PathNode.HorizontalTo) pathNode2;
                                path2.lineTo(horizontalTo.getX(), y);
                                arcStartX = horizontalTo.getX();
                            } else if (pathNode2 instanceof PathNode.RelativeVerticalTo) {
                                PathNode.RelativeVerticalTo relativeVerticalTo = (PathNode.RelativeVerticalTo) pathNode2;
                                path2.relativeLineTo(f8, relativeVerticalTo.getDy());
                                dy2 = relativeVerticalTo.getDy();
                            } else if (pathNode2 instanceof PathNode.VerticalTo) {
                                PathNode.VerticalTo verticalTo = (PathNode.VerticalTo) pathNode2;
                                path2.lineTo(arcStartX, verticalTo.getY());
                                y = verticalTo.getY();
                            } else {
                                if (pathNode2 instanceof PathNode.RelativeCurveTo) {
                                    PathNode.RelativeCurveTo relativeCurveTo = (PathNode.RelativeCurveTo) pathNode2;
                                    path.relativeCubicTo(relativeCurveTo.getDx1(), relativeCurveTo.getDy1(), relativeCurveTo.getDx2(), relativeCurveTo.getDy2(), relativeCurveTo.getDx3(), relativeCurveTo.getDy3());
                                    x1 = relativeCurveTo.getDx2() + arcStartX;
                                    dy1 = relativeCurveTo.getDy2() + y;
                                    arcStartX += relativeCurveTo.getDx3();
                                    dy = relativeCurveTo.getDy3();
                                } else {
                                    if (pathNode2 instanceof PathNode.CurveTo) {
                                        PathNode.CurveTo curveTo = (PathNode.CurveTo) pathNode2;
                                        path.cubicTo(curveTo.getX1(), curveTo.getY1(), curveTo.getX2(), curveTo.getY2(), curveTo.getX3(), curveTo.getY3());
                                        x1 = curveTo.getX2();
                                        y1 = curveTo.getY2();
                                        x3 = curveTo.getX3();
                                        y3 = curveTo.getY3();
                                    } else if (pathNode2 instanceof PathNode.RelativeReflectiveCurveTo) {
                                        if (pathNode.getIsCurve()) {
                                            f7 = y - arcStartY;
                                            f6 = arcStartX - x4;
                                        } else {
                                            f6 = f8;
                                            f7 = f6;
                                        }
                                        PathNode.RelativeReflectiveCurveTo relativeReflectiveCurveTo = (PathNode.RelativeReflectiveCurveTo) pathNode2;
                                        path.relativeCubicTo(f6, f7, relativeReflectiveCurveTo.getDx1(), relativeReflectiveCurveTo.getDy1(), relativeReflectiveCurveTo.getDx2(), relativeReflectiveCurveTo.getDy2());
                                        x1 = relativeReflectiveCurveTo.getDx1() + arcStartX;
                                        dy1 = relativeReflectiveCurveTo.getDy1() + y;
                                        arcStartX += relativeReflectiveCurveTo.getDx2();
                                        dy = relativeReflectiveCurveTo.getDy2();
                                    } else if (pathNode2 instanceof PathNode.ReflectiveCurveTo) {
                                        if (pathNode.getIsCurve()) {
                                            float f11 = 2;
                                            f5 = (f11 * y) - arcStartY;
                                            f4 = (arcStartX * f11) - x4;
                                        } else {
                                            f4 = arcStartX;
                                            f5 = y;
                                        }
                                        PathNode.ReflectiveCurveTo reflectiveCurveTo = (PathNode.ReflectiveCurveTo) pathNode2;
                                        path.cubicTo(f4, f5, reflectiveCurveTo.getX1(), reflectiveCurveTo.getY1(), reflectiveCurveTo.getX2(), reflectiveCurveTo.getY2());
                                        x1 = reflectiveCurveTo.getX1();
                                        y1 = reflectiveCurveTo.getY1();
                                        x3 = reflectiveCurveTo.getX2();
                                        y3 = reflectiveCurveTo.getY2();
                                    } else if (pathNode2 instanceof PathNode.RelativeQuadTo) {
                                        PathNode.RelativeQuadTo relativeQuadTo = (PathNode.RelativeQuadTo) pathNode2;
                                        path2.relativeQuadraticTo(relativeQuadTo.getDx1(), relativeQuadTo.getDy1(), relativeQuadTo.getDx2(), relativeQuadTo.getDy2());
                                        x4 = relativeQuadTo.getDx1() + arcStartX;
                                        arcStartY = relativeQuadTo.getDy1() + y;
                                        arcStartX += relativeQuadTo.getDx2();
                                        dy2 = relativeQuadTo.getDy2();
                                    } else if (pathNode2 instanceof PathNode.QuadTo) {
                                        PathNode.QuadTo quadTo = (PathNode.QuadTo) pathNode2;
                                        path2.quadraticTo(quadTo.getX1(), quadTo.getY1(), quadTo.getX2(), quadTo.getY2());
                                        x4 = quadTo.getX1();
                                        arcStartY = quadTo.getY1();
                                        x2 = quadTo.getX2();
                                        y2 = quadTo.getY2();
                                    } else if (pathNode2 instanceof PathNode.RelativeReflectiveQuadTo) {
                                        if (pathNode.getIsQuad()) {
                                            f2 = arcStartX - x4;
                                            f3 = y - arcStartY;
                                        } else {
                                            f2 = f8;
                                            f3 = f2;
                                        }
                                        PathNode.RelativeReflectiveQuadTo relativeReflectiveQuadTo = (PathNode.RelativeReflectiveQuadTo) pathNode2;
                                        path2.relativeQuadraticTo(f2, f3, relativeReflectiveQuadTo.getDx(), relativeReflectiveQuadTo.getDy());
                                        x1 = f2 + arcStartX;
                                        dy1 = f3 + y;
                                        arcStartX += relativeReflectiveQuadTo.getDx();
                                        dy = relativeReflectiveQuadTo.getDy();
                                    } else if (pathNode2 instanceof PathNode.ReflectiveQuadTo) {
                                        if (pathNode.getIsQuad()) {
                                            float f12 = 2;
                                            arcStartX = (arcStartX * f12) - x4;
                                            y = (f12 * y) - arcStartY;
                                        }
                                        PathNode.ReflectiveQuadTo reflectiveQuadTo = (PathNode.ReflectiveQuadTo) pathNode2;
                                        path2.quadraticTo(arcStartX, y, reflectiveQuadTo.getX(), reflectiveQuadTo.getY());
                                        float x5 = reflectiveQuadTo.getX();
                                        arcStartY = y;
                                        pathNode2 = pathNode2;
                                        f8 = f8;
                                        i = i;
                                        size = size;
                                        y = reflectiveQuadTo.getY();
                                        float f13 = arcStartX;
                                        arcStartX = x5;
                                        x4 = f13;
                                    } else if (pathNode2 instanceof PathNode.RelativeArcTo) {
                                        PathNode.RelativeArcTo relativeArcTo = (PathNode.RelativeArcTo) pathNode2;
                                        float arcStartDx = relativeArcTo.getArcStartDx() + arcStartX;
                                        float arcStartDy = relativeArcTo.getArcStartDy() + y;
                                        pathNode2 = pathNode2;
                                        i = i;
                                        f8 = 0.0f;
                                        size = size;
                                        drawArc(path, arcStartX, y, arcStartDx, arcStartDy, relativeArcTo.getHorizontalEllipseRadius(), relativeArcTo.getVerticalEllipseRadius(), relativeArcTo.getTheta(), relativeArcTo.isMoreThanHalf(), relativeArcTo.isPositiveArc());
                                        arcStartY = arcStartDy;
                                        y = arcStartY;
                                        x4 = arcStartDx;
                                        arcStartX = x4;
                                    } else {
                                        pathNode2 = pathNode2;
                                        f8 = f8;
                                        i = i;
                                        size = size;
                                        if (pathNode2 instanceof PathNode.ArcTo) {
                                            PathNode.ArcTo arcTo = (PathNode.ArcTo) pathNode2;
                                            drawArc(path, arcStartX, y, arcTo.getArcStartX(), arcTo.getArcStartY(), arcTo.getHorizontalEllipseRadius(), arcTo.getVerticalEllipseRadius(), arcTo.getTheta(), arcTo.isMoreThanHalf(), arcTo.isPositiveArc());
                                            arcStartX = arcTo.getArcStartX();
                                            arcStartY = arcTo.getArcStartY();
                                            y = arcStartY;
                                            x4 = arcStartX;
                                        }
                                    }
                                    arcStartX = x3;
                                    y = y3;
                                    arcStartY = y1;
                                    x4 = x1;
                                }
                                y += dy;
                                arcStartY = dy1;
                                x4 = x1;
                            }
                            pathNode2 = pathNode2;
                            f8 = f8;
                            i = i;
                            size = size;
                        }
                        y = y2;
                        arcStartX = x2;
                        pathNode2 = pathNode2;
                        f8 = f8;
                        i = i;
                        size = size;
                    }
                    y += dy2;
                    pathNode2 = pathNode2;
                    f8 = f8;
                    i = i;
                    size = size;
                }
                f10 = y;
                pathNode2 = pathNode2;
                f8 = f8;
                i = i;
                size = size;
            }
            i++;
            path2 = path;
            pathNode = pathNode2;
            f8 = f8;
            size = size;
            list2 = list;
        }
        return path;
    }

    public static /* synthetic */ Path toPath$default(List list, Path path, int i, Object obj) {
        if ((i & 1) != 0) {
            path = AndroidPath_androidKt.Path();
        }
        return toPath(list, path);
    }

    private static final double toRadians(double d2) {
        return (d2 / ((double) 180)) * 3.141592653589793d;
    }
}
