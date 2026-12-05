package com.qonversion.android.sdk.internal.storage;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserPropertiesStorage.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH\u0016J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\tH\u0016J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0016R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/qonversion/android/sdk/internal/storage/UserPropertiesStorage;", "Lcom/qonversion/android/sdk/internal/storage/PropertiesStorage;", "()V", "userProperties", "Ljava/util/concurrent/ConcurrentHashMap;", "", "clear", "", "properties", "", "getProperties", "save", "key", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserPropertiesStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserPropertiesStorage.kt\ncom/qonversion/android/sdk/internal/storage/UserPropertiesStorage\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,27:1\n215#2,2:28\n*S KotlinDebug\n*F\n+ 1 UserPropertiesStorage.kt\ncom/qonversion/android/sdk/internal/storage/UserPropertiesStorage\n*L\n18#1:28,2\n*E\n"})
public final class UserPropertiesStorage implements PropertiesStorage {

    @NotNull
    private final ConcurrentHashMap<String, String> userProperties = new ConcurrentHashMap<>();

    @Override // com.qonversion.android.sdk.internal.storage.PropertiesStorage
    public void clear(@NotNull Map<String, String> properties) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        for (Map.Entry<String, String> entry : properties.entrySet()) {
            this.userProperties.remove(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.qonversion.android.sdk.internal.storage.PropertiesStorage
    @NotNull
    public Map<String, String> getProperties() {
        return MapsKt.toMap(this.userProperties);
    }

    @Override // com.qonversion.android.sdk.internal.storage.PropertiesStorage
    public void save(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.userProperties.put(key, value);
    }
}
