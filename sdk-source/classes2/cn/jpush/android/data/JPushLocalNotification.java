package cn.jpush.android.data;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.PluginFCMMessagingService;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class JPushLocalNotification implements Serializable {
    private static final long serialVersionUID = 1472982106750878137L;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f363i;
    private int a = 1;
    private String b = "";
    private String c = "00";
    private String d = "00";
    private long e = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f364j = 1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f365k = 1;
    private String l = "";
    private String m = "";
    private int n = 0;
    private String o = "";

    private void a(String str, String str2, JSONObject jSONObject) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f364j == ((JPushLocalNotification) obj).f364j;
    }

    public long getBroadcastTime() {
        return this.e;
    }

    public long getBuilderId() {
        return this.f363i;
    }

    public String getCategory() {
        return this.o;
    }

    public String getContent() {
        return this.f;
    }

    public String getExtras() {
        return this.f362h;
    }

    public long getNotificationId() {
        return this.f364j;
    }

    public int getPriority() {
        return this.n;
    }

    public String getTitle() {
        return this.f361g;
    }

    public int hashCode() {
        long j2 = this.f364j;
        return (int) (j2 ^ (j2 >>> 32));
    }

    public void setBroadcastTime(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (i2 < 0 || i3 < 1 || i3 > 12 || i4 < 1 || i4 > 31 || i5 < 0 || i5 > 23 || i6 < 0 || i6 > 59 || i7 < 0 || i7 > 59) {
            Logger.ee("JPushLocalNotification", "Set time fail! Please check your args!");
            return;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, i3 - 1, i4, i5, i6, i7);
        Date time = calendar.getTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (time.getTime() < jCurrentTimeMillis) {
            this.e = jCurrentTimeMillis;
        } else {
            this.e = time.getTime();
        }
    }

    public void setBuilderId(long j2) {
        this.f363i = j2;
    }

    public void setCategory(String str) {
        this.o = str;
    }

    public void setContent(String str) {
        this.f = str;
    }

    public void setExtras(String str) {
        this.f362h = str;
    }

    public void setNotificationId(long j2) {
        this.f364j = (int) j2;
    }

    public void setPriority(int i2) {
        this.n = i2;
    }

    public void setTitle(String str) {
        this.f361g = str;
    }

    public String toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(this.f362h)) {
                jSONObject2.put("n_extras", new JSONObject(this.f362h));
            }
            jSONObject2.put(PluginFCMMessagingService.ImportanceV.KEY_NOTI_PRIORITY, this.n);
            a("n_category", this.o, jSONObject2);
            a("n_content", this.f, jSONObject2);
            a("n_title", this.f361g, jSONObject2);
            a("n_content", this.f, jSONObject2);
            jSONObject2.put("ad_t", 0);
            jSONObject.put("m_content", jSONObject2);
            a(JThirdPlatFormInterface.KEY_MSG_ID, "" + this.f364j, jSONObject);
            a("content_type", this.m, jSONObject);
            a("override_msg_id", this.l, jSONObject);
            jSONObject.put("n_only", this.f365k);
            jSONObject.put("n_builder_id", this.f363i);
            jSONObject.put("show_type", 3);
            jSONObject.put("notificaion_type", 1);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public void setBroadcastTime(long j2) {
        this.e = j2;
    }

    public void setBroadcastTime(Date date) {
        this.e = date.getTime();
    }
}
