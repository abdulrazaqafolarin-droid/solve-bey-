package cn.jpush.android.p;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static List<d> a = new LinkedList();
    private static List<d> b = new LinkedList();
    private static int c = 10;
    private Context d;
    private List<Integer> e;
    private AtomicBoolean f;

    public static final class a {
        private static final b a = new b();
    }

    private b() {
        this.e = new ArrayList();
        this.f = new AtomicBoolean(false);
    }

    private static String c(int i2) {
        return a(i2) ? "notify_inapp_data" : "inapp_data";
    }

    private void d(String str) {
        File fileA = cn.jpush.android.ad.d.a(this.d, str);
        if (fileA == null) {
            Logger.w("InAppCacheMgr", "can't get files dir");
        } else if (fileA.exists()) {
            fileA.delete();
        }
    }

    public d a(String str) {
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        for (d dVar : a) {
            if (dVar.d.equals(str)) {
                return dVar;
            }
        }
        for (d dVar2 : b) {
            if (dVar2.d.equals(str)) {
                return dVar2;
            }
        }
        return null;
    }

    public synchronized int b() {
        return a.size() + b.size();
    }

    public static b a() {
        return a.a;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0114  */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x0114, please report this as an issue */
    public d b(String str) {
        long j2;
        String str2;
        String str3;
        d dVar = null;
        try {
            Iterator<d> it = b.iterator();
            while (true) {
                if (it.hasNext()) {
                    d next = it.next();
                    int i2 = next.bu;
                    if (4 == i2) {
                        if (this.e.contains(Integer.valueOf(i2))) {
                            str2 = "Full message had show, current type message show only once in this activity";
                            Logger.d("InAppCacheMgr", str2);
                        } else {
                            if (TextUtils.isEmpty(next.bS)) {
                                str3 = " full message target is null, so can show any activity";
                            } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                                str3 = "find full match target=" + str;
                            }
                            Logger.d("InAppCacheMgr", str3);
                            dVar = next;
                        }
                    } else if (3 == i2) {
                        if (this.e.contains(Integer.valueOf(i2))) {
                            str2 = "Interstitial message had show, current type message show only once in this activity";
                            Logger.d("InAppCacheMgr", str2);
                        } else {
                            if (TextUtils.isEmpty(next.bS)) {
                                str3 = " interstitial message target is null, so can show any activity";
                            } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                                str3 = "find interstitial match target=" + str;
                            }
                            Logger.d("InAppCacheMgr", str3);
                            dVar = next;
                        }
                    } else if (2 == i2) {
                        if (TextUtils.isEmpty(next.bS)) {
                            str3 = " banner message target is null, so can show any activity";
                        } else if (!TextUtils.isEmpty(str) && str.contains(next.bS)) {
                            str3 = "find banner match target=" + str;
                        }
                        Logger.d("InAppCacheMgr", str3);
                        dVar = next;
                    }
                    if (dVar != null) {
                        j2 = dVar.bP;
                        if (j2 <= System.currentTimeMillis()) {
                            Logger.dd("InAppCacheMgr", "getMessage  out of date, endTime: " + j2);
                            a(dVar, false);
                            c(dVar.d);
                            return b(str);
                        }
                    }
                    return dVar;
                }
                if (dVar == null && a.size() > 0) {
                    Logger.d("InAppCacheMgr", "find notify to inapp message match target=" + str);
                    dVar = a.get(0);
                }
                if (dVar != null) {
                    j2 = dVar.bP;
                    if (j2 <= System.currentTimeMillis()) {
                        Logger.dd("InAppCacheMgr", "getMessage  out of date, endTime: " + j2);
                        a(dVar, false);
                        c(dVar.d);
                        return b(str);
                    }
                }
                return dVar;
            }
        } catch (Throwable th) {
            Logger.d("InAppCacheMgr", "get message throwable=" + th);
        }
    }

    public void c() {
        this.e.clear();
    }

    private static List<d> b(int i2) {
        return a(i2) ? a : b;
    }

    private void c(String str, List<d> list) {
        Logger.v("InAppCacheMgr", "Action - saveObjects");
        if (list == null || list.size() < 0) {
            Logger.w("InAppCacheMgr", "mObjectList is null or size is 0");
            return;
        }
        if (list.size() == 0) {
            d(str);
            return;
        }
        try {
            File fileA = cn.jpush.android.ad.d.a(this.d, str);
            if (fileA == null) {
                Logger.w("InAppCacheMgr", "file is null");
                return;
            }
            new JSONArray();
            ArrayList arrayList = new ArrayList();
            for (int size = list.size() - 1; size >= 0; size--) {
                d dVar = list.get(size);
                if (dVar != null) {
                    if (dVar.bP > System.currentTimeMillis()) {
                        arrayList.add(0, dVar.c());
                        if (arrayList.size() == c) {
                            Logger.d("InAppCacheMgr", "[saveObjects] reach max cache message count: " + c + ", drop message count: " + (list.size() - c));
                            break;
                        }
                    } else {
                        list.remove(dVar);
                        Logger.dd("InAppCacheMgr", "saveObjects message out of date, endTime: " + dVar.d);
                        a(dVar, false);
                    }
                }
            }
            cn.jpush.android.ad.d.a(fileA.getAbsolutePath(), new JSONArray((Collection) arrayList).toString());
        } catch (Throwable th) {
            Logger.ww("InAppCacheMgr", "save Objects  error:" + th.getMessage());
        }
    }

    public void a(Context context) {
        this.d = context;
        a(a, "notify_inapp_data", true);
        a(b, "inapp_data", true);
    }

    private void c(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new Comparator<d>() { // from class: cn.jpush.android.p.b.2
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(d dVar, d dVar2) {
                int i2 = dVar.bu - dVar2.bu;
                if (i2 != 0) {
                    return i2 > 0 ? -1 : 1;
                }
                return dVar.bO - dVar2.bO > 0 ? -1 : 1;
            }
        });
    }

    public void a(d dVar) {
        if (dVar == null) {
            return;
        }
        int i2 = dVar.bt;
        int i3 = dVar.ay;
        if (i3 <= 0) {
            i3 = 10;
        }
        c = i3;
        a(b(i2), dVar, c(i2));
    }

    public void b(d dVar) {
        try {
            if (this.e == null) {
                this.e = new ArrayList();
            }
            this.e.add(Integer.valueOf(dVar.bu));
        } catch (Throwable unused) {
        }
    }

    private void a(d dVar, boolean z) {
        Context context;
        String str;
        long j2;
        if (z) {
            context = this.d;
            str = dVar.d;
            j2 = 2007;
        } else if (40 == dVar.bt) {
            c.a(dVar.d, 1603L, this.d);
            return;
        } else {
            context = this.d;
            str = dVar.d;
            j2 = 2002;
        }
        c.a(context, str, j2, 4);
    }

    private void b(String str, List<d> list) {
        try {
            File fileA = cn.jpush.android.ad.d.a(this.d, str);
            if (fileA != null && fileA.exists()) {
                String strC = cn.jpush.android.ad.d.c(fileA);
                if (!TextUtils.isEmpty(strC)) {
                    JSONArray jSONArray = new JSONArray(strC);
                    this.f.set(false);
                    for (int length = jSONArray.length() - 1; length >= 0; length--) {
                        d dVarB = d.b(jSONArray.get(length).toString());
                        if (dVarB != null) {
                            long j2 = dVarB.bP;
                            if (j2 > System.currentTimeMillis()) {
                                list.add(dVarB);
                                if (list.size() == c) {
                                    Logger.d("InAppCacheMgr", "[loadObjects] reach max cache message count: " + c + ", drop message count: " + (jSONArray.length() - c));
                                    break;
                                }
                            } else {
                                Logger.dd("InAppCacheMgr", "loadObjects message out of date, endTime: " + j2);
                                this.f.set(true);
                                a(dVarB, false);
                            }
                        }
                    }
                }
            }
            if (this.f.get()) {
                a(str, list);
            }
        } catch (Throwable th) {
            try {
                Logger.w("InAppCacheMgr", "load objects error:" + th.getMessage());
                d(str);
                if (this.f.get()) {
                }
            } catch (Throwable th2) {
                if (this.f.get()) {
                    a(str, list);
                }
                n.a((Closeable) null);
                throw th2;
            }
        }
        n.a((Closeable) null);
        Logger.i("InAppCacheMgr", "load object size: " + list.size());
    }

    public boolean c(String str) {
        String str2;
        List<d> list;
        Logger.d("InAppCacheMgr", "deleteMessage msgID=" + str);
        for (d dVar : a) {
            if (dVar.d.equals(str)) {
                a.remove(dVar);
                Logger.d("InAppCacheMgr", "deleteMessage  mNotifyInAppList remove msgID=" + str);
                str2 = "notify_inapp_data";
                list = a;
                a(str2, list);
                return true;
            }
        }
        for (d dVar2 : b) {
            if (dVar2.d.equals(str)) {
                b.remove(dVar2);
                Logger.d("InAppCacheMgr", "deleteMessage  mInAppList remove msgID=" + str);
                str2 = "inapp_data";
                list = b;
                a(str2, list);
                return true;
            }
        }
        return false;
    }

    private void b(List<d> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        Collections.sort(list, new Comparator<d>() { // from class: cn.jpush.android.p.b.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(d dVar, d dVar2) {
                return dVar.bO - dVar2.bO > 0 ? 1 : -1;
            }
        });
    }

    public void a(String str, List<d> list) {
        c(str, list);
    }

    private void a(List<d> list) {
        if (list.size() >= c) {
            b(list);
            while (list.size() >= c) {
                d dVar = list.get(0);
                list.remove(0);
                cn.jpush.android.ad.d.d(this.d, dVar.d);
                a(dVar, true);
            }
            c(list);
        }
    }

    private void a(List<d> list, d dVar, String str) {
        if (a(dVar, list)) {
            Logger.d("InAppCacheMgr", "the notify message cache already, messageId: " + dVar.d);
            return;
        }
        a(list);
        list.add(dVar);
        c(list);
        c(str, list);
    }

    private void a(List<d> list, String str, boolean z) {
        if (z) {
            list.clear();
        }
        b(str, list);
        c(list);
    }

    private static boolean a(int i2) {
        return 40 == i2;
    }

    private boolean a(d dVar, List<d> list) {
        if (list.size() <= 0) {
            return false;
        }
        if (dVar == null) {
            return true;
        }
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().d.equals(dVar.d)) {
                return true;
            }
        }
        return false;
    }
}
