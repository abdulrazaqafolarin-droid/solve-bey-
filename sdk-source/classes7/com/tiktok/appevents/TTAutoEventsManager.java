package com.tiktok.appevents;

import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTKeyValueStore;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
class TTAutoEventsManager {
    public static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final SimpleDateFormat d = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault());
    public final TTAppEventLogger a;
    public final TTKeyValueStore b = new TTKeyValueStore(TikTokBusinessSdk.getApplicationContext());

    public TTAutoEventsManager(TTAppEventLogger tTAppEventLogger) {
        this.a = tTAppEventLogger;
    }

    public final boolean a(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(5, 1);
        SimpleDateFormat simpleDateFormat = c;
        return simpleDateFormat.format(calendar.getTime()).equals(simpleDateFormat.format(date2));
    }

    public Boolean b(TTConst.AutoEvents autoEvents) {
        TTAppEventLogger tTAppEventLogger = this.a;
        return Boolean.valueOf(tTAppEventLogger.b && !tTAppEventLogger.c.contains(autoEvents));
    }

    public void c() {
        if (this.b.get(TTConst.TTSDK_APP_2DR_TIME) != null) {
            return;
        }
        String str = this.b.get(TTConst.TTSDK_APP_FIRST_INSTALL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Date date = d.parse(str);
            Date date2 = new Date();
            TTConst.AutoEvents autoEvents = TTConst.AutoEvents.SecondDayRetention;
            if (b(autoEvents).booleanValue() && a(date, date2) && TTAppEventLogger.autoTrackRetentionEnable) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", TTConst.TRACK_TYPE_AUTO);
                    this.a.track(autoEvents.name, jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.b.set(TTConst.TTSDK_APP_2DR_TIME, d.format(date2));
            }
        } catch (ParseException unused) {
        }
    }

    public final void d() {
        if (this.b.get(TTConst.TTSDK_APP_FIRST_INSTALL) != null) {
            return;
        }
        Date date = new Date();
        HashMap<String, Object> map = new HashMap<>();
        map.put(TTConst.TTSDK_APP_FIRST_INSTALL, d.format(date));
        TTConst.AutoEvents autoEvents = TTConst.AutoEvents.InstallApp;
        if (b(autoEvents).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", TTConst.TRACK_TYPE_AUTO);
                this.a.track(autoEvents.name, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        this.b.set(map);
    }

    public final void e() {
        TTConst.AutoEvents autoEvents = TTConst.AutoEvents.LaunchAPP;
        if (b(autoEvents).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", TTConst.TRACK_TYPE_AUTO);
                this.a.track(autoEvents.name, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.b.set(TTConst.TTSDK_APP_LAST_LAUNCH, d.format(new Date()));
        }
    }

    public void f() {
        d();
        c();
        e();
    }
}
