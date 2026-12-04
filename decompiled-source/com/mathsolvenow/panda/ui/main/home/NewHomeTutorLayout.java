package com.mathsolvenow.panda.ui.main.home;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NewHomeTutorLayout.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeTutorLayout;", "", "<init>", "()V", "measure", "Lcom/mathsolvenow/panda/ui/main/home/NewHomeTutorLayout$Metrics;", "width", "", "fontScale", "Metrics", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NewHomeTutorLayout {

    @NotNull
    public static final NewHomeTutorLayout INSTANCE = new NewHomeTutorLayout();

    /* JADX INFO: compiled from: NewHomeTutorLayout.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/mathsolvenow/panda/ui/main/home/NewHomeTutorLayout$Metrics;", "", "", "copyWidth", "artworkScale", "<init>", "(FF)V", "component1", "()F", "component2", "copy", "(FF)Lcom/mathsolvenow/panda/ui/main/home/NewHomeTutorLayout$Metrics;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "getCopyWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getArtworkScale", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Metrics {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final float copyWidth;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final float artworkScale;

        public Metrics(float f, float f2) {
            this.copyWidth = f;
            this.artworkScale = f2;
        }

        public static /* synthetic */ Metrics copy$default(Metrics metrics, float f, float f2, int i, Object obj) {
            if ((i & 1) != 0) {
                f = metrics.copyWidth;
            }
            if ((i & 2) != 0) {
                f2 = metrics.artworkScale;
            }
            return metrics.copy(f, f2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final float getCopyWidth() {
            return this.copyWidth;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final float getArtworkScale() {
            return this.artworkScale;
        }

        @NotNull
        public final Metrics copy(float copyWidth, float artworkScale) {
            return new Metrics(copyWidth, artworkScale);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Metrics)) {
                return false;
            }
            Metrics metrics = (Metrics) other;
            return Float.compare(this.copyWidth, metrics.copyWidth) == 0 && Float.compare(this.artworkScale, metrics.artworkScale) == 0;
        }

        public final float getArtworkScale() {
            return this.artworkScale;
        }

        public final float getCopyWidth() {
            return this.copyWidth;
        }

        public int hashCode() {
            return (Float.hashCode(this.copyWidth) * 31) + Float.hashCode(this.artworkScale);
        }

        @NotNull
        public String toString() {
            return "Metrics(copyWidth=" + this.copyWidth + ", artworkScale=" + this.artworkScale + ")";
        }
    }

    @NotNull
    public final Metrics measure(float width, float fontScale) {
        float fCoerceAtLeast = RangesKt.coerceAtLeast(width - 32.0f, 0.0f);
        float fCoerceAtMost = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(fontScale, 1.0f) * 158.0f, 0.6f * fCoerceAtLeast);
        return new Metrics(fCoerceAtMost, RangesKt.coerceIn((fCoerceAtLeast - fCoerceAtMost) / 244.0f, 0.0f, 1.0f));
    }
}
