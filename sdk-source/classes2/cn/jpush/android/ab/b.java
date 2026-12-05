package cn.jpush.android.ab;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.media3.exoplayer.DefaultLoadControl;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.AacUtil;
import cn.jpush.android.ad.i;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.InAppSlotParams;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.f;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.TagAliasReceiver;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static ConcurrentLinkedQueue<Long> a = new ConcurrentLinkedQueue<>();

    private static int a(long j2) {
        if (a.size() >= 10) {
            long jLongValue = j2 - a.element().longValue();
            if (jLongValue < 0) {
                a.clear();
                return 2;
            }
            if (jLongValue <= 10000) {
                return 1;
            }
            while (a.size() >= 10) {
                a.poll();
            }
        }
        a.offer(Long.valueOf(j2));
        return 0;
    }

    private static String b(int i2) {
        switch (i2) {
            case 1:
                return "add";
            case 2:
                return "set";
            case 3:
                return "del";
            case 4:
                return "clean";
            case 5:
                return "get";
            case 6:
                return "valid";
            default:
                return null;
        }
    }

    private static boolean c(int i2) {
        return i2 == 2 || i2 == 3 || i2 == 5;
    }

    private static boolean d(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2;
    }

    public static long a(Context context, String str, int i2, long j2, int i3) {
        int i4;
        JSONObject jSONObject;
        Logger.d("TagAliasHelper", "action - onRecvTagAliasCallBack");
        try {
            if (i2 == 4) {
                a.a(context, j2, i3);
                return j2;
            }
            if (i2 != 3) {
                JSONObject jSONObject2 = new JSONObject(str);
                int iOptInt = jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE, JPushInterface.ErrorCode.UNKNOWN_ERROR);
                if (i2 == 0) {
                    j2 = jSONObject2.optLong(InAppSlotParams.SLOT_KEY.SEQ);
                }
                jSONObject = jSONObject2;
                i4 = iOptInt;
            } else {
                i4 = i3;
                jSONObject = null;
            }
            Intent intent = new Intent();
            if (i2 == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
                if (!TextUtils.isEmpty(messageReceiverClass)) {
                    intent = new Intent(context, Class.forName(messageReceiverClass));
                }
                intent.setAction("tag_alias_message");
                if (i2 == 1) {
                    intent.putExtra("message_type", 1);
                } else if (i2 == 3) {
                    intent.putExtra("message_type", 3);
                    intent.putExtra("message_des", str);
                } else {
                    intent.putExtra("message_type", 2);
                }
            }
            intent.addCategory(context.getPackageName());
            intent.putExtra("proto_type", i2);
            intent.setPackage(context.getPackageName());
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, i4);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j2);
            Intent intentA = i2 != 3 ? c.a().a(context, j2, i4, jSONObject, intent) : c.a().a(context, j2, i4, intent);
            if (intentA != null) {
                cn.jpush.android.helper.a.a(context, intentA);
            }
            return j2;
        } catch (Throwable unused) {
            Logger.w("TagAliasHelper", "tagalias msgContent:" + str);
            return -1L;
        }
    }

    public static String b(Set<String> set) {
        String str = null;
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return "";
        }
        int i2 = 0;
        for (String str2 : set) {
            if (TextUtils.isEmpty(str2) || !i.a(str2)) {
                Logger.ee("TagAliasHelper", "Invalid tag: " + str2);
            } else {
                if (str != null) {
                    str2 = str + "," + str2;
                }
                i2++;
                if (i2 >= 1000) {
                    return str2;
                }
                str = str2;
            }
        }
        return str;
    }

    public static String a(Context context, String str, long j2, int i2) {
        if (c(i2)) {
            try {
                JSONObject jSONObjectA = a(i2);
                if (b(2, i2)) {
                    if (TextUtils.isEmpty(str)) {
                        Logger.ee("TagAliasHelper", "alias was empty. Give up action.");
                        a(context, 2, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
                        return null;
                    }
                    if (!a(context, 2, str, j2)) {
                        return null;
                    }
                    jSONObjectA.put("alias", str);
                }
                String string = jSONObjectA.toString();
                Logger.d("TagAliasHelper", "alias str:" + string);
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                Logger.d("TagAliasHelper", "alias request action was empty");
                return null;
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "alias exception:" + th);
                a(context, 2, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
            }
        } else {
            Logger.e("TagAliasHelper", "unsupport alias action type");
        }
        a(context, 2, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
        return null;
    }

    private static boolean b(int i2, int i3) {
        return i2 == 2 && i3 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.json.JSONArray] */
    public static String a(Context context, List<String> list, long j2, int i2, int i3, int i4) {
        if (i2 != 0) {
            try {
                JSONObject jSONObjectA = a(i2);
                if (a(1, i2)) {
                    if (list != null && !list.isEmpty()) {
                        HashSet hashSet = new HashSet(list);
                        if (!a(context, 1, hashSet, j2)) {
                            return null;
                        }
                        Object objB = b(hashSet);
                        if (!b(context, objB, j2, 1)) {
                            return null;
                        }
                        if (i2 != 6) {
                            objB = new JSONArray();
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                objB.put(it.next());
                            }
                        } else if (TextUtils.isEmpty(objB)) {
                            Logger.ee("TagAliasHelper", "stags was empty. Give up action.");
                            a(context, 1, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
                            return null;
                        }
                        jSONObjectA.put("tags", objB);
                    }
                    Logger.ee("TagAliasHelper", "tags was empty. Give up action.");
                    a(context, 1, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
                    return null;
                }
                if (i2 == 5) {
                    if (i4 == -1) {
                        i4 = 1;
                    }
                    jSONObjectA.put("curr", i4);
                }
                String string = jSONObjectA.toString();
                Logger.d("TagAliasHelper", "tag str:" + string);
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                Logger.d("TagAliasHelper", "tag request action was empty");
                return null;
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "tag exception:" + th);
                a(context, 1, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
            }
        } else {
            Logger.e("TagAliasHelper", "unsupport tag action type");
        }
        a(context, 1, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
        return null;
    }

    private static boolean b(Context context, String str, long j2, int i2) {
        if (str != null) {
            if (!a(str.replaceAll(",", ""), i2 != 0)) {
                a(context, i2, JPushInterface.ErrorCode.TOO_LONG_TAGALIAS, j2);
                StringBuilder sb = new StringBuilder();
                sb.append("The length of tags should be less than ");
                sb.append(i2 != 0 ? DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS : AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND);
                sb.append(" bytes.");
                Logger.ww("TagAliasHelper", sb.toString());
                return false;
            }
        }
        return true;
    }

    private static String a(Context context, List<String> list, String str, long j2) {
        HashSet hashSet = list != null ? new HashSet(list) : null;
        if (str != null && !a(context, 0, str, j2)) {
            return null;
        }
        if (hashSet != null && !a(context, 0, hashSet, j2)) {
            return null;
        }
        String strB = b(hashSet);
        if (!b(context, strB, j2, 0)) {
            return null;
        }
        if (strB != null || str != null) {
            Logger.dd("TagAliasHelper", "action:setAliasAndTags - alias:" + str + ", tags:" + strB);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
                if (str != null) {
                    jSONObject.put("alias", str);
                }
                if (hashSet != null) {
                    jSONObject.put("tags", strB);
                }
                String string = jSONObject.toString();
                Logger.d("TagAliasHelper", "tagalias str:" + string);
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                Logger.d("TagAliasHelper", "tagalias request action was empty");
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "tagalias exception:" + th);
                a(context, 0, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
            }
            return null;
        }
        Logger.ee("TagAliasHelper", "NULL alias and tags. Give up action.");
        a(context, 0, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
        return null;
    }

    public static String a(Context context, Map<String, Object> map, long j2, int i2) {
        if (d(i2)) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (i2 == 2) {
                    return jSONObject.toString();
                }
                if (map.isEmpty()) {
                    Logger.ee("TagAliasHelper", "pros was empty. Give up action.");
                    a(context, 3, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
                    return null;
                }
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (TextUtils.isEmpty(key)) {
                        Logger.ee("TagAliasHelper", "pros key was empty. Give up action.");
                        a(context, 3, JPushInterface.ErrorCode.NULL_TAGANDALIAS, j2);
                        return null;
                    }
                    Object value = entry.getValue();
                    if ((value instanceof Integer) || (value instanceof Boolean)) {
                        value = value + "";
                    } else if (value instanceof Date) {
                        value = ((Date) value).getTime() + "";
                    } else if (!(value instanceof String)) {
                        jSONObject2.put(key, value);
                    }
                    jSONObject.put(key, value);
                }
                String string = jSONObject2.toString();
                if (!TextUtils.isEmpty(string) && !string.equals(JsonUtils.EMPTY_JSON)) {
                    a(context, string, 3, j2, JPushInterface.ErrorCode.ERROR_CODE_PROPERTY_ERROR);
                    return null;
                }
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    return jSONObject.toString();
                }
                Logger.d("TagAliasHelper", "pros request action was empty");
                return null;
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "pros exception:" + th);
                a(context, 3, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
            }
        } else {
            Logger.e("TagAliasHelper", "unsupport pros action type");
        }
        a(context, 3, JPushInterface.ErrorCode.UNKNOWN_ERROR, j2);
        return null;
    }

    public static Set<String> a(Set<String> set) {
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i2 = 0;
        for (String str : set) {
            if (TextUtils.isEmpty(str) || !i.a(str)) {
                Logger.ee("TagAliasHelper", "Invalid tag : " + str);
            } else {
                linkedHashSet.add(str);
                i2++;
                if (i2 >= 1000) {
                    Logger.ww("TagAliasHelper", "The lenght of tags maybe more than 1000.");
                    return linkedHashSet;
                }
            }
        }
        return linkedHashSet;
    }

    private static JSONObject a(int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, CmcdData.Factory.OBJECT_TYPE_AUDIO_ONLY);
        jSONObject.put("op", b(i2));
        return jSONObject;
    }

    public static void a(Context context, int i2, int i3, long j2) {
        a(context, i2, i3, j2, -1);
    }

    public static void a(Context context, int i2, int i3, long j2, int i4) {
        try {
            if (i2 == 4) {
                a.a(context, i3, i4);
                return;
            }
            Intent intent = new Intent();
            intent.addCategory(context.getPackageName());
            intent.setPackage(context.getPackageName());
            if (i2 == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                intent.setAction("tag_alias_message");
                intent.setClass(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                int i5 = 1;
                if (i2 == 1) {
                    intent.putExtra("message_type", i5);
                } else {
                    i5 = 3;
                    if (i2 == 3) {
                        intent.putExtra("message_type", i5);
                    } else {
                        intent.putExtra("message_type", 2);
                    }
                }
            }
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, i3);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j2);
            cn.jpush.android.helper.a.a(context, intent);
        } catch (Throwable th) {
            Logger.ww("TagAliasHelper", "NotifyTagAliasError:" + th.getMessage());
        }
    }

    public static void a(Context context, int i2, long j2, String str) {
        int i3;
        Logger.dd("TagAliasHelper", "tagalias:" + str);
        if (str == null) {
            Logger.w("TagAliasHelper", "tagaliasRequest was null");
            return;
        }
        int i4 = 1;
        if (i2 == 0) {
            i3 = 10;
        } else {
            i3 = i2 == 1 ? 28 : 29;
        }
        int i5 = i3;
        if (i2 == 0) {
            i4 = 4;
        } else if (i2 != 1) {
            i4 = 2;
        }
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, i5, i4, j2, 20000L, cn.jpush.android.z.b.a(JCoreHelper.getAppKey(context), i5, str));
    }

    public static void a(Context context, long j2, int i2) {
        Logger.dd("TagAliasHelper", " protoType=" + i2);
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 40, 1, j2, 20000L, cn.jpush.android.z.b.a(i2));
    }

    public static void a(Context context, long j2, String str, int i2) {
        Logger.dd("TagAliasHelper", "pros:" + str + " protoType=" + i2);
        if (str != null) {
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 38, 0, j2, 20000L, cn.jpush.android.z.b.a(i2, str));
        } else {
            Logger.w("TagAliasHelper", "prosRequest was null");
        }
    }

    public static void a(Context context, Bundle bundle) {
        int i2;
        int i3;
        int i4;
        ArrayList<String> arrayList;
        int i5;
        String strA;
        long j2;
        String str;
        ArrayList<String> arrayList2;
        String string = bundle.getString("alias");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("tags");
        CallBackParams callBackParams = (CallBackParams) bundle.getSerializable("callback");
        long j3 = bundle.getLong("seq", 0L);
        try {
            i2 = Integer.parseInt(bundle.getString("proto_type"));
        } catch (Throwable th) {
            Logger.w("TagAliasHelper", "load tag/alias proto type failed - error:" + th);
            a(context, 0, JPushInterface.ErrorCode.UNKNOWN_ERROR, j3);
            i2 = 0;
        }
        try {
            i3 = Integer.parseInt(bundle.getString("action_type"));
        } catch (Throwable th2) {
            Logger.w("TagAliasHelper", "load tag/alias action type failed - error:" + th2);
            a(context, i2, JPushInterface.ErrorCode.UNKNOWN_ERROR, j3);
            i3 = 0;
        }
        if (i2 == 4 && cn.jpush.android.cache.a.b(context, 0)) {
            a.a(context, 1, i3);
            return;
        }
        if (cn.jpush.android.cache.a.e(context)) {
            a(context, i2, JPushInterface.ErrorCode.PUSH_STOPED, j3, i3);
            return;
        }
        int iA = a(System.currentTimeMillis());
        if (iA != 0) {
            Logger.w("TagAliasHelper", iA == 1 ? "set tags/alias too soon,over 10 times in 10s" : "set tags/alias failed,time shaft error，please try again");
            a(context, i2, iA == 1 ? JPushInterface.ErrorCode.INVOKE_TOO_SOON : JPushInterface.ErrorCode.INCORRECT_TIME, j3, i3);
            return;
        }
        if (c.a().a(context, i2, j3, i3)) {
            a(context, i2, JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j3, i3);
            return;
        }
        if (i2 == 0) {
            Logger.d("TagAliasHelper", "old tag/alias proto");
            strA = a(context, stringArrayList, string, j3);
            i4 = 2;
            arrayList = stringArrayList;
            i5 = i2;
        } else if (i2 == 1) {
            i4 = 2;
            arrayList = stringArrayList;
            i5 = i2;
            strA = a(context, stringArrayList, j3, i3, -1, -1);
        } else {
            i4 = 2;
            arrayList = stringArrayList;
            i5 = i2;
            if (i5 == 2) {
                strA = a(context, string, j3, i3);
            } else {
                strA = i5 == 3 ? a(context, callBackParams.pros, j3, i3) : null;
            }
        }
        Logger.d("TagAliasHelper", "onPushServiceTagAliasAction request=" + strA);
        if (strA == null || !(i5 == 1 || i5 == i4)) {
            j2 = j3;
            str = string;
            arrayList2 = arrayList;
        } else {
            if (!c.a().a(i5)) {
                int i6 = i5;
                StringBuilder sb = new StringBuilder();
                sb.append(i6 == 1 ? "tag" : "alias");
                sb.append(" is operatoring, please wait last operator complete");
                Logger.w("TagAliasHelper", sb.toString());
                a(context, i6, i6 == 1 ? JPushInterface.ErrorCode.ERROR_CODE_TAG_OPERATORING : JPushInterface.ErrorCode.ERROR_CODE_ALIAS_OPERATORING, j3);
                return;
            }
            j2 = j3;
            str = string;
            arrayList2 = arrayList;
            c.a().a(i5, i3, j2, arrayList2, str, null);
        }
        if (strA != null && i5 == 3) {
            if (!c.a().a(i5)) {
                Logger.w("TagAliasHelper", "pros is operatoring, please wait last operator complete");
                a(context, i5, JPushInterface.ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, j2);
                return;
            }
            c.a().a(i5, i3, j2, arrayList2, str, callBackParams.pros);
        }
        if (i5 == 4) {
            if (!c.a().a(i5)) {
                Logger.w("TagAliasHelper", "push status is operatoring, please wait last operator complete");
                a(context, i5, JPushInterface.ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, j2, i3);
                return;
            }
            c.a().a(i5, i3, j2, null, null, null);
        }
        if (i5 == 3) {
            a(context, j2, strA, callBackParams.action);
        } else if (i5 == 4) {
            a(context, j2, callBackParams.action);
        } else {
            a(context, i5, j2, strA);
        }
    }

    public static void a(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        int i2;
        long jA = f.a();
        if (callBackParams != null) {
            d.a().a(context, Long.valueOf(jA), callBackParams);
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (callBackParams != null && callBackParams.protoType == 0) {
            d.a().a(context);
        }
        Bundle bundle = new Bundle();
        bundle.putString("alias", str);
        bundle.putStringArrayList("tags", set != null ? new ArrayList<>(set) : null);
        if (callBackParams != null && (((i2 = callBackParams.protoType) == 3 && callBackParams.pros != null) || i2 == 4)) {
            bundle.putSerializable("callback", callBackParams);
        }
        bundle.putLong("seq", jA);
        StringBuilder sb = new StringBuilder();
        sb.append(callBackParams != null ? callBackParams.protoType : 0);
        sb.append("");
        bundle.putString("proto_type", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(callBackParams != null ? callBackParams.action : 0);
        sb2.append("");
        bundle.putString("action_type", sb2.toString());
        Logger.d("TagAliasHelper", "setAliasAndTags bundle=" + bundle);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "tagalis", bundle);
    }

    private static boolean a(int i2, int i3) {
        return i2 == 1 && (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 6);
    }

    private static boolean a(Context context, int i2, String str, long j2) {
        int iB = i.b(str);
        if (iB == 0) {
            return true;
        }
        Logger.dd("TagAliasHelper", "Invalid alias: " + str + ", will not set alias this time.");
        a(context, i2, iB, j2);
        return false;
    }

    private static boolean a(Context context, int i2, Set<String> set, long j2) {
        int iA = i.a(set);
        if (iA == 0) {
            return true;
        }
        Logger.dd("TagAliasHelper", "Invalid tags, will not set tags this time.");
        a(context, i2, iA, j2);
        return false;
    }

    private static boolean a(String str, boolean z) {
        int length = !TextUtils.isEmpty(str) ? str.getBytes().length : 0;
        Logger.v("TagAliasHelper", "tags length:" + length);
        if (z) {
            if (length > 5000) {
                return false;
            }
        } else if (length > 7000) {
            return false;
        }
        return true;
    }
}
