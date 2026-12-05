package com.adjust.sdk.webbridge;

import android.net.Uri;
import android.util.Log;
import android.webkit.WebView;
import com.adjust.sdk.AdjustAttribution;
import com.adjust.sdk.AdjustEventFailure;
import com.adjust.sdk.AdjustEventSuccess;
import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.AdjustSessionFailure;
import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.ILogger;
import com.adjust.sdk.network.UtilNetworking;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class AdjustBridgeUtil {
    /* JADX INFO: Access modifiers changed from: private */
    public static String byte2HexFormatted(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
        }
        return sb.toString();
    }

    public static void execAttributionCallbackCommand(final WebView webView, final String str, final AdjustAttribution adjustAttribution) {
        if (webView == null || adjustAttribution == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.2
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustAttribution.trackerName;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("trackerName", obj);
                    Object obj2 = adjustAttribution.trackerToken;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("trackerToken", obj2);
                    Object obj3 = adjustAttribution.campaign;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("campaign", obj3);
                    Object obj4 = adjustAttribution.network;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("network", obj4);
                    Object obj5 = adjustAttribution.creative;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("creative", obj5);
                    Object obj6 = adjustAttribution.adgroup;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("adgroup", obj6);
                    Object obj7 = adjustAttribution.clickLabel;
                    if (obj7 == null) {
                        obj7 = JSONObject.NULL;
                    }
                    jSONObject.put("clickLabel", obj7);
                    Object obj8 = adjustAttribution.adid;
                    if (obj8 == null) {
                        obj8 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj8);
                    Object obj9 = adjustAttribution.costType;
                    if (obj9 == null) {
                        obj9 = JSONObject.NULL;
                    }
                    jSONObject.put("costType", obj9);
                    Double d = adjustAttribution.costAmount;
                    jSONObject.put("costAmount", (d == null || d.isNaN()) ? 0.0d : adjustAttribution.costAmount.doubleValue());
                    Object obj10 = adjustAttribution.costCurrency;
                    if (obj10 == null) {
                        obj10 = JSONObject.NULL;
                    }
                    jSONObject.put("costCurrency", obj10);
                    Object obj11 = adjustAttribution.fbInstallReferrer;
                    if (obj11 == null) {
                        obj11 = JSONObject.NULL;
                    }
                    jSONObject.put("fbInstallReferrer", obj11);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void execEventFailureCallbackCommand(final WebView webView, final String str, final AdjustEventFailure adjustEventFailure) {
        if (webView == null || adjustEventFailure == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.6
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustEventFailure.eventToken;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("eventToken", obj);
                    Object obj2 = adjustEventFailure.message;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj2);
                    Object obj3 = adjustEventFailure.adid;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj3);
                    Object obj4 = adjustEventFailure.timestamp;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj4);
                    jSONObject.put("willRetry", adjustEventFailure.willRetry ? String.valueOf(true) : String.valueOf(false));
                    Object obj5 = adjustEventFailure.callbackId;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("callbackId", obj5);
                    Object obj6 = adjustEventFailure.jsonResponse;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj6);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void execEventSuccessCallbackCommand(final WebView webView, final String str, final AdjustEventSuccess adjustEventSuccess) {
        if (webView == null || adjustEventSuccess == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.5
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustEventSuccess.eventToken;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("eventToken", obj);
                    Object obj2 = adjustEventSuccess.message;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj2);
                    Object obj3 = adjustEventSuccess.adid;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj3);
                    Object obj4 = adjustEventSuccess.timestamp;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj4);
                    Object obj5 = adjustEventSuccess.callbackId;
                    if (obj5 == null) {
                        obj5 = JSONObject.NULL;
                    }
                    jSONObject.put("callbackId", obj5);
                    Object obj6 = adjustEventSuccess.jsonResponse;
                    if (obj6 == null) {
                        obj6 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj6);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void execSessionFailureCallbackCommand(final WebView webView, final String str, final AdjustSessionFailure adjustSessionFailure) {
        if (webView == null || adjustSessionFailure == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.4
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustSessionFailure.message;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj);
                    Object obj2 = adjustSessionFailure.adid;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj2);
                    Object obj3 = adjustSessionFailure.timestamp;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj3);
                    jSONObject.put("willRetry", adjustSessionFailure.willRetry ? String.valueOf(true) : String.valueOf(false));
                    Object obj4 = adjustSessionFailure.jsonResponse;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj4);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void execSessionSuccessCallbackCommand(final WebView webView, final String str, final AdjustSessionSuccess adjustSessionSuccess) {
        if (webView == null || adjustSessionSuccess == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    Object obj = adjustSessionSuccess.message;
                    if (obj == null) {
                        obj = JSONObject.NULL;
                    }
                    jSONObject.put("message", obj);
                    Object obj2 = adjustSessionSuccess.adid;
                    if (obj2 == null) {
                        obj2 = JSONObject.NULL;
                    }
                    jSONObject.put("adid", obj2);
                    Object obj3 = adjustSessionSuccess.timestamp;
                    if (obj3 == null) {
                        obj3 = JSONObject.NULL;
                    }
                    jSONObject.put("timestamp", obj3);
                    Object obj4 = adjustSessionSuccess.jsonResponse;
                    if (obj4 == null) {
                        obj4 = JSONObject.NULL;
                    }
                    jSONObject.put("jsonResponse", obj4);
                    webView.loadUrl("javascript:" + str + "(" + jSONObject.toString() + ");");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public static void execSingleValueCallback(final WebView webView, final String str, final String str2) {
        if (webView == null) {
            return;
        }
        webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.7
            @Override // java.lang.Runnable
            public void run() {
                webView.loadUrl("javascript:" + str + "('" + str2 + "');");
            }
        });
    }

    public static Boolean fieldToBoolean(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.equalsIgnoreCase("true")) {
            return Boolean.TRUE;
        }
        if (string.equalsIgnoreCase("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Double fieldToDouble(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Double.valueOf(Double.parseDouble(obj.toString()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static Long fieldToLong(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(obj.toString()));
        } catch (Exception unused) {
            return null;
        }
    }

    public static String fieldToString(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        if (string.equals("null")) {
            return null;
        }
        return string;
    }

    public static ILogger getLogger() {
        return AdjustFactory.getLogger();
    }

    public static String[] jsonArrayToArray(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            strArr[i2] = jSONArray.get(i2).toString();
        }
        return strArr;
    }

    public static void sendDeeplinkToWebView(final WebView webView, final Uri uri) {
        if (webView != null) {
            webView.post(new Runnable() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.loadUrl("javascript:adjust_deeplink('" + uri.toString() + "');");
                }
            });
        }
    }

    public static UtilNetworking.IConnectionOptions testConnectionOptions() {
        return new UtilNetworking.IConnectionOptions() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.8
            @Override // com.adjust.sdk.network.UtilNetworking.IConnectionOptions
            public void applyConnectionOptions(HttpsURLConnection httpsURLConnection, String str) {
                UtilNetworking.createDefaultConnectionOptions().applyConnectionOptions(httpsURLConnection, str);
                try {
                    SSLContext sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{new X509TrustManager() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.8.1
                        @Override // javax.net.ssl.X509TrustManager
                        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str2) {
                            Log.d("TestApp", "checkClientTrusted ");
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str2) throws CertificateException {
                            Log.d("TestApp", "checkServerTrusted ");
                            try {
                                if (AdjustBridgeUtil.byte2HexFormatted(MessageDigest.getInstance("SHA1").digest(x509CertificateArr[0].getEncoded())).equalsIgnoreCase("7BCFF44099A35BC093BB48C5A6B9A516CDFDA0D1")) {
                                } else {
                                    throw new CertificateException();
                                }
                            } catch (NoSuchAlgorithmException e) {
                                Log.e("TestApp", "testingMode error " + e.getMessage());
                            } catch (CertificateEncodingException e2) {
                                Log.e("TestApp", "testingMode error " + e2.getMessage());
                            }
                        }

                        @Override // javax.net.ssl.X509TrustManager
                        public X509Certificate[] getAcceptedIssuers() {
                            Log.d("TestApp", "getAcceptedIssuers");
                            return null;
                        }
                    }}, new SecureRandom());
                    httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                    httpsURLConnection.setHostnameVerifier(new HostnameVerifier() { // from class: com.adjust.sdk.webbridge.AdjustBridgeUtil.8.2
                        @Override // javax.net.ssl.HostnameVerifier
                        public boolean verify(String str2, SSLSession sSLSession) {
                            Log.d("TestApp", "verify hostname ");
                            return true;
                        }
                    });
                } catch (Exception e) {
                    Log.e("TestApp", "testingMode error " + e.getMessage());
                }
            }
        };
    }
}
