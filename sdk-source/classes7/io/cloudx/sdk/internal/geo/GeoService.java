package io.cloudx.sdk.internal.geo;

import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GeoService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, d2 = {"Lio/cloudx/sdk/internal/geo/GeoService;", "", "", "", "headerMapping", "Lio/cloudx/sdk/internal/geo/GeoApi;", "geoApi", "<init>", "(Ljava/util/Map;Lio/cloudx/sdk/internal/geo/GeoApi;)V", "Lio/cloudx/sdk/internal/geo/GeoInfo;", "fetchAndProcessGeo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rawHeaders", "c", "(Ljava/util/Map;)Lio/cloudx/sdk/internal/geo/GeoInfo;", "b", "(Ljava/util/Map;)Ljava/util/Map;", "a", "(Ljava/util/Map;)Ljava/lang/String;", "Ljava/util/Map;", "Lio/cloudx/sdk/internal/geo/GeoApi;", "Lio/cloudx/sdk/CloudXLogger;", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeoService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoService.kt\nio/cloudx/sdk/internal/geo/GeoService\n+ 2 CXResult.kt\nio/cloudx/sdk/internal/util/CXResult\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,44:1\n57#2,3:45\n136#3,9:48\n216#3:57\n217#3:59\n145#3:60\n1#4:58\n1#4:61\n*S KotlinDebug\n*F\n+ 1 GeoService.kt\nio/cloudx/sdk/internal/geo/GeoService\n*L\n14#1:45,3\n33#1:48,9\n33#1:57\n33#1:59\n33#1:60\n33#1:58\n*E\n"})
public final class GeoService {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> headerMapping;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final GeoApi geoApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: renamed from: io.cloudx.sdk.internal.geo.GeoService$fetchAndProcessGeo$1, reason: invalid class name */
    /* JADX INFO: compiled from: GeoService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.cloudx.sdk.internal.geo.GeoService", f = "GeoService.kt", i = {}, l = {13}, m = "fetchAndProcessGeo", n = {}, s = {})
    public static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return GeoService.this.fetchAndProcessGeo(this);
        }
    }

    public GeoService(@NotNull Map<String, String> headerMapping, @NotNull GeoApi geoApi) {
        Intrinsics.checkNotNullParameter(headerMapping, "headerMapping");
        Intrinsics.checkNotNullParameter(geoApi, "geoApi");
        this.headerMapping = headerMapping;
        this.geoApi = geoApi;
        this.logger = CXLogger.INSTANCE.forComponent("GeoService");
    }

    public final String a(Map<String, String> rawHeaders) {
        String str = rawHeaders.get("x-amzn-remapped-x-forwarded-for");
        if (str != null) {
            return UtilsKt.normalizeAndHash$default(str, null, 2, null);
        }
        return null;
    }

    public final Map<String, String> b(Map<String, String> rawHeaders) {
        Map<String, String> map = this.headerMapping;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String str = rawHeaders.get(key);
            Pair pair = str != null ? TuplesKt.to(value, str) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    public final GeoInfo c(Map<String, String> rawHeaders) {
        Map<String, String> mapB = b(rawHeaders);
        String strA = a(rawHeaders);
        CloudXLogger.DefaultImpls.i$default(this.logger, "Mapped " + mapB.size() + " geo headers: " + mapB, null, 2, null);
        CloudXLogger cloudXLogger = this.logger;
        StringBuilder sb = new StringBuilder();
        sb.append("Geo IP hash: ");
        sb.append(strA == null ? "(none)" : strA);
        CloudXLogger.DefaultImpls.i$default(cloudXLogger, sb.toString(), null, 2, null);
        return new GeoInfo(mapB, rawHeaders, strA);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object fetchAndProcessGeo(@NotNull Continuation<? super GeoInfo> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objFetchGeoHeaders = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objFetchGeoHeaders);
            GeoApi geoApi = this.geoApi;
            anonymousClass1.label = 1;
            objFetchGeoHeaders = geoApi.fetchGeoHeaders(anonymousClass1);
            if (objFetchGeoHeaders == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objFetchGeoHeaders);
        }
        CXResult success = (CXResult) objFetchGeoHeaders;
        if (success instanceof CXResult.Success) {
            success = new CXResult.Success(c((Map) ((CXResult.Success) success).getValue()));
        } else if (!(success instanceof CXResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        GeoInfo geoInfo = (GeoInfo) success.successOrNull();
        return geoInfo == null ? GeoInfo.INSTANCE.getEMPTY() : geoInfo;
    }
}
