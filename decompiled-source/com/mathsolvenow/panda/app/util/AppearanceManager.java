package com.mathsolvenow.panda.app.util;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.preference.Preferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppearanceManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u000fR\u0014\u0010\u001a\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001bR\u0018\u0010 \u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001f¨\u0006!"}, d2 = {"Lcom/mathsolvenow/panda/app/util/AppearanceManager;", "", "<init>", "()V", "", "getSavedMode", "()I", "", "getCurModeType", "()Ljava/lang/String;", "nightMode", "(I)Ljava/lang/String;", "mode", "", "saveMode", "(I)V", "applyMode", "initDefaultNightMode", "Landroid/content/Context;", "context", "modeLabel", "(Landroid/content/Context;I)Ljava/lang/String;", "", "isDarkMode", "(Landroid/content/Context;)Z", "a", "KEY_APPEARANCE_MODE", "Ljava/lang/String;", "LIGHT", "DARK", "DEFAULT", "Ljava/lang/Boolean;", "localDark", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppearanceManager {

    @NotNull
    public static final String DARK = "Dark";

    @NotNull
    public static final String DEFAULT = "Default";

    @NotNull
    public static final AppearanceManager INSTANCE = new AppearanceManager();

    @NotNull
    public static final String KEY_APPEARANCE_MODE = "appearance_mode";

    @NotNull
    public static final String LIGHT = "Light";

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static Boolean localDark;

    public static /* synthetic */ String modeLabel$default(AppearanceManager appearanceManager, Context context, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = appearanceManager.getSavedMode();
        }
        return appearanceManager.modeLabel(context, i);
    }

    public final void a(int mode) {
        AppCompatDelegate.setDefaultNightMode(mode);
    }

    public final void applyMode(int mode) {
        saveMode(mode);
        a(mode);
    }

    @NotNull
    public final String getCurModeType() {
        return getCurModeType(getSavedMode());
    }

    public final int getSavedMode() {
        return Preferences.INSTANCE.getGlobal().getInt(KEY_APPEARANCE_MODE, -1);
    }

    public final void initDefaultNightMode() {
        a(getSavedMode());
    }

    public final boolean isDarkMode(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int savedMode = getSavedMode();
        if (savedMode == -1) {
            return (context.getResources().getConfiguration().uiMode & 48) == 32;
        }
        return savedMode == 2;
    }

    @NotNull
    public final String modeLabel(@NotNull Context context, int mode) {
        Intrinsics.checkNotNullParameter(context, "context");
        localDark = null;
        if (mode == 1) {
            String string = context.getString(R.string.appearance_light);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (mode != 2) {
            String string2 = context.getString(R.string.appearance_automatic);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = context.getString(R.string.appearance_dark);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void saveMode(int mode) {
        localDark = null;
        Preferences.INSTANCE.getGlobal().putInt(KEY_APPEARANCE_MODE, mode);
    }

    @NotNull
    public final String getCurModeType(int nightMode) {
        if (nightMode == -1) {
            return DEFAULT;
        }
        if (nightMode != 1) {
            return DARK;
        }
        return LIGHT;
    }
}
