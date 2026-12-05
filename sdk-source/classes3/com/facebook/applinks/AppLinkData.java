package com.facebook.applinks;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.FacebookException;
import com.facebook.FacebookSdk;
import com.facebook.GraphRequest;
import com.facebook.appevents.AppEventsLogger;
import com.facebook.internal.AttributionIdentifiers;
import com.facebook.internal.ServerProtocol;
import com.facebook.internal.Utility;
import com.facebook.internal.Validate;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import com.facebook.share.internal.ShareConstants;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class AppLinkData {
    public static final String ARGUMENTS_EXTRAS_KEY = "extras";
    public static final String ARGUMENTS_NATIVE_CLASS_KEY = "com.facebook.platform.APPLINK_NATIVE_CLASS";
    public static final String ARGUMENTS_NATIVE_URL = "com.facebook.platform.APPLINK_NATIVE_URL";
    public static final String ARGUMENTS_REFERER_DATA_KEY = "referer_data";
    public static final String ARGUMENTS_TAPTIME_KEY = "com.facebook.platform.APPLINK_TAP_TIME_UTC";
    public static final String g = "com.facebook.applinks.AppLinkData";

    @Nullable
    public String a;

    @Nullable
    public Uri b;

    @Nullable
    public JSONObject c;

    @Nullable
    public Bundle d;

    @Nullable
    public String e;

    @Nullable
    public JSONObject f;

    public interface CompletionHandler {
        void onDeferredAppLinkDataFetched(@Nullable AppLinkData appLinkData);
    }

    @Nullable
    public static AppLinkData b(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION);
            if (jSONObject.getJSONObject(ServerProtocol.FALLBACK_DIALOG_PARAM_BRIDGE_ARGS).getString("method").equals("applink") && string.equals("2")) {
                AppLinkData appLinkData = new AppLinkData();
                JSONObject jSONObject2 = jSONObject.getJSONObject(ServerProtocol.FALLBACK_DIALOG_PARAM_METHOD_ARGS);
                appLinkData.c = jSONObject2;
                if (jSONObject2.has("ref")) {
                    appLinkData.a = appLinkData.c.getString("ref");
                } else if (appLinkData.c.has(ARGUMENTS_REFERER_DATA_KEY)) {
                    JSONObject jSONObject3 = appLinkData.c.getJSONObject(ARGUMENTS_REFERER_DATA_KEY);
                    if (jSONObject3.has("fb_ref")) {
                        appLinkData.a = jSONObject3.getString("fb_ref");
                    }
                }
                if (appLinkData.c.has("target_url")) {
                    Uri uri = Uri.parse(appLinkData.c.getString("target_url"));
                    appLinkData.b = uri;
                    appLinkData.f = e(uri);
                }
                if (appLinkData.c.has("extras")) {
                    JSONObject jSONObject4 = appLinkData.c.getJSONObject("extras");
                    if (jSONObject4.has(ShareConstants.DEEPLINK_CONTEXT)) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject(ShareConstants.DEEPLINK_CONTEXT);
                        if (jSONObject5.has(ShareConstants.PROMO_CODE)) {
                            appLinkData.e = jSONObject5.getString(ShareConstants.PROMO_CODE);
                        }
                    }
                }
                appLinkData.d = f(appLinkData.c);
                return appLinkData;
            }
        } catch (FacebookException e) {
            Utility.logd(g, "Unable to parse AppLink JSON", e);
        } catch (JSONException e2) {
            Utility.logd(g, "Unable to parse AppLink JSON", e2);
        }
        return null;
    }

    @Nullable
    public static AppLinkData c(Uri uri) {
        if (uri == null) {
            return null;
        }
        AppLinkData appLinkData = new AppLinkData();
        appLinkData.b = uri;
        appLinkData.f = e(uri);
        return appLinkData;
    }

    @Nullable
    public static AppLinkData createFromActivity(Activity activity) {
        if (CrashShieldHandler.isObjectCrashing(AppLinkData.class)) {
            return null;
        }
        try {
            Validate.notNull(activity, "activity");
            Intent intent = activity.getIntent();
            if (intent == null) {
                return null;
            }
            AppLinkData appLinkDataCreateFromAlApplinkData = createFromAlApplinkData(intent);
            if (appLinkDataCreateFromAlApplinkData == null) {
                appLinkDataCreateFromAlApplinkData = b(intent.getStringExtra("com.facebook.platform.APPLINK_ARGS"));
            }
            return appLinkDataCreateFromAlApplinkData == null ? c(intent.getData()) : appLinkDataCreateFromAlApplinkData;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, AppLinkData.class);
            return null;
        }
    }

    @Nullable
    public static AppLinkData createFromAlApplinkData(Intent intent) {
        String string;
        String string2;
        if (CrashShieldHandler.isObjectCrashing(AppLinkData.class) || intent == null) {
            return null;
        }
        try {
            Bundle bundleExtra = intent.getBundleExtra(com.facebook.bolts.AppLinks.KEY_NAME_APPLINK_DATA);
            if (bundleExtra == null) {
                return null;
            }
            AppLinkData appLinkData = new AppLinkData();
            Uri data = intent.getData();
            appLinkData.b = data;
            appLinkData.f = e(data);
            if (appLinkData.b == null && (string2 = bundleExtra.getString("target_url")) != null) {
                appLinkData.b = Uri.parse(string2);
            }
            appLinkData.d = bundleExtra;
            appLinkData.c = null;
            Bundle bundle = bundleExtra.getBundle(ARGUMENTS_REFERER_DATA_KEY);
            if (bundle != null) {
                appLinkData.a = bundle.getString("fb_ref");
            }
            Bundle bundle2 = bundleExtra.getBundle("extras");
            if (bundle2 != null && (string = bundle2.getString(ShareConstants.DEEPLINK_CONTEXT)) != null) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (jSONObject.has(ShareConstants.PROMO_CODE)) {
                        appLinkData.e = jSONObject.getString(ShareConstants.PROMO_CODE);
                    }
                } catch (JSONException e) {
                    Utility.logd(g, "Unable to parse deeplink_context JSON", e);
                }
            }
            return appLinkData;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, AppLinkData.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0092 A[Catch: JSONException -> 0x009d, Exception -> 0x00bf, TRY_ENTER, TryCatch #4 {JSONException -> 0x009d, blocks: (B:23:0x008c, B:26:0x0092, B:27:0x0095, B:29:0x0099), top: B:56:0x008c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099 A[Catch: JSONException -> 0x009d, Exception -> 0x00bf, TRY_LEAVE, TryCatch #4 {JSONException -> 0x009d, blocks: (B:23:0x008c, B:26:0x0092, B:27:0x0095, B:29:0x0099), top: B:56:0x008c, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac A[Catch: JSONException -> 0x00b7, Exception -> 0x00bf, TRY_ENTER, TryCatch #2 {JSONException -> 0x00b7, blocks: (B:33:0x00a6, B:36:0x00ac, B:37:0x00af, B:39:0x00b3), top: B:52:0x00a6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[Catch: JSONException -> 0x00b7, Exception -> 0x00bf, TRY_LEAVE, TryCatch #2 {JSONException -> 0x00b7, blocks: (B:33:0x00a6, B:36:0x00ac, B:37:0x00af, B:39:0x00b3), top: B:52:0x00a6, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void d(Context context, String str, CompletionHandler completionHandler) {
        JSONObject jSONObject;
        Bundle bundle;
        JSONObject jSONObject2;
        Bundle bundle2;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("event", "DEFERRED_APP_LINK");
            Utility.setAppEventAttributionParameters(jSONObject3, AttributionIdentifiers.getAttributionIdentifiers(context), AppEventsLogger.getAnonymousAppDeviceGUID(context), FacebookSdk.getLimitEventAndDataUsage(context), context);
            Utility.setAppEventExtendedDeviceInfoParameters(jSONObject3, FacebookSdk.getApplicationContext());
            jSONObject3.put("application_package_name", context.getPackageName());
            String str2 = String.format("%s/activities", str);
            AppLinkData appLinkDataB = null;
            try {
                JSONObject graphObject = GraphRequest.newPostRequest(null, str2, jSONObject3, null).executeAndWait().getGraphObject();
                if (graphObject != null) {
                    String strOptString = graphObject.optString("applink_args");
                    long jOptLong = graphObject.optLong("click_time", -1L);
                    String strOptString2 = graphObject.optString("applink_class");
                    String strOptString3 = graphObject.optString("applink_url");
                    if (!TextUtils.isEmpty(strOptString) && (appLinkDataB = b(strOptString)) != null) {
                        if (jOptLong != -1) {
                            try {
                                JSONObject jSONObject4 = appLinkDataB.c;
                                if (jSONObject4 != null) {
                                    jSONObject4.put(ARGUMENTS_TAPTIME_KEY, jOptLong);
                                }
                                Bundle bundle3 = appLinkDataB.d;
                                if (bundle3 != null) {
                                    bundle3.putString(ARGUMENTS_TAPTIME_KEY, Long.toString(jOptLong));
                                    if (strOptString2 != null) {
                                        try {
                                            jSONObject = appLinkDataB.c;
                                            if (jSONObject != null) {
                                                jSONObject.put(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                                            }
                                            bundle = appLinkDataB.d;
                                            if (bundle != null) {
                                                bundle.putString(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                                                if (strOptString3 != null) {
                                                    try {
                                                        jSONObject2 = appLinkDataB.c;
                                                        if (jSONObject2 != null) {
                                                            jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                                        }
                                                        bundle2 = appLinkDataB.d;
                                                        if (bundle2 != null) {
                                                            bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                                        }
                                                    } catch (JSONException unused) {
                                                        Utility.logd(g, "Unable to put app link URL in AppLinkData.arguments");
                                                    }
                                                }
                                            } else if (strOptString3 != null) {
                                                jSONObject2 = appLinkDataB.c;
                                                if (jSONObject2 != null) {
                                                    jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                                }
                                                bundle2 = appLinkDataB.d;
                                                if (bundle2 != null) {
                                                    bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                                }
                                            }
                                        } catch (JSONException unused2) {
                                            Utility.logd(g, "Unable to put app link class name in AppLinkData.arguments");
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = appLinkDataB.c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                        }
                                        bundle2 = appLinkDataB.d;
                                        if (bundle2 != null) {
                                            bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                        }
                                    }
                                } else if (strOptString2 != null) {
                                    jSONObject = appLinkDataB.c;
                                    if (jSONObject != null) {
                                        jSONObject.put(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                                    }
                                    bundle = appLinkDataB.d;
                                    if (bundle != null) {
                                        bundle.putString(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                                        if (strOptString3 != null) {
                                            jSONObject2 = appLinkDataB.c;
                                            if (jSONObject2 != null) {
                                                jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                            }
                                            bundle2 = appLinkDataB.d;
                                            if (bundle2 != null) {
                                                bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                            }
                                        }
                                    } else if (strOptString3 != null) {
                                        jSONObject2 = appLinkDataB.c;
                                        if (jSONObject2 != null) {
                                            jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                        }
                                        bundle2 = appLinkDataB.d;
                                        if (bundle2 != null) {
                                            bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                        }
                                    }
                                } else if (strOptString3 != null) {
                                    jSONObject2 = appLinkDataB.c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                    }
                                    bundle2 = appLinkDataB.d;
                                    if (bundle2 != null) {
                                        bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                    }
                                }
                            } catch (JSONException unused3) {
                                Utility.logd(g, "Unable to put tap time in AppLinkData.arguments");
                            }
                        } else if (strOptString2 != null) {
                            jSONObject = appLinkDataB.c;
                            if (jSONObject != null) {
                                jSONObject.put(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                            }
                            bundle = appLinkDataB.d;
                            if (bundle != null) {
                                bundle.putString(ARGUMENTS_NATIVE_CLASS_KEY, strOptString2);
                                if (strOptString3 != null) {
                                    jSONObject2 = appLinkDataB.c;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                    }
                                    bundle2 = appLinkDataB.d;
                                    if (bundle2 != null) {
                                        bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                    }
                                }
                            } else if (strOptString3 != null) {
                                jSONObject2 = appLinkDataB.c;
                                if (jSONObject2 != null) {
                                    jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                                }
                                bundle2 = appLinkDataB.d;
                                if (bundle2 != null) {
                                    bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                                }
                            }
                        } else if (strOptString3 != null) {
                            jSONObject2 = appLinkDataB.c;
                            if (jSONObject2 != null) {
                                jSONObject2.put(ARGUMENTS_NATIVE_URL, strOptString3);
                            }
                            bundle2 = appLinkDataB.d;
                            if (bundle2 != null) {
                                bundle2.putString(ARGUMENTS_NATIVE_URL, strOptString3);
                            }
                        }
                    }
                }
            } catch (Exception unused4) {
                Utility.logd(g, "Unable to fetch deferred applink from server");
            }
            completionHandler.onDeferredAppLinkDataFetched(appLinkDataB);
        } catch (JSONException e) {
            throw new FacebookException("An error occurred while preparing deferred app link", e);
        }
    }

    @Nullable
    public static JSONObject e(@Nullable Uri uri) {
        if (CrashShieldHandler.isObjectCrashing(AppLinkData.class) || uri == null) {
            return null;
        }
        try {
            String queryParameter = uri.getQueryParameter(com.facebook.bolts.AppLinks.KEY_NAME_APPLINK_DATA);
            if (queryParameter == null) {
                return null;
            }
            try {
                return new JSONObject(queryParameter);
            } catch (JSONException unused) {
                return null;
            }
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, AppLinkData.class);
            return null;
        }
    }

    public static Bundle f(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, f((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            bundleArr[i] = f(jSONArray.getJSONObject(i));
                            i++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            strArr[i] = jSONArray.get(i).toString();
                            i++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }

    public static void fetchDeferredAppLinkData(Context context, CompletionHandler completionHandler) {
        fetchDeferredAppLinkData(context, null, completionHandler);
    }

    public JSONObject getAppLinkData() {
        JSONObject jSONObject = this.f;
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    @Nullable
    public Bundle getArgumentBundle() {
        return this.d;
    }

    @Nullable
    public String getPromotionCode() {
        return this.e;
    }

    @Nullable
    public String getRef() {
        return this.a;
    }

    @Nullable
    public Bundle getRefererData() {
        Bundle bundle = this.d;
        if (bundle != null) {
            return bundle.getBundle(ARGUMENTS_REFERER_DATA_KEY);
        }
        return null;
    }

    @Nullable
    public Uri getTargetUri() {
        return this.b;
    }

    public boolean isAutoAppLink() {
        Uri uri = this.b;
        if (uri == null) {
            return false;
        }
        String host = uri.getHost();
        String scheme = this.b.getScheme();
        String str = String.format("fb%s", FacebookSdk.getApplicationId());
        JSONObject jSONObject = this.f;
        return jSONObject != null && jSONObject.optBoolean("is_auto_applink") && "applinks".equals(host) && str.equals(scheme);
    }

    public static void fetchDeferredAppLinkData(Context context, final String str, final CompletionHandler completionHandler) {
        Validate.notNull(context, "context");
        Validate.notNull(completionHandler, "completionHandler");
        if (str == null) {
            str = Utility.getMetadataApplicationId(context);
        }
        Validate.notNull(str, "applicationId");
        final Context applicationContext = context.getApplicationContext();
        FacebookSdk.getExecutor().execute(new Runnable() { // from class: com.facebook.applinks.AppLinkData.1
            @Override // java.lang.Runnable
            public void run() {
                if (CrashShieldHandler.isObjectCrashing(this)) {
                    return;
                }
                try {
                    AppLinkData.d(applicationContext, str, completionHandler);
                } catch (Throwable th) {
                    CrashShieldHandler.handleThrowable(th, this);
                }
            }
        });
    }
}
