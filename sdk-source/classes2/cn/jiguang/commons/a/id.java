package cn.jiguang.commons.a;

import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class id {
    private static Class<?> a;
    private static Method b;

    public static String a(Object obj) {
        if (obj == null) {
            return "null";
        }
        if ((obj instanceof CharSequence) || (obj instanceof Number) || (obj instanceof Boolean)) {
            return String.valueOf(obj);
        }
        return "obj(" + obj.getClass().getSimpleName() + ")";
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : Pattern.compile("[^\\w#$@\\-一-龥]+").matcher(str).replaceAll("");
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 24538);
        }
        return new String(charArray);
    }

    public static boolean b(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Collection) {
            return !((Collection) obj).isEmpty();
        }
        if (obj instanceof Map) {
            return !((Map) obj).isEmpty();
        }
        if (obj instanceof JSONObject) {
            return ((JSONObject) obj).length() > 0;
        }
        if (obj instanceof JSONArray) {
            return ((JSONArray) obj).length() > 0;
        }
        if (obj instanceof String) {
            return !TextUtils.isEmpty((String) obj);
        }
        if (obj.getClass().isArray()) {
            if (obj instanceof Object[]) {
                return ((Object[]) obj).length > 0;
            }
            if (obj instanceof int[]) {
                return ((int[]) obj).length > 0;
            }
            if (obj instanceof long[]) {
                return ((long[]) obj).length > 0;
            }
            if (obj instanceof double[]) {
                return ((double[]) obj).length > 0;
            }
            if (obj instanceof float[]) {
                return ((float[]) obj).length > 0;
            }
            if (obj instanceof boolean[]) {
                return ((boolean[]) obj).length > 0;
            }
            if (obj instanceof byte[]) {
                return ((byte[]) obj).length > 0;
            }
            if (obj instanceof char[]) {
                return ((char[]) obj).length > 0;
            }
            return !(obj instanceof short[]) || ((short[]) obj).length > 0;
        }
        return true;
    }

    public static String a(String str, String str2) {
        try {
            if (a == null) {
                a = Class.forName("android.os.SystemProperties");
            }
            if (b == null) {
                b = a.getMethod("get", String.class, String.class);
            }
            return (String) b.invoke(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static ArrayList<JSONArray> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i2 = 0;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i2 += length;
                        if (i2 > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i2 = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, (String) jSONObject.get(next));
            }
        } catch (JSONException unused) {
        }
        return map;
    }
}
