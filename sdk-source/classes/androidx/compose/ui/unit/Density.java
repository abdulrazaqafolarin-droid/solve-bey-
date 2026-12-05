package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Density.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Immutable
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0016\u0010\b\u001a\u00020\t*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\b\u001a\u00020\t*\u00020\rH\u0017ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\n*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0010\u001a\u00020\n*\u00020\tH\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0017ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u0003*\u00020\nH\u0017ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0012J\u0016\u0010\u0019\u001a\u00020\u0003*\u00020\rH\u0017ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\f\u0010\u001d\u001a\u00020\u001e*\u00020\u001fH\u0017J\u0016\u0010 \u001a\u00020\u0016*\u00020\u0015H\u0017ø\u0001\u0000¢\u0006\u0004\b!\u0010\u0018J\u0019\u0010\"\u001a\u00020\r*\u00020\u0003H\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0019\u0010\"\u001a\u00020\r*\u00020\tH\u0017ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b#\u0010%R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006&À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/FontScaling;", "density", "", "getDensity$annotations", "()V", "getDensity", "()F", "roundToPx", "", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "Landroidx/compose/ui/geometry/Size;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "(J)F", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-kPz2Gy4", "(F)J", "(I)J", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDensity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,141:1\n26#2:142\n26#2:144\n1#3:143\n169#4:145\n169#4:146\n483#4:147\n198#5:148\n*S KotlinDebug\n*F\n+ 1 Density.kt\nandroidx/compose/ui/unit/Density\n*L\n69#1:142\n86#1:144\n92#1:145\n102#1:146\n125#1:147\n135#1:148\n*E\n"})
public interface Density extends FontScaling {

    /* JADX INFO: compiled from: Density.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m1140roundToPxR2X_6o(@NotNull Density density, long j) {
            return Density.super.m1130roundToPxR2X_6o(j);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m1141roundToPx0680j_4(@NotNull Density density, float f2) {
            return Density.super.m1131roundToPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m1142toDpGaN1DYA(@NotNull Density density, long j) {
            return Density.super.mo1152toDpGaN1DYA(j);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m1144toDpu2uoSUM(@NotNull Density density, int i) {
            return Density.super.m1133toDpu2uoSUM(i);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m1145toDpSizekrfVVM(@NotNull Density density, long j) {
            return Density.super.m1134toDpSizekrfVVM(j);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m1146toPxR2X_6o(@NotNull Density density, long j) {
            return Density.super.m1135toPxR2X_6o(j);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m1147toPx0680j_4(@NotNull Density density, float f2) {
            return Density.super.m1136toPx0680j_4(f2);
        }

        @Stable
        @Deprecated
        @NotNull
        public static Rect toRect(@NotNull Density density, @NotNull DpRect dpRect) {
            return Density.super.toRect(dpRect);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m1148toSizeXkaWNTQ(@NotNull Density density, long j) {
            return Density.super.m1137toSizeXkaWNTQ(j);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m1149toSp0xMU5do(@NotNull Density density, float f2) {
            return Density.super.mo1153toSp0xMU5do(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m1151toSpkPz2Gy4(@NotNull Density density, int i) {
            return Density.super.m1139toSpkPz2Gy4(i);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m1143toDpu2uoSUM(@NotNull Density density, float f2) {
            return Density.super.m1132toDpu2uoSUM(f2);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m1150toSpkPz2Gy4(@NotNull Density density, float f2) {
            return Density.super.m1138toSpkPz2Gy4(f2);
        }

        @Stable
        public static /* synthetic */ void getDensity$annotations() {
        }
    }

    float getDensity();

    @Stable
    /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
    default int m1130roundToPxR2X_6o(long j) {
        return Math.round(m1135toPxR2X_6o(j));
    }

    @Stable
    /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
    default int m1131roundToPx0680j_4(float f2) {
        float fM1136toPx0680j_4 = m1136toPx0680j_4(f2);
        if (Float.isInfinite(fM1136toPx0680j_4)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fM1136toPx0680j_4);
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    default float m1133toDpu2uoSUM(int i) {
        return Dp.m1156constructorimpl(i / getDensity());
    }

    @Stable
    /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
    default long m1134toDpSizekrfVVM(long j) {
        return j != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? DpKt.m1178DpSizeYgX7TsA(m1132toDpu2uoSUM(Size.m332getWidthimpl(j)), m1132toDpu2uoSUM(Size.m329getHeightimpl(j))) : DpSize.INSTANCE.m1263getUnspecifiedMYxV2XQ();
    }

    @Stable
    /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
    default float m1135toPxR2X_6o(long j) {
        if (TextUnitType.m1377equalsimpl0(TextUnit.m1348getTypeUIouoOA(j), TextUnitType.INSTANCE.m1382getSpUIouoOA())) {
            return m1136toPx0680j_4(mo1152toDpGaN1DYA(j));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Stable
    /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
    default float m1136toPx0680j_4(float f2) {
        return f2 * getDensity();
    }

    @Stable
    @NotNull
    default Rect toRect(@NotNull DpRect dpRect) {
        return new Rect(m1136toPx0680j_4(dpRect.m1239getLeftD9Ej5fM()), m1136toPx0680j_4(dpRect.m1241getTopD9Ej5fM()), m1136toPx0680j_4(dpRect.m1240getRightD9Ej5fM()), m1136toPx0680j_4(dpRect.m1238getBottomD9Ej5fM()));
    }

    @Stable
    /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
    default long m1137toSizeXkaWNTQ(long j) {
        return j != androidx.compose.ui.geometry.InlineClassHelperKt.UnspecifiedPackedFloats ? SizeKt.Size(m1136toPx0680j_4(DpSize.m1254getWidthD9Ej5fM(j)), m1136toPx0680j_4(DpSize.m1252getHeightD9Ej5fM(j))) : Size.INSTANCE.m340getUnspecifiedNHjbRc();
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    default long m1139toSpkPz2Gy4(int i) {
        return mo1153toSp0xMU5do(m1133toDpu2uoSUM(i));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
    default long m1138toSpkPz2Gy4(float f2) {
        return mo1153toSp0xMU5do(m1132toDpu2uoSUM(f2));
    }

    @Stable
    /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
    default float m1132toDpu2uoSUM(float f2) {
        return Dp.m1156constructorimpl(f2 / getDensity());
    }
}
