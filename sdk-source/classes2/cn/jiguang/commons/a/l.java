package cn.jiguang.commons.a;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class l implements Parcelable {
    public static final Parcelable.Creator<l> CREATOR = new m();
    private String a;
    private int b;
    private int c;
    private int d;

    public l() {
        this.a = "";
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = this.a;
        if (str == null) {
            str = "";
        }
        jSONObject.put("pUuid", str);
        jSONObject.put("major", this.b);
        jSONObject.put("minor", this.c);
        jSONObject.put("mPo", this.d);
        return jSONObject;
    }

    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int e() {
        return this.d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }

    public l(Parcel parcel) {
        this.a = "";
        this.a = parcel.readString();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
    }

    public final void a(int i2) {
        this.b = i2;
    }

    public final void b(int i2) {
        this.c = i2;
    }

    public final void c(int i2) {
        this.d = i2;
    }

    public final void a(String str) {
        if (str == null) {
            str = "";
        }
        this.a = str;
    }
}
