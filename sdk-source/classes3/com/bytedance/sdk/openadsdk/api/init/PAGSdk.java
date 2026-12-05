package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.rjo.fou;
import com.bytedance.sdk.component.syt.syt;
import com.bytedance.sdk.component.utils.uml;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.common.rhi;
import com.bytedance.sdk.openadsdk.core.sns;
import com.bytedance.sdk.openadsdk.core.suf;
import com.bytedance.sdk.openadsdk.core.zfx;
import com.bytedance.sdk.openadsdk.multipro.bob;
import com.bytedance.sdk.openadsdk.syt.kq;
import com.bytedance.sdk.openadsdk.utils.nz;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;

    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    static {
        kq.kq();
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && suf.fou() == 0) {
            kq.kq.add(pAGInitCallback);
        }
    }

    public static void closeMultiWebViewFileLock() {
        bob.kq();
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (rhi.kq()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            nz.csi(new syt("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    sns.oq(context);
                    biddingTokenCallback.onBiddingTokenCollected(kq.kq(pAGBiddingRequest));
                    com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(false);
                }
            });
        }
    }

    public static String getSDKVersion() {
        return zfx.kq() != null ? zfx.kq().bob() : "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        suf.oq().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
            @Override // java.lang.Runnable
            public void run() {
                kq.kq(context, pAGConfig, pAGInitCallback);
            }
        });
        suf.syt();
    }

    public static boolean isInitSuccess() {
        return suf.fou() == 1;
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        uml.kq(str);
        fou.kq(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && sns.fou().gm() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.mxq.bob.kq().kq(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z2) {
        rhi.kq(z2);
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (rhi.kq()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            nz.csi(new syt("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                    com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(false);
                }
            });
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (rhi.kq()) {
            biddingTokenCallback.onBiddingTokenCollected(null);
        } else {
            nz.csi(new syt("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.4
                @Override // java.lang.Runnable
                public void run() {
                    biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                    com.bytedance.sdk.openadsdk.fax.kq.oq.kq.kq().kq(false);
                }
            });
        }
    }

    public static String getBiddingToken(Context context) {
        if (rhi.kq()) {
            return null;
        }
        sns.oq(context);
        return getBiddingToken();
    }

    public static String getBiddingToken(Context context, String str) {
        if (rhi.kq()) {
            return null;
        }
        sns.oq(context);
        return getBiddingToken(str);
    }

    public static String getBiddingToken(String str) {
        if (rhi.kq()) {
            return null;
        }
        if (sns.kq() == null || zfx.kq() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return zfx.kq().kq(pAGBiddingRequest);
    }

    public static String getBiddingToken() {
        if (rhi.kq()) {
            return null;
        }
        return (sns.kq() == null || zfx.kq() == null) ? "" : zfx.kq().kq((PAGBiddingRequest) null);
    }
}
