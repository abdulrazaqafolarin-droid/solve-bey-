package cn.jpush.android.d;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.ad.n;
import cn.jpush.android.helper.Logger;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static Queue<a> a;

    public static synchronized void a(Context context, String str) {
        try {
            if (context == null) {
                Logger.w("MsgQueueUtils", "unexcepted , context is null");
                return;
            }
            File filesDir = context.getFilesDir();
            if (filesDir == null) {
                Logger.w("MsgQueueUtils", "can't get files dir");
                return;
            }
            File file = new File(filesDir, str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static synchronized ArrayList<a> b(Context context, String str) {
        if (context == null) {
            Logger.w("MsgQueueUtils", "unexcepted , context is null");
            return null;
        }
        ArrayList<a> arrayList = new ArrayList<>();
        try {
            File file = new File(context.getFilesDir(), str);
            if (file.exists()) {
                String strC = cn.jpush.android.ad.d.c(file);
                if (!TextUtils.isEmpty(strC)) {
                    JSONArray jSONArray = new JSONArray(strC);
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        arrayList.add(a.a(jSONArray.getJSONObject(i2)));
                    }
                }
            }
        } catch (Throwable th) {
            try {
                Logger.w("MsgQueueUtils", "load objects error:" + th.getMessage());
                a(context, str);
            } catch (Throwable th2) {
                n.a((Closeable) null);
                throw th2;
            }
        }
        n.a((Closeable) null);
        return arrayList;
    }

    private static synchronized void a(Context context, String str, ArrayList<a> arrayList) {
        try {
            Logger.v("MsgQueueUtils", "Action - saveObjects");
            if (context == null) {
                Logger.w("MsgQueueUtils", "unexcepted , context is null");
                return;
            }
            if (arrayList == null) {
                Logger.w("MsgQueueUtils", "mObjectList is null");
                return;
            }
            try {
                File file = new File(context.getFilesDir(), str);
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    jSONArray.put(arrayList.get(i2).a());
                }
                cn.jpush.android.ad.d.a(file.getAbsolutePath(), jSONArray.toString());
            } catch (Throwable th) {
                Logger.ww("MsgQueueUtils", "save Objects  error:" + th.getMessage());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean a(Context context, a aVar) {
        if (a == null) {
            a = new ConcurrentLinkedQueue();
            try {
                ArrayList<a> arrayListB = b(context, "msg_queue_v350");
                if (arrayListB != null && !arrayListB.isEmpty()) {
                    Iterator<a> it = arrayListB.iterator();
                    while (it.hasNext()) {
                        a.offer(it.next());
                    }
                }
            } catch (Exception e) {
                Logger.ww("MsgQueueUtils", "init lastMsgQueue failed:" + e.getMessage());
            }
        }
        if (context == null) {
            Logger.ww("MsgQueueUtils", "#unexcepted - context was null");
            return false;
        }
        if (aVar == null) {
            Logger.ww("MsgQueueUtils", "#unexcepted - entityKey was null");
        }
        if (a.contains(aVar)) {
            Logger.e("MsgQueueUtils", "Duplicated msg. Give up processing - " + aVar);
            return true;
        }
        if (a.size() >= 200) {
            a.poll();
        }
        a.offer(aVar);
        try {
            ArrayList<a> arrayListB2 = b(context, "msg_queue_v350");
            if (arrayListB2 == null) {
                arrayListB2 = new ArrayList<>();
            }
            if (arrayListB2.size() >= 50) {
                arrayListB2.remove(0);
            }
            arrayListB2.add(aVar);
            a(context, "msg_queue_v350", arrayListB2);
        } catch (Exception e2) {
            Logger.ww("MsgQueueUtils", "msg save in sp failed:" + e2.getMessage());
        }
        return false;
    }
}
