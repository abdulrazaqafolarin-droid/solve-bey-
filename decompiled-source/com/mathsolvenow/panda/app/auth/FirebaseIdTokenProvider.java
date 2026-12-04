package com.mathsolvenow.panda.app.auth;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.tasks.TasksKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FirebaseIdTokenProvider.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\u000b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u0003J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\tH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider;", "", "<init>", "()V", "", "forceRefresh", "Lcom/mathsolvenow/panda/app/auth/IdTokenResult;", "getIdTokenForLoggedInUser", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "expectedUid", "getIdToken", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clear", "uid", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "Ljava/util/Set;", "INVALID_SESSION_CODES", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lcom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider$CachedToken;", "c", "Lcom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider$CachedToken;", "cachedToken", "Z", "authListenerRegistered", "CachedToken", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirebaseIdTokenProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseIdTokenProvider.kt\ncom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n116#2,8:145\n125#2,2:154\n1#3:153\n*S KotlinDebug\n*F\n+ 1 FirebaseIdTokenProvider.kt\ncom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider\n*L\n69#1:145,8\n69#1:154,2\n*E\n"})
public final class FirebaseIdTokenProvider {

    @NotNull
    public static final FirebaseIdTokenProvider INSTANCE = new FirebaseIdTokenProvider();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> INVALID_SESSION_CODES = SetsKt.setOf(new String[]{"ERROR_USER_NOT_FOUND", "ERROR_USER_DISABLED", "ERROR_INVALID_USER_TOKEN", "ERROR_USER_TOKEN_EXPIRED"});

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static volatile CachedToken cachedToken;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static volatile boolean authListenerRegistered;

    /* JADX INFO: compiled from: FirebaseIdTokenProvider.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/mathsolvenow/panda/app/auth/FirebaseIdTokenProvider$CachedToken;", "", "", "uid", BidResponsed.KEY_TOKEN, "", "expiresAtMillis", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Long;", "()Ljava/lang/Long;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CachedToken {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long expiresAtMillis;

        public CachedToken(@NotNull String str, @NotNull String str2, @Nullable Long l) {
            Intrinsics.checkNotNullParameter(str, "uid");
            Intrinsics.checkNotNullParameter(str2, BidResponsed.KEY_TOKEN);
            this.uid = str;
            this.token = str2;
            this.expiresAtMillis = l;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final Long getExpiresAtMillis() {
            return this.expiresAtMillis;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CachedToken)) {
                return false;
            }
            CachedToken cachedToken = (CachedToken) other;
            return Intrinsics.areEqual(this.uid, cachedToken.uid) && Intrinsics.areEqual(this.token, cachedToken.token) && Intrinsics.areEqual(this.expiresAtMillis, cachedToken.expiresAtMillis);
        }

        public int hashCode() {
            int iHashCode = ((this.uid.hashCode() * 31) + this.token.hashCode()) * 31;
            Long l = this.expiresAtMillis;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        @NotNull
        public String toString() {
            return "CachedToken(uid=" + this.uid + ", token=" + this.token + ", expiresAtMillis=" + this.expiresAtMillis + ")";
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider$getIdToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: FirebaseIdTokenProvider.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.auth.FirebaseIdTokenProvider", f = "FirebaseIdTokenProvider.kt", i = {0, 0, 0, 1, 2}, l = {150, 78, 80}, m = "getIdToken", n = {"user", "$this$withLock_u24default$iv", "forceRefresh", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FirebaseIdTokenProvider.this.getIdToken(null, false, this);
        }
    }

    public static final void c(FirebaseAuth firebaseAuth) {
        Intrinsics.checkNotNullParameter(firebaseAuth, "auth");
        CachedToken cachedToken2 = cachedToken;
        String uid = cachedToken2 != null ? cachedToken2.getUid() : null;
        FirebaseUser currentUser = firebaseAuth.getCurrentUser();
        if (Intrinsics.areEqual(uid, currentUser != null ? currentUser.getUid() : null)) {
            return;
        }
        INSTANCE.clear();
    }

    public static /* synthetic */ Object getIdToken$default(FirebaseIdTokenProvider firebaseIdTokenProvider, String str, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return firebaseIdTokenProvider.getIdToken(str, z, continuation);
    }

    public static /* synthetic */ Object getIdTokenForLoggedInUser$default(FirebaseIdTokenProvider firebaseIdTokenProvider, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return firebaseIdTokenProvider.getIdTokenForLoggedInUser(z, continuation);
    }

    public final void b() {
        if (authListenerRegistered) {
            return;
        }
        synchronized (this) {
            if (authListenerRegistered) {
                return;
            }
            FirebaseAuth.getInstance().addAuthStateListener(new FirebaseAuth.AuthStateListener() { // from class: com.mathsolvenow.panda.app.auth.d
                public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
                    FirebaseIdTokenProvider.c(firebaseAuth);
                }
            });
            authListenerRegistered = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void clear() {
        cachedToken = null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, Continuation<? super IdTokenResult> continuation) {
        FirebaseIdTokenProvider$fetchFirstToken$1 firebaseIdTokenProvider$fetchFirstToken$1;
        FirebaseIdTokenProvider firebaseIdTokenProvider;
        Long expiresAtMillis;
        if (continuation instanceof FirebaseIdTokenProvider$fetchFirstToken$1) {
            firebaseIdTokenProvider$fetchFirstToken$1 = (FirebaseIdTokenProvider$fetchFirstToken$1) continuation;
            int i = firebaseIdTokenProvider$fetchFirstToken$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                firebaseIdTokenProvider$fetchFirstToken$1.label = i - Integer.MIN_VALUE;
            } else {
                firebaseIdTokenProvider$fetchFirstToken$1 = new FirebaseIdTokenProvider$fetchFirstToken$1(this, continuation);
            }
        } else {
            firebaseIdTokenProvider$fetchFirstToken$1 = new FirebaseIdTokenProvider$fetchFirstToken$1(this, continuation);
        }
        Object objE = firebaseIdTokenProvider$fetchFirstToken$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = firebaseIdTokenProvider$fetchFirstToken$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                str = (String) firebaseIdTokenProvider$fetchFirstToken$1.L$1;
                firebaseIdTokenProvider = (FirebaseIdTokenProvider) firebaseIdTokenProvider$fetchFirstToken$1.L$0;
                ResultKt.throwOnFailure(objE);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objE);
            }
        }
        ResultKt.throwOnFailure(objE);
        firebaseIdTokenProvider$fetchFirstToken$1.L$0 = this;
        firebaseIdTokenProvider$fetchFirstToken$1.L$1 = str;
        firebaseIdTokenProvider$fetchFirstToken$1.label = 1;
        objE = e(str, false, firebaseIdTokenProvider$fetchFirstToken$1);
        if (objE == coroutine_suspended) {
            return coroutine_suspended;
        }
        firebaseIdTokenProvider = this;
        IdTokenResult idTokenResult = (IdTokenResult) objE;
        if (!(idTokenResult instanceof IdTokenResult.Success)) {
            return idTokenResult;
        }
        CachedToken cachedToken2 = cachedToken;
        if (cachedToken2 == null) {
            expiresAtMillis = null;
        } else {
            if (!Intrinsics.areEqual(cachedToken2.getUid(), str)) {
                cachedToken2 = null;
            }
            if (cachedToken2 != null) {
                expiresAtMillis = cachedToken2.getExpiresAtMillis();
            } else {
                expiresAtMillis = null;
            }
        }
        if (!IdTokenRefreshPolicy.INSTANCE.needsForceRefresh(expiresAtMillis, System.currentTimeMillis())) {
            return idTokenResult;
        }
        firebaseIdTokenProvider$fetchFirstToken$1.L$0 = null;
        firebaseIdTokenProvider$fetchFirstToken$1.L$1 = null;
        firebaseIdTokenProvider$fetchFirstToken$1.label = 2;
        objE = firebaseIdTokenProvider.e(str, true, firebaseIdTokenProvider$fetchFirstToken$1);
        return objE == coroutine_suspended ? coroutine_suspended : objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, boolean z, Continuation<? super IdTokenResult> continuation) {
        FirebaseIdTokenProvider$fetchFromFirebase$1 firebaseIdTokenProvider$fetchFromFirebase$1;
        if (continuation instanceof FirebaseIdTokenProvider$fetchFromFirebase$1) {
            firebaseIdTokenProvider$fetchFromFirebase$1 = (FirebaseIdTokenProvider$fetchFromFirebase$1) continuation;
            int i = firebaseIdTokenProvider$fetchFromFirebase$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                firebaseIdTokenProvider$fetchFromFirebase$1.label = i - Integer.MIN_VALUE;
            } else {
                firebaseIdTokenProvider$fetchFromFirebase$1 = new FirebaseIdTokenProvider$fetchFromFirebase$1(this, continuation);
            }
        } else {
            firebaseIdTokenProvider$fetchFromFirebase$1 = new FirebaseIdTokenProvider$fetchFromFirebase$1(this, continuation);
        }
        Object objAwait = firebaseIdTokenProvider$fetchFromFirebase$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = firebaseIdTokenProvider$fetchFromFirebase$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objAwait);
                FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
                if (currentUser == null || !Intrinsics.areEqual(currentUser.getUid(), str)) {
                    return new IdTokenResult.Failure(IdTokenFailureReason.NO_FIREBASE_USER, "Firebase user changed during refresh");
                }
                Task idToken = currentUser.getIdToken(z);
                Intrinsics.checkNotNullExpressionValue(idToken, "getIdToken(...)");
                firebaseIdTokenProvider$fetchFromFirebase$1.L$0 = this;
                firebaseIdTokenProvider$fetchFromFirebase$1.L$1 = str;
                firebaseIdTokenProvider$fetchFromFirebase$1.label = 1;
                objAwait = TasksKt.await(idToken, firebaseIdTokenProvider$fetchFromFirebase$1);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) firebaseIdTokenProvider$fetchFromFirebase$1.L$1;
                ResultKt.throwOnFailure(objAwait);
            }
            GetTokenResult getTokenResult = (GetTokenResult) objAwait;
            String token = getTokenResult.getToken();
            if (token != null && token.length() != 0) {
                cachedToken = new CachedToken(str, token, IdTokenRefreshPolicy.INSTANCE.expiresAtMillis(getTokenResult.getExpirationTimestamp()));
                return new IdTokenResult.Success(token);
            }
            return new IdTokenResult.Failure(IdTokenFailureReason.FETCH_FAILED, "Firebase returned an empty token");
        } catch (FirebaseAuthException e) {
            LogUtils.INSTANCE.warnInfo("FirebaseIdToken", "getIdToken failed: code=" + e.getErrorCode());
            IdTokenFailureReason idTokenFailureReason = INVALID_SESSION_CODES.contains(e.getErrorCode()) ? IdTokenFailureReason.INVALID_SESSION : IdTokenFailureReason.FETCH_FAILED;
            String errorCode = e.getErrorCode();
            Intrinsics.checkNotNullExpressionValue(errorCode, "getErrorCode(...)");
            return new IdTokenResult.Failure(idTokenFailureReason, errorCode);
        } catch (Exception e2) {
            LogUtils.INSTANCE.warnInfo("FirebaseIdToken", "getIdToken failed: " + e2.getClass().getSimpleName());
            IdTokenFailureReason idTokenFailureReason2 = IdTokenFailureReason.FETCH_FAILED;
            String simpleName = e2.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return new IdTokenResult.Failure(idTokenFailureReason2, simpleName);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object getIdToken(@Nullable String str, boolean z, @NotNull Continuation<? super IdTokenResult> continuation) {
        AnonymousClass1 anonymousClass1;
        FirebaseUser currentUser;
        Mutex mutex2;
        IdTokenResult success;
        IdTokenResult idTokenResult;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objE = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objE);
                b();
                currentUser = FirebaseAuth.getInstance().getCurrentUser();
                if (currentUser == null) {
                    return new IdTokenResult.Failure(IdTokenFailureReason.NO_FIREBASE_USER, "Firebase currentUser is null");
                }
                if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, currentUser.getUid())) {
                    return new IdTokenResult.Failure(IdTokenFailureReason.UID_MISMATCH, "local uid differs from Firebase uid");
                }
                mutex2 = mutex;
                anonymousClass1.L$0 = currentUser;
                anonymousClass1.L$1 = mutex2;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                if (mutex2.lock((Object) null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        mutex2 = (Mutex) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objE);
                        idTokenResult = (IdTokenResult) objE;
                        success = idTokenResult;
                        mutex2.unlock((Object) null);
                        return success;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex2 = (Mutex) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(objE);
                    idTokenResult = (IdTokenResult) objE;
                    success = idTokenResult;
                    mutex2.unlock((Object) null);
                    return success;
                }
                z = anonymousClass1.Z$0;
                mutex2 = (Mutex) anonymousClass1.L$1;
                currentUser = (FirebaseUser) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objE);
            }
            CachedToken cachedToken2 = cachedToken;
            if (cachedToken2 == null || !Intrinsics.areEqual(cachedToken2.getUid(), currentUser.getUid())) {
                cachedToken2 = null;
            }
            if (!z && cachedToken2 != null && !IdTokenRefreshPolicy.INSTANCE.needsForceRefresh(cachedToken2.getExpiresAtMillis(), System.currentTimeMillis())) {
                success = new IdTokenResult.Success(cachedToken2.getToken());
            } else if (z || cachedToken2 != null) {
                FirebaseIdTokenProvider firebaseIdTokenProvider = INSTANCE;
                String uid = currentUser.getUid();
                Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
                anonymousClass1.L$0 = mutex2;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                objE = firebaseIdTokenProvider.e(uid, true, anonymousClass1);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                idTokenResult = (IdTokenResult) objE;
                success = idTokenResult;
            } else {
                FirebaseIdTokenProvider firebaseIdTokenProvider2 = INSTANCE;
                String uid2 = currentUser.getUid();
                Intrinsics.checkNotNullExpressionValue(uid2, "getUid(...)");
                anonymousClass1.L$0 = mutex2;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 3;
                objE = firebaseIdTokenProvider2.d(uid2, anonymousClass1);
                if (objE == coroutine_suspended) {
                    return coroutine_suspended;
                }
                idTokenResult = (IdTokenResult) objE;
                success = idTokenResult;
            }
            mutex2.unlock((Object) null);
            return success;
        } catch (Throwable th) {
            str.unlock((Object) null);
            throw th;
        }
    }

    @Nullable
    public final Object getIdTokenForLoggedInUser(boolean z, @NotNull Continuation<? super IdTokenResult> continuation) {
        UserManager userManager = UserManager.INSTANCE;
        if (!userManager.isRealLoggedIn()) {
            return new IdTokenResult.Failure(IdTokenFailureReason.NOT_LOGGED_IN, "local user is anonymous or logged out");
        }
        IUserInfoProvider userInfo = userManager.getUserInfo();
        String userId = userInfo != null ? userInfo.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        return getIdToken(userId, z, continuation);
    }
}
