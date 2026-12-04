package com.mathsolvenow.panda.preference;

import android.text.TextUtils;
import com.blankj.utilcode.util.EncryptUtils;
import com.mathsolvenow.panda.preference.Preferences;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.tencent.mmkv.MMKV;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ&\u0010\r\u001a\u00028\u0000\"\n\b\u0000\u0010\f\u0018\u0001*\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0087\b¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u0011J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\nJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0003J1\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\f*\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0007R0\u0010\u001c\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010%R\u001b\u0010*\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\"\u0010)¨\u0006+"}, d2 = {"Lcom/mathsolvenow/panda/preference/Preferences;", "", "<init>", "()V", "", RewardPlus.NAME, "getAddSpName", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/mathsolvenow/panda/preference/IPreferences;", "getGlobal", "()Lcom/mathsolvenow/panda/preference/IPreferences;", "getCurrent", "T", "getPreference", "(Ljava/lang/String;)Lcom/mathsolvenow/panda/preference/IPreferences;", "Ljava/lang/Class;", "clazz", "(Ljava/lang/Class;Ljava/lang/String;)Lcom/mathsolvenow/panda/preference/IPreferences;", "getCurrentSub", "", "clearCurrent", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "userId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "preferencesMap", "GLOBAL_MMKV_ID", "Ljava/lang/String;", "Lcom/mathsolvenow/panda/preference/MMKVPreferences;", "Lcom/mathsolvenow/panda/preference/MMKVPreferences;", "currentUserPreferences", "c", "currentUserSubPreferences", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "currentUserId", "e", "Lkotlin/Lazy;", "()Lcom/mathsolvenow/panda/preference/MMKVPreferences;", "globalPreferences", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Preferences.kt\ncom/mathsolvenow/panda/preference/Preferences\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n73#1,4:154\n1#2:153\n*S KotlinDebug\n*F\n+ 1 Preferences.kt\ncom/mathsolvenow/panda/preference/Preferences\n*L\n-1#1:154,4\n*E\n"})
public final class Preferences {

    @NotNull
    public static final String GLOBAL_MMKV_ID = "phone";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static MMKVPreferences currentUserPreferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static MMKVPreferences currentUserSubPreferences;

    @NotNull
    public static final Preferences INSTANCE = new Preferences();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final HashMap<String, IPreferences> preferencesMap = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<String> currentUserId = new AtomicReference<>("");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Lazy globalPreferences = LazyKt.lazy(new Function0() { // from class: c1.c
        public final Object invoke() {
            return Preferences.e();
        }
    });

    public static final MMKVPreferences e() {
        MMKV mmkvMmkvWithID = MMKV.mmkvWithID(GLOBAL_MMKV_ID);
        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
        return new MMKVPreferences(mmkvMmkvWithID);
    }

    @JvmStatic
    @NotNull
    public static final String getAddSpName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        if (TextUtils.isEmpty(name)) {
            return "";
        }
        return "_" + name;
    }

    public static /* synthetic */ IPreferences getPreference$default(Preferences preferences, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        Intrinsics.checkNotNullParameter(str, RewardPlus.NAME);
        Intrinsics.reifiedOperationMarker(4, "T");
        return preferences.getPreference(IPreferences.class, str);
    }

    public final <T extends IPreferences> T b(Class<T> clazz, String name) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        T tNewInstance = clazz.getConstructor(String.class).newInstance(name);
        preferencesMap.put(clazz + getAddSpName(name), tNewInstance);
        Intrinsics.checkNotNull(tNewInstance);
        return tNewInstance;
    }

    public final MMKVPreferences c() {
        return (MMKVPreferences) globalPreferences.getValue();
    }

    public final void clearCurrent() {
        MMKVPreferences mMKVPreferences = currentUserPreferences;
        if (mMKVPreferences != null) {
            mMKVPreferences.clear();
        }
        currentUserPreferences = null;
        MMKVPreferences mMKVPreferences2 = currentUserSubPreferences;
        if (mMKVPreferences2 != null) {
            mMKVPreferences2.clear();
        }
        currentUserSubPreferences = null;
    }

    public final String d(String userId) {
        String strEncryptMD5ToString = EncryptUtils.encryptMD5ToString(userId);
        Intrinsics.checkNotNullExpressionValue(strEncryptMD5ToString, "encryptMD5ToString(...)");
        return strEncryptMD5ToString;
    }

    @NotNull
    public final IPreferences getCurrent() {
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (!userManager.isLoggedIn() || TextUtils.isEmpty(userId)) {
            return c();
        }
        if (currentUserPreferences == null || !Intrinsics.areEqual(currentUserId.get(), userId)) {
            synchronized (Preferences.class) {
                try {
                    if (currentUserPreferences == null || !Intrinsics.areEqual(currentUserId.get(), userId)) {
                        currentUserId.set(userId);
                        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("panda_" + (userId != null ? INSTANCE.d(userId) : null));
                        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
                        currentUserPreferences = new MMKVPreferences(mmkvMmkvWithID);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        MMKVPreferences mMKVPreferences = currentUserPreferences;
        Intrinsics.checkNotNull(mMKVPreferences);
        return mMKVPreferences;
    }

    @NotNull
    public final IPreferences getCurrentSub() {
        UserManager userManager = UserManager.INSTANCE;
        IUserInfoProvider userInfo = userManager.getUserInfo();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (!userManager.isLoggedIn() || TextUtils.isEmpty(userId)) {
            return c();
        }
        if (currentUserSubPreferences == null || !Intrinsics.areEqual(currentUserId.get(), userId)) {
            synchronized (Preferences.class) {
                try {
                    if (currentUserSubPreferences == null || !Intrinsics.areEqual(currentUserId.get(), userId)) {
                        currentUserId.set(userId);
                        MMKV mmkvMmkvWithID = MMKV.mmkvWithID("panda_subs_" + (userId != null ? INSTANCE.d(userId) : null));
                        Intrinsics.checkNotNullExpressionValue(mmkvMmkvWithID, "mmkvWithID(...)");
                        currentUserSubPreferences = new MMKVPreferences(mmkvMmkvWithID);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        MMKVPreferences mMKVPreferences = currentUserSubPreferences;
        Intrinsics.checkNotNull(mMKVPreferences);
        return mMKVPreferences;
    }

    @NotNull
    public final IPreferences getGlobal() {
        return c();
    }

    @JvmOverloads
    @NotNull
    public final <T extends IPreferences> T getPreference(@NotNull Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "clazz");
        return (T) getPreference$default(this, cls, null, 2, null);
    }

    @JvmOverloads
    public final /* synthetic */ <T extends IPreferences> T getPreference(String name) {
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) getPreference(IPreferences.class, name);
    }

    @JvmOverloads
    @NotNull
    public final <T extends IPreferences> T getPreference(@NotNull Class<T> clazz, @NotNull String name) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(name, RewardPlus.NAME);
        T t = (T) preferencesMap.get(clazz + getAddSpName(name));
        if (t == null) {
            t = (T) b(clazz, name);
        }
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of com.mathsolvenow.panda.preference.Preferences.getPreference");
        return t;
    }

    public static /* synthetic */ IPreferences getPreference$default(Preferences preferences, Class cls, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return preferences.getPreference(cls, str);
    }

    @JvmOverloads
    public final /* synthetic */ <T extends IPreferences> T getPreference() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) getPreference(IPreferences.class, "");
    }
}
