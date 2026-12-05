package cn.jpush.android.thirdpush.fcm.a;

import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class d implements Runnable {
    private static final String TAG = "JHWRunnable";
    protected String mBussisType;
    protected String mName;
    private Thread.UncaughtExceptionHandler threadUncaughtExceptionHandler = new a();

    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            JThirdPlatFormInterface.onEvent(thread, th);
            StringBuilder sb = new StringBuilder();
            sb.append("name: ");
            sb.append(d.this.mName);
            sb.append(", thread id:");
            sb.append(thread != null ? thread.getName() : "");
            sb.append("-");
            sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
            sb.append("\n e:");
            sb.append(th);
            Logger.e(d.TAG, sb.toString());
        }
    }

    public abstract void JRun();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.threadUncaughtExceptionHandler);
        JRun();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }
}
