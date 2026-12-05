package com.google.ads.mediation.pangle;

import android.os.Bundle;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PangleExtras {

    public static class Builder {
        public String a;

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putString("user_data", this.a);
            return bundle;
        }

        public Builder setUserData(String str) {
            this.a = str;
            return this;
        }
    }

    public static class Keys {
    }
}
