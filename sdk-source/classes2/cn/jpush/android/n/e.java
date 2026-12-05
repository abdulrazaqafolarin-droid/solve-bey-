package cn.jpush.android.n;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    public static int c = 200;
    protected Context a;
    protected int b;
    private volatile LinkedHashMap<String, cn.jpush.android.b.b> d;
    private volatile LinkedHashMap<String, cn.jpush.android.b.b> e;
    private a f;

    public interface a {
        void a(cn.jpush.android.b.b bVar);

        void a(cn.jpush.android.b.b bVar, cn.jpush.android.b.b bVar2);

        void a(boolean z);

        void b(cn.jpush.android.b.b bVar);
    }

    public static final class b {
        private static final e a = new e();
    }

    private e() {
        this.b = 100;
    }

    private static cn.jpush.android.b.b a(cn.jpush.android.d.d dVar) {
        cn.jpush.android.b.b bVar = new cn.jpush.android.b.b();
        bVar.a = dVar.ak;
        bVar.b = dVar.al;
        bVar.c = dVar.am;
        bVar.d = dVar.an;
        bVar.e = dVar.ap;
        bVar.f = dVar.aq;
        bVar.f349g = dVar.ar;
        bVar.f350h = dVar.as;
        return bVar;
    }

    private LinkedHashMap<String, cn.jpush.android.b.b> d(int i2) {
        return i2 == 2 ? this.e : this.d;
    }

    private void e(int i2) {
        c(i2);
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(this.d.isEmpty() && this.e.isEmpty());
        }
    }

    private void f(int i2) {
        int size = this.d.size();
        if (size > i2) {
            Logger.dd("GeofenceDataHelper", "ShowGeofence count= " + size + ",limit=" + i2 + ",need remove earliest");
            Iterator<cn.jpush.android.b.b> it = this.d.values().iterator();
            while (it.hasNext() && size > i2) {
                cn.jpush.android.b.b next = it.next();
                if (next != null) {
                    a(next);
                }
                it.remove();
                size--;
            }
        }
    }

    public LinkedHashMap<String, cn.jpush.android.b.b> b() {
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.putAll(this.e);
        linkedHashMap.putAll(this.d);
        return linkedHashMap;
    }

    public int c() {
        return this.d.size() + this.e.size();
    }

    public static e a() {
        return b.a;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0165  */
    /* JADX WARN: Code duplicated, block: B:63:0x016c  */
    private void b(Context context) {
        boolean z;
        Iterator<Map.Entry<String, cn.jpush.android.b.b>> it;
        cn.jpush.android.b.b value;
        boolean z2 = false;
        try {
            File fileA = cn.jpush.android.ad.d.a(context, "jpush_geofence_v5_report");
            if (fileA != null && fileA.exists()) {
                this.e = a(context, 2);
            }
            File fileA2 = cn.jpush.android.ad.d.a(context, "jpush_geofence_v5");
            try {
                if (fileA2 == null || !fileA2.exists()) {
                    int iIntValue = ((Integer) Sp.get(context, Key.PushVerCode())).intValue();
                    if (iIntValue >= 318 && iIntValue <= 330) {
                        LinkedHashMap linkedHashMap = (LinkedHashMap) cn.jpush.android.ad.d.a(cn.jpush.android.ad.d.a(context, "jpush_geofence_v3"));
                        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                            Logger.d("GeofenceDataHelper", "old geofences:" + linkedHashMap);
                            LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap2 = new LinkedHashMap<>();
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                linkedHashMap2.put((String) entry.getKey(), a((cn.jpush.android.d.d) entry.getValue()));
                            }
                            if (!linkedHashMap2.isEmpty()) {
                                this.d = linkedHashMap2;
                                z = true;
                            }
                        }
                    } else if (iIntValue > 330 && iIntValue < 350) {
                        this.d = (LinkedHashMap) cn.jpush.android.ad.d.a(cn.jpush.android.ad.d.a(context, "jpush_geofence_v4"));
                        if (this.d != null && !this.d.isEmpty()) {
                            z = true;
                        }
                    }
                    Sp.set(context, Key.PushVerCode().set(Integer.valueOf(cn.jpush.android.m.a.a)));
                    if (this.e == null) {
                        this.e = new LinkedHashMap<>();
                    }
                    if (this.d == null) {
                        this.d = new LinkedHashMap<>();
                    } else {
                        it = this.d.entrySet().iterator();
                        while (it.hasNext()) {
                            value = it.next().getValue();
                            if (value == null && value.f351i == 2) {
                                Logger.dd("GeofenceDataHelper", "save Geofence " + value.a + "to report!");
                                this.e.put(value.a, value);
                                it.remove();
                                z2 = true;
                            }
                        }
                    }
                    boolean zB = b(2);
                    boolean zB2 = b(1);
                    if (z || zB2) {
                        c(1);
                    }
                    if (z2 || zB) {
                        c(2);
                    }
                    Logger.dd("GeofenceDataHelper", "Recover show geofence size:" + this.d.size() + "  report geofence size:" + this.e.size());
                }
                this.d = a(context, 1);
                Sp.set(context, Key.PushVerCode().set(Integer.valueOf(cn.jpush.android.m.a.a)));
            } catch (Throwable th) {
                th = th;
                Logger.dd("GeofenceDataHelper", "recover geofence failed:" + th);
            }
            z = false;
        } catch (Throwable th2) {
            th = th2;
            z = false;
        }
        if (this.e == null) {
            this.e = new LinkedHashMap<>();
        }
        if (this.d == null) {
            this.d = new LinkedHashMap<>();
        } else {
            it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                value = it.next().getValue();
                if (value == null) {
                }
            }
        }
        boolean zB3 = b(2);
        boolean zB4 = b(1);
        if (z) {
            c(1);
        } else {
            c(1);
        }
        if (z2) {
            c(2);
        } else {
            c(2);
        }
        Logger.dd("GeofenceDataHelper", "Recover show geofence size:" + this.d.size() + "  report geofence size:" + this.e.size());
    }

    private void c(int i2) {
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap;
        String str;
        if (i2 == 0) {
            c(2);
            c(1);
            return;
        }
        if (i2 == 2) {
            linkedHashMap = this.e;
            Logger.dd("GeofenceDataHelper", "save report geofence to file");
            str = "jpush_geofence_v5_report";
        } else {
            linkedHashMap = this.d;
            Logger.dd("GeofenceDataHelper", "save show geofence to file");
            str = "jpush_geofence_v5";
        }
        if (linkedHashMap == null) {
            return;
        }
        try {
            File fileA = cn.jpush.android.ad.d.a(this.a, str);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, cn.jpush.android.b.b> entry : linkedHashMap.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().a());
            }
            cn.jpush.android.ad.d.a(fileA.getAbsolutePath(), jSONObject.toString());
        } catch (Throwable th) {
            Logger.ww("GeofenceDataHelper", "save geo to file error:" + th.getMessage());
        }
    }

    private LinkedHashMap<String, cn.jpush.android.b.b> a(Context context, int i2) {
        if (context == null) {
            Logger.w("GeofenceDataHelper", "unexcepted , context is null");
            return null;
        }
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap = new LinkedHashMap<>();
        try {
            File fileA = cn.jpush.android.ad.d.a(context, i2 == 2 ? "jpush_geofence_v5_report" : "jpush_geofence_v5");
            if (fileA.exists()) {
                String strC = cn.jpush.android.ad.d.c(fileA);
                if (!TextUtils.isEmpty(strC)) {
                    JSONObject jSONObject = new JSONObject(strC);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        cn.jpush.android.b.b bVarA = cn.jpush.android.b.b.a(context, jSONObject.getJSONObject(itKeys.next()));
                        if (bVarA != null) {
                            linkedHashMap.put(bVarA.a, bVarA);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            try {
                Logger.w("GeofenceDataHelper", "load objects error:" + th.getMessage());
            } finally {
                n.a((Closeable) null);
            }
        }
        return linkedHashMap;
    }

    private boolean c(cn.jpush.android.b.b bVar) {
        if (bVar != null && !TextUtils.isEmpty(bVar.a) && bVar.b != -1) {
            double d = bVar.f349g;
            if (d >= -90.0d && d <= 90.0d) {
                double d2 = bVar.f;
                if (d2 >= -180.0d && d2 <= 180.0d) {
                    return true;
                }
            }
        }
        Logger.ww("GeofenceDataHelper", "The geofence is invalid, won't operate!");
        return false;
    }

    public void b(cn.jpush.android.b.b bVar) {
        StringBuilder sb;
        String str;
        if (c(bVar)) {
            int i2 = bVar.f351i;
            LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMapD = d(i2);
            Logger.dd("GeofenceDataHelper", "Before add.Current geofence size:" + linkedHashMapD.size() + ",type:" + i2);
            cn.jpush.android.b.b bVar2 = linkedHashMapD.get(bVar.a);
            if (bVar2 == null) {
                if (i2 == 2 && linkedHashMapD.size() >= c) {
                    sb = new StringBuilder();
                    sb.append("Report geofence size limit :");
                    sb.append(c);
                    sb.append(",won't add geofence");
                    str = bVar.a;
                } else if (bVar.e * 1000 <= System.currentTimeMillis()) {
                    sb = new StringBuilder();
                    sb.append("The geofence ");
                    sb.append(bVar.a);
                    str = " is out of date, will not create!";
                } else {
                    f(this.b - 1);
                    linkedHashMapD.put(bVar.a, bVar);
                    a aVar = this.f;
                    if (aVar != null) {
                        aVar.a(bVar);
                    }
                }
                sb.append(str);
                Logger.dd("GeofenceDataHelper", sb.toString());
                return;
            }
            if (bVar.e * 1000 <= System.currentTimeMillis()) {
                linkedHashMapD.remove(bVar.a);
                a(bVar2);
            } else {
                bVar.a(bVar2);
                linkedHashMapD.put(bVar.a, bVar);
                a aVar2 = this.f;
                if (aVar2 != null) {
                    aVar2.a(bVar2, bVar);
                }
            }
            e(i2);
        }
    }

    private boolean b(int i2) {
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap = i2 == 2 ? this.e : this.d;
        boolean z = false;
        if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
            Iterator<Map.Entry<String, cn.jpush.android.b.b>> it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                cn.jpush.android.b.b value = it.next().getValue();
                if (value != null && value.e * 1000 <= System.currentTimeMillis()) {
                    Logger.dd("GeofenceDataHelper", "Geofence " + value.a + " is out of date!");
                    it.remove();
                    z = true;
                }
            }
        }
        return z;
    }

    public void a(int i2) {
        cn.jpush.android.cache.a.d(this.a, i2);
        this.b = i2;
        f(i2);
    }

    public synchronized void a(Context context) {
        if (context == null) {
            return;
        }
        this.a = context.getApplicationContext();
        this.b = cn.jpush.android.cache.a.e(context, 10);
        b(context);
        f(this.b);
    }

    public void a(cn.jpush.android.b.b bVar) {
        if (bVar == null || !TextUtils.isEmpty(bVar.a)) {
            int i2 = bVar.f351i;
            String str = bVar.a;
            LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMapD = d(i2);
            Logger.dd("GeofenceDataHelper", "Before delete.Current geofence size:" + linkedHashMapD.size() + ",type:" + i2);
            if (linkedHashMapD.remove(str) != null) {
                e(i2);
                a aVar = this.f;
                if (aVar != null) {
                    aVar.b(bVar);
                    return;
                }
                return;
            }
            Logger.d("GeofenceDataHelper", "geofence=" + bVar.a + " already not exists");
        }
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    public void a(String str) {
        Logger.d("GeofenceDataHelper", "will delete geofence=" + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        cn.jpush.android.b.b bVar = this.d.get(str);
        cn.jpush.android.b.b bVar2 = this.e.get(str);
        if (bVar != null) {
            a(bVar);
        }
        if (bVar2 != null) {
            a(bVar2);
        }
        if (bVar == null && bVar2 == null) {
            Logger.d("GeofenceDataHelper", "geofence=" + str + " already not exists");
        }
    }

    private void a(String str, JSONObject jSONObject, int i2, boolean z) {
        a aVar;
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMapD = d(i2);
        Logger.dd("GeofenceDataHelper", "Before update.Current geofence size:" + linkedHashMapD.size() + ",type:" + i2);
        cn.jpush.android.b.b bVar = linkedHashMapD.get(str);
        if (bVar == null) {
            Logger.ww("GeofenceDataHelper", "can not update geofence because origin one not found");
            return;
        }
        bVar.b(jSONObject);
        if (bVar.e * 1000 <= System.currentTimeMillis()) {
            linkedHashMapD.remove(str);
            a(bVar);
        } else if (z && (aVar = this.f) != null) {
            aVar.a(bVar, bVar);
        }
        e(i2);
    }

    public void a(String str, JSONObject jSONObject, boolean z) {
        int iOptInt;
        if (TextUtils.isEmpty(str) || jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        if (jSONObject.has("type")) {
            iOptInt = jSONObject.optInt("type", 1);
        } else {
            a(str, jSONObject, 1, z);
            iOptInt = 2;
        }
        a(str, jSONObject, iOptInt, z);
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        LinkedHashMap<String, cn.jpush.android.b.b> linkedHashMap = new LinkedHashMap<>();
        int i2 = 0;
        while (true) {
            try {
                int length = jSONArray.length();
                int length2 = c;
                if (length <= length2) {
                    length2 = jSONArray.length();
                }
                if (i2 >= length2) {
                    break;
                }
                cn.jpush.android.b.b bVarA = cn.jpush.android.b.b.a(jSONArray.getJSONObject(i2));
                linkedHashMap.put(bVarA.a, bVarA);
                i2++;
            } catch (Throwable th) {
                Logger.dd("GeofenceDataHelper", "Replace report geofences failed:" + th.getMessage());
                return;
            }
        }
        this.e = linkedHashMap;
        e(2);
        a aVar = this.f;
        if (aVar != null) {
            aVar.a(null, null);
        }
    }
}
