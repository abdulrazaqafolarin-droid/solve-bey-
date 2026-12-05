package com.applovin.impl.sdk.nativeAd;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cn.jpush.android.api.InAppSlotParams;
import com.applovin.impl.d6;
import com.applovin.impl.h6;
import com.applovin.impl.i5;
import com.applovin.impl.n7;
import com.applovin.impl.o7;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.x4;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class b extends i5 implements a.InterfaceC0059a, AppLovinAdLoadListener {
    private final List A;
    private final List B;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final JSONObject f1067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f1068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f1069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f1070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f1071k;
    private String l;
    private Double m;
    private String n;
    private Uri o;
    private Uri p;
    private o7 q;
    private Uri r;
    private Uri s;
    private Uri t;
    private Uri u;
    private final List v;
    private final List w;
    private final List x;
    private final List y;
    private final List z;

    public b(JSONObject jSONObject, JSONObject jSONObject2, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super("TaskRenderNativeAd", kVar);
        this.f1070j = "";
        this.f1071k = "";
        this.l = "";
        this.m = null;
        this.n = "";
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.f1067g = jSONObject;
        this.f1068h = jSONObject2;
        this.f1069i = appLovinNativeAdLoadListener;
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String string = JsonUtils.getString(jSONObject, LoggingKeys.URL_KEY, null);
        if (StringUtils.isValidString(string)) {
            this.t = Uri.parse(string);
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Processed click destination URL: " + this.t);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "fallback", null);
        if (StringUtils.isValidString(string2)) {
            this.u = Uri.parse(string2);
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Processed click destination backup URL: " + this.u);
            }
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "clicktrackers", null);
        if (jSONArray != null) {
            if (!JsonUtils.getBoolean(this.f1067g, "use_requests_for_native_ad_click_postbacks", (Boolean) this.a.a(x4.O2)).booleanValue()) {
                try {
                    this.v.addAll(JsonUtils.toList(jSONArray));
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed click tracking URLs: " + this.v);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Failed to render click tracking URLs", th);
                        return;
                    }
                    return;
                }
            }
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray, i2, null);
                if (objectAtIndex instanceof String) {
                    String str = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str)) {
                        this.x.add(new com.applovin.impl.sdk.network.e.a(this.a).b(str).b(false).a(false).h(f()).a());
                    }
                }
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Processed click tracking requests: " + this.x);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Preparing native ad view components...");
        }
        try {
            appLovinNativeAdImpl.setUpNativeAdViewComponents();
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Successfully prepared native ad view components");
            }
            appLovinNativeAdImpl.getAdEventTracker().h();
            this.f1069i.onNativeAdLoaded(appLovinNativeAdImpl);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Failed to prepare native ad view components", th);
            }
            b(th.getMessage());
            this.a.D().a(this.b, "prepareNativeComponents", th);
        }
    }

    private void c(final AppLovinNativeAdImpl appLovinNativeAdImpl) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.nativeAd.q
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(appLovinNativeAdImpl);
            }
        });
    }

    private boolean f() {
        return JsonUtils.getBoolean(this.f1067g, "fire_native_ad_postbacks_from_webview", (Boolean) this.a.a(x4.N2)).booleanValue();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd appLovinAd) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "VAST ad rendered successfully");
        }
        this.q = (o7) appLovinAd;
        e();
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int i2) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "VAST ad failed to render");
        }
        e();
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // java.lang.Runnable
    public void run() {
        ?? r3 = 0;
        String string = JsonUtils.getString(this.f1067g, "privacy_icon_url", null);
        if (URLUtil.isValidUrl(string)) {
            this.r = Uri.parse(string);
        }
        String string2 = JsonUtils.getString(this.f1067g, "privacy_url", null);
        if (URLUtil.isValidUrl(string2)) {
            this.s = Uri.parse(string2);
        }
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f1067g, "ortb_response", (JSONObject) null);
        if (jSONObject == null || jSONObject.length() == 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "No oRtb response provided: " + this.f1067g);
            }
            b("No oRtb response provided");
            return;
        }
        String string3 = JsonUtils.getString(jSONObject, "version", null);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "value", (JSONObject) null);
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Rendering native ad for oRTB version: " + string3);
        }
        JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONObject2, "native", jSONObject2);
        a(JsonUtils.getJSONObject(jSONObject3, "link", (JSONObject) null));
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject3, "assets", null);
        if (jSONArray == null || jSONArray.length() == 0) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unable to retrieve assets - failing ad load: " + this.f1067g);
            }
            b("Unable to retrieve assets");
            return;
        }
        String str = "";
        int i2 = 0;
        while (i2 < jSONArray.length()) {
            JSONObject jSONObject4 = JsonUtils.getJSONObject(jSONArray, i2, (JSONObject) r3);
            if (jSONObject4.has("title")) {
                this.f1070j = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "title", (JSONObject) r3), TtmlNode.RUBY_TEXT, r3);
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.a(this.b, "Processed title: " + this.f1070j);
                }
            } else if (jSONObject4.has("link")) {
                a(JsonUtils.getJSONObject(jSONObject4, "link", (JSONObject) r3));
            } else if (jSONObject4.has("img")) {
                int i3 = JsonUtils.getInt(jSONObject4, TtmlNode.ATTR_ID, -1);
                JSONObject jSONObject5 = JsonUtils.getJSONObject(jSONObject4, "img", (JSONObject) r3);
                int i4 = JsonUtils.getInt(jSONObject5, "type", -1);
                String string4 = JsonUtils.getString(jSONObject5, LoggingKeys.URL_KEY, r3);
                if (i4 == 1 || 3 == i3) {
                    this.o = Uri.parse(string4);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed icon URL: " + this.o);
                    }
                } else if (i4 == 3 || 2 == i3) {
                    this.p = Uri.parse(string4);
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed main image URL: " + this.p);
                    }
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.k(this.b, "Unrecognized image: " + jSONObject4);
                    }
                    int i5 = JsonUtils.getInt(jSONObject5, "w", -1);
                    int i6 = JsonUtils.getInt(jSONObject5, CmcdData.Factory.STREAMING_FORMAT_HLS, -1);
                    if (i5 <= 0 || i6 <= 0) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.k(this.b, "Skipping...");
                        }
                    } else if (i5 / i6 > 1.0d) {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.a(this.b, "Inferring main image from " + i5 + "x" + i6 + "...");
                        }
                        this.p = Uri.parse(string4);
                    } else {
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.a(this.b, "Inferring icon image from " + i5 + "x" + i6 + "...");
                        }
                        this.o = Uri.parse(string4);
                    }
                }
            } else if (jSONObject4.has("video")) {
                String string5 = JsonUtils.getString(JsonUtils.getJSONObject(jSONObject4, "video", (JSONObject) null), "vasttag", null);
                if (StringUtils.isValidString(string5)) {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed VAST video");
                    }
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.c.k(this.b, "Ignoring invalid \"vasttag\" for video: " + jSONObject4);
                }
                str = string5;
            } else if (jSONObject4.has("data")) {
                int i7 = JsonUtils.getInt(jSONObject4, TtmlNode.ATTR_ID, -1);
                JSONObject jSONObject6 = JsonUtils.getJSONObject(jSONObject4, "data", (JSONObject) null);
                int i8 = JsonUtils.getInt(jSONObject6, "type", -1);
                String string6 = JsonUtils.getString(jSONObject6, "value", null);
                if (i8 == 1 || i7 == 8) {
                    this.f1071k = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed advertiser: " + this.f1071k);
                    }
                } else if (i8 == 2 || i7 == 4) {
                    this.l = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed body: " + this.l);
                    }
                } else if (i8 == 12 || i7 == 5) {
                    this.n = string6;
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Processed cta: " + this.n);
                    }
                } else if (i8 == 3 || i7 == 6) {
                    double dA = n7.a(string6, -1.0d);
                    if (dA != -1.0d) {
                        this.m = Double.valueOf(dA);
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.a(this.b, "Processed star rating: " + this.m);
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Received invalid star rating: " + string6);
                    }
                } else if (com.applovin.impl.sdk.o.a()) {
                    this.c.k(this.b, "Skipping unsupported data: " + jSONObject4);
                }
            } else if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unsupported asset object: " + jSONObject4);
            }
            i2++;
            r3 = 0;
        }
        String string7 = JsonUtils.getString(jSONObject3, "jstracker", null);
        if (StringUtils.isValidString(string7)) {
            this.w.add(string7);
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Processed jstracker: " + string7);
            }
        }
        Object obj = null;
        JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject3, "imptrackers", null);
        if (jSONArray2 != null) {
            int i9 = 0;
            while (i9 < jSONArray2.length()) {
                Object objectAtIndex = JsonUtils.getObjectAtIndex(jSONArray2, i9, obj);
                if (objectAtIndex instanceof String) {
                    String str2 = (String) objectAtIndex;
                    if (!TextUtils.isEmpty(str2)) {
                        this.y.add(new com.applovin.impl.sdk.network.e.a(this.a).b(str2).b(false).a(false).h(f()).a());
                        if (com.applovin.impl.sdk.o.a()) {
                            this.c.a(this.b, "Processed imptracker URL: " + str2);
                        }
                    }
                }
                i9++;
                obj = null;
            }
        }
        ?? r4 = 0;
        JSONArray jSONArray3 = JsonUtils.getJSONArray(jSONObject3, "eventtrackers", null);
        if (jSONArray3 != null) {
            int i10 = 0;
            while (i10 < jSONArray3.length()) {
                JSONObject jSONObject7 = JsonUtils.getJSONObject(jSONArray3, i10, (JSONObject) r4);
                int i11 = JsonUtils.getInt(jSONObject7, InAppSlotParams.SLOT_KEY.EVENT, -1);
                int i12 = JsonUtils.getInt(jSONObject7, LoggingKeys.HTTP_METHOD_KEY, -1);
                String string8 = JsonUtils.getString(jSONObject7, LoggingKeys.URL_KEY, r4);
                if (!TextUtils.isEmpty(string8)) {
                    if (i12 == 1 || i12 == 2) {
                        if (i12 == 2 && string8.startsWith("<script")) {
                            this.w.add(string8);
                        } else {
                            com.applovin.impl.sdk.network.e eVarA = new com.applovin.impl.sdk.network.e.a(this.a).b(string8).b(false).a(false).h(f() || i12 == 2).a();
                            if (i11 == 1) {
                                this.y.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.c.a(this.b, "Processed impression URL: " + string8);
                                }
                            } else if (i11 == 2) {
                                this.z.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.c.a(this.b, "Processed viewable MRC50 URL: " + string8);
                                }
                            } else if (i11 == 3) {
                                this.A.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.c.a(this.b, "Processed viewable MRC100 URL: " + string8);
                                }
                            } else if (i11 == 4) {
                                this.B.add(eVarA);
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.c.a(this.b, "Processed viewable video 50 URL: " + string8);
                                }
                            } else if (i11 == 555) {
                                if (com.applovin.impl.sdk.o.a()) {
                                    this.c.a(this.b, "Ignoring processing of OMID URL: " + string8);
                                }
                            } else if (com.applovin.impl.sdk.o.a()) {
                                this.c.b(this.b, "Unsupported event tracker: " + jSONObject7);
                            }
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        this.c.b(this.b, "Unsupported method for event tracker: " + jSONObject7);
                    }
                }
                i10++;
                r4 = 0;
            }
        }
        if (!StringUtils.isValidString(str)) {
            e();
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Processing VAST video...");
        }
        this.a.q0().a(h6.a(str, JsonUtils.shallowCopy(this.f1067g), JsonUtils.shallowCopy(this.f1068h), this, this.a));
    }

    private void e() {
        AppLovinNativeAdImpl appLovinNativeAdImplBuild = new AppLovinNativeAdImpl.Builder(JsonUtils.shallowCopy(this.f1067g), JsonUtils.shallowCopy(this.f1068h), this.a).setTitle(this.f1070j).setAdvertiser(this.f1071k).setBody(this.l).setCallToAction(this.n).setStarRating(this.m).setIconUri(this.o).setMainImageUri(this.p).setPrivacyIconUri(this.r).setVastAd(this.q).setPrivacyDestinationUri(this.s).setClickDestinationUri(this.t).setClickDestinationBackupUri(this.u).setClickTrackingUrls(this.v).setJsTrackers(this.w).setClickTrackingRequests(this.x).setImpressionRequests(this.y).setViewableMRC50Requests(this.z).setViewableMRC100Requests(this.A).setViewableVideo50Requests(this.B).build();
        appLovinNativeAdImplBuild.getAdEventTracker().e();
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Starting cache task for type: " + appLovinNativeAdImplBuild.getType() + "...");
        }
        this.a.q0().a((i5) new a(appLovinNativeAdImplBuild, this.a, this), d6.b.CORE);
    }

    private void b(String str) {
        this.f1069i.onNativeAdLoadFailed(new AppLovinError(-6, str));
    }

    @Override // com.applovin.impl.sdk.nativeAd.a.InterfaceC0059a
    public void a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Successfully cached and loaded ad");
        }
        c(appLovinNativeAdImpl);
    }
}
