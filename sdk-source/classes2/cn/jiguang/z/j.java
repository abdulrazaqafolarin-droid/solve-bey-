package cn.jiguang.z;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.extractor.AacUtil;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.ar.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class j {
    private static long c = 1;
    private Map<Long, e> a;
    private cn.jiguang.ad.a b;

    public static final class a {
        private static final j a = new j();
    }

    private j() {
        this.b = new cn.jiguang.ad.a() { // from class: cn.jiguang.z.j.1
            @Override // cn.jiguang.ad.a
            public void a(Message message) {
                long j2 = message.what - AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND;
                Bundle bundle = new Bundle();
                bundle.putLong("rid", j2);
                h.b().a(JCoreManager.getAppContext(null), "tcp_a6", bundle);
            }
        };
        this.a = new HashMap();
    }

    public static long b() {
        long j2 = c + 1;
        c = j2;
        if (j2 >= 2147483647L) {
            c = 1L;
        }
        return c;
    }

    public e a(long j2) {
        return this.a.get(Long.valueOf(j2));
    }

    public static j a() {
        return a.a;
    }

    public void b(Context context, long j2) {
        e eVarRemove = this.a.remove(Long.valueOf(j2));
        if (eVarRemove == null) {
            cn.jiguang.r.f.i("TcpRequestManager", "not found requst by rid:" + j2);
            return;
        }
        cn.jiguang.r.f.c("TcpRequestManager", "request time out:" + eVarRemove);
        c.a().a(context, eVarRemove.c, eVarRemove.b, eVarRemove.d);
    }

    public void a(Context context) {
        if (this.a.isEmpty()) {
            cn.jiguang.r.f.c("TcpRequestManager", "no cache request");
            return;
        }
        for (Map.Entry<Long, e> entry : this.a.entrySet()) {
            if (entry.getValue().f308j) {
                long jNanoTime = System.nanoTime() - entry.getValue().f306h;
                if (entry.getValue().f307i - jNanoTime >= 10000) {
                    entry.getValue().a();
                    cn.jiguang.r.f.c("TcpRequestManager", "send again:" + entry.getValue());
                    h.b().d().e().a(a(context, entry.getValue()));
                } else {
                    cn.jiguang.r.f.c("TcpRequestManager", "shoud not send again by 10000ms,hasRequestTime:" + jNanoTime + ",timeout:" + entry.getValue().f307i);
                }
            }
        }
    }

    public void a(Context context, long j2) {
        e eVarRemove = this.a.remove(Long.valueOf(j2));
        if (eVarRemove != null) {
            if (eVarRemove.f308j) {
                cn.jiguang.ad.b.a().b((int) (j2 + SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US));
            }
            cn.jiguang.r.f.c("TcpRequestManager", "handle reponse :" + eVarRemove);
        }
    }

    public void a(Context context, long j2, int i2, int i3, byte[] bArr, String str) {
        long jC = cn.jiguang.x.c.c(context);
        if (this.a.containsKey(Long.valueOf(jC))) {
            cn.jiguang.r.f.j("TcpRequestManager", "Generator same rid,not do this msg sendData:" + jC);
            return;
        }
        e eVar = new e(j2, str, i2, i3, jC, 0L, bArr);
        if (h.b().e()) {
            h.b().d().e().a(a(context, eVar));
        } else {
            cn.jiguang.r.f.k("TcpRequestManager", !n.a() ? "send error -tcp connect was invalid" : "current use not login success,wait a moment");
        }
        this.a.put(Long.valueOf(jC), eVar);
    }

    public void a(Context context, long j2, int i2, int i3, byte[] bArr, String str, long j3) {
        long j4;
        if (i2 == 10) {
            j4 = j2;
        } else {
            long jC = cn.jiguang.x.c.c(context);
            cn.jiguang.r.f.c("TcpRequestManager", "Generator new rid:" + jC);
            if (this.a.containsKey(Long.valueOf(jC))) {
                cn.jiguang.r.f.j("TcpRequestManager", "Generator same rid,not do this msg sendRequest:" + jC);
                return;
            }
            j4 = jC;
        }
        long j5 = j3 <= 0 ? 10000L : j3;
        e eVar = new e(j2, str, i2, i3, j4, j5, bArr);
        if (h.b().e()) {
            h.b().d().e().a(a(context, eVar));
        } else {
            cn.jiguang.r.f.k("TcpRequestManager", !n.a() ? "send error -tcp connect was invalid" : "current use not login success,wait a moment");
        }
        eVar.f306h = System.nanoTime();
        this.a.put(Long.valueOf(j4), eVar);
        cn.jiguang.ad.b.a().b((int) (j4 + SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US), j5, this.b);
    }

    private byte[] a(Context context, e eVar) {
        return cn.jiguang.ab.b.a(context, eVar.d, eVar.e, eVar.f, eVar.f305g, 0L);
    }
}
