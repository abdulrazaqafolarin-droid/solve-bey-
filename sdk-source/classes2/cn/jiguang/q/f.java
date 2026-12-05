package cn.jiguang.q;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import cn.jiguang.android.IDataShare;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class f {

    public static class a {
        private static volatile a a;
        private final ConcurrentLinkedQueue<String> b = new ConcurrentLinkedQueue<>();

        private a() {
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

        public boolean a(Bundle bundle) {
            if (bundle == null) {
                return false;
            }
            long jA = f.a(bundle);
            long jB = f.b(bundle);
            if (jA == -1 || jB == -1) {
                return false;
            }
            String str = jB + "_" + jA;
            if (!this.b.contains(str)) {
                synchronized (this) {
                    try {
                        if (this.b.size() >= 1000) {
                            this.b.poll();
                        }
                        this.b.offer(str);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return false;
            }
            cn.jiguang.r.f.c("MessageProcessor", "Message " + jA + " from run " + jB + " has been processed before");
            return true;
        }
    }

    public static class b {
        private static volatile b b;
        private final ConcurrentHashMap<String, LinkedBlockingQueue<a>> a = new ConcurrentHashMap<>();

        public static class a {
            private Context a;
            private String b;
            private String c;
            private Bundle d;
            private String e;

            public a(Context context, String str, String str2, Bundle bundle, String str3) {
                this.a = context;
                this.b = str;
                this.c = str2;
                this.d = bundle;
                this.e = str3;
            }

            public String a() {
                return this.b;
            }

            public String b() {
                return this.c;
            }

            public Bundle c() {
                return this.d;
            }
        }

        private b() {
        }

        private a b(String str) {
            try {
                LinkedBlockingQueue<a> linkedBlockingQueue = this.a.get(str);
                if (linkedBlockingQueue == null) {
                    return null;
                }
                return linkedBlockingQueue.poll();
            } catch (Exception e) {
                cn.jiguang.r.f.i("MessageQueueManager", "从队列获取消息失败: " + e.getMessage());
                return null;
            }
        }

        public synchronized Bundle a(Context context, Uri uri, String str) {
            if (context == null || str == null) {
                cn.jiguang.r.f.i("MessageQueueManager", "callMessage: context或toProcess为空");
                return null;
            }
            try {
                a aVarB = b(str);
                Bundle bundleCall = null;
                while (aVarB != null) {
                    try {
                        cn.jiguang.r.f.c("MessageQueueManager", "sendByProvider, uri=" + f.a(aVarB.c()) + "," + uri + ", componentCls=" + aVarB.a() + ", action=" + aVarB.b());
                        bundleCall = context.getContentResolver().call(uri, aVarB.a(), aVarB.b(), aVarB.c());
                        aVarB = b(str);
                    } catch (Exception e) {
                        cn.jiguang.r.f.i("MessageQueueManager", "发送消息失败: " + e.getMessage());
                        a(aVarB, str);
                        throw e;
                    }
                }
                return bundleCall;
            } catch (Exception e2) {
                cn.jiguang.r.f.l("MessageQueueManager", "callMessage发生异常: " + e2.getMessage());
                return null;
            }
        }

        public static b a() {
            if (b == null) {
                synchronized (b.class) {
                    try {
                        if (b == null) {
                            b = new b();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return b;
        }

        private LinkedBlockingQueue<a> a(String str) {
            LinkedBlockingQueue<a> linkedBlockingQueue = this.a.get(str);
            if (linkedBlockingQueue == null) {
                synchronized (this.a) {
                    try {
                        linkedBlockingQueue = this.a.get(str);
                        if (linkedBlockingQueue == null) {
                            linkedBlockingQueue = new LinkedBlockingQueue<>(1000);
                            this.a.put(str, linkedBlockingQueue);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return linkedBlockingQueue;
        }

        public synchronized void a(IDataShare iDataShare, String str) {
            if (iDataShare == null || str == null) {
                cn.jiguang.r.f.i("MessageQueueManager", "sendMessage: aidl或toProcess为空");
                return;
            }
            a aVarB = b(str);
            while (aVarB != null) {
                try {
                    cn.jiguang.r.f.c("MessageQueueManager", "sendByAidl queue, " + f.a(aVarB.c()) + "," + aVarB.a() + "," + aVarB.b());
                    iDataShare.onAction(aVarB.a(), aVarB.b(), aVarB.c());
                    aVarB = b(str);
                } catch (RemoteException e) {
                    cn.jiguang.r.f.i("MessageQueueManager", "sendMessage RemoteException: " + e.getMessage());
                    a(aVarB, str);
                    throw e;
                }
            }
        }

        private void a(a aVar, String str) {
            try {
                LinkedBlockingQueue<a> linkedBlockingQueueA = a(str);
                if (linkedBlockingQueueA != null) {
                    LinkedBlockingQueue<a> linkedBlockingQueue = new LinkedBlockingQueue<>(1000);
                    do {
                        linkedBlockingQueue.offer(aVar);
                        aVar = linkedBlockingQueueA.poll();
                    } while (aVar != null);
                    this.a.put(str, linkedBlockingQueue);
                }
            } catch (Exception e) {
                cn.jiguang.r.f.l("MessageQueueManager", "重新入队失败: " + e.getMessage());
            }
        }

        public synchronized boolean a(Context context, String str, String str2, Bundle bundle, String str3) {
            try {
                cn.jiguang.r.f.c("MessageQueueManager", "开始添加消息到队列 - componentCls: " + str + ", action: " + str2 + ", toProcess: " + str3);
                if (!a(bundle, str3)) {
                    return false;
                }
                a aVar = new a(context, str, str2, cn.jiguang.ar.c.a(bundle), str3);
                LinkedBlockingQueue<a> linkedBlockingQueueA = a(str3);
                boolean zOffer = linkedBlockingQueueA.offer(aVar);
                if (!zOffer) {
                    cn.jiguang.r.f.i("MessageQueueManager", "消息添加到队列失败 - 队列可能已满:" + linkedBlockingQueueA.size());
                }
                return zOffer;
            } catch (Exception e) {
                cn.jiguang.r.f.i("MessageQueueManager", "添加消息到队列失败: " + e.getMessage());
                return false;
            }
        }

        public boolean a(Bundle bundle, String str) {
            if (bundle == null || str == null) {
                return false;
            }
            if (bundle.containsKey("jpush_JMessenger_message_id")) {
                return true;
            }
            cn.jiguang.r.f.i("MessageQueueManager", "消息缺少ID，不是要处理的信息，不添加到队列");
            return false;
        }
    }

    public static class c {
        private static volatile c a;
        private final AtomicLong b = new AtomicLong(0);
        private long c;

        private c(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("context cannot be null");
            }
            this.c = b(context);
        }

        private long b(Context context) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jiguang.helper.jpush_messenger", 0);
            long j2 = sharedPreferences.getLong("run_id", 0L) + 1;
            long j3 = j2 <= 2147483647L ? j2 : 0L;
            sharedPreferences.edit().putLong("run_id", j3).commit();
            return j3;
        }

        public synchronized long a() {
            long jIncrementAndGet;
            jIncrementAndGet = this.b.incrementAndGet();
            if (jIncrementAndGet >= 9223372036854774807L) {
                this.b.set(100L);
                jIncrementAndGet = this.b.incrementAndGet();
            }
            return jIncrementAndGet;
        }

        public Bundle a(Bundle bundle) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putLong("jpush_JMessenger_message_id", a());
            bundle.putLong("jpush_JMessenger_run_id", this.c);
            return bundle;
        }

        public static c a(Context context) {
            if (a == null) {
                synchronized (c.class) {
                    try {
                        if (a == null) {
                            a = new c(context);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return a;
        }
    }

    public static long a(Bundle bundle) {
        if (bundle == null) {
            return -1L;
        }
        return bundle.getLong("jpush_JMessenger_message_id", -1L);
    }

    public static long b(Bundle bundle) {
        if (bundle == null) {
            return -1L;
        }
        return bundle.getLong("jpush_JMessenger_run_id", -1L);
    }
}
