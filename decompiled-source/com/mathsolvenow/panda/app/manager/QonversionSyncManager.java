package com.mathsolvenow.panda.app.manager;

import android.os.SystemClock;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataContract;
import com.mathsolvenow.panda.app.network.QonversionSyncApi;
import com.mathsolvenow.panda.app.network.QonversionSyncApiKt;
import com.mathsolvenow.panda.app.network.QonversionSyncRequest;
import com.mathsolvenow.panda.app.network.QonversionSyncResponse;
import com.mathsolvenow.panda.app.network.QonversionSyncResult;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.preference.IPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mathsolvenow.panda.viewmodel.QSViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.qonversion.android.sdk.Qonversion;
import com.qonversion.android.sdk.dto.entitlements.QEntitlement;
import com.qonversion.android.sdk.dto.entitlements.QEntitlementSource;
import com.qonversion.android.sdk.dto.entitlements.QTransaction;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionSyncManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003FGHB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\r\u001a\u00020\f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012JH\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u001e\u0010\u0018\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJX\u0010!\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u000f2\u001e\u0010\u0018\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00162\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b!\u0010\"J0\u0010'\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010&\u001a\u00020%H\u0082@¢\u0006\u0004\b'\u0010(J2\u0010+\u001a\u0004\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001fH\u0082@¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\bH\u0082@¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\b2\u0006\u00101\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010;\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010:R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020<088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010:R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0004088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010:R\u0018\u0010A\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010@R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\b0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006I"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager;", "", "<init>", "()V", "", "currentSessionVersion", "()J", "", "", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlement;", "values", "version", "", "rememberEntitlements", "(Ljava/util/Map;J)V", "", "forceLoggedOut", "updateLoginProperties", "(Z)V", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "result", "reason", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "qonversionIdProvider", "syncIfNeeded", "(Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;Ljava/lang/String;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "uid", "reconcile", "Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace;", "trace", "h", "(Ljava/lang/String;Ljava/lang/String;JZLkotlin/jvm/functions/Function1;Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "key", "bindingKey", "Lcom/mathsolvenow/panda/app/network/QonversionSyncResponse;", DataSchemeDataSource.SCHEME_DATA, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/app/network/QonversionSyncResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/mathsolvenow/panda/app/network/QonversionSyncRequest;", "request", "i", "(Ljava/lang/String;JLcom/mathsolvenow/panda/app/network/QonversionSyncRequest;Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "value", "e", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicLong;", "a", "Ljava/util/concurrent/atomic/AtomicLong;", "epoch", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/sync/Mutex;", "Ljava/util/concurrent/ConcurrentHashMap;", "locks", "Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$Attempt;", "attempts", "nextSyncAt", "Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$EntitlementSnapshot;", "Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$EntitlementSnapshot;", "cachedEntitlements", "", "f", "Ljava/util/Set;", "entitlementIds", "Attempt", "EntitlementSnapshot", "SyncTrace", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQonversionSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,284:1\n1#2:285\n1#2:288\n1#2:308\n72#3,2:286\n72#3,2:306\n774#4:289\n865#4,2:290\n1999#4,14:292\n426#5,11:309\n*S KotlinDebug\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager\n*L\n97#1:288\n158#1:308\n97#1:286,2\n158#1:306,2\n128#1:289\n128#1:290,2\n144#1:292,14\n255#1:309,11\n*E\n"})
public final class QonversionSyncManager {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static volatile EntitlementSnapshot cachedEntitlements;

    @NotNull
    public static final QonversionSyncManager INSTANCE = new QonversionSyncManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final AtomicLong epoch = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Mutex> locks = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Attempt> attempts = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Long> nextSyncAt = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> entitlementIds = SetsKt.setOf(new String[]{QSViewModel.SOLVELY_BILLING, "solvely_billing_us"});

    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\fR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0018\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$EntitlementSnapshot;", "", "", "version", "", "uid", "", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlement;", "values", "<init>", "(JLjava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "Ljava/util/Map;", "()Ljava/util/Map;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntitlementSnapshot {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long version;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String uid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, QEntitlement> values;

        public EntitlementSnapshot(long j, @Nullable String str, @NotNull Map<String, QEntitlement> map) {
            Intrinsics.checkNotNullParameter(map, "values");
            this.version = j;
            this.uid = str;
            this.values = map;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        public final Map<String, QEntitlement> b() {
            return this.values;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getVersion() {
            return this.version;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EntitlementSnapshot)) {
                return false;
            }
            EntitlementSnapshot entitlementSnapshot = (EntitlementSnapshot) other;
            return this.version == entitlementSnapshot.version && Intrinsics.areEqual(this.uid, entitlementSnapshot.uid) && Intrinsics.areEqual(this.values, entitlementSnapshot.values);
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.version) * 31;
            String str = this.uid;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.values.hashCode();
        }

        @NotNull
        public String toString() {
            return "EntitlementSnapshot(version=" + this.version + ", uid=" + this.uid + ", values=" + this.values + ")";
        }
    }

    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace;", "", "", "uid", "trigger", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "stage", "result", "", "a", "", "Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/Map;", "params", "", "Z", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "requestStarted", "reported", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQonversionSyncManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n465#2:285\n415#2:286\n1252#3,4:287\n*S KotlinDebug\n*F\n+ 1 QonversionSyncManager.kt\ncom/mathsolvenow/panda/app/manager/QonversionSyncManager$SyncTrace\n*L\n246#1:285\n246#1:286\n246#1:287,4\n*E\n"})
    public static final class SyncTrace {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Object> params;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean requestStarted;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public boolean reported;

        public SyncTrace(@Nullable String str, @NotNull String str2) {
            String userId;
            Intrinsics.checkNotNullParameter(str2, "trigger");
            Pair pair = TuplesKt.to("flow_id", UUID.randomUUID().toString());
            String str3 = "";
            Pair pair2 = TuplesKt.to("account_uid", str == null ? "" : str);
            IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
            if (userInfo != null && (userId = userInfo.getUserId()) != null) {
                str3 = userId;
            }
            this.params = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("app_user_id", str3), TuplesKt.to("trigger", str2)});
        }

        public final void a(@NotNull String stage, @NotNull String result) {
            Intrinsics.checkNotNullParameter(stage, "stage");
            Intrinsics.checkNotNullParameter(result, "result");
            if (this.reported) {
                return;
            }
            this.reported = true;
            try {
                Map mapPlus = MapsKt.plus(this.params, MapsKt.mapOf(new Pair[]{TuplesKt.to("stage", stage), TuplesKt.to("result", result)}));
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapPlus.size()));
                for (Object obj : mapPlus.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Object value = ((Map.Entry) obj).getValue();
                    if (value instanceof String) {
                        value = StringsKt.take((String) value, 100);
                    }
                    linkedHashMap.put(key, value);
                }
                FirebaseLogger.INSTANCE.logEvent("google_entitlement_sync", linkedHashMap);
            } catch (Exception unused) {
            }
        }

        @NotNull
        public final Map<String, Object> b() {
            return this.params;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getRequestStarted() {
            return this.requestStarted;
        }

        public final void d(boolean z) {
            this.requestStarted = z;
        }
    }

    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QonversionSyncResult.values().length];
            try {
                iArr[QonversionSyncResult.SYNCED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QonversionSyncResult.ALREADY_SYNCED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QonversionSyncResult.BACKEND_ENTITLEMENT_PRESENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QonversionSyncResult.BOUND_TO_OTHER_ACCOUNT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.QonversionSyncManager$syncIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.QonversionSyncManager", f = "QonversionSyncManager.kt", i = {0, 0, 0, 0, 0}, l = {102}, m = "syncIfNeeded", n = {"this", "trace", "uid", "lock", "version"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QonversionSyncManager.this.syncIfNeeded(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.QonversionSyncManager$syncIfNeeded$2, reason: invalid class name */
    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.QonversionSyncManager$syncIfNeeded$2", f = "QonversionSyncManager.kt", i = {}, l = {103}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super String>, Object> $qonversionIdProvider;
        final /* synthetic */ String $reason;
        final /* synthetic */ boolean $reconcile;
        final /* synthetic */ SyncTrace $trace;
        final /* synthetic */ String $uid;
        final /* synthetic */ long $version;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, long j, boolean z, Function1<? super Continuation<? super String>, ? extends Object> function1, SyncTrace syncTrace, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$reason = str2;
            this.$version = j;
            this.$reconcile = z;
            this.$qonversionIdProvider = function1;
            this.$trace = syncTrace;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$uid, this.$reason, this.$version, this.$reconcile, this.$qonversionIdProvider, this.$trace, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QonversionSyncManager qonversionSyncManager = QonversionSyncManager.INSTANCE;
                String str = this.$uid;
                String str2 = this.$reason;
                long j = this.$version;
                boolean z = this.$reconcile;
                Function1<Continuation<? super String>, Object> function1 = this.$qonversionIdProvider;
                SyncTrace syncTrace = this.$trace;
                this.label = 1;
                if (qonversionSyncManager.h(str, str2, j, z, function1, syncTrace, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final CharSequence f(byte b) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ void updateLoginProperties$default(QonversionSyncManager qonversionSyncManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        qonversionSyncManager.updateLoginProperties(z);
    }

    public final String b() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            return null;
        }
        String uid = currentUser.getUid();
        if (currentUser.isAnonymous()) {
            return null;
        }
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isRealLoggedIn()) {
            return null;
        }
        IUserInfoProvider userInfo = userManager.getUserInfo();
        if (Intrinsics.areEqual(userInfo != null ? userInfo.getUserId() : null, uid)) {
            return uid;
        }
        return null;
    }

    public final Object c(final String str, Continuation<? super String> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null || !Intrinsics.areEqual(currentUser.getUid(), str) || currentUser.isAnonymous()) {
            cancellableContinuationImpl.resumeWith(Result.constructor-impl((Object) null));
        } else {
            currentUser.getIdToken(false).addOnCompleteListener(new OnCompleteListener() { // from class: com.mathsolvenow.panda.app.manager.QonversionSyncManager$firebaseToken$2$1
                public final void onComplete(Task<GetTokenResult> task) {
                    GetTokenResult getTokenResult;
                    Intrinsics.checkNotNullParameter(task, "task");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        String token = null;
                        if (task.isSuccessful() && Intrinsics.areEqual(QonversionSyncManager.INSTANCE.b(), str) && (getTokenResult = (GetTokenResult) task.getResult()) != null) {
                            token = getTokenResult.getToken();
                        }
                        cancellableContinuation.resumeWith(Result.constructor-impl(token));
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final long currentSessionVersion() {
        return epoch.get();
    }

    public final Object d(String str, String str2, String str3, QonversionSyncResponse qonversionSyncResponse, Continuation<? super Unit> continuation) throws Throwable {
        IPreferences global = Preferences.INSTANCE.getGlobal();
        LogUtils.INSTANCE.debugInfo("QonversionSync", "sync result=" + qonversionSyncResponse.getResult());
        QonversionSyncResult result = qonversionSyncResponse.getResult();
        if (result == null) {
            result = QonversionSyncResult.UNKNOWN;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[result.ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            nextSyncAt.put(str, Boxing.boxLong(SystemClock.elapsedRealtime() + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
            attempts.remove(str2);
            Object objRefreshPurchaseInfoResult = RemotePurchaseInfoManager.INSTANCE.refreshPurchaseInfoResult("google_sync_complete", continuation);
            return objRefreshPurchaseInfoResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRefreshPurchaseInfoResult : Unit.INSTANCE;
        }
        if (i != 4) {
            Attempt attempt = attempts.get(str2);
            if (attempt != null) {
                attempt.e(System.currentTimeMillis() + ((long) 600000));
            }
        } else {
            global.putLong(str3 + ".until", System.currentTimeMillis() + 21600000);
            global.putString(str3 + ".ref", qonversionSyncResponse.getBindingRef());
            attempts.remove(str2);
        }
        return Unit.INSTANCE;
    }

    public final String e(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.manager.a
            public final Object invoke(Object obj) {
                return QonversionSyncManager.f(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    public final Object g(Continuation<? super Map<String, QEntitlement>> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new QonversionSyncManager$readEntitlements$2(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0259  */
    /* JADX WARN: Code duplicated, block: B:129:0x0268  */
    /* JADX WARN: Code duplicated, block: B:131:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:132:0x026d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0272  */
    /* JADX WARN: Code duplicated, block: B:182:0x0427  */
    /* JADX WARN: Code duplicated, block: B:184:0x042a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0115  */
    /* JADX WARN: Code duplicated, block: B:69:0x0195  */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d0  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01a1, please report this as an issue */
    public final Object h(String str, String str2, long j, boolean z, Function1<? super Continuation<? super String>, ? extends Object> function1, SyncTrace syncTrace, Continuation<? super Unit> continuation) throws NoSuchAlgorithmException {
        QonversionSyncManager$syncCurrentEntitlements$1 qonversionSyncManager$syncCurrentEntitlements$1;
        Function1<? super Continuation<? super String>, ? extends Object> function2;
        QonversionSyncManager qonversionSyncManager;
        String str3;
        boolean z2;
        SyncTrace syncTrace2;
        String str4;
        Map<String, QEntitlement> mapB;
        boolean z3;
        long j2;
        SyncTrace syncTrace3;
        List list;
        String str5;
        String str6;
        QonversionSyncManager qonversionSyncManager2;
        QEntitlement qEntitlement;
        String str7;
        QEntitlement qEntitlement2;
        String id;
        String productId;
        QTransaction qTransaction;
        String transactionId;
        String id2;
        String strE;
        String string;
        String id3;
        Object obj;
        long j3;
        String str8;
        QonversionSyncManager qonversionSyncManager3;
        List transactions;
        Object next;
        QonversionSyncResponse qonversionSyncResponse;
        long j4 = j;
        if (continuation instanceof QonversionSyncManager$syncCurrentEntitlements$1) {
            qonversionSyncManager$syncCurrentEntitlements$1 = (QonversionSyncManager$syncCurrentEntitlements$1) continuation;
            int i = qonversionSyncManager$syncCurrentEntitlements$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qonversionSyncManager$syncCurrentEntitlements$1.label = i - Integer.MIN_VALUE;
            } else {
                qonversionSyncManager$syncCurrentEntitlements$1 = new QonversionSyncManager$syncCurrentEntitlements$1(this, continuation);
            }
        } else {
            qonversionSyncManager$syncCurrentEntitlements$1 = new QonversionSyncManager$syncCurrentEntitlements$1(this, continuation);
        }
        Object objInvoke = qonversionSyncManager$syncCurrentEntitlements$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qonversionSyncManager$syncCurrentEntitlements$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            EntitlementSnapshot entitlementSnapshot = cachedEntitlements;
            if (entitlementSnapshot == null || z || entitlementSnapshot.getVersion() != j4 || !Intrinsics.areEqual(entitlementSnapshot.getUid(), str)) {
                entitlementSnapshot = null;
            }
            if (entitlementSnapshot == null || (mapB = entitlementSnapshot.b()) == null) {
                qonversionSyncManager$syncCurrentEntitlements$1.L$0 = this;
                qonversionSyncManager$syncCurrentEntitlements$1.L$1 = str;
                qonversionSyncManager$syncCurrentEntitlements$1.L$2 = str2;
                function2 = function1;
                qonversionSyncManager$syncCurrentEntitlements$1.L$3 = function2;
                qonversionSyncManager$syncCurrentEntitlements$1.L$4 = syncTrace;
                qonversionSyncManager$syncCurrentEntitlements$1.J$0 = j4;
                qonversionSyncManager$syncCurrentEntitlements$1.Z$0 = z;
                qonversionSyncManager$syncCurrentEntitlements$1.label = 1;
                Object objG = g(qonversionSyncManager$syncCurrentEntitlements$1);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                qonversionSyncManager = this;
                str3 = str;
                z2 = z;
                syncTrace2 = syncTrace;
                str4 = str2;
                objInvoke = objG;
            } else {
                str4 = str2;
                function2 = function1;
                qonversionSyncManager = this;
                str3 = str;
                z2 = z;
                syncTrace2 = syncTrace;
            }
            Collection<QEntitlement> collectionValues = mapB.values();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : collectionValues) {
                qEntitlement = (QEntitlement) obj2;
                if (!entitlementIds.contains(qEntitlement.getId()) && qEntitlement.isActive() && qEntitlement.getSource() == QEntitlementSource.PlayStore) {
                    arrayList.add(obj2);
                }
            }
            syncTrace2.b().put("sdk_active_count", Boxing.boxInt(arrayList.size()));
            if (z2 && arrayList.isEmpty()) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(qonversionSyncManager.b(), str3) || epoch.get() != j4) {
                return Unit.INSTANCE;
            }
            qonversionSyncManager$syncCurrentEntitlements$1.L$0 = qonversionSyncManager;
            qonversionSyncManager$syncCurrentEntitlements$1.L$1 = str3;
            qonversionSyncManager$syncCurrentEntitlements$1.L$2 = str4;
            qonversionSyncManager$syncCurrentEntitlements$1.L$3 = syncTrace2;
            qonversionSyncManager$syncCurrentEntitlements$1.L$4 = arrayList;
            qonversionSyncManager$syncCurrentEntitlements$1.J$0 = j4;
            qonversionSyncManager$syncCurrentEntitlements$1.Z$0 = z2;
            qonversionSyncManager$syncCurrentEntitlements$1.label = 2;
            objInvoke = function2.invoke(qonversionSyncManager$syncCurrentEntitlements$1);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            z3 = z2;
            j2 = j4;
            syncTrace3 = syncTrace2;
            list = arrayList;
            str5 = str4;
            str6 = str3;
            qonversionSyncManager2 = qonversionSyncManager;
            str7 = (String) objInvoke;
            if (str7 != null) {
                if (StringsKt.isBlank(str7)) {
                    str7 = null;
                }
                if (str7 != null) {
                    syncTrace3.b().put("qonversion_id", str7);
                    qEntitlement2 = (QEntitlement) CollectionsKt.firstOrNull(list);
                    Map<String, Object> mapB2 = syncTrace3.b();
                    if (qEntitlement2 != null) {
                        id = "";
                    } else {
                        id = "";
                    }
                    mapB2.put("entitlement_id", id);
                    Map<String, Object> mapB3 = syncTrace3.b();
                    if (qEntitlement2 != null) {
                        productId = "";
                    } else {
                        productId = "";
                    }
                    mapB3.put("sdk_product_id", productId);
                    if (Intrinsics.areEqual(qonversionSyncManager2.b(), str6)) {
                    }
                    return Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 == 1) {
            z2 = qonversionSyncManager$syncCurrentEntitlements$1.Z$0;
            j4 = qonversionSyncManager$syncCurrentEntitlements$1.J$0;
            syncTrace2 = (SyncTrace) qonversionSyncManager$syncCurrentEntitlements$1.L$4;
            function2 = (Function1) qonversionSyncManager$syncCurrentEntitlements$1.L$3;
            str4 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$2;
            str3 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$1;
            qonversionSyncManager = (QonversionSyncManager) qonversionSyncManager$syncCurrentEntitlements$1.L$0;
            ResultKt.throwOnFailure(objInvoke);
        } else {
            if (i2 == 2) {
                boolean z4 = qonversionSyncManager$syncCurrentEntitlements$1.Z$0;
                long j5 = qonversionSyncManager$syncCurrentEntitlements$1.J$0;
                list = (List) qonversionSyncManager$syncCurrentEntitlements$1.L$4;
                syncTrace3 = (SyncTrace) qonversionSyncManager$syncCurrentEntitlements$1.L$3;
                String str9 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$2;
                str6 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$1;
                qonversionSyncManager2 = (QonversionSyncManager) qonversionSyncManager$syncCurrentEntitlements$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                z3 = z4;
                j2 = j5;
                str5 = str9;
                str7 = (String) objInvoke;
                if (str7 != null) {
                    if (StringsKt.isBlank(str7)) {
                        str7 = null;
                    }
                    if (str7 != null) {
                        syncTrace3.b().put("qonversion_id", str7);
                        qEntitlement2 = (QEntitlement) CollectionsKt.firstOrNull(list);
                        Map<String, Object> mapB4 = syncTrace3.b();
                        if (qEntitlement2 != null || (id = qEntitlement2.getId()) == null) {
                            id = "";
                        }
                        mapB4.put("entitlement_id", id);
                        Map<String, Object> mapB5 = syncTrace3.b();
                        if (qEntitlement2 != null || (productId = qEntitlement2.getProductId()) == null) {
                            productId = "";
                        }
                        mapB5.put("sdk_product_id", productId);
                        if (Intrinsics.areEqual(qonversionSyncManager2.b(), str6) || epoch.get() != j2) {
                            return Unit.INSTANCE;
                        }
                        if (qEntitlement2 == null || (transactions = qEntitlement2.getTransactions()) == null) {
                            qTransaction = null;
                        } else {
                            Iterator it = transactions.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                                if (it.hasNext()) {
                                    Date transactionDate = ((QTransaction) next).getTransactionDate();
                                    long time = transactionDate != null ? transactionDate.getTime() : 0L;
                                    do {
                                        Object next2 = it.next();
                                        Date transactionDate2 = ((QTransaction) next2).getTransactionDate();
                                        long time2 = transactionDate2 != null ? transactionDate2.getTime() : 0L;
                                        if (time < time2) {
                                            next = next2;
                                            time = time2;
                                        }
                                    } while (it.hasNext());
                                }
                            } else {
                                next = null;
                            }
                            qTransaction = (QTransaction) next;
                        }
                        if (qTransaction == null || (transactionId = qTransaction.getOriginalTransactionId()) == null) {
                            if (qTransaction != null || (transactionId = qTransaction.getTransactionId()) == null || StringsKt.isBlank(transactionId)) {
                                transactionId = null;
                            }
                            if (transactionId == null) {
                                if (qEntitlement2 != null) {
                                    id2 = qEntitlement2.getId();
                                } else {
                                    id2 = null;
                                }
                                transactionId = str7 + "|" + id2;
                            }
                        } else {
                            if (StringsKt.isBlank(transactionId)) {
                                transactionId = null;
                            }
                            if (transactionId == null) {
                                if (qTransaction != null) {
                                    transactionId = null;
                                } else {
                                    transactionId = null;
                                }
                                if (transactionId == null) {
                                    if (qEntitlement2 != null) {
                                        id2 = qEntitlement2.getId();
                                    } else {
                                        id2 = null;
                                    }
                                    transactionId = str7 + "|" + id2;
                                }
                            }
                        }
                        strE = qonversionSyncManager2.e(str6 + "|" + transactionId + (z3 ? "|reconcile" : ""));
                        IPreferences global = Preferences.INSTANCE.getGlobal();
                        StringBuilder sb = new StringBuilder();
                        sb.append("google_entitlement_binding.");
                        sb.append(strE);
                        string = sb.toString();
                        long j6 = j2;
                        if (global.getLong(string + ".until", 0L) > System.currentTimeMillis()) {
                            return Unit.INSTANCE;
                        }
                        global.remove(string + ".until");
                        global.remove(string + ".ref");
                        String strE2 = qonversionSyncManager2.e(str7 + "|" + (qEntitlement2 != null ? qEntitlement2.getId() : null) + "|" + (qTransaction != null ? qTransaction.getTransactionId() : null));
                        ConcurrentHashMap<String, Attempt> concurrentHashMap = attempts;
                        Attempt attempt = concurrentHashMap.get(strE);
                        if (attempt == null) {
                            attempt = new Attempt(strE2, null, 0L, 0L, 14, null);
                            Attempt attemptPutIfAbsent = concurrentHashMap.putIfAbsent(strE, attempt);
                            if (attemptPutIfAbsent != null) {
                                attempt = attemptPutIfAbsent;
                            }
                        }
                        Attempt attempt2 = attempt;
                        if (!Intrinsics.areEqual(attempt2.getFingerprint(), strE2) || System.currentTimeMillis() - attempt2.getCreatedAt() > 86400000) {
                            attempt2 = new Attempt(strE2, null, 0L, 0L, 14, null);
                            concurrentHashMap.put(strE, attempt2);
                        }
                        syncTrace3.b().put("request_id", attempt2.getRequestId());
                        if (attempt2.getNextAt() > System.currentTimeMillis()) {
                            return Unit.INSTANCE;
                        }
                        SyncTrace syncTrace4 = syncTrace3;
                        attempt2.e(System.currentTimeMillis() + ((long) 30000));
                        nextSyncAt.put(str6, Boxing.boxLong(SystemClock.elapsedRealtime() + CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL));
                        String requestId = attempt2.getRequestId();
                        if (qEntitlement2 == null || (id3 = qEntitlement2.getId()) == null) {
                            id3 = (String) CollectionsKt.first(entitlementIds);
                        }
                        QonversionSyncRequest qonversionSyncRequest = new QonversionSyncRequest(requestId, str7, id3, qTransaction != null ? qTransaction.getTransactionId() : null, qTransaction != null ? qTransaction.getOriginalTransactionId() : null, str5, z3);
                        qonversionSyncManager$syncCurrentEntitlements$1.L$0 = qonversionSyncManager2;
                        qonversionSyncManager$syncCurrentEntitlements$1.L$1 = str6;
                        qonversionSyncManager$syncCurrentEntitlements$1.L$2 = strE;
                        qonversionSyncManager$syncCurrentEntitlements$1.L$3 = string;
                        qonversionSyncManager$syncCurrentEntitlements$1.L$4 = null;
                        qonversionSyncManager$syncCurrentEntitlements$1.J$0 = j6;
                        qonversionSyncManager$syncCurrentEntitlements$1.label = 3;
                        objInvoke = qonversionSyncManager2.i(str6, j6, qonversionSyncRequest, syncTrace4, qonversionSyncManager$syncCurrentEntitlements$1);
                        obj = coroutine_suspended;
                        if (objInvoke == obj) {
                            return obj;
                        }
                        j3 = j6;
                        str8 = str6;
                        qonversionSyncManager3 = qonversionSyncManager2;
                        qonversionSyncResponse = (QonversionSyncResponse) objInvoke;
                        if (qonversionSyncResponse == null) {
                            return Unit.INSTANCE;
                        }
                        if (Intrinsics.areEqual(qonversionSyncManager3.b(), str8)) {
                        }
                        return Unit.INSTANCE;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i2 == 3) {
                j3 = qonversionSyncManager$syncCurrentEntitlements$1.J$0;
                String str10 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$3;
                String str11 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$2;
                str8 = (String) qonversionSyncManager$syncCurrentEntitlements$1.L$1;
                qonversionSyncManager3 = (QonversionSyncManager) qonversionSyncManager$syncCurrentEntitlements$1.L$0;
                ResultKt.throwOnFailure(objInvoke);
                string = str10;
                strE = str11;
                obj = coroutine_suspended;
                qonversionSyncResponse = (QonversionSyncResponse) objInvoke;
                if (qonversionSyncResponse == null) {
                    return Unit.INSTANCE;
                }
                if (Intrinsics.areEqual(qonversionSyncManager3.b(), str8) || epoch.get() != j3) {
                    return Unit.INSTANCE;
                }
                qonversionSyncManager$syncCurrentEntitlements$1.L$0 = null;
                qonversionSyncManager$syncCurrentEntitlements$1.L$1 = null;
                qonversionSyncManager$syncCurrentEntitlements$1.L$2 = null;
                qonversionSyncManager$syncCurrentEntitlements$1.L$3 = null;
                qonversionSyncManager$syncCurrentEntitlements$1.label = 4;
                if (qonversionSyncManager3.d(str8, strE, string, qonversionSyncResponse, qonversionSyncManager$syncCurrentEntitlements$1) == obj) {
                    return obj;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
        }
        return Unit.INSTANCE;
        mapB = (Map) objInvoke;
        if (mapB == null) {
            return Unit.INSTANCE;
        }
        INSTANCE.rememberEntitlements(mapB, j4);
        Collection<QEntitlement> collectionValues2 = mapB.values();
        ArrayList arrayList2 = new ArrayList();
        while (r5.hasNext()) {
            qEntitlement = (QEntitlement) obj2;
            if (!entitlementIds.contains(qEntitlement.getId())) {
            }
        }
        syncTrace2.b().put("sdk_active_count", Boxing.boxInt(arrayList2.size()));
        if (z2) {
        }
        if (Intrinsics.areEqual(qonversionSyncManager.b(), str3)) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x0168 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0169  */
    /* JADX WARN: Code duplicated, block: B:45:0x019a  */
    /* JADX WARN: Code duplicated, block: B:73:0x026c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0223 -> B:14:0x0059). Please report as a decompilation issue!!! */
    public final Object i(String str, long j, QonversionSyncRequest qonversionSyncRequest, SyncTrace syncTrace, Continuation<? super QonversionSyncResponse> continuation) {
        QonversionSyncManager$syncWithRetries$1 qonversionSyncManager$syncWithRetries$1;
        QonversionSyncRequest qonversionSyncRequest2;
        SyncTrace syncTrace2;
        int i;
        QonversionSyncManager$syncWithRetries$1 qonversionSyncManager$syncWithRetries$2;
        int i2;
        String str2;
        long j2;
        String str3;
        String str4;
        String str5;
        String str6;
        long j3;
        QonversionSyncRequest qonversionSyncRequest3;
        int i3;
        SyncTrace syncTrace3;
        long j4;
        int i4;
        int i5;
        String str7;
        String str8;
        String str9;
        String strName;
        String str10;
        String str11;
        int i6;
        SyncTrace syncTrace4;
        int i7;
        int i8;
        String str12;
        long jElapsedRealtime;
        QonversionSyncManager qonversionSyncManager;
        if (continuation instanceof QonversionSyncManager$syncWithRetries$1) {
            qonversionSyncManager$syncWithRetries$1 = (QonversionSyncManager$syncWithRetries$1) continuation;
            int i9 = qonversionSyncManager$syncWithRetries$1.label;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                qonversionSyncManager$syncWithRetries$1.label = i9 - Integer.MIN_VALUE;
            } else {
                qonversionSyncManager$syncWithRetries$1 = new QonversionSyncManager$syncWithRetries$1(this, continuation);
            }
        } else {
            qonversionSyncManager$syncWithRetries$1 = new QonversionSyncManager$syncWithRetries$1(this, continuation);
        }
        Object objSync = qonversionSyncManager$syncWithRetries$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = qonversionSyncManager$syncWithRetries$1.label;
        String str13 = "retry_after_seconds";
        String str14 = "binding_ref";
        String str15 = "retryable";
        String str16 = "request_ms";
        if (i10 == 0) {
            ResultKt.throwOnFailure(objSync);
            qonversionSyncRequest2 = qonversionSyncRequest;
            syncTrace2 = syncTrace;
            i = 0;
            qonversionSyncManager$syncWithRetries$2 = qonversionSyncManager$syncWithRetries$1;
            i2 = 3;
            str2 = str;
            j2 = j;
            if (i < i2) {
                return null;
            }
            syncTrace2.b().put("attempt", Boxing.boxInt(i + 1));
            qonversionSyncManager = INSTANCE;
            if (Intrinsics.areEqual(qonversionSyncManager.b(), str2) || epoch.get() != j2) {
                return null;
            }
            qonversionSyncManager$syncWithRetries$2.L$0 = str2;
            qonversionSyncManager$syncWithRetries$2.L$1 = qonversionSyncRequest2;
            qonversionSyncManager$syncWithRetries$2.L$2 = syncTrace2;
            qonversionSyncManager$syncWithRetries$2.J$0 = j2;
            qonversionSyncManager$syncWithRetries$2.I$0 = i2;
            qonversionSyncManager$syncWithRetries$2.I$1 = i;
            qonversionSyncManager$syncWithRetries$2.I$2 = i;
            qonversionSyncManager$syncWithRetries$2.label = 1;
            Object objC = qonversionSyncManager.c(str2, qonversionSyncManager$syncWithRetries$2);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
            j3 = j2;
            qonversionSyncManager$syncWithRetries$1 = qonversionSyncManager$syncWithRetries$2;
            str7 = str2;
            objSync = objC;
            qonversionSyncRequest3 = qonversionSyncRequest2;
            i8 = i;
            int i11 = i2;
            syncTrace4 = syncTrace2;
            i7 = i11;
            str12 = (String) objSync;
            if (str12 != null) {
                return null;
            }
            String str17 = str13;
            str6 = str14;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            str3 = str17;
            syncTrace4.d(true);
            QonversionSyncApi qonversionSyncApi = QonversionSyncApiKt.getQonversionSyncApi();
            str5 = str15;
            StringBuilder sb = new StringBuilder();
            str4 = str16;
            sb.append("Bearer ");
            sb.append(str12);
            String string = sb.toString();
            qonversionSyncManager$syncWithRetries$1.L$0 = str7;
            qonversionSyncManager$syncWithRetries$1.L$1 = qonversionSyncRequest3;
            qonversionSyncManager$syncWithRetries$1.L$2 = syncTrace4;
            qonversionSyncManager$syncWithRetries$1.J$0 = j3;
            qonversionSyncManager$syncWithRetries$1.I$0 = i7;
            qonversionSyncManager$syncWithRetries$1.I$1 = i8;
            qonversionSyncManager$syncWithRetries$1.I$2 = i;
            qonversionSyncManager$syncWithRetries$1.J$1 = jElapsedRealtime;
            qonversionSyncManager$syncWithRetries$1.label = 2;
            objSync = qonversionSyncApi.sync(string, qonversionSyncRequest3, qonversionSyncManager$syncWithRetries$1);
            if (objSync == coroutine_suspended) {
                return coroutine_suspended;
            }
            SyncTrace syncTrace5 = syncTrace4;
            i3 = i8;
            i5 = i;
            syncTrace3 = syncTrace5;
            i4 = i7;
            j4 = jElapsedRealtime;
            QonversionSyncResponse qonversionSyncResponse = (QonversionSyncResponse) ((ApiResponse) objSync).getData();
            String str18 = str4;
            syncTrace3.b().put(str18, Boxing.boxLong(SystemClock.elapsedRealtime() - j4));
            if (Intrinsics.areEqual(INSTANCE.b(), str7)) {
            }
            return null;
        }
        if (i10 == 1) {
            int i12 = qonversionSyncManager$syncWithRetries$1.I$2;
            i8 = qonversionSyncManager$syncWithRetries$1.I$1;
            i7 = qonversionSyncManager$syncWithRetries$1.I$0;
            long j5 = qonversionSyncManager$syncWithRetries$1.J$0;
            syncTrace4 = (SyncTrace) qonversionSyncManager$syncWithRetries$1.L$2;
            qonversionSyncRequest3 = (QonversionSyncRequest) qonversionSyncManager$syncWithRetries$1.L$1;
            String str19 = (String) qonversionSyncManager$syncWithRetries$1.L$0;
            ResultKt.throwOnFailure(objSync);
            i = i12;
            str7 = str19;
            j3 = j5;
            str12 = (String) objSync;
            if (str12 != null || !Intrinsics.areEqual(INSTANCE.b(), str7) || epoch.get() != j3) {
                return null;
            }
            String str110 = str13;
            str6 = str14;
            jElapsedRealtime = SystemClock.elapsedRealtime();
            str3 = str110;
            syncTrace4.d(true);
            QonversionSyncApi qonversionSyncApi2 = QonversionSyncApiKt.getQonversionSyncApi();
            str5 = str15;
            StringBuilder sb2 = new StringBuilder();
            str4 = str16;
            sb2.append("Bearer ");
            sb2.append(str12);
            String string2 = sb2.toString();
            qonversionSyncManager$syncWithRetries$1.L$0 = str7;
            qonversionSyncManager$syncWithRetries$1.L$1 = qonversionSyncRequest3;
            qonversionSyncManager$syncWithRetries$1.L$2 = syncTrace4;
            qonversionSyncManager$syncWithRetries$1.J$0 = j3;
            qonversionSyncManager$syncWithRetries$1.I$0 = i7;
            qonversionSyncManager$syncWithRetries$1.I$1 = i8;
            qonversionSyncManager$syncWithRetries$1.I$2 = i;
            qonversionSyncManager$syncWithRetries$1.J$1 = jElapsedRealtime;
            qonversionSyncManager$syncWithRetries$1.label = 2;
            objSync = qonversionSyncApi2.sync(string2, qonversionSyncRequest3, qonversionSyncManager$syncWithRetries$1);
            if (objSync == coroutine_suspended) {
                return coroutine_suspended;
            }
            SyncTrace syncTrace6 = syncTrace4;
            i3 = i8;
            i5 = i;
            syncTrace3 = syncTrace6;
            i4 = i7;
            j4 = jElapsedRealtime;
            QonversionSyncResponse qonversionSyncResponse2 = (QonversionSyncResponse) ((ApiResponse) objSync).getData();
            String str111 = str4;
            syncTrace3.b().put(str111, Boxing.boxLong(SystemClock.elapsedRealtime() - j4));
            if (Intrinsics.areEqual(INSTANCE.b(), str7)) {
            }
            return null;
        }
        if (i10 == 2) {
            j4 = qonversionSyncManager$syncWithRetries$1.J$1;
            i5 = qonversionSyncManager$syncWithRetries$1.I$2;
            i3 = qonversionSyncManager$syncWithRetries$1.I$1;
            int i13 = qonversionSyncManager$syncWithRetries$1.I$0;
            j3 = qonversionSyncManager$syncWithRetries$1.J$0;
            syncTrace3 = (SyncTrace) qonversionSyncManager$syncWithRetries$1.L$2;
            QonversionSyncRequest qonversionSyncRequest4 = (QonversionSyncRequest) qonversionSyncManager$syncWithRetries$1.L$1;
            str7 = (String) qonversionSyncManager$syncWithRetries$1.L$0;
            ResultKt.throwOnFailure(objSync);
            str6 = "binding_ref";
            str5 = "retryable";
            str4 = "request_ms";
            qonversionSyncRequest3 = qonversionSyncRequest4;
            str3 = "retry_after_seconds";
            i4 = i13;
            QonversionSyncResponse qonversionSyncResponse3 = (QonversionSyncResponse) ((ApiResponse) objSync).getData();
            String str112 = str4;
            syncTrace3.b().put(str112, Boxing.boxLong(SystemClock.elapsedRealtime() - j4));
            if (Intrinsics.areEqual(INSTANCE.b(), str7) || epoch.get() != j3) {
                return null;
            }
            if (qonversionSyncResponse3 == null) {
                syncTrace3.a("error", "empty_response");
                return null;
            }
            str8 = str5;
            syncTrace3.b().put(str8, Boxing.boxInt(qonversionSyncResponse3.getRetryable() ? 1 : 0));
            Map<String, Object> mapB = syncTrace3.b();
            String bindingRef = qonversionSyncResponse3.getBindingRef();
            if (bindingRef == null && (bindingRef = qonversionSyncResponse3.getSubscriptionRef()) == null) {
                bindingRef = "";
            }
            str9 = str6;
            mapB.put(str9, bindingRef);
            if (!qonversionSyncResponse3.getRetryable() || i5 == 2) {
                QonversionSyncResult result = qonversionSyncResponse3.getResult();
                if (result == null || (strName = result.name()) == null) {
                    strName = "UNKNOWN";
                }
                syncTrace3.a(CampaignEx.JSON_NATIVE_VIDEO_COMPLETE, strName);
                return qonversionSyncResponse3;
            }
            str10 = str3;
            syncTrace3.b().put(str10, Boxing.boxLong(RangesKt.coerceIn(qonversionSyncResponse3.getRetryAfterSeconds(), 30L, 600L)));
            str11 = str112;
            long jCoerceIn = ((long) 1000) * RangesKt.coerceIn(qonversionSyncResponse3.getRetryAfterSeconds(), 30L, 600L);
            qonversionSyncManager$syncWithRetries$1.L$0 = str7;
            qonversionSyncManager$syncWithRetries$1.L$1 = qonversionSyncRequest3;
            qonversionSyncManager$syncWithRetries$1.L$2 = syncTrace3;
            qonversionSyncManager$syncWithRetries$1.J$0 = j3;
            qonversionSyncManager$syncWithRetries$1.I$0 = i4;
            qonversionSyncManager$syncWithRetries$1.I$1 = i3;
            qonversionSyncManager$syncWithRetries$1.label = 3;
            if (DelayKt.delay(jCoerceIn, qonversionSyncManager$syncWithRetries$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = str7;
            i6 = i4;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i14 = qonversionSyncManager$syncWithRetries$1.I$1;
            int i15 = qonversionSyncManager$syncWithRetries$1.I$0;
            j3 = qonversionSyncManager$syncWithRetries$1.J$0;
            SyncTrace syncTrace7 = (SyncTrace) qonversionSyncManager$syncWithRetries$1.L$2;
            QonversionSyncRequest qonversionSyncRequest5 = (QonversionSyncRequest) qonversionSyncManager$syncWithRetries$1.L$1;
            String str20 = (String) qonversionSyncManager$syncWithRetries$1.L$0;
            ResultKt.throwOnFailure(objSync);
            str11 = "request_ms";
            syncTrace3 = syncTrace7;
            str2 = str20;
            i3 = i14;
            str8 = "retryable";
            i6 = i15;
            qonversionSyncRequest3 = qonversionSyncRequest5;
            str9 = "binding_ref";
            str10 = "retry_after_seconds";
        }
        QonversionSyncManager$syncWithRetries$1 qonversionSyncManager$syncWithRetries$3 = qonversionSyncManager$syncWithRetries$1;
        j2 = j3;
        syncTrace3.b().remove(str10);
        syncTrace3.b().remove(str9);
        String str21 = str11;
        syncTrace3.b().remove(str21);
        syncTrace3.b().remove(str8);
        int i16 = i3 + 1;
        qonversionSyncRequest2 = qonversionSyncRequest3;
        str16 = str21;
        String str22 = str9;
        qonversionSyncManager$syncWithRetries$2 = qonversionSyncManager$syncWithRetries$3;
        str13 = str10;
        str14 = str22;
        i2 = i6;
        str15 = str8;
        syncTrace2 = syncTrace3;
        i = i16;
        if (i < i2) {
            return null;
        }
        syncTrace2.b().put("attempt", Boxing.boxInt(i + 1));
        qonversionSyncManager = INSTANCE;
        if (Intrinsics.areEqual(qonversionSyncManager.b(), str2)) {
        }
        return null;
    }

    public final void rememberEntitlements(@NotNull Map<String, QEntitlement> values, long version) {
        Intrinsics.checkNotNullParameter(values, "values");
        if (epoch.get() == version) {
            cachedEntitlements = new EntitlementSnapshot(version, b(), MapsKt.toMap(values));
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0209 A[Catch: all -> 0x0230, TryCatch #10 {all -> 0x0230, blocks: (B:138:0x0203, B:140:0x0209, B:142:0x0213, B:144:0x021d, B:147:0x0232, B:151:0x0242, B:154:0x024b, B:156:0x0251, B:158:0x025b, B:160:0x0265, B:161:0x026b), top: B:166:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0251 A[Catch: all -> 0x0230, TryCatch #10 {all -> 0x0230, blocks: (B:138:0x0203, B:140:0x0209, B:142:0x0213, B:144:0x021d, B:147:0x0232, B:151:0x0242, B:154:0x024b, B:156:0x0251, B:158:0x025b, B:160:0x0265, B:161:0x026b), top: B:166:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Nullable
    public final Object syncIfNeeded(@NotNull PurchaseInfoRefreshResult purchaseInfoRefreshResult, @NotNull String str, long j, @NotNull Function1<? super Continuation<? super String>, ? extends Object> function1, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r15;
        ?? r5;
        Object obj;
        ?? r16;
        ?? r6;
        String paymentMethod;
        Mutex mutex;
        int i;
        String str2;
        SyncTrace syncTrace;
        String str3;
        String str4;
        QonversionSyncManager qonversionSyncManager;
        SyncTrace syncTrace2;
        SyncTrace syncTrace3;
        String str5;
        Mutex mutex2;
        long jLongValue;
        Mutex mutex3;
        int i2;
        SyncTrace syncTrace4;
        Mutex mutex4;
        Object obj2;
        Mutex mutexPutIfAbsent;
        String str6;
        int i3;
        long j2 = j;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            r5 = -2147483648;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj3 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass2.label;
        String str7 = "error";
        try {
            if (i5 != 0) {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j3 = anonymousClass2.J$0;
                mutex3 = (Mutex) anonymousClass2.L$3;
                str5 = (String) anonymousClass2.L$2;
                SyncTrace syncTrace5 = (SyncTrace) anonymousClass2.L$1;
                qonversionSyncManager = (QonversionSyncManager) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    obj2 = null;
                    i3 = 1;
                    mutex4 = mutex3;
                } catch (TimeoutCancellationException e) {
                    e = e;
                    j2 = j3;
                    str2 = str5;
                    syncTrace4 = syncTrace5;
                    str6 = str7;
                    syncTrace2 = syncTrace4;
                    if (syncTrace2.getRequestStarted()) {
                        syncTrace2.a(str6, "sync_timeout");
                    }
                    throw e;
                } catch (CancellationException e2) {
                    e = e2;
                    throw e;
                } catch (Exception e3) {
                    e = e3;
                    j2 = j3;
                    str3 = "error";
                    i2 = 1;
                    mutex2 = mutex3;
                    syncTrace3 = syncTrace5;
                    if (syncTrace3.getRequestStarted()) {
                        String simpleName = e.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        syncTrace3.a(str3, simpleName);
                    }
                    LogUtils.INSTANCE.debugInfo("QonversionSync", "sync temporarily unavailable");
                    obj2 = null;
                    mutex4 = mutex2;
                    i3 = i2;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    r16 = 1;
                    r6 = mutex3;
                    Mutex.DefaultImpls.unlock$default((Mutex) r6, obj, (int) r16, obj);
                    throw th;
                }
                Mutex.DefaultImpls.unlock$default(mutex4, obj2, i3, obj2);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj3);
            SyncTrace syncTrace6 = new SyncTrace(b(), str);
            if (FirebaseConfigManager.INSTANCE.getBoolean("googleEntitlementSyncDis")) {
                return Unit.INSTANCE;
            }
            PurchaseInfoRefreshResult.Success success = purchaseInfoRefreshResult instanceof PurchaseInfoRefreshResult.Success ? (PurchaseInfoRefreshResult.Success) purchaseInfoRefreshResult : null;
            if (success == null) {
                return Unit.INSTANCE;
            }
            syncTrace6.b().put("account_uid", success.getUid());
            Map<String, Object> mapB = syncTrace6.b();
            SubscriptionInfo info = success.getInfo();
            if (info == null || (paymentMethod = info.getPaymentMethod()) == null) {
                paymentMethod = MetaAppDataContract.NONE;
            }
            mapB.put("backend_source", paymentMethod);
            syncTrace6.b().put("backend_active", Boxing.boxInt(success.hasActiveEntitlement() ? 1 : 0));
            SubscriptionInfo info2 = success.getInfo();
            boolean zAreEqual = Intrinsics.areEqual(info2 != null ? info2.getPaymentMethod() : null, "androidGoogle");
            syncTrace6.b().put("mode", zAreEqual ? "reconcile" : "client");
            if (!zAreEqual && success.hasActiveEntitlement()) {
                return Unit.INSTANCE;
            }
            if (!Intrinsics.areEqual(b(), success.getUid()) || epoch.get() != j2) {
                return Unit.INSTANCE;
            }
            String uid = success.getUid();
            ConcurrentHashMap<String, Mutex> concurrentHashMap = locks;
            Mutex mutexMutex$default = concurrentHashMap.get(uid);
            if (mutexMutex$default == null && (mutexPutIfAbsent = concurrentHashMap.putIfAbsent(uid, (mutexMutex$default = MutexKt.Mutex$default(false, 1, (Object) null)))) != null) {
                mutexMutex$default = mutexPutIfAbsent;
            }
            Mutex mutex5 = mutexMutex$default;
            if (!Mutex.DefaultImpls.tryLock$default(mutex5, (Object) null, 1, (Object) null)) {
                return Unit.INSTANCE;
            }
            try {
                try {
                    try {
                        Long l = nextSyncAt.get(uid);
                        if (l != null) {
                            try {
                                jLongValue = l.longValue();
                            } catch (CancellationException e4) {
                                e = e4;
                                throw e;
                            } catch (TimeoutCancellationException e5) {
                                e = e5;
                                str2 = uid;
                                syncTrace4 = syncTrace6;
                                qonversionSyncManager = this;
                                str6 = str7;
                                syncTrace2 = syncTrace4;
                                if (syncTrace2.getRequestStarted()) {
                                    syncTrace2.a(str6, "sync_timeout");
                                }
                                throw e;
                            } catch (Exception e6) {
                                e = e6;
                                syncTrace3 = syncTrace6;
                                str3 = "error";
                                qonversionSyncManager = this;
                                i2 = 1;
                                str5 = uid;
                                mutex2 = mutex5;
                                if (syncTrace3.getRequestStarted()) {
                                    String simpleName2 = e.getClass().getSimpleName();
                                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                                    syncTrace3.a(str3, simpleName2);
                                }
                                LogUtils.INSTANCE.debugInfo("QonversionSync", "sync temporarily unavailable");
                                obj2 = null;
                                mutex4 = mutex2;
                                i3 = i2;
                            } catch (Throwable th2) {
                                th = th2;
                                mutex3 = mutex5;
                                obj = null;
                                r16 = 1;
                                r6 = mutex3;
                                Mutex.DefaultImpls.unlock$default((Mutex) r6, obj, (int) r16, obj);
                                throw th;
                            }
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue > SystemClock.elapsedRealtime()) {
                            Unit unit = Unit.INSTANCE;
                            Mutex.DefaultImpls.unlock$default(mutex5, (Object) null, 1, (Object) null);
                            return unit;
                        }
                        str3 = "error";
                        i = 1;
                        try {
                            try {
                                AnonymousClass2 anonymousClass3 = new AnonymousClass2(uid, str, j, zAreEqual, function1, syncTrace6, null);
                                anonymousClass2.L$0 = this;
                                syncTrace = syncTrace6;
                                try {
                                    anonymousClass2.L$1 = syncTrace;
                                    str2 = uid;
                                    try {
                                        anonymousClass2.L$2 = str2;
                                        mutex = mutex5;
                                        try {
                                            anonymousClass2.L$3 = mutex;
                                            anonymousClass2.J$0 = j2;
                                            anonymousClass2.label = 1;
                                            if (TimeoutKt.withTimeout(120000L, anonymousClass3, anonymousClass2) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            mutex4 = mutex;
                                            obj2 = null;
                                            i3 = i;
                                            Mutex.DefaultImpls.unlock$default(mutex4, obj2, i3, obj2);
                                            return Unit.INSTANCE;
                                        } catch (CancellationException e7) {
                                            e = e7;
                                            throw e;
                                        } catch (Exception e8) {
                                            e = e8;
                                            qonversionSyncManager = this;
                                            syncTrace3 = syncTrace;
                                            str5 = str2;
                                            mutex2 = mutex;
                                            i2 = i;
                                            if (syncTrace3.getRequestStarted()) {
                                                String simpleName3 = e.getClass().getSimpleName();
                                                Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
                                                syncTrace3.a(str3, simpleName3);
                                            }
                                            LogUtils.INSTANCE.debugInfo("QonversionSync", "sync temporarily unavailable");
                                            obj2 = null;
                                            mutex4 = mutex2;
                                            i3 = i2;
                                        } catch (TimeoutCancellationException e9) {
                                            e = e9;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r5 = mutex;
                                            r15 = i;
                                            obj = null;
                                            r6 = r5;
                                            r16 = r15;
                                            Mutex.DefaultImpls.unlock$default((Mutex) r6, obj, (int) r16, obj);
                                            throw th;
                                        }
                                    } catch (TimeoutCancellationException e10) {
                                        e = e10;
                                        mutex = mutex5;
                                    } catch (Exception e11) {
                                        e = e11;
                                        mutex = mutex5;
                                        qonversionSyncManager = this;
                                        syncTrace3 = syncTrace;
                                        str5 = str2;
                                        mutex2 = mutex;
                                        i2 = i;
                                        if (syncTrace3.getRequestStarted()) {
                                            String simpleName4 = e.getClass().getSimpleName();
                                            Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
                                            syncTrace3.a(str3, simpleName4);
                                        }
                                        LogUtils.INSTANCE.debugInfo("QonversionSync", "sync temporarily unavailable");
                                        obj2 = null;
                                        mutex4 = mutex2;
                                        i3 = i2;
                                        Mutex.DefaultImpls.unlock$default(mutex4, obj2, i3, obj2);
                                        return Unit.INSTANCE;
                                    }
                                } catch (TimeoutCancellationException e12) {
                                    e = e12;
                                    str2 = uid;
                                    mutex = mutex5;
                                    str4 = str3;
                                    qonversionSyncManager = this;
                                    syncTrace2 = syncTrace;
                                    str6 = str4;
                                    if (syncTrace2.getRequestStarted()) {
                                        syncTrace2.a(str6, "sync_timeout");
                                    }
                                    throw e;
                                } catch (Exception e13) {
                                    e = e13;
                                    str2 = uid;
                                    mutex = mutex5;
                                    qonversionSyncManager = this;
                                    syncTrace3 = syncTrace;
                                    str5 = str2;
                                    mutex2 = mutex;
                                    i2 = i;
                                    if (syncTrace3.getRequestStarted() && Intrinsics.areEqual(qonversionSyncManager.b(), str5) && epoch.get() == j2) {
                                        String simpleName5 = e.getClass().getSimpleName();
                                        Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
                                        syncTrace3.a(str3, simpleName5);
                                    }
                                    LogUtils.INSTANCE.debugInfo("QonversionSync", "sync temporarily unavailable");
                                    obj2 = null;
                                    mutex4 = mutex2;
                                    i3 = i2;
                                    Mutex.DefaultImpls.unlock$default(mutex4, obj2, i3, obj2);
                                    return Unit.INSTANCE;
                                }
                            } catch (CancellationException e14) {
                                e = e14;
                                mutex = mutex5;
                            } catch (Throwable th4) {
                                th = th4;
                                mutex = mutex5;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            syncTrace = syncTrace6;
                        } catch (TimeoutCancellationException e16) {
                            e = e16;
                            syncTrace = syncTrace6;
                        }
                    } catch (TimeoutCancellationException e17) {
                        e = e17;
                        str2 = uid;
                        mutex = mutex5;
                        syncTrace = syncTrace6;
                        str3 = "error";
                    }
                    str4 = str3;
                } catch (TimeoutCancellationException e18) {
                    e = e18;
                    str2 = uid;
                    mutex = mutex5;
                    syncTrace = syncTrace6;
                    str4 = "error";
                }
            } catch (CancellationException e19) {
                e = e19;
                mutex = mutex5;
            } catch (Exception e20) {
                e = e20;
                str2 = uid;
                mutex = mutex5;
                syncTrace = syncTrace6;
                str3 = "error";
                i = 1;
            } catch (Throwable th5) {
                th = th5;
                mutex = mutex5;
                i = 1;
            }
            qonversionSyncManager = this;
            syncTrace2 = syncTrace;
            str6 = str4;
            if (syncTrace2.getRequestStarted() && Intrinsics.areEqual(qonversionSyncManager.b(), str2) && epoch.get() == j2) {
                syncTrace2.a(str6, "sync_timeout");
            }
            throw e;
        } catch (Throwable th6) {
            th = th6;
            r15 = str7;
        }
    }

    public final void updateLoginProperties(boolean forceLoggedOut) {
        long jIncrementAndGet = epoch.incrementAndGet();
        cachedEntitlements = null;
        String strB = forceLoggedOut ? null : b();
        try {
            Qonversion.Companion companion = Qonversion.Companion;
            companion.getSharedInstance().setCustomUserProperty("firebase_login", strB == null ? "0" : "1");
            Qonversion sharedInstance = companion.getSharedInstance();
            if (strB == null) {
                strB = "logged_out";
            }
            sharedInstance.setCustomUserProperty("firebase_uid", strB);
            companion.getSharedInstance().setCustomUserProperty("auth_state_version", String.valueOf(jIncrementAndGet));
        } catch (Exception unused) {
            LogUtils.INSTANCE.debugInfo("QonversionSync", "login properties not ready");
        }
    }

    /* JADX INFO: compiled from: QonversionSyncManager.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/QonversionSyncManager$Attempt;", "", "", "fingerprint", "requestId", "", "nextAt", "createdAt", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "J", "()J", "e", "(J)V", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Attempt {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String fingerprint;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String requestId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public long nextAt;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long createdAt;

        public Attempt(@NotNull String str, @NotNull String str2, long j, long j2) {
            Intrinsics.checkNotNullParameter(str, "fingerprint");
            Intrinsics.checkNotNullParameter(str2, "requestId");
            this.fingerprint = str;
            this.requestId = str2;
            this.nextAt = j;
            this.createdAt = j2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getCreatedAt() {
            return this.createdAt;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getFingerprint() {
            return this.fingerprint;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getNextAt() {
            return this.nextAt;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        public final void e(long j) {
            this.nextAt = j;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Attempt)) {
                return false;
            }
            Attempt attempt = (Attempt) other;
            return Intrinsics.areEqual(this.fingerprint, attempt.fingerprint) && Intrinsics.areEqual(this.requestId, attempt.requestId) && this.nextAt == attempt.nextAt && this.createdAt == attempt.createdAt;
        }

        public int hashCode() {
            return (((((this.fingerprint.hashCode() * 31) + this.requestId.hashCode()) * 31) + Long.hashCode(this.nextAt)) * 31) + Long.hashCode(this.createdAt);
        }

        @NotNull
        public String toString() {
            return "Attempt(fingerprint=" + this.fingerprint + ", requestId=" + this.requestId + ", nextAt=" + this.nextAt + ", createdAt=" + this.createdAt + ")";
        }

        public /* synthetic */ Attempt(String str, String str2, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? UUID.randomUUID().toString() : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? System.currentTimeMillis() : j2);
        }
    }
}
