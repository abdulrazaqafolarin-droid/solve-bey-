package com.mathsolvenow.panda.preference;

import android.os.Parcelable;
import com.tencent.mmkv.MMKV;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: MMKVPreferences.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010\"J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010'J5\u0010,\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010)*\u0004\u0018\u00010(2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*H\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b0\u00101J'\u00102\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fH\u0016¢\u0006\u0004\b2\u00103J!\u00104\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u001cH\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b>\u0010?J+\u0010A\u001a\u00020$\"\n\b\u0000\u0010)*\u0004\u0018\u00010(2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010@\u001a\u00028\u0000H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020/2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020/H\u0016¢\u0006\u0004\bE\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lcom/mathsolvenow/panda/preference/MMKVPreferences;", "Lcom/mathsolvenow/panda/preference/IPreferences;", "Lcom/tencent/mmkv/MMKV;", "mmkv", "<init>", "(Lcom/tencent/mmkv/MMKV;)V", "", "key", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "defValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getStringSet", "(Ljava/lang/String;)Ljava/util/Set;", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "Lorg/json/JSONObject;", "getJSONObject", "(Ljava/lang/String;)Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "getInt", "(Ljava/lang/String;)I", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;)J", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;)F", "", "getDouble", "(Ljava/lang/String;)D", "(Ljava/lang/String;D)D", "(Ljava/lang/String;F)F", "", "getBoolean", "(Ljava/lang/String;)Z", "(Ljava/lang/String;Z)Z", "Landroid/os/Parcelable;", "T", "Ljava/lang/Class;", "tClass", "getParcelable", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "value", "", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "putJSONObject", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "putInt", "(Ljava/lang/String;I)V", "putDouble", "(Ljava/lang/String;D)V", "putLong", "(Ljava/lang/String;J)V", "putFloat", "(Ljava/lang/String;F)V", "putBoolean", "(Ljava/lang/String;Z)V", "t", "putParcelable", "(Ljava/lang/String;Landroid/os/Parcelable;)Z", "remove", "(Ljava/lang/String;)V", "clear", "()V", "a", "Lcom/tencent/mmkv/MMKV;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MMKVPreferences implements IPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final MMKV mmkv;

    public MMKVPreferences(@NotNull MMKV mmkv) {
        Intrinsics.checkNotNullParameter(mmkv, "mmkv");
        this.mmkv = mmkv;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void clear() {
        this.mmkv.clearAll();
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeBool(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeDouble(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public float getFloat(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeFloat(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public int getInt(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeInt(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public JSONObject getJSONObject(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strDecodeString = this.mmkv.decodeString(key);
        if (strDecodeString == null) {
            return null;
        }
        try {
            return new JSONObject(strDecodeString);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public long getLong(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeLong(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public <T extends Parcelable> T getParcelable(@Nullable String key, @NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) this.mmkv.decodeParcelable(key, tClass);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public String getString(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeString(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeStringSet(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putDouble(@NotNull String key, double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putFloat(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putJSONObject(@NotNull String key, @Nullable JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value != null ? value.toString() : null);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putLong(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public <T extends Parcelable> boolean putParcelable(@NotNull String key, T t) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.encode(key, t);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putString(@NotNull String key, @Nullable String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putStringSet(@NotNull String key, @Nullable Set<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.mmkv.removeValueForKey(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeBool(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key, double defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeDouble(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public float getFloat(@NotNull String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeFloat(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public int getInt(@NotNull String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeInt(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public long getLong(@NotNull String key, long defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeLong(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public String getString(@NotNull String key, @Nullable String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeString(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mmkv.decodeStringSet(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public JSONObject getJSONObject(@NotNull String key, @Nullable JSONObject defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String strDecodeString = this.mmkv.decodeString(key);
        if (strDecodeString == null) {
            return defValue;
        }
        try {
            return new JSONObject(strDecodeString);
        } catch (Exception unused) {
            return defValue;
        }
    }
}
