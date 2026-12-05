package com.tiktok.appevents;

import android.content.Context;
import com.tiktok.util.TTUtil;
import java.io.Serializable;
import java.security.MessageDigest;
import kotlin.UByte;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTUserInfo implements Cloneable, Serializable {
    public static final String b = "com.tiktok.appevents.TTUserInfo";
    public static volatile TTUserInfo sharedInstance = new TTUserInfo();
    public transient boolean a = false;
    String anonymousId;
    String email;
    String externalId;
    String externalUserName;
    String phoneNumber;

    public static void reset(Context context, boolean z) {
        sharedInstance.anonymousId = TTUtil.getOrGenAnoId(context, z);
        sharedInstance.externalId = null;
        sharedInstance.externalUserName = null;
        sharedInstance.phoneNumber = null;
        sharedInstance.email = null;
        sharedInstance.a = false;
    }

    public static String toSha256(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b3 : messageDigest.digest()) {
                sb.append(Integer.toString((b3 & UByte.MAX_VALUE) + 256, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception e) {
            TTCrashHandler.handleCrash(b, e, 2);
            return null;
        }
    }

    public boolean isIdentified() {
        return this.a;
    }

    public void setEmail(String str) {
        this.email = toSha256(str);
    }

    public void setExternalId(String str) {
        this.externalId = toSha256(str);
    }

    public void setExternalUserName(String str) {
        this.externalUserName = toSha256(str);
    }

    public void setIdentified() {
        this.a = true;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = toSha256(str);
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.externalId;
            if (str != null) {
                jSONObject.put("external_id", str);
            }
            String str2 = this.externalUserName;
            if (str2 != null) {
                jSONObject.put("external_username", str2);
            }
            String str3 = this.phoneNumber;
            if (str3 != null) {
                jSONObject.put("phone_number", str3);
            }
            String str4 = this.email;
            if (str4 != null) {
                jSONObject.put("email", str4);
            }
        } catch (Exception e) {
            TTCrashHandler.handleCrash(b, e, 2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TTUserInfo m0clone() {
        try {
            return (TTUserInfo) super.clone();
        } catch (Exception unused) {
            return new TTUserInfo();
        }
    }
}
