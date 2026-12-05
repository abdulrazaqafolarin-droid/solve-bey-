package cn.jiguang.commons.a;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.DefaultBandwidthMeter;
import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.applovin.shadow.okhttp3.HttpUrl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ar {
    private final HashMap<Integer, HashSet<Integer>> a;
    private final HashMap<Integer, HashSet<Integer>> b;
    private volatile HashMap<Integer, Boolean> c;

    private ar() {
        String str;
        this.a = new HashMap<>();
        this.b = new HashMap<>();
        this.c = new HashMap<>();
        a(1502, DefaultBandwidthMeter.DEFAULT_SLIDING_WINDOW_MAX_WEIGHT, PathInterpolatorCompat.MAX_NUM_POINTS, 1000);
        a(1100, 2001, 3001, 1001);
        a(1101, 2001, 3001, 1001);
        a(1104, 2001, 3001, 1001);
        a(1112, 2001, 3001, 1001);
        a(1102, 2001, 3001, 1001);
        a(1110, 2001, 3001, 1001);
        a(1108, 2001, 3001, 1001);
        a(1109, 2001, 3001, 1001);
        a(1013, 3003);
        a(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, 3004);
        a(AnalyticsListener.EVENT_VIDEO_ENABLED, 3007);
        a(AnalyticsListener.EVENT_AUDIO_UNDERRUN, 3008);
        a(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, 3005, 2006);
        a(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED, 2005, 3006);
        a(1010, 2009, 3009, 1005);
        a(1505, 2003, 3010, 1012);
        a(1608, AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE, 2010, 3011);
        a(1601, 2004, 3012, AnalyticsListener.EVENT_AUDIO_ENABLED);
        a(1501, AnalyticsListener.EVENT_AUDIO_DECODER_INITIALIZED, 2011, 3013);
        a(2004, 2007, 3014, AnalyticsListener.EVENT_LOAD_ERROR);
        a(1012, 2008, 3015);
        a(2005, 3016, 1010, 2012);
        a(2201, 3017, 2013);
        a(2400, AnalyticsListener.EVENT_AUDIO_SINK_ERROR);
        b(1610, 1608, 1601);
        b(1611, 1608, 1601);
        try {
            ib ibVarA = ib.a();
            an anVar = ao.a;
            anVar.c();
            String strC = ibVarA.c("user_disable_config", "");
            String strC2 = ibVarA.c("user_enable_config", "");
            if (TextUtils.isEmpty(strC) && TextUtils.isEmpty(strC2)) {
                str = "restore:no saved,use default";
            } else {
                if (!strC.isEmpty()) {
                    try {
                        JSONArray jSONArray = new JSONArray(strC);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            int i3 = jSONArray.getInt(i2);
                            anVar.a(Integer.valueOf(i3));
                            anVar.d(Integer.valueOf(i3));
                        }
                    } catch (JSONException e) {
                        di.e("UserConfigManager", "parse disable fail:" + e.getMessage());
                    }
                }
                if (!strC2.isEmpty()) {
                    try {
                        JSONArray jSONArray2 = new JSONArray(strC2);
                        for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                            int i5 = jSONArray2.getInt(i4);
                            anVar.c(Integer.valueOf(i5));
                            anVar.b(Integer.valueOf(i5));
                        }
                    } catch (JSONException e2) {
                        di.e("UserConfigManager", "parse enable fail:" + e2.getMessage());
                    }
                }
                str = "restore:d=" + anVar.e().size() + " e=" + anVar.d().size();
            }
            di.a("UserConfigManager", str);
            b();
        } catch (Throwable th) {
            di.e("UserConfigManager", "restore fail:" + th.getMessage());
        }
    }

    public static ar a() {
        return as.a;
    }

    private void b() {
        an anVar = ao.a;
        HashSet hashSet = new HashSet(anVar.d());
        boolean z = anVar.a;
        boolean z2 = anVar.b;
        boolean z3 = anVar.c;
        HashMap<Integer, Boolean> map = new HashMap<>(this.a.size());
        for (Map.Entry<Integer, HashSet<Integer>> entry : this.a.entrySet()) {
            Integer key = entry.getKey();
            int iIntValue = key.intValue();
            if (!this.b.containsKey(key)) {
                try {
                    map.put(key, Boolean.valueOf(a(iIntValue, entry.getValue(), hashSet, z, z2, z3)));
                } catch (Throwable unused) {
                    di.e("UserConfigManager", "compute fail:" + iIntValue);
                    map.put(key, Boolean.TRUE);
                }
            }
        }
        for (Map.Entry<Integer, HashSet<Integer>> entry2 : this.b.entrySet()) {
            Integer key2 = entry2.getKey();
            int iIntValue2 = key2.intValue();
            Iterator<Integer> it = entry2.getValue().iterator();
            while (true) {
                if (!it.hasNext()) {
                    map.put(key2, Boolean.FALSE);
                    di.a("UserConfigManager", "dep closed:" + iIntValue2);
                    break;
                }
                Boolean bool = map.get(it.next());
                if (bool != null && bool.booleanValue()) {
                    HashSet<Integer> hashSet2 = this.a.get(key2);
                    if (hashSet2 == null) {
                        break;
                    }
                    try {
                        map.put(key2, Boolean.valueOf(a(iIntValue2, hashSet2, hashSet, z, z2, z3)));
                        break;
                    } catch (Throwable unused2) {
                        di.e("UserConfigManager", "compute dep fail:" + iIntValue2);
                        map.put(key2, Boolean.TRUE);
                        break;
                    }
                }
            }
        }
        this.c = map;
        di.a("UserConfigManager", "recompute done size=" + map.size());
    }

    public /* synthetic */ ar(byte b) {
        this();
    }

    private static String a(HashSet<Integer> hashSet) {
        if (hashSet != null && !hashSet.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator<Integer> it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                return jSONArray.toString();
            } catch (Throwable th) {
                di.e("UserConfigManager", "convert fail:" + th.getMessage());
            }
        }
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    private void b(int i2, int... iArr) {
        HashSet<Integer> hashSet = new HashSet<>();
        int length = iArr.length;
        for (int i3 = 0; i3 < 2; i3++) {
            hashSet.add(Integer.valueOf(iArr[i3]));
        }
        this.b.put(Integer.valueOf(i2), hashSet);
    }

    private void a(int i2, int... iArr) {
        HashSet<Integer> hashSet = new HashSet<>();
        for (int i3 : iArr) {
            hashSet.add(Integer.valueOf(i3));
        }
        this.a.put(Integer.valueOf(i2), hashSet);
    }

    public final void a(Bundle bundle) {
        boolean z;
        boolean z2 = false;
        if (bundle != null) {
            try {
                if (bundle.size() != 0) {
                    if (bundle.containsKey("DISABLE_DATA") || bundle.containsKey("ENABLE_DATA")) {
                        ArrayList<Integer> arrayList = (ArrayList) bundle.getSerializable("DISABLE_DATA");
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        ArrayList<Integer> arrayList2 = (ArrayList) bundle.getSerializable("ENABLE_DATA");
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        di.a("UserConfigManager", "cfg update d:" + arrayList.size() + " e:" + arrayList2.size());
                        synchronized (this) {
                            try {
                                an anVar = ao.a;
                                if (!arrayList.isEmpty()) {
                                    z = false;
                                    for (Integer num : arrayList) {
                                        if (anVar.a(num.intValue())) {
                                            boolean zA = anVar.a(num);
                                            boolean zD = anVar.d(num);
                                            if (zA || zD) {
                                                z = true;
                                            }
                                        }
                                    }
                                } else {
                                    z = false;
                                }
                                if (!arrayList2.isEmpty()) {
                                    for (Integer num2 : arrayList2) {
                                        if (anVar.a(num2.intValue())) {
                                            boolean zC = anVar.c(num2);
                                            boolean zB = anVar.b(num2);
                                            if (zC || zB) {
                                                z = true;
                                            }
                                        }
                                    }
                                }
                                z2 = z;
                                if (z2) {
                                    b();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                di.e("UserConfigManager", "cfg update fail:" + th2.getMessage());
            }
            if (z2) {
                try {
                    ib ibVarA = ib.a();
                    HashSet<Integer> hashSetE = ao.a.e();
                    HashSet<Integer> hashSetD = ao.a.d();
                    ibVarA.b("user_disable_config", a(hashSetE));
                    ibVarA.b("user_enable_config", a(hashSetD));
                    di.a("UserConfigManager", "sp saved d:" + hashSetE.size() + " e:" + hashSetD.size());
                    return;
                } catch (Throwable th3) {
                    di.e("UserConfigManager", "sp save fail:" + th3.getMessage());
                    return;
                }
            }
            return;
        }
        di.a("UserConfigManager", "cfg:empty");
    }

    public final boolean a(int i2) {
        Boolean bool = this.c.get(Integer.valueOf(i2));
        return bool == null || bool.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean a(int i2, HashSet<Integer> hashSet, HashSet<Integer> hashSet2, boolean z, boolean z2, boolean z3) {
        if (hashSet == null || hashSet.isEmpty()) {
            return true;
        }
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        Object[] objArr = false;
        for (Integer num : hashSet) {
            if (num.intValue() >= 1000 && num.intValue() <= 1999) {
                z4 = true;
            } else if (num.intValue() >= 2000 && num.intValue() <= 2999) {
                z5 = true;
            } else if (num.intValue() >= 3000 && num.intValue() <= 3999) {
                z6 = true;
            }
            if (hashSet2.contains(num)) {
                objArr = true;
            }
        }
        Object[] objArr2 = (z4 && z) || (z5 && z2) || (z6 && z3);
        int i3 = (z4 ? 1 : 0) + (z5 ? 1 : 0) + (z6 ? 1 : 0);
        if (i2 == 2400) {
            return !objArr2 == true || objArr == true;
        }
        if (i3 == 1) {
            if (z6 && (z || z2)) {
                return true;
            }
            if (z5 && (z || z3)) {
                return true;
            }
            if ((z4 && (z2 || z3)) || objArr != false) {
                return true;
            }
        } else if (i3 == 2) {
            if (z5 && z6 && z) {
                return true;
            }
            if (z4 && z6 && z2) {
                return true;
            }
            if ((z4 && z5 && z3) || objArr != false) {
                return true;
            }
        }
        if (objArr == true || objArr2 != true) {
            return true;
        }
        di.a("UserConfigManager", "scd:" + i2 + " disabled tc=" + i3 + " p=" + z4 + " o=" + z5 + " v=" + z6 + " jp=" + z + " jo=" + z2 + " jv=" + z3);
        return false;
    }
}
