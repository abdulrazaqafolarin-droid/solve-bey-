package com.hjq.permissions;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.protobuf.Reader;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes5.dex */
final class AndroidManifestParser {
    public static AndroidManifestInfo.ActivityInfo a(@NonNull XmlResourceParser xmlResourceParser) {
        AndroidManifestInfo.ActivityInfo activityInfo = new AndroidManifestInfo.ActivityInfo();
        activityInfo.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        activityInfo.b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "supportsPictureInPicture", false);
        return activityInfo;
    }

    @NonNull
    public static AndroidManifestInfo b(@NonNull Context context, int i) throws XmlPullParserException, IOException {
        AndroidManifestInfo androidManifestInfo = new AndroidManifestInfo();
        XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser(i, "AndroidManifest.xml");
        do {
            if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2) {
                String name = xmlResourceParserOpenXmlResourceParser.getName();
                if (TextUtils.equals("manifest", name)) {
                    androidManifestInfo.a = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package");
                }
                if (TextUtils.equals("uses-sdk", name)) {
                    androidManifestInfo.b = f(xmlResourceParserOpenXmlResourceParser);
                }
                if (TextUtils.equals("uses-permission", name) || TextUtils.equals("uses-permission-sdk-23", name) || TextUtils.equals("uses-permission-sdk-m", name)) {
                    androidManifestInfo.c.add(d(xmlResourceParserOpenXmlResourceParser));
                }
                if (TextUtils.equals("application", name)) {
                    androidManifestInfo.d = c(xmlResourceParserOpenXmlResourceParser);
                }
                if (TextUtils.equals("activity", name) || TextUtils.equals("activity-alias", name)) {
                    androidManifestInfo.e.add(a(xmlResourceParserOpenXmlResourceParser));
                }
                if (TextUtils.equals("service", name)) {
                    androidManifestInfo.f.add(e(xmlResourceParserOpenXmlResourceParser));
                }
            }
        } while (xmlResourceParserOpenXmlResourceParser.next() != 1);
        xmlResourceParserOpenXmlResourceParser.close();
        return androidManifestInfo;
    }

    public static AndroidManifestInfo.ApplicationInfo c(@NonNull XmlResourceParser xmlResourceParser) {
        AndroidManifestInfo.ApplicationInfo applicationInfo = new AndroidManifestInfo.ApplicationInfo();
        applicationInfo.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        applicationInfo.b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "requestLegacyExternalStorage", false);
        return applicationInfo;
    }

    public static AndroidManifestInfo.PermissionInfo d(@NonNull XmlResourceParser xmlResourceParser) {
        AndroidManifestInfo.PermissionInfo permissionInfo = new AndroidManifestInfo.PermissionInfo();
        permissionInfo.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        permissionInfo.b = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxSdkVersion", Reader.READ_DONE);
        permissionInfo.c = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "usesPermissionFlags", 0);
        return permissionInfo;
    }

    public static AndroidManifestInfo.ServiceInfo e(@NonNull XmlResourceParser xmlResourceParser) {
        AndroidManifestInfo.ServiceInfo serviceInfo = new AndroidManifestInfo.ServiceInfo();
        serviceInfo.a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        serviceInfo.b = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "permission");
        return serviceInfo;
    }

    public static AndroidManifestInfo.UsesSdkInfo f(@NonNull XmlResourceParser xmlResourceParser) {
        AndroidManifestInfo.UsesSdkInfo usesSdkInfo = new AndroidManifestInfo.UsesSdkInfo();
        usesSdkInfo.a = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minSdkVersion", 0);
        return usesSdkInfo;
    }
}
