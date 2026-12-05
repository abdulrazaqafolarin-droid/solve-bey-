package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@UnstableApi
public abstract class ForwardingTimeline extends Timeline {
    protected final Timeline timeline;

    public ForwardingTimeline(Timeline timeline) {
        this.timeline = timeline;
    }

    public int getFirstWindowIndex(boolean z) {
        return this.timeline.getFirstWindowIndex(z);
    }

    public int getIndexOfPeriod(Object obj) {
        return this.timeline.getIndexOfPeriod(obj);
    }

    public int getLastWindowIndex(boolean z) {
        return this.timeline.getLastWindowIndex(z);
    }

    public int getNextWindowIndex(int i2, int i3, boolean z) {
        return this.timeline.getNextWindowIndex(i2, i3, z);
    }

    public Timeline.Period getPeriod(int i2, Timeline.Period period, boolean z) {
        return this.timeline.getPeriod(i2, period, z);
    }

    public int getPeriodCount() {
        return this.timeline.getPeriodCount();
    }

    public int getPreviousWindowIndex(int i2, int i3, boolean z) {
        return this.timeline.getPreviousWindowIndex(i2, i3, z);
    }

    public Object getUidOfPeriod(int i2) {
        return this.timeline.getUidOfPeriod(i2);
    }

    public Timeline.Window getWindow(int i2, Timeline.Window window, long j2) {
        return this.timeline.getWindow(i2, window, j2);
    }

    public int getWindowCount() {
        return this.timeline.getWindowCount();
    }
}
