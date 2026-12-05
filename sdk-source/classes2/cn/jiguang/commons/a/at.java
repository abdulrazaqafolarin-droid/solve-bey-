package cn.jiguang.commons.a;

import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class at {
    private static final Set<Integer> a;
    private static final Set<Integer> b;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        b = new HashSet();
        hashSet.add(1001);
        hashSet.add(1010);
        hashSet.add(1012);
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_DRM_SESSION_RELEASED));
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR));
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR));
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED));
        hashSet.add(Integer.valueOf(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED));
        hashSet.add(1113);
        hashSet.add(1114);
        hashSet.add(1102);
        hashSet.add(Integer.valueOf(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS));
        hashSet.add(1503);
        hashSet.add(1601);
        hashSet.add(1615);
        hashSet.add(1602);
        hashSet.add(1603);
        hashSet.add(1604);
        hashSet.add(1605);
        hashSet.add(1607);
        hashSet.add(1608);
        hashSet.add(1609);
        hashSet.add(1610);
        hashSet.add(1611);
        hashSet.add(1613);
        hashSet.add(1614);
        hashSet.add(1508);
        hashSet.add(2800);
        hashSet.add(2801);
        hashSet.add(2004);
        hashSet.add(2005);
        hashSet.add(1100);
        hashSet.add(1110);
        hashSet.add(1040);
    }

    public static boolean a(int i2) {
        boolean zContains = a.contains(Integer.valueOf(i2));
        if (zContains) {
            di.a("DataCollectionBlockConfig", "scd:" + i2 + " gp disabled");
        }
        return zContains;
    }
}
