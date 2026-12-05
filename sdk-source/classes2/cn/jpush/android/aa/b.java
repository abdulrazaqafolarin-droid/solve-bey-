package cn.jpush.android.aa;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b {
    private SharedPreferences a;
    private SharedPreferences.Editor b;

    public b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("cn.jpush.statistics", 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public Map<String, Integer> a() {
        return this.a.getAll();
    }

    public void b() {
        this.b.clear();
        this.b.apply();
    }

    @SuppressLint({"CommitPrefEdits"})
    public void a(String str) {
        this.b.putInt(str, this.a.getInt(str, 0) + 1);
        this.b.apply();
    }
}
