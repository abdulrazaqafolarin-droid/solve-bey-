package cn.jpush.android.v;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import cn.jpush.android.ad.g;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.data.JPushLocalNotification;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static volatile a a;
    private static final Object e = new Object();
    private Handler b;
    private Context c;
    private String d;

    private a(Context context) {
        this.b = null;
        this.c = null;
        this.d = "";
        Logger.d("JPushLocalNotificationCenter", "Constructor : JPushLocalNotificationCenter");
        this.b = new Handler(Looper.getMainLooper());
        this.c = context;
        this.d = context.getPackageName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void e(Context context) {
        Logger.d("JPushLocalNotificationCenter", "triggerLNKillProcess");
        b bVarA = b.a(context);
        if (bVarA.a(false)) {
            Cursor cursor = null;
            try {
                try {
                    Cursor cursorA = bVarA.a(1, System.currentTimeMillis());
                    try {
                        if (cursorA.moveToFirst()) {
                            do {
                                c cVarA = b.a(cursorA);
                                if (cVarA != null) {
                                    a(context, cVarA.d());
                                    bVarA.b(cVarA.a(), 0, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
                                }
                            } while (cursorA.moveToNext());
                        }
                        cursorA.close();
                    } catch (Exception e2) {
                        e = e2;
                        cursor = cursorA;
                        Logger.ww("JPushLocalNotificationCenter", "triggerLNKillProcess: " + e.getMessage());
                        if (cursor != null) {
                            cursor.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorA;
                        if (cursor != null) {
                            cursor.close();
                        }
                        bVarA.b(false);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                bVarA.b(false);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt: db open failed");
        }
    }

    public synchronized void b(Context context) {
        Logger.dd("JPushLocalNotificationCenter", "clear all local notification ");
        int[] iArrA = b.a(context).a();
        if (iArrA != null && iArrA.length > 0) {
            Logger.d("JPushLocalNotificationCenter", " success");
            for (int i2 : iArrA) {
                JPushInterface.clearNotificationById(this.c, i2);
            }
        }
    }

    public synchronized void c(Context context) {
        Logger.d("JPushLocalNotificationCenter", "init LocalNotification");
        b bVarA = b.a(context);
        if (bVarA.a(false)) {
            Cursor cursorA = null;
            try {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    cursorA = bVarA.a(jCurrentTimeMillis, 300000L);
                    if (cursorA.moveToFirst()) {
                        do {
                            c cVarA = b.a(cursorA);
                            if (cVarA != null) {
                                a(cVarA.a(), cVarA.f() - jCurrentTimeMillis, 0);
                            }
                        } while (cursorA.moveToNext());
                    }
                    cursorA.close();
                } catch (Exception e2) {
                    Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt:" + e2);
                    if (cursorA != null) {
                        cursorA.close();
                    }
                }
                bVarA.b(false);
            } catch (Throwable th) {
                if (cursorA != null) {
                    cursorA.close();
                }
                bVarA.b(false);
                throw th;
            }
        } else {
            Logger.e("JPushLocalNotificationCenter", "init LocalNotification cast expt: db open failed");
        }
    }

    public void d(final Context context) {
        Logger.d("JPushLocalNotificationCenter", "LocalNotification onHeartBeat");
        JCoreHelper.futureExecutor(context, "JPushLocalNotificationCenter", new g("JPushLocationNotificationCenter#onHeartBeat") { // from class: cn.jpush.android.v.a.1
            @Override // cn.jpush.android.ad.g
            public void a() {
                a.this.e(context);
                a.this.c(context);
            }
        });
    }

    public static a a(Context context) {
        Logger.v("JPushLocalNotificationCenter", "getInstance");
        if (a == null) {
            synchronized (e) {
                try {
                    if (a == null) {
                        a = new a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private synchronized void a(final long j2, long j3, int i2) {
        try {
            Logger.d("JPushLocalNotificationCenter", "LocalNotification scheduleReadiedLN");
            if (this.b != null) {
                Runnable runnable = new Runnable() { // from class: cn.jpush.android.v.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            b bVarA = b.a(a.this.c);
                            c cVarA = bVarA.a(j2, 0);
                            if (cVarA != null) {
                                if (cVarA.c() == 1) {
                                    Logger.d("JPushLocalNotificationCenter", "remove ");
                                    bVarA.b(cVarA.a(), 0, 1, 0, cVarA.d(), cVarA.f(), cVarA.e());
                                } else if (cVarA.b() > 1) {
                                    Logger.d("JPushLocalNotificationCenter", "repeat add");
                                    bVarA.b(cVarA.a(), cVarA.b() - 1, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
                                } else if (cVarA.b() == 1) {
                                    Logger.d("JPushLocalNotificationCenter", "send broadcast");
                                    if (cVarA.f() > System.currentTimeMillis()) {
                                        Logger.d("JPushLocalNotificationCenter", "repeat add");
                                    } else {
                                        a aVar = a.this;
                                        aVar.a(aVar.c, cVarA.d());
                                        bVarA.b(cVarA.a(), 0, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
                                    }
                                } else {
                                    Logger.d("JPushLocalNotificationCenter", "already triggered");
                                }
                            }
                        } catch (Exception e2) {
                            Logger.e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
                        }
                    }
                };
                if (j3 <= 0) {
                    Logger.d("JPushLocalNotificationCenter", "post right now ");
                    this.b.post(runnable);
                } else {
                    Logger.d("JPushLocalNotificationCenter", "post delayed : " + j3);
                    this.b.postDelayed(runnable, j3);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void a(Context context, JPushLocalNotification jPushLocalNotification) {
        try {
            Logger.dd("JPushLocalNotificationCenter", "add LocalNotification");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long broadcastTime = jPushLocalNotification.getBroadcastTime() - jCurrentTimeMillis;
            if (cn.jpush.android.cache.a.e(context)) {
                Logger.d("JPushLocalNotificationCenter", "push has stopped");
            }
            long notificationId = jPushLocalNotification.getNotificationId();
            try {
                b bVarA = b.a(context);
                if (bVarA.a(notificationId, 0) != null) {
                    bVarA.b(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), jCurrentTimeMillis);
                } else {
                    bVarA.a(notificationId, 1, 0, 0, jPushLocalNotification.toJSON(), jPushLocalNotification.getBroadcastTime(), jCurrentTimeMillis);
                }
            } catch (Exception e2) {
                Logger.e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
            }
            if (broadcastTime < 300000) {
                a(jPushLocalNotification.getNotificationId(), broadcastTime, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(Context context, String str) {
        Logger.d("JPushLocalNotificationCenter", "start LocalNotification broadCastToPushService");
        Bundle bundle = new Bundle();
        bundle.putString("local_notify_msg", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "show_local_notify", bundle);
        Logger.d("JPushLocalNotificationCenter", "end LocalNotification broadCastToPushService");
    }

    public synchronized boolean a(Context context, long j2) {
        Logger.dd("JPushLocalNotificationCenter", "remove LocalNotification ");
        long j3 = (int) j2;
        try {
            b bVarA = b.a(context);
            c cVarA = bVarA.a(j3, 0);
            if (cVarA == null) {
                return false;
            }
            Logger.d("JPushLocalNotificationCenter", "remove local count : " + cVarA.b());
            bVarA.a(j3);
            JPushInterface.clearNotificationById(this.c, (int) j3);
            return true;
        } catch (Exception e2) {
            Logger.e("JPushLocalNotificationCenter", "exception:" + e2.getMessage());
            return false;
        }
        throw th;
    }
}
