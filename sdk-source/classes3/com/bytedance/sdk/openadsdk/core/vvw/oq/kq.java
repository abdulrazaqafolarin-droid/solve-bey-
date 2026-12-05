package com.bytedance.sdk.openadsdk.core.vvw.oq;

import android.text.TextUtils;
import com.blankj.utilcode.constant.TimeConstants;
import com.bumptech.glide.request.target.Target;
import com.facebook.internal.security.CertificateUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class kq extends bob implements Comparable<kq> {
    public long kq;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.vvw.oq.kq$kq, reason: collision with other inner class name */
    public static class C0081kq {
        private bob.EnumC0080bob bob = bob.EnumC0080bob.TRACKING_URL;
        private final String kq;
        private final long oq;

        public C0081kq(String str, long j) {
            this.kq = str;
            this.oq = j;
        }

        public kq kq() {
            return new kq(this.oq, this.kq, this.bob, Boolean.FALSE);
        }
    }

    public kq(long j, String str, bob.EnumC0080bob enumC0080bob, Boolean bool) {
        super(str, enumC0080bob, bool);
        this.kq = j;
    }

    public long kq() {
        return this.kq;
    }

    public JSONObject oq() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", bob());
        jSONObject.put("trackingMilliseconds", this.kq);
        return jSONObject;
    }

    public String toString() {
        return super.toString();
    }

    public static int kq(String str) {
        if (TextUtils.isEmpty(str)) {
            return Target.SIZE_ORIGINAL;
        }
        String[] strArrSplit = str.split(CertificateUtil.DELIMITER);
        if (strArrSplit.length == 3) {
            try {
                return (int) ((Integer.parseInt(strArrSplit[0]) * TimeConstants.HOUR) + (Integer.parseInt(strArrSplit[1]) * TimeConstants.MIN) + (Float.parseFloat(strArrSplit[2]) * 1000.0f));
            } catch (Throwable unused) {
            }
        }
        return Target.SIZE_ORIGINAL;
    }

    public boolean kq(long j) {
        return this.kq <= j && !csi();
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: kq, reason: merged with bridge method [inline-methods] */
    public int compareTo(kq kqVar) {
        if (kqVar == null) {
            return 1;
        }
        long j = this.kq;
        long j2 = kqVar.kq;
        if (j > j2) {
            return 1;
        }
        return j < j2 ? -1 : 0;
    }
}
