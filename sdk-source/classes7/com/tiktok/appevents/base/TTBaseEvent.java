package com.tiktok.appevents.base;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTBaseEvent {
    public String eventId;
    public String eventName;
    public JSONObject properties;

    public static class Builder {
        public String eventId;
        public String eventName;
        public JSONObject properties = new JSONObject();

        public Builder(String str) {
            this.eventName = str;
        }

        private void a(String str, Object obj) {
            try {
                this.properties.put(str, obj);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        public Builder addProperty(String str, Object obj) {
            a(str, obj);
            return this;
        }

        public TTBaseEvent build() {
            return new TTBaseEvent(this.eventName, this.properties, this.eventId);
        }

        public Builder addProperty(String str, String str2) {
            a(str, str2);
            return this;
        }

        public Builder addProperty(String str, boolean z) {
            a(str, Boolean.valueOf(z));
            return this;
        }

        public Builder(String str, String str2) {
            this.eventName = str;
            this.eventId = str2;
        }

        public Builder addProperty(String str, double d) {
            a(str, Double.valueOf(d));
            return this;
        }

        public Builder addProperty(String str, int i) {
            a(str, Integer.valueOf(i));
            return this;
        }

        public Builder addProperty(String str, long j) {
            a(str, Long.valueOf(j));
            return this;
        }
    }

    public TTBaseEvent(String str, JSONObject jSONObject, String str2) {
        this.eventName = str;
        this.properties = jSONObject;
        this.eventId = str2;
    }

    public static Builder newBuilder(String str) {
        return new Builder(str);
    }

    public static Builder newBuilder(String str, String str2) {
        return new Builder(str, str2);
    }
}
