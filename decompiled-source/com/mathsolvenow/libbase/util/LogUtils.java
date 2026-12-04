package com.mathsolvenow.libbase.util;

import android.text.TextUtils;
import android.util.Log;
import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LogUtils.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u001a\u0010\u000f\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u001a\u0010\u0012\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\u0013\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/mathsolvenow/libbase/util/LogUtils;", "", "<init>", "()V", "DEFAULT_TAG", "", "jetpackMvvmLog", "", "getJetpackMvvmLog", "()Z", "setJetpackMvvmLog", "(Z)V", V9EventType.Type.INIT, "", "isDebug", "debugInfo", "tag", "msg", "warnInfo", "debugLongInfo", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LogUtils.kt\ncom/mathsolvenow/libbase/util/LogUtils\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,75:1\n108#2:76\n80#2,22:77\n108#2:99\n80#2,22:100\n*S KotlinDebug\n*F\n+ 1 LogUtils.kt\ncom/mathsolvenow/libbase/util/LogUtils\n*L\n53#1:76\n53#1:77,22\n64#1:99\n64#1:100,22\n*E\n"})
public final class LogUtils {

    @NotNull
    private static final String DEFAULT_TAG = "solvely";

    @NotNull
    public static final LogUtils INSTANCE = new LogUtils();
    private static boolean jetpackMvvmLog;

    private LogUtils() {
    }

    public final void debugInfo(@Nullable String tag, @Nullable String msg) {
        if (!jetpackMvvmLog || TextUtils.isEmpty(msg)) {
            return;
        }
        Intrinsics.checkNotNull(msg);
        Log.d(tag, msg);
    }

    public final void debugLongInfo(@Nullable String tag, @NotNull String msg) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!jetpackMvvmLog || TextUtils.isEmpty(msg)) {
            return;
        }
        int length = msg.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(msg.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = msg.subSequence(i, length + 1).toString();
        int i2 = 0;
        while (i2 < string.length()) {
            int i3 = i2 + 3500;
            if (string.length() <= i3) {
                strSubstring = string.substring(i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = string.substring(i2, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            int length2 = strSubstring.length() - 1;
            int i4 = 0;
            boolean z3 = false;
            while (i4 <= length2) {
                boolean z4 = Intrinsics.compare(strSubstring.charAt(!z3 ? i4 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i4++;
                } else {
                    z3 = true;
                }
            }
            Log.d(tag, strSubstring.subSequence(i4, length2 + 1).toString());
            i2 = i3;
        }
    }

    public final boolean getJetpackMvvmLog() {
        return jetpackMvvmLog;
    }

    public final void init(boolean isDebug) {
        jetpackMvvmLog = isDebug;
    }

    public final void setJetpackMvvmLog(boolean z) {
        jetpackMvvmLog = z;
    }

    public final void warnInfo(@Nullable String tag, @Nullable String msg) {
        if (!jetpackMvvmLog || TextUtils.isEmpty(msg)) {
            return;
        }
        Intrinsics.checkNotNull(msg);
        Log.w(tag, msg);
    }

    public final void debugInfo(@Nullable String msg) {
        debugInfo(DEFAULT_TAG, msg);
    }

    public final void warnInfo(@Nullable String msg) {
        warnInfo(DEFAULT_TAG, msg);
    }

    public final void debugLongInfo(@NotNull String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        debugLongInfo(DEFAULT_TAG, msg);
    }
}
