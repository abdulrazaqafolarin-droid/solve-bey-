package com.bytedance.sdk.openadsdk.mq.oq;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private List<C0099kq> bob;
    private String kq;
    private List<C0099kq> oq;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.mq.oq.kq$kq, reason: collision with other inner class name */
    public static class C0099kq {
        private int bob;
        private String kq;
        private String oq;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0099kq)) {
                return super.equals(obj);
            }
            String str2 = this.kq;
            if (str2 != null) {
                C0099kq c0099kq = (C0099kq) obj;
                if (str2.equals(c0099kq.kq) && (str = this.oq) != null && str.equals(c0099kq.oq)) {
                    return true;
                }
            }
            return false;
        }

        public static C0099kq kq(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0099kq c0099kq = new C0099kq();
            c0099kq.kq = jSONObject.optString("url");
            c0099kq.oq = jSONObject.optString("md5");
            c0099kq.bob = jSONObject.optInt("type");
            return c0099kq;
        }

        public String kq() {
            return this.kq;
        }
    }

    public List<C0099kq> bob() {
        return this.bob;
    }

    public void kq(String str) {
        this.kq = str;
    }

    public void oq(List<C0099kq> list) {
        this.bob = list;
    }

    public void kq(List<C0099kq> list) {
        this.oq = list;
    }

    public List<C0099kq> oq() {
        return this.oq;
    }

    public static kq oq(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            kq kqVar = new kq();
            kqVar.kq(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    C0099kq c0099kqKq = C0099kq.kq(jSONArrayOptJSONArray.optJSONObject(i));
                    if (c0099kqKq != null) {
                        if (c0099kqKq.bob != 1) {
                            if (c0099kqKq.bob == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0099kqKq);
                            }
                        } else {
                            arrayList.add(c0099kqKq);
                        }
                    }
                }
            }
            kqVar.kq(arrayList);
            kqVar.oq(arrayList2);
            return kqVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String kq() {
        return this.kq;
    }
}
