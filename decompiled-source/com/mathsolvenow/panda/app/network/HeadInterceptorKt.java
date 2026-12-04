package com.mathsolvenow.panda.app.network;

import com.adjust.sdk.Adjust;
import com.blankj.utilcode.util.LanguageUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HeadInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\u001a&\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u000e\u0010\u0005\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0002X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"addCommonParts", "", "", "", "params", "KEY_API", "APP_KEY", "KEY_TIMESTAMP", "Solvely-v3.0.6-11.27.00.41_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HeadInterceptorKt {

    @NotNull
    public static final String APP_KEY = "ktCXs8oO8G";

    @NotNull
    public static final String KEY_API = "api";

    @NotNull
    public static final String KEY_TIMESTAMP = "timestamp";

    @NotNull
    public static final Map<String, Object> addCommonParts(@NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "params");
        Map<String, Object> mutableMap = MapsKt.toMutableMap(map);
        String adid = Adjust.getAdid();
        if (adid != null) {
            mutableMap.put("adid", adid);
        }
        if (!mutableMap.containsKey("abTest")) {
            mutableMap.put("abTest", "A");
        }
        mutableMap.put("system", "Android");
        IUserInfoProvider userInfo = UserManager.INSTANCE.getUserInfo();
        if (userInfo != null) {
            mutableMap.put("deviceId", userInfo.getUserId());
        }
        mutableMap.put(FlashcardsHeaders.APP_VERSION, BuildConfig.VERSION_NAME);
        mutableMap.put("language", LanguageUtil.INSTANCE.getLanguage());
        mutableMap.put("curLanguage", LanguageUtils.getSystemLanguage().getLanguage());
        return mutableMap;
    }
}
