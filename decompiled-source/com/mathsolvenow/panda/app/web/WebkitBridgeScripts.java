package com.mathsolvenow.panda.app.web;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebkitBridgeScripts.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u0014\"\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010!\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\u001cJ\u0015\u0010\"\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010#J)\u0010'\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\u000f2\b\u0010&\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u0004\u0018\u00010\u000f2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/mathsolvenow/panda/app/web/WebkitBridgeScripts;", "", "<init>", "()V", "", RewardPlus.NAME, "", "isValidIdentifier", "(Ljava/lang/String;)Z", "template", "", "handlerNames", "buildShim", "(Ljava/lang/String;Ljava/util/Collection;)Ljava/lang/String;", "handlerName", "Lcom/google/gson/JsonElement;", "payload", "resolverCall", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)Ljava/lang/String;", "functionName", "", "args", "functionCall", "(Ljava/lang/String;[Lcom/google/gson/JsonElement;)Ljava/lang/String;", "requestId", DataSchemeDataSource.SCHEME_DATA, "Lcom/google/gson/JsonObject;", "success", "(Ljava/lang/String;Lcom/google/gson/JsonElement;)Lcom/google/gson/JsonObject;", "code", "message", "failure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "streamChunk", "streamDone", "(Ljava/lang/String;)Lcom/google/gson/JsonObject;", "id", "result", "error", "legacy", "(Ljava/lang/String;Lcom/google/gson/JsonElement;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "json", "parseMessage", "(Ljava/lang/String;)Lcom/google/gson/JsonElement;", "NATIVE_OBJECT_NAME", "Ljava/lang/String;", "Lkotlin/text/Regex;", "a", "Lkotlin/text/Regex;", "IDENTIFIER_REGEX", "Lcom/google/gson/Gson;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/gson/Gson;", "gson", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWebkitBridgeScripts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebkitBridgeScripts.kt\ncom/mathsolvenow/panda/app/web/WebkitBridgeScripts\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1#2:126\n827#3:127\n855#3,2:128\n*S KotlinDebug\n*F\n+ 1 WebkitBridgeScripts.kt\ncom/mathsolvenow/panda/app/web/WebkitBridgeScripts\n*L\n43#1:127\n43#1:128,2\n*E\n"})
public final class WebkitBridgeScripts {

    @NotNull
    public static final String NATIVE_OBJECT_NAME = "SolvelyWebkitBridge";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Gson gson;

    @NotNull
    public static final WebkitBridgeScripts INSTANCE = new WebkitBridgeScripts();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Regex IDENTIFIER_REGEX = new Regex("^[A-Za-z_$][A-Za-z0-9_$]{0,63}$");

    static {
        Gson gsonCreate = new GsonBuilder().serializeNulls().create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        gson = gsonCreate;
    }

    public static final CharSequence b(JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(jsonElement, "it");
        String json = gson.toJson(jsonElement);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @NotNull
    public final String buildShim(@NotNull String template, @NotNull Collection<String> handlerNames) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(handlerNames, "handlerNames");
        if (handlerNames.isEmpty()) {
            throw new IllegalArgumentException("handlerNames must not be empty");
        }
        Collection<String> collection = handlerNames;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (!isValidIdentifier((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new IllegalArgumentException(("invalid handler names: " + arrayList).toString());
        }
        if (!StringsKt.contains$default(template, "__HANDLER_NAMES__", false, 2, (Object) null) || !StringsKt.contains$default(template, "__NATIVE_OBJECT__", false, 2, (Object) null)) {
            throw new IllegalArgumentException("shim template is missing placeholders");
        }
        Gson gson2 = gson;
        String json = gson2.toJson(CollectionsKt.distinct(collection));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String strReplace$default = StringsKt.replace$default(template, "__HANDLER_NAMES__", json, false, 4, (Object) null);
        String json2 = gson2.toJson(NATIVE_OBJECT_NAME);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        return StringsKt.replace$default(strReplace$default, "__NATIVE_OBJECT__", json2, false, 4, (Object) null);
    }

    @NotNull
    public final JsonObject failure(@NotNull String requestId, @NotNull String code, @NotNull String message) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", requestId);
        jsonObject.addProperty("success", Boolean.FALSE);
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, JsonNull.INSTANCE);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("code", code);
        jsonObject2.addProperty("message", message);
        Unit unit = Unit.INSTANCE;
        jsonObject.add("error", jsonObject2);
        return jsonObject;
    }

    @NotNull
    public final String functionCall(@NotNull String functionName, @NotNull JsonElement... args) {
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(args, "args");
        if (!isValidIdentifier(functionName)) {
            throw new IllegalArgumentException(("invalid function name: " + functionName).toString());
        }
        return "typeof window." + functionName + " === 'function' && window." + functionName + "(" + ArraysKt.joinToString$default(args, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mathsolvenow.panda.app.web.t
            public final Object invoke(Object obj) {
                return WebkitBridgeScripts.b((JsonElement) obj);
            }
        }, 30, (Object) null) + ");";
    }

    public final boolean isValidIdentifier(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        return IDENTIFIER_REGEX.matches(name);
    }

    @NotNull
    public final JsonObject legacy(@NotNull String id, @Nullable JsonElement result, @Nullable String error) {
        Intrinsics.checkNotNullParameter(id, "id");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", id);
        if (error != null) {
            jsonObject.addProperty("error", error);
        } else {
            if (result == null) {
                result = JsonNull.INSTANCE;
            }
            jsonObject.add("result", result);
        }
        return jsonObject;
    }

    @Nullable
    public final JsonElement parseMessage(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            JsonElement jsonElement = (JsonElement) gson.fromJson(json, JsonElement.class);
            return jsonElement == null ? JsonNull.INSTANCE : jsonElement;
        } catch (Exception unused) {
            return null;
        }
    }

    @NotNull
    public final String resolverCall(@NotNull String handlerName, @NotNull JsonElement payload) {
        Intrinsics.checkNotNullParameter(handlerName, "handlerName");
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (!isValidIdentifier(handlerName)) {
            throw new IllegalArgumentException(("invalid handler name: " + handlerName).toString());
        }
        return "window.__nativeBridgeResolvers && window.__nativeBridgeResolvers." + handlerName + " && window.__nativeBridgeResolvers." + handlerName + "(" + gson.toJson(payload) + ");";
    }

    @NotNull
    public final JsonObject streamChunk(@NotNull String requestId, @NotNull JsonElement data) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(data, DataSchemeDataSource.SCHEME_DATA);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", requestId);
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("success", bool);
        jsonObject.addProperty("stream", bool);
        jsonObject.addProperty(V9EventType.Command.DONE, Boolean.FALSE);
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, data);
        return jsonObject;
    }

    @NotNull
    public final JsonObject streamDone(@NotNull String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", requestId);
        Boolean bool = Boolean.TRUE;
        jsonObject.addProperty("success", bool);
        jsonObject.addProperty("stream", bool);
        jsonObject.addProperty(V9EventType.Command.DONE, bool);
        JsonNull jsonNull = JsonNull.INSTANCE;
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, jsonNull);
        jsonObject.add("error", jsonNull);
        return jsonObject;
    }

    @NotNull
    public final JsonObject success(@NotNull String requestId, @Nullable JsonElement data) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("requestId", requestId);
        jsonObject.addProperty("success", Boolean.TRUE);
        if (data == null) {
            data = JsonNull.INSTANCE;
        }
        jsonObject.add(DataSchemeDataSource.SCHEME_DATA, data);
        jsonObject.add("error", JsonNull.INSTANCE);
        return jsonObject;
    }
}
