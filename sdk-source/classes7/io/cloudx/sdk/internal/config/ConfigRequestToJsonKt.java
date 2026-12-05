package io.cloudx.sdk.internal.config;

import io.cloudx.sdk.internal.AdNetworkKt;
import io.cloudx.sdk.internal.initialization.AdapterMetadata;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigRequestToJson.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toJson", "", "Lio/cloudx/sdk/internal/config/ConfigRequest;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfigRequestToJson.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigRequestToJson.kt\nio/cloudx/sdk/internal/config/ConfigRequestToJsonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
public final class ConfigRequestToJsonKt {
    @NotNull
    public static final String toJson(@NotNull ConfigRequest configRequest) throws JSONException {
        Intrinsics.checkNotNullParameter(configRequest, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bundle", configRequest.getBundle());
        jSONObject.put("os", configRequest.getOs());
        jSONObject.put("osVersion", configRequest.getOsVersion());
        jSONObject.put("model", configRequest.getDeviceModel());
        jSONObject.put("vendor", configRequest.getDeviceManufacturer());
        jSONObject.put("ifa", configRequest.getAdvertisingId());
        Object ifv = configRequest.getIfv();
        if (ifv != null) {
            jSONObject.put("ifv", ifv);
        }
        jSONObject.put("sdkVersion", configRequest.getSdkVersion());
        Object pluginVersion = configRequest.getPluginVersion();
        if (pluginVersion != null) {
            jSONObject.put("pluginVersion", pluginVersion);
        }
        jSONObject.put("dnt", configRequest.getDnt());
        JSONArray jSONArray = new JSONArray();
        for (AdapterMetadata adapterMetadata : configRequest.getAdapterMetadata()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("network", AdNetworkKt.toBidRequestString(adapterMetadata.getNetwork()));
            jSONObject2.put("adapterVersion", adapterMetadata.getAdapterVersion());
            jSONObject2.put("networkSdkVersion", adapterMetadata.getNetworkSdkVersion());
            jSONArray.put(jSONObject2);
        }
        Unit unit = Unit.INSTANCE;
        jSONObject.put("adapters", jSONArray);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
