package cn.jiguang.commons.a;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class u implements Parcelable {
    public static final Parcelable.Creator<u> CREATOR = new v();
    private int a;
    private int b;
    private String c;
    private String d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<String> f196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l f198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f200k;
    private int l;
    private String m;
    private int n;
    private int o;
    private int p;
    private int q;
    private String r;
    private String s;
    private int t;
    private List<Integer> u;

    public u() {
        this.c = "";
        this.d = "";
        this.l = Integer.MIN_VALUE;
        this.m = "";
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = "";
        this.s = "";
        this.t = -1;
        this.f196g = new ArrayList();
        this.u = new ArrayList();
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("src", this.f199j);
        jSONObject.put("type", this.a);
        jSONObject.put("class", this.b);
        Object obj = this.c;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("address", obj);
        Object obj2 = this.d;
        jSONObject.put("name", obj2 != null ? obj2 : "");
        jSONObject.put("b_state", this.e);
        jSONObject.put("rssi", this.f);
        JSONArray jSONArray = new JSONArray();
        List<String> list = this.f196g;
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    jSONArray.put(str);
                }
            }
        }
        jSONObject.put("uuids", jSONArray);
        int i2 = this.f200k;
        if (i2 > 0) {
            jSONObject.put("ble_type", i2);
        }
        int i3 = this.l;
        if (i3 != Integer.MIN_VALUE) {
            jSONObject.put("tx_pow", i3);
        }
        if (!TextUtils.isEmpty(this.m)) {
            jSONObject.put("alias", this.m);
        }
        int i4 = this.n;
        if (i4 != 0) {
            jSONObject.put("gap_a", i4);
        }
        int i5 = this.o;
        if (i5 >= 0) {
            jSONObject.put("is_leg", i5);
        }
        int i6 = this.p;
        if (i6 >= 0) {
            jSONObject.put("pa_intv", i6);
        }
        int i7 = this.q;
        if (i7 >= 0) {
            jSONObject.put("d_stat", i7);
        }
        if (!TextUtils.isEmpty(this.r) && !"255".equals(this.r) && !"-1".equals(this.r)) {
            jSONObject.put("adv_sid", this.r);
        }
        if (!TextUtils.isEmpty(this.s)) {
            jSONObject.put("mfg_d", this.s);
        }
        int i8 = this.t;
        if (i8 > 0) {
            jSONObject.put("conn_st", i8);
        }
        List<Integer> list2 = this.u;
        if (list2 != null && !list2.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<Integer> it = this.u.iterator();
            while (it.hasNext()) {
                jSONArray2.put(it.next());
            }
            jSONObject.put("svc_caps", jSONArray2);
        }
        j jVar = this.f197h;
        if (jVar != null) {
            jSONObject.put("edd", jVar.a());
        }
        l lVar = this.f198i;
        if (lVar != null) {
            jSONObject.put("iBe", lVar.a());
        }
        return jSONObject;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        return this.e;
    }

    public final int f() {
        return this.f;
    }

    public final List<String> g() {
        return this.f196g;
    }

    public final j h() {
        return this.f197h;
    }

    public final l i() {
        return this.f198i;
    }

    public final int j() {
        return this.f200k;
    }

    public final int k() {
        return this.l;
    }

    public final String l() {
        return this.m;
    }

    public final int m() {
        return this.n;
    }

    public final int n() {
        return this.o;
    }

    public final int o() {
        return this.p;
    }

    public final int p() {
        return this.q;
    }

    public final String q() {
        return this.r;
    }

    public final String r() {
        return this.s;
    }

    public final int s() {
        return this.t;
    }

    public final List<Integer> t() {
        return this.u;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeStringList(this.f196g);
        parcel.writeParcelable(this.f197h, i2);
        parcel.writeParcelable(this.f198i, i2);
        parcel.writeInt(this.f199j);
        parcel.writeInt(this.f200k);
        parcel.writeInt(this.l);
        parcel.writeString(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeInt(this.t);
        parcel.writeList(this.u);
    }

    public u(Parcel parcel) {
        this.c = "";
        this.d = "";
        this.l = Integer.MIN_VALUE;
        this.m = "";
        this.o = -1;
        this.p = -1;
        this.q = -1;
        this.r = "";
        this.s = "";
        this.t = -1;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.f196g = parcel.createStringArrayList();
        this.f197h = (j) parcel.readParcelable(j.class.getClassLoader());
        this.f198i = (l) parcel.readParcelable(l.class.getClassLoader());
        this.f199j = parcel.readInt();
        this.f200k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readString();
        this.n = parcel.readInt();
        this.o = parcel.readInt();
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.t = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        this.u = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
    }

    public final void a(int i2) {
        this.a = i2;
    }

    public final void b(int i2) {
        this.b = i2;
    }

    public final void c(int i2) {
        this.e = i2;
    }

    public final void d(int i2) {
        this.f = i2;
    }

    public final void e(int i2) {
        this.f199j = i2;
    }

    public final void f(int i2) {
        this.f200k = i2;
    }

    public final void g(int i2) {
        this.l = i2;
    }

    public final void h(int i2) {
        this.n = i2;
    }

    public final void i(int i2) {
        this.o = i2;
    }

    public final void j(int i2) {
        this.p = i2;
    }

    public final void k(int i2) {
        this.q = i2;
    }

    public final void l(int i2) {
        this.t = i2;
    }

    public final void a(j jVar) {
        this.f197h = jVar;
    }

    public final void b(String str) {
        if (str == null) {
            str = "";
        }
        this.d = str;
    }

    public final void c(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        this.f196g.add(str);
    }

    public final void d(String str) {
        if (str == null) {
            str = "";
        }
        this.m = str;
    }

    public final void e(String str) {
        if (str == null) {
            str = "";
        }
        this.r = str;
    }

    public final void f(String str) {
        if (str == null) {
            str = "";
        }
        this.s = str;
    }

    public final void a(l lVar) {
        this.f198i = lVar;
    }

    public final void a(String str) {
        if (str == null) {
            str = "";
        }
        this.c = str;
    }

    public final void a(List<Integer> list) {
        this.u = list;
    }
}
