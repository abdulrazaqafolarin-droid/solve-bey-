package cn.jiguang.commons.a;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class b implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ JSONObject b;
    final /* synthetic */ boolean c;
    final /* synthetic */ a d;

    public b(a aVar, String str, JSONObject jSONObject, boolean z) {
        this.d = aVar;
        this.a = str;
        this.b = jSONObject;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            au.a();
            di.a("TopicManager", this.a + " real c, scd:" + au.a(this.a));
            JSONObject jSONObject = this.b;
            if (jSONObject == null) {
                this.d.a(this.c);
            } else {
                this.d.a(this.c, jSONObject);
            }
        } catch (Throwable th) {
            di.e("JCommon", "collect task failed, tag:" + this.a + ", err:" + th.getMessage());
        }
    }
}
