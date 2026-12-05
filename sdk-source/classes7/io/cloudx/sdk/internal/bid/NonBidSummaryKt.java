package io.cloudx.sdk.internal.bid;

import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.core.domain.AndroidInitializeBoldSDK;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NonBidSummary.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0000¢\u0006\u0004\b\u0003\u0010\n\u001a\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/bid/BidResponse;", "response", "", "nonBidSummary", "(Lio/cloudx/sdk/internal/bid/BidResponse;)Ljava/lang/String;", "", "nbr", "", "Lio/cloudx/sdk/internal/bid/SeatNonBid;", "seatNonBids", "(Ljava/lang/Integer;Ljava/util/List;)Ljava/lang/String;", TTEDPEventConstants.EDP_EVENT_PROPERTY_PAY_CODE, "b", "(I)Ljava/lang/String;", "a", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNonBidSummary.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NonBidSummary.kt\nio/cloudx/sdk/internal/bid/NonBidSummaryKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1374#2:58\n1460#2,2:59\n1563#2:61\n1634#2,3:62\n1462#2,3:65\n1#3:68\n*S KotlinDebug\n*F\n+ 1 NonBidSummary.kt\nio/cloudx/sdk/internal/bid/NonBidSummaryKt\n*L\n14#1:58\n14#1:59,2\n15#1:61\n15#1:62,3\n14#1:65,3\n*E\n"})
public final class NonBidSummaryKt {
    public static final String a(int i) {
        switch (i) {
            case 0:
                return "UnknownError";
            case 1:
                return "TechnicalError";
            case 2:
                return "InvalidRequest";
            case 3:
                return "KnownWebSpider";
            case 4:
                return "SuspectedNonHumanTraffic";
            case 5:
                return "ProxyIP";
            case 6:
                return "UnsupportedDevice";
            case 7:
                return "BlockedPublisher";
            case 8:
                return "UnmatchedUser";
            case 9:
            default:
                return "Unknown";
            case 10:
                return "DailyReaderCapMet";
            case 11:
                return "DailyDomainCapMet";
        }
    }

    public static final String b(int i) {
        if (i == 0) {
            return "NoBid";
        }
        if (i == 103) {
            return "BidderUnreachable";
        }
        if (i == 100) {
            return "Error";
        }
        if (i == 101) {
            return AndroidInitializeBoldSDK.MSG_TIMEOUT;
        }
        if (i == 300) {
            return "Rejected";
        }
        if (i == 301) {
            return "BelowFloor";
        }
        if (i == 303) {
            return "CategoryMappingInvalid";
        }
        if (i == 304) {
            return "BelowDealFloor";
        }
        if (i != 351) {
            return i != 352 ? "Unknown" : "CreativeNotSecure";
        }
        return "CreativeSizeNotAllowed";
    }

    @Nullable
    public static final String nonBidSummary(@NotNull BidResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return nonBidSummary(response.getNbr(), response.getSeatNonBids());
    }

    @Nullable
    public static final String nonBidSummary(@Nullable Integer num, @NotNull List<SeatNonBid> seatNonBids) {
        Intrinsics.checkNotNullParameter(seatNonBids, "seatNonBids");
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            int iIntValue = num.intValue();
            arrayList.add("NBR: " + iIntValue + " (" + a(iIntValue) + ')');
        }
        if (!seatNonBids.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (SeatNonBid seatNonBid : seatNonBids) {
                List<NonBid> nonBids = seatNonBid.getNonBids();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonBids, 10));
                for (NonBid nonBid : nonBids) {
                    String seat = seatNonBid.getSeat();
                    String str = "unknown";
                    if (seat == null) {
                        seat = "unknown";
                    }
                    String impId = nonBid.getImpId();
                    if (impId != null) {
                        str = impId;
                    }
                    arrayList3.add(seat + '=' + b(nonBid.getStatusCode()) + " (" + nonBid.getStatusCode() + ") for " + str);
                }
                CollectionsKt.addAll(arrayList2, arrayList3);
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add("Seat non-bids: " + CollectionsKt.joinToString$default(arrayList2, ", ", null, null, 0, null, null, 62, null));
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, ". ", null, null, 0, null, null, 62, null);
        if (strJoinToString$default.length() == 0) {
            return null;
        }
        return strJoinToString$default;
    }
}
