package com.mathsolvenow.panda.ui.vip;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: VipProductInfo.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bY\b\u0086\b\u0018\u00002\u00020\u0001:\u0002rsBÏ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010 J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010 J\u0010\u0010-\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b/\u0010.J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010 J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010 J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010 J\u0012\u00103\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b3\u00104J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010 J\u0010\u00106\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b6\u0010*J\u0010\u00107\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b7\u0010*J\u0010\u00108\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b8\u0010*J\u0010\u00109\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\b9\u0010:Jì\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\u001bHÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b=\u0010 J\u0010\u0010>\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b>\u0010'J\u001a\u0010@\u001a\u00020\f2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u0010C\u001a\u0004\bF\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010 R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bM\u0010 R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010'R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bQ\u0010O\u001a\u0004\bR\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\b\r\u0010*R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010C\u001a\u0004\bV\u0010 R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bW\u0010C\u001a\u0004\bX\u0010 R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010.R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\\\u0010Z\u001a\u0004\b]\u0010.R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b^\u0010C\u001a\u0004\b_\u0010 R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b`\u0010C\u001a\u0004\ba\u0010 R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bb\u0010C\u001a\u0004\bc\u0010 R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u00104R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bg\u0010C\u001a\u0004\bh\u0010 R\u0017\u0010\u0018\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bi\u0010T\u001a\u0004\bj\u0010*R\u0017\u0010\u0019\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bk\u0010T\u001a\u0004\bl\u0010*R\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bm\u0010T\u001a\u0004\bn\u0010*R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010:¨\u0006t"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "", "", "basePlanId", "offerId", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "planType", "priceId", "promotionCode", "", "trialDays", "unitMonth", "", "isWeekPlan", "currencySymbol", "currencyCode", "", "totalPriceAmount", "monthlyPriceAmount", "formattedMonthlyPrice", "formattedTotalPrice", "formattedCardBottomPrice", "oldMonthlyPriceAmount", "formattedOldPrice", "showOldPriceStrikethrough", "hasTrial", "hasDiscount", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;", "channel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZZZLcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "component4", "component5", "component6", "()I", "component7", "component8", "()Z", "component9", "component10", "component11", "()D", "component12", "component13", "component14", "component15", "component16", "()Ljava/lang/Double;", "component17", "component18", "component19", "component20", "component21", "()Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;Ljava/lang/String;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;ZZZLcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;)Lcom/mathsolvenow/panda/ui/vip/VipProductInfo;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getBasePlanId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getOfferId", "c", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "getPlanType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getPriceId", "e", "getPromotionCode", "f", "I", "getTrialDays", "g", "getUnitMonth", "h", "Z", "i", "getCurrencySymbol", "j", "getCurrencyCode", CampaignEx.JSON_KEY_AD_K, "D", "getTotalPriceAmount", "l", "getMonthlyPriceAmount", "m", "getFormattedMonthlyPrice", "n", "getFormattedTotalPrice", "o", "getFormattedCardBottomPrice", TtmlNode.TAG_P, "Ljava/lang/Double;", "getOldMonthlyPriceAmount", CampaignEx.JSON_KEY_AD_Q, "getFormattedOldPrice", CampaignEx.JSON_KEY_AD_R, "getShowOldPriceStrikethrough", "s", "getHasTrial", "t", "getHasDiscount", "u", "Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;", "getChannel", "Channel", "PlanType", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VipProductInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String basePlanId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final String offerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PlanType planType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final String priceId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final String promotionCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int trialDays;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int unitMonth;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isWeekPlan;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String currencySymbol;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String currencyCode;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final double totalPriceAmount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final double monthlyPriceAmount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedMonthlyPrice;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedTotalPrice;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formattedCardBottomPrice;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    @Nullable
    public final Double oldMonthlyPriceAmount;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    @Nullable
    public final String formattedOldPrice;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final boolean showOldPriceStrikethrough;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final boolean hasTrial;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final boolean hasDiscount;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    @NotNull
    public final Channel channel;

    /* JADX INFO: compiled from: VipProductInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$Channel;", "", "<init>", "(Ljava/lang/String;I)V", "GP", "SP", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Channel {
        GP,
        SP;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Channel> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: VipProductInfo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/vip/VipProductInfo$PlanType;", "", "<init>", "(Ljava/lang/String;I)V", "MONTHLY", "QUARTERLY", "ANNUAL", "UNKNOWN", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum PlanType {
        MONTHLY,
        QUARTERLY,
        ANNUAL,
        UNKNOWN;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<PlanType> getEntries() {
            return b;
        }
    }

    public VipProductInfo(@NotNull String str, @Nullable String str2, @NotNull PlanType planType, @Nullable String str3, @Nullable String str4, int i, int i2, boolean z, @NotNull String str5, @NotNull String str6, double d, double d2, @NotNull String str7, @NotNull String str8, @NotNull String str9, @Nullable Double d3, @Nullable String str10, boolean z2, boolean z3, boolean z4, @NotNull Channel channel) {
        Intrinsics.checkNotNullParameter(str, "basePlanId");
        Intrinsics.checkNotNullParameter(planType, "planType");
        Intrinsics.checkNotNullParameter(str5, "currencySymbol");
        Intrinsics.checkNotNullParameter(str6, "currencyCode");
        Intrinsics.checkNotNullParameter(str7, "formattedMonthlyPrice");
        Intrinsics.checkNotNullParameter(str8, "formattedTotalPrice");
        Intrinsics.checkNotNullParameter(str9, "formattedCardBottomPrice");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.basePlanId = str;
        this.offerId = str2;
        this.planType = planType;
        this.priceId = str3;
        this.promotionCode = str4;
        this.trialDays = i;
        this.unitMonth = i2;
        this.isWeekPlan = z;
        this.currencySymbol = str5;
        this.currencyCode = str6;
        this.totalPriceAmount = d;
        this.monthlyPriceAmount = d2;
        this.formattedMonthlyPrice = str7;
        this.formattedTotalPrice = str8;
        this.formattedCardBottomPrice = str9;
        this.oldMonthlyPriceAmount = d3;
        this.formattedOldPrice = str10;
        this.showOldPriceStrikethrough = z2;
        this.hasTrial = z3;
        this.hasDiscount = z4;
        this.channel = channel;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBasePlanId() {
        return this.basePlanId;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final double getTotalPriceAmount() {
        return this.totalPriceAmount;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final double getMonthlyPriceAmount() {
        return this.monthlyPriceAmount;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getFormattedMonthlyPrice() {
        return this.formattedMonthlyPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getFormattedTotalPrice() {
        return this.formattedTotalPrice;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getFormattedCardBottomPrice() {
        return this.formattedCardBottomPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Double getOldMonthlyPriceAmount() {
        return this.oldMonthlyPriceAmount;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFormattedOldPrice() {
        return this.formattedOldPrice;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowOldPriceStrikethrough() {
        return this.showOldPriceStrikethrough;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getHasTrial() {
        return this.hasTrial;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getHasDiscount() {
        return this.hasDiscount;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Channel getChannel() {
        return this.channel;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanType getPlanType() {
        return this.planType;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceId() {
        return this.priceId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPromotionCode() {
        return this.promotionCode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTrialDays() {
        return this.trialDays;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnitMonth() {
        return this.unitMonth;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsWeekPlan() {
        return this.isWeekPlan;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    @NotNull
    public final VipProductInfo copy(@NotNull String basePlanId, @Nullable String offerId, @NotNull PlanType planType, @Nullable String priceId, @Nullable String promotionCode, int trialDays, int unitMonth, boolean isWeekPlan, @NotNull String currencySymbol, @NotNull String currencyCode, double totalPriceAmount, double monthlyPriceAmount, @NotNull String formattedMonthlyPrice, @NotNull String formattedTotalPrice, @NotNull String formattedCardBottomPrice, @Nullable Double oldMonthlyPriceAmount, @Nullable String formattedOldPrice, boolean showOldPriceStrikethrough, boolean hasTrial, boolean hasDiscount, @NotNull Channel channel) {
        Intrinsics.checkNotNullParameter(basePlanId, "basePlanId");
        Intrinsics.checkNotNullParameter(planType, "planType");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(formattedMonthlyPrice, "formattedMonthlyPrice");
        Intrinsics.checkNotNullParameter(formattedTotalPrice, "formattedTotalPrice");
        Intrinsics.checkNotNullParameter(formattedCardBottomPrice, "formattedCardBottomPrice");
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new VipProductInfo(basePlanId, offerId, planType, priceId, promotionCode, trialDays, unitMonth, isWeekPlan, currencySymbol, currencyCode, totalPriceAmount, monthlyPriceAmount, formattedMonthlyPrice, formattedTotalPrice, formattedCardBottomPrice, oldMonthlyPriceAmount, formattedOldPrice, showOldPriceStrikethrough, hasTrial, hasDiscount, channel);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VipProductInfo)) {
            return false;
        }
        VipProductInfo vipProductInfo = (VipProductInfo) other;
        return Intrinsics.areEqual(this.basePlanId, vipProductInfo.basePlanId) && Intrinsics.areEqual(this.offerId, vipProductInfo.offerId) && this.planType == vipProductInfo.planType && Intrinsics.areEqual(this.priceId, vipProductInfo.priceId) && Intrinsics.areEqual(this.promotionCode, vipProductInfo.promotionCode) && this.trialDays == vipProductInfo.trialDays && this.unitMonth == vipProductInfo.unitMonth && this.isWeekPlan == vipProductInfo.isWeekPlan && Intrinsics.areEqual(this.currencySymbol, vipProductInfo.currencySymbol) && Intrinsics.areEqual(this.currencyCode, vipProductInfo.currencyCode) && Double.compare(this.totalPriceAmount, vipProductInfo.totalPriceAmount) == 0 && Double.compare(this.monthlyPriceAmount, vipProductInfo.monthlyPriceAmount) == 0 && Intrinsics.areEqual(this.formattedMonthlyPrice, vipProductInfo.formattedMonthlyPrice) && Intrinsics.areEqual(this.formattedTotalPrice, vipProductInfo.formattedTotalPrice) && Intrinsics.areEqual(this.formattedCardBottomPrice, vipProductInfo.formattedCardBottomPrice) && Intrinsics.areEqual(this.oldMonthlyPriceAmount, vipProductInfo.oldMonthlyPriceAmount) && Intrinsics.areEqual(this.formattedOldPrice, vipProductInfo.formattedOldPrice) && this.showOldPriceStrikethrough == vipProductInfo.showOldPriceStrikethrough && this.hasTrial == vipProductInfo.hasTrial && this.hasDiscount == vipProductInfo.hasDiscount && this.channel == vipProductInfo.channel;
    }

    @NotNull
    public final String getBasePlanId() {
        return this.basePlanId;
    }

    @NotNull
    public final Channel getChannel() {
        return this.channel;
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    @NotNull
    public final String getFormattedCardBottomPrice() {
        return this.formattedCardBottomPrice;
    }

    @NotNull
    public final String getFormattedMonthlyPrice() {
        return this.formattedMonthlyPrice;
    }

    @Nullable
    public final String getFormattedOldPrice() {
        return this.formattedOldPrice;
    }

    @NotNull
    public final String getFormattedTotalPrice() {
        return this.formattedTotalPrice;
    }

    public final boolean getHasDiscount() {
        return this.hasDiscount;
    }

    public final boolean getHasTrial() {
        return this.hasTrial;
    }

    public final double getMonthlyPriceAmount() {
        return this.monthlyPriceAmount;
    }

    @Nullable
    public final String getOfferId() {
        return this.offerId;
    }

    @Nullable
    public final Double getOldMonthlyPriceAmount() {
        return this.oldMonthlyPriceAmount;
    }

    @NotNull
    public final PlanType getPlanType() {
        return this.planType;
    }

    @Nullable
    public final String getPriceId() {
        return this.priceId;
    }

    @Nullable
    public final String getPromotionCode() {
        return this.promotionCode;
    }

    public final boolean getShowOldPriceStrikethrough() {
        return this.showOldPriceStrikethrough;
    }

    public final double getTotalPriceAmount() {
        return this.totalPriceAmount;
    }

    public final int getTrialDays() {
        return this.trialDays;
    }

    public final int getUnitMonth() {
        return this.unitMonth;
    }

    public int hashCode() {
        int iHashCode = this.basePlanId.hashCode() * 31;
        String str = this.offerId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.planType.hashCode()) * 31;
        String str2 = this.priceId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.promotionCode;
        int iHashCode4 = (((((((((((((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Integer.hashCode(this.trialDays)) * 31) + Integer.hashCode(this.unitMonth)) * 31) + Boolean.hashCode(this.isWeekPlan)) * 31) + this.currencySymbol.hashCode()) * 31) + this.currencyCode.hashCode()) * 31) + Double.hashCode(this.totalPriceAmount)) * 31) + Double.hashCode(this.monthlyPriceAmount)) * 31) + this.formattedMonthlyPrice.hashCode()) * 31) + this.formattedTotalPrice.hashCode()) * 31) + this.formattedCardBottomPrice.hashCode()) * 31;
        Double d = this.oldMonthlyPriceAmount;
        int iHashCode5 = (iHashCode4 + (d == null ? 0 : d.hashCode())) * 31;
        String str4 = this.formattedOldPrice;
        return ((((((((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.showOldPriceStrikethrough)) * 31) + Boolean.hashCode(this.hasTrial)) * 31) + Boolean.hashCode(this.hasDiscount)) * 31) + this.channel.hashCode();
    }

    public final boolean isWeekPlan() {
        return this.isWeekPlan;
    }

    @NotNull
    public String toString() {
        return "VipProductInfo(basePlanId=" + this.basePlanId + ", offerId=" + this.offerId + ", planType=" + this.planType + ", priceId=" + this.priceId + ", promotionCode=" + this.promotionCode + ", trialDays=" + this.trialDays + ", unitMonth=" + this.unitMonth + ", isWeekPlan=" + this.isWeekPlan + ", currencySymbol=" + this.currencySymbol + ", currencyCode=" + this.currencyCode + ", totalPriceAmount=" + this.totalPriceAmount + ", monthlyPriceAmount=" + this.monthlyPriceAmount + ", formattedMonthlyPrice=" + this.formattedMonthlyPrice + ", formattedTotalPrice=" + this.formattedTotalPrice + ", formattedCardBottomPrice=" + this.formattedCardBottomPrice + ", oldMonthlyPriceAmount=" + this.oldMonthlyPriceAmount + ", formattedOldPrice=" + this.formattedOldPrice + ", showOldPriceStrikethrough=" + this.showOldPriceStrikethrough + ", hasTrial=" + this.hasTrial + ", hasDiscount=" + this.hasDiscount + ", channel=" + this.channel + ")";
    }

    public /* synthetic */ VipProductInfo(String str, String str2, PlanType planType, String str3, String str4, int i, int i2, boolean z, String str5, String str6, double d, double d2, String str7, String str8, String str9, Double d3, String str10, boolean z2, boolean z3, boolean z4, Channel channel, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? PlanType.UNKNOWN : planType, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? 0 : i, i2, (i3 & 128) != 0 ? false : z, str5, str6, d, d2, str7, str8, str9, (32768 & i3) != 0 ? null : d3, (65536 & i3) != 0 ? null : str10, (131072 & i3) != 0 ? false : z2, (262144 & i3) != 0 ? false : z3, (524288 & i3) != 0 ? false : z4, (i3 & ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES) != 0 ? Channel.GP : channel);
    }
}
