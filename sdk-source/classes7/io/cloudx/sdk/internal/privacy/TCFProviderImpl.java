package io.cloudx.sdk.internal.privacy;

import android.content.Context;
import android.content.SharedPreferences;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.util.UtilsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TCFProviderImpl.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/privacy/TCFProviderImpl;", "Lio/cloudx/sdk/internal/privacy/TCFProvider;", "Landroid/content/SharedPreferences;", "sharedPrefs", "<init>", "(Landroid/content/SharedPreferences;)V", "", "tcString", "()Ljava/lang/String;", "", "gdprApplies", "()Ljava/lang/Boolean;", "a", "Landroid/content/SharedPreferences;", "Lio/cloudx/sdk/CloudXLogger;", "b", "Lio/cloudx/sdk/CloudXLogger;", "logger", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TCFProviderImpl implements TCFProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final SharedPreferences sharedPrefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    /* JADX INFO: compiled from: TCFProviderImpl.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lio/cloudx/sdk/internal/privacy/TCFProviderImpl$Companion;", "", "<init>", "()V", "create", "Lio/cloudx/sdk/internal/privacy/TCFProviderImpl;", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TCFProviderImpl create(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new TCFProviderImpl(UtilsKt.createIabSharedPreferences(context));
        }

        public Companion() {
        }
    }

    public TCFProviderImpl(@NotNull SharedPreferences sharedPrefs) {
        Intrinsics.checkNotNullParameter(sharedPrefs, "sharedPrefs");
        this.sharedPrefs = sharedPrefs;
        this.logger = CXLogger.INSTANCE.forComponent("TCFProvider");
    }

    @Override // io.cloudx.sdk.internal.privacy.TCFProvider
    @Nullable
    public Boolean gdprApplies() {
        Boolean bool = null;
        if (!this.sharedPrefs.contains("IABTCF_gdprApplies")) {
            return null;
        }
        try {
            int i = this.sharedPrefs.getInt("IABTCF_gdprApplies", 0);
            if (i == 0) {
                bool = Boolean.FALSE;
            } else if (i == 1) {
                bool = Boolean.TRUE;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.logger.e("Failed to read TCF preference value for key: IABTCF_gdprApplies", e2);
        }
        return bool;
    }

    @Override // io.cloudx.sdk.internal.privacy.TCFProvider
    @Nullable
    public String tcString() {
        String string;
        try {
            string = this.sharedPrefs.getString("IABTCF_TCString", null);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.logger.e("Failed to read TCF string", e2);
            string = null;
        }
        if (string == null || StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }
}
