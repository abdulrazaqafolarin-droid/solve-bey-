package com.tiktok.iap;

import android.content.Context;
import androidx.annotation.NonNull;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.TTAppEventLogger;
import com.tiktok.appevents.TTPurchaseInfo;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.TTEDPEventTrack;
import com.tiktok.util.TTLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class TTInAppPurchaseWrapper {
    public static Context a;
    public static BillingClient b;
    public static final TTLogger c = new TTLogger(TTInAppPurchaseWrapper.class.getName(), TikTokBusinessSdk.getLogLevel());

    public static /* synthetic */ void d(Purchase purchase, boolean z, List list, BillingResult billingResult, List list2) {
        if (billingResult == null || billingResult.getResponseCode() != 0 || list2 == null) {
            g(list, purchase);
            return;
        }
        if (list2.size() <= 0) {
            if (z) {
                f(list, purchase, false);
                return;
            } else {
                g(list, purchase);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                TTPurchaseInfo tTPurchaseInfo = new TTPurchaseInfo(new JSONObject(purchase.getOriginalJson()), new JSONObject(((SkuDetails) it.next()).getOriginalJson()));
                tTPurchaseInfo.setAutoTrack(true);
                arrayList.add(tTPurchaseInfo);
            }
            TikTokBusinessSdk.trackGooglePlayPurchase(arrayList);
        } catch (Throwable th) {
            c.error(th, "query Sku And Track google play purchase error", new Object[0]);
        }
    }

    public static /* synthetic */ void e(boolean z, BillingResult billingResult, List list) {
        ArrayList skus;
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    jSONArray.put(new JSONObject(((Purchase) it.next()).getOriginalJson()));
                }
            }
            if (EDPConfig.enable_pay_show_track) {
                TTEDPEventTrack.trackPayShow(billingResult.getResponseCode(), jSONArray);
            }
        } catch (Throwable unused) {
        }
        if (z) {
            if (!TTAppEventLogger.autoTrackPaymentEnable || billingResult == null || billingResult.getResponseCode() != 0 || list == null) {
                if (billingResult.getResponseCode() == 1) {
                    c.info("user canceled", new Object[0]);
                    return;
                } else {
                    c.info("otherErr : %s", billingResult.getDebugMessage());
                    return;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Purchase purchase = (Purchase) it2.next();
                if (purchase != null && (skus = purchase.getSkus()) != null && skus.size() != 0) {
                    f(skus, purchase, true);
                }
            }
        }
    }

    public static void f(final List<String> list, final Purchase purchase, final boolean z) {
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (str != null && !str.isEmpty()) {
                    arrayList.add(str);
                }
            }
            SkuDetailsParams.Builder builderNewBuilder = SkuDetailsParams.newBuilder();
            if (z) {
                builderNewBuilder.setSkusList(arrayList).setType("inapp");
            } else {
                builderNewBuilder.setSkusList(arrayList).setType("subs");
            }
            b.querySkuDetailsAsync(builderNewBuilder.build(), new SkuDetailsResponseListener() { // from class: com.tiktok.iap.b
                public final void onSkuDetailsResponse(BillingResult billingResult, List list2) {
                    TTInAppPurchaseWrapper.d(purchase, z, list, billingResult, list2);
                }
            });
        } catch (Throwable th) {
            c.error(th, "query Sku And Track error", new Object[0]);
        }
    }

    public static void g(List<String> list, Purchase purchase) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (String str : list) {
                if (str != null && !str.isEmpty()) {
                    jSONArray.put(new JSONObject().put("quantity", purchase.getQuantity()).put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENT_ID, str));
                }
            }
            TikTokBusinessSdk.trackEvent(TTContentsEventConstants.ContentsEventName.EVENT_NAME_PURCHASE, new JSONObject().put(TTContentsEventConstants.Params.EVENT_PROPERTY_CONTENTS, jSONArray));
        } catch (Throwable th) {
            c.error(th, "Track Purchase error", new Object[0]);
        }
    }

    public static void registerIapTrack(final boolean z) {
        try {
            if (TikTokBusinessSdk.getApplicationContext() == null) {
                return;
            }
            a = TikTokBusinessSdk.getApplicationContext();
            b = BillingClient.newBuilder(a).setListener(new PurchasesUpdatedListener() { // from class: com.tiktok.iap.a
                public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                    TTInAppPurchaseWrapper.e(z, billingResult, list);
                }
            }).enablePendingPurchases().build();
            startBillingClient();
        } catch (Throwable th) {
            c.error(th, "register Iap track error", new Object[0]);
        }
    }

    public static void startBillingClient() {
        try {
            BillingClient billingClient = b;
            if (billingClient != null && !billingClient.isReady()) {
                b.startConnection(new BillingClientStateListener() { // from class: com.tiktok.iap.TTInAppPurchaseWrapper.1
                    public void onBillingServiceDisconnected() {
                        TTInAppPurchaseWrapper.c.info("billing service disconnected", new Object[0]);
                    }

                    public void onBillingSetupFinished(@NonNull BillingResult billingResult) {
                        if (billingResult.getResponseCode() == 0) {
                            TTInAppPurchaseWrapper.c.info("billing setup finished", new Object[0]);
                        } else {
                            TTInAppPurchaseWrapper.c.info("billing setup error %s", billingResult.getDebugMessage());
                        }
                    }
                });
            }
        } catch (Throwable th) {
            c.error(th, "start billing client connection error", new Object[0]);
        }
    }
}
