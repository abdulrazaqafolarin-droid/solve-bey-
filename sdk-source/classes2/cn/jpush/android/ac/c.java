package cn.jpush.android.ac;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.cache.Key;
import cn.jpush.android.cache.Sp;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.f;
import cn.jpush.android.local.JPushConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static volatile c d;
    private Map<Byte, a> a = new HashMap();
    private Map<Byte, HashMap<String, Boolean>> b = new HashMap();
    private Map<Byte, String> c = new HashMap();

    public class a {
        public byte a;
        public String b;
        public long c;
        public byte[] d;
        public int e = 0;

        public a(byte b, String str, long j2, byte[] bArr) {
            this.a = b;
            this.b = str;
            this.c = j2;
            this.d = bArr;
        }

        public String toString() {
            return "PluginPlatformRegIDBean{pluginPlatformType=" + ((int) this.a) + ", regid='" + this.b + "', rid=" + this.c + ", retryCount=" + this.e + '}';
        }
    }

    private c() {
    }

    private a a(long j2) {
        for (Map.Entry<Byte, a> entry : this.a.entrySet()) {
            if (entry.getValue().c == j2) {
                return entry.getValue();
            }
        }
        Logger.d("PluginPlatformRidUpdate", "can not find uploadBean by rid");
        return null;
    }

    private void b(Context context, byte b, String str, boolean z) {
        long jA = f.a();
        Logger.v("PluginPlatformRidUpdate", "sendRidRequst regid:" + str + ",rid:" + jA + ",whichPlatform:" + ((int) b) + " unBindToken:" + z);
        a aVar = new a(b, str, jA, cn.jpush.android.z.b.a(str, b, z));
        this.a.put(Byte.valueOf(b), aVar);
        a(context, aVar);
    }

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                try {
                    if (d == null) {
                        d = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public void b(Context context, long j2) {
        a aVarA = a(j2);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidTimeout rid:" + j2 + " ,pluginPlatformRegIDBean:" + aVarA);
        if (aVarA != null) {
            int i2 = aVarA.e;
            if (i2 < 3) {
                aVarA.e = i2 + 1;
                a(context, aVarA);
            } else {
                Logger.d("PluginPlatformRidUpdate", "updateRegId failed by timeout");
                this.a.remove(Byte.valueOf(aVarA.a));
            }
        }
    }

    public void a(Context context) {
        try {
            Logger.d("PluginPlatformRidUpdate", "reUploadToken cache size=" + this.b.size() + " map=" + this.b);
            if (this.b.isEmpty()) {
                return;
            }
            for (Map.Entry<Byte, HashMap<String, Boolean>> entry : this.b.entrySet()) {
                Byte key = entry.getKey();
                for (Map.Entry<String, Boolean> entry2 : entry.getValue().entrySet()) {
                    String key2 = entry2.getKey();
                    Boolean value = entry2.getValue();
                    Logger.d("PluginPlatformRidUpdate", "reUploadToken platform=" + key + " regID=" + key2 + " unBindToken=" + value);
                    a(context, key.byteValue(), key2, value.booleanValue());
                }
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized void a(Context context, byte b, String str, boolean z) {
        try {
            if (b == 0) {
                Logger.w("PluginPlatformRidUpdate", "unknown plugin platform type");
            } else {
                if (!JPushConstants.isTcpConnected()) {
                    HashMap<String, Boolean> map = new HashMap<>();
                    map.put(str, Boolean.valueOf(z));
                    this.b.put(Byte.valueOf(b), map);
                    cn.jpush.android.helper.c.a("99999363732041973", 1109L, context);
                    Logger.d("PluginPlatformRidUpdate", "tcp disconnected,cache data=" + this.b);
                    Logger.d("PluginPlatformRidUpdate", "tcp disconnected,cache size=" + this.b.size());
                    return;
                }
                if (this.a.containsKey(Byte.valueOf(b)) && TextUtils.equals(this.a.get(Byte.valueOf(b)).b, str)) {
                    Logger.d("PluginPlatformRidUpdate", "same regid request, drop it");
                    return;
                }
                if (this.c.containsKey(Byte.valueOf(b)) && TextUtils.equals(this.c.get(Byte.valueOf(b)), str)) {
                    Logger.ke("PluginPlatformRidUpdate", "rom is " + ((int) b) + " regId had report success,not need report again");
                    return;
                }
                b(context, b, str, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(Context context, long j2) {
        a aVarA = a(j2);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidSuccess rid:" + j2 + " ,pluginPlatformRegIDBean:" + aVarA);
        if (aVarA != null) {
            Sp.set(context, Key.ThirdPush_RegID(aVarA.a).set(aVarA.b));
            Sp.set(context, Key.ThirdPush_RegUpload(aVarA.a).set(Boolean.TRUE));
            e.a().a(context, aVarA.a);
            this.a.remove(Byte.valueOf(aVarA.a));
            this.b.remove(Byte.valueOf(aVarA.a));
            this.c.put(Byte.valueOf(aVarA.a), aVarA.b);
            e.a().b(context, aVarA.a, aVarA.b);
        }
    }

    public void a(Context context, long j2, int i2) {
        a aVarA = a(j2);
        Logger.ki("PluginPlatformRidUpdate", "onUpdateRidFailed rid:" + j2 + ",errorCode:" + i2 + " ,pluginPlatformRegIDBean:" + aVarA);
        if (aVarA != null) {
            int i3 = aVarA.e;
            if (i3 < 3) {
                aVarA.e = i3 + 1;
                a(context, aVarA);
            } else {
                Logger.d("PluginPlatformRidUpdate", "updateRegId failed");
                this.a.remove(Byte.valueOf(aVarA.a));
            }
        }
    }

    private synchronized void a(Context context, a aVar) {
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 27, 2, aVar.c, 10000L, aVar.d);
    }
}
