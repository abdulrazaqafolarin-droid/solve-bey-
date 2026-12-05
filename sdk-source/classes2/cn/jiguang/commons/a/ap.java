package cn.jiguang.commons.a;

import android.os.Build;
import android.text.TextUtils;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.webkit.internal.AssetHelper;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.azure.core.http.ContentType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ap extends af<w> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f75h = hf.a(new byte[]{88, 84, 109, 120, 101, 43, 31, 15, 122, 109, 37, 116, 7, 21, 125, 61, 56, 123, 64, 85, 106, 96, 56, 114, 94, 15, 110, 97, 57, 126, 64, 24, 115, 108, 99});

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f76i = hf.a(new byte[]{121, 68, 84, 105, 123, 44, 62, 31, 67, 124, 59, 115, 38, 5, 68, 44, 37, 127, 97, 70, 22, 55, 98, 102, 100, 67, 72, 55, 107, 120, 62, 71, 73, 54, 103, 102, 41, 90, 68, 108});

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicReference<String> f77j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicReference<String> f78k;
    private final ConcurrentHashMap<Integer, q> l;
    private final List<String[]> m;
    private String n;
    private int o;

    private ap() {
        super("ServerConfigManager", e.c, JConstants.DAY, "server_");
        this.f77j = new AtomicReference<>("");
        this.f78k = new AtomicReference<>("");
        this.l = new ConcurrentHashMap<>();
        this.m = new ArrayList();
        this.n = "";
        this.o = 1;
        di.a("ServerConfigManager", "initializing serverconfigmanager");
        di.a("ServerConfigManager", "serverconfigmanager initialized with " + this.a.size() + " urls");
    }

    private static q b(JSONObject jSONObject) {
        q qVar = new q();
        try {
            qVar.e(jSONObject.optInt("ci"));
            qVar.a(jSONObject.optInt("sc") * 1000);
            qVar.a(jSONObject.optInt("rp") * 1000);
            qVar.f(jSONObject.optInt("bc") * 1000);
            qVar.d(jSONObject.optInt("sr") * 1000);
            qVar.c(jSONObject.optInt("br") * 1000);
            qVar.g(jSONObject.optInt("bg", 1));
            int iOptInt = jSONObject.optInt("md");
            if (iOptInt > 0) {
                iOptInt *= 60000;
            }
            qVar.h(iOptInt);
            qVar.b(jSONObject.optInt("de") * 60000);
            qVar.b(jSONObject.optInt("scc"));
        } catch (Throwable th) {
            di.a("ServerConfigManager", "createConfigFromJson throwable=" + th);
        }
        return qVar;
    }

    public static ap e() {
        return aq.a;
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
            String strOptString = jSONObject.optString("ak", "");
            if (!TextUtils.isEmpty(strJ) && strJ.equals(strOptString)) {
                dl dlVar = new dl(str);
                dlVar.a("Content-Type", AssetHelper.DEFAULT_MIME_TYPE);
                dlVar.a("Accept", ContentType.APPLICATION_JSON);
                dlVar.a("Charset", "UTF-8");
                if (jF > 0) {
                    dlVar.a("X-UDD", be.a(jF));
                }
                dlVar.a("X-App-Key", strJ);
                String strA = hx.a(jSONObject.toString().getBytes(), d.a, d.b);
                di.a("ServerConfigManager", "encryptStr:" + strA + ", paramJson: " + jSONObject);
                dlVar.a(strA);
                dlVar.a(15000);
                dlVar.b(15000);
                return dlVar;
            }
            di.d("ServerConfigManager", "appkey changed, skip server config request");
            return null;
        } catch (Throwable th) {
            di.e("ServerConfigManager", "error creating http request:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.a.af
    public final /* synthetic */ w c() {
        return new w(new ConcurrentHashMap(), new ArrayList(), this.f77j.get(), this.f78k.get(), "", 1);
    }

    public /* synthetic */ ap(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // cn.jiguang.commons.a.af
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w a(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            di.d("ServerConfigManager", "config string is empty");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(hx.a(str, d.a, d.b), "UTF-8"));
            int iOptInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 2000) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    return a(jSONObjectOptJSONObject);
                }
                str2 = "config data is null";
            } else if (4009 == iOptInt) {
                str2 = "config not update,code:" + iOptInt + ", message:" + strOptString;
            } else {
                str2 = "config request failed - code:" + iOptInt + ", message:" + strOptString;
            }
            di.d("ServerConfigManager", str2);
        } catch (Throwable th) {
            di.e("ServerConfigManager", "error refreshing config:" + th.getMessage());
        }
        return null;
    }

    public final q a(int i2) {
        q qVar = null;
        if (i2 <= 0) {
            di.d("ServerConfigManager", "invalid config id:" + i2);
            return null;
        }
        w wVar = (w) this.b.get();
        if (wVar != null && (qVar = wVar.a().get(Integer.valueOf(i2))) == null) {
            di.d("ServerConfigManager", "config not found: " + i2);
        }
        return qVar;
    }

    private w a(JSONObject jSONObject) {
        String str;
        try {
            this.l.clear();
            this.m.clear();
            int iOptInt = jSONObject.optInt("status");
            this.f77j.set(jSONObject.optString("sign"));
            if (iOptInt == 0) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rt");
                if (jSONArrayOptJSONArray != null) {
                    di.a("ServerConfigManager", "processing report time config with " + jSONArrayOptJSONArray.length() + " entries");
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            String[] strArrSplit = strOptString.split("-");
                            if (strArrSplit.length >= 2) {
                                String[] strArr = {strArrSplit[0], strArrSplit[1]};
                                this.m.add(strArr);
                                di.a("ServerConfigManager", "added report time:" + strArr[0] + "-" + strArr[1]);
                            }
                        }
                    }
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("pl");
                if (jSONArrayOptJSONArray2 != null) {
                    di.a("ServerConfigManager", "processing permissions config with " + jSONArrayOptJSONArray2.length() + " entries");
                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i3);
                        if (jSONObjectOptJSONObject != null) {
                            q qVarB = b(jSONObjectOptJSONObject);
                            this.l.put(Integer.valueOf(qVarB.c()), qVarB);
                        }
                    }
                }
            } else {
                di.d("ServerConfigManager", "config status is disabled:" + iOptInt);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA);
            if (jSONObjectOptJSONObject2 != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("al");
                if (jSONObjectOptJSONObject3 != null) {
                    gr.c = jSONObjectOptJSONObject3.optInt("priority", gr.b);
                    di.a("ServerConfigManager", "updated app list priority:" + gr.c);
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("pb");
                if (jSONObjectOptJSONObject4 != null && !TextUtils.isEmpty(jSONObjectOptJSONObject4.optString("pb_sign"))) {
                    String strC = ib.a().c("pb_sign", "");
                    String strOptString2 = jSONObjectOptJSONObject4.optString("pb_sign");
                    this.f78k.set(strOptString2);
                    this.o = jSONObjectOptJSONObject4.optInt("ap", 1);
                    boolean zEquals = TextUtils.equals(strC, strOptString2);
                    String strOptString3 = jSONObjectOptJSONObject4.optString("list");
                    if (zEquals) {
                        String str2 = e.m;
                        String strB = he.b(str2);
                        if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strOptString3)) {
                            this.n = "";
                        } else if (TextUtils.isEmpty(strB)) {
                            this.n = strOptString3;
                            he.a(str2, strOptString3);
                            di.d("ServerConfigManager", "pb data inconsistent");
                        } else {
                            this.n = strB;
                        }
                    } else {
                        this.n = strOptString3;
                        he.a(e.m, strOptString3);
                        ib.a().a("pb_sign", strOptString2);
                        str = "pb updated";
                    }
                }
                di.a("ServerConfigManager", "config data processing completed");
                return new w(this.l, this.m, this.f77j.get(), this.f78k.get(), this.n, this.o);
            }
            str = "no extra config to process";
            di.a("ServerConfigManager", str);
            di.a("ServerConfigManager", "config data processing completed");
            return new w(this.l, this.m, this.f77j.get(), this.f78k.get(), this.n, this.o);
        } catch (Throwable th) {
            di.e("ServerConfigManager", "error processing config data:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.a.af
    public final JSONObject b() {
        try {
            be.a();
            String strJ = be.j();
            if (TextUtils.isEmpty(strJ)) {
                di.d("ServerConfigManager", "appkey unavailable, skip server config request");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ak", strJ);
            jSONObject.put(TtmlNode.TAG_P, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
            jSONObject.put(CmcdData.Factory.OBJECT_TYPE_MUXED_AUDIO_AND_VIDEO, "5");
            jSONObject.put("sign", this.f77j.get());
            jSONObject.put("file_version", "");
            jSONObject.put("manufacturer", ay.a().b(AnalyticsListener.EVENT_AUDIO_UNDERRUN, true));
            jSONObject.put("rom", ay.a().b(AnalyticsListener.EVENT_VIDEO_DECODER_RELEASED, true));
            jSONObject.put("model", ay.a().b(1013, true));
            jSONObject.put("osversion", Integer.toString(Build.VERSION.SDK_INT));
            String strB = ay.a().b(AnalyticsListener.EVENT_AUDIO_SINK_ERROR, true);
            if (!TextUtils.isEmpty(strB)) {
                jSONObject.put("android_ver", strB);
            }
            be.a();
            jSONObject.put("jcore_ver", be.g());
            jSONObject.put("jpush_ver", be.a().m());
            jSONObject.put("pb_sign", this.f78k.get());
            di.a("ServerConfigManager", "built request params:" + jSONObject.toString());
            return jSONObject;
        } catch (Throwable th) {
            di.e("ServerConfigManager", "error building request params:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.a.af
    public final void a() {
        this.a.clear();
        this.a.add(f75h);
        this.a.add(f76i);
    }

    @Override // cn.jiguang.commons.a.af
    public final /* bridge */ /* synthetic */ boolean a(w wVar) {
        w wVar2 = wVar;
        return (wVar2 == null || wVar2.a() == null) ? false : true;
    }
}
