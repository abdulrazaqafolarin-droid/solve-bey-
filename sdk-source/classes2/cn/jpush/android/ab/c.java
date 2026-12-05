package cn.jpush.android.ab;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class c {
    private static volatile c a;
    private static final Object b = new Object();
    private ConcurrentHashMap<Long, a> c = new ConcurrentHashMap<>();

    public class a {
        public int a;
        public int b;
        public long c;
        public ArrayList<String> d;
        public Map<String, Object> e;
        public String f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f318g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f319h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f320i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f321j;

        public a(int i2, int i3, long j2, ArrayList<String> arrayList, Map<String, Object> map, String str) {
            this.f321j = 0;
            this.a = i2;
            this.b = i3;
            this.c = j2;
            this.d = arrayList;
            if (i2 == 1 && arrayList == null) {
                this.d = new ArrayList<>();
            }
            this.e = map;
            if (i2 == 3 && map == null) {
                this.e = new HashMap();
            }
            this.f = str;
            this.f321j = 1;
        }

        public String toString() {
            return "TagAliasCacheBean{protoType=" + this.a + ", actionType=" + this.b + ", seqID=" + this.c + ", tags=" + this.d + ", pros=" + this.e + ", alias='" + this.f + "', totalPage=" + this.f318g + ", currPage=" + this.f319h + ", retryCount=" + this.f320i + '}';
        }
    }

    private boolean b(Context context, a aVar) {
        String strA;
        String str;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onSendAgain, tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "onSendAgain - tagAliasCacheNode was null");
            return false;
        }
        int i2 = aVar.a;
        if (i2 == 1) {
            strA = b.a(context, aVar.d, aVar.c, aVar.b, aVar.f318g, aVar.f319h);
        } else if (i2 == 2) {
            strA = b.a(context, aVar.f, aVar.c, i2);
        } else if (i2 == 3) {
            strA = b.a(context, (Map<String, Object>) null, aVar.c, aVar.b);
        } else {
            if (i2 != 4) {
                Logger.d("TagAliasNewProtoRetryHelper", "unsupport proto type");
                return false;
            }
            strA = "PROTO_TYPE_PUSH_STATUS";
        }
        if (strA == null) {
            return false;
        }
        if (aVar.f320i > 200) {
            this.c.remove(Long.valueOf(aVar.c));
            b.a(context, aVar.a, JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY, aVar.c, aVar.b);
            str = "same tag/alias request times greate than 200";
        } else {
            int i3 = aVar.a;
            if (i3 == 3) {
                b.a(context, aVar.c, strA, aVar.b);
            } else if (i3 == 4) {
                b.a(context, aVar.c, aVar.b);
            } else {
                b.a(context, i3, aVar.c, strA);
            }
            aVar.f320i++;
            this.c.put(Long.valueOf(aVar.c), aVar);
            str = "send request success";
        }
        Logger.d("TagAliasNewProtoRetryHelper", str);
        return true;
    }

    public int a(int i2, int i3) {
        if (i2 == 0) {
            return i3;
        }
        if (i3 == 17) {
            try {
                return JPushInterface.ErrorCode.ERROR_CODE_ALIAS_LIMIT;
            } catch (Throwable unused) {
                return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
            }
        }
        if (i3 == 100) {
            return JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE;
        }
        if (i3 == 1013) {
            return JPushInterface.ErrorCode.ERROR_CODE_APPKEY_NOT_AUTH_TO_SET_PROPERTY;
        }
        if (i3 == 1014) {
            return JPushInterface.ErrorCode.ERROR_CODE_PROPERTY_ERROR;
        }
        switch (i3) {
            case 1:
            case 2:
                return JPushInterface.ErrorCode.ERROR_CODE_TOO_BUSY;
            case 3:
                return JPushInterface.ErrorCode.ERROR_CODE_BLACKLIST;
            case 4:
                return JPushInterface.ErrorCode.ERROR_CODE_INVALIDUSER;
            case 5:
                return JPushInterface.ErrorCode.ERROR_CODE_INVALIDREQ;
            case 6:
                return JPushInterface.ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
            case 7:
            case 8:
                return JPushInterface.ErrorCode.ERROR_CODE_GET_FAILED;
            case 9:
                return JPushInterface.ErrorCode.ERROR_CODE_TOO_MANY_TAGS;
            default:
                return i3;
        }
    }

    public int a(long j2) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasTimeOut :" + j2);
        a aVarRemove = this.c.remove(Long.valueOf(j2));
        Logger.d("TagAliasNewProtoRetryHelper", "onTagAliasTimeOut,removed cachenode:" + aVarRemove);
        if (aVarRemove != null) {
            return aVarRemove.a;
        }
        return 0;
    }

    public Intent a(Context context, long j2, int i2, Intent intent) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onProsResponse, seqID:" + j2 + ",errorCode:" + i2 + ",intent:" + intent);
        a aVar = this.c.get(Long.valueOf(j2));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j2));
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        }
        if (a(context, i2, aVar)) {
            Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
            return null;
        }
        if (i2 != 0) {
            int iA = a(aVar.a, i2);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, iA);
            Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + iA);
        }
        return intent;
    }

    public Intent a(Context context, long j2, int i2, JSONObject jSONObject, Intent intent) {
        String str;
        String str2;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, seqID:" + j2 + ",errorCode:" + i2 + ",intent:" + intent);
        a aVar = this.c.get(Long.valueOf(j2));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j2));
        if (jSONObject == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "responseJson was null");
            return intent;
        }
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        }
        if (!a(context, i2, aVar)) {
            if (i2 != 0) {
                if (i2 == 100) {
                    long jOptLong = jSONObject.optLong("wait", -1L);
                    Logger.ww("TagAliasNewProtoRetryHelper", "set tag/alias action will freeze " + jOptLong + " seconds");
                    if (jOptLong > 0) {
                        cn.jpush.android.cache.a.a(context, jOptLong);
                    }
                }
                int iA = a(aVar.a, i2);
                intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, iA);
                Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + iA);
                return intent;
            }
            aVar.f320i = 0;
            if (aVar.b == 5) {
                aVar.f318g = jSONObject.optInt("total", -1);
                aVar.f319h = jSONObject.optInt("curr", -1);
                a(jSONObject, aVar);
            }
            if (a(context, aVar)) {
                aVar.f319h++;
                Logger.d("TagAliasNewProtoRetryHelper", "load next page, currpage:" + aVar.f319h + ",totalPage:" + aVar.f318g);
                if (a(context, aVar.a, aVar.c, aVar.b)) {
                    return null;
                }
                str2 = b(context, aVar) ? "get next page request was sended" : "retry action was sended";
            }
            int i3 = aVar.b;
            if (i3 == 5) {
                int i4 = aVar.a;
                if (i4 == 1) {
                    if (aVar.d.size() > 0) {
                        intent.putStringArrayListExtra("tags", aVar.d);
                    }
                } else if (i4 == 2 && (str = aVar.f) != null) {
                    intent.putExtra("alias", str);
                }
            } else if (i3 == 6) {
                if (aVar.a == 1) {
                    intent.putExtra("validated", jSONObject.optBoolean("validated", false));
                } else {
                    Logger.w("TagAliasNewProtoRetryHelper", "unsupport  proto type");
                }
            }
            return intent;
        }
        Logger.d("TagAliasNewProtoRetryHelper", str2);
        return null;
    }

    public a a(Context context, long j2, int i2) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onPushStatusResponse, seqID:" + j2 + ",errorCode:" + i2);
        a aVar = this.c.get(Long.valueOf(j2));
        StringBuilder sb = new StringBuilder();
        sb.append("tagAliasCacheNode:");
        sb.append(aVar);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j2));
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return aVar;
        }
        if (!a(context, i2, aVar)) {
            return aVar;
        }
        Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
        return null;
    }

    private a a(JSONObject jSONObject, a aVar) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onUpdateCacheNode,responseJson:" + jSONObject + ",tagAliasCacheNode:" + aVar);
        if (aVar == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return null;
        }
        if (TextUtils.equals(jSONObject.optString("op"), "get")) {
            if (aVar.a == 1) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tags");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i2));
                        }
                        if (arrayList.size() > 0) {
                            aVar.d.addAll(arrayList);
                        }
                    }
                } catch (Throwable th) {
                    Logger.e("TagAliasNewProtoRetryHelper", "parse tag list failed - error:" + th);
                }
            } else {
                String strOptString = jSONObject.optString("alias");
                if (strOptString != null) {
                    aVar.f = strOptString;
                }
            }
        }
        return aVar;
    }

    public static c a() {
        if (a == null) {
            synchronized (b) {
                try {
                    if (a == null) {
                        a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void a(int i2, int i3, long j2, ArrayList<String> arrayList, String str, Map<String, Object> map) {
        a aVar = new a(i2, i3, j2, arrayList, map, str);
        Logger.d("TagAliasNewProtoRetryHelper", "action - createNewCacheNode, tagAliasCacheNode:" + aVar);
        this.c.put(Long.valueOf(j2), aVar);
    }

    public void a(Context context) {
        try {
            ConcurrentHashMap<Long, a> concurrentHashMap = this.c;
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                return;
            }
            Iterator<Map.Entry<Long, a>> it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                b(context, it.next().getValue());
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i2) {
        ConcurrentHashMap<Long, a> concurrentHashMap = this.c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<Long, a>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            a value = it.next().getValue();
            if (value != null && value.a == i2) {
                return false;
            }
        }
        return true;
    }

    public boolean a(Context context, int i2, long j2, int i3) {
        if ((i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) || !cn.jpush.android.cache.a.k(context)) {
            return false;
        }
        Logger.w("TagAliasNewProtoRetryHelper", "tag/alias action was freezed");
        b.a(context, i2, JPushInterface.ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j2, i3);
        return true;
    }

    private boolean a(Context context, int i2, a aVar) {
        int i3;
        Logger.d("TagAliasNewProtoRetryHelper", "action - CheckAndSendAgain, errorCode:" + i2 + ",tagAliasCacheNode:" + aVar);
        if (i2 != 1 || (i3 = aVar.f320i) != 0) {
            return false;
        }
        aVar.f320i = i3 + 1;
        if (a(context, aVar.a, aVar.c, aVar.b)) {
            return true;
        }
        return b(context, aVar);
    }

    private boolean a(Context context, a aVar) {
        String str;
        if (aVar == null) {
            str = "tagAlias cache was null";
        } else {
            Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, tagAliasCacheNode:" + aVar);
            if (aVar.f319h < aVar.f318g) {
                return true;
            }
            str = "all tags info was loaded";
        }
        Logger.d("TagAliasNewProtoRetryHelper", str);
        return false;
    }
}
