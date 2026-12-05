package cn.jpush.android.ab;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import cn.jpush.android.ad.k;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.TagAliasCallback;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static volatile d a;
    private static final Object d = new Object();
    private TagAliasReceiver b;
    private ConcurrentHashMap<Long, CallBackParams> c = new ConcurrentHashMap<>();
    private AtomicBoolean e = new AtomicBoolean(false);

    private d() {
    }

    public static d a() {
        if (a == null) {
            synchronized (d) {
                try {
                    if (a == null) {
                        a = new d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void c(Context context) {
        ConcurrentHashMap<Long, CallBackParams> concurrentHashMap = this.c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        ArrayList<Long> arrayList = new ArrayList();
        for (Map.Entry<Long, CallBackParams> entry : this.c.entrySet()) {
            if (entry.getValue().isTimeOut(20000L)) {
                arrayList.add(entry.getKey());
            }
        }
        for (Long l : arrayList) {
            Logger.w("TagAliasOperator", "cleanTimeOutCallback timeout rid:" + l);
            a(context, JPushInterface.ErrorCode.TIMEOUT, l.longValue());
        }
    }

    public ConcurrentHashMap<Long, CallBackParams> b() {
        return this.c;
    }

    public CallBackParams a(long j2) {
        return this.c.get(Long.valueOf(j2));
    }

    public void b(long j2) {
        this.c.remove(Long.valueOf(j2));
    }

    public JPushMessage a(Context context, Intent intent) {
        String str;
        long longExtra = intent.getLongExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, -1L);
        boolean booleanExtra = false;
        int intExtra = intent.getIntExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, 0);
        Logger.v("TagAliasOperator", "parseTagAliasResponse2JPushMessage, errorCode:" + intExtra + " rid:" + longExtra);
        CallBackParams callBackParamsA = a(longExtra);
        if (callBackParamsA == null) {
            Logger.w("TagAliasOperator", "tagalias callback is null; rid=" + longExtra);
            return null;
        }
        a().b(longExtra);
        if (intExtra == 0) {
            try {
                int i2 = callBackParamsA.action;
                if (i2 == 5) {
                    int i3 = callBackParamsA.protoType;
                    if (i3 == 1) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tags");
                        if (stringArrayListExtra != null) {
                            callBackParamsA.tags = new HashSet(stringArrayListExtra);
                            str = "all tags was loaded, value:" + callBackParamsA.tags;
                            Logger.d("TagAliasOperator", str);
                        }
                    } else if (i3 == 2) {
                        callBackParamsA.alias = intent.getStringExtra("alias");
                        str = "alias was loaded, value:" + callBackParamsA.tags;
                        Logger.d("TagAliasOperator", str);
                    }
                } else if (i2 == 6) {
                    booleanExtra = intent.getBooleanExtra("validated", false);
                }
            } catch (Throwable th) {
                Logger.d("TagAliasOperator", "get tag or alias failed - error:" + th);
            }
        }
        JPushMessage jPushMessage = new JPushMessage();
        jPushMessage.setProtoType(callBackParamsA.protoType);
        jPushMessage.setAction(callBackParamsA.action);
        jPushMessage.setErrorCode(intExtra);
        jPushMessage.setSequence(callBackParamsA.sequence);
        int i4 = callBackParamsA.protoType;
        if (i4 == 1) {
            if (callBackParamsA.action == 6) {
                jPushMessage.setCheckTag(a(callBackParamsA));
                jPushMessage.setTagCheckStateResult(booleanExtra);
                jPushMessage.setTagCheckOperator(true);
            } else {
                jPushMessage.setTags(callBackParamsA.tags);
            }
        } else if (i4 == 3) {
            try {
                String stringExtra = intent.getStringExtra("message_des");
                if (TextUtils.isEmpty(stringExtra)) {
                    jPushMessage.setPros(callBackParamsA.pros);
                } else {
                    HashMap map = new HashMap();
                    JSONObject jSONObject = new JSONObject(stringExtra);
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        map.put(next, jSONObject.get(next));
                    }
                    jPushMessage.setPros(map);
                }
            } catch (Throwable th2) {
                Logger.d("TagAliasOperator", "pros des  failed - error:" + th2);
                jPushMessage.setPros(callBackParamsA.pros);
            }
        } else {
            jPushMessage.setAlias(callBackParamsA.alias);
        }
        return jPushMessage;
    }

    public synchronized void b(Context context) {
        String str;
        String str2;
        ConcurrentHashMap<Long, CallBackParams> concurrentHashMap;
        String str3;
        String str4;
        c(context);
        if (this.e.get() && (concurrentHashMap = this.c) != null && concurrentHashMap.isEmpty()) {
            try {
                TagAliasReceiver tagAliasReceiver = this.b;
                if (tagAliasReceiver != null) {
                    context.unregisterReceiver(tagAliasReceiver);
                    this.b = null;
                }
            } catch (IllegalArgumentException e) {
                e = e;
                str3 = "TagAliasOperator";
                str4 = "Receiver not registered, cannot call unregisterReceiver";
                Logger.ww(str3, str4, e);
            } catch (Exception e2) {
                e = e2;
                str3 = "TagAliasOperator";
                str4 = "other exception";
                Logger.ww(str3, str4, e);
            }
            this.e.set(false);
            str = "TagAliasOperator";
            str2 = "unRegister tag alias callback";
        } else {
            str = "TagAliasOperator";
            str2 = "tagAliasCallbacks is not empty";
        }
        Logger.v(str, str2);
    }

    private String a(CallBackParams callBackParams) {
        if (callBackParams == null) {
            Logger.w("TagAliasOperator", "callBack was null");
            return null;
        }
        try {
            Set<String> set = callBackParams.tags;
            if (set != null && set.size() > 0) {
                return (String) callBackParams.tags.toArray()[0];
            }
        } catch (Throwable th) {
            Logger.d("TagAliasOperator", "get origin check tag failed, error:" + th);
        }
        return null;
    }

    public synchronized void a(Context context) {
        try {
            if (this.e.get()) {
                Logger.d("TagAliasOperator", "tag alias callback register is called");
            } else {
                try {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addCategory(context.getPackageName());
                    intentFilter.addAction(TagAliasReceiver.ACTION_TAG_ALIAS_TIMEOUT);
                    intentFilter.addAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
                    if (this.b == null) {
                        this.b = new TagAliasReceiver();
                    }
                    k.a(context, this.b, intentFilter, context.getPackageName() + ".permission.JPUSH_MESSAGE", null);
                    this.e.set(true);
                } catch (Exception e) {
                    Logger.e("TagAliasOperator", "setTagAndAlias e:" + e.getMessage());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(Context context, int i2, long j2) {
        String str;
        if (i2 == JPushInterface.ErrorCode.TIMEOUT) {
            str = "action - onTimeout rid:" + j2;
        } else {
            str = "action - on send data over limit";
        }
        Logger.v("TagAliasOperator", str);
        CallBackParams callBackParamsA = a(j2);
        if (callBackParamsA != null) {
            b(j2);
            a(context, callBackParamsA, i2, false);
        } else {
            Logger.w("TagAliasOperator", "tagalias callback is null; rid=" + j2);
        }
    }

    private void a(Context context, int i2, long j2, Intent intent) {
        String str;
        Logger.v("TagAliasOperator", "SetAliasAndTags finish : errorCode:" + i2 + " rid:" + j2);
        CallBackParams callBackParamsA = a(j2);
        if (callBackParamsA == null) {
            Logger.w("TagAliasOperator", "tagalias callback is null; rid=" + j2);
            return;
        }
        a().b(j2);
        boolean booleanExtra = false;
        if (intent != null) {
            try {
                int i3 = callBackParamsA.action;
                if (i3 == 5) {
                    int i4 = callBackParamsA.protoType;
                    if (i4 == 1) {
                        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("tags");
                        if (stringArrayListExtra != null) {
                            callBackParamsA.tags = new HashSet(stringArrayListExtra);
                            str = "all tags was loaded, value:" + callBackParamsA.tags;
                            Logger.d("TagAliasOperator", str);
                        }
                    } else if (i4 == 2) {
                        callBackParamsA.alias = intent.getStringExtra("alias");
                        str = "alias was loaded, value:" + callBackParamsA.tags;
                        Logger.d("TagAliasOperator", str);
                    }
                } else if (i3 == 6) {
                    booleanExtra = intent.getBooleanExtra("validated", false);
                }
            } catch (Throwable th) {
                Logger.d("TagAliasOperator", "get tag or alias failed - error:" + th);
            }
        }
        a(context, callBackParamsA, i2, booleanExtra);
    }

    public void a(Context context, long j2, int i2, Intent intent) {
        Logger.v("TagAliasOperator", "action - onTagAliasResponse rid:" + j2 + " tagAliasCallbacks :" + a().b());
        if (TagAliasReceiver.ACTION_TAG_ALIAS_TIMEOUT.equals(intent.getAction())) {
            a(context, i2, j2);
        } else {
            a(context, i2, j2, intent);
        }
        b(context);
    }

    private void a(Context context, CallBackParams callBackParams, int i2, boolean z) {
        Logger.d("TagAliasOperator", "action - invokeUserCallback, errorCode:" + i2 + ",callBack:" + callBackParams);
        if (callBackParams.protoType != 0) {
            Logger.w("TagAliasOperator", "new proto type do not call user callback");
            return;
        }
        TagAliasCallback tagAliasCallback = callBackParams.tagAliasCallBack;
        if (tagAliasCallback != null) {
            tagAliasCallback.gotResult(i2, callBackParams.alias, callBackParams.tags);
        }
    }

    public void a(Context context, Long l, CallBackParams callBackParams) {
        c(context);
        this.c.put(l, callBackParams);
    }
}
