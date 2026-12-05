package com.bytedance.sdk.component.rhi.kq.kq.kq;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractCursor;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.sdk.component.rhi.kq.syt;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class oq {
    private C0042oq kq;
    private Context oq;

    public class kq extends AbstractCursor {
        private kq() {
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String[] getColumnNames() {
            return new String[0];
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getCount() {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public double getDouble(int i) {
            return 0.0d;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public float getFloat(int i) {
            return 0.0f;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public int getInt(int i) {
            return 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public long getLong(int i) {
            return 0L;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public short getShort(int i) {
            return (short) 0;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public String getString(int i) {
            return null;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public boolean isNull(int i) {
            return true;
        }
    }

    public oq(Context context) {
        try {
            this.oq = context.getApplicationContext();
            if (this.kq == null) {
                this.kq = new C0042oq();
            }
        } catch (Throwable unused) {
        }
    }

    public C0042oq kq() {
        return this.kq;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.component.rhi.kq.kq.kq.oq$oq, reason: collision with other inner class name */
    public class C0042oq {
        private volatile SQLiteDatabase oq = null;

        public C0042oq() {
        }

        private void kq() {
            try {
                if (this.oq != null && this.oq.isOpen()) {
                    return;
                }
                synchronized (this) {
                    try {
                        if (this.oq == null || !this.oq.isOpen()) {
                            this.oq = syt.rjo().fou().kq(syt.rjo().rhi());
                            this.oq.setLockingEnabled(false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                if (oq()) {
                    throw th2;
                }
            }
        }

        private boolean oq() {
            SQLiteDatabase sQLiteDatabase = this.oq;
            return sQLiteDatabase != null && sQLiteDatabase.inTransaction();
        }

        public void kq(String str) throws SQLException {
            try {
                kq();
                this.oq.execSQL(str);
            } catch (Throwable th) {
                if (oq()) {
                    throw th;
                }
            }
        }

        public Cursor kq(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            try {
                kq();
                return this.oq.query(str, strArr, str2, strArr2, str3, str4, str5);
            } catch (Throwable th) {
                kq kqVar = new kq();
                if (oq()) {
                    throw th;
                }
                return kqVar;
            }
        }

        public int kq(String str, ContentValues contentValues, String str2, String[] strArr) throws Exception {
            try {
                kq();
                return this.oq.update(str, contentValues, str2, strArr);
            } catch (Exception e) {
                if (oq()) {
                    throw e;
                }
                return 0;
            }
        }

        public long kq(String str, String str2, ContentValues contentValues) throws Exception {
            try {
                kq();
                return this.oq.insert(str, str2, contentValues);
            } catch (Exception e) {
                if (oq()) {
                    throw e;
                }
                return -1L;
            }
        }

        public synchronized void kq(String str, String str2, List<com.bytedance.sdk.component.rhi.kq.fou.kq> list) {
            JSONObject jSONObjectRjo;
            try {
                try {
                    kq();
                    this.oq.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    for (int i = 0; i < list.size(); i++) {
                        com.bytedance.sdk.component.rhi.kq.fou.kq kqVar = list.get(i);
                        if (kqVar != null && (jSONObjectRjo = kqVar.rjo()) != null) {
                            contentValues.put("id", kqVar.bob());
                            String strOq = syt.rjo().mxq().oq(jSONObjectRjo.toString());
                            if (!TextUtils.isEmpty(strOq)) {
                                contentValues.put(SDKConstants.PARAM_VALUE, strOq);
                                contentValues.put("gen_time", Long.valueOf(System.currentTimeMillis()));
                                contentValues.put("retry", (Integer) 0);
                                contentValues.put("encrypt", (Integer) 1);
                                if (com.bytedance.sdk.component.rhi.kq.bob.kq.fou() && kqVar.nn() > 0 && (kqVar.fou() == 0 || kqVar.fou() == 3)) {
                                    contentValues.put("channel", Integer.valueOf(kqVar.nn()));
                                }
                                this.oq.insert(str, str2, contentValues);
                            }
                            contentValues.clear();
                        }
                    }
                    this.oq.setTransactionSuccessful();
                    list.size();
                    if (this.oq != null) {
                        this.oq.endTransaction();
                    }
                } catch (Exception e) {
                    list.size();
                    if (!oq()) {
                        if (this.oq != null) {
                            this.oq.endTransaction();
                        }
                    } else {
                        throw e;
                    }
                }
            } catch (Throwable th) {
                if (this.oq != null) {
                    this.oq.endTransaction();
                }
                throw th;
            }
        }

        public int kq(String str, String str2, String[] strArr) throws Exception {
            try {
                kq();
                return this.oq.delete(str, str2, strArr);
            } catch (Exception e) {
                if (oq()) {
                    throw e;
                }
                return 0;
            }
        }
    }
}
