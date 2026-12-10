package com.mathsolvenow.web.page;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DocumentMessageGate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0019\u001a\u00020\u00062\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0016j\b\u0012\u0004\u0012\u00020\n`\u00172\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u000eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0016j\b\u0012\u0004\u0012\u00020\n`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0016j\b\u0012\u0004\u0012\u00020\n`\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R$\u0010'\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0011\u0010)\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b)\u0010(¨\u0006+"}, d2 = {"Lcom/mathsolvenow/web/page/DocumentMessageGate;", "", "<init>", "()V", "", "generation", "", "reset", "(J)V", "markCommitted", "", "messageNonce", "", "accepts", "(Ljava/lang/String;)Z", "rememberPageReady", "(Ljava/lang/String;)V", "rememberAuthExpired", "currentDocumentNonce", "Lcom/mathsolvenow/web/page/DocumentMessageGate$Signals;", "bind", "(JLjava/lang/String;)Lcom/mathsolvenow/web/page/DocumentMessageGate$Signals;", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", V9EventType.Command.PENDING, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/LinkedHashSet;Ljava/lang/String;)V", "value", "a", "J", "Ljava/lang/String;", "nonce", "c", "Ljava/util/LinkedHashSet;", "pendingPageReady", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "pendingAuthExpired", "e", "Z", "isCommitted", "()Z", "isBound", "Signals", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDocumentMessageGate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DocumentMessageGate.kt\ncom/mathsolvenow/web/page/DocumentMessageGate\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,57:1\n1069#2,2:58\n*S KotlinDebug\n*F\n+ 1 DocumentMessageGate.kt\ncom/mathsolvenow/web/page/DocumentMessageGate\n*L\n55#1:58,2\n*E\n"})
public final class DocumentMessageGate {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public long generation;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public String nonce;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<String> pendingPageReady = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<String> pendingAuthExpired = new LinkedHashSet<>();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean isCommitted;

    /* JADX INFO: compiled from: DocumentMessageGate.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lcom/mathsolvenow/web/page/DocumentMessageGate$Signals;", "", "", "pageReady", "authExpired", "<init>", "(ZZ)V", "component1", "()Z", "component2", "copy", "(ZZ)Lcom/mathsolvenow/web/page/DocumentMessageGate$Signals;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getPageReady", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getAuthExpired", "web-page_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Signals {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean pageReady;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean authExpired;

        public Signals(boolean z, boolean z2) {
            this.pageReady = z;
            this.authExpired = z2;
        }

        public static /* synthetic */ Signals copy$default(Signals signals, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = signals.pageReady;
            }
            if ((i & 2) != 0) {
                z2 = signals.authExpired;
            }
            return signals.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPageReady() {
            return this.pageReady;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAuthExpired() {
            return this.authExpired;
        }

        @NotNull
        public final Signals copy(boolean pageReady, boolean authExpired) {
            return new Signals(pageReady, authExpired);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signals)) {
                return false;
            }
            Signals signals = (Signals) other;
            return this.pageReady == signals.pageReady && this.authExpired == signals.authExpired;
        }

        public final boolean getAuthExpired() {
            return this.authExpired;
        }

        public final boolean getPageReady() {
            return this.pageReady;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.pageReady) * 31) + Boolean.hashCode(this.authExpired);
        }

        @NotNull
        public String toString() {
            return "Signals(pageReady=" + this.pageReady + ", authExpired=" + this.authExpired + ")";
        }
    }

    public final boolean a(String value) {
        if (value.length() != 32) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            char cCharAt = value.charAt(i);
            if (('0' > cCharAt || cCharAt >= ':') && ('a' > cCharAt || cCharAt >= 'g')) {
                return false;
            }
        }
        return true;
    }

    public final boolean accepts(@Nullable String messageNonce) {
        String str = this.nonce;
        return str != null && Intrinsics.areEqual(messageNonce, str);
    }

    public final void b(LinkedHashSet<String> pending, String messageNonce) {
        if (!a(messageNonce) || isBound()) {
            return;
        }
        pending.add(messageNonce);
        if (pending.size() > 16) {
            pending.remove(CollectionsKt.first(pending));
        }
    }

    @Nullable
    public final Signals bind(long generation, @NotNull String currentDocumentNonce) {
        Intrinsics.checkNotNullParameter(currentDocumentNonce, "currentDocumentNonce");
        if (!this.isCommitted || generation != this.generation || !a(currentDocumentNonce)) {
            return null;
        }
        this.nonce = currentDocumentNonce;
        Signals signals = new Signals(this.pendingPageReady.contains(currentDocumentNonce), this.pendingAuthExpired.contains(currentDocumentNonce));
        this.pendingPageReady.clear();
        this.pendingAuthExpired.clear();
        return signals;
    }

    public final boolean isBound() {
        return this.nonce != null;
    }

    /* JADX INFO: renamed from: isCommitted, reason: from getter */
    public final boolean getIsCommitted() {
        return this.isCommitted;
    }

    public final void markCommitted(long generation) {
        if (generation == this.generation) {
            this.isCommitted = true;
        }
    }

    public final void rememberAuthExpired(@NotNull String messageNonce) {
        Intrinsics.checkNotNullParameter(messageNonce, "messageNonce");
        b(this.pendingAuthExpired, messageNonce);
    }

    public final void rememberPageReady(@NotNull String messageNonce) {
        Intrinsics.checkNotNullParameter(messageNonce, "messageNonce");
        b(this.pendingPageReady, messageNonce);
    }

    public final void reset(long generation) {
        this.generation = generation;
        this.nonce = null;
        this.isCommitted = false;
        this.pendingPageReady.clear();
        this.pendingAuthExpired.clear();
    }
}
