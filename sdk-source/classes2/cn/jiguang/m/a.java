package cn.jiguang.m;

import android.accounts.AccountManager;
import android.accounts.AuthenticatorDescription;
import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jiguang.ar.h;
import cn.jiguang.ar.w;
import cn.jiguang.p.e;
import cn.jiguang.q.l;
import cn.jiguang.r.f;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends cn.jiguang.aq.b {
    private static long e;
    private Context a;
    private cn.jiguang.n.a b;
    private String c;
    private final HashMap<String, Boolean> d = new HashMap<>();

    /* JADX INFO: renamed from: cn.jiguang.m.a$a, reason: collision with other inner class name */
    public static class C0023a extends cn.jiguang.aq.b {
        private Context a;

        public C0023a(Context context) {
            this.a = context;
            this.f60h = "JWake#RequestConfigAction";
        }

        @Override // cn.jiguang.aq.b
        public void a() {
            a.e(this.a);
        }
    }

    public a(Context context, String str) {
        this.a = context;
        this.c = str;
        this.f60h = "JWake";
    }

    private static Intent a(String str, int i2) throws URISyntaxException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Intent uri = Intent.parseUri(str, i2);
        Intent intent = new Intent(uri);
        uri.addCategory("android.intent.category.BROWSABLE");
        uri.setComponent(null);
        uri.setSelector(null);
        return intent;
    }

    public static Integer b() {
        return 1;
    }

    public static Object c(Context context) {
        boolean zC = cn.jiguang.h.b.c(context);
        f.c("JWake", "isActionUserEnable :" + zC);
        return Boolean.valueOf(zC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cn.jiguang.n.a e(Context context) {
        try {
            JSONObject jSONObjectA = cn.jiguang.p.b.a(context);
            if (jSONObjectA == null) {
                return null;
            }
            cn.jiguang.p.b.a(context, w.b(jSONObjectA.toString()));
            return cn.jiguang.p.b.a(context, jSONObjectA);
        } catch (Throwable th) {
            f.i("JWake", "[requestConfigNow] failed:" + th.getMessage());
            return null;
        }
    }

    public static Object a(Context context, Object obj) {
        if (!(obj instanceof List)) {
            return obj;
        }
        return cn.jiguang.p.c.a(cn.jiguang.p.b.b(context), (List<String>) obj);
    }

    public static void b(Context context) {
        a(context);
    }

    private boolean c() {
        boolean zC = cn.jiguang.h.b.c(this.a);
        f.c("JWake", "isActionUserEnable :" + zC);
        return zC;
    }

    @TargetApi(15)
    private List<cn.jiguang.n.c> d() {
        HashMap<String, cn.jiguang.n.c> mapA = cn.jiguang.p.c.a(this.a);
        return a(mapA, cn.jiguang.p.c.a(this.a, mapA), false);
    }

    public static List<cn.jiguang.n.c> a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.c> list) {
        if (cn.jiguang.q.c.c()) {
            f.c("JWake", "is only JOperate sdk cmd");
            return new ArrayList();
        }
        if (list == null) {
            return new ArrayList();
        }
        a aVar2 = new a(context, TtmlNode.START);
        aVar2.b = aVar;
        HashMap<String, cn.jiguang.n.c> map = new HashMap<>();
        for (int i2 = 0; i2 < list.size(); i2++) {
            cn.jiguang.n.c cVar = list.get(i2);
            if (cVar != null) {
                map.put(cVar.a, cVar);
            }
        }
        List<cn.jiguang.n.c> listA = aVar2.a(map, (HashMap<String, cn.jiguang.n.c>) null, true);
        f.c("JWake", "cmdPrepareWakeTargets:" + listA);
        if (listA == null) {
            listA = new ArrayList<>();
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            cn.jiguang.n.c cVar2 = list.get(i3);
            if (cVar2 != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= listA.size()) {
                        cVar2.f229g = 4;
                        listA.add(cVar2);
                        break;
                    }
                    cn.jiguang.n.c cVar3 = listA.get(i4);
                    cVar3.f229g = 4 | cVar3.f229g;
                    if (cVar2.a == cVar3.a) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return listA;
    }

    private static boolean b(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (!str.startsWith("content://")) {
                str = "content://" + str;
            }
            Uri uri = Uri.parse(str);
            f.c("JWake", " provider: " + str + ", uri: " + uri);
            if (context.getApplicationContext().getContentResolver().insert(uri, new ContentValues()) != null) {
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x038e  */
    /* JADX WARN: Code duplicated, block: B:129:0x039c  */
    /* JADX WARN: Code duplicated, block: B:131:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:132:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:134:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:137:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:138:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:144:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:148:0x0406  */
    /* JADX WARN: Code duplicated, block: B:150:0x0411  */
    /* JADX WARN: Code duplicated, block: B:158:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x0473  */
    /* JADX WARN: Code duplicated, block: B:167:0x0475  */
    /* JADX WARN: Code duplicated, block: B:180:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:185:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:186:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:188:0x04eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:195:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:203:0x0564  */
    /* JADX WARN: Code duplicated, block: B:205:0x056f  */
    /* JADX WARN: Code duplicated, block: B:208:0x0591 A[Catch: all -> 0x0628, TRY_LEAVE, TryCatch #5 {all -> 0x0628, blocks: (B:206:0x0571, B:208:0x0591), top: B:260:0x0571 }] */
    /* JADX WARN: Code duplicated, block: B:212:0x05a1 A[Catch: all -> 0x05b1, TryCatch #11 {all -> 0x05b1, blocks: (B:210:0x059b, B:212:0x05a1), top: B:272:0x059b }] */
    /* JADX WARN: Code duplicated, block: B:220:0x05cc A[Catch: all -> 0x05dc, TryCatch #20 {all -> 0x05dc, blocks: (B:218:0x05bf, B:220:0x05cc, B:223:0x05de, B:225:0x05f0, B:227:0x05f6, B:228:0x05f9), top: B:290:0x05bf }] */
    /* JADX WARN: Code duplicated, block: B:225:0x05f0 A[Catch: all -> 0x05dc, TryCatch #20 {all -> 0x05dc, blocks: (B:218:0x05bf, B:220:0x05cc, B:223:0x05de, B:225:0x05f0, B:227:0x05f6, B:228:0x05f9), top: B:290:0x05bf }] */
    /* JADX WARN: Code duplicated, block: B:232:0x060a A[Catch: all -> 0x0610, TryCatch #9 {all -> 0x0610, blocks: (B:230:0x0601, B:232:0x060a, B:235:0x0612), top: B:268:0x0601 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x0630  */
    /* JADX WARN: Code duplicated, block: B:242:0x0669 A[EDGE_INSN: B:242:0x0669->B:243:0x066d BREAK  A[LOOP:3: B:204:0x056d->B:241:0x065f], PHI: r25 r28
  0x0669: PHI (r25v2 java.util.HashMap) = (r25v1 java.util.HashMap), (r25v3 java.util.HashMap) binds: [B:202:0x0562, B:308:0x0669] A[DONT_GENERATE, DONT_INLINE]
  0x0669: PHI (r28v10 java.lang.String) = (r28v9 java.lang.String), (r28v11 java.lang.String) binds: [B:202:0x0562, B:308:0x0669] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:254:0x044a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x04df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x0669 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x03fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0560 A[EDGE_INSN: B:313:0x0560->B:201:0x0560 BREAK  A[LOOP:4: B:149:0x040f->B:200:0x054c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0560 A[EDGE_INSN: B:314:0x0560->B:201:0x0560 BREAK  A[LOOP:4: B:149:0x040f->B:200:0x054c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x054c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x054c A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:131:0x03a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:212:0x05a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:220:0x05cc, please report this as an issue */
    public static List<cn.jiguang.n.b> a(Context context, List<cn.jiguang.n.c> list) {
        String str;
        boolean z;
        JSONObject jSONObject;
        Iterator<cn.jiguang.n.c> it;
        int i2;
        int i3;
        int i4;
        String[] strArrSplit;
        int length;
        int i5;
        String str2;
        Intent intent;
        boolean z2;
        ArrayList arrayList;
        HashMap map;
        int i6;
        String str3;
        boolean zBindService;
        int i7;
        boolean z3;
        int i8;
        HashMap map2;
        String str4;
        String[] strArrSplit2;
        int length2;
        int i9;
        String str5;
        String str6;
        boolean zEquals;
        boolean z4;
        String strB;
        Cursor cursorQuery;
        int i10;
        HashMap<Integer, Integer> map3;
        int i11;
        int i12;
        boolean z5;
        Object obj;
        boolean z6;
        Intent intent2;
        String str7 = "content://";
        String str8 = "fail to start instrumentation caused by: ";
        if (cn.jiguang.q.c.c()) {
            f.c("JWake", "is only JOperate sdk wake");
            return null;
        }
        f.c("JWake", "[wake] wakeTargets:" + list);
        cn.jiguang.h.b.b(context, "JWake");
        cn.jiguang.h.b.b(context);
        if (list == null || list.size() <= 0) {
            f.i("JWake", "there are no wakeTarget");
            return null;
        }
        HashMap map4 = new HashMap();
        map4.put("from_package", context.getPackageName());
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("di", h.b(context));
        } catch (Throwable unused) {
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<cn.jiguang.n.c> it2 = list.iterator();
        while (it2.hasNext()) {
            cn.jiguang.n.c next = it2.next();
            f.c("JWake", "start wake target:" + next);
            if (next == null) {
                str = "wakeTarget is null, continue another wake";
            } else if (next.c == 2) {
                str = "command this app is not allow to wake package:" + next.a + ",service:" + next.b;
            } else {
                try {
                    if (!TextUtils.isEmpty(next.l)) {
                        jSONObject2.put("u_extra", next.l);
                    }
                    map4.put("jg_extras", jSONObject2.toString());
                } catch (Throwable unused2) {
                }
                cn.jiguang.n.b bVar = new cn.jiguang.n.b();
                bVar.a = next.a;
                String str9 = "type";
                if ((next.f229g & 1) == 0 || next.e == null || cn.jiguang.p.a.a(context)) {
                    z = false;
                } else {
                    try {
                        Bundle bundleA = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                        bundleA.putInt("type", 8);
                        Intent intent3 = next.e;
                        boolean zA = a(context, bundleA, intent3);
                        if (!zA && (intent2 = next.f) != null) {
                            f.c("JWake", "will wake backupActivity:" + intent2);
                            zA = a(context, bundleA, intent2);
                            intent3 = intent2;
                        }
                        if (zA) {
                            try {
                                f.c("JWake", "use ACTIVITY wake up ,start activity:" + next.a + "," + intent3);
                                bVar.b.put(8, 1);
                                z6 = true;
                            } catch (Throwable th) {
                                obj = th;
                                z6 = true;
                                f.c("JWake", "Fail to start activity caused by:" + obj);
                                bVar.b.put(8, 101);
                            }
                        } else {
                            bVar.b.put(8, 101);
                            z6 = false;
                        }
                    } catch (Throwable th2) {
                        obj = th2;
                        z6 = false;
                    }
                    z = z6;
                }
                if ((next.f229g & 2) != 0 && next.f230h != null) {
                    try {
                        AccountManager accountManager = (AccountManager) context.getSystemService("account");
                        if (accountManager != null) {
                            AuthenticatorDescription[] authenticatorTypes = accountManager.getAuthenticatorTypes();
                            int i13 = 0;
                            while (true) {
                                if (i13 >= authenticatorTypes.length) {
                                    z5 = false;
                                    break;
                                }
                                AuthenticatorDescription authenticatorDescription = authenticatorTypes[i13];
                                AuthenticatorDescription[] authenticatorDescriptionArr = authenticatorTypes;
                                if (authenticatorDescription.type.equals(next.f230h)) {
                                    Bundle bundleA2 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                    bundleA2.putInt("type", 16);
                                    accountManager.addAccount(authenticatorDescription.type, "cn.jiguang.sdk.wake", null, bundleA2, null, null, null);
                                    f.c("JWake", "use ACCOUNT wake up ,start add account to:" + authenticatorDescription.type);
                                    try {
                                        cn.jiguang.h.b.b(context, "JWake_account");
                                        z5 = true;
                                        z = true;
                                        break;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z = true;
                                        f.c("JWake", "Fail to add account  caused by:" + th);
                                        bVar.b.put(16, 101);
                                    }
                                } else {
                                    i13++;
                                    authenticatorTypes = authenticatorDescriptionArr;
                                }
                            }
                            if (z5) {
                                map3 = bVar.b;
                                i11 = 16;
                                i12 = 1;
                            } else {
                                f.c("JWake", "start add account failed ,not found the target type :" + next.f230h);
                                bVar.b.put(16, 103);
                            }
                        } else {
                            map3 = bVar.b;
                            i11 = 16;
                            i12 = 102;
                        }
                        map3.put(i11, i12);
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                if (z) {
                    f.c("JWake", "wake success, continue wake other target");
                    arrayList2.add(bVar);
                } else {
                    if ((next.f229g & 8) == 0 || TextUtils.isEmpty(next.f231i)) {
                        jSONObject = jSONObject2;
                        it = it2;
                    } else {
                        try {
                            String[] strArrSplit3 = next.f231i.split("&");
                            int length3 = strArrSplit3.length;
                            boolean z7 = z;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length3) {
                                    jSONObject = jSONObject2;
                                    it = it2;
                                    z = z7;
                                    break;
                                }
                                try {
                                    String str10 = strArrSplit3[i14];
                                    jSONObject = jSONObject2;
                                    try {
                                        try {
                                            Bundle bundleA3 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                            it = it2;
                                            try {
                                                bundleA3.putInt("type", 64);
                                                i10 = length3;
                                                try {
                                                    boolean zStartInstrumentation = context.startInstrumentation(new ComponentName(next.a, str10), null, bundleA3);
                                                    try {
                                                        f.c("JWake", "use INSTRUMENTATION wake up ,start instrumentation: " + next.a + ", " + str10 + ", state: " + zStartInstrumentation);
                                                        if (zStartInstrumentation) {
                                                            bVar.b.put(64, 1);
                                                            cn.jiguang.h.b.b(context, "JWakeinstrument");
                                                            z = zStartInstrumentation;
                                                        } else {
                                                            z7 = zStartInstrumentation;
                                                            try {
                                                                bVar.b.put(64, 102);
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f.c("JWake", str8 + th);
                                                                bVar.b.put(64, 101);
                                                            }
                                                            i14++;
                                                            jSONObject2 = jSONObject;
                                                            it2 = it;
                                                            length3 = i10;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        z7 = zStartInstrumentation;
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                i10 = length3;
                                                f.c("JWake", str8 + th);
                                                bVar.b.put(64, 101);
                                                i14++;
                                                jSONObject2 = jSONObject;
                                                it2 = it;
                                                length3 = i10;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            it = it2;
                                        }
                                        f.c("JWake", str8 + th);
                                        bVar.b.put(64, 101);
                                        i14++;
                                        jSONObject2 = jSONObject;
                                        it2 = it;
                                        length3 = i10;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        z = z7;
                                        f.c("JWake", str8 + th);
                                        bVar.b.put(64, 101);
                                        if (z) {
                                            f.c("JWake", "instrumentation wake success, continue wake other target");
                                            arrayList2.add(bVar);
                                        } else if ((next.f229g & 4) == 0) {
                                            arrayList2.add(bVar);
                                            f.c("JWake", "wake end, no service or provider wake, wakeType: " + next.f229g);
                                        } else {
                                            if (TextUtils.isEmpty(next.b)) {
                                                i2 = 0;
                                            } else if (next.c < 26) {
                                                i2 = 3;
                                            } else {
                                                i2 = 2;
                                            }
                                            if (!TextUtils.isEmpty(next.d)) {
                                                i2 |= 4;
                                            }
                                            i3 = i2;
                                            f.c("JWake", "use OLD wake up ,wake type is :" + i3);
                                            i4 = i3 & 2;
                                            if (i4 == 0) {
                                                strArrSplit = next.b.split("&");
                                                length = strArrSplit.length;
                                                i5 = 0;
                                                while (true) {
                                                    if (i5 >= length) {
                                                        str7 = str7;
                                                        str2 = str8;
                                                        map = map4;
                                                        arrayList = arrayList2;
                                                        str3 = str9;
                                                        break;
                                                    }
                                                    String str11 = strArrSplit[i5];
                                                    str2 = str8;
                                                    int i15 = length;
                                                    ComponentName componentName = new ComponentName(next.a, str11);
                                                    intent = new Intent();
                                                    intent.setComponent(componentName);
                                                    intent.setFlags(32);
                                                    Bundle bundleA4 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                                    String[] strArr = strArrSplit;
                                                    bundleA4.putInt(str9, 2);
                                                    intent.putExtras(bundleA4);
                                                    boolean zEquals2 = TextUtils.equals(str11, "cn.jpush.android.service.DaemonService");
                                                    z2 = !zEquals2;
                                                    arrayList = arrayList2;
                                                    map = map4;
                                                    if (i4 != 0) {
                                                        i6 = i4;
                                                        str3 = str9;
                                                        zBindService = context.getApplicationContext().bindService(intent, new b(context), 1);
                                                        if (zBindService) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map5 = bVar.b;
                                                        str7 = str7;
                                                        if (zBindService) {
                                                            i7 = 1;
                                                        } else {
                                                            i7 = 102;
                                                        }
                                                        map5.put(2, Integer.valueOf(i7));
                                                        f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z2);
                                                        if (!zBindService) {
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                    str7 = str7;
                                                    i6 = i4;
                                                    str3 = str9;
                                                    if ((i3 & 1) != 0) {
                                                        if (context.startService(intent) != null) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (z3) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map6 = bVar.b;
                                                        if (z3) {
                                                            i8 = 1;
                                                        } else {
                                                            i8 = 102;
                                                        }
                                                        map6.put(1, Integer.valueOf(i8));
                                                        f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                                        if (z3) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                    i5++;
                                                    str8 = str2;
                                                    length = i15;
                                                    strArrSplit = strArr;
                                                    arrayList2 = arrayList;
                                                    map4 = map;
                                                    i4 = i6;
                                                    str9 = str3;
                                                    str7 = str7;
                                                }
                                            } else {
                                                strArrSplit = next.b.split("&");
                                                length = strArrSplit.length;
                                                i5 = 0;
                                                while (true) {
                                                    if (i5 >= length) {
                                                        str7 = str7;
                                                        str2 = str8;
                                                        map = map4;
                                                        arrayList = arrayList2;
                                                        str3 = str9;
                                                        break;
                                                    }
                                                    String str12 = strArrSplit[i5];
                                                    str2 = str8;
                                                    int i16 = length;
                                                    ComponentName componentName2 = new ComponentName(next.a, str12);
                                                    intent = new Intent();
                                                    intent.setComponent(componentName2);
                                                    intent.setFlags(32);
                                                    Bundle bundleA5 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                                    String[] strArr2 = strArrSplit;
                                                    bundleA5.putInt(str9, 2);
                                                    intent.putExtras(bundleA5);
                                                    boolean zEquals3 = TextUtils.equals(str12, "cn.jpush.android.service.DaemonService");
                                                    z2 = !zEquals3;
                                                    arrayList = arrayList2;
                                                    map = map4;
                                                    if (i4 != 0) {
                                                        try {
                                                            i6 = i4;
                                                            try {
                                                                str3 = str9;
                                                                try {
                                                                    zBindService = context.getApplicationContext().bindService(intent, new b(context), 1);
                                                                    if (zBindService) {
                                                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                                                    }
                                                                    HashMap<Integer, Integer> map7 = bVar.b;
                                                                    str7 = str7;
                                                                    try {
                                                                        if (zBindService) {
                                                                            i7 = 1;
                                                                        } else {
                                                                            i7 = 102;
                                                                        }
                                                                        map7.put(2, Integer.valueOf(i7));
                                                                        f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z2);
                                                                        if (!zBindService) {
                                                                            break;
                                                                        }
                                                                        break;
                                                                    } catch (Throwable th11) {
                                                                        th = th11;
                                                                        f.i("JWake", "bindService throwable:" + th.getMessage());
                                                                        bVar.b.put(2, 101);
                                                                    }
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    str7 = str7;
                                                                }
                                                            } catch (Throwable th13) {
                                                                th = th13;
                                                                str3 = str9;
                                                                f.i("JWake", "bindService throwable:" + th.getMessage());
                                                                bVar.b.put(2, 101);
                                                                if ((i3 & 1) != 0) {
                                                                    try {
                                                                        if (context.startService(intent) != null) {
                                                                            z3 = true;
                                                                        } else {
                                                                            z3 = false;
                                                                        }
                                                                        if (z3) {
                                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                                        }
                                                                        HashMap<Integer, Integer> map8 = bVar.b;
                                                                        if (z3) {
                                                                            i8 = 1;
                                                                        } else {
                                                                            i8 = 102;
                                                                        }
                                                                        map8.put(1, Integer.valueOf(i8));
                                                                        f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                                                        if (z3) {
                                                                            break;
                                                                            if ((i3 & 4) != 0) {
                                                                                map2 = map;
                                                                                str4 = str7;
                                                                                break;
                                                                            }
                                                                            strArrSplit2 = next.d.split("&");
                                                                            length2 = strArrSplit2.length;
                                                                            i9 = 0;
                                                                            while (true) {
                                                                                if (i9 < length2) {
                                                                                    map2 = map;
                                                                                    str4 = str7;
                                                                                    break;
                                                                                }
                                                                                str5 = strArrSplit2[i9];
                                                                                try {
                                                                                    zEquals = TextUtils.equals(str5, next.a + ".DownloadProvider");
                                                                                    z4 = zEquals ^ true;
                                                                                    if (TextUtils.isEmpty(str5)) {
                                                                                        map2 = map;
                                                                                        str6 = str3;
                                                                                        str4 = str7;
                                                                                        i9++;
                                                                                        str7 = str4;
                                                                                        map = map2;
                                                                                        str3 = str6;
                                                                                    } else {
                                                                                        ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                                                                                        str4 = str7;
                                                                                        try {
                                                                                            if (!str5.startsWith(str4)) {
                                                                                                str5 = str4 + str5;
                                                                                            }
                                                                                            map2 = map;
                                                                                            str6 = str3;
                                                                                            try {
                                                                                                map2.put(str6, "4");
                                                                                                strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                                                                if (!TextUtils.isEmpty(strB)) {
                                                                                                    str5 = str5 + strB;
                                                                                                }
                                                                                                cursorQuery = contentResolver.query(Uri.parse(str5), null, null, null, null);
                                                                                                if (cursorQuery != null) {
                                                                                                    cursorQuery.close();
                                                                                                }
                                                                                                try {
                                                                                                    bVar.b.put(4, 1);
                                                                                                    if (!zEquals) {
                                                                                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                                                                                    }
                                                                                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z4);
                                                                                                    break;
                                                                                                } catch (Throwable th14) {
                                                                                                    th = th14;
                                                                                                    f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                                                    bVar.b.put(4, 101);
                                                                                                    i9++;
                                                                                                    str7 = str4;
                                                                                                    map = map2;
                                                                                                    str3 = str6;
                                                                                                }
                                                                                            } catch (Throwable th15) {
                                                                                                th = th15;
                                                                                            }
                                                                                        } catch (Throwable th16) {
                                                                                            th = th16;
                                                                                            map2 = map;
                                                                                            str6 = str3;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th17) {
                                                                                    th = th17;
                                                                                    map2 = map;
                                                                                    str6 = str3;
                                                                                    str4 = str7;
                                                                                }
                                                                                f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                                                bVar.b.put(4, 101);
                                                                                i9++;
                                                                                str7 = str4;
                                                                                map = map2;
                                                                                str3 = str6;
                                                                            }
                                                                            f.c("JWake", "wakeResult:" + bVar.toString());
                                                                            ArrayList arrayList3 = arrayList;
                                                                            arrayList3.add(bVar);
                                                                            arrayList2 = arrayList3;
                                                                            str7 = str4;
                                                                            map4 = map2;
                                                                            str8 = str2;
                                                                            jSONObject2 = jSONObject;
                                                                            it2 = it;
                                                                        }
                                                                    } catch (Throwable th18) {
                                                                        f.i("JWake", "startService throwable:" + th18.getMessage());
                                                                        bVar.b.put(1, 101);
                                                                    }
                                                                }
                                                                i5++;
                                                                str8 = str2;
                                                                length = i16;
                                                                strArrSplit = strArr2;
                                                                arrayList2 = arrayList;
                                                                map4 = map;
                                                                i4 = i6;
                                                                str9 = str3;
                                                                str7 = str7;
                                                            }
                                                        } catch (Throwable th19) {
                                                            th = th19;
                                                            i6 = i4;
                                                        }
                                                    } else {
                                                        str7 = str7;
                                                        i6 = i4;
                                                        str3 = str9;
                                                    }
                                                    if ((i3 & 1) != 0) {
                                                        if (context.startService(intent) != null) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (z3) {
                                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                                        }
                                                        HashMap<Integer, Integer> map9 = bVar.b;
                                                        if (z3) {
                                                            i8 = 1;
                                                        } else {
                                                            i8 = 102;
                                                        }
                                                        map9.put(1, Integer.valueOf(i8));
                                                        f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                                        if (z3) {
                                                            break;
                                                        }
                                                    }
                                                    i5++;
                                                    str8 = str2;
                                                    length = i16;
                                                    strArrSplit = strArr2;
                                                    arrayList2 = arrayList;
                                                    map4 = map;
                                                    i4 = i6;
                                                    str9 = str3;
                                                    str7 = str7;
                                                }
                                            }
                                            if ((i3 & 4) != 0) {
                                                map2 = map;
                                                str4 = str7;
                                                break;
                                            }
                                            strArrSplit2 = next.d.split("&");
                                            length2 = strArrSplit2.length;
                                            i9 = 0;
                                            while (true) {
                                                if (i9 < length2) {
                                                    map2 = map;
                                                    str4 = str7;
                                                    break;
                                                }
                                                str5 = strArrSplit2[i9];
                                                zEquals = TextUtils.equals(str5, next.a + ".DownloadProvider");
                                                z4 = zEquals ^ true;
                                                if (TextUtils.isEmpty(str5)) {
                                                    ContentResolver contentResolver2 = context.getApplicationContext().getContentResolver();
                                                    str4 = str7;
                                                    if (!str5.startsWith(str4)) {
                                                        str5 = str4 + str5;
                                                    }
                                                    map2 = map;
                                                    str6 = str3;
                                                    map2.put(str6, "4");
                                                    strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                                    if (!TextUtils.isEmpty(strB)) {
                                                        str5 = str5 + strB;
                                                    }
                                                    cursorQuery = contentResolver2.query(Uri.parse(str5), null, null, null, null);
                                                    if (cursorQuery != null) {
                                                        cursorQuery.close();
                                                    }
                                                    bVar.b.put(4, 1);
                                                    if (!zEquals) {
                                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                                    }
                                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z4);
                                                    break;
                                                }
                                                map2 = map;
                                                str6 = str3;
                                                str4 = str7;
                                                i9++;
                                                str7 = str4;
                                                map = map2;
                                                str3 = str6;
                                                f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                                                bVar.b.put(4, 101);
                                                i9++;
                                                str7 = str4;
                                                map = map2;
                                                str3 = str6;
                                            }
                                            f.c("JWake", "wakeResult:" + bVar.toString());
                                            ArrayList arrayList4 = arrayList;
                                            arrayList4.add(bVar);
                                            arrayList2 = arrayList4;
                                            str7 = str4;
                                            map4 = map2;
                                            str8 = str2;
                                        }
                                        jSONObject2 = jSONObject;
                                        it2 = it;
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                    jSONObject = jSONObject2;
                                    it = it2;
                                }
                            }
                        } catch (Throwable th21) {
                            th = th21;
                            jSONObject = jSONObject2;
                            it = it2;
                        }
                        if (z) {
                            f.c("JWake", "instrumentation wake success, continue wake other target");
                            arrayList2.add(bVar);
                        } else if ((next.f229g & 4) == 0) {
                            arrayList2.add(bVar);
                            f.c("JWake", "wake end, no service or provider wake, wakeType: " + next.f229g);
                        } else {
                            if (TextUtils.isEmpty(next.b)) {
                                i2 = 0;
                            } else if (next.c < 26) {
                                i2 = 3;
                            } else {
                                i2 = 2;
                            }
                            if (!TextUtils.isEmpty(next.d)) {
                                i2 |= 4;
                            }
                            i3 = i2;
                            f.c("JWake", "use OLD wake up ,wake type is :" + i3);
                            i4 = i3 & 2;
                            if (i4 == 0 || (i3 & 1) != 0) {
                                strArrSplit = next.b.split("&");
                                length = strArrSplit.length;
                                i5 = 0;
                                while (true) {
                                    if (i5 >= length) {
                                        str7 = str7;
                                        str2 = str8;
                                        map = map4;
                                        arrayList = arrayList2;
                                        str3 = str9;
                                        break;
                                    }
                                    String str13 = strArrSplit[i5];
                                    str2 = str8;
                                    int i17 = length;
                                    ComponentName componentName3 = new ComponentName(next.a, str13);
                                    intent = new Intent();
                                    intent.setComponent(componentName3);
                                    intent.setFlags(32);
                                    Bundle bundleA6 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                    String[] strArr3 = strArrSplit;
                                    bundleA6.putInt(str9, 2);
                                    intent.putExtras(bundleA6);
                                    boolean zEquals4 = TextUtils.equals(str13, "cn.jpush.android.service.DaemonService");
                                    z2 = !zEquals4;
                                    arrayList = arrayList2;
                                    map = map4;
                                    if (i4 != 0) {
                                        i6 = i4;
                                        str3 = str9;
                                        zBindService = context.getApplicationContext().bindService(intent, new b(context), 1);
                                        if (zBindService && !zEquals4) {
                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                        }
                                        HashMap<Integer, Integer> map10 = bVar.b;
                                        str7 = str7;
                                        if (zBindService) {
                                            i7 = 1;
                                        } else {
                                            i7 = 102;
                                        }
                                        map10.put(2, Integer.valueOf(i7));
                                        f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z2);
                                        if (!zBindService) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    str7 = str7;
                                    i6 = i4;
                                    str3 = str9;
                                    if ((i3 & 1) != 0) {
                                        if (context.startService(intent) != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3 && !zEquals4) {
                                            cn.jiguang.h.b.b(context, "JWakedservice");
                                        }
                                        HashMap<Integer, Integer> map11 = bVar.b;
                                        if (z3) {
                                            i8 = 1;
                                        } else {
                                            i8 = 102;
                                        }
                                        map11.put(1, Integer.valueOf(i8));
                                        f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                        if (z3) {
                                            break;
                                            break;
                                        }
                                    }
                                    i5++;
                                    str8 = str2;
                                    length = i17;
                                    strArrSplit = strArr3;
                                    arrayList2 = arrayList;
                                    map4 = map;
                                    i4 = i6;
                                    str9 = str3;
                                    str7 = str7;
                                }
                            } else {
                                str7 = str7;
                                str2 = str8;
                                map = map4;
                                arrayList = arrayList2;
                                str3 = str9;
                                break;
                            }
                            if ((i3 & 4) != 0) {
                                map2 = map;
                                str4 = str7;
                                break;
                            }
                            strArrSplit2 = next.d.split("&");
                            length2 = strArrSplit2.length;
                            i9 = 0;
                            while (true) {
                                if (i9 < length2) {
                                    map2 = map;
                                    str4 = str7;
                                    break;
                                }
                                str5 = strArrSplit2[i9];
                                zEquals = TextUtils.equals(str5, next.a + ".DownloadProvider");
                                z4 = zEquals ^ true;
                                if (TextUtils.isEmpty(str5)) {
                                    ContentResolver contentResolver3 = context.getApplicationContext().getContentResolver();
                                    str4 = str7;
                                    if (!str5.startsWith(str4)) {
                                        str5 = str4 + str5;
                                    }
                                    map2 = map;
                                    str6 = str3;
                                    map2.put(str6, "4");
                                    strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                    if (!TextUtils.isEmpty(strB)) {
                                        str5 = str5 + strB;
                                    }
                                    cursorQuery = contentResolver3.query(Uri.parse(str5), null, null, null, null);
                                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                    bVar.b.put(4, 1);
                                    if (!zEquals) {
                                        cn.jiguang.h.b.b(context, "JWakedprovider");
                                    }
                                    f.c("JWake", "use provider wake up, state: true, is d config: " + z4);
                                    break;
                                }
                                map2 = map;
                                str6 = str3;
                                str4 = str7;
                                i9++;
                                str7 = str4;
                                map = map2;
                                str3 = str6;
                            }
                            f.c("JWake", "wakeResult:" + bVar.toString());
                            ArrayList arrayList5 = arrayList;
                            arrayList5.add(bVar);
                            arrayList2 = arrayList5;
                            str7 = str4;
                            map4 = map2;
                            str8 = str2;
                        }
                        jSONObject2 = jSONObject;
                        it2 = it;
                    }
                    if (z) {
                        f.c("JWake", "instrumentation wake success, continue wake other target");
                        arrayList2.add(bVar);
                    } else if ((next.f229g & 4) == 0) {
                        arrayList2.add(bVar);
                        f.c("JWake", "wake end, no service or provider wake, wakeType: " + next.f229g);
                    } else {
                        if (TextUtils.isEmpty(next.b)) {
                            i2 = 0;
                        } else if (next.c < 26) {
                            i2 = 3;
                        } else {
                            i2 = 2;
                        }
                        if (!TextUtils.isEmpty(next.d)) {
                            i2 |= 4;
                        }
                        i3 = i2;
                        f.c("JWake", "use OLD wake up ,wake type is :" + i3);
                        i4 = i3 & 2;
                        if (i4 == 0) {
                            strArrSplit = next.b.split("&");
                            length = strArrSplit.length;
                            i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    str7 = str7;
                                    str2 = str8;
                                    map = map4;
                                    arrayList = arrayList2;
                                    str3 = str9;
                                    break;
                                }
                                String str14 = strArrSplit[i5];
                                str2 = str8;
                                int i18 = length;
                                ComponentName componentName4 = new ComponentName(next.a, str14);
                                intent = new Intent();
                                intent.setComponent(componentName4);
                                intent.setFlags(32);
                                Bundle bundleA7 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                String[] strArr4 = strArrSplit;
                                bundleA7.putInt(str9, 2);
                                intent.putExtras(bundleA7);
                                boolean zEquals5 = TextUtils.equals(str14, "cn.jpush.android.service.DaemonService");
                                z2 = !zEquals5;
                                arrayList = arrayList2;
                                map = map4;
                                if (i4 != 0) {
                                    i6 = i4;
                                    str3 = str9;
                                    zBindService = context.getApplicationContext().bindService(intent, new b(context), 1);
                                    if (zBindService) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map12 = bVar.b;
                                    str7 = str7;
                                    if (zBindService) {
                                        i7 = 1;
                                    } else {
                                        i7 = 102;
                                    }
                                    map12.put(2, Integer.valueOf(i7));
                                    f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z2);
                                    if (!zBindService) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                str7 = str7;
                                i6 = i4;
                                str3 = str9;
                                if ((i3 & 1) != 0) {
                                    if (context.startService(intent) != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map13 = bVar.b;
                                    if (z3) {
                                        i8 = 1;
                                    } else {
                                        i8 = 102;
                                    }
                                    map13.put(1, Integer.valueOf(i8));
                                    f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                    if (z3) {
                                        break;
                                        break;
                                    }
                                }
                                i5++;
                                str8 = str2;
                                length = i18;
                                strArrSplit = strArr4;
                                arrayList2 = arrayList;
                                map4 = map;
                                i4 = i6;
                                str9 = str3;
                                str7 = str7;
                            }
                        } else {
                            strArrSplit = next.b.split("&");
                            length = strArrSplit.length;
                            i5 = 0;
                            while (true) {
                                if (i5 >= length) {
                                    str7 = str7;
                                    str2 = str8;
                                    map = map4;
                                    arrayList = arrayList2;
                                    str3 = str9;
                                    break;
                                }
                                String str15 = strArrSplit[i5];
                                str2 = str8;
                                int i19 = length;
                                ComponentName componentName5 = new ComponentName(next.a, str15);
                                intent = new Intent();
                                intent.setComponent(componentName5);
                                intent.setFlags(32);
                                Bundle bundleA8 = cn.jiguang.p.c.a((HashMap<String, String>) map4);
                                String[] strArr5 = strArrSplit;
                                bundleA8.putInt(str9, 2);
                                intent.putExtras(bundleA8);
                                boolean zEquals6 = TextUtils.equals(str15, "cn.jpush.android.service.DaemonService");
                                z2 = !zEquals6;
                                arrayList = arrayList2;
                                map = map4;
                                if (i4 != 0) {
                                    i6 = i4;
                                    str3 = str9;
                                    zBindService = context.getApplicationContext().bindService(intent, new b(context), 1);
                                    if (zBindService) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map14 = bVar.b;
                                    str7 = str7;
                                    if (zBindService) {
                                        i7 = 1;
                                    } else {
                                        i7 = 102;
                                    }
                                    map14.put(2, Integer.valueOf(i7));
                                    f.c("JWake", "use bindService wake up, state: " + zBindService + ", is d config: " + z2);
                                    if (!zBindService) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                str7 = str7;
                                i6 = i4;
                                str3 = str9;
                                if ((i3 & 1) != 0) {
                                    if (context.startService(intent) != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        cn.jiguang.h.b.b(context, "JWakedservice");
                                    }
                                    HashMap<Integer, Integer> map15 = bVar.b;
                                    if (z3) {
                                        i8 = 1;
                                    } else {
                                        i8 = 102;
                                    }
                                    map15.put(1, Integer.valueOf(i8));
                                    f.c("JWake", "use startService wake up, state: " + z3 + ", is d config: " + z2);
                                    if (z3) {
                                        break;
                                        break;
                                    }
                                }
                                i5++;
                                str8 = str2;
                                length = i19;
                                strArrSplit = strArr5;
                                arrayList2 = arrayList;
                                map4 = map;
                                i4 = i6;
                                str9 = str3;
                                str7 = str7;
                            }
                        }
                        if ((i3 & 4) != 0) {
                            map2 = map;
                            str4 = str7;
                            break;
                        }
                        strArrSplit2 = next.d.split("&");
                        length2 = strArrSplit2.length;
                        i9 = 0;
                        while (true) {
                            if (i9 < length2) {
                                map2 = map;
                                str4 = str7;
                                break;
                            }
                            str5 = strArrSplit2[i9];
                            zEquals = TextUtils.equals(str5, next.a + ".DownloadProvider");
                            z4 = zEquals ^ true;
                            if (TextUtils.isEmpty(str5)) {
                                ContentResolver contentResolver4 = context.getApplicationContext().getContentResolver();
                                str4 = str7;
                                if (!str5.startsWith(str4)) {
                                    str5 = str4 + str5;
                                }
                                map2 = map;
                                str6 = str3;
                                map2.put(str6, "4");
                                strB = cn.jiguang.p.c.b((HashMap<String, String>) map2);
                                if (!TextUtils.isEmpty(strB)) {
                                    str5 = str5 + strB;
                                }
                                cursorQuery = contentResolver4.query(Uri.parse(str5), null, null, null, null);
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                bVar.b.put(4, 1);
                                if (!zEquals) {
                                    cn.jiguang.h.b.b(context, "JWakedprovider");
                                }
                                f.c("JWake", "use provider wake up, state: true, is d config: " + z4);
                                break;
                            }
                            map2 = map;
                            str6 = str3;
                            str4 = str7;
                            i9++;
                            str7 = str4;
                            map = map2;
                            str3 = str6;
                            f.i("JWake", "getContentResolver throwable:" + th.getMessage());
                            bVar.b.put(4, 101);
                            i9++;
                            str7 = str4;
                            map = map2;
                            str3 = str6;
                        }
                        f.c("JWake", "wakeResult:" + bVar.toString());
                        ArrayList arrayList6 = arrayList;
                        arrayList6.add(bVar);
                        arrayList2 = arrayList6;
                        str7 = str4;
                        map4 = map2;
                        str8 = str2;
                    }
                    jSONObject2 = jSONObject;
                    it2 = it;
                }
            }
            f.i("JWake", str);
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0259 A[Catch: URISyntaxException -> 0x020f, TRY_LEAVE, TryCatch #0 {URISyntaxException -> 0x020f, blocks: (B:84:0x01f9, B:109:0x024e, B:110:0x0253, B:112:0x0259, B:89:0x0218, B:97:0x022e, B:103:0x023c), top: B:154:0x01f9 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:133:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:138:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:143:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:147:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:150:0x0301  */
    private List<cn.jiguang.n.c> a(HashMap<String, cn.jiguang.n.c> map, HashMap<String, cn.jiguang.n.c> map2, boolean z) {
        StringBuilder sb;
        String str;
        cn.jiguang.n.c cVarA;
        boolean z2;
        Iterator it;
        boolean z3;
        ArrayList arrayList;
        String str2;
        String str3;
        String str4;
        Intent intentA;
        boolean zA;
        boolean z4;
        Intent intent;
        ArrayList arrayList2 = new ArrayList();
        HashMap map3 = (HashMap) this.b.f228k;
        long jD = cn.jiguang.h.b.d(this.a, "JWake_account");
        long jD2 = cn.jiguang.h.b.d(this.a, "JWake_activity");
        long jD3 = cn.jiguang.h.b.d(this.a, "JWake_dactivity");
        long jD4 = cn.jiguang.h.b.d(this.a, "JWakedservice");
        long jD5 = cn.jiguang.h.b.d(this.a, "JWakedprovider");
        long jD6 = cn.jiguang.h.b.d(this.a, "JWakeinstrument");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = jCurrentTimeMillis - jD;
        ArrayList arrayList3 = arrayList2;
        cn.jiguang.n.a aVar = this.b;
        boolean z5 = j2 >= aVar.q;
        boolean z6 = jCurrentTimeMillis - jD2 >= aVar.s;
        boolean z7 = jCurrentTimeMillis - jD4 >= aVar.t;
        boolean z8 = jCurrentTimeMillis - jD5 >= aVar.u;
        boolean z9 = jCurrentTimeMillis - jD6 >= aVar.v;
        boolean z10 = z7;
        boolean z11 = jCurrentTimeMillis - jD3 >= aVar.r || this.c.equals(TtmlNode.START);
        f.c("JWake", "currentTimeMillis:" + jCurrentTimeMillis + ",lastAccountTime:" + jD + ",lastActivityTime:" + jD2 + ",lastDActivityTime:" + jD3 + ",lastDServiceTime:" + jD4 + ",lastDProviderTime: " + jD5 + ", lastInstrumentTime: " + jD6);
        if (map3 != null) {
            Iterator it2 = map3.entrySet().iterator();
            while (it2.hasNext() && arrayList3.size() < this.b.f) {
                Map.Entry entry = (Map.Entry) it2.next();
                String str5 = (String) entry.getKey();
                if (!a(str5)) {
                    if (cn.jiguang.p.d.a(this.a, str5)) {
                        sb = new StringBuilder();
                        sb.append("[");
                        sb.append(str5);
                        str = "] is alive now.";
                    } else {
                        cn.jiguang.n.d dVar = (cn.jiguang.n.d) entry.getValue();
                        if (dVar.a == 0) {
                            sb = new StringBuilder();
                            sb.append(str5);
                            str = " not need any method to wake, type is 0";
                        } else if (b(this.a, dVar.f234g)) {
                            sb = new StringBuilder();
                            sb.append(str5);
                            str = " is alive";
                        } else {
                            if (map == null || !map.containsKey(str5)) {
                                cVarA = dVar.d ? cn.jiguang.p.c.a(this.a, str5) : null;
                            } else {
                                cVarA = map.get(str5);
                            }
                            if (cVarA == null && map2 != null && map2.containsKey(str5)) {
                                cVarA = map2.get(str5);
                            }
                            cn.jiguang.n.c cVar = cVarA;
                            if (cVar == null) {
                                f.i("JWake", str5 + " not found targetInfo");
                            } else {
                                cVar.l = dVar.f235h;
                                int i2 = dVar.a;
                                cVar.f229g = i2;
                                if (!z) {
                                    cVar.f233k = dVar.f236i;
                                }
                                if ((i2 & 2) == 0 || !z5) {
                                    z2 = false;
                                } else {
                                    cVar.f230h = dVar.e;
                                    z2 = true;
                                }
                                if (!z5) {
                                    f.c("JWake", "not account time");
                                }
                                try {
                                    if ((cVar.f229g & 1) == 0) {
                                        it = it2;
                                        z3 = z11;
                                    } else if (TextUtils.isEmpty(dVar.f)) {
                                        if (z11) {
                                            intentA = new Intent();
                                            intentA.setClassName(str5, "cn.jpush.android.service.DActivity");
                                            Intent intent2 = new Intent();
                                            it = it2;
                                            try {
                                                intent2.setClassName(str5, "cn.jpush.android.service.BActivity");
                                                zA = a(intentA, str5, false) | a(intent2, str5, false);
                                                intent = intent2;
                                            } catch (URISyntaxException e2) {
                                                e = e2;
                                                z3 = z11;
                                                f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                if ((cVar.f229g & 4) != 0) {
                                                    if (TextUtils.isEmpty(dVar.f237j)) {
                                                        str3 = "Service name is empty";
                                                    } else {
                                                        if (z10) {
                                                            cVar.b = dVar.f237j;
                                                            z2 = true;
                                                        } else {
                                                            str3 = "not Service time";
                                                        }
                                                        if (!TextUtils.isEmpty(dVar.f238k)) {
                                                            str4 = "Provider authority is empty";
                                                        } else if (z8) {
                                                            cVar.d = dVar.f238k;
                                                            z2 = true;
                                                        } else {
                                                            str4 = "not Provider time";
                                                        }
                                                        f.c("JWake", str4);
                                                    }
                                                    f.c("JWake", str3);
                                                    if (!TextUtils.isEmpty(dVar.f238k)) {
                                                        str4 = "Provider authority is empty";
                                                    } else if (z8) {
                                                        cVar.d = dVar.f238k;
                                                        z2 = true;
                                                    } else {
                                                        str4 = "not Provider time";
                                                    }
                                                    f.c("JWake", str4);
                                                }
                                                if ((cVar.f229g & 8) != 0) {
                                                    if (TextUtils.isEmpty(dVar.l)) {
                                                        str2 = "Instrumentation name is empty";
                                                    } else if (!z9) {
                                                        str2 = "not instrumentation time";
                                                    } else if (cn.jiguang.p.d.b(this.a, str5)) {
                                                        cVar.f231i = dVar.l;
                                                        z2 = true;
                                                    } else {
                                                        str2 = "not instrumentation for forbidding";
                                                    }
                                                    f.c("JWake", str2);
                                                }
                                                arrayList = arrayList3;
                                                if (z2) {
                                                    arrayList.add(cVar);
                                                }
                                                arrayList3 = arrayList;
                                                it2 = it;
                                                z11 = z3;
                                            }
                                        } else {
                                            it = it2;
                                            f.c("JWake", "not DActivity time");
                                            z4 = false;
                                            zA = z4;
                                            intentA = null;
                                            intent = null;
                                        }
                                        if (zA || (intentA == null && intent == null)) {
                                            StringBuilder sb2 = new StringBuilder();
                                            z3 = z11;
                                            try {
                                                sb2.append("do not use Activity wake , activityEnable = ");
                                                sb2.append(zA);
                                                sb2.append(",  intent=");
                                                sb2.append(intentA);
                                                f.i("JWake", sb2.toString());
                                            } catch (URISyntaxException e3) {
                                                e = e3;
                                                f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                            }
                                        } else {
                                            if (intentA != null) {
                                                cVar.e = intentA;
                                                cVar.f = intent;
                                            } else {
                                                cVar.e = intent;
                                            }
                                            z3 = z11;
                                            z2 = true;
                                        }
                                    } else {
                                        it = it2;
                                        if (z6) {
                                            try {
                                                try {
                                                    intentA = a(dVar.f, 0);
                                                    zA = a(intentA, str5, true);
                                                } catch (URISyntaxException e4) {
                                                    e = e4;
                                                    z3 = z11;
                                                    f.l("JWake", "parse package:" + str5 + " activity intent error:" + e);
                                                    if ((cVar.f229g & 4) != 0) {
                                                        if (TextUtils.isEmpty(dVar.f237j)) {
                                                            if (z10) {
                                                                cVar.b = dVar.f237j;
                                                                z2 = true;
                                                            } else {
                                                                str3 = "not Service time";
                                                            }
                                                            if (!TextUtils.isEmpty(dVar.f238k)) {
                                                                str4 = "Provider authority is empty";
                                                            } else if (z8) {
                                                                cVar.d = dVar.f238k;
                                                                z2 = true;
                                                            } else {
                                                                str4 = "not Provider time";
                                                            }
                                                            f.c("JWake", str4);
                                                        } else {
                                                            str3 = "Service name is empty";
                                                        }
                                                        f.c("JWake", str3);
                                                        if (!TextUtils.isEmpty(dVar.f238k)) {
                                                            str4 = "Provider authority is empty";
                                                        } else if (z8) {
                                                            cVar.d = dVar.f238k;
                                                            z2 = true;
                                                        } else {
                                                            str4 = "not Provider time";
                                                        }
                                                        f.c("JWake", str4);
                                                    }
                                                    if ((cVar.f229g & 8) != 0) {
                                                        if (TextUtils.isEmpty(dVar.l)) {
                                                            str2 = "Instrumentation name is empty";
                                                        } else if (!z9) {
                                                            str2 = "not instrumentation time";
                                                        } else if (cn.jiguang.p.d.b(this.a, str5)) {
                                                            cVar.f231i = dVar.l;
                                                            z2 = true;
                                                        } else {
                                                            str2 = "not instrumentation for forbidding";
                                                        }
                                                        f.c("JWake", str2);
                                                    }
                                                    arrayList = arrayList3;
                                                    if (z2) {
                                                        arrayList.add(cVar);
                                                    }
                                                    arrayList3 = arrayList;
                                                    it2 = it;
                                                    z11 = z3;
                                                }
                                            } catch (URISyntaxException e5) {
                                                e = e5;
                                            }
                                        } else {
                                            z4 = false;
                                            f.c("JWake", "not custom Activity time");
                                            zA = z4;
                                            intentA = null;
                                        }
                                        intent = null;
                                        if (zA) {
                                            StringBuilder sb3 = new StringBuilder();
                                            z3 = z11;
                                            sb3.append("do not use Activity wake , activityEnable = ");
                                            sb3.append(zA);
                                            sb3.append(",  intent=");
                                            sb3.append(intentA);
                                            f.i("JWake", sb3.toString());
                                        } else {
                                            StringBuilder sb4 = new StringBuilder();
                                            z3 = z11;
                                            sb4.append("do not use Activity wake , activityEnable = ");
                                            sb4.append(zA);
                                            sb4.append(",  intent=");
                                            sb4.append(intentA);
                                            f.i("JWake", sb4.toString());
                                        }
                                    }
                                } catch (URISyntaxException e6) {
                                    e = e6;
                                    it = it2;
                                }
                                if ((cVar.f229g & 4) != 0) {
                                    if (TextUtils.isEmpty(dVar.f237j)) {
                                        if (z10) {
                                            cVar.b = dVar.f237j;
                                            z2 = true;
                                        } else {
                                            str3 = "not Service time";
                                        }
                                        if (!TextUtils.isEmpty(dVar.f238k)) {
                                            str4 = "Provider authority is empty";
                                        } else if (z8) {
                                            cVar.d = dVar.f238k;
                                            z2 = true;
                                        } else {
                                            str4 = "not Provider time";
                                        }
                                        f.c("JWake", str4);
                                    } else {
                                        str3 = "Service name is empty";
                                    }
                                    f.c("JWake", str3);
                                    if (!TextUtils.isEmpty(dVar.f238k)) {
                                        str4 = "Provider authority is empty";
                                    } else if (z8) {
                                        cVar.d = dVar.f238k;
                                        z2 = true;
                                    } else {
                                        str4 = "not Provider time";
                                    }
                                    f.c("JWake", str4);
                                }
                                if ((cVar.f229g & 8) != 0) {
                                    if (TextUtils.isEmpty(dVar.l)) {
                                        str2 = "Instrumentation name is empty";
                                    } else if (!z9) {
                                        str2 = "not instrumentation time";
                                    } else if (cn.jiguang.p.d.b(this.a, str5)) {
                                        cVar.f231i = dVar.l;
                                        z2 = true;
                                    } else {
                                        str2 = "not instrumentation for forbidding";
                                    }
                                    f.c("JWake", str2);
                                }
                                arrayList = arrayList3;
                                if (z2) {
                                    arrayList.add(cVar);
                                }
                                arrayList3 = arrayList;
                                it2 = it;
                                z11 = z3;
                            }
                        }
                    }
                    sb.append(str);
                    f.c("JWake", sb.toString());
                }
            }
        }
        return arrayList3;
    }

    @Override // cn.jiguang.aq.b
    public void a() {
        try {
            f.c("JWake", "wake with:" + this.c);
            if (!cn.jiguang.d.b.a(this.a)) {
                f.i("JWake", "can't w because not r yet");
                return;
            }
            this.b = cn.jiguang.p.b.b(this.a);
            a(true);
            f.c("JWake", "use config:" + this.b);
            a(this.a, this.b);
            if (!c()) {
                f.c("JWake", "wake is disabled by user");
                return;
            }
            cn.jiguang.n.a aVar = this.b;
            if (aVar.a && aVar.c) {
                if (aVar.y == 15) {
                    f.c("JWake", "all wakeup type is unsupported of app, not wakeup any package");
                    return;
                }
                if (aVar.f226i && this.c.equals(TtmlNode.START)) {
                    if (!a(this.b.z)) {
                        f.c("JWake", "wake is disabled by unsafe package");
                        return;
                    } else {
                        e.a().a(this.a, this.b, d());
                        return;
                    }
                }
                if (!this.b.f225h) {
                    f.c("JWake", "time disabled");
                    return;
                }
                long jD = cn.jiguang.h.b.d(this.a, "JWake");
                long j2 = this.b.f224g;
                long jCurrentTimeMillis = System.currentTimeMillis();
                f.c("JWake", "[wakeUp]currentTimeMillis:" + jCurrentTimeMillis + ",lastBusinessTime:" + jD + ",wakeInterval:" + j2);
                if (jCurrentTimeMillis - jD < j2) {
                    f.c("JWake", "need not wake up");
                    return;
                } else if (!a(this.b.z)) {
                    f.c("JWake", "wake is disabled by unsafe package");
                    return;
                } else {
                    e.a().a(this.a, this.b, d());
                    return;
                }
            }
            f.c("JWake", "wake is disabled by server");
        } catch (Throwable th) {
            f.i("JWake", "wake failed:" + th.getMessage());
        }
    }

    public static void a(Context context) {
        try {
            if (cn.jiguang.q.c.c()) {
                f.c("JWake", "is only JOperate sdk reConfig");
            } else {
                cn.jiguang.v.b.a(new C0023a(context));
            }
        } catch (Throwable th) {
            f.i("JWake", "[requestConfig failed] " + th.getMessage());
        }
    }

    private static void a(Context context, cn.jiguang.n.a aVar) {
        boolean z = false;
        boolean z2 = aVar.b && aVar.d;
        boolean zC = cn.jiguang.h.b.c(context);
        if (z2 && zC) {
            z = true;
        }
        cn.jiguang.p.a.a(context, z);
        c.a(context, aVar.l);
    }

    public static void a(Context context, String str) {
        try {
            if (!cn.jiguang.q.c.c()) {
                cn.jiguang.v.b.a(new a(context, str));
                return;
            }
            f.c("JWake", "[doAction ] " + str + " : is only JOperate sdk");
        } catch (Throwable th) {
            f.i("JWake", "[doAction failed] " + str + " :" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z) {
        long j2 = this.b.l;
        e = cn.jiguang.h.b.d(this.a, "JWakeConfigHelper");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f.c("JWake", "[refeshWakeConfig] currentTimeMillis:" + jCurrentTimeMillis + ",lastBusinessTime:" + e + ",wakeConfigInterval:" + j2);
        long j3 = e;
        if (jCurrentTimeMillis - j3 < j2) {
            f.c("JWake", "need not get wake config");
        } else {
            if (l.b.a(this.a, z, jCurrentTimeMillis, j3, j2, "wake", new Runnable() { // from class: cn.jiguang.m.a.1
                @Override // java.lang.Runnable
                public void run() {
                    f.c("JWake", "refeshWakeConfig run");
                    a.this.a(false);
                }
            })) {
                return;
            }
            cn.jiguang.n.a aVarE = e(this.a);
            if (aVarE != null) {
                this.b = aVarE;
            }
            c.a(this.a);
        }
    }

    private static boolean a(Context context, Bundle bundle, Intent intent) {
        try {
            if (intent == null) {
                f.i("JWake", "Fail to start activity ,activityIntent is null !!");
                return false;
            }
            intent.addFlags(276824064);
            intent.putExtras(bundle);
            context.startActivity(intent);
            if (intent.getComponent() == null) {
                return true;
            }
            String className = intent.getComponent().getClassName();
            cn.jiguang.h.b.b(context, ("cn.jpush.android.service.DActivity".equals(className) || "cn.jpush.android.service.BActivity".equals(className)) ? "JWake_dactivity" : "JWake_activity");
            return true;
        } catch (Throwable th) {
            f.c("JWake", "Fail to start activity caused by:" + th);
            return false;
        }
    }

    private boolean a(Intent intent, String str, boolean z) {
        return cn.jiguang.p.a.a(this.a, str, intent, z);
    }

    private boolean a(String str) {
        StringBuilder sb;
        String str2;
        List<String> list = this.b.p;
        if (list != null && list.contains(str)) {
            sb = new StringBuilder();
            sb.append(str);
            str2 = " is in black list";
        } else {
            if (TextUtils.isEmpty(this.b.n)) {
                return false;
            }
            if (this.b.n.equals("exclude")) {
                if (!this.b.o.contains(str)) {
                    return false;
                }
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is in excloude list";
            } else {
                if (!this.b.n.equals("include") || this.b.o.contains(str)) {
                    return false;
                }
                sb = new StringBuilder();
                sb.append(str);
                str2 = " is not in include list";
            }
        }
        sb.append(str2);
        f.c("JWake", sb.toString());
        return true;
    }

    private boolean a(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    for (String str : list) {
                        if (this.d.containsKey(str)) {
                            Boolean bool = this.d.get(str);
                            if (bool == null || !bool.booleanValue()) {
                                return true;
                            }
                            f.c("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                        boolean zE = cn.jiguang.ar.a.e(this.a, str);
                        this.d.put(str, Boolean.valueOf(zE));
                        if (zE) {
                            f.c("JWake", "checkSafeStatus blackPkgName = " + str);
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                f.i("JWake", "checkSafeStatus error:" + th);
            }
        }
        return true;
    }

    public static class b implements ServiceConnection {
        private Context a;

        public b(Context context) {
            this.a = context;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                f.c("JWake", "unbind wake ServiceConnection");
                this.a.getApplicationContext().unbindService(this);
            } catch (Throwable th) {
                f.i("JWake", "onServiceConnected throwable" + th.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
