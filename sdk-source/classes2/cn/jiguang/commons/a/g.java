package cn.jiguang.commons.a;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class g implements Parcelable {
    public static final Parcelable.Creator<g> CREATOR = new h();
    private String a;
    private String b;
    private int c;
    private int d;
    private int e;
    private int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f141h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<u> f142i;

    public g() {
        this.a = "";
        this.b = "";
        this.e = -1;
        this.f = -1;
        this.f140g = -1;
        this.f141h = -1;
        this.f142i = new ArrayList();
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = this.a;
        if (obj == null) {
            obj = "";
        }
        jSONObject.put("name", obj);
        Object obj2 = this.b;
        jSONObject.put("address", obj2 != null ? obj2 : "");
        jSONObject.put("scan_m", this.c);
        jSONObject.put("state", this.d);
        int i2 = this.e;
        if (i2 >= 0) {
            jSONObject.put("le_2m", i2);
        }
        int i3 = this.f;
        if (i3 >= 0) {
            jSONObject.put("le_coded", i3);
        }
        int i4 = this.f140g;
        if (i4 >= 0) {
            jSONObject.put("le_ext_adv", i4);
        }
        int i5 = this.f141h;
        if (i5 >= 0) {
            jSONObject.put("le_max_adv_len", i5);
        }
        JSONArray jSONArray = new JSONArray();
        List<u> list = this.f142i;
        if (list != null) {
            for (u uVar : list) {
                if (uVar != null) {
                    JSONObject jSONObjectA = uVar.a();
                    if (jSONObjectA.length() > 0) {
                        jSONArray.put(jSONObjectA);
                    }
                }
            }
        }
        jSONObject.put("pls", jSONArray);
        return jSONObject;
    }

    public final void b(int i2) {
        this.d = i2;
    }

    public final void c(int i2) {
        this.e = i2;
    }

    public final void d(int i2) {
        this.f = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final void e(int i2) {
        this.f140g = i2;
    }

    public final void f(int i2) {
        this.f141h = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.f140g);
        parcel.writeInt(this.f141h);
        parcel.writeTypedList(this.f142i);
    }

    public g(Parcel parcel) {
        this.a = "";
        this.b = "";
        this.e = -1;
        this.f = -1;
        this.f140g = -1;
        this.f141h = -1;
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readInt();
        this.f = parcel.readInt();
        this.f140g = parcel.readInt();
        this.f141h = parcel.readInt();
        this.f142i = parcel.createTypedArrayList(u.CREATOR);
    }

    public final void a(int i2) {
        this.c = i2;
    }

    public final void b(String str) {
        if (str == null) {
            str = "";
        }
        this.b = str;
    }

    public final void a(u uVar) {
        if (uVar != null) {
            this.f142i.add(uVar);
        }
    }

    public final void a(String str) {
        if (str == null) {
            str = "";
        }
        this.a = str;
    }
}
