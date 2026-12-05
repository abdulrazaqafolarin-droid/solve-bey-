package cn.jiguang.commons.a;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fy extends a {
    private fy() {
    }

    private static int a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return 0;
        }
        return jSONArrayOptJSONArray.length();
    }

    public static fy b() {
        return gc.a;
    }

    public /* synthetic */ fy(byte b) {
        this();
    }

    private JSONArray b(List<p> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (p pVar : list) {
                if (pVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    a(jSONObject, "itime", Long.valueOf(be.a().l()));
                    a(jSONObject, "radio_type", pVar.f185h);
                    a(jSONObject, "generation", pVar.f184g);
                    a(jSONObject, "carrier", pVar.f);
                    a(jSONObject, "mobile_country_code", Integer.valueOf(pVar.c));
                    a(jSONObject, "mobile_network_code", Integer.valueOf(pVar.d));
                    a(jSONObject, "signal_strength", Integer.valueOf(pVar.f186i));
                    a(jSONObject, "cell_id", Long.valueOf(pVar.a));
                    a(jSONObject, "location_area_code", Integer.valueOf(pVar.b));
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Throwable th) {
            di.d("JLocation", "buildCellJsonArray err: " + th.getMessage());
        }
        return jSONArray;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JLocation";
    }

    private JSONArray a(r rVar) {
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            a(jSONObject, "itime", Long.valueOf(rVar.a));
            a(jSONObject, "tag", rVar.c);
            a(jSONObject, "lat", Double.valueOf(rVar.d));
            a(jSONObject, "lng", Double.valueOf(rVar.e));
            a(jSONObject, "alt", Double.valueOf(rVar.f));
            a(jSONObject, "bear", Double.valueOf(rVar.f191g));
            a(jSONObject, "acc", Double.valueOf(rVar.f192h));
            jSONArray.put(jSONObject);
        } catch (Throwable th) {
            di.d("JLocation", "buildGpsJsonArray err: " + th.getMessage());
        }
        return jSONArray;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0024 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x0035, B:18:0x003f, B:19:0x0044, B:24:0x007c, B:21:0x004a), top: B:28:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x002e A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x0035, B:18:0x003f, B:19:0x0044, B:24:0x007c, B:21:0x004a), top: B:28:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0035 A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x0035, B:18:0x003f, B:19:0x0044, B:24:0x007c, B:21:0x004a), top: B:28:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x003f A[Catch: all -> 0x0020, TryCatch #0 {all -> 0x0020, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0019, B:12:0x0024, B:14:0x002e, B:16:0x0035, B:18:0x003f, B:19:0x0044, B:24:0x007c, B:21:0x004a), top: B:28:0x0009, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private JSONObject b(List<s> list, List<p> list2, r rVar, boolean z) {
        JSONArray jSONArrayA;
        JSONArray jSONArrayB;
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    JSONArray jSONArrayA2 = a(list);
                    if (jSONArrayA2.length() > 0) {
                        jSONObject.put("wifi", jSONArrayA2);
                    }
                }
                if (list2 != null) {
                    jSONArrayB = b(list2);
                    if (jSONArrayB.length() > 0) {
                        jSONObject.put("cell", jSONArrayB);
                    }
                }
                if (rVar != null) {
                    jSONArrayA = a(rVar);
                    if (jSONArrayA.length() > 0) {
                        jSONObject.put("gps", jSONArrayA);
                    }
                }
                if (jSONObject.length() > 0) {
                    try {
                        ay ayVarA = ay.a();
                        a(jSONObject, "network_type", ayVarA.b(1504, z));
                        a(jSONObject, "local_dns", ayVarA.b(1503, z));
                        a(jSONObject, "ipv6", ayVarA.b(2800, z));
                        a(jSONObject, "ip2", ayVarA.b(2801, z));
                    } catch (Throwable th) {
                        di.d("JLocation", "addNetworkInfo err: " + th.getMessage());
                    }
                }
            } catch (Throwable th2) {
                di.d("JLocation", "buildCompleteLocationData err: " + th2.getMessage());
            }
        } else {
            if (list2 != null) {
                jSONArrayB = b(list2);
                if (jSONArrayB.length() > 0) {
                    jSONObject.put("cell", jSONArrayB);
                }
            }
            if (rVar != null) {
                jSONArrayA = a(rVar);
                if (jSONArrayA.length() > 0) {
                    jSONObject.put("gps", jSONArrayA);
                }
            }
            if (jSONObject.length() > 0) {
                ay ayVarA2 = ay.a();
                a(jSONObject, "network_type", ayVarA2.b(1504, z));
                a(jSONObject, "local_dns", ayVarA2.b(1503, z));
                a(jSONObject, "ipv6", ayVarA2.b(2800, z));
                a(jSONObject, "ip2", ayVarA2.b(2801, z));
            }
        }
        return jSONObject;
    }

    private JSONArray a(List<s> list) {
        JSONArray jSONArray = new JSONArray();
        try {
            for (s sVar : list) {
                if (sVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    a(jSONObject, "itime", Long.valueOf(sVar.a));
                    a(jSONObject, "tag", sVar.c);
                    String str = sVar.b;
                    if (str == null) {
                        str = "<unknown ssid>";
                    }
                    a(jSONObject, "ssid", str);
                    a(jSONObject, "mac_address", sVar.e);
                    a(jSONObject, "signal_strength", Integer.valueOf(sVar.d));
                    a(jSONObject, "age", (Object) 0);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Throwable th) {
            di.d("JLocation", "buildWifiJsonArray err: " + th.getMessage());
        }
        return jSONArray;
    }

    private void a(gb gbVar) {
        ec.b().b((Object) 3003);
        gbVar.f145i = ei.a().a(new fz(this, gbVar), 25000L);
        hk.a().a(gbVar.a, new ga(this, gbVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(gb gbVar, r rVar, boolean z) {
        ec ecVarB;
        int iValueOf;
        if (gbVar == null || !gbVar.b.compareAndSet(false, true)) {
            return;
        }
        ScheduledFuture<?> scheduledFuture = gbVar.f145i;
        if (scheduledFuture != null && !scheduledFuture.isDone()) {
            gbVar.f145i.cancel(false);
        }
        if (gbVar.e) {
            if (rVar != null) {
                ec.b().b(Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS));
            } else {
                ec.b().b((Object) 3001);
                if (z) {
                    di.d("JLocation", "gps wait timeout, report without gps");
                }
            }
        }
        StringBuilder sb = new StringBuilder("gps: ");
        sb.append(rVar != null ? "ok" : "null");
        di.a("JLocation", sb.toString());
        if (a(gbVar.c, gbVar.d, rVar, gbVar.a)) {
            ecVarB = ec.b();
            iValueOf = Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS);
        } else {
            ecVarB = ec.b();
            iValueOf = 3001;
        }
        ecVarB.c(iValueOf);
    }

    private void a(JSONObject jSONObject) {
        try {
            di.a("JLocation", "report loc data,wifi=" + a(jSONObject, "wifi") + ",cell=" + a(jSONObject, "cell") + ",gps=" + a(jSONObject, "gps") + ",slice=" + jSONObject.optInt("wifi_slice_index", 0) + "/" + jSONObject.optInt("wifi_slice_count", 0));
            be.a().a(jSONObject, "loc_info");
        } catch (Throwable th) {
            di.d("JLocation", "reportLocationData err: " + th.getMessage());
        }
    }

    private static void a(JSONObject jSONObject, String str, Object obj) {
        if (obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Throwable unused) {
            }
        }
    }

    private static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!"wifi".equals(next)) {
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
        } catch (Throwable th) {
            di.d("JLocation", "copyNonWifiData err: " + th.getMessage());
        }
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        a(z, false, false, false);
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            int iOptInt = jSONObject.optInt("cmd");
            if (jSONObjectOptJSONObject != null && iOptInt == 5) {
                int iOptInt2 = jSONObjectOptJSONObject.optInt("en_config", 0);
                boolean z2 = (iOptInt2 & 1) != 0;
                boolean z3 = (iOptInt2 & 2) != 0;
                boolean z4 = (iOptInt2 & 4) != 0;
                di.a("JLocation", "gps: " + z2 + " cell: " + z3 + " wifi: " + z4);
                a(z, z2, z3, z4);
            }
        } catch (Throwable th) {
            di.d("JLocation", "doBusiness with command err: " + th.getMessage());
        }
    }

    private void a(boolean z, boolean z2, boolean z3, boolean z4) {
        try {
            gb gbVar = new gb(z);
            if (z) {
                if (z4) {
                    if (a(1505, "wifi")) {
                        ec.b().e((Object) 3003);
                        gbVar.c = gf.a(z);
                    } else {
                        gbVar.f144h = true;
                    }
                }
                if (z2) {
                    if (a(1502, "gps")) {
                        gbVar.e = au.a().a(1502, true);
                    } else {
                        gbVar.f = true;
                    }
                }
                if (z3) {
                    if (a(1501, "cell")) {
                        ec.b().d((Object) 3003);
                        gd unused = ge.a;
                        gbVar.d = gd.a(z);
                    } else {
                        gbVar.f143g = true;
                    }
                }
                if (a(z2, z3, z4, gbVar)) {
                    ec.b().c((Object) 3008);
                    return;
                }
            } else {
                ec.b().e((Object) 3003);
                gbVar.c = gf.a(z);
                gbVar.e = au.a().a(1502, false);
                ec.b().d((Object) 3003);
                gd unused2 = ge.a;
                gbVar.d = gd.a(z);
            }
            StringBuilder sb = new StringBuilder("wifi: ");
            List<s> list = gbVar.c;
            sb.append(list != null ? list.size() : 0);
            di.a("JLocation", sb.toString());
            StringBuilder sb2 = new StringBuilder("cell: ");
            List<p> list2 = gbVar.d;
            sb2.append(list2 != null ? list2.size() : 0);
            di.a("JLocation", sb2.toString());
            if (gbVar.e) {
                a(gbVar);
            } else {
                a(gbVar, (r) null, false);
            }
        } catch (Throwable th) {
            di.d("JLocation", "loc err: " + th.getMessage());
            ec.b().c((Object) 3002);
        }
    }

    private static boolean a(int i2, String str) {
        if (ar.a().a(i2)) {
            return true;
        }
        if ("gps".equals(str)) {
            ec.b().b((Object) 3008);
            return false;
        }
        if ("wifi".equals(str)) {
            ec.b().e((Object) 3008);
            return false;
        }
        if (!"cell".equals(str)) {
            return false;
        }
        ec.b().d((Object) 3008);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[Catch: all -> 0x001e, TryCatch #1 {all -> 0x001e, blocks: (B:3:0x0006, B:5:0x0010, B:7:0x0019, B:11:0x0022, B:13:0x002c, B:15:0x0032, B:19:0x0041, B:21:0x004c, B:23:0x0053, B:26:0x007b, B:34:0x00f1, B:33:0x00db, B:25:0x0077, B:28:0x0080, B:30:0x0086), top: B:40:0x0006, inners: #0 }] */
    private boolean a(List<s> list, List<p> list2, r rVar, boolean z) {
        try {
            JSONObject jSONObjectB = b(list, list2, rVar, z);
            if (jSONObjectB.length() == 0) {
                StringBuilder sb = new StringBuilder("no valid loc data - wifi:");
                sb.append(list != null ? list.size() : 0);
                sb.append(" cell:");
                sb.append(list2 != null ? list2.size() : 0);
                sb.append(" gps:");
                sb.append(rVar != null ? "ok" : "null");
                di.d("JLocation", sb.toString());
                return false;
            }
            if (jSONObjectB.has("wifi")) {
                ArrayList<JSONArray> arrayListA = id.a(jSONObjectB.getJSONArray("wifi"));
                di.a("JLocation", "wifi split: " + arrayListA.size());
                if (arrayListA.size() <= 1) {
                    a(jSONObjectB);
                } else {
                    int size = list.size();
                    int i2 = 0;
                    while (i2 < arrayListA.size()) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            a(jSONObjectB, jSONObject);
                            jSONObject.put("wifi", arrayListA.get(i2));
                            int i3 = i2 + 1;
                            jSONObject.put("wifi_slice_index", i3);
                            jSONObject.put("wifi_slice_count", arrayListA.size());
                            jSONObject.put("wifi_total_count", size);
                            a(jSONObject);
                            di.a("JLocation", String.format("wifi slice: %d/%d, count: %d", Integer.valueOf(i3), Integer.valueOf(arrayListA.size()), Integer.valueOf(arrayListA.get(i2).length())));
                            i2 = i3;
                        } catch (Throwable th) {
                            di.d("JLocation", "wifi split err: " + th.getMessage());
                        }
                    }
                }
            } else {
                a(jSONObjectB);
            }
            a.a("JLocation");
            return true;
        } catch (Throwable th2) {
            di.d("JLocation", "processAndReportLocationData err: " + th2.getMessage());
            return false;
        }
    }

    private static boolean a(boolean z, boolean z2, boolean z3, gb gbVar) {
        if (z || z2 || z3) {
            return (!z || gbVar.f) && (!z2 || gbVar.f143g) && (!z3 || gbVar.f144h);
        }
        return false;
    }
}
