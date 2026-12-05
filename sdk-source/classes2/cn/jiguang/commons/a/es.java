package cn.jiguang.commons.a;

import android.content.BroadcastReceiver;
import android.text.TextUtils;
import com.applovin.shadow.okio.Utf8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class es extends a {
    public static final String a = hf.a(new byte[]{81, 78, 125, 122, 121, 120, 84, 14, 112, 102, 98, 116, 94, 84, 55, 105, 117, 101, 89, 79, 119, 38, 70, 80, 115, 107, 88, 79, 83, 78, 113, 100, 93, 77, 82});
    public static final String b = hf.a(new byte[]{120, 102, 114, 99, 95, 73, 125, 38, 127, 127, 68, 69, 119, 124, 56, 112, 83, 84, 112, 103, 120, Utf8.REPLACEMENT_BYTE, 96, 97, 90, 67, 87, 86, 117, 127, 75, 77, 91, 94, 102, 101, 93});
    private final AtomicReference<BroadcastReceiver> c = new AtomicReference<>();

    public static es b() {
        return et.a;
    }

    private static List<n> d() {
        try {
            return ay.a().c(1100, false);
        } catch (Throwable th) {
            di.e("JAppMovement", "get current app list err:" + th.getMessage());
            return null;
        }
    }

    private static List<n> e(String str) {
        try {
            String strB = he.b(str);
            return TextUtils.isEmpty(strB) ? new ArrayList() : gr.a(strB);
        } catch (Throwable th) {
            di.e("JAppMovement", "read cache file err:" + th.getMessage());
            return new ArrayList();
        }
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JAppMovement";
    }

    public final void c() {
        try {
            BroadcastReceiver andSet = this.c.getAndSet(null);
            if (andSet == null) {
                di.a("JAppMovement", "app receiver not registered");
            } else {
                a(andSet);
                di.a("JAppMovement", "app receiver unregistered ok");
            }
        } catch (Throwable th) {
            di.e("JAppMovement", "unregister receiver err:" + th.getMessage());
        }
    }

    private static void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            gy.a().unregisterReceiver(broadcastReceiver);
        }
    }

    private static JSONObject b(String str, n nVar, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action", str);
            jSONObject.put("app_name", nVar.a);
            jSONObject.put("appid", nVar.b);
            jSONObject.put("source", i2);
            jSONObject.put("update_time", nVar.f181k);
            jSONObject.put("install_time", nVar.f180j);
            jSONObject.put("install_type", nVar.e);
            return jSONObject;
        } catch (Throwable th) {
            di.e("JAppMovement", "create package event data err:" + th.getMessage());
            return new JSONObject();
        }
    }

    private void a(String str, n nVar, int i2) {
        try {
            di.a("JAppMovement", "reporting app change:" + str + ", app:" + nVar.a);
            be.a().a(b(str, nVar, i2), "app_add_rmv");
        } catch (Throwable th) {
            di.e("JAppMovement", "report app change err:" + th.getMessage());
        }
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            di.a("JAppMovement", "start app change detection");
            try {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                List<n> listE = e(e.e);
                List<n> listE2 = e(e.f);
                di.a("JAppMovement", "broadcast events - adds:" + listE.size() + ", removes:" + listE2.size());
                ArrayList<n> arrayList = new ArrayList();
                ArrayList<n> arrayList2 = new ArrayList();
                List<n> listA = gr.a();
                List<n> listD = d();
                StringBuilder sb = new StringBuilder("backup app list size:");
                sb.append(listA == null ? 0 : listA.size());
                di.a("JAppMovement", sb.toString());
                StringBuilder sb2 = new StringBuilder("current app list size:");
                sb2.append(listD == null ? 0 : listD.size());
                di.a("JAppMovement", sb2.toString());
                if (listA != null && listD != null && !listA.isEmpty() && !listD.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    Iterator<n> it = listA.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().b);
                    }
                    Iterator<n> it2 = listD.iterator();
                    while (it2.hasNext()) {
                        hashSet2.add(it2.next().b);
                    }
                    for (n nVar : listD) {
                        if (!hashSet.contains(nVar.b)) {
                            arrayList.add(nVar);
                        }
                    }
                    for (n nVar2 : listA) {
                        if (!hashSet2.contains(nVar2.b)) {
                            arrayList2.add(nVar2);
                        }
                    }
                }
                di.a("JAppMovement", "comparison events - adds:" + arrayList.size() + ", removes:" + arrayList2.size());
                if (listE.isEmpty() && listE2.isEmpty() && arrayList.isEmpty() && arrayList2.isEmpty()) {
                    di.a("JAppMovement", "no app changes detected, skipping");
                    return;
                }
                HashMap map3 = new HashMap();
                HashMap map4 = new HashMap();
                for (n nVar3 : listE) {
                    if (!map2.containsKey(nVar3.b)) {
                        map.put(nVar3.b, nVar3);
                        map3.put(nVar3.b, 0);
                    }
                }
                for (n nVar4 : listE2) {
                    if (!map.containsKey(nVar4.b)) {
                        map2.put(nVar4.b, nVar4);
                        map4.put(nVar4.b, 0);
                    }
                }
                for (n nVar5 : arrayList) {
                    String str = nVar5.b;
                    if (!map.containsKey(str) && !map2.containsKey(str)) {
                        map.put(str, nVar5);
                        map3.put(str, 1);
                    }
                }
                for (n nVar6 : arrayList2) {
                    String str2 = nVar6.b;
                    if (!map.containsKey(str2) && !map2.containsKey(str2)) {
                        map2.put(str2, nVar6);
                        map4.put(str2, 1);
                    }
                }
                di.a("JAppMovement", "final merged events - adds:" + map.size() + ", removes:" + map2.size());
                di.a("JAppMovement", "processed app changes:" + map.size() + " adds," + map2.size() + " removes");
                for (n nVar7 : map.values()) {
                    if (nVar7 != null && !hu.a(nVar7.e)) {
                        a("add", nVar7, ((Integer) map3.get(nVar7.b)).intValue());
                    }
                }
                for (n nVar8 : map2.values()) {
                    if (nVar8 != null && !hu.a(nVar8.e)) {
                        a("rmv", nVar8, ((Integer) map4.get(nVar8.b)).intValue());
                    }
                }
                di.a("JAppMovement", "reported all app changes ok");
                he.a(e.e);
                he.a(e.f);
                a.a("JAppMovement");
            } catch (Throwable th) {
                di.d("JAppMovement", "movement err:" + th.getMessage());
            }
        } catch (Throwable th2) {
            di.d("JAppMovement", "doBusiness movement err:" + th2.getMessage());
        }
    }
}
