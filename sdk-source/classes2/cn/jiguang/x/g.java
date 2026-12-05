package cn.jiguang.x;

import android.text.TextUtils;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class g implements Serializable {
    public String a;
    public int b;
    public transient InetAddress c;

    public g(String str, int i2) {
        this.a = str;
        this.b = i2;
    }

    public static g a(String str) {
        int iLastIndexOf;
        String strSubstring;
        if (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf(":")) < 0) {
            return null;
        }
        try {
            int iIntValue = Integer.decode(str.substring(iLastIndexOf + 1)).intValue();
            if (iLastIndexOf == 0) {
                strSubstring = "";
            } else {
                boolean zStartsWith = str.startsWith("[");
                if (str.charAt(iLastIndexOf - 1) == ']') {
                    iLastIndexOf--;
                }
                strSubstring = str.substring(zStartsWith ? 1 : 0, iLastIndexOf);
            }
            return new g(strSubstring, iIntValue);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(String str) {
        try {
            return Math.abs(System.currentTimeMillis() - Long.valueOf(str).longValue()) > 259200000;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static LinkedHashSet<g> c(String str) {
        String str2;
        cn.jiguang.r.f.c("IpPort", " string2Set=" + str);
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("-sis-");
            cn.jiguang.r.f.c("IpPort", " string2Set split=" + Arrays.toString(strArrSplit));
            if (strArrSplit != null) {
                if (strArrSplit.length >= 2) {
                    if (b(strArrSplit[1])) {
                        return linkedHashSet;
                    }
                    str2 = strArrSplit[0];
                } else if (strArrSplit.length >= 1) {
                    str2 = strArrSplit[0];
                }
                a(str2, linkedHashSet);
            }
        }
        cn.jiguang.r.f.c("IpPort", " string2Set list=" + linkedHashSet);
        return linkedHashSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.b == gVar.b) {
            String str = this.a;
            String str2 = gVar.a;
            if (str != null) {
                if (str.equals(str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.b;
    }

    public String toString() {
        StringBuilder sb;
        String str = ":";
        if (TextUtils.isEmpty(this.a) || !this.a.contains(":")) {
            sb = new StringBuilder();
            sb.append(this.a);
        } else {
            sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            str = "]:";
        }
        sb.append(str);
        sb.append(this.b);
        return sb.toString();
    }

    public g(InetAddress inetAddress, int i2) {
        this.a = inetAddress.getHostAddress();
        this.b = i2;
        this.c = inetAddress;
    }

    public static String a(LinkedHashSet<g> linkedHashSet) {
        if (linkedHashSet == null || linkedHashSet.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<g> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            sb.append(",");
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    public static LinkedHashSet<g> a(LinkedHashMap<String, Integer> linkedHashMap) {
        LinkedHashSet<g> linkedHashSet = new LinkedHashSet<>();
        for (Map.Entry<String, Integer> entry : linkedHashMap.entrySet()) {
            g gVar = new g(entry.getKey(), entry.getValue().intValue());
            if (gVar.a()) {
                linkedHashSet.add(gVar);
            }
        }
        return linkedHashSet;
    }

    private static void a(String str, LinkedHashSet<g> linkedHashSet) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split(",")) {
            g gVarA = a(str2);
            if (gVarA != null && gVarA.a()) {
                linkedHashSet.add(gVarA);
            }
        }
    }

    public boolean a() {
        int i2;
        return !TextUtils.isEmpty(this.a) && (i2 = this.b) > 0 && i2 <= 65535;
    }

    public static boolean a(String str, int i2) {
        return !TextUtils.isEmpty(str) && i2 > 0 && i2 <= 65535;
    }
}
