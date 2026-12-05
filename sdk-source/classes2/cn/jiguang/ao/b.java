package cn.jiguang.ao;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import cn.jiguang.ar.c;
import cn.jiguang.ar.d;
import cn.jiguang.ar.u;
import cn.jiguang.e.g;
import cn.jiguang.e.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.r.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private static String c = "SubSDKAPiManager";
    private static ConcurrentHashMap<Integer, Object> d = new ConcurrentHashMap<>();
    private Context a;
    private volatile boolean b;

    public static final class a {
        private static final b a = new b();
    }

    private b() {
        Context contextA = a((Context) null);
        if (contextA != null) {
            this.b = ((Boolean) l.a(contextA, g.M())).booleanValue();
        }
    }

    private Context a(Context context) {
        Context contextA = context != null ? d.a(context) : null;
        if (contextA == null) {
            contextA = this.a;
        }
        if (contextA == null) {
            contextA = d.a();
        }
        if (contextA != null) {
            this.a = contextA;
        }
        return contextA;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x019a  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:137:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:140:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:155:0x0219  */
    /* JADX WARN: Code duplicated, block: B:160:0x0228  */
    /* JADX WARN: Code duplicated, block: B:168:0x0241  */
    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[PHI: r8
  0x0057: PHI (r8v10 java.lang.String) = 
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v4 java.lang.String)
  (r8v0 java.lang.String)
 binds: [B:577:0x07e1, B:579:0x07e4, B:581:0x07ea, B:583:0x07f6, B:585:0x0800, B:589:0x0057, B:18:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:396:0x058a  */
    /* JADX WARN: Code duplicated, block: B:401:0x0599  */
    /* JADX WARN: Code duplicated, block: B:424:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:429:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:472:0x068c  */
    /* JADX WARN: Code duplicated, block: B:474:0x0692 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:478:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:480:0x06a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:484:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:486:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:489:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:491:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:498:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:500:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:507:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:509:0x0702  */
    /* JADX WARN: Code duplicated, block: B:516:0x0718  */
    /* JADX WARN: Code duplicated, block: B:518:0x071e  */
    /* JADX WARN: Code duplicated, block: B:520:0x0721  */
    /* JADX WARN: Code duplicated, block: B:523:0x072c  */
    /* JADX WARN: Code duplicated, block: B:526:0x0733 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:530:0x0743  */
    /* JADX WARN: Code duplicated, block: B:532:0x0749 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:536:0x0759  */
    /* JADX WARN: Code duplicated, block: B:538:0x075f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:542:0x076d  */
    /* JADX WARN: Code duplicated, block: B:544:0x0773 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:548:0x0783  */
    /* JADX WARN: Code duplicated, block: B:550:0x0789 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:554:0x0799  */
    /* JADX WARN: Code duplicated, block: B:556:0x079f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:560:0x07af  */
    /* JADX WARN: Code duplicated, block: B:562:0x07b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:568:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:571:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:573:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:576:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:578:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:562:0x07b5
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private java.lang.String b(java.lang.String r20, int r21, java.lang.String r22, android.os.Bundle r23, java.lang.Object... r24) {
        /*
            Method dump skipped, instruction units count: 2060
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.ao.b.b(java.lang.String, int, java.lang.String, android.os.Bundle, java.lang.Object[]):java.lang.String");
    }

    public static b a() {
        return a.a;
    }

    public void b() {
        try {
            final Context contextA = a((Context) null);
            if (contextA == null) {
                f.c(c, "send skip, context is null");
                return;
            }
            this.b = ((Boolean) l.a(contextA, g.M())).booleanValue();
            Boolean bool = (Boolean) l.a(contextA, g.Z());
            f.c(c, "send mHadReport=" + this.b);
            f.c(c, "send SubApiSwitch=" + bool);
            if (!this.b && bool.booleanValue()) {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    b(contextA);
                } else {
                    cn.jiguang.aq.d.a("NORMAL_TASK", new Runnable() { // from class: cn.jiguang.ao.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.b(contextA);
                        }
                    }, false);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private String a(String str) {
        if ("init".equals(str)) {
            return "0";
        }
        if ("setSmartPushEnable".equals(str)) {
            return "1";
        }
        if ("setLinkMergeEnable".equals(str)) {
            return WakedResultReceiver.WAKE_TYPE_KEY;
        }
        if ("setGeofenceEnable".equals(str)) {
            return "3";
        }
        if ("setCollectControl".equals(str)) {
            return "4";
        }
        if ("setNotificationCallBackEnable".equals(str)) {
            return "5";
        }
        if ("resumePush".equals(str)) {
            return "6";
        }
        if ("stopPush".equals(str)) {
            return "7";
        }
        if ("isPushStopped".equals(str)) {
            return "8";
        }
        if ("setChannel".equals(str)) {
            return "9";
        }
        if ("setPushTime".equals(str)) {
            return "10";
        }
        if ("setSilenceTime".equals(str)) {
            return "11";
        }
        if ("getRegistrationID".equals(str)) {
            return "12";
        }
        if ("JPushActivityLifeCallBack".equals(str)) {
            return "13";
        }
        if ("getUdid".equals(str)) {
            return "14";
        }
        if ("JCoreInterface.setWakeEnable".equals(str)) {
            return "15";
        }
        if ("JCollectionAuth.setAuth".equals(str)) {
            return "16";
        }
        if ("JCollectionAuth.enableAutoWakeup".equals(str)) {
            return "17";
        }
        if ("JCollectionAuth.enableAppTerminate".equals(str)) {
            return "18";
        }
        if ("setLatestNotificationNumber".equals(str)) {
            return "19";
        }
        if ("clearAllNotifications".equals(str)) {
            return "20";
        }
        if ("clearNotificationById".equals(str)) {
            return "21";
        }
        if ("setDefaultPushNotificationBuilder".equals(str)) {
            return "22";
        }
        if ("setPushNotificationBuilder".equals(str)) {
            return "23";
        }
        if ("setProperties".equals(str)) {
            return "24";
        }
        if ("deleteProperties".equals(str)) {
            return "25";
        }
        if ("cleanProperties".equals(str)) {
            return "26";
        }
        if ("setTags".equals(str)) {
            return "27";
        }
        if ("addTags".equals(str)) {
            return "28";
        }
        if ("deleteTags".equals(str)) {
            return "29";
        }
        if ("cleanTags".equals(str)) {
            return "30";
        }
        if ("getAllTags".equals(str)) {
            return "31";
        }
        if ("checkTagBindState".equals(str)) {
            return "32";
        }
        if ("setAlias".equals(str)) {
            return "33";
        }
        if ("deleteAlias".equals(str)) {
            return "34";
        }
        if ("getAlias".equals(str)) {
            return "35";
        }
        if ("setMobileNumber".equals(str)) {
            return "36";
        }
        if ("reportNotificationOpened".equals(str)) {
            return "37";
        }
        if ("reportMessageOpened".equals(str)) {
            return "38";
        }
        if ("getConnectionState".equals(str)) {
            return "39";
        }
        if ("onResume".equals(str)) {
            return "40";
        }
        if ("onPause".equals(str)) {
            return "41";
        }
        if ("onFragmentResume".equals(str)) {
            return RoomMasterTable.DEFAULT_ID;
        }
        if ("onFragmentPause".equals(str)) {
            return "43";
        }
        if ("onKillProcess".equals(str)) {
            return "44";
        }
        if ("initCrashHandler".equals(str)) {
            return "45";
        }
        if ("stopCrashHandler".equals(str)) {
            return "46";
        }
        if ("addLocalNotification".equals(str)) {
            return "47";
        }
        if ("removeLocalNotification".equals(str)) {
            return "48";
        }
        if ("clearLocalNotifications".equals(str)) {
            return "49";
        }
        if ("setDefaultNotifactionNumber".equals(str)) {
            return "50";
        }
        if ("setGeofenceInterval".equals(str)) {
            return "51";
        }
        if ("setMaxGeofenceNumber".equals(str)) {
            return "52";
        }
        if ("deleteGeofence".equals(str)) {
            return "53";
        }
        if ("setBadgeNumber".equals(str)) {
            return "54";
        }
        if ("isNotificationEnabled".equals(str)) {
            return "55";
        }
        if ("setLbsEnable".equals(str)) {
            return "56";
        }
        if ("goToAppNotificationSettings".equals(str)) {
            return "57";
        }
        if ("reportWakedData".equals(str)) {
            return "58";
        }
        if ("pullInAppMessageWithType".equals(str)) {
            return "59";
        }
        if ("pullInAppMessageWithPosition".equals(str)) {
            return "60";
        }
        if ("pullInAppMessageWithParams".equals(str)) {
            return "61";
        }
        if ("pullInAppMessage".equals(str)) {
            return "62";
        }
        if ("triggerInAppMsgByEvent".equals(str)) {
            return "63";
        }
        if ("si".equals(str)) {
            return "64";
        }
        if ("checkSupportVasMessage".equals(str)) {
            return "65";
        }
        if ("setHbPeriodEnable".equals(str)) {
            return "66";
        }
        if ("setThirdToken".equals(str)) {
            return "67";
        }
        if ("setThirdPushEnable".equals(str)) {
            return "68";
        }
        if ("setAliasAndTags_setAlias_setTags".equals(str)) {
            return "69";
        }
        if ("normalExecutor".equals(str)) {
            return "70";
        }
        return "futureExecutor".equals(str) ? "71" : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Context context) {
        try {
            Context contextA = a(context);
            if (contextA == null) {
                f.c(c, "send data skip, context is null");
                return;
            }
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(d);
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            ArrayList<JSONArray> arrayListA = a(jSONArray);
            if (arrayListA != null && !arrayListA.isEmpty()) {
                int size = arrayListA.size();
                int i2 = 0;
                while (i2 < size) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = arrayListA.get(i2);
                    JSONObject jSONObject2 = new JSONObject();
                    new JSONObject().put("api", jSONArray2);
                    jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, "5");
                    jSONObject2.put(JThirdPlatFormInterface.KEY_EXTRA, jSONArray2);
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(System.currentTimeMillis());
                    jSONObject2.put("exception_time", jSONArray3);
                    jSONObject2.put("result", "0_1");
                    JSONArray jSONArray4 = new JSONArray();
                    jSONArray4.put(jSONObject2);
                    i2++;
                    jSONObject.put("slice_index", i2);
                    jSONObject.put("slice_count", size);
                    jSONObject.put("data", jSONArray4);
                    f.c(c, "reportJson=" + jSONObject);
                    cn.jiguang.v.b.b(contextA, jSONObject, "exception_stats");
                }
                this.b = true;
                l.a(contextA, (g<?>[]) new g[]{g.M().a(Boolean.TRUE)});
                f.c(c, "set had report=" + this.b);
            }
        } catch (Throwable th) {
            f.c(c, "set had throwable=" + th);
        }
    }

    public static ArrayList<JSONArray> a(JSONArray jSONArray) {
        String str;
        StringBuilder sb;
        String str2;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i2 = 0;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i2 += length;
                        if (i2 > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i2 = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e) {
                e = e;
                str = c;
                sb = new StringBuilder();
                str2 = "partition exception:";
                sb.append(str2);
                sb.append(e.getMessage());
                f.i(str, sb.toString());
                return null;
            } catch (Throwable th) {
                e = th;
                str = c;
                sb = new StringBuilder();
                str2 = "partition throwable:";
                sb.append(str2);
                sb.append(e.getMessage());
                f.i(str, sb.toString());
                return null;
            }
        }
        return null;
    }

    public void a(Context context, final String str, final int i2, final String str2, Bundle bundle, final Object[] objArr) {
        if (18 == i2) {
            return;
        }
        if (!JConstants.SDK_TYPE.equals(str) || 70 == i2 || 71 == i2) {
            try {
                Context contextA = a(context);
                if (contextA == null) {
                    f.c(c, "save skip, context is null");
                    return;
                }
                if (cn.jiguang.ar.a.b(contextA)) {
                    this.b = ((Boolean) l.a(contextA, g.M())).booleanValue();
                    Boolean bool = (Boolean) l.a(contextA, g.Z());
                    f.c(c, "save mHadReport=" + this.b);
                    f.c(c, "save SubApiSwitch=" + bool);
                    if (!this.b && bool.booleanValue()) {
                        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                            a(str, i2, str2, bundle, objArr);
                        } else {
                            final Bundle bundleA = c.a(bundle);
                            cn.jiguang.aq.d.a("NORMAL_TASK", new Runnable() { // from class: cn.jiguang.ao.b.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    b.this.a(str, i2, str2, bundleA, objArr);
                                }
                            }, !cn.jiguang.c.b.a.contains(Integer.valueOf(i2)));
                        }
                    }
                }
            } catch (Throwable th) {
                f.c(c, "throwable=" + th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, int i2, String str2, Bundle bundle, Object[] objArr) {
        try {
            String strB = b(str, i2, str2, bundle, objArr);
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            String string = Arrays.toString(objArr);
            JSONObject jSONObjectA = u.a(bundle);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("m", strB);
            jSONObject.put("t", System.currentTimeMillis());
            int iHashCode = (str + i2 + str2 + jSONObjectA + string).hashCode();
            if (d.contains(Integer.valueOf(iHashCode))) {
                return;
            }
            d.put(Integer.valueOf(iHashCode), jSONObject);
        } catch (Throwable th) {
            f.c(c, "throwable=" + th);
        }
    }
}
