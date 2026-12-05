package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import io.cloudx.sdk.internal.geo.GeoInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrivacyService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B5\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0001\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b\u0019\u0010\u0013J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\rH\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b\u001d\u0010\u0013J\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u0017J\u001c\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010$\u001a\u0004\u0018\u00010!2\u0006\u0010\u0019\u001a\u00020\u0011H\u0096\u0001¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011H\u0096\u0001¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010'\u001a\u00020\rH\u0002¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b(\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lio/cloudx/sdk/internal/privacy/PrivacyService;", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "geoInfo", "tcfProvider", "usPrivacyProvider", "gppProvider", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/internal/geo/GeoInfo;Lio/cloudx/sdk/internal/privacy/TCFProvider;Lio/cloudx/sdk/internal/privacy/USPrivacyProvider;Lio/cloudx/sdk/internal/privacy/GPPProvider;)V", "", "shouldClearPersonalData", "()Z", "resolveGdprApplies", "", "resolveGppString", "()Ljava/lang/String;", "", "", "resolveGppSid", "()Ljava/util/List;", "resolveUsPrivacyString", "tcString", "gdprApplies", "()Ljava/lang/Boolean;", "usPrivacyString", "gppString", "gppSid", "Lio/cloudx/sdk/internal/privacy/GppTarget;", "target", "Lio/cloudx/sdk/internal/privacy/GppConsent;", "decodeGpp", "(Lio/cloudx/sdk/internal/privacy/GppTarget;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "decodeTcString", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "extractTcStringFromGpp", "b", "a", "c", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "d", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "getGppProvider", "()Lio/cloudx/sdk/internal/privacy/GPPProvider;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrivacyService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrivacyService.kt\nio/cloudx/sdk/internal/privacy/PrivacyService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
public final class PrivacyService implements TCFProvider, USPrivacyProvider, GPPProvider {
    public final /* synthetic */ TCFProvider a;
    public final /* synthetic */ USPrivacyProvider b;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final GeoInfo geoInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final GPPProvider gppProvider;

    public PrivacyService(@NotNull Context context, @NotNull GeoInfo geoInfo, @NotNull TCFProvider tcfProvider, @NotNull USPrivacyProvider usPrivacyProvider, @NotNull GPPProvider gppProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(geoInfo, "geoInfo");
        Intrinsics.checkNotNullParameter(tcfProvider, "tcfProvider");
        Intrinsics.checkNotNullParameter(usPrivacyProvider, "usPrivacyProvider");
        Intrinsics.checkNotNullParameter(gppProvider, "gppProvider");
        this.a = tcfProvider;
        this.b = usPrivacyProvider;
        this.geoInfo = geoInfo;
        this.gppProvider = gppProvider;
    }

    public final boolean a() {
        Boolean boolResolveIabGdprConsent = PrivacyConsentResolverKt.resolveIabGdprConsent(this, this.gppProvider);
        if (boolResolveIabGdprConsent != null) {
            return !boolResolveIabGdprConsent.booleanValue();
        }
        Boolean hasUserConsent = ManualPrivacyState.INSTANCE.getHasUserConsent();
        return (hasUserConsent == null || hasUserConsent.booleanValue()) ? false : true;
    }

    public final boolean b() {
        GppConsent gppConsentDecodeGpp;
        if (!this.geoInfo.isCaliforniaUser() || (gppConsentDecodeGpp = decodeGpp(GppTarget.US_CA)) == null) {
            gppConsentDecodeGpp = decodeGpp(GppTarget.US_NATIONAL);
        }
        if (gppConsentDecodeGpp != null) {
            return gppConsentDecodeGpp.requiresPiiRemoval();
        }
        Boolean boolResolveIabUsPrivacyDoNotSell = PrivacyConsentResolverKt.resolveIabUsPrivacyDoNotSell(this);
        if (boolResolveIabUsPrivacyDoNotSell != null) {
            return boolResolveIabUsPrivacyDoNotSell.booleanValue();
        }
        Boolean boolIsDoNotSell = ManualPrivacyState.INSTANCE.isDoNotSell();
        return boolIsDoNotSell != null && boolIsDoNotSell.booleanValue();
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public GppConsent decodeGpp(@Nullable GppTarget target) {
        return this.gppProvider.decodeGpp(target);
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public GppConsent decodeTcString(@NotNull String tcString) {
        Intrinsics.checkNotNullParameter(tcString, "tcString");
        return this.gppProvider.decodeTcString(tcString);
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public String extractTcStringFromGpp() {
        return this.gppProvider.extractTcStringFromGpp();
    }

    @Override // io.cloudx.sdk.internal.privacy.TCFProvider
    @Nullable
    public Boolean gdprApplies() {
        return this.a.gdprApplies();
    }

    @NotNull
    public final GPPProvider getGppProvider() {
        return this.gppProvider;
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public List<Integer> gppSid() {
        return this.gppProvider.gppSid();
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public String gppString() {
        return this.gppProvider.gppString();
    }

    public final boolean resolveGdprApplies() {
        return this.geoInfo.isEUUser();
    }

    @Nullable
    public final List<Integer> resolveGppSid() {
        List<Integer> listGppSid = gppSid();
        if (listGppSid != null) {
            return listGppSid;
        }
        String strTcString = tcString();
        if (strTcString == null || StringsKt.isBlank(strTcString)) {
            return null;
        }
        return CollectionsKt.listOf(2);
    }

    @Nullable
    public final String resolveGppString() {
        String strGppString = gppString();
        if (strGppString != null) {
            return strGppString;
        }
        String strTcString = tcString();
        if (strTcString == null || StringsKt.isBlank(strTcString)) {
            return null;
        }
        return "DBABMA~" + strTcString;
    }

    @Nullable
    public final String resolveUsPrivacyString() {
        return usPrivacyString();
    }

    public final boolean shouldClearPersonalData() {
        if (this.geoInfo.isEUUser()) {
            return a();
        }
        if (this.geoInfo.isUSUser()) {
            return b();
        }
        return false;
    }

    @Override // io.cloudx.sdk.internal.privacy.TCFProvider
    @Nullable
    public String tcString() {
        return this.a.tcString();
    }

    @Override // io.cloudx.sdk.internal.privacy.USPrivacyProvider
    @Nullable
    public String usPrivacyString() {
        return this.b.usPrivacyString();
    }

    public /* synthetic */ PrivacyService(Context context, GeoInfo geoInfo, TCFProvider tCFProvider, USPrivacyProvider uSPrivacyProvider, GPPProvider gPPProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, geoInfo, (i & 4) != 0 ? TCFProvider.INSTANCE.instance(context) : tCFProvider, (i & 8) != 0 ? USPrivacyProvider.INSTANCE.instance(context) : uSPrivacyProvider, (i & 16) != 0 ? GPPProvider.INSTANCE.instance(context) : gPPProvider);
    }
}
