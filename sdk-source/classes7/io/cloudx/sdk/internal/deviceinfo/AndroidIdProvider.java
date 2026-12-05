package io.cloudx.sdk.internal.deviceinfo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import io.cloudx.sdk.internal.deviceinfo.AndroidIdProvider;
import io.cloudx.sdk.internal.util.ContextSingleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AndroidIdProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "a", "Landroid/content/Context;", "", "b", "Lkotlin/Lazy;", "getAndroidId", "()Ljava/lang/String;", "androidId", "Companion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"HardwareIds"})
public final class AndroidIdProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final ContextSingleton<AndroidIdProvider> c = new ContextSingleton<>(new Function1() { // from class: z1.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return AndroidIdProvider.d((Context) obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy androidId;

    /* JADX INFO: compiled from: AndroidIdProvider.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider$Companion;", "", "<init>", "()V", "singleton", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "Lio/cloudx/sdk/internal/deviceinfo/AndroidIdProvider;", "instance", "context", "Landroid/content/Context;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AndroidIdProvider instance(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return (AndroidIdProvider) AndroidIdProvider.c.get(context);
        }

        public Companion() {
        }
    }

    public AndroidIdProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.androidId = LazyKt.lazy(new Function0() { // from class: z1.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AndroidIdProvider.c(this.a);
            }
        });
    }

    public static final String c(AndroidIdProvider androidIdProvider) {
        String string = Settings.Secure.getString(androidIdProvider.context.getContentResolver(), "android_id");
        return string == null ? "" : string;
    }

    public static final AndroidIdProvider d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new AndroidIdProvider(context);
    }

    @NotNull
    public final String getAndroidId() {
        return (String) this.androidId.getValue();
    }
}
