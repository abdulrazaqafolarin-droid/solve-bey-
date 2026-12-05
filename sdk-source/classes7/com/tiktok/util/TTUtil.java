package com.tiktok.util;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTCrashHandler;
import com.tiktok.appevents.edp.Sensig;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTUtil {
    public static final TTLogger a = new TTLogger(TTUtil.class.getName(), TikTokBusinessSdk.getLogLevel());

    public static void checkThread(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            TTCrashHandler.handleCrash(str, new IllegalStateException("Current method should be called in a non-main thread"), 2);
        }
    }

    public static JSONObject getMetaException(@Nullable Throwable th, @Nullable Long l, int i) {
        JSONObject metaWithTS = getMetaWithTS(l);
        try {
            if (th != null) {
                while (th.getCause() != null && th.getCause() != th) {
                    th = th.getCause();
                }
                metaWithTS.put("ex_class", th.getStackTrace()[0].getClassName());
                metaWithTS.put("ex_method", th.getStackTrace()[0].getMethodName());
                metaWithTS.put("ex_args", th.getStackTrace()[0].getFileName() + " " + th.getStackTrace()[0].getLineNumber());
                metaWithTS.put("ex_msg", th.getMessage());
                metaWithTS.put("ex_type", i);
                String[] strArr = new String[15];
                for (int i2 = 0; i2 < 15; i2++) {
                    if (th.getStackTrace()[i2] != null) {
                        strArr[i2] = th.getStackTrace()[i2].toString();
                    }
                }
                metaWithTS.put("ex_stack", Arrays.toString(strArr));
                metaWithTS.put("success", false);
            } else {
                metaWithTS.put("success", true);
            }
        } catch (Exception unused) {
        }
        return metaWithTS;
    }

    public static JSONObject getMetaWithTS(@Nullable Long l) {
        if (l == null) {
            l = Long.valueOf(System.currentTimeMillis());
        }
        try {
            return new JSONObject().put("ts", l);
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public static JSONObject getMonitorException(@Nullable Throwable th, @Nullable Long l, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "exception");
            jSONObject.put(MediationMetaData.KEY_NAME, "exception");
            jSONObject.put("meta", getMetaException(th, l, i));
            jSONObject.put("extra", (Object) null);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static String getOrGenAnoId(Context context, boolean z) {
        TTKeyValueStore tTKeyValueStore = new TTKeyValueStore(context);
        String str = tTKeyValueStore.get(TTConst.TTSDK_APP_ANONYMOUS_ID);
        if (!TextUtils.isEmpty(str) && !z) {
            return str;
        }
        String string = UUID.randomUUID().toString();
        tTKeyValueStore.set(TTConst.TTSDK_APP_ANONYMOUS_ID, string);
        a.info("AnonymousId reset to " + string, new Object[0]);
        return string;
    }

    public static Sensig getSensigInfo(Context context) {
        TTKeyValueStore tTKeyValueStore = new TTKeyValueStore(context);
        int i = tTKeyValueStore.getInt(TTConst.TTSDK_APP_SENSIG_VERSION);
        String str = tTKeyValueStore.get(TTConst.TTSDK_APP_SENSIG_LIST);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new Sensig(i, str);
    }

    public static String ppStr(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "null";
        }
        try {
            return jSONObject.toString(4);
        } catch (JSONException unused) {
            return "";
        }
    }

    public static void setSensigInfo(Context context, Sensig sensig) {
        if (sensig == null) {
            return;
        }
        TTKeyValueStore tTKeyValueStore = new TTKeyValueStore(context);
        tTKeyValueStore.set(TTConst.TTSDK_APP_SENSIG_VERSION, Integer.valueOf(sensig.version));
        tTKeyValueStore.set(TTConst.TTSDK_APP_SENSIG_LIST, sensig.regexList);
    }

    public static String ppStr(String str) {
        try {
            return ppStr(new JSONObject(str));
        } catch (JSONException unused) {
            return "";
        }
    }
}
