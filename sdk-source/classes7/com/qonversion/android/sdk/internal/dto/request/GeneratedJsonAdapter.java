package com.qonversion.android.sdk.internal.dto.request;

import com.qonversion.android.sdk.internal.dto.Environment;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseRecord;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonWriter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.qonversion.android.sdk.internal.dto.request.RestoreRequestJsonAdapter, reason: from toString */
/* JADX INFO: compiled from: RestoreRequestJsonAdapter.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0010H\u0016R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/qonversion/android/sdk/internal/dto/request/RestoreRequestJsonAdapter;", "Lcom/squareup/moshi/JsonAdapter;", "Lcom/qonversion/android/sdk/internal/dto/request/RestoreRequest;", "moshi", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V", "constructorRef", "Ljava/lang/reflect/Constructor;", "environmentAdapter", "Lcom/qonversion/android/sdk/internal/dto/Environment;", "listOfPurchaseRecordAdapter", "", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseRecord;", "longAdapter", "", "nullableStringAdapter", "", "options", "Lcom/squareup/moshi/JsonReader$Options;", "stringAdapter", "fromJson", "reader", "Lcom/squareup/moshi/JsonReader;", "toJson", "", "writer", "Lcom/squareup/moshi/JsonWriter;", "value_", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRestoreRequestJsonAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RestoreRequestJsonAdapter.kt\ncom/qonversion/android/sdk/internal/dto/request/RestoreRequestJsonAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,157:1\n1#2:158\n*E\n"})
public final class GeneratedJsonAdapter extends JsonAdapter<RestoreRequest> {

    @Nullable
    private volatile Constructor<RestoreRequest> constructorRef;

    @NotNull
    private final JsonAdapter<Environment> environmentAdapter;

    @NotNull
    private final JsonAdapter<List<PurchaseRecord>> listOfPurchaseRecordAdapter;

    @NotNull
    private final JsonAdapter<Long> longAdapter;

    @NotNull
    private final JsonAdapter<String> nullableStringAdapter;

    @NotNull
    private final JsonReader.Options options;

    @NotNull
    private final JsonAdapter<String> stringAdapter;

    public GeneratedJsonAdapter(@NotNull Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        JsonReader.Options optionsOf = JsonReader.Options.of("install_date", "device", "version", "access_token", "q_uid", "receipt", "debug_mode", "history");
        Intrinsics.checkNotNullExpressionValue(optionsOf, "of(...)");
        this.options = optionsOf;
        JsonAdapter<Long> jsonAdapterAdapter = moshi.adapter(Long.TYPE, SetsKt.emptySet(), "installDate");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        this.longAdapter = jsonAdapterAdapter;
        JsonAdapter<Environment> jsonAdapterAdapter2 = moshi.adapter(Environment.class, SetsKt.emptySet(), "device");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
        this.environmentAdapter = jsonAdapterAdapter2;
        JsonAdapter<String> jsonAdapterAdapter3 = moshi.adapter(String.class, SetsKt.emptySet(), "version");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter3, "adapter(...)");
        this.stringAdapter = jsonAdapterAdapter3;
        JsonAdapter<String> jsonAdapterAdapter4 = moshi.adapter(String.class, SetsKt.emptySet(), "clientUid");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter4, "adapter(...)");
        this.nullableStringAdapter = jsonAdapterAdapter4;
        JsonAdapter<List<PurchaseRecord>> jsonAdapterAdapter5 = moshi.adapter(Types.newParameterizedType(List.class, PurchaseRecord.class), SetsKt.emptySet(), "history");
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter5, "adapter(...)");
        this.listOfPurchaseRecordAdapter = jsonAdapterAdapter5;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder(36);
        sb.append("GeneratedJsonAdapter(");
        sb.append("RestoreRequest");
        sb.append(')');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.moshi.JsonAdapter
    @NotNull
    public RestoreRequest fromJson(@NotNull JsonReader reader) throws IllegalAccessException, NoSuchMethodException, InstantiationException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        reader.beginObject();
        int i = -1;
        Long lFromJson = null;
        Environment environmentFromJson = null;
        String str = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        List<PurchaseRecord> listFromJson = null;
        while (true) {
            String str2 = strFromJson2;
            List<PurchaseRecord> list = listFromJson;
            String str3 = strFromJson4;
            strFromJson3 = strFromJson3;
            String str4 = strFromJson;
            if (!reader.hasNext()) {
                String str5 = str;
                reader.endObject();
                if (i == -33) {
                    if (lFromJson == null) {
                        JsonDataException jsonDataExceptionMissingProperty = Util.missingProperty("installDate", "install_date", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty;
                    }
                    long jLongValue = lFromJson.longValue();
                    if (environmentFromJson == null) {
                        JsonDataException jsonDataExceptionMissingProperty2 = Util.missingProperty("device", "device", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty2, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty2;
                    }
                    if (str5 == null) {
                        JsonDataException jsonDataExceptionMissingProperty3 = Util.missingProperty("version", "version", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty3, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty3;
                    }
                    if (str4 == null) {
                        JsonDataException jsonDataExceptionMissingProperty4 = Util.missingProperty("accessToken", "access_token", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty4, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty4;
                    }
                    Intrinsics.checkNotNull(strFromJson3, "null cannot be cast to non-null type kotlin.String");
                    if (str3 == null) {
                        JsonDataException jsonDataExceptionMissingProperty5 = Util.missingProperty("debugMode", "debug_mode", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty5, "missingProperty(...)");
                        throw jsonDataExceptionMissingProperty5;
                    }
                    if (list != null) {
                        return new RestoreRequest(jLongValue, environmentFromJson, str5, str4, str2, strFromJson3, str3, list);
                    }
                    JsonDataException jsonDataExceptionMissingProperty6 = Util.missingProperty("history", "history", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty6, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty6;
                }
                Constructor<RestoreRequest> declaredConstructor = this.constructorRef;
                if (declaredConstructor == null) {
                    declaredConstructor = RestoreRequest.class.getDeclaredConstructor(Long.TYPE, Environment.class, String.class, String.class, String.class, String.class, String.class, List.class, Integer.TYPE, Util.DEFAULT_CONSTRUCTOR_MARKER);
                    this.constructorRef = declaredConstructor;
                    Intrinsics.checkNotNullExpressionValue(declaredConstructor, "also(...)");
                }
                if (lFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty7 = Util.missingProperty("installDate", "install_date", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty7, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty7;
                }
                if (environmentFromJson == null) {
                    JsonDataException jsonDataExceptionMissingProperty8 = Util.missingProperty("device", "device", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty8, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty8;
                }
                if (str5 == null) {
                    JsonDataException jsonDataExceptionMissingProperty9 = Util.missingProperty("version", "version", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty9, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty9;
                }
                if (str4 == null) {
                    JsonDataException jsonDataExceptionMissingProperty10 = Util.missingProperty("accessToken", "access_token", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty10, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty10;
                }
                if (str3 == null) {
                    JsonDataException jsonDataExceptionMissingProperty11 = Util.missingProperty("debugMode", "debug_mode", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty11, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty11;
                }
                if (list == null) {
                    JsonDataException jsonDataExceptionMissingProperty12 = Util.missingProperty("history", "history", reader);
                    Intrinsics.checkNotNullExpressionValue(jsonDataExceptionMissingProperty12, "missingProperty(...)");
                    throw jsonDataExceptionMissingProperty12;
                }
                RestoreRequest restoreRequestNewInstance = declaredConstructor.newInstance(lFromJson, environmentFromJson, str5, str4, str2, strFromJson3, str3, list, Integer.valueOf(i), null);
                Intrinsics.checkNotNullExpressionValue(restoreRequestNewInstance, "newInstance(...)");
                return restoreRequestNewInstance;
            }
            String str6 = str;
            switch (reader.selectName(this.options)) {
                case -1:
                    reader.skipName();
                    reader.skipValue();
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
                case 0:
                    lFromJson = this.longAdapter.fromJson(reader);
                    if (lFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull = Util.unexpectedNull("installDate", "install_date", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull;
                    }
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
                case 1:
                    environmentFromJson = this.environmentAdapter.fromJson(reader);
                    if (environmentFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull2 = Util.unexpectedNull("device", "device", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull2, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull2;
                    }
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
                case 2:
                    String strFromJson5 = this.stringAdapter.fromJson(reader);
                    if (strFromJson5 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull3 = Util.unexpectedNull("version", "version", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull3, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull3;
                    }
                    str = strFromJson5;
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson3 = strFromJson3;
                    strFromJson = str4;
                    break;
                    break;
                case 3:
                    strFromJson = this.stringAdapter.fromJson(reader);
                    if (strFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull4 = Util.unexpectedNull("accessToken", "access_token", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull4, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull4;
                    }
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    str = str6;
                    break;
                    break;
                case 4:
                    strFromJson2 = this.nullableStringAdapter.fromJson(reader);
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
                case 5:
                    strFromJson3 = this.stringAdapter.fromJson(reader);
                    if (strFromJson3 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull5 = Util.unexpectedNull("receipt", "receipt", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull5, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull5;
                    }
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    i = -33;
                    break;
                    break;
                case 6:
                    strFromJson4 = this.stringAdapter.fromJson(reader);
                    if (strFromJson4 == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull6 = Util.unexpectedNull("debugMode", "debug_mode", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull6, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull6;
                    }
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson = str4;
                    str = str6;
                    break;
                    break;
                case 7:
                    listFromJson = this.listOfPurchaseRecordAdapter.fromJson(reader);
                    if (listFromJson == null) {
                        JsonDataException jsonDataExceptionUnexpectedNull7 = Util.unexpectedNull("history", "history", reader);
                        Intrinsics.checkNotNullExpressionValue(jsonDataExceptionUnexpectedNull7, "unexpectedNull(...)");
                        throw jsonDataExceptionUnexpectedNull7;
                    }
                    strFromJson2 = str2;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
                    break;
                default:
                    strFromJson2 = str2;
                    listFromJson = list;
                    strFromJson4 = str3;
                    strFromJson = str4;
                    str = str6;
                    break;
            }
        }
    }

    @Override // com.squareup.moshi.JsonAdapter
    public void toJson(@NotNull JsonWriter writer, @Nullable RestoreRequest value_) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.beginObject();
        writer.name("install_date");
        this.longAdapter.toJson(writer, Long.valueOf(value_.getInstallDate()));
        writer.name("device");
        this.environmentAdapter.toJson(writer, value_.getDevice());
        writer.name("version");
        this.stringAdapter.toJson(writer, value_.getVersion());
        writer.name("access_token");
        this.stringAdapter.toJson(writer, value_.getAccessToken());
        writer.name("q_uid");
        this.nullableStringAdapter.toJson(writer, value_.getClientUid());
        writer.name("receipt");
        this.stringAdapter.toJson(writer, value_.getReceipt());
        writer.name("debug_mode");
        this.stringAdapter.toJson(writer, value_.getDebugMode());
        writer.name("history");
        this.listOfPurchaseRecordAdapter.toJson(writer, value_.getHistory());
        writer.endObject();
    }
}
