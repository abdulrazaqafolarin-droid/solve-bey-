package cn.jiguang.commons.a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ct {
    private Context a;

    public ct(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[Catch: all -> 0x0072, TRY_ENTER, TryCatch #1 {all -> 0x0072, blocks: (B:17:0x0060, B:19:0x0066, B:22:0x0077), top: B:45:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[Catch: all -> 0x0072, TryCatch #1 {all -> 0x0072, blocks: (B:17:0x0060, B:19:0x0066, B:22:0x0077), top: B:45:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0077 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:17:0x0060, B:19:0x0066, B:22:0x0077), top: B:45:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:49:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String a(int i2, String str) {
        Cursor cursor;
        StringBuilder sb;
        String strB;
        Uri uri;
        Cursor cursorQuery;
        String string = null;
        try {
            try {
                if (i2 == 0) {
                    strB = hx.b("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1zTqeaHqknpahXd0Fww8QTTjy7MHX7/1f2JKNuxQ9omA==", f.c);
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            uri = null;
                        } else {
                            strB = hx.b("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1FXRr9EgPkoDQnyVgIu2tARnCHNUAAn6DU1ZkzxwPHKA==", f.c) + str;
                        }
                        cursorQuery = this.a.getContentResolver().query(uri, null, null, null, null);
                        if (cursorQuery != null) {
                            di.a("VivoDB", "return cursor is null,return");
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
                        return string;
                    }
                    strB = hx.b("HDjJBOCwNx0aZi+Z7p83oR6X29bt13JSzReihhERik1mRRRjMzvkebo9eb3zqoVhCi2GjcOItUY/+C68T3lxGg==", f.c) + str;
                }
                if (cursorQuery != null) {
                    di.a("VivoDB", "return cursor is null,return");
                } else if (cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th2) {
                cursor = cursorQuery;
                th = th2;
                try {
                    di.d("VivoDB", "get id error: " + th.getMessage());
                    if (cursor != null) {
                        try {
                        } catch (Throwable th3) {
                            th = th3;
                            sb = new StringBuilder("close cursor error: ");
                            sb.append(th.getMessage());
                            String string3 = sb.toString();
                        }
                    }
                } finally {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable th4) {
                            di.a("VivoDB", "close cursor error: " + th4.getMessage());
                        }
                    }
                }
            }
            uri = Uri.parse(strB);
            cursorQuery = this.a.getContentResolver().query(uri, null, null, null, null);
        } catch (Throwable th5) {
            th = th5;
            cursor = null;
        }
        return string;
    }
}
