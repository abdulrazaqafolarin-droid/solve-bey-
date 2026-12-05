package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinSdkUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class l5 extends i5 implements v3.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final com.applovin.impl.sdk.ad.b f877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AppLovinAdLoadListener f878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f879i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.applovin.impl.sdk.m f880j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Collection f881k;
    private boolean l;
    protected ExecutorService m;
    protected ExecutorService n;
    protected List o;
    private d0 p;

    public class a implements e0.a {
        public a() {
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            l5.this.f877g.a(uri);
            com.applovin.impl.sdk.o oVar = l5.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var = l5.this;
                l5Var.c.a(l5Var.b, "Ad updated with muteImageUri = " + uri);
            }
        }
    }

    public class b implements e0.a {
        public b() {
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            l5.this.f877g.b(uri);
            com.applovin.impl.sdk.o oVar = l5.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var = l5.this;
                l5Var.c.a(l5Var.b, "Ad updated with unmuteImageUri = " + uri);
            }
        }
    }

    public class c implements e0.a {
        final /* synthetic */ e0.a a;

        public c(e0.a aVar) {
            this.a = aVar;
        }

        @Override // com.applovin.impl.e0.a
        public void a(Uri uri) {
            if (uri == null) {
                com.applovin.impl.sdk.o oVar = l5.this.c;
                if (com.applovin.impl.sdk.o.a()) {
                    l5 l5Var = l5.this;
                    l5Var.c.b(l5Var.b, "Failed to cache video");
                }
                l5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
                Bundle bundle = new Bundle();
                bundle.putLong("ad_id", l5.this.f877g.getAdIdNumber());
                l5.this.a.t().a(bundle, "video_caching_failed");
                return;
            }
            com.applovin.impl.sdk.o oVar2 = l5.this.c;
            if (com.applovin.impl.sdk.o.a()) {
                l5 l5Var2 = l5.this;
                l5Var2.c.a(l5Var2.b, "Finish caching video for ad #" + l5.this.f877g.getAdIdNumber() + ". Updating ad with cachedVideoURL = " + uri);
            }
            this.a.a(uri);
        }
    }

    public class d implements d0.c {
        final /* synthetic */ e a;

        public d(e eVar) {
            this.a = eVar;
        }

        @Override // com.applovin.impl.d0.c
        public void a(String str, boolean z) {
            if (z) {
                l5.this.a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                return;
            }
            e eVar = this.a;
            if (eVar != null) {
                eVar.a(str);
            }
        }
    }

    public interface e {
        void a(String str);
    }

    public l5(String str, com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar, AppLovinAdLoadListener appLovinAdLoadListener) {
        super(str, kVar);
        this.f879i = UUID.randomUUID().toString();
        if (bVar == null) {
            throw new IllegalArgumentException("No ad specified.");
        }
        this.f877g = bVar;
        this.f878h = appLovinAdLoadListener;
        this.f880j = kVar.G();
        this.f881k = h();
        if (((Boolean) kVar.a(x4.I0)).booleanValue()) {
            if (kVar.q0().e()) {
                this.m = kVar.q0().a();
                this.n = kVar.q0().d();
                return;
            }
            String mediationServeId = StringUtils.isValidString(bVar.getMediationServeId()) ? bVar.getMediationServeId() : UUID.randomUUID().toString();
            this.m = kVar.q0().a("com.applovin.sdk.caching." + mediationServeId, ((Integer) kVar.a(x4.K0)).intValue());
            this.n = kVar.q0().a("com.applovin.sdk.caching.html." + mediationServeId, ((Integer) kVar.a(x4.L0)).intValue());
        }
    }

    private Collection h() {
        HashSet hashSet = new HashSet();
        for (char c2 : ((String) this.a.a(x4.D0)).toCharArray()) {
            hashSet.add(Character.valueOf(c2));
        }
        hashSet.add('\"');
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        AppLovinAdLoadListener appLovinAdLoadListener = this.f878h;
        if (appLovinAdLoadListener != null) {
            appLovinAdLoadListener.adReceived(this.f877g);
            this.f878h = null;
        }
    }

    @Override // com.applovin.impl.v3.a
    public void a(y2 y2Var) {
        if (y2Var.Q().equalsIgnoreCase(this.f877g.getMediationServeId())) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Updating flag for timeout...");
            }
            g();
        }
        this.a.Z().b(this);
    }

    public e0 b(String str, e0.a aVar) {
        return a(str, this.f877g.S(), true, aVar);
    }

    public Uri c(String str) {
        return b(str, this.f877g.S(), true);
    }

    public void f() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Rendered new ad:" + this.f877g);
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.cc
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        });
    }

    public void g() {
        this.l = true;
        List list = this.o;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.o.iterator();
            while (it.hasNext()) {
                ((c0) it.next()).a(true);
            }
        }
        if (this.a.q0().e()) {
            d0 d0Var = this.p;
            if (d0Var != null) {
                d0Var.c();
                return;
            }
            return;
        }
        ExecutorService executorService = this.m;
        if (executorService != null) {
            executorService.shutdown();
            this.m = null;
        }
        ExecutorService executorService2 = this.n;
        if (executorService2 != null) {
            executorService2.shutdown();
            this.n = null;
        }
    }

    public void j() {
        if (o0.d()) {
            return;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Caching mute images...");
        }
        Uri uriA = a(this.f877g.G(), "mute");
        if (uriA != null) {
            this.f877g.a(uriA);
        }
        Uri uriA2 = a(this.f877g.Y(), "unmute");
        if (uriA2 != null) {
            this.f877g.b(uriA2);
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Ad updated with muteImageFilename = " + this.f877g.G() + ", unmuteImageFilename = " + this.f877g.Y());
        }
    }

    public void k() {
        this.a.Z().b(this);
        if (!this.a.q0().e()) {
            ExecutorService executorService = this.m;
            if (executorService != null) {
                executorService.shutdown();
                this.m = null;
            }
            ExecutorService executorService2 = this.n;
            if (executorService2 != null) {
                executorService2.shutdown();
                this.n = null;
            }
        }
        MaxAdFormat maxAdFormatD = this.f877g.getAdZone().d();
        if (((Boolean) this.a.a(x4.X0)).booleanValue() && maxAdFormatD != null && maxAdFormatD.isFullscreenAd()) {
            this.a.h().b(this.f877g);
        }
        this.a.d0().a(this.f879i);
    }

    public boolean l() {
        return this.l;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f877g.b1()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Subscribing to timeout events...");
            }
            this.a.Z().a(this);
        }
    }

    public Uri b(String str, List list, boolean z) {
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Caching video " + str + "...");
        }
        int iA = this.a.G().a(str, this.f877g);
        Map mapA = f2.a((AppLovinAdImpl) this.f877g);
        String strA = this.f880j.a(a(), str, this.f877g.getCachePrefix(), list, z, iA, this.f879i, mapA);
        if (!StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Failed to cache video: " + str);
            }
            a(str, "cacheVideo", mapA);
            a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_VIDEO_RESOURCES);
            return null;
        }
        File fileA = this.f880j.a(strA, a());
        if (fileA == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unable to retrieve File from cached video filename = " + strA);
            }
            a(strA, "retrieveVideoFile", mapA);
            return null;
        }
        Uri uriFromFile = Uri.fromFile(fileA);
        if (uriFromFile == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Unable to create URI from cached video file = " + fileA);
            }
            a(strA, "extractUriFromVideoFile", mapA);
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Finish caching video for ad #" + this.f877g.getAdIdNumber() + ". Updating ad with cachedVideoFilename = " + strA);
        }
        return uriFromFile;
    }

    public String c(String str, List list, boolean z) {
        try {
            InputStream inputStreamA = this.f880j.a(str, list, z, f2.a((AppLovinAdImpl) this.f877g));
            if (inputStreamA == null) {
                if (inputStreamA != null) {
                    inputStreamA.close();
                }
                return null;
            }
            try {
                String strA = this.f880j.a(inputStreamA);
                inputStreamA.close();
                return strA;
            } catch (Throwable th) {
                try {
                    inputStreamA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Unknown failure to read input stream.", th3);
            }
            this.c.a(this.b, th3);
            this.a.D().a(this.b, "readInputStreamAsString", th3);
            return null;
        }
    }

    public List e() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Caching mute images...");
        }
        ArrayList arrayList = new ArrayList();
        if (this.f877g.G() != null) {
            arrayList.add(a(this.f877g.G().toString(), new a()));
        }
        if (this.f877g.Y() != null) {
            arrayList.add(a(this.f877g.Y().toString(), new b()));
        }
        return arrayList;
    }

    public List a(List list) {
        this.o = list;
        return this.a.q0().a(list, this.m);
    }

    public e0 a(String str, e0.a aVar) {
        return new e0(str, this.f877g, this.f879i, this.a, aVar);
    }

    public e0 a(String str, List list, boolean z, e0.a aVar) {
        if (TextUtils.isEmpty(str)) {
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            this.c.a(this.b, "No video to cache, skipping...");
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Caching video " + str + "...");
        }
        return new e0(str, this.f877g, list, z, this.f879i, this.a, new c(aVar));
    }

    public d0 a(String str, List list, e eVar) {
        d0 d0Var = new d0(str, this.f877g, list, this.n, this.f879i, this.a, new d(eVar));
        this.p = d0Var;
        return d0Var;
    }

    public Uri a(Uri uri, String str) {
        if (uri == null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "No " + str + " image to cache");
            }
            return null;
        }
        String string = uri.toString();
        if (TextUtils.isEmpty(string)) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Failed to cache " + str + " image");
            }
            return null;
        }
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Caching " + str + " image...");
        }
        return b(string);
    }

    public Uri b(String str) {
        return a(str, this.f877g.S(), true);
    }

    public Uri a(String str, List list, boolean z) {
        try {
            int iA = this.a.G().a(str, this.f877g);
            Map mapA = f2.a((AppLovinAdImpl) this.f877g);
            String strA = this.f880j.a(a(), str, this.f877g.getCachePrefix(), list, z, iA, this.f879i, mapA);
            if (StringUtils.isValidString(strA)) {
                File fileA = this.f880j.a(strA, a());
                if (fileA != null) {
                    Uri uriFromFile = Uri.fromFile(fileA);
                    if (uriFromFile != null) {
                        return uriFromFile;
                    }
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.b(this.b, "Unable to extract Uri from image file");
                    }
                    a(strA, "extractUriFromImageFile", mapA);
                    return null;
                }
                if (com.applovin.impl.sdk.o.a()) {
                    this.c.b(this.b, "Unable to retrieve File from cached image filename = " + strA);
                }
                a(strA, "retrieveImageFile", mapA);
                return null;
            }
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Failed to cache image: " + str);
            }
            a(str, "cacheImageResource", mapA);
            return null;
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Failed to cache image at url = " + str, th);
            }
            Map mapA2 = f2.a((AppLovinAdImpl) this.f877g);
            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, str, mapA2);
            this.a.D().a(this.b, "cacheImageResource", th, mapA2);
            return null;
        }
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        String strA0 = bVar.a0();
        if (bVar.J0() && StringUtils.isValidString(strA0)) {
            String strA = a(strA0, bVar.S(), bVar);
            bVar.c(strA);
            this.c.f(this.b, "Ad updated with video button HTML assets cached = " + strA);
        }
    }

    public String a(String str, List list, com.applovin.impl.sdk.ad.b bVar) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!((Boolean) this.a.a(x4.E0)).booleanValue()) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Resource caching is disabled, skipping cache...");
            }
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        List listQ = bVar.Q();
        List listH = bVar.H();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            int iIndexOf = 0;
            int i2 = 0;
            while (iIndexOf < sb.length()) {
                if (l()) {
                    return str;
                }
                iIndexOf = sb.indexOf(str2, i2);
                if (iIndexOf == -1) {
                    break;
                }
                int length = sb.length();
                int i3 = iIndexOf;
                while (!this.f881k.contains(Character.valueOf(sb.charAt(i3))) && i3 < length) {
                    i3++;
                }
                if (i3 > iIndexOf && i3 != length) {
                    String strSubstring = sb.substring(str2.length() + iIndexOf, i3);
                    String str3 = str2 + strSubstring;
                    if (StringUtils.isValidString(strSubstring) && !listH.contains(str3)) {
                        Uri uriA = a(str2, strSubstring);
                        if (uriA != null) {
                            sb.replace(iIndexOf, i3, uriA.toString());
                            bVar.a(uriA.toString(), str3);
                        } else {
                            if (listQ.contains(str3)) {
                                a(AppLovinErrorCodes.UNABLE_TO_PRECACHE_HTML_RESOURCES);
                                this.l = true;
                            }
                            if (com.applovin.impl.sdk.o.a()) {
                                this.c.b(this.b, "Failed to cache HTML Resource: " + str3);
                            }
                            a(str3, "cacheHtmlResource", f2.a((AppLovinAdImpl) bVar));
                        }
                    } else if (com.applovin.impl.sdk.o.a()) {
                        this.c.a(this.b, "Skip caching of optional or non-resource: " + strSubstring);
                    }
                    i2 = i3;
                } else {
                    if (com.applovin.impl.sdk.o.a()) {
                        this.c.b(this.b, "Unable to cache resource; ad HTML is invalid.");
                    }
                    return str;
                }
            }
        }
        return sb.toString();
    }

    private Uri a(String str, String str2) {
        File fileA = this.f880j.a(n7.a(Uri.parse(str2), this.f877g.getCachePrefix(), this.a), com.applovin.impl.sdk.k.o());
        if (fileA == null) {
            return null;
        }
        if (!((Boolean) this.a.a(x4.Q6)).booleanValue() && this.f880j.a(fileA)) {
            return Uri.parse("file://" + fileA.getAbsolutePath());
        }
        String str3 = str + str2;
        if (!this.f880j.a(fileA, str3, Arrays.asList(str), this.a.G().a(str3, this.f877g), this.f879i, f2.a((AppLovinAdImpl) this.f877g))) {
            return null;
        }
        return Uri.parse("file://" + fileA.getAbsolutePath());
    }

    public void a(int i2) {
        if (this.f878h != null) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Calling back ad load failed with error code: " + i2);
            }
            this.f878h.failedToReceiveAd(i2);
            this.f878h = null;
        }
        g();
    }

    public void a(String str, String str2, Map map) {
        HashMap map2 = new HashMap(map);
        CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, str, map2);
        this.a.D().a(d2.M0, str2, map2);
    }
}
