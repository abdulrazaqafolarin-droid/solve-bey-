package com.tiktok.util;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import androidx.annotation.RequiresApi;
import cn.jiguang.q.n;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.tiktok.BuildConfig;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.appevents.ReferrerInfo;
import com.tiktok.appevents.edp.EDPConfig;
import com.tiktok.appevents.edp.Sensig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class SystemInfoUtil {
    public static PackageManager a = null;
    public static PackageInfo b = null;
    public static Application c = null;
    public static String d = "";
    public static ReferrerInfo e;
    public static String f;

    static {
        try {
            Application applicationContext = TikTokBusinessSdk.getApplicationContext();
            c = applicationContext;
            PackageManager packageManager = applicationContext.getPackageManager();
            a = packageManager;
            b = packageManager.getPackageInfo(TikTokBusinessSdk.getApplicationContext().getPackageName(), 0);
        } catch (Exception unused) {
        }
        f = null;
    }

    public static String getAndroidVersion() {
        return Build.VERSION.SDK_INT + "";
    }

    public static String getAppName() {
        return c.getApplicationInfo().loadLabel(a).toString();
    }

    public static String getAppSessionId() {
        if (TextUtils.isEmpty(d)) {
            initAppSessionId();
        }
        return d;
    }

    public static int getAppVersionCode() {
        if (b == null) {
            return 0;
        }
        return Build.VERSION.SDK_INT >= 28 ? (int) n.a(b) : b.versionCode;
    }

    public static String getAppVersionName() {
        PackageInfo packageInfo = b;
        return packageInfo == null ? "" : packageInfo.versionName;
    }

    public static ReferrerInfo getInstallReferrer() {
        if (e == null) {
            initInstallReferrer();
        }
        return e;
    }

    public static String getLocalIpAddress() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getLocale() {
        return Locale.getDefault().getLanguage();
    }

    public static String getNetworkClass(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            return "3G";
                        case 13:
                        case 18:
                        case 19:
                            return "4G";
                        case 20:
                            return "5G";
                        default:
                            return "?";
                    }
                }
                return "?";
            }
            return "-";
        } catch (Exception unused) {
        }
    }

    public static String getPackageName() {
        return b.packageName;
    }

    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static int[] getScreenWidthAndHeight() {
        try {
            Display defaultDisplay = ((WindowManager) TikTokBusinessSdk.getApplicationContext().getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        } catch (Throwable unused) {
            return new int[]{0, 0};
        }
    }

    public static String getUserAgent() {
        if (f == null) {
            initUserAgent();
        }
        return f;
    }

    public static void initAppSessionId() {
        try {
            d = UUID.randomUUID().toString();
        } catch (Throwable unused) {
        }
    }

    public static void initInstallReferrer() {
        try {
            if (e != null) {
                return;
            }
            final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(TikTokBusinessSdk.getApplicationContext()).build();
            installReferrerClientBuild.startConnection(new InstallReferrerStateListener() { // from class: com.tiktok.util.SystemInfoUtil.1
                public void onInstallReferrerSetupFinished(final int i) {
                    try {
                        TTHandlerUtil.getInstance().post(new Runnable() { // from class: com.tiktok.util.SystemInfoUtil.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    if (i == 0) {
                                        try {
                                            ReferrerDetails installReferrer = installReferrerClientBuild.getInstallReferrer();
                                            SystemInfoUtil.e = new ReferrerInfo(installReferrer.getInstallReferrer(), installReferrer.getInstallBeginTimestampSeconds(), installReferrer.getReferrerClickTimestampSeconds());
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    installReferrerClientBuild.endConnection();
                                } catch (Throwable unused2) {
                                }
                            }
                        });
                    } catch (Throwable unused) {
                    }
                }

                public void onInstallReferrerServiceDisconnected() {
                }
            });
        } catch (Throwable unused) {
        }
    }

    @RequiresApi(api = 17)
    public static void initUserAgent() {
        if (f != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("ua_init", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)), null);
            TTKeyValueStore tTKeyValueStore = new TTKeyValueStore(TikTokBusinessSdk.getApplicationContext());
            String str = tTKeyValueStore.get(TTConst.TTSDK_USER_AGENT);
            f = str;
            if (TextUtils.isEmpty(str)) {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(TikTokBusinessSdk.getApplicationContext());
                f = defaultUserAgent;
                tTKeyValueStore.set(TTConst.TTSDK_USER_AGENT, defaultUserAgent);
            }
            e = null;
        } catch (Exception e2) {
            e = e2;
            f = System.getProperty("http.agent");
        }
        if (f == null) {
            f = "";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("ua_end", TTUtil.getMetaException(e, Long.valueOf(jCurrentTimeMillis2), 2).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis), null);
        } catch (Exception unused) {
        }
    }

    public static void updateSensigInfo() {
        try {
            Sensig sensigInfo = TTUtil.getSensigInfo(TikTokBusinessSdk.getApplicationContext());
            if (sensigInfo == null || TextUtils.isEmpty(sensigInfo.getRegexList())) {
                return;
            }
            EDPConfig.sensig_filtering_regex_version = sensigInfo.getVersion();
            EDPConfig.sensig_filtering_regex_list = sensigInfo.getRegexList();
        } catch (Throwable unused) {
        }
    }
}
