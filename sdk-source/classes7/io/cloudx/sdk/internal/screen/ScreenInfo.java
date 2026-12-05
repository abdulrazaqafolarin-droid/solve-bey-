package io.cloudx.sdk.internal.screen;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScreenInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013¨\u0006,"}, d2 = {"Lio/cloudx/sdk/internal/screen/ScreenInfo;", "", "", "widthPx", "heightPx", "widthDp", "heightDp", "densityDpi", "", "density", "<init>", "(IIIIIF)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "()F", "copy", "(IIIIIF)Lio/cloudx/sdk/internal/screen/ScreenInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getWidthPx", "b", "getHeightPx", "c", "getWidthDp", "d", "getHeightDp", "e", "getDensityDpi", "f", "F", "getDensity", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScreenInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int widthPx;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int heightPx;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int widthDp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int heightDp;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int densityDpi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final float density;

    public ScreenInfo(int i, int i2, int i3, int i4, int i5, float f) {
        this.widthPx = i;
        this.heightPx = i2;
        this.widthDp = i3;
        this.heightDp = i4;
        this.densityDpi = i5;
        this.density = f;
    }

    public static /* synthetic */ ScreenInfo copy$default(ScreenInfo screenInfo, int i, int i2, int i3, int i4, int i5, float f, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = screenInfo.widthPx;
        }
        if ((i6 & 2) != 0) {
            i2 = screenInfo.heightPx;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = screenInfo.widthDp;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = screenInfo.heightDp;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = screenInfo.densityDpi;
        }
        int i10 = i5;
        if ((i6 & 32) != 0) {
            f = screenInfo.density;
        }
        return screenInfo.copy(i, i7, i8, i9, i10, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidthPx() {
        return this.widthPx;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeightPx() {
        return this.heightPx;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getWidthDp() {
        return this.widthDp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHeightDp() {
        return this.heightDp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDensityDpi() {
        return this.densityDpi;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getDensity() {
        return this.density;
    }

    @NotNull
    public final ScreenInfo copy(int widthPx, int heightPx, int widthDp, int heightDp, int densityDpi, float density) {
        return new ScreenInfo(widthPx, heightPx, widthDp, heightDp, densityDpi, density);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenInfo)) {
            return false;
        }
        ScreenInfo screenInfo = (ScreenInfo) other;
        return this.widthPx == screenInfo.widthPx && this.heightPx == screenInfo.heightPx && this.widthDp == screenInfo.widthDp && this.heightDp == screenInfo.heightDp && this.densityDpi == screenInfo.densityDpi && Float.compare(this.density, screenInfo.density) == 0;
    }

    public final float getDensity() {
        return this.density;
    }

    public final int getDensityDpi() {
        return this.densityDpi;
    }

    public final int getHeightDp() {
        return this.heightDp;
    }

    public final int getHeightPx() {
        return this.heightPx;
    }

    public final int getWidthDp() {
        return this.widthDp;
    }

    public final int getWidthPx() {
        return this.widthPx;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.widthPx) * 31) + Integer.hashCode(this.heightPx)) * 31) + Integer.hashCode(this.widthDp)) * 31) + Integer.hashCode(this.heightDp)) * 31) + Integer.hashCode(this.densityDpi)) * 31) + Float.hashCode(this.density);
    }

    @NotNull
    public String toString() {
        return "ScreenInfo(widthPx=" + this.widthPx + ", heightPx=" + this.heightPx + ", widthDp=" + this.widthDp + ", heightDp=" + this.heightDp + ", densityDpi=" + this.densityDpi + ", density=" + this.density + ')';
    }
}
