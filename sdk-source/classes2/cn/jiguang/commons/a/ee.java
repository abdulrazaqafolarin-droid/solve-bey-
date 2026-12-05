package cn.jiguang.commons.a;

import cn.jpush.android.api.InAppSlotParams;
import java.util.ArrayList;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ee implements Runnable {
    final /* synthetic */ ec a;

    public ee(ec ecVar) {
        this.a = ecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                he.b(ec.a, ec.b);
                he.a(ec.a);
                di.a("JEXS", "file copied to temp");
                JSONObject jSONObjectC = he.c(ec.b);
                if (jSONObjectC == null) {
                    jSONObjectC = new JSONObject();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectC.optJSONArray("data");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                if (jSONArrayOptJSONArray.length() == 0) {
                    di.a("JEXS", "no data to report");
                    return;
                }
                di.a("JEXS", "data types to report:" + jSONArrayOptJSONArray.length());
                ec.a(this.a, jSONArrayOptJSONArray);
                ArrayList<JSONArray> arrayListA = id.a(jSONArrayOptJSONArray);
                if (arrayListA != null && !arrayListA.isEmpty()) {
                    di.a("JEXS", "report slices:" + arrayListA.size());
                    int size = arrayListA.size();
                    int i2 = 0;
                    while (i2 < size) {
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = arrayListA.get(i2);
                        i2++;
                        jSONObject.put("slice_index", i2);
                        jSONObject.put("slice_count", size);
                        jSONObject.put("data", jSONArray);
                        jSONObject.put(InAppSlotParams.SLOT_KEY.SEQ, UUID.randomUUID().toString());
                        be.a().a(jSONObject, "exception_stats");
                        di.a("JEXS", "report slice " + i2 + "/" + size);
                    }
                    ib.a().a("exception_report_mills", System.currentTimeMillis());
                    he.a(ec.b);
                    a.c("JEXS");
                    di.a("JEXS", "report completed");
                    return;
                }
                di.a("JEXS", "partition failed");
            } catch (Throwable th) {
                di.d("JEXS", "file ops err: " + th.getMessage());
            }
        } catch (Throwable th2) {
            di.d("JEXS", "report err: " + th2.getMessage());
        }
    }
}
