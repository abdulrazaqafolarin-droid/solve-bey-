package io.cloudx.sdk.internal;

import android.util.Log;
import io.cloudx.sdk.CloudXLogLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LogcatHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/LogcatHandler;", "Lio/cloudx/sdk/internal/CXLogHandler;", "<init>", "()V", "Lio/cloudx/sdk/internal/CXLogger$LogEntry;", "entry", "", "log", "(Lio/cloudx/sdk/internal/CXLogger$LogEntry;)V", "Lio/cloudx/sdk/CloudXLogLevel;", "a", "Lio/cloudx/sdk/CloudXLogLevel;", "getMinLevel", "()Lio/cloudx/sdk/CloudXLogLevel;", "setMinLevel", "(Lio/cloudx/sdk/CloudXLogLevel;)V", "minLevel", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LogcatHandler implements CXLogHandler {

    @NotNull
    public static final LogcatHandler INSTANCE = new LogcatHandler();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static volatile CloudXLogLevel minLevel = CloudXLogLevel.NONE;

    /* JADX INFO: compiled from: LogcatHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CloudXLogLevel.values().length];
            try {
                iArr[CloudXLogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CloudXLogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CloudXLogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CloudXLogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CloudXLogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CloudXLogLevel.NONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final CloudXLogLevel getMinLevel() {
        return minLevel;
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void log(@NotNull CXLogger.LogEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry.getLevel().getPriority() < minLevel.getPriority()) {
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getLevel().ordinal()]) {
            case 1:
                Log.v(entry.getTag(), entry.getMessage(), entry.getThrowable());
                return;
            case 2:
                Log.d(entry.getTag(), entry.getMessage(), entry.getThrowable());
                return;
            case 3:
                Log.i(entry.getTag(), entry.getMessage(), entry.getThrowable());
                return;
            case 4:
                Log.w(entry.getTag(), entry.getMessage(), entry.getThrowable());
                return;
            case 5:
                Log.e(entry.getTag(), entry.getMessage(), entry.getThrowable());
                return;
            case 6:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void onAdded() {
        CXLogHandler.DefaultImpls.onAdded(this);
    }

    @Override // io.cloudx.sdk.internal.CXLogHandler
    public void onRemoved() {
        CXLogHandler.DefaultImpls.onRemoved(this);
    }

    public final void setMinLevel(@NotNull CloudXLogLevel cloudXLogLevel) {
        Intrinsics.checkNotNullParameter(cloudXLogLevel, "<set-?>");
        minLevel = cloudXLogLevel;
    }
}
