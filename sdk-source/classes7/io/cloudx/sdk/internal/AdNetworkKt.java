package io.cloudx.sdk.internal;

import com.unity3d.ads.BuildConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdNetwork.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u000e\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0000\u001a\u000e\u0010\u0004\u001a\u0004\u0018\u00010\u0002*\u00020\u0001H\u0000\u001a\f\u0010\u0005\u001a\u00020\u0002*\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"toAdNetwork", "Lio/cloudx/sdk/internal/AdNetwork;", "", "toAdapterPackagePrefix", "sdkPackagePrefix", "toBidRequestString", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AdNetworkKt {
    @Nullable
    public static final String sdkPackagePrefix(@NotNull AdNetwork adNetwork) {
        Intrinsics.checkNotNullParameter(adNetwork, "<this>");
        if (Intrinsics.areEqual(adNetwork, AdNetwork.CloudX.INSTANCE)) {
            return "io.cloudx";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.InMobi.INSTANCE)) {
            return "com.inmobi";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Magnite.INSTANCE)) {
            return "com.magnite.sdk";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Meta.INSTANCE)) {
            return "com.facebook.ads";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Mintegral.INSTANCE)) {
            return "com.mbridge.msdk";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.UnityAds.INSTANCE)) {
            return BuildConfig.LIBRARY_PACKAGE_NAME;
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Vungle.INSTANCE)) {
            return com.vungle.ads.BuildConfig.LIBRARY_PACKAGE_NAME;
        }
        if (adNetwork instanceof AdNetwork.Unknown) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r1.equals("cloudx") == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        return io.cloudx.sdk.internal.AdNetwork.CloudX.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r1.equals("testbidder") == false) goto L34;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final io.cloudx.sdk.internal.AdNetwork toAdNetwork(@org.jetbrains.annotations.NotNull java.lang.String r1) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1357518621: goto L5e;
                case -1183962098: goto L52;
                case -805296079: goto L46;
                case -291604229: goto L3a;
                case 3347973: goto L2e;
                case 829185343: goto L22;
                case 1126045977: goto L16;
                case 2146605318: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L66
        Ld:
            java.lang.String r0 = "testbidder"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6d
            goto L66
        L16:
            java.lang.String r0 = "mintegral"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L1f
            goto L66
        L1f:
            io.cloudx.sdk.internal.AdNetwork$Mintegral r1 = io.cloudx.sdk.internal.AdNetwork.Mintegral.INSTANCE
            goto L6f
        L22:
            java.lang.String r0 = "magnite"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L2b
            goto L66
        L2b:
            io.cloudx.sdk.internal.AdNetwork$Magnite r1 = io.cloudx.sdk.internal.AdNetwork.Magnite.INSTANCE
            goto L6f
        L2e:
            java.lang.String r0 = "meta"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L37
            goto L66
        L37:
            io.cloudx.sdk.internal.AdNetwork$Meta r1 = io.cloudx.sdk.internal.AdNetwork.Meta.INSTANCE
            goto L6f
        L3a:
            java.lang.String r0 = "unityAds"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L43
            goto L66
        L43:
            io.cloudx.sdk.internal.AdNetwork$UnityAds r1 = io.cloudx.sdk.internal.AdNetwork.UnityAds.INSTANCE
            goto L6f
        L46:
            java.lang.String r0 = "vungle"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4f
            goto L66
        L4f:
            io.cloudx.sdk.internal.AdNetwork$Vungle r1 = io.cloudx.sdk.internal.AdNetwork.Vungle.INSTANCE
            goto L6f
        L52:
            java.lang.String r0 = "inmobi"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L5b
            goto L66
        L5b:
            io.cloudx.sdk.internal.AdNetwork$InMobi r1 = io.cloudx.sdk.internal.AdNetwork.InMobi.INSTANCE
            goto L6f
        L5e:
            java.lang.String r0 = "cloudx"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L6d
        L66:
            io.cloudx.sdk.internal.AdNetwork$Unknown r0 = new io.cloudx.sdk.internal.AdNetwork$Unknown
            r0.<init>(r1)
            r1 = r0
            goto L6f
        L6d:
            io.cloudx.sdk.internal.AdNetwork$CloudX r1 = io.cloudx.sdk.internal.AdNetwork.CloudX.INSTANCE
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.cloudx.sdk.internal.AdNetworkKt.toAdNetwork(java.lang.String):io.cloudx.sdk.internal.AdNetwork");
    }

    @Nullable
    public static final String toAdapterPackagePrefix(@NotNull AdNetwork adNetwork) {
        String str;
        Intrinsics.checkNotNullParameter(adNetwork, "<this>");
        if (Intrinsics.areEqual(adNetwork, AdNetwork.CloudX.INSTANCE)) {
            str = null;
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.InMobi.INSTANCE)) {
            str = "inmobi";
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.Magnite.INSTANCE)) {
            str = "magnite";
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.Meta.INSTANCE)) {
            str = "meta";
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.Mintegral.INSTANCE)) {
            str = "mintegral";
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.UnityAds.INSTANCE)) {
            str = "unityads";
        } else if (Intrinsics.areEqual(adNetwork, AdNetwork.Vungle.INSTANCE)) {
            str = "vungle";
        } else {
            if (!(adNetwork instanceof AdNetwork.Unknown)) {
                throw new NoWhenBranchMatchedException();
            }
            str = null;
        }
        if (str == null) {
            return null;
        }
        return "io.cloudx.adapter." + str + '.';
    }

    @NotNull
    public static final String toBidRequestString(@NotNull AdNetwork adNetwork) {
        Intrinsics.checkNotNullParameter(adNetwork, "<this>");
        if (Intrinsics.areEqual(adNetwork, AdNetwork.CloudX.INSTANCE)) {
            return "cloudx";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.InMobi.INSTANCE)) {
            return "inmobi";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Magnite.INSTANCE)) {
            return "magnite";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Meta.INSTANCE)) {
            return "meta";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Mintegral.INSTANCE)) {
            return "mintegral";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.UnityAds.INSTANCE)) {
            return "unityAds";
        }
        if (Intrinsics.areEqual(adNetwork, AdNetwork.Vungle.INSTANCE)) {
            return "vungle";
        }
        if (adNetwork instanceof AdNetwork.Unknown) {
            return ((AdNetwork.Unknown) adNetwork).getName();
        }
        throw new NoWhenBranchMatchedException();
    }
}
