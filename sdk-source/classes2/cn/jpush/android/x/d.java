package cn.jpush.android.x;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.Logger;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static final Object a = new Object();
    private static volatile Queue<String> b;

    private static JSONArray a(Context context) {
        JSONArray jSONArray;
        String str = (String) Sp.get(context, Key.NotiCancel());
        if (TextUtils.isEmpty(str)) {
            jSONArray = null;
        } else {
            try {
                Logger.d("NotificationRecords", "read=" + str);
                jSONArray = new JSONArray(str);
            } catch (Throwable th) {
                Logger.w("NotificationRecords", "read NotiCancel e:" + th);
                jSONArray = null;
            }
        }
        return jSONArray != null ? jSONArray : new JSONArray();
    }

    private static void b(Context context) {
        if (b == null) {
            synchronized (d.class) {
                try {
                    if (b == null) {
                        b = new ConcurrentLinkedQueue();
                        String str = (String) Sp.get(context, Key.NotiShow());
                        if (!TextUtils.isEmpty(str)) {
                            for (String str2 : str.split(",")) {
                                if (!TextUtils.isEmpty(str2)) {
                                    b.offer(str2);
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static void a(Context context, List<String> list, int i2) {
        try {
            JSONArray jSONArrayA = a(context);
            JSONArray jSONArray = new JSONArray();
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i3 = 0; i3 < jSONArrayA.length(); i3++) {
                JSONObject jSONObject = jSONArrayA.getJSONObject(i3);
                String string = jSONObject.getString(TtmlNode.ATTR_ID);
                if (list != null && list.remove(string)) {
                    jSONObject.put("time", jCurrentTimeMillis);
                }
                if (jCurrentTimeMillis < jSONObject.getLong("time") + JConstants.DAY) {
                    jSONArray.put(jSONObject);
                }
            }
            if (list != null) {
                for (String str : list) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("time", jCurrentTimeMillis);
                    jSONObject2.put(TtmlNode.ATTR_ID, str);
                    jSONObject2.put("type", i2);
                    jSONArray.put(jSONObject2);
                }
            }
            String string2 = jSONArray.length() > 0 ? jSONArray.toString() : null;
            Logger.d("NotificationRecords", "saveString=" + string2);
            Sp.set(context, Key.NotiCancel().set(string2));
        } catch (Throwable th) {
            Logger.w("NotificationRecords", "save NotiCancel e:" + th);
        }
    }

    public static void b(Context context, String str) {
        try {
            b(context);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            synchronized (a) {
                try {
                    if (b.size() >= 70) {
                        b.poll();
                    }
                    b.offer(str);
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it = b.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next() + ",");
                    }
                    Sp.set(context, Key.NotiShow().set(sb.toString()));
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
            Logger.e("NotificationRecords", "saveNotiHistory failed,messageId = " + str);
        }
    }

    public static boolean a(Context context, String str) {
        b(context);
        return b.contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    public static boolean a(Context context, String str, String str2, int i2) {
        try {
            JSONArray jSONArrayA = a(context);
            if (jSONArrayA != null && jSONArrayA.length() != 0) {
                JSONArray jSONArray = new JSONArray();
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean z = false;
                for (int i3 = 0; i3 < jSONArrayA.length(); i3++) {
                    JSONObject jSONObject = jSONArrayA.getJSONObject(i3);
                    long j2 = jSONObject.getLong("time");
                    int iOptInt = jSONObject.optInt("type", -1);
                    if (jCurrentTimeMillis < j2 + JConstants.DAY) {
                        jSONArray.put(jSONObject);
                        if (!z) {
                            String string = jSONObject.getString(TtmlNode.ATTR_ID);
                            if (!TextUtils.isEmpty(str) && str.equals(string) && (iOptInt == -1 || i2 == iOptInt)) {
                                cn.jpush.android.helper.c.a(str, 1032L, context);
                            } else if (!TextUtils.isEmpty(str2)) {
                                if (str2.equals(string) && (iOptInt == -1 || i2 == iOptInt)) {
                                    cn.jpush.android.helper.c.a(str, 1033L, context);
                                }
                            }
                            z = true;
                        }
                    }
                }
                if (jSONArray.length() != jSONArrayA.length()) {
                    String string2 = jSONArray.length() > 0 ? jSONArray.toString() : null;
                    Logger.d("NotificationRecords", "saveString when check=" + string2);
                    Sp.set(context, Key.NotiCancel().set(string2));
                }
                return z;
            }
            return false;
        } catch (Throwable th) {
            Logger.w("NotificationRecords", "isAlreadyCancel e:" + th);
            return false;
        }
    }
}
