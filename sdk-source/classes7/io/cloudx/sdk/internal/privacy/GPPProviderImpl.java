package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GPPProviderImpl.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 12\u00020\u0001:\u00011B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\nJE\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0019\u001a\u00020\u00042\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ/\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, d2 = {"Lio/cloudx/sdk/internal/privacy/GPPProviderImpl;", "Lio/cloudx/sdk/internal/privacy/GPPProvider;", "Landroid/content/SharedPreferences;", "sharedPrefs", "", "vendorId", "<init>", "(Landroid/content/SharedPreferences;I)V", "", "gppString", "()Ljava/lang/String;", "", "gppSid", "()Ljava/util/List;", "Lio/cloudx/sdk/internal/privacy/GppTarget;", "target", "Lio/cloudx/sdk/internal/privacy/GppConsent;", "decodeGpp", "(Lio/cloudx/sdk/internal/privacy/GppTarget;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "tcString", "decodeTcString", "(Ljava/lang/String;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "extractTcStringFromGpp", "gpp", "sids", "sid", "Lkotlin/Function1;", "decoder", "k", "(Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/functions/Function1;)Lio/cloudx/sdk/internal/privacy/GppConsent;", "sidsSorted", "l", "(Ljava/lang/String;Ljava/util/List;I)Ljava/lang/String;", "a", "Landroid/content/SharedPreferences;", "b", "I", "Lio/cloudx/sdk/CloudXLogger;", "c", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Lio/cloudx/sdk/internal/privacy/EuTcfDecoder;", "d", "Lio/cloudx/sdk/internal/privacy/EuTcfDecoder;", "euTcfDecoder", "Lio/cloudx/sdk/internal/privacy/UsPrivacyDecoder;", "e", "Lio/cloudx/sdk/internal/privacy/UsPrivacyDecoder;", "usPrivacyDecoder", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGPPProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GPPProviderImpl.kt\nio/cloudx/sdk/internal/privacy/GPPProviderImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,185:1\n1#2:186\n1#2:197\n1617#3,9:187\n1869#3:196\n1870#3:198\n1626#3:199\n774#3:200\n865#3,2:201\n*S KotlinDebug\n*F\n+ 1 GPPProviderImpl.kt\nio/cloudx/sdk/internal/privacy/GPPProviderImpl\n*L\n82#1:197\n82#1:187,9\n82#1:196\n82#1:198\n82#1:199\n150#1:200\n150#1:201,2\n*E\n"})
public final class GPPProviderImpl implements GPPProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int vendorId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EuTcfDecoder euTcfDecoder;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final UsPrivacyDecoder usPrivacyDecoder;

    /* JADX INFO: compiled from: GPPProviderImpl.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/privacy/GPPProviderImpl$Companion;", "", "<init>", "()V", "CLOUDX_VENDOR_ID", "", "create", "Lio/cloudx/sdk/internal/privacy/GPPProviderImpl;", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GPPProviderImpl create(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new GPPProviderImpl(UtilsKt.createIabSharedPreferences(context), 0, 2, null);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: GPPProviderImpl.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GppTarget.values().length];
            try {
                iArr[GppTarget.EU_TCF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GppTarget.US_CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GppTarget.US_NATIONAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GPPProviderImpl(@NotNull SharedPreferences sharedPrefs, int i) {
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.sharedPrefs = sharedPrefs;
        this.vendorId = i;
        this.logger = CXLogger.INSTANCE.forComponent("GPPProvider");
        this.euTcfDecoder = new EuTcfDecoder(i);
        this.usPrivacyDecoder = new UsPrivacyDecoder();
    }

    public static final GppConsent f(GPPProviderImpl gPPProviderImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gPPProviderImpl.usPrivacyDecoder.decodeUsCa(it);
    }

    public static final GppConsent g(GPPProviderImpl gPPProviderImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gPPProviderImpl.usPrivacyDecoder.decodeUsNational(it);
    }

    public static final GppConsent h(GPPProviderImpl gPPProviderImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gPPProviderImpl.euTcfDecoder.decode(it);
    }

    public static final GppConsent i(GPPProviderImpl gPPProviderImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gPPProviderImpl.usPrivacyDecoder.decodeUsCa(it);
    }

    public static final GppConsent j(GPPProviderImpl gPPProviderImpl, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return gPPProviderImpl.usPrivacyDecoder.decodeUsNational(it);
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public GppConsent decodeGpp(@Nullable GppTarget target) {
        List<Integer> listGppSid;
        String strGppString = gppString();
        Object obj = null;
        if (strGppString == null || (listGppSid = gppSid()) == null) {
            return null;
        }
        if (target != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[target.ordinal()];
            if (i == 1) {
                return k(strGppString, listGppSid, 2, new Function1() { // from class: io.cloudx.sdk.internal.privacy.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GPPProviderImpl.h(this.a, (String) obj2);
                    }
                });
            }
            if (i == 2) {
                return k(strGppString, listGppSid, 8, new Function1() { // from class: io.cloudx.sdk.internal.privacy.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GPPProviderImpl.i(this.a, (String) obj2);
                    }
                });
            }
            if (i == 3) {
                return k(strGppString, listGppSid, 7, new Function1() { // from class: io.cloudx.sdk.internal.privacy.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return GPPProviderImpl.j(this.a, (String) obj2);
                    }
                });
            }
            throw new NoWhenBranchMatchedException();
        }
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new GppConsent[]{k(strGppString, listGppSid, 8, new Function1() { // from class: io.cloudx.sdk.internal.privacy.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GPPProviderImpl.f(this.a, (String) obj2);
            }
        }), k(strGppString, listGppSid, 7, new Function1() { // from class: io.cloudx.sdk.internal.privacy.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GPPProviderImpl.g(this.a, (String) obj2);
            }
        })});
        for (Object obj2 : listListOfNotNull) {
            if (((GppConsent) obj2).requiresPiiRemoval()) {
                obj = obj2;
                break;
            }
        }
        GppConsent gppConsent = (GppConsent) obj;
        return gppConsent == null ? (GppConsent) CollectionsKt.firstOrNull(listListOfNotNull) : gppConsent;
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public GppConsent decodeTcString(@NotNull String tcString) {
        Intrinsics.checkNotNullParameter(tcString, "tcString");
        return this.euTcfDecoder.decode(StringsKt.substringBefore$default(tcString, '.', (String) null, 2, (Object) null));
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public String extractTcStringFromGpp() {
        List<Integer> listGppSid;
        String strGppString = gppString();
        if (strGppString == null || (listGppSid = gppSid()) == null || !listGppSid.contains(2)) {
            return null;
        }
        return l(strGppString, listGppSid, 2);
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public List<Integer> gppSid() {
        String string;
        List listSplit;
        List<Integer> listSorted;
        try {
            String string2 = this.sharedPrefs.getString(GPPConstantsKt.IABGPP_GppSID, null);
            if (string2 == null || StringsKt.isBlank(string2)) {
                string2 = null;
            }
            if (string2 == null || (string = StringsKt.trim(string2).toString()) == null || (listSplit = new Regex("[_,]").split(string, 0)) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listSplit.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((String) it.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            List listDistinct = CollectionsKt.distinct(arrayList);
            if (listDistinct == null || (listSorted = CollectionsKt.sorted(listDistinct)) == null || listSorted.isEmpty()) {
                return null;
            }
            return listSorted;
        } catch (Exception e) {
            this.logger.e("Failed to read or parse GPP SID", e);
            return null;
        }
    }

    @Override // io.cloudx.sdk.internal.privacy.GPPProvider
    @Nullable
    public String gppString() {
        try {
            String string = this.sharedPrefs.getString(GPPConstantsKt.IABGPP_GppString, null);
            if (string == null || StringsKt.isBlank(string)) {
                return null;
            }
            return string;
        } catch (Exception e) {
            this.logger.e("Failed to read GPP string", e);
            return null;
        }
    }

    public final GppConsent k(String gpp, List<Integer> sids, int sid, Function1<? super String, GppConsent> decoder) {
        String strL;
        if (sids.contains(Integer.valueOf(sid)) && (strL = l(gpp, sids, sid)) != null) {
            return decoder.invoke(strL);
        }
        return null;
    }

    public final String l(String gpp, List<Integer> sidsSorted, int sid) {
        List listSplit$default = StringsKt.split$default(gpp, new String[]{"~"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 2) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "Malformed GPP string: expected at least 2 parts (header + sections), got " + arrayList.size(), null, 2, null);
            return null;
        }
        List listDrop = CollectionsKt.drop(arrayList, 1);
        if (listDrop.size() != sidsSorted.size()) {
            CloudXLogger.DefaultImpls.e$default(this.logger, "GPP string mismatch: " + sidsSorted.size() + " SIDs but " + listDrop.size() + " section payloads", null, 2, null);
            return null;
        }
        int iIndexOf = sidsSorted.indexOf(Integer.valueOf(sid));
        if (iIndexOf == -1) {
            CloudXLogger.DefaultImpls.d$default(this.logger, "SID " + sid + " not present in GPP string", null, 2, null);
            return null;
        }
        if (iIndexOf >= 0 && iIndexOf < listDrop.size()) {
            return StringsKt.substringBefore$default((String) listDrop.get(iIndexOf), '.', (String) null, 2, (Object) null);
        }
        CloudXLogger.DefaultImpls.e$default(this.logger, "SID index " + iIndexOf + " out of bounds for " + listDrop.size() + " payloads", null, 2, null);
        return null;
    }

    public /* synthetic */ GPPProviderImpl(SharedPreferences sharedPreferences, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(sharedPreferences, (i2 & 2) != 0 ? 1510 : i);
    }
}
