package com.google.ads.mediation.mintegral;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class MintegralExtras {

    public static class Builder {
        public boolean a;

        @NonNull
        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putBoolean("mute_audio", this.a);
            return bundle;
        }

        @NonNull
        public Builder setMuteAudio(boolean z2) {
            this.a = z2;
            return this;
        }
    }

    public static class Keys {
    }
}
