package com.applovin.impl.sdk.nativeAd;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.f2;
import com.applovin.impl.i5;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class a extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final AppLovinNativeAdImpl f1064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final InterfaceC0059a f1065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f1066i;

    /* JADX INFO: renamed from: com.applovin.impl.sdk.nativeAd.a$a, reason: collision with other inner class name */
    public interface InterfaceC0059a {
        void a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public a(AppLovinNativeAdImpl appLovinNativeAdImpl, com.applovin.impl.sdk.k kVar, InterfaceC0059a interfaceC0059a) {
        super("TaskCacheNativeAd", kVar);
        this.f1066i = UUID.randomUUID().toString();
        this.f1064g = appLovinNativeAdImpl;
        this.f1065h = interfaceC0059a;
    }

    private float a(Uri uri) {
        File file = new File(uri.getPath());
        if (!file.exists()) {
            return -1.0f;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(fileInputStream, null, options);
                int i2 = options.outWidth;
                int i3 = options.outHeight;
                if (i2 <= 0 || i3 <= 0) {
                    fileInputStream.close();
                    return -1.0f;
                }
                float f = i2 / i3;
                fileInputStream.close();
                return f;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Failed to calculate aspect ratio", e);
            }
        }
    }

    private Uri b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Attempting to cache resource: " + uri);
        }
        String strA = this.a.G().a(a(), uri.toString(), this.f1064g.getCachePrefix(), Collections.emptyList(), false, false, 1, this.f1066i, f2.a(this.f1064g));
        if (TextUtils.isEmpty(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unable to cache resource for uri: " + uri);
            }
            return null;
        }
        File fileA = this.a.G().a(strA, a());
        if (fileA != null) {
            Uri uriFromFile = Uri.fromFile(fileA);
            if (uriFromFile != null) {
                return uriFromFile;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unable to extract Uri from image file");
            }
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "Unable to retrieve File from cached image filename = " + strA);
        }
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Begin caching ad #" + this.f1064g.getAdIdNumber() + "...");
        }
        Uri uriB = b(this.f1064g.getIconUri());
        if (uriB != null) {
            this.f1064g.setIconUri(uriB);
        }
        Uri uriB2 = b(this.f1064g.getMainImageUri());
        if (uriB2 != null) {
            this.f1064g.setMainImageUri(uriB2);
            float fA = a(uriB2);
            if (fA > 0.0f) {
                this.f1064g.setMainImageAspectRatio(fA);
            }
        }
        Uri uriB3 = b(this.f1064g.getPrivacyIconUri());
        if (uriB3 != null) {
            this.f1064g.setPrivacyIconUri(uriB3);
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Finished caching ad #" + this.f1064g.getAdIdNumber());
        }
        this.f1065h.a(this.f1064g);
    }
}
