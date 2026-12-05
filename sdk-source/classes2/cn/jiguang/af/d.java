package cn.jiguang.af;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.internal.ActionManager;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.adjust.sdk.AdjustConfig;
import com.applovin.sdk.AppLovinEventTypes;
import com.azure.core.http.ContentType;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    public static cn.jiguang.ag.e a;

    private static JSONArray a(Throwable th) {
        try {
            if (!(th instanceof c)) {
                return null;
            }
            l lVar = new l(new k());
            ArrayList arrayList = new ArrayList();
            arrayList.add(Long.valueOf(((c) th).c().getId()));
            List<cn.jiguang.ag.h> listA = lVar.a(arrayList);
            if (listA == null || listA.size() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            int size = listA.size();
            for (int i2 = 0; i2 < size; i2++) {
                JSONObject jSONObject = new JSONObject();
                cn.jiguang.ag.h hVar = listA.get(i2);
                if (hVar != null) {
                    if (hVar.c() != null) {
                        jSONObject.put("crashed", hVar.c());
                    }
                    if (hVar.d() != null) {
                        jSONObject.put("current", hVar.d());
                    }
                    if (hVar.b() != null) {
                        jSONObject.put("name", hVar.b());
                    }
                    if (hVar.g() != null) {
                        jSONObject.put("daemon", hVar.g());
                    }
                    if (hVar.a() != null) {
                        jSONObject.put(TtmlNode.ATTR_ID, hVar.a());
                    }
                    if (hVar.f() != null) {
                        jSONObject.put("priority", hVar.f());
                    }
                    if (hVar.e() != null) {
                        a(jSONObject, hVar.e());
                    }
                    if (hVar.h() != null) {
                        jSONObject.put("state", hVar.h());
                    }
                    if (jSONObject.length() > 0) {
                        jSONArray.put(jSONObject);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                return jSONArray;
            }
            return null;
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse Exception.", e);
            return null;
        }
    }

    public static void b(Context context, Throwable th) {
        try {
            for (cn.jiguang.ag.d dVar : new j(new k()).a(th)) {
                if (dVar.e() != null && dVar.e().a() != null) {
                    List<cn.jiguang.ag.f> listA = dVar.e().a();
                    boolean z = false;
                    for (int i2 = 0; i2 < listA.size(); i2++) {
                        cn.jiguang.ag.f fVar = listA.get(i2);
                        if (fVar != null) {
                            String strA = cn.jiguang.an.b.a(fVar.c());
                            if (!TextUtils.isEmpty(strA)) {
                                if (dVar.f() != null && TextUtils.equals("ANR", dVar.f().a())) {
                                    z = true;
                                }
                                cn.jiguang.ah.b.a().a(context, strA, z ? "EX_ANR" : "EX_CRASH");
                                cn.jiguang.r.f.i("ExceptionParseUtils", "sdk exception occurred, anr " + z);
                                return;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.r.f.i("ExceptionParseUtils", "count ex failed, " + th2.getMessage());
        }
    }

    private static JSONArray c(Context context, Throwable th) {
        try {
            List<cn.jiguang.ag.d> listA = new j(new k()).a(th);
            if (listA == null || listA.size() <= 0) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            int size = listA.size();
            for (int i2 = 0; i2 < size; i2++) {
                JSONObject jSONObject = new JSONObject();
                cn.jiguang.ag.d dVar = listA.get(i2);
                if (dVar != null) {
                    a(jSONObject, dVar.f());
                    if (dVar.c() != null) {
                        jSONObject.put("module", dVar.c());
                    }
                    if (dVar.d() != null) {
                        jSONObject.put("thread_id", dVar.d());
                    }
                    if (dVar.a() != null) {
                        jSONObject.put("type", dVar.a());
                    }
                    if (dVar.b() != null) {
                        jSONObject.put("value", dVar.b());
                    }
                    if (dVar.e() != null) {
                        a(jSONObject, dVar.e());
                    }
                    if (jSONObject.length() > 0) {
                        jSONArray.put(jSONObject);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                return jSONArray;
            }
            return null;
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse Exception.", e);
            return null;
        }
    }

    public static JSONObject a(Context context, cn.jiguang.ag.i iVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (iVar.b() != null) {
                jSONObject.put(CmcdConfiguration.KEY_SESSION_ID, iVar.b().toString());
            }
            jSONObject.put("did", cn.jiguang.ar.h.a(context));
            if (iVar.c() != null) {
                jSONObject.put("init", iVar.c());
            }
            Date dateA = iVar.a();
            if (dateA != null) {
                jSONObject.put("started", cn.jiguang.ar.f.a(dateA));
            }
            cn.jiguang.ag.i.a aVarE = iVar.e();
            if (aVarE != null) {
                jSONObject.put("status", aVarE.name().toLowerCase(Locale.ROOT));
            }
            if (iVar.f() != null) {
                jSONObject.put("seq", iVar.f());
            }
            int iD = iVar.d();
            if (iD > 0) {
                jSONObject.put("errors", iD);
            }
            if (iVar.g() != null) {
                jSONObject.put("duration", iVar.g());
            }
            if (iVar.h() != null) {
                jSONObject.put("timestamp", cn.jiguang.ar.f.a(iVar.h()));
            }
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse SentrySessionEnvelopeItem.", th);
            return null;
        }
    }

    public static JSONObject a(Context context, Throwable th) {
        cn.jiguang.ag.c cVarA;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArrayC = c(context, th);
            if (jSONArrayC == null || jSONArrayC.length() <= 0) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("values", jSONArrayC);
            jSONObject.put("exception", jSONObject2);
            if ((th instanceof c) && (cVarA = ((c) th).a()) != null && cVarA.a().equalsIgnoreCase("UncaughtExceptionHandler")) {
                jSONObject.put(AppLovinEventTypes.USER_COMPLETED_LEVEL, "fatal");
            }
            JSONArray jSONArrayA = a(th);
            if (jSONArrayA != null && jSONArrayA.length() > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("values", jSONArrayA);
                jSONObject.put("threads", jSONObject3);
            }
            jSONObject.put("timestamp", cn.jiguang.ar.f.a(cn.jiguang.ar.f.c()));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("app", cn.jiguang.an.b.a(context));
            jSONObject4.put("os", cn.jiguang.an.b.d(context));
            jSONObject4.put("device", cn.jiguang.an.b.c(context));
            jSONObject.put("contexts", jSONObject4);
            jSONObject.put("dist", Integer.toString(cn.jiguang.a.a.d));
            jSONObject.put("environment", AdjustConfig.ENVIRONMENT_PRODUCTION);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "java");
            cn.jiguang.ag.e eVar = new cn.jiguang.ag.e();
            a = eVar;
            jSONObject.put("event_id", eVar.toString());
            jSONObject.put("sdk", cn.jiguang.an.b.a());
            jSONObject.put("user", cn.jiguang.an.b.b(context));
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse SentryEventEnvelopeItem.", e);
            return null;
        }
    }

    public static JSONObject a(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content_type", ContentType.APPLICATION_JSON);
            jSONObject.put("type", str);
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse SentryEnvelopeItemHeader.", e);
            return null;
        }
    }

    public static JSONObject a(boolean z) {
        cn.jiguang.ag.e eVar;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z && (eVar = a) != null) {
                jSONObject.put("event_id", eVar.toString());
            }
            JSONObject jSONObject2 = new JSONObject();
            ActionManager.getInstance().wrapSdkVersionInfo(jSONObject2);
            jSONObject2.put("core_sdk_ver", cn.jiguang.a.a.c);
            jSONObject.put("sdks", jSONObject2);
            return jSONObject;
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse SentryEnvelopeHeader.", e);
            return null;
        }
    }

    private static void a(JSONObject jSONObject, cn.jiguang.ag.c cVar) {
        if (cVar == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (cVar.a() != null) {
                jSONObject2.put("type", cVar.a());
            }
            if (cVar.b() != null) {
                jSONObject2.put("handled", cVar.b());
            }
            jSONObject.put("mechanism", jSONObject2);
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse writeMechanism.", e);
        }
    }

    private static void a(JSONObject jSONObject, cn.jiguang.ag.f fVar) {
        if (fVar == null) {
            return;
        }
        try {
            if (fVar.n() != null) {
                jSONObject.put("native", fVar.n());
            }
            if (fVar.a() != null) {
                jSONObject.put("filename", fVar.a());
            }
            if (fVar.b() != null) {
                jSONObject.put("function", fVar.b());
            }
            if (fVar.h() != null) {
                jSONObject.put("in_app", fVar.h());
            }
            if (fVar.d() != null) {
                jSONObject.put("lineno", fVar.d());
            }
            if (fVar.c() != null) {
                jSONObject.put("module", fVar.c());
            }
            if (fVar.i() != null) {
                jSONObject.put("package", fVar.i());
            }
            if (fVar.f() != null) {
                jSONObject.put("abs_path", fVar.f());
            }
            if (fVar.e() != null) {
                jSONObject.put("colno", fVar.e());
            }
            if (fVar.g() != null) {
                jSONObject.put("context_line", fVar.g());
            }
            if (fVar.j() != null) {
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, fVar.j());
            }
            if (fVar.k() != null) {
                jSONObject.put("image_addr", fVar.k());
            }
            if (fVar.l() != null) {
                jSONObject.put("symbol_addr", fVar.l());
            }
            if (fVar.m() != null) {
                jSONObject.put("instruction_addr", fVar.m());
            }
            if (fVar.o() != null) {
                jSONObject.put("raw_function", fVar.o());
            }
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse StackFrame.", e);
        }
    }

    private static void a(JSONObject jSONObject, cn.jiguang.ag.g gVar) {
        if (gVar == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (gVar.a() != null && gVar.a().size() > 0) {
                if (gVar.b() != null) {
                    jSONObject2.put("snapshot", gVar.b());
                }
                int size = gVar.a().size();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < size; i2++) {
                    JSONObject jSONObject3 = new JSONObject();
                    cn.jiguang.ag.f fVar = gVar.a().get(i2);
                    if (fVar != null) {
                        a(jSONObject3, fVar);
                        if (jSONObject3.length() > 0) {
                            jSONArray.put(jSONObject3);
                        }
                    }
                }
                if (jSONArray.length() > 0) {
                    jSONObject2.put("frames", jSONArray);
                }
            }
            if (jSONObject2.length() > 0) {
                jSONObject.put("stacktrace", jSONObject2);
            }
        } catch (JSONException e) {
            cn.jiguang.r.f.a("ExceptionParseUtils", "Error parse StackTrace.", e);
        }
    }
}
