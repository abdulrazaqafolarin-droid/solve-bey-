package cn.jiguang.commons.a;

import android.os.Build;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class fm extends a {
    private final AtomicReference<String> a;
    private final AtomicBoolean b;

    private fm() {
        this.a = new AtomicReference<>();
        this.b = new AtomicBoolean(false);
    }

    public static fm b() {
        return fn.a;
    }

    @Override // cn.jiguang.commons.a.a
    public final String a() {
        return "JDevice";
    }

    public /* synthetic */ fm(byte b) {
        this();
    }

    public final String a(boolean z, boolean z2) {
        JSONObject jSONObject;
        if (!z2) {
            try {
                if (this.a.get() != null) {
                    return this.a.get();
                }
            } catch (Throwable th) {
                di.d("JDevice", "getDeviceInfo failed: " + th.getMessage());
                return null;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("resolution", ay.a().b(AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED, z));
        jSONObject2.put("screensize", ay.a().b(AnalyticsListener.EVENT_VIDEO_DISABLED, z));
        jSONObject2.put("os_version", ay.a().b(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, z));
        jSONObject2.put("model", ay.a().b(1013, z));
        jSONObject2.put("brand", ay.a().b(AnalyticsListener.EVENT_LOAD_CANCELED, z));
        jSONObject2.put(AppLovinEventTypes.USER_VIEWED_PRODUCT, ay.a().b(AnalyticsListener.EVENT_VIDEO_ENABLED, z));
        jSONObject2.put("font", ay.a().b(1036, z));
        jSONObject2.put("fingerprint", ay.a().b(AnalyticsListener.EVENT_AUDIO_ENABLED, z));
        jSONObject2.put("language", ay.a().b(AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED, z));
        jSONObject2.put("manufacturer", ay.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN, z));
        jSONObject2.put("timezone", ay.a().b(AnalyticsListener.EVENT_DRM_KEYS_REMOVED, z));
        jSONObject2.put("romversion", ay.a().b(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED, z));
        JSONObject jSONObject3 = new JSONObject();
        String strB = ay.a().b(1900, z);
        if (!TextUtils.isEmpty(strB)) {
            jSONObject3.put("joad", strB);
        }
        String strB2 = ay.a().b(1901, z);
        if (!TextUtils.isEmpty(strB2)) {
            jSONObject3.put("jgad", strB2);
        }
        if (jSONObject3.length() > 0) {
            jSONObject2.put("ids", jSONObject3);
        }
        try {
            jSONObject2.put("archs", ay.a().a(1005, z));
        } catch (Throwable unused) {
        }
        jSONObject2.put("android_ver", Build.VERSION.SDK_INT);
        try {
            jSONObject2.put("android_target_ver", gy.a().getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused2) {
        }
        try {
            Object objA = ay.a().a(1040, z);
            if ((objA instanceof JSONObject) && (jSONObject = (JSONObject) objA) != null && jSONObject.length() > 0) {
                jSONObject2.put("device_type", jSONObject);
            }
        } catch (Throwable unused3) {
        }
        this.a.set(jSONObject2.toString());
        return this.a.get();
    }

    @Override // cn.jiguang.commons.a.a
    public final void a(boolean z) {
        try {
            String strA = a(z, true);
            String strA2 = ha.a(strA);
            if (TextUtils.equals(strA2, ib.a().c("JDevice-session", ""))) {
                di.a("JDevice", "device info unchanged, skip report");
                return;
            }
            ib.a().a("JDevice-session", strA2);
            di.a("JDevice", "device changed report");
            be.a().a(new JSONObject(strA), "device_info");
            try {
                if (!this.b.get() && !TextUtils.isEmpty(strA)) {
                    JSONObject jSONObject = new JSONObject(strA);
                    if (jSONObject.has("ids")) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("ids");
                        if (jSONObject2.has("joad") && !TextUtils.isEmpty(jSONObject2.optString("joad", "")) && this.b.compareAndSet(false, true)) {
                            di.b("JDevice", "dev_rpt_state|1900_v2=ok");
                        }
                    }
                }
            } catch (Throwable th) {
                di.d("JDevice", "check oa state error: " + th.getMessage());
            }
            a.a("JDevice");
        } catch (Throwable th2) {
            di.d("JDevice", "device info err:" + th2.getMessage());
        }
    }
}
