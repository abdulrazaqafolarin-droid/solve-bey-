package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.ar.s;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jiguang.z.h;
import cn.jiguang.z.k;
import com.applovin.sdk.AppLovinEventTypes;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends JDispatchAction {
    private static JSONObject a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteBuffer.array());
            byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            f.c("JCoreDispatchAction", "parseBundle2Json content: " + str);
            return new JSONObject(str);
        } catch (Exception e) {
            f.i("JCoreDispatchAction", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }

    private void b(Context context, ByteBuffer byteBuffer) {
        try {
            if (byteBuffer != null) {
                short s = byteBuffer.getShort();
                f.d("JCoreDispatchAction", "setCountry code:" + ((int) s));
                if (s == 0) {
                    return;
                }
            } else {
                f.d("JCoreDispatchAction", "setCountry body null");
            }
        } catch (Throwable th) {
            f.d("JCoreDispatchAction", "setCountry fail:", th);
        }
        h.b().a(context, "tcp_a25", new Bundle());
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void dispatchMessage(Context context, String str, int i2, int i3, long j2, long j3, ByteBuffer byteBuffer) {
        try {
            a(context, j3, i2, byteBuffer);
        } catch (Throwable th) {
            f.i("JCoreDispatchAction", "dispatchMessage failed:" + th.getMessage());
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLogPriority(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLoginFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegPriority(String str) {
        return (short) 3;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getReportVersionKey(String str) {
        return "core_sdk_ver";
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getSdkVersion(String str) {
        return cn.jiguang.a.a.c;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getUserCtrlProperty(String str) {
        return (short) 6;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public boolean isSupportedCMD(String str, int i2) {
        return i2 == 0 || i2 == 1 || i2 == 19 || i2 == 25 || i2 == 26 || i2 == 30 || i2 == 32;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void onActionRun(Context context, String str, String str2, Bundle bundle) {
        if (bundle != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                cn.jiguang.f.b.a(str2, bundle);
                if (str2.equals("lbsenable")) {
                    l.a(context, (g<?>[]) new g[]{g.aq().a(Boolean.valueOf(bundle.getBoolean("enable")))});
                    return;
                }
                if (str2.equals("lbsforenry")) {
                    try {
                        long j2 = bundle.getLong("forenry");
                        f.c("JCoreDispatchAction", "setLbsPermissionDialogShieldDelay=" + j2);
                        if (((Long) l.a(context, g.an())).longValue() <= 0) {
                            l.a(context, (g<?>[]) new g[]{g.an().a(Long.valueOf(System.currentTimeMillis()))});
                        }
                        l.a(context, (g<?>[]) new g[]{g.ap().a(j2 > 0 ? Long.valueOf(j2) : null)});
                        return;
                    } catch (Throwable th) {
                        f.l("JCoreDispatchAction", "onActionRun failed:" + th);
                        return;
                    }
                }
                if (!str2.equals("notification_state") && !str2.equals("old_cmd")) {
                    if (str2.equals("user_present")) {
                        return;
                    }
                    if (!str2.equals("set_wake_enable")) {
                        if (str2.equals("open_log")) {
                            a(context, bundle);
                            return;
                        } else if ("country".equals(str2)) {
                            JConstants.testCountry = bundle.getString("country");
                            return;
                        } else {
                            if ("save_exception_data".equals(str2)) {
                                cn.jiguang.ao.a.a().a(bundle);
                                return;
                            }
                            return;
                        }
                    }
                }
                cn.jiguang.i.a.a(context, str2, bundle);
            } catch (Throwable th2) {
                f.i("JCoreDispatchAction", "onActionRun failed:" + th2.getMessage());
            }
        }
    }

    private void a(Context context, long j2, int i2, ByteBuffer byteBuffer) {
        if (i2 == 19) {
            h.b().a(context, "tcp_a18", (Bundle) null);
            return;
        }
        if (i2 == 41) {
            b(context, byteBuffer);
            return;
        }
        if (i2 == 25) {
            a(context, byteBuffer);
            return;
        }
        if (i2 == 26 && byteBuffer != null) {
            short s = byteBuffer.getShort();
            if (s == 0) {
                k.a().a(context, j2);
            } else {
                k.a().a(context, j2, s);
            }
        }
    }

    private void a(Context context, Bundle bundle) {
        if (bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(s.b(bundle.getString("aes"), cn.jiguang.a.a.f4j));
                f.c("JCoreDispatchAction", "jsonObject=" + jSONObject);
                cn.jiguang.d.a.a(context, jSONObject);
                if (jSONObject.has("u_l")) {
                    f.c("JCoreDispatchAction", "startUpload");
                    cn.jiguang.r.b.b(context);
                }
                if (jSONObject.has("e_l")) {
                    f.c("JCoreDispatchAction", "set e_l");
                    l.a(context, (g<?>[]) new g[]{g.az().a(Boolean.valueOf(jSONObject.optBoolean("e_l")))});
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void a(Context context, ByteBuffer byteBuffer) {
        JSONObject jSONObjectA = a(byteBuffer);
        if (jSONObjectA == null) {
            return;
        }
        try {
            int iOptInt = jSONObjectA.optInt("cmd");
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            f.c("JCoreDispatchAction", "deal command, cmd: " + iOptInt + ", content: " + (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : ""));
            if (iOptInt == 75) {
                h.b().a(jSONObjectOptJSONObject);
            } else if (iOptInt == 84) {
                cn.jiguang.q.l.a(context, jSONObjectOptJSONObject);
            }
            Bundle bundle = new Bundle();
            bundle.putByteArray("RESPONSE_BODY", byteBuffer.array());
            cn.jiguang.i.a.a(context, "cmd", bundle);
        } catch (Throwable th) {
            f.i("JCoreDispatchAction", "deal command failed, " + th.getMessage());
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void handleMessage(Context context, String str, Object obj) {
    }
}
