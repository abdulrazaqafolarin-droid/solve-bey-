package com.mathsolvenow.panda.dokit;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mathsolvenow.panda.app.web.WebkitBridgeScripts;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BridgeDemoHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dBC\u0012:\b\u0002\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u0003*\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aRF\u0010\n\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/mathsolvenow/panda/dokit/BridgeDemoHandler;", "", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", RewardPlus.NAME, "type", "Lcom/google/gson/JsonElement;", "payload", "", "onAction", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "message", "", "Lcom/google/gson/JsonObject;", "handle", "(Lcom/google/gson/JsonElement;)Ljava/util/List;", "requestId", "operation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonElement;)Ljava/util/List;", "c", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;", "key", "e", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "a", "Lkotlin/jvm/functions/Function2;", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBridgeDemoHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeDemoHandler.kt\ncom/mathsolvenow/panda/dokit/BridgeDemoHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1#2:68\n1563#3:69\n1634#3,3:70\n*S KotlinDebug\n*F\n+ 1 BridgeDemoHandler.kt\ncom/mathsolvenow/panda/dokit/BridgeDemoHandler\n*L\n48#1:69\n48#1:70,3\n*E\n"})
public final class BridgeDemoHandler {

    @NotNull
    public static final String HANDLER_NAME = "BridgeDemo";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<String, JsonElement, Unit> onAction;

    /* JADX WARN: Illegal instructions before constructor call */
    public BridgeDemoHandler() {
        Function2 function2 = null;
        this(function2, 1, function2);
    }

    public static final Unit b(String str, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        return Unit.INSTANCE;
    }

    public final JsonObject c(String type, JsonElement payload) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("platform", "android");
        jsonObject.addProperty("type", type);
        jsonObject.add("payload", payload);
        return jsonObject;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    public final List<JsonObject> d(String requestId, String operation, JsonElement payload) {
        int asInt;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        if (Intrinsics.areEqual(operation, "echo")) {
            return CollectionsKt.listOf(WebkitBridgeScripts.INSTANCE.success(requestId, c("echo", payload)));
        }
        if (!Intrinsics.areEqual(operation, "stream")) {
            return CollectionsKt.listOf(WebkitBridgeScripts.INSTANCE.failure(requestId, "UNSUPPORTED_OPERATION", "unsupported operation: " + operation));
        }
        if (payload != null) {
            JsonElement jsonElement2 = null;
            if (!payload.isJsonObject()) {
                payload = null;
            }
            if (payload == null || (asJsonObject = payload.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("count")) == null) {
                asInt = 0;
            } else {
                if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                    jsonElement2 = jsonElement;
                }
                if (jsonElement2 != null) {
                    asInt = jsonElement2.getAsInt();
                } else {
                    asInt = 0;
                }
            }
        } else {
            asInt = 0;
        }
        IntRange intRange = new IntRange(1, RangesKt.coerceIn(asInt, 0, 20));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRange, 10));
        IntIterator it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            arrayList.add(WebkitBridgeScripts.INSTANCE.streamChunk(requestId, new JsonPrimitive("chunk-" + iNextInt)));
        }
        return CollectionsKt.plus(arrayList, WebkitBridgeScripts.INSTANCE.streamDone(requestId));
    }

    public final String e(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isString()) {
            return jsonElement.getAsString();
        }
        return null;
    }

    @NotNull
    public final List<JsonObject> handle(@NotNull JsonElement message) {
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!message.isJsonObject()) {
            message = null;
        }
        if (message == null || (asJsonObject = message.getAsJsonObject()) == null) {
            return CollectionsKt.emptyList();
        }
        String strE = e(asJsonObject, "type");
        if (strE == null) {
            strE = "";
        }
        JsonElement jsonElement = asJsonObject.get("payload");
        String strE2 = e(asJsonObject, "requestId");
        if (strE2 != null) {
            return d(strE2, e(asJsonObject, "operation"), jsonElement);
        }
        String strE3 = e(asJsonObject, "id");
        if (strE3 != null) {
            return CollectionsKt.listOf(WebkitBridgeScripts.INSTANCE.legacy(strE3, c(strE, jsonElement), null));
        }
        this.onAction.invoke(strE, jsonElement);
        return CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BridgeDemoHandler(@NotNull Function2<? super String, ? super JsonElement, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "onAction");
        this.onAction = function2;
    }

    public /* synthetic */ BridgeDemoHandler(Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function2() { // from class: com.mathsolvenow.panda.dokit.g
            public final Object invoke(Object obj, Object obj2) {
                return BridgeDemoHandler.b((String) obj, (JsonElement) obj2);
            }
        } : function2);
    }
}
