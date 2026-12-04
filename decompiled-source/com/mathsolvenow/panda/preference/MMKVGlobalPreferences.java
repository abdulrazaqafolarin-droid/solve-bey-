package com.mathsolvenow.panda.preference;

import android.os.Parcelable;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.preference.MMKVGlobalPreferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tencent.mmkv.MMKV;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MMKVGlobalPreferences.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\n\u0010\rJ\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0010\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010!J\u0017\u0010#\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u001f\u0010#\u001a\u00020\"2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010'\u001a\u00020&2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010)J5\u0010.\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010+*\u0004\u0018\u00010*2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b1\u00102J'\u00103\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000eH\u0016¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u0016H\u0016¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u001aH\u0016¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020\u001eH\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020\"H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u00100\u001a\u00020&H\u0016¢\u0006\u0004\b?\u0010@J+\u0010B\u001a\u00020&\"\n\b\u0000\u0010+*\u0004\u0018\u00010*2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010A\u001a\u00028\u0000H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\bD\u0010\u0005J\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bK\u0010M¨\u0006O"}, d2 = {"Lcom/mathsolvenow/panda/preference/MMKVGlobalPreferences;", "Lcom/mathsolvenow/panda/preference/IPreferences;", "", RewardPlus.NAME, "<init>", "(Ljava/lang/String;)V", "", "c", "()V", "key", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "defValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getStringSet", "(Ljava/lang/String;)Ljava/util/Set;", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "Lorg/json/JSONObject;", "getJSONObject", "(Ljava/lang/String;)Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "getInt", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;)J", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;)F", "(Ljava/lang/String;F)F", "", "getDouble", "(Ljava/lang/String;)D", "(Ljava/lang/String;D)D", "", "getBoolean", "(Ljava/lang/String;)Z", "(Ljava/lang/String;Z)Z", "Landroid/os/Parcelable;", "T", "Ljava/lang/Class;", "tClass", "getParcelable", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "value", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "putJSONObject", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "putInt", "(Ljava/lang/String;I)V", "putLong", "(Ljava/lang/String;J)V", "putFloat", "(Ljava/lang/String;F)V", "putDouble", "(Ljava/lang/String;D)V", "putBoolean", "(Ljava/lang/String;Z)V", "t", "putParcelable", "(Ljava/lang/String;Landroid/os/Parcelable;)Z", "remove", "clear", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Lcom/tencent/mmkv/MMKV;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "()Lcom/tencent/mmkv/MMKV;", "kv", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MMKVGlobalPreferences implements IPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy kv;

    /* JADX WARN: Illegal instructions before constructor call */
    public MMKVGlobalPreferences() {
        String str = null;
        this(str, 1, str);
    }

    public static final MMKV d(MMKVGlobalPreferences mMKVGlobalPreferences) {
        mMKVGlobalPreferences.c();
        return MMKV.mmkvWithID(Preferences.GLOBAL_MMKV_ID + Preferences.getAddSpName(mMKVGlobalPreferences.name));
    }

    public final MMKV b() {
        return (MMKV) this.kv.getValue();
    }

    public final void c() {
        MMKV.initialize(KtxKt.getAppContext());
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void clear() {
        b().clearMemoryCache();
        b().clearAll();
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getBoolean(key, false);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().decodeDouble(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public float getFloat(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getFloat(key, 0.0f);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public int getInt(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getInt(key, 0);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public JSONObject getJSONObject(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getJSONObject(key, null);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public long getLong(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getLong(key, 0L);
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public <T extends Parcelable> T getParcelable(@Nullable String key, @NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) b().decodeParcelable(key, tClass);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public String getString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getString(key, "");
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().decodeStringSet(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putBoolean(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putDouble(@NotNull String key, double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putFloat(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putFloat(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putInt(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putJSONObject(@NotNull String key, @Nullable JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putString(key, String.valueOf(value));
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putLong(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putLong(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public <T extends Parcelable> boolean putParcelable(@NotNull String key, T t) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().encode(key, t);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putString(@NotNull String key, @Nullable String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putString(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putStringSet(@NotNull String key, @Nullable Set<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().putStringSet(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        b().remove(key);
    }

    public MMKVGlobalPreferences(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        this.name = str;
        this.kv = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0() { // from class: c1.a
            public final Object invoke() {
                return MMKVGlobalPreferences.d(this.a);
            }
        });
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().getBoolean(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key, double defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().decodeDouble(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public float getFloat(@NotNull String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().getFloat(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public int getInt(@NotNull String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().getInt(key, defValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public JSONObject getJSONObject(@NotNull String key, @Nullable JSONObject defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = getString(key, null);
        if (string == 0) {
            return (JSONObject) string;
        }
        try {
            return new JSONObject(string);
        } catch (JSONException e) {
            throw new ClassCastException(e.getMessage());
        }
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public long getLong(@NotNull String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().getLong(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public String getString(@NotNull String key, @Nullable String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = b().getString(key, "");
        return string == null ? defValue : string;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return b().getStringSet(key, defValue);
    }

    public /* synthetic */ MMKVGlobalPreferences(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }
}
