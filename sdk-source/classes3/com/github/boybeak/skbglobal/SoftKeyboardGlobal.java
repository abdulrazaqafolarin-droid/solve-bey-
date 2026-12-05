package com.github.boybeak.skbglobal;

import android.app.Application;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SoftKeyboardGlobal.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R$\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0014\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/github/boybeak/skbglobal/SoftKeyboardGlobal;", "Lcom/github/boybeak/skbglobal/KeyboardObserver$Callback;", "<init>", "()V", "Landroid/app/Application;", "app", "", "debug", "", "install", "(Landroid/app/Application;Z)V", "Lcom/github/boybeak/skbglobal/SoftKeyboardGlobal$SoftKeyboardCallback;", "callback", "addSoftKeyboardCallback", "(Lcom/github/boybeak/skbglobal/SoftKeyboardGlobal$SoftKeyboardCallback;)V", "removeSoftKeyboardCallback", "", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "onKeyboardHeightChanged", "(I)V", "a", "Z", "isInstalled", "<set-?>", "b", "isDebug", "()Z", "Ljava/util/LinkedList;", "c", "Lkotlin/Lazy;", "()Ljava/util/LinkedList;", "callbacks", "d", "I", "lastHeight", "SoftKeyboardCallback", "skb-global_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSoftKeyboardGlobal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SoftKeyboardGlobal.kt\ncom/github/boybeak/skbglobal/SoftKeyboardGlobal\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,63:1\n1855#2,2:64\n1855#2,2:66\n1855#2,2:68\n*S KotlinDebug\n*F\n+ 1 SoftKeyboardGlobal.kt\ncom/github/boybeak/skbglobal/SoftKeyboardGlobal\n*L\n40#1:64,2\n44#1:66,2\n48#1:68,2\n*E\n"})
public final class SoftKeyboardGlobal implements KeyboardObserver.Callback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static boolean isInstalled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static boolean isDebug;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static int lastHeight;

    @NotNull
    public static final SoftKeyboardGlobal INSTANCE = new SoftKeyboardGlobal();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy callbacks = LazyKt.lazy(new Function0<LinkedList<SoftKeyboardCallback>>() { // from class: com.github.boybeak.skbglobal.SoftKeyboardGlobal$callbacks$2
        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final LinkedList<SoftKeyboardGlobal.SoftKeyboardCallback> invoke() {
            return new LinkedList<>();
        }
    });

    public static /* synthetic */ void install$default(SoftKeyboardGlobal softKeyboardGlobal, Application application, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        softKeyboardGlobal.install(application, z2);
    }

    public final LinkedList<SoftKeyboardCallback> a() {
        return (LinkedList) callbacks.getValue();
    }

    public final void addSoftKeyboardCallback(@NotNull SoftKeyboardCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (a().contains(callback)) {
            return;
        }
        a().add(callback);
    }

    public final void install(@NotNull Application app, boolean debug) {
        Intrinsics.checkNotNullParameter(app, "app");
        isDebug = debug;
        if (isInstalled) {
            return;
        }
        app.registerActivityLifecycleCallbacks(new ObserverManager());
        isInstalled = true;
    }

    public final boolean isDebug() {
        return isDebug;
    }

    @Override // com.github.boybeak.skbglobal.KeyboardObserver.Callback
    public void onKeyboardHeightChanged(int height) {
        ArrayList arrayList = new ArrayList(a());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((SoftKeyboardCallback) it.next()).onHeightChanged(height);
        }
        int i = lastHeight;
        if (i == 0 && height > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((SoftKeyboardCallback) it2.next()).onOpen(height);
            }
        } else if (i > 0 && height == 0) {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((SoftKeyboardCallback) it3.next()).onClose();
            }
        }
        arrayList.clear();
        lastHeight = height;
    }

    public final void removeSoftKeyboardCallback(@NotNull SoftKeyboardCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        a().remove(callback);
    }

    /* JADX INFO: compiled from: SoftKeyboardGlobal.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/github/boybeak/skbglobal/SoftKeyboardGlobal$SoftKeyboardCallback;", "", "onClose", "", "onHeightChanged", ViewHierarchyConstants.DIMENSION_HEIGHT_KEY, "", "onOpen", "skb-global_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface SoftKeyboardCallback {
        void onClose();

        void onHeightChanged(int height);

        void onOpen(int height);

        /* JADX INFO: compiled from: SoftKeyboardGlobal.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onHeightChanged(@NotNull SoftKeyboardCallback softKeyboardCallback, int i) {
            }
        }
    }
}
