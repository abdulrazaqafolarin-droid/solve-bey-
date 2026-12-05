package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.ad.i;
import cn.jpush.android.api.InAppSlotParams;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private static ConcurrentLinkedQueue<Long> a = new ConcurrentLinkedQueue<>();
    private static final Object c = new Object();
    private static d d;
    private ConcurrentHashMap<Long, a> b = new ConcurrentHashMap<>();

    public class a {
        public int a;
        public String b;

        public a(int i2, String str) {
            this.a = i2;
            this.b = str;
        }

        public String toString() {
            return "MobileBean{sequence=" + this.a + ", mobileNumber='" + this.b + "'}";
        }
    }

    private static int a(long j2) {
        if (a.size() >= 3) {
            long jLongValue = j2 - a.element().longValue();
            if (jLongValue < 0) {
                a.clear();
                return 2;
            }
            if (jLongValue <= 10000) {
                return 1;
            }
            while (a.size() >= 3) {
                a.poll();
            }
        }
        a.offer(Long.valueOf(j2));
        return 0;
    }

    public JPushMessage a(Context context, Intent intent) {
        JPushMessage jPushMessage;
        Object th;
        if (intent == null) {
            return null;
        }
        try {
            int intExtra = intent.getIntExtra(InAppSlotParams.SLOT_KEY.SEQ, -1);
            int intExtra2 = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -1);
            String stringExtra = intent.getStringExtra("mobile");
            jPushMessage = new JPushMessage();
            try {
                jPushMessage.setSequence(intExtra);
                jPushMessage.setErrorCode(intExtra2);
                jPushMessage.setMobileNumber(stringExtra);
            } catch (Throwable th2) {
                th = th2;
                Logger.w("MobileNumberHelper", "parese mobile number response to JPushMessage failed, error:" + th);
            }
        } catch (Throwable th3) {
            jPushMessage = null;
            th = th3;
        }
        return jPushMessage;
    }

    public static synchronized d a() {
        try {
            if (d == null) {
                synchronized (c) {
                    try {
                        if (d == null) {
                            d = new d();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return d;
    }

    public void a(Context context, int i2, int i3, String str) {
        try {
            Logger.d("MobileNumberHelper", "Action - onResult,sequence:" + i2 + ",code:" + i3 + ",mobileNumber:" + str);
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            Intent intent = new Intent();
            if (TextUtils.isEmpty(messageReceiverClass)) {
                Logger.d("MobileNumberHelper", "not found messageReceiver");
            } else {
                intent = new Intent(context, Class.forName(messageReceiverClass));
                intent.setAction("mobile_result");
                intent.putExtra(InAppSlotParams.SLOT_KEY.SEQ, i2);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i3);
                intent.putExtra("mobile", str);
            }
            cn.jpush.android.helper.a.a(context, intent);
        } catch (Throwable th) {
            Logger.ww("MobileNumberHelper", "onResult error:" + th);
        }
    }

    public void a(Context context, int i2, String str) {
        Logger.dd("MobileNumberHelper", "action - setMobileNubmer, sequence:" + i2 + ",mobileNumber:" + str);
        Bundle bundle = new Bundle();
        bundle.putInt(InAppSlotParams.SLOT_KEY.SEQ, i2);
        bundle.putString("mobile", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "set_mobile", bundle);
    }

    public void a(Context context, long j2, int i2) {
        if (this.b.size() != 0) {
            a aVarRemove = this.b.remove(Long.valueOf(j2));
            Logger.d("MobileNumberHelper", "mobileBean:" + aVarRemove);
            if (aVarRemove == null) {
                Logger.d("MobileNumberHelper", "#unexcepted, do not find mobile number request cache");
                return;
            }
            if (i2 == 0) {
                cn.jpush.android.cache.a.a(context, aVarRemove.b);
            } else if (i2 == 11) {
                i2 = JPushInterface.ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
            } else if (i2 == 10) {
                i2 = JPushInterface.ErrorCode.ERROR_CODE_INVALID_MOBILENUMBER;
            }
            a(context, aVarRemove.a, i2, aVarRemove.b);
        }
    }

    public void a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.ww("MobileNumberHelper", "[setMobileNum] bundle is bull");
            return;
        }
        int i2 = bundle.getInt(InAppSlotParams.SLOT_KEY.SEQ, 0);
        String string = bundle.getString("mobile");
        String strF = cn.jpush.android.cache.a.f(context);
        Logger.dd("MobileNumberHelper", "action:setMobileNum sequence:" + i2 + ",mobileNumber:" + string + ",lastMobileNumber:" + strF);
        if (strF != null && TextUtils.equals(string, strF)) {
            Logger.dd("MobileNumberHelper", "already set this mobile number");
            a(context, i2, JPushInterface.ErrorCode.SUCCESS, string);
            return;
        }
        if (cn.jpush.android.cache.a.b(context) == 1) {
            a(context, i2, JPushInterface.ErrorCode.PUSH_STOPED, string);
            return;
        }
        if (strF != null) {
            cn.jpush.android.cache.a.a(context, (String) null);
        }
        int iA = a(System.currentTimeMillis());
        if (iA != 0) {
            Logger.w("MobileNumberHelper", iA == 1 ? "set mobile number too soon,over 3 times in 10s" : "set mobile number failed,time shaft error，please try again");
            a(context, i2, iA == 1 ? JPushInterface.ErrorCode.INVOKE_TOO_SOON : JPushInterface.ErrorCode.INCORRECT_TIME, string);
            return;
        }
        int iC = i.c(string);
        if (iC == 0) {
            byte[] bArrA = cn.jpush.android.z.b.a(string);
            long jA = f.a();
            this.b.put(Long.valueOf(jA), new a(i2, string));
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 26, 1, jA, 0L, bArrA);
            return;
        }
        Logger.dd("MobileNumberHelper", "Invalid mobile number: " + string + ", will not set mobile number this time.");
        a(context, i2, iC, string);
    }
}
