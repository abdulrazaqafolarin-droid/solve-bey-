package cn.jiguang.ae;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.ar.j;
import cn.jiguang.ar.u;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.r.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static List<String> a;

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add("358673013795895");
        a.add("004999010640000");
        a.add("00000000000000");
        a.add("000000000000000");
    }

    public static String a(Context context) {
        String str = (String) l.a(context, g.av());
        if (!TextUtils.isEmpty(str)) {
            str = new String(Base64.decode(str, 2));
        }
        if (a(str)) {
            return str;
        }
        String strB = b(context);
        if (!TextUtils.isEmpty(strB)) {
            l.a(context, (g<?>[]) new g[]{g.av().a(Base64.encodeToString(strB.getBytes(), 2))});
        }
        return strB;
    }

    private static String b(Context context) {
        try {
            String str = a.a(context).p;
            if (a(str)) {
                return str;
            }
            String str2 = a.a(context).f25i;
            if (a(str2) && !"9774d56d682e549c".equals(str2.toLowerCase(Locale.getDefault()))) {
                return str2;
            }
            String strC = c(context);
            return a(strC) ? strC : "";
        } catch (Exception e) {
            f.d("UDIDUtils", "", e);
            String strD = d(context);
            return a(strD) ? strD : "";
        }
    }

    private static String c(Context context) {
        String strD = d(context);
        return strD == null ? " " : strD;
    }

    private static String d(Context context) {
        f.c("UDIDUtils", "Action:getSavedUuid");
        String str = (String) l.b(context, g.aL());
        if (!u.a(str)) {
            return str;
        }
        if (!cn.jiguang.ar.a.d()) {
            return g(context);
        }
        String str2 = (String) l.a(context, g.aw());
        return TextUtils.isEmpty(str2) ? g(context) : str2;
    }

    private static String e(Context context) throws Throwable {
        String strF = f(context);
        File file = !u.a(strF) ? new File(strF) : null;
        String strC = j.c(file);
        if (!TextUtils.isEmpty(strC)) {
            l.a(context, (g<?>[]) new g[]{g.aw().a(strC)});
            f.f("UDIDUtils", "Got sdcard file saved udid - " + strC);
            return strC;
        }
        String strK = u.k(UUID.nameUUIDFromBytes((System.currentTimeMillis() + "").getBytes()).toString());
        l.a(context, (g<?>[]) new g[]{g.aw().a(strK)});
        j.b(file, strK);
        return strK;
    }

    private static String f(Context context) {
        String strG = cn.jiguang.ar.a.g(context);
        if (TextUtils.isEmpty(strG)) {
            return null;
        }
        return strG + ".push_udid";
    }

    private static String g(Context context) {
        g<String> gVarAL = g.aL();
        String str = (String) l.b(context, gVarAL);
        if (str != null) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        l.a(context, (g<?>[]) new g[]{gVarAL.a(string)});
        return string;
    }

    private static boolean a(String str) {
        if (!u.i(str) || str.length() < 10) {
            return false;
        }
        Iterator<String> it = a.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return false;
            }
        }
        return true;
    }
}
