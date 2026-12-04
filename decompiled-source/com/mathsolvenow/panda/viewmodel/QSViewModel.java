package com.mathsolvenow.panda.viewmodel;

import android.app.Activity;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Adjust;
import com.blankj.utilcode.util.GsonUtils;
import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.TimeUtils;
import com.google.gson.reflect.TypeToken;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbase.viewmodel.BaseViewModel;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.analytics.MetaAppDataCollector;
import com.mathsolvenow.panda.app.App;
import com.mathsolvenow.panda.app.AppKt;
import com.mathsolvenow.panda.app.manager.QonversionSyncManager;
import com.mathsolvenow.panda.app.util.ABTest;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.app.util.DeviceUtil;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mathsolvenow.panda.data.model.bean.UserInfo;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.ui.vip.VipProductInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.qonversion.android.sdk.Qonversion;
import com.qonversion.android.sdk.QonversionConfig;
import com.qonversion.android.sdk.dto.QEnvironment;
import com.qonversion.android.sdk.dto.QLaunchMode;
import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseResult;
import com.qonversion.android.sdk.dto.QUser;
import com.qonversion.android.sdk.dto.QonversionError;
import com.qonversion.android.sdk.dto.QonversionErrorCode;
import com.qonversion.android.sdk.dto.entitlements.QEntitlement;
import com.qonversion.android.sdk.dto.entitlements.QEntitlementRenewState;
import com.qonversion.android.sdk.dto.offerings.QOffering;
import com.qonversion.android.sdk.dto.offerings.QOfferings;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.products.QProductOfferDetails;
import com.qonversion.android.sdk.dto.products.QProductPrice;
import com.qonversion.android.sdk.dto.products.QProductPricingPhase;
import com.qonversion.android.sdk.dto.products.QProductStoreDetails;
import com.qonversion.android.sdk.dto.products.QSubscriptionPeriod;
import com.qonversion.android.sdk.dto.properties.QUserPropertyKey;
import com.qonversion.android.sdk.listeners.QonversionEntitlementsCallback;
import com.qonversion.android.sdk.listeners.QonversionExperimentAttachCallback;
import com.qonversion.android.sdk.listeners.QonversionOfferingsCallback;
import com.qonversion.android.sdk.listeners.QonversionProductsCallback;
import com.qonversion.android.sdk.listeners.QonversionPurchaseCallback;
import com.qonversion.android.sdk.listeners.QonversionUserCallback;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u008e\u00012\u00020\u0001:\u0004\u008e\u0001\u008f\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003J\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\u0004\b\u0015\u0010\u0011J\u001b\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\n¢\u0006\u0004\b\u001e\u0010\u0011J\r\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0003J\r\u0010 \u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0003J\u0012\u0010!\u001a\u0004\u0018\u00010\u0017H\u0086@¢\u0006\u0004\b!\u0010\rJC\u0010&\u001a\u00020\u00042\u001c\b\u0002\u0010#\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\n¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010,\u001a\u00020\u000b2\b\b\u0002\u0010-\u001a\u00020\u0006¢\u0006\u0004\b/\u00100JI\u00104\u001a\u00020\u00042\"\b\u0002\u00103\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020201\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"2\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0004\u0018\u00010\"¢\u0006\u0004\b4\u0010'JA\u00105\u001a\u00020\u00042\u001e\u00103\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020201\u0012\u0004\u0012\u00020\u00040\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040\"¢\u0006\u0004\b5\u0010'J\r\u00106\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u0003J\u0097\u0001\u0010D\u001a\u00020\u00042\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00172\b\u0010:\u001a\u0004\u0018\u00010\u00172\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u00172\u001e\u00103\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020201\u0012\u0004\u0012\u00020\u00040\"26\u0010%\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(B\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b@\u0012\b\bA\u0012\u0004\b\b(C\u0012\u0004\u0012\u00020\u00040?¢\u0006\u0004\bD\u0010EJ1\u0010J\u001a\u00020\u00042\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010F2\u0006\u0010<\u001a\u00020;2\u0006\u0010I\u001a\u00020\u0006¢\u0006\u0004\bJ\u0010KJ\u000f\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bM\u0010NJi\u0010D\u001a\u00020\u00042\u0006\u00108\u001a\u0002072\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u00172\u001e\u00103\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020201\u0012\u0004\u0012\u00020\u00040\"2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00040\"¢\u0006\u0004\bD\u0010PJ\u0015\u0010R\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\u0017¢\u0006\u0004\bR\u0010SJ\u0019\u0010U\u001a\u0004\u0018\u00010\u00172\u0006\u0010T\u001a\u00020\u0017H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0004H\u0002¢\u0006\u0004\bW\u0010\u0003J\u001f\u0010Z\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u00172\u0006\u0010Y\u001a\u00020\u0017H\u0002¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\\H\u0002¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0004H\u0002¢\u0006\u0004\b_\u0010\u0003J!\u0010c\u001a\u00020\u00042\u0006\u0010`\u001a\u00020\u00172\b\b\u0002\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0019\u0010f\u001a\u00020e2\b\u00109\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bf\u0010gJ\u0011\u0010h\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\bh\u0010+J\u0017\u0010j\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u0017H\u0002¢\u0006\u0004\bj\u0010SJ\u0017\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\\H\u0002¢\u0006\u0004\bk\u0010^J\u001f\u0010m\u001a\u00020\u00042\u000e\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\\H\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020\u0004H\u0002¢\u0006\u0004\bo\u0010\u0003J\u0015\u0010p\u001a\b\u0012\u0004\u0012\u00020(0\nH\u0002¢\u0006\u0004\bp\u0010\u0011J\u000f\u0010q\u001a\u00020\u0004H\u0002¢\u0006\u0004\bq\u0010\u0003J\u000f\u0010r\u001a\u00020\u0004H\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\u0004H\u0002¢\u0006\u0004\bs\u0010\u0003J+\u0010u\u001a\u00020\u00042\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u000202012\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bu\u0010vJ\u0017\u0010w\u001a\u00020\u00172\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\bw\u0010xR\u0014\u0010y\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\by\u0010zR(\u0010|\u001a\u0004\u0018\u00010\u00062\b\u0010{\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b|\u0010~R\u0018\u0010\u007f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u0018\u0010\u0080\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010zR\u001a\u0010\u0082\u0001\u001a\u00030\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010zR-\u0010\u0085\u0001\u001a\u0016\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u0087\u0001\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\t\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0086\u0001R#\u0010\u0088\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u001f\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010}¨\u0006\u0090\u0001"}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/QSViewModel;", "Lcom/mathsolvenow/libbase/viewmodel/BaseViewModel;", "<init>", "()V", "", "initBilling", "", "isUS", "()Z", "Lkotlin/Result;", "", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "awaitAvailableProducts-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitAvailableProducts", "initThreeIds", "getAvailableProducts", "()Ljava/util/List;", "getAIPriceProduct", "()Lcom/qonversion/android/sdk/dto/products/QProduct;", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "getVipProductInfoList", "Lkotlin/Pair;", "", "getAIPriceProductInfo", "()Lkotlin/Pair;", "", "number", "formatPrice", "(D)Ljava/lang/String;", "getCurrentVipProducts", "queryProducts", "initUserId", "getOrRefreshQonversionId", "Lkotlin/Function1;", "successCallback", "Lcom/qonversion/android/sdk/dto/QonversionError;", "errorCallBack", "queryInAppPurchases", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/mathsolvenow/panda/viewmodel/SavedProductData;", "getLocalAvailableProducts", "getUserStatus", "()Ljava/lang/String;", "product", "isFirstTimeUser", "Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;", "findTargetOffer", "(Lcom/qonversion/android/sdk/dto/products/QProduct;Z)Lcom/qonversion/android/sdk/dto/products/QProductOfferDetails;", "", "Lcom/qonversion/android/sdk/dto/entitlements/QEntitlement;", "successCallBack", "checkEntitlements", "restorePurchase", "restore", "Landroid/app/Activity;", "activity", "basePlanId", "offerId", "", "unitMonth", "priceAmount", "priceCurrencyCode", "Lkotlin/Function2;", "Lkotlin/ParameterName;", RewardPlus.NAME, "isCanceled", "description", "purchase", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;IDLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "Ljava/util/Date;", "trialStartDate", "expirationDate", "isBuy", "handlerBuyStatus", "(Ljava/util/Date;Ljava/util/Date;IZ)V", "Lcom/mathsolvenow/panda/viewmodel/UserEntitlementBean;", "getUserEntitlement", "()Lcom/mathsolvenow/panda/viewmodel/UserEntitlementBean;", "qProduct", "(Landroid/app/Activity;Lcom/qonversion/android/sdk/dto/products/QProduct;IDLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "pseudoId", "setFirebasePseudoId", "(Ljava/lang/String;)V", "storeDetailsJson", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)Ljava/lang/String;", "o", "experimentId", "groupId", "y", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlinx/coroutines/CompletableDeferred;", "g", "()Lkotlinx/coroutines/CompletableDeferred;", TtmlNode.TAG_P, "reason", "", "sessionVersion", "v", "(Ljava/lang/String;J)V", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "m", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "u", "qonversionId", "x", "j", "deferred", "l", "(Lkotlinx/coroutines/CompletableDeferred;)V", "z", "s", CampaignEx.JSON_KEY_AD_Q, CampaignEx.JSON_KEY_AD_R, "f", "entitlements", "n", "(Ljava/util/Map;J)V", "e", "(I)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "value", QSViewModel.KEY_IS_TRIAL_PERIOD, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "isPlusUser", "userStatus", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFirst", "Ljava/util/concurrent/atomic/AtomicBoolean;", "qonUserId", "productsDeferred", "Lkotlinx/coroutines/CompletableDeferred;", "countryCodeDeferred", "userIdDeferred", "availableProducts", "Ljava/util/List;", "moreAIPriceProduct", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "saveIsPlusUser", "Companion", "PriceInfo", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQSViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QSViewModel.kt\ncom/mathsolvenow/panda/viewmodel/QSViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1433:1\n1#2:1434\n1#2:1445\n1617#3,9:1435\n1869#3:1444\n1870#3:1446\n1626#3:1447\n1869#3,2:1448\n1563#3:1450\n1634#3,3:1451\n*S KotlinDebug\n*F\n+ 1 QSViewModel.kt\ncom/mathsolvenow/panda/viewmodel/QSViewModel\n*L\n520#1:1445\n520#1:1435,9\n520#1:1444\n520#1:1446\n520#1:1447\n845#1:1448,2\n904#1:1450\n904#1:1451,3\n*E\n"})
public final class QSViewModel extends BaseViewModel {

    @NotNull
    public static final String ANNUAL_DISCOUNT = "annual-discount";

    @NotNull
    public static final String ANNUAL_DISCOUNT_NORMAL = "annual-discount-normal";

    @NotNull
    public static final String ANNUAL_ID = "8000018";

    @NotNull
    public static final String ANNUAL_PRODUCT_ID = "solvely_plus_annual_premium";

    @NotNull
    public static final String ANNUAL_TRYOUT = "annual-tryout";

    @NotNull
    public static final String KEY_IS_TRIAL_PERIOD = "isTrialPeriod";

    @NotNull
    public static final String KEY_SAVE_QON_VERSION_ID = "userQonversionId";

    @NotNull
    public static final String KEY_VIP_ENTITLEMENT = "userVipEntitlement";

    @NotNull
    public static final String MM_KV_BILLING_ID = "billingData";

    @NotNull
    public static final String MONTHLY_DISCOUNT = "monthly-discount";

    @NotNull
    public static final String MONTHLY_FIRST_DISCOUNT = "monthly-first-discount";

    @NotNull
    public static final String MONTHLY_ID = "8000005";

    @NotNull
    public static final String MONTHLY_PRODUCT_ID = "solvely_plus_monthly_premium";

    @NotNull
    public static final String OFFERING_MORE_AI_PRICE_ID = "solvely_more_ai_price";

    @NotNull
    public static final String OFFERING_PLUS_ID = "solvely_plus";

    @NotNull
    public static final String QUARTERLY_DISCOUNT = "quarterly-discount";

    @NotNull
    public static final String QUARTERLY_ID = "8000006";

    @NotNull
    public static final String QUARTERLY_PRODUCT_ID = "solvely_plus_quarterly_premium";

    @NotNull
    public static final String SAVE_KEY_ABTEST = "save_";

    @NotNull
    public static final String SAVE_KEY_QS_PRODUCT = "qsProductInfo";

    @NotNull
    public static final String SOLVELY_BILLING = "solvely_billing";

    @NotNull
    public static final String US_ANNUAL_PRICE = "$46.99";

    @NotNull
    public static final String VIP_BUY_STATUS = "vip_buy_status";

    @NotNull
    public static final String VIP_TRIAL_STATUS = "vip_trial_status";

    @NotNull
    private final String TAG = "BillingMethodViewModel";

    @NotNull
    private List<QProduct> availableProducts;

    @Nullable
    private volatile CompletableDeferred<Result<String>> countryCodeDeferred;

    @NotNull
    private AtomicBoolean isFirst;

    @Nullable
    private Boolean isPlusUser;

    @Nullable
    private Boolean isTrialPeriod;

    @Nullable
    private QProduct moreAIPriceProduct;

    @Nullable
    private volatile CompletableDeferred<Result<List<QProduct>>> productsDeferred;

    @Nullable
    private String qonUserId;

    @Nullable
    private Boolean saveIsPlusUser;

    @Nullable
    private volatile CompletableDeferred<String> userIdDeferred;

    @NotNull
    private String userStatus;

    @NotNull
    private static final String QS_API_KEY = "YM1qmklntBz4z30sd2EEC3IvWjHWS-gg";

    /* JADX INFO: compiled from: QSViewModel.kt */
    @Parcelize
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0083\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0015J\u001a\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b#\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b$\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/mathsolvenow/panda/viewmodel/QSViewModel$PriceInfo;", "Landroid/os/Parcelable;", "", "displayPrice", "", "priceAmount", "currencySymbol", "currencyCode", "offerId", "", "hasTrial", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDisplayPrice", "D", "getPriceAmount", "()D", "getCurrencySymbol", "getCurrencyCode", "getOfferId", "Z", "getHasTrial", "()Z", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PriceInfo implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<PriceInfo> CREATOR = new Creator();

        @NotNull
        private final String currencyCode;

        @NotNull
        private final String currencySymbol;

        @NotNull
        private final String displayPrice;
        private final boolean hasTrial;

        @Nullable
        private final String offerId;
        private final double priceAmount;

        /* JADX INFO: compiled from: QSViewModel.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PriceInfo> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceInfo createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PriceInfo(parcel.readString(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PriceInfo[] newArray(int i) {
                return new PriceInfo[i];
            }
        }

        public PriceInfo(@NotNull String str, double d, @NotNull String str2, @NotNull String str3, @Nullable String str4, boolean z) {
            Intrinsics.checkNotNullParameter(str, "displayPrice");
            Intrinsics.checkNotNullParameter(str2, "currencySymbol");
            Intrinsics.checkNotNullParameter(str3, "currencyCode");
            this.displayPrice = str;
            this.priceAmount = d;
            this.currencySymbol = str2;
            this.currencyCode = str3;
            this.offerId = str4;
            this.hasTrial = z;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceInfo)) {
                return false;
            }
            PriceInfo priceInfo = (PriceInfo) other;
            return Intrinsics.areEqual(this.displayPrice, priceInfo.displayPrice) && Double.compare(this.priceAmount, priceInfo.priceAmount) == 0 && Intrinsics.areEqual(this.currencySymbol, priceInfo.currencySymbol) && Intrinsics.areEqual(this.currencyCode, priceInfo.currencyCode) && Intrinsics.areEqual(this.offerId, priceInfo.offerId) && this.hasTrial == priceInfo.hasTrial;
        }

        public int hashCode() {
            int iHashCode = ((((((this.displayPrice.hashCode() * 31) + Double.hashCode(this.priceAmount)) * 31) + this.currencySymbol.hashCode()) * 31) + this.currencyCode.hashCode()) * 31;
            String str = this.offerId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasTrial);
        }

        @NotNull
        public String toString() {
            return "PriceInfo(displayPrice=" + this.displayPrice + ", priceAmount=" + this.priceAmount + ", currencySymbol=" + this.currencySymbol + ", currencyCode=" + this.currencyCode + ", offerId=" + this.offerId + ", hasTrial=" + this.hasTrial + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.displayPrice);
            dest.writeDouble(this.priceAmount);
            dest.writeString(this.currencySymbol);
            dest.writeString(this.currencyCode);
            dest.writeString(this.offerId);
            dest.writeInt(this.hasTrial ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QSubscriptionPeriod.Unit.values().length];
            try {
                iArr[QSubscriptionPeriod.Unit.Year.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QSubscriptionPeriod.Unit.Week.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[QEntitlementRenewState.values().length];
            try {
                iArr2[QEntitlementRenewState.NonRenewable.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[QEntitlementRenewState.WillRenew.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[QEntitlementRenewState.BillingIssue.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[QEntitlementRenewState.Canceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.QSViewModel$initBilling$1, reason: invalid class name */
    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$initBilling$1", f = "QSViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public static final Unit c(QSViewModel qSViewModel, Boolean bool) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE) && !qSViewModel.isFirst.get()) {
                QSViewModel.checkEntitlements$default(qSViewModel, null, null, 3, null);
                QSViewModel.w(qSViewModel, "move_to_foreground", 0L, 2, null);
                MetaAppDataCollector.refresh$default(MetaAppDataCollector.INSTANCE, "move_to_foreground", null, 2, null);
            }
            qSViewModel.isFirst.set(false);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QSViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MutableLiveData<Boolean> moveToForegroundLiveData = App.INSTANCE.getMoveToForegroundLiveData();
            final QSViewModel qSViewModel = QSViewModel.this;
            moveToForegroundLiveData.observeForever(new QSViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.mathsolvenow.panda.viewmodel.l0
                public final Object invoke(Object obj2) {
                    return QSViewModel.AnonymousClass1.c(qSViewModel, (Boolean) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.viewmodel.QSViewModel$initUserId$1, reason: invalid class name */
    /* JADX INFO: compiled from: QSViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$initUserId$1", f = "QSViewModel.kt", i = {}, l = {669}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return QSViewModel.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                QSViewModel qSViewModel = QSViewModel.this;
                this.label = 1;
                if (qSViewModel.getOrRefreshQonversionId(this) == coroutine_suspended) {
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

    public QSViewModel() {
        this.userStatus = CacheUtil.INSTANCE.isPlusUser() ? FirebaseEvent.INSTANCE.getPlus_Status_Subscribed() : FirebaseEvent.INSTANCE.getPlus_Status_Unsubscribed();
        this.isFirst = new AtomicBoolean(true);
        this.availableProducts = CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void checkEntitlements$default(QSViewModel qSViewModel, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        qSViewModel.checkEntitlements(function1, function2);
    }

    public static /* synthetic */ QProductOfferDetails findTargetOffer$default(QSViewModel qSViewModel, QProduct qProduct, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return qSViewModel.findTargetOffer(qProduct, z);
    }

    public static final Unit h(QSViewModel qSViewModel, long j, CompletableDeferred completableDeferred, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        try {
            try {
                LogUtils.INSTANCE.debugInfo(qSViewModel.TAG, "ensureProductsRequest 获取到产品详情，耗时：" + (System.currentTimeMillis() - j));
                if (list.isEmpty()) {
                    Result.Companion companion = Result.Companion;
                    completableDeferred.complete(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException("products empty")))));
                } else {
                    completableDeferred.complete(Result.box-impl(Result.constructor-impl(list)));
                }
                synchronized (qSViewModel) {
                    qSViewModel.productsDeferred = null;
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                Result.Companion companion2 = Result.Companion;
                completableDeferred.complete(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(e))));
                synchronized (qSViewModel) {
                    qSViewModel.productsDeferred = null;
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            synchronized (qSViewModel) {
                qSViewModel.productsDeferred = null;
                Unit unit3 = Unit.INSTANCE;
                throw th;
            }
        }
    }

    public static final Unit i(QSViewModel qSViewModel, long j, CompletableDeferred completableDeferred, QonversionError qonversionError) {
        Intrinsics.checkNotNullParameter(qonversionError, "err");
        LogUtils.INSTANCE.debugInfo(qSViewModel.TAG, "ensureProductsRequest 获取到产品失败，耗时：" + (System.currentTimeMillis() - j));
        try {
            Result.Companion companion = Result.Companion;
            completableDeferred.complete(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(new IllegalStateException(qonversionError.getDescription())))));
            synchronized (qSViewModel) {
                qSViewModel.productsDeferred = null;
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            synchronized (qSViewModel) {
                qSViewModel.productsDeferred = null;
                Unit unit2 = Unit.INSTANCE;
            }
        } catch (Throwable th) {
            synchronized (qSViewModel) {
                qSViewModel.productsDeferred = null;
                Unit unit3 = Unit.INSTANCE;
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void queryInAppPurchases$default(QSViewModel qSViewModel, Function1 function1, Function1 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        if ((i & 2) != 0) {
            function2 = null;
        }
        qSViewModel.queryInAppPurchases(function1, function2);
    }

    public static final Unit t(Function2 function2, QonversionError qonversionError) {
        Intrinsics.checkNotNullParameter(qonversionError, "error");
        function2.invoke(Boolean.valueOf(qonversionError.getCode() == QonversionErrorCode.PurchaseCanceled), qonversionError.getDescription());
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void w(QSViewModel qSViewModel, String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = QonversionSyncManager.INSTANCE.currentSessionVersion();
        }
        qSViewModel.v(str, j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: awaitAvailableProducts-IoAF18A, reason: not valid java name */
    public final Object m225awaitAvailableProductsIoAF18A(@NotNull Continuation<? super Result<? extends List<QProduct>>> continuation) {
        QSViewModel$awaitAvailableProducts$1 qSViewModel$awaitAvailableProducts$1;
        if (continuation instanceof QSViewModel$awaitAvailableProducts$1) {
            qSViewModel$awaitAvailableProducts$1 = (QSViewModel$awaitAvailableProducts$1) continuation;
            int i = qSViewModel$awaitAvailableProducts$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                qSViewModel$awaitAvailableProducts$1.label = i - Integer.MIN_VALUE;
            } else {
                qSViewModel$awaitAvailableProducts$1 = new QSViewModel$awaitAvailableProducts$1(this, continuation);
            }
        } else {
            qSViewModel$awaitAvailableProducts$1 = new QSViewModel$awaitAvailableProducts$1(this, continuation);
        }
        Object objAwait = qSViewModel$awaitAvailableProducts$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = qSViewModel$awaitAvailableProducts$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAwait);
            LogUtils logUtils = LogUtils.INSTANCE;
            logUtils.debugInfo(this.TAG, "awaitAvailableProducts 发起请求");
            if (!this.availableProducts.isEmpty()) {
                logUtils.debugInfo(this.TAG, "awaitAvailableProducts 不为空，直接返回");
                Result.Companion companion = Result.Companion;
                return Result.constructor-impl(this.availableProducts);
            }
            CompletableDeferred<Result<List<QProduct>>> completableDeferredG = g();
            qSViewModel$awaitAvailableProducts$1.label = 1;
            objAwait = completableDeferredG.await(qSViewModel$awaitAvailableProducts$1);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objAwait);
        }
        return ((Result) objAwait).unbox-impl();
    }

    public final void checkEntitlements(@Nullable Function1<? super Map<String, QEntitlement>, Unit> successCallBack, @Nullable Function1<? super String, Unit> errorCallBack) {
        LogUtils.INSTANCE.debugInfo(this.TAG, "开始检查订阅状态");
        final long jCurrentSessionVersion = QonversionSyncManager.INSTANCE.currentSessionVersion();
        Qonversion.Companion.getSharedInstance().checkEntitlements(new QonversionEntitlementsCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.checkEntitlements.1
            public void onError(QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                LogUtils.INSTANCE.debugInfo(this.TAG, "查询订阅状态失败： " + error);
                this.f();
            }

            public void onSuccess(Map<String, QEntitlement> entitlements) {
                Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                if (entitlements.isEmpty()) {
                    QonversionSyncManager.INSTANCE.rememberEntitlements(entitlements, jCurrentSessionVersion);
                }
                LogUtils.INSTANCE.debugInfo(this.TAG, "查询订阅状态 " + entitlements);
                if (!entitlements.isEmpty()) {
                    this.n(entitlements, jCurrentSessionVersion);
                }
                QEntitlement qEntitlement = entitlements.get(QSViewModel.SOLVELY_BILLING);
                if (qEntitlement == null || !qEntitlement.isActive()) {
                    AppKt.getQsViewModel().restore();
                }
                this.o();
            }
        });
    }

    public final String e(int unitMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(2, unitMonth);
        String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void f() {
        if (CacheUtil.INSTANCE.isPlusUser()) {
            UserEntitlementBean userEntitlement = getUserEntitlement();
            if (userEntitlement == null || TextUtils.isEmpty(userEntitlement.getExpirationDate())) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "用户没有订阅信息或到期日期为空，更新状态为未订阅");
                handlerBuyStatus(null, null, 0, false);
                return;
            }
            try {
                Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(userEntitlement.getExpirationDate());
                Date date2 = new Date();
                if (date == null || !date2.after(date)) {
                    return;
                }
                LogUtils.INSTANCE.debugInfo(this.TAG, "用户订阅已过期，更新状态为未订阅");
                handlerBuyStatus(null, null, 0, false);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "解析到期日期异常：" + e);
            }
        }
    }

    @Nullable
    public final QProductOfferDetails findTargetOffer(@NotNull QProduct product, boolean isFirstTimeUser) {
        List subscriptionOfferDetails;
        Object next;
        List subscriptionOfferDetails2;
        Object next2;
        Intrinsics.checkNotNullParameter(product, "product");
        if (isFirstTimeUser && Intrinsics.areEqual(product.getQonversionId(), MONTHLY_PRODUCT_ID)) {
            QProductStoreDetails storeDetails = product.getStoreDetails();
            if (storeDetails != null && (subscriptionOfferDetails2 = storeDetails.getSubscriptionOfferDetails()) != null) {
                Iterator it = subscriptionOfferDetails2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                    QProductOfferDetails qProductOfferDetails = (QProductOfferDetails) next2;
                    if (Intrinsics.areEqual(product.getBasePlanId(), MONTHLY_ID) && Intrinsics.areEqual(qProductOfferDetails.getOfferId(), MONTHLY_FIRST_DISCOUNT)) {
                        break;
                    }
                }
                QProductOfferDetails qProductOfferDetails2 = (QProductOfferDetails) next2;
                if (qProductOfferDetails2 != null) {
                    return qProductOfferDetails2;
                }
            }
            QProductStoreDetails storeDetails2 = product.getStoreDetails();
            if (storeDetails2 != null) {
                return storeDetails2.getBasePlanSubscriptionOfferDetails();
            }
            return null;
        }
        QProductStoreDetails storeDetails3 = product.getStoreDetails();
        if (storeDetails3 != null && (subscriptionOfferDetails = storeDetails3.getSubscriptionOfferDetails()) != null) {
            Iterator it2 = subscriptionOfferDetails.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                QProductOfferDetails qProductOfferDetails3 = (QProductOfferDetails) next;
                if (Intrinsics.areEqual(product.getBasePlanId(), ANNUAL_ID) && Intrinsics.areEqual(qProductOfferDetails3.getOfferId(), ANNUAL_TRYOUT)) {
                    break;
                }
            }
            QProductOfferDetails qProductOfferDetails4 = (QProductOfferDetails) next;
            if (qProductOfferDetails4 != null) {
                return qProductOfferDetails4;
            }
        }
        QProductStoreDetails storeDetails4 = product.getStoreDetails();
        if (storeDetails4 != null) {
            return storeDetails4.getBasePlanSubscriptionOfferDetails();
        }
        return null;
    }

    @NotNull
    public final String formatPrice(double number) {
        int i = (int) number;
        if (number == i) {
            return String.valueOf(i);
        }
        String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(number)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final CompletableDeferred<Result<List<QProduct>>> g() {
        LogUtils.INSTANCE.debugInfo(this.TAG, "ensureProductsRequest 发起商品详情请求");
        if (!this.availableProducts.isEmpty()) {
            Result.Companion companion = Result.Companion;
            return CompletableDeferredKt.CompletableDeferred(Result.box-impl(Result.constructor-impl(this.availableProducts)));
        }
        synchronized (this) {
            if (!this.availableProducts.isEmpty()) {
                Result.Companion companion2 = Result.Companion;
                return CompletableDeferredKt.CompletableDeferred(Result.box-impl(Result.constructor-impl(this.availableProducts)));
            }
            CompletableDeferred<Result<List<QProduct>>> completableDeferred = this.productsDeferred;
            if (completableDeferred != null) {
                return completableDeferred;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            final CompletableDeferred<Result<List<QProduct>>> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            this.productsDeferred = completableDeferredCompletableDeferred$default;
            queryInAppPurchases(new Function1() { // from class: com.mathsolvenow.panda.viewmodel.j0
                public final Object invoke(Object obj) {
                    return QSViewModel.h(this.a, jCurrentTimeMillis, completableDeferredCompletableDeferred$default, (List) obj);
                }
            }, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.k0
                public final Object invoke(Object obj) {
                    return QSViewModel.i(this.a, jCurrentTimeMillis, completableDeferredCompletableDeferred$default, (QonversionError) obj);
                }
            });
            return completableDeferredCompletableDeferred$default;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getAIPriceProduct, reason: from getter */
    public final QProduct getMoreAIPriceProduct() {
        return this.moreAIPriceProduct;
    }

    @Nullable
    public final Pair<String, String> getAIPriceProductInfo() {
        QProductPricingPhase basePlan;
        QProductPrice price;
        double priceAmount;
        String currencySymbol;
        QProductPrice price2;
        QProductPrice price3;
        QProductPricingPhase introPhase;
        QProductPrice price4;
        QProduct qProduct = this.moreAIPriceProduct;
        String currencySymbol2 = null;
        if (qProduct == null) {
            return null;
        }
        QProductStoreDetails storeDetails = qProduct.getStoreDetails();
        QProductOfferDetails basePlanSubscriptionOfferDetails = storeDetails != null ? storeDetails.getBasePlanSubscriptionOfferDetails() : null;
        if (basePlanSubscriptionOfferDetails != null && (introPhase = basePlanSubscriptionOfferDetails.getIntroPhase()) != null && (price4 = introPhase.getPrice()) != null) {
            priceAmount = price4.getPriceAmount();
        } else {
            if (basePlanSubscriptionOfferDetails == null || (basePlan = basePlanSubscriptionOfferDetails.getBasePlan()) == null || (price = basePlan.getPrice()) == null) {
                return null;
            }
            priceAmount = price.getPriceAmount();
        }
        if (priceAmount <= 0.0d) {
            return null;
        }
        QProductPricingPhase introPhase2 = basePlanSubscriptionOfferDetails.getIntroPhase();
        if (introPhase2 == null || (price3 = introPhase2.getPrice()) == null || (currencySymbol = price3.getCurrencySymbol()) == null) {
            QProductPricingPhase basePlan2 = basePlanSubscriptionOfferDetails.getBasePlan();
            if (basePlan2 != null && (price2 = basePlan2.getPrice()) != null) {
                currencySymbol2 = price2.getCurrencySymbol();
            }
            currencySymbol = currencySymbol2 == null ? "" : currencySymbol2;
        }
        String str = "/" + StringUtils.getString(R.string.denominator_mo);
        return TuplesKt.to(currencySymbol, currencySymbol + formatPrice(priceAmount / ((double) 12)) + str);
    }

    @NotNull
    public final List<QProduct> getAvailableProducts() {
        return this.availableProducts;
    }

    @NotNull
    public final List<VipProductInfo> getCurrentVipProducts() {
        return getVipProductInfoList();
    }

    @NotNull
    public final List<SavedProductData> getLocalAvailableProducts() {
        QSubscriptionPeriod.Unit unit;
        if (this.availableProducts.isEmpty()) {
            return s();
        }
        List<QProduct> list = this.availableProducts;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (QProduct qProduct : list) {
            String basePlanId = qProduct.getBasePlanId();
            String qonversionId = qProduct.getQonversionId();
            String storeId = qProduct.getStoreId();
            String json = GsonUtils.toJson(qProduct.getStoreDetails());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            QSubscriptionPeriod subscriptionPeriod = qProduct.getSubscriptionPeriod();
            String strName = (subscriptionPeriod == null || (unit = subscriptionPeriod.getUnit()) == null) ? null : unit.name();
            QSubscriptionPeriod subscriptionPeriod2 = qProduct.getSubscriptionPeriod();
            arrayList.add(new SavedProductData(basePlanId, qonversionId, storeId, json, strName, subscriptionPeriod2 != null ? Integer.valueOf(subscriptionPeriod2.getUnitCount()) : null, qProduct.getPrettyPrice()));
        }
        return arrayList;
    }

    @Nullable
    public final Object getOrRefreshQonversionId(@NotNull Continuation<? super String> continuation) {
        String str = this.qonUserId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        String strU = u();
        if (strU == null) {
            return j().await(continuation);
        }
        this.qonUserId = strU;
        return strU;
    }

    @Nullable
    public final UserEntitlementBean getUserEntitlement() {
        try {
            return (UserEntitlementBean) GsonUtils.fromJson(((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID)).getString(KEY_VIP_ENTITLEMENT, ""), UserEntitlementBean.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final String getUserStatus() {
        return this.userStatus;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:129:0x0223  */
    /* JADX WARN: Code duplicated, block: B:131:0x0227  */
    /* JADX WARN: Code duplicated, block: B:132:0x022a  */
    /* JADX WARN: Code duplicated, block: B:134:0x022e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0235  */
    /* JADX WARN: Code duplicated, block: B:137:0x0239  */
    /* JADX WARN: Code duplicated, block: B:138:0x023e  */
    /* JADX WARN: Code duplicated, block: B:140:0x0241  */
    /* JADX WARN: Code duplicated, block: B:145:0x0256  */
    /* JADX WARN: Code duplicated, block: B:148:0x025d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0260  */
    /* JADX WARN: Code duplicated, block: B:153:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x026b  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x01a1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<VipProductInfo> getVipProductInfoList() {
        String currencySymbol;
        QProductPricingPhase basePlan;
        QProductPrice price;
        String str;
        QProductPricingPhase basePlan2;
        QProductPrice price2;
        QProductPricingPhase basePlan3;
        QProductPrice price3;
        String prettyPrice;
        QProductPricingPhase basePlan4;
        QProductPrice price4;
        int i;
        double dDoubleValue;
        String str2;
        String str3;
        Pair pair;
        Double d;
        String str4;
        boolean z;
        String str5;
        boolean hasTrial;
        String offerId;
        boolean z2;
        String basePlanId;
        String offerId2;
        QProductStoreDetails storeDetails;
        String offerId3;
        QProductOfferDetails basePlanSubscriptionOfferDetails;
        QProductOfferDetails qProductOfferDetailsFindTargetOffer;
        Double dValueOf;
        QProductPricingPhase basePlan5;
        QProductPrice price5;
        String prettyPrice2;
        QProductPricingPhase basePlan6;
        QProductPrice price6;
        QProductPricingPhase introPhase;
        QProductPrice price7;
        QProductPricingPhase introPhase2;
        QProductPrice price8;
        QProductPricingPhase introPhase3;
        QProductPrice price9;
        QProductPricingPhase introPhase4;
        QProductPrice price10;
        QProductPricingPhase introPhase5;
        QProductPrice price11;
        String priceCurrencyCode;
        QProductPricingPhase introPhase6;
        QProductPrice price12;
        String str6 = "/" + StringUtils.getString(R.string.denominator_mo);
        List<QProduct> list = this.availableProducts;
        ArrayList arrayList = new ArrayList();
        for (QProduct qProduct : list) {
            QProductOfferDetails qProductOfferDetailsFindTargetOffer2 = findTargetOffer(qProduct, true);
            String priceCurrencyCode2 = "";
            Object vipProductInfo = null;
            if (qProductOfferDetailsFindTargetOffer2 == null || (introPhase6 = qProductOfferDetailsFindTargetOffer2.getIntroPhase()) == null || (price12 = introPhase6.getPrice()) == null || (currencySymbol = price12.getCurrencySymbol()) == null) {
                currencySymbol = (qProductOfferDetailsFindTargetOffer2 == null || (basePlan = qProductOfferDetailsFindTargetOffer2.getBasePlan()) == null || (price = basePlan.getPrice()) == null) ? null : price.getCurrencySymbol();
                if (currencySymbol == null) {
                    currencySymbol = "";
                }
            }
            if (qProductOfferDetailsFindTargetOffer2 == null || (introPhase5 = qProductOfferDetailsFindTargetOffer2.getIntroPhase()) == null || (price11 = introPhase5.getPrice()) == null || (priceCurrencyCode = price11.getPriceCurrencyCode()) == null) {
                if (qProductOfferDetailsFindTargetOffer2 != null && (basePlan2 = qProductOfferDetailsFindTargetOffer2.getBasePlan()) != null && (price2 = basePlan2.getPrice()) != null) {
                    priceCurrencyCode2 = price2.getPriceCurrencyCode();
                }
                str = priceCurrencyCode2;
            } else {
                str = priceCurrencyCode;
            }
            Double dValueOf2 = (qProductOfferDetailsFindTargetOffer2 == null || (introPhase4 = qProductOfferDetailsFindTargetOffer2.getIntroPhase()) == null || (price10 = introPhase4.getPrice()) == null) ? (qProductOfferDetailsFindTargetOffer2 == null || (basePlan3 = qProductOfferDetailsFindTargetOffer2.getBasePlan()) == null || (price3 = basePlan3.getPrice()) == null) ? null : Double.valueOf(price3.getPriceAmount()) : Double.valueOf(price10.getPriceAmount());
            if (qProductOfferDetailsFindTargetOffer2 == null || (introPhase3 = qProductOfferDetailsFindTargetOffer2.getIntroPhase()) == null || (price9 = introPhase3.getPrice()) == null || (prettyPrice = price9.getFormattedPrice()) == null) {
                prettyPrice = (qProductOfferDetailsFindTargetOffer2 == null || (basePlan4 = qProductOfferDetailsFindTargetOffer2.getBasePlan()) == null || (price4 = basePlan4.getPrice()) == null) ? qProduct.getPrettyPrice() : price4.getFormattedPrice();
            }
            if (dValueOf2 != null && prettyPrice != null) {
                QSubscriptionPeriod subscriptionPeriod = qProduct.getSubscriptionPeriod();
                int unitCount = subscriptionPeriod != null ? subscriptionPeriod.getUnitCount() : 1;
                QSubscriptionPeriod subscriptionPeriod2 = qProduct.getSubscriptionPeriod();
                QSubscriptionPeriod.Unit unit = subscriptionPeriod2 != null ? subscriptionPeriod2.getUnit() : null;
                boolean z3 = unit == QSubscriptionPeriod.Unit.Week;
                int i2 = unit == null ? -1 : WhenMappings.$EnumSwitchMapping$0[unit.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = 1;
                    }
                    dDoubleValue = dValueOf2.doubleValue() / ((double) i);
                    str2 = currencySymbol + formatPrice(dDoubleValue) + str6;
                    str3 = currencySymbol + formatPrice(dValueOf2.doubleValue());
                    if (Intrinsics.areEqual(qProduct.getBasePlanId(), MONTHLY_ID)) {
                        qProductOfferDetailsFindTargetOffer = findTargetOffer(qProduct, false);
                        if (qProductOfferDetailsFindTargetOffer == null && (introPhase2 = qProductOfferDetailsFindTargetOffer.getIntroPhase()) != null && (price8 = introPhase2.getPrice()) != null) {
                            dValueOf = Double.valueOf(price8.getPriceAmount());
                        } else if (qProductOfferDetailsFindTargetOffer != null || (basePlan5 = qProductOfferDetailsFindTargetOffer.getBasePlan()) == null || (price5 = basePlan5.getPrice()) == null) {
                            dValueOf = null;
                        } else {
                            dValueOf = Double.valueOf(price5.getPriceAmount());
                        }
                        if (dValueOf != null) {
                            pair = TuplesKt.to(dValueOf, currencySymbol + formatPrice(dValueOf.doubleValue()));
                        } else {
                            if (qProductOfferDetailsFindTargetOffer != null || (introPhase = qProductOfferDetailsFindTargetOffer.getIntroPhase()) == null || (price7 = introPhase.getPrice()) == null || (prettyPrice2 = price7.getFormattedPrice()) == null) {
                                if (qProductOfferDetailsFindTargetOffer != null || (basePlan6 = qProductOfferDetailsFindTargetOffer.getBasePlan()) == null || (price6 = basePlan6.getPrice()) == null) {
                                    prettyPrice2 = qProduct.getPrettyPrice();
                                } else {
                                    prettyPrice2 = price6.getFormattedPrice();
                                }
                            }
                            pair = TuplesKt.to((Object) null, prettyPrice2);
                        }
                    } else {
                        pair = TuplesKt.to((Object) null, (Object) null);
                    }
                    d = (Double) pair.component1();
                    str4 = (String) pair.component2();
                    String str7 = currencySymbol + formatPrice(dDoubleValue);
                    if (str4 != null || Intrinsics.areEqual(str4, str7)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (str4 == null) {
                        str5 = str2;
                    } else {
                        str5 = str4;
                    }
                    if (qProductOfferDetailsFindTargetOffer2 != 0) {
                        hasTrial = qProductOfferDetailsFindTargetOffer2.getHasTrial();
                    } else {
                        hasTrial = false;
                    }
                    if (qProductOfferDetailsFindTargetOffer2 != 0) {
                        offerId = qProductOfferDetailsFindTargetOffer2.getOfferId();
                    } else {
                        offerId = null;
                    }
                    if (offerId != null) {
                        offerId2 = qProductOfferDetailsFindTargetOffer2.getOfferId();
                        storeDetails = qProduct.getStoreDetails();
                        if (storeDetails != null || (basePlanSubscriptionOfferDetails = storeDetails.getBasePlanSubscriptionOfferDetails()) == null) {
                            offerId3 = null;
                        } else {
                            offerId3 = basePlanSubscriptionOfferDetails.getOfferId();
                        }
                        if (Intrinsics.areEqual(offerId2, offerId3)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                    } else {
                        z2 = false;
                    }
                    basePlanId = qProduct.getBasePlanId();
                    if (basePlanId != null) {
                        vipProductInfo = new VipProductInfo(basePlanId, qProductOfferDetailsFindTargetOffer2 != 0 ? qProductOfferDetailsFindTargetOffer2.getOfferId() : null, m(qProduct.getBasePlanId()), null, null, 0, i, z3, currencySymbol, str, dValueOf2.doubleValue(), dDoubleValue, str2, str3, str5, d, str4, z, hasTrial, z2, VipProductInfo.Channel.GP, 56, null);
                    }
                } else {
                    unitCount *= 12;
                }
                i = unitCount;
                dDoubleValue = dValueOf2.doubleValue() / ((double) i);
                str2 = currencySymbol + formatPrice(dDoubleValue) + str6;
                str3 = currencySymbol + formatPrice(dValueOf2.doubleValue());
                if (Intrinsics.areEqual(qProduct.getBasePlanId(), MONTHLY_ID)) {
                    qProductOfferDetailsFindTargetOffer = findTargetOffer(qProduct, false);
                    if (qProductOfferDetailsFindTargetOffer == null) {
                        if (qProductOfferDetailsFindTargetOffer != null) {
                            dValueOf = null;
                        } else {
                            dValueOf = null;
                        }
                    } else if (qProductOfferDetailsFindTargetOffer != null) {
                        dValueOf = null;
                    } else {
                        dValueOf = null;
                    }
                    if (dValueOf != null) {
                        pair = TuplesKt.to(dValueOf, currencySymbol + formatPrice(dValueOf.doubleValue()));
                    } else {
                        if (qProductOfferDetailsFindTargetOffer != null) {
                            if (qProductOfferDetailsFindTargetOffer != null) {
                                prettyPrice2 = qProduct.getPrettyPrice();
                            } else {
                                prettyPrice2 = qProduct.getPrettyPrice();
                            }
                        } else if (qProductOfferDetailsFindTargetOffer != null) {
                            prettyPrice2 = qProduct.getPrettyPrice();
                        } else {
                            prettyPrice2 = qProduct.getPrettyPrice();
                        }
                        pair = TuplesKt.to((Object) null, prettyPrice2);
                    }
                } else {
                    pair = TuplesKt.to((Object) null, (Object) null);
                }
                d = (Double) pair.component1();
                str4 = (String) pair.component2();
                String str8 = currencySymbol + formatPrice(dDoubleValue);
                if (str4 != null) {
                    z = false;
                } else {
                    z = false;
                }
                if (str4 == null) {
                    str5 = str2;
                } else {
                    str5 = str4;
                }
                if (qProductOfferDetailsFindTargetOffer2 != 0) {
                    hasTrial = qProductOfferDetailsFindTargetOffer2.getHasTrial();
                } else {
                    hasTrial = false;
                }
                if (qProductOfferDetailsFindTargetOffer2 != 0) {
                    offerId = qProductOfferDetailsFindTargetOffer2.getOfferId();
                } else {
                    offerId = null;
                }
                if (offerId != null) {
                    offerId2 = qProductOfferDetailsFindTargetOffer2.getOfferId();
                    storeDetails = qProduct.getStoreDetails();
                    if (storeDetails != null) {
                        offerId3 = null;
                    } else {
                        offerId3 = null;
                    }
                    if (Intrinsics.areEqual(offerId2, offerId3)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                basePlanId = qProduct.getBasePlanId();
                if (basePlanId != null) {
                    if (qProductOfferDetailsFindTargetOffer2 != 0) {
                    }
                    vipProductInfo = new VipProductInfo(basePlanId, qProductOfferDetailsFindTargetOffer2 != 0 ? qProductOfferDetailsFindTargetOffer2.getOfferId() : null, m(qProduct.getBasePlanId()), null, null, 0, i, z3, currencySymbol, str, dValueOf2.doubleValue(), dDoubleValue, str2, str3, str5, d, str4, z, hasTrial, z2, VipProductInfo.Channel.GP, 56, null);
                }
            }
            if (vipProductInfo != null) {
                arrayList.add(vipProductInfo);
            }
        }
        return arrayList;
    }

    public final void handlerBuyStatus(@Nullable Date trialStartDate, @Nullable Date expirationDate, int unitMonth, boolean isBuy) {
        String strDate2String;
        if (trialStartDate != null) {
            try {
                strDate2String = TimeUtils.date2String(trialStartDate, "yyyy-MM-dd");
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            strDate2String = "";
        }
        ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID)).putString(KEY_VIP_ENTITLEMENT, GsonUtils.toJson(new UserEntitlementBean(unitMonth, strDate2String, expirationDate != null ? TimeUtils.date2String(expirationDate, "yyyy-MM-dd") : "", e(unitMonth))));
        CacheUtil.INSTANCE.setIsPlusUser(isBuy);
        LiveEventBus.get(VIP_BUY_STATUS, Boolean.TYPE).post(Boolean.valueOf(isBuy));
    }

    public final void initBilling() {
        LogUtils.INSTANCE.debugInfo(this.TAG, "qs initBilling");
        QonversionConfig.Builder builder = new QonversionConfig.Builder(KtxKt.getAppContext(), QS_API_KEY, QLaunchMode.SubscriptionManagement);
        if (AppConstantInfo.INSTANCE.isDebug()) {
            builder.setEnvironment(QEnvironment.Sandbox);
        }
        Qonversion.Companion.initialize(builder.setProxyURL("https://api-eu.qonversion.io").build());
        checkEntitlements$default(this, null, null, 3, null);
        w(this, "init_billing", 0L, 2, null);
        queryInAppPurchases$default(this, null, null, 3, null);
        initUserId();
        initThreeIds();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
        p();
    }

    public final void initThreeIds() {
        if (Adjust.getAdid() != null) {
            Qonversion sharedInstance = Qonversion.Companion.getSharedInstance();
            QUserPropertyKey qUserPropertyKey = QUserPropertyKey.AdjustAdId;
            String adid = Adjust.getAdid();
            Intrinsics.checkNotNullExpressionValue(adid, "getAdid(...)");
            sharedInstance.setUserProperty(qUserPropertyKey, adid);
        }
        MetaAppDataCollector.refresh$default(MetaAppDataCollector.INSTANCE, "init_billing", null, 2, null);
    }

    public final void initUserId() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @Nullable
    /* JADX INFO: renamed from: isTrialPeriod, reason: from getter */
    public final Boolean getIsTrialPeriod() {
        return this.isTrialPeriod;
    }

    public final boolean isUS() {
        String countryCode;
        Object next;
        String strK;
        Object next2;
        QProductOfferDetails basePlanSubscriptionOfferDetails;
        QProductPricingPhase basePlan;
        QProductPrice price;
        String lowerCase = null;
        if (!this.availableProducts.isEmpty()) {
            Iterator<T> it = this.availableProducts.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((QProduct) next2).getBasePlanId(), ANNUAL_ID));
            QProduct qProduct = (QProduct) next2;
            if (qProduct != null) {
                QProductStoreDetails storeDetails = qProduct.getStoreDetails();
                String formattedPrice = (storeDetails == null || (basePlanSubscriptionOfferDetails = storeDetails.getBasePlanSubscriptionOfferDetails()) == null || (basePlan = basePlanSubscriptionOfferDetails.getBasePlan()) == null || (price = basePlan.getPrice()) == null) ? null : price.getFormattedPrice();
                if (formattedPrice != null && StringsKt.contains$default(formattedPrice, US_ANNUAL_PRICE, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        List<SavedProductData> localAvailableProducts = getLocalAvailableProducts();
        if (!localAvailableProducts.isEmpty()) {
            Iterator<T> it2 = localAvailableProducts.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((SavedProductData) next).getBasePlanID(), ANNUAL_ID));
            SavedProductData savedProductData = (SavedProductData) next;
            if (savedProductData != null && (strK = k(savedProductData.getStoreDetailsJson())) != null && StringsKt.contains$default(strK, US_ANNUAL_PRICE, false, 2, (Object) null)) {
                return true;
            }
        }
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo != null && (countryCode = userInfo.getCountryCode()) != null) {
            lowerCase = countryCode.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (TextUtils.isEmpty(lowerCase)) {
            lowerCase = DeviceUtil.INSTANCE.getCountryFromLocation(KtxKt.getAppContext()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "判断是否是美国用户 userCountryCode：" + lowerCase);
        return Intrinsics.areEqual(lowerCase, "us");
    }

    public final CompletableDeferred<String> j() {
        synchronized (this) {
            String str = this.qonUserId;
            if (str != null) {
                if (StringsKt.isBlank(str)) {
                    str = null;
                }
                if (str != null) {
                    return CompletableDeferredKt.CompletableDeferred(str);
                }
            }
            String strU = u();
            if (strU != null) {
                this.qonUserId = strU;
                return CompletableDeferredKt.CompletableDeferred(strU);
            }
            CompletableDeferred<String> completableDeferred = this.userIdDeferred;
            if (completableDeferred != null) {
                if (!completableDeferred.isActive()) {
                    completableDeferred = null;
                }
                if (completableDeferred != null) {
                    return completableDeferred;
                }
            }
            CompletableDeferred<String> completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default((Job) null, 1, (Object) null);
            this.userIdDeferred = completableDeferredCompletableDeferred$default;
            l(completableDeferredCompletableDeferred$default);
            return completableDeferredCompletableDeferred$default;
        }
    }

    public final String k(String storeDetailsJson) {
        try {
            Map map = (Map) GsonUtils.fromJson(storeDetailsJson, new TypeToken<Map<String, ? extends Object>>() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel$extractBasePriceFromStoreDetails$storeDetailsMap$1
            }.getType());
            if (map == null) {
                return null;
            }
            Object obj = map.get("basePlanSubscriptionOfferDetails");
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object obj2 = map2 != null ? map2.get("basePlan") : null;
            Map map3 = obj2 instanceof Map ? (Map) obj2 : null;
            Object obj3 = map3 != null ? map3.get(BidResponsed.KEY_PRICE) : null;
            Map map4 = obj3 instanceof Map ? (Map) obj3 : null;
            Object obj4 = map4 != null ? map4.get("formattedPrice") : null;
            if (obj4 instanceof String) {
                return (String) obj4;
            }
            return null;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "从 storeDetailsJson 提取基础价格异常: " + e.getMessage());
            return null;
        }
    }

    public final void l(final CompletableDeferred<String> deferred) {
        Qonversion.Companion.getSharedInstance().userInfo(new QonversionUserCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel$fetchQonversionId$1
            public void onError(QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                LogUtils.INSTANCE.debugInfo(this.a.TAG, "获取用户id异常: " + error);
                deferred.complete((Object) null);
                QSViewModel qSViewModel = this.a;
                CompletableDeferred<String> completableDeferred = deferred;
                synchronized (qSViewModel) {
                    try {
                        if (qSViewModel.userIdDeferred == completableDeferred) {
                            qSViewModel.userIdDeferred = null;
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            public void onSuccess(QUser user) {
                QSViewModel qSViewModel;
                Intrinsics.checkNotNullParameter(user, "user");
                try {
                    try {
                        String qonversionId = user.getQonversionId();
                        if (StringsKt.isBlank(qonversionId)) {
                            qonversionId = null;
                        }
                        if (qonversionId != null) {
                            this.a.x(qonversionId);
                        }
                        deferred.complete(qonversionId);
                        qSViewModel = this.a;
                        CompletableDeferred<String> completableDeferred = deferred;
                        synchronized (qSViewModel) {
                            try {
                                if (qSViewModel.userIdDeferred == completableDeferred) {
                                    qSViewModel.userIdDeferred = null;
                                }
                                Unit unit = Unit.INSTANCE;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        deferred.complete((Object) null);
                        qSViewModel = this.a;
                        CompletableDeferred<String> completableDeferred2 = deferred;
                        synchronized (qSViewModel) {
                            try {
                                if (qSViewModel.userIdDeferred == completableDeferred2) {
                                    qSViewModel.userIdDeferred = null;
                                }
                                Unit unit2 = Unit.INSTANCE;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    QSViewModel qSViewModel2 = this.a;
                    CompletableDeferred<String> completableDeferred3 = deferred;
                    synchronized (qSViewModel2) {
                        try {
                            if (qSViewModel2.userIdDeferred == completableDeferred3) {
                                qSViewModel2.userIdDeferred = null;
                            }
                            Unit unit3 = Unit.INSTANCE;
                            throw th3;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final VipProductInfo.PlanType m(String basePlanId) {
        if (basePlanId != null) {
            switch (basePlanId.hashCode()) {
                case -419395523:
                    if (basePlanId.equals(MONTHLY_ID)) {
                        return VipProductInfo.PlanType.MONTHLY;
                    }
                    break;
                case -419395522:
                    if (basePlanId.equals(QUARTERLY_ID)) {
                        return VipProductInfo.PlanType.QUARTERLY;
                    }
                    break;
                case -419395489:
                    if (basePlanId.equals(ANNUAL_ID)) {
                        return VipProductInfo.PlanType.ANNUAL;
                    }
                    break;
            }
        }
        return VipProductInfo.PlanType.UNKNOWN;
    }

    public final void n(Map<String, QEntitlement> entitlements, long sessionVersion) {
        int i;
        QonversionSyncManager.INSTANCE.rememberEntitlements(entitlements, sessionVersion);
        if (!FirebaseConfigManager.INSTANCE.getBoolean("googleEntitlementSyncDis")) {
            v("qonversion_update", sessionVersion);
        }
        QEntitlement qEntitlement = entitlements.get(SOLVELY_BILLING);
        if (qEntitlement != null) {
            this.isPlusUser = Boolean.valueOf(qEntitlement.isActive());
            String productId = qEntitlement.getProductId();
            if (Intrinsics.areEqual(productId, ANNUAL_PRODUCT_ID)) {
                i = 12;
            } else {
                i = Intrinsics.areEqual(productId, QUARTERLY_PRODUCT_ID) ? 3 : 1;
            }
            Date trialStartDate = qEntitlement.getTrialStartDate();
            Date expirationDate = qEntitlement.getExpirationDate();
            Boolean bool = this.isPlusUser;
            handlerBuyStatus(trialStartDate, expirationDate, i, bool != null ? bool.booleanValue() : false);
            try {
                if (!Intrinsics.areEqual(this.isPlusUser, this.saveIsPlusUser)) {
                    this.saveIsPlusUser = this.isPlusUser;
                    FirebaseLogger.INSTANCE.logEvent("Subscrib_Error_User_isActive", MapsKt.mapOf(new Pair[]{TuplesKt.to("renewState", String.valueOf(qEntitlement.getRenewState().getType())), TuplesKt.to("qonUserId", String.valueOf(this.qonUserId))}));
                }
            } catch (Exception unused) {
            }
            int i2 = WhenMappings.$EnumSwitchMapping$1[qEntitlement.getRenewState().ordinal()];
        } else {
            Boolean bool2 = Boolean.FALSE;
            this.isPlusUser = bool2;
            CacheUtil.INSTANCE.setIsPlusUser(false);
            LiveEventBus.get(VIP_BUY_STATUS, Boolean.TYPE).post(bool2);
        }
        r();
    }

    public final void o() {
        String str;
        int i = Preferences.INSTANCE.getGlobal().getInt(ABTest.KEY_HIGHLIGHT_ANNOTATION_TEST, -2);
        if (i == 0) {
            str = "df5c5159";
        } else {
            str = i > 0 ? "7e458da4" : "";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        y("51072e29-1d0c-40a1-9da0-48cff253f82e", str);
    }

    public final void p() {
        z();
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new QSViewModel$initLoginEvent$1(this, null), 3, (Object) null);
    }

    public final void purchase(@NotNull Activity activity, @NotNull String basePlanId, @Nullable String offerId, int unitMonth, double priceAmount, @NotNull String priceCurrencyCode, @NotNull final Function1<? super Map<String, QEntitlement>, Unit> successCallBack, @NotNull final Function2<? super Boolean, ? super String, Unit> errorCallBack) {
        Object next;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(basePlanId, "basePlanId");
        Intrinsics.checkNotNullParameter(priceCurrencyCode, "priceCurrencyCode");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        Iterator<T> it = this.availableProducts.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((QProduct) next).getBasePlanId(), basePlanId));
        QProduct qProduct = (QProduct) next;
        if (qProduct == null) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "purchase: 未找到 basePlanId=" + basePlanId + " 对应的商品");
            errorCallBack.invoke(Boolean.FALSE, "Product not found: " + basePlanId);
            return;
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "购买产品, basePlanId: " + basePlanId + ", 优惠id: " + offerId + ", unitMonth: " + unitMonth);
        if (TextUtils.isEmpty(offerId)) {
            purchase(activity, qProduct, unitMonth, priceAmount, priceCurrencyCode, successCallBack, new Function1() { // from class: com.mathsolvenow.panda.viewmodel.i0
                public final Object invoke(Object obj) {
                    return QSViewModel.t(errorCallBack, (QonversionError) obj);
                }
            });
            return;
        }
        QPurchaseOptions.Builder builder = new QPurchaseOptions.Builder();
        Intrinsics.checkNotNull(offerId);
        QPurchaseOptions qPurchaseOptionsBuild = builder.setOfferId(offerId).build();
        final long jCurrentSessionVersion = QonversionSyncManager.INSTANCE.currentSessionVersion();
        Qonversion.Companion.getSharedInstance().purchase(activity, qProduct, qPurchaseOptionsBuild, new QonversionPurchaseCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.purchase.2
            public void onResult(QPurchaseResult result) {
                QonversionErrorCode qonversionErrorCode;
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.isSuccessful()) {
                    QonversionError error = result.getError();
                    if (error == null) {
                        if (result.isCanceledByUser()) {
                            qonversionErrorCode = QonversionErrorCode.PurchaseCanceled;
                        } else {
                            qonversionErrorCode = result.isPending() ? QonversionErrorCode.PurchasePending : QonversionErrorCode.Unknown;
                        }
                        error = new QonversionError(qonversionErrorCode, (String) null, (Integer) null, 6, (DefaultConstructorMarker) null);
                    }
                    LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "购买产品失败： " + error);
                    errorCallBack.invoke(Boolean.valueOf(result.isCanceledByUser()), error.getDescription());
                    return;
                }
                Map entitlements = result.getEntitlements();
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "购买产品完成: " + entitlements);
                QSViewModel.this.n(entitlements, jCurrentSessionVersion);
                QSViewModel qSViewModel = QSViewModel.this;
                Boolean bool = Boolean.TRUE;
                qSViewModel.isPlusUser = bool;
                CacheUtil.INSTANCE.setIsPlusUser(true);
                LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).post(bool);
                ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).putString(QSViewModel.SAVE_KEY_QS_PRODUCT, "");
                successCallBack.invoke(entitlements);
            }
        });
    }

    public final void queryInAppPurchases(@Nullable final Function1<? super List<QProduct>, Unit> successCallback, @Nullable final Function1<? super QonversionError, Unit> errorCallBack) {
        if (!this.availableProducts.isEmpty()) {
            if (successCallback != null) {
                successCallback.invoke(this.availableProducts);
                return;
            }
            return;
        }
        try {
            Qonversion.Companion companion = Qonversion.Companion;
            companion.getSharedInstance();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            companion.getSharedInstance().offerings(new QonversionOfferingsCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.queryInAppPurchases.1
                public void onError(QonversionError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "查询可订阅的商品失败 " + error);
                    Function1<QonversionError, Unit> function1 = errorCallBack;
                    if (function1 != null) {
                        function1.invoke(error);
                    }
                }

                public void onSuccess(QOfferings offerings) {
                    Object next;
                    List listEmptyList;
                    Object next2;
                    List listEmptyList2;
                    Intrinsics.checkNotNullParameter(offerings, "offerings");
                    List availableOfferings = offerings.getAvailableOfferings();
                    if (availableOfferings.isEmpty()) {
                        return;
                    }
                    QSViewModel qSViewModel = QSViewModel.this;
                    List list = availableOfferings;
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((QOffering) next).getOfferingId(), QSViewModel.OFFERING_PLUS_ID));
                    QOffering qOffering = (QOffering) next;
                    if (qOffering == null || (listEmptyList = qOffering.getProducts()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    qSViewModel.availableProducts = listEmptyList;
                    Iterator it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (!Intrinsics.areEqual(((QOffering) next2).getOfferingId(), QSViewModel.OFFERING_MORE_AI_PRICE_ID));
                    QOffering qOffering2 = (QOffering) next2;
                    if (qOffering2 == null || (listEmptyList2 = qOffering2.getProducts()) == null) {
                        listEmptyList2 = CollectionsKt.emptyList();
                    }
                    QSViewModel.this.moreAIPriceProduct = (QProduct) CollectionsKt.getOrNull(listEmptyList2, 0);
                    QSViewModel.this.isTrialPeriod = Boolean.FALSE;
                    for (QProduct qProduct : QSViewModel.this.availableProducts) {
                        if (Intrinsics.areEqual(QSViewModel.this.getIsTrialPeriod(), Boolean.TRUE)) {
                            break;
                        }
                        QProductStoreDetails storeDetails = qProduct.getStoreDetails();
                        if ((storeDetails != null ? storeDetails.getSubscriptionOfferDetails() : null) != null) {
                            QProductStoreDetails storeDetails2 = qProduct.getStoreDetails();
                            List<QProductOfferDetails> subscriptionOfferDetails = storeDetails2 != null ? storeDetails2.getSubscriptionOfferDetails() : null;
                            Intrinsics.checkNotNull(subscriptionOfferDetails);
                            for (QProductOfferDetails qProductOfferDetails : subscriptionOfferDetails) {
                                QSViewModel qSViewModel2 = QSViewModel.this;
                                QProductOfferDetails qProductOfferDetailsFindTargetOffer$default = QSViewModel.findTargetOffer$default(qSViewModel2, qProduct, false, 2, null);
                                qSViewModel2.isTrialPeriod = qProductOfferDetailsFindTargetOffer$default != null ? Boolean.valueOf(qProductOfferDetailsFindTargetOffer$default.getHasTrial()) : Boolean.FALSE;
                                if (!Intrinsics.areEqual(QSViewModel.this.getIsTrialPeriod(), Boolean.TRUE)) {
                                    break;
                                }
                            }
                        }
                    }
                    MMKVGlobalPreferences mMKVGlobalPreferences = (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID);
                    Boolean isTrialPeriod = QSViewModel.this.getIsTrialPeriod();
                    mMKVGlobalPreferences.putBoolean(QSViewModel.KEY_IS_TRIAL_PERIOD, isTrialPeriod != null ? isTrialPeriod.booleanValue() : false);
                    LiveEventBus.get(QSViewModel.VIP_TRIAL_STATUS, Boolean.TYPE).post(QSViewModel.this.getIsTrialPeriod());
                    QSViewModel.this.r();
                    String json = GsonUtils.toJson(QSViewModel.this.availableProducts);
                    LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "查询可订阅的商品,耗时：" + (System.currentTimeMillis() - jCurrentTimeMillis) + ",是否有试用期：" + QSViewModel.this.getIsTrialPeriod() + ",result: " + availableOfferings + ",json:" + json);
                    Function1<List<QProduct>, Unit> function1 = successCallback;
                    if (function1 != null) {
                        function1.invoke(QSViewModel.this.availableProducts);
                    }
                    QSViewModel.this.q();
                }
            });
        } catch (Exception unused) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "Qonversion not initialized yet, init now");
            initBilling();
            if (errorCallBack != null) {
                errorCallBack.invoke(new QonversionError(QonversionErrorCode.Unknown, (String) null, (Integer) null, 6, (DefaultConstructorMarker) null));
            }
        }
    }

    public final void queryProducts() {
        Qonversion.Companion.getSharedInstance().products(new QonversionProductsCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.queryProducts.1
            public void onError(QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            public void onSuccess(Map<String, QProduct> products) {
                Intrinsics.checkNotNullParameter(products, "products");
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "查询可订阅的商品: " + products);
            }
        });
    }

    public final void r() {
        String plus_Status_Unsubscribed;
        Boolean bool = this.isPlusUser;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            plus_Status_Unsubscribed = FirebaseEvent.INSTANCE.getPlus_Status_Subscribed();
        } else {
            plus_Status_Unsubscribed = Intrinsics.areEqual(this.isTrialPeriod, bool2) ? FirebaseEvent.INSTANCE.getPlus_Status_Unsubscribed() : FirebaseEvent.INSTANCE.getPlus_Status_Expired();
        }
        this.userStatus = plus_Status_Unsubscribed;
    }

    public final void restore() {
        LogUtils.INSTANCE.debugInfo(this.TAG, "开始恢复购买");
        final long jCurrentSessionVersion = QonversionSyncManager.INSTANCE.currentSessionVersion();
        Qonversion.Companion.getSharedInstance().restore(new QonversionEntitlementsCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.restore.1
            public void onError(QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "恢复购买失败 " + error);
            }

            public void onSuccess(Map<String, QEntitlement> entitlements) {
                Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "恢复购买成功 " + entitlements);
                QSViewModel.this.n(entitlements, jCurrentSessionVersion);
            }
        });
    }

    public final void restorePurchase(@NotNull final Function1<? super Map<String, QEntitlement>, Unit> successCallBack, @NotNull final Function1<? super QonversionError, Unit> errorCallBack) {
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        final long jCurrentSessionVersion = QonversionSyncManager.INSTANCE.currentSessionVersion();
        Qonversion.Companion.getSharedInstance().restore(new QonversionEntitlementsCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.restorePurchase.1
            public void onError(QonversionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                errorCallBack.invoke(error);
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "恢复购买异常，error:" + error);
            }

            public void onSuccess(Map<String, QEntitlement> entitlements) {
                Intrinsics.checkNotNullParameter(entitlements, "entitlements");
                LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "恢复购买，data:" + entitlements);
                QonversionSyncManager.INSTANCE.rememberEntitlements(entitlements, jCurrentSessionVersion);
                QSViewModel.this.v("restore_purchase_success", jCurrentSessionVersion);
                successCallBack.invoke(entitlements);
            }
        });
    }

    public final List<SavedProductData> s() {
        String str = "";
        try {
            String string = ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID)).getString(SAVE_KEY_QS_PRODUCT, "");
            if (string != null) {
                str = string;
            }
            if (str.length() == 0) {
                LogUtils.INSTANCE.debugInfo(this.TAG, "本地没有保存的商品数据");
                return CollectionsKt.emptyList();
            }
            List<SavedProductData> listEmptyList = (List) GsonUtils.fromJson(str, new TypeToken<List<? extends SavedProductData>>() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel$loadProductsFromLocal$type$1
            }.getType());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            LogUtils.INSTANCE.debugInfo(this.TAG, "从本地读取商品数据成功，共" + listEmptyList.size() + "个商品，data:" + str);
            return listEmptyList;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.TAG, "从本地读取商品数据异常: " + e.getMessage());
            e.printStackTrace();
            return CollectionsKt.emptyList();
        }
    }

    public final void setFirebasePseudoId(@NotNull String pseudoId) {
        Intrinsics.checkNotNullParameter(pseudoId, "pseudoId");
        try {
            Qonversion.Companion.getSharedInstance().setCustomUserProperty("pseudoId", pseudoId);
        } catch (Exception unused) {
        }
    }

    public final String u() {
        String string = ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID)).getString(KEY_SAVE_QON_VERSION_ID, "");
        if (string == null || StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }

    public final void v(String reason, long sessionVersion) {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new QSViewModel$refreshRemotePurchaseInfo$1(reason, sessionVersion, this, null), 2, (Object) null);
    }

    public final void x(String qonversionId) {
        this.qonUserId = qonversionId;
        MMKVGlobalPreferences mMKVGlobalPreferences = (MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID);
        if (!Intrinsics.areEqual(mMKVGlobalPreferences.getString(KEY_SAVE_QON_VERSION_ID, ""), qonversionId)) {
            FirebaseLogger.INSTANCE.logEvent("user_qonversionId", MapsKt.mapOf(TuplesKt.to("qonversionId", qonversionId)));
            mMKVGlobalPreferences.putString(KEY_SAVE_QON_VERSION_ID, qonversionId);
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "用户id: " + qonversionId);
    }

    public final void y(final String experimentId, final String groupId) {
        if (!((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, MM_KV_BILLING_ID)).getBoolean(SAVE_KEY_ABTEST + experimentId, false)) {
            Qonversion.Companion.getSharedInstance().attachUserToExperiment(experimentId, groupId, new QonversionExperimentAttachCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel$setRemoteExperiment$1
                public void onError(QonversionError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    LogUtils.INSTANCE.debugInfo(this.a.TAG, "将实验分组直接传递给qonversion 错误 groupId:" + groupId + " error: " + error);
                }

                public void onSuccess() {
                    LogUtils.INSTANCE.debugInfo(this.a.TAG, "将实验分组直接传递给qonversion 成功,groupId:" + groupId);
                    ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).putBoolean(QSViewModel.SAVE_KEY_ABTEST + experimentId, true);
                }
            });
            return;
        }
        LogUtils.INSTANCE.debugInfo(this.TAG, "实验分组已经传递给qonversion," + experimentId + " ");
    }

    public final void z() {
        QonversionSyncManager.updateLoginProperties$default(QonversionSyncManager.INSTANCE, false, 1, null);
        UserInfo userInfoData = UserManager.INSTANCE.getUserInfoData();
        String userID = userInfoData != null ? userInfoData.getUserID() : null;
        LogUtils.INSTANCE.debugInfo(this.TAG, "将三方的id同步给qs，userId:" + userID);
        if (userID == null || userID.length() == 0) {
            return;
        }
        Qonversion.Companion.getSharedInstance().setUserProperty(QUserPropertyKey.CustomUserId, userID);
    }

    public final void purchase(@NotNull Activity activity, @NotNull QProduct qProduct, int unitMonth, double priceAmount, @NotNull String priceCurrencyCode, @NotNull final Function1<? super Map<String, QEntitlement>, Unit> successCallBack, @NotNull final Function1<? super QonversionError, Unit> errorCallBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(qProduct, "qProduct");
        Intrinsics.checkNotNullParameter(priceCurrencyCode, "priceCurrencyCode");
        Intrinsics.checkNotNullParameter(successCallBack, "successCallBack");
        Intrinsics.checkNotNullParameter(errorCallBack, "errorCallBack");
        LogUtils.INSTANCE.debugInfo(this.TAG, "购买产品，无优惠id, 产品: " + qProduct);
        QPurchaseOptions qPurchaseOptionsBuild = new QPurchaseOptions.Builder().removeOffer().build();
        final long jCurrentSessionVersion = QonversionSyncManager.INSTANCE.currentSessionVersion();
        Qonversion.Companion.getSharedInstance().purchase(activity, qProduct, qPurchaseOptionsBuild, new QonversionPurchaseCallback() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel.purchase.3
            public void onResult(QPurchaseResult result) {
                QonversionErrorCode qonversionErrorCode;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.isSuccessful()) {
                    Map entitlements = result.getEntitlements();
                    QSViewModel.this.n(entitlements, jCurrentSessionVersion);
                    successCallBack.invoke(entitlements);
                    QSViewModel qSViewModel = QSViewModel.this;
                    Boolean bool = Boolean.TRUE;
                    qSViewModel.isPlusUser = bool;
                    CacheUtil.INSTANCE.setIsPlusUser(true);
                    LiveEventBus.get(QSViewModel.VIP_BUY_STATUS, Boolean.TYPE).post(bool);
                    LogUtils.INSTANCE.debugInfo(QSViewModel.this.TAG, "购买产品完成: " + entitlements);
                    ((MMKVGlobalPreferences) Preferences.INSTANCE.getPreference(MMKVGlobalPreferences.class, QSViewModel.MM_KV_BILLING_ID)).putString(QSViewModel.SAVE_KEY_QS_PRODUCT, "");
                    return;
                }
                QonversionError error = result.getError();
                if (error == null) {
                    if (result.isCanceledByUser()) {
                        qonversionErrorCode = QonversionErrorCode.PurchaseCanceled;
                    } else {
                        qonversionErrorCode = result.isPending() ? QonversionErrorCode.PurchasePending : QonversionErrorCode.Unknown;
                    }
                    error = new QonversionError(qonversionErrorCode, (String) null, (Integer) null, 6, (DefaultConstructorMarker) null);
                }
                LogUtils logUtils = LogUtils.INSTANCE;
                logUtils.debugInfo(QSViewModel.this.TAG, "购买产品失败： " + error);
                errorCallBack.invoke(error);
                if (error.getCode() == QonversionErrorCode.PurchaseCanceled) {
                    logUtils.debugInfo(QSViewModel.this.TAG, "用户取消");
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Google_Play_Pay_Cancel);
                }
            }
        });
    }

    public final void q() {
    }
}
