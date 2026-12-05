package com.qonversion.android.sdk.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import com.android.billingclient.api.Purchase;
import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseResult;
import com.qonversion.android.sdk.dto.QUser;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.QonversionErrorCode;
import com.qonversion.android.sdk.dto.eligibility.QEligibility;
import com.qonversion.android.sdk.dto.eligibility.QIntroEligibilityStatus;
import com.qonversion.android.sdk.dto.entitlements.QEntitlement;
import com.qonversion.android.sdk.dto.entitlements.QEntitlementGrantType;
import com.qonversion.android.sdk.dto.entitlements.QEntitlementSource;
import com.qonversion.android.sdk.dto.entitlements.QEntitlementsCacheLifetime;
import com.qonversion.android.sdk.dto.offerings.QOffering;
import com.qonversion.android.sdk.dto.offerings.QOfferings;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.products.QProductStoreDetails;
import com.qonversion.android.sdk.dto.products.QProductType;
import com.qonversion.android.sdk.internal.api.RequestTrigger;
import com.qonversion.android.sdk.internal.billing.BillingError;
import com.qonversion.android.sdk.internal.billing.BillingService;
import com.qonversion.android.sdk.internal.billing.QonversionBillingService;
import com.qonversion.android.sdk.internal.converter.GooglePurchaseConverter;
import com.qonversion.android.sdk.internal.converter.PurchaseConverter;
import com.qonversion.android.sdk.internal.dto.QLaunchResult;
import com.qonversion.android.sdk.internal.dto.QPermission;
import com.qonversion.android.sdk.internal.dto.QProductRenewState;
import com.qonversion.android.sdk.internal.dto.QStoreProductType;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseOptionsInternal;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseOptionsInternalEnriched;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseRecord;
import com.qonversion.android.sdk.internal.dto.request.data.InitRequestData;
import com.qonversion.android.sdk.internal.logger.Logger;
import com.qonversion.android.sdk.internal.provider.AppStateProvider;
import com.qonversion.android.sdk.internal.provider.UserStateProvider;
import com.qonversion.android.sdk.internal.repository.QRepository;
import com.qonversion.android.sdk.internal.services.QUserInfoService;
import com.qonversion.android.sdk.internal.storage.LaunchResultCacheWrapper;
import com.qonversion.android.sdk.internal.storage.PurchasesCache;
import com.qonversion.android.sdk.listeners.QDeferredPurchasesListener;
import com.qonversion.android.sdk.listeners.QEntitlementsUpdateListener;
import com.qonversion.android.sdk.listeners.QonversionEligibilityCallback;
import com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback;
import com.qonversion.android.sdk.listeners.QonversionLaunchCallback;
import com.qonversion.android.sdk.listeners.QonversionOfferingsCallback;
import com.qonversion.android.sdk.listeners.QonversionProductsCallback;
import com.qonversion.android.sdk.listeners.QonversionPurchaseCallback;
import com.qonversion.android.sdk.listeners.QonversionUserCallback;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QProductCenterManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000Ø\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B_\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0002\u0010\u0019J\u001a\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001b2\b\u0010J\u001a\u0004\u0018\u000103H\u0002J\"\u0010K\u001a\u00020H2\u0006\u0010L\u001a\u00020@2\b\u0010J\u001a\u0004\u0018\u00010D2\u0006\u0010M\u001a\u000200H\u0002J\u001e\u0010N\u001a\u00020H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?2\u0006\u0010P\u001a\u000200H\u0002J\u000e\u0010Q\u001a\u00020H2\u0006\u0010J\u001a\u00020'J\u001c\u0010R\u001a\u00020H2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020\u001b0?2\u0006\u0010J\u001a\u00020TJ\u001a\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010X\u001a\u00020VH\u0002J\u0018\u0010Y\u001a\u00020H2\u0006\u0010J\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\H\u0002J\"\u0010]\u001a\u0004\u0018\u00010V2\u0006\u0010^\u001a\u00020\u001b2\u0006\u0010_\u001a\u00020)2\u0006\u0010`\u001a\u00020aH\u0002J\u0014\u0010b\u001a\u00020H2\n\b\u0002\u0010c\u001a\u0004\u0018\u000100H\u0002J\u0010\u0010d\u001a\u00020H2\u0006\u0010J\u001a\u00020eH\u0002J\u0014\u0010f\u001a\u00020H2\n\b\u0002\u0010g\u001a\u0004\u0018\u000100H\u0002J\u0010\u0010h\u001a\u00020H2\u0006\u0010i\u001a\u000200H\u0002J\u001c\u0010j\u001a\u00020H2\u0012\u0010k\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020m0lH\u0002J\u001a\u0010n\u001a\u00020H2\b\u0010J\u001a\u0004\u0018\u00010D2\u0006\u0010i\u001a\u000200H\u0002J\u0010\u0010o\u001a\u00020H2\u0006\u0010i\u001a\u000200H\u0002J\u0018\u0010p\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001b2\u0006\u0010i\u001a\u000200H\u0002J\u0010\u0010q\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001bH\u0002J\u001e\u0010r\u001a\u00020H2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020B0?2\u0006\u0010i\u001a\u000200H\u0002J+\u0010t\u001a\u00020H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?2\u0012\u0010u\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020H0vH\u0082\bJ\u0012\u0010w\u001a\u00020Z2\b\u0010J\u001a\u0004\u0018\u00010ZH\u0002J\u0010\u0010x\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010yH\u0002J\n\u0010z\u001a\u0004\u0018\u00010{H\u0002J\u000e\u0010|\u001a\u00020H2\u0006\u0010J\u001a\u000203J\u001e\u0010}\u001a\u00020Z2\f\u0010~\u001a\b\u0012\u0004\u0012\u00020@0?2\u0006\u0010\u007f\u001a\u00020ZH\u0002J@\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020V0l2\u0006\u0010L\u001a\u00020@2\u0006\u0010`\u001a\u00020a2\u0019\u0010\u0081\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0?0lH\u0002JN\u0010\u0082\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020V0l2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?2\u000e\u0010\u0083\u0001\u001a\t\u0012\u0004\u0012\u00020a0\u0084\u00012\u0019\u0010\u0081\u0001\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0?0lH\u0002J\t\u0010\u0085\u0001\u001a\u00020HH\u0002J\t\u0010\u0086\u0001\u001a\u00020HH\u0002J\t\u0010\u0087\u0001\u001a\u00020HH\u0002J\u0016\u0010\u0088\u0001\u001a\u00020H2\u000b\b\u0002\u0010\u0089\u0001\u001a\u0004\u0018\u000100H\u0002J\u0019\u0010\u008a\u0001\u001a\u00020H2\u0006\u0010i\u001a\u0002002\u0006\u0010J\u001a\u00020DH\u0002J\u001f\u0010\u008b\u0001\u001a\u00020H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?2\u0006\u0010[\u001a\u00020\\H\u0002J\u0013\u0010\u008c\u0001\u001a\u00020H2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u001b\u0010\u008f\u0001\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001b2\n\b\u0002\u0010J\u001a\u0004\u0018\u000103J\u001b\u0010\u0090\u0001\u001a\u00020H2\u0006\u0010[\u001a\u00020\\2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010ZJ\u000f\u0010\u0091\u0001\u001a\u00020H2\u0006\u0010J\u001a\u00020BJ\t\u0010\u0092\u0001\u001a\u00020HH\u0002J\u0007\u0010\u0093\u0001\u001a\u00020HJ$\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020V0l2\r\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020V0?H\u0002J\u000f\u0010\u0096\u0001\u001a\u00020H2\u0006\u0010J\u001a\u00020eJ\u0007\u0010\u0097\u0001\u001a\u00020HJ\u0017\u0010\u0098\u0001\u001a\u00020H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?H\u0016J\u0017\u0010\u0099\u0001\u001a\u00020H2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?H\u0016J \u0010\u009a\u0001\u001a\u00020H2\u0007\u0010i\u001a\u00030\u009b\u00012\f\u0010O\u001a\b\u0012\u0004\u0012\u00020@0?H\u0016J[\u0010\u009c\u0001\u001a\u00020H21\u0010\u009d\u0001\u001a,\u0012\"\u0012 \u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020V0l¢\u0006\u000f\b\u009e\u0001\u0012\n\b\u009f\u0001\u0012\u0005\b\b( \u0001\u0012\u0004\u0012\u00020H0v2\u0013\u0010¡\u0001\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020H0v2\b\u0010i\u001a\u0004\u0018\u000100H\u0002J\u0011\u0010¢\u0001\u001a\u00020H2\u0006\u0010I\u001a\u00020\u001bH\u0002J\u0012\u0010£\u0001\u001a\u00020H2\u0007\u0010¤\u0001\u001a\u000205H\u0002J\t\u0010¥\u0001\u001a\u00020HH\u0002J$\u0010¦\u0001\u001a\u00020H2\u0007\u0010\u0003\u001a\u00030§\u00012\b\u0010¨\u0001\u001a\u00030©\u00012\u0006\u0010J\u001a\u00020DH\u0002J\"\u0010ª\u0001\u001a\u00020H2\u0007\u0010\u0003\u001a\u00030§\u00012\b\u0010¨\u0001\u001a\u00030«\u00012\u0006\u0010J\u001a\u00020DJ\u0014\u0010¬\u0001\u001a\u00020H2\t\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u001bH\u0002J\u001b\u0010®\u0001\u001a\u00020H2\u0006\u0010[\u001a\u00020\\2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010'J<\u0010¯\u0001\u001a\u00020H2\u0014\u0010\u009d\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008e\u0001\u0012\u0004\u0012\u00020H0v2\u0013\u0010¡\u0001\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020H0v2\u0006\u0010[\u001a\u00020\\H\u0002J\u0011\u0010°\u0001\u001a\u00020H2\b\u0010±\u0001\u001a\u00030²\u0001J\u0011\u0010³\u0001\u001a\u00020H2\b\u0010´\u0001\u001a\u00030µ\u0001J\u0011\u0010¶\u0001\u001a\u00020+2\u0006\u0010i\u001a\u000200H\u0002J&\u0010·\u0001\u001a\u00020H2\u0006\u0010L\u001a\u00020@2\b\u0010¸\u0001\u001a\u00030¹\u00012\t\u0010º\u0001\u001a\u0004\u0018\u00010aH\u0002J\u0007\u0010»\u0001\u001a\u00020HJ$\u0010¼\u0001\u001a\u00020H2\u0007\u0010\u0003\u001a\u00030§\u00012\b\u0010¨\u0001\u001a\u00030«\u00012\u0006\u0010J\u001a\u00020DH\u0002J\u0013\u0010½\u0001\u001a\u00020H2\b\u0010\u008d\u0001\u001a\u00030\u008e\u0001H\u0002J\u001f\u0010¾\u0001\u001a\u00020H2\t\u0010¿\u0001\u001a\u0004\u0018\u0001092\t\u0010À\u0001\u001a\u0004\u0018\u00010\u001bH\u0002R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@FX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010,R\u000e\u0010-\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\u00020+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010,R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R \u00101\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u0002030&02X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R'\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u000209028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b:\u0010;R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020@0?X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010A\u001a\b\u0012\u0004\u0012\u00020B0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020D02X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006Á\u0001"}, d2 = {"Lcom/qonversion/android/sdk/internal/QProductCenterManager;", "Lcom/qonversion/android/sdk/internal/billing/QonversionBillingService$PurchasesListener;", "Lcom/qonversion/android/sdk/internal/provider/UserStateProvider;", "context", "Landroid/app/Application;", "repository", "Lcom/qonversion/android/sdk/internal/repository/QRepository;", "logger", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "purchasesCache", "Lcom/qonversion/android/sdk/internal/storage/PurchasesCache;", "handledPurchasesCache", "Lcom/qonversion/android/sdk/internal/QHandledPurchasesCache;", "launchResultCache", "Lcom/qonversion/android/sdk/internal/storage/LaunchResultCacheWrapper;", "userInfoService", "Lcom/qonversion/android/sdk/internal/services/QUserInfoService;", "identityManager", "Lcom/qonversion/android/sdk/internal/QIdentityManager;", "internalConfig", "Lcom/qonversion/android/sdk/internal/InternalConfig;", "appStateProvider", "Lcom/qonversion/android/sdk/internal/provider/AppStateProvider;", "remoteConfigManager", "Lcom/qonversion/android/sdk/internal/QRemoteConfigManager;", "(Landroid/app/Application;Lcom/qonversion/android/sdk/internal/repository/QRepository;Lcom/qonversion/android/sdk/internal/logger/Logger;Lcom/qonversion/android/sdk/internal/storage/PurchasesCache;Lcom/qonversion/android/sdk/internal/QHandledPurchasesCache;Lcom/qonversion/android/sdk/internal/storage/LaunchResultCacheWrapper;Lcom/qonversion/android/sdk/internal/services/QUserInfoService;Lcom/qonversion/android/sdk/internal/QIdentityManager;Lcom/qonversion/android/sdk/internal/InternalConfig;Lcom/qonversion/android/sdk/internal/provider/AppStateProvider;Lcom/qonversion/android/sdk/internal/QRemoteConfigManager;)V", "advertisingId", "", "<set-?>", "Lcom/qonversion/android/sdk/internal/billing/BillingService;", "billingService", "getBillingService", "()Lcom/qonversion/android/sdk/internal/billing/BillingService;", "setBillingService", "(Lcom/qonversion/android/sdk/internal/billing/BillingService;)V", "converter", "Lcom/qonversion/android/sdk/internal/converter/PurchaseConverter;", "entitlementCallbacks", "", "Lcom/qonversion/android/sdk/listeners/QonversionEntitlementsCallback;", "installDate", "", "isLaunchingFinished", "", "()Z", "isRestoreInProgress", "isUserStable", "launchError", "Lcom/qonversion/android/sdk/dto/QonversionError;", "pendingIdentityCallbacks", "", "Lcom/qonversion/android/sdk/listeners/QonversionUserCallback;", "pendingInitRequestData", "Lcom/qonversion/android/sdk/internal/dto/request/data/InitRequestData;", "pendingPartnersIdentityId", "processingPartnersIdentityId", "processingPurchaseOptions", "Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "getProcessingPurchaseOptions", "()Ljava/util/Map;", "processingPurchaseOptions$delegate", "Lkotlin/Lazy;", "processingPurchases", "", "Lcom/android/billingclient/api/Purchase;", "productsCallbacks", "Lcom/qonversion/android/sdk/listeners/QonversionProductsCallback;", "purchasingCallbacks", "Lcom/qonversion/android/sdk/listeners/QonversionPurchaseCallback;", "restoreCallbacks", "unhandledLogoutAvailable", "addIdentityCallback", "", "identityId", "callback", "calculatePurchasePermissionsLocally", "purchase", "purchaseError", "calculateRestorePermissionsLocally", "purchases", "restoreError", "checkEntitlements", "checkTrialIntroEligibilityForProductIds", "productIds", "Lcom/qonversion/android/sdk/listeners/QonversionEligibilityCallback;", "choosePermissionToSave", "Lcom/qonversion/android/sdk/internal/dto/QPermission;", "existingPermission", "localCreatedPermission", "continueLaunchWithPurchasesInfo", "Lcom/qonversion/android/sdk/listeners/QonversionLaunchCallback;", "requestTrigger", "Lcom/qonversion/android/sdk/internal/api/RequestTrigger;", "createPermission", "id", "purchaseTime", "purchasedProduct", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "executeEntitlementsBlock", "actualError", "executeOfferingCallback", "Lcom/qonversion/android/sdk/listeners/QonversionOfferingsCallback;", "executeProductsBlocks", "loadStoreProductsError", "executeRestoreBlocksOnError", MRAIDPresenter.ERROR, "executeRestoreBlocksOnSuccess", "entitlements", "", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlement;", "failLocallyGrantingPurchasePermissionsWithError", "failLocallyGrantingRestorePermissionsWithError", "fireIdentityError", "fireIdentitySuccess", "fireProductsFailure", "callbacks", "forEachPurchaseCallback", HandleInvocationsFromAdViewer.KEY_ACTION, "Lkotlin/Function1;", "getLaunchCallback", "getNonConsumableStoreIds", "", "getOfferings", "Lcom/qonversion/android/sdk/dto/offerings/QOfferings;", "getUserInfo", "getWrappedPurchasesCallback", "trackingPurchases", "outerCallback", "grantPermissionsAfterFailedPurchaseTracking", "productPermissions", "grantPermissionsAfterFailedRestore", "products", "", "handleCachedPurchases", "handleLogout", "handlePendingPurchases", "handlePendingRequests", "lastError", "handlePurchaseError", "handlePurchases", "handleUserSwitchingOnRestore", "launchResult", "Lcom/qonversion/android/sdk/internal/dto/QLaunchResult;", "identify", "launch", "loadProducts", "loadStoreProductsIfPossible", "logout", "mergeManuallyCreatedPermissions", "newPermissions", "offerings", "onAppForeground", "onPurchasesCanceled", "onPurchasesCompleted", "onPurchasesFailed", "Lcom/qonversion/android/sdk/internal/billing/BillingError;", "preparePermissionsResult", "onSuccess", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "permissions", "onError", "processIdentity", "processInit", "initRequestData", "processPendingInitIfAvailable", "processPurchase", "Landroid/app/Activity;", "purchaseOptions", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternalEnriched;", "purchaseProduct", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternal;", "removePurchaseOptions", InAppPurchaseMetaData.KEY_PRODUCT_ID, "restore", "retryLaunch", "setDeferredPurchasesListener", "listener", "Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "setEntitlementsUpdateListener", "entitlementsUpdateListener", "Lcom/qonversion/android/sdk/listeners/QEntitlementsUpdateListener;", "shouldCalculatePermissionsLocally", "storeFailedPurchaseIfNecessary", "purchaseInfo", "Lcom/qonversion/android/sdk/internal/dto/purchase/Purchase;", "product", "syncPurchases", "tryToPurchase", "updateLaunchResult", "updatePurchaseOptions", "options", "storeProductId", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQProductCenterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QProductCenterManager.kt\ncom/qonversion/android/sdk/internal/QProductCenterManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1218:1\n1168#1,2:1222\n1170#1,4:1225\n1174#1:1230\n1176#1,10:1232\n1168#1,2:1242\n1170#1,4:1245\n1174#1:1250\n1176#1,10:1252\n1#2:1219\n1#2:1229\n1#2:1249\n1#2:1272\n1#2:1329\n1855#3,2:1220\n1855#3:1224\n1856#3:1231\n1855#3:1244\n1856#3:1251\n1603#3,9:1262\n1855#3:1271\n1856#3:1273\n1612#3:1274\n1855#3,2:1293\n1855#3,2:1295\n1855#3:1297\n1194#3,2:1298\n1222#3,4:1300\n1856#3:1304\n1855#3,2:1305\n1855#3,2:1307\n1855#3,2:1309\n1855#3,2:1314\n766#3:1316\n857#3,2:1317\n1603#3,9:1319\n1855#3:1328\n1856#3:1330\n1612#3:1331\n1855#3,2:1332\n1855#3,2:1334\n1855#3,2:1336\n988#4:1275\n1017#4,3:1276\n1020#4,3:1286\n372#5,7:1279\n125#6:1289\n152#6,3:1290\n553#6,3:1311\n*S KotlinDebug\n*F\n+ 1 QProductCenterManager.kt\ncom/qonversion/android/sdk/internal/QProductCenterManager\n*L\n503#1:1222,2\n503#1:1225,4\n503#1:1230\n503#1:1232,10\n510#1:1242,2\n510#1:1245,4\n510#1:1250\n510#1:1252,10\n503#1:1229\n510#1:1249\n620#1:1272\n1163#1:1329\n297#1:1220,2\n503#1:1224\n503#1:1231\n510#1:1244\n510#1:1251\n620#1:1262,9\n620#1:1271\n620#1:1273\n620#1:1274\n697#1:1293,2\n884#1:1295,2\n919#1:1297\n922#1:1298,2\n922#1:1300,4\n919#1:1304\n959#1:1305,2\n974#1:1307,2\n998#1:1309,2\n1058#1:1314,2\n1162#1:1316\n1162#1:1317,2\n1163#1:1319,9\n1163#1:1328\n1163#1:1330\n1163#1:1331\n1169#1:1332,2\n1179#1:1334,2\n1215#1:1336,2\n649#1:1275\n649#1:1276,3\n649#1:1286,3\n649#1:1279,7\n650#1:1289\n650#1:1290,3\n1030#1:1311,3\n*E\n"})
public final class QProductCenterManager implements QonversionBillingService.PurchasesListener, UserStateProvider {

    @Nullable
    private String advertisingId;

    @NotNull
    private final AppStateProvider appStateProvider;
    public volatile BillingService billingService;

    @NotNull
    private final Application context;

    @NotNull
    private PurchaseConverter converter;

    @NotNull
    private List<QonversionEntitlementsCallback> entitlementCallbacks;

    @NotNull
    private final QHandledPurchasesCache handledPurchasesCache;

    @NotNull
    private final QIdentityManager identityManager;
    private long installDate;

    @NotNull
    private final InternalConfig internalConfig;
    private boolean isRestoreInProgress;

    @Nullable
    private QonversionError launchError;

    @NotNull
    private final LaunchResultCacheWrapper launchResultCache;

    @NotNull
    private final Logger logger;

    @NotNull
    private Map<String, List<QonversionUserCallback>> pendingIdentityCallbacks;

    @Nullable
    private InitRequestData pendingInitRequestData;

    @Nullable
    private String pendingPartnersIdentityId;

    @Nullable
    private String processingPartnersIdentityId;

    /* JADX INFO: renamed from: processingPurchaseOptions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy processingPurchaseOptions;

    @NotNull
    private List<? extends Purchase> processingPurchases;

    @NotNull
    private List<QonversionProductsCallback> productsCallbacks;

    @NotNull
    private final PurchasesCache purchasesCache;

    @NotNull
    private Map<String, QonversionPurchaseCallback> purchasingCallbacks;

    @NotNull
    private final QRemoteConfigManager remoteConfigManager;

    @NotNull
    private final QRepository repository;

    @NotNull
    private List<QonversionEntitlementsCallback> restoreCallbacks;
    private boolean unhandledLogoutAvailable;

    @NotNull
    private final QUserInfoService userInfoService;

    public QProductCenterManager(@NotNull Application context, @NotNull QRepository repository, @NotNull Logger logger, @NotNull PurchasesCache purchasesCache, @NotNull QHandledPurchasesCache handledPurchasesCache, @NotNull LaunchResultCacheWrapper launchResultCache, @NotNull QUserInfoService userInfoService, @NotNull QIdentityManager identityManager, @NotNull InternalConfig internalConfig, @NotNull AppStateProvider appStateProvider, @NotNull QRemoteConfigManager remoteConfigManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(purchasesCache, "purchasesCache");
        Intrinsics.checkNotNullParameter(handledPurchasesCache, "handledPurchasesCache");
        Intrinsics.checkNotNullParameter(launchResultCache, "launchResultCache");
        Intrinsics.checkNotNullParameter(userInfoService, "userInfoService");
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        Intrinsics.checkNotNullParameter(internalConfig, "internalConfig");
        Intrinsics.checkNotNullParameter(appStateProvider, "appStateProvider");
        Intrinsics.checkNotNullParameter(remoteConfigManager, "remoteConfigManager");
        this.context = context;
        this.repository = repository;
        this.logger = logger;
        this.purchasesCache = purchasesCache;
        this.handledPurchasesCache = handledPurchasesCache;
        this.launchResultCache = launchResultCache;
        this.userInfoService = userInfoService;
        this.identityManager = identityManager;
        this.internalConfig = internalConfig;
        this.appStateProvider = appStateProvider;
        this.remoteConfigManager = remoteConfigManager;
        this.productsCallbacks = new ArrayList();
        this.entitlementCallbacks = new ArrayList();
        this.purchasingCallbacks = new LinkedHashMap();
        this.restoreCallbacks = new ArrayList();
        this.pendingIdentityCallbacks = new LinkedHashMap();
        this.processingPurchases = CollectionsKt.emptyList();
        this.converter = new GooglePurchaseConverter();
        this.processingPurchaseOptions = LazyKt.lazy(new Function0<Map<String, QPurchaseOptions>>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$processingPurchaseOptions$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Map<String, QPurchaseOptions> invoke() {
                return MapsKt.toMutableMap(this.this$0.purchasesCache.loadProcessingPurchasesOptions());
            }
        });
        this.installDate = ExtensionsKt.milliSecondsToSeconds((Build.VERSION.SDK_INT >= 33 ? com.google.android.recaptcha.internal.d.a(context.getPackageManager(), context.getPackageName(), com.google.android.recaptcha.internal.c.a(128L)) : context.getPackageManager().getPackageInfo(context.getPackageName(), Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE)).firstInstallTime);
    }

    private final void addIdentityCallback(String identityId, QonversionUserCallback callback) {
        if (callback == null) {
            return;
        }
        List<QonversionUserCallback> arrayList = this.pendingIdentityCallbacks.get(identityId);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(callback);
        this.pendingIdentityCallbacks.put(identityId, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculatePurchasePermissionsLocally(Purchase purchase, QonversionPurchaseCallback callback, QonversionError purchaseError) {
        Object next;
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts == null) {
            QonversionError qonversionError = this.launchError;
            if (qonversionError == null) {
                qonversionError = new QonversionError(QonversionErrorCode.LaunchError, null, null, 6, null);
            }
            failLocallyGrantingPurchasePermissionsWithError(callback, qonversionError);
            return;
        }
        Map<String, List<String>> productPermissions = this.launchResultCache.getProductPermissions();
        if (productPermissions == null) {
            failLocallyGrantingPurchasePermissionsWithError(callback, purchaseError);
            return;
        }
        Iterator<T> it = actualProducts.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((QProduct) next).getStoreId(), com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase)));
        QProduct qProduct = (QProduct) next;
        if (qProduct == null) {
            failLocallyGrantingPurchasePermissionsWithError(callback, purchaseError);
            return;
        }
        QPurchaseResult qPurchaseResultSuccessFromFallback = QPurchaseResult.INSTANCE.successFromFallback(ExtensionsKt.toEntitlementsMap(grantPermissionsAfterFailedPurchaseTracking(purchase, qProduct, productPermissions)), purchase);
        if (callback != null) {
            callback.onResult(qPurchaseResultSuccessFromFallback);
            return;
        }
        QDeferredPurchasesListener deferredPurchasesListener = this.internalConfig.getDeferredPurchasesListener();
        if (deferredPurchasesListener != null) {
            deferredPurchasesListener.deferredPurchaseCompleted(qPurchaseResultSuccessFromFallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calculateRestorePermissionsLocally(List<? extends Purchase> purchases, QonversionError restoreError) {
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts == null) {
            QonversionError qonversionError = this.launchError;
            if (qonversionError == null) {
                qonversionError = new QonversionError(QonversionErrorCode.LaunchError, null, null, 6, null);
            }
            failLocallyGrantingRestorePermissionsWithError(qonversionError);
            return;
        }
        Map<String, List<String>> productPermissions = this.launchResultCache.getProductPermissions();
        if (productPermissions == null) {
            failLocallyGrantingRestorePermissionsWithError(restoreError);
        } else {
            executeRestoreBlocksOnSuccess(ExtensionsKt.toEntitlementsMap(grantPermissionsAfterFailedRestore(purchases, actualProducts.values(), productPermissions)));
        }
    }

    private final QPermission choosePermissionToSave(QPermission existingPermission, QPermission localCreatedPermission) {
        if (existingPermission == null) {
            return localCreatedPermission;
        }
        Date expirationDate = localCreatedPermission.getExpirationDate();
        long time = LongCompanionObject.MAX_VALUE;
        long time2 = expirationDate != null ? expirationDate.getTime() : Long.MAX_VALUE;
        Date expirationDate2 = existingPermission.getExpirationDate();
        if (expirationDate2 != null) {
            time = expirationDate2.getTime();
        }
        return (!existingPermission.isActive() || ((time2 > time ? 1 : (time2 == time ? 0 : -1)) > 0)) ? localCreatedPermission : existingPermission;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void continueLaunchWithPurchasesInfo(final QonversionLaunchCallback callback, final RequestTrigger requestTrigger) {
        getBillingService().queryPurchases(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.continueLaunchWithPurchasesInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillingError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                QProductCenterManager.continueLaunchWithPurchasesInfo$processInitDefault(QProductCenterManager.this, callback, requestTrigger);
            }
        }, new Function1<List<? extends Purchase>, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.continueLaunchWithPurchasesInfo.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Purchase> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull List<? extends Purchase> purchases) {
                Intrinsics.checkNotNullParameter(purchases, "purchases");
                if (purchases.isEmpty()) {
                    QProductCenterManager.continueLaunchWithPurchasesInfo$processInitDefault(QProductCenterManager.this, callback, requestTrigger);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : purchases) {
                    if (((Purchase) obj).getPurchaseState() == 1) {
                        arrayList.add(obj);
                    }
                }
                QProductCenterManager.this.processingPurchases = arrayList;
                QProductCenterManager.this.processInit(new InitRequestData(QProductCenterManager.this.installDate, QProductCenterManager.this.advertisingId, QProductCenterManager.this.converter.convertPurchases(arrayList, QProductCenterManager.this.getProcessingPurchaseOptions()), QProductCenterManager.this.getWrappedPurchasesCallback(arrayList, callback), requestTrigger));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void continueLaunchWithPurchasesInfo$processInitDefault(QProductCenterManager qProductCenterManager, QonversionLaunchCallback qonversionLaunchCallback, RequestTrigger requestTrigger) {
        qProductCenterManager.processInit(new InitRequestData(qProductCenterManager.installDate, qProductCenterManager.advertisingId, null, qonversionLaunchCallback, requestTrigger));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QPermission createPermission(String id, long purchaseTime, QProduct purchasedProduct) {
        Integer numValueOf = purchasedProduct.getType() == QProductType.InApp ? null : Integer.valueOf(Math.min(this.internalConfig.getCacheConfig().getEntitlementsCacheLifetime().getDays(), QEntitlementsCacheLifetime.Year.getDays()));
        Date date = numValueOf != null ? new Date(UtilsKt.getDaysToMs(numValueOf.intValue()) + purchaseTime) : null;
        if (date == null || new Date().compareTo(date) < 0) {
            return new QPermission(id, purchasedProduct.getQonversionId(), QProductRenewState.Unknown, new Date(purchaseTime), date, QEntitlementSource.PlayStore, 1, 0, null, null, null, null, QEntitlementGrantType.Purchase, null, null, 16384, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void executeEntitlementsBlock(QonversionError actualError) {
        if (this.entitlementCallbacks.isEmpty()) {
            return;
        }
        final List list = CollectionsKt.toList(this.entitlementCallbacks);
        this.entitlementCallbacks.clear();
        preparePermissionsResult(new Function1<Map<String, ? extends QPermission>, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.executeEntitlementsBlock.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends QPermission> map) {
                invoke2((Map<String, QPermission>) map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Map<String, QPermission> permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                for (QonversionEntitlementsCallback qonversionEntitlementsCallback : list) {
                    if (qonversionEntitlementsCallback != null) {
                        qonversionEntitlementsCallback.onSuccess(ExtensionsKt.toEntitlementsMap(permissions));
                    }
                }
            }
        }, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.executeEntitlementsBlock.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                for (QonversionEntitlementsCallback qonversionEntitlementsCallback : list) {
                    if (qonversionEntitlementsCallback != null) {
                        qonversionEntitlementsCallback.onError(error);
                    }
                }
            }
        }, actualError);
    }

    public static /* synthetic */ void executeEntitlementsBlock$default(QProductCenterManager qProductCenterManager, QonversionError qonversionError, int i, Object obj) {
        if ((i & 1) != 0) {
            qonversionError = null;
        }
        qProductCenterManager.executeEntitlementsBlock(qonversionError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeOfferingCallback(QonversionOfferingsCallback callback) {
        QOfferings offerings = getOfferings();
        if (offerings == null) {
            QonversionError qonversionError = this.launchError;
            if (qonversionError == null) {
                qonversionError = new QonversionError(QonversionErrorCode.OfferingsNotFound, null, null, 6, null);
            }
            callback.onError(qonversionError);
            return;
        }
        Iterator<T> it = offerings.getAvailableOfferings().iterator();
        while (it.hasNext()) {
            getBillingService().enrichStoreData(((QOffering) it.next()).getProducts());
        }
        callback.onSuccess(offerings);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void executeProductsBlocks(QonversionError loadStoreProductsError) {
        if (this.productsCallbacks.isEmpty()) {
            return;
        }
        List<? extends QonversionProductsCallback> list = CollectionsKt.toList(this.productsCallbacks);
        this.productsCallbacks.clear();
        if (loadStoreProductsError != null) {
            fireProductsFailure(list, loadStoreProductsError);
            return;
        }
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts == null) {
            QonversionError qonversionError = this.launchError;
            if (qonversionError == null) {
                qonversionError = new QonversionError(QonversionErrorCode.LaunchError, null, null, 6, null);
            }
            fireProductsFailure(list, qonversionError);
            return;
        }
        List<QProduct> list2 = CollectionsKt.toList(actualProducts.values());
        getBillingService().enrichStoreData(list2);
        for (QonversionProductsCallback qonversionProductsCallback : list) {
            if (qonversionProductsCallback != null) {
                List<QProduct> list3 = list2;
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list3, 10)), 16));
                for (Object obj : list3) {
                    linkedHashMap.put(((QProduct) obj).getQonversionId(), obj);
                }
                qonversionProductsCallback.onSuccess(linkedHashMap);
            }
        }
    }

    public static /* synthetic */ void executeProductsBlocks$default(QProductCenterManager qProductCenterManager, QonversionError qonversionError, int i, Object obj) {
        if ((i & 1) != 0) {
            qonversionError = null;
        }
        qProductCenterManager.executeProductsBlocks(qonversionError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRestoreBlocksOnError(QonversionError error) {
        List<QonversionEntitlementsCallback> list = CollectionsKt.toList(this.restoreCallbacks);
        this.restoreCallbacks.clear();
        this.isRestoreInProgress = false;
        for (QonversionEntitlementsCallback qonversionEntitlementsCallback : list) {
            if (qonversionEntitlementsCallback != null) {
                qonversionEntitlementsCallback.onError(error);
            }
        }
        handlePendingRequests(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executeRestoreBlocksOnSuccess(Map<String, QEntitlement> entitlements) {
        List<QonversionEntitlementsCallback> list = CollectionsKt.toList(this.restoreCallbacks);
        this.restoreCallbacks.clear();
        this.isRestoreInProgress = false;
        for (QonversionEntitlementsCallback qonversionEntitlementsCallback : list) {
            if (qonversionEntitlementsCallback != null) {
                qonversionEntitlementsCallback.onSuccess(entitlements);
            }
        }
        handlePendingRequests$default(this, null, 1, null);
    }

    private final void failLocallyGrantingPurchasePermissionsWithError(QonversionPurchaseCallback callback, QonversionError error) {
        this.launchResultCache.clearPermissionsCache();
        if (callback != null) {
            callback.onResult(QPurchaseResult.INSTANCE.error(error));
        }
    }

    private final void failLocallyGrantingRestorePermissionsWithError(QonversionError error) {
        this.launchResultCache.clearPermissionsCache();
        executeRestoreBlocksOnError(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireIdentityError(String identityId, QonversionError error) {
        List<QonversionUserCallback> list = this.pendingIdentityCallbacks.get(identityId);
        if (list == null) {
            return;
        }
        this.pendingIdentityCallbacks.put(identityId, new ArrayList());
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((QonversionUserCallback) it.next()).onError(error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fireIdentitySuccess(String identityId) {
        final List<QonversionUserCallback> list = this.pendingIdentityCallbacks.get(identityId);
        if (list == null) {
            return;
        }
        this.pendingIdentityCallbacks.put(identityId, new ArrayList());
        getUserInfo(new QonversionUserCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.fireIdentitySuccess.1
            @Override // com.qonversion.android.sdk.listeners.QonversionUserCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((QonversionUserCallback) it.next()).onError(error);
                }
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionUserCallback
            public void onSuccess(@NotNull QUser user) {
                Intrinsics.checkNotNullParameter(user, "user");
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    ((QonversionUserCallback) it.next()).onSuccess(user);
                }
            }
        });
    }

    private final void fireProductsFailure(List<? extends QonversionProductsCallback> callbacks, QonversionError error) {
        for (QonversionProductsCallback qonversionProductsCallback : callbacks) {
            if (qonversionProductsCallback != null) {
                qonversionProductsCallback.onError(error);
            }
        }
    }

    private final void forEachPurchaseCallback(List<? extends Purchase> purchases, Function1<? super QonversionPurchaseCallback, Unit> action) {
        if (purchases.isEmpty()) {
            Map map = MapsKt.toMap(this.purchasingCallbacks);
            this.purchasingCallbacks.clear();
            for (QonversionPurchaseCallback qonversionPurchaseCallback : map.values()) {
                if (qonversionPurchaseCallback != null) {
                    action.invoke(qonversionPurchaseCallback);
                }
            }
            return;
        }
        for (Purchase purchase : purchases) {
            QonversionPurchaseCallback qonversionPurchaseCallback2 = this.purchasingCallbacks.get(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            Map<String, QonversionPurchaseCallback> map2 = this.purchasingCallbacks;
            TypeIntrinsics.asMutableMap(map2).remove(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            if (qonversionPurchaseCallback2 != null) {
                action.invoke(qonversionPurchaseCallback2);
            }
        }
    }

    private final QonversionLaunchCallback getLaunchCallback(final QonversionLaunchCallback callback) {
        return new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.getLaunchCallback.1
            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QProductCenterManager.this.launchError = error;
                QProductCenterManager.this.handlePendingRequests(error);
                QProductCenterManager.this.loadStoreProductsIfPossible();
                QonversionLaunchCallback qonversionLaunchCallback = callback;
                if (qonversionLaunchCallback != null) {
                    qonversionLaunchCallback.onError(error);
                }
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onSuccess(@NotNull QLaunchResult launchResult) {
                Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                QProductCenterManager.this.updateLaunchResult(launchResult);
                QProductCenterManager.this.launchError = null;
                QProductCenterManager.handlePendingRequests$default(QProductCenterManager.this, null, 1, null);
                QProductCenterManager.this.loadStoreProductsIfPossible();
                if (!QProductCenterManager.this.processingPurchases.isEmpty()) {
                    QProductCenterManager.this.handledPurchasesCache.saveHandledPurchases(QProductCenterManager.this.processingPurchases);
                    BillingService billingService = QProductCenterManager.this.getBillingService();
                    List<? extends Purchase> list = CollectionsKt.toList(QProductCenterManager.this.processingPurchases);
                    Set<String> nonConsumableStoreIds = QProductCenterManager.this.getNonConsumableStoreIds();
                    if (nonConsumableStoreIds == null) {
                        nonConsumableStoreIds = SetsKt.emptySet();
                    }
                    billingService.consumePurchases(list, nonConsumableStoreIds);
                    QProductCenterManager.this.processingPurchases = CollectionsKt.emptyList();
                }
                QProductCenterManager.this.handleCachedPurchases();
                QonversionLaunchCallback qonversionLaunchCallback = callback;
                if (qonversionLaunchCallback != null) {
                    qonversionLaunchCallback.onSuccess(launchResult);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> getNonConsumableStoreIds() {
        Collection<QProduct> collectionValues;
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts == null || (collectionValues = actualProducts.values()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((QProduct) obj).isNonConsumable$sdk_release()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String storeId = ((QProduct) it.next()).getStoreId();
            if (storeId != null) {
                arrayList2.add(storeId);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }

    private final QOfferings getOfferings() {
        return this.launchResultCache.getActualOfferings();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, QPurchaseOptions> getProcessingPurchaseOptions() {
        return (Map) this.processingPurchaseOptions.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final QonversionLaunchCallback getWrappedPurchasesCallback(final List<? extends Purchase> trackingPurchases, final QonversionLaunchCallback outerCallback) {
        return new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.getWrappedPurchasesCallback.1
            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                outerCallback.onError(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onSuccess(@NotNull QLaunchResult launchResult) {
                Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                QProductCenterManager.this.handledPurchasesCache.saveHandledPurchases(trackingPurchases);
                List<Purchase> list = trackingPurchases;
                QProductCenterManager qProductCenterManager = QProductCenterManager.this;
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    qProductCenterManager.removePurchaseOptions(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId((Purchase) it.next()));
                }
                outerCallback.onSuccess(launchResult);
            }
        };
    }

    private final Map<String, QPermission> grantPermissionsAfterFailedPurchaseTracking(Purchase purchase, QProduct purchasedProduct, Map<String, ? extends List<String>> productPermissions) {
        List<QPermission> listEmptyList;
        List<String> list = productPermissions.get(purchasedProduct.getQonversionId());
        if (list != null) {
            listEmptyList = new ArrayList<>();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                QPermission qPermissionCreatePermission = createPermission((String) it.next(), purchase.getPurchaseTime(), purchasedProduct);
                if (qPermissionCreatePermission != null) {
                    listEmptyList.add(qPermissionCreatePermission);
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return mergeManuallyCreatedPermissions(listEmptyList);
    }

    private final Map<String, QPermission> grantPermissionsAfterFailedRestore(List<? extends Purchase> purchases, final Collection<QProduct> products, final Map<String, ? extends List<String>> productPermissions) {
        Sequence sequenceFilterNotNull = SequencesKt.filterNotNull(SequencesKt.flatMapIterable(CollectionsKt.asSequence(purchases), new Function1<Purchase, List<? extends QPermission>>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$grantPermissionsAfterFailedRestore$newPermissions$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<QPermission> invoke(@NotNull Purchase purchase) {
                Intrinsics.checkNotNullParameter(purchase, "purchase");
                Collection<QProduct> collection = products;
                ArrayList<QProduct> arrayList = new ArrayList();
                for (Object obj : collection) {
                    if (Intrinsics.areEqual(((QProduct) obj).getStoreId(), com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase))) {
                        arrayList.add(obj);
                    }
                }
                Map<String, List<String>> map = productPermissions;
                QProductCenterManager qProductCenterManager = this;
                ArrayList arrayList2 = new ArrayList();
                for (QProduct qProduct : arrayList) {
                    List<String> listEmptyList = map.get(qProduct.getQonversionId());
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    List<String> list = listEmptyList;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(qProductCenterManager.createPermission((String) it.next(), purchase.getPurchaseTime(), qProduct));
                    }
                    CollectionsKt.addAll(arrayList2, arrayList3);
                }
                return arrayList2;
            }
        }));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceFilterNotNull) {
            String permissionId = ((QPermission) obj).getPermissionId();
            Object arrayList = linkedHashMap.get(permissionId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(permissionId, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add((QPermission) CollectionsKt.first((List) ((Map.Entry) it.next()).getValue()));
        }
        return mergeManuallyCreatedPermissions(CollectionsKt.toList(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCachedPurchases() {
        for (final com.qonversion.android.sdk.internal.dto.purchase.Purchase purchase : this.purchasesCache.loadPurchases()) {
            this.repository.purchase(this.installDate, purchase, null, RequestTrigger.Init, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$handleCachedPurchases$1$1
                @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                public void onError(@NotNull QonversionError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                public void onSuccess(@NotNull QLaunchResult launchResult) {
                    Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                    this.this$0.updateLaunchResult(launchResult);
                    this.this$0.purchasesCache.clearPurchase(purchase);
                }
            });
        }
    }

    private final void handleLogout() {
        this.unhandledLogoutAvailable = false;
        launch$default(this, RequestTrigger.Logout, null, 2, null);
    }

    private final void handlePendingPurchases() {
        if (isLaunchingFinished()) {
            getBillingService().queryPurchases(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.handlePendingPurchases.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingError it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                    invoke2(billingError);
                    return Unit.INSTANCE;
                }
            }, new Function1<List<? extends Purchase>, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.handlePendingPurchases.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends Purchase> list) {
                    invoke2(list);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull List<? extends Purchase> purchases) {
                    Intrinsics.checkNotNullParameter(purchases, "purchases");
                    QProductCenterManager.this.handlePurchases(purchases, RequestTrigger.Background);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePendingRequests(QonversionError lastError) {
        if (isLaunchingFinished() && !this.isRestoreInProgress && this.processingPartnersIdentityId == null) {
            String str = this.pendingPartnersIdentityId;
            if (str != null && str.length() != 0) {
                identify$default(this, str, null, 2, null);
            } else if (this.unhandledLogoutAvailable) {
                handleLogout();
            } else {
                executeEntitlementsBlock(lastError);
                this.remoteConfigManager.handlePendingRequests();
            }
        }
    }

    public static /* synthetic */ void handlePendingRequests$default(QProductCenterManager qProductCenterManager, QonversionError qonversionError, int i, Object obj) {
        if ((i & 1) != 0) {
            qonversionError = null;
        }
        qProductCenterManager.handlePendingRequests(qonversionError);
    }

    private final void handlePurchaseError(QonversionError error, QonversionPurchaseCallback callback) {
        callback.onResult(QPurchaseResult.INSTANCE.error(error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePurchases(List<? extends Purchase> purchases, RequestTrigger requestTrigger) {
        final QProduct qProduct;
        Collection<QProduct> collectionValues;
        Object next;
        final Set<String> nonConsumableStoreIds = getNonConsumableStoreIds();
        if (nonConsumableStoreIds != null) {
            getBillingService().consumePurchases(purchases, nonConsumableStoreIds);
        }
        for (final Purchase purchase : purchases) {
            final QonversionPurchaseCallback qonversionPurchaseCallback = this.purchasingCallbacks.get(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            TypeIntrinsics.asMutableMap(this.purchasingCallbacks).remove(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            int purchaseState = purchase.getPurchaseState();
            if (purchaseState == 0) {
                QonversionError qonversionError = new QonversionError(QonversionErrorCode.PurchaseUnspecified, null, null, 6, null);
                if (qonversionPurchaseCallback != null) {
                    qonversionPurchaseCallback.onResult(QPurchaseResult.INSTANCE.error(qonversionError));
                }
            } else if (purchaseState != 2) {
                if (this.handledPurchasesCache.shouldHandlePurchase(purchase)) {
                    Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
                    if (actualProducts == null || (collectionValues = actualProducts.values()) == null) {
                        qProduct = null;
                    } else {
                        Iterator<T> it = collectionValues.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Intrinsics.areEqual(((QProduct) next).getStoreId(), com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase)));
                        qProduct = (QProduct) next;
                    }
                    final com.qonversion.android.sdk.internal.dto.purchase.Purchase purchaseConvertPurchase = this.converter.convertPurchase(purchase, getProcessingPurchaseOptions().get(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase)));
                    this.repository.purchase(this.installDate, purchaseConvertPurchase, qProduct != null ? qProduct.getQonversionId() : null, requestTrigger, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$handlePurchases$1$1
                        @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                        public void onError(@NotNull QonversionError error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            this.this$0.storeFailedPurchaseIfNecessary(purchase, purchaseConvertPurchase, qProduct);
                            QProductCenterManager qProductCenterManager = this.this$0;
                            QProduct qProduct2 = qProduct;
                            qProductCenterManager.removePurchaseOptions(qProduct2 != null ? qProduct2.getStoreId() : null);
                            if (this.this$0.shouldCalculatePermissionsLocally(error)) {
                                this.this$0.calculatePurchasePermissionsLocally(purchase, qonversionPurchaseCallback, error);
                                return;
                            }
                            QonversionPurchaseCallback qonversionPurchaseCallback2 = qonversionPurchaseCallback;
                            if (qonversionPurchaseCallback2 != null) {
                                qonversionPurchaseCallback2.onResult(QPurchaseResult.INSTANCE.error(error));
                            }
                        }

                        @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                        public void onSuccess(@NotNull QLaunchResult launchResult) {
                            Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                            this.this$0.updateLaunchResult(launchResult);
                            if (nonConsumableStoreIds == null) {
                                BillingService billingService = this.this$0.getBillingService();
                                List<? extends Purchase> listListOf = CollectionsKt.listOf(purchase);
                                Set<String> nonConsumableStoreIds2 = this.this$0.getNonConsumableStoreIds();
                                if (nonConsumableStoreIds2 == null) {
                                    nonConsumableStoreIds2 = SetsKt.emptySet();
                                }
                                billingService.consumePurchases(listListOf, nonConsumableStoreIds2);
                            }
                            Map<String, QEntitlement> entitlementsMap = ExtensionsKt.toEntitlementsMap(launchResult.getPermissions$sdk_release());
                            QProductCenterManager qProductCenterManager = this.this$0;
                            QProduct qProduct2 = qProduct;
                            qProductCenterManager.removePurchaseOptions(qProduct2 != null ? qProduct2.getStoreId() : null);
                            QonversionPurchaseCallback qonversionPurchaseCallback2 = qonversionPurchaseCallback;
                            if (qonversionPurchaseCallback2 == null) {
                                QPurchaseResult qPurchaseResultSuccess = QPurchaseResult.INSTANCE.success(entitlementsMap, purchase);
                                QDeferredPurchasesListener deferredPurchasesListener = this.this$0.internalConfig.getDeferredPurchasesListener();
                                if (deferredPurchasesListener != null) {
                                    deferredPurchasesListener.deferredPurchaseCompleted(qPurchaseResultSuccess);
                                }
                            } else {
                                qonversionPurchaseCallback2.onResult(QPurchaseResult.INSTANCE.success(entitlementsMap, purchase));
                            }
                            this.this$0.handledPurchasesCache.saveHandledPurchase(purchase);
                        }
                    });
                }
            } else if (qonversionPurchaseCallback != null) {
                qonversionPurchaseCallback.onResult(QPurchaseResult.INSTANCE.pending());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleUserSwitchingOnRestore(QLaunchResult launchResult) {
        String strObtainUserId = this.userInfoService.obtainUserId();
        String uid = launchResult.getUid();
        if (uid.length() == 0 || Intrinsics.areEqual(uid, strObtainUserId)) {
            return;
        }
        this.logger.debug("restore() -> User switch detected. Switching from " + strObtainUserId + " to " + uid);
        this.userInfoService.storeQonversionUserId(uid);
        this.internalConfig.setUid(uid);
        this.remoteConfigManager.onUserUpdate();
        this.launchResultCache.clearPermissionsCache();
    }

    public static /* synthetic */ void identify$default(QProductCenterManager qProductCenterManager, String str, QonversionUserCallback qonversionUserCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            qonversionUserCallback = null;
        }
        qProductCenterManager.identify(str, qonversionUserCallback);
    }

    private final boolean isLaunchingFinished() {
        return (this.launchError == null && this.launchResultCache.getSessionLaunchResult() == null) ? false : true;
    }

    public static /* synthetic */ void launch$default(QProductCenterManager qProductCenterManager, RequestTrigger requestTrigger, QonversionLaunchCallback qonversionLaunchCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            qonversionLaunchCallback = null;
        }
        qProductCenterManager.launch(requestTrigger, qonversionLaunchCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadStoreProductsIfPossible() {
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts != null) {
            getBillingService().enrichStoreDataAsync(CollectionsKt.toList(actualProducts.values()), new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.loadStoreProductsIfPossible.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                    invoke2(billingError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    QProductCenterManager.this.executeProductsBlocks(ErrorsKt.toQonversionError(error));
                }
            }, new Function1<List<? extends QProduct>, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.loadStoreProductsIfPossible.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends QProduct> list) {
                    invoke2((List<QProduct>) list);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull List<QProduct> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    QProductCenterManager.executeProductsBlocks$default(QProductCenterManager.this, null, 1, null);
                }
            });
            return;
        }
        QonversionError qonversionError = this.launchError;
        if (qonversionError == null) {
            qonversionError = new QonversionError(QonversionErrorCode.LaunchError, null, null, 6, null);
        }
        executeProductsBlocks(qonversionError);
    }

    private final Map<String, QPermission> mergeManuallyCreatedPermissions(List<QPermission> newPermissions) {
        Map<String, QPermission> actualPermissions = this.launchResultCache.getActualPermissions();
        if (actualPermissions == null) {
            actualPermissions = MapsKt.emptyMap();
        }
        Map<String, QPermission> mutableMap = MapsKt.toMutableMap(actualPermissions);
        for (QPermission qPermission : newPermissions) {
            String permissionId = qPermission.getPermissionId();
            mutableMap.put(permissionId, choosePermissionToSave(mutableMap.get(permissionId), qPermission));
        }
        this.launchResultCache.updatePermissions(mutableMap);
        return mutableMap;
    }

    private final void preparePermissionsResult(Function1<? super Map<String, QPermission>, Unit> onSuccess, Function1<? super QonversionError, Unit> onError, QonversionError error) {
        Map<String, QPermission> actualPermissions = this.launchResultCache.getActualPermissions();
        if (actualPermissions == null) {
            actualPermissions = MapsKt.emptyMap();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        if (!actualPermissions.isEmpty()) {
            for (Map.Entry<String, QPermission> entry : actualPermissions.entrySet()) {
                Date expirationDate = entry.getValue().getExpirationDate();
                long time = expirationDate != null ? expirationDate.getTime() : LongCompanionObject.MAX_VALUE;
                if (entry.getValue().isActive() && time < jCurrentTimeMillis) {
                    z = false;
                    break;
                }
            }
        }
        if ((error == null || UtilsKt.getShouldFireFallback(error)) && z) {
            onSuccess.invoke(actualPermissions);
        } else if (error != null) {
            onError.invoke(error);
        } else {
            preparePermissionsResult$actualizePermissions(this, onSuccess, onError);
        }
    }

    private static final void preparePermissionsResult$actualizePermissions(final QProductCenterManager qProductCenterManager, final Function1<? super Map<String, QPermission>, Unit> function1, final Function1<? super QonversionError, Unit> function2) {
        qProductCenterManager.retryLaunch(new Function1<QLaunchResult, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$preparePermissionsResult$actualizePermissions$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QLaunchResult qLaunchResult) {
                invoke2(qLaunchResult);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QLaunchResult launchResult) {
                Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                function1.invoke(launchResult.getPermissions$sdk_release());
                qProductCenterManager.unhandledLogoutAvailable = false;
            }
        }, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$preparePermissionsResult$actualizePermissions$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                invoke2(qonversionError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull QonversionError error) {
                Unit unit;
                Intrinsics.checkNotNullParameter(error, "error");
                Map<String, QPermission> actualPermissions = this.this$0.launchResultCache.getActualPermissions();
                if (actualPermissions != null) {
                    function1.invoke(actualPermissions);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    function2.invoke(error);
                }
            }
        }, RequestTrigger.ActualizePermissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processIdentity(final String identityId) {
        final String strObtainUserId = this.userInfoService.obtainUserId();
        this.identityManager.identify(identityId, new IdentityManagerCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.processIdentity.1
            @Override // com.qonversion.android.sdk.internal.IdentityManagerCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                QProductCenterManager.this.processingPartnersIdentityId = null;
                QProductCenterManager.this.executeEntitlementsBlock(error);
                QProductCenterManager.this.remoteConfigManager.userChangingRequestFailedWithError(error);
                QProductCenterManager.this.fireIdentityError(identityId, error);
            }

            @Override // com.qonversion.android.sdk.internal.IdentityManagerCallback
            public void onSuccess(@NotNull String qonversionUid) {
                Intrinsics.checkNotNullParameter(qonversionUid, "qonversionUid");
                QProductCenterManager.this.pendingPartnersIdentityId = null;
                QProductCenterManager.this.processingPartnersIdentityId = null;
                if (Intrinsics.areEqual(strObtainUserId, qonversionUid)) {
                    QProductCenterManager.this.remoteConfigManager.invalidateRemoteConfigsCache();
                    QProductCenterManager.handlePendingRequests$default(QProductCenterManager.this, null, 1, null);
                    QProductCenterManager.this.fireIdentitySuccess(identityId);
                    return;
                }
                QProductCenterManager.this.internalConfig.setUid(qonversionUid);
                QProductCenterManager.this.remoteConfigManager.onUserUpdate();
                QProductCenterManager.this.launchResultCache.clearPermissionsCache();
                final QProductCenterManager qProductCenterManager = QProductCenterManager.this;
                RequestTrigger requestTrigger = RequestTrigger.Identify;
                final String str = identityId;
                qProductCenterManager.launch(requestTrigger, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$processIdentity$1$onSuccess$1
                    @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                    public void onError(@NotNull QonversionError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        qProductCenterManager.fireIdentityError(str, error);
                    }

                    @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                    public void onSuccess(@NotNull QLaunchResult launchResult) {
                        Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                        qProductCenterManager.fireIdentitySuccess(str);
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processInit(InitRequestData initRequestData) {
        if (this.appStateProvider.getAppState().isBackground()) {
            this.pendingInitRequestData = initRequestData;
        } else {
            this.repository.init(initRequestData);
        }
    }

    private final void processPendingInitIfAvailable() {
        InitRequestData initRequestData = this.pendingInitRequestData;
        if (initRequestData != null) {
            processInit(initRequestData);
            this.pendingInitRequestData = null;
        }
    }

    private final void processPurchase(Activity context, PurchaseOptionsInternalEnriched purchaseOptions, QonversionPurchaseCallback callback) {
        if (purchaseOptions.getProduct().getStoreId() == null) {
            handlePurchaseError(new QonversionError(QonversionErrorCode.ProductNotFound, null, null, 6, null), callback);
            return;
        }
        if (this.purchasingCallbacks.get(purchaseOptions.getProduct().getStoreId()) == null) {
            this.purchasingCallbacks.put(purchaseOptions.getProduct().getStoreId(), callback);
            updatePurchaseOptions(purchaseOptions.getOptions(), purchaseOptions.getProduct().getStoreId());
            getBillingService().purchase(context, purchaseOptions);
            return;
        }
        this.logger.release("purchaseProduct() -> Purchase of the product " + purchaseOptions.getProduct().getQonversionId() + " is already in progress. This call will be ignored");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void purchaseProduct$tryToPurchase(QProductCenterManager qProductCenterManager, Activity activity, PurchaseOptionsInternal purchaseOptionsInternal, QonversionPurchaseCallback qonversionPurchaseCallback) {
        qProductCenterManager.tryToPurchase(activity, purchaseOptionsInternal, qonversionPurchaseCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removePurchaseOptions(String productId) {
        updatePurchaseOptions(null, productId);
    }

    public static /* synthetic */ void restore$default(QProductCenterManager qProductCenterManager, RequestTrigger requestTrigger, QonversionEntitlementsCallback qonversionEntitlementsCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            qonversionEntitlementsCallback = null;
        }
        qProductCenterManager.restore(requestTrigger, qonversionEntitlementsCallback);
    }

    private final void retryLaunch(final Function1<? super QLaunchResult, Unit> onSuccess, final Function1<? super QonversionError, Unit> onError, RequestTrigger requestTrigger) {
        launch(requestTrigger, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.retryLaunch.1
            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                onError.invoke(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onSuccess(@NotNull QLaunchResult launchResult) {
                Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                onSuccess.invoke(launchResult);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldCalculatePermissionsLocally(QonversionError error) {
        if (!this.internalConfig.isAnalyticsMode()) {
            if (error.getCode() == QonversionErrorCode.NetworkConnectionFailed) {
                return true;
            }
            Integer httpCode$sdk_release = error.getHttpCode$sdk_release();
            if (httpCode$sdk_release != null && ExtensionsKt.isInternalServerError(httpCode$sdk_release.intValue())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storeFailedPurchaseIfNecessary(Purchase purchase, final com.qonversion.android.sdk.internal.dto.purchase.Purchase purchaseInfo, QProduct product) {
        Unit unit;
        QProductStoreDetails storeDetails;
        if (product != null && (storeDetails = product.getStoreDetails()) != null && storeDetails.getIsInApp()) {
            storeFailedPurchaseIfNecessary$storePurchase(this, purchaseInfo);
            return;
        }
        String productId = com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase);
        if (productId != null) {
            getBillingService().getStoreProductType(productId, new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$storeFailedPurchaseIfNecessary$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                    invoke2(billingError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingError it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    QProductCenterManager.storeFailedPurchaseIfNecessary$storePurchase(this.this$0, purchaseInfo);
                }
            }, new Function1<QStoreProductType, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$storeFailedPurchaseIfNecessary$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(QStoreProductType qStoreProductType) {
                    invoke2(qStoreProductType);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull QStoreProductType type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    if (type == QStoreProductType.InApp) {
                        QProductCenterManager.storeFailedPurchaseIfNecessary$storePurchase(this.this$0, purchaseInfo);
                    }
                }
            });
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            storeFailedPurchaseIfNecessary$storePurchase(this, purchaseInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void storeFailedPurchaseIfNecessary$storePurchase(QProductCenterManager qProductCenterManager, com.qonversion.android.sdk.internal.dto.purchase.Purchase purchase) {
        qProductCenterManager.purchasesCache.savePurchase(purchase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryToPurchase(Activity context, PurchaseOptionsInternal purchaseOptions, QonversionPurchaseCallback callback) {
        QProduct oldProduct;
        Map<String, QProduct> actualProducts = this.launchResultCache.getActualProducts();
        if (actualProducts == null) {
            handlePurchaseError(new QonversionError(QonversionErrorCode.LaunchError, null, null, 6, null), callback);
            return;
        }
        QPurchaseOptions options = purchaseOptions.getOptions();
        if (options == null || (oldProduct = options.getOldProduct()) == null) {
            oldProduct = actualProducts.get(purchaseOptions.getOldProductId());
        }
        processPurchase(context, purchaseOptions.enrich(oldProduct), callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateLaunchResult(QLaunchResult launchResult) {
        this.launchResultCache.save(launchResult);
    }

    private final void updatePurchaseOptions(QPurchaseOptions options, String storeProductId) {
        if (storeProductId != null) {
            if (options != null) {
                getProcessingPurchaseOptions().put(storeProductId, options);
            } else {
                getProcessingPurchaseOptions().remove(storeProductId);
            }
            this.purchasesCache.saveProcessingPurchasesOptions(getProcessingPurchaseOptions());
        }
    }

    public final void checkEntitlements(@NotNull QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.entitlementCallbacks.add(callback);
        handlePendingRequests$default(this, null, 1, null);
    }

    public final void checkTrialIntroEligibilityForProductIds(@NotNull final List<String> productIds, @NotNull final QonversionEligibilityCallback callback) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        loadProducts(new QonversionProductsCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.checkTrialIntroEligibilityForProductIds.1
            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onSuccess(@NotNull Map<String, QProduct> products) {
                Intrinsics.checkNotNullParameter(products, "products");
                List<String> list = productIds;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, QProduct> entry : products.entrySet()) {
                    if (list.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    Object key = entry2.getKey();
                    QProduct qProduct = (QProduct) entry2.getValue();
                    QProductStoreDetails storeDetails = qProduct.getStoreDetails();
                    linkedHashMap2.put(key, (storeDetails == null || !storeDetails.getIsPrepaid()) ? new QEligibility(QIntroEligibilityStatus.INSTANCE.fromProductType(qProduct.getType())) : new QEligibility(QIntroEligibilityStatus.NonIntroOrTrialProduct));
                }
                callback.onSuccess(linkedHashMap2);
            }
        });
    }

    @NotNull
    public final synchronized BillingService getBillingService() {
        BillingService billingService = this.billingService;
        if (billingService != null) {
            return billingService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("billingService");
        return null;
    }

    public final void getUserInfo(@NotNull QonversionUserCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onSuccess(new QUser(this.internalConfig.getUid(), this.identityManager.getCurrentPartnersIdentityId()));
    }

    public final void identify(@NotNull final String identityId, @Nullable QonversionUserCallback callback) {
        Intrinsics.checkNotNullParameter(identityId, "identityId");
        if (Intrinsics.areEqual(this.identityManager.getCurrentPartnersIdentityId(), identityId)) {
            if (callback != null) {
                getUserInfo(callback);
                return;
            }
            return;
        }
        addIdentityCallback(identityId, callback);
        if (Intrinsics.areEqual(this.processingPartnersIdentityId, identityId)) {
            return;
        }
        this.unhandledLogoutAvailable = false;
        this.pendingPartnersIdentityId = identityId;
        if (!isLaunchingFinished() || this.isRestoreInProgress) {
            return;
        }
        this.processingPartnersIdentityId = identityId;
        if (this.launchError == null) {
            processIdentity(identityId);
            return;
        }
        this.repository.init(new InitRequestData(this.installDate, this.advertisingId, null, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager$identify$launchCallback$1
            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.this$0.processingPartnersIdentityId = null;
                this.this$0.remoteConfigManager.userChangingRequestFailedWithError(error);
                this.this$0.executeEntitlementsBlock(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
            public void onSuccess(@NotNull QLaunchResult launchResult) {
                Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                this.this$0.processIdentity(identityId);
            }
        }, RequestTrigger.Identify));
    }

    @Override // com.qonversion.android.sdk.internal.provider.UserStateProvider
    public boolean isUserStable() {
        String str;
        return isLaunchingFinished() && this.processingPartnersIdentityId == null && ((str = this.pendingPartnersIdentityId) == null || str.length() == 0) && !this.unhandledLogoutAvailable;
    }

    public final void launch(@NotNull final RequestTrigger requestTrigger, @Nullable QonversionLaunchCallback callback) {
        Intrinsics.checkNotNullParameter(requestTrigger, "requestTrigger");
        final QonversionLaunchCallback launchCallback = getLaunchCallback(callback);
        this.launchError = null;
        this.launchResultCache.resetSessionCache();
        if (this.internalConfig.getPrimaryConfig().isKidsMode()) {
            continueLaunchWithPurchasesInfo(launchCallback, requestTrigger);
        } else {
            new AdvertisingProvider().init(this.context, new AdvertisingProvider.Callback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.launch.1
                @Override // com.qonversion.android.sdk.internal.AdvertisingProvider.Callback
                public void onFailure(@NotNull Throwable t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    QProductCenterManager.this.continueLaunchWithPurchasesInfo(launchCallback, requestTrigger);
                }

                @Override // com.qonversion.android.sdk.internal.AdvertisingProvider.Callback
                public void onSuccess(@NotNull String advertisingId) {
                    Intrinsics.checkNotNullParameter(advertisingId, "advertisingId");
                    QProductCenterManager.this.advertisingId = advertisingId;
                    QProductCenterManager.this.continueLaunchWithPurchasesInfo(launchCallback, requestTrigger);
                }
            });
        }
    }

    public final void loadProducts(@NotNull QonversionProductsCallback callback) {
        Unit unit;
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.productsCallbacks.add(callback);
        if (isLaunchingFinished()) {
            if (this.launchResultCache.getSessionLaunchResult() != null) {
                loadStoreProductsIfPossible();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                launch$default(this, RequestTrigger.Products, null, 2, null);
            }
        }
    }

    public final void logout() {
        this.pendingPartnersIdentityId = null;
        if (this.identityManager.logoutIfNeeded()) {
            this.remoteConfigManager.onUserUpdate();
            this.launchResultCache.clearPermissionsCache();
            this.unhandledLogoutAvailable = true;
            this.internalConfig.setUid(this.userInfoService.obtainUserId());
        }
    }

    public final void offerings(@NotNull final QonversionOfferingsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        loadProducts(new QonversionProductsCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.offerings.1
            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onError(@NotNull QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onError(error);
            }

            @Override // com.qonversion.android.sdk.listeners.QonversionProductsCallback
            public void onSuccess(@NotNull Map<String, QProduct> products) {
                Intrinsics.checkNotNullParameter(products, "products");
                QProductCenterManager.this.executeOfferingCallback(callback);
            }
        });
    }

    public final void onAppForeground() {
        handlePendingPurchases();
        processPendingInitIfAvailable();
    }

    @Override // com.qonversion.android.sdk.internal.billing.QonversionBillingService.PurchasesListener
    public void onPurchasesCanceled(@NotNull List<? extends Purchase> purchases) {
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        if (purchases.isEmpty()) {
            Map map = MapsKt.toMap(this.purchasingCallbacks);
            this.purchasingCallbacks.clear();
            for (QonversionPurchaseCallback qonversionPurchaseCallback : map.values()) {
                if (qonversionPurchaseCallback != null) {
                    qonversionPurchaseCallback.onResult(QPurchaseResult.INSTANCE.userCanceled());
                }
            }
            return;
        }
        for (Purchase purchase : purchases) {
            QonversionPurchaseCallback qonversionPurchaseCallback2 = this.purchasingCallbacks.get(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            Map<String, QonversionPurchaseCallback> map2 = this.purchasingCallbacks;
            TypeIntrinsics.asMutableMap(map2).remove(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            if (qonversionPurchaseCallback2 != null) {
                qonversionPurchaseCallback2.onResult(QPurchaseResult.INSTANCE.userCanceled());
            }
        }
    }

    @Override // com.qonversion.android.sdk.internal.billing.QonversionBillingService.PurchasesListener
    public void onPurchasesCompleted(@NotNull List<? extends Purchase> purchases) {
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        handlePurchases(purchases, RequestTrigger.Purchase);
    }

    @Override // com.qonversion.android.sdk.internal.billing.QonversionBillingService.PurchasesListener
    public void onPurchasesFailed(@NotNull BillingError error, @NotNull List<? extends Purchase> purchases) {
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        QonversionError qonversionError = ErrorsKt.toQonversionError(error);
        if (purchases.isEmpty()) {
            Map map = MapsKt.toMap(this.purchasingCallbacks);
            this.purchasingCallbacks.clear();
            for (QonversionPurchaseCallback qonversionPurchaseCallback : map.values()) {
                if (qonversionPurchaseCallback != null) {
                    qonversionPurchaseCallback.onResult(QPurchaseResult.INSTANCE.error(qonversionError));
                }
            }
            return;
        }
        for (Purchase purchase : purchases) {
            QonversionPurchaseCallback qonversionPurchaseCallback2 = this.purchasingCallbacks.get(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            Map<String, QonversionPurchaseCallback> map2 = this.purchasingCallbacks;
            TypeIntrinsics.asMutableMap(map2).remove(com.qonversion.android.sdk.internal.billing.UtilsKt.getProductId(purchase));
            if (qonversionPurchaseCallback2 != null) {
                qonversionPurchaseCallback2.onResult(QPurchaseResult.INSTANCE.error(qonversionError));
            }
        }
    }

    public final void purchaseProduct(@NotNull final Activity context, @NotNull final PurchaseOptionsInternal purchaseOptions, @NotNull final QonversionPurchaseCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(purchaseOptions, "purchaseOptions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.internalConfig.isAnalyticsMode()) {
            this.logger.warn("Making purchases via Qonversion in the Analytics mode can lead to an inconsistent state in the store. Consider switching to the Subscription management mode.");
        }
        if (this.launchError != null) {
            retryLaunch(new Function1<QLaunchResult, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.purchaseProduct.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(QLaunchResult qLaunchResult) {
                    invoke2(qLaunchResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull QLaunchResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    QProductCenterManager.purchaseProduct$tryToPurchase(QProductCenterManager.this, context, purchaseOptions, callback);
                }
            }, new Function1<QonversionError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.purchaseProduct.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(QonversionError qonversionError) {
                    invoke2(qonversionError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull QonversionError it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    QProductCenterManager.purchaseProduct$tryToPurchase(QProductCenterManager.this, context, purchaseOptions, callback);
                }
            }, RequestTrigger.Purchase);
        } else {
            tryToPurchase(context, purchaseOptions, callback);
        }
    }

    public final void restore(@NotNull final RequestTrigger requestTrigger, @Nullable QonversionEntitlementsCallback callback) {
        Intrinsics.checkNotNullParameter(requestTrigger, "requestTrigger");
        if (callback != null) {
            this.restoreCallbacks.add(callback);
        }
        if (this.isRestoreInProgress) {
            return;
        }
        this.isRestoreInProgress = true;
        getBillingService().queryPurchases(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.restore.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillingError it) {
                Intrinsics.checkNotNullParameter(it, "it");
                QProductCenterManager.this.executeRestoreBlocksOnError(ErrorsKt.toQonversionError(it));
            }
        }, new Function1<List<? extends Purchase>, Unit>() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.restore.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends Purchase> list) {
                invoke2(list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final List<? extends Purchase> purchases) {
                Map<String, QEntitlement> mapEmptyMap;
                Intrinsics.checkNotNullParameter(purchases, "purchases");
                if (purchases.isEmpty()) {
                    Map<String, QPermission> actualPermissions = QProductCenterManager.this.launchResultCache.getActualPermissions();
                    if (actualPermissions == null || (mapEmptyMap = ExtensionsKt.toEntitlementsMap(actualPermissions)) == null) {
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    QProductCenterManager.this.executeRestoreBlocksOnSuccess(mapEmptyMap);
                    return;
                }
                final Set<String> nonConsumableStoreIds = QProductCenterManager.this.getNonConsumableStoreIds();
                if (nonConsumableStoreIds != null) {
                    QProductCenterManager.this.getBillingService().consumePurchases(purchases, nonConsumableStoreIds);
                }
                List<? extends Purchase> list = purchases;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new PurchaseRecord((Purchase) it.next()));
                }
                QRepository qRepository = QProductCenterManager.this.repository;
                long j = QProductCenterManager.this.installDate;
                RequestTrigger requestTrigger2 = requestTrigger;
                final QProductCenterManager qProductCenterManager = QProductCenterManager.this;
                qRepository.restore(j, arrayList, requestTrigger2, new QonversionLaunchCallback() { // from class: com.qonversion.android.sdk.internal.QProductCenterManager.restore.3.1
                    @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                    public void onError(@NotNull QonversionError error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        if (qProductCenterManager.shouldCalculatePermissionsLocally(error)) {
                            qProductCenterManager.calculateRestorePermissionsLocally(purchases, error);
                        } else {
                            qProductCenterManager.executeRestoreBlocksOnError(error);
                        }
                    }

                    @Override // com.qonversion.android.sdk.listeners.QonversionLaunchCallback
                    public void onSuccess(@NotNull QLaunchResult launchResult) {
                        Intrinsics.checkNotNullParameter(launchResult, "launchResult");
                        qProductCenterManager.handleUserSwitchingOnRestore(launchResult);
                        qProductCenterManager.updateLaunchResult(launchResult);
                        if (nonConsumableStoreIds == null) {
                            BillingService billingService = qProductCenterManager.getBillingService();
                            List<Purchase> list2 = purchases;
                            Set<String> nonConsumableStoreIds2 = qProductCenterManager.getNonConsumableStoreIds();
                            if (nonConsumableStoreIds2 == null) {
                                nonConsumableStoreIds2 = SetsKt.emptySet();
                            }
                            billingService.consumePurchases(list2, nonConsumableStoreIds2);
                        }
                        qProductCenterManager.executeRestoreBlocksOnSuccess(ExtensionsKt.toEntitlementsMap(launchResult.getPermissions$sdk_release()));
                    }
                });
            }
        });
    }

    public final synchronized void setBillingService(@NotNull BillingService billingService) {
        Intrinsics.checkNotNullParameter(billingService, "<set-?>");
        this.billingService = billingService;
    }

    public final void setDeferredPurchasesListener(@NotNull QDeferredPurchasesListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.internalConfig.setDeferredPurchasesListener(listener);
    }

    public final void setEntitlementsUpdateListener(@NotNull QEntitlementsUpdateListener entitlementsUpdateListener) {
        Intrinsics.checkNotNullParameter(entitlementsUpdateListener, "entitlementsUpdateListener");
        this.internalConfig.setDeferredPurchasesListener(new EntitlementsUpdateListenerAdapter(entitlementsUpdateListener));
    }

    public final void syncPurchases() {
        restore$default(this, RequestTrigger.SyncPurchases, null, 2, null);
    }
}
