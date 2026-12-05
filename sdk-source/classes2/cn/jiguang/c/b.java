package cn.jiguang.c;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ts.TsExtractor;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.api.ReportCallBack;
import cn.jiguang.ar.j;
import cn.jiguang.ar.n;
import cn.jiguang.ar.o;
import cn.jiguang.ar.u;
import cn.jiguang.ar.v;
import cn.jiguang.dy.JDynamicLoadBase;
import cn.jiguang.e.l;
import cn.jiguang.e.m;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.internal.JCoreHelperAction;
import cn.jiguang.q.e;
import cn.jiguang.q.i;
import cn.jiguang.r.f;
import cn.jiguang.t.g;
import cn.jiguang.z.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends JCoreHelperAction {
    public static List<Integer> a;
    private static final String[] b;
    private boolean c = false;

    public class a extends cn.jiguang.aq.b {
        private Context b;
        private Intent c;
        private String d;

        public a(Context context, Intent intent, String str) {
            this.b = context;
            this.d = str;
            this.c = intent;
            this.f60h = "JCoreHelper#PushReceiverAction";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            try {
                ActionManager.getInstance().handleMessage(this.b, this.d, this.c);
                b.this.a(this.b, this.c);
            } catch (Throwable th) {
                f.l("JCoreHelper", "[PushReceiverAction failed:]" + th.getMessage());
            }
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        a = arrayList;
        arrayList.add(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_SPLICE_INFO));
        a.add(18);
        a.add(13);
        a.add(52);
        a.add(30);
        a.add(55);
        a.add(98);
        a.add(7);
        a.add(111);
        a.add(99);
        a.add(104);
        a.add(119);
        a.add(120);
        a.add(121);
        a.add(123);
        a.add(100);
        a.add(76);
        a.add(42);
        a.add(89);
        a.add(90);
        a.add(92);
        a.add(95);
        a.add(102);
        a.add(108);
        a.add(109);
        a.add(111);
        a.add(116);
        a.add(122);
        a.add(73);
        a.add(128);
        a.add(64);
        a.add(25);
        a.add(66);
        a.add(75);
        a.add(76);
        a.add(77);
        a.add(78);
        a.add(83);
        a.add(105);
        a.add(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_HDMV_DTS));
        a.add(131);
        a.add(133);
        a.add(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_E_AC3));
        a.add(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_DTS_HD));
        a.add(137);
        a.add(Integer.valueOf(TsExtractor.TS_STREAM_TYPE_DTS));
        b = new String[]{"JDevice", "JWakeCmd", "JWake", "JCommon", "JArp", "JLocation"};
    }

    private static PackageInfo a(Context context, Object... objArr) {
        Object obj;
        if (context == null || objArr == null) {
            return null;
        }
        int iIntValue = 0;
        String str = "";
        if (objArr.length == 1) {
            obj = objArr[0];
            if (obj instanceof String) {
                str = (String) obj;
            } else if (obj instanceof Integer) {
                iIntValue = ((Integer) obj).intValue();
            }
        } else if (objArr.length > 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof String) {
                obj = objArr[1];
                if (obj instanceof Integer) {
                    str = (String) obj2;
                    iIntValue = ((Integer) obj).intValue();
                }
            }
        }
        return !TextUtils.isEmpty(str) ? o.a(context, str, iIntValue) : o.a(context, iIntValue);
    }

    private void b(Context context, String str) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("set_country", str);
            bundle.putString("sdk_type", JConstants.SDK_TYPE);
            f.c("JCoreHelper", "setCountry action:" + str + " countrybundle=" + bundle);
            cn.jiguang.a.a.a(context, "tcp_set_country", bundle);
        } catch (Throwable unused) {
        }
    }

    private static void c(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a8", bundle);
    }

    private static void d(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("sdk_type", str);
        cn.jiguang.a.a.a(context, "tcp_a9", bundle);
    }

    private static void e(Context context, String str, Bundle bundle) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (bundle != null) {
            try {
                f.c("JCoreHelper", "[handleConnectionChanged] connected: " + bundle.getBoolean("connected"));
            } catch (Throwable th) {
                f.i("JCoreHelper", "network change handler error, " + th.getMessage());
                return;
            }
        }
        v.a();
        Intent intent = new Intent();
        intent.setAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
            intent.putExtra("networkInfo", activeNetworkInfo);
            f.c("JCoreHelper", "networkInfo, available: " + activeNetworkInfo.isAvailable() + ", type: " + activeNetworkInfo.getType());
        }
        ActionManager.getInstance().handleMessage(context, str, intent);
        boolean z = JConstants.isCallInit.get();
        f.c("JCoreHelper", "networkInfo isCallInit: " + z);
        if (z) {
            cn.jiguang.i.a.a(context, "action_net_changed", bundle);
            cn.jiguang.a.a.a(context, "tcp_a15", bundle);
        }
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Bundle directHandle(Context context, String str, String str2, Bundle bundle) {
        if (cn.jiguang.q.f.a.a().a(bundle)) {
            return null;
        }
        return e.a().b(context, str, str2, bundle);
    }

    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onCommonMethod(Context context, String str, Object obj) {
        return cn.jiguang.i.a.a(context, str, obj);
    }

    /* JADX WARN: Code duplicated, block: B:228:0x03ac A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:92:0x01b3, B:94:0x01b6, B:96:0x01bc, B:85:0x018c, B:88:0x01a6, B:90:0x01ae, B:99:0x01cb, B:101:0x01ce, B:103:0x01d4, B:106:0x01e3, B:107:0x01e8, B:116:0x0204, B:119:0x020f, B:121:0x0212, B:123:0x0215, B:125:0x021e, B:127:0x0225, B:129:0x022c, B:131:0x0237, B:133:0x023f, B:137:0x0249, B:139:0x024c, B:141:0x0252, B:142:0x0279, B:146:0x028c, B:148:0x0290, B:150:0x0296, B:152:0x029d, B:153:0x02aa, B:155:0x02af, B:159:0x02ba, B:161:0x02bd, B:163:0x02c3, B:164:0x02d2, B:169:0x02de, B:171:0x02e2, B:173:0x02e8, B:175:0x02ee, B:176:0x02fe, B:178:0x0303, B:179:0x030a, B:182:0x0315, B:184:0x0319, B:186:0x031f, B:188:0x0325, B:192:0x0336, B:194:0x0339, B:196:0x033f, B:199:0x034a, B:201:0x034d, B:203:0x0353, B:204:0x0355, B:207:0x035e, B:209:0x0361, B:211:0x0367, B:214:0x0372, B:216:0x0375, B:218:0x037b, B:228:0x03ac, B:222:0x038b, B:224:0x038e, B:226:0x0394, B:231:0x03b8, B:233:0x03bc, B:235:0x03c2, B:237:0x03c9, B:239:0x03d0, B:240:0x03ee, B:241:0x03f9, B:242:0x0404, B:246:0x0413, B:248:0x0416, B:250:0x041c, B:252:0x0422, B:260:0x046a, B:263:0x0490, B:264:0x04a2, B:265:0x04a7, B:267:0x04b1, B:268:0x04b5, B:254:0x0443, B:256:0x0449, B:259:0x0466, B:269:0x04ba, B:273:0x04c6, B:275:0x04ca, B:279:0x04e6, B:281:0x04e9, B:284:0x04fa, B:286:0x04fe, B:289:0x0547, B:291:0x054a, B:293:0x0550, B:295:0x0558, B:297:0x055c, B:299:0x0562, B:300:0x0565, B:303:0x0573, B:304:0x0578, B:306:0x0583, B:308:0x058e, B:310:0x0592, B:311:0x059b, B:313:0x05a3, B:315:0x05a7, B:316:0x05b0, B:318:0x05b8, B:319:0x05c1, B:322:0x05c9, B:324:0x05cc, B:326:0x05d2, B:327:0x05e3, B:330:0x05ee, B:332:0x05f1, B:334:0x05f7, B:335:0x0608, B:338:0x0612, B:340:0x0615, B:342:0x061b, B:343:0x0628, B:346:0x0632, B:348:0x0635, B:350:0x063b, B:351:0x0648, B:354:0x0653, B:356:0x0657, B:357:0x0688, B:359:0x0697, B:362:0x06a2, B:364:0x06a6, B:366:0x06ac, B:368:0x06cb, B:370:0x06d0, B:371:0x06d7, B:373:0x06e2, B:377:0x06ed, B:379:0x06f0, B:381:0x06f6, B:385:0x0701, B:387:0x0705, B:389:0x070b, B:391:0x0711, B:395:0x0722, B:397:0x0726, B:399:0x072c, B:401:0x0732, B:403:0x0739, B:405:0x0740, B:408:0x076e, B:410:0x0772, B:413:0x077b, B:415:0x077e, B:417:0x0784, B:418:0x078f, B:422:0x079c, B:424:0x079f, B:426:0x07a5, B:429:0x07b5, B:431:0x07b8, B:433:0x07be, B:437:0x07d1, B:441:0x07d9, B:443:0x07e1, B:446:0x07fa, B:448:0x07fd, B:450:0x0803, B:465:0x0840, B:467:0x0843, B:469:0x0849, B:454:0x0823, B:456:0x0827, B:458:0x082d, B:460:0x0831, B:462:0x0835, B:470:0x0860, B:474:0x086d, B:476:0x0870, B:478:0x0876, B:479:0x088d, B:483:0x08a2, B:484:0x08b3, B:486:0x08be, B:490:0x08cd, B:492:0x08d0, B:494:0x08d6, B:496:0x08e5, B:500:0x08f2, B:502:0x08f6, B:504:0x08fa, B:506:0x0900, B:508:0x0907, B:513:0x093b, B:515:0x093f, B:517:0x0945, B:520:0x0954, B:522:0x0957, B:526:0x0964, B:528:0x0967, B:530:0x096d, B:532:0x0973, B:535:0x0980, B:538:0x098c, B:540:0x098f, B:542:0x0995, B:544:0x099b, B:550:0x09b6, B:547:0x09a9, B:551:0x09be, B:552:0x09c4, B:553:0x09ca, B:555:0x09d1, B:557:0x09d8, B:559:0x09df, B:561:0x09e6, B:563:0x09ed, B:564:0x09f3, B:565:0x09f9, B:566:0x09ff), top: B:576:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x0441 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x0443 A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:92:0x01b3, B:94:0x01b6, B:96:0x01bc, B:85:0x018c, B:88:0x01a6, B:90:0x01ae, B:99:0x01cb, B:101:0x01ce, B:103:0x01d4, B:106:0x01e3, B:107:0x01e8, B:116:0x0204, B:119:0x020f, B:121:0x0212, B:123:0x0215, B:125:0x021e, B:127:0x0225, B:129:0x022c, B:131:0x0237, B:133:0x023f, B:137:0x0249, B:139:0x024c, B:141:0x0252, B:142:0x0279, B:146:0x028c, B:148:0x0290, B:150:0x0296, B:152:0x029d, B:153:0x02aa, B:155:0x02af, B:159:0x02ba, B:161:0x02bd, B:163:0x02c3, B:164:0x02d2, B:169:0x02de, B:171:0x02e2, B:173:0x02e8, B:175:0x02ee, B:176:0x02fe, B:178:0x0303, B:179:0x030a, B:182:0x0315, B:184:0x0319, B:186:0x031f, B:188:0x0325, B:192:0x0336, B:194:0x0339, B:196:0x033f, B:199:0x034a, B:201:0x034d, B:203:0x0353, B:204:0x0355, B:207:0x035e, B:209:0x0361, B:211:0x0367, B:214:0x0372, B:216:0x0375, B:218:0x037b, B:228:0x03ac, B:222:0x038b, B:224:0x038e, B:226:0x0394, B:231:0x03b8, B:233:0x03bc, B:235:0x03c2, B:237:0x03c9, B:239:0x03d0, B:240:0x03ee, B:241:0x03f9, B:242:0x0404, B:246:0x0413, B:248:0x0416, B:250:0x041c, B:252:0x0422, B:260:0x046a, B:263:0x0490, B:264:0x04a2, B:265:0x04a7, B:267:0x04b1, B:268:0x04b5, B:254:0x0443, B:256:0x0449, B:259:0x0466, B:269:0x04ba, B:273:0x04c6, B:275:0x04ca, B:279:0x04e6, B:281:0x04e9, B:284:0x04fa, B:286:0x04fe, B:289:0x0547, B:291:0x054a, B:293:0x0550, B:295:0x0558, B:297:0x055c, B:299:0x0562, B:300:0x0565, B:303:0x0573, B:304:0x0578, B:306:0x0583, B:308:0x058e, B:310:0x0592, B:311:0x059b, B:313:0x05a3, B:315:0x05a7, B:316:0x05b0, B:318:0x05b8, B:319:0x05c1, B:322:0x05c9, B:324:0x05cc, B:326:0x05d2, B:327:0x05e3, B:330:0x05ee, B:332:0x05f1, B:334:0x05f7, B:335:0x0608, B:338:0x0612, B:340:0x0615, B:342:0x061b, B:343:0x0628, B:346:0x0632, B:348:0x0635, B:350:0x063b, B:351:0x0648, B:354:0x0653, B:356:0x0657, B:357:0x0688, B:359:0x0697, B:362:0x06a2, B:364:0x06a6, B:366:0x06ac, B:368:0x06cb, B:370:0x06d0, B:371:0x06d7, B:373:0x06e2, B:377:0x06ed, B:379:0x06f0, B:381:0x06f6, B:385:0x0701, B:387:0x0705, B:389:0x070b, B:391:0x0711, B:395:0x0722, B:397:0x0726, B:399:0x072c, B:401:0x0732, B:403:0x0739, B:405:0x0740, B:408:0x076e, B:410:0x0772, B:413:0x077b, B:415:0x077e, B:417:0x0784, B:418:0x078f, B:422:0x079c, B:424:0x079f, B:426:0x07a5, B:429:0x07b5, B:431:0x07b8, B:433:0x07be, B:437:0x07d1, B:441:0x07d9, B:443:0x07e1, B:446:0x07fa, B:448:0x07fd, B:450:0x0803, B:465:0x0840, B:467:0x0843, B:469:0x0849, B:454:0x0823, B:456:0x0827, B:458:0x082d, B:460:0x0831, B:462:0x0835, B:470:0x0860, B:474:0x086d, B:476:0x0870, B:478:0x0876, B:479:0x088d, B:483:0x08a2, B:484:0x08b3, B:486:0x08be, B:490:0x08cd, B:492:0x08d0, B:494:0x08d6, B:496:0x08e5, B:500:0x08f2, B:502:0x08f6, B:504:0x08fa, B:506:0x0900, B:508:0x0907, B:513:0x093b, B:515:0x093f, B:517:0x0945, B:520:0x0954, B:522:0x0957, B:526:0x0964, B:528:0x0967, B:530:0x096d, B:532:0x0973, B:535:0x0980, B:538:0x098c, B:540:0x098f, B:542:0x0995, B:544:0x099b, B:550:0x09b6, B:547:0x09a9, B:551:0x09be, B:552:0x09c4, B:553:0x09ca, B:555:0x09d1, B:557:0x09d8, B:559:0x09df, B:561:0x09e6, B:563:0x09ed, B:564:0x09f3, B:565:0x09f9, B:566:0x09ff), top: B:576:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x0449 A[Catch: all -> 0x01a2, TryCatch #0 {all -> 0x01a2, blocks: (B:92:0x01b3, B:94:0x01b6, B:96:0x01bc, B:85:0x018c, B:88:0x01a6, B:90:0x01ae, B:99:0x01cb, B:101:0x01ce, B:103:0x01d4, B:106:0x01e3, B:107:0x01e8, B:116:0x0204, B:119:0x020f, B:121:0x0212, B:123:0x0215, B:125:0x021e, B:127:0x0225, B:129:0x022c, B:131:0x0237, B:133:0x023f, B:137:0x0249, B:139:0x024c, B:141:0x0252, B:142:0x0279, B:146:0x028c, B:148:0x0290, B:150:0x0296, B:152:0x029d, B:153:0x02aa, B:155:0x02af, B:159:0x02ba, B:161:0x02bd, B:163:0x02c3, B:164:0x02d2, B:169:0x02de, B:171:0x02e2, B:173:0x02e8, B:175:0x02ee, B:176:0x02fe, B:178:0x0303, B:179:0x030a, B:182:0x0315, B:184:0x0319, B:186:0x031f, B:188:0x0325, B:192:0x0336, B:194:0x0339, B:196:0x033f, B:199:0x034a, B:201:0x034d, B:203:0x0353, B:204:0x0355, B:207:0x035e, B:209:0x0361, B:211:0x0367, B:214:0x0372, B:216:0x0375, B:218:0x037b, B:228:0x03ac, B:222:0x038b, B:224:0x038e, B:226:0x0394, B:231:0x03b8, B:233:0x03bc, B:235:0x03c2, B:237:0x03c9, B:239:0x03d0, B:240:0x03ee, B:241:0x03f9, B:242:0x0404, B:246:0x0413, B:248:0x0416, B:250:0x041c, B:252:0x0422, B:260:0x046a, B:263:0x0490, B:264:0x04a2, B:265:0x04a7, B:267:0x04b1, B:268:0x04b5, B:254:0x0443, B:256:0x0449, B:259:0x0466, B:269:0x04ba, B:273:0x04c6, B:275:0x04ca, B:279:0x04e6, B:281:0x04e9, B:284:0x04fa, B:286:0x04fe, B:289:0x0547, B:291:0x054a, B:293:0x0550, B:295:0x0558, B:297:0x055c, B:299:0x0562, B:300:0x0565, B:303:0x0573, B:304:0x0578, B:306:0x0583, B:308:0x058e, B:310:0x0592, B:311:0x059b, B:313:0x05a3, B:315:0x05a7, B:316:0x05b0, B:318:0x05b8, B:319:0x05c1, B:322:0x05c9, B:324:0x05cc, B:326:0x05d2, B:327:0x05e3, B:330:0x05ee, B:332:0x05f1, B:334:0x05f7, B:335:0x0608, B:338:0x0612, B:340:0x0615, B:342:0x061b, B:343:0x0628, B:346:0x0632, B:348:0x0635, B:350:0x063b, B:351:0x0648, B:354:0x0653, B:356:0x0657, B:357:0x0688, B:359:0x0697, B:362:0x06a2, B:364:0x06a6, B:366:0x06ac, B:368:0x06cb, B:370:0x06d0, B:371:0x06d7, B:373:0x06e2, B:377:0x06ed, B:379:0x06f0, B:381:0x06f6, B:385:0x0701, B:387:0x0705, B:389:0x070b, B:391:0x0711, B:395:0x0722, B:397:0x0726, B:399:0x072c, B:401:0x0732, B:403:0x0739, B:405:0x0740, B:408:0x076e, B:410:0x0772, B:413:0x077b, B:415:0x077e, B:417:0x0784, B:418:0x078f, B:422:0x079c, B:424:0x079f, B:426:0x07a5, B:429:0x07b5, B:431:0x07b8, B:433:0x07be, B:437:0x07d1, B:441:0x07d9, B:443:0x07e1, B:446:0x07fa, B:448:0x07fd, B:450:0x0803, B:465:0x0840, B:467:0x0843, B:469:0x0849, B:454:0x0823, B:456:0x0827, B:458:0x082d, B:460:0x0831, B:462:0x0835, B:470:0x0860, B:474:0x086d, B:476:0x0870, B:478:0x0876, B:479:0x088d, B:483:0x08a2, B:484:0x08b3, B:486:0x08be, B:490:0x08cd, B:492:0x08d0, B:494:0x08d6, B:496:0x08e5, B:500:0x08f2, B:502:0x08f6, B:504:0x08fa, B:506:0x0900, B:508:0x0907, B:513:0x093b, B:515:0x093f, B:517:0x0945, B:520:0x0954, B:522:0x0957, B:526:0x0964, B:528:0x0967, B:530:0x096d, B:532:0x0973, B:535:0x0980, B:538:0x098c, B:540:0x098f, B:542:0x0995, B:544:0x099b, B:550:0x09b6, B:547:0x09a9, B:551:0x09be, B:552:0x09c4, B:553:0x09ca, B:555:0x09d1, B:557:0x09d8, B:559:0x09df, B:561:0x09e6, B:563:0x09ed, B:564:0x09f3, B:565:0x09f9, B:566:0x09ff), top: B:576:0x0070 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0465  */
    /* JADX WARN: Code duplicated, block: B:507:0x0905  */
    /* JADX WARN: Code duplicated, block: B:659:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:256:0x0449, please report this as an issue */
    @Override // cn.jiguang.internal.JCoreHelperAction
    public Object onEvent(Context context, String str, int i2, String str2, Bundle bundle, Object... objArr) {
        String str3;
        Object obj;
        String str4;
        Runnable runnable;
        Object obj2;
        String str5;
        char c;
        Throwable th;
        String str6;
        Bundle bundle2;
        Object obj3;
        Object obj4;
        boolean zBooleanValue;
        String str7;
        String str8 = str2;
        try {
            cn.jiguang.ah.a.a(context, bundle);
            if (cn.jiguang.q.f.a.a().a(bundle)) {
                return null;
            }
            Context contextA = cn.jiguang.ar.d.a(context);
            Boolean boolA = a(i2);
            if (boolA != null && !boolA.booleanValue()) {
                str3 = "isFromJCore";
                try {
                    cn.jiguang.ao.b.a().a(contextA, str, i2, str2, bundle, objArr);
                    String str9 = "NORMAL_TASK";
                    boolean zBooleanValue2 = false;
                    try {
                        try {
                            try {
                                switch (i2) {
                                    case 0:
                                        c(contextA, str);
                                        return null;
                                    case 1:
                                        d(contextA, str);
                                        return null;
                                    case 2:
                                        b(contextA, str8, bundle);
                                        return null;
                                    case 3:
                                        a(contextA, str, str8, bundle);
                                        return null;
                                    case 4:
                                        return cn.jiguang.d.a.b(contextA);
                                    case 5:
                                        return cn.jiguang.d.a.d(contextA);
                                    case 6:
                                        return cn.jiguang.d.a.h(contextA);
                                    case 7:
                                        return cn.jiguang.d.a.e(contextA);
                                    case 8:
                                        return cn.jiguang.d.a.i(contextA);
                                    case 9:
                                        a(contextA, str8);
                                        return null;
                                    case 10:
                                        a(contextA, str8, bundle);
                                        return null;
                                    case 11:
                                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                                            return null;
                                        }
                                        if (!TextUtils.isEmpty(str) && str.toLowerCase().equals("jpush")) {
                                            str8 = "MAJOR_TASK";
                                        } else if (Arrays.asList(b).contains(str8)) {
                                            str8 = "SCHEDULE_TASK";
                                        }
                                        cn.jiguang.aq.d.a(str8, (Runnable) objArr[0]);
                                        return null;
                                    case 12:
                                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Runnable)) {
                                            return null;
                                        }
                                        if (!TextUtils.isEmpty(str) && str.toLowerCase().equals("jpush")) {
                                            str9 = "MAJOR_TASK";
                                        }
                                        runnable = (Runnable) objArr[0];
                                        cn.jiguang.aq.d.a(str9, runnable);
                                        return null;
                                    case 13:
                                    case 32:
                                    case 33:
                                    case 35:
                                    case 36:
                                    case 38:
                                    case 44:
                                    case 45:
                                    case 47:
                                    case 57:
                                    case 64:
                                    case 65:
                                    case 69:
                                    case 87:
                                    case 100:
                                    case 104:
                                    case 113:
                                    case 114:
                                    default:
                                        return null;
                                    case 14:
                                        obj2 = (objArr == null || objArr.length <= 0) ? null : objArr[0];
                                        g.a(contextA, str, obj2);
                                        return null;
                                    case 15:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        Object obj5 = objArr[1];
                                        if (!(obj5 instanceof ReportCallBack)) {
                                            return null;
                                        }
                                        g.a(contextA, (JSONObject) objArr[0], (ReportCallBack) obj5);
                                        return null;
                                    case 16:
                                        str5 = "tcp_a3";
                                        a(contextA, str, bundle, str5);
                                        return null;
                                    case 17:
                                        str5 = "tcp_a5";
                                        a(contextA, str, bundle, str5);
                                        return null;
                                    case 18:
                                        if (objArr == null || objArr.length <= 2) {
                                            return null;
                                        }
                                        if (objArr.length > 3) {
                                            Object obj6 = objArr[3];
                                            if (obj6 instanceof Throwable) {
                                                th = (Throwable) obj6;
                                                c = 1;
                                            } else {
                                                c = 1;
                                                th = null;
                                            }
                                        } else {
                                            c = 1;
                                            th = null;
                                        }
                                        a(str, str2, ((Boolean) objArr[c]).booleanValue(), ((Integer) objArr[0]).intValue(), (String) objArr[2], th);
                                        return null;
                                    case 19:
                                        if (objArr != null && objArr.length > 0) {
                                            Object obj7 = objArr[0];
                                            if (obj7 instanceof Long) {
                                                return Long.valueOf(cn.jiguang.d.b.a(contextA, ((Long) obj7).longValue()));
                                            }
                                        }
                                        return Long.valueOf(cn.jiguang.d.b.b(contextA));
                                    case 20:
                                        return Long.valueOf(cn.jiguang.d.a.f(contextA));
                                    case 21:
                                        return Boolean.valueOf(cn.jiguang.d.b.a(contextA));
                                    case 22:
                                        l.a(contextA, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{cn.jiguang.e.g.ab().a(str8)});
                                        return null;
                                    case 23:
                                        JConstants.testCountry = str8;
                                        Bundle bundle3 = new Bundle();
                                        bundle3.putString("country", str8);
                                        a(contextA, JConstants.SDK_TYPE, "country", bundle3);
                                        return null;
                                    case 24:
                                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Integer)) {
                                            return null;
                                        }
                                        new Bundle().putInt("cmd", ((Integer) objArr[0]).intValue());
                                        str6 = "old_cmd";
                                        bundle2 = null;
                                        a(contextA, JConstants.SDK_TYPE, str6, bundle2);
                                        return null;
                                    case 25:
                                        return Integer.valueOf(cn.jiguang.a.a.d);
                                    case 26:
                                        if (objArr != null && objArr.length > 1) {
                                            Object obj8 = objArr[0];
                                            if ((obj8 instanceof JSONObject) && ((obj3 = objArr[1]) == null || (obj3 instanceof String))) {
                                                return cn.jiguang.d.a.a(contextA, (JSONObject) obj8, (String) obj3);
                                            }
                                        }
                                        if (objArr != null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                                            return null;
                                        }
                                        Bundle bundle4 = new Bundle();
                                        bundle4.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                                        a(contextA, JConstants.SDK_TYPE, "lbsenable", bundle4);
                                        return null;
                                    case 27:
                                        return objArr != null ? null : null;
                                    case 28:
                                        if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                                            return null;
                                        }
                                        Bundle bundle5 = new Bundle();
                                        bundle5.putLong("forenry", ((Long) objArr[0]).longValue());
                                        a(contextA, JConstants.SDK_TYPE, "lbsforenry", bundle5);
                                        return null;
                                    case 29:
                                        if (objArr == null) {
                                            return null;
                                        }
                                        if (!(objArr.length > 0) || !(objArr[0] instanceof Integer)) {
                                            return null;
                                        }
                                        Bundle bundle6 = new Bundle();
                                        bundle6.putInt("scence", ((Integer) objArr[0]).intValue());
                                        a(contextA, JConstants.SDK_TYPE, "notification_state", bundle6);
                                        return null;
                                    case 30:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj9 = objArr[0];
                                        if (obj9 instanceof Integer) {
                                            return a(contextA, ((Integer) obj9).intValue(), bundle);
                                        }
                                        return null;
                                    case 31:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj10 = objArr[0];
                                        if (!(obj10 instanceof Intent)) {
                                            return null;
                                        }
                                        cn.jiguang.aq.d.a("MAJOR_TASK", new a(contextA, (Intent) obj10, str));
                                        return null;
                                    case 34:
                                        return cn.jiguang.d.a.j(contextA);
                                    case 37:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj11 = objArr[0];
                                        if (!(obj11 instanceof Long)) {
                                            return null;
                                        }
                                        cn.jiguang.d.b.b(contextA, ((Long) obj11).longValue());
                                        return null;
                                    case 39:
                                        g.a(contextA, objArr != null ? objArr[0] : null);
                                        return null;
                                    case 40:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        Object obj12 = objArr[0];
                                        if (!(obj12 instanceof Boolean) || !(objArr[1] instanceof Long) || !(objArr[2] instanceof Long) || !(objArr[3] instanceof Integer)) {
                                            return null;
                                        }
                                        cn.jiguang.a.a.a(contextA, ((Boolean) obj12).booleanValue(), ((Long) objArr[1]).longValue(), ((Long) objArr[2]).longValue(), ((Integer) objArr[3]).intValue(), true);
                                        return null;
                                    case 41:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        Object obj13 = objArr[0];
                                        if (!(obj13 instanceof String)) {
                                            return null;
                                        }
                                        Object obj14 = objArr[1];
                                        if (obj14 instanceof JSONObject) {
                                            return Boolean.valueOf(j.a((String) obj13, (JSONObject) obj14));
                                        }
                                        return null;
                                    case 42:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj15 = objArr[0];
                                        if (obj15 instanceof String) {
                                            return j.a((String) obj15);
                                        }
                                        return null;
                                    case 43:
                                        return cn.jiguang.d.a.b();
                                    case 46:
                                        return Integer.valueOf(cn.jiguang.d.a.k(contextA));
                                    case 48:
                                        cn.jiguang.t.e.a(contextA);
                                        return null;
                                    case 49:
                                        return Boolean.TRUE;
                                    case 50:
                                        str5 = "tcp_a4";
                                        a(contextA, str, bundle, str5);
                                        return null;
                                    case 51:
                                        if (objArr == null || objArr.length != 1 || !(objArr[0] instanceof Integer)) {
                                            return null;
                                        }
                                        cn.jiguang.e.g<Integer> gVarS = cn.jiguang.e.g.S();
                                        Integer num = (Integer) objArr[0];
                                        num.intValue();
                                        l.a(contextA, (cn.jiguang.e.g<?>[]) new cn.jiguang.e.g[]{gVarS.a(num)});
                                        return null;
                                    case 52:
                                        a(bundle);
                                        return null;
                                    case 53:
                                        return Boolean.valueOf(cn.jiguang.q.c.a().a(contextA));
                                    case 54:
                                        if (objArr == null || objArr.length <= 2) {
                                            return null;
                                        }
                                        String str10 = (String) objArr[0];
                                        int iIntValue = ((Integer) objArr[1]).intValue();
                                        int iIntValue2 = ((Integer) objArr[2]).intValue();
                                        Bundle bundle7 = new Bundle();
                                        bundle7.putString("name", str10);
                                        bundle7.putInt("custom", iIntValue);
                                        bundle7.putInt("dynamic", iIntValue2);
                                        cn.jiguang.i.a.a(contextA, "set_sdktype_info", bundle7);
                                        return null;
                                    case 55:
                                        a(contextA, bundle);
                                        return null;
                                    case 56:
                                        if ("resume".equals(str8)) {
                                            if (!JConstants.isInstrumentationHookFailed) {
                                                return null;
                                            }
                                            PushSA.getInstance().onResume(contextA);
                                            return null;
                                        }
                                        if ("pause".equals(str8)) {
                                            if (!JConstants.isInstrumentationHookFailed) {
                                                return null;
                                            }
                                            PushSA.getInstance().onPause(contextA);
                                            return null;
                                        }
                                        if ("kill".equals(str8)) {
                                            PushSA.getInstance().onKillProcess(contextA);
                                            return null;
                                        }
                                        if ("enable".equals(str8)) {
                                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Boolean)) {
                                                return null;
                                            }
                                            PushSA.getInstance().setStatEnable(((Boolean) objArr[0]).booleanValue());
                                            return null;
                                        }
                                        if ("s_timeout".equals(str8)) {
                                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof Long)) {
                                                return null;
                                            }
                                            PushSA.getInstance().setInterval(((Long) objArr[0]).longValue());
                                            return null;
                                        }
                                        if ("f_resume".equals(str8)) {
                                            if (objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                                                return null;
                                            }
                                            PushSA.getInstance().onFragmentResume(contextA, (String) objArr[0]);
                                            return null;
                                        }
                                        if (!"f_pause".equals(str8) || objArr == null || objArr.length <= 0 || !(objArr[0] instanceof String)) {
                                            return null;
                                        }
                                        PushSA.getInstance().onFragmentPause(contextA, (String) objArr[0]);
                                        return null;
                                    case 58:
                                        return Boolean.valueOf(cn.jiguang.d.a.l(contextA));
                                    case 59:
                                        str5 = "tcp_a20";
                                        a(contextA, str, bundle, str5);
                                        return null;
                                    case 60:
                                        String str11 = "unknown msg";
                                        if (objArr != null && objArr.length > 0) {
                                            Object obj16 = objArr[0];
                                            if (obj16 instanceof Boolean) {
                                                zBooleanValue2 = ((Boolean) obj16).booleanValue();
                                            }
                                        }
                                        if (objArr != null && objArr.length > 1) {
                                            Object obj17 = objArr[1];
                                            if (obj17 instanceof String) {
                                                str11 = (String) obj17;
                                            }
                                        }
                                        return Boolean.valueOf(JConstants.isAndroidQ(contextA, zBooleanValue2, str11));
                                    case 61:
                                        if (objArr == null || objArr.length <= 7) {
                                            return null;
                                        }
                                        int iIntValue3 = ((Integer) objArr[0]).intValue();
                                        JSONObject jSONObject = (JSONObject) objArr[1];
                                        ((Integer) objArr[3]).intValue();
                                        g.a(contextA, iIntValue3, jSONObject, (File) objArr[4], (Set<String>) objArr[5], (ReportCallBack) objArr[6], (String) objArr[7], jSONObject.toString());
                                        return null;
                                    case 62:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        e.a().a(contextA, (String) objArr[0], str8, bundle);
                                        return null;
                                    case 63:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        return e.a().a(contextA, (String) objArr[0], str2, bundle, (String) objArr[1]);
                                    case 66:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        int i3 = JConstants.SDK_VERSION_INT;
                                        if (i3 >= 250) {
                                            if (i3 >= 250) {
                                                obj4 = objArr[0];
                                                if (obj4 instanceof Integer) {
                                                    int iIntValue4 = ((Integer) obj4).intValue();
                                                    f.c("JCoreHelper", "new change fore:" + iIntValue4);
                                                    if (iIntValue4 != 0) {
                                                    }
                                                    a(contextA, zBooleanValue2, iIntValue4);
                                                    zBooleanValue = zBooleanValue2;
                                                }
                                            }
                                            f.c("JCoreHelper", "unkown change fore");
                                            return null;
                                        }
                                        Object obj18 = objArr[0];
                                        if (!(obj18 instanceof Boolean)) {
                                            if (i3 >= 250) {
                                                obj4 = objArr[0];
                                                if (obj4 instanceof Integer) {
                                                    int iIntValue5 = ((Integer) obj4).intValue();
                                                    f.c("JCoreHelper", "new change fore:" + iIntValue5);
                                                    zBooleanValue2 = iIntValue5 != 0;
                                                    a(contextA, zBooleanValue2, iIntValue5);
                                                    zBooleanValue = zBooleanValue2;
                                                }
                                            }
                                            f.c("JCoreHelper", "unkown change fore");
                                            return null;
                                        }
                                        zBooleanValue = ((Boolean) obj18).booleanValue();
                                        f.c("JCoreHelper", "old change fore:" + zBooleanValue);
                                        a(contextA, zBooleanValue, -1);
                                        boolean z = JConstants.isCallInit.get();
                                        f.c("JCoreHelper", "changeForegroudStat isCallInit=" + z + "foreground=" + zBooleanValue);
                                        if (!z) {
                                            return null;
                                        }
                                        if (zBooleanValue) {
                                            cn.jiguang.a.a.a(contextA, true, 0L);
                                            bundle2 = new Bundle();
                                            bundle2.putInt("scence", 1);
                                            str6 = "notification_state";
                                            a(contextA, JConstants.SDK_TYPE, str6, bundle2);
                                            return null;
                                        }
                                        if (!h.b().e()) {
                                            return null;
                                        }
                                        obj2 = null;
                                        g.a(contextA, (Object) null);
                                        g.a(contextA, str, obj2);
                                        return null;
                                    case 67:
                                    case 68:
                                    case 91:
                                    case 94:
                                        return cn.jiguang.q.g.a().a(i2);
                                    case 70:
                                        cn.jiguang.b.a.a().a(contextA);
                                        return null;
                                    case 71:
                                        cn.jiguang.b.a.a().b(contextA);
                                        return null;
                                    case 72:
                                        if (objArr == null || objArr.length != 4) {
                                            return null;
                                        }
                                        Object obj19 = objArr[0];
                                        if (!(obj19 instanceof String)) {
                                            return null;
                                        }
                                        Object obj20 = objArr[1];
                                        if (!(obj20 instanceof Integer) || !(objArr[2] instanceof Integer)) {
                                            return null;
                                        }
                                        a(contextA, (String) obj19, ((Integer) obj20).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue());
                                        return null;
                                    case 73:
                                        if (objArr != null && objArr.length > 0 && (objArr[0] instanceof Boolean)) {
                                            Bundle bundle8 = new Bundle();
                                            bundle8.putBoolean("enable", ((Boolean) objArr[0]).booleanValue());
                                            a(contextA, JConstants.SDK_TYPE, "set_wake_enable", bundle8);
                                        }
                                        if (bundle != null) {
                                            return null;
                                        }
                                        cn.jiguang.i.a.a(contextA, "waked", bundle);
                                        return null;
                                    case 74:
                                        if (bundle != null) {
                                            return null;
                                        }
                                        cn.jiguang.i.a.a(contextA, "waked", bundle);
                                        return null;
                                    case 75:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj21 = objArr[0];
                                        if (!(obj21 instanceof Runnable)) {
                                            return null;
                                        }
                                        cn.jiguang.aq.d.a("MAJOR_TASK", (Runnable) obj21);
                                        return null;
                                    case 76:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj22 = objArr[0];
                                        if (!(obj22 instanceof Runnable)) {
                                            return null;
                                        }
                                        cn.jiguang.aq.d.a("FUTURE_TASK", (Runnable) obj22);
                                        return null;
                                    case 77:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj23 = objArr[0];
                                        if (!(obj23 instanceof Runnable)) {
                                            return null;
                                        }
                                        runnable = (Runnable) obj23;
                                        cn.jiguang.aq.d.a(str9, runnable);
                                        return null;
                                    case 78:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj24 = objArr[0];
                                        if (!(obj24 instanceof Runnable)) {
                                            return null;
                                        }
                                        cn.jiguang.aq.d.a("SCHEDULE_TASK", (Runnable) obj24);
                                        return null;
                                    case 79:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        Object obj25 = objArr[0];
                                        if (!(obj25 instanceof String)) {
                                            return null;
                                        }
                                        Object obj26 = objArr[1];
                                        if (obj26 instanceof String) {
                                            return Boolean.valueOf(j.b((String) obj25, (String) obj26));
                                        }
                                        return null;
                                    case 80:
                                        e(contextA, str, bundle);
                                        return null;
                                    case 81:
                                        d(contextA, str, bundle);
                                        return null;
                                    case 82:
                                        return Boolean.FALSE;
                                    case 83:
                                        if (objArr == null || objArr.length <= 1) {
                                            return null;
                                        }
                                        Object obj27 = objArr[0];
                                        if (!(obj27 instanceof Runnable)) {
                                            return null;
                                        }
                                        Object obj28 = objArr[1];
                                        if (!(obj28 instanceof Integer)) {
                                            return null;
                                        }
                                        cn.jiguang.aq.d.a("DELAY_TASK", (Runnable) obj27, ((Integer) obj28).intValue());
                                        return null;
                                    case 84:
                                    case 85:
                                        return "";
                                    case 86:
                                        return cn.jiguang.q.b.a(contextA);
                                    case 88:
                                        if (objArr == null || objArr.length <= 0 || JConstants.SDK_VERSION_INT <= 284) {
                                            return null;
                                        }
                                        cn.jiguang.z.c.a().a(contextA, 20002, 0, (String) objArr[0]);
                                        return null;
                                    case 89:
                                    case 90:
                                        c(contextA, str8, bundle);
                                        return null;
                                    case 92:
                                        return cn.jiguang.a.a.c;
                                    case 93:
                                        if (objArr == null || objArr.length < 2) {
                                            return null;
                                        }
                                        Object obj29 = objArr[0];
                                        if (!(obj29 instanceof Thread)) {
                                            return null;
                                        }
                                        Object obj30 = objArr[1];
                                        if (!(obj30 instanceof Throwable)) {
                                            return null;
                                        }
                                        cn.jiguang.af.h.a().a((Thread) obj29, (Throwable) obj30);
                                        return null;
                                    case 95:
                                        return Boolean.valueOf(cn.jiguang.ar.a.a().l(contextA));
                                    case 96:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj31 = objArr[0];
                                        if (!(obj31 instanceof Boolean)) {
                                            return null;
                                        }
                                        boolean zBooleanValue3 = ((Boolean) obj31).booleanValue();
                                        f.d("JCoreHelper", "saveAuth：" + zBooleanValue3);
                                        cn.jiguang.ar.b.a(zBooleanValue3, true);
                                        a(contextA, zBooleanValue3);
                                        cn.jiguang.f.b.d(zBooleanValue3);
                                        return null;
                                    case 97:
                                        List<String> listA = cn.jiguang.f.b.A();
                                        return listA == null ? new ArrayList() : listA;
                                    case 98:
                                        return Boolean.valueOf(cn.jiguang.ar.b.a());
                                    case 99:
                                        return a(contextA, objArr);
                                    case 101:
                                        return cn.jiguang.ar.e.a(contextA);
                                    case 102:
                                        return Integer.valueOf(cn.jiguang.ar.h.a);
                                    case 103:
                                        if (objArr != null && objArr.length > 0) {
                                            Object obj32 = objArr[0];
                                        }
                                        return "";
                                    case 105:
                                        a(contextA, JConstants.SDK_TYPE, "open_log", bundle);
                                        return null;
                                    case 106:
                                        if (bundle == null) {
                                            return null;
                                        }
                                        bundle.putString("save_exception_data", str8);
                                        a(contextA, JConstants.SDK_TYPE, "save_exception_data", bundle);
                                        return null;
                                    case 107:
                                        return new cn.jiguang.ae.c().c(contextA);
                                    case 108:
                                        if (bundle == null) {
                                            return null;
                                        }
                                        a(contextA, "a7", bundle);
                                        return null;
                                    case 109:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj33 = objArr[0];
                                        if (!(obj33 instanceof Boolean)) {
                                            return null;
                                        }
                                        cn.jiguang.ar.b.a(contextA, ((Boolean) obj33).booleanValue());
                                        return null;
                                    case 110:
                                        if (!cn.jiguang.ar.b.b(contextA)) {
                                            cn.jiguang.a.a.c(contextA);
                                        }
                                        if (objArr == null && objArr.length > 0) {
                                            Object obj34 = objArr[0];
                                            if (!(obj34 instanceof Boolean)) {
                                                return null;
                                            }
                                            cn.jiguang.ar.b.c(contextA, ((Boolean) obj34).booleanValue());
                                            return null;
                                        }
                                    case 111:
                                        try {
                                            Bundle bundleA = cn.jiguang.v.c.a().a(contextA, str, bundle);
                                            if (bundleA == null || bundleA.isEmpty()) {
                                                return null;
                                            }
                                            str4 = "JCoreHelper";
                                            try {
                                                f.c(str4, "start send CMD_EVENT_SET_DATA_CONTROL");
                                                a(contextA, "a7", bundleA);
                                                return null;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                f.i(str4, "CMD_EVENT_SET_COLLECT_CONFIG throwable:" + th);
                                                return null;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str4 = "JCoreHelper";
                                        }
                                        break;
                                    case 112:
                                        cn.jiguang.z.c.a().a(contextA, 35, 0, "start to get");
                                        return null;
                                    case 115:
                                        return objArr == null ? null : null;
                                    case 116:
                                        return Boolean.valueOf(cn.jiguang.f.b.c(bundle.getInt("configID"), bundle.containsKey(str3) ? bundle.getBoolean(str3) : false));
                                    case 117:
                                        str7 = "a10";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case 118:
                                        cn.jiguang.aq.d.a("FUTURE_TASK", new Runnable() { // from class: cn.jiguang.c.b.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                JDynamicLoadBase.getInstance().deletePlugin(cn.jiguang.ar.d.a(), 1);
                                            }
                                        });
                                        return null;
                                    case 119:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj35 = objArr[0];
                                        if (!(obj35 instanceof Boolean)) {
                                            return null;
                                        }
                                        cn.jiguang.ar.b.g(contextA, ((Boolean) obj35).booleanValue());
                                        return null;
                                    case 120:
                                        if (objArr == null || objArr.length <= 0) {
                                            return null;
                                        }
                                        Object obj36 = objArr[0];
                                        if (!(obj36 instanceof Boolean)) {
                                            return null;
                                        }
                                        cn.jiguang.ar.b.b(contextA, ((Boolean) obj36).booleanValue());
                                        return null;
                                    case 121:
                                        return Boolean.valueOf(cn.jiguang.ar.b.d(contextA));
                                    case 122:
                                        cn.jiguang.ah.c.a().a(bundle);
                                        return null;
                                    case 123:
                                        return Boolean.valueOf(cn.jiguang.ah.c.a().a(contextA));
                                    case 124:
                                        cn.jiguang.q.c.a();
                                        return Boolean.valueOf(cn.jiguang.q.c.b());
                                    case 125:
                                        return Boolean.valueOf(cn.jiguang.ar.b.b(contextA));
                                    case 126:
                                        return Boolean.TRUE;
                                    case 127:
                                        cn.jiguang.q.c.a();
                                        return Boolean.valueOf(cn.jiguang.q.c.c());
                                    case 128:
                                        b(contextA, str8);
                                        return null;
                                    case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                                        str7 = "tcp_a26";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                                        if (bundle == null) {
                                            return null;
                                        }
                                        boolean z2 = bundle.getBoolean("enable", false);
                                        bundle.getBoolean("upload", false);
                                        m.a(contextA, z2);
                                        str7 = "a13";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case 131:
                                        return cn.jiguang.r.a.a(contextA);
                                    case 132:
                                        str7 = "tcp_a28";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case 133:
                                        return cn.jiguang.f.b.a(bundle, objArr);
                                    case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                                        d.a(contextA, str, str8, bundle, objArr);
                                        return null;
                                    case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                                        if (bundle == null) {
                                            return null;
                                        }
                                        str7 = "a14";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case TsExtractor.TS_STREAM_TYPE_DTS_HD /* 136 */:
                                        return cn.jiguang.v.b.b();
                                    case 137:
                                        if (bundle == null) {
                                            return null;
                                        }
                                        str7 = "a15";
                                        a(contextA, str7, bundle);
                                        return null;
                                    case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                                        return c.a(contextA, str, str8, bundle, objArr);
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable unused) {
                            return null;
                        }
                    } catch (Throwable th5) {
                        obj = th5;
                        str3 = "JCoreHelper";
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str3 = "JCoreHelper";
                }
            }
            return boolA;
        } catch (Throwable th7) {
            th = th7;
            str3 = "JCoreHelper";
        }
        obj = th;
        f.i(str3, "onEvent:" + obj);
        return null;
    }

    private static Bundle a(Context context, int i2, Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            if (i2 == 4096) {
                if (bundle != null) {
                    a(context, cn.jiguang.q.a.a(bundle, "arg1"));
                }
                return bundle2;
            }
            if (i2 == 4098) {
                JCoreManager.init(context);
                return bundle2;
            }
            switch (i2) {
                case 36864:
                    a(bundle);
                    return null;
                case 36865:
                    if (JCoreManager.isInternal()) {
                        JConstants.testAndroidQ();
                    }
                    return null;
                default:
                    return null;
            }
        } catch (Throwable th) {
            f.l("JCoreHelper", "si e:" + th);
            return null;
        }
    }

    private void c(Context context, String str, Bundle bundle) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("bundle", u.a(bundle));
            jSONObject.put("action", str);
            cn.jiguang.z.c.a().a(context, 2010, 0, jSONObject.toString());
        } catch (Throwable unused) {
        }
    }

    private static void d(Context context, String str, Bundle bundle) {
        if (bundle != null) {
            try {
                boolean z = bundle.getBoolean("sdk_banned");
                f.c("JCoreHelper", "[handleSdkBannedStatusChanged] sdk banned: " + z);
                if (z) {
                    c(context, str);
                    cn.jiguang.ad.b.a().b(AacUtil.AAC_ELD_MAX_RATE_BYTES_PER_SECOND);
                } else {
                    d(context, str);
                }
            } catch (Throwable th) {
                f.i("JCoreHelper", "network change handler error, " + th.getMessage());
            }
        }
    }

    public void b(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.b(context, str, bundle);
    }

    private Boolean a(int i2) {
        if (!a.contains(Integer.valueOf(i2))) {
            if (cn.jiguang.q.h.b()) {
                if (i2 == 82) {
                    return Boolean.TRUE;
                }
                return null;
            }
            if (i.a()) {
                return null;
            }
        }
        return Boolean.FALSE;
    }

    public static String a(Context context) {
        Pair<String, Long> pairD = cn.jiguang.q.a.d(context);
        return (pairD == null || u.a((String) pairD.first)) ? "" : (String) pairD.first;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, Intent intent) {
        boolean zIsPowerSaveMode;
        Bundle extras;
        f.c("JCoreHelper", "[handleReceiverIntent]:" + intent.getAction());
        cn.jiguang.i.a.a(context, "get_receiver", intent);
        String action = intent.getAction();
        if (action == null) {
            f.i("JCoreHelper", "onReceive empty action");
            return;
        }
        if (action.equals("android.intent.action.USER_PRESENT")) {
            return;
        }
        if (action.equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo == null) {
                f.i("JCoreHelper", "Not found networkInfo");
                return;
            }
            f.c("JCoreHelper", "Connection state changed to - " + networkInfo.toString());
            if (2 == networkInfo.getType() || 3 == networkInfo.getType()) {
                f.c("JCoreHelper", "MMS or SUPL network state change, to do nothing!");
                return;
            }
            boolean booleanExtra = intent.getBooleanExtra("noConnectivity", false);
            Bundle extras2 = intent.getExtras();
            if (extras2 == null) {
                extras2 = new Bundle();
            }
            if (booleanExtra) {
                f.c("JCoreHelper", "No any network is connected");
                extras2.putBoolean("connected", false);
            } else {
                try {
                    if (NetworkInfo.State.CONNECTED == networkInfo.getState()) {
                        f.c("JCoreHelper", "Network is connected.");
                        extras2.putBoolean("connected", true);
                    } else if (NetworkInfo.State.DISCONNECTED == networkInfo.getState()) {
                        f.c("JCoreHelper", "Network is disconnected.");
                        extras2.putBoolean("connected", false);
                    } else {
                        f.c("JCoreHelper", "other network state - " + networkInfo.getState() + ". Do nothing.");
                    }
                } catch (Throwable unused) {
                    extras2.putBoolean("connected", n.a());
                }
            }
            cn.jiguang.a.a.a(context, "tcp_a15", extras2);
            return;
        }
        if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED") || action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            if (powerManager != null) {
                try {
                    if (action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                        zIsPowerSaveMode = powerManager.isDeviceIdleMode();
                    } else {
                        zIsPowerSaveMode = action.equals("android.os.action.POWER_SAVE_MODE_CHANGED") ? powerManager.isPowerSaveMode() : true;
                    }
                    if (zIsPowerSaveMode) {
                        return;
                    }
                    f.c("JCoreHelper", "doze or powersave mode exit.");
                    cn.jiguang.a.a.a(context, true, 0L);
                    return;
                } catch (Throwable th) {
                    f.l("JCoreHelper", "handle DEVICE_IDLE_MODE_CHANGED or POWER_SAVE_MODE_CHANGED fail:" + th);
                    return;
                }
            }
            return;
        }
        if (!action.equals("noti_open_proxy")) {
            if (!cn.jiguang.ah.c.e.equals(action) || (extras = intent.getExtras()) == null) {
                return;
            }
            cn.jiguang.ah.c.a().b(extras.getString("data"));
            return;
        }
        if (intent.getBooleanExtra("debug_notification", false)) {
            String stringExtra = intent.getStringExtra("toastText");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            Toast toastMakeText = Toast.makeText(context, stringExtra, 0);
            try {
                View view = toastMakeText.getView();
                if (view instanceof LinearLayout) {
                    View childAt = ((LinearLayout) view).getChildAt(0);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        if (!u.a(stringExtra)) {
                            textView.setText(stringExtra);
                        }
                        textView.setTextSize(13.0f);
                    }
                }
            } catch (Exception unused2) {
            }
            toastMakeText.show();
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:49:0x008e
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static void a(android.content.Context r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.c.b.a(android.content.Context, android.os.Bundle):void");
    }

    public static void a(Context context, String str) {
        cn.jiguang.q.a.a(context, str);
    }

    public static void a(Context context, String str, int i2, int i3, int i4) {
        Bundle bundle = new Bundle();
        bundle.putString("name", str);
        bundle.putInt("custom", i2);
        bundle.putInt("dynamic", i3);
        bundle.putInt("sdk_v", i4);
        cn.jiguang.i.a.a(context, "set_sdktype_info", bundle);
    }

    public static void a(Context context, String str, Bundle bundle) {
        cn.jiguang.a.a.a(context, str, bundle);
        cn.jiguang.q.m.b(context);
    }

    public static void a(Context context, String str, Bundle bundle, String str2) {
        if (bundle != null) {
            bundle.putString("sdk_type", str);
            cn.jiguang.a.a.a(context, str2, bundle);
        }
    }

    public static void a(Context context, String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        f.d("JCoreHelper", "runActionWithService action:" + str2);
        bundle.putString("sdk_type", str);
        bundle.putString("internal_action", str2);
        cn.jiguang.a.a.a(context, "a3", bundle);
    }

    public static void a(Context context, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("is_auth", z);
            a(context, "set_auth", bundle);
        } catch (Throwable th) {
            f.j("JCoreHelper", "sendSaveAuth error:" + th);
        }
    }

    public void a(Context context, boolean z, int i2) {
        f.c("JCoreHelper", "changeForegroudStat:" + z + ", userActiveType:" + i2);
        long jA = cn.jiguang.v.b.a(z, i2);
        long jA2 = cn.jiguang.v.b.a();
        f.c("JCoreHelper", "cache foreground state, foreground:" + z + ", seq:" + jA + ", elapsedTime:" + jA2);
        Bundle bundle = new Bundle();
        bundle.putBoolean(DownloadService.KEY_FOREGROUND, z);
        bundle.putInt("user_type", i2);
        bundle.putLong("foreground_elapsed_time", jA2);
        cn.jiguang.a.a.a(context, "a4", bundle);
    }

    public static void a(Bundle bundle) {
    }

    private static void a(String str, String str2, boolean z, int i2, String str3, Throwable th) {
        cn.jiguang.r.c.a(str, str2, z, i2, str3, th);
    }
}
