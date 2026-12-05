package cn.jpush.android.d;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.ad.n;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.PluginFCMMessagingService;
import cn.jpush.android.service.WakedResultReceiver;
import com.adjust.sdk.Constants;
import com.applovin.sdk.AppLovinEventTypes;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.io.LineNumberReader;
import java.io.Serializable;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d implements Serializable {
    private static HashMap<String, String> bX = new HashMap<>();
    private static Map<String, String> bY = new HashMap();
    private static HashMap<String, String> bZ = new HashMap<>();
    private static final long serialVersionUID = 8407025843324043625L;
    public String A;
    public String B;
    public String C;
    public int D;
    public int E;
    public String F;
    public String G;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public int P;
    public String Q;
    public String R;
    public int T;
    public String U;
    public String V;
    public int W;
    public String Z;
    public String aa;
    public String ab;
    public int ac;
    public int ae;
    public Integer aj;
    public String ak;
    public long al;
    public String am;
    public boolean an;
    public boolean ao;
    public long ap;
    public String as;
    public String at;
    public String au;
    public String av;
    public String aw;
    public String ax;
    public int ay;
    public int az;
    public String b;
    public String bA;
    public int bD;
    public int bE;
    public int bF;
    public String bJ;
    public int bM;
    public int bN;
    public long bO;
    public long bP;
    public long bQ;
    public long bR;
    public String bS;
    public String bT;
    public String bU;
    public JSONObject bV;
    public JSONObject bW;
    public String bh;
    public int bt;
    public int bu;
    public boolean bv;
    public boolean bw;
    public String bx;
    public String by;
    public String c;
    public String d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f358k;
    public int l;
    public String n;
    public String o;
    public String p;
    public String q;
    public int r;
    public boolean s;
    public int t;
    public String u;
    public String v;
    public JSONArray w;
    public String x;
    public String y;
    public int z;
    public int a = -1;
    public int m = 0;
    public int H = -1;
    public String I = "";
    public int S = 0;
    public boolean X = false;
    public boolean Y = false;
    public int ad = 0;
    public ArrayList<String> af = new ArrayList<>();
    public String ag = "";
    public String ah = "";
    public byte ai = 0;
    public double aq = 200.0d;
    public double ar = 200.0d;
    public String aA = "";
    public String aB = "";
    public String aC = "";
    public String aD = "";
    public String aE = "";
    public int aF = 1;
    public int aG = 2;
    public int aH = 0;
    public int aI = 0;
    public int aJ = 0;
    public int aK = 0;
    public int aL = 1;
    public int aM = 0;
    public String aN = "";
    public int aO = 0;
    public long aP = 0;
    public int aQ = 0;
    public int aR = 0;
    public int aS = 0;
    public int aT = 1;
    public int aU = 1;
    public String aV = "#FFFFFFFF";
    public String aW = "#FF000000";
    public String aX = "#FF000000";
    public int aY = 14;
    public int aZ = 14;
    public int ba = 9;
    public int bb = 5;
    public float bc = 1.0f;
    public float bd = 1.0f;
    public String be = "";
    public int bf = 2;
    public int bg = 2;
    public String bi = "";
    public String bj = "";
    public float bk = 0.6f;
    public String bl = "";
    public String bm = "";
    public ArrayList<String> bn = new ArrayList<>();
    public int bo = 0;
    public int bp = 180;
    public int bq = 0;
    public int br = 0;
    public String bs = "";
    public String bz = "";
    public String bB = "";
    public ArrayList<Float> bC = new ArrayList<>();
    public int bG = 0;
    public int bH = 0;
    public float bI = -1.0f;
    public int bK = 1;
    public int bL = 1;

    public static class a {
        private static final Map<String, String> a;

        static {
            HashMap map = new HashMap();
            a = map;
            map.put("google", "fc");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.HUAWEI, "hw");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.HONOR, "hn");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.MEIZU, "mz");
            map.put("vivo", "vi");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.OPPO, "op");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.REALME, "op");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.ONEPLUS, "op");
            map.put("xiaomi", "xm");
            map.put(PluginFCMMessagingService.ImportanceV.Manufacturer.BLACKSHARK, "xm");
        }

        public static int a(JSONObject jSONObject) {
            int iB;
            int iOptInt = jSONObject.optInt(PluginFCMMessagingService.ImportanceV.KEY_NOTI_PRIORITY, 0);
            int iC = c(jSONObject);
            return (-1 != iC && iOptInt > (iB = cn.jpush.android.x.a.b(iC))) ? iB : iOptInt;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int c(JSONObject jSONObject) {
            String str;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PluginFCMMessagingService.ImportanceV.KEY_NOTI_IMPORTANCE);
            if (jSONObjectOptJSONObject == null || (str = Build.MANUFACTURER) == null) {
                return -1;
            }
            String str2 = a.get(str.toLowerCase());
            if (str2 != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt(str2, -1);
                Logger.d("PushEntity", "im_v:" + iOptInt);
                return iOptInt;
            }
            return -1;
        }
    }

    private static int b(int i2) {
        String strValueOf = String.valueOf(i2);
        if (strValueOf.startsWith("1")) {
            return 2;
        }
        if (strValueOf.startsWith(WakedResultReceiver.WAKE_TYPE_KEY)) {
            return 3;
        }
        return strValueOf.startsWith("3") ? 4 : -1;
    }

    public static String d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                LineNumberReader lineNumberReader = new LineNumberReader(new StringReader(str));
                String line = lineNumberReader.readLine();
                String line2 = lineNumberReader.readLine();
                if (line == null) {
                    Logger.e("PushEntity", "NO appId");
                    return null;
                }
                if (line2 == null) {
                    Logger.e("PushEntity", "NO senderId");
                    return null;
                }
                int length = line.length() + line2.length();
                int i2 = length + 2;
                if (str.length() <= length + 3) {
                    Logger.d("PushEntity", "No msgContent");
                    return null;
                }
                String strOptString = new JSONObject(str.substring(i2)).optString("_j_data_", "");
                Logger.d("PushEntity", "get jdata from push msg:" + strOptString);
                return strOptString;
            } catch (Throwable th) {
                Logger.d("PushEntity", "get jdata from push msg error:" + th.getMessage());
            }
        }
        return null;
    }

    public cn.jpush.android.d.a a() {
        return new cn.jpush.android.d.a(this);
    }

    public String c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("msgType", this.a);
            jSONObject.put("appId", this.b);
            jSONObject.put("senderId", this.c);
            jSONObject.put("messageId", this.d);
            jSONObject.put("_j_data_", this.f354g);
            jSONObject.put("notificationId", this.e);
            jSONObject.put("messageType", this.f);
            jSONObject.put("overrideMessageId", this.f355h);
            jSONObject.put("messageVersion", this.f357j);
            jSONObject.put("notificationOnly", this.f358k);
            jSONObject.put("notificationBuilderId", this.l);
            jSONObject.put("notificationType", this.m);
            jSONObject.put("message", this.n);
            jSONObject.put("originalMessage", this.f356i);
            jSONObject.put("contentType", this.o);
            jSONObject.put("title", this.p);
            jSONObject.put("extras", this.q);
            jSONObject.put("type", this.r);
            jSONObject.put("isFullScreen", this.s);
            jSONObject.put("notificationRemoveMode", this.t);
            jSONObject.put("notificationTitle", this.v);
            jSONObject.put("notificationBgColor", this.u);
            jSONObject.put("notificationTargetEvent", this.w);
            jSONObject.put("notificationAppName", this.x);
            jSONObject.put("notificationContent", this.y);
            jSONObject.put("notificationStyle", this.z);
            jSONObject.put("notificationBigText", this.A);
            jSONObject.put("notificationBigPicPath", this.B);
            jSONObject.put("notificationInbox", this.C);
            jSONObject.put("notificationPriority", this.D);
            jSONObject.put("notificationImportance", this.E);
            jSONObject.put("notificationCategory", this.F);
            jSONObject.put("notificationExtra", this.G);
            jSONObject.put("notificationAlertType", this.H);
            jSONObject.put("notificationChannelId", this.I);
            jSONObject.put("displayForeground", this.J);
            jSONObject.put("source", this.K);
            jSONObject.put("smallIcon", this.L);
            jSONObject.put("largeIcon", this.M);
            jSONObject.put("normalSmallIcon", this.N);
            jSONObject.put(Constants.DEEPLINK, this.O);
            jSONObject.put("failedAction", this.P);
            jSONObject.put("failedLink", this.Q);
            jSONObject.put("targetPkgName", this.R);
            jSONObject.put("deeplinkBuilderId", this.T);
            jSONObject.put("isRichPush", this.Y);
            jSONObject.put("showUrl", this.Z);
            jSONObject.put("showTitle", this.aa);
            jSONObject.put("_webPagePath", this.ab);
            jSONObject.put("jumpMode", this.ac);
            jSONObject.put("richType", this.ad);
            jSONObject.put("showMode", this.ae);
            jSONObject.put("showResourceList", n.a(this.af, ","));
            jSONObject.put("fromNum", this.ag);
            jSONObject.put("toNum", this.ah);
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, (int) this.ai);
            jSONObject.put("badgeAddNum", this.aj);
            jSONObject.put("geofenceid", this.ak);
            jSONObject.put("radius", this.al);
            jSONObject.put("status", this.am);
            jSONObject.put("repeat", this.an);
            jSONObject.put("hasShow", this.ao);
            jSONObject.put("expiration", this.ap);
            jSONObject.put("longitude", this.aq);
            jSONObject.put("latitude", this.ar);
            jSONObject.put("lastGeoStatus", this.as);
            jSONObject.put("developerArg0", this.at);
            jSONObject.put("sound", this.au);
            jSONObject.put("showBeginTime", this.av);
            jSONObject.put("showEndTime", this.aw);
            jSONObject.put("isWmDeepLink", this.X);
            jSONObject.put("wxAppId", this.U);
            jSONObject.put("miniOriginid", this.V);
            jSONObject.put("miniType", this.W);
            jSONObject.put("inAppMsgContent", this.aC);
            jSONObject.put("inAppIntent", this.aB);
            jSONObject.put("inAppMsgTitle", this.aD);
            jSONObject.put("inAppMsgContentBody", this.aE);
            jSONObject.put("target", this.bS);
            jSONObject.put("clickAction", this.bU);
            jSONObject.put("extras", this.q);
            jSONObject.put("inAppMsgType", this.aF);
            jSONObject.put("inAppMsgShowType", this.aG);
            jSONObject.put("inAppMsgShowPos", this.aH);
            jSONObject.put("inAppMsgShowAniAction", this.aI);
            jSONObject.put("inSupportNotifyAni", this.bq);
            jSONObject.put("inSupportVibration", this.br);
            jSONObject.put("inAppIcon", this.bs);
            jSONObject.put("inAppMsgDismissAniAction", this.aJ);
            jSONObject.put("inAppMsgShowBackground", this.aK);
            jSONObject.put("inAppMsgAllowIntercept", this.aL);
            jSONObject.put("inAppMsgFilterMsg", this.aM);
            jSONObject.put("inAppMsgPicPath", this.aN);
            jSONObject.put("inAppMsgCountLmt", this.aO);
            jSONObject.put("inAppMsgGap", this.aP);
            jSONObject.put("inAppMsgToUser", this.aQ);
            jSONObject.put("inAppMsgDelayDisplayTime", this.aR);
            jSONObject.put("inAppMsgPageDelayDisplayTime", this.aS);
            jSONObject.put("inAppMsgReportPageName", this.aT);
            jSONObject.put("inAppUseSysAlert", this.aU);
            jSONObject.put("inAppMsgBackgroundColor", this.aV);
            jSONObject.put("inAppMsgTitleColor", this.aW);
            jSONObject.put("inAppMsgContentColor", this.aX);
            jSONObject.put("inAppMsgTitleSize", this.aY);
            jSONObject.put("inAppMsgContentSize", this.aZ);
            jSONObject.put("inAppMsgCircularSize", this.ba);
            jSONObject.put("inAppMsgShowTime", this.bb);
            jSONObject.put("inAppMsgShowElapseTime", this.bc);
            jSONObject.put("inAppMsgDismissElapseTime", this.bd);
            jSONObject.put("inAppWebPageUrl", this.be);
            jSONObject.put("inAppProtocolVer", this.bf);
            jSONObject.put("inAppSSPGap", this.bp);
            jSONObject.put("inAppCheckIntent", this.bg);
            jSONObject.put("inAppTplContent", this.bh);
            jSONObject.put("inAppTplId", this.bi);
            jSONObject.put("inAppTplUrl", this.bj);
            jSONObject.put("inAppMarginY", this.bk);
            jSONObject.put("inAppTplData", this.bl);
            jSONObject.put("inAppIntentActions", this.bm);
            jSONObject.put("inAppShowResList", n.a(this.bn, ","));
            jSONObject.put("inAppType", this.bt);
            jSONObject.put("expired", this.bP);
            jSONObject.put("notifyInAppCacheNumb", this.ay);
            jSONObject.put("notifyInAppMsgType", this.az);
            jSONObject.put("inAppPriority", this.bu);
            jSONObject.put("inAppIsDisplayDirect", this.bv);
            jSONObject.put("inAppFixed", this.bw);
            jSONObject.put("inAppBlackConf", this.bx);
            jSONObject.put("inAppAnimatorConf", this.by);
            jSONObject.put("inAppAdPosition", this.bz);
            jSONObject.put("inAppFragment", this.bA);
            jSONObject.put("inAppAdPosId", this.bB);
            jSONObject.put("inAppCoordinateType", this.bD);
            jSONObject.put("inAppWinWidth", this.bE);
            jSONObject.put("inAppWinHeight", this.bF);
            JSONArray jSONArray = new JSONArray();
            Iterator<Float> it = this.bC.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().floatValue());
            }
            jSONObject.put("inAppShowCoordinate", jSONArray);
            jSONObject.put("inAppPosMsgCountLmt", this.bG);
            jSONObject.put("inAppPosMsgGap", this.bH);
            jSONObject.put("inAppSizeRatio", this.bI);
            jSONObject.put("sequenceId", this.aA);
            jSONObject.put("unionADExtras", this.bJ);
            jSONObject.put("swipeDismiss", this.bK);
            jSONObject.put("adSspSvrVer", this.bL);
            jSONObject.put("inAppMsgStyle", this.bM);
            jSONObject.put("inAppMsgStyleGap", this.bN);
            jSONObject.put("target", this.bS);
            jSONObject.put("msgTime", this.bO);
            jSONObject.put("delay", this.bQ);
            jSONObject.put("interval", this.bR);
            jSONObject.put("inAppPriority", this.bu);
            return jSONObject.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    public String toString() {
        return "PushEntity{appId='" + this.b + "', senderId='" + this.c + "', messageId='" + this.d + "', jData='" + this.f354g + "', notificationId=" + this.e + ", messageType=" + this.f + ", overrideMessageId='" + this.f355h + "', originalMessage='" + this.f356i + "', messageVersion=" + this.f357j + ", notificationOnly=" + this.f358k + ", notificationBuilderId=" + this.l + ", notificationType=" + this.m + ", message='" + this.n + "', contentType='" + this.o + "', title='" + this.p + "', extras='" + this.q + "', type=" + this.r + ", isFullScreen=" + this.s + ", notificationRemoveMode=" + this.t + ", notificationTitle='" + this.v + "', notificationBgColor='" + this.u + "', notificationAppName='" + this.x + "', notificationContent='" + this.y + "', notificationStyle=" + this.z + ", notificationBigText='" + this.A + "', notificationBigPicPath='" + this.B + "', notificationInbox='" + this.C + "', notificationPriority=" + this.D + ", notificationImportance=" + this.E + ", notificationCategory='" + this.F + "', notificationExtra='" + this.G + "', notificationAlertType=" + this.H + ", notificationChannelId='" + this.I + "', displayForeground='" + this.J + "', source='" + this.K + "', smallIcon='" + this.L + "', largeIcon='" + this.M + "', normalSmallIcon='" + this.N + "', deeplink='" + this.O + "', failedAction=" + this.P + ", failedLink='" + this.Q + "', targetPkgName='" + this.R + "', deeplinkBuilderId=" + this.T + ", isRichPush=" + this.Y + ", showUrl='" + this.Z + "', showTitle='" + this.aa + "', _webPagePath='" + this.ab + "', jumpMode=" + this.ac + ", richType=" + this.ad + ", showMode=" + this.ae + ", showResourceList=" + this.af + ", fromNum='" + this.ag + "', toNum='" + this.ah + "', platform=" + ((int) this.ai) + ", badgeAddNum=" + this.aj + ", geofenceid='" + this.ak + "', radius=" + this.al + ", status='" + this.am + "', repeat=" + this.an + ", hasShow=" + this.ao + ", expiration=" + this.ap + ", longitude=" + this.aq + ", latitude=" + this.ar + ", lastGeoStatus='" + this.as + "', developerArg0='" + this.at + "', sound='" + this.au + "', showBeginTime='" + this.av + "', showEndTime='" + this.aw + "', inAppMsgContent='" + this.aC + "', inAppIntent='" + this.aB + ", inAppWebPageUrl = '" + this.be + "', inAppProtocolVer = '" + this.bf + "', inAppSSPGap = '" + this.bp + "', inAppCheckIntent = '" + this.bg + "', inAppTplContent = '" + this.bh + "', inAppTplId = '" + this.bi + "', inAppTplUrl = '" + this.bj + "', inAppMarginY  = '" + this.bk + "', inAppTplData = '" + this.bl + "', inAppIntentActions = '" + this.bm + "', inAppType= '" + this.bt + "', notifyInAppEndTime= '" + this.ax + "', notifyInAppEndTime= '" + this.ay + "', notifyInAppMsgType= '" + this.az + "', inAppPriority= '" + this.bu + "', msgTime= '" + this.bO + "', inAppIsDisplayDirect= '" + this.bv + "', inAppFixed= '" + this.bw + "', inAppBlackConf= '" + this.bx + "', inAppAnimatorConf= '" + this.by + "', inAppAdPosition= '" + this.bz + "', inAppAdPosId= '" + this.bB + "', inAppFragment= '" + this.bA + "', inAppShowCoordinate= '" + this.bC + "', inAppCoordinateType= '" + this.bD + "', inAppWinWidth= '" + this.bE + "', inAppWinHeight= '" + this.bF + "', sequenceId= '" + this.aA + "', swipeDismiss= '" + this.bK + "'}";
    }

    public static d a(Context context, d dVar) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(dVar.f356i).optJSONObject("inapp");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            dVar.a(context);
            dVar.aD = dVar.v;
            dVar.aE = dVar.y;
            dVar.aR = jSONObjectOptJSONObject.optInt("inapp_delay_display_time", 10) * 1000;
            dVar.bj = jSONObjectOptJSONObject.optString("inapp_h5_tpl_url", "");
            dVar.bu = 1;
            dVar.bv = jSONObjectOptJSONObject.optInt("inapp_display_direct", 0) == 1;
            dVar.aH = jSONObjectOptJSONObject.optInt("inapp_show_pos", 0);
            dVar.bb = jSONObjectOptJSONObject.optInt("inapp_show_threshold_time", 5);
            String str = dVar.M;
            if (!TextUtils.isEmpty(str)) {
                dVar.bn.add(str);
            }
            dVar.bO = System.currentTimeMillis();
            dVar.bP = cn.jpush.android.ad.c.b(jSONObjectOptJSONObject.optString("inapp_end_time", ""));
            dVar.ay = jSONObjectOptJSONObject.optInt("inapp_max_cache_numb", 10);
            dVar.aQ = jSONObjectOptJSONObject.optInt("inapp_msg_to_user", 1);
            dVar.bt = 40;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("in_title", dVar.aD);
            jSONObject.put("in_body_content", dVar.aE);
            jSONObject.put("in_pic_path1", str);
            dVar.bl = jSONObject.toString();
            return dVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String c(String str) {
        HashMap<String, String> map = bX;
        return map != null ? map.get(str) : "";
    }

    public NotificationMessage b() {
        NotificationMessage notificationMessage = new NotificationMessage();
        notificationMessage.appkey = this.c;
        notificationMessage.msgId = this.d;
        notificationMessage.notificationAlertType = this.H;
        notificationMessage.notificationBigPicPath = this.B;
        notificationMessage.notificationBigText = this.A;
        notificationMessage.notificationBuilderId = this.l;
        notificationMessage.notificationCategory = this.F;
        notificationMessage.notificationContent = this.y;
        notificationMessage.notificationExtras = this.G;
        notificationMessage.notificationId = this.e;
        notificationMessage.notificationInbox = this.C;
        notificationMessage.notificationLargeIcon = this.M;
        notificationMessage.notificationPriority = this.D;
        notificationMessage.notificationImportance = this.E;
        notificationMessage.notificationSmallIcon = this.L;
        notificationMessage.notificationStyle = this.z;
        notificationMessage.notificationTitle = this.v;
        notificationMessage.notificationTargetEvent = this.w;
        notificationMessage.appId = this.b;
        notificationMessage.notificationType = this.m;
        notificationMessage.developerArg0 = this.at;
        notificationMessage.notificationChannelId = this.I;
        notificationMessage.isRichPush = this.Y;
        notificationMessage.richType = this.ad;
        notificationMessage._webPagePath = this.ab;
        notificationMessage.showResourceList = this.af;
        notificationMessage.platform = this.ai;
        try {
            notificationMessage.deeplink = this.O;
            notificationMessage.failedAction = this.P;
            notificationMessage.failedLink = this.Q;
            notificationMessage.targetPkgName = this.R;
            notificationMessage.displayForeground = this.J;
            notificationMessage.sspWxAppId = this.U;
            notificationMessage.sspWmOriginId = this.V;
            notificationMessage.sspWmType = this.W;
            notificationMessage.isWmDeepLink = this.X;
            notificationMessage.inAppMsgTitle = this.aD;
            notificationMessage.inAppMsgContentBody = this.aE;
            notificationMessage.inAppMsgType = this.aF;
            notificationMessage.inAppMsgShowType = this.aG;
            notificationMessage.inAppMsgShowPos = this.aH;
            notificationMessage.inAppShowTarget = this.bS;
            notificationMessage.inAppExtras = this.q;
            notificationMessage.inAppClickAction = this.bU;
            if (JPushConstants.SDK_VERSION_CODE >= 408) {
                notificationMessage.notificationNormalSmallIcon = this.N;
            }
        } catch (Throwable th) {
            Logger.w("PushEntity", "pushEntry toNotificationMessage error" + th.getMessage());
        }
        return notificationMessage;
    }

    public static d a(Context context, String str, String str2) {
        byte b;
        String str3;
        d dVar = new d();
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("_jmsgid_");
            dVar.d = strOptString;
            if (strOptString.isEmpty()) {
                dVar.d = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID);
            }
            dVar.f354g = a(dVar.d, jSONObject);
            dVar.ai = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
            int iOptInt = jSONObject.optInt("show_type", -1);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("m_content");
            if (jSONObjectOptJSONObject != null) {
                dVar.y = jSONObjectOptJSONObject.optString("n_content");
                dVar.v = jSONObjectOptJSONObject.optString("n_title");
                dVar.u = jSONObjectOptJSONObject.optString("n_bg_color");
                dVar.G = jSONObjectOptJSONObject.optString("n_extras");
                dVar.I = jSONObjectOptJSONObject.optString("n_channel_id");
                dVar.J = jSONObjectOptJSONObject.optString("n_display_foreground");
                dVar.H = jSONObjectOptJSONObject.optInt("n_alert_type");
                dVar.D = a.a(jSONObjectOptJSONObject);
                dVar.E = a.c(jSONObjectOptJSONObject);
                dVar.J = jSONObjectOptJSONObject.optString("n_display_foreground");
                dVar.au = jSONObjectOptJSONObject.optString("n_sound");
                dVar.t = jSONObjectOptJSONObject.optInt("n_flag", 1);
                dVar.w = jSONObjectOptJSONObject.optJSONArray("n_target_event");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rich_content");
                if (jSONObjectOptJSONObject2 != null) {
                    dVar.Y = true;
                    dVar.a(jSONObjectOptJSONObject2);
                    dVar.f357j = 3;
                } else {
                    dVar.f357j = 4;
                    dVar.ad = -1;
                }
            } else {
                dVar.y = jSONObject.optString("n_content");
                dVar.v = jSONObject.optString("n_title");
                dVar.u = jSONObject.optString("n_bg_color");
                dVar.w = jSONObject.optJSONArray("n_target_event");
                dVar.G = jSONObject.optString("n_extras");
                dVar.I = jSONObject.optString("n_channel_id");
                dVar.J = jSONObject.optString("n_display_foreground");
                dVar.H = jSONObject.optInt("n_alert_type");
                dVar.D = a.a(jSONObject);
                dVar.E = a.c(jSONObject);
                dVar.J = jSONObject.optString("n_display_foreground");
                dVar.ai = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
                dVar.f355h = jSONObject.optString("override_msg_id");
                dVar.au = jSONObject.optString("n_sound");
            }
            if (iOptInt != -1) {
                dVar.f357j = iOptInt;
            }
            b = 0;
            try {
                dVar.r = 0;
                dVar.s = true;
                dVar.b = context.getPackageName();
                return dVar;
            } catch (Throwable th) {
                th = th;
                Logger.e("PushEntity", "parseContent error:" + th);
                if (TextUtils.isEmpty(dVar.d)) {
                    str3 = "NO MSGID";
                } else {
                    str3 = dVar.d;
                    b = dVar.ai;
                }
                cn.jpush.android.helper.c.a(str3, str2, b, 996L, context);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            b = 0;
        }
    }

    public static d b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            d dVar = new d();
            dVar.a = jSONObject.optInt("msgType", -1);
            dVar.b = jSONObject.optString("appId");
            dVar.c = jSONObject.optString("senderId");
            String strOptString = jSONObject.optString("messageId");
            dVar.d = strOptString;
            dVar.f354g = a(strOptString, jSONObject);
            dVar.e = jSONObject.optInt("notificationId");
            dVar.f = jSONObject.optInt("messageType");
            dVar.f355h = jSONObject.optString("overrideMessageId");
            dVar.f356i = jSONObject.optString("originalMessage");
            dVar.f357j = jSONObject.optInt("messageVersion");
            dVar.f358k = jSONObject.optBoolean("notificationOnly");
            dVar.l = jSONObject.optInt("notificationBuilderId");
            dVar.m = jSONObject.optInt("notificationType");
            dVar.n = jSONObject.optString("message");
            dVar.o = jSONObject.optString("contentType");
            dVar.p = jSONObject.optString("title");
            dVar.q = jSONObject.optString("extras");
            dVar.r = jSONObject.optInt("type");
            dVar.s = jSONObject.optBoolean("isFullScreen");
            dVar.t = jSONObject.optInt("notificationRemoveMode");
            dVar.v = jSONObject.optString("notificationTitle");
            dVar.u = jSONObject.optString("notificationBgColor");
            dVar.w = jSONObject.optJSONArray("notificationTargetEvent");
            dVar.x = jSONObject.optString("notificationAppName");
            dVar.y = jSONObject.optString("notificationContent");
            dVar.z = jSONObject.optInt("notificationStyle");
            dVar.A = jSONObject.optString("notificationBigText");
            dVar.B = jSONObject.optString("notificationBigPicPath");
            dVar.C = jSONObject.optString("notificationInbox");
            dVar.D = jSONObject.optInt("notificationPriority");
            dVar.E = jSONObject.optInt("notificationImportance");
            dVar.F = jSONObject.optString("notificationCategory");
            dVar.G = jSONObject.optString("notificationExtra");
            dVar.H = jSONObject.optInt("notificationAlertType");
            dVar.I = jSONObject.optString("notificationChannelId");
            dVar.J = jSONObject.optString("displayForeground");
            dVar.K = jSONObject.optString("source");
            dVar.L = jSONObject.optString("smallIcon");
            dVar.M = jSONObject.optString("largeIcon");
            dVar.N = jSONObject.optString("normalSmallIcon");
            dVar.O = jSONObject.optString(Constants.DEEPLINK);
            dVar.P = jSONObject.optInt("failedAction");
            dVar.Q = jSONObject.optString("failedLink");
            dVar.R = jSONObject.optString("targetPkgName");
            dVar.T = jSONObject.optInt("deeplinkBuilderId");
            dVar.Y = jSONObject.optBoolean("isRichPush");
            dVar.Z = jSONObject.optString("showUrl");
            dVar.aa = jSONObject.optString("showTitle");
            dVar.ab = jSONObject.optString("_webPagePath");
            dVar.ac = jSONObject.optInt("jumpMode");
            dVar.ad = jSONObject.optInt("richType");
            dVar.ae = jSONObject.optInt("showMode");
            try {
                String strOptString2 = jSONObject.optString("showResourceList");
                if (!TextUtils.isEmpty(strOptString2)) {
                    dVar.af = new ArrayList<>(Arrays.asList(strOptString2.split(",")));
                }
            } catch (Throwable th) {
                Logger.e("PushEntity", "showResourceList e:" + th);
            }
            dVar.ag = jSONObject.optString("fromNum");
            dVar.ah = jSONObject.optString("toNum");
            dVar.ai = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_PLATFORM);
            if (jSONObject.has("badgeAddNum")) {
                dVar.aj = Integer.valueOf(jSONObject.optInt("badgeAddNum"));
            }
            dVar.ak = jSONObject.optString("geofenceid");
            dVar.al = jSONObject.optLong("radius");
            dVar.am = jSONObject.optString("status");
            dVar.an = jSONObject.optBoolean("repeat");
            dVar.ao = jSONObject.optBoolean("hasShow");
            dVar.ap = jSONObject.optLong("expiration");
            dVar.aq = jSONObject.optDouble("longitude");
            dVar.ar = jSONObject.optDouble("latitude");
            dVar.as = jSONObject.optString("lastGeoStatus");
            dVar.at = jSONObject.optString("developerArg0");
            dVar.au = jSONObject.optString("sound");
            dVar.av = jSONObject.optString("showBeginTime");
            dVar.aw = jSONObject.optString("showEndTime");
            dVar.X = jSONObject.optBoolean("isWmDeepLink");
            dVar.U = jSONObject.optString("wxAppId");
            dVar.V = jSONObject.optString("miniOriginid");
            dVar.W = jSONObject.optInt("miniType");
            dVar.aC = jSONObject.optString("inAppMsgContent");
            dVar.aB = jSONObject.optString("inAppIntent");
            dVar.aD = jSONObject.optString("inAppMsgTitle");
            dVar.aE = jSONObject.optString("inAppMsgContentBody");
            dVar.bS = jSONObject.optString("target");
            dVar.bU = jSONObject.optString("clickAction");
            dVar.q = jSONObject.optString("extras");
            dVar.aF = jSONObject.optInt("inAppMsgType");
            dVar.aG = jSONObject.optInt("inAppMsgShowType");
            dVar.aH = jSONObject.optInt("inAppMsgShowPos");
            dVar.aI = jSONObject.optInt("inAppMsgShowAniAction");
            dVar.bq = jSONObject.optInt("inSupportNotifyAni");
            dVar.br = jSONObject.optInt("inSupportVibration");
            dVar.bs = jSONObject.optString("inAppIcon");
            dVar.aJ = jSONObject.optInt("inAppMsgDismissAniAction");
            dVar.aK = jSONObject.optInt("inAppMsgShowBackground");
            dVar.aL = jSONObject.optInt("inAppMsgAllowIntercept");
            dVar.aM = jSONObject.optInt("inAppMsgFilterMsg");
            dVar.aN = jSONObject.optString("inAppMsgPicPath");
            dVar.aO = jSONObject.optInt("inAppMsgCountLmt");
            dVar.aP = jSONObject.optInt("inAppMsgGap");
            dVar.aQ = jSONObject.optInt("inAppMsgToUser");
            dVar.aR = jSONObject.optInt("inAppMsgDelayDisplayTime");
            dVar.aS = jSONObject.optInt("inAppMsgPageDelayDisplayTime");
            dVar.aT = jSONObject.optInt("inAppMsgReportPageName");
            dVar.aU = jSONObject.optInt("inAppUseSysAlert");
            dVar.aV = jSONObject.optString("inAppMsgBackgroundColor");
            dVar.aW = jSONObject.optString("inAppMsgTitleColor");
            dVar.aX = jSONObject.optString("inAppMsgContentColor");
            dVar.aY = jSONObject.optInt("inAppMsgTitleSize");
            dVar.aZ = jSONObject.optInt("inAppMsgContentSize");
            dVar.ba = jSONObject.optInt("inAppMsgCircularSize");
            dVar.bb = jSONObject.optInt("inAppMsgShowTime");
            dVar.bc = (float) jSONObject.optDouble("inAppMsgShowElapseTime");
            dVar.bd = (float) jSONObject.optDouble("inAppMsgDismissElapseTime");
            dVar.be = jSONObject.optString("inAppWebPageUrl");
            dVar.bf = jSONObject.optInt("inAppProtocolVer");
            dVar.bp = jSONObject.optInt("inAppSSPGap");
            dVar.bg = jSONObject.optInt("inAppCheckIntent");
            dVar.bh = jSONObject.optString("inAppTplContent");
            dVar.bi = jSONObject.optString("inAppTplId");
            dVar.bj = jSONObject.optString("inAppTplUrl");
            dVar.bk = (float) jSONObject.optDouble("inAppMarginY");
            dVar.bl = jSONObject.optString("inAppTplData");
            dVar.bm = jSONObject.optString("inAppIntentActions");
            dVar.bt = jSONObject.optInt("inAppType");
            dVar.bP = jSONObject.optLong("expired");
            dVar.ay = jSONObject.optInt("notifyInAppCacheNumb");
            dVar.az = jSONObject.optInt("notifyInAppMsgType");
            dVar.bu = jSONObject.optInt("inAppPriority");
            dVar.bv = jSONObject.optBoolean("inAppIsDisplayDirect");
            dVar.bx = jSONObject.optString("inAppBlackConf");
            dVar.by = jSONObject.optString("inAppAnimatorConf");
            dVar.bz = jSONObject.optString("inAppAdPosition");
            dVar.bA = jSONObject.optString("inAppFragment");
            dVar.bB = jSONObject.optString("inAppAdPosId");
            dVar.bD = jSONObject.optInt("inAppCoordinateType");
            dVar.bE = jSONObject.optInt("inAppWinWidth");
            dVar.bF = jSONObject.optInt("inAppWinHeight");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("inAppShowCoordinate");
            dVar.bC = new ArrayList<>();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    dVar.bC.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(i2)));
                }
            }
            dVar.bG = jSONObject.optInt("inAppPosMsgCountLmt");
            dVar.bH = jSONObject.optInt("inAppPosMsgGap");
            dVar.bI = (float) jSONObject.optDouble("inAppSizeRatio");
            dVar.aA = jSONObject.optString("sequenceId");
            dVar.bw = jSONObject.optBoolean("inAppFixed");
            try {
                String strOptString3 = jSONObject.optString("inAppShowResList");
                if (!TextUtils.isEmpty(strOptString3)) {
                    dVar.bn = new ArrayList<>(Arrays.asList(strOptString3.split(",")));
                }
            } catch (Throwable th2) {
                Logger.e("PushEntity", "inAppShowResList e:" + th2);
            }
            dVar.bJ = jSONObject.optString("unionADExtras");
            dVar.bK = jSONObject.optInt("swipeDismiss");
            dVar.bL = jSONObject.optInt("adSspSvrVer");
            dVar.bM = jSONObject.optInt("inAppMsgStyle");
            dVar.bN = jSONObject.optInt("inAppMsgStyleGap");
            dVar.bS = jSONObject.optString("target");
            dVar.bO = jSONObject.optLong("msgTime");
            dVar.bQ = jSONObject.optInt("delay");
            dVar.bR = jSONObject.optInt("interval");
            return dVar;
        } catch (Throwable th3) {
            Logger.w("PushEntity", "parseJSONString e:" + th3);
            return null;
        }
    }

    public static d a(d dVar) {
        try {
            JSONObject jSONObject = new JSONObject(dVar.f356i);
            int i2 = jSONObject.getInt("type");
            if (!a(i2)) {
                Logger.ke("PushEntity", "parseInApp not support type=" + i2);
                return null;
            }
            if (jSONObject.has("target")) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target");
                if (jSONArrayOptJSONArray.length() > 0) {
                    dVar.bS = jSONArrayOptJSONArray.optString(0);
                }
            }
            dVar.bO = System.currentTimeMillis();
            dVar.bQ = jSONObject.getInt("delay");
            dVar.bP = Long.parseLong(jSONObject.getString("expired"));
            dVar.bR = jSONObject.getInt("interval");
            dVar.bu = b(i2);
            dVar.bt = i2;
            dVar.q = jSONObject.optString("extras");
            dVar.w = jSONObject.optJSONArray("target_event");
            if (jSONObject.has("banner")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("banner");
                if (10 == i2) {
                    dVar.bV = jSONObject2.getJSONObject("title");
                    dVar.bW = jSONObject2.getJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                    dVar.aD = dVar.bV.optString(TtmlNode.RUBY_TEXT);
                    dVar.aE = dVar.bW.optString(TtmlNode.RUBY_TEXT);
                }
                if (11 == i2) {
                    String string = jSONObject.getString(TtmlNode.TAG_IMAGE);
                    if (TextUtils.isEmpty(string)) {
                        Logger.ke("PushEntity", "parseInApp image value is null");
                        return null;
                    }
                    dVar.bT = string;
                }
                if (jSONObject2 != null && jSONObject2.has("duration")) {
                    dVar.bb = jSONObject2.getInt("duration") / 1000;
                }
                if (jSONObject2 != null && jSONObject2.has(PollingConstants.LOCATION_LOWER_CASE)) {
                    dVar.aH = jSONObject2.getInt(PollingConstants.LOCATION_LOWER_CASE);
                }
            }
            if (jSONObject.has("full")) {
                String string2 = jSONObject.getString(TtmlNode.TAG_IMAGE);
                if (TextUtils.isEmpty(string2)) {
                    Logger.ke("PushEntity", "parseInApp image value is null");
                    return null;
                }
                dVar.bT = string2;
                JSONObject jSONObject3 = jSONObject.getJSONObject("full");
                if (jSONObject3 != null && jSONObject3.has("duration")) {
                    dVar.bb = jSONObject3.getInt("duration") / 1000;
                }
            }
            if (jSONObject.has("interstitial")) {
                if (21 == i2) {
                    String string3 = jSONObject.getString(TtmlNode.TAG_IMAGE);
                    if (TextUtils.isEmpty(string3)) {
                        Logger.ke("PushEntity", "parseInApp image value is null");
                        return null;
                    }
                    dVar.bT = string3;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("interstitial");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("title");
                if (jSONObjectOptJSONObject2 != null) {
                    dVar.aD = jSONObjectOptJSONObject2.optString(TtmlNode.RUBY_TEXT);
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
                if (jSONObjectOptJSONObject3 != null) {
                    dVar.aE = jSONObjectOptJSONObject3.optString(TtmlNode.RUBY_TEXT);
                }
            }
            return dVar;
        } catch (Throwable th) {
            Logger.ke("PushEntity", "parseInApp Throwable=" + th);
            return null;
        }
    }

    public static void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        bY.put(str, str2);
    }

    public static d a(String str, String str2, String str3, long j2) {
        d dVar = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            d dVar2 = new d();
            try {
                String strOptString = jSONObject.optString(JThirdPlatFormInterface.KEY_MSG_ID, "");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString("ad_id", "");
                }
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObject.optString("_jmsgid_", "");
                }
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = j2 + "";
                }
                Logger.d("PushEntity", "preParseOriginalMsgMessage msgId = " + strOptString);
                dVar2.d = strOptString;
                dVar2.b = str2;
                dVar2.c = str3;
                dVar2.f354g = a(strOptString, jSONObject);
                String strOptString2 = jSONObject.optString("sequence_id", "");
                dVar2.aA = strOptString2;
                b(strOptString, strOptString2);
                boolean z = true;
                if (jSONObject.optInt("n_only", 0) != 1) {
                    z = false;
                }
                int iOptInt = z ? jSONObject.optInt("n_builder_id", 0) : 0;
                dVar2.f358k = z;
                dVar2.l = iOptInt;
                dVar2.f356i = str;
                dVar2.f357j = jSONObject.optInt("show_type", 3);
                dVar2.ai = (byte) jSONObject.optInt(JThirdPlatFormInterface.KEY_ROM_TYPE);
                dVar2.m = jSONObject.optInt("notificaion_type", 0);
                dVar2.f355h = jSONObject.optString("override_msg_id", "");
                dVar2.n = jSONObject.optString("message", "");
                dVar2.o = jSONObject.optString("content_type", "");
                dVar2.p = jSONObject.optString("title", "");
                dVar2.q = jSONObject.optString("extras", "");
                return dVar2;
            } catch (Throwable th) {
                th = th;
                dVar = dVar2;
                Logger.w("PushEntity", "processMessage failed:" + th.getMessage());
                return dVar;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("_j_data_", "");
                Logger.d("PushEntity", "parse jdata:" + strOptString);
                a(str, strOptString);
                return strOptString;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public void a(Context context) {
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(this.f356i).optJSONObject("m_content");
            int iOptInt = jSONObjectOptJSONObject.optInt("ad_t", 0);
            this.r = iOptInt;
            if (iOptInt != 0) {
                return;
            }
            this.s = jSONObjectOptJSONObject.optInt("full_screen", 0) >= 1;
            this.t = jSONObjectOptJSONObject.optInt("n_flag", 1);
            this.v = jSONObjectOptJSONObject.optString("n_title", "");
            this.u = jSONObjectOptJSONObject.optString("n_bg_color", "");
            this.x = jSONObjectOptJSONObject.optString("n_app_name", "");
            this.y = jSONObjectOptJSONObject.optString("n_content", "");
            this.z = jSONObjectOptJSONObject.optInt("n_style", 0);
            this.A = jSONObjectOptJSONObject.optString("n_big_text", "");
            this.B = jSONObjectOptJSONObject.optString("n_big_pic_path", "");
            this.C = jSONObjectOptJSONObject.optString("n_inbox", "");
            this.G = jSONObjectOptJSONObject.optString("n_extras", "");
            this.D = a.a(jSONObjectOptJSONObject);
            this.E = a.c(jSONObjectOptJSONObject);
            this.F = jSONObjectOptJSONObject.optString("n_category", "");
            this.H = jSONObjectOptJSONObject.optInt("n_alert_type", -1);
            this.I = jSONObjectOptJSONObject.optString("n_channel_id");
            this.J = jSONObjectOptJSONObject.optString("n_display_foreground");
            this.L = jSONObjectOptJSONObject.optString("n_small_icon", "");
            this.M = jSONObjectOptJSONObject.optString("n_large_icon", "");
            this.K = jSONObjectOptJSONObject.optString("n_source", "");
            this.N = jSONObjectOptJSONObject.optString("n_small_icon_uri", "");
            this.aB = jSONObjectOptJSONObject.optString("n_intent");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("n_intent");
            if (jSONObjectOptJSONObject2 != null) {
                this.O = jSONObjectOptJSONObject2.optString("n_url", "");
                this.P = jSONObjectOptJSONObject2.optInt("n_fail_handle_type", 0);
                this.Q = jSONObjectOptJSONObject2.optString("n_fail_handle_url", "");
                this.R = jSONObjectOptJSONObject2.optString("n_package_name", "");
                this.T = jSONObjectOptJSONObject2.optInt("n_builder_id", 0);
                this.U = jSONObjectOptJSONObject2.optString("wx_app_id", "");
                this.V = jSONObjectOptJSONObject2.optString("mini_originid", "");
                this.W = jSONObjectOptJSONObject2.optInt("mini_type", 0);
            }
            if (TextUtils.isEmpty(this.v)) {
                Logger.dd("PushEntity", "Not found notificaiton title for developer mode. Use the application name.");
                this.v = cn.jpush.android.ad.b.b(context);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("ad_content");
            if (!jSONObjectOptJSONObject.isNull("ad_content") && jSONObjectOptJSONObject3 != null) {
                a(jSONObjectOptJSONObject3);
            }
            if (jSONObjectOptJSONObject.has("n_badge_add_num")) {
                this.aj = Integer.valueOf(jSONObjectOptJSONObject.optInt("n_badge_add_num"));
            } else {
                this.aj = null;
            }
            this.au = jSONObjectOptJSONObject.optString("n_sound");
            this.av = jSONObjectOptJSONObject.optString("n_show_begin_time");
            this.aw = jSONObjectOptJSONObject.optString("n_show_end_time");
            this.w = jSONObjectOptJSONObject.optJSONArray("n_target_event");
        } catch (Throwable th) {
            Logger.ww("PushEntity", "parse notification failed:" + th.getMessage());
        }
    }

    public void a(String str) {
        this.bU = str;
    }

    public static void a(String str, String str2) {
        if (bX == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        bX.put(str, str2);
    }

    private void a(JSONObject jSONObject) {
        this.Y = true;
        this.Z = jSONObject.optString("e_url", "").trim();
        this.aa = jSONObject.optString("e_title", "").trim();
        if (!TextUtils.isEmpty(this.Z) && !cn.jpush.android.ad.b.c(this.Z)) {
            this.Z = JPushConstants.HTTPS_PRE + this.Z;
            Logger.i("PushEntity", "Add http to non-prefix url: " + this.Z);
        }
        this.ad = jSONObject.optInt("e_rich_type", 0);
        this.ac = jSONObject.optInt("e_jump_mode", 0);
        this.ae = jSONObject.optInt("e_show", 0);
        int i2 = this.ad;
        if (3 == i2 || 2 == i2 || 1 == i2) {
            this.af = n.a(jSONObject.optJSONArray("e_eres"));
        }
        this.ag = jSONObject.optString("from_num", "");
        this.ah = jSONObject.optString("to_num", "");
    }

    private static boolean a(int i2) {
        return 10 == i2 || 11 == i2 || 20 == i2 || 21 == i2 || 31 == i2 || 30 == i2;
    }
}
