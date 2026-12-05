package io.cloudx.sdk.internal.privacy;

import com.tiktok.appevents.contents.TTContentsEventConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManualPrivacyState.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R.\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR.\u0010\u0010\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lio/cloudx/sdk/internal/privacy/ManualPrivacyState;", "", "<init>", "()V", "", "clear", "", TTContentsEventConstants.Params.EVENT_PROPERTY_VALUE, "a", "Ljava/lang/Boolean;", "getHasUserConsent", "()Ljava/lang/Boolean;", "setHasUserConsent", "(Ljava/lang/Boolean;)V", "hasUserConsent", "b", "isDoNotSell", "setDoNotSell", "Lkotlin/Function0;", "c", "Lkotlin/jvm/functions/Function0;", "getOnChanged", "()Lkotlin/jvm/functions/Function0;", "setOnChanged", "(Lkotlin/jvm/functions/Function0;)V", "onChanged", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ManualPrivacyState {

    @NotNull
    public static final ManualPrivacyState INSTANCE = new ManualPrivacyState();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static volatile Boolean hasUserConsent;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static volatile Boolean isDoNotSell;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile Function0<Unit> onChanged;

    public final void clear() {
        onChanged = null;
        setHasUserConsent(null);
        setDoNotSell(null);
    }

    @Nullable
    public final Boolean getHasUserConsent() {
        return hasUserConsent;
    }

    @Nullable
    public final Function0<Unit> getOnChanged() {
        return onChanged;
    }

    @Nullable
    public final Boolean isDoNotSell() {
        return isDoNotSell;
    }

    public final void setDoNotSell(@Nullable Boolean bool) {
        isDoNotSell = bool;
        Function0<Unit> function0 = onChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setHasUserConsent(@Nullable Boolean bool) {
        hasUserConsent = bool;
        Function0<Unit> function0 = onChanged;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setOnChanged(@Nullable Function0<Unit> function0) {
        onChanged = function0;
    }
}
