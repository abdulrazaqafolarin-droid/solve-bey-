package com.bytedance.sdk.openadsdk.core.settings;

import com.bytedance.sdk.component.utils.fax;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public interface csi {
    public static final oq<JSONObject> kq = new oq<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.settings.csi.1
        @Override // com.bytedance.sdk.openadsdk.core.settings.csi.oq
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public JSONObject oq(String str) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                fax.kq("ISettingsDataRepository", "", e);
                return null;
            }
        }
    };
    public static final oq<Set<String>> oq = new oq<Set<String>>() { // from class: com.bytedance.sdk.openadsdk.core.settings.csi.2
        @Override // com.bytedance.sdk.openadsdk.core.settings.csi.oq
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public Set<String> oq(String str) {
            HashSet hashSet = new HashSet();
            try {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    hashSet.add(jSONArray.getString(i));
                }
            } catch (Exception e) {
                fax.kq("ISettingsDataRepository", "", e);
            }
            return hashSet;
        }
    };

    public interface kq {
        kq kq(String str);

        kq kq(String str, float f);

        kq kq(String str, int i);

        kq kq(String str, long j);

        kq kq(String str, String str2);

        kq kq(String str, boolean z2);

        void kq();
    }

    public interface oq<T> {
        T oq(String str);
    }

    void kq(JSONObject jSONObject);
}
