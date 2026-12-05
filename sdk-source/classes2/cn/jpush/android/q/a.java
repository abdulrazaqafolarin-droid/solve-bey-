package cn.jpush.android.q;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import cn.jpush.android.ad.b;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.c;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a {
    private static volatile a a;
    private HandlerC0033a b;
    private String c;
    private d d;

    /* JADX INFO: renamed from: cn.jpush.android.q.a$a, reason: collision with other inner class name */
    public static class HandlerC0033a extends Handler {
        public HandlerC0033a(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0036  */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            d dVarB;
            String str;
            super.handleMessage(message);
            try {
                Logger.d("InAppConnect", "send message to handle, what: " + message.what);
                Bundle data = message.getData();
                if (data != null) {
                    String string = data.getString("n_content");
                    if (TextUtils.isEmpty(string)) {
                        dVarB = null;
                    } else {
                        dVarB = d.b(string);
                    }
                } else {
                    dVarB = null;
                }
                Context context = JPushConstants.mApplicationContext;
                switch (message.what) {
                    case 1001:
                        cn.jpush.android.o.a.a().a(context, dVarB);
                        break;
                    case AnalyticsListener.EVENT_LOAD_CANCELED /* 1002 */:
                        cn.jpush.android.o.a.a().b(context, dVarB);
                        break;
                    case AnalyticsListener.EVENT_LOAD_ERROR /* 1003 */:
                        cn.jpush.android.o.a.a().a(context);
                        break;
                    case AnalyticsListener.EVENT_DOWNSTREAM_FORMAT_CHANGED /* 1004 */:
                        cn.jpush.android.o.a.a().c(context, dVarB);
                        break;
                    case 1005:
                        cn.jpush.android.o.a.a().g(context, dVarB);
                        break;
                    case AnalyticsListener.EVENT_BANDWIDTH_ESTIMATE /* 1006 */:
                        if (!b.j(context)) {
                            str = " inapp message do not show in background,do nothing";
                        } else if (!cn.jpush.android.o.a.a().c()) {
                            Logger.d("InAppConnect", "no message is showing,start to handle cache message");
                            a.a().a(context, (Bundle) null, "handle_cache_message");
                        } else {
                            str = "inapp message is showing,do nothing ";
                        }
                        Logger.d("InAppConnect", str);
                        break;
                    case AnalyticsListener.EVENT_AUDIO_ENABLED /* 1007 */:
                        cn.jpush.android.o.a.a().e(context, dVarB);
                        break;
                    default:
                        break;
                }
            } catch (Throwable th) {
                Logger.w("InAppConnect", "handleMessage failed, " + th.getMessage());
            }
        }
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private synchronized Handler b() {
        if (this.b == null) {
            try {
                this.b = new HandlerC0033a(Looper.getMainLooper());
            } catch (Throwable th) {
                Logger.w("InAppConnect", "build handle failed, " + th.getMessage());
                try {
                    this.b = new HandlerC0033a(Looper.getMainLooper());
                } catch (Throwable unused) {
                }
            }
        }
        return this.b;
    }

    public void a(int i2) {
        if (b().hasMessages(i2)) {
            Logger.d("InAppConnect", "removeHandler remove waht=" + i2);
            b().removeMessages(i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[Catch: all -> 0x001f, PHI: r3 r6
  0x001a: PHI (r3v2 boolean) = (r3v1 boolean), (r3v1 boolean), (r3v0 boolean) binds: [B:26:0x004e, B:20:0x0038, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]
  0x001a: PHI (r6v9 long) = (r6v2 long), (r6v6 long), (r6v10 long) binds: [B:26:0x004e, B:20:0x0038, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x001f, blocks: (B:6:0x000d, B:8:0x0014, B:30:0x0056, B:11:0x001a, B:16:0x0026, B:18:0x0030, B:22:0x003b, B:24:0x0045, B:25:0x004c, B:5:0x000a), top: B:34:0x000a }] */
    public void b(Context context, d dVar, int i2) {
        long jB;
        if (i2 == 1003 || i2 == 1002) {
            try {
                a(AnalyticsListener.EVENT_LOAD_CANCELED);
            } catch (Throwable th) {
                Logger.w("InAppConnect", "sendToMainHandler failed, " + th.getMessage());
                return;
            }
        }
        int i3 = dVar.bu;
        boolean z = true;
        long jA = 0;
        if (1 == i3) {
            jB = dVar.aR;
            if (i2 == 1002) {
                jA = cn.jpush.android.r.b.a(context, jB, z);
            }
        } else {
            z = false;
            if (4 == i3) {
                jB = cn.jpush.android.o.a.a().b() ? cn.jpush.android.r.b.b(context, dVar.bR) : 0L;
                if (i2 == 1002) {
                    jA = cn.jpush.android.r.b.a(context, jB, z);
                }
            } else {
                jB = cn.jpush.android.o.a.a().b() ? cn.jpush.android.r.b.b(context, dVar.bR) : dVar.bQ;
                if (i2 == 1002) {
                    jA = cn.jpush.android.r.b.a(context, jB, z);
                }
            }
        }
        if (i2 == 1005) {
            jA = 1000;
        }
        Bundle bundle = new Bundle();
        bundle.putString("n_content", dVar.c());
        Message message = new Message();
        message.what = i2;
        message.arg1 = (int) jA;
        message.setData(bundle);
        b().sendMessageDelayed(message, jA);
        Logger.dd("InAppConnect", "notify inapp send to handler succeed, delayTime: " + jA + ", what: " + i2);
    }

    public void a(Context context) {
        if (cn.jpush.android.p.b.a().b() <= 0) {
            Logger.d("InAppConnect", "no notify inapp cache to deal");
            return;
        }
        Logger.d("InAppConnect", "checkCacheOnRemoteProcess target=" + this.c);
        d dVarB = cn.jpush.android.p.b.a().b(this.c);
        this.d = dVarB;
        if (dVarB == null) {
            Logger.d("InAppConnect", "no find  message match target");
        } else {
            Logger.d("InAppConnect", "start to deal cache notify inapp message");
            JCoreHelper.majorExecutor(context, "InAppConnect", new cn.jpush.android.o.a.C0032a(context, this.d));
        }
    }

    public void b(Context context, d dVar, String str) {
        cn.jpush.android.x.b.a(context, str, dVar, (Intent) null);
    }

    public void a(Context context, Bundle bundle, String str) {
        if (context != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, str, bundle);
        }
    }

    public void b(Context context, String str) {
        Logger.d("InAppConnect", "onTargetChange localTarget=" + this.c + " newTarget=" + str);
        this.c = str;
        cn.jpush.android.p.b.a().c();
    }

    public void a(Context context, d dVar) {
        if (context == null || dVar == null) {
            return;
        }
        Logger.d("InAppConnect", "start to process notify message");
        cn.jpush.android.d.b.a(context, dVar);
    }

    public void a(Context context, d dVar, int i2) {
        b(context, dVar, i2);
    }

    public void a(Context context, d dVar, String str) {
        Logger.d("InAppConnect", "processOnRemoteProcess mCurrentTarget=" + this.c);
        if (dVar == null) {
            Logger.d("InAppConnect", "parsing json failed");
            c.a(context, str, 2004L, 4);
        } else {
            if (40 != dVar.bt) {
                c.a(context, dVar.d, 2005L, 4);
            }
            cn.jpush.android.p.b.a().a(dVar);
            a().b(context, dVar, "check_can_show_message");
        }
    }

    public void a(Context context, String str) {
        cn.jpush.android.o.a.a().b(context, str);
    }

    public void a(Context context, boolean z) {
        if (z) {
            cn.jpush.android.ad.d.d(context, this.d.d);
            cn.jpush.android.p.b.a().b(this.d);
        }
        cn.jpush.android.p.b.a().c(this.d.d);
    }
}
