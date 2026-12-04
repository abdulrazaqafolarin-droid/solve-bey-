package com.mathsolvenow.panda.preference;

import android.os.Parcelable;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: IPreferences.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H&J\u001a\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H&J,\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u001c\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\tH&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0011H&J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u000fH&J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0013H&J3\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\n\b\u0000\u0010\u0015*\u0004\u0018\u00010\u00162\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0018H&¢\u0006\u0002\u0010\u0019J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H&J \u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007H&J\u001a\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\tH&J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000bH&J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\rH&J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u000fH&J\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0011H&J\u0018\u0010#\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0013H&J)\u0010$\u001a\u00020\u0013\"\n\b\u0000\u0010\u0015*\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010%\u001a\u0002H\u0015H&¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010(\u001a\u00020\u001bH&¨\u0006)"}, d2 = {"Lcom/mathsolvenow/panda/preference/IPreferences;", "", "getString", "", "key", "defValue", "getStringSet", "", "getJSONObject", "Lorg/json/JSONObject;", "getInt", "", "getLong", "", "getFloat", "", "getDouble", "", "getBoolean", "", "getParcelable", "T", "Landroid/os/Parcelable;", "tClass", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "putString", "", "value", "putStringSet", "putJSONObject", "putInt", "putLong", "putFloat", "putDouble", "putBoolean", "putParcelable", "t", "(Ljava/lang/String;Landroid/os/Parcelable;)Z", "remove", "clear", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IPreferences {
    void clear();

    boolean getBoolean(@NotNull String key);

    boolean getBoolean(@NotNull String key, boolean defValue);

    double getDouble(@NotNull String key);

    double getDouble(@NotNull String key, double defValue);

    float getFloat(@NotNull String key);

    float getFloat(@NotNull String key, float defValue);

    int getInt(@NotNull String key);

    int getInt(@NotNull String key, int defValue);

    @Nullable
    JSONObject getJSONObject(@NotNull String key);

    @Nullable
    JSONObject getJSONObject(@NotNull String key, @Nullable JSONObject defValue);

    long getLong(@NotNull String key);

    long getLong(@NotNull String key, long defValue);

    @Nullable
    <T extends Parcelable> T getParcelable(@Nullable String key, @NotNull Class<T> tClass);

    @Nullable
    String getString(@NotNull String key);

    @Nullable
    String getString(@NotNull String key, @Nullable String defValue);

    @Nullable
    Set<String> getStringSet(@NotNull String key);

    @Nullable
    Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValue);

    void putBoolean(@NotNull String key, boolean value);

    void putDouble(@NotNull String key, double value);

    void putFloat(@NotNull String key, float value);

    void putInt(@NotNull String key, int value);

    void putJSONObject(@NotNull String key, @Nullable JSONObject value);

    void putLong(@NotNull String key, long value);

    <T extends Parcelable> boolean putParcelable(@NotNull String key, T t);

    void putString(@NotNull String key, @Nullable String value);

    void putStringSet(@NotNull String key, @Nullable Set<String> value);

    void remove(@NotNull String key);
}
