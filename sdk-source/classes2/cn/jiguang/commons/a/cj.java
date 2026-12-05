package cn.jiguang.commons.a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class cj {
    private Context a;
    private String b;

    public cj(Context context) {
        this.b = "";
        this.a = context;
        this.b = hx.b("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO", f.c);
    }

    public final String a(String str) {
        Cursor cursorQuery;
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String string = null;
        try {
            cursorQuery = this.a.getContentResolver().query(Uri.parse(this.b), null, null, new String[]{str}, null);
            try {
                if (cursorQuery == null) {
                    di.a("MeizuDB", "return cursor is null,return");
                } else if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable th) {
                        th = th;
                        sb = new StringBuilder("close cursor error: ");
                        sb.append(th.getMessage());
                        String string2 = sb.toString();
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    di.d("MeizuDB", "getId error: " + th.getMessage());
                    if (cursorQuery != null) {
                        try {
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(th.getMessage());
                            String string3 = sb.toString();
                        }
                    }
                } finally {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th4) {
                            di.a("MeizuDB", "close cursor error: " + th4.getMessage());
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            cursorQuery = null;
        }
        return string;
    }
}
