package com.mathsolvenow.panda.ui.studyset;

import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mathsolvenow.panda.app.util.BuildType;
import com.mathsolvenow.panda.app.util.NetEnvironment;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StudySetQaFaults.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\"#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0011J'\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0010\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010\u0012\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 ¨\u0006$"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults;", "", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "mode", "", "uid", "", "arm", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;Ljava/lang/String;)Z", "", "disarm", "armedMode", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "", "attempts", "()I", "reachedServer", "method", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "Lokhttp3/Interceptor;", "interceptorFor", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Interceptor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Arming;", "a", "Ljava/util/concurrent/atomic/AtomicReference;", "armed", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "Mode", "Arming", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StudySetQaFaults {

    @NotNull
    public static final StudySetQaFaults INSTANCE = new StudySetQaFaults();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final AtomicReference<Arming> armed = new AtomicReference<>(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger attempts = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final AtomicInteger reachedServer = new AtomicInteger();

    /* JADX INFO: compiled from: StudySetQaFaults.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Arming;", "", "Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "mode", "", "uid", "<init>", "(Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "()Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Arming {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Mode mode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        public Arming(@NotNull Mode mode, @NotNull String str) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(str, "uid");
            this.mode = mode;
            this.uid = str;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Mode getMode() {
            return this.mode;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Arming)) {
                return false;
            }
            Arming arming = (Arming) other;
            return this.mode == arming.mode && Intrinsics.areEqual(this.uid, arming.uid);
        }

        public int hashCode() {
            return (this.mode.hashCode() * 31) + this.uid.hashCode();
        }

        @NotNull
        public String toString() {
            return "Arming(mode=" + this.mode + ", uid=" + this.uid + ")";
        }
    }

    /* JADX INFO: compiled from: StudySetQaFaults.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/mathsolvenow/panda/ui/studyset/StudySetQaFaults$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "NONE", "REJECTED_LOCALLY", "RESPONSE_LOST", "CANCEL_AFTER_SEND", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Mode {
        NONE,
        REJECTED_LOCALLY,
        RESPONSE_LOST,
        CANCEL_AFTER_SEND;

        public static final /* synthetic */ EnumEntries b = EnumEntriesKt.enumEntries(d());

        @NotNull
        public static EnumEntries<Mode> getEntries() {
            return b;
        }
    }

    /* JADX INFO: compiled from: StudySetQaFaults.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Mode.values().length];
            try {
                iArr[Mode.REJECTED_LOCALLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Mode.RESPONSE_LOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Mode.CANCEL_AFTER_SEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Mode.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Response c(String str, Arming arming, Interceptor.Chain chain) throws NoWhenBranchMatchedException, IOException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        attempts.incrementAndGet();
        if (!INSTANCE.b(str)) {
            return chain.proceed(chain.request());
        }
        int i = WhenMappings.$EnumSwitchMapping$0[arming.getMode().ordinal()];
        if (i == 1) {
            return new Response.Builder().request(chain.request()).protocol(Protocol.HTTP_1_1).code(401).message("QA rejected locally").body(ResponseBody.Companion.create("{\"code\":401,\"message\":\"QA rejected locally\"}", MediaType.Companion.get("application/json"))).build();
        }
        if (i == 2) {
            reachedServer.incrementAndGet();
            chain.proceed(chain.request()).close();
            throw new IOException("QA response lost");
        }
        if (i != 3) {
            if (i == 4) {
                return chain.proceed(chain.request());
            }
            throw new NoWhenBranchMatchedException();
        }
        reachedServer.incrementAndGet();
        chain.proceed(chain.request()).close();
        chain.call().cancel();
        throw new IOException("Canceled");
    }

    public final boolean arm(@NotNull Mode mode, @Nullable String uid) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == Mode.NONE || !b(uid)) {
            armed.set(null);
            return false;
        }
        attempts.set(0);
        reachedServer.set(0);
        AtomicReference<Arming> atomicReference = armed;
        Intrinsics.checkNotNull(uid);
        atomicReference.set(new Arming(mode, uid));
        return true;
    }

    @NotNull
    public final Mode armedMode() {
        Mode mode;
        Arming arming = armed.get();
        return (arming == null || (mode = arming.getMode()) == null) ? Mode.NONE : mode;
    }

    public final int attempts() {
        return attempts.get();
    }

    public final boolean b(String uid) {
        AppConstantInfo appConstantInfo = AppConstantInfo.INSTANCE;
        return appConstantInfo.getBuildType() == BuildType.DEBUG && appConstantInfo.getNetEnvironment() == NetEnvironment.LOCAL && uid != null && !StringsKt.isBlank(uid);
    }

    public final void disarm() {
        armed.set(null);
    }

    @Nullable
    public final Interceptor interceptorFor(@NotNull String method, @NotNull String path, @NotNull final String uid) {
        AtomicReference<Arming> atomicReference;
        final Arming arming;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (!Intrinsics.areEqual(method, "POST") || !Intrinsics.areEqual(StringsKt.substringBefore$default(path, '?', (String) null, 2, (Object) null), "/v5/decks") || (arming = (atomicReference = armed).get()) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(arming.getUid(), uid) || !b(uid)) {
            atomicReference.set(null);
            return null;
        }
        if (androidx.camera.view.q.a(atomicReference, arming, (Object) null)) {
            return new Interceptor() { // from class: com.mathsolvenow.panda.ui.studyset.c2
                public final Response intercept(Interceptor.Chain chain) {
                    return StudySetQaFaults.c(uid, arming, chain);
                }
            };
        }
        return null;
    }

    public final int reachedServer() {
        return reachedServer.get();
    }
}
