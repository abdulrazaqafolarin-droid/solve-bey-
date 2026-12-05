package cn.jpush.android.x;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.SchedulerReceiver;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class e {
    private static volatile e a;
    private LinkedList<a> b;
    private LinkedList<a> c;
    private final Comparator<a> d = new Comparator<a>() { // from class: cn.jpush.android.x.e.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(a aVar, a aVar2) {
            if (aVar.a < aVar2.a) {
                return -1;
            }
            return aVar.a == aVar2.a ? 0 : 1;
        }
    };

    public static class a {
        private long a;
        private boolean b;
        private cn.jpush.android.d.d c;
        private int d;
        private boolean e;

        public a(long j2, int i2) {
            this.a = j2;
            this.b = false;
            this.d = i2;
        }

        public String toString() {
            return "Item{operationTime=" + this.a + ", showOrDismiss=" + this.b + ", pushEntity=" + this.c + ", notifyId=" + this.d + ", isDelayByInapp=" + this.e + '}';
        }

        public a(long j2, cn.jpush.android.d.d dVar, boolean z) {
            this.a = j2;
            this.b = true;
            this.c = dVar;
            this.e = z;
        }

        public JSONObject a() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("operationTime", this.a);
                jSONObject.put("showOrDismiss", this.b);
                if (this.b) {
                    cn.jpush.android.d.d dVar = this.c;
                    jSONObject.put("pushEntity", dVar != null ? dVar.c() : null);
                } else {
                    jSONObject.put("notifyId", this.d);
                }
                return jSONObject;
            } catch (Throwable unused) {
                return null;
            }
        }

        public a(JSONObject jSONObject) {
            try {
                this.a = jSONObject.getLong("operationTime");
                this.b = jSONObject.optBoolean("showOrDismiss");
                String strOptString = jSONObject.optString("pushEntity");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.c = cn.jpush.android.d.d.b(strOptString);
                }
                this.d = jSONObject.optInt("notifyId");
            } catch (Throwable unused) {
            }
        }
    }

    private e() {
    }

    public static e a() {
        if (a == null) {
            synchronized (e.class) {
                try {
                    if (a == null) {
                        a = new e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void b(Context context) {
        if (this.b != null) {
            JSONArray jSONArray = new JSONArray();
            for (a aVar : this.b) {
                if (aVar.e) {
                    this.c.add(aVar);
                } else {
                    jSONArray.put(aVar.a());
                }
            }
            String string = jSONArray.toString();
            Collections.sort(this.b, this.d);
            Sp.set(context, Key.NotiSchedule().set(string));
        }
    }

    private void b(Context context, a aVar) {
        try {
            Logger.d("NotificationScheduler", "schedule item=" + aVar);
            Intent intent = new Intent(context, (Class<?>) SchedulerReceiver.class);
            intent.setAction(SchedulerReceiver.DELAY_NOTIFY);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 1000, intent, 67108864);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            if (alarmManager != null) {
                alarmManager.setWindow(0, aVar.a, 300L, broadcast);
                Logger.d("NotificationScheduler", "setAlarm at=" + cn.jpush.android.ad.c.a("yyyy-MM-dd HH:mm:ss").format(new Date(aVar.a)));
            }
        } catch (Throwable th) {
            Logger.ww("NotificationScheduler", "can't trigger alarm cause by exception:" + th);
        }
    }

    public void a(Context context) {
        this.b = new LinkedList<>();
        if (this.c == null) {
            this.c = new LinkedList<>();
        }
        String str = (String) Sp.get(context, Key.NotiSchedule());
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    this.b.add(new a(jSONArray.getJSONObject(i2)));
                }
            } catch (Throwable unused) {
            }
        }
        if (this.c.size() > 0) {
            this.b.addAll(this.c);
            this.c.clear();
            Collections.sort(this.b, this.d);
        }
    }

    public synchronized void a(Context context, a aVar) {
        try {
            a(context);
            LinkedList<a> linkedList = new LinkedList<>();
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = aVar != null;
            for (a aVar2 : this.b) {
                if (z && aVar2.a > aVar.a) {
                    a(context, linkedList, jCurrentTimeMillis, aVar);
                    z = false;
                }
                a(context, linkedList, jCurrentTimeMillis, aVar2);
            }
            if (z) {
                a(context, linkedList, jCurrentTimeMillis, aVar);
            }
            this.b = linkedList;
            b(context);
            if (!linkedList.isEmpty()) {
                b(context, linkedList.getFirst());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private static void a(Context context, LinkedList<a> linkedList, long j2, a aVar) {
        String str;
        if (aVar == null) {
            return;
        }
        if (aVar.c != null && TextUtils.equals(aVar.c.K, "ssp")) {
            str = "ssp notification message";
        } else {
            if (aVar.a > j2) {
                linkedList.add(aVar);
                return;
            }
            if (aVar.b) {
                if (aVar.c == null || !d.a(context, aVar.c.d, aVar.c.f355h, aVar.c.a)) {
                    long jB = cn.jpush.android.ad.c.b(aVar.c.aw);
                    int iA = b.a(aVar.c);
                    if (jB <= 0) {
                        Logger.d("NotificationScheduler", "handleNotification:" + aVar);
                        b.a.a(context, aVar.c);
                        return;
                    }
                    if (jB <= j2) {
                        Logger.d("NotificationScheduler", "cancelNotification:" + aVar);
                        b.d(context, iA);
                        return;
                    }
                    Logger.d("NotificationScheduler", "handleNotification:" + aVar);
                    b.a.a(context, aVar.c);
                    linkedList.add(new a(jB, iA));
                    return;
                }
                str = "item: " + aVar + " already cancel";
            } else {
                Logger.d("NotificationScheduler", "cancelNotification:" + aVar);
                b.d(context, aVar.d);
                return;
            }
        }
        Logger.d("NotificationScheduler", str);
    }
}
