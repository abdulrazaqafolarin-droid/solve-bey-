package com.mathsolvenow.panda.preference;

import android.os.Parcelable;
import android.text.TextUtils;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.panda.preference.MMKVUserPreferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tencent.mmkv.MMKV;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MMKVUserPreferences.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0012J\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J3\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u00022\u0010\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u000e\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010!J\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010$\u001a\u00020#2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010(\u001a\u00020'2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010,\u001a\u00020+2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010.J5\u00103\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u00100*\u0004\u0018\u00010/2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001H\u0016¢\u0006\u0004\b3\u00104J!\u00106\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b6\u00107J'\u00108\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0013H\u0016¢\u0006\u0004\b8\u00109J!\u0010:\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001bH\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u00105\u001a\u00020#H\u0016¢\u0006\u0004\b>\u0010?J\u001f\u0010@\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u00105\u001a\u00020'H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010B\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u00105\u001a\u00020+H\u0016¢\u0006\u0004\bB\u0010CJ+\u0010E\u001a\u00020+\"\n\b\u0000\u00100*\u0004\u0018\u00010/2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010D\u001a\u00028\u0000H\u0016¢\u0006\u0004\bE\u0010FJ\u001f\u0010G\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001eH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\bI\u0010\u0005J\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010LR\u0016\u0010R\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u001b\u0010U\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bS\u0010\fR\u001c\u0010X\u001a\u00020\n8B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bV\u0010\f¨\u0006Y"}, d2 = {"Lcom/mathsolvenow/panda/preference/MMKVUserPreferences;", "Lcom/mathsolvenow/panda/preference/IPreferences;", "", RewardPlus.NAME, "<init>", "(Ljava/lang/String;)V", "", "f", "()V", "g", "Lcom/tencent/mmkv/MMKV;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/tencent/mmkv/MMKV;", "getMMkv", "key", "getString", "(Ljava/lang/String;)Ljava/lang/String;", "defValue", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getStringSet", "(Ljava/lang/String;)Ljava/util/Set;", "(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", "Lorg/json/JSONObject;", "getJSONObject", "(Ljava/lang/String;)Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "getInt", "(Ljava/lang/String;)I", "", "getDouble", "(Ljava/lang/String;)D", "(Ljava/lang/String;D)D", "(Ljava/lang/String;I)I", "", "getLong", "(Ljava/lang/String;)J", "(Ljava/lang/String;J)J", "", "getFloat", "(Ljava/lang/String;)F", "(Ljava/lang/String;F)F", "", "getBoolean", "(Ljava/lang/String;)Z", "(Ljava/lang/String;Z)Z", "Landroid/os/Parcelable;", "T", "Ljava/lang/Class;", "tClass", "getParcelable", "(Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;", "value", "putString", "(Ljava/lang/String;Ljava/lang/String;)V", "putStringSet", "(Ljava/lang/String;Ljava/util/Set;)V", "putJSONObject", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "putInt", "(Ljava/lang/String;I)V", "putLong", "(Ljava/lang/String;J)V", "putFloat", "(Ljava/lang/String;F)V", "putBoolean", "(Ljava/lang/String;Z)V", "t", "putParcelable", "(Ljava/lang/String;Landroid/os/Parcelable;)Z", "putDouble", "(Ljava/lang/String;D)V", "remove", "clear", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "lastId", "c", "Z", "isMMKVInit", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "defaultMMKV", "e", "Lcom/tencent/mmkv/MMKV;", "kv", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MMKVUserPreferences implements IPreferences {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public String lastId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public volatile boolean isMMKVInit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy defaultMMKV;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public MMKV kv;

    public MMKVUserPreferences(@NotNull String str) {
        String userId;
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        this.name = str;
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        this.lastId = (userInfo == null || (userId = userInfo.getUserId()) == null) ? "" : userId;
        this.defaultMMKV = LazyKt.lazy(new Function0() { // from class: c1.b
            public final Object invoke() {
                return MMKVUserPreferences.c(this.a);
            }
        });
        this.kv = b();
    }

    public static final MMKV c(MMKVUserPreferences mMKVUserPreferences) {
        return MMKV.mmkvWithID(Preferences.GLOBAL_MMKV_ID + Preferences.getAddSpName(mMKVUserPreferences.name));
    }

    private final MMKV e() {
        String userId;
        String str = this.lastId;
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        if (!Intrinsics.areEqual(str, userId)) {
            g();
        }
        return this.kv;
    }

    private final void f() {
        if (this.isMMKVInit) {
            return;
        }
        synchronized (MMKVPreferences.class) {
            if (this.isMMKVInit) {
                return;
            }
            MMKV.initialize(KtxKt.getAppContext());
            this.isMMKVInit = true;
        }
    }

    public final MMKV b() {
        String userId;
        f();
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo == null || (userId = userInfo.getUserId()) == null) {
            userId = "";
        }
        this.lastId = userId;
        if (TextUtils.isEmpty(userId)) {
            return d();
        }
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID(userId + Preferences.getAddSpName(this.name));
        Intrinsics.checkNotNull(mmkvMmkvWithID);
        return mmkvMmkvWithID;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void clear() {
        e().clearMemoryCache();
        d().clearMemoryCache();
        e().clearAll();
        d().clearAll();
    }

    public final MMKV d() {
        return (MMKV) this.defaultMMKV.getValue();
    }

    public final void g() {
        this.kv = b();
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getBoolean(key, false);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().decodeDouble(key);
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
    public final MMKV getMMkv() {
        return e();
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public <T extends Parcelable> T getParcelable(@Nullable String key, @NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) e().decodeParcelable(key, tClass);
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
        return e().decodeStringSet(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putBoolean(@NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putBoolean(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putDouble(@NotNull String key, double value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().encode(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putFloat(@NotNull String key, float value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putFloat(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putInt(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putInt(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putJSONObject(@NotNull String key, @Nullable JSONObject value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putString(key, String.valueOf(value));
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putLong(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putLong(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public <T extends Parcelable> boolean putParcelable(@NotNull String key, T t) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().encode(key, t);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putString(@NotNull String key, @Nullable String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putString(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void putStringSet(@NotNull String key, @Nullable Set<String> value) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().putStringSet(key, value);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public void remove(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        e().remove(key);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public boolean getBoolean(@NotNull String key, boolean defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().getBoolean(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public double getDouble(@NotNull String key, double defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().decodeDouble(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public float getFloat(@NotNull String key, float defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().getFloat(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    public int getInt(@NotNull String key, int defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().getInt(key, defValue);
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
        return e().getLong(key, defValue);
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public String getString(@NotNull String key, @Nullable String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = e().getString(key, "");
        return string == null ? defValue : string;
    }

    @Override // com.mathsolvenow.panda.preference.IPreferences
    @Nullable
    public Set<String> getStringSet(@NotNull String key, @Nullable Set<String> defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return e().getStringSet(key, defValue);
    }
}
