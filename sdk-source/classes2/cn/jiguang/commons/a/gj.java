package cn.jiguang.commons.a;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.azure.core.http.ContentType;
import com.azure.core.util.AuthorizationChallengeHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class gj extends af<t> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f151h = hf.a(new byte[]{113, 124, 98, 97, 67, 26, 54, 39, 112, 114, 81, 80, 112, 38, 124, 97, 69, 83, 113, 38, 117, 127, 31, 76, 123, 123, 57, 103, 1, 15, 120, 120, 102, 118, 71, 67, 54, 123, 98, 112, 68, 85, 106});

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f152i = hf.a(new byte[]{72, 109, 124, 102, 98, 10, 15, 54, 110, 117, 112, 64, 73, 52, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 125, 82, 83, 54, 126, 39, 62, 81, 80, 105, 111, 97, 114, 31, 83, 109, 105, 98, 100, 67});

    private gj() {
        super("LocationConfigManager", e.d, JConstants.DAY, "location_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0161  */
    @Override // cn.jiguang.commons.a.af
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t a(String str) {
        StringBuilder sb;
        String str2;
        String str3 = "1";
        if (TextUtils.isEmpty(str)) {
            di.d("LocationConfigManager", "config str empty");
            return null;
        }
        try {
            String strB = hx.b(str, f.c);
            di.a("LocationConfigManager", "parse config start");
            JSONObject jSONObject = new JSONObject(strB);
            di.a("LocationConfigManager", "parse config ok=" + jSONObject);
            int iOptInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, -1);
            try {
                if (iOptInt != 0) {
                    di.d("LocationConfigManager", "config code not 0:" + iOptInt);
                    return null;
                }
                t tVar = new t();
                di.a("LocationConfigManager", "process flat config");
                tVar.a(jSONObject.optString("pkgList", ""));
                tVar.b(jSONObject.optString("servList", ""));
                String strOptString = jSONObject.optString("enable", "0,0,0");
                if (!TextUtils.isEmpty(strOptString)) {
                    String[] strArrSplit = strOptString.split(",");
                    if (strArrSplit.length >= 3) {
                        boolean zEquals = strArrSplit[0].equals("1");
                        boolean zEquals2 = strArrSplit[1].equals("1");
                        boolean zEquals3 = strArrSplit[2].equals("1");
                        tVar.a("gps_enabled", zEquals);
                        tVar.a("wifi_enabled", zEquals2);
                        tVar.a("cell_enabled", zEquals3);
                        di.a("LocationConfigManager", "flags set - gps:" + zEquals + ", wifi:" + zEquals2 + ", cell:" + zEquals3);
                    }
                }
                long jOptLong = jSONObject.optLong("r_interval", 3600L);
                tVar.a("report_interval", jOptLong * 1000);
                di.a("LocationConfigManager", "report interval:" + jOptLong + CmcdData.Factory.STREAMING_FORMAT_SS);
                String strOptString2 = jSONObject.optString("b_interval", "800,800,800");
                if (TextUtils.isEmpty(strOptString2)) {
                    str2 = "LocationConfigManager";
                } else {
                    String[] strArrSplit2 = strOptString2.split(",");
                    if (strArrSplit2.length >= 3) {
                        long j2 = Long.parseLong(strArrSplit2[0]);
                        long j3 = Long.parseLong(strArrSplit2[1]);
                        long j4 = Long.parseLong(strArrSplit2[2]);
                        try {
                            tVar.a("gps_interval", j2 * 1000);
                            tVar.a("wifi_interval", j3 * 1000);
                            tVar.a("cell_interval", j4 * 1000);
                            str2 = "LocationConfigManager";
                            di.a(str2, "intervals set - gps:" + j2 + ", wifi:" + j3 + ", cell:" + j4);
                        } catch (JSONException e) {
                            e = e;
                            str3 = "LocationConfigManager";
                        } catch (Throwable th) {
                            e = th;
                            str3 = "LocationConfigManager";
                            sb = new StringBuilder("parse config err:");
                            sb.append(e.getMessage());
                            di.e(str3, sb.toString());
                            return null;
                        }
                    } else {
                        str2 = "LocationConfigManager";
                    }
                }
                int iOptInt2 = jSONObject.optInt("wi_level", -90);
                int iOptInt3 = jSONObject.optInt("wi_count", 20);
                int iOptInt4 = jSONObject.optInt("wi_percent", 30);
                tVar.a("wifi_min_level", iOptInt2);
                tVar.a("wifi_count", iOptInt3);
                tVar.a("new_wifi_percent", iOptInt4);
                di.a(str2, "wifi cfg:level=" + iOptInt2 + ",count=" + iOptInt3 + ",pct=" + iOptInt4);
                long jOptLong2 = jSONObject.optLong("g_interval", 240L);
                int iOptInt5 = jSONObject.optInt("g_distance", 800);
                tVar.a("gps_update_interval", 1000 * jOptLong2);
                tVar.a("gps_update_distance", iOptInt5);
                di.a(str2, "gps config - interval:" + jOptLong2 + "s, distance:" + iOptInt5);
                di.a(str2, "config parse success");
                return tVar;
            } catch (JSONException e2) {
                e = e2;
            } catch (Throwable th2) {
                e = th2;
            }
        } catch (JSONException e3) {
            e = e3;
            str3 = "LocationConfigManager";
        } catch (Throwable th3) {
            e = th3;
            str3 = "LocationConfigManager";
        }
        sb = new StringBuilder("json parse err:");
        sb.append(e.getMessage());
        di.e(str3, sb.toString());
        return null;
    }

    public static gj e() {
        return gk.a;
    }

    @Override // cn.jiguang.commons.a.af
    public final dl a(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            be beVarA = be.a();
            String strJ = be.j();
            long jF = beVarA.f();
            String strH = be.h();
            String strI = be.i();
            String strOptString = jSONObject.optString("appkey", "");
            long jOptLong = jSONObject.optLong("uid", 0L);
            if (a(strJ, jF, strH, strI) && be.a(strJ, jF, strOptString, jOptLong)) {
                String string = jSONObject.toString();
                String strA = a(jF, strI, string);
                if (TextUtils.isEmpty(strA)) {
                    return null;
                }
                dl dlVar = new dl(str);
                dlVar.a("Content-Type", ContentType.APPLICATION_JSON);
                dlVar.a("Accept", ContentType.APPLICATION_JSON);
                dlVar.a("X-Http-Platform", "android");
                dlVar.a("X-Http-Appkey", strJ);
                dlVar.a(AuthorizationChallengeHandler.AUTHORIZATION, strA);
                dlVar.a("Charset", "UTF-8");
                dlVar.a("X-UDD", be.a(jF));
                dlVar.a(hx.a(string, f.c));
                di.a("LocationConfigManager", "create http req ok");
                return dlVar;
            }
            di.d("LocationConfigManager", "registration credentials changed, skip config request");
            return null;
        } catch (Throwable th) {
            di.e("LocationConfigManager", "create http req err:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.a.af
    public final /* synthetic */ t c() {
        t tVar = new t();
        tVar.a("gps_enabled", true);
        tVar.a("wifi_enabled", true);
        tVar.a("cell_enabled", true);
        tVar.a("report_interval", JConstants.HOUR);
        tVar.a("gps_interval", 240000L);
        tVar.a("wifi_interval", 800000L);
        tVar.a("cell_interval", 800000L);
        tVar.a("wifi_min_level", -90);
        tVar.a("wifi_count", 20);
        tVar.a("new_wifi_percent", 30);
        tVar.a("gps_update_distance", 800);
        return tVar;
    }

    public /* synthetic */ gj(byte b) {
        this();
    }

    @Override // cn.jiguang.commons.a.af
    public final JSONObject b() {
        try {
            be beVarA = be.a();
            String strJ = be.j();
            long jF = beVarA.f();
            if (!a(strJ, jF, be.h(), be.i())) {
                di.d("LocationConfigManager", "registration credentials unavailable, skip config request");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", strJ);
            jSONObject.put("uid", jF);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
            jSONObject.put("user_enable", ar.a().a(1502));
            jSONObject.put("rom", ay.a().b(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED, true));
            jSONObject.put("manufacturer", ay.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN, false));
            jSONObject.put("model", ay.a().b(1013, false));
            jSONObject.put("osversion", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("itime", System.currentTimeMillis());
            jSONObject.put("apitype", 0);
            jSONObject.put("coreversion", be.g());
            di.a("LocationConfigManager", "build params ok");
            return jSONObject;
        } catch (Throwable th) {
            di.e("LocationConfigManager", "build params err:" + th.getMessage());
            return null;
        }
    }

    private static String a(long j2, String str, String str2) {
        if (j2 > 0) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    String strA = ha.a(str2);
                    String strA2 = ha.a(j2 + ha.a(str) + strA);
                    if (TextUtils.isEmpty(strA2)) {
                        di.d("LocationConfigManager", "auth token gen failed");
                        return null;
                    }
                    return "Basic " + Base64.encodeToString((j2 + ":" + strA2).getBytes(), 10);
                }
            } catch (Throwable th) {
                di.e("LocationConfigManager", "gen auth err:" + th.getMessage());
                return null;
            }
        }
        di.d("LocationConfigManager", "invalid auth params");
        return null;
    }

    @Override // cn.jiguang.commons.a.af
    public final void a() {
        this.a.clear();
        this.a.add(f151h);
        this.a.add(f152i);
    }

    @Override // cn.jiguang.commons.a.af
    public final /* bridge */ /* synthetic */ boolean a(t tVar) {
        return tVar != null;
    }

    private static boolean a(String str, long j2, String str2, String str3) {
        return (TextUtils.isEmpty(str) || j2 <= 0 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? false : true;
    }
}
