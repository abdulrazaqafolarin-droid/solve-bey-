package com.bytedance.sdk.openadsdk.core.ubx.kq;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.openadsdk.core.sns;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class bob {
    public static int kq = 20;
    private static volatile bob oq;
    private final Object bob = new Object();
    private final LruCache<String, kq> fou = new LruCache<String, kq>(kq) { // from class: com.bytedance.sdk.openadsdk.core.ubx.kq.bob.1
        @Override // android.util.LruCache
        /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, kq kqVar) {
            return 1;
        }
    };

    private bob() {
    }

    public static String bob() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    public static String fou() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    public static bob kq() {
        if (oq == null) {
            synchronized (bob.class) {
                try {
                    if (oq == null) {
                        oq = new bob();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oq;
    }

    public List<kq> oq() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.bob bobVar = new com.bytedance.sdk.openadsdk.multipro.aidl.bob(com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", null, null, null, null, null, null));
        try {
            if (bobVar.moveToFirst()) {
                do {
                    int columnIndex = bobVar.getColumnIndex("id");
                    int columnIndex2 = bobVar.getColumnIndex("md5");
                    int columnIndex3 = bobVar.getColumnIndex("url");
                    int columnIndex4 = bobVar.getColumnIndex("data");
                    int columnIndex5 = bobVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = bobVar.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? bobVar.getString(columnIndex6) : null;
                        String string2 = bobVar.getString(columnIndex);
                        String string3 = bobVar.getString(columnIndex2);
                        String string4 = bobVar.getString(columnIndex3);
                        kq kqVarKq = new kq().kq(string2).oq(string3).bob(string4).fou(bobVar.getString(columnIndex4)).csi(string).kq(Long.valueOf(bobVar.getLong(columnIndex5)));
                        arrayList.add(kqVarKq);
                        synchronized (this.bob) {
                            this.fou.put(string2, kqVarKq);
                        }
                    }
                } while (bobVar.moveToNext());
            }
        } catch (Throwable th) {
            try {
                fax.kq("UGTmplDbHelper", "getUgenTemplate error", th);
            } finally {
                bobVar.close();
            }
        }
        return arrayList;
    }

    public kq kq(String str, String str2) {
        kq kqVar;
        kq kqVarKq;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.bob) {
            kqVar = this.fou.get(str);
        }
        if (kqVar != null) {
            if (TextUtils.equals(str2, kqVar.oq())) {
                return kqVar;
            }
            oq(str2);
            return null;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.bob bobVar = new com.bytedance.sdk.openadsdk.multipro.aidl.bob(com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (bobVar.moveToFirst()) {
                do {
                    int columnIndex = bobVar.getColumnIndex("id");
                    int columnIndex2 = bobVar.getColumnIndex("md5");
                    int columnIndex3 = bobVar.getColumnIndex("url");
                    int columnIndex4 = bobVar.getColumnIndex("data");
                    int columnIndex5 = bobVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = bobVar.getColumnIndex("rit");
                        String string = bobVar.getString(columnIndex);
                        String string2 = bobVar.getString(columnIndex2);
                        String string3 = bobVar.getString(columnIndex3);
                        String string4 = bobVar.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            bobVar.close();
                            return null;
                        }
                        kqVarKq = new kq().kq(string).oq(string2).fou(string4).bob(string3).csi(columnIndex6 != -1 ? bobVar.getString(columnIndex6) : null).kq(Long.valueOf(bobVar.getLong(columnIndex5)));
                        synchronized (this.bob) {
                            this.fou.put(string, kqVarKq);
                        }
                    }
                    bobVar.close();
                    return null;
                } while (bobVar.moveToNext());
                bobVar.close();
                return kqVarKq;
            }
        } catch (Throwable th) {
            try {
                fax.kq("UGTmplDbHelper", "getGgenTemplate error", th);
            } finally {
                bobVar.close();
            }
        }
        return null;
    }

    private void oq(String str) {
        if (!TextUtils.isEmpty(str) && this.fou.size() > 0) {
            synchronized (this.bob) {
                this.fou.remove(str);
            }
        }
    }

    public void kq(kq kqVar) {
        if (kqVar == null || TextUtils.isEmpty(kqVar.kq())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.bob bobVar = new com.bytedance.sdk.openadsdk.multipro.aidl.bob(com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", null, "id=?", new String[]{kqVar.kq()}, null, null, null));
        boolean z2 = bobVar.getCount() > 0;
        try {
            bobVar.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", kqVar.kq());
            contentValues.put("md5", kqVar.oq());
            contentValues.put("url", kqVar.bob());
            contentValues.put("data", kqVar.csi());
            contentValues.put("rit", kqVar.rhi());
            contentValues.put("update_time", kqVar.fou());
            if (z2) {
                com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", contentValues, "id=?", new String[]{kqVar.kq()});
            } else {
                com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", contentValues);
            }
            synchronized (this.bob) {
                this.fou.put(kqVar.kq(), kqVar);
            }
        } catch (Throwable unused) {
        }
    }

    public Set<kq> kq(String str) {
        kq kqVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.bob bobVar = new com.bytedance.sdk.openadsdk.multipro.aidl.bob(com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (bobVar.moveToFirst()) {
                do {
                    int columnIndex = bobVar.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = bobVar.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.bob) {
                                kqVar = this.fou.get(string);
                            }
                            if (kqVar != null) {
                                hashSet.add(kqVar);
                            } else {
                                kq kqVar2 = new kq();
                                int columnIndex2 = bobVar.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = bobVar.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        kqVar2.fou(string2);
                                        kqVar2.kq(string);
                                        kqVar2.csi(str);
                                        int columnIndex3 = bobVar.getColumnIndex("md5");
                                        int columnIndex4 = bobVar.getColumnIndex("url");
                                        int columnIndex5 = bobVar.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            kqVar2.oq(bobVar.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            kqVar2.bob(bobVar.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            kqVar2.kq(Long.valueOf(bobVar.getLong(columnIndex5)));
                                        }
                                        hashSet.add(kqVar2);
                                        synchronized (this.bob) {
                                            this.fou.put(string, kqVar2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (bobVar.moveToNext());
            }
        } catch (Throwable th) {
            try {
                fax.kq("UGTmplDbHelper", "getUgenTemplateFormRit error", th);
            } finally {
                bobVar.close();
            }
        }
        return hashSet;
    }

    public void kq(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                oq(str);
                com.bytedance.sdk.openadsdk.multipro.kq.kq.kq(sns.kq(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
