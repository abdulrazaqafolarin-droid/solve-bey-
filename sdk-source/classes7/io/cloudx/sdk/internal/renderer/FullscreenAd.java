package io.cloudx.sdk.internal.renderer;

import io.cloudx.sdk.CloudXDestroyable;
import io.cloudx.sdk.internal.renderer.FullscreenAd.Listener;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FullscreenAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b`\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0001\fJ\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&R\u001a\u0010\u0007\u001a\u0004\u0018\u00018\u0000X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lio/cloudx/sdk/internal/renderer/FullscreenAd;", "T", "Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "Lio/cloudx/sdk/CloudXDestroyable;", "load", "", "show", "listener", "getListener", "()Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "setListener", "(Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;)V", "Listener", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface FullscreenAd<T extends Listener> extends CloudXDestroyable {

    /* JADX INFO: compiled from: FullscreenAd.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b"}, d2 = {"Lio/cloudx/sdk/internal/renderer/FullscreenAd$Listener;", "", "onLoad", "", "onLoadError", "onShow", "onShowError", "onImpression", "onComplete", "onClick", "onHide", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Listener {
        void onClick();

        void onComplete();

        void onHide();

        void onImpression();

        void onLoad();

        void onLoadError();

        void onShow();

        void onShowError();
    }

    @Nullable
    T getListener();

    void load();

    void setListener(@Nullable T t);

    void show();
}
