package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class al {
    private static volatile al a;
    private Context b;
    private List<Integer> c = new ArrayList();

    private al(Context context) {
        this.b = null;
        this.b = context;
    }

    public static al a(Context context) {
        if (a == null) {
            synchronized (al.class) {
                try {
                    if (a == null) {
                        a = new al(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public int b() {
        Intent intentRegisterReceiver = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return intentRegisterReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        Intent intentRegisterReceiver = this.b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return Math.round(((intentRegisterReceiver.getIntExtra("level", 0) / intentRegisterReceiver.getIntExtra("scale", 0)) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        if (this.c.size() <= 0) {
            return "-1";
        }
        List<Integer> list = this.c;
        return String.valueOf(list.get(list.size() - 1).intValue() % UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
    }

    public synchronized String e() {
        return new JSONArray((Collection) this.c).toString();
    }

    @SuppressLint({"DefaultLocale"})
    public int f() {
        int iC;
        int iB = 0;
        try {
            synchronized (this) {
                iB = b();
                iC = c();
            }
            return (iB * UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS) + iC;
        } catch (Exception unused) {
            return iB * UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
        }
    }

    public void a() {
        int iF = f();
        if (iF == -1) {
            return;
        }
        this.c.add(Integer.valueOf(iF));
        try {
            int size = this.c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.c.subList(size - 10, size));
                this.c.clear();
                this.c = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
