package com.google.android.gms.internal.ads;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.gms.ads.RequestConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.9.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes4.dex */
public abstract class zzfxo extends SQLiteOpenHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfxo(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, zzfxq zzfxqVar) {
        super(context, true == str.equals(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED) ? null : str, (SQLiteDatabase.CursorFactory) null, i);
        zzfxl.zza();
    }
}
