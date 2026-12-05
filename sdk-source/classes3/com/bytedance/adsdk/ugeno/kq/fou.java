package com.bytedance.adsdk.ugeno.kq;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.bumptech.glide.request.target.Target;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class fou {
    public static float[] bob(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayKq = com.bytedance.adsdk.ugeno.rjo.oq.kq(str, (JSONArray) null);
        if (jSONArrayKq != null && jSONArrayKq.length() == 2) {
            fArr[0] = (float) jSONArrayKq.optDouble(0);
            fArr[1] = (float) jSONArrayKq.optDouble(1);
        }
        return fArr;
    }

    public static int kq(int i) {
        if (i < 0) {
            return -1;
        }
        return i == 0 ? Target.SIZE_ORIGINAL : i - 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    public static Interpolator oq(String str) {
        byte b;
        switch (str) {
            case "ease_in":
                b = 0;
                break;
            case "linear":
                b = 3;
                break;
            case "ease_out":
                b = 2;
                break;
            case "ease_in_out":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return new AccelerateInterpolator();
        }
        if (b != 1) {
            return b != 2 ? new LinearInterpolator() : new DecelerateInterpolator();
        }
        return new AccelerateDecelerateInterpolator();
    }

    public static List<bob> kq(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(kq(jSONObjectOptJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static bob.kq oq(String str, JSONObject jSONObject) {
        JSONArray jSONArrayKq;
        if (TextUtils.isEmpty(str) || (jSONArrayKq = com.bytedance.adsdk.ugeno.rjo.oq.kq(str, (JSONArray) null)) == null || jSONArrayKq.length() != 2) {
            return null;
        }
        bob.kq kqVar = new bob.kq();
        kqVar.kq = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONArrayKq.optString(0), jSONObject);
        kqVar.oq = com.bytedance.adsdk.ugeno.bob.oq.kq(jSONArrayKq.optString(1), jSONObject);
        return kqVar;
    }

    public static bob kq(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        bob bobVar = new bob();
        bobVar.oq(com.bytedance.adsdk.ugeno.rjo.bob.kq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("delay"), jSONObject2), 0L));
        bobVar.bob(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("name"), jSONObject2));
        bobVar.oq(com.bytedance.adsdk.ugeno.rjo.bob.kq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("playState"), jSONObject2), 1));
        bobVar.kq(Math.max(com.bytedance.adsdk.ugeno.rjo.bob.kq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("duration"), jSONObject2), 0L), 0L));
        bobVar.kq(com.bytedance.adsdk.ugeno.rjo.bob.kq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("playCount"), jSONObject2), 1));
        bobVar.kq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("playDirection"), jSONObject2));
        bobVar.kq(oq(jSONObject.optString("transformOrigin"), jSONObject2));
        bobVar.oq(com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        bobVar.kq(jSONObject.optJSONObject("effect"));
        bobVar.kq(kq(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return bobVar;
    }

    public static Map<String, TreeMap<Float, String>> kq(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (map.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectOptJSONObject.optString(next), jSONObject));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.bob.oq.kq(jSONObjectOptJSONObject.optString(next), jSONObject));
                            map.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return map;
    }

    public static int kq(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (iHashCode != -1039745817) {
            return 1;
        }
        str.equals("normal");
        return 1;
    }

    public static int kq(String str, int i) {
        byte b = 2;
        int i2 = i / 2;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1383228885:
                b = !str.equals("bottom") ? (byte) -1 : (byte) 0;
                break;
            case -1364013995:
                b = !str.equals("center") ? (byte) -1 : (byte) 1;
                break;
            case 115029:
                if (!str.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY)) {
                    b = -1;
                }
                break;
            case 3317767:
                b = !str.equals(ViewHierarchyConstants.DIMENSION_LEFT_KEY) ? (byte) -1 : (byte) 3;
                break;
            case 108511772:
                b = !str.equals("right") ? (byte) -1 : (byte) 4;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
            case 4:
                return i;
            case 1:
                return i2;
            case 2:
            case 3:
                return 0;
            default:
                if (str.endsWith("%")) {
                    try {
                        return (int) ((i * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                    } catch (NumberFormatException unused) {
                        return i2;
                    }
                }
                try {
                    return Integer.parseInt(str);
                } catch (NumberFormatException unused2) {
                    return i2;
                }
        }
    }
}
