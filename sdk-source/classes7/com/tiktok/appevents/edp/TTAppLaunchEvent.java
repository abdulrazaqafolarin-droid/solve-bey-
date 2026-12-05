package com.tiktok.appevents.edp;

import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTAppLaunchEvent {
    public JSONObject a;
    public long b;

    public TTAppLaunchEvent(JSONObject jSONObject, long j) {
        this.a = jSONObject;
        this.b = j;
    }

    public JSONObject getProp() {
        return this.a;
    }

    public long getTs() {
        return this.b;
    }

    public void setProp(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public void setTs(long j) {
        this.b = j;
    }
}
