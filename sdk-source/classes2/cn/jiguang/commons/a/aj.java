package cn.jiguang.commons.a;

import android.util.SparseArray;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class aj {
    public static final SparseArray<Integer> a;
    public static final Map<String, Integer> b;
    public static final Map<String, Long> c;
    public static final List<Integer> d;
    private static final SparseArray<List<Integer>> e;
    private static Set<Integer> f;

    static {
        SparseArray<Integer> sparseArray = new SparseArray<>(80);
        sparseArray.put(1001, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_UNDERRUN, 1);
        sparseArray.put(1013, 1);
        sparseArray.put(AnalyticsListener.EVENT_VIDEO_ENABLED, 1);
        sparseArray.put(AnalyticsListener.EVENT_LOAD_CANCELED, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_ENABLED, 1);
        sparseArray.put(2001, 1);
        sparseArray.put(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, 1);
        sparseArray.put(AnalyticsListener.EVENT_DRM_KEYS_REMOVED, 1);
        sparseArray.put(AnalyticsListener.EVENT_VIDEO_DISABLED, 1);
        sparseArray.put(1036, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED, 1);
        sparseArray.put(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED, 1);
        sparseArray.put(1900, 1);
        sparseArray.put(1901, 1);
        sparseArray.put(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_TRACK_RELEASED, 1);
        sparseArray.put(AnalyticsListener.EVENT_AUDIO_CODEC_ERROR, 1);
        sparseArray.put(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_MS, 1);
        sparseArray.put(AnalyticsListener.EVENT_DRM_SESSION_RELEASED, 1);
        sparseArray.put(2004, 1);
        sparseArray.put(2005, 1);
        sparseArray.put(1012, 1);
        sparseArray.put(AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED, 1);
        sparseArray.put(1005, 1);
        sparseArray.put(1040, 1);
        sparseArray.put(1100, 2);
        sparseArray.put(1110, 2);
        sparseArray.put(1010, 3);
        sparseArray.put(1605, 3);
        sparseArray.put(1608, 3);
        sparseArray.put(1601, 3);
        sparseArray.put(1610, 3);
        sparseArray.put(1508, 3);
        sparseArray.put(1611, 3);
        sparseArray.put(1602, 3);
        sparseArray.put(1604, 3);
        sparseArray.put(1603, 3);
        sparseArray.put(1606, 3);
        sparseArray.put(1609, 3);
        sparseArray.put(1607, 3);
        sparseArray.put(1800, 3);
        sparseArray.put(1503, 3);
        sparseArray.put(1507, 3);
        sparseArray.put(1506, 3);
        sparseArray.put(1509, 3);
        sparseArray.put(1102, 3);
        sparseArray.put(1615, 3);
        sparseArray.put(2800, 4);
        sparseArray.put(1502, 4);
        sparseArray.put(1505, 4);
        sparseArray.put(1501, 4);
        sparseArray.put(1504, 4);
        sparseArray.put(1114, 4);
        sparseArray.put(1108, 4);
        sparseArray.put(2201, 4);
        sparseArray.put(1109, 4);
        sparseArray.put(1101, 4);
        sparseArray.put(2801, 4);
        sparseArray.put(1035, 4);
        sparseArray.put(1037, 4);
        sparseArray.put(1105, 4);
        sparseArray.put(1039, 4);
        sparseArray.put(1113, 4);
        sparseArray.put(1034, 4);
        sparseArray.put(1033, 4);
        sparseArray.put(1200, 4);
        sparseArray.put(1038, 4);
        sparseArray.put(1612, 4);
        sparseArray.put(1614, 4);
        sparseArray.put(1613, 4);
        sparseArray.put(2100, 4);
        sparseArray.put(2300, 4);
        sparseArray.put(3100, 4);
        sparseArray.put(3101, 4);
        a = sparseArray;
        SparseArray<List<Integer>> sparseArray2 = new SparseArray<>(4);
        sparseArray2.put(1, new ArrayList(30));
        sparseArray2.put(2, new ArrayList(5));
        sparseArray2.put(3, new ArrayList(25));
        sparseArray2.put(4, new ArrayList(30));
        int i2 = 0;
        while (true) {
            SparseArray<Integer> sparseArray3 = a;
            if (i2 >= sparseArray3.size()) {
                e = sparseArray2;
                HashMap map = new HashMap();
                map.put("JAppList", 1100);
                map.put("JAppListFile", 1110);
                map.put("JAppSDK", 1103);
                map.put("JAppMovement", 1101);
                map.put("JAppRunning", 1102);
                map.put("JAppProbe", 1106);
                map.put("JAppActive", 1104);
                map.put("JAppActiveFile", 1112);
                map.put("JDeviceIdMap", Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS));
                map.put("JArp", 1600);
                map.put("JDeviceMac", 2700);
                map.put("JLocation", 1500);
                map.put("JLocationv2", 1500);
                map.put("JDevice", 1000);
                map.put("JBattery", 1200);
                map.put("JDeviceIds", Integer.valueOf(AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED));
                map.put("JDeviceIp", 2800);
                map.put("JDeviceScreen", 2900);
                map.put("JAppPermission", 1300);
                map.put("JBluetooth", 2400);
                b = map;
                HashMap map2 = new HashMap();
                map2.put("JLocationv2", Long.valueOf(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS));
                c = map2;
                d = Arrays.asList(1100, 1101, 1102, 1104, 1112);
                HashSet hashSet = new HashSet(20);
                hashSet.addAll(map.values());
                hashSet.add(2403);
                hashSet.add(2404);
                hashSet.add(2401);
                hashSet.add(2402);
                f = hashSet;
                return;
            }
            sparseArray2.get(sparseArray3.valueAt(i2).intValue()).add(Integer.valueOf(sparseArray3.keyAt(i2)));
            i2++;
        }
    }

    public static int a() {
        return a.size();
    }

    public static List<Integer> b(int i2) {
        List<Integer> list = e.get(i2);
        return list != null ? list : new ArrayList();
    }

    public static boolean c(int i2) {
        return a.indexOfKey(i2) >= 0 || f.contains(Integer.valueOf(i2));
    }

    public static int a(int i2) {
        return a.get(i2, 0).intValue();
    }
}
