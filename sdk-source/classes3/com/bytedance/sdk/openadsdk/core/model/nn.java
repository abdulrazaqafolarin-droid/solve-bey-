package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class nn {
    private String kq;
    private List<String> oq;

    public nn(String str) {
        this.kq = "";
        this.oq = new ArrayList();
        HashMap<String, Object> map = TextUtils.isEmpty(str) ? new HashMap<>() : kq(str);
        try {
            this.kq = (String) map.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) map.get("auto_test_hosts"));
            this.oq = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.oq.add(jSONArray.optString(i));
            }
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.fax.bob("AutoTestModel", e.getMessage());
        }
    }

    public String kq() {
        return this.kq;
    }

    public List<String> oq() {
        return this.oq;
    }

    private static final HashMap<String, Object> kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString(SDKConstants.PARAM_VALUE));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }
}
