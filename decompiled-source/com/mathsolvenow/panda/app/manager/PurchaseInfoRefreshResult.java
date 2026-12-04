package com.mathsolvenow.panda.app.manager;

import com.inmobi.unification.sdk.InitializationStatus;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "", "<init>", "()V", InitializationStatus.SUCCESS, "Failed", "Skipped", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Failed;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Skipped;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Success;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class PurchaseInfoRefreshResult {

    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Failed;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed extends PurchaseInfoRefreshResult {

        @NotNull
        public static final Failed INSTANCE = new Failed();

        public Failed() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Failed);
        }

        public int hashCode() {
            return -1838475322;
        }

        @NotNull
        public String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Skipped;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Skipped extends PurchaseInfoRefreshResult {

        @NotNull
        public static final Skipped INSTANCE = new Skipped();

        public Skipped() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof Skipped);
        }

        public int hashCode() {
            return 2075874503;
        }

        @NotNull
        public String toString() {
            return "Skipped";
        }
    }

    /* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ0\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000b¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Success;", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "", "uid", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "info", "", "hasExamAccess", "<init>", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;Z)V", "hasActiveEntitlement", "()Z", "component1", "()Ljava/lang/String;", "component2", "()Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "component3", "copy", "(Ljava/lang/String;Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;Z)Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult$Success;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "getInfo", "c", "Z", "getHasExamAccess", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success extends PurchaseInfoRefreshResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final SubscriptionInfo info;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean hasExamAccess;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String str, @Nullable SubscriptionInfo subscriptionInfo, boolean z) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "uid");
            this.uid = str;
            this.info = subscriptionInfo;
            this.hasExamAccess = z;
        }

        public static /* synthetic */ Success copy$default(Success success, String str, SubscriptionInfo subscriptionInfo, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = success.uid;
            }
            if ((i & 2) != 0) {
                subscriptionInfo = success.info;
            }
            if ((i & 4) != 0) {
                z = success.hasExamAccess;
            }
            return success.copy(str, subscriptionInfo, z);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SubscriptionInfo getInfo() {
            return this.info;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getHasExamAccess() {
            return this.hasExamAccess;
        }

        @NotNull
        public final Success copy(@NotNull String uid, @Nullable SubscriptionInfo info, boolean hasExamAccess) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            return new Success(uid, info, hasExamAccess);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.uid, success.uid) && Intrinsics.areEqual(this.info, success.info) && this.hasExamAccess == success.hasExamAccess;
        }

        public final boolean getHasExamAccess() {
            return this.hasExamAccess;
        }

        @Nullable
        public final SubscriptionInfo getInfo() {
            return this.info;
        }

        @NotNull
        public final String getUid() {
            return this.uid;
        }

        public final boolean hasActiveEntitlement() {
            SubscriptionInfo subscriptionInfo = this.info;
            return subscriptionInfo != null && CacheUtil.INSTANCE.isBackendPlusUser(subscriptionInfo);
        }

        public int hashCode() {
            int iHashCode = this.uid.hashCode() * 31;
            SubscriptionInfo subscriptionInfo = this.info;
            return ((iHashCode + (subscriptionInfo == null ? 0 : subscriptionInfo.hashCode())) * 31) + Boolean.hashCode(this.hasExamAccess);
        }

        @NotNull
        public String toString() {
            return "Success(uid=" + this.uid + ", info=" + this.info + ", hasExamAccess=" + this.hasExamAccess + ")";
        }

        public /* synthetic */ Success(String str, SubscriptionInfo subscriptionInfo, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, subscriptionInfo, (i & 4) != 0 ? false : z);
        }
    }

    public /* synthetic */ PurchaseInfoRefreshResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public PurchaseInfoRefreshResult() {
    }
}
