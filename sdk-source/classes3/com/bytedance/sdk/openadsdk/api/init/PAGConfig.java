package com.bytedance.sdk.openadsdk.api.init;

import android.text.TextUtils;
import com.bytedance.sdk.component.rjo.bob.bob;
import com.bytedance.sdk.component.utils.fax;
import com.bytedance.sdk.component.utils.nze;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.api.PAGConstant;
import com.bytedance.sdk.openadsdk.core.zfx;
import com.bytedance.sdk.openadsdk.utils.wol;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class PAGConfig implements InitConfig {
    private static String dgq;
    private String kq;
    private String nn;
    private boolean oq;
    private boolean rhi;
    private String rjo;
    private String syt;
    private int bob = -1;
    private int fou = -1;
    private int csi = 0;

    public static void debugLog(boolean z2) {
        if (zfx.kq() != null) {
            if (z2) {
                zfx.kq().bob(1);
                zfx.kq().kq();
                return;
            }
            zfx.kq().bob(0);
            bob.kq(bob.kq.OFF);
            nze.bob();
            com.bykv.vk.openvk.kq.kq.kq.rjo.bob.oq();
            fax.oq();
        }
    }

    public static int getGDPRConsent() {
        if (!wol.dgq("getGdpr")) {
            return -1;
        }
        int iOq = zfx.kq().oq();
        if (iOq == 1) {
            return 0;
        }
        if (iOq == 0) {
            return 1;
        }
        return iOq;
    }

    public static int getPAConsent() {
        if (wol.dgq("getPAConsent")) {
            return zfx.kq().csi();
        }
        return -1;
    }

    public static void setAppIconId(int i) {
        if (zfx.kq() != null) {
            zfx.kq().fou(i);
        }
    }

    public static void setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
        wol.dgq("setGdpr");
        if (i < -1 || i > 1) {
            i = -1;
        }
        zfx.kq().oq(i);
    }

    public static void setPAConsent(@PAGConstant.PAGPAConsentType int i) {
        if (wol.dgq("setPAConsent")) {
            if (i == 1 || i == 0) {
                zfx.kq().csi(i);
            } else {
                zfx.kq().csi(-2);
            }
        }
    }

    public static void setPackageName(String str) {
        dgq = str;
    }

    public static void setUserData(String str) {
        if (zfx.kq() != null) {
            zfx.kq().oq(str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAdxId() {
        return this.nn;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getAppId() {
        return this.kq;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getData() {
        return this.syt;
    }

    public boolean getDebugLog() {
        return this.oq;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getGdpr() {
        return this.bob;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getPA() {
        return this.fou;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public String getPackageName() {
        return TextUtils.isEmpty(this.rjo) ? dgq : this.rjo;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public int getTitleBarTheme() {
        return this.csi;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isSupportMultiProcess() {
        return this.rhi;
    }

    @Override // com.bytedance.sdk.openadsdk.InitConfig
    public boolean isUseTextureView() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fou(String str) {
        this.nn = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(int i) {
        this.csi = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bob(String str) {
        this.rjo = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(String str) {
        this.syt = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(String str) {
        this.kq = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(boolean z2) {
        this.oq = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(int i) {
        this.fou = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kq(int i) {
        if (i < -1 || i > 1) {
            i = -1;
        }
        this.bob = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oq(boolean z2) {
        this.rhi = z2;
        com.bykv.vk.openvk.kq.kq.kq.bob.kq(z2);
    }

    public static class Builder {
        private String dgq;
        private String kq;
        private boolean oq;
        private String[] rjo;
        private String syt;
        private int bob = -1;
        private int fou = -1;
        private int csi = 0;
        private boolean rhi = false;
        private String nn = "";

        public Builder appId(String str) {
            this.kq = str;
            return this;
        }

        public PAGConfig build() {
            PAGConfig pAGConfig = new PAGConfig();
            pAGConfig.oq(this.kq);
            pAGConfig.bob(this.csi);
            pAGConfig.oq(this.rhi);
            pAGConfig.kq(this.bob);
            pAGConfig.oq(this.fou);
            pAGConfig.kq(this.oq);
            pAGConfig.bob(this.syt);
            pAGConfig.kq(this.dgq);
            pAGConfig.fou(this.nn);
            return pAGConfig;
        }

        public Builder debugLog(boolean z2) {
            this.oq = z2;
            return this;
        }

        public Builder needClearTaskReset(String... strArr) {
            this.rjo = strArr;
            return this;
        }

        public Builder setAdxId(String str) {
            this.nn = str;
            return this;
        }

        public Builder setGDPRConsent(@PAGConstant.PAGGDPRConsentType int i) {
            this.bob = i;
            return this;
        }

        public Builder setPAConsent(@PAGConstant.PAGPAConsentType int i) {
            if (i == 0 || i == 1) {
                this.fou = i;
            } else {
                this.fou = -2;
            }
            return this;
        }

        public Builder setPackageName(String str) {
            this.syt = str;
            return this;
        }

        public Builder setUserData(String str) {
            this.dgq = str;
            return this;
        }

        public Builder supportMultiProcess(boolean z2) {
            this.rhi = z2;
            return this;
        }

        public Builder titleBarTheme(int i) {
            this.csi = i;
            return this;
        }

        @Deprecated
        public Builder appIcon(int i) {
            return this;
        }

        public Builder useTextureView(boolean z2) {
            return this;
        }
    }
}
