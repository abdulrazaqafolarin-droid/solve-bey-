package com.bytedance.sdk.openadsdk.wcx;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq {
    private static Context csi;
    private com.bytedance.sdk.openadsdk.wcx.bob.kq bob;
    private Boolean fou;
    private oq oq;
    private static final long rhi = System.currentTimeMillis();
    public static final long kq = com.bytedance.sdk.openadsdk.wcx.fou.kq.kq();
    private int rjo = 0;
    private final ArrayList<fou> syt = new ArrayList<>();
    private final Runnable dgq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wcx.kq.2
        @Override // java.lang.Runnable
        public void run() {
            kq kqVar = kq.this;
            kqVar.fou = Boolean.valueOf(kqVar.oq.isMonitorOpen());
            if (!kq.this.fou.booleanValue() || kq.this.syt.isEmpty()) {
                return;
            }
            kq kqVar2 = kq.this;
            kqVar2.kq(kqVar2.syt);
            kq.this.syt.clear();
        }
    };
    private Runnable nn = new Runnable() { // from class: com.bytedance.sdk.openadsdk.wcx.kq.4
        @Override // java.lang.Runnable
        public void run() {
            String str = "is_init";
            String str2 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabaseOq = com.bytedance.sdk.openadsdk.wcx.kq.kq.oq();
                if (sQLiteDatabaseOq != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP, "mediation", "is_init", "extra"};
                    String str3 = "extra";
                    String[] strArr2 = {String.valueOf(kq.this.oq.getOnceLogInterval() < 86400000 ? kq.rhi : kq.kq)};
                    int iMax = Math.max(10, kq.this.oq.getOnceLogCount());
                    if (iMax > 100) {
                        iMax = 10;
                    }
                    Cursor cursorQuery = sQLiteDatabaseOq.query("monitor_table", strArr, "timestamp < ?", strArr2, null, null, null, String.valueOf(iMax));
                    if (cursorQuery != null) {
                        ArrayList arrayList = new ArrayList();
                        int i = iMax;
                        ArrayList arrayList2 = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                com.bytedance.sdk.openadsdk.wcx.oq.kq kqVar = new com.bytedance.sdk.openadsdk.wcx.oq.kq();
                                if (cursorQuery.getColumnIndex("_id") >= 0) {
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                    kqVar.kq(j);
                                    arrayList2.add(String.valueOf(j));
                                }
                                if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                    kqVar.kq(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                }
                                if (cursorQuery.getColumnIndex("scene") >= 0) {
                                    kqVar.oq(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                }
                                if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                    kqVar.kq(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                }
                                if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                    kqVar.oq(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                }
                                if (cursorQuery.getColumnIndex("fail_count") >= 0) {
                                    kqVar.bob(cursorQuery.getInt(cursorQuery.getColumnIndex("fail_count")));
                                }
                                if (cursorQuery.getColumnIndex("rit") >= 0) {
                                    kqVar.bob(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                }
                                if (cursorQuery.getColumnIndex("tag") >= 0) {
                                    kqVar.fou(cursorQuery.getString(cursorQuery.getColumnIndex("tag")));
                                }
                                if (cursorQuery.getColumnIndex("label") >= 0) {
                                    kqVar.csi(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                }
                                if (cursorQuery.getColumnIndex(SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP) >= 0) {
                                    kqVar.oq(cursorQuery.getLong(cursorQuery.getColumnIndex(SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP)));
                                }
                                String str4 = str2;
                                if (cursorQuery.getColumnIndex(str4) >= 0) {
                                    kqVar.rhi(cursorQuery.getString(cursorQuery.getColumnIndex(str4)));
                                }
                                String str5 = str;
                                if (cursorQuery.getColumnIndex(str5) >= 0) {
                                    kqVar.fou(cursorQuery.getInt(cursorQuery.getColumnIndex(str5)));
                                }
                                String str6 = str3;
                                if (cursorQuery.getColumnIndex(str6) >= 0) {
                                    kqVar.rjo(cursorQuery.getString(cursorQuery.getColumnIndex(str6)));
                                }
                                ArrayList arrayList3 = arrayList;
                                arrayList3.add(kqVar);
                                str3 = str6;
                                arrayList = arrayList3;
                                str = str5;
                                str2 = str4;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        ArrayList arrayList4 = arrayList;
                        cursorQuery.close();
                        if (arrayList4.isEmpty()) {
                            return;
                        }
                        kq.this.oq.onMonitorUpload(arrayList4);
                        SQLiteDatabase sQLiteDatabaseKq = com.bytedance.sdk.openadsdk.wcx.kq.kq.kq();
                        if (sQLiteDatabaseKq != null && sQLiteDatabaseKq.isOpen()) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("_id IN (");
                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                sb.append("?");
                                if (i2 < arrayList2.size() - 1) {
                                    sb.append(",");
                                }
                            }
                            sb.append(")");
                            sQLiteDatabaseKq.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                            if (kq.this.bob != null) {
                                kq.this.bob.kq(kq.rhi);
                            }
                        }
                        if (arrayList4.size() < i || kq.this.rjo > 1000) {
                            return;
                        }
                        kq.this.kq(false);
                    }
                }
            } catch (Throwable unused2) {
            }
        }
    };

    private kq(oq oqVar) {
        try {
            this.oq = new BusMonitorDependWrapper(oqVar);
            this.bob = new com.bytedance.sdk.openadsdk.wcx.bob.kq(oqVar.getContext());
            csi = oqVar.getContext();
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ int csi(kq kqVar) {
        int i = kqVar.rjo;
        kqVar.rjo = i + 1;
        return i;
    }

    private boolean bob() {
        if (this.fou == null) {
            oq oqVar = this.oq;
            if (oqVar == null || oqVar.getContext() == null || this.oq.getHandler() == null) {
                return false;
            }
        } else {
            oq oqVar2 = this.oq;
            if (oqVar2 == null || oqVar2.getContext() == null || !this.oq.isMonitorOpen() || this.oq.getHandler() == null) {
                return false;
            }
        }
        return true;
    }

    public static kq kq(oq oqVar) {
        return new kq(oqVar);
    }

    public static Context kq() {
        Context context = csi;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void kq(final fou fouVar) {
        if (fouVar == null || !bob()) {
            return;
        }
        this.oq.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wcx.kq.1
            @Override // java.lang.Runnable
            public void run() {
                kq kqVar = kq.this;
                kqVar.fou = Boolean.valueOf(kqVar.oq.isMonitorOpen());
                if (kq.this.fou.booleanValue()) {
                    kq.this.syt.add(fouVar);
                    if (kq.this.syt.size() >= 10) {
                        kq.this.oq.getHandler().removeCallbacks(kq.this.dgq);
                        kq kqVar2 = kq.this;
                        kqVar2.kq(kqVar2.syt);
                        kq.this.syt.clear();
                    }
                }
            }
        });
        this.oq.getHandler().removeCallbacks(this.dgq);
        this.oq.getHandler().postDelayed(this.dgq, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(List<fou> list) {
        com.bytedance.sdk.openadsdk.wcx.oq.kq kqVarKq;
        SQLiteDatabase sQLiteDatabase = null;
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    SQLiteDatabase sQLiteDatabaseKq = com.bytedance.sdk.openadsdk.wcx.kq.kq.kq();
                    if (sQLiteDatabaseKq != null) {
                        try {
                            sQLiteDatabaseKq.beginTransaction();
                            for (int i = 0; i < list.size(); i++) {
                                fou fouVar = list.get(i);
                                if (fouVar != null && (kqVarKq = fouVar.kq()) != null) {
                                    Cursor cursorQuery = sQLiteDatabaseKq.query("monitor_table", new String[]{"_id", "sdk_version", "scene", "start_count", "success_count", "fail_count", "rit", "tag", "label", SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP, "mediation", "is_init", "extra"}, new StringBuilder("sdk_version = ? AND scene = ? AND rit = ? AND tag = ? AND label = ? AND mediation = ? AND is_init = ? AND timestamp = ? AND extra = ?").toString(), new String[]{kqVarKq.oq(), kqVarKq.bob(), kqVarKq.rjo(), kqVarKq.syt(), kqVarKq.dgq(), kqVarKq.ubx(), String.valueOf(kqVarKq.vvw()), String.valueOf(kqVarKq.nn()), kqVarKq.wki()}, null, null, null);
                                    if (cursorQuery != null) {
                                        if (cursorQuery.moveToNext()) {
                                            int columnIndex = cursorQuery.getColumnIndex("_id");
                                            if (columnIndex >= 0) {
                                                kqVarKq.kq(cursorQuery.getLong(columnIndex));
                                            }
                                            int columnIndex2 = cursorQuery.getColumnIndex("start_count");
                                            if (columnIndex2 >= 0) {
                                                kqVarKq.kq(cursorQuery.getInt(columnIndex2) + kqVarKq.fou());
                                            }
                                            int columnIndex3 = cursorQuery.getColumnIndex("success_count");
                                            if (columnIndex3 >= 0) {
                                                kqVarKq.oq(cursorQuery.getInt(columnIndex3) + kqVarKq.csi());
                                            }
                                            int columnIndex4 = cursorQuery.getColumnIndex("fail_count");
                                            if (columnIndex4 >= 0) {
                                                kqVarKq.bob(cursorQuery.getInt(columnIndex4) + kqVarKq.rhi());
                                            }
                                        }
                                        cursorQuery.close();
                                    }
                                    ContentValues contentValues = new ContentValues();
                                    if (kqVarKq.kq() > 0) {
                                        contentValues.put("_id", Long.valueOf(kqVarKq.kq()));
                                    }
                                    contentValues.put("sdk_version", kqVarKq.oq());
                                    contentValues.put("scene", kqVarKq.bob());
                                    contentValues.put("start_count", Integer.valueOf(kqVarKq.fou()));
                                    contentValues.put("success_count", Integer.valueOf(kqVarKq.csi()));
                                    contentValues.put("fail_count", Integer.valueOf(kqVarKq.rhi()));
                                    contentValues.put("rit", kqVarKq.rjo());
                                    contentValues.put("tag", kqVarKq.syt());
                                    contentValues.put("label", kqVarKq.dgq());
                                    contentValues.put(SDKConstants.PARAM_DEBUG_MESSAGE_TIMESTAMP, Long.valueOf(kqVarKq.nn()));
                                    contentValues.put("mediation", kqVarKq.ubx());
                                    contentValues.put("is_init", Integer.valueOf(kqVarKq.vvw()));
                                    contentValues.put("extra", kqVarKq.wki());
                                    sQLiteDatabaseKq.insertWithOnConflict("monitor_table", null, contentValues, 5);
                                }
                            }
                            sQLiteDatabaseKq.setTransactionSuccessful();
                        } catch (Throwable unused) {
                            sQLiteDatabase = sQLiteDatabaseKq;
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                    return;
                                } catch (Throwable unused2) {
                                    return;
                                }
                            }
                            return;
                        }
                    }
                    sQLiteDatabase = sQLiteDatabaseKq;
                }
            } catch (Throwable unused3) {
            }
        }
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.endTransaction();
            } catch (Throwable unused4) {
            }
        }
    }

    public void kq(final boolean z2) {
        oq oqVar = this.oq;
        if (oqVar == null || oqVar.getHandler() == null || this.oq.getContext() == null || this.bob == null || !this.oq.isMonitorOpen()) {
            return;
        }
        this.oq.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.wcx.kq.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    kq.csi(kq.this);
                    if (z2) {
                        long jKq = kq.this.bob.kq();
                        if (jKq == 0) {
                            kq.this.bob.kq(System.currentTimeMillis());
                            return;
                        } else if (com.bytedance.sdk.openadsdk.wcx.fou.kq.kq(jKq) && System.currentTimeMillis() - jKq < kq.this.oq.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (kq.this.oq.getHandler() != null) {
                        kq.this.oq.getHandler().post(kq.this.nn);
                    }
                } catch (Throwable unused) {
                }
            }
        }, Math.max(this.oq.getOnceLogInterval(), 10000));
    }
}
