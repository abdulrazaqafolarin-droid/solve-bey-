package cn.jiguang.commons.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new k();
    private String a;
    private int b;
    private String c;
    private List<Integer> d;
    private String e;
    private List<String> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f176k;
    private List<String> l;
    private List<String> m;

    public j() {
        this.a = "";
        this.b = -1;
        this.c = "";
        this.e = "";
        this.f172g = Integer.MIN_VALUE;
        this.d = new ArrayList();
        this.f = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i2 = this.b;
        if (i2 >= 0) {
            jSONObject.put("adv_f", i2);
        }
        String str = this.c;
        if (str != null && !str.isEmpty()) {
            jSONObject.put("name", this.c);
        }
        List<Integer> list = this.d;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Integer> it = this.d.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("man_id", jSONArray);
        }
        String str2 = this.e;
        if (str2 != null && !str2.isEmpty()) {
            jSONObject.put("s_data", this.e);
        }
        List<String> list2 = this.f;
        if (list2 != null && !list2.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator<String> it2 = this.f.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next());
            }
            jSONObject.put("s_uuids", jSONArray2);
        }
        int i3 = this.f172g;
        if (i3 != Integer.MIN_VALUE) {
            jSONObject.put("tpl", i3);
        }
        int i4 = this.f174i;
        if (i4 > 0) {
            jSONObject.put("pphy", i4);
        }
        int i5 = this.f175j;
        if (i5 > 0) {
            jSONObject.put("sphy", i5);
        }
        jSONObject.put("isC", this.f176k);
        List<String> list3 = this.l;
        if (list3 != null && !list3.isEmpty()) {
            JSONArray jSONArray3 = new JSONArray();
            Iterator<String> it3 = this.l.iterator();
            while (it3.hasNext()) {
                jSONArray3.put(it3.next());
            }
            jSONObject.put("o_uuids_k", jSONArray3);
        }
        List<String> list4 = this.m;
        if (list4 != null && !list4.isEmpty()) {
            JSONArray jSONArray4 = new JSONArray();
            Iterator<String> it4 = this.m.iterator();
            while (it4.hasNext()) {
                jSONArray4.put(it4.next());
            }
            jSONObject.put("s_uuids_k", jSONArray4);
        }
        return jSONObject;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final List<Integer> d() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        return this.e;
    }

    public final List<String> f() {
        return this.f;
    }

    public final int g() {
        return this.f172g;
    }

    public final int h() {
        return this.f174i;
    }

    public final int i() {
        return this.f175j;
    }

    public final int j() {
        return this.f176k;
    }

    public final List<String> k() {
        return this.l;
    }

    public final List<String> l() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeList(this.d);
        parcel.writeString(this.e);
        parcel.writeStringList(this.f);
        parcel.writeInt(this.f172g);
        parcel.writeInt(this.f173h);
        parcel.writeInt(this.f174i);
        parcel.writeInt(this.f175j);
        parcel.writeInt(this.f176k);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
    }

    public j(Parcel parcel) {
        this.a = "";
        this.b = -1;
        this.c = "";
        this.e = "";
        this.f172g = Integer.MIN_VALUE;
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.e = parcel.readString();
        this.f = parcel.createStringArrayList();
        this.f172g = parcel.readInt();
        this.f173h = parcel.readInt();
        this.f174i = parcel.readInt();
        this.f175j = parcel.readInt();
        this.f176k = parcel.readInt();
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
    }

    public final void a(int i2) {
        this.b = i2;
    }

    public final void b(int i2) {
        this.f172g = i2;
    }

    public final void c(int i2) {
        this.f174i = i2;
    }

    public final void d(int i2) {
        this.f175j = i2;
    }

    public final void e(int i2) {
        this.f176k = i2;
    }

    public final void a(String str) {
        if (str == null) {
            str = "";
        }
        this.c = str;
    }

    public final void b(String str) {
        if (str == null) {
            str = "";
        }
        this.e = str;
    }

    public final void c(List<String> list) {
        this.m = list;
    }

    public final void a(List<Integer> list) {
        this.d = list;
    }

    public final void b(List<String> list) {
        this.f = list;
    }
}
