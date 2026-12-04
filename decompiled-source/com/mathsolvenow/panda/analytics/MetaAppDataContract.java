package com.mathsolvenow.panda.analytics;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MetaAppDataContract.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003DEFB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020\u00102\b\u0010'\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b+\u0010\u001eR\u0014\u0010,\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010-R\u0014\u0010/\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010-R\u0014\u00100\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010-R\u0014\u00101\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b1\u0010-R\u0014\u00102\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b2\u0010-R\u0014\u00103\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b3\u0010-R\u0014\u00104\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b4\u0010-R\u0014\u00105\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b5\u0010-R\u0014\u00107\u001a\u0002068\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u0002068\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u0002068\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010<R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010<R\u001c\u0010C\u001a\n @*\u0004\u0018\u00010?0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006G"}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataContract;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "signals", "", "", "properties", "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;)Ljava/util/Map;", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "device", "extinfo", "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "advertisingId", "", "sdkAdvertiserIdCollectionEnabled", "advertiserTracking", "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;Ljava/lang/Boolean;)Ljava/lang/String;", "sdkLimitEventAndDataUsage", "applicationTracking", "(Ljava/lang/Boolean;)Ljava/lang/String;", MetaAppDataContract.KEY_GPS_ADID, "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;Ljava/lang/String;)Ljava/lang/String;", "facebookAnonymousId", "anonymousId", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "adjustClickLabel", "webUuid", "(Ljava/lang/String;)Ljava/lang/String;", "", "density", "formatDensity", "(F)Ljava/lang/String;", "", "bytes", "bytesToGb", "(J)Ljava/lang/String;", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "value", "a", "KEY_EXTINFO", "Ljava/lang/String;", "KEY_ADVERTISER_TRACKING", "KEY_APPLICATION_TRACKING", "KEY_ANON_ID", "KEY_WEB_UUID", "KEY_GPS_ADID", "UNKNOWN", "NONE", "GAID_NONE", "", "EXTINFO_SIZE", "I", "EXTINFO_ITEM_MAX", "PROPERTY_MAX_LENGTH", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "UUID_REGEX", "ANON_ID_REGEX", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "c", "Lcom/google/gson/Gson;", "gson", "DeviceInfo", "AdvertisingIdState", "Signals", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMetaAppDataContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetaAppDataContract.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataContract\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,138:1\n1563#2:139\n1634#2,3:140\n1#3:143\n488#4,11:144\n*S KotlinDebug\n*F\n+ 1 MetaAppDataContract.kt\ncom/mathsolvenow/panda/analytics/MetaAppDataContract\n*L\n87#1:139\n87#1:140,3\n136#1:144,11\n*E\n"})
public final class MetaAppDataContract {
    public static final int EXTINFO_ITEM_MAX = 60;
    public static final int EXTINFO_SIZE = 16;

    @NotNull
    public static final String GAID_NONE = "0";

    @NotNull
    public static final String KEY_ADVERTISER_TRACKING = "meta_advertiser_tracking";

    @NotNull
    public static final String KEY_ANON_ID = "meta_anon_id";

    @NotNull
    public static final String KEY_APPLICATION_TRACKING = "meta_application_tracking";

    @NotNull
    public static final String KEY_EXTINFO = "meta_extinfo";

    @NotNull
    public static final String KEY_GPS_ADID = "gpsAdid";

    @NotNull
    public static final String KEY_WEB_UUID = "meta_web_uuid";

    @NotNull
    public static final String NONE = "none";
    public static final int PROPERTY_MAX_LENGTH = 2048;

    @NotNull
    public static final String UNKNOWN = "unknown";

    @NotNull
    public static final MetaAppDataContract INSTANCE = new MetaAppDataContract();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Regex UUID_REGEX = new Regex("^[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}$");

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex ANON_ID_REGEX = new Regex("^XZ[a-fA-F0-9-]{36}$");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Gson gson = new GsonBuilder().disableHtmlEscaping().create();

    /* JADX INFO: compiled from: MetaAppDataContract.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "", "", "id", "", "limitAdTracking", "readFailed", "<init>", "(Ljava/lang/String;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZZ)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "getLimitAdTracking", "c", "getReadFailed", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AdvertisingIdState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean limitAdTracking;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean readFailed;

        public AdvertisingIdState(@Nullable String str, boolean z, boolean z2) {
            this.id = str;
            this.limitAdTracking = z;
            this.readFailed = z2;
        }

        public static /* synthetic */ AdvertisingIdState copy$default(AdvertisingIdState advertisingIdState, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = advertisingIdState.id;
            }
            if ((i & 2) != 0) {
                z = advertisingIdState.limitAdTracking;
            }
            if ((i & 4) != 0) {
                z2 = advertisingIdState.readFailed;
            }
            return advertisingIdState.copy(str, z, z2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getLimitAdTracking() {
            return this.limitAdTracking;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getReadFailed() {
            return this.readFailed;
        }

        @NotNull
        public final AdvertisingIdState copy(@Nullable String id, boolean limitAdTracking, boolean readFailed) {
            return new AdvertisingIdState(id, limitAdTracking, readFailed);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdvertisingIdState)) {
                return false;
            }
            AdvertisingIdState advertisingIdState = (AdvertisingIdState) other;
            return Intrinsics.areEqual(this.id, advertisingIdState.id) && this.limitAdTracking == advertisingIdState.limitAdTracking && this.readFailed == advertisingIdState.readFailed;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        public final boolean getLimitAdTracking() {
            return this.limitAdTracking;
        }

        public final boolean getReadFailed() {
            return this.readFailed;
        }

        public int hashCode() {
            String str = this.id;
            return ((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.limitAdTracking)) * 31) + Boolean.hashCode(this.readFailed);
        }

        @NotNull
        public String toString() {
            return "AdvertisingIdState(id=" + this.id + ", limitAdTracking=" + this.limitAdTracking + ", readFailed=" + this.readFailed + ")";
        }
    }

    /* JADX INFO: compiled from: MetaAppDataContract.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0015J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0015J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0015JÄ\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b2\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010/\u001a\u0004\b6\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010/\u001a\u0004\b8\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b<\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b=\u0010/\u001a\u0004\b>\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010/\u001a\u0004\b@\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u0010/\u001a\u0004\bB\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bC\u0010/\u001a\u0004\bD\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010/\u001a\u0004\bF\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u0010/\u001a\u0004\bH\u0010\u0015R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u0010/\u001a\u0004\bJ\u0010\u0015R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u0010/\u001a\u0004\bL\u0010\u0015¨\u0006M"}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "", "", "packageName", "shortVersion", "longVersion", "osVersion", "deviceModel", "locale", "timezoneAbbr", "carrier", "screenWidth", "screenHeight", "screenDensity", "cpuCores", "totalStorageGb", "freeStorageGb", "timezoneId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getPackageName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getShortVersion", "c", "getLongVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getOsVersion", "e", "getDeviceModel", "f", "getLocale", "g", "getTimezoneAbbr", "h", "getCarrier", "i", "getScreenWidth", "j", "getScreenHeight", CampaignEx.JSON_KEY_AD_K, "getScreenDensity", "l", "getCpuCores", "m", "getTotalStorageGb", "n", "getFreeStorageGb", "o", "getTimezoneId", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceInfo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final String packageName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String shortVersion;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String longVersion;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final String osVersion;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String deviceModel;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String locale;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @Nullable
        public final String timezoneAbbr;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @Nullable
        public final String carrier;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String screenWidth;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String screenHeight;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String screenDensity;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String cpuCores;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final String totalStorageGb;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final String freeStorageGb;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final String timezoneId;

        public DeviceInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15) {
            this.packageName = str;
            this.shortVersion = str2;
            this.longVersion = str3;
            this.osVersion = str4;
            this.deviceModel = str5;
            this.locale = str6;
            this.timezoneAbbr = str7;
            this.carrier = str8;
            this.screenWidth = str9;
            this.screenHeight = str10;
            this.screenDensity = str11;
            this.cpuCores = str12;
            this.totalStorageGb = str13;
            this.freeStorageGb = str14;
            this.timezoneId = str15;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getScreenHeight() {
            return this.screenHeight;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getScreenDensity() {
            return this.screenDensity;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getCpuCores() {
            return this.cpuCores;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getTotalStorageGb() {
            return this.totalStorageGb;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getFreeStorageGb() {
            return this.freeStorageGb;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getTimezoneId() {
            return this.timezoneId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getShortVersion() {
            return this.shortVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLongVersion() {
            return this.longVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getOsVersion() {
            return this.osVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDeviceModel() {
            return this.deviceModel;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getTimezoneAbbr() {
            return this.timezoneAbbr;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCarrier() {
            return this.carrier;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getScreenWidth() {
            return this.screenWidth;
        }

        @NotNull
        public final DeviceInfo copy(@Nullable String packageName, @Nullable String shortVersion, @Nullable String longVersion, @Nullable String osVersion, @Nullable String deviceModel, @Nullable String locale, @Nullable String timezoneAbbr, @Nullable String carrier, @Nullable String screenWidth, @Nullable String screenHeight, @Nullable String screenDensity, @Nullable String cpuCores, @Nullable String totalStorageGb, @Nullable String freeStorageGb, @Nullable String timezoneId) {
            return new DeviceInfo(packageName, shortVersion, longVersion, osVersion, deviceModel, locale, timezoneAbbr, carrier, screenWidth, screenHeight, screenDensity, cpuCores, totalStorageGb, freeStorageGb, timezoneId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceInfo)) {
                return false;
            }
            DeviceInfo deviceInfo = (DeviceInfo) other;
            return Intrinsics.areEqual(this.packageName, deviceInfo.packageName) && Intrinsics.areEqual(this.shortVersion, deviceInfo.shortVersion) && Intrinsics.areEqual(this.longVersion, deviceInfo.longVersion) && Intrinsics.areEqual(this.osVersion, deviceInfo.osVersion) && Intrinsics.areEqual(this.deviceModel, deviceInfo.deviceModel) && Intrinsics.areEqual(this.locale, deviceInfo.locale) && Intrinsics.areEqual(this.timezoneAbbr, deviceInfo.timezoneAbbr) && Intrinsics.areEqual(this.carrier, deviceInfo.carrier) && Intrinsics.areEqual(this.screenWidth, deviceInfo.screenWidth) && Intrinsics.areEqual(this.screenHeight, deviceInfo.screenHeight) && Intrinsics.areEqual(this.screenDensity, deviceInfo.screenDensity) && Intrinsics.areEqual(this.cpuCores, deviceInfo.cpuCores) && Intrinsics.areEqual(this.totalStorageGb, deviceInfo.totalStorageGb) && Intrinsics.areEqual(this.freeStorageGb, deviceInfo.freeStorageGb) && Intrinsics.areEqual(this.timezoneId, deviceInfo.timezoneId);
        }

        @Nullable
        public final String getCarrier() {
            return this.carrier;
        }

        @Nullable
        public final String getCpuCores() {
            return this.cpuCores;
        }

        @Nullable
        public final String getDeviceModel() {
            return this.deviceModel;
        }

        @Nullable
        public final String getFreeStorageGb() {
            return this.freeStorageGb;
        }

        @Nullable
        public final String getLocale() {
            return this.locale;
        }

        @Nullable
        public final String getLongVersion() {
            return this.longVersion;
        }

        @Nullable
        public final String getOsVersion() {
            return this.osVersion;
        }

        @Nullable
        public final String getPackageName() {
            return this.packageName;
        }

        @Nullable
        public final String getScreenDensity() {
            return this.screenDensity;
        }

        @Nullable
        public final String getScreenHeight() {
            return this.screenHeight;
        }

        @Nullable
        public final String getScreenWidth() {
            return this.screenWidth;
        }

        @Nullable
        public final String getShortVersion() {
            return this.shortVersion;
        }

        @Nullable
        public final String getTimezoneAbbr() {
            return this.timezoneAbbr;
        }

        @Nullable
        public final String getTimezoneId() {
            return this.timezoneId;
        }

        @Nullable
        public final String getTotalStorageGb() {
            return this.totalStorageGb;
        }

        public int hashCode() {
            String str = this.packageName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.shortVersion;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.longVersion;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.osVersion;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.deviceModel;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.locale;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.timezoneAbbr;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.carrier;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.screenWidth;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.screenHeight;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.screenDensity;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.cpuCores;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.totalStorageGb;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.freeStorageGb;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.timezoneId;
            return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "DeviceInfo(packageName=" + this.packageName + ", shortVersion=" + this.shortVersion + ", longVersion=" + this.longVersion + ", osVersion=" + this.osVersion + ", deviceModel=" + this.deviceModel + ", locale=" + this.locale + ", timezoneAbbr=" + this.timezoneAbbr + ", carrier=" + this.carrier + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", screenDensity=" + this.screenDensity + ", cpuCores=" + this.cpuCores + ", totalStorageGb=" + this.totalStorageGb + ", freeStorageGb=" + this.freeStorageGb + ", timezoneId=" + this.timezoneId + ")";
        }
    }

    /* JADX INFO: compiled from: MetaAppDataContract.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016JT\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010\u0013R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010\u0013R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010\u0016¨\u00061"}, d2 = {"Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "device", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "advertisingId", "", "sdkAdvertiserIdCollectionEnabled", "sdkLimitEventAndDataUsage", "", "facebookAnonymousId", "adjustClickLabel", "<init>", "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "component2", "()Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "()Ljava/lang/String;", "component6", "copy", "(Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$Signals;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$DeviceInfo;", "getDevice", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/analytics/MetaAppDataContract$AdvertisingIdState;", "getAdvertisingId", "c", "Ljava/lang/Boolean;", "getSdkAdvertiserIdCollectionEnabled", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getSdkLimitEventAndDataUsage", "e", "Ljava/lang/String;", "getFacebookAnonymousId", "f", "getAdjustClickLabel", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Signals {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final DeviceInfo device;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AdvertisingIdState advertisingId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean sdkAdvertiserIdCollectionEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @Nullable
        public final Boolean sdkLimitEventAndDataUsage;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String facebookAnonymousId;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        @Nullable
        public final String adjustClickLabel;

        public Signals(@NotNull DeviceInfo deviceInfo, @NotNull AdvertisingIdState advertisingIdState, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(deviceInfo, "device");
            Intrinsics.checkNotNullParameter(advertisingIdState, "advertisingId");
            this.device = deviceInfo;
            this.advertisingId = advertisingIdState;
            this.sdkAdvertiserIdCollectionEnabled = bool;
            this.sdkLimitEventAndDataUsage = bool2;
            this.facebookAnonymousId = str;
            this.adjustClickLabel = str2;
        }

        public static /* synthetic */ Signals copy$default(Signals signals, DeviceInfo deviceInfo, AdvertisingIdState advertisingIdState, Boolean bool, Boolean bool2, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                deviceInfo = signals.device;
            }
            if ((i & 2) != 0) {
                advertisingIdState = signals.advertisingId;
            }
            AdvertisingIdState advertisingIdState2 = advertisingIdState;
            if ((i & 4) != 0) {
                bool = signals.sdkAdvertiserIdCollectionEnabled;
            }
            Boolean bool3 = bool;
            if ((i & 8) != 0) {
                bool2 = signals.sdkLimitEventAndDataUsage;
            }
            Boolean bool4 = bool2;
            if ((i & 16) != 0) {
                str = signals.facebookAnonymousId;
            }
            String str3 = str;
            if ((i & 32) != 0) {
                str2 = signals.adjustClickLabel;
            }
            return signals.copy(deviceInfo, advertisingIdState2, bool3, bool4, str3, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DeviceInfo getDevice() {
            return this.device;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AdvertisingIdState getAdvertisingId() {
            return this.advertisingId;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getSdkAdvertiserIdCollectionEnabled() {
            return this.sdkAdvertiserIdCollectionEnabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Boolean getSdkLimitEventAndDataUsage() {
            return this.sdkLimitEventAndDataUsage;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFacebookAnonymousId() {
            return this.facebookAnonymousId;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getAdjustClickLabel() {
            return this.adjustClickLabel;
        }

        @NotNull
        public final Signals copy(@NotNull DeviceInfo device, @NotNull AdvertisingIdState advertisingId, @Nullable Boolean sdkAdvertiserIdCollectionEnabled, @Nullable Boolean sdkLimitEventAndDataUsage, @Nullable String facebookAnonymousId, @Nullable String adjustClickLabel) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
            return new Signals(device, advertisingId, sdkAdvertiserIdCollectionEnabled, sdkLimitEventAndDataUsage, facebookAnonymousId, adjustClickLabel);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signals)) {
                return false;
            }
            Signals signals = (Signals) other;
            return Intrinsics.areEqual(this.device, signals.device) && Intrinsics.areEqual(this.advertisingId, signals.advertisingId) && Intrinsics.areEqual(this.sdkAdvertiserIdCollectionEnabled, signals.sdkAdvertiserIdCollectionEnabled) && Intrinsics.areEqual(this.sdkLimitEventAndDataUsage, signals.sdkLimitEventAndDataUsage) && Intrinsics.areEqual(this.facebookAnonymousId, signals.facebookAnonymousId) && Intrinsics.areEqual(this.adjustClickLabel, signals.adjustClickLabel);
        }

        @Nullable
        public final String getAdjustClickLabel() {
            return this.adjustClickLabel;
        }

        @NotNull
        public final AdvertisingIdState getAdvertisingId() {
            return this.advertisingId;
        }

        @NotNull
        public final DeviceInfo getDevice() {
            return this.device;
        }

        @Nullable
        public final String getFacebookAnonymousId() {
            return this.facebookAnonymousId;
        }

        @Nullable
        public final Boolean getSdkAdvertiserIdCollectionEnabled() {
            return this.sdkAdvertiserIdCollectionEnabled;
        }

        @Nullable
        public final Boolean getSdkLimitEventAndDataUsage() {
            return this.sdkLimitEventAndDataUsage;
        }

        public int hashCode() {
            int iHashCode = ((this.device.hashCode() * 31) + this.advertisingId.hashCode()) * 31;
            Boolean bool = this.sdkAdvertiserIdCollectionEnabled;
            int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.sdkLimitEventAndDataUsage;
            int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            String str = this.facebookAnonymousId;
            int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.adjustClickLabel;
            return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Signals(device=" + this.device + ", advertisingId=" + this.advertisingId + ", sdkAdvertiserIdCollectionEnabled=" + this.sdkAdvertiserIdCollectionEnabled + ", sdkLimitEventAndDataUsage=" + this.sdkLimitEventAndDataUsage + ", facebookAnonymousId=" + this.facebookAnonymousId + ", adjustClickLabel=" + this.adjustClickLabel + ")";
        }
    }

    public final String a(String value) throws IOException {
        String string;
        String strTake;
        if (value != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < value.length(); i++) {
                char cCharAt = value.charAt(i);
                if (!Character.isISOControl(cCharAt) && cCharAt != 8232 && cCharAt != 8233) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            if (string2 != null && (string = StringsKt.trim(string2).toString()) != null && (strTake = StringsKt.take(string, 60)) != null) {
                return strTake;
            }
        }
        return "";
    }

    @NotNull
    public final String advertiserTracking(@NotNull AdvertisingIdState advertisingId, @Nullable Boolean sdkAdvertiserIdCollectionEnabled) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        if (Intrinsics.areEqual(sdkAdvertiserIdCollectionEnabled, Boolean.FALSE)) {
            return "0";
        }
        if (advertisingId.getReadFailed()) {
            return "unknown";
        }
        if (advertisingId.getLimitAdTracking()) {
            return "0";
        }
        return (sdkAdvertiserIdCollectionEnabled != null && b(advertisingId.getId())) ? "1" : "unknown";
    }

    @NotNull
    public final String anonymousId(@Nullable String facebookAnonymousId, @NotNull String advertiserTracking) {
        Intrinsics.checkNotNullParameter(advertiserTracking, "advertiserTracking");
        if (Intrinsics.areEqual(advertiserTracking, "0") || facebookAnonymousId == null) {
            return NONE;
        }
        if (!ANON_ID_REGEX.matches(facebookAnonymousId)) {
            facebookAnonymousId = null;
        }
        return facebookAnonymousId == null ? NONE : facebookAnonymousId;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final String applicationTracking(@Nullable Boolean sdkLimitEventAndDataUsage) throws NoWhenBranchMatchedException {
        if (sdkLimitEventAndDataUsage == null) {
            return "unknown";
        }
        if (Intrinsics.areEqual(sdkLimitEventAndDataUsage, Boolean.TRUE)) {
            return "0";
        }
        if (Intrinsics.areEqual(sdkLimitEventAndDataUsage, Boolean.FALSE)) {
            return "1";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean b(String id) {
        return (id == null || !UUID_REGEX.matches(id) || Intrinsics.areEqual(id, "00000000-0000-0000-0000-000000000000")) ? false : true;
    }

    @NotNull
    public final String bytesToGb(long bytes) {
        return String.valueOf(Math.round(bytes / 1.073741824E9d));
    }

    @NotNull
    public final String extinfo(@NotNull DeviceInfo device) {
        Intrinsics.checkNotNullParameter(device, "device");
        List listListOf = CollectionsKt.listOf(new String[]{"a2", device.getPackageName(), device.getShortVersion(), device.getLongVersion(), device.getOsVersion(), device.getDeviceModel(), device.getLocale(), device.getTimezoneAbbr(), device.getCarrier(), device.getScreenWidth(), device.getScreenHeight(), device.getScreenDensity(), device.getCpuCores(), device.getTotalStorageGb(), device.getFreeStorageGb(), device.getTimezoneId()});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(a((String) it.next()));
        }
        String json = gson.toJson(arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final String formatDensity(float density) {
        String str = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(density);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String gpsAdid(@NotNull AdvertisingIdState advertisingId, @NotNull String advertiserTracking) {
        Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
        Intrinsics.checkNotNullParameter(advertiserTracking, "advertiserTracking");
        String id = advertisingId.getId();
        return (Intrinsics.areEqual(advertiserTracking, "1") && id != null && b(id)) ? id : "0";
    }

    @NotNull
    public final Map<String, String> properties(@NotNull Signals signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        String strAdvertiserTracking = advertiserTracking(signals.getAdvertisingId(), signals.getSdkAdvertiserIdCollectionEnabled());
        return MapsKt.linkedMapOf(new Pair[]{TuplesKt.to(KEY_EXTINFO, extinfo(signals.getDevice())), TuplesKt.to(KEY_ADVERTISER_TRACKING, strAdvertiserTracking), TuplesKt.to(KEY_APPLICATION_TRACKING, applicationTracking(signals.getSdkLimitEventAndDataUsage())), TuplesKt.to(KEY_ANON_ID, anonymousId(signals.getFacebookAnonymousId(), strAdvertiserTracking)), TuplesKt.to(KEY_WEB_UUID, webUuid(signals.getAdjustClickLabel())), TuplesKt.to(KEY_GPS_ADID, gpsAdid(signals.getAdvertisingId(), strAdvertiserTracking))});
    }

    @NotNull
    public final String webUuid(@Nullable String adjustClickLabel) {
        if (adjustClickLabel != null) {
            if (!UUID_REGEX.matches(adjustClickLabel)) {
                adjustClickLabel = null;
            }
            if (adjustClickLabel != null) {
                return adjustClickLabel;
            }
        }
        return NONE;
    }
}
